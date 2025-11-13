package gestCltient.backEnd.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="Factures")
public class Facture extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date date;

    private double montantTotal;


	@OneToOne
    @JoinColumn(name = "reparation_id", nullable = false)
    private Reparation reparation;
   
}
