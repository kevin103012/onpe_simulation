package com.voto_safe.voto_safe.backend.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.voto_safe.voto_safe.backend.dto.UsersAdDtos.dataUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import com.voto_safe.voto_safe.backend.model.entity.Usuario;
import java.util.List;
import com.voto_safe.voto_safe.backend.dto.UsersAdDtos.dataUsersFilters;;

@Repository
public interface DashboardAdminRepository extends JpaRepository<Usuario, String> {
    

    @Query( value = "SELECT COUNT(*) AS totalUsers, SUM(CASE WHEN id_usuario IN (SELECT id_usuario FROM votos) THEN 1 ELSE 0 END) AS totalUsersVotaron, SUM(CASE WHEN id_usuario NOT IN (SELECT id_usuario FROM votos) THEN 1 ELSE 0 END) AS totalUsersNoVotaron, SUM(CASE WHEN tipo_usuario = 'admin' THEN 1 ELSE 0 END) AS totalUsersAdmin, SUM(CASE WHEN tipo_usuario = 'user' THEN 1 ELSE 0 END) AS totalUsersNormales FROM usuarios WHERE activo = true;", nativeQuery=true)
    List<dataUsers> findDataUsers();

    @Query(value = "SELECT u.nombres, u.dni, u.apellidos, u.fecha_nacimiento, u.tipo_usuario, u.departamento, u.activo," +
            "(u.id_usuario IN (SELECT id_usuario FROM votos)) as participo " +
            "FROM usuarios u "+
            "WHERE (:searchTerm = '' OR u.nombres ILIKE CONCAT ('%',:searchTerm,'%') OR u.dni ILIKE CONCAT('%',:searchTerm,'%') OR u.apellidos ILIKE CONCAT('%',:searchTerm,'%')) " +
            "AND (:departamento = 'all' OR u.departamento ILIKE :departamento) "+
            "AND (:tipoUser = 'all' OR u.tipo_usuario ILIKE :tipoUser) "+
            "AND (CAST(:estadoVoto AS boolean) IS NULL OR (u.id_usuario IN (SELECT id_usuario FROM votos)) = :estadoVoto) " +
            "AND u.activo = true LIMIT :limit OFFSET :page;", nativeQuery = true)
    List<dataUsersFilters> findDataUsersFilters(
        @Param("searchTerm") String searchTerm,
        @Param("departamento") String departamento,
        @Param("tipoUser") String tipoUser,
        @Param("estadoVoto") Boolean estadoVoto,
        @Param("page") Integer page,
        @Param("limit") Integer limit
    );


}
