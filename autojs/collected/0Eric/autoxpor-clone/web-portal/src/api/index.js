import request from './request'

// ---- Auth ----
export function login(payload) {
  return request.post('/auth/login', payload)
}
export function register(payload) {
  return request.post('/auth/register', payload)
}
export function refresh(refreshToken) {
  return request.post('/auth/refresh', { refreshToken })
}
export function fetchMe() {
  return request.get('/auth/me')
}

// ---- Catalogue (public) ----
export function fetchBrands(withModels = true) {
  return request.get('/catalogue/brands', { params: { withModels } })
}
export function fetchFeatured(limit = 8) {
  return request.get('/catalogue/vehicles/featured', { params: { limit } })
}
export function fetchVehicles(params) {
  return request.get('/catalogue/vehicles', { params })
}
export function fetchVehicle(id) {
  return request.get(`/catalogue/vehicles/${id}`)
}

// ---- Dictionaries ----
export function fetchDict(type) {
  return request.get(`/dicts/${type}`)
}

// ---- Leads (public) ----
export function submitLead(payload) {
  return request.post('/leads', payload)
}

// ---- Favorites (customer) ----
export function fetchMyFavorites() {
  return request.get('/customers/favorites')
}
export function fetchMyFavoriteIds() {
  return request.get('/customers/favorites/ids')
}
export function addFavorite(vehicleId) {
  return request.post('/customers/favorites', { vehicleId })
}
export function removeFavorite(vehicleId) {
  return request.delete(`/customers/favorites/${vehicleId}`)
}
