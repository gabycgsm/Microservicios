/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 *
 * @author CEC
 */
@Data
@AllArgsConstructor
public class Producto {

    private Long id;
    private String nombre;
    private Double precio;

}
