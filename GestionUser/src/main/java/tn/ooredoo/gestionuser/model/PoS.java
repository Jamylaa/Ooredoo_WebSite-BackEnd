package tn.ooredoo.gestionuser.model;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PoS {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idPoS;
        private String name;
        @ManyToOne
       // @JsonIgnore // Empêche la boucle lors de la sérialisation d'une zone
        private Secteur secteur;
        @OneToOne
         private User chefPoS;
}