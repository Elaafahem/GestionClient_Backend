package gestCltient.backEnd.service;


import gestCltient.backEnd.dto.DemandeReparationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestCltient.backEnd.model.DemandeReparation;
import gestCltient.backEnd.repository.DemandeReparationRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DemandeReparationService {

    @Autowired
    private DemandeReparationRepository demandeReparationRepository;

    public List<DemandeReparation> findAll() {
        return demandeReparationRepository.findAll();
    }

    public Optional<DemandeReparation> findById(Long id) {
        return demandeReparationRepository.findById(id);
    }

    public DemandeReparation save(DemandeReparation demandeReparation) {
        return demandeReparationRepository.save(demandeReparation);
    }

    public void deleteById(Long id) {
        demandeReparationRepository.deleteById(id);
    }
    
    public DemandeReparation createDemandeReparation(DemandeReparation demandeReparation) {
        Long appareilId = demandeReparation.getAppareil().getId();

        // Vérifier s'il existe une demande en cours pour le même appareil
        Optional<DemandeReparation> demandeEnCours = demandeReparationRepository
                .findByAppareilIdAndEtat(appareilId, "En cours");

        if (demandeEnCours.isPresent()) {
            throw new IllegalStateException(
                    "Une demande de réparation est déjà en cours pour cet appareil."
            );
        }

        // Sauvegarde de la nouvelle demande si aucune n'est en cours
        return demandeReparationRepository.save(demandeReparation);
    }
    public DemandeReparation updateEtatDemande(Long id, String nouvelEtat) {
        // Récupérer la demande par ID
        DemandeReparation demande = demandeReparationRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Demande non trouvée avec l'ID : " + id));

        // Mettre à jour l'état
        demande.setEtat(nouvelEtat);

        // Sauvegarder la mise à jour
        return demandeReparationRepository.save(demande);
    }



    public long countDemandesIrreparables() {
        return demandeReparationRepository.countByEtat("Irréparable");

    }

    public List<DemandeReparationDTO> getDemandesParEtat() {
        return demandeReparationRepository.getDemandesParEtat();
    }
}

