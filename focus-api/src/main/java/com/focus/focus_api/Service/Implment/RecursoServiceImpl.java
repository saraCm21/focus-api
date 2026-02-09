package com.focus.focus_api.Service.Implment;


import com.focus.focus_api.Model.Recurso;
import com.focus.focus_api.Repository.RecursoRepository;
import com.focus.focus_api.Service.RecursoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecursoServiceImpl implements RecursoService {

    private final RecursoRepository recursoRepository;

    public RecursoServiceImpl(RecursoRepository recursoRepository) {
        this.recursoRepository = recursoRepository;
    }

    @Override
    public List<Recurso> getListRecursos(Integer idCurso) {
        return recursoRepository.findByIdCurso(idCurso);
    }
}