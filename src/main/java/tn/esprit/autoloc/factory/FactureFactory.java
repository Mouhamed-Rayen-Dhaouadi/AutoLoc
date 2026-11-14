package tn.esprit.autoloc.factory;

import org.springframework.stereotype.Component;

/**
 * Partie D — Situation 1 : Pattern Factory (Fabrique simple)
 *
 * Résout le couplage direct entre le client et l'instanciation des classes concrètes FacturePdf ou FactureExcel.
 * Centralise la logique de création et permet d'ajouter de nouveaux formats (CSV, HTML...) sans modifier le code client.
 */
@Component
public class FactureFactory {

    public Facture creerFacture(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Le type de facture ne peut pas être null");
        }

        return switch (type.trim().toUpperCase()) {
            case "PDF" -> new FacturePdf();
            case "EXCEL", "XLSX" -> new FactureExcel();
            default -> throw new IllegalArgumentException("Type de facture non supporté : " + type);
        };
    }
}
