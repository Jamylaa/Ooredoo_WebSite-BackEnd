package tn.ooredoo.gestionforfait.model;
 import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Forfait {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idForfait;
    private String nom;
    private String data;
    private String prix;
    private String description;

}
