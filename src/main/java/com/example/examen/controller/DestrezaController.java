package com.example.examen.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.examen.entity.Destreza;
import com.example.examen.service.DestrezaService;

import jakarta.validation.Valid;



@Controller
@RequestMapping("/destrezas")
public class DestrezaController {


    @Autowired
    private DestrezaService destrezaService;

  
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("destrezas", destrezaService.listarTodos());
        return "destrezas/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("Destreza", new Destreza());
        return "destrezas/form";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute("destreza") Destreza destreza,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "destrezas/form";
        }
        
      
        boolean esNuevo = destreza.getId() == null;
        destrezaService.guardar(destreza);
        

        if (esNuevo) {
            redirectAttributes.addFlashAttribute("mensajeExito",
                "Destreza con '" + destreza.getHabitante() + "' creado correctamente.");
        } else {
            redirectAttributes.addFlashAttribute("mensajeExito",
                "Destreza con '" + destreza.getHabitante() + "' actualizado correctamente.");
        }
        
        return "redirect:/destrezas";
    }


   
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Destreza destreza = destrezaService.buscarPorId(id);
        String nombreHabitante = destreza.getHabitante();
        destrezaService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensajeExito",
            "Destreza '" + nombreHabitante + "' eliminado correctamente.");
        return "redirect:/destreza";
    }
}
