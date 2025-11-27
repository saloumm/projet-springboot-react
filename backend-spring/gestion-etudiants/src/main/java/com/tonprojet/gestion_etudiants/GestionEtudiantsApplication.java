package com.tonprojet.gestionetudiants;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.tonprojet.gestionetudiants.repository")
public class GestionEtudiantsApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionEtudiantsApplication.class, args);
		System.out.println("Spring Boot démarré avec JPA activé !");
	}

}
