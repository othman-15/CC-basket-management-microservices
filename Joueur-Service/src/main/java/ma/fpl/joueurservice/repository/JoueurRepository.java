package ma.fpl.joueurservice.repository;

import ma.fpl.joueurservice.entities.joueur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface JoueurRepository extends JpaRepository<joueur,Long> {


    List<joueur> findAllByOrderByGoalsDesc();

}
