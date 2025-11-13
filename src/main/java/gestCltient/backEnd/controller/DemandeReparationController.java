package gestCltient.backEnd.controller;

import gestCltient.backEnd.dto.DemandeReparationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import gestCltient.backEnd.exception.DemandeReparationNotFoundException;
import gestCltient.backEnd.model.DemandeReparation;
import gestCltient.backEnd.service.DemandeReparationService;

import java.util.List;

@RestController

public class DemandeReparationController {

    @Autowired
    private DemandeReparationService demandeReparationService;

    @PostMapping("/demande-reparation")
    public DemandeReparation newDemandeReparation(@RequestBody DemandeReparation newDemande) {
        return demandeReparationService.createDemandeReparation(newDemande);
    }

    @GetMapping("/demandes-reparation1")
    public List<DemandeReparation> getAllDemandes() {
        return demandeReparationService.findAll();
    }


    @GetMapping("/demandes-reparation2/{id}")
    public DemandeReparation getDemandeById(@PathVariable Long id) {
        return demandeReparationService.findById(id)
                .orElseThrow(() -> new DemandeReparationNotFoundException(id));
    }
    @GetMapping("/stats/irreparables")
    public long countDemandesIrreparables() {
        return demandeReparationService.countDemandesIrreparables();
    }

    @GetMapping("/stats/etat")
    public List<DemandeReparationDTO> getDemandesParEtat() {
        return demandeReparationService.getDemandesParEtat();
    }
    
    @PutMapping("/demande-reparation3/{id}")
    public DemandeReparation updateDemande(@RequestBody DemandeReparation newDemande, @PathVariable Long id) {
        return demandeReparationService.findById(id)
                .map(demande -> {
                    demande.setEtat(newDemande.getEtat());
                    return demandeReparationService.save(demande);
                }).orElseThrow(() -> new DemandeReparationNotFoundException(id));
    }

    @DeleteMapping("/demande-reparation4/{id}")
    public String deleteDemande(@PathVariable Long id) {
        if (demandeReparationService.findById(id).isEmpty()) {
            throw new DemandeReparationNotFoundException(id);
        }
        demandeReparationService.deleteById(id);
        return "Demande de réparation with id " + id + " has been deleted successfully.";
    }
}
