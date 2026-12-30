package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

@Service
@RequiredArgsConstructor
public class GestionService {

    private final AgenceRepository agenceRepo;
    private final EmployeRepository employeRepo;
    private final VehiculeRepository vehiculeRepo;
    private final EquipementRepository equipementRepo;

    // ---------- Scénario 1 : mutation d'un agent vers Tunis ----------

    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe e = employeRepo.findById(idEmploye)
                .orElseThrow(() -> new ResourceNotFoundException("Employé", idEmploye));
        e.setAgence(null);
        return employeRepo.save(e);
    }

    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe e = employeRepo.findById(idEmploye)
                .orElseThrow(() -> new ResourceNotFoundException("Employé", idEmploye));
        Agence a = agenceRepo.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));

        // Règle métier : une seule agence à la fois
        if (e.getAgence() != null) {
            throw new IllegalStateException(
                    "L'employé est déjà affecté à l'agence " + e.getAgence().getVille()
                            + ". Il faut d'abord le désaffecter.");
        }
        e.setAgence(a);
        return employeRepo.save(e);
    }

    // ---------- Scénario 2 : véhicule neuf -> agence de Sfax ----------

    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule v = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule", idVehicule));
        Agence a = agenceRepo.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
        v.setAgence(a);
        return vehiculeRepo.save(v);
    }

    // ---------- Scénario 3 : siège bébé ----------

    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule", idVehicule));
        Equipement eq = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Équipement", idEquipement));

        v.getEquipements().add(eq);   // Set : pas de doublon
        eq.getVehicules().add(v);     // cohérence côté inverse
        return vehiculeRepo.save(v);
    }

    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule", idVehicule));
        Equipement eq = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Équipement", idEquipement));

        v.getEquipements().remove(eq);
        eq.getVehicules().remove(v);
        return vehiculeRepo.save(v);
    }
}
