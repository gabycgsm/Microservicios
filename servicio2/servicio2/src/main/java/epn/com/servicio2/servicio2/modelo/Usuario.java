/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.servicio2.servicio2.modelo;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author CEC
 */

@Data
@NoArgsConstructor
public class Usuario {
    
    private Long id;
    private String nombre;
    private String apellido;    
    private String correo;

    public Usuario(Long id, String nombre, String apellido, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
    }
    
    
    
}
