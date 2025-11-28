package ma.fpl.equipeservice.service;

import ma.fpl.equipeservice.dto.RequestDtoEquipe;
import ma.fpl.equipeservice.dto.ResponseDtoEquipe;

import java.util.List;

public interface IServiceEquipe {
    public ResponseDtoEquipe getEquipe(Long id);
    public List<ResponseDtoEquipe> getAllEquipes();
    public ResponseDtoEquipe addEquipe(RequestDtoEquipe requestDtoEquipe);
    public  ResponseDtoEquipe updateEquipe(Long id,RequestDtoEquipe requestDtoEquipe);
    public void deleteEquipe(Long id);

}
