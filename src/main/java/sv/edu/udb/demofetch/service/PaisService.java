package sv.edu.udb.demofetch.service;

import lombok.RequiredArgsConstructor;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sv.edu.udb.demofetch.dto.PaisDTO;
import sv.edu.udb.demofetch.entity.Pais;
import sv.edu.udb.demofetch.mapper.PaisMapper;
import sv.edu.udb.demofetch.repository.PaisRepository;

@Service
@RequiredArgsConstructor
public class PaisService {

    private final PaisRepository paisRepository;
    private final PaisMapper paisMapper;

    // Demostración del Problema N+1
    @Transactional(readOnly = true)
    public List<PaisDTO> obtenerPaisesConProblemaN1() {
        // 1 Consulta para Paises
        List<Pais> paises = paisRepository.findAll();

        // Al mapear a DTO, MapStruct intentará acceder a pais.getEstados().
        // Como es LAZY, Hibernate lanzará una nueva consulta SQL por CADA país,
        // luego por CADA estado, y así sucesivamente (N+1).
        return paisMapper.toDTOList(paises);
    }

    // Demostración de la Solución
    @Transactional(readOnly = true)
    public List<PaisDTO> obtenerPaisesOptimizado() {
        // 1 SOLA CONSULTA con múltiples JOINs gracias al EntityGraph
        List<Pais> paises = paisRepository.findAllConJerarquiaCompleta();

        // MapStruct mapea en memoria, no hay más consultas SQL.
        return paisMapper.toDTOList(paises);
    }
}
