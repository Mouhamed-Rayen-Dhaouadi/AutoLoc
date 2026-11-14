package tn.esprit.autoloc.web.controller.tarification;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.VehiculeService;
import tn.esprit.autoloc.service.tarification.TarificationService;

@Tag(name = "Tarification", description = "Calcul de tarif avec patron Strategy")
@RestController
@RequestMapping("/tarifications")
@RequiredArgsConstructor
public class TarificationController {

    private final VehiculeService vehiculeService;
    private final TarificationService tarificationService;

    @Operation(summary = "Calculer le tarif d'une location", description = "Applique la stratégie tarifaire demandée (standard, weekend, longueDuree, entreprise)")
    @GetMapping("/calculer/{vehiculeId}")
    public double calculerPrix(
            @PathVariable Long vehiculeId,
            @RequestParam int jours,
            @RequestParam(defaultValue = "standard") String typeTarif) {
        Vehicule vehicule = vehiculeService.retrieve(vehiculeId);
        return tarificationService.calculerTarif(vehicule, jours, typeTarif);
    }
}
