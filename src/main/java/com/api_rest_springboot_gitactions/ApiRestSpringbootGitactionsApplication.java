package com.api_rest_springboot_gitactions;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiRestSpringbootGitactionsApplication {

    public String saludar(){
        return "Ejemplo de gitaction";
    }

	public static void main(String[] args) {
		SpringApplication.run(ApiRestSpringbootGitactionsApplication.class, args);
	}

}
