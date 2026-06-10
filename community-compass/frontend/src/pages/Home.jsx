import { Link } from 'react-router-dom';

export default function Home() {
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
    </section>
  );
}
