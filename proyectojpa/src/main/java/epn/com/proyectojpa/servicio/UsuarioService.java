/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.proyectojpa.servicio;

import epn.com.proyectojpa.dto.UsuarioDTO;
import epn.com.proyectojpa.mapper.UsuarioMapper;
import epn.com.proyectojpa.modelo.UsuarioMongo;
import epn.com.proyectojpa.repository.UsuarioRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author CEC
 */
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private UsuarioMapper usuarioMapper;

    public List<UsuarioDTO> listarSQL() {
        return repository.findAll()
                .stream()
                .map(usuarioMapper::toDto)
                .collect(Collectors.toList());
    }

    public UsuarioDTO guardarUsuario(UsuarioDTO dto) {
        UsuarioMongo entity = usuarioMapper.toEntity(dto);
        repository.save(entity);
        return usuarioMapper.toDto(entity);
    }

}
