package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeRequestDTO;
import tn.esprit.autoloc.web.dto.EmployeResponseDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)   // set in the service
    Employe toEntity(EmployeRequestDTO dto);

    @Mapping(target = "agenceId", source = "agence.idAgence")
    EmployeResponseDTO toResponse(Employe entity);

    List<EmployeResponseDTO> toResponseList(List<Employe> entities);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    void updateEntity(EmployeRequestDTO dto, @MappingTarget Employe entity);
}
