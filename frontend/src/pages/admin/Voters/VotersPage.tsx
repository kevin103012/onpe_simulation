// ===============================================
// File: src/pages/admin/Voters/VotersPage.tsx
// ===============================================
// src/pages/admin/Voters/VotersPage.tsx
import { useState, useEffect } from 'react';
import { Search, Filter, Download, Users } from 'lucide-react';
import { useUsersMetrics } from '@/hooks/useUsersMetrics';
import type DashboardStats from '../../../types/admin.dashboard.users.types';




// Tipos



const VotersPage = () => {


  // estados para filtros
  const [searchTerm,setSearchTerm] = useState('');
  const [filterUserType, setFilterUserType] = useState<string>('all');
  const [filterVoteStatus, setFilterVoteStatus] = useState<string>('all');
  const [filterDepartment, setFilterDepartment] = useState<string>('all');
  const [showFilters, setShowFilters] = useState(false)

  // hook de las metricas de usuarios
  const { metrics,isLoading,error, refetch} = useUsersMetrics();


  // Paginacion
  const [currentPage,setCurrentPage] = useState(1);





  const handlePreviousPage = () => setCurrentPage((prev) => Math.max(prev - 1,1));
  const handleNextPage = () => setCurrentPage((prev) => Math.min(prev + 1,15));

  // exportar CSV (Actualizado)
  

  // ESTADISTICAS 
  const stats = (Array.isArray(metrics) && metrics.length > 0) ? metrics[0] : metrics;


  return (
    <div className="mx-auto max-w-7xl">
      {/* Header */}
      <div className="mb-8">
        <div className="flex items-center justify-between mb-4">
          <div>
            <h1 className="mb-2 text-3xl font-bold text-gray-800">
              Lista de Usuarios Votantes
            </h1>
            <p className="text-gray-600">Gestiona y visualiza todos los votantes registrados</p>
          </div>
          <button
            
            className="flex items-center gap-2 px-6 py-3 text-white transition-colors bg-green-600 rounded-lg shadow-md hover:bg-green-700"
          >
            <Download size={20} />
            Exportar CSV
          </button>
        </div>

        {/* Estadísticas */}
        <div className="grid grid-cols-2 gap-4 mb-6 md:grid-cols-6">
          <div className="p-4 text-white shadow-lg bg-gradient-to-br from-blue-500 to-blue-600 rounded-xl">
            <div className="flex items-center gap-2 mb-2">
              <Users size={20} />
              <span className="text-sm font-medium opacity-90">Total</span>
            </div>
            <p className="text-3xl font-bold">{stats?.totalUsers}</p>
          </div>

          <div className="p-4 text-white shadow-lg bg-gradient-to-br from-green-500 to-green-600 rounded-xl">
            <div className="flex items-center gap-2 mb-2">
              <span className="text-sm font-medium opacity-90">Votaron</span>
            </div>
            <p className="text-3xl font-bold">{stats?.totalUsersVotaron}</p>
          </div>

          <div className="p-4 text-white shadow-lg bg-gradient-to-br from-red-500 to-red-600 rounded-xl">
            <div className="flex items-center gap-2 mb-2">
              <span className="text-sm font-medium opacity-90">No Votaron</span>
            </div>
            <p className="text-3xl font-bold">{stats?.totalUsersNoVotaron}</p>
          </div>

          <div className="p-4 text-white shadow-lg bg-gradient-to-br from-purple-500 to-purple-600 rounded-xl">
            <div className="flex items-center gap-2 mb-2">
              <span className="text-sm font-medium opacity-90">Admins</span>
            </div>
            <p className="text-3xl font-bold">{stats?.totalUsersAdmin}</p>
          </div>

          <div className="p-4 text-white shadow-lg bg-gradient-to-br from-yellow-500 to-yellow-600 rounded-xl">
            <div className="flex items-center gap-2 mb-2">
              <span className="text-sm font-medium opacity-90">Users</span>
            </div>
            <p className="text-3xl font-bold">{stats?.totalUsersNormales}</p>
          </div>

        </div>

        {/* Búsqueda y Filtros */}
        <div className="p-4 bg-white shadow-md rounded-xl">
          <div className="flex gap-4 mb-4">
            <div className="relative flex-1">
              <Search className="absolute text-gray-400 transform -translate-y-1/2 left-3 top-1/2" size={20} />
              <input
                type="text"
                placeholder="Buscar por DNI, nombre o apellido..."
                value={searchTerm}
                onChange={(e) => setSearchTerm(e.target.value)}
                className="w-full py-3 pl-10 pr-4 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
              />
            </div>
            <button
              onClick={() => setShowFilters(!showFilters)}
              className="flex items-center gap-2 px-6 py-3 transition-colors bg-gray-100 rounded-lg hover:bg-gray-200"
            >
              <Filter size={20} />
              Filtros
            </button>
          </div>

          {showFilters && (
            <div className="grid grid-cols-1 gap-4 pt-4 border-t border-gray-200 md:grid-cols-3">
              <div>
                <label className="block mb-2 text-sm font-medium text-gray-700">
                  Tipo de Usuario
                </label>
                <select
                  value={filterUserType}
                  onChange={(e) => setFilterUserType(e.target.value)}
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
                >
                  <option value="all">Todos</option>
                  <option value="admin">Admin</option>
                  <option value="user">User</option>
                </select>
              </div>

              <div>
                <label className="block mb-2 text-sm font-medium text-gray-700">
                  Estado de Voto
                </label>
                <select
                  value={filterVoteStatus}
                  onChange={(e) => setFilterVoteStatus(e.target.value)}
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
                >
                  <option value="all">Todos</option>
                  <option value="voto">Votaron</option>
                  <option value="no voto">No Votaron</option>
                </select>
              </div>

              <div>
                <label className="block mb-2 text-sm font-medium text-gray-700">
                  Departamento
                </label>
                <select
                  value={filterDepartment}
                  onChange={(e) => setFilterDepartment(e.target.value)}
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-blue-500"
                >
                  <option value="all">Todos</option>
                  
                </select>
              </div>
            </div>
          )}
        </div>
      </div>

      {/* Tabla */}
      <div className="overflow-hidden bg-white shadow-md rounded-xl">
        <div className="overflow-x-auto">
          <table className="w-full">
            <thead className="border-b border-gray-200 bg-gray-50">
              <tr>
                <th className="px-6 py-4 text-xs font-semibold tracking-wider text-left text-gray-700 uppercase">
                  DNI
                </th>
                <th className="px-6 py-4 text-xs font-semibold tracking-wider text-left text-gray-700 uppercase">
                  Nombres
                </th>
                <th className="px-6 py-4 text-xs font-semibold tracking-wider text-left text-gray-700 uppercase">
                  Apellidos
                </th>
                <th className="px-6 py-4 text-xs font-semibold tracking-wider text-left text-gray-700 uppercase">
                  Fecha Nac.
                </th>
                <th className="px-6 py-4 text-xs font-semibold tracking-wider text-left text-gray-700 uppercase">
                  Tipo
                </th>
                <th className="px-6 py-4 text-xs font-semibold tracking-wider text-left text-gray-700 uppercase">
                  Departamento
                </th>
                <th className="px-6 py-4 text-xs font-semibold tracking-wider text-left text-gray-700 uppercase">
                  Estado
                </th>
                <th className="px-6 py-4 text-xs font-semibold tracking-wider text-left text-gray-700 uppercase">
                  Participo en alguna eleccion
                </th>
              </tr>
            </thead>
            <tbody className="divide-y divide-gray-200">
             
            </tbody>
          </table>
        </div>

        {/* Footer con paginación */}
        <div className="px-6 py-4 border-t border-gray-200 bg-gray-50">
          <div className="flex items-center justify-between">
            <p className="text-sm text-gray-700">
              Mostrando <span className="font-semibold"></span> a{' '}
              <span className="font-semibold"></span> de{' '}
              <span className="font-semibold"></span> votantes
            </p>
            
            <div className="flex items-center gap-2">
              <button
                onClick={handlePreviousPage}
                disabled={currentPage === 1}
                className={`px-4 py-2 rounded-lg font-semibold transition-colors ${
                  currentPage === 1
                    ? 'bg-gray-200 text-gray-400 cursor-not-allowed'
                    : 'bg-blue-600 text-white hover:bg-blue-700'
                }`}
              >
                Anterior
              </button>
              
              <span className="px-4 text-sm text-gray-700">
                Página <span className="font-semibold"></span> de{' '}
                <span className="font-semibold"></span>
              </span>
              
              <button
                onClick={handleNextPage}
                className={`px-4 py-2 rounded-lg font-semibold transition-colors ${
                  currentPage === 1
                    ? 'bg-gray-200 text-gray-400 cursor-not-allowed'
                    : 'bg-blue-600 text-white hover:bg-blue-700'
                }`}
              >
                Siguiente
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default VotersPage;