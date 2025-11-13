package gestCltient.backEnd.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestCltient.backEnd.model.PieceRechange;
import gestCltient.backEnd.model.TypePiece;
import gestCltient.backEnd.repository.PieceRechangeRepository;
import gestCltient.backEnd.repository.TypePieceRepository;
import gestCltient.backEnd.exception.PieceRechangeNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PieceRechangeService {

    @Autowired
    private PieceRechangeRepository pieceRechangeRepository;

    @Autowired
    private TypePieceRepository typePieceRepository;

    public PieceRechange createPieceRechange(PieceRechange piece) {
        TypePiece typePiece = typePieceRepository.findById(piece.getTypePiece().getId())
                .orElseThrow(() -> new RuntimeException("TypePiece not found with ID: " + piece.getTypePiece().getId()));
        piece.setTypePiece(typePiece);
        return pieceRechangeRepository.save(piece);
    }

    public List<PieceRechange> getAllPieces() {
        return pieceRechangeRepository.findAll();
    }

    public PieceRechange getPieceRechangeById(Long id) {
        return pieceRechangeRepository.findById(id)
                .orElseThrow(() -> new PieceRechangeNotFoundException(id));
    }

    public PieceRechange updatePieceRechange(Long id, PieceRechange piece) {
        PieceRechange existingPiece = pieceRechangeRepository.findById(id)
                .orElseThrow(() -> new PieceRechangeNotFoundException(id));

        existingPiece.setCode(piece.getCode());
        existingPiece.setNom(piece.getNom());
        existingPiece.setPrixAchat(piece.getPrixAchat());
        existingPiece.setPrixHT(piece.getPrixHT());
        existingPiece.setPrixTTC(piece.getPrixTTC());

        // Mettre à jour l'association avec TypePiece
        if (piece.getTypePiece() != null) {
            TypePiece typePiece = typePieceRepository.findById(piece.getTypePiece().getId())
                    .orElseThrow(() -> new RuntimeException("TypePiece not found with ID: " + piece.getTypePiece().getId()));
            existingPiece.setTypePiece(typePiece);
        }

        return pieceRechangeRepository.save(existingPiece);
    }

    public void deletePieceRechange(Long id) {
        if (!pieceRechangeRepository.existsById(id)) {
            throw new PieceRechangeNotFoundException(id);
        }
        pieceRechangeRepository.deleteById(id);
    }
}
