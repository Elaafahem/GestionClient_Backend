package gestCltient.backEnd.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class DemandeReparationDTO {
    private Long id;
    private Date dateDepotAppareil;
    private Date datePrevueRep;
    private String etat;
    private String symptomesPanne;
    private Long clientId;   
    private Long appareilId;

    private long count;
    // Constructeur pour les requêtes JPQL
    public DemandeReparationDTO(String etat, long count) {
        this.etat = etat;
        this.count = count;
    }
}
