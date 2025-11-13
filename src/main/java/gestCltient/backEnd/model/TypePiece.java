package gestCltient.backEnd.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="TypePiece")
public class TypePiece extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double tarifH;
    private String type;

    @OneToMany(mappedBy = "typePiece", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<PieceRechange> piecesRechange;



}

