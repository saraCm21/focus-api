package com.focus.focus_api.Repository;


import com.focus.focus_api.Model.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EvaluacionRepository extends JpaRepository<Evaluacion, Integer> {

    /**
     * Finds all Evaluacion entities with the specified idCurso.
     * @param idCurso the idCurso to search for
     * @return a List of Evaluacion entities matching the idCurso
     */
    List<Evaluacion> findByIdCurso(Integer idCurso);

}
