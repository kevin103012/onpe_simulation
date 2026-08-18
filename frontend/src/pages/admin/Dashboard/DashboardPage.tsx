import { useDashboardStats } from "@/hooks/useDashboardStats";
import { useNavigate } from "react-router-dom";
import StatCard from "@/components/dashboard/StatCard";
import VoterChartCard from "@/components/dashboard/VoterChartCard";
import UpcomingElectionCard from "@/components/dashboard/UpcomingElectionCard";
import ActiveElectionAnalysisCard from "@/components/dashboard/ActiveElectionAnalysisCard";



export default function DashboardPage() {
  // El hook ahora trae 'activeElections' (Array)
  const { stats, loading, refreshStats } = useDashboardStats();
  const navigate = useNavigate();
  
  
  console.log("Objeto real en navegador:", stats);
  console.log("¿Existe proximasElecciones?:", stats?.proximasElecciones);

   // Actualizamos los datos con la función fetchStats
  const formatUserCount = (count: number) => {
    if (count >= 1_000_000) return `${(count / 1_000_000).toFixed(1).replace('.0', '')}M`;
    if (count >= 1_000) return `${(count / 1_000).toFixed(1).replace('.0', '')}K`;
    return count.toString();
  };

  const eleccionesVigentes = stats?.analisisEleccionesVigentesDtos || []; 

  if (loading && !stats) {
    return (
      <div className="flex items-center justify-center w-full h-64">
        <p className="text-gray-500 animate-pulse">Cargando estadis ticas</p>
      </div>
    );
  }

  return (
    <div className="max-w-[1350px] mx-auto px-4 sm:px-6 pb-10 animate-fadeIn">

      {/* --- 1. SECCIÓN SUPERIOR: SALUDO Y ESTADÍSTICAS --- */}
      <div className="p-4 mb-8 border-2 shadow-sm md:mb-12 border-blue-950/30 md:p-6 rounded-2xl bg-white/50">
        <h1 className="mb-6 text-2xl font-bold text-center md:text-3xl text-blue-950 md:text-left">
          Hola, { "kevin"}
        </h1>

        <div className="grid items-center grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3 md:gap-8">
          <StatCard
            title="Elecciones Vigentes"
            value={eleccionesVigentes.length}
          />
          <StatCard
            title="Total de Usuarios"
            value={stats.totalUsuarios}
            trend={`+${formatUserCount(stats.totalUsuarios)}`}
          />
          <div className="w-full sm:col-span-2 lg:col-span-1">
            <VoterChartCard
              title="Votos vs Usuarios"
              percentage={stats.participacionUsuarios}
              subtitle="Del total de usuarios"
            />
          </div>
        </div>
      </div>

      {/* --- 2. SECCIÓN PRÓXIMAS ELECCIONES --- */}
      <section className="p-4 mb-8 border-2 md:mb-12 border-blue-950/30 md:p-6 rounded-2xl bg-white/50">
        <h2 className="mb-6 text-xl font-semibold text-gray-800 md:text-2xl">
          Próximas Elecciones
        </h2>

        <div className="grid grid-cols-1 gap-6 md:grid-cols-2 lg:grid-cols-3">
          {stats.proximasElecciones.length > 0 ? (
            stats.proximasElecciones.map((election) => (
              <UpcomingElectionCard key={election.id_eleccion} election={election} />
            ))
          ) : (
            <>
              <UpcomingElectionCard election={null} />
              <UpcomingElectionCard election={null} />
              <UpcomingElectionCard election={null} />
            </>
          )}
          {/* Placeholders de relleno visual */}
          {stats.proximasElecciones.length === 1 && (
            <div className="hidden md:block"><UpcomingElectionCard election={null} /></div>
          )}
          {stats.proximasElecciones.length === 2 && (
            <div className="hidden lg:block"><UpcomingElectionCard election={null} /></div>
          )}
        </div>
      </section>

      {/* --- 3. SECCIÓN ANÁLISIS POR ELECCIONES (MAPEO CORREGIDO) --- */}
      <section className="p-4 border-2 border-blue-950/30 md:p-6 rounded-2xl bg-white/50">
        <h2 className="mb-6 text-xl font-semibold text-gray-800 md:text-2xl">
          Análisis por Elecciones Vigentes
        </h2>

        {/* Grid Responsivo: 1 columna en móvil, 2 en desktop */}
        <div className="grid grid-cols-1 gap-6 md:grid-cols-2">

          {/* AQUÍ ESTÁ EL MAPEO */}
          {eleccionesVigentes.length > 0 ? (
            eleccionesVigentes.map((election) => (
              <button
                key={election.idEleccion}
                className="w-full text-left transition-all duration-200 bg-white border border-blue-100 shadow-sm rounded-xl hover:border-blue-300 hover:shadow-md hover:-translate-y-1 group focus:outline-none"
                onClick={() => navigate(`/admin/statistics/${election.idEleccion}`)}
              >
                <div className="p-2 md:p-4">
                  <ActiveElectionAnalysisCard election={election} />
                </div>
              </button>
            ))
          ) : (
            // Mensaje si no hay ninguna elección activa
            <div className="flex flex-col items-center justify-center py-10 text-gray-400 border-2 border-gray-200 border-dashed col-span-full rounded-xl">
              <p className="font-medium">No hay elecciones activas en este momento.</p>
            </div>
          )}

        </div>
      </section>

    </div>
  );
}