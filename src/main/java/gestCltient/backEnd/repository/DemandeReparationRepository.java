package gestCltient.backEnd.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import gestCltient.backEnd.dto.DemandeReparationDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import gestCltient.backEnd.model.DemandeReparation;


@Repository
public interface DemandeReparationRepository extends JpaRepository<DemandeReparation,Long> {
	   // Trouver toutes les demandes de réparation par ID de client
    List<DemandeReparation> findByClientId(Long clientId);

    // Trouver toutes les demandes de réparation par état
    List<DemandeReparation> findByEtat(String etat);

    // Trouver les demandes de réparation entre deux dates
    List<DemandeReparation> findByDateDepotAppareilBetween(Date startDate, Date endDate);
    
 // Vérifie si une demande de réparation en cours existe pour un appareil donné
    Optional<DemandeReparation> findByAppareilIdAndEtat(Long appareilId, String etat);

    // Liste toutes les demandes de réparation pour un appareil
    List<DemandeReparation> findByAppareilId(Long appareilId);

    @Query("SELECT COUNT(d) FROM DemandeReparation d WHERE d.etat = :etat")
    long countByEtat(@Param("etat") String etat);

    @Query("SELECT new gestCltient.backEnd.dto.DemandeReparationDTO(d.etat, COUNT(d)) FROM DemandeReparation d GROUP BY d.etat")
    List<DemandeReparationDTO> getDemandesParEtat();

}
