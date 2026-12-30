package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Contrat;

import java.time.LocalDate;
import java.util.List;

public interface ContratRepository extends JpaRepository<Contrat,Long> {

    // Scheduler : contrats valides dont la réservation se termine entre deux dates
    // "Reservation_DateFin" = on suit la relation reservation, puis son attribut dateFin
    List<Contrat> findByValideTrueAndReservation_DateFinBetween(LocalDate debut, LocalDate fin);
}
