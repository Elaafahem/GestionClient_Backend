package gestCltient.backEnd.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Authentification")
public class Login extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @Column(unique = true, nullable = false)
    private String username;

     private String motDePasse;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    
    public Login() {}

    
    public Login(String username, String motDePasse, Role role) {
        this.username = username;
        this.motDePasse = motDePasse;
        this.role = role;
    }
}
