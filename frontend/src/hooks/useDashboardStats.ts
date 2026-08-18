import { useState, useEffect, useCallback, useRef } from 'react';
import { useAuth } from './useAuth';
import type {  MainDashboardStats} from '@/types/dashboard.types';
import { getAdminDashboardMainInfo } from '@/services/adminDashboardMainInfo';




export const useDashboardStats = () => {
  const { token, logout } = useAuth(); // Necesitamos el token del usuario logueado

  
  // data base
  const [stats, setStats] = useState<MainDashboardStats | null>(null);
  const [loading, setLoading] = useState<boolean>(!!token); // Si no hay token, no estamos cargando
  const [error, setError] = useState<string | null>(null);


  const logoutRef = useRef(logout);
  useEffect(() => {
    logoutRef.current = logout;
  } , [logout]);

  const fetchStats = useCallback(async () => {
    
  
    // Si no hay token, no intentamos llamar (probablemente no está logueado)
    if (!token) {
        return;
    }

    try {
      setLoading(true);
      const response = await getAdminDashboardMainInfo(token);
      setStats(response);
      setError(null);
    } catch (err: any) {
      console.error(err);
      setError(err.message);
      if (err.response && err.response.status === 401) {
        logoutRef.current(); // Si el token es inválido, cerramos sesión
      }

    } finally {
      setLoading(false);
    }
  }, [token]);

  useEffect(() => {
    //si no hay token no hay nada que disparar en el efecto.
    if(!token) {
      return;
    };  

    let isMounted = true;

    getAdminDashboardMainInfo(token).then((data) => {
      if(isMounted) {
        setStats(data);
        setError(null);
      }
    })
    .catch((err: any) => {
      if(isMounted) {
        console.error(err);
        if(err?.status === 401 || err?.status === 403) logoutRef.current();
        setError(err.message || "Error al obtener las estadisticas del dashboard");
      }
    })
    .finally(() => {
      if(isMounted) {
        setLoading(false);
      }
    });

    //pararara prararararara rarara raaaaraa 
    return () => {
      isMounted = false;
    };
  }, [ token]);

  return { stats, loading, error, refreshStats: fetchStats };
};
        