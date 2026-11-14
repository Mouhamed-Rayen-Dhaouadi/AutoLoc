package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;

/**
 * Partie C — Étape 4 : nouvelle politique tarifaire ENTREPRISE
 *
 * Formule : tarifJournalier × jours × 0.85  (réduction de 15 %).
 *
 * Cette classe a été ajoutée SANS modifier TarificationService ni les autres
 * stratégies existantes : c'est exactement ce que garantit le principe OCP.
 * Il suffisait de créer un nouveau bean Spring nommé "entreprise" ; la Map
 * injectée dans TarificationService le découvre automatiquement au démarrage.
 */
@Component("entreprise")
public class TarificationEntreprise implements StrategieTarification {

    private static final double REDUCTION_ENTREPRISE = 0.85;

    @Override
    public double calculer(double tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être strictement positif");
        }
        return tarifJournalier * jours * REDUCTION_ENTREPRISE;
    }
}
