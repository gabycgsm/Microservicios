/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.primerservicio.controlador;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author CEC
 */
@OpenAPIDefinition(
info = @Info(
title = "Modelo categoria",
version = "1.0",
description = "Clase categoria que almacena el id y la descripcion"
)
)
@Data
@NoArgsConstructor
public class Categoria {
    private Long id;
    private String descripcion;

    public Categoria(Long id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }
    
    
    
}
