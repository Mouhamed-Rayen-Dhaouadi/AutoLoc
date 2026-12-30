package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.MaintenaceRepository;
import tn.esprit.autoloc.repository.ReseravationRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Atelier Keywords : chaque méthode appelle une méthode dérivée du repository
 * (aucune requête JPQL ni SQL, le nom de la méthode suffit à Spring Data).
 * Service séparé (SRP) : les services CRUD ne grossissent pas.
 */
@Service
@RequiredArgsConstructor
public class RechercheService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final ReseravationRepository reservationRepository;
    private final MaintenaceRepository maintenanceRepository;

    // ---------- Partie I : recherches simples ----------
    public List<Vehicule> vehiculesParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    public List<Vehicule> vehiculesParCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    public List<Vehicule> vehiculesDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    public List<Agence> agencesParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    // ---------- Partie II : recherches partielles ----------
    public List<Vehicule> vehiculesMarqueContient(String chaine) {
        return vehiculeRepository.findByMarqueContainingIgnoreCase(chaine);
    }

    public List<Vehicule> vehiculesModeleCommencePar(String chaine) {
        return vehiculeRepository.findByModeleStartingWithIgnoreCase(chaine);
    }

    public List<Agence> agencesNomTerminePar(String suffixe) {
        return agenceRepository.findByNomEndingWithIgnoreCase(suffixe);
    }

    // ---------- Partie III : comparaisons numériques ----------
    public List<Vehicule> vehiculesTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    public List<Vehicule> vehiculesTarifInferieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    public List<Vehicule> vehiculesTarifSuperieurOuEgal(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    // ---------- Partie IV : plusieurs critères ----------
    public List<Vehicule> vehiculesMarqueDisponibles(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    public List<Vehicule> vehiculesSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    public List<Vehicule> vehiculesMarqueTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    // ---------- Partie V : dates ----------
    public List<Reservation> reservationsDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    public List<Reservation> reservationsFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }

    public List<Maintenance> maintenancesFinEntre(LocalDate debut, LocalDate fin) {
        return maintenanceRepository.findByDateFinBetween(debut, fin);
    }

    // ---------- Partie VI : tri ----------
    public List<Vehicule> vehiculesDisponiblesTarifCroissant() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    public List<Vehicule> vehiculesTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }
}
