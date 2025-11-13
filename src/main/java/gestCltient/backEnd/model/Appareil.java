package gestCltient.backEnd.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Appareil")
public class Appareil extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String marque;

    @Column(nullable = false)
    private String modele;

    @Column(unique = true, nullable = false)
    private String numSerie;






	@OneToMany(mappedBy = "appareil", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<DemandeReparation> demandesReparation= new ArrayList<DemandeReparation>();
}