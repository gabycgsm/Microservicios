/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.hydrido.entity;

import jakarta.persistence.Id;
import java.util.Map;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
/**
 *
 * @author ricardo
 */
@Document(collection = "usuarios_mongo")
public class UsuarioMongo {
    @Id
    private String id;
    private String nombre;
    private String email;
    private Map<String, Object> metadata; // datos semi-estructurados
}
