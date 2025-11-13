package gestCltient.backEnd.service;

import gestCltient.backEnd.dto.ReparationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gestCltient.backEnd.dto.FactureDTO;
import gestCltient.backEnd.model.Facture;
import gestCltient.backEnd.model.Reparation;
import gestCltient.backEnd.repository.FactureRepository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FactureService {

    @Autowired
    private FactureRepository factureRepository;

//    public FactureDTO createFacture(FactureDTO factureDTO) {
//        if (factureDTO.getReparation() == null || factureDTO.getReparation().getId() == null) {
//            throw new IllegalArgumentException("La réparation est obligatoire pour créer une facture.");
//        }
//
//        // Crée une nouvelle instance de Facture
//        Facture facture = new Facture();
//        facture.setDate(factureDTO.getDate());
//        facture.setMontantTotal(factureDTO.getMontantTotal());
//
//        // Associer la réparation existante
//        Reparation reparation = factureDTO.getReparation(); // Vérification de l'existence non implémentée ici
//        facture.setReparation(reparation);
//
//        // Vérifiez si une facture existe déjà pour la demande de réparation
//        if (factureRepository.existsByReparationId(reparation.getId())) {
//            throw new IllegalStateException(
//                    "Une facture existe déjà pour cette demande de réparation."
//            );
//        }
//
//        // Sauvegarder la nouvelle facture
//        facture = factureRepository.save(facture);
//
//        // Convertir la facture en FactureDTO avant de la retourner
//        return convertToDTO(facture);
//    }
public FactureDTO createFacture(Facture facture) {
    Long reparationId = facture.getReparation().getId();

    // Vérifier si une fiche de réparation existe déjà pour cette demande
    Optional<Facture> existingReparation = factureRepository.findById(reparationId);

    if (existingReparation.isPresent()) {
        throw new IllegalStateException(
                "Une fiche de réparation existe déjà pour cette demande de réparation."
        );
    }
    if (facture.getDate() == null) {
        facture.setDate(new Date()); // Ajoute la date actuelle
    }
    // Sauvegarder la nouvelle réparation
    facture = factureRepository.save(facture);
    return convertToDTO(facture);
}



    public List<FactureDTO> getAllFactures() {
        return factureRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<FactureDTO> findById(Long id) {
        return factureRepository.findById(id).map(this::convertToDTO);
    }

    public Optional<FactureDTO> updateFacture(FactureDTO factureDTO, Long id) {
        return factureRepository.findById(id).map(facture -> {
            facture.setDate(factureDTO.getDate());
            facture.setMontantTotal(factureDTO.getMontantTotal());
            facture.setReparation(factureDTO.getReparation()); // Mise à jour de la relation avec Reparation

            factureRepository.save(facture);
            return convertToDTO(facture);
        });
    }

    public boolean deleteById(Long id) {
        if (factureRepository.existsById(id)) {
            factureRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private FactureDTO convertToDTO(Facture facture) {
        FactureDTO dto = new FactureDTO();
        dto.setId(facture.getId());
        dto.setDate(facture.getDate());
        dto.setMontantTotal(facture.getMontantTotal());
        dto.setReparation(facture.getReparation()); // Conversion du champ Reparation
        return dto;
    }
}
