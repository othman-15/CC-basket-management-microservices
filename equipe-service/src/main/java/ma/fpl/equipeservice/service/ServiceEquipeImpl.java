package ma.fpl.equipeservice.service;

import lombok.AllArgsConstructor;
import ma.fpl.equipeservice.dto.RequestDtoEquipe;
import ma.fpl.equipeservice.dto.ResponseDtoEquipe;
import ma.fpl.equipeservice.entities.equipe;
import ma.fpl.equipeservice.mappers.EquipeMapper;
import ma.fpl.equipeservice.repository.EquipeRespository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
@Service
@Transactional

public class ServiceEquipeImpl implements IServiceEquipe {
    private EquipeRespository equipeRespository;
    private EquipeMapper equipeMapper;

    public ServiceEquipeImpl(EquipeRespository equipeRespository, EquipeMapper equipeMapper) {
        this.equipeRespository = equipeRespository;
        this.equipeMapper = equipeMapper;
    }

    @Override
    public ResponseDtoEquipe getEquipe(Long id) {

        return   equipeMapper.entityToDto(equipeRespository.findById(id).orElseThrow());
    }

    @Override
    public List<ResponseDtoEquipe> getAllEquipes() {
        List<equipe> equipes = equipeRespository.findAll();
        List<ResponseDtoEquipe> responseDtoequipes = new ArrayList<>();
        for (equipe equipe : equipes) {
            responseDtoequipes.add(equipeMapper.entityToDto(equipe));
        }

        return responseDtoequipes;
    }



    @Override
    public ResponseDtoEquipe addEquipe(RequestDtoEquipe requestDtoEquipe) {
        equipe equipe = equipeMapper.dtoToEntity(requestDtoEquipe);

        equipe saved = equipeRespository.save(equipe);
        return equipeMapper.entityToDto(saved);

    }

    @Override
    public ResponseDtoEquipe updateEquipe(Long id,RequestDtoEquipe requestDtoEquipe) {
        equipe equipe = equipeRespository.findById(id).orElseThrow();
        if(requestDtoEquipe.getCode()!= null)
            equipe.setCode(requestDtoEquipe.getCode());
        if(requestDtoEquipe.getLibelle()!= null)
            equipe.setLibelle(requestDtoEquipe.getLibelle());

        return equipeMapper.entityToDto( equipeRespository.save(equipe));
    }

    @Override
    public void deleteEquipe(Long id) {
        equipeRespository.deleteById(id);

    }
}
