package ma.fpl.joueurservice.services;

import lombok.AllArgsConstructor;
import ma.fpl.joueurservice.Client.EquipeClient;
import ma.fpl.joueurservice.dto.RequestDtoJoueur;
import ma.fpl.joueurservice.dto.ResponseDtoJoueur;
import ma.fpl.joueurservice.entities.joueur;
import ma.fpl.joueurservice.mappers.JoueurMapper;
import ma.fpl.joueurservice.repository.JoueurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional

public class JoueurServiceImpl implements IJoueurService {
    private  JoueurRepository joueurRepository;
    private JoueurMapper joueurMapper;
    private EquipeClient equipeClient;

    public JoueurServiceImpl(JoueurRepository joueurRepository, JoueurMapper joueurMapper, EquipeClient equipeClient) {
        this.joueurRepository = joueurRepository;
        this.joueurMapper = joueurMapper;
        this.equipeClient = equipeClient;
    }

    @Override
    public ResponseDtoJoueur getJoueur(Long id) {


        return joueurRepository.findById(id).map((j -> {
                    j.setEquipe(equipeClient.getEquipeById(j.getIdequipe()));
                    return joueurMapper.entityToDto(j);
                }))
                .orElseThrow(() -> new IllegalArgumentException("joueur non trouvé"));
    }

    @Override
    public List<ResponseDtoJoueur> getall() {
        return joueurRepository.findAll().stream().map(joueurMapper::entityToDto).collect(Collectors.toList());
    }

    @Override
    public ResponseDtoJoueur addJoueur(RequestDtoJoueur requestDtoJoueur) {
        joueur joueur = joueurMapper.dtoToEntity(requestDtoJoueur);

        joueur saved = joueurRepository.save(joueur);
        return joueurMapper.entityToDto(saved);
    }

    @Override
    public ResponseDtoJoueur updateJoueur(Long id, RequestDtoJoueur requestDtoJoueur) {
        joueur joueur = joueurRepository.findById(id).orElseThrow();
        if(requestDtoJoueur.getNom() != null)
            joueur.setNom(requestDtoJoueur.getNom());
        if(requestDtoJoueur.getPosition() != null)
            joueur.setPosition(requestDtoJoueur.getPosition());

        if(requestDtoJoueur.getGoals() != 0)
            joueur.setGoals(requestDtoJoueur.getGoals());
        if(requestDtoJoueur.getSalaire() != 0)
            joueur.setSalaire(requestDtoJoueur.getSalaire());

        return joueurMapper.entityToDto( joueurRepository.save(joueur));
    }

    @Override
    public void deleteJoueur(Long id) {
        joueurRepository.deleteById(id);
    }

    @Override
    public ResponseDtoJoueur updategolaJoueur(Long id,int Ngols) {
        joueur joueur = joueurRepository.findById(id).orElseThrow();
            int nbrgols = joueur.getGoals() + Ngols;
            joueur.setGoals(nbrgols);
        return joueurMapper.entityToDto( joueurRepository.save(joueur));
    }
    @Override
    public List<ResponseDtoJoueur> getlistbuteur() {



        return joueurRepository.findAllByOrderByGoalsDesc().stream().map(joueurMapper::entityToDto).collect(Collectors.toList());
    }

}
