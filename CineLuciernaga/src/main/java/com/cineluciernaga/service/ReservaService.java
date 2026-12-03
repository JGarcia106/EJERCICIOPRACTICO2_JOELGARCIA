
package com.cineluciernaga.service;

import com.cineluciernaga.domain.Reserva;
import java.util.List;
import java.util.Optional;

public interface ReservaService {

    List<Reserva> listarReservas();

    List<Reserva> listarReservasPorUsuario(Long usuarioId);

    Optional<Reserva> buscarPorId(Long id);

    Reserva crearReserva(Long usuarioId, Long funcionId, Integer cantidad);

    void cancelarReserva(Long reservaId, Long usuarioId);

    Long contarEntradasConfirmadas(Long funcionId);

}
