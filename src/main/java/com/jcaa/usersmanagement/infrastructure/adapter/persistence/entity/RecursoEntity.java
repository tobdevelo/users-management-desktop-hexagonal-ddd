package com.jcaa.usersmanagement.infrastructure.adapter.persistence.entity;

//Entidad de Infraestructura: Representa la estructura exacta de la tabla en MySQL.
// A diferencia del modelo de dominio, esta clase sí puede tener anotaciones o lógica de base de datos.
public class RecursoEntity {
    private Integer idRecurso;
    private String tipo;
    private String descripcion;
    private String disponibilidad;

    // Constructor vacío obligatorio
    public RecursoEntity() {}

    // Constructor completo
    public RecursoEntity(Integer idRecurso, String tipo, String descripcion, String disponibilidad) {
        this.idRecurso = idRecurso;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.disponibilidad = disponibilidad;
    }

    // Getters y Setters estándar
    public Integer getIdRecurso() { return idRecurso; }
    public void setIdRecurso(Integer idRecurso) { this.idRecurso = idRecurso; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getDisponibilidad() { return disponibilidad; }
    public void setDisponibilidad(String disponibilidad) { this.disponibilidad = disponibilidad; }
}
