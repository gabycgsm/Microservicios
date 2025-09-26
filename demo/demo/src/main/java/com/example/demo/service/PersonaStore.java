/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.ApplicationScope;

/**
 *
 * @author CEC
 */
@ApplicationScope
@Service
public class PersonaStore {

    private final List<String> personas = new ArrayList();

    public void agregarPersona(String persona) {
        personas.add(persona);
    }

    public List<String> getPersonas() {
        return personas;
    }

}
