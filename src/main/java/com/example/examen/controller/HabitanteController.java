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

import com.example.examen.entity.Habitante;
import com.example.examen.service.HabitanteService;

import jakarta.validation.Valid;



@Controller
@RequestMapping("/habitantes")
public class HabitanteController {


    @Autowired
    private HabitanteService habitanteService;

  
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("habitantes", habitanteService.listarTodos());
        return "habitantes/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("Habitante", new Habitante());
        return "habitantes/form";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute("habitante") Habitante habitante,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "habitantes/form";
        }
        
      
        boolean esNuevo = habitante.getId() == null;
        habitanteService.guardar(habitante);
        

        if (esNuevo) {
            redirectAttributes.addFlashAttribute("mensajeExito",
                "Habitante '" + habitante.getNombre() + "' creado correctamente.");
        } else {
            redirectAttributes.addFlashAttribute("mensajeExito",
                "Habitante '" + habitante.getNombre() + "' actualizado correctamente.");
        }
        
        return "redirect:/habitantes";
    }


   
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Habitante habitante = habitanteService.buscarPorId(id);
        String nombreHabitante = habitante.getNombre();
        habitanteService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensajeExito",
            "Habitante '" + nombreHabitante + "' eliminado correctamente.");
        return "redirect:/habitantes";
    }
}
