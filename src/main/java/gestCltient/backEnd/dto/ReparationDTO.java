package gestCltient.backEnd.dto;



import gestCltient.backEnd.model.DemandeReparation;
import gestCltient.backEnd.model.PieceRechange;
import lombok.Getter;
import lombok.Setter;
import java.util.Date;

@Getter
@Setter
public class ReparationDTO {
    private Long id;
    private Date dateRep;
    private String description;
    //private String etat;
    private double tarifHMO;
    private double tempsMO;
    // Inclure l'objet complet DemandeReparation
    private DemandeReparation demandeReparation;

    // Inclure l'objet complet PieceRechange
    private PieceRechange pieceRechange;

}

