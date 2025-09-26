/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo.controller;

import com.example.demo.exepcion.EntityNotFoundException;
import com.example.demo.model.Categoria;
import com.example.demo.model.Empresa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author CEC
 */
@RestController
@RequestMapping("/recurso")
public class EmpresaController {

    private final List<Categoria> categorias = new ArrayList<>(Arrays.asList(
            new Categoria(1L, "Sociedad Anonima"),
            new Categoria(2L, "Compañia Limitada")
    ));

    private final List<Empresa> empresas = new ArrayList<>(Arrays.asList(
            new Empresa(1L, 1L, "1720231966001", "Magdalena"),
            new Empresa(2L, 2L, "1804006649001", "Ponceano")
    ));

    @GetMapping("/empresa/{id}")
    public EntityModel<Empresa> getEmpresa(@PathVariable Long id) {
        Empresa e = empresas.stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException(id, Empresa.class)); // Lanza excepción si no existe

        return EntityModel.of(e,
                linkTo(methodOn(EmpresaController.class).getEmpresa(id)).withSelfRel(),
                linkTo(methodOn(EmpresaController.class).getAllEmpresas()).withRel("todos"));
    }

    @GetMapping("/empresa")
    public CollectionModel<EntityModel<Empresa>> getAllEmpresas() {
        List<EntityModel<Empresa>> emps = empresas.stream()
                .map(emp -> EntityModel.of(emp, linkTo(methodOn(EmpresaController.class).getEmpresa(emp.getId())).withSelfRel()))
                .toList();

        return CollectionModel.of(emps, linkTo(methodOn(EmpresaController.class).getAllEmpresas()).withSelfRel());
    }

    @PostMapping("/empresa")
    public void createEmpresa(@RequestBody Empresa empresa) {
        empresas.add(empresa);
    }

    @DeleteMapping("/empresa/{id}")
    public void deleteEmpresa(@PathVariable Long id) {
        Empresa e = new Empresa();
        e.setId(id);
        empresas.remove(e);
    }

    @GetMapping("/categoria/{id}")
    public EntityModel<Categoria> getCategoria(@PathVariable Long id) {
        Categoria c = categorias.stream()
                .filter(cat -> cat.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException(id, Categoria.class)); // Lanza excepción si no existe

        return EntityModel.of(c,
                linkTo(methodOn(EmpresaController.class).getCategoria(id)).withSelfRel(),
                linkTo(methodOn(EmpresaController.class).getAllCategorias()).withRel("todos"));
    }

    @GetMapping("/categoria")
    public CollectionModel<EntityModel<Categoria>> getAllCategorias() {
        List<EntityModel<Categoria>> cats = categorias.stream()
                .map(cat -> EntityModel.of(cat, linkTo(methodOn(EmpresaController.class).getCategoria(cat.getId())).withSelfRel()))
                .toList();

        return CollectionModel.of(cats, linkTo(methodOn(EmpresaController.class).getAllCategorias()).withSelfRel());
    }

    @PostMapping("/categoria")
    public void createCategoria(@RequestBody Categoria categoria) {
        categorias.add(categoria);
    }

    @DeleteMapping("/categoria/{id}")
    public void deleteCategoria(@PathVariable Long id) {
        Categoria c = new Categoria();
        c.setId(id);
        categorias.remove(c);
    }

}
