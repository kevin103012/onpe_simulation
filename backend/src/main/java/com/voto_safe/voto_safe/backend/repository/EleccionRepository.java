package com.voto_safe.voto_safe.backend.repository;

import com.voto_safe.voto_safe.backend.model.entity.Eleccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.voto_safe.voto_safe.backend.dto.DashboardAdminDtos.EleccionesActivasSupport;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository para gestionar las Elecciones
 * Conecta con la tabla 'elecciones' en Supabase
 */
@Repository
public interface EleccionRepository extends JpaRepository<Eleccion, String> {
    
    /**
     * Buscar elecciones por estado
     * @param estado Estado de la elección (active, upcoming, finished)
     * @return Lista de elecciones con ese estado
     */
    List<Eleccion> findByEstado(String estado);
    
    /**
     * Buscar elecciones por tipo
     * @param tipoEleccion Tipo de elección (Presidencial, Municipal, Otros)
     * @return Lista de elecciones de ese tipo
     */
    List<Eleccion> findByAlcance(String tipoEleccion);
    
    /**
     * Buscar elecciones activas (estado = 'active' y dentro del rango de fechas)
     * @param hoy Fecha actual
     * @return Lista de elecciones activas
     */
    @Query( value = "SELECT e FROM elecciones e WHERE e.estado = 'active' AND e.fecha_inicio <= current_date AND e.fecha_fin >= current_date", nativeQuery = true)
    List<Eleccion> findActiveElections();
    
    /**
     * Buscar elecciones próximas (estado = 'upcoming' y fecha de inicio futura)
     * @param hoy Fecha actual
     * @return Lista de elecciones próximas
     */
    @Query( value = "SELECT * FROM elecciones WHERE elecciones.estado = 'upcoming' AND elecciones.fecha_inicio > current_date ORDER BY elecciones.fecha_inicio ASC;", nativeQuery = true)
    List<Eleccion> findUpcomingElections();
    
    /**
     * Buscar elecciones finalizadas (estado = 'finished' o fecha de fin pasada)
     * @param hoy Fecha actual
     * @return Lista de elecciones finalizadas
     */
    @Query("SELECT e FROM Eleccion e WHERE e.estado = 'finished' OR e.fechaFin < :hoy ORDER BY e.fechaFin DESC")
    List<Eleccion> findFinishedElections(LocalDate hoy);
    
    /**
     * Buscar elección por nombre (case insensitive)
     * @param nombre Nombre de la elección
     * @return Optional con la elección si existe
     */
    Optional<Eleccion> findByNombreIgnoreCase(String nombre);
    
    /**
     * Verificar si existe una elección con un nombre específico
     * @param nombre Nombre de la elección
     * @return true si existe
     */
    boolean existsByNombre(String nombre);
    
    /**
     * Contar elecciones activas
     * @return Número de elecciones activas
     */
    long countByEstado(String estado);


    // solo para contar elecciones activas
    @Query( value = "SELECT COUNT(*) FROM elecciones WHERE elecciones.fecha_inicio <= current_date  AND elecciones.fecha_fin >= current_date", nativeQuery = true)
    long countActiveElections();


    // query para obtener las id eleccion, alcance , departamento, provincia, distrito , conteo de votos y total de usuarios por cada eleccion activa pa 
    @Query( value = "SELECT e.id_eleccion, e.alcance, e.departamento,e.provincia,e.distrito,(SELECT COUNT(*) FROM votos v WHERE v.id_eleccion = e.id_eleccion) AS conteoVotos,(SELECT COUNT(*) FROM usuarios u WHERE (e.alcance = 'Nacional') OR (e.alcance = 'Departamental' AND u.departamento = e.departamento) OR (e.alcance = 'Provincial' AND u.provincia = e.provincia) OR (e.alcance = 'Distrital' AND u.distrito = e.distrito)  ) AS totalUsuarios FROM elecciones e WHERE e.estado = 'active';", nativeQuery = true)
    List<EleccionesActivasSupport> eleccionesActivasSupport();
}


