package gestCltient.backEnd.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestCltient.backEnd.model.Facture;
@Repository
public interface FactureRepository  extends JpaRepository<Facture,Long> {

    @EntityGraph(attributePaths = {"reparation.demandeReparation", "reparation.pieceRechange"})
    Optional<Facture> findById(Long id);

    // Trouver les factures émises à partir d'une certaine date
    List<Facture> findByDateAfter(Date date);

    // Trouver les factures par montant total supérieur à un seuil
    List<Facture> findByMontantTotalGreaterThan(double montant);
    boolean existsByReparationId(Long reparationId);
}
