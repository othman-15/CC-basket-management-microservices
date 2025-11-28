package ma.fpl.equipeservice.mappers;

import ma.fpl.equipeservice.dto.RequestDtoEquipe;
import ma.fpl.equipeservice.dto.ResponseDtoEquipe;
import ma.fpl.equipeservice.entities.equipe;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class EquipeMapper {
    public ResponseDtoEquipe entityToDto(equipe equipe) {
        ResponseDtoEquipe responseDtoEquipe = new ResponseDtoEquipe();
        BeanUtils.copyProperties(equipe, responseDtoEquipe);
        return responseDtoEquipe;
    }
    public equipe dtoToEntity(RequestDtoEquipe requestDtoEquipe) {
        equipe equipe = new equipe();
        BeanUtils.copyProperties(requestDtoEquipe, equipe);
        return equipe;
    }
}
