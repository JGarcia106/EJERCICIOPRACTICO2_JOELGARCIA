
package com.cineluciernaga.controllers;

import com.cineluciernaga.domain.Funcion;
import com.cineluciernaga.service.FuncionService;
import com.cineluciernaga.service.PeliculaService;
import java.time.LocalDateTime;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/funciones")
public class AdminFuncionController {

    private final FuncionService funcionService;
    private final PeliculaService peliculaService;

    public AdminFuncionController(
            FuncionService funcionService,
            PeliculaService peliculaService) {
        this.funcionService = funcionService;
        this.peliculaService = peliculaService;
    }

    @GetMapping
    public String listarFunciones(Model model) {
        model.addAttribute("funciones",
                funcionService.listarFunciones());
        return "admin/funciones/listado";
    }

    @GetMapping("/nuevo")
    public String nuevaFuncion(Model model) {
        model.addAttribute("funcion", new Funcion());
        model.addAttribute("peliculas",
                peliculaService.listarPeliculasActivas());
        return "admin/funciones/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editarFuncion(
            @PathVariable Long id,
            Model model) {

        Funcion funcion = funcionService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró la función."));

        model.addAttribute("funcion", funcion);
        model.addAttribute("peliculas",
                peliculaService.listarPeliculasActivas());

        return "admin/funciones/formulario";
    }

    @PostMapping("/guardar")
    public String guardarFuncion(
            @ModelAttribute Funcion funcion,
            RedirectAttributes redirectAttributes) {

        funcionService.guardarFuncion(funcion);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "La función se guardó correctamente.");

        return "redirect:/admin/funciones";
    }

    @PostMapping("/desactivar/{id}")
    public String desactivarFuncion(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        funcionService.desactivarFuncion(id);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "La función fue desactivada.");

        return "redirect:/admin/funciones";
    }
}
