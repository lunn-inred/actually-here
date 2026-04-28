const API_BASE = '/api';

export async function fetchClasses() {
  const response = await fetch(`${API_BASE}/classes`);
  return response.json();
}
