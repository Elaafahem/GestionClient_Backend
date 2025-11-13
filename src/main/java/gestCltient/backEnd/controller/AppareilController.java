package gestCltient.backEnd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import gestCltient.backEnd.exception.AppareilNotFoundException;
import gestCltient.backEnd.model.Appareil;
import gestCltient.backEnd.service.AppareilService;

import java.util.List;

@RestController

public class AppareilController {

    @Autowired
    private AppareilService appareilService;

    @PostMapping("/appareil")
    public Appareil newAppareil(@RequestBody Appareil newAppareil) {
        return appareilService.save(newAppareil);
    }

    @GetMapping("/appareils")
    public List<Appareil> getAllAppareils() {
        return appareilService.findAll();
    }

    @GetMapping("/appareils/{id}")
    public Appareil getAppareilById(@PathVariable Long id) {
        return appareilService.findById(id)
                .orElseThrow(() -> new AppareilNotFoundException(id));
    }

    @PutMapping("/appareil/{id}")
    public Appareil updateAppareil(@RequestBody Appareil newAppareil, @PathVariable Long id) {
        return appareilService.findById(id)
                .map(appareil -> {
                    appareil.setMarque(newAppareil.getMarque());
                    appareil.setModele(newAppareil.getModele());
                    appareil.setNumSerie(newAppareil.getNumSerie());
                    return appareilService.save(appareil);
                }).orElseThrow(() -> new AppareilNotFoundException(id));
    }

    @DeleteMapping("/appareil/{id}")
    public String deleteAppareil(@PathVariable Long id) {
        if (appareilService.findById(id).isEmpty()) {
            throw new AppareilNotFoundException(id);
        }
        appareilService.deleteById(id);
        return "Appareil with id " + id + " has been deleted successfully.";
    }
}
