package tn.ooredoo.gestionformulaire.service.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.ooredoo.gestionformulaire.dto.FieldDTO;
import tn.ooredoo.gestionformulaire.models.Field;
import tn.ooredoo.gestionformulaire.repositories.FieldRepository;
import tn.ooredoo.gestionformulaire.service.FieldService;

import java.util.List;

@Service
public class FieldServiceImpl implements FieldService {
    @Autowired
    private FieldRepository fieldRepository;

//    public Field createField(FieldDTO dto) {
//        Field field = new Field();
//        field.setName(dto.getName());
//        field.setType(dto.getType());
//        return fieldRepository.save(field); }
    @Override
    public List<Field> getAllFields() {
        return fieldRepository.findAll();
    }

    @Override
    public Field createField(FieldDTO dto) {
        Field field = new Field();
        field.setName(dto.getName());
        field.setType(dto.getType());
        field.setLabel(dto.getLabel());
        field.setOptions(dto.getOptions());
        return fieldRepository.save(field);
    }

    @Override
    public Field updateField(Long idField, FieldDTO dto) {
        Field field = fieldRepository.findById(idField).orElseThrow();
        field.setName(dto.getName());
        field.setType(dto.getType());
        field.setLabel(dto.getLabel());
        field.setOptions(dto.getOptions());
        return fieldRepository.save(field);
    }

//    @Override
//    public Field updateField(Long idField, FieldDTO dto) {
//        Field field = fieldRepository.findById(idField).orElseThrow();
//        field.setName(dto.getName());
//        field.setType(dto.getType());
//        return fieldRepository.save(field);
//    }

    @Override
    public void deleteField(Long idField) {fieldRepository.deleteById(idField);}

}