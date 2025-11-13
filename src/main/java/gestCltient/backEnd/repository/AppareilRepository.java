package gestCltient.backEnd.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestCltient.backEnd.model.Appareil;

@Repository
public interface AppareilRepository extends JpaRepository<Appareil,Long> {

	 // Trouver un appareil par numéro de série
    Optional<Appareil> findByNumSerie(String numSerie);

    // Trouver les appareils par marque et modèle
    List<Appareil> findByMarqueAndModele(String marque, String modele);

}
