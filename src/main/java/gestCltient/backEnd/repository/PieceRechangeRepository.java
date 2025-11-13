package gestCltient.backEnd.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestCltient.backEnd.model.PieceRechange;
@Repository
public interface PieceRechangeRepository extends JpaRepository<PieceRechange,Long>  {

	 // Trouver une pièce par son code unique
    Optional<PieceRechange> findByCode(String code);

    // Trouver les pièces par un prix supérieur à un certain seuil
    List<PieceRechange> findByPrixTTCGreaterThan(double prix);

    // Trouver les pièces d'un type spécifique
    List<PieceRechange> findByTypePieceId(Long typePieceId);
}
