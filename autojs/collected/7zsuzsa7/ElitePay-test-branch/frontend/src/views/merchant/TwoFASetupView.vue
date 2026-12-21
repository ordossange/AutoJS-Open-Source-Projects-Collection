<template>
  <div class="login-page">
    <div class="login-card" style="max-width:420px">
      <div class="login-brand">Elitepay</div>
      <div class="login-sub" style="margin-bottom:20px">{{ $t('twofa.setupTitle') }}</div>

      <!-- Step 1: Show QR code -->
      <div v-if="step === 'qr'">
        <p style="font-size:13px;color:#374151;margin-bottom:12px;line-height:1.6">
          {{ $t('twofa.setupInstruction') }}
        </p>
        <div v-if="qrLoading" style="text-align:center;padding:24px;color:#94a3b8">{{ $t('common.loading') }}…</div>
        <div v-else-if="qrError" style="color:#dc2626;font-size:13px;padding:8px 0">{{ qrError }}</div>
        <div v-else>
          <div style="display:flex;justify-content:center;margin-bottom:16px">
            <img :src="qrDataUrl" alt="QR Code" style="width:200px;height:200px;border:1px solid #e2e8f0;border-radius:8px" />
          </div>
          <div style="background:#f8fafc;border:1px solid #e2e8f0;border-radius:6px;padding:10px;margin-bottom:16px">
            <div style="font-size:11px;color:#64748b;margin-bottom:4px">{{ $t('twofa.manualKey') }}</div>
            <code style="font-size:13px;word-break:break-all;color:#1e293b">{{ secret }}</code>
          </div>
          <form @submit.prevent="submitConfirm">
            <label>{{ $t('twofa.enterCode') }}</label>
            <input v-model="totpCode" type="text" inputmode="numeric" pattern="[0-9]{6}"
                   maxlength="6" autocomplete="one-time-code" placeholder="000000"
                   style="letter-spacing:6px;font-size:22px;text-align:center;font-family:monospace" required />
            <div v-if="confirmError" class="login-error">{{ confirmError }}</div>
            <button class="primary" :disabled="confirming" type="submit" style="margin-top:8px">
              {{ confirming ? $t('twofa.verifying') : $t('twofa.confirmAndLogin') }}
            </button>
          </form>
        </div>
      </div>

      <!-- Done state (should redirect quickly) -->
      <div v-if="step === 'done'" style="text-align:center;padding:24px;color:#16a34a">
        ✓ {{ $t('twofa.setupSuccess') }}
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { merchantApi } from '../../api/merchant.js';

const router = useRouter();
const route  = useRoute();

const step         = ref('qr');
const qrLoading    = ref(true);
const qrError      = ref('');
const qrDataUrl    = ref('');
const secret       = ref('');
const confirmToken = ref('');
const totpCode     = ref('');
const confirming   = ref(false);
const confirmError = ref('');

onMounted(async () => {
  const setupToken = route.query.t;
  if (!setupToken) {
    qrError.value = 'Missing setup token, please login again.';
    qrLoading.value = false;
    return;
  }
  try {
    const data = await merchantApi.twoFASetup(setupToken);
    qrDataUrl.value    = data.qr_data_url;
    secret.value       = data.secret;
    confirmToken.value = data.confirm_token;
  } catch (e) {
    qrError.value = e.message;
  } finally {
    qrLoading.value = false;
  }
});

async function submitConfirm() {
  confirming.value = true; confirmError.value = '';
  try {
    const data = await merchantApi.twoFAConfirm(confirmToken.value, totpCode.value);
    localStorage.setItem('gw_merchant_token', data.token);
    localStorage.setItem('gw_merchant_user',  JSON.stringify(data.user));
    step.value = 'done';
    router.push('/dashboard');
  } catch (e) {
    confirmError.value = e.message;
    totpCode.value = '';
  } finally {
    confirming.value = false;
  }
}
</script>
