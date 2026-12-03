
package com.cineluciernaga.serviceimpl;

import com.cineluciernaga.domain.Funcion;
import com.cineluciernaga.domain.Reserva;
import com.cineluciernaga.domain.Usuario;
import com.cineluciernaga.repository.FuncionRepository;
import com.cineluciernaga.repository.ReservaRepository;
import com.cineluciernaga.repository.UsuarioRepository;
import com.cineluciernaga.service.ReservaService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository reservaRepository;
    private final UsuarioRepository usuarioRepository;
    private final FuncionRepository funcionRepository;

    public ReservaServiceImpl(
            ReservaRepository reservaRepository,
            UsuarioRepository usuarioRepository,
            FuncionRepository funcionRepository) {
        this.reservaRepository = reservaRepository;
        this.usuarioRepository = usuarioRepository;
        this.funcionRepository = funcionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reserva> listarReservas() {
        return reservaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reserva> listarReservasPorUsuario(Long usuarioId) {
        return reservaRepository
                .findByUsuarioIdOrderByFechaCreacionDesc(usuarioId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Reserva> buscarPorId(Long id) {
        return reservaRepository.findById(id);
    }

    @Override
    public Reserva crearReserva(
            Long usuarioId,
            Long funcionId,
            Integer cantidad) {

        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de entradas debe ser mayor que cero.");
        }

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el usuario."));

        if (!usuario.isActivo()) {
            throw new IllegalArgumentException(
                    "El usuario se encuentra desactivado.");
        }

        Funcion funcion = funcionRepository
                .buscarPorIdConBloqueo(funcionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró la función."));

        if (!funcion.isActiva() || !funcion.getPelicula().isActiva()) {
            throw new IllegalArgumentException(
                    "La función o película no está disponible.");
        }

        if (!funcion.getFechaHora().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "No se pueden reservar funciones que ya comenzaron.");
        }

        Long entradasReservadas =
                reservaRepository.contarEntradasConfirmadas(funcionId);

        if (entradasReservadas + cantidad > funcion.getCapacidad()) {
            throw new IllegalArgumentException(
                    "No hay suficientes espacios disponibles.");
        }

        Reserva reserva = new Reserva();
        reserva.setUsuario(usuario);
        reserva.setFuncion(funcion);
        reserva.setCantidad(cantidad);
        reserva.setEstado("CONFIRMADA");

        return reservaRepository.save(reserva);
    }

    @Override
    public void cancelarReserva(Long reservaId, Long usuarioId) {

        Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró la reserva."));

        if (!reserva.getUsuario().getId().equals(usuarioId)) {
            throw new IllegalArgumentException(
                    "No tienes permiso para cancelar esta reserva.");
        }

        if (!"CONFIRMADA".equals(reserva.getEstado())) {
            throw new IllegalArgumentException(
                    "La reserva ya se encuentra cancelada.");
        }

        if (!reserva.getFuncion().getFechaHora()
                .isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "No se puede cancelar una reserva después de iniciar la función.");
        }

        reserva.setEstado("CANCELADA");
        reservaRepository.save(reserva);
    }

    @Override
    @Transactional(readOnly = true)
    public Long contarEntradasConfirmadas(Long funcionId) {
        return reservaRepository.contarEntradasConfirmadas(funcionId);
    }
}
