<template>
  <div class="stack">

    <!-- Toolbar -->
    <div class="panel table-toolbar">
      <button class="primary" @click="openCreate">{{ $t('gateway.routing.addBtn') }}</button>
      <select v-model="filterChannel" style="max-width:150px" @change="load">
        <option value="">{{ $t('gateway.allChannels') }}</option>
        <option value="payout">{{ $t('gateway.channelPayout') }}</option>
        <option value="deposit">{{ $t('gateway.channelDeposit') }}</option>
      </select>
      <button @click="load">{{ $t('common.refresh') }}</button>
      <span style="flex:1"></span>
      <button @click="openDryRun">{{ $t('gateway.routing.dryRunBtn') }}</button>
    </div>

    <!-- Table -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('gateway.routing.colRuleName') }}</th>
            <th>{{ $t('gateway.bindings.colProvider') }}</th>
            <th>{{ $t('gateway.bindings.colChannel') }}</th>
            <th>{{ $t('gateway.routing.colPaymentMethod') }}</th>
            <th>{{ $t('gateway.routing.colMerchant') }}</th>
            <th>{{ $t('gateway.routing.colAmountRange') }}</th>
            <th>{{ $t('gateway.routing.colPriority') }}</th>
            <th>{{ $t('common.enabled') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading">
            <td colspan="9" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.loading') }}</td>
          </tr>
          <tr v-else-if="!rules.length">
            <td colspan="9" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('gateway.routing.noData') }}</td>
          </tr>
          <tr v-for="r in rules" :key="r.id">
            <td style="font-weight:500">{{ r.rule_name }}</td>
            <td>
              {{ r.provider_name }}
              <code style="margin-left:4px">{{ r.provider_code }}</code>
            </td>
            <td style="font-size:12px">{{ r.channel_type === 'payout' ? $t('gateway.channelPayout') : $t('gateway.channelDeposit') }}</td>
            <td style="font-size:12px;font-family:monospace">{{ r.payment_method || '—' }}</td>
            <td style="font-size:12px;color:#64748b">{{ r.merchant_name || $t('gateway.routing.globalScope') }}</td>
            <td style="font-family:monospace;font-size:12px">
              {{ r.min_amount != null ? r.min_amount : '—' }} – {{ r.max_amount != null ? r.max_amount : '∞' }}
            </td>
            <td style="text-align:center;font-weight:600">{{ r.priority }}</td>
            <td style="text-align:center">
              <label class="toggle-switch" :title="r.enabled ? $t('gateway.routing.clickToDisable') : $t('gateway.routing.clickToEnable')">
                <input type="checkbox" :checked="!!r.enabled" @change="toggleEnabled(r)" />
                <span class="toggle-slider"></span>
              </label>
            </td>
            <td>
              <div class="row-actions">
                <button style="font-size:12px;padding:3px 8px" @click="openEdit(r)">{{ $t('common.edit') }}</button>
                <button class="danger" style="font-size:12px;padding:3px 8px" @click="remove(r)">{{ $t('common.delete') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

  </div>

  <!-- Create / Edit Modal -->
  <div v-if="form.show" class="modal-overlay" @click.self="form.show = false">
    <div class="modal" style="width:min(560px,92vw)">
      <h3>{{ form.id ? $t('gateway.routing.modalEdit') : $t('gateway.routing.modalCreate') }}</h3>
      <div style="display:grid;gap:10px;margin-top:14px">
        <label>{{ $t('gateway.routing.fieldRuleName') }} <span style="color:#dc2626">*</span>
          <input v-model.trim="form.rule_name" />
        </label>
        <div style="display:grid;grid-template-columns:1fr 1fr 1fr;gap:10px">
          <label>{{ $t('gateway.bindings.fieldProvider') }} <span style="color:#dc2626">*</span>
            <select v-model="form.provider_id">
              <option value="">{{ $t('gateway.selectProvider') }}</option>
              <option v-for="p in providerList" :key="p.id" :value="p.id">{{ p.name }}</option>
            </select>
          </label>
          <label>{{ $t('gateway.bindings.fieldChannelType') }} <span style="color:#dc2626">*</span>
            <select v-model="form.channel_type">
              <option value="payout">{{ $t('gateway.channelPayout') }}</option>
              <option value="deposit">{{ $t('gateway.channelDeposit') }}</option>
            </select>
          </label>
          <label>{{ $t('gateway.routing.colPaymentMethod') }}
            <select v-model="form.payment_method">
              <option value="">{{ $t('gateway.routing.paymentMethodAny') }}</option>
              <option value="GCASH">GCASH</option>
              <option value="MAYA">MAYA</option>
              <option value="QRPH">QRPH</option>
            </select>
          </label>
        </div>
        <label>{{ $t('gateway.routing.colMerchant') }}
          <span style="font-size:11px;color:#94a3b8;font-weight:400"> — {{ $t('gateway.routing.fieldMerchantIdHint') }}</span>
          <select v-model="form.merchant_id">
            <option value="">{{ $t('gateway.routing.globalScope') }}</option>
            <option v-for="m in merchantList" :key="m.id" :value="m.id">{{ m.merchant_name }} (#{{ m.id }})</option>
          </select>
        </label>
        <div style="display:grid;grid-template-columns:1fr 1fr 1fr;gap:10px">
          <label>{{ $t('gateway.bindings.fieldMinAmount') }}
            <input v-model="form.min_amount" type="number" step="0.01" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
          </label>
          <label>{{ $t('gateway.bindings.fieldMaxAmount') }}
            <input v-model="form.max_amount" type="number" step="0.01" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
          </label>
          <label>{{ $t('gateway.routing.colPriority') }}
            <input v-model.number="form.priority" type="number" style="font-family:monospace" />
          </label>
        </div>
        <label>{{ $t('gateway.providers.colNotes') }}
          <textarea v-model="form.notes" rows="2" />
        </label>
        <label style="display:flex;align-items:center;gap:8px;cursor:pointer">
          <input type="checkbox" v-model="form.enabled" style="width:auto;accent-color:#2563eb" />
          <span>{{ $t('gateway.routing.fieldEnabled') }}</span>
          <span style="font-size:11px;color:#64748b">{{ $t('gateway.routing.fieldEnabledHint') }}</span>
        </label>

        <div v-if="form.error" style="color:#dc2626;font-size:13px">{{ form.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="form.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="saving" @click="save">
            {{ form.id ? $t('common.save') : $t('common.create') }}
          </LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- Dry Run Modal -->
  <div v-if="dryRun.show" class="modal-overlay" @click.self="dryRun.show = false">
    <div class="modal" style="width:min(600px,92vw)">
      <h3>{{ $t('gateway.routing.dryRunTitle') }}</h3>
      <p style="font-size:13px;color:#64748b;margin:4px 0 14px">{{ $t('gateway.routing.dryRunDesc') }}</p>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
        <label>{{ $t('gateway.bindings.fieldChannelType') }}
          <select v-model="dryRun.channel_type">
            <option value="payout">{{ $t('gateway.channelPayout') }}</option>
            <option value="deposit">{{ $t('gateway.channelDeposit') }}</option>
          </select>
        </label>
        <label>{{ $t('common.amount') }}
          <input v-model.number="dryRun.amount" type="number" step="0.01" style="font-family:monospace" />
        </label>
        <label>{{ $t('gateway.routing.colPaymentMethod') }}
          <select v-model="dryRun.payment_method">
            <option value="">{{ $t('gateway.routing.paymentMethodAny') }}</option>
            <option value="GCASH">GCASH</option>
            <option value="MAYA">MAYA</option>
            <option value="QRPH">QRPH</option>
          </select>
        </label>
        <label style="grid-column:1/-1">{{ $t('gateway.routing.colMerchant') }}
          <span style="font-size:11px;color:#94a3b8;font-weight:400"> — {{ $t('gateway.routing.dryRunMerchantIdHint') }}</span>
          <select v-model="dryRun.merchant_id">
            <option value="">{{ $t('gateway.routing.globalScope') }}</option>
            <option v-for="m in merchantList" :key="m.id" :value="m.id">{{ m.merchant_name }} (#{{ m.id }})</option>
          </select>
        </label>
      </div>
      <div class="modal-footer" style="padding:0">
        <button @click="dryRun.show = false">{{ $t('common.close') }}</button>
        <LoadingButton class="primary" :loading="dryRun.running" @click="runDryRun">{{ $t('gateway.routing.dryRunSimulate') }}</LoadingButton>
      </div>
      <div v-if="dryRun.result" style="margin-top:14px;background:#0f172a;border-radius:8px;padding:14px;font-size:12px">
        <pre style="margin:0;color:#e2e8f0;white-space:pre-wrap">{{ JSON.stringify(dryRun.result, null, 2) }}</pre>
      </div>
      <div v-if="dryRun.error" style="color:#dc2626;font-size:13px;margin-top:10px">{{ dryRun.error }}</div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../../api/admin.js';
import LoadingButton from '../../../components/LoadingButton.vue';
import { useToast } from '../../../toast.js';

const { t } = useI18n();
const { toast } = useToast();
const rules        = ref([]);
const providerList = ref([]);
const merchantList = ref([]);
const loading      = ref(false);
const saving       = ref(false);
const filterChannel = ref('');

const form = ref({ show: false, id: null, rule_name: '', provider_id: '', channel_type: 'payout', payment_method: '', merchant_id: '', min_amount: '', max_amount: '', priority: 10, enabled: false, notes: '', error: '' });
const dryRun = ref({ show: false, running: false, channel_type: 'payout', amount: '', merchant_id: '', payment_method: '', currency: 'PHP', result: null, error: '' });

async function load() {
  loading.value = true;
  const q = filterChannel.value ? { channel_type: filterChannel.value } : {};
  try { rules.value = await adminApi.getRoutingRules(q); }
  catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

function openCreate() {
  Object.assign(form.value, { show: true, id: null, rule_name: '', provider_id: '', channel_type: 'payout', payment_method: '', merchant_id: '', min_amount: '', max_amount: '', priority: 10, enabled: false, notes: '', error: '' });
}
function openEdit(r) {
  Object.assign(form.value, { show: true, id: r.id, rule_name: r.rule_name, provider_id: r.provider_id, channel_type: r.channel_type, payment_method: r.payment_method || '', merchant_id: r.merchant_id ?? '', min_amount: r.min_amount ?? '', max_amount: r.max_amount ?? '', priority: r.priority, enabled: !!r.enabled, notes: r.notes || '', error: '' });
}
function openDryRun() {
  Object.assign(dryRun.value, { show: true, running: false, channel_type: 'payout', amount: '', merchant_id: '', result: null, error: '' });
}

async function save() {
  if (!form.value.rule_name || !form.value.provider_id) return toast(t('gateway.routing.requiredFields'), 'warning');
  saving.value = true;
  form.value.error = '';
  try {
    const body = { rule_name: form.value.rule_name, provider_id: Number(form.value.provider_id), channel_type: form.value.channel_type, payment_method: form.value.payment_method || null, merchant_id: form.value.merchant_id ? Number(form.value.merchant_id) : null, min_amount: form.value.min_amount !== '' ? Number(form.value.min_amount) : null, max_amount: form.value.max_amount !== '' ? Number(form.value.max_amount) : null, priority: Number(form.value.priority), enabled: form.value.enabled ? 1 : 0, notes: form.value.notes };
    if (form.value.id) await adminApi.updateRoutingRule(form.value.id, body);
    else               await adminApi.createRoutingRule(body);
    toast(form.value.id ? t('gateway.routing.updated') : t('gateway.routing.created'), 'success');
    form.value.show = false;
    await load();
  } catch (e) {
    form.value.error = e.message;
  } finally {
    saving.value = false;
  }
}

async function remove(r) {
  if (!confirm(t('gateway.routing.deleteConfirm', { name: r.rule_name }))) return;
  try { await adminApi.deleteRoutingRule(r.id); toast(t('gateway.routing.deleted'), 'success'); await load(); }
  catch (e) { toast(e.message, 'error'); }
}

async function toggleEnabled(r) {
  try {
    await adminApi.updateRoutingRule(r.id, { enabled: r.enabled ? 0 : 1 });
    r.enabled = r.enabled ? 0 : 1;
    toast(r.enabled ? t('gateway.routing.enabled') : t('gateway.routing.disabled'), 'success');
  } catch (e) { toast(e.message, 'error'); }
}

async function runDryRun() {
  if (!dryRun.value.amount) return toast(t('gateway.routing.dryRunRequired'), 'warning');
  dryRun.value.running = true;
  dryRun.value.result  = null;
  dryRun.value.error   = '';
  try {
    dryRun.value.result = await adminApi.routingDryRun({ channel_type: dryRun.value.channel_type, amount: Number(dryRun.value.amount), merchant_id: dryRun.value.merchant_id ? Number(dryRun.value.merchant_id) : null, payment_method: dryRun.value.payment_method || null, currency: dryRun.value.currency || 'PHP' });
  } catch (e) { dryRun.value.error = e.message; }
  finally { dryRun.value.running = false; }
}

onMounted(async () => {
  await Promise.all([
    load(),
    adminApi.getGatewayProviders().then(r => { providerList.value = r; }),
    adminApi.merchants({ page: 1, page_size: 500 }).then(d => { merchantList.value = d.list || []; }).catch(() => {}),
  ]);
});
</script>
