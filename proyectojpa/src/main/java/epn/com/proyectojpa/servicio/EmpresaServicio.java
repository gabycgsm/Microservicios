/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.servicio;

import epn.com.proyectojpa.modelo.Empresa;
import epn.com.proyectojpa.repository.EmpresaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author CEC
 */
@Service
public class EmpresaServicio {
    
    @Autowired
    private EmpresaRepository repository;
    
    public List<Empresa> listarEmpresa(){
        return repository.findAll();
    }
    
    public Empresa crearEmpresa(Empresa emp){
        return repository.save(emp);
    }
    
    public Empresa buscarEmpresa(Integer id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Empresa no encontrada"  + id));
    }
    
    public void eliminarEmpresa(Empresa emp){        
        repository.deleteById(emp.getId());
    }
    
}
