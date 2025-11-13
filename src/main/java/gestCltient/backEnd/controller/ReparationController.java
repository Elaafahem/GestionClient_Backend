package gestCltient.backEnd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import gestCltient.backEnd.dto.ReparationDTO;
import gestCltient.backEnd.model.Reparation;
import gestCltient.backEnd.service.ReparationService;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
public class ReparationController {

    @Autowired
    private ReparationService reparationService;

    // Méthodes existantes

    @PostMapping("/reparation")
    public ReparationDTO newReparation(@RequestBody Reparation newReparation) {
        return reparationService.createReparation(newReparation);
    
    }

    @GetMapping("/reparations")
    public List<ReparationDTO> getAllReparations() {
        return reparationService.getAllReparations();
    }

    @GetMapping("/reparations/{id}")
    public ReparationDTO getReparationById(@PathVariable Long id) {
        return reparationService.getReparationById(id);
    }

    @PutMapping("/reparation/{id}")
    public ReparationDTO updateReparation(@RequestBody Reparation newReparation, @PathVariable Long id) {
        return reparationService.updateReparation(id, newReparation);
    }

    @DeleteMapping("/reparation/{id}")
    public String deleteReparation(@PathVariable Long id) {
        reparationService.deleteReparation(id);
        return "Reparation with id " + id + " has been deleted successfully.";
    }

    // Nouvelle méthode pour associer une réparation à une demande de réparation
    @PostMapping("/reparation/associate/{demandeReparationId}")
    public ReparationDTO createReparationWithDemande(@PathVariable Long demandeReparationId,
                                                     @RequestBody Reparation reparation) {
        return reparationService.createReparationWithDemande(demandeReparationId, reparation);
    }
}
