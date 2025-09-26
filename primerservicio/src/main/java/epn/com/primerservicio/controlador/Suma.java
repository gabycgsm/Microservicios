/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.primerservicio.controlador;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author CEC
 */
@RestController()
@RequestMapping("/api/servicioSuma")
public class Suma {

    @Operation(
            summary = "Obtiene un usuario por ID", description = "Retorna un usuario específico si existe en la base de datos"
    )
    @ApiResponse(responseCode = "200", description = "No existe Bienvenida")
    @ApiResponse(responseCode = "404", description = "No existe Bienvenida")
    @GetMapping("/suma")
    public Integer suma(@RequestParam Integer valor1, @RequestParam Integer valor2) {
        return valor1 + valor2;

    }

}
