package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.EmployeService;
import tn.esprit.autoloc.web.dto.EmployeRequestDTO;
import tn.esprit.autoloc.web.dto.EmployeResponseDTO;

import java.util.List;

/**
 * Le contrôleur ne manipule que des DTO : l'entité Employe n'est jamais exposée.
 * @Valid déclenche les contraintes de EmployeRequestDTO (@NotBlank, @Size, @NotNull).
 * Si une contrainte échoue : 400, géré par GlobalExceptionHandler.
 */
@Tag(name = "Employes", description = "Gestion des employes")
@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final EmployeService employeService;

    @Operation(summary = "Lister les employes", description = "Retourne tous les employes")
    @GetMapping
    public List<EmployeResponseDTO> getAll() {
        return employeService.retrieveAllDto();
    }

    @Operation(summary = "Retourner un employe", description = "Retourne un employe par id")
    @GetMapping("/{id}")
    public EmployeResponseDTO getOne(@PathVariable Long id) {
        return employeService.retrieveDto(id);
    }

    @Operation(summary = "Ajouter un employe", description = "Ajoute un employe (données validées)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201 Created au lieu de 200
    public EmployeResponseDTO create(@Valid @RequestBody EmployeRequestDTO dto) {
        return employeService.addDto(dto);
    }

    @Operation(summary = "Modifier un employe", description = "Modifie un employe (données validées)")
    @PutMapping("/{id}")
    public EmployeResponseDTO update(@PathVariable Long id, @Valid @RequestBody EmployeRequestDTO dto) {
        return employeService.modifyDto(id, dto);
    }

    @Operation(summary = "Supprimer un employe", description = "Supprime un employe")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204 : supprimé, rien à renvoyer
    public void delete(@PathVariable Long id) {
        employeService.remove(id);
    }
}
