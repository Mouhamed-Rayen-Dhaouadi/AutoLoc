package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.service.RechercheService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Atelier Keywords : expose chaque recherche pour la tester dans Swagger.
 * @RequestParam lit les valeurs après le "?" de l'URL, ex. : /recherches/vehicules/marque?marque=Kia
 * Les dates s'écrivent au format ISO : 2026-12-31.
 */
@Tag(name = "Recherches", description = "Atelier Keywords (méthodes dérivées)")
@RestController
@RequestMapping("/recherches")
@RequiredArgsConstructor
public class RechercheController {

    private final RechercheService rechercheService;

    // ---------- Partie I ----------
    @Operation(summary = "Véhicules d'une marque")
    @GetMapping("/vehicules/marque")
    public List<Vehicule> parMarque(@RequestParam String marque) {
        return rechercheService.vehiculesParMarque(marque);
    }

    @Operation(summary = "Véhicules d'une catégorie (CITADINE, BERLINE, SUV, UTILITAIRE)")
    @GetMapping("/vehicules/categorie")
    public List<Vehicule> parCategorie(@RequestParam CategorieVehicule categorie) {
        return rechercheService.vehiculesParCategorie(categorie);
    }

    @Operation(summary = "Véhicules disponibles")
    @GetMapping("/vehicules/disponibles")
    public List<Vehicule> disponibles() {
        return rechercheService.vehiculesDisponibles();
    }

    @Operation(summary = "Agences d'une ville")
    @GetMapping("/agences/ville")
    public List<Agence> agencesParVille(@RequestParam String ville) {
        return rechercheService.agencesParVille(ville);
    }

    // ---------- Partie II ----------
    @Operation(summary = "Véhicules dont la marque contient une chaîne")
    @GetMapping("/vehicules/marque-contient")
    public List<Vehicule> marqueContient(@RequestParam String chaine) {
        return rechercheService.vehiculesMarqueContient(chaine);
    }

    @Operation(summary = "Véhicules dont le modèle commence par une chaîne")
    @GetMapping("/vehicules/modele-commence")
    public List<Vehicule> modeleCommence(@RequestParam String chaine) {
        return rechercheService.vehiculesModeleCommencePar(chaine);
    }

    @Operation(summary = "Agences dont le nom se termine par une chaîne")
    @GetMapping("/agences/nom-termine")
    public List<Agence> nomTermine(@RequestParam String suffixe) {
        return rechercheService.agencesNomTerminePar(suffixe);
    }

    // ---------- Partie III ----------
    @Operation(summary = "Véhicules au tarif supérieur à (ex. 100)")
    @GetMapping("/vehicules/tarif-superieur")
    public List<Vehicule> tarifSuperieur(@RequestParam BigDecimal tarif) {
        return rechercheService.vehiculesTarifSuperieur(tarif);
    }

    @Operation(summary = "Véhicules au tarif inférieur à (ex. 50)")
    @GetMapping("/vehicules/tarif-inferieur")
    public List<Vehicule> tarifInferieur(@RequestParam BigDecimal tarif) {
        return rechercheService.vehiculesTarifInferieur(tarif);
    }

    @Operation(summary = "Véhicules au tarif supérieur ou égal à (ex. 80)")
    @GetMapping("/vehicules/tarif-superieur-egal")
    public List<Vehicule> tarifSuperieurEgal(@RequestParam BigDecimal tarif) {
        return rechercheService.vehiculesTarifSuperieurOuEgal(tarif);
    }

    // ---------- Partie IV ----------
    @Operation(summary = "Véhicules disponibles d'une marque")
    @GetMapping("/vehicules/marque-disponibles")
    public List<Vehicule> marqueDisponibles(@RequestParam String marque) {
        return rechercheService.vehiculesMarqueDisponibles(marque);
    }

    @Operation(summary = "Véhicules SUV ou BERLINE")
    @GetMapping("/vehicules/suv-ou-berline")
    public List<Vehicule> suvOuBerline() {
        return rechercheService.vehiculesSuvOuBerline();
    }

    @Operation(summary = "Véhicules d'une marque avec un tarif inférieur à (ex. 100)")
    @GetMapping("/vehicules/marque-tarif-inferieur")
    public List<Vehicule> marqueTarifInferieur(@RequestParam String marque, @RequestParam BigDecimal tarif) {
        return rechercheService.vehiculesMarqueTarifInferieur(marque, tarif);
    }

    // ---------- Partie V ----------
    @Operation(summary = "Réservations qui commencent après une date")
    @GetMapping("/reservations/debut-apres")
    public List<Reservation> debutApres(@RequestParam LocalDate date) {
        return rechercheService.reservationsDebutApres(date);
    }

    @Operation(summary = "Réservations qui finissent avant une date")
    @GetMapping("/reservations/fin-avant")
    public List<Reservation> finAvant(@RequestParam LocalDate date) {
        return rechercheService.reservationsFinAvant(date);
    }

    @Operation(summary = "Maintenances qui finissent entre deux dates")
    @GetMapping("/maintenances/fin-entre")
    public List<Maintenance> maintenancesFinEntre(@RequestParam LocalDate debut, @RequestParam LocalDate fin) {
        return rechercheService.maintenancesFinEntre(debut, fin);
    }

    // ---------- Partie VI ----------
    @Operation(summary = "Véhicules disponibles par tarif croissant")
    @GetMapping("/vehicules/disponibles-tarif-croissant")
    public List<Vehicule> disponiblesTarifCroissant() {
        return rechercheService.vehiculesDisponiblesTarifCroissant();
    }

    @Operation(summary = "Véhicules par tarif décroissant")
    @GetMapping("/vehicules/tarif-decroissant")
    public List<Vehicule> tarifDecroissant() {
        return rechercheService.vehiculesTarifDecroissant();
    }
}
