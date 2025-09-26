/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.servicio2.servicio2.controller;

import epn.com.servicio2.servicio2.exception.EntityNotFoundException;
import epn.com.servicio2.servicio2.modelo.Usuario;
import java.util.Arrays;
import java.util.List;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.web.bind.annotation.PathVariable;


/**
 *
 * @author CEC
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    
    private List<Usuario> listaUsuarios = Arrays.asList(
            new Usuario(1L, "Cris", "Saavedra", "csaavedra@gmail.com"),
            new Usuario(2L, "Gabriela", "Martínez", "gmartinez@gmail.com")
    );
    
    @GetMapping("/usuario/{id}")
    public EntityModel<Usuario> getUsuario(@PathVariable Long id) {
        Usuario e = listaUsuarios.stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException(id, Usuario.class)); // Lanza excepción si no existe

        return EntityModel.of(e,
                linkTo(methodOn(UsuarioController.class).getUsuario(id)).withSelfRel(),
                linkTo(methodOn(UsuarioController.class).getAllUsuarios()).withRel("todos"));
    }
    
    @GetMapping
    public CollectionModel<EntityModel<Usuario>> getAllUsuarios() {
        List<EntityModel<Usuario>> emps = listaUsuarios.stream()
                .map(emp -> EntityModel.of(emp, linkTo(methodOn(UsuarioController.class).getUsuario(emp.getId())).withSelfRel()))
                .toList();

        return CollectionModel.of(emps, linkTo(methodOn(UsuarioController.class).getAllUsuarios()).withSelfRel());
    }
    
}
