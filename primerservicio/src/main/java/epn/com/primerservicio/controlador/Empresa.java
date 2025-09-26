/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.primerservicio.controlador;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import lombok.Data;

/**
 *
 * @author CEC
 */
@OpenAPIDefinition(
info = @Info(
title = "Modelo empresa",
version = "1.0",
description = "Clase empresa que almacena el id , idcategoria, ruc, direccion"
)
)
@Data
public class Empresa {
    private Long id;
    private Categoria categoria;
    private String ruc;
    private String direccion;

    public Empresa(Long id, Categoria categoria, String ruc, String direccion) {
        this.id = id;
        this.categoria = categoria;
        this.ruc = ruc;
        this.direccion = direccion;
    }
    
    
}
