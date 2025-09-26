/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.primerservicio.controlador.exception;

/**
 *
 * @author CEC
 */
public class EmpresaNotFountException extends RuntimeException {
    public EmpresaNotFountException(Long id) {
        super("Empresa con id " + id + " no encontrado");
    }
    
}
