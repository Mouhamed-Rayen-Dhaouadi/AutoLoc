package tn.esprit.autoloc.designpatterns;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.factory.Facture;
import tn.esprit.autoloc.factory.FactureExcel;
import tn.esprit.autoloc.factory.FactureFactory;
import tn.esprit.autoloc.factory.FacturePdf;
import tn.esprit.autoloc.service.logging.JournalisationService;
import tn.esprit.autoloc.service.tarification.*;
import tn.esprit.autoloc.service.validation.VehiculeValidator;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class DesignPatternsAndSolidTest {

    @Test
    @DisplayName("Partie B - SRP : VehiculeValidator valide les contraintes métier")
    void testVehiculeValidator() {
        VehiculeValidator validator = new VehiculeValidator();

        Vehicule vehiculeInvalide = new Vehicule();
        vehiculeInvalide.setTarifJournalier(BigDecimal.ZERO);

        assertThrows(IllegalArgumentException.class, () -> validator.valider(vehiculeInvalide));

        Vehicule vehiculeValide = new Vehicule();
        vehiculeValide.setTarifJournalier(BigDecimal.valueOf(100.0));
        vehiculeValide.setImmatriculation("123-TUN-4567");
        vehiculeValide.setMarque("Peugeot");
        vehiculeValide.setModele("208");

        assertDoesNotThrow(() -> validator.valider(vehiculeValide));
    }

    @Test
    @DisplayName("Partie C - Strategy : Tarification standard (tarif × jours)")
    void testTarificationStandard() {
        StrategieTarification strategie = new TarificationStandard();
        double total = strategie.calculer(100.0, 5);
        assertEquals(500.0, total, 0.001);
    }

    @Test
    @DisplayName("Partie C - Strategy : Tarification week-end (-10%)")
    void testTarificationWeekend() {
        StrategieTarification strategie = new TarificationWeekend();
        double total = strategie.calculer(100.0, 2);
        // 100 * 2 * 0.9 = 180.0
        assertEquals(180.0, total, 0.001);
    }

    @Test
    @DisplayName("Partie C - Strategy : Tarification longue durée (-20%)")
    void testTarificationLongueDuree() {
        StrategieTarification strategie = new TarificationLongueDuree();
        double total = strategie.calculer(100.0, 10);
        // 100 * 10 * 0.8 = 800.0
        assertEquals(800.0, total, 0.001);
    }

    @Test
    @DisplayName("Partie C - Strategy : Tarification entreprise (-15%) - ajout sans impacter le service")
    void testTarificationEntreprise() {
        StrategieTarification strategie = new TarificationEntreprise();
        double total = strategie.calculer(100.0, 10);
        // 100 * 10 * 0.85 = 850.0
        assertEquals(850.0, total, 0.001);
    }

    @Test
    @DisplayName("Partie C - Strategy & OCP : TarificationService orchestre via Map de stratégies")
    void testTarificationService() {
        Map<String, StrategieTarification> map = new HashMap<>();
        map.put("standard", new TarificationStandard());
        map.put("weekend", new TarificationWeekend());
        map.put("longueDuree", new TarificationLongueDuree());
        map.put("entreprise", new TarificationEntreprise());

        TarificationService service = new TarificationService(map);

        Vehicule v = new Vehicule();
        v.setTarifJournalier(BigDecimal.valueOf(100.0));

        assertEquals(300.0, service.calculerTarif(v, 3, "standard"), 0.001);
        assertEquals(270.0, service.calculerTarif(v, 3, "weekend"), 0.001);
        assertEquals(240.0, service.calculerTarif(v, 3, "longueDuree"), 0.001);
        assertEquals(255.0, service.calculerTarif(v, 3, "entreprise"), 0.001);

        // Cas d'erreur : stratégie inexistante
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                service.calculerTarif(v, 3, "inconnue")
        );
        assertTrue(exception.getMessage().contains("Type de tarification inconnu"));
    }

    @Test
    @DisplayName("Partie D - Situation 1 : FactureFactory instancie les bons types")
    void testFactureFactory() {
        FactureFactory factory = new FactureFactory();

        Facture pdf = factory.creerFacture("PDF");
        assertInstanceOf(FacturePdf.class, pdf);
        assertEquals("PDF", pdf.getType());

        Facture excel = factory.creerFacture("EXCEL");
        assertInstanceOf(FactureExcel.class, excel);
        assertEquals("EXCEL", excel.getType());

        assertThrows(IllegalArgumentException.class, () -> factory.creerFacture("WORD"));
    }
}
