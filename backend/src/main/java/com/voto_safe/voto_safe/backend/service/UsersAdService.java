package com.voto_safe.voto_safe.backend.service;
import java.util.List;
import com.opencsv.CSVWriter;

import java.io.IOException;
import java.io.PrintWriter;
import org.springframework.stereotype.Service;

import com.voto_safe.voto_safe.backend.repository.DashboardAdminRepository;
import com.voto_safe.voto_safe.backend.dto.UsersAdDtos.dataUsers;
import com.voto_safe.voto_safe.backend.dto.UsersAdDtos.dataUsersFiltersDtos;
import com.voto_safe.voto_safe.backend.dto.UsersAdDtos.dataUsersFilters;


@Service
public class UsersAdService {
    /*
        REQUERIMIENTOS o data que el service a de entregar :v
        1 - total de usuarios 
        2 - cantidad de usuarios que votaron 
        3 - cantidad de usuarios que no ha emitido ningun voto 
        4 - cantidad de usuarios administradores
        5 - cantidad de usuarios normales 

        una funcion de exportar en csv la data de los usuarios actual  <- csv se crea en el front 

        y el filtrado para los usuarios en base a su tipo de usuario, estado de voto y/o departamento y tambien la clasica barra
        para escribir ya sea su nombre u dni

    */
    private final DashboardAdminRepository dashboardAdminRepository;
    public UsersAdService(DashboardAdminRepository dashboardAdminRepository) {
        this.dashboardAdminRepository = dashboardAdminRepository;
    
    }

// MAXIMO 3 LLAMADAS COMPARE

    
    // primera llamada consigue las 5 cantidades que se requieren
    public List<dataUsers> obtenerDataUsers() {
        List<dataUsers> data = dashboardAdminRepository.findDataUsers();
        return data;
    }

    // la llamada ahora tiene que ser un receptor de filtros y en base a estos tiene que conseguir los datos
    
    public List<dataUsersFilters> obtenerDataFiltrada(dataUsersFiltersDtos frontFilters) {
        Integer concha;
        Integer panocha;
        if(frontFilters.getPage() == null){concha = 1;} else {concha = frontFilters.getPage();}
        if(frontFilters.getLimit() == null){panocha = 10;} else {panocha = frontFilters.getLimit();}
        
        // offset -> es basicamente la cantidad de filas que se ha de saltar la consulta
        Integer offsetMatematico = (concha - 1) * panocha;

        List<dataUsersFilters> dataFiltrada = dashboardAdminRepository.findDataUsersFilters(
            frontFilters.getSearchTerm(),
            frontFilters.getDepartamento(),
            frontFilters.getTipoUser(),
            frontFilters.getEstadoVoto(),
            offsetMatematico,
            panocha
        );
        return dataFiltrada;
    } 


    // ESTO FALTAAAAAAAAAAAAAAAAAAAAAAAAAAA :V
    // ahora la llamada para descargar el contenido de los usuarios (pueden ser general o filtrados)
    public void descargarCsv(String opcion, dataUsersFiltersDtos filtros, PrintWriter writer) {
        
        try (CSVWriter csvWriter = new CSVWriter(writer)) {
            String[] cabecera  = {"DNI","Nombres","Apellidos","F de Nacimiento","Tipo de usuario","Departamento","Activo","Participo"};
            csvWriter.writeNext(cabecera);
            List<dataUsersFilters> data;
            if(opcion.equals("general")) { 
                data = dashboardAdminRepository.findDataUsersFilters(
                filtros.getSearchTerm(),
                filtros.getDepartamento(),
                filtros.getTipoUser(),
                filtros.getEstadoVoto(),
                0,
                1000000000
            );
            } else {
                    data = dashboardAdminRepository.findDataUsersFilters(
                    "",
                    "all",
                    "all",
                    null,
                    0,
                    100000000
                );
            }

            for(dataUsersFilters user : data) {
                String[] fila = {
                    user.getDni(),
                    user.getNombres(),
                    user.getApellidos(),
                    user.getFechaNacimiento().toString(),
                    user.getTipoUsuario(),
                    user.getDepartamento(),
                    user.getActivo().toString(),
                    user.getParticipo().toString()
                };
                try {
                    csvWriter.writeNext(fila);
                } catch (Exception e) {
                    throw new RuntimeException("error csv",e); 
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    
}}
