package gestCltient.backEnd.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppareilDTO {
    private Long id;
    private String marque;
    private String modele;
    private String numSerie;
}