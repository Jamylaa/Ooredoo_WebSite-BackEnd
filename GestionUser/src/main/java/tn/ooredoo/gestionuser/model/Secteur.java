package tn.ooredoo.gestionuser.model;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "idSecteur")
public class Secteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idSecteur;
        private String name;
        @ManyToOne
        //@JsonIgnore
        private Zone zone;
        @OneToMany(mappedBy = "secteur", cascade = CascadeType.ALL)
        private List<PoS> posList;
        @OneToOne
        private User chefSecteur;
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public Zone getZone() {return zone;}
    public void setZone(Zone zone) {this.zone = zone;}
    public void setIdSecteur(Long idSecteur) {this.idSecteur = idSecteur;}
    public Long getIdSecteur() {return idSecteur;}
}