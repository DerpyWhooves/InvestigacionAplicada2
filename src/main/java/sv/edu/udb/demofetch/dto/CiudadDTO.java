package sv.edu.udb.demofetch.dto;

import lombok.Data;
import java.util.Set;

@Data
public class CiudadDTO {
    private Long id;
    private String nombre;
    private Set<HabitanteDTO> habitantes;
}
