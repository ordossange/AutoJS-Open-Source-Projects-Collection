<template>
  <div class="stack">
    <div class="panel table-toolbar">
      <button v-if="canManage" class="primary" @click="openCreate">{{ $t('merchant.createPersonnel') }}</button>
      <button @click="load">{{ $t('common.refresh') }}</button>
      <span v-if="!canManage" class="hint">{{ $t('merchant.ownerOnlyHint') }}</span>
    </div>

    <div v-if="error" class="panel info-card">
      <h3>{{ $t('merchant.personnelErrorTitle') }}</h3>
      <div class="hint">{{ error }}</div>
    </div>

    <div v-if="canManage" class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('login.username') }}</th>
            <th>{{ $t('merchant.role') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('merchant.twoFA') }}</th>
            <th>{{ $t('merchant.lastLogin') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length">
            <td colspan="7" style="text-align:center;color:#94a3b8;padding:28px">{{ $t('merchant.noPersonnel') }}</td>
          </tr>
          <tr v-for="u in list" :key="u.id">
            <td>
              <div style="font-weight:600">{{ u.username }}</div>
              <div v-if="u.id === currentUser?.id" class="hint">{{ $t('merchant.currentAccount') }}</div>
            </td>
            <td>
              <span :class="['status', u.role === 'owner' ? 'role-owner' : 'role-staff']">{{ $t(`merchant.role_${u.role}`) }}</span>
            </td>
            <td><StatusBadge :status="u.status" /></td>
            <td>{{ u.has_2fa ? '✓' : '—' }}</td>
            <td>{{ fmtDate(u.last_login_at) }}</td>
            <td>{{ fmtDate(u.created_at) }}</td>
            <td>
              <div class="row-actions">
                <button style="font-size:12px;padding:3px 8px" @click="openEdit(u)">{{ $t('common.edit') }}</button>
                <button style="font-size:12px;padding:3px 8px" @click="promptResetPwd(u)">{{ $t('merchant.resetPassword') }}</button>
                <button
                  style="font-size:12px;padding:3px 8px"
                  :class="u.status === 'active' ? '' : 'primary'"
                  @click="toggleStatus(u)"
                >{{ u.status === 'active' ? $t('common.disabled') : $t('common.enabled') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>

  <div v-if="createModal.open" class="modal-backdrop" @click.self="createModal.open = false">
    <div class="modal">
      <h3>{{ $t('merchant.createPersonnel') }}</h3>
      <label>{{ $t('login.username') }}<input v-model.trim="createModal.username" autocomplete="off" /></label>
      <label>{{ $t('login.password') }}<input v-model="createModal.password" type="password" autocomplete="new-password" /></label>
      <label>{{ $t('merchant.role') }}
        <select v-model="createModal.role">
          <option value="staff">{{ $t('merchant.role_staff') }}</option>
          <option value="owner">{{ $t('merchant.role_owner') }}</option>
        </select>
      </label>
      <label>{{ $t('common.status') }}
        <select v-model="createModal.status">
          <option value="active">{{ $t('common.active') }}</option>
          <option value="disabled">{{ $t('common.disabled') }}</option>
        </select>
      </label>
      <div v-if="createModal.error" class="login-error">{{ createModal.error }}</div>
      <div class="modal-actions">
        <button @click="createModal.open = false">{{ $t('common.cancel') }}</button>
        <button class="primary" :disabled="createModal.loading" @click="doCreate">
          {{ createModal.loading ? $t('common.loading') : $t('common.create') }}
        </button>
      </div>
    </div>
  </div>

  <div v-if="editModal.open" class="modal-backdrop" @click.self="editModal.open = false">
    <div class="modal">
      <h3>{{ $t('merchant.editPersonnel') }}</h3>
      <label>{{ $t('login.username') }}<input v-model.trim="editModal.username" autocomplete="off" /></label>
      <label>{{ $t('merchant.role') }}
        <select v-model="editModal.role" :disabled="editModal.id === currentUser?.id">
          <option value="staff">{{ $t('merchant.role_staff') }}</option>
          <option value="owner">{{ $t('merchant.role_owner') }}</option>
        </select>
      </label>
      <label>{{ $t('common.status') }}
        <select v-model="editModal.status" :disabled="editModal.id === currentUser?.id">
          <option value="active">{{ $t('common.active') }}</option>
          <option value="disabled">{{ $t('common.disabled') }}</option>
        </select>
      </label>
      <div v-if="editModal.id === currentUser?.id" class="hint">{{ $t('merchant.selfEditHint') }}</div>
      <div v-if="editModal.error" class="login-error">{{ editModal.error }}</div>
      <div class="modal-actions">
        <button @click="editModal.open = false">{{ $t('common.cancel') }}</button>
        <button class="primary" :disabled="editModal.loading" @click="doEdit">
          {{ editModal.loading ? $t('common.loading') : $t('common.save') }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import StatusBadge from '../../components/StatusBadge.vue';
import { merchantApi } from '../../api/merchant.js';
import { useToast } from '../../toast.js';

const { t } = useI18n();
const { toast } = useToast();

const currentUser = ref(loadUser());
const list = ref([]);
const error = ref('');
const canManage = computed(() => currentUser.value?.role === 'owner');

const createModal = reactive({ open: false, username: '', password: '', role: 'staff', status: 'active', loading: false, error: '' });
const editModal = reactive({ open: false, id: null, username: '', role: 'staff', status: 'active', loading: false, error: '' });

function loadUser() {
  try { return JSON.parse(localStorage.getItem('gw_merchant_user') || 'null'); } catch { return null; }
}

function fmtDate(d) { return d ? new Date(d).toLocaleString() : '—'; }

function openCreate() {
  if (!canManage.value) return toast(t('merchant.ownerOnlyHint'), 'warning');
  Object.assign(createModal, { open: true, username: '', password: '', role: 'staff', status: 'active', error: '' });
}

function openEdit(u) {
  if (!canManage.value) return toast(t('merchant.ownerOnlyHint'), 'warning');
  Object.assign(editModal, { open: true, id: u.id, username: u.username, role: u.role || 'staff', status: u.status || 'active', error: '' });
}

async function load() {
  error.value = '';
  if (!canManage.value) return;
  try {
    const data = await merchantApi.users();
    list.value = data.list || [];
  } catch (e) {
    error.value = e.message;
  }
}

async function doCreate() {
  createModal.error = '';
  if (!createModal.username || !createModal.password) {
    createModal.error = t('merchant.usernamePasswordRequired');
    return;
  }
  if (createModal.password.length < 8) {
    createModal.error = t('merchant.passwordTooShort');
    return;
  }
  createModal.loading = true;
  try {
    await merchantApi.createUser({
      username: createModal.username,
      password: createModal.password,
      role: createModal.role,
      status: createModal.status,
    });
    toast(t('merchant.personnelCreated'), 'success');
    createModal.open = false;
    await load();
  } catch (e) {
    createModal.error = e.message;
  } finally {
    createModal.loading = false;
  }
}

async function doEdit() {
  editModal.error = '';
  editModal.loading = true;
  try {
    await merchantApi.updateUser(editModal.id, {
      username: editModal.username,
      role: editModal.id === currentUser.value?.id ? undefined : editModal.role,
      status: editModal.id === currentUser.value?.id ? undefined : editModal.status,
    });
    toast(t('merchant.personnelUpdated'), 'success');
    editModal.open = false;
    await load();
  } catch (e) {
    editModal.error = e.message;
  } finally {
    editModal.loading = false;
  }
}

async function toggleStatus(u) {
  if (u.id === currentUser.value?.id && u.status !== 'active') {
    toast(t('merchant.selfEditHint'), 'warning');
    return;
  }
  const next = u.status === 'active' ? 'disabled' : 'active';
  const statusLabel = next === 'active' ? t('common.active') : t('common.disabled');
  if (!confirm(t('merchant.toggleStatusConfirm', { username: u.username, status: statusLabel }))) return;
  try {
    await merchantApi.setUserStatus(u.id, next);
    await load();
  } catch (e) {
    toast(e.message, 'error');
  }
}

async function promptResetPwd(u) {
  const newPassword = prompt(t('merchant.newPasswordPrompt', { username: u.username }));
  if (!newPassword) return;
  if (newPassword.length < 8) {
    toast(t('merchant.passwordTooShort'), 'warning');
    return;
  }
  try {
    await merchantApi.resetUserPassword(u.id, newPassword);
    toast(t('merchant.passwordReset'), 'success');
  } catch (e) {
    toast(e.message, 'error');
  }
}

onMounted(load);
</script>
