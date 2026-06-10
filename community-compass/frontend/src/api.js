const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8090/api';
const AI_BASE_URL = import.meta.env.VITE_AI_BASE_URL || 'http://localhost:8001';

async function request(url, options = {}) {
  const response = await fetch(url, {
    headers: { 'Content-Type': 'application/json', ...(options.headers || {}) },
    ...options
  });

  if (!response.ok) {
    const message = await response.text();
    throw new Error(message || 'Request failed');
  }

  return response.json();
}

export const api = {
  createIntake: (payload) => request(`${API_BASE_URL}/intake`, {
    method: 'POST',
    body: JSON.stringify(payload)
  }),
  getDashboard: (residentId = 1) => request(`${API_BASE_URL}/dashboard/${residentId}`),
  getResources: () => request(`${API_BASE_URL}/resources`),
  createResource: (payload) => request(`${API_BASE_URL}/resources`, {
    method: 'POST',
    body: JSON.stringify(payload)
  }),
  getHousing: () => request(`${API_BASE_URL}/housing`),
  getHousingMatches: (residentId = 1) => request(`${API_BASE_URL}/housing/matches/${residentId}`),
  getRecommendations: (residentId = 1) => request(`${API_BASE_URL}/recommendations/${residentId}`),
  classifyIntent: (message) => request(`${AI_BASE_URL}/intent/classify`, {
    method: 'POST',
    body: JSON.stringify({ message })
  })
};
