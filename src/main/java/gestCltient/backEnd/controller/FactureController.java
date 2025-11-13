package gestCltient.backEnd.controller;

import gestCltient.backEnd.model.Facture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import gestCltient.backEnd.dto.FactureDTO;
import gestCltient.backEnd.exception.FactureNotFoundException;
import gestCltient.backEnd.service.FactureService;

import java.util.List;

@RestController

public class FactureController {

    @Autowired
    private FactureService factureService;

    @PostMapping("/facture")
    public FactureDTO createFacture(@RequestBody Facture newFacture) {
        return factureService.createFacture(newFacture);
    }

    @GetMapping("/factures")
    public List<FactureDTO> getAllFactures() {
        return factureService.getAllFactures();
    }

    @GetMapping("/factures/{id}")
    public FactureDTO getFactureById(@PathVariable Long id) {
        return factureService.findById(id)
                .orElseThrow(() -> new FactureNotFoundException(id));
    }

    @PutMapping("/facture/{id}")
    public FactureDTO updateFacture(@RequestBody FactureDTO newFacture, @PathVariable Long id) {
        return factureService.updateFacture(newFacture, id)
                .orElseThrow(() -> new FactureNotFoundException(id));
    }

    @DeleteMapping("/facture/{id}")
    public String deleteFacture(@PathVariable Long id) {
        if (!factureService.deleteById(id)) {
            throw new FactureNotFoundException(id);
        }
        return "Facture with id " + id + " has been deleted successfully.";
    }
}
