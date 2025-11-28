package ma.fpl.joueurservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Transient;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseDtoJoueur {
    private Long id;
    private String nom;
    private String position;
    private int salaire;
    private int goals;
    @JsonIgnore
    private Long Idequipe;

    private ResponseDtoEquipe equipe;
}
