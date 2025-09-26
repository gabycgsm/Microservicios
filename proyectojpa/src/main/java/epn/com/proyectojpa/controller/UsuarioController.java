/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.controller;

import epn.com.proyectojpa.dto.UsuarioDTO;
import epn.com.proyectojpa.servicio.UsuarioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author CEC
 */
@RestController
@RequestMapping("/datosMongoMapper")
public class UsuarioController {
    
    @Autowired
    private UsuarioService service;
    
    @PostMapping("/mongo")
    public ResponseEntity<UsuarioDTO> crearMongo(@RequestBody UsuarioDTO dto){
        return ResponseEntity.ok(service.guardarUsuario(dto));
    }

    

    @GetMapping("/mongo")
    public ResponseEntity<List<UsuarioDTO>> listarMongo(){
        return ResponseEntity.ok(service.listarSQL());
    }

    
}
