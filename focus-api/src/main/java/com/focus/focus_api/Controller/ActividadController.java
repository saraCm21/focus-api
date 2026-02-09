package com.focus.focus_api.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.focus.focus_api.Dto.ActividadConEstadoDTO;
import com.focus.focus_api.Dto.EntregaActividadRequest;
import com.focus.focus_api.Model.Actividad;
import com.focus.focus_api.Service.ActividadService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;



@RestController
@RequestMapping("/actividades")
public class ActividadController {

    @Autowired
    private ActividadService actividadService;

    @GetMapping("/curso/{id_curso}")
    public ResponseEntity<List<Actividad>> atividadesByCurso(@PathVariable int id_curso) {
        List<Actividad> actividades = actividadService.getActividadesByCurso(id_curso);

        if (actividades.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204 si no hay actividades
        }

        return ResponseEntity.ok(actividades); // 200 con la lista
    }
    
    @GetMapping("/curso/{idCurso}/estudiante/{idEstudiante}")
    public ResponseEntity<List<ActividadConEstadoDTO>> actividadesPorCursoYEstudiante(
            @PathVariable int idCurso,
            @PathVariable int idEstudiante) {

        List<ActividadConEstadoDTO> actividades =
                actividadService.getActividadesByCursoYUsuario(idCurso, idEstudiante);

        if (actividades.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(actividades);
    }

    @PutMapping("/entregas")
    public ResponseEntity<Void> guardarEntrega(
            @RequestBody EntregaActividadRequest request) {

        actividadService.guardarEntrega(request);
        return ResponseEntity.ok().build();
    }
    
}
