/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author CEC
 */
@RestController
@RequestMapping("/saludo")
public class SaludoController {
    
    @GetMapping("/")
    public String saludar() {
        return "Hola API";
    }

    @GetMapping("/sumar/{a}/{b}")
    public int sumar(@PathVariable int a, @PathVariable int b) {
        return a + b;
    }

}
