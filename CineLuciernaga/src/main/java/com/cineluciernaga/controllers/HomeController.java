
package com.cineluciernaga.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/inicio")
    public String mostrarInicio() {
        return "index";
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @GetMapping("/contacto")
    public String mostrarContacto() {
        return "contacto";
    }

    @PostMapping("/contacto")
    public String procesarContacto(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam String mensaje,
            RedirectAttributes redirectAttributes) {

        if (nombre.isBlank() || email.isBlank() || mensaje.isBlank()) {
            redirectAttributes.addFlashAttribute(
                    "error", "Todos los campos son obligatorios.");
            return "redirect:/contacto";
        }

        redirectAttributes.addFlashAttribute(
                "mensaje", "Gracias por contactarnos, " + nombre
                + ". Hemos recibido tu mensaje.");

        return "redirect:/contacto";
    }
}
