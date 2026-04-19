package sv.edu.udb.demofetch.mapper;

import org.mapstruct.Mapper;
import sv.edu.udb.demofetch.dto.PaisDTO;
import sv.edu.udb.demofetch.entity.Pais;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaisMapper {
    PaisDTO toDTO(Pais pais);
    List<PaisDTO> toDTOList(List<Pais> paises);
}