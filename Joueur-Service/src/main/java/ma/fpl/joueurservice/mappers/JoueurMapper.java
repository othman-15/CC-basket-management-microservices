package ma.fpl.joueurservice.mappers;

import ma.fpl.joueurservice.dto.RequestDtoJoueur;
import ma.fpl.joueurservice.dto.ResponseDtoJoueur;
import ma.fpl.joueurservice.entities.joueur;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class JoueurMapper {
    public ResponseDtoJoueur entityToDto(joueur joueur) {
        ResponseDtoJoueur ResponseDtoJoueur = new ResponseDtoJoueur();
        BeanUtils.copyProperties(joueur, ResponseDtoJoueur);
        return ResponseDtoJoueur;
    }
    public joueur dtoToEntity(RequestDtoJoueur requestDtoJoueur) {
        joueur joueur = new joueur();
        BeanUtils.copyProperties(requestDtoJoueur, joueur);
        return joueur;
    }
}
