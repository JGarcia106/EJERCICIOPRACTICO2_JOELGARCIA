
package com.cineluciernaga.repository;

import com.cineluciernaga.domain.Pelicula;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {

    List<Pelicula> findByActivaTrue();

    List<Pelicula> findByGeneroContainingIgnoreCaseAndActivaTrue(String genero);

    @Query("""
           SELECT p FROM Pelicula p
           WHERE p.activa = true
           AND LOWER(p.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))
           """)
    List<Pelicula> buscarPorTitulo(@Param("titulo") String titulo);

}
