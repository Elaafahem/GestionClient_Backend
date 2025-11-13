package gestCltient.backEnd.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PieceRechangeDTO {
    private Long id;
    private String code;
    private String nom;
    private double prixAchat;
    private double prixHT;
    private double prixTTC;
    private Long typePieceId;  // Référence à TypePiece pour simplifier la structure
}

