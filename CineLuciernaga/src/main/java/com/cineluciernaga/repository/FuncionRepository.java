
package com.cineluciernaga.repository;

import com.cineluciernaga.domain.Funcion;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;

@Repository
public interface FuncionRepository extends JpaRepository<Funcion, Long> {

    @Query("""
           SELECT f FROM Funcion f
           JOIN FETCH f.pelicula p
           WHERE f.activa = true
           AND p.activa = true
           AND f.fechaHora >= CURRENT_TIMESTAMP
           AND (:fechaInicio IS NULL OR f.fechaHora >= :fechaInicio)
           AND (:fechaFin IS NULL OR f.fechaHora <= :fechaFin)
           AND (:genero IS NULL OR LOWER(p.genero) LIKE
                LOWER(CONCAT('%', :genero, '%')))
           AND (:titulo IS NULL OR LOWER(p.titulo) LIKE
                LOWER(CONCAT('%', :titulo, '%')))
           ORDER BY f.fechaHora ASC
           """)
    List<Funcion> buscarCartelera(
            @Param("fechaInicio") LocalDateTime fechaInicio,
            @Param("fechaFin") LocalDateTime fechaFin,
            @Param("genero") String genero,
            @Param("titulo") String titulo
    );

    List<Funcion> findByActivaTrue();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT f FROM Funcion f WHERE f.id = :id")
    Optional<Funcion> buscarPorIdConBloqueo(@Param("id") Long id);

}
