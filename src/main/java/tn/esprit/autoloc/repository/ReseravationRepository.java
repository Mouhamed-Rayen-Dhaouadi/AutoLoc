package tn.esprit.autoloc.repository;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Reservation;

public interface ReseravationRepository extends JpaRepository<Reservation,Long> {

    List<Reservation> findByDateDebutAfter(LocalDate date);
    List<Reservation> findByDateFinBefore(LocalDate date);
    List<Reservation> findByClient_IdClient(Long idClient);

    @Query("SELECT r.client.idClient, COUNT(r) FROM Reservation r GROUP BY r.client.idClient")
    List<Object[]> countReservationsByClient();
}
