package tn.esprit.autoloc.service.isp;

import tn.esprit.autoloc.domain.Vehicule;

/**
 * Partie D — Situation 2 (ISP : Interface Segregation Principle)
 *
 * Contrat spécialisé uniquement pour la consultation des véhicules.
 * Un client qui a seulement besoin de lire/consulter n'est plus forcé de dépendre
 * des méthodes de modification, de suppression, de reporting ou de notification.
 */
public interface ConsultationVehicule {
    Vehicule consulter(Long id);
}
