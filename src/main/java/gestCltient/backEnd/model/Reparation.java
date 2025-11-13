package gestCltient.backEnd.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Reparation")
public class Reparation extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date dateRep;

    private String description;
    private double tarifHMO;
    private double tempsMO;

    @ManyToOne
    @JoinColumn(name = "demande_reparation_id", nullable = false)
    private DemandeReparation demandeReparation;

   @ManyToOne
    @JoinColumn( name= "piece_rechange_id" ,nullable = false)
    private PieceRechange pieceRechange ;
}
