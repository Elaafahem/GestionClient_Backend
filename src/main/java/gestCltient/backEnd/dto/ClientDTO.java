package gestCltient.backEnd.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientDTO {
    private Long id;
    private String nom;
    private String adresse;
    private String numTel;
}
