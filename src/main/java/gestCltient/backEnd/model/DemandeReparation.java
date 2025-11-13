package gestCltient.backEnd.model;



import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Table(name = "DemandeReparation")
public class DemandeReparation extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date dateDepotAppareil;

    @Temporal(TemporalType.DATE)
    private Date datePrevueRep;

    private String etat="En cours";
    private String symptomesPanne;

    @ManyToOne
  @JoinColumn(name = "client_id", nullable = false)
 private Client client;

    @ManyToOne
  @JoinColumn(name = "appareil_id", nullable = false)
   private Appareil appareil;

  //  @OneToOne(mappedBy = "demandeReparation")

   // private Reparation reparation;


	@OneToMany(mappedBy = "demandeReparation", cascade = CascadeType.ALL, orphanRemoval = true)
   // @JsonManagedReference
    @JsonIgnore
    private List<Reparation> reparations = new ArrayList<>();

}
