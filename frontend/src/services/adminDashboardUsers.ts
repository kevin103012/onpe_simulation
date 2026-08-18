import { apiClient } from './api.config';
import type { DashboardStats, FilteredUsersData, Filters } from '@/types/admin.dashboard.users.types';

export const UsersDashboardService = {

    // Petición que devuelve solo métricas :v
    getMetrics: async (): Promise<DashboardStats> => {
        const response = await apiClient.get<DashboardStats>('/dashboard/admin/users/main');
        console.log(response.data);
        return response.data;
    },

    // Usuarios filtrados
    getFilteredUsers: async (filters: Filters): Promise<FilteredUsersData[]> => {
        const response = await apiClient.post<FilteredUsersData[]>('/dashboard/admin/users/filters', filters);
        return response.data;
    },

    // Descargar CSV de usuarios (filtrados o en general)
    downloadCsv: async (opcion: string, filters: Filters): Promise<Blob> => {
        const response = await apiClient.post<Blob>(
            '/dashboard/admin/users/download',
            filters,
            {
                params: { opcion },
                responseType: 'blob'
            }
        );
        return response.data;
    }
};