

// interface de la respuesta del primer endpoint
export interface DashboardStats {
    totalUsers: number;
    totalUsersAdmin: number;
    totalUsersNormales: number;
    totalUsersVotaron: number;
    totalUsersNoVotaron: number;
} 

// interface de la respuesta del segundo endpoint y tercer endpoint. ya que se devuelve pues lo mismo.
export interface FilteredUsersData {
    fechaNacimiento: Date;
    apellidos: string;
    departamento: string;
    tipoUsuario: string;
    activo: boolean;
    dni: string;
    nombres: string;
    participi: boolean;
}


// interface de los filtros que se necesitan enviar 
export interface Filters {
    searchTerm: string;
    departamento:string;
    tipoUser:string;
    estadoVoto: boolean;
    page: number;
    limit: number;
}


