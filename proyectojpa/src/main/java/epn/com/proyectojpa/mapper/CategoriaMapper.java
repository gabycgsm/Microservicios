/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.mapper;

import epn.com.proyectojpa.dto.CategoriaDTO;
import epn.com.proyectojpa.modelo.Categoria;
import org.mapstruct.Mapper;

/**
 *
 * @author CEC
 */

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    
    CategoriaDTO toDto (Categoria cat);
    //Categoria toSqlEntity (CategoriaDTO catDto);    
    
}
