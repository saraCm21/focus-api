package com.focus.focus_api.Service;

import java.util.ArrayList;

import com.focus.focus_api.Dto.ActividadConEstadoDTO;
import com.focus.focus_api.Dto.EntregaActividadRequest;
import com.focus.focus_api.Model.Actividad;

public interface ActividadService {

    /**
     * Retrieves an Actividad by its ID.
     *
     * @param id_actividad the ID of the Actividad to retrieve
     * @return the Actividad with the specified ID, or null if not found
     */
    Actividad getActividadById(int id_actividad);

    /**
     * Retrieves all Actividad records.
     *
     * @return a list of all Actividad records
     */
    ArrayList<Actividad> getActividadesByCurso(int idCurso);

    /**
     * Retrieves all Actividad records along with their status for a specific student in a course.
     *
     * @param idCurso the ID of the course
     * @param idEstudiante the ID of the student
     * @return a list of ActividadConEstadoDTO containing Actividad details and their status
     */
    ArrayList<ActividadConEstadoDTO> getActividadesByCursoYUsuario(int idCurso, int idEstudiante);

    /**
     * Saves or updates an activity submission.
     *
     * @param request the EntregaActividadRequest containing submission details
     */
    public void guardarEntrega(EntregaActividadRequest request);
}
