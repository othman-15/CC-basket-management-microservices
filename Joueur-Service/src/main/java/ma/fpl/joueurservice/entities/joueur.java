package ma.fpl.joueurservice.entities;

import jakarta.persistence.*;
import lombok.*;
import ma.fpl.joueurservice.dto.ResponseDtoEquipe;


@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class joueur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String position;
    private int salaire;
    private int goals;
    private Long Idequipe;
    @Transient
    private ResponseDtoEquipe equipe;
}
