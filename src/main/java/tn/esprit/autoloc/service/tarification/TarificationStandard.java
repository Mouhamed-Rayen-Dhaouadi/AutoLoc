package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;

/**
 * Partie C — Strategy : politique tarifaire STANDARD
 *
 * Formule : tarifJournalier × jours (aucune réduction).
 * Chaque stratégie est un bean Spring nommé d'après son type.
 * Le nom du bean ("tarificationStandard") est utilisé comme clé dans la Map
 * injectée dans TarificationService.
 */
@Component("standard")
public class TarificationStandard implements StrategieTarification {

    @Override
    public double calculer(double tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être strictement positif");
        }
        return tarifJournalier * jours;
    }
}
