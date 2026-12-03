
package com.cineluciernaga.controllers;

import com.cineluciernaga.domain.Usuario;
import com.cineluciernaga.service.ReservaService;
import com.cineluciernaga.service.UsuarioService;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reserva")
public class ReservaController {

    private final ReservaService reservaService;
    private final UsuarioService usuarioService;

    public ReservaController(
            ReservaService reservaService,
            UsuarioService usuarioService) {
        this.reservaService = reservaService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/mis-reservas")
    public String misReservas(
            Principal principal,
            Model model) {

        Usuario usuario = usuarioService
                .buscarPorEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el usuario."));

        model.addAttribute(
                "reservas",
                reservaService.listarReservasPorUsuario(usuario.getId())
        );

        return "reserva/mis-reservas";
    }

    @PostMapping("/crear")
    public String crearReserva(
            @RequestParam Long funcionId,
            @RequestParam Integer cantidad,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        try {
            Usuario usuario = usuarioService
                    .buscarPorEmail(principal.getName())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "No se encontró el usuario."));

            reservaService.crearReserva(
                    usuario.getId(),
                    funcionId,
                    cantidad
            );

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "La reserva fue creada correctamente.");

        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    ex.getMessage());
        }

        return "redirect:/reserva/mis-reservas";
    }

    @PostMapping("/cancelar/{id}")
    public String cancelarReserva(
            @PathVariable Long id,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        try {
            Usuario usuario = usuarioService
                    .buscarPorEmail(principal.getName())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "No se encontró el usuario."));

            reservaService.cancelarReserva(id, usuario.getId());

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "La reserva fue cancelada correctamente.");

        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    ex.getMessage());
        }

        return "redirect:/reserva/mis-reservas";
    }
}
