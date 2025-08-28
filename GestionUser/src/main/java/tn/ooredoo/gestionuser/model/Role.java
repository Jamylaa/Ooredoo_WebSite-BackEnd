package tn.ooredoo.gestionuser.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRole;
    @Column(unique = true, nullable = false)
    private String name; // "ADMIN", "PARTNER", "ChefRegion","chefSecteur", "chefPoS","chefZone"

    }