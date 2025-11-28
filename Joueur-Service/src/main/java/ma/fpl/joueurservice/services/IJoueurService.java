package ma.fpl.joueurservice.services;

import ma.fpl.joueurservice.dto.RequestDtoJoueur;
import ma.fpl.joueurservice.dto.ResponseDtoJoueur;

import java.util.List;

public interface IJoueurService {
    public ResponseDtoJoueur getJoueur(Long id);
    public List<ResponseDtoJoueur> getall();
    public ResponseDtoJoueur addJoueur(RequestDtoJoueur requestDtoJoueur);
    public ResponseDtoJoueur updateJoueur(Long id, RequestDtoJoueur requestDtoJoueur);
    public void deleteJoueur(Long id);
    public ResponseDtoJoueur updategolaJoueur(Long id, int Ngols);
    public List<ResponseDtoJoueur> getlistbuteur();

}
