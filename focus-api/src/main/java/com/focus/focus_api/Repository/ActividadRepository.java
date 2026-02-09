package com.focus.focus_api.Repository;
import com.focus.focus_api.Dto.ActividadConEstadoDTO;
import com.focus.focus_api.Model.Actividad;


import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ActividadRepository extends JpaRepository<Actividad, Integer> {

    /**
     * Finds an Actividad by its id_actividad field.
     * @param id_actividad the id_actividad to search for
     * @return an Optional containing the Actividad if found
     * 
    */
    Optional<Actividad> findById(Integer id_actividad);

    /**
     * Finds all Actividad entities with the specified nombre_curso.
     * @param nombre_curso the nombre_curso to search for
     * @return a List of Actividad entities matching the nombre_curso
     */
    List<Actividad> findByIdCurso(int idCurso);
    
@Query("""
    SELECT new com.focus.focus_api.Dto.ActividadConEstadoDTO(
        a.id_actividad,
        a.idCurso,
        a.titulo,
        a.descripcion,
        a.link_archivo,
        a.fecha_asignacion,
        a.hora_asignacion,
        a.fecha_entrega,
        a.hora_entrega,
        e.idEntrega,
        e.fechaEntrega,
        e.horaEntrega,
        e.enlace,
        e.estado
    )
    FROM Actividad a
    JOIN EntregaActividad e ON a.id_actividad = e.idActividad
    WHERE a.idCurso = :idCurso
    AND e.idEstudiante = :idEstudiante
    """)
List<ActividadConEstadoDTO> findActividadesConEstado(
        @Param("idCurso") int idCurso,
        @Param("idEstudiante") int idEstudiante
);
}
