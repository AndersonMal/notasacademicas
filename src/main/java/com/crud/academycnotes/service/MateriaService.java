package com.crud.academycnotes.service;

import com.crud.academycnotes.model.Materia;
import com.crud.academycnotes.repository.MateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MateriaService {
    @Autowired
    private MateriaRepository materiaRepository;

    public List<Materia> listar() {
        return materiaRepository.findAll();
    }

    public Materia obtener(Long id) {
        return materiaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
    }

    public Materia guardar(Materia materia) {
        return materiaRepository.save(materia);
    }

    public void eliminar(Long id) {
        materiaRepository.deleteById(id);
    }
}
