import { useQuery } from '@tanstack/react-query';
import { api } from '../api.js';

export default function Housing() {
  const { data, isLoading, error } = useQuery({
    queryKey: ['housing-matches', 1],
    queryFn: () => api.getHousingMatches(1),
    retry: false
  });

  return (
    <section className="space-y-6">
      <div className="card">
        <h2 className="text-2xl font-black text-slate-950">Housing Navigation</h2>
        <p className="text-slate-600">Personalized housing matches based on eligibility, location, and need.</p>
      </div>

      <div className="grid gap-6 lg:grid-cols-[0.9fr_1.1fr]">
        <div className="card min-h-[360px]">
          <h3 className="text-xl font-black">Map View</h3>
          <div className="mt-4 flex h-72 items-center justify-center rounded-2xl border-2 border-dashed border-blue-200 bg-blue-50 text-center text-slate-600">
            Leaflet map placeholder. Add live map markers here.
          </div>
        </div>

        <div className="space-y-4">
          {isLoading && <div className="card">Loading housing matches...</div>}
          {(error || !data) && <div className="card">Start the Java backend to load housing matches.</div>}
          {data?.map((home) => (
            <article key={home.id} className="card">
              <h3 className="text-xl font-black text-slate-950">{home.name}</h3>
              <p className="text-slate-600">{home.address}</p>
              <p className="mt-2 text-sm font-semibold text-blue-800">{home.eligibilityType}</p>
              <p className="mt-2 text-slate-700">{home.matchReason}</p>
              <p className="mt-3 text-sm text-slate-500">Contact: {home.contactPhone}</p>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
