package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;
import tn.esprit.autoloc.web.dto.EmployeRequestDTO;
import tn.esprit.autoloc.web.dto.EmployeResponseDTO;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeService implements ICrudService<Employe, Long> {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    private final EmployeMapper employeMapper; // MapStruct génère l'implémentation à la compilation

    // ---------- CRUD sur l'entité (contrat ICrudService) ----------

    @Override
    public List<Employe> retrieveAll() {
        return employeRepository.findAll();
    }

    @Override
    public Employe retrieve(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employé", id));
    }

    @Override
    public Employe add(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public Employe modify(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        retrieve(id); // lance une 404 si l'employé n'existe pas
        employeRepository.deleteById(id);
    }

    // ---------- Version DTO, utilisée par le contrôleur ----------

    public List<EmployeResponseDTO> retrieveAllDto() {
        return employeMapper.toResponseList(retrieveAll());
    }

    public EmployeResponseDTO retrieveDto(Long id) {
        return employeMapper.toResponse(retrieve(id));
    }

    public EmployeResponseDTO addDto(EmployeRequestDTO dto) {
        Employe e = employeMapper.toEntity(dto);          // DTO -> entité (sans id ni agence)
        e.setAgence(trouverAgence(dto.getAgenceId()));    // l'agence vient de son id
        return employeMapper.toResponse(employeRepository.save(e)); // entité -> DTO de réponse
    }

    public EmployeResponseDTO modifyDto(Long id, EmployeRequestDTO dto) {
        Employe e = retrieve(id);
        employeMapper.updateEntity(dto, e);               // copie nom, prénom et rôle dans l'entité existante
        e.setAgence(trouverAgence(dto.getAgenceId()));
        return employeMapper.toResponse(employeRepository.save(e));
    }

    private Agence trouverAgence(Long idAgence) {
        return agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
    }
}
