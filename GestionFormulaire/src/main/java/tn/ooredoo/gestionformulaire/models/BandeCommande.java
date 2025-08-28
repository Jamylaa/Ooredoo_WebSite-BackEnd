package tn.ooredoo.gestionformulaire.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class BandeCommande {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idBC;
        private String libelle;
        private Integer quantite;
        private String typeProduit;
        private Double prixUnitaire;

        @ManyToMany
        @JoinTable(
                name = "bandecommande_formulaire",
                joinColumns = @JoinColumn(name = "id_bandecommande"),
                inverseJoinColumns = @JoinColumn(name = "id_formulaire")
        )
        private Set<Formulaire> formulaires = new HashSet<>();
    }