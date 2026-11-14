package tn.esprit.autoloc.factory;

/**
 * Interface représentant un document de facture généré (Situation 1 - Factory).
 */
public interface Facture {
    String genererContenu();
    String getType();
}
