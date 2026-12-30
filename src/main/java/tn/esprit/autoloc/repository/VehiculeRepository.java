package tn.esprit.autoloc.repository;

import java.util.List;
import java.math.BigDecimal;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Vehicule;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    // Recherches simples
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Recherches sur le texte
    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);
    List<Vehicule> findByModeleStartingWithIgnoreCase(String chaine);

    // Recherches sur le tarif
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // Conditions combinées
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // Tri
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // Agence
    // Atelier JPQL : véhicules d'une agence donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT v.agence.idAgence, COUNT(v) FROM Vehicule v GROUP BY v.agence.idAgence")
    List<Object[]> countVehiculesByAgence();
}
