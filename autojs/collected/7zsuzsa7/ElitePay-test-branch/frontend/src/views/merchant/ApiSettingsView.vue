<template>
  <!-- API Credentials -->
  <div class="info-card">
    <h3>{{ $t('apiSettings.title') }}</h3>
    <div class="cred-table">
      <!-- Merchant No -->
      <div class="cred-row">
        <span class="cred-label">{{ $t('apiSettings.merchantCode') }}</span>
        <code class="cred-val">{{ me?.merchant_code || '—' }}</code>
        <button class="ctrl-btn" @click="copy(me?.merchant_code)">{{ $t('common.copy') }}</button>
      </div>

      <!-- API Key -->
      <div class="cred-row">
        <span class="cred-label">{{ $t('apiSettings.apiKey') }}</span>
        <code class="cred-val">{{ keyVisible ? (me?.api_key || '—') : '••••••••••••••••••••' }}</code>
        <button
          class="ctrl-btn eye-icon-btn"
          :class="{ active: keyVisible }"
          @click="keyVisible = !keyVisible"
          :aria-label="keyVisible ? 'Hide API key' : 'Show API key'"
          :title="keyVisible ? 'Hide API key' : 'Show API key'"
        >
          <svg v-if="keyVisible" viewBox="0 0 24 24" aria-hidden="true" class="eye-icon">
            <path d="M3 3l18 18" />
            <path d="M10.6 10.6A2.5 2.5 0 0 0 12 15a2.5 2.5 0 0 0 1.8-.8" />
            <path d="M6.2 6.2C3.7 7.8 2 10 2 10s4 7 10 7c1 0 1.9-.2 2.8-.5" />
            <path d="M9.9 4.3c.7-.2 1.4-.3 2.1-.3 6 0 10 6 10 6s-1.1 1.7-3 3.4" />
          </svg>
          <svg v-else viewBox="0 0 24 24" aria-hidden="true" class="eye-icon">
            <path d="M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7-10-7-10-7Z" />
            <circle cx="12" cy="12" r="3.5" />
          </svg>
        </button>
        <button class="ctrl-btn" @click="copy(me?.api_key)">{{ $t('common.copy') }}</button>
      </div>

      <!-- API Secret -->
      <div class="cred-row">
        <span class="cred-label">{{ $t('apiSettings.apiSecret') }}</span>
        <code class="cred-val">{{ secretVisible ? (me?.api_secret || '—') : '••••••••••••••••••••' }}</code>
        <button
          class="ctrl-btn eye-icon-btn"
          :class="{ active: secretVisible }"
          @click="secretVisible = !secretVisible"
          :aria-label="secretVisible ? 'Hide API secret' : 'Show API secret'"
          :title="secretVisible ? 'Hide API secret' : 'Show API secret'"
        >
          <svg v-if="secretVisible" viewBox="0 0 24 24" aria-hidden="true" class="eye-icon">
            <path d="M3 3l18 18" />
            <path d="M10.6 10.6A2.5 2.5 0 0 0 12 15a2.5 2.5 0 0 0 1.8-.8" />
            <path d="M6.2 6.2C3.7 7.8 2 10 2 10s4 7 10 7c1 0 1.9-.2 2.8-.5" />
            <path d="M9.9 4.3c.7-.2 1.4-.3 2.1-.3 6 0 10 6 10 6s-1.1 1.7-3 3.4" />
          </svg>
          <svg v-else viewBox="0 0 24 24" aria-hidden="true" class="eye-icon">
            <path d="M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7-10-7-10-7Z" />
            <circle cx="12" cy="12" r="3.5" />
          </svg>
        </button>
        <button class="ctrl-btn" @click="copy(me?.api_secret)">{{ $t('common.copy') }}</button>
      </div>

      <!-- API Docs -->
      <div class="cred-row">
        <span class="cred-label">{{ $t('apiSettings.apiDocs') }}</span>
        <span class="cred-val docs-link">{{ docsUrl }}</span>
        <a class="ctrl-btn" :href="docsUrl" target="_blank" rel="noreferrer">{{ $t('apiSettings.openDocs') }}</a>
      </div>
    </div>
  </div>

  <!-- Callback / Security Settings -->
  <div class="info-card">
    <h3>{{ $t('apiSettings.settingsTitle') }}</h3>
    <div class="settings-form">
      <div class="field-row">
        <label>{{ $t('apiSettings.notifyUrl') }}</label>
        <input v-model="settings.notify_url" :placeholder="$t('apiSettings.notifyUrlPlaceholder')" />
      </div>
      <div class="field-row">
        <label>{{ $t('apiSettings.callbackIp') }}</label>
        <input v-model="settings.callback_ip" :placeholder="$t('apiSettings.callbackIpPlaceholder')" />
      </div>
      <div class="field-row">
        <label>{{ $t('apiSettings.ipWhitelist') }}</label>
        <textarea v-model="settings.ip_whitelist" :placeholder="$t('apiSettings.ipWhitelistPlaceholder')" rows="3" />
      </div>
      <div v-if="settingsMsg" :class="settingsOk ? 'ok-msg' : 'login-error'">{{ settingsMsg }}</div>
      <div class="form-actions">
        <button class="primary" @click="saveSettings">{{ $t('apiSettings.saveSettings') }}</button>
      </div>
    </div>
  </div>

  <!-- Daily Reconciliation -->
  <div class="info-card">
    <h3>{{ $t('apiSettings.reconTitle') }}</h3>
    <div class="recon-row">
      <label class="recon-switch">
        <input type="checkbox" :checked="reconEnabled" :disabled="reconSaving" @change="toggleRecon($event.target.checked)" />
        <span class="recon-slider"></span>
      </label>
      <span class="recon-label">{{ $t('apiSettings.reconEnable') }}</span>
    </div>
    <p class="recon-hint">{{ $t('apiSettings.reconHint') }}</p>
    <div v-if="reconMsg" :class="reconOk ? 'ok-msg' : 'login-error'">{{ reconMsg }}</div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { merchantApi } from '../../api/merchant.js';
