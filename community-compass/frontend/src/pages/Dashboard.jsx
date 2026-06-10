import { useQuery } from '@tanstack/react-query';
import { api } from '../api.js';

export default function Dashboard() {
  const { data, isLoading, error } = useQuery({
    queryKey: ['dashboard', 1],
    queryFn: () => api.getDashboard(1),
    retry: false
  });

  if (isLoading) return <div className="card">Loading dashboard...</div>;

  if (error || !data) {
    return (
      <div className="card">
        <h2 className="text-2xl font-black">Demo Dashboard</h2>
        <p className="mt-2 text-slate-600">Start the Java backend to load live data. This page is wired to `/api/dashboard/1`.</p>
      </div>
    );
  }

  return (
    <section className="space-y-6">
      <div className="card border-blue-100 bg-gradient-to-br from-white to-blue-50">
        <p className="text-sm font-bold uppercase tracking-wide text-blue-700">Personalized overview</p>
        <h2 className="mt-1 text-3xl font-black text-slate-950">Resident Dashboard</h2>
        <p className="mt-2 max-w-2xl text-slate-700">Welcome, {data.firstName}. Here are your recommended next steps, key status indicators, and the most relevant support actions for today.</p>
      </div>

      <div className="grid gap-4 md:grid-cols-3">
        <Stat label="Risk Level" value={data.riskLevel} />
        <Stat label="Housing Status" value={data.housingStatus} />
        <Stat label="City" value={data.city} />
      </div>

      <div className="grid gap-6 lg:grid-cols-2">
        <div className="card">
          <h3 className="text-xl font-black text-slate-950">Top Recommendations</h3>
          <ul className="mt-4 space-y-3">
            {data.recommendations?.map((item) => (
              <li key={item.title} className="rounded-xl border border-blue-100 bg-blue-50/80 p-3 shadow-sm">
                <strong>{item.title}</strong>
                <p className="text-sm text-slate-700">{item.reason}</p>
              </li>
            ))}
          </ul>
        </div>

        <div className="card">
          <h3 className="text-xl font-black text-slate-950">Next Steps</h3>
          <ol className="mt-4 list-decimal space-y-3 pl-5 text-slate-700">
            {data.nextSteps?.map((step) => <li key={step} className="pl-1">{step}</li>)}
          </ol>
        </div>
      </div>
    </section>
  );
}

function Stat({ label, value }) {
  return (
    <div className="card border-blue-100 bg-white/90 shadow-md">
      <p className="text-sm font-bold uppercase tracking-wide text-slate-500">{label}</p>
      <p className="mt-2 text-2xl font-black text-blue-900">{value || 'N/A'}</p>
    </div>
  );
}
