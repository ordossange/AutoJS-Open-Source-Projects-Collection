import axios from 'axios';

const API_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:5000/api';

const api = axios.create({
  baseURL: API_URL,
  headers: { 'Content-Type': 'application/json' },
});

api.interceptors.request.use((config) => {
  if (typeof window !== 'undefined') {
    const token = localStorage.getItem('axp_token');
    if (token) config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

api.interceptors.response.use(
  (res) => res,
  (err) => {
    if (err.response?.status === 401 && typeof window !== 'undefined') {
      localStorage.removeItem('axp_token');
      localStorage.removeItem('axp_user');
      window.location.href = '/auth/login';
    }
    return Promise.reject(err);
  }
);

export default api;

// ─── Cars ────────────────────────────────────────────────────────
export const getCars = (params) => api.get('/cars', { params });
export const getCar = (id) => api.get(`/cars/${id}`);
export const createCar = (data) => api.post('/cars', data);
export const updateCar = (id, data) => api.put(`/cars/${id}`, data);
export const deleteCar = (id) => api.delete(`/cars/${id}`);
export const getFeaturedCars = () => api.get('/cars/featured/list');
export const getMyCars = () => api.get('/cars/my/listings');

// ─── Bikes ───────────────────────────────────────────────────────
export const getBikes = (params) => api.get('/bikes', { params });
export const getBike = (id) => api.get(`/bikes/${id}`);
export const createBike = (data) => api.post('/bikes', data);
export const updateBike = (id, data) => api.put(`/bikes/${id}`, data);
export const deleteBike = (id) => api.delete(`/bikes/${id}`);
export const getFeaturedBikes = () => api.get('/bikes/featured/list');

// ─── Parts ───────────────────────────────────────────────────────
export const getParts = (params) => api.get('/parts', { params });
export const getPart = (id) => api.get(`/parts/${id}`);
export const createPart = (data) => api.post('/parts', data);
export const updatePart = (id, data) => api.put(`/parts/${id}`, data);
export const deletePart = (id) => api.delete(`/parts/${id}`);

// ─── Blogs ───────────────────────────────────────────────────────
export const getBlogs = (params) => api.get('/blogs', { params });
export const getBlog = (slug) => api.get(`/blogs/${slug}`);
export const getFeaturedBlogs = () => api.get('/blogs/featured');

// ─── Inspections ─────────────────────────────────────────────────
export const bookInspection = (data) => api.post('/inspections', data);
export const getMyInspections = () => api.get('/inspections/my');

// ─── Dealers ─────────────────────────────────────────────────────
export const getDealers = (params) => api.get('/dealers', { params });
export const getDealer = (id) => api.get(`/dealers/${id}`);
export const createDealer = (data) => api.post('/dealers', data);

// ─── Auth ────────────────────────────────────────────────────────
export const login = (data) => api.post('/auth/login', data);
export const register = (data) => api.post('/auth/register', data);
export const getMe = () => api.get('/auth/me');
export const updateProfile = (data) => api.put('/auth/profile', data);
