package com.trab2.trab2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


// É daqui que o Spring Boot inicia todo o projeto
@SpringBootApplication
public class Trab2Application {

	public static void main(String[] args) {
		// Liga o servidor e carrega todas as configurações do Spring.
		SpringApplication.run(Trab2Application.class, args);
	}

}
