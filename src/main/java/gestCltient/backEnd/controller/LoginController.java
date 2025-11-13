package gestCltient.backEnd.controller;

import gestCltient.backEnd.exception.LoginNotFoundException;
import gestCltient.backEnd.model.Login;
import gestCltient.backEnd.service.loginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private loginService loginService;

//    @PostMapping("/login")
//    public ResponseEntity<String> login(@RequestParam String username, @RequestParam String motDePasse) {
//        Optional<Login> login = loginService.authenticate(username, motDePasse);
//        if (login.isPresent()) {
//            // If user is authenticated, store role in localStorage and redirect to the dashboard
//            Login user = login.get();
//            String role = user.getRole().name(); // get the role name
//            // Store the role in localStorage (e.g., in React you might use `localStorage.setItem('role', role);`)
//            return ResponseEntity.ok("Welcome to Dashboard");
//        } else {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid login or password");
//        }
//    }
@PostMapping("/login")
public ResponseEntity<?> login(@RequestParam String username, @RequestParam String motDePasse) {
    Optional<Login> login = loginService.authenticate(username, motDePasse);
    if (login.isPresent()) {
        Login user = login.get();
        String role = user.getRole().name(); // get the role name

        // Retourner un objet JSON avec les informations utilisateur
        return ResponseEntity.ok(Map.of(
                "message", "Connexion réussie",
                "username", username,
                "role", role
        ));
    } else {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid login or password");
    }
}

    @GetMapping("/logins")
    public ResponseEntity<List<Login>> getAllLogins() {
        List<Login> logins = loginService.getAllLogins();
        return ResponseEntity.ok(logins);
    }

    @GetMapping("/logins/{id}")
    public ResponseEntity<Login> getLoginById(@PathVariable Long id) {
        Login login = loginService.getLoginById(id);
        return ResponseEntity.ok(login);
    }

}
