package tn.esprit.autoloc.service.tarification;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.Map;

/**
 * Partie C — Utilisation du patron Strategy via l'injection Spring
 *
 * Spring injecte automatiquement une Map<String, StrategieTarification> dont :
 *   - la clé  = le nom du bean Spring (défini dans @Component("..."))
 *   - la valeur = l'instance de la stratégie correspondante
 *
 * Avantage (OCP) : pour ajouter une politique tarifaire, il suffit de créer
 * une nouvelle classe annotée @Component sans toucher à ce service.
 *
 * Réponse à la question 4 : si le type demandé n'existe pas dans la Map,
 * le service lève une IllegalArgumentException explicite plutôt que de
 * retourner null, ce qui évite un NullPointerException silencieux.
 */
@Service
@RequiredArgsConstructor
public class TarificationService {

    /**
     * Spring peuple cette Map avec tous les beans qui implémentent
     * StrategieTarification. La clé est le nom du bean (@Component("...")).
     */
    private final Map<String, StrategieTarification> strategies;

    /**
     * Calcule le tarif d'une location selon la politique demandée.
     *
     * @param vehicule     le véhicule loué
     * @param jours        durée de la location en jours
     * @param typeStrategie clé de la stratégie : "standard", "weekend",
     *                      "longueDuree" ou "entreprise"
     * @return montant total calculé
     * @throws IllegalArgumentException si le type de stratégie est inconnu
     */
    public double calculerTarif(Vehicule vehicule, int jours, String typeStrategie) {
        StrategieTarification strategie = strategies.get(typeStrategie);

        if (strategie == null) {
            throw new IllegalArgumentException(
                "Type de tarification inconnu : '" + typeStrategie
                + "'. Types disponibles : " + strategies.keySet()
            );
        }

        return strategie.calculer(vehicule.getTarifJournalier().doubleValue(), jours);
    }
}
