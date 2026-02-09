package com.focus.focus_api.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.focus.focus_api.Model.EntregaActividad;

public interface EntregaActividadRepository extends JpaRepository<EntregaActividad, Integer> {
    
    /**
     * Finds all EntregaActividad entities with the specified idEntrega.
     * @param idEntrega the idEntrega to search for
     * @return a List of EntregaActividad entities matching the idEntrega
     */
    Optional<EntregaActividad> findById(Integer id);
}
