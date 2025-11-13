package gestCltient.backEnd.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Entity

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "PieceRechange")
public class PieceRechange extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private String nom;
    private double prixAchat;
    private double prixHT;
    private double prixTTC;

    @ManyToOne(optional = false)
    @JoinColumn(name = "type_piece_id", nullable = false) // Foreign key to TypePiece
    @JsonIgnore
    private TypePiece typePiece;



}
