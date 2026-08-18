package com.voto_safe.voto_safe.backend.repository;

import java.util.List;
import com.voto_safe.voto_safe.backend.model.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {
    // Busca automáticamente en la BD por DNI
    Optional<Usuario> findByDni(String dni);

    // Método para contar cuántos usuarios han votado al menos una vez
    @Query(value  = "SELECT COUNT(DISTINCT v.id_usuario) FROM votos v", nativeQuery = true)
    long countByHaVotado();

    // Método para contar cuantos usuarios no han votado 
    @Query(value =  "SELECT COUNT(u) FROM Usuario u WHERE u.idUsuario NOT IN (SELECT DISTINCT v.id_usuario FROM votos v)", nativeQuery = true)
    long countByNoHaVotado();

    // Metodo pa contar cantidad de usuarios por departamento
    long countByDepartamento(String departamento);

    // Metodo pa TRAER los usuarios por departamento
    List<Usuario> findByDepartamento(String departamento);

    // Metodo pa contar cantidad de usuarios por provincia
    long countByProvincia(String provincia);

    // metodo pa traer los usuarios por provincia
    List<Usuario> findByProvincia(String provincia);


    // Metodo pa contar por Distrito
    long countByDistrito(String distrito);

    // Metodo pa traer los usuarios por distrito
    List<Usuario> findByDistrito(String distrito);

    
    
}