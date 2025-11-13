package gestCltient.backEnd.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestCltient.backEnd.dto.TypePieceDTO;
import gestCltient.backEnd.model.TypePiece;
import gestCltient.backEnd.repository.TypePieceRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TypePieceService {

    @Autowired
    private TypePieceRepository typePieceRepository;

    public TypePieceDTO createTypePiece(TypePieceDTO typePieceDTO) {
        TypePiece typePiece = new TypePiece();
        typePiece.setTarifH(typePieceDTO.getTarifH());
        typePiece.setType(typePieceDTO.getType());
        typePieceRepository.save(typePiece);
        return typePieceDTO;
    }

    public List<TypePieceDTO> getAllTypePieces() {
        return typePieceRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TypePieceDTO getTypePieceById(Long id) {
        TypePiece typePiece = typePieceRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("TypePiece not found with id " + id));
        return convertToDTO(typePiece);
    }

    public TypePieceDTO updateTypePiece(Long id, TypePieceDTO typePieceDTO) {
        TypePiece existingTypePiece = typePieceRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("TypePiece not found with id " + id));

        existingTypePiece.setTarifH(typePieceDTO.getTarifH());
        existingTypePiece.setType(typePieceDTO.getType());
        typePieceRepository.save(existingTypePiece);
        return convertToDTO(existingTypePiece);
    }

    public void deleteTypePiece(Long id) {
        if (!typePieceRepository.existsById(id)) {
            throw new IllegalStateException("TypePiece not found with id " + id);
        }
        typePieceRepository.deleteById(id);
    }

    private TypePieceDTO convertToDTO(TypePiece typePiece) {
        TypePieceDTO dto = new TypePieceDTO();
        dto.setId(typePiece.getId());
        dto.setTarifH(typePiece.getTarifH());
        dto.setType(typePiece.getType());
        return dto;
    }
}
