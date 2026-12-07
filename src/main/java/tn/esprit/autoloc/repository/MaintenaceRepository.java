package tn.esprit.autoloc.repository;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Maintenance;

public interface MaintenaceRepository extends JpaRepository<Maintenance,Long> {

    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
}
