package tn.esprit.autoloc.web.exception;

public class VehiculeIntrouvableException extends RuntimeException {
    public VehiculeIntrouvableException(Long id) {
        super("Véhicule introuvable : " + id);
    }
}
