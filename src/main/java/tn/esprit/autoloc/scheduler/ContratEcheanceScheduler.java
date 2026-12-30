package tn.esprit.autoloc.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.repository.ReseravationRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Tâches planifiées d'AutoLoc (étude de cas, module "Tâches planifiées").
 * Elles s'exécutent toutes seules : personne n'appelle ces méthodes.
 * Il faut @EnableScheduling sur la classe principale pour que @Scheduled marche.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ContratEcheanceScheduler {

    private static final int JOURS_ALERTE = 2; // on prévient 2 jours avant la fin du contrat

    private final ReseravationRepository reservationRepository;
    private final ContratRepository contratRepository;

    /**
     * Libère les véhicules en fin de location.
     * Cron (6 champs) : seconde minute heure jour mois jourSemaine -> "0 0 0 * * *" = tous les jours à minuit.
     */
    @Scheduled(cron = "0 0 0 * * *")
    @Transactional // ouvre une session Hibernate : nécessaire pour charger le véhicule (LAZY) et sauvegarder les changements
    public void libererVehiculesFinLocation() {
        List<Reservation> terminees = reservationRepository
                .findByStatutAndDateFinBefore(StatutReservation.CONFIRMEE, LocalDate.now());

        for (Reservation r : terminees) {
            r.setStatut(StatutReservation.TERMINEE);                 // la location est finie
            r.getVehicule().setStatut(StatutVehicule.DISPONIBLE);    // le véhicule peut être reloué
        }
        // Pas de save() : grâce à @Transactional, Hibernate enregistre seul les objets modifiés (dirty checking)
        log.info("[SCHEDULER] {} véhicule(s) libéré(s)", terminees.size());
    }

    /**
     * Alerte sur les contrats qui arrivent à échéance.
     * "0 0 8 * * *" = tous les jours à 8h00.
     */
    @Scheduled(cron = "0 0 8 * * *")
    @Transactional(readOnly = true) // lecture seule : on ne modifie rien
    public void alerterContratsEcheance() {
        LocalDate aujourdhui = LocalDate.now();
        List<Contrat> contrats = contratRepository
                .findByValideTrueAndReservation_DateFinBetween(aujourdhui, aujourdhui.plusDays(JOURS_ALERTE));

        for (Contrat c : contrats) {
            log.warn("[ALERTE] Le contrat {} se termine le {} (client : {})",
                    c.getIdContrat(),
                    c.getReservation().getDateFin(),
                    c.getReservation().getClient().getEmail());
        }
    }
}
