package tn.ooredoo.gestionformulaire.dto;

import lombok.Data;

import java.util.Set;

@Data

public class FormulaireDTO {

    private Long idFormulaire;
    private String title;
    private Set<Long> fieldIds; // Pour liaison via ID côté frontend
}
