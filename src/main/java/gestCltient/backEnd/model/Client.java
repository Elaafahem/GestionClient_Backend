package gestCltient.backEnd.model;



import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Clients")
public class Client extends BaseEntity {
@Id
@GeneratedValue (strategy = GenerationType.IDENTITY)
	private long id;

@Column(name="nom" ,length=200,unique=true,nullable=false)
	private String nom;

@Column(name="adresse" ,length=200,nullable=false)
	private String adresse;

@Column(name="numTel" ,unique=true ,length=200,nullable=false)
	private String numTel;


@OneToMany(mappedBy = "client" , cascade = CascadeType.ALL)
@JsonIgnore
private List<DemandeReparation> demandesReparation=new ArrayList<DemandeReparation>();



}
