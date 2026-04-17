package com.crud.academycnotes.controller;

import com.crud.academycnotes.dto.NotaDTO;
import com.crud.academycnotes.model.Alumno;
import com.crud.academycnotes.model.Materia;
import com.crud.academycnotes.model.Nota;
import com.crud.academycnotes.repository.AlumnoRepository;
import com.crud.academycnotes.repository.MateriaRepository;
import com.crud.academycnotes.repository.NotaRepository;
import com.crud.academycnotes.service.NotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/notas")
public class NotaController {
    @Autowired
    private NotaService service;
    @Autowired
    private AlumnoRepository alumnoRepository;
    @Autowired
    private MateriaRepository materiaRepository;
    @Autowired
    private NotaRepository notaRepository;


    @GetMapping
    public List<Nota> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Nota obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public Nota crearNota(@RequestBody NotaDTO dto) {

        Alumno alumno = alumnoRepository.findById(dto.getAlumnoId())
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));

        Materia materia = materiaRepository.findById(dto.getMateriaId())
                .orElseThrow(() -> new RuntimeException("Materia no encontrada"));

        Nota nota = new Nota();
        nota.setValor(dto.getValor());
        nota.setFechaRegistro(LocalDate.now());
        nota.setAlumno(alumno);
        nota.setMateria(materia);

        return service.guardar(nota);
    }

    @PutMapping("/{id}")
    public Nota actualizar(@PathVariable Long id, @RequestBody Nota nota) {
        nota.setId(id);
        return service.guardar(nota);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
