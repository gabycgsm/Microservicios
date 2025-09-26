/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.controller;

import epn.com.proyectojpa.excepcion.EntityNotFoundException;
import epn.com.proyectojpa.modelo.Categoria;
import epn.com.proyectojpa.modelo.Empresa;
import epn.com.proyectojpa.modelo.Ventas;
import epn.com.proyectojpa.servicio.CategoriaServicio;
import epn.com.proyectojpa.servicio.EmpresaServicio;
import epn.com.proyectojpa.servicio.VentasServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 *
 * @author CEC
 */
@RestController
@RequestMapping("/datos")
public class EmpresaController {
    
    @Autowired
    private EmpresaServicio empresaServicio;
    
    @Autowired
    private CategoriaServicio categoriaServicio;
    
    @Autowired
    private VentasServicio ventasServicio;
    
    private List<Empresa> empresas = new ArrayList<>();
    private List<Categoria> categorias = new ArrayList<>();
    private List<Ventas> ventas = new ArrayList<>();
    
    @GetMapping("/empresa")
    public CollectionModel<EntityModel<Empresa>> getAllEmpresas() {
        empresas = empresaServicio.listarEmpresa();
        List<EntityModel<Empresa>> emps = empresas.stream()
                .map(emp -> EntityModel.of(emp, linkTo(methodOn(EmpresaController.class).getEmpresa(emp.getId())).withSelfRel()))
                .toList();

        return CollectionModel.of(emps, linkTo(methodOn(EmpresaController.class).getAllEmpresas()).withSelfRel());
    }
    
    @GetMapping("/empresa/{id}")
    public EntityModel<Empresa> getEmpresa(@PathVariable Integer id) {
        empresas = empresaServicio.listarEmpresa();
        Empresa e = empresas.stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException(id, Empresa.class)); // Lanza excepción si no existe        

        return EntityModel.of(e,
                linkTo(methodOn(EmpresaController.class).getEmpresa(id)).withSelfRel(),
                linkTo(methodOn(EmpresaController.class).getAllEmpresas()).withRel("todos"));
    }
    
    @PostMapping("/empresa")
    public void createEmpresa(@RequestBody Empresa empresa) {
        empresaServicio.crearEmpresa(empresa);
        //empresas.add(empresa);
    }

    @DeleteMapping("/empresa/{id}")
    public void deleteEmpresa(@PathVariable Integer id) {
        Empresa empresaEliminar = empresaServicio.buscarEmpresa(id);                              
        empresaServicio.eliminarEmpresa(empresaEliminar);        
    }
    
    @GetMapping("/categoria/{id}")
    public EntityModel<Categoria> getCategoria(@PathVariable Integer id) {
        categorias = categoriaServicio.listarCategoria();
        Categoria c = categorias.stream()
                .filter(cat -> cat.getIdCategoria().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException(id, Categoria.class)); // Lanza excepción si no existe

        return EntityModel.of(c,
                linkTo(methodOn(EmpresaController.class).getCategoria(id)).withSelfRel(),
                linkTo(methodOn(EmpresaController.class).getAllCategorias()).withRel("todos"));
    }

    @GetMapping("/categoria")
    public CollectionModel<EntityModel<Categoria>> getAllCategorias() {
        categorias = categoriaServicio.listarCategoria();
        List<EntityModel<Categoria>> cats = categorias.stream()
                .map(cat -> EntityModel.of(cat, linkTo(methodOn(EmpresaController.class).getCategoria(cat.getIdCategoria())).withSelfRel()))
                .toList();

        return CollectionModel.of(cats, linkTo(methodOn(EmpresaController.class).getAllCategorias()).withSelfRel());
    }

    @PostMapping("/categoria")
    public void createCategoria(@RequestBody Categoria categoria) {
        categoriaServicio.crearCategoria(categoria);
        //categorias.add(categoria);
    }
    
    @GetMapping("/ventas")
    public CollectionModel<EntityModel<Ventas>> getAllVentas() {        
        ventas = ventasServicio.listarVentas();
        List<EntityModel<Ventas>> vens = ventas.stream()
                .map(ven -> EntityModel.of(ven, linkTo(methodOn(EmpresaController.class).getVentas(ven.getIdVenta())).withSelfRel()))
                .toList();

        return CollectionModel.of(vens, linkTo(methodOn(EmpresaController.class).getAllVentas()).withSelfRel());
    }
    
    @GetMapping("/ventas/{id}")
    public EntityModel<Ventas> getVentas(@PathVariable Integer id) {
        ventas = ventasServicio.listarVentas();
        Ventas v = ventas.stream()
                .filter(ven -> ven.getIdVenta().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException(id, Categoria.class)); // Lanza excepción si no existe

        return EntityModel.of(v,
                linkTo(methodOn(EmpresaController.class).getVentas(id)).withSelfRel(),
                linkTo(methodOn(EmpresaController.class).getAllVentas()).withRel("todos"));
    }

    @PostMapping("/venta")
    public void createVenta(@RequestBody Ventas venta) {        
        ventasServicio.crearVentas(venta);
        
    }

    
    
}
