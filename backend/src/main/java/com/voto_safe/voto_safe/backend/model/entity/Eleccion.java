package com.voto_safe.voto_safe.backend.model.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Entidad que representa una ELECCIÓN
 * Mapea a la tabla 'elecciones' en Supabase
 */
@Entity
@Table(name = "elecciones")
public class Eleccion {

    @Id
    @Column(name = "id_eleccion", length = 50)
    private String idEleccion;

    @Column(name = "nombre", nullable = false, length = 255)
    private String nombre;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "alcance", length = 100)
    private String alcance; // "Nacional", "Departamental" , "Distrital" "Provincial"

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "estado", length = 50)
    private String estado; // "active", "upcoming", "finished"

    @Column(name = "departamento", nullable = true, length = 100)
    private String departamento; // Para elecciones departamentales

    @Column(name = "provincia", nullable = true, length = 100)
    private String provincia; // Para elecciones provinciales

    @Column(name = "distrito", nullable = true, length = 100)
    private String distrito; // Para elecciones distritales

    // ============================================
    // CONSTRUCTORES
    // ============================================
    public Eleccion() {
    }

    public Eleccion(String idEleccion, String nombre, String alcance, 
                    LocalDate fechaInicio, LocalDate fechaFin, String estado,
                    String departamento, String provincia, String distrito) {
        this.idEleccion = idEleccion;
        this.nombre = nombre;
        this.alcance = alcance;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.departamento = departamento;
        this.provincia = provincia;
        this.distrito = distrito;

    }

    // ============================================
    // GETTERS Y SETTERS
    // ============================================
    public String getIdEleccion() {
        return idEleccion;
    }

    public void setIdEleccion(String idEleccion) {
        this.idEleccion = idEleccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAlcance() {
        return alcance;
    }

    public void setAlcance(String alcance) {
        this.alcance = alcance;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }
    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    // ============================================
    // MÉTODOS AUXILIARES
    // ============================================
    
    /**
     * Verificar si la elección está activa actualmente
     */
    public boolean isActive() {
        if (!"active".equals(this.estado)) {
            return false;
        }
        LocalDate hoy = LocalDate.now();
        return !hoy.isBefore(fechaInicio) && !hoy.isAfter(fechaFin);
    }

    /**
     * Verificar si la elección es próxima (upcoming)
     */
    public boolean isUpcoming() {
        if (!"upcoming".equals(this.estado)) {
            return false;
        }
        LocalDate hoy = LocalDate.now();
        return hoy.isBefore(fechaInicio);
    }

    /**
     * Verificar si la elección ya finalizó
     */
    public boolean isFinished() {
        if ("finished".equals(this.estado)) {
            return true;
        }
        LocalDate hoy = LocalDate.now();
        return hoy.isAfter(fechaFin);
    }

    @Override
    public String toString() {
        return "Eleccion{" +
                "idEleccion='" + idEleccion + '\'' +
                ", nombre='" + nombre + '\'' +
                ", alcance='" + alcance + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", estado='" + estado + '\'' +
                '}';
    }
}