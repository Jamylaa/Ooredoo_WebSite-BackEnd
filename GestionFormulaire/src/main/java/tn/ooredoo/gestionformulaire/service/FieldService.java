package tn.ooredoo.gestionformulaire.service;

import tn.ooredoo.gestionformulaire.dto.FieldDTO;
import tn.ooredoo.gestionformulaire.models.Field;

import java.util.List;

public interface FieldService {
    Field createField(FieldDTO dto);
    List<Field> getAllFields();
    Field updateField(Long idField, FieldDTO dto);
    void deleteField(Long idField);
}
