package epn.com.primerservicio;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@OpenAPIDefinition(
info = @Info(
title = "API de Usuarios",
version = "1.0",
description = "Documentación de ejemplo para la API de usuarios"
)
)
@SpringBootApplication
public class PrimerservicioApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrimerservicioApplication.class, args);
	}

}
