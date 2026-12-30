package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.service.logging.JournalisationService;
import tn.esprit.autoloc.service.validation.VehiculeValidator;

import java.util.List;

/**
 * Partie B — SRP refactorisé
 *
 * VehiculeService n'a plus qu'UNE seule responsabilité : orchestrer les
 * opérations métier sur les véhicules. Les responsabilités secondaires
 * (validation, journalisation) ont été déléguées à des composants dédiés :
 *
 *  - VehiculeValidator : vérification des règles métier
 *  - JournalisationService : centralisation des logs
 *
 * Partie B — DIP (Dependency Inversion Principle)
 * VehiculeRepository est une abstraction (interface). VehiculeService dépend
 * de ce contrat, et Spring injecte l'implémentation concrète au runtime.
 */
@Service
@RequiredArgsConstructor
public class VehiculeService implements ICrudService<Vehicule, Long> {

    // DIP : dépendance vers une abstraction (l'interface Spring Data)
    private final VehiculeRepository vehiculeRepository;

    // SRP : délégation de la validation
    private final VehiculeValidator vehiculeValidator;

    // SRP : délégation de la journalisation
    private final JournalisationService journalisationService;

    @Override
    public List<Vehicule> retrieveAll() {
        journalisationService.info("Récupération de tous les véhicules");
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule retrieve(Long id) {
        journalisationService.info("Récupération du véhicule id={}", id);
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule", id));
    }

    /**
     * Méthode ajouter demandée dans le TP et alignée avec l'interface ICrudService.
     * Délègue la validation et la journalisation pour respecter SRP.
     */
    public Vehicule ajouter(Vehicule vehicule) {
        vehiculeValidator.valider(vehicule);
        journalisationService.info("Ajout du véhicule : {}", vehicule.getImmatriculation());
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule add(Vehicule v) {
        return ajouter(v);
    }

    @Override
    public Vehicule modify(Vehicule v) {
        vehiculeValidator.valider(v);
        journalisationService.info("Modification du véhicule id={}", v.getIdVehicule());
        return vehiculeRepository.save(v);
    }

    @Override
    public void remove(Long id) {
        journalisationService.info("Suppression du véhicule id={}", id);
        vehiculeRepository.deleteById(id);
    }

    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }
}
