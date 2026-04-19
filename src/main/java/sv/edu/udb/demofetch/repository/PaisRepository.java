package sv.edu.udb.demofetch.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sv.edu.udb.demofetch.entity.Pais;

import java.util.List;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Long> {

    // Metodo 1: El problema (Por defecto)
    // Spring solo trae el País. Si luego pides los estados, hará N consultas.
    List<Pais> findAll();

    // Metodo 2: La Solución con Entity Graph
    // Le indicamos a Hibernate la ruta exacta de las relaciones que debe cargar (EAGER temporalmente)
    @EntityGraph(attributePaths = {"estados.ciudades.habitantes"})
    @Query("SELECT p FROM Pais p")
    List<Pais> findAllConJerarquiaCompleta();
}
