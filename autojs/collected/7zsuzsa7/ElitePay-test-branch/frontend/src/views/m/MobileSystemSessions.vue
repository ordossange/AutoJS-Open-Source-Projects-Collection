<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mSystemSessions.back') }}</button>
      <span class="m-top__title">{{ $t('mSystemSessions.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <div class="card toolbar">
        <div class="toolbar__info">
          <span class="muted">{{ $t('mSystemSessions.currentOnline') }}</span>
          <span class="count">{{ sessions.length }}</span>
        </div>
        <button class="btn btn--danger" :disabled="loading || revokingAll || sessions.length === 0" @click="onRevokeAll">
          {{ revokingAll ? $t('mSystemSessions.processing') : $t('mSystemSessions.revokeOthers') }}
        </button>
      </div>

      <div v-if="error" class="err">{{ error }}</div>

      <div v-if="loading" class="card muted">{{ $t('common.loading') }}</div>

      <div v-else-if="sessions.length === 0" class="card muted">{{ $t('common.noData') }}</div>

      <template v-else>
        <div v-for="s in sessions" :key="s.id" class="card session">
          <div class="session__head">
            <div class="session__user">{{ s.username || $t('mSystemSessions.unknownUser') }}</div>
            <span v-if="s.id === currentSid" class="chip chip--ok">{{ $t('mSystemSessions.currentSession') }}</span>
          </div>

          <div class="row"><span class="label">IP</span><span class="val">{{ s.ip || '—' }}</span></div>
          <div class="row"><span class="label">{{ $t('mSystemSessions.loginTime') }}</span><span class="val">{{ fmt(s.created_at) }}</span></div>
          <div class="row"><span class="label">{{ $t('mSystemSessions.lastActive') }}</span><span class="val">{{ fmt(s.last_seen_at) }}</span></div>
          <div class="row"><span class="label">{{ $t('mSystemSessions.expiresAt') }}</span><span class="val">{{ fmt(s.expires_at) }}</span></div>
          <div v-if="s.user_agent" class="row row--ua"><span class="label">{{ $t('mSystemSessions.device') }}</span><span class="val ua">{{ s.user_agent }}</span></div>

          <div class="session__actions">
            <button
              class="btn btn--danger btn--sm"
              :disabled="s.id === currentSid || revokingId === s.id"
              @click="onRevokeOne(s)"
            >
              {{ s.id === currentSid ? $t('mSystemSessions.cannotRevokeCurrent') : (revokingId === s.id ? $t('mSystemSessions.revoking') : $t('mSystemSessions.revokeThis')) }}
            </button>
          </div>
        </div>
      </template>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const sessions = ref([]);
const loading = ref(false);
const error = ref('');
const revokingId = ref('');
const revokingAll = ref(false);
const currentSid = ref('');

function fmt(v) {
  if (!v) return '—';
  const d = new Date(v);
  if (isNaN(d.getTime())) return String(v);
  return d.toLocaleString();
}

function readCurrentSid() {
  try {
    const token = localStorage.getItem('gw_admin_token');
    if (!token) return '';
    const parts = token.split('.');
    if (parts.length < 2) return '';
    let b64 = parts[1].replace(/-/g, '+').replace(/_/g, '/');
    while (b64.length % 4) b64 += '=';
    const payload = JSON.parse(atob(b64));
    return payload.sid || '';
  } catch (e) {
    return '';
  }
}

async function load() {
  loading.value = true;
  error.value = '';
  try {
    const data = await adminApi.getSessions();
    sessions.value = Array.isArray(data) ? data : [];
  } catch (e) {
    error.value = e?.message || t('mSystemSessions.loadFailed');
  } finally {
    loading.value = false;
  }
}

async function onRevokeOne(s) {
  if (s.id === currentSid.value) return;
  if (!window.confirm(t('mSystemSessions.revokeOneConfirm', { name: s.username || '' }))) return;
  revokingId.value = s.id;
  error.value = '';
  try {
    await adminApi.revokeSession(s.id);
    sessions.value = sessions.value.filter((x) => x.id !== s.id);
  } catch (e) {
    error.value = e?.message || t('mSystemSessions.revokeFailed');
  } finally {
    revokingId.value = '';
  }
}

async function onRevokeAll() {
  if (!window.confirm(t('mSystemSessions.revokeAllConfirm'))) return;
  revokingAll.value = true;
  error.value = '';
  try {
    await adminApi.revokeAllSessions();
    sessions.value = sessions.value.filter((x) => x.id === currentSid.value);
    await load();
  } catch (e) {
    error.value = e?.message || t('mSystemSessions.actionFailed');
  } finally {
    revokingAll.value = false;
  }
}

onMounted(() => {
  currentSid.value = readCurrentSid();
  load();
});
</script>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; height: 50px; background: #0f766e; color: #fff; padding: 0 8px; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; padding: 8px; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 56px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }
.muted { color: #8a93a6; }
.err { color: #e64340; font-size: 14px; margin-bottom: 12px; }

.toolbar { display: flex; align-items: center; justify-content: space-between; }
.toolbar__info { display: flex; flex-direction: column; gap: 2px; }
.toolbar__info .muted { font-size: 12px; }
.count { font-size: 22px; font-weight: 700; color: #134e4a; }

.session__head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; }
.session__user { font-size: 16px; font-weight: 600; color: #134e4a; }

.row { display: flex; justify-content: space-between; gap: 10px; padding: 4px 0; font-size: 14px; }
.label { color: #5a6478; flex-shrink: 0; }
.val { color: #134e4a; text-align: right; word-break: break-all; }
.row--ua .val.ua { color: #8a93a6; font-size: 12px; }

.session__actions { margin-top: 10px; }

.chip { display: inline-block; border-radius: 999px; background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; }
.chip--ok { background: #e6f7f0; color: #0e8a63; }

.btn { border: none; border-radius: 10px; padding: 10px 14px; font-size: 14px; font-weight: 600; color: #fff; background: #0f766e; }
.btn--danger { background: #e64340; }
.btn--sm { padding: 8px 12px; font-size: 13px; }
.btn:disabled { opacity: .5; }
</style>
