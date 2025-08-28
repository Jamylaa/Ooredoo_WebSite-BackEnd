package tn.ooredoo.gestionformulaire.models;

import jakarta.persistence.*;
import lombok.Data;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
public class Field {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idField;
        private String name;
        private String type;

        private String label; // 🆕 Ajout du label

        @ElementCollection // 🆕 Pour stocker les options en base
        private List<String> options;

        @ManyToMany(mappedBy = "fields")
        private Set<Formulaire> formulaires = new HashSet<>();
}