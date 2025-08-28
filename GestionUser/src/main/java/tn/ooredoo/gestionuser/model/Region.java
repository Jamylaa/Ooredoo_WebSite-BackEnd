package tn.ooredoo.gestionuser.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.Data;
 import jakarta.persistence.CascadeType;
import java.util.List;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIdentityInfo(
        generator = ObjectIdGenerators.PropertyGenerator.class,
        property = "idRegion")
public class Region {
         @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idRegion;
        private String name;
        @OneToMany(mappedBy = "region", cascade = CascadeType.ALL)
        @JsonIgnore
        private List<Zone> zones;
        @OneToOne
         private User chefRegion;
    }