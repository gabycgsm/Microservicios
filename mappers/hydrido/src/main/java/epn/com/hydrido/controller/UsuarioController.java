/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.hydrido.controller;

import epn.com.hydrido.dto.UsuarioDTO;
import epn.com.hydrido.service.UsuarioService;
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
 * @author ricardo
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping("/sql")
    public ResponseEntity<UsuarioDTO> crearSQL(@RequestBody UsuarioDTO dto){
        return ResponseEntity.ok(service.guardarSQL(dto));
    }

    @PostMapping("/mongo")
    public ResponseEntity<UsuarioDTO> crearMongo(@RequestBody UsuarioDTO dto){
        return ResponseEntity.ok(service.guardarMongo(dto));
    }

    @GetMapping("/sql")
    public ResponseEntity<List<UsuarioDTO>> listarSQL(){
        return ResponseEntity.ok(service.listarSQL());
    }

    @GetMapping("/mongo")
    public ResponseEntity<List<UsuarioDTO>> listarMongo(){
        return ResponseEntity.ok(service.listarMongo());
    }
}

