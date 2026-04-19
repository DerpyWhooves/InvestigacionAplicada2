package sv.edu.udb.demofetch.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sv.edu.udb.demofetch.dto.PaisDTO;
import sv.edu.udb.demofetch.service.PaisService;

import java.util.List;

@RestController
@RequestMapping("/api/paises")
@RequiredArgsConstructor
public class PaisController {

    private final PaisService paisService;

    // Endpoint con el problema
    @GetMapping("/con-problema")
    public List<PaisDTO> obtenerConProblema() {
        return paisService.obtenerPaisesConProblemaN1();
    }

    // Endpoint optimizado
    @GetMapping("/optimizado")
    public List<PaisDTO> obtenerOptimizado() {
        return paisService.obtenerPaisesOptimizado();
    }
}
