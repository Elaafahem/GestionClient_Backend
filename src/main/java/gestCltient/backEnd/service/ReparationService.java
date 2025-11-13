package gestCltient.backEnd.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestCltient.backEnd.dto.*;
import gestCltient.backEnd.model.*;
import gestCltient.backEnd.repository.DemandeReparationRepository;
import gestCltient.backEnd.repository.ReparationRepository;
import gestCltient.backEnd.exception.ReparationNotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReparationService {

    @Autowired
    private ReparationRepository reparationRepository;

    @Autowired
    private DemandeReparationRepository demandeReparationRepository;

    // Méthodes existantes

//    public ReparationDTO createReparation(Reparation reparation) {
//        Long demandeReparationId = reparation.getDemandeReparation().getId();
//        Long pieceRechangeId = reparation.getPieceRechange().getId();
//
//        // Vérifier si une fiche de réparation existe déjà pour cette demande
//        Optional<Reparation> existingReparation = reparationRepository.findByDemandeReparationId(demandeReparationId);
//        DemandeReparation demande = reparation.getDemandeReparation();
//        if (demande != null) {
//            // Changez l'état de la demande à "Réparé"
//            demande.setEtat("Réparé");
//            demandeReparationRepository.save(demande); // Sauvegardez la mise à jour de l'état
//        }
//        if (existingReparation.isPresent()) {
//            throw new IllegalStateException(
//                    "Une fiche de réparation existe déjà pour cette demande de réparation."
//            );
//        }
//
//        // Sauvegarder la nouvelle réparation
//        reparation = reparationRepository.save(reparation);
//        return convertToDTO(reparation);
//    }
public ReparationDTO createReparation(Reparation reparation) {
    Long demandeReparationId = reparation.getDemandeReparation().getId();

    // Vérifier si une fiche de réparation existe déjà pour cette demande
    Optional<Reparation> existingReparation = reparationRepository.findByDemandeReparationId(demandeReparationId);
    DemandeReparation demande = reparation.getDemandeReparation();
    if (demande != null) {
        // Vérifie si l'état actuel est "En cours"
        if ("En cours".equals(demande.getEtat())) {
            // Change l'état de la demande à "Terminée"
            demande.setEtat("Terminée");
            demandeReparationRepository.save(demande); // Sauvegardez la mise à jour de l'état
        } else {
            throw new IllegalStateException(
                    "La demande n'est pas en cours, impossible de la terminer."
            );
        }
    }

    if (existingReparation.isPresent()) {
        throw new IllegalStateException(
                "Une fiche de réparation existe déjà pour cette demande de réparation."
        );
    }

    // Sauvegarder la nouvelle réparation
    reparation = reparationRepository.save(reparation);
    return convertToDTO(reparation);
}


    public List<ReparationDTO> getAllReparations() {
        return reparationRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ReparationDTO getReparationById(Long id) {
        Reparation reparation = reparationRepository.findById(id)
                .orElseThrow(() -> new ReparationNotFoundException(id));
        return convertToDTO(reparation);
    }

    public ReparationDTO updateReparation(Long id, Reparation reparation) {
        Reparation existingReparation = reparationRepository.findById(id)
                .orElseThrow(() -> new ReparationNotFoundException(id));

        existingReparation.setDateRep(reparation.getDateRep());
        existingReparation.setDescription(reparation.getDescription());
        existingReparation.setTarifHMO(reparation.getTarifHMO());
        existingReparation.setTempsMO(reparation.getTempsMO());
        existingReparation.setPieceRechange(reparation.getPieceRechange());

        reparationRepository.save(existingReparation);
        return convertToDTO(existingReparation);
    }

    public void deleteReparation(Long id) {
        if (!reparationRepository.existsById(id)) {
            throw new ReparationNotFoundException(id);
        }
        reparationRepository.deleteById(id);
    }

    public ReparationDTO createReparationWithDemande(Long demandeReparationId, Reparation reparation) {
        DemandeReparation demandeReparation = demandeReparationRepository.findById(demandeReparationId)
                .orElseThrow(() -> new IllegalStateException("DemandeReparation non trouvée avec l'ID : " + demandeReparationId));

        reparation.setDemandeReparation(demandeReparation);

        Reparation savedReparation = reparationRepository.save(reparation);

        return convertToDTO(savedReparation);
    }

    private ReparationDTO convertToDTO(Reparation reparation) {
        ReparationDTO dto = new ReparationDTO();
        dto.setId(reparation.getId());
        dto.setDateRep(reparation.getDateRep());
        dto.setDescription(reparation.getDescription());
        dto.setTarifHMO(reparation.getTarifHMO());
        dto.setTempsMO(reparation.getTempsMO());

        // Inclure l'objet complet DemandeReparation
        dto.setDemandeReparation(reparation.getDemandeReparation());

        // Inclure l'objet complet PieceRechange
        dto.setPieceRechange(reparation.getPieceRechange());

        return dto;
    }

}
