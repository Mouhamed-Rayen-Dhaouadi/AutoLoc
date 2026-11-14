package tn.esprit.autoloc.service.tarification;

/**
 * Partie C — GoF Strategy + OCP (Open/Closed Principle)
 *
 * Interface définissant le contrat commun à toutes les stratégies de tarification.
 * - Chaque implémentation encapsule UNE politique tarifaire précise.
 * - Pour ajouter une politique, on crée une nouvelle classe sans modifier le service
 *   (principe OCP : ouvert à l'extension, fermé à la modification).
 *
 * Problème résolu par Strategy :
 *   Sans ce patron, le service contiendrait un grand bloc if/else ou switch pour
 *   chaque type de tarif. Toute modification toucherait le même fichier et risquerait
 *   de régresser les politiques existantes.
 */
public interface StrategieTarification {

    /**
     * Calcule le montant total de la location.
     *
     * @param tarifJournalier tarif de base par jour (en dinars ou euros)
     * @param jours           nombre de jours de location
     * @return montant total calculé selon la politique tarifaire
     */
    double calculer(double tarifJournalier, int jours);
}
