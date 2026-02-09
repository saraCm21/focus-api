package com.focus.focus_api.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EntregaActividadRequest {

    @JsonProperty("id_entrega")
    private Integer idEntrega; 
    @JsonProperty("id_actividad")
    private int idActividad;
    @JsonProperty("id_estudiante")
    private int idEstudiante;   
    private String contenido;

    public EntregaActividadRequest() {
    }

    public EntregaActividadRequest(Integer idEntrega, int idActividad, int idEstudiante, String contenido) {
        this.idEntrega = idEntrega;
        this.idActividad = idActividad;
        this.idEstudiante = idEstudiante;
        this.contenido = contenido;
    }

    public Integer getIdEntrega() {
        return idEntrega;
    }

    public int getIdActividad() {
        return idActividad;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

}
