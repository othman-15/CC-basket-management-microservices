package ma.fpl.equipeservice.repository;

import ma.fpl.equipeservice.entities.equipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipeRespository extends JpaRepository<equipe,Long> {

}
