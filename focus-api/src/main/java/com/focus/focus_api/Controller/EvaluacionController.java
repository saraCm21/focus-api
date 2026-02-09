package com.focus.focus_api.Controller;


import com.focus.focus_api.Model.Evaluacion;
import com.focus.focus_api.Service.EvaluacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @GetMapping("/curso/{idCurso}")
    public List<Evaluacion> obtenerEvaluacionesPorCurso(@PathVariable Integer idCurso) {
        return evaluacionService.listarEvaluacionesPorCurso(idCurso);
    }
}
