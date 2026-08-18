package com.voto_safe.voto_safe.backend.controller;
    
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.voto_safe.voto_safe.backend.service.DashboardAdminService;
import com.voto_safe.voto_safe.backend.dto.DashboardAdminDtos.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/v1/dashboard/admin")
public class DashboardAdmin {
    
    @Autowired
    private DashboardAdminService dashboardAdminService;

    @GetMapping("main")
    public MainDashboard MainInfoDashboard() {
        
        MainDashboard data = dashboardAdminService.obtenerInfoDashboard();
        return data;
    }
    


}


