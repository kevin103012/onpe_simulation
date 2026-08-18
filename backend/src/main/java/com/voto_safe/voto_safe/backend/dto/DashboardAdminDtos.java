package com.voto_safe.voto_safe.backend.dto;
import com.voto_safe.voto_safe.backend.model.entity.Eleccion;
import java.util.List;



public class DashboardAdminDtos {
    


    // DTO para elecciones activas SUPPORT :v 
   public interface EleccionesActivasSupport {
        String getId_eleccion();
        String getNombre();
        String getAlcance();
        String getDepartamento();
        String getProvincia();
        String getDistrito();
        Long getConteoVotos();
        Long getTotalUsuarios();
    }

    //DTOs simple de la eleccion para no exponer el modelo ya que esa es la idea de los malditos Dtos :v
    public static class ProximaEleccionDto {

        private String idEleccion;
        private String nombreEleccion;
        private String fechaInicio;
        private String fechaFin;
        private String categoria;

        public ProximaEleccionDto() {}

        public ProximaEleccionDto(String idEleccion, String nombreEleccion, String fechaInicio, String fechaFin, String categoria) {
            this.idEleccion = idEleccion;
            this.nombreEleccion = nombreEleccion;
            this.fechaInicio = fechaInicio;
            this.fechaFin = fechaFin;
            this.categoria = categoria;
        }

        public String getIdEleccion() { return idEleccion; }
        public String getNombreEleccion() { return nombreEleccion; }
        public String getFechaInicio() { return fechaInicio; }
        public String getFechaFin() { return fechaFin; }
        public String getCategoria() { return categoria; }
        public void setIdEleccion(String idEleccion) { this.idEleccion = idEleccion; }
        public void setNombreEleccion(String nombreEleccion) { this.nombreEleccion = nombreEleccion; }
        public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
        public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }
        public void setCategoria(String categoria) { this.categoria = categoria; }

    }



    // DTO del analisis de elecciones vigentes
    public static class AnalisisEleccionesVigentes {
        private String idEleccion;
        private String nombreEleccion;
        private String alcance;
        private long totalUsuarios;
        private long totalVotos;
        private double porcentajeParticipacion;

        public AnalisisEleccionesVigentes() {}

        public AnalisisEleccionesVigentes(String idEleccion, String nombreEleccion,
        String alcance, long totalUsuarios, long totalVotos, double porcentajeParticipacion) {
            this.idEleccion = idEleccion;
            this.nombreEleccion = nombreEleccion;
            this.alcance = alcance;
            this.totalUsuarios = totalUsuarios;
            this.totalVotos = totalVotos;
            this.porcentajeParticipacion = porcentajeParticipacion;
        }

        public String getIdEleccion() { return idEleccion; }
        public String getNombreEleccion() { return nombreEleccion; }
        public long getTotalVotos() { return totalVotos; }
        public double getPorcentajeParticipacion() { return porcentajeParticipacion; }
        public String getAlcance() { return alcance; }
        public long getTotalUsuarios() { return totalUsuarios; }
        public void setAlcance(String alcance) { this.alcance = alcance; }
        public void setTotalUsuarios(long totalUsuarios) { this.totalUsuarios = totalUsuarios; }
        public void setIdEleccion(String idEleccion) { this.idEleccion = idEleccion; }
        public void setNombreEleccion(String nombreEleccion) { this.nombreEleccion = nombreEleccion; }
        public void setTotalVotos(long totalVotos) { this.totalVotos = totalVotos; }
        public void setPorcentajeParticipacion(double porcentajeParticipacion) { this.porcentajeParticipacion = porcentajeParticipacion; }
    }


    public static class MainDashboard {
        private long totalUsuarios;
        private long totalElecciones;
        private double participacionUsuarios;
        private List<ProximaEleccionDto> proximasElecciones;
        private List<AnalisisEleccionesVigentes> analisisEleccionesVigentesDtos;

        public MainDashboard(long totalUsuarios, long totalElecciones, double participacionUsuarios, List<ProximaEleccionDto> proximasElecciones,  List<AnalisisEleccionesVigentes> analisisEleccionesVigentesDtos) {
            this.totalUsuarios = totalUsuarios;
            this.totalElecciones = totalElecciones;
            this.participacionUsuarios = participacionUsuarios;
            this.proximasElecciones = proximasElecciones;
            this.analisisEleccionesVigentesDtos = analisisEleccionesVigentesDtos;
    }

        // getter setters 
        public long getTotalUsuarios(){
            return totalUsuarios;
        }
        public long getTotalElecciones(){
            return totalElecciones;
        }
        public double getParticipacionUsuarios(){
            return participacionUsuarios;
        }
        public List<ProximaEleccionDto> getProximasElecciones(){
            return proximasElecciones;
        }
        public List<AnalisisEleccionesVigentes> getAnalisisEleccionesVigentesDtos(){
            return analisisEleccionesVigentesDtos;
        }
        public void setTotalUsuarios(long totalUsuarios){
            this.totalUsuarios = totalUsuarios;
        }
        public void setTotalElecciones(long totalElecciones){
            this.totalElecciones = totalElecciones;
        }
        public void setParticipacionUsuarios(double participacionUsuarios){
            this.participacionUsuarios = participacionUsuarios;
        }
        public void setProximasElecciones(List<ProximaEleccionDto> proximasElecciones){
            this.proximasElecciones = proximasElecciones;
        }
        public void setAnalisisEleccionesVigentesDtos(List<AnalisisEleccionesVigentes> analisisEleccionesVigentesDtos){
            this.analisisEleccionesVigentesDtos = analisisEleccionesVigentesDtos;
        }
    }

    

}
