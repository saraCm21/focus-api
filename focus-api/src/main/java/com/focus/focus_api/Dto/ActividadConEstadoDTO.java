package com.focus.focus_api.Dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ActividadConEstadoDTO {

    @JsonProperty("id_actividad")
    private int idActividad;
    @JsonProperty("id_curso")
    private int idCurso;
    private String titulo;
    private String descripcion;
    private String linkArchivo;
    @JsonProperty("fecha_asignacion")
    private LocalDate fechaAsignacion;
    @JsonProperty("hora_asignacion")
    private LocalTime horaAsignacion;
    @JsonProperty("fecha_entrega")
    private LocalDate fechaEntrega;
    @JsonProperty("hora_entrega")
    private LocalTime horaEntrega;
    @JsonProperty("id_entrega")
    private Integer idEntrega; 
    @JsonProperty("fecha_entrega_estudiante")
    private LocalDate fechaEntregaEstudiante;
    @JsonProperty("hora_entrega_estudiante")
    private LocalTime horaEntregaEstudiante;
    private String enlace;
    private String estado;

    public ActividadConEstadoDTO(int idActividad, int idCurso, String titulo,
                                 String descripcion, String linkArchivo,
                                 LocalDate fechaAsignacion, LocalTime horaAsignacion,
                                 LocalDate fechaEntrega, LocalTime horaEntrega, Integer idEntrega,
                                 LocalDate fechaEntregaEstudiante, LocalTime horaEntregaEstudiante, String enlace, String estado) {
        this.idActividad = idActividad;
        this.idCurso = idCurso;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.linkArchivo = linkArchivo;
        this.fechaAsignacion = fechaAsignacion;
        this.horaAsignacion = horaAsignacion;
        this.fechaEntrega = fechaEntrega;
        this.horaEntrega = horaEntrega;
        this.idEntrega = idEntrega;
        this.fechaEntregaEstudiante = fechaEntregaEstudiante;
        this.horaEntregaEstudiante = horaEntregaEstudiante;
        this.enlace = enlace;
        this.estado = estado;
    }

    public ActividadConEstadoDTO() {}


    public int getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(int idActividad) {
        this.idActividad = idActividad;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getLinkArchivo() {
        return linkArchivo;
    }

    public void setLinkArchivo(String linkArchivo) {
        this.linkArchivo = linkArchivo;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDate fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public LocalTime getHoraAsignacion() {
        return horaAsignacion;
    }

    public void setHoraAsignacion(LocalTime horaAsignacion) {
        this.horaAsignacion = horaAsignacion;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public LocalTime getHoraEntrega() {
        return horaEntrega;
    }

    public void setHoraEntrega(LocalTime horaEntrega) {
        this.horaEntrega = horaEntrega;
    }

    public Integer getIdEntrega() {
        return idEntrega;
    }

    public LocalDate getFechaEntregaEstudiante() {
        return fechaEntregaEstudiante;
    }

    public void setFechaEntregaEstudiante(LocalDate fechaEntregaEstudiante) {
        this.fechaEntregaEstudiante = fechaEntregaEstudiante;
    }

    public LocalTime getHoraEntregaEstudiante() {
        return horaEntregaEstudiante;
    }

    public void setHoraEntregaEstudiante(LocalTime horaEntregaEstudiante) {
        this.horaEntregaEstudiante = horaEntregaEstudiante;
    }

    public String getEnlace() {
        return enlace;
    }

    public void setEnlace(String enlace) {
        this.enlace = enlace;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}



