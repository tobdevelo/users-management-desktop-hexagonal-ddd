package com.jcaa.usersmanagement.domain.model;

public class Recurso {
    private Integer idRecurso;
    private String tipo;
    private String descripcion;
    private String disponibilidad;

    public Recurso() {}

    public Recurso(Integer idRecurso, String tipo, String descripcion, String disponibilidad) {
        this.idRecurso = idRecurso;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.disponibilidad = disponibilidad;
    }

    public Integer getIdRecurso() { return idRecurso; }
    public void setIdRecurso(Integer idRecurso) { this.idRecurso = idRecurso; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getDisponibilidad() { return disponibilidad; }
    public void setDisponibilidad(String disponibilidad) { this.disponibilidad = disponibilidad; }
}