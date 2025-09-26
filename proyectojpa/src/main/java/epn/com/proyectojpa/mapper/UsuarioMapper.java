/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package epn.com.proyectojpa.mapper;

import epn.com.proyectojpa.dto.UsuarioDTO;
import epn.com.proyectojpa.modelo.UsuarioMongo;
import org.mapstruct.Mapper;

/**
 *
 * @author CEC
 */
@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    
    UsuarioDTO toDto(UsuarioMongo entity);
    UsuarioMongo toEntity(UsuarioDTO dto);
    
    
}
