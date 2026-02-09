package com.focus.focus_api.Service.Implment;

import com.focus.focus_api.Dto.ActividadConEstadoDTO;
import com.focus.focus_api.Dto.EntregaActividadRequest;
import com.focus.focus_api.Model.Actividad;
import com.focus.focus_api.Model.EntregaActividad;
import com.focus.focus_api.Service.ActividadService;
import com.focus.focus_api.Repository.ActividadRepository;
import com.focus.focus_api.Repository.EntregaActividadRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ActividadServiceImpl implements ActividadService {

    @Autowired
    private ActividadRepository actividadRepository;

    @Autowired
    private EntregaActividadRepository entregaRepository;

    public ActividadServiceImpl(ActividadRepository actividadRepository) {
        this.actividadRepository = actividadRepository;
    }

    @Override
    public Actividad getActividadById(int id_actividad) {
        return actividadRepository.findById(id_actividad).orElse(null);
    }

    @Override
    public ArrayList<Actividad> getActividadesByCurso(int id_curso) {
        return (ArrayList<Actividad>) actividadRepository.findByIdCurso(id_curso);
    }

    @Override
    public ArrayList<ActividadConEstadoDTO> getActividadesByCursoYUsuario(int idCurso, int idEstudiante) {
        return new ArrayList<>(actividadRepository.findActividadesConEstado(idCurso, idEstudiante));
    }

   @Transactional
    public void guardarEntrega(EntregaActividadRequest request) {

        EntregaActividad entrega;

        if (request.getIdEntrega() != null) {
            entrega = entregaRepository.findById(request.getIdEntrega())
                    .orElseThrow(() -> new RuntimeException("Entrega no encontrada"));

        } else {
            entrega = new EntregaActividad();
            entrega.setIdActividad(request.getIdActividad());
            entrega.setIdEstudiante(request.getIdEstudiante());
        }

        entrega.setFechaEntrega(LocalDate.now());
        entrega.setHoraEntrega(LocalTime.now());

        entrega.setEnlace(request.getContenido());
        entrega.setEstado("Entregado");

        entregaRepository.save(entrega);
    }

}
