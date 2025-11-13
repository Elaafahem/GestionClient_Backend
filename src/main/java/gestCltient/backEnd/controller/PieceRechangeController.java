package gestCltient.backEnd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import gestCltient.backEnd.model.PieceRechange;
import gestCltient.backEnd.service.PieceRechangeService;

import java.util.List;

@RestController
public class PieceRechangeController {

    @Autowired
    private PieceRechangeService pieceRechangeService;

    @PostMapping("/piece-rechange")
    public PieceRechange createPieceRechange(@RequestBody PieceRechange piece) {
        return pieceRechangeService.createPieceRechange(piece);
    }

    @GetMapping("/pieces-rechange")
    public List<PieceRechange> getAllPiecesRechange() {
        return pieceRechangeService.getAllPieces();
    }

    @GetMapping("/pieces-rechange/{id}")
    public PieceRechange getPieceRechangeById(@PathVariable Long id) {
        return pieceRechangeService.getPieceRechangeById(id);
    }

    @PutMapping("/piece-rechange/{id}")
    public PieceRechange updatePieceRechange(@RequestBody PieceRechange newPieceRechange, @PathVariable Long id) {
        return pieceRechangeService.updatePieceRechange(id, newPieceRechange);
    }

    @DeleteMapping("/piece-rechange/{id}")
    public String deletePieceRechange(@PathVariable Long id) {
        pieceRechangeService.deletePieceRechange(id);
        return "Piece de rechange with id " + id + " has been deleted successfully.";
    }
}
