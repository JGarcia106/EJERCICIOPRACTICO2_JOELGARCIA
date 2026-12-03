
package com.cineluciernaga.controllers;

import com.cineluciernaga.domain.Usuario;
import com.cineluciernaga.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegistroController {

    private final UsuarioService usuarioService;

    public RegistroController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro/guardar")
    public String registrarUsuario(
            @ModelAttribute("usuario") Usuario usuario,
            RedirectAttributes redirectAttributes) {

        try {
            usuarioService.registrarUsuario(usuario);

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "Tu cuenta fue registrada correctamente.");

            return "redirect:/login";

        } catch (IllegalArgumentException | IllegalStateException ex) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    ex.getMessage());

            return "redirect:/registro";
        }
    }
}
