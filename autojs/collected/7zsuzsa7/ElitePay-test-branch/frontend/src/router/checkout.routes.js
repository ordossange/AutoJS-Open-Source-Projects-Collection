// Public checkout route(s). Merged into the main router elsewhere.
// The customer-facing payment page is reached at /p/:token where :token is
// the opaque session_token. meta.public keeps it out of the auth guards.
export default [
  {
    path: '/p/:token',
    component: () => import('../views/checkout/CheckoutView.vue'),
    meta: { public: true },
  },
];
