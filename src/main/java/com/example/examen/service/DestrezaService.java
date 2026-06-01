package com.example.examen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.examen.entity.Destreza;
import com.example.examen.repository.DestrezaRepository;


@Service
public class DestrezaService {

    @Autowired
    private DestrezaRepository destrezaRepository;

    
    public List<Destreza> listarTodos() {
        return destrezaRepository.findAll();
    }

   
    public Destreza buscarPorId(Long id) {
        return destrezaRepository.findById(id)
                .orElseThrow(() -> 
                new IllegalArgumentException("destreza no encontrado con ID: " + id));
    }
  
    public Destreza guardar(Destreza destreza) {
        return destrezaRepository.save(destreza);
    }

    public void eliminar(Long id) {
        destrezaRepository.deleteById(id);
    }

  
}
