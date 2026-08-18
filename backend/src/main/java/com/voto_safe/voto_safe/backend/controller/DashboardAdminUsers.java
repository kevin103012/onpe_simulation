package com.voto_safe.voto_safe.backend.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.http.HttpHeaders;

import com.voto_safe.voto_safe.backend.service.UsersAdService;

import org.springframework.web.bind.annotation.RequestBody;
import com.voto_safe.voto_safe.backend.dto.UsersAdDtos.dataUsersFiltersDtos;
import com.voto_safe.voto_safe.backend.dto.UsersAdDtos.dataUsers;
import com.voto_safe.voto_safe.backend.dto.UsersAdDtos.dataUsersFilters;


import java.util.List;



@RestController
@RequestMapping("/api/v1/dashboard/admin/users")
public class DashboardAdminUsers {
    
    // inyectamos el servicio :v 

    private final UsersAdService usersAdService;
    public DashboardAdminUsers(UsersAdService usersAdService) {
        this.usersAdService = usersAdService;
    }

    @GetMapping("main")
    public List<dataUsers> getGeneralUsersData() {
        // aca va toda la info que requiere el apartado de usuarios en el dashboard admin :v 
        List<dataUsers> data = usersAdService.obtenerDataUsers();
        return data;
    }
    
    
    @PostMapping("filters")
    public List<dataUsersFilters> postFilteredUsersData(@RequestBody dataUsersFiltersDtos oyara)  {
        List<dataUsersFilters> data = usersAdService.obtenerDataFiltrada(oyara);
        return data;
    }

    // en base a la opcion que le llegue en los parametros de la solicitud descargara la data general o la
    // filtrada 
    @PostMapping("download") 
    public void getDownloadUsersData(@RequestParam("opcion") String opcion,@RequestBody dataUsersFiltersDtos filtrosActivos,HttpServletResponse response) 
    throws IOException  {
        response.setContentType("text/csv; charset=utf-8");

        String nombreArchivo = "reporte_"+ opcion + ".csv";
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+nombreArchivo+"\"");
        
        usersAdService.descargarCsv(opcion, filtrosActivos, response.getWriter());
        
        
    }


}
