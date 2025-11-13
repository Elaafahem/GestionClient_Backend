package gestCltient.backEnd.dto;



import gestCltient.backEnd.model.Reparation;
import lombok.Getter;
import lombok.Setter;
import java.util.Date;

@Getter
@Setter
public class FactureDTO {
    private Long id;
    private Date date;
    private double montantTotal;

    private Reparation reparation;
    
}

