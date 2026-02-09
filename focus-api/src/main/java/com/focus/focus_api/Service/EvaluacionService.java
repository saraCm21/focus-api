package com.focus.focus_api.Service;

import com.focus.focus_api.Model.Evaluacion;
import java.util.List;

public interface EvaluacionService {

    // Listar todas las evaluaciones de un curso específico
    List<Evaluacion> listarEvaluacionesPorCurso(Integer idCurso);

}