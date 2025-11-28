package ma.fpl.equipeservice;

import ma.fpl.equipeservice.entities.equipe;
import ma.fpl.equipeservice.repository.EquipeRespository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EquipeServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EquipeServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(EquipeRespository equipeRepository){
        return args -> {
            equipeRepository.save(equipe.builder()
                    .code("RMA")
                    .libelle("real madrid")

                    .build());
            equipeRepository.save(equipe.builder()
                    .code("FCB")
                    .libelle("barcalona")
                    .build());

        };
    }
}
