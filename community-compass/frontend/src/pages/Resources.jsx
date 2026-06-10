import { useMemo, useState } from 'react';
import { useQuery } from '@tanstack/react-query';
import { api } from '../api.js';

export default function Resources() {
  const [category, setCategory] = useState('All');
  const { data, isLoading, error } = useQuery({ queryKey: ['resources'], queryFn: api.getResources, retry: false });

  const categories = useMemo(() => ['All', ...new Set((data || []).map((r) => r.category))], [data]);
  const filtered = category === 'All' ? data : data?.filter((r) => r.category === category);

  return (
    <section className="space-y-6">
      <div className="card">
        <h2 className="text-2xl font-black text-slate-950">Verified Community Resources</h2>
        <p className="text-slate-600">Search trusted support by need category.</p>
      </div>

      <div className="card flex flex-wrap gap-2">
        {categories.map((cat) => (
          <button key={cat} onClick={() => setCategory(cat)} className={category === cat ? 'btn-primary' : 'btn-secondary'}>{cat}</button>
        ))}
      </div>

      {isLoading && <div className="card">Loading resources...</div>}
      {(error || !data) && <div className="card">Start the Java backend to load resources.</div>}

      <div className="grid gap-4 md:grid-cols-2">
        {filtered?.map((resource) => (
          <article key={resource.id} className="card">
            <p className="text-sm font-bold uppercase tracking-wide text-blue-700">{resource.category}</p>
            <h3 className="mt-1 text-xl font-black text-slate-950">{resource.name}</h3>
            <p className="mt-2 text-slate-700">{resource.description}</p>
            <p className="mt-3 text-sm text-slate-600">Phone: {resource.phone || 'N/A'}</p>
            <p className="text-sm text-slate-600">Website: {resource.website || 'N/A'}</p>
          </article>
        ))}
      </div>
    </section>
  );
}
