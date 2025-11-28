package ma.fpl.joueurservice;

import ma.fpl.joueurservice.entities.joueur;
import ma.fpl.joueurservice.repository.JoueurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class JoueurServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(JoueurServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(JoueurRepository joueurRepository){
        return args -> {
            joueurRepository.save(joueur.builder()
                    .nom("Joueur1")
                    .salaire(6000)
                    .goals(9)
                    .Idequipe(1L)
                    .position("defenseur")
                    .build());
            joueurRepository.save(joueur.builder()
                    .nom("Joueur2")
                    .salaire(10000)
                    .goals(19)
                    .Idequipe(1L)
                    .position("attaqant")
                    .build());
            joueurRepository.save(joueur.builder()
                    .nom("Joueur3")
                    .salaire(6000)
                    .goals(6)
                    .Idequipe(1L)
                    .position("milieu")
                    .build());
            joueurRepository.save(joueur.builder()
                    .nom("Joueur4")
                    .salaire(6000)
                    .goals(6)
                    .Idequipe(2L)
                    .position("attaqant")
                    .build());
            joueurRepository.save(joueur.builder()
                    .nom("Joueur5")
                    .salaire(6000)
                    .goals(6)
                    .Idequipe(2L)
                    .position("milieu")
                    .build());
            joueurRepository.save(joueur.builder()
                    .nom("Joueur6")
                    .salaire(6000)
                    .goals(6)
                    .Idequipe(2L)
                    .position("defenseur")
                    .build());


        };
    }
}
