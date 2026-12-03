
package com.cineluciernaga.controllers;

import com.cineluciernaga.domain.Rol;
import com.cineluciernaga.domain.Usuario;
import com.cineluciernaga.repository.RolRepository;
import com.cineluciernaga.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/usuarios")
public class AdminUsuarioController {

    private final UsuarioService usuarioService;
    private final RolRepository rolRepository;

    public AdminUsuarioController(
            UsuarioService usuarioService,
            RolRepository rolRepository) {
        this.usuarioService = usuarioService;
        this.rolRepository = rolRepository;
    }

    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios",
                usuarioService.listarUsuarios());
        return "admin/usuarios/listado";
    }

    @GetMapping("/nuevo")
    public String nuevoUsuario(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", rolRepository.findAll());
        return "admin/usuarios/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editarUsuario(
            @PathVariable Long id,
            Model model) {

        Usuario usuario = usuarioService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el usuario."));

        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolRepository.findAll());

        return "admin/usuarios/formulario";
    }

    @PostMapping("/guardar")
    public String guardarUsuario(
            @ModelAttribute Usuario usuario,
            RedirectAttributes redirectAttributes) {

        usuarioService.guardarUsuario(usuario);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "El usuario se guardó correctamente.");

        return "redirect:/admin/usuarios";
    }

    @PostMapping("/desactivar/{id}")
    public String desactivarUsuario(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        usuarioService.desactivarUsuario(id);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "El usuario fue desactivado.");

        return "redirect:/admin/usuarios";
    }
}
