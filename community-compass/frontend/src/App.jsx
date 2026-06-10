import { NavLink, Route, Routes } from 'react-router-dom';
import Home from './pages/Home.jsx';
import Intake from './pages/Intake.jsx';
import Dashboard from './pages/Dashboard.jsx';
import Housing from './pages/Housing.jsx';
import Resources from './pages/Resources.jsx';
import Admin from './pages/Admin.jsx';
import Assistant from './pages/Assistant.jsx';

const linkClass = ({ isActive }) =>
  `rounded-xl px-3 py-2 text-sm font-semibold ${isActive ? 'bg-blue-700 text-white' : 'text-slate-700 hover:bg-white'}`;

export default function App() {
  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 via-white to-slate-100">
      <header className="sticky top-0 z-10 border-b border-slate-200 bg-white/90 backdrop-blur">
        <div className="mx-auto flex max-w-6xl flex-col gap-3 px-4 py-4 md:flex-row md:items-center md:justify-between">
          <div>
            <h1 className="text-xl font-black text-blue-900">Community Compass</h1>
            <p className="text-sm text-slate-600">One trusted entry point for housing, resources, and support.</p>
          </div>
          <nav className="flex flex-wrap gap-2">
            <NavLink to="/" className={linkClass}>Home</NavLink>
            <NavLink to="/intake" className={linkClass}>Intake</NavLink>
            <NavLink to="/dashboard" className={linkClass}>Dashboard</NavLink>
            <NavLink to="/housing" className={linkClass}>Housing</NavLink>
            <NavLink to="/resources" className={linkClass}>Resources</NavLink>
            <NavLink to="/assistant" className={linkClass}>AI Assistant</NavLink>
            <NavLink to="/admin" className={linkClass}>Admin</NavLink>
          </nav>
        </div>
      </header>

      <main className="mx-auto max-w-6xl px-4 py-8">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/intake" element={<Intake />} />
          <Route path="/dashboard" element={<Dashboard />} />
          <Route path="/housing" element={<Housing />} />
          <Route path="/resources" element={<Resources />} />
          <Route path="/assistant" element={<Assistant />} />
          <Route path="/admin" element={<Admin />} />
        </Routes>
      </main>
    </div>
  );
}
