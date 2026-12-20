import { createRouter, createWebHistory } from 'vue-router'
import PortalLayout from '../layouts/PortalLayout.vue'

const routes = [
  {
    path: '/',
    component: PortalLayout,
    children: [
      { path: '', name: 'home', component: () => import('../views/HomeView.vue') },
      { path: 'catalogue', name: 'catalogue', component: () => import('../views/CatalogueView.vue') },
      { path: 'vehicle/:id', name: 'vehicle-detail', component: () => import('../views/VehicleDetailView.vue') },
      { path: 'how-it-works', name: 'how-it-works', component: () => import('../views/HowItWorksView.vue') },
      { path: 'services', name: 'services', component: () => import('../views/ServicesView.vue') },
      { path: 'contact', name: 'contact', component: () => import('../views/ContactView.vue') },
      { path: 'favorites', name: 'favorites', component: () => import('../views/FavoritesView.vue') },
      { path: 'login', name: 'login', component: () => import('../views/LoginView.vue') },
      { path: 'register', name: 'register', component: () => import('../views/RegisterView.vue') },
      { path: ':pathMatch(.*)*', name: 'not-found', component: () => import('../views/NotFoundView.vue') }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  }
})

export default router
