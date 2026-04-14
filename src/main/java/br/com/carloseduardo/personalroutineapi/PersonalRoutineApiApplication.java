package br.com.carloseduardo.personalroutineapi;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PersonalRoutineApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PersonalRoutineApiApplication.class, args);
    }

    // 🟢 "Spring, quando terminar de iniciar a aplicação, execute esse bloco e mostre a mensagem."
    @Bean
    CommandLineRunner init() {
        return args -> {
            System.out.println("\n-----> Sistema iniciado com sucesso! <-----");
        };
    }


}