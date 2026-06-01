package com.example.examen.restcontroller;

import com.example.examen.entity.Habitante;
import com.example.examen.service.HabitanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habitantes")
public class HabitanteRestController {

    @Autowired
    private HabitanteService habitanteService;

    @GetMapping
    public List<Habitante> listarTodos() {
        return habitanteService.listarTodos();
    }

    @PostMapping
    public Habitante crear(@RequestBody Habitante habitante) {
        return habitanteService.guardar(habitante);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Habitante> actualizar(@PathVariable Long id, @RequestBody Habitante habitanteActualizado) {
        Habitante habitanteExistente = habitanteService.buscarPorId(id);
        
        if (habitanteExistente != null) {
            habitanteActualizado.setId(id);
            return ResponseEntity.ok(habitanteService.guardar(habitanteActualizado));
        }
        
        return ResponseEntity.notFound().build();
    }
}