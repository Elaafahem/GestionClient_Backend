package gestCltient.backEnd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import gestCltient.backEnd.dto.TypePieceDTO;
import gestCltient.backEnd.service.TypePieceService;

import java.util.List;

@RestController

public class TypePieceController {

    @Autowired
    private TypePieceService typePieceService;

    @PostMapping("/type-piece")
    public TypePieceDTO newTypePiece(@RequestBody TypePieceDTO newTypePieceDTO) {
        return typePieceService.createTypePiece(newTypePieceDTO);
    }

    @GetMapping("/types-piece")
    public List<TypePieceDTO> getAllTypesPiece() {
        return typePieceService.getAllTypePieces();
    }

    @GetMapping("/types-piece/{id}")
    public TypePieceDTO getTypePieceById(@PathVariable Long id) {
        return typePieceService.getTypePieceById(id);
    }

    @PutMapping("/type-piece/{id}")
    public TypePieceDTO updateTypePiece(@RequestBody TypePieceDTO newTypePieceDTO, @PathVariable Long id) {
        return typePieceService.updateTypePiece(id, newTypePieceDTO);
    }

    @DeleteMapping("/type-piece/{id}")
    public String deleteTypePiece(@PathVariable Long id) {
        typePieceService.deleteTypePiece(id);
        return "TypePiece with id " + id + " has been deleted successfully.";
    }
}
