/**
 * api.js
 * Central API service — all HTTP calls to the Spring Boot backend go here.
 * Base URL: http://localhost:8080/familytree/api
 */

const BASE_URL = 'http://localhost:8080/familytree/api';

const headers = { 'Content-Type': 'application/json' };

async function request(url, options = {}) {
  const res = await fetch(url, { headers, ...options });
  if (!res.ok) throw new Error(`Request failed: ${res.status} ${res.statusText}`);
  if (res.status === 204) return null;
  return res.json();
}

// ?? Person API ????????????????????????????????????????????????????????????????

export const personApi = {
  getFullTree:  ()           => request(`${BASE_URL}/persons/tree`),
  getAll:       ()           => request(`${BASE_URL}/persons`),
  getById:      (id)         => request(`${BASE_URL}/persons/${id}`),
  getChildren:  (id)         => request(`${BASE_URL}/persons/${id}/children`),
  getAncestors: (id)         => request(`${BASE_URL}/persons/${id}/ancestors`),
  create:       (person)     => request(`${BASE_URL}/persons`,     { method: 'POST', body: JSON.stringify(person) }),
  update:       (id, person) => request(`${BASE_URL}/persons/${id}`, { method: 'PUT',  body: JSON.stringify(person) }),
  remove:       (id)         => request(`${BASE_URL}/persons/${id}`, { method: 'DELETE' }),
};

// ?? Category API ??????????????????????????????????????????????????????????????

export const categoryApi = {
  getAll:   ()               => request(`${BASE_URL}/categories`),
  getById:  (id)             => request(`${BASE_URL}/categories/${id}`),
  create:   (category)       => request(`${BASE_URL}/categories`,     { method: 'POST', body: JSON.stringify(category) }),
  update:   (id, category)   => request(`${BASE_URL}/categories/${id}`, { method: 'PUT',  body: JSON.stringify(category) }),
  remove:   (id)             => request(`${BASE_URL}/categories/${id}`, { method: 'DELETE' }),
};
