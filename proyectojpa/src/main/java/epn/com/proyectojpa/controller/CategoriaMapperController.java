/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.controller;

import epn.com.proyectojpa.dto.CategoriaDTO;
import epn.com.proyectojpa.servicio.CategoriaServicio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author CEC
 */
@RestController
@RequestMapping("/datosMapper")
public class CategoriaMapperController {
    
    @Autowired
    private CategoriaServicio servicio;
    
    @GetMapping("/sql")
    public ResponseEntity<List<CategoriaDTO>> listarSQL(){
        return ResponseEntity.ok(servicio.listarSQL());
    }
    
}
