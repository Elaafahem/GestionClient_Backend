package gestCltient.backEnd.repository;

import gestCltient.backEnd.model.Reparation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReparationRepository extends JpaRepository<Reparation, Long> {

    List<Reparation> findByDateRepBetween(Date startDate, Date endDate);

    List<Reparation> findByTarifHMOGreaterThan(double tarif);

    List<Reparation> findByDemandeReparationEtat(String etat);

    Optional<Reparation> findByDemandeReparationId(Long demandeReparationId);
}
