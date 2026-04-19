package sv.edu.udb.demofetch.dto;

import lombok.Data;
import java.util.Set;

@Data
public class PaisDTO {
    private Long id;
    private String nombre;
    private Set<EstadoDTO> estados;
}