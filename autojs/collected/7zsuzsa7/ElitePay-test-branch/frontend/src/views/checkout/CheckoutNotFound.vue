<template>
  <div class="cnf-wrap">
    <div class="cnf-card">
      <div class="cnf-icon" aria-hidden="true">
        <svg viewBox="0 0 24 24" width="30" height="30" fill="none" stroke="currentColor"
             stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
          <circle cx="12" cy="12" r="9" />
          <line x1="12" y1="8" x2="12" y2="12" />
          <line x1="12" y1="16" x2="12.01" y2="16" />
        </svg>
      </div>
      <h1 class="cnf-h1">Page not found</h1>
      <p class="cnf-muted">This payment link is invalid or has expired. Please use the link provided by the store.</p>
    </div>
  </div>
</template>

<script setup>
// 收银台专用门户的中性 404：不暴露任何后台/平台信息。
</script>

<style scoped>
.cnf-wrap { min-height: 100vh; display: flex; align-items: center; justify-content: center; padding: 20px; background: #f2f4f7; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; }
.cnf-card { width: 100%; max-width: 420px; background: #fff; border-radius: 16px; padding: 40px 28px; text-align: center; box-shadow: 0 4px 24px rgba(16, 24, 40, 0.06); }
.cnf-icon { width: 56px; height: 56px; margin: 0 auto 14px; border-radius: 50%; background: #fef3f2; color: #d92d20; display: flex; align-items: center; justify-content: center; }
.cnf-h1 { font-size: 19px; font-weight: 700; color: #101828; margin: 6px 0 10px; }
.cnf-muted { font-size: 13.5px; color: #667085; line-height: 1.5; margin: 0; }
</style>
