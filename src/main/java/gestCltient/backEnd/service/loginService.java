package gestCltient.backEnd.service;

import gestCltient.backEnd.exception.LoginNotFoundException;
import gestCltient.backEnd.model.Login;
import gestCltient.backEnd.repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class loginService {
    @Autowired
    private LoginRepository loginRepository;

    public Optional<Login> authenticate(String username, String motDePasse) {
        return loginRepository.findByUsernameAndMotDePasse(username, motDePasse);
    }

    public List<Login> getAllLogins() {
        return loginRepository.findAll();
    }

    public Login getLoginById(Long id) {
        return loginRepository.findById(id)
                .orElseThrow(() -> new LoginNotFoundException(id));
    }
}
