package com.example.examen.restcontroller;

import com.example.examen.entity.Destreza;
import com.example.examen.service.DestrezaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destrezas")
public class DestrezaRestController {

    @Autowired
    private DestrezaService destrezaService;

    @GetMapping
    public List<Destreza> listarTodas() {
        return destrezaService.listarTodos();
    }

    @PostMapping
    public Destreza crear(@RequestBody Destreza destreza) {
        return destrezaService.guardar(destreza);
    }
}