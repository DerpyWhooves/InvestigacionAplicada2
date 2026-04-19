package sv.edu.udb.demofetch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import sv.edu.udb.demofetch.entity.Pais;
import sv.edu.udb.demofetch.repository.PaisRepository;

@SpringBootApplication
public class DemofetchApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemofetchApplication.class, args);
    }

    @Bean
    public CommandLineRunner poblarDatos(PaisRepository paisRepository) {
        return args -> {
            Pais elSalvador = new Pais();
            elSalvador.setNombre("El Salvador");
            paisRepository.save(elSalvador);
            System.out.println("---- DATOS DE PRUEBA CARGADOS ----");
        };
    }
}
