/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.servicio;

import epn.com.proyectojpa.modelo.Ventas;
import epn.com.proyectojpa.repository.VentasRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author CEC
 */
@Service
public class VentasServicio {
    
    @Autowired
    private VentasRepository repository;
    
    public List<Ventas> listarVentas(){
        return repository.findAll();
    }
    
    public Ventas crearVentas(Ventas ven){
        return repository.save(ven);
    }
    
    public Optional<Ventas> buscarVentas(Integer id){
        return repository.findById(id);
    }
    
    public void eliminarVenta(Ventas ven){        
        repository.deleteById(ven.getIdVenta());
    }
    
}
