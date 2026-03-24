package com.dev.cursosapi.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Curso {

    @NotNull(message = "id no puede ser nulo")
    private Integer id;
    @NotBlank(message = "nombre no puede estar vacio")
    private String nombre;
    @NotBlank(message = "nombre del docente no puede estar vacio")
    private String docente;
    @NotNull(message = "horas no pueden ser nulas")
    private Integer horas;

    public Curso(){

    }
    public Curso(Integer id, String nombre, String docente, Integer horas){

        this.id = id;
        this.nombre = nombre;
        this.docente = docente;
        this.horas = horas;
    };

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocente() {
        return docente;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }

    public Integer getHoras() {
        return horas;
    }

    public void setHoras(Integer horas) {
        this.horas = horas;
    }
}
