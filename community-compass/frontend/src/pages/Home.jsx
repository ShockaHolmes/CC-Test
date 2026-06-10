import { Link } from 'react-router-dom';
import { useQuery } from '@tanstack/react-query';
import { api } from '../api.js';

export default function Home() {
  const resources = useQuery({ queryKey: ['home-resources'], queryFn: api.getResources, retry: false });
  const dashboard = useQuery({ queryKey: ['home-dashboard'], queryFn: () => api.getDashboard(1), retry: false });

  return (
    <section className="grid gap-6 lg:grid-cols-[1.2fr_0.8fr]">
      <div className="card">
        <p className="mb-3 text-sm font-bold uppercase tracking-wide text-blue-700">AI-powered community guidance</p>
        <h2 className="text-4xl font-black leading-tight text-slate-950">Turn fragmented information into coordinated support.</h2>
        <p className="mt-4 text-lg text-slate-700">
          Community Compass helps residents find housing, resources, opportunities, and next steps through one personalized dashboard.
        </p>
        <div className="mt-6 flex flex-wrap gap-3">
          <Link to="/intake" className="btn-primary">Start Intake</Link>
          <Link to="/dashboard" className="btn-secondary">View Demo Dashboard</Link>
        </div>
      </div>

      <div className="space-y-6">
        <div className="card space-y-4 border-blue-100 bg-gradient-to-br from-white to-blue-50">
          <div>
            <p className="text-sm font-bold uppercase tracking-wide text-blue-700">Live service status</p>
            <h3 className="mt-1 text-xl font-black text-slate-950">Java and app services are visible here</h3>
          </div>

          <div className="grid gap-3 sm:grid-cols-3">
            <StatusCard label="Java API" value={dashboard.isSuccess ? 'Online' : 'Loading'} tone={dashboard.isSuccess ? 'green' : 'amber'} />
            <StatusCard label="Resources" value={resources.isSuccess ? `${resources.data?.length ?? 0} items` : 'Loading'} tone={resources.isSuccess ? 'green' : 'amber'} />
            <StatusCard label="UI" value="Running" tone="blue" />
          </div>

          <div className="grid gap-3 md:grid-cols-2">
            <ServiceLine title="Java backend" status={dashboard.isSuccess ? 'Healthy' : 'Waiting'} detail="http://127.0.0.1:8090/api" />
            <ServiceLine title="Resource catalog" status={resources.isSuccess ? 'Healthy' : 'Waiting'} detail="Verified community listings" />
          </div>
        </div>

        <div className="card">
          <h3 className="text-xl font-black text-slate-900">MVP Modules</h3>
          <ul className="mt-4 space-y-3 text-slate-700">
            <li>✅ Resident intake</li>
            <li>✅ Housing eligibility matching</li>
            <li>✅ Verified resource database</li>
            <li>✅ Personalized dashboard</li>
            <li>✅ AI intent routing service</li>
            <li>✅ Admin resource management</li>
          </ul>
        </div>
      </div>
    </section>
  );
}

function StatusCard({ label, value, tone }) {
  const classes = {
    green: 'bg-emerald-50 text-emerald-700 border-emerald-100',
    amber: 'bg-amber-50 text-amber-700 border-amber-100',
    blue: 'bg-blue-50 text-blue-700 border-blue-100'
  };

  return (
    <div className={`rounded-2xl border p-4 ${classes[tone]}`}>
      <p className="text-xs font-bold uppercase tracking-wide">{label}</p>
      <p className="mt-2 text-lg font-black">{value}</p>
    </div>
  );
}

function ServiceLine({ title, status, detail }) {
  return (
    <div className="rounded-2xl bg-white p-4 shadow-sm ring-1 ring-blue-100">
      <div className="flex items-center justify-between gap-3">
        <strong className="text-slate-950">{title}</strong>
        <span className="rounded-full bg-emerald-100 px-3 py-1 text-xs font-bold text-emerald-700">{status}</span>
      </div>
      <p className="mt-2 text-sm text-slate-600">{detail}</p>
    </div>
  );
}
