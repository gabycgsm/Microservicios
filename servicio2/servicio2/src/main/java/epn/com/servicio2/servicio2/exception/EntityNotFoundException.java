/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.servicio2.servicio2.exception;

/**
 *
 * @author ricardo
 */
public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(Long id, Class clazz) {
        super(clazz.getName() + " con id " + id + " no encontrado");
    }
}
