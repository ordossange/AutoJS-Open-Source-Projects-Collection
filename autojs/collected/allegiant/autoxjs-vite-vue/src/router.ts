import { createMemoryHistory, createRouter, RouteRecordRaw } from "vue-router";

const routes: Array<RouteRecordRaw> = [
  { path: "/", redirect: "/mine" },
  { path: "/mine", component: () => import('./pages/Mine.vue') },
  { path: "/location", component: () => import('./pages/Location.vue') },
  { path: "/boss", component: () => import('./pages/Boss.vue') },
  { path: "/routine", component: () => import('./pages/Routine.vue') },
  { path: "/timing", component: () => import('./pages/Timing.vue') },
];

const router = createRouter({
  history: createMemoryHistory(),
  routes,
});

export default router;
