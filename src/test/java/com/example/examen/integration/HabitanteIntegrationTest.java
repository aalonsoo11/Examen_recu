package com.example.examen.integration;

import static org.hamcrest.Matchers.hasItem;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.example.examen.entity.Destreza;
import com.example.examen.entity.Habitante;
import com.example.examen.service.HabitanteService;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test") // Utiliamos la configuracion de test en test/resources/ para usar H2 (test en memoria)
public class HabitanteIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private HabitanteService habitanteService; 
    
    @Test
    @DisplayName("Test 1: Flujo completo API REST")
    public void testFlujoCompletoAPI() throws Exception {
    	
    	//Creamos los objetos para probar en el test
        Habitante david = new Habitante("David", "22-11-2002", "Nanomédico", "Aragon", "España");
        Destreza d1 = new Destreza("Visión aumentada","Aplicacion1",1,1,"1");

        // Guardar via REST
        mockMvc.perform(post("/api/habitantes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(david)))
                .andExpect(status().isOk());

        // Listar via REST
        mockMvc.perform(get("/api/habitantes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].nombre").value(hasItem("David")));
    }

   
    @Test
    @DisplayName("Test 2: Guardado directo Bender y Zoidberg")
    public void testCreacionBenderYZoidbergDirecto() {
        //Crear objetos
        Habitante Bender = new Habitante("Bender", "26-06-2000", "tipo1", "Region1", "España");
        Habitante Zoidberg = new Habitante("Carry", "10-03-2001", "tipo2", "Region2", "España");

        // Guardar directamente usando el service (Capa MVC) va directo a la lógica de Spring
        Habitante guardadoBender = habitanteService.guardar(Bender);
        Habitante guardadoZoidberg = habitanteService.guardar(Zoidberg);

        // Comprobar que se han generado id (están en la base de datos H2)
        assertNotNull(guardadoBender.getId(), "Bender deberia tener un ID asignado por H2");
        assertNotNull(guardadoZoidberg.getId(), "Zoidberg deberia tener un ID asignado por H2");
        
        // Comprobar que ambos existen en el listado del servicio
        boolean existenAmbos = habitanteService.listarTodos().stream()
                .anyMatch(n -> n.getNombre().equals("Bender")) &&
                habitanteService.listarTodos().stream()
                .anyMatch(n -> n.getNombre().equals("Zoidberg"));

        assert(existenAmbos);
    }
}