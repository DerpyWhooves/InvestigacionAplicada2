package sv.edu.udb.demofetch.dto;

import lombok.Data;
import java.util.Set;

@Data
public class EstadoDTO {
    private Long id;
    private String nombre;
    private Set<CiudadDTO> ciudades;
}
