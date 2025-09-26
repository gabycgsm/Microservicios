/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.repository;

import epn.com.proyectojpa.modelo.UsuarioMongo;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 *
 * @author CEC
 */
public interface UsuarioRepository extends MongoRepository<UsuarioMongo, String> {
    
    
    
}
