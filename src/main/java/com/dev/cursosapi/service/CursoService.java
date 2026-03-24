package com.dev.cursosapi.service;

import com.dev.cursosapi.model.Curso;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CursoService {

    private List<Curso> listarCursos = new ArrayList<>();
    private String[] modalidades = {"PRESENCIAL", "ONLINE", "HIBRIDO"};


    public CursoService() {

        listarCursos.add(new Curso(1, "FULL STACK I", "MARCELO CRISOSTOMO", 100));
        listarCursos.add(new Curso(2, "PROGRAMACION ORIENTADA A OBJETOS", "ANDRES CASTRO", 90));
        listarCursos.add(new Curso(3, "BASE DE DATOS RELACIONALES", "PATRICIA SOTO", 120));
        listarCursos.add(new Curso(4, "ARQUITECTURA DE SOFTWARE", "RODRIGO MUÑOZ", 80));
        listarCursos.add(new Curso(5, "DESARROLLO DE APLICACIONES MOVILES", "CLAUDIA REYES", 110));
        listarCursos.add(new Curso(6, "CALIDAD DE SOFTWARE Y TESTING", "FELIPE GARRIDO", 75));
        listarCursos.add(new Curso(7, "EXPERIENCIA DE USUARIO (UX/UI)", "VALENTINA LARA", 60));
        listarCursos.add(new Curso(8, "SEGURIDAD INFORMATICA", "SEBASTIAN PEÑA", 95));
        listarCursos.add(new Curso(9, "METODOLOGIAS AGILES", "JAVIERA MORALES", 50));
        listarCursos.add(new Curso(10, "INTELIGENCIA ARTIFICIAL", "IGNACIO FUENTES", 130));

    }

    public List<Curso> obtenerListas(){
        return listarCursos;
    }

    public String[] obtenerModalidades(){
        return modalidades;
    }

    public Curso guardadCurso(Curso curso){

        listarCursos.add(curso);
        return curso;
    }

}
