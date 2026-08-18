




export const getAdminDashboardMainInfo = async (token: string) => {

    const API_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api/v1';
    
    const response = await fetch(`${API_URL}/dashboard/admin/main`, {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': token
        }
        
    });
    const data = await response.json();
    return data;

}