import { useState } from 'react';
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { api } from '../api.js';

const blank = {
  name: 'New Community Resource',
  category: 'Food access',
  description: 'Short description of the support offered.',
  phone: '302-555-0100',
  website: 'https://example.org',
  address: 'Wilmington, DE',
  verifiedStatus: 'Needs Review'
};

export default function Admin() {
  const [form, setForm] = useState(blank);
  const queryClient = useQueryClient();
  const { data } = useQuery({ queryKey: ['resources'], queryFn: api.getResources, retry: false });
  const mutation = useMutation({
    mutationFn: api.createResource,
    onSuccess: () => queryClient.invalidateQueries({ queryKey: ['resources'] })
  });

  function update(field, value) {
    setForm((current) => ({ ...current, [field]: value }));
  }

  async function submit(event) {
    event.preventDefault();
    await mutation.mutateAsync(form);
  }

  return (
    <section className="grid gap-6 lg:grid-cols-[0.9fr_1.1fr]">
      <form className="card space-y-4" onSubmit={submit}>
        <h2 className="text-2xl font-black text-slate-950">Admin Resource Management</h2>
        <label className="space-y-1"><span className="label">Name</span><input className="input" value={form.name} onChange={(e) => update('name', e.target.value)} /></label>
        <label className="space-y-1"><span className="label">Category</span><input className="input" value={form.category} onChange={(e) => update('category', e.target.value)} /></label>
        <label className="space-y-1"><span className="label">Description</span><textarea className="input" value={form.description} onChange={(e) => update('description', e.target.value)} /></label>
        <label className="space-y-1"><span className="label">Phone</span><input className="input" value={form.phone} onChange={(e) => update('phone', e.target.value)} /></label>
        <label className="space-y-1"><span className="label">Website</span><input className="input" value={form.website} onChange={(e) => update('website', e.target.value)} /></label>
        <button className="btn-primary">Add Resource</button>
        {mutation.isSuccess && <p className="rounded-xl bg-green-50 p-3 text-green-700">Resource added.</p>}
      </form>

      <div className="card">
        <h3 className="text-xl font-black">Current Resources</h3>
        <div className="mt-4 space-y-3">
          {data?.map((r) => (
            <div key={r.id} className="rounded-xl bg-slate-50 p-3">
              <strong>{r.name}</strong>
              <p className="text-sm text-slate-600">{r.category} • {r.verifiedStatus}</p>
            </div>
          )) || <p className="text-slate-600">Start backend to view resources.</p>}
        </div>
      </div>
    </section>
  );
}
