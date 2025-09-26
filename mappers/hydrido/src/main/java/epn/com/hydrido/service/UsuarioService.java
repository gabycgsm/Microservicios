/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.hydrido.service;

import epn.com.hydrido.dto.UsuarioDTO;
import epn.com.hydrido.entity.UsuarioMongo;
import epn.com.hydrido.entity.UsuarioSQL;
import epn.com.hydrido.mapper.UsuarioMapper;
import epn.com.hydrido.repository.UsuarioMongoRepository;
import epn.com.hydrido.repository.UsuarioSQLRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author ricardo
 */
@Service
public class UsuarioService {

    @Autowired
    private UsuarioSQLRepository sqlRepo;

    @Autowired
    private UsuarioMongoRepository mongoRepo;

    @Autowired
    private UsuarioMapper mapper;

    // Guardar en SQL
    public UsuarioDTO guardarSQL(UsuarioDTO dto) {
        UsuarioSQL entity = (UsuarioSQL) mapper.toSqlEntity(dto);
        sqlRepo.save(entity);
        return mapper.toDto(entity);
    }

    // Guardar en MongoDB
    public UsuarioDTO guardarMongo(UsuarioDTO dto) {
        UsuarioMongo entity = mapper.toMongoEntity(dto);
        mongoRepo.save(entity);
        return mapper.toDto(entity);
    }

    // Listar usuarios de SQL
    public List<UsuarioDTO> listarSQL() {
        return sqlRepo.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    // Listar usuarios de MongoDB
    public List<UsuarioDTO> listarMongo() {
        return mongoRepo.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}