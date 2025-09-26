/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.hydrido.mapper;

import epn.com.hydrido.dto.UsuarioDTO;
import epn.com.hydrido.entity.UsuarioMongo;
import epn.com.hydrido.entity.UsuarioSQL;
import org.mapstruct.Mapper;
/**
 *
 * @author ricardo
 */
@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    UsuarioDTO toDto(UsuarioSQL sqlEntity);
    UsuarioDTO toDto(UsuarioMongo mongoEntity);
    UsuarioSQL toSqlEntity(UsuarioDTO dto);
    UsuarioMongo toMongoEntity(UsuarioDTO dto);
}
