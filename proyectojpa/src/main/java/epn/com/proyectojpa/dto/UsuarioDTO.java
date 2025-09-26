/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.dto;

import lombok.Data;

/**
 *
 * @author CEC
 */
@Data
public class UsuarioDTO {
    private String nombre;
    private String apellido;
    private String email;
    private Integer edad;
    
}
