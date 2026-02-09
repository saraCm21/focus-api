package com.focus.focus_api.Controller;

import com.focus.focus_api.Model.Recurso;
import com.focus.focus_api.Service.RecursoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recursos")
public class RecursoController {

    private final RecursoService recursoService;

    public RecursoController(RecursoService recursoService) {
        this.recursoService = recursoService;
    }

    @GetMapping("/curso/{idCurso}")
    public List<Recurso> obtenerRecursosPorCurso(@PathVariable Integer idCurso) {
        return recursoService.getListRecursos(idCurso);
    }
}