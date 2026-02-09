package com.focus.focus_api.Repository;

import com.focus.focus_api.Model.Recurso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecursoRepository extends JpaRepository<Recurso, Integer> {

    /**
     * Finds all Recurso entities with the specified idCurso.
     * @param idCurso the idCurso to search for
     * @return a List of Recurso entities matching the idCurso
     */

    List<Recurso> findByIdCurso(Integer idCurso);

}

