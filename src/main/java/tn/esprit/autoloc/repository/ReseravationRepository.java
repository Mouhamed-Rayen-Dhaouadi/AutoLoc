package tn.esprit.autoloc.repository;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;

public interface ReseravationRepository extends JpaRepository<Reservation,Long> {

    List<Reservation> findByDateDebutAfter(LocalDate date);
    List<Reservation> findByDateFinBefore(LocalDate date);
    // Atelier JPQL : réservations effectuées par un client
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    // Scheduler : réservations d'un statut donné dont la date de fin est déjà passée
    List<Reservation> findByStatutAndDateFinBefore(StatutReservation statut, LocalDate date);

    @Query("SELECT r.client.idClient, COUNT(r) FROM Reservation r GROUP BY r.client.idClient")
    List<Object[]> countReservationsByClient();
}
