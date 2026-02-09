package com.focus.focus_api.Service;

import com.focus.focus_api.Model.Recurso;
import java.util.List;

public interface RecursoService {

    /**
     * Retrieves a list of Recurso entities by the specified idCurso.
     *
     * @param idCurso the idCurso to filter Recurso entities
     * @return a List of Recurso entities matching the idCurso
     */
    List<Recurso> getListRecursos(Integer idCurso);


}