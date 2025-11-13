package gestCltient.backEnd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gestCltient.backEnd.model.Login;

import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<Login,Long> {
    Optional<Login> findByUsernameAndMotDePasse(String username, String motDePasse);
    Optional<Login> findById(Long id);
}
