<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mGatewayRouting.back') }}</button>
      <span class="m-top__title">{{ $t('mGatewayRouting.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Toolbar -->
      <div class="card">
        <div class="row">
          <input class="inp" v-model="kw" :placeholder="$t('mGatewayRouting.searchPlaceholder')" />
        </div>
        <div class="row" style="margin-top:8px">
          <select class="inp" v-model="filterChannel" @change="load">
            <option value="">{{ $t('mGatewayRouting.allChannels') }}</option>
            <option value="payout">{{ $t('mGatewayRouting.channelPayout') }}</option>
            <option value="deposit">{{ $t('mGatewayRouting.channelDeposit') }}</option>
          </select>
        </div>
        <div class="row" style="margin-top:10px; gap:8px">
          <button class="btn btn-primary" @click="openCreate">{{ $t('mGatewayRouting.newRule') }}</button>
          <button class="btn btn-outline" @click="showDryRun = !showDryRun">{{ $t('mGatewayRouting.routeTest') }}</button>
          <button class="btn btn-outline" @click="load">{{ $t('common.refresh') }}</button>
        </div>
      </div>

      <!-- Dry-run panel -->
      <div class="card" v-if="showDryRun">
        <div class="panel-title">{{ $t('mGatewayRouting.dryRunTitle') }}</div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.channelTypeLabel') }}</label>
          <select class="inp" v-model="dr.channel_type">
            <option value="payout">{{ $t('mGatewayRouting.channelPayout') }}</option>
            <option value="deposit">{{ $t('mGatewayRouting.channelDeposit') }}</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.amountLabel') }}</label>
          <input class="inp" type="number" v-model="dr.amount" :placeholder="$t('mGatewayRouting.amountPlaceholder')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.currencyLabel') }}</label>
          <input class="inp" v-model="dr.currency" :placeholder="$t('mGatewayRouting.currencyPlaceholder')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.paymentMethodOptionalLabel') }}</label>
          <input class="inp" v-model="dr.payment_method" :placeholder="$t('mGatewayRouting.blankAnyPlaceholder')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.merchantIdOptionalLabel') }}</label>
          <input class="inp" type="number" v-model="dr.merchant_id" :placeholder="$t('mGatewayRouting.blankGlobalPlaceholder')" />
        </div>
        <div class="row" style="gap:8px; margin-top:6px">
          <button class="btn btn-primary" :disabled="drLoading" @click="runDryRun">
            {{ drLoading ? $t('mGatewayRouting.testing') : $t('mGatewayRouting.runTest') }}
          </button>
          <button class="btn btn-outline" @click="dryResult = null">{{ $t('mGatewayRouting.clearResult') }}</button>
        </div>
        <div class="err" v-if="drError">{{ drError }}</div>
        <pre class="json" v-if="dryResult">{{ pretty(dryResult) }}</pre>
      </div>

      <!-- Create / edit form -->
      <div class="card" v-if="showForm">
        <div class="panel-title">{{ editId ? $t('mGatewayRouting.editTitle') : $t('mGatewayRouting.createTitle') }}</div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.ruleNameLabel') }}</label>
          <input class="inp" v-model="form.rule_name" :placeholder="$t('mGatewayRouting.ruleNamePlaceholder')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.providerLabel') }}</label>
          <select class="inp" v-model="form.provider_id">
            <option value="">{{ $t('mGatewayRouting.selectProvider') }}</option>
            <option v-for="p in providers" :key="p.id" :value="p.id">{{ p.name }}</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.channelTypeLabel') }}</label>
          <select class="inp" v-model="form.channel_type">
            <option value="payout">{{ $t('mGatewayRouting.channelPayout') }}</option>
            <option value="deposit">{{ $t('mGatewayRouting.channelDeposit') }}</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.paymentMethodLabel') }}</label>
          <input class="inp" v-model="form.payment_method" :placeholder="$t('mGatewayRouting.blankAnyPlaceholder')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.merchantIdLabel') }}</label>
          <input class="inp" type="number" v-model="form.merchant_id" :placeholder="$t('mGatewayRouting.blankGlobalPlaceholder')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.minAmountLabel') }}</label>
          <input class="inp" type="number" v-model="form.min_amount" :placeholder="$t('mGatewayRouting.blankNoMinPlaceholder')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.maxAmountLabel') }}</label>
          <input class="inp" type="number" v-model="form.max_amount" :placeholder="$t('mGatewayRouting.blankNoMaxPlaceholder')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mGatewayRouting.priorityLabel') }}</label>
          <input class="inp" type="number" v-model="form.priority" :placeholder="$t('mGatewayRouting.priorityPlaceholder')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('common.status') }}</label>
          <select class="inp" v-model="form.enabled">
            <option :value="1">{{ $t('mGatewayRouting.enabled') }}</option>
            <option :value="0">{{ $t('mGatewayRouting.disabled') }}</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('common.notes') }}</label>
          <textarea class="inp area" v-model="form.notes" :placeholder="$t('mGatewayRouting.notesPlaceholder')"></textarea>
        </div>
        <div class="err" v-if="formError">{{ formError }}</div>
        <div class="row" style="gap:8px; margin-top:6px">
          <button class="btn btn-primary" :disabled="saving" @click="save">
            {{ saving ? $t('common.saving') : $t('common.save') }}
          </button>
          <button class="btn btn-outline" @click="closeForm">{{ $t('common.cancel') }}</button>
        </div>
      </div>

      <!-- List -->
      <div class="hint" v-if="loading">{{ $t('common.loading') }}</div>
      <div class="err" v-if="error">{{ error }}</div>
      <div class="hint" v-if="!loading && !error && filtered.length === 0">{{ $t('common.noData') }}</div>

      <div class="card item" v-for="r in filtered" :key="r.id">
        <div class="item-head">
          <div class="item-title">{{ r.rule_name }}</div>
          <span class="chip" :class="r.enabled ? 'chip-ok' : 'chip-danger'">
            {{ r.enabled ? $t('mGatewayRouting.enabled') : $t('mGatewayRouting.disabled') }}
          </span>
        </div>
        <div class="kv"><span class="k">{{ $t('mGatewayRouting.providerLabelShort') }}</span><span class="v">{{ r.provider_name || '-' }}<span class="muted" v-if="r.provider_code"> ({{ r.provider_code }})</span></span></div>
        <div class="kv"><span class="k">{{ $t('mGatewayRouting.channel') }}</span><span class="v"><span class="chip">{{ r.channel_type }}</span></span></div>
        <div class="kv"><span class="k">{{ $t('mGatewayRouting.paymentMethodLabel') }}</span><span class="v">{{ r.payment_method || $t('mGatewayRouting.any') }}</span></div>
        <div class="kv"><span class="k">{{ $t('mGatewayRouting.merchant') }}</span><span class="v">{{ r.merchant_name || $t('mGatewayRouting.global') }}</span></div>
        <div class="kv"><span class="k">{{ $t('mGatewayRouting.amountRangeLabel') }}</span><span class="v">{{ amountRange(r) }}</span></div>
        <div class="kv"><span class="k">{{ $t('mGatewayRouting.priorityLabel') }}</span><span class="v">{{ r.priority ?? '-' }}</span></div>
        <div class="kv" v-if="r.notes"><span class="k">{{ $t('common.notes') }}</span><span class="v">{{ r.notes }}</span></div>
        <div class="row" style="gap:8px; margin-top:8px">
          <button class="btn btn-outline" @click="openEdit(r)">{{ $t('common.edit') }}</button>
          <button class="btn btn-danger" @click="remove(r)">{{ $t('common.delete') }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const rules = ref([]);
const providers = ref([]);
const loading = ref(false);
const error = ref('');
const kw = ref('');
const filterChannel = ref('');

const showForm = ref(false);
const editId = ref(null);
const saving = ref(false);
const formError = ref('');
const blankForm = () => ({
  rule_name: '', provider_id: '', channel_type: 'payout', payment_method: '',
  merchant_id: '', min_amount: '', max_amount: '', priority: '', enabled: 1, notes: ''
});
const form = ref(blankForm());

const showDryRun = ref(false);
const dr = ref({ channel_type: 'payout', amount: '', currency: 'PHP', payment_method: '', merchant_id: '' });
const drLoading = ref(false);
const drError = ref('');
const dryResult = ref(null);

const filtered = computed(() => {
  const q = kw.value.trim().toLowerCase();
  if (!q) return rules.value;
  return rules.value.filter(r =>
    (r.rule_name || '').toLowerCase().includes(q) ||
    (r.provider_name || '').toLowerCase().includes(q) ||
    (r.merchant_name || '').toLowerCase().includes(q)
  );
});

function amountRange(r) {
  const cur = r.currency ? ' ' + r.currency : '';
  const lo = r.min_amount == null ? t('mGatewayRouting.unlimited') : Number(r.min_amount).toLocaleString();
  const hi = r.max_amount == null ? t('mGatewayRouting.unlimited') : Number(r.max_amount).toLocaleString();
  return `${lo} ~ ${hi}${cur}`;
}

function pretty(o) {
  try { return JSON.stringify(o, null, 2); } catch { return String(o); }
}

async function load() {
  loading.value = true;
  error.value = '';
  try {
    const args = {};
    if (filterChannel.value) args.channel_type = filterChannel.value;
    const data = await adminApi.getRoutingRules(args);
    rules.value = Array.isArray(data) ? data : (data?.items || []);
  } catch (e) {
    error.value = e.message || t('mGatewayRouting.loadFailed');
  } finally {
    loading.value = false;
  }
}

async function loadProviders() {
  try {
    const data = await adminApi.getGatewayProviders({});
    providers.value = Array.isArray(data) ? data : (data?.items || []);
  } catch (e) {
    providers.value = [];
  }
}

function openCreate() {
  editId.value = null;
  form.value = blankForm();
  formError.value = '';
  showForm.value = true;
}

function openEdit(r) {
  editId.value = r.id;
  form.value = {
    rule_name: r.rule_name ?? '',
    provider_id: r.provider_id ?? '',
    channel_type: r.channel_type ?? 'payout',
    payment_method: r.payment_method ?? '',
    merchant_id: r.merchant_id ?? '',
    min_amount: r.min_amount ?? '',
    max_amount: r.max_amount ?? '',
    priority: r.priority ?? '',
    enabled: r.enabled ? 1 : 0,
    notes: r.notes ?? ''
  };
  formError.value = '';
  showForm.value = true;
}

function closeForm() {
  showForm.value = false;
  editId.value = null;
  formError.value = '';
}

function buildPayload() {
  const f = form.value;
  const num = (v) => (v === '' || v === null || v === undefined ? null : Number(v));
  return {
    rule_name: f.rule_name.trim(),
    provider_id: f.provider_id === '' ? null : Number(f.provider_id),
    channel_type: f.channel_type,
    payment_method: f.payment_method.trim() === '' ? null : f.payment_method.trim(),
    merchant_id: f.merchant_id === '' ? null : Number(f.merchant_id),
    min_amount: num(f.min_amount),
    max_amount: num(f.max_amount),
    priority: f.priority === '' ? null : Number(f.priority),
    enabled: Number(f.enabled) ? 1 : 0,
    notes: f.notes.trim() === '' ? null : f.notes.trim()
  };
}

async function save() {
  formError.value = '';
  const f = form.value;
  if (!f.rule_name.trim()) { formError.value = t('mGatewayRouting.ruleNameRequired'); return; }
  if (f.provider_id === '') { formError.value = t('mGatewayRouting.providerRequired'); return; }
  saving.value = true;
  try {
    const payload = buildPayload();
    if (editId.value) {
      await adminApi.updateRoutingRule(editId.value, payload);
    } else {
      await adminApi.createRoutingRule(payload);
    }
    closeForm();
    await load();
  } catch (e) {
    formError.value = e.message || t('mGatewayRouting.saveFailed');
  } finally {
    saving.value = false;
  }
}

async function remove(r) {
  if (!window.confirm(t('mGatewayRouting.confirmDelete', { name: r.rule_name }))) return;
  try {
    await adminApi.deleteRoutingRule(r.id);
    await load();
  } catch (e) {
    alert(e.message || t('mGatewayRouting.deleteFailed'));
  }
}

async function runDryRun() {
  drError.value = '';
  dryResult.value = null;
  if (dr.value.amount === '' || dr.value.amount == null) { drError.value = t('mGatewayRouting.amountRequired'); return; }
  if (!dr.value.currency.trim()) { drError.value = t('mGatewayRouting.currencyRequired'); return; }
  drLoading.value = true;
  try {
    const body = {
      channel_type: dr.value.channel_type,
      amount: Number(dr.value.amount),
      currency: dr.value.currency.trim()
    };
    if (dr.value.payment_method.trim()) body.payment_method = dr.value.payment_method.trim();
    if (dr.value.merchant_id !== '' && dr.value.merchant_id != null) body.merchant_id = Number(dr.value.merchant_id);
    const res = await adminApi.routingDryRun(body);
    dryResult.value = res;
  } catch (e) {
    drError.value = e.message || t('mGatewayRouting.testFailed');
  } finally {
    drLoading.value = false;
  }
}

onMounted(() => { load(); loadProviders(); });
</script>

<style scoped>
.m-page { background:#f4f7f6; min-height:100dvh; display:flex; flex-direction:column; }
.m-top { display:flex; align-items:center; height:48px; background:#0f766e; color:#fff; padding:0 8px; }
.m-top__back { background:none; border:none; color:#fff; font-size:16px; padding:6px 10px; }
.m-top__title { flex:1; text-align:center; font-size:17px; font-weight:600; }
.m-top__spacer { width:56px; }
.m-body { flex:1; padding:14px; overflow-y:auto; }

.card { background:#fff; border-radius:14px; padding:14px; margin-bottom:12px; box-shadow:0 2px 8px rgba(15,118,110,.06); }
.row { display:flex; align-items:center; }
.panel-title { font-size:15px; font-weight:600; color:#134e4a; margin-bottom:10px; }

.field { margin-bottom:10px; }
.lbl { display:block; font-size:13px; color:#5a6478; margin-bottom:4px; }
.inp { width:100%; height:44px; border:1px solid #d8dce6; border-radius:10px; padding:0 12px; font-size:16px; box-sizing:border-box; background:#fff; color:#134e4a; }
.inp:focus { outline:none; border-color:#0f766e; }
.area { height:auto; min-height:72px; padding:10px 12px; resize:vertical; }
select.inp { -webkit-appearance:none; appearance:none; }

.btn { height:40px; padding:0 14px; border-radius:10px; font-size:14px; border:1px solid transparent; }
.btn-primary { background:#0f766e; color:#fff; }
.btn-primary:disabled { opacity:.6; }
.btn-outline { background:#fff; color:#0f766e; border-color:#0f766e; }
.btn-danger { background:#e64340; color:#fff; }

.item-head { display:flex; align-items:center; justify-content:space-between; margin-bottom:8px; }
.item-title { font-size:15px; font-weight:600; color:#134e4a; }
.kv { display:flex; justify-content:space-between; font-size:13px; padding:3px 0; gap:12px; }
.kv .k { color:#8a93a6; flex:0 0 auto; }
.kv .v { color:#134e4a; text-align:right; word-break:break-all; }
.muted { color:#8a93a6; }

.chip { display:inline-block; border-radius:999px; background:#e6f3f1; color:#0f766e; font-size:12px; padding:2px 8px; }
.chip-ok { background:#e6f7f0; color:#0e8a63; }
.chip-danger { background:#fdeaea; color:#e64340; }

.hint { text-align:center; color:#8a93a6; font-size:14px; padding:18px 0; }
.err { color:#e64340; font-size:13px; margin-top:8px; }
.json { background:#0d1f1d; color:#c8f3ea; font-size:12px; border-radius:10px; padding:12px; margin-top:10px; overflow-x:auto; white-space:pre-wrap; word-break:break-all; }
</style>
