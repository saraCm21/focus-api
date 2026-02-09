package com.focus.focus_api.Model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.*;

@Entity
@Table(name = "actividades")
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_actividad")
    private int id_actividad;

    @Column(name = "id_curso")
    private int idCurso;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "link_archivo")
    private String link_archivo;

    @Column(name = "fecha_asignacion")
    private LocalDate fecha_asignacion;

    @Column(name = "hora_asignacion")
    private LocalTime hora_asignacion;

    @Column(name = "fecha_entrega")
    private LocalDate fecha_entrega;

    @Column(name = "hora_entrega")
    private LocalTime hora_entrega;

    public Actividad() {

    }

    public int getId_actividad() {
        return id_actividad;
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

    public String getLink_archivo() {
        return link_archivo;
    }
    public void setLink_archivo(String link_archivo) {
        this.link_archivo = link_archivo;
    }

    public LocalDate getFecha_asignacion() {
        return fecha_asignacion;
    }
    public void setFecha_asignacion(LocalDate fecha_asignacion) {
        this.fecha_asignacion = fecha_asignacion;
    }

    public LocalTime getHora_asignacion() {
        return hora_asignacion;
    }
    public void setHora_asignacion(LocalTime hora_asignacion) {
        this.hora_asignacion = hora_asignacion;
    }

    public LocalDate getFecha_entrega() {
        return fecha_entrega;
    }
    public void setFecha_entrega(LocalDate fecha_entrega) {
        this.fecha_entrega = fecha_entrega;
    }

    public LocalTime getHora_entrega() {
        return hora_entrega;
    }
    public void setHora_entrega(LocalTime hora_entrega) {
        this.hora_entrega = hora_entrega;
    }


}
