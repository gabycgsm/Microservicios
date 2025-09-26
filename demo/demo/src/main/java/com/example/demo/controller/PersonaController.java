/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo.controller;

import com.example.demo.service.PersonaStore;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author CEC
 */
@RestController()
@RequestMapping("/persona")
public class PersonaController {

    @Autowired
    private PersonaStore personaStore;

    @Operation(
            summary = "Obtiene las personas registradas",
            description = "Retorna una List<String>"
    )
    @ApiResponses(
            @ApiResponse(responseCode = "200", description = "Correcto")
    )
    @GetMapping("/")
    public List<String> obtener() {
        return personaStore.getPersonas();
    }

    @Operation(
            summary = "Registra una persona por su nombre",
            description = "No retorna nada"
    )
    @ApiResponses(
            @ApiResponse(responseCode = "200", description = "Correcto")
    )
    @PutMapping("/{nombre}")
    public void crearPersona(@PathVariable String nombre) {
        personaStore.agregarPersona(nombre);
    }

}
