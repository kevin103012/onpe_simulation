import { useEffect, useState } from 'react';
import { UsersDashboardService } from '../services/adminDashboardUsers';
import type { DashboardStats } from '../types/admin.dashboard.users.types';

// USERS SECTION BABE B)
export const useUsersMetrics = () => {

    const [metrics, setMetrics] = useState<DashboardStats | null>(null);
    const [isLoading, setIsLoading] = useState<boolean>(true);
    const [error, setError] = useState<string | null>(null);

    
    const refetch = async () => {
        setIsLoading(true);
        setError(null);
        try {
            const data = await UsersDashboardService.getMetrics();
            if(Array.isArray(data) && data.length > 0) {
                setMetrics(data[0]);
            } else {
                setMetrics(null);
                setError('No se encontraron metricas de usuarios');
                console.log('error desde el hook')
            }
        } catch (err: any) {
            console.error('error: ' + err);
            setError('Error al obtener las metricas de usuarios');
        } finally {
            setIsLoading(false);
        }
    };

    useEffect(() => {
        UsersDashboardService.getMetrics()
            .then((data) => {
                if(Array.isArray(data) && data.length > 0) {
                    setMetrics(data);
                }   else {
                    setMetrics(null);
                }
                
            })
            .catch((err) => {
                console.error('error: ' + err);
                setError('Error al obtener las metricas de usuarios');
            })
            .finally(() => {
                setIsLoading(false);
            });
    }, []); 

    return { metrics, isLoading, error, refetch };
}