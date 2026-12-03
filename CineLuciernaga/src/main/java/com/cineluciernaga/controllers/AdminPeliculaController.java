
package com.cineluciernaga.controllers;

import com.cineluciernaga.domain.Pelicula;
import com.cineluciernaga.service.PeliculaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/peliculas")
public class AdminPeliculaController {

    private final PeliculaService peliculaService;

    public AdminPeliculaController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    @GetMapping
    public String listarPeliculas(Model model) {
        model.addAttribute("peliculas",
                peliculaService.listarPeliculas());
        return "admin/peliculas/listado";
    }

    @GetMapping("/nuevo")
    public String nuevaPelicula(Model model) {
        model.addAttribute("pelicula", new Pelicula());
        return "admin/peliculas/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editarPelicula(
            @PathVariable Long id,
            Model model) {

        Pelicula pelicula = peliculaService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró la película."));

        model.addAttribute("pelicula", pelicula);
        return "admin/peliculas/formulario";
    }

    @PostMapping("/guardar")
    public String guardarPelicula(
            @ModelAttribute Pelicula pelicula,
            RedirectAttributes redirectAttributes) {

        peliculaService.guardarPelicula(pelicula);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "La película se guardó correctamente.");

        return "redirect:/admin/peliculas";
    }

    @PostMapping("/desactivar/{id}")
    public String desactivarPelicula(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        peliculaService.desactivarPelicula(id);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "La película fue desactivada.");

        return "redirect:/admin/peliculas";
    }
}
