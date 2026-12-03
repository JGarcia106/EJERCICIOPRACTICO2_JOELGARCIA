
package com.cineluciernaga.controllers;

import com.cineluciernaga.service.FuncionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/cartelera")
public class PeliculaController {

    private final FuncionService funcionService;

    public PeliculaController(FuncionService funcionService) {
        this.funcionService = funcionService;
    }

    @GetMapping
    public String mostrarCartelera(
            @RequestParam(required = false) String fechaInicio,
            @RequestParam(required = false) String fechaFin,
            @RequestParam(required = false) String genero,
            @RequestParam(required = false) String titulo,
            Model model) {

        java.time.LocalDateTime inicio = null;
        java.time.LocalDateTime fin = null;

        if (fechaInicio != null && !fechaInicio.isBlank()) {
            inicio = java.time.LocalDate.parse(fechaInicio)
                    .atStartOfDay();
        }

        if (fechaFin != null && !fechaFin.isBlank()) {
            fin = java.time.LocalDate.parse(fechaFin)
                    .atTime(23, 59, 59);
        }

        model.addAttribute(
                "funciones",
                funcionService.buscarCartelera(
                        inicio,
                        fin,
                        genero,
                        titulo
                )
        );

        model.addAttribute("fechaInicio", fechaInicio);
        model.addAttribute("fechaFin", fechaFin);
        model.addAttribute("genero", genero);
        model.addAttribute("titulo", titulo);

        return "cartelera";
    }
}
