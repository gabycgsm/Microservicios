/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.hydrido.repository;

import epn.com.hydrido.entity.UsuarioSQL;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author ricardo
 */
public interface UsuarioSQLRepository extends JpaRepository<UsuarioSQL, Long> {
    Optional<UsuarioSQL> findByEmail(String email);
}
