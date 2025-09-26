/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.primerservicio.controlador;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author CEC
 */
@RestController()
@RequestMapping("/api/v2/servicioPersona")
public class Persona {
    
    private final List<String> personas = new ArrayList<>();
    
    @GetMapping("/listarPersonas")
    public List<String> obtenerPersona(){
        return personas;
        
    }
    
    @PostMapping("/persona")
    public String agregarNombrePersona(@RequestParam String nombre){
        personas.add(nombre);
        return "Se agregó la persona: " + nombre;
    }
    
}