import { copyText as copyToClipboard } from '../../utils/clipboard.js';

const { t } = useI18n();
const me = ref(null);
const keyVisible = ref(false);
const secretVisible = ref(false);

const docsUrl = `${location.protocol}//docs.${location.hostname.replace(/^(merchant|admin|pay|www)\./, '')}`;

const settings = reactive({ notify_url: '', callback_ip: '', ip_whitelist: '' });
const settingsMsg = ref('');
const settingsOk = ref(false);

const reconEnabled = ref(false);
const reconSaving = ref(false);
const reconMsg = ref('');
const reconOk = ref(false);

onMounted(async () => {
  me.value = await merchantApi.me();
  settings.notify_url = me.value.notify_url || '';
  settings.ip_whitelist = me.value.ip_whitelist || '';
  try {
    const r = await merchantApi.getReconSettings();
    reconEnabled.value = Number(r?.dailyReconEnabled) === 1;
  } catch { /* section stays off; the toggle retries the save path */ }
});

async function toggleRecon(checked) {
  reconMsg.value = '';
  reconSaving.value = true;
  try {
    await merchantApi.updateReconSettings({ dailyReconEnabled: checked ? 1 : 0 });
    reconEnabled.value = checked;
    reconOk.value = true;
    reconMsg.value = t('apiSettings.reconSaved');
  } catch (e) {
    reconOk.value = false;
    reconMsg.value = e.message;
  } finally {
    reconSaving.value = false;
  }
}

function copy(text) {
  if (!text) return;
  copyToClipboard(text).then(ok => { if (ok) alert(t('apiSettings.copied')); });
}

