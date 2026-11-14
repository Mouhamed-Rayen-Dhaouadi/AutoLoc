package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;

/**
 * Partie C — Strategy : politique tarifaire WEEK-END
 *
 * Formule : tarifJournalier × jours × 0.90  (réduction de 10 %).
 * Isoler cette formule dans sa propre classe garantit qu'elle n'interfère pas
 * avec les autres politiques et peut évoluer indépendamment (OCP).
 */
@Component("weekend")
public class TarificationWeekend implements StrategieTarification {

    private static final double REDUCTION_WEEKEND = 0.90;

    @Override
    public double calculer(double tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être strictement positif");
        }
        return tarifJournalier * jours * REDUCTION_WEEKEND;
    }
}
