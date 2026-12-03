
package com.cineluciernaga.repository;

import com.cineluciernaga.domain.Reserva;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findByUsuarioIdOrderByFechaCreacionDesc(Long usuarioId);

    @Query("""
           SELECT COALESCE(SUM(r.cantidad), 0)
           FROM Reserva r
           WHERE r.funcion.id = :funcionId
           AND r.estado = 'CONFIRMADA'
           """)
    Long contarEntradasConfirmadas(
            @Param("funcionId") Long funcionId
    );

    List<Reserva> findByUsuarioIdAndEstado(
            Long usuarioId, String estado
    );

}
