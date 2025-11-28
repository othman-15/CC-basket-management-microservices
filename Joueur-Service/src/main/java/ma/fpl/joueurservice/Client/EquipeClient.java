package ma.fpl.joueurservice.Client;

import ma.fpl.joueurservice.dto.ResponseDtoEquipe;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@FeignClient(name = "EQUIPE-SERVICE")

public interface EquipeClient {

    @GetMapping("/v1/equipes/{id}")

          ResponseDtoEquipe getEquipeById(@PathVariable("id") Long id);

}
