package com.saborgourmet.restaurant.config;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception e, Model model, RedirectAttributes redirectAttributes) {
        String errorMessage = "Ocurrió un error inesperado. Por favor, intente nuevamente.";

        // Log the error
        System.err.println("Error: " + e.getMessage());
        e.printStackTrace();

        redirectAttributes.addFlashAttribute("error", errorMessage);
        return "redirect:/";
    }

    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public String handleDataIntegrityViolation(Exception e, RedirectAttributes redirectAttributes) {
        String errorMessage = "No se puede realizar la operación debido a restricciones de integridad de datos.";

        if (e.getMessage().contains("DNI")) {
            errorMessage = "El DNI ya está registrado en el sistema.";
        }

        redirectAttributes.addFlashAttribute("error", errorMessage);
        return "redirect:/clientes";
    }
}