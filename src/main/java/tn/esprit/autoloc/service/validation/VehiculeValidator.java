package tn.esprit.autoloc.service.validation;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Vehicule;

/**
 * Partie B — SRP (Single Responsibility Principle)
 *
 * Cette classe a une seule responsabilité : vérifier les règles de validation
 * métier sur un Vehicule. Elle ne gère ni la persistance, ni la journalisation.
 * Si les règles de validation évoluent, seule cette classe est modifiée.
 */
@Component
public class VehiculeValidator {

    /**
     * Valide un véhicule avant ajout ou modification.
     *
     * @param vehicule le véhicule à valider
     * @throws IllegalArgumentException si le véhicule est invalide
     */
    public void valider(Vehicule vehicule) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le véhicule ne peut pas être null");
        }
        if (vehicule.getTarifJournalier() == null || vehicule.getTarifJournalier().doubleValue() <= 0) {
            throw new IllegalArgumentException("Le tarif journalier doit être strictement positif");
        }
        if (vehicule.getImmatriculation() == null || vehicule.getImmatriculation().isBlank()) {
            throw new IllegalArgumentException("L'immatriculation est obligatoire");
        }
        if (vehicule.getMarque() == null || vehicule.getMarque().isBlank()) {
            throw new IllegalArgumentException("La marque est obligatoire");
        }
        if (vehicule.getModele() == null || vehicule.getModele().isBlank()) {
            throw new IllegalArgumentException("Le modèle est obligatoire");
        }
    }
}
