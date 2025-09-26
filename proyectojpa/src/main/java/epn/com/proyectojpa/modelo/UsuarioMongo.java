/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.modelo;

import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 *
 * @author CEC
 */
@Document(collection = "usuarios")
@Data
public class UsuarioMongo {
    @Id
    private Integer idUsuario;
    private String nombre;
    private String apellido;
    private String email;
    private Integer edad;
    
}
