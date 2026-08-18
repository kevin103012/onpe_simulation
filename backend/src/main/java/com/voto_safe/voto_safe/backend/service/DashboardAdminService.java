package com.voto_safe.voto_safe.backend.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.voto_safe.voto_safe.backend.dto.DashboardAdminDtos.*;

import java.util.ArrayList;
import java.util.List;
import com.voto_safe.voto_safe.backend.repository.EleccionRepository;
import com.voto_safe.voto_safe.backend.repository.UsuarioRepository;
import com.voto_safe.voto_safe.backend.model.entity.Eleccion;


// que onda pa, esto es el service del dashboard del admin :v 
@Service
public class DashboardAdminService {
// los repository son: como metodos predeterminados para hacer consultas a la base de datos y tambien permite personalizar consultas, 
// y los servicios son como metodos que hacen cosas con esos datos, como logica de negocio y eso.       
    

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private EleccionRepository eleccionRepository;

    // metodo para contar usuarios
    public long contarUsuarios() {
        long totalUsuarios = usuarioRepository.count();
        return totalUsuarios;
    }

    // metodo para contar elecciones

    // primer N+1 creo 

    // la solucion seria hacer un query que cuente las elecciones activas en la base de datos
    // tomando como referencia la fecha actual y comparandola con la fecha de inicio y fin de cada eleccion, para asi solo contar las elecciones que esten activas en ese momento.
    // y eso se hace en el repository de elecciones, reduciendo la cantidad de consultas a la base de datos y mejorando el rendimiento del sistema.
    public long contarElecciones() {
        return eleccionRepository.countActiveElections();
    }

    // metodo para obtener el porcentaje de usuarios que han votado y para obtener el porcentaje de usuarios que 
    // no han votado, esto se complica porque no hay un campo en la tabla de usuarios que indique si han votado o no,
    // los votos se cuentan en la tabla votos, oi wa 
    // pero los votos serian de una eleccion especifica.

    
    public double porcentajeUsuariosQueHanVotado(long totalUsuarios) { // participacion de la gente
        //porcentaje = usuarios que han votado al menos 1 vez / total de usuarios * 100 <- por si eres burrito y no entiendes :v 
        
        long usuariosQueHanVotado = usuarioRepository.countByHaVotado();

        if(totalUsuarios == 0) {
            return 0;
        } else {
            double porcentaje = (double)usuariosQueHanVotado / totalUsuarios * 100; 
            return Math.round(porcentaje * 10.0) / 10.0; // redondeo a 2 decimales
        }
    }
  




    // Proximas elecciones: el nombre de las elecciones, su fecha de inicio y su fecha de fin y 
    // abajo su categoria p (municipal, presidencial u otros)
    // otro N+1 
    // la solucion 
    public List<ProximaEleccionDto> ObtenerProximasElecciones() {
        List<Eleccion> elecciones = eleccionRepository.findUpcomingElections();
        List<ProximaEleccionDto> proximasElecciones = new ArrayList<>();

        if (elecciones.isEmpty()) {
            return proximasElecciones; // Retorna una lista vacía si no hay elecciones próximas
        }
        for (Eleccion eleccion : elecciones) {
            proximasElecciones.add(new ProximaEleccionDto(
                eleccion.getIdEleccion(),
                eleccion.getNombre(),
                eleccion.getFechaInicio().toString(),
                eleccion.getFechaFin().toString(),
                eleccion.getAlcance().toString()
            ));
        }
        return proximasElecciones;
    }


    // Analisis de las elecciones vigentes (aca se necesita el id de cada eleccion ya que cada eleccion sera un boton con el cual se podra iterar ), contiene
    // el nombre, conteo de votos de esa eleccion (votos / total de poblacion )y su porcentaje de participación. Con esto hago referencia a que nose si la eleccion es muinicipal de Lima, solo los limeños
    // podran votar y el porcentaje se obtendra en base al total y los votos realizados.


    // otro N+1
    // 
    public List<AnalisisEleccionesVigentes> ObtenerAnalisisEleccionesVigentes() {
        List<EleccionesActivasSupport> elecciones = eleccionRepository.eleccionesActivasSupport();
        List<AnalisisEleccionesVigentes> analisis = new ArrayList<>();

        for (EleccionesActivasSupport eleccion : elecciones) {
            String idEleccion = eleccion.getId_eleccion();
            
            long conteoVotos = eleccion.getConteoVotos();
            String alcance = eleccion.getAlcance();
            long totalUsuarios = eleccion.getTotalUsuarios();
            double porcentajeParticipacion = (double)conteoVotos / totalUsuarios * 100;
            analisis.add(new AnalisisEleccionesVigentes(
                idEleccion,
                eleccion.getNombre(),
                alcance,
                totalUsuarios,
                conteoVotos,
                Math.round(porcentajeParticipacion * 10.0) / 10.0
            ));
    }
        return analisis;
    }



    // ahora el toda la info del csmr 
    public MainDashboard obtenerInfoDashboard() {
        long totalUsuarios = contarUsuarios();
        long totalElecciones = contarElecciones();
        double porcentajeParticipacion = porcentajeUsuariosQueHanVotado(totalUsuarios);
        List<ProximaEleccionDto> proximasElecciones = ObtenerProximasElecciones();
        List<AnalisisEleccionesVigentes> analisisEleccionesVigentes = ObtenerAnalisisEleccionesVigentes();
        
        return new MainDashboard(
            totalUsuarios,
            totalElecciones,
            porcentajeParticipacion,
            proximasElecciones,
            analisisEleccionesVigentes);
    
    }}