package co.unicauca.apiRest;

import co.unicauca.apiRest.entities.Persona;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiRestApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiRestApplication.class, args);
        Persona persona = new Persona();
        persona.setNombre("Juan");
	}

}
