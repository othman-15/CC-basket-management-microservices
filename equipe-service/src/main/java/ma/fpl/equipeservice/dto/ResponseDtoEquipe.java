package ma.fpl.equipeservice.dto;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseDtoEquipe {
    private Long idSerie;
    private String code;
    private String libelle;
}
