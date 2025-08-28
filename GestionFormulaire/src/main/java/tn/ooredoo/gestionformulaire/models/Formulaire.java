package tn.ooredoo.gestionformulaire.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class Formulaire {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String title;

        @ManyToMany
        @JoinTable(
                name = "formulaire_field",
                joinColumns = @JoinColumn(name = "id_formulaire"),
                inverseJoinColumns = @JoinColumn(name = "id_field")
        )
        private Set<Field> fields = new HashSet<>();

        @ManyToMany(mappedBy = "formulaires")
        private Set<BandeCommande> bandesCommande = new HashSet<>();
    }

