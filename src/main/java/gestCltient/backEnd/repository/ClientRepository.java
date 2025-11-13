package gestCltient.backEnd.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestCltient.backEnd.model.Client;


@Repository
public interface ClientRepository extends JpaRepository<Client,Long> {
	 // Trouver un client par son nom
    List<Client> findByNom(String nom);

    // Trouver un client par son numéro de téléphone
    Optional<Client> findByNumTel(String numTel);


}
