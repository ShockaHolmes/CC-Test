import { useState } from 'react';
import { api } from '../api.js';

const initialForm = {
  firstName: 'Maria',
  lastName: 'Rivera',
  city: 'Wilmington',
  age: 28,
  housingStatus: 'Unstable housing',
  incomeRange: 'Low income',
  employmentStatus: 'Seeking work',
  transportationNeed: true,
  foodNeed: true,
  educationNeed: false,
  wellnessNeed: true,
  documentNeed: false,
  safetyConcern: false,
  youthTransition: false
};

export default function Intake() {
  const [form, setForm] = useState(initialForm);
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');

  function updateField(field, value) {
    setForm((current) => ({ ...current, [field]: value }));
  }

  async function handleSubmit(event) {
    event.preventDefault();
    setError('');
    try {
      const saved = await api.createIntake(form);
      setResult(saved);
    } catch (err) {
      setError('Could not save intake. Make sure the Java backend is running.');
    }
  }

  return (
    <div className="grid gap-6 lg:grid-cols-[1fr_0.7fr]">
      <form className="card space-y-4" onSubmit={handleSubmit}>
        <div>
          <h2 className="text-2xl font-black text-slate-950">Resident Intake</h2>
          <p className="text-slate-600">Capture the basic information needed for housing and resource recommendations.</p>
        </div>

        <div className="grid gap-4 md:grid-cols-2">
          <label className="space-y-1"><span className="label">First Name</span><input className="input" value={form.firstName} onChange={(e) => updateField('firstName', e.target.value)} /></label>
          <label className="space-y-1"><span className="label">Last Name</span><input className="input" value={form.lastName} onChange={(e) => updateField('lastName', e.target.value)} /></label>
          <label className="space-y-1"><span className="label">City</span><input className="input" value={form.city} onChange={(e) => updateField('city', e.target.value)} /></label>
          <label className="space-y-1"><span className="label">Age</span><input className="input" type="number" value={form.age} onChange={(e) => updateField('age', Number(e.target.value))} /></label>
          <label className="space-y-1"><span className="label">Housing Status</span><input className="input" value={form.housingStatus} onChange={(e) => updateField('housingStatus', e.target.value)} /></label>
          <label className="space-y-1"><span className="label">Income Range</span><input className="input" value={form.incomeRange} onChange={(e) => updateField('incomeRange', e.target.value)} /></label>
          <label className="space-y-1 md:col-span-2"><span className="label">Employment Status</span><input className="input" value={form.employmentStatus} onChange={(e) => updateField('employmentStatus', e.target.value)} /></label>
        </div>

        <fieldset className="grid gap-3 rounded-2xl border border-slate-200 p-4 md:grid-cols-2">
          <legend className="px-2 font-bold text-slate-800">Current Needs</legend>
          {[
            ['transportationNeed', 'Transportation'],
            ['foodNeed', 'Food access'],
            ['educationNeed', 'Education'],
            ['wellnessNeed', 'Health / wellness'],
            ['documentNeed', 'ID and documents'],
            ['safetyConcern', 'Safety concern'],
            ['youthTransition', 'Youth transition pathway']
          ].map(([field, label]) => (
            <label key={field} className="flex items-center gap-2 rounded-xl bg-slate-50 p-3">
              <input type="checkbox" checked={form[field]} onChange={(e) => updateField(field, e.target.checked)} />
              <span>{label}</span>
            </label>
          ))}
        </fieldset>

        {error && <p className="rounded-xl bg-red-50 p-3 text-red-700">{error}</p>}
        {result && <p className="rounded-xl bg-green-50 p-3 text-green-700">Intake saved. Resident ID: {result.id}</p>}
        <button className="btn-primary" type="submit">Save Intake</button>
      </form>

      <aside className="card">
        <h3 className="text-xl font-black text-slate-900">Privacy Note</h3>
        <p className="mt-3 text-slate-700">
          The backend returns DTOs instead of full database records. Sensitive fields should only be shown to authorized roles.
        </p>
      </aside>
    </div>
  );
}
