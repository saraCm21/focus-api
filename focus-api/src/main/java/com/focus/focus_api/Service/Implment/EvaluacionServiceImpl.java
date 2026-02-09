package com.focus.focus_api.Service.Implment;

import com.focus.focus_api.Model.Evaluacion;
import com.focus.focus_api.Repository.EvaluacionRepository;
import com.focus.focus_api.Service.EvaluacionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionServiceImpl implements EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;

    public EvaluacionServiceImpl(EvaluacionRepository evaluacionRepository) {
        this.evaluacionRepository = evaluacionRepository;
    }

    @Override
    public List<Evaluacion> listarEvaluacionesPorCurso(Integer idCurso) {
        return evaluacionRepository.findByIdCurso(idCurso);
    }
}