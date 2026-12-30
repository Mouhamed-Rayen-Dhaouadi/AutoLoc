package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.GestionService;

/**
 * Expose les affectations / désaffectations de GestionService (séance 8).
 * PUT, car on modifie un lien entre deux objets qui existent déjà.
 */
@Tag(name = "Gestion", description = "Affectations et désaffectations")
@RestController
@RequestMapping("/gestion")
@RequiredArgsConstructor
public class GestionController {

    private final GestionService gestionService;

    @Operation(summary = "Affecter un employé à une agence")
    @PutMapping("/employes/{idEmploye}/agences/{idAgence}")
    public Employe affecterEmploye(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return gestionService.affecterEmploye(idEmploye, idAgence);
    }

    @Operation(summary = "Désaffecter un employé de son agence")
    @PutMapping("/employes/{idEmploye}/desaffecter")
    public Employe desaffecterEmploye(@PathVariable Long idEmploye) {
        return gestionService.desaffecterEmploye(idEmploye);
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("/vehicules/{idVehicule}/agences/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return gestionService.affecterVehicule(idVehicule, idAgence);
    }

    @Operation(summary = "Ajouter un équipement à un véhicule")
    @PutMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return gestionService.affecterEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @PutMapping("/vehicules/{idVehicule}/equipements/{idEquipement}/desaffecter")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return gestionService.desaffecterEquipement(idVehicule, idEquipement);
    }
}
