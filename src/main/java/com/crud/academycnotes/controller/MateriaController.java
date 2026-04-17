package com.crud.academycnotes.controller;

import com.crud.academycnotes.model.Materia;
import com.crud.academycnotes.service.MateriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materias")
public class MateriaController {
    @Autowired
    private MateriaService service;

    @GetMapping
    public List<Materia> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Materia obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public Materia crear(@RequestBody Materia materia) {
        return service.guardar(materia);
    }

    @PutMapping("/{id}")
    public Materia actualizar(@PathVariable Long id, @RequestBody Materia materia) {
        materia.setId(id);
        return service.guardar(materia);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
