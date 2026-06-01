package com.example.examen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.examen.entity.Habitante;
import com.example.examen.repository.HabitanteRepository;


@Service
public class HabitanteService {

    @Autowired
    private HabitanteRepository habitanteRepository;

    
    public List<Habitante> listarTodos() {
        return habitanteRepository.findAll();
    }

   
    public Habitante buscarPorId(Long id) {
        return habitanteRepository.findById(id)
                .orElseThrow(() -> 
                new IllegalArgumentException("Habitante no encontrado con ID: " + id));
    }
  
    public Habitante guardar(Habitante habitante) {
        return habitanteRepository.save(habitante);
    }

    public void eliminar(Long id) {
        habitanteRepository.deleteById(id);
    }

  
}
