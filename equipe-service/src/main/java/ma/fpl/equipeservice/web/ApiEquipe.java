package ma.fpl.equipeservice.web;

import lombok.AllArgsConstructor;
import ma.fpl.equipeservice.dto.RequestDtoEquipe;
import ma.fpl.equipeservice.dto.ResponseDtoEquipe;
import ma.fpl.equipeservice.service.ServiceEquipeImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/equipes")

public class ApiEquipe {
    private ServiceEquipeImpl equipeService;

    public ApiEquipe(ServiceEquipeImpl equipeService) {
        this.equipeService = equipeService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDtoEquipe> getEquipe(@PathVariable Long id) {

        return ResponseEntity.ok(equipeService.getEquipe(id));

    }
    @GetMapping
    public ResponseEntity<List<ResponseDtoEquipe>> getAllEquipe() {
        return ResponseEntity.ok(equipeService.getAllEquipes());
    }
    @PostMapping
    public ResponseEntity<ResponseDtoEquipe> add(@RequestBody RequestDtoEquipe requestDtoEquipe) {
        return ResponseEntity.ok(equipeService.addEquipe(requestDtoEquipe));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDtoEquipe> update(@RequestBody RequestDtoEquipe requestDtoEquipe, @PathVariable Long id) {
        return ResponseEntity.ok(equipeService.updateEquipe(id,requestDtoEquipe));
    }
    @DeleteMapping("/{id}")
    public void Delete(@PathVariable Long id){
        equipeService.deleteEquipe(id);
    }
}
