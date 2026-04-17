package com.crud.academycnotes.service;

import com.crud.academycnotes.model.Nota;
import com.crud.academycnotes.repository.NotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaService {
    @Autowired
    private NotaRepository notaRepository;

    public List<Nota> listar() {
        return notaRepository.findAll();
    }

    public Nota obtener(Long id) {
        return notaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
    }

    public Nota guardar(Nota nota) {
        return notaRepository.save(nota);
    }

    public void eliminar(Long id) {
        notaRepository.deleteById(id);
    }
}
