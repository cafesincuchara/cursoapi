package com.dev.cursosapi.controller;


import com.dev.cursosapi.model.Curso;
import com.dev.cursosapi.service.CursoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("api/v1/cursos")
public class CursoController {

    private final CursoService service;


    @GetMapping
    public List<Curso> obtenerCursos(){
        return service.obtenerListas();
    }

    @GetMapping("/modalidades")
    public String[] obtenerModalidades(){
        return service.obtenerModalidades();
    }

    @PostMapping
    public Curso agregarCurso(@Valid @RequestBody Curso curso){
        return service.guardadCurso(curso);
    }

}
