package gestCltient.backEnd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestCltient.backEnd.model.TypePiece;

@Repository
public interface TypePieceRepository extends JpaRepository<TypePiece,Long> {

    // Trouver les types de pièces avec un tarif horaire supérieur à un certain seuil
    List<TypePiece> findByTarifHGreaterThan(double tarif);

    // Trouver les types de pièces par type (description)
    List<TypePiece> findByType(String type);
}
