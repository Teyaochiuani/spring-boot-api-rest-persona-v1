package com.persona.controller;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;


import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootTest
public class PersonaControllerPruebasdeIntegracion {
    @Autowired
    private MockMvc mockMvc;

    
    @BeforeEach
    public void setup(){
    }

    @Test
    public void testListarPersonas() throws Exception{
        mockMvc.perform(MockMvcRequestBuilders.get("/personas/listar"))
        .andExpect(status().isOk())
        .andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
        .andExpect(MockMvcResultMatchers.jsonPath("$").isNotEmpty());
    }

    @Test
    public void testGetPersonaById() throws Exception{
        mockMvc.perform(MockMvcRequestBuilders.get("/personas/1"))
        .andExpect(status().isOk())
        .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1));
    }

    @Test
    public void testGetPersona() throws Exception{
        mockMvc.perform(MockMvcRequestBuilders.get("/personas/1"))
        .andExpect(status().isOk())
        .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1));
    }

    @Test
    public void testModificarPersona() throws Exception{
        mockMvc.perform(MockMvcRequestBuilders.put("/personas/1"))
        .contentType("application/json")
        .content("{\"id\":1,\"nombre\":\"carlos\",\"telefono\":\"2222\"}")
        .andExpect(status().isCreated())
        .andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("carlos"))
        .andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("2222"));
    }

    @Test
    public void testEliminarPersona() throws Exception{
        mockMvc.perform(MockMvcRequestBuilders.delete("/personas/1"))
        .andExpect(status().isOk());
    }


}