async function saveSettings() {
  settingsMsg.value = '';
  try {
    await merchantApi.updateSettings({
      notify_url: settings.notify_url || null,
      ip_whitelist: settings.ip_whitelist || null,
    });
    settingsOk.value = true;
    settingsMsg.value = t('apiSettings.settingsSaved');
  } catch (e) {
    settingsOk.value = false;
    settingsMsg.value = e.message;
  }
}
</script>

<style scoped>
.cred-table {
  margin-top: 14px;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.cred-row {
  display: flex;
  align-items: center;
  gap: 8px;
}

.cred-label {
  flex: 0 0 100px;
  font-size: 13px;
  color: #64748b;
  font-weight: 500;
}

.cred-val {
  font-family: monospace;
  font-size: 13px;
  background: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  padding: 4px 10px;
  width: 300px;
  max-width: 100%;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

@media (max-width: 480px) {
  .cred-row { flex-wrap: wrap; }
  .cred-label { flex: 0 0 100%; font-size: 12px; }
  .cred-value-row { width: 100%; }
  .cred-val { width: 100%; }
  .settings-form { max-width: 100%; }
}

.docs-link {
  font-family: inherit;
  color: #3b82f6;
  font-size: 13px;
}

.ctrl-btn {
  flex-shrink: 0;
  font-size: 12px;
  padding: 3px 10px;
  border: 1px solid #e2e8f0;
  border-radius: 5px;
  background: #f8fafc;
  color: #475569;
  cursor: pointer;
  text-decoration: none;
}

.ctrl-btn:hover {
  background: #f1f5f9;
}

.ctrl-btn.eye-icon-btn {
  min-width: 32px;
  padding: 3px 6px;
  color: #3b82f6;
  border-color: #bfdbfe;
  line-height: 1;
}

.ctrl-btn.eye-icon-btn.active {
  background: #eff6ff;
  color: #1d4ed8;
  border-color: #93c5fd;
}

.ctrl-btn.eye-icon-btn:not(.active) {
  opacity: 0.72;
}

.eye-icon {
  width: 16px;
  height: 16px;
  display: block;
  stroke: currentColor;
  fill: none;
  stroke-width: 1.8;
  stroke-linecap: round;
  stroke-linejoin: round;
}

.eye-icon circle {
  fill: currentColor;
  stroke: none;
}

.settings-form {
  margin-top: 14px;
  display: flex;
  flex-direction: column;
  gap: 12px;
  max-width: 560px;
}

.field-row {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.field-row label {
  font-size: 13px;
  color: #64748b;
  font-weight: 500;
}

.field-row input,
.field-row textarea {
  font-size: 13px;
  margin-top: 0;
}

.field-row textarea {
  resize: vertical;
  font-family: monospace;
}

.form-actions {
  margin-top: 4px;
}

.recon-row {
  margin-top: 14px;
  display: flex;
  align-items: center;
  gap: 10px;
}

.recon-label {
  font-size: 13px;
  color: #475569;
  font-weight: 500;
}

.recon-hint {
  margin: 8px 0 0;
  font-size: 12px;
  color: #94a3b8;
  line-height: 1.6;
}

.recon-switch {
  position: relative;
  display: inline-block;
  width: 40px;
  height: 22px;
  flex-shrink: 0;
}

.recon-switch input {
  opacity: 0;
  width: 0;
  height: 0;
}

.recon-slider {
  position: absolute;
  inset: 0;
  border-radius: 999px;
  background: #cbd5e1;
  transition: background 0.15s;
  cursor: pointer;
}

.recon-slider::before {
  content: '';
  position: absolute;
  top: 2px;
  left: 2px;
  width: 18px;
  height: 18px;
  border-radius: 50%;
  background: #fff;
  transition: transform 0.15s;
  box-shadow: 0 1px 2px rgba(15, 23, 42, 0.2);
}

.recon-switch input:checked + .recon-slider {
  background: #14b8a6;
}

.recon-switch input:checked + .recon-slider::before {
  transform: translateX(18px);
}

.recon-switch input:disabled + .recon-slider {
  opacity: 0.6;
  cursor: not-allowed;
}
</style>
