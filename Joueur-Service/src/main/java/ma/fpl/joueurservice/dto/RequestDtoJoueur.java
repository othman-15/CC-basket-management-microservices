package ma.fpl.joueurservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestDtoJoueur {

    private String nom;
    private String position;
    private int salaire;
    private int goals;
    @JsonIgnore
    private Long Idequipe;

    private ResponseDtoEquipe equipe;
}
