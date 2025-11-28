package ma.fpl.joueurservice.web;

import lombok.AllArgsConstructor;
import ma.fpl.joueurservice.dto.RequestDtoJoueur;
import ma.fpl.joueurservice.dto.ResponseDtoJoueur;
import ma.fpl.joueurservice.services.JoueurServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/joueurs")

public class ApiJoueur {
    private JoueurServiceImpl joueurService;

    public ApiJoueur(JoueurServiceImpl joueurService) {
        this.joueurService = joueurService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDtoJoueur> getJoueurbyid(@PathVariable Long id) {
        return ResponseEntity.ok(joueurService.getJoueur(id));
    }
    @GetMapping
    public ResponseEntity<List<ResponseDtoJoueur>> getJoueur() {
        return ResponseEntity.ok(joueurService.getall());
    }
    @PostMapping
    public ResponseEntity<ResponseDtoJoueur> add(@RequestBody RequestDtoJoueur requestDtoJoueur) {
        return ResponseEntity.ok(joueurService.addJoueur(requestDtoJoueur));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDtoJoueur> update(@RequestBody RequestDtoJoueur requestDtoJoueur, @PathVariable Long id) {
        return ResponseEntity.ok(joueurService.updateJoueur(id,requestDtoJoueur));
    }
    @DeleteMapping("/{id}")
    public void Delete(@PathVariable Long id){
        joueurService.deleteJoueur(id);
    }
    @PutMapping("/updategola/{id}/{Ngols}")
    public ResponseEntity<ResponseDtoJoueur> updategolsjoueur(@PathVariable Long id,@PathVariable int Ngols) {
        return ResponseEntity.ok(joueurService.updategolaJoueur(id,Ngols));
    }
    @GetMapping("/buteurlist")
    public ResponseEntity<List<ResponseDtoJoueur>> getlistbuteur() {
        return ResponseEntity.ok(joueurService.getlistbuteur());
    }

}
