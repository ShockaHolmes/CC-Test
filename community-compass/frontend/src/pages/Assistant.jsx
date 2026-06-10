import { useState } from 'react';
import { api } from '../api.js';

export default function Assistant() {
  const [message, setMessage] = useState('I need help finding housing and transportation.');
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');

  async function classify() {
    setError('');
    try {
      const response = await api.classifyIntent(message);
      setResult(response);
    } catch (err) {
      setError('Could not reach Python AI service. Start FastAPI on port 8001.');
    }
  }

  return (
    <section className="grid gap-6 lg:grid-cols-[1fr_0.8fr]">
      <div className="card space-y-4">
        <h2 className="text-2xl font-black text-slate-950">AI Support Assistant</h2>
        <p className="text-slate-600">Starter intent classification service for routing users to the right feature.</p>
        <textarea className="input min-h-36" value={message} onChange={(e) => setMessage(e.target.value)} />
        <button className="btn-primary" onClick={classify}>Classify Intent</button>
        {error && <p className="rounded-xl bg-red-50 p-3 text-red-700">{error}</p>}
      </div>

      <div className="card">
        <h3 className="text-xl font-black">Result</h3>
        {result ? (
          <pre className="mt-4 overflow-auto rounded-xl bg-slate-950 p-4 text-sm text-white">{JSON.stringify(result, null, 2)}</pre>
        ) : (
          <p className="mt-3 text-slate-600">No result yet.</p>
        )}
      </div>
    </section>
  );
}
