package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.repository.*;
import tn.esprit.autoloc.scheduler.ContratEcheanceScheduler;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Tests de bout en bout sur une base H2 : requête HTTP -> contrôleur -> service -> repository -> base.
 * MockMvc simule les appels HTTP sans démarrer de vrai serveur.
 */
@SpringBootTest
@AutoConfigureMockMvc
class AutoLocIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired AgenceRepository agenceRepository;
    @Autowired VehiculeRepository vehiculeRepository;
    @Autowired ClientRepository clientRepository;
    @Autowired ReseravationRepository reservationRepository;
    @Autowired ContratEcheanceScheduler scheduler;

    private Agence creerAgence(String ville) {
        Agence a = new Agence();
        a.setNom("AutoLoc " + ville);
        a.setVille(ville);
        a.setAdresse("Centre-ville");
        return agenceRepository.save(a);
    }

    private Vehicule creerVehicule(Agence agence, String immat, StatutVehicule statut) {
        Vehicule v = new Vehicule();
        v.setImmatriculation(immat);
        v.setMarque("Kia");
        v.setModele("Picanto");
        v.setCategorie(CategorieVehicule.CITADINE);
        v.setTarifJournalier(new BigDecimal("60"));
        v.setStatut(statut);
        v.setAgence(agence);
        return vehiculeRepository.save(v);
    }

    @Test
    void dtoInvalideRenvoie400() throws Exception {
        // nom vide -> @NotBlank échoue -> @Valid -> 400 avec le champ en erreur
        mockMvc.perform(post("/employes").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nom\":\"\",\"prenom\":\"Ali\",\"role\":\"AGENT\",\"agenceId\":1}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nom").exists());
    }

    @Test
    void idInexistantRenvoie404() throws Exception {
        mockMvc.perform(get("/vehicules/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Véhicule introuvable avec l'id 999999"));
    }

    @Test
    void affecterPuisDesaffecterUnEmploye() throws Exception {
        Agence tunis = creerAgence("Tunis");
        Agence sfax = creerAgence("Sfax");

        // Création avec le DTO : 201 et la réponse contient agenceId (pas l'entité Agence)
        String json = mockMvc.perform(post("/employes").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nom\":\"Ben Ali\",\"prenom\":\"Sami\",\"role\":\"AGENT\",\"agenceId\":"
                                + tunis.getIdAgence() + "}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.agenceId").value(tunis.getIdAgence()))
                .andReturn().getResponse().getContentAsString();
        String idEmploye = json.replaceAll(".*\"idEmploye\":(\\d+).*", "$1");

        // Déjà affecté à Tunis -> règle métier -> 409
        mockMvc.perform(put("/gestion/employes/" + idEmploye + "/agences/" + sfax.getIdAgence()))
                .andExpect(status().isConflict());

        // Désaffecter, puis affecter à Sfax : la mutation fonctionne
        mockMvc.perform(put("/gestion/employes/" + idEmploye + "/desaffecter"))
                .andExpect(status().isOk());
        mockMvc.perform(put("/gestion/employes/" + idEmploye + "/agences/" + sfax.getIdAgence()))
                .andExpect(status().isOk());
        mockMvc.perform(get("/employes/" + idEmploye))
                .andExpect(jsonPath("$.agenceId").value(sfax.getIdAgence()));
    }

    @Test
    void schedulerLibereLesVehiculesEnFinDeLocation() {
        Vehicule v = creerVehicule(creerAgence("Sousse"), "TU-111", StatutVehicule.LOUE);

        Client c = new Client();
        c.setNom("Trabelsi");
        c.setPrenom("Ines");
        c.setEmail("ines@test.tn");
        c.setNumPermis("P-111");
        c.setDateInscription(LocalDate.now());
        c = clientRepository.save(c);

        Reservation r = new Reservation();
        r.setDateDebut(LocalDate.now().minusDays(5));
        r.setDateFin(LocalDate.now().minusDays(1));      // location terminée hier
        r.setStatut(StatutReservation.CONFIRMEE);
        r.setVehicule(v);
        r.setClient(c);
        r = reservationRepository.save(r);

        scheduler.libererVehiculesFinLocation();          // on lance la tâche à la main, sans attendre minuit

        assertThat(vehiculeRepository.findById(v.getIdVehicule()).orElseThrow().getStatut())
                .isEqualTo(StatutVehicule.DISPONIBLE);
        assertThat(reservationRepository.findById(r.getIdReservation()).orElseThrow().getStatut())
                .isEqualTo(StatutReservation.TERMINEE);
    }

    @Test
    void rechercheKeywordEtJpql() throws Exception {
        Agence nabeul = creerAgence("Nabeul");
        creerVehicule(nabeul, "TU-222", StatutVehicule.DISPONIBLE);

        mockMvc.perform(get("/recherches/vehicules/tarif-inferieur").param("tarif", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.immatriculation == 'TU-222')]").exists());

        mockMvc.perform(get("/vehicules/agence/" + nabeul.getIdAgence()))   // requête JPQL @Query
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}
