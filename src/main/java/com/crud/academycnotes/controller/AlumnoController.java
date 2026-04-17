package com.crud.academycnotes.controller;

import com.crud.academycnotes.model.Alumno;
import com.crud.academycnotes.service.AlumnoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {
    @Autowired
    private AlumnoService service;

    @GetMapping
    public List<Alumno> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Alumno obtener(@Valid @PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public Alumno crear(@Valid @RequestBody Alumno alumno) {
        return service.guardar(alumno);
    }

    @PutMapping("/{id}")
    public Alumno actualizar(@Valid @PathVariable Long id, @RequestBody Alumno alumno) {
        alumno.setId(id);
        return service.guardar(alumno);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@Valid @PathVariable Long id) {
        service.eliminar(id);
    }
}
