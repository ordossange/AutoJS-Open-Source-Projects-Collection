<template>
  <div>
    <div style="display:flex;align-items:center;gap:12px;margin-bottom:16px">
      <button class="btn" @click="load">{{ $t('common.refresh') }}</button>
      <button class="btn btn-danger" @click="revokeAll">{{ $t('adminSessions.revokeAll') }}</button>
      <span style="color:#94a3b8;font-size:13px">{{ $t('adminSessions.onlineCount', { n: rows.length }) }}</span>
    </div>

    <div v-if="loading" style="color:#94a3b8;padding:24px 0">{{ $t('common.loading') }}</div>
    <div v-else-if="!rows.length" style="color:#94a3b8;padding:24px 0">{{ $t('adminSessions.noSessions') }}</div>
    <table v-else class="data-table">
      <thead>
        <tr>
          <th>#</th>
          <th>{{ $t('adminSessions.username') }}</th>
          <th>IP</th>
          <th>{{ $t('adminSessions.loginTime') }}</th>
          <th>{{ $t('adminSessions.lastSeen') }}</th>
          <th>{{ $t('adminSessions.expiresAt') }}</th>
          <th>User-Agent</th>
          <th>{{ $t('common.actions') }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="s in rows" :key="s.id" :class="{ 'current-session': s.id === currentSid }">
          <td>{{ s.id }}</td>
          <td>
            <strong>{{ s.username }}</strong>
            <span v-if="s.id === currentSid" style="margin-left:6px;font-size:11px;background:#1e3a5f;color:#60a5fa;padding:1px 6px;border-radius:4px">{{ $t('adminSessions.current') }}</span>
          </td>
          <td style="font-family:monospace">{{ s.ip }}</td>
          <td style="white-space:nowrap;font-size:13px">{{ fmtDate(s.created_at) }}</td>
          <td style="white-space:nowrap;font-size:13px">{{ fmtDate(s.last_seen_at) }}</td>
          <td style="white-space:nowrap;font-size:13px">{{ fmtDate(s.expires_at) }}</td>
          <td style="max-width:240px;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;font-size:12px;color:#94a3b8" :title="s.user_agent">{{ s.user_agent }}</td>
          <td>
            <button
              v-if="s.id !== currentSid"
              class="btn btn-sm btn-danger"
              @click="revoke(s)"
            >{{ $t('adminSessions.revoke') }}</button>
            <span v-else style="color:#94a3b8;font-size:12px">—</span>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const { t } = useI18n();
const rows = ref([]);
const loading = ref(false);

const currentSid = computed(() => {
  try {
    const token = localStorage.getItem('gw_admin_token') || '';
    if (!token) return null;
    const payload = JSON.parse(atob(token.split('.')[1]));
    return payload.sid || null;
  } catch { return null; }
});

async function load() {
  loading.value = true;
  try {
    rows.value = await adminApi.getSessions();
  } catch (e) {
    alert(e.message);
  } finally {
    loading.value = false;
  }
}

async function revoke(session) {
  if (!confirm(t('adminSessions.revokeConfirm', { username: session.username, ip: session.ip }))) return;
  try {
    await adminApi.revokeSession(session.id);
    rows.value = rows.value.filter(r => r.id !== session.id);
  } catch (e) {
    alert(e.message);
  }
}

async function revokeAll() {
  if (!confirm(t('adminSessions.revokeAllConfirm'))) return;
  try {
    await adminApi.revokeAllSessions();
    await load();
  } catch (e) {
    alert(e.message);
  }
}

function fmtDate(d) {
  if (!d) return '—';
  return new Date(d).toLocaleString('zh-CN', { hour12: false });
}

onMounted(load);
</script>
