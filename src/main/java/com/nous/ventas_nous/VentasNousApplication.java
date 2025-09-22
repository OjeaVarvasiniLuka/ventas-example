package com.nous.ventas_nous;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.nous.ventas_nous.model")  // Escanea solo tus entidades
@EnableJpaRepositories("com.nous.ventas_nous.repository")  // Escanea solo tus repositorios
public class VentasNousApplication {

	public static void main(String[] args) {
		SpringApplication.run(VentasNousApplication.class, args);
	}

	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}

}
