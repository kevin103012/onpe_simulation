// src/types/dashboard.types.ts



// que desastre de codigo csmr xd
// lo que proviene del backend es un objeto o dto que tiene como parametros otros dto

// type ProximaEleccion 

export interface ProximaEleccionType {
  id_eleccion: string;
  nombreEleccion: string;
  fechaInicio: string;
  fechaFin: string;
  categoria: string;
}

// type AnalisisEleccionesVigentes 
export interface AnalisisEleccionesVigentesType {
  idEleccion: string;
  nombreEleccion: string;
  alcance: string;
  totalUsuarios: number;
  totalVotos: number;
  porcentajeParticipacion: number;
}


// type MainDashboard 
export interface MainDashboardStats {
  totalUsuarios: number;
  totalElecciones: number;
  participacionUsuarios: number;
  proximasElecciones: ProximaEleccionType[];
  analisisEleccionesVigentesDtos: AnalisisEleccionesVigentesType[];
}