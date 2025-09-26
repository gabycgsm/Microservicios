/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.servicio;

import epn.com.proyectojpa.dto.CategoriaDTO;
import epn.com.proyectojpa.mapper.CategoriaMapper;
import epn.com.proyectojpa.modelo.Categoria;
import epn.com.proyectojpa.repository.CategoriaRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author CEC
 */
@Service
public class CategoriaServicio {
    
    @Autowired
    private CategoriaRepository repository;
    
    @Autowired
    private CategoriaMapper categoriaMapper;
    
    public List<Categoria> listarCategoria(){
        return repository.findAll();
    }
    
    public Categoria crearCategoria(Categoria cat){
        return repository.save(cat);
    }
    
    public Optional<Categoria> buscarCategoria(Integer id){
        return repository.findById(id);
    }
    
    public void eliminarCategoria(Categoria cat){        
        repository.deleteById(cat.getIdCategoria());
    }
    
    // Listar usuarios de SQL
    public List<CategoriaDTO> listarSQL() {
        return repository.findAll()
                .stream()
                .map(categoriaMapper::toDto)
                .collect(Collectors.toList());
    }
    
}
