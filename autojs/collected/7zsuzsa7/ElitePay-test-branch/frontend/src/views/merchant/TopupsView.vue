<template>
    <div class="toolbar">
      <select v-model="filters.status" @change="load">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option v-for="s in STATUSES" :key="s.value" :value="s.value">{{ s.label }}</option>
      </select>
      <button class="primary" @click="openCreate">{{ $t('topups.requestTopup') }}</button>
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>{{ $t('topups.topupNo') }}</th>
          <th>{{ $t('common.amount') }}</th>
          <th>{{ $t('common.status') }}</th>
          <th>{{ $t('common.createdAt') }}</th>
          <th></th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="t in list" :key="t.id">
          <td>{{ t.topup_no }}</td>
          <td>{{ Number(t.amount).toFixed(2) }} {{ t.currency }}</td>
          <td><StatusBadge :status="normalizeStatus(t.status)" /></td>
          <td>{{ fmtDate(t.created_at) }}</td>
          <td>
            <button @click="openDetail(t.id)">{{ $t('common.actions') }}</button>
          </td>
        </tr>
      </tbody>
    </table>
    <div class="pagination">{{ $t('common.total') }}: {{ total }} &nbsp;
      <button :disabled="page<=1" @click="page--;load()">‹</button>
      {{ $t('common.page') }} {{ page }}
      <button :disabled="page*pageSize>=total" @click="page++;load()">›</button>
    </div>

    <!-- Create -->
    <div v-if="showCreate" class="modal-backdrop" @click.self="closeCreate">
      <div class="modal create-topup-modal">
        <h3>{{ $t('topups.requestTitle') }}</h3>

        <!-- Payment method tabs -->
        <div class="pm-tabs">
          <button :class="['pm-tab', newT.payment_method==='PHP' && 'active']" @click="newT.payment_method='PHP'">
            {{ $t('topups.currencyPHP') }}
          </button>
          <button :class="['pm-tab', newT.payment_method==='USDT' && 'active']" @click="newT.payment_method='USDT'">
            {{ $t('topups.currencyUSDT') }}
          </button>
          <button :class="['pm-tab', newT.payment_method==='COINS' && 'active']" @click="newT.payment_method='COINS'">
            Coins
          </button>
          <button :class="['pm-tab', newT.payment_method==='PAYMONGO' && 'active']" @click="newT.payment_method='PAYMONGO'">
            PayMongo
          </button>
        </div>

        <!-- PHP flow -->
        <template v-if="newT.payment_method==='PHP'">
          <label>{{ $t('topups.amountLabel') }}</label>
          <input v-model="newT.amount" type="number" step="0.01" min="0" />

          <label>{{ $t('topups.selectBanks') }}
            <span class="field-hint">{{ $t('topups.selectBanksHint') }}</span>
          </label>
          <div v-if="metaLoading" class="hint-text">{{ $t('common.loading') }}</div>
          <div v-else-if="availableBanks.length" class="bank-chips">
            <button
              v-for="bank in availableBanks" :key="bank"
              :class="['chip', newT.preferred_banks.includes(bank) && 'selected']"
              type="button"
              @click="toggleBank(bank)"
            >{{ bank }}</button>
          </div>

          <label>{{ $t('topups.remarkLabel') }}</label>
          <input v-model="newT.remark" />
        </template>

        <!-- Coins flow -->
        <template v-else-if="newT.payment_method==='COINS'">
          <label>{{ $t('topups.amountLabel') }}</label>
          <input v-model="newT.amount" type="number" step="0.01" min="0" />
          <div class="usdt-notice"><div>{{ $t('topups.coinsHint') }}</div></div>
          <label>{{ $t('topups.remarkLabel') }}</label>
          <input v-model="newT.remark" />
        </template>

        <!-- PayMongo flow: InstaPay/PESONet 转到我们的 PayMongo 钱包,入账自动上分 -->
        <template v-else-if="newT.payment_method==='PAYMONGO'">
          <label>{{ $t('topups.amountLabel') }}</label>
          <input v-model="newT.amount" type="number" step="0.01" min="0" />
          <div class="usdt-notice"><div>{{ $t('topups.paymongoHint') }}</div></div>
          <label>{{ $t('topups.remarkLabel') }}</label>
          <input v-model="newT.remark" />
        </template>

        <!-- USDT flow -->
        <template v-else-if="newT.payment_method==='USDT'">
          <div v-if="metaLoading" class="hint-text">{{ $t('common.loading') }}</div>
          <template v-else-if="usdtAddress">
            <div class="usdt-rate-row">
              <span class="usdt-rate-label">{{ $t('topups.usdtRate') }}</span>
              <span class="usdt-rate-value">
                {{ usdtRate ? `1 USDT = ${usdtRate} PHP` : $t('topups.usdtRateUnavailable') }}
              </span>
            </div>

            <label>{{ $t('topups.usdtAmountLabel') }}</label>
            <input v-model="newT.amount" type="number" step="0.000001" min="0" @input="calcPhp" />
            <div v-if="phpEquiv" class="usdt-equiv">{{ $t('topups.usdtEquiv', { php: phpEquiv }) }}</div>

            <label>{{ $t('topups.usdtAddress') }}</label>
            <div class="usdt-addr-row">
              <span class="usdt-addr-text mono">{{ usdtAddress }}</span>
              <button class="copy-btn" type="button" @click="copyAddr">{{ usdtAddrCopied ? '✓' : $t('common.copy') }}</button>
            </div>

            <div class="usdt-notice">
              <div v-if="newT.amount > 0">{{ $t('topups.usdtInstruction', { amount: newT.amount }) }}</div>
              <div>{{ $t('topups.usdtExpire') }}</div>
            </div>

            <label>{{ $t('topups.remarkLabel') }}</label>
            <input v-model="newT.remark" />
          </template>
          <div v-else class="login-error">{{ $t('topups.usdtAddressNotSet') }}</div>
        </template>

        <div v-if="createErr" class="login-error">{{ createErr }}</div>
        <div class="modal-actions">
          <button @click="closeCreate">{{ $t('common.cancel') }}</button>
          <button class="primary" :disabled="creating" @click="doCreate">{{ $t('common.submit') }}</button>
        </div>
      </div>
    </div>

    <!-- Detail -->
    <div v-if="detail" class="modal-backdrop" @click.self="detail=null">
      <div class="modal topup-detail-modal">
        <!-- Slim header -->
        <div class="topup-detail-header">
          <span class="topup-detail-no">{{ detail.topup_no }}</span>
          <span class="topup-detail-amount">₱{{ Number(detail.amount).toFixed(2) }}</span>
          <StatusBadge :status="normalizeStatus(detail.status)" />
          <span class="topup-detail-expire">{{ $t('topups.expireLabel') }}: {{ fmtDate(detail.expire_at) }}</span>
          <span v-if="detail.remark" class="topup-detail-remark">{{ detail.remark }}</span>
        </div>

        <!-- USDT topup detail -->
        <template v-if="detail.payment_method==='USDT'">
          <div class="detail-grid">
            <span>{{ $t('topups.paymentMethod') }}:</span><span>USDT (TRC20)</span>
            <span>{{ $t('topups.usdtAmountLabel') }}:</span><span class="mono">{{ Number(detail.usdt_amount).toFixed(6) }} USDT</span>
            <span>{{ $t('topups.usdtRate') }}:</span><span>1 USDT = {{ detail.usdt_rate }} PHP</span>
            <span>{{ $t('topups.usdtAddress') }}:</span><span class="mono" style="word-break:break-all">{{ detail.usdt_address || '—' }}</span>
            <template v-if="detail.usdt_tx_hash">
              <span>{{ $t('topups.usdtTxHash') }}:</span><span class="mono" style="word-break:break-all;font-size:11px">{{ detail.usdt_tx_hash }}</span>
            </template>
          </div>
          <div v-if="detail.status==='pending'" class="usdt-notice" style="margin-top:12px">
            {{ $t('topups.usdtInstruction', { amount: Number(detail.usdt_amount).toFixed(6) }) }}
          </div>
        </template>

        <!-- Coins topup detail -->
        <template v-else-if="detail.payment_method==='COINS'">
          <div class="detail-grid">
            <span>{{ $t('topups.paymentMethod') }}:</span><span>Coins</span>
            <span>{{ $t('topups.coinsReceiver') }}:</span><span class="mono">{{ detail.assigned_account_no || detail.assigned_receiver_phone || '—' }}</span>
            <span v-if="detail.assigned_account_name">{{ $t('topups.accountNameLabel') }}:</span><span v-if="detail.assigned_account_name">{{ detail.assigned_account_name }}</span>
            <span>{{ $t('common.amount') }}:</span><span class="mono">₱{{ Number(detail.amount||0).toFixed(2) }}</span>
          </div>
          <div v-if="detail.status==='waiting_payment' || detail.status==='pending'" class="usdt-notice" style="margin-top:12px">
            {{ $t('topups.coinsPayHint') }}
          </div>
        </template>

        <!-- PayMongo topup detail -->
        <template v-else-if="detail.payment_method==='PAYMONGO'">
          <div class="detail-grid">
            <span>{{ $t('topups.paymentMethod') }}:</span><span>PayMongo</span>
            <span>{{ $t('topups.bank') }}:</span><span>{{ detail.assigned_bank_name || 'PayMongo' }}</span>
            <span>{{ $t('topups.accountNoLabel2') }}:</span><span class="mono">{{ detail.assigned_account_no || '—' }}</span>
            <span>{{ $t('topups.accountNameLabel') }}:</span><span>{{ detail.assigned_account_name || '—' }}</span>
            <span>{{ $t('common.amount') }}:</span><span class="mono">₱{{ Number(detail.amount||0).toFixed(2) }}</span>
          </div>
          <div v-if="detail.status==='waiting_payment' || detail.status==='pending'" class="usdt-notice" style="margin-top:12px">
            {{ $t('topups.paymongoPayHint') }}<br /><span style="opacity:.8">{{ $t('topups.paymongoNameNote') }}</span>
          </div>
        </template>

        <!-- Multi-card bank items (GPO flow) -->
        <template v-else-if="Array.isArray(detail.bank_items) && detail.bank_items.length">
          <table class="data-table bank-items-table">
            <thead>
              <tr>
                <th>#</th>
                <th>{{ $t('topups.bank') }}</th>
                <th>{{ $t('topups.accountNameLabel') }}</th>
                <th>{{ $t('topups.accountNoLabel2') }}</th>
                <th>{{ $t('common.amount') }}</th>
                <th>{{ $t('common.status') }}</th>
                <th>{{ $t('common.actions') }}</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, idx) in detail.bank_items" :key="item.id || idx">
                <td>{{ idx + 1 }}</td>
                <td>{{ item.bank_name }}</td>
                <td>{{ item.account_name || '—' }}</td>
                <td class="mono">{{ item.account_no }}</td>
                <td>₱{{ Number(item.allocated_amount || 0).toFixed(2) }}</td>
                <td><StatusBadge :status="normalizeStatus(item.status)" /></td>
                <td>
                  <div class="item-action-row">
                    <label v-if="item.status !== 'confirmed' && item.status !== 'cancelled'" class="receipt-upload-btn">
                      <input type="file" accept="image/*,application/pdf" @change="uploadItemReceipt(item, $event)" />
                      <span>{{ item.payment_proof_url ? $t('topups.updateReceipt') : $t('topups.uploadReceipt') }}</span>
                    </label>
                    <button
                      v-if="item.payment_proof_url"
                      class="receipt-link-btn"
                      @click="openReceiptPreview(item.payment_proof_url)"
                    >
                      {{ $t('topups.viewReceipt') }}
                    </button>
                    <button
                      v-if="item.status !== 'confirmed' && item.status !== 'cancelled'"
                      class="primary"
                      @click="markItemPaid(item)"
                    >
                      {{ item.status === 'paid_submitted' ? $t('topups.reMarkPaid') : $t('topups.markPaid') }}
                    </button>
                  </div>
                </td>
              </tr>
            </tbody>
          </table>
        </template>

        <!-- Legacy single-card flow (no bank_items from GPO) -->
        <template v-else-if="detail.payment_method !== 'USDT'">
          <div v-if="detail.assigned_bank_name" class="detail-grid">
            <span>{{ $t('topups.bank') }}:</span><span>{{ detail.assigned_bank_name }}</span>
            <span>{{ $t('topups.accountNameLabel') }}:</span><span>{{ detail.assigned_account_name || '—' }}</span>
            <span>{{ $t('topups.accountNoLabel2') }}:</span><span>{{ detail.assigned_account_no || '—' }}</span>
          </div>
          <div v-if="detail.status === 'waiting_payment'" class="modal-actions">
            <input v-model="proofUrl" :placeholder="$t('topups.paymentProofUrl')" />
            <button class="primary" @click="doMarkPaid(detail.id)">{{ $t('topups.markAsPaid') }}</button>
          </div>
        </template>
      </div>
    </div>

    <div v-if="receiptPreview.open" class="modal-backdrop" @click.self="closeReceiptPreview">
      <div class="modal receipt-preview-modal">
        <div class="receipt-preview-header">
          <h3>{{ $t('topups.viewReceipt') }}</h3>
          <button @click="closeReceiptPreview">{{ $t('common.close') }}</button>
        </div>
        <div class="receipt-preview-frame">
          <img
            v-if="receiptPreview.type === 'image'"
            :src="receiptPreview.url"
            :alt="$t('topups.viewReceipt')"
          />
          <iframe
            v-else-if="receiptPreview.type === 'pdf'"
            :src="receiptPreview.url"
            title="receipt-preview"
          />
          <div v-else class="receipt-preview-unsupported">
            <p>{{ $t('topups.viewReceipt') }}</p>
            <a :href="receiptPreview.url" target="_blank" rel="noreferrer">{{ $t('common.open') }}</a>
          </div>
        </div>
        <div class="modal-actions">
          <a :href="receiptPreview.url" target="_blank" rel="noreferrer">{{ $t('common.open') }}</a>
          <button @click="closeReceiptPreview">{{ $t('common.close') }}</button>
        </div>
      </div>
    </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import StatusBadge from '../../components/StatusBadge.vue';
import { merchantApi, resolveFileUrl } from '../../api/merchant.js';
import { copyText as copyToClipboard } from '../../utils/clipboard.js';

const { t } = useI18n();
const STATUS_KEYS = ['pending', 'waiting_payment', 'paid_submitted', 'partial', 'confirmed', 'cancelled', 'expired'];
const STATUSES = computed(() => STATUS_KEYS.map(v => ({ value: v, label: t(`status.${v}`) })));
const list = ref([]); const total = ref(0); const page = ref(1); const pageSize = 20;
const filters = ref({ status: '' });

const showCreate = ref(false);
const createErr = ref('');
const creating = ref(false);
const metaLoading = ref(false);
const availableBanks = ref([]);
const usdtRate = ref(null);
const usdtAddress = ref(null);
const usdtAddrCopied = ref(false);
const phpEquiv = ref('');

const newTDefault = () => ({ amount: '', remark: '', payment_method: 'PHP', preferred_banks: [] });
const newT = ref(newTDefault());

const detail = ref(null); const proofUrl = ref('');
const receiptPreview = ref({ open: false, url: '', type: 'unknown' });

async function load() {
  const data = await merchantApi.topups({ status: filters.value.status, page: page.value, page_size: pageSize });
  list.value = data.list; total.value = data.total;
}

async function openCreate() {
  newT.value = newTDefault();
  createErr.value = '';
  phpEquiv.value = '';
  showCreate.value = true;
  metaLoading.value = true;
  try {
    const meta = await merchantApi.getTopupMeta();
    availableBanks.value = meta.banks || [];
    usdtRate.value = meta.usdt_rate || null;
    usdtAddress.value = meta.usdt_address || null;
  } catch (e) {
    availableBanks.value = [];
  } finally {
    metaLoading.value = false;
  }
}

function closeCreate() {
  showCreate.value = false;
  newT.value = newTDefault();
  createErr.value = '';
  usdtAddrCopied.value = false;
}

function toggleBank(bank) {
  const idx = newT.value.preferred_banks.indexOf(bank);
  if (idx === -1) newT.value.preferred_banks.push(bank);
  else newT.value.preferred_banks.splice(idx, 1);
}

function calcPhp() {
  const amt = Number(newT.value.amount);
  const rate = usdtRate.value;
  if (amt > 0 && rate) phpEquiv.value = (amt * rate).toFixed(2);
  else phpEquiv.value = '';
}

async function copyAddr() {
  if (await copyToClipboard(usdtAddress.value)) {
    usdtAddrCopied.value = true;
    setTimeout(() => { usdtAddrCopied.value = false; }, 2000);
  }
}

async function doCreate() {
  createErr.value = '';
  creating.value = true;
  try {
    const payload = {
      amount: newT.value.amount,
      remark: newT.value.remark || undefined,
      payment_method: newT.value.payment_method,
    };
    if (newT.value.payment_method === 'PHP' && newT.value.preferred_banks.length) {
      payload.preferred_banks = newT.value.preferred_banks;
    }
    await merchantApi.createTopup(payload);
    closeCreate();
    load();
  } catch (e) {
    createErr.value = e.message;
  } finally {
    creating.value = false;
  }
}

async function openDetail(id) { detail.value = await merchantApi.getTopup(id); proofUrl.value = ''; }

async function doMarkPaid(id) {
  try { await merchantApi.submitPaid(id, { payment_proof_url: proofUrl.value || undefined }); detail.value = null; load(); }
  catch (e) { alert(e.message); }
}

async function uploadItemReceipt(item, event) {
  const file = event?.target?.files?.[0];
  event.target.value = '';
  if (!file) return;
  try {
    const formData = new FormData();
    formData.append('file', file);
    const res = await merchantApi.uploadTopupItemReceipt(item.id, formData);
    item.payment_proof_url = res.file_url;
    item.paid_submitted_at = item.paid_submitted_at || new Date().toISOString();
  } catch (e) {
    alert(e.message);
  }
}

async function markItemPaid(item) {
  try {
    await merchantApi.markTopupItemPaid(item.id, { payment_proof_url: item.payment_proof_url || undefined });
    detail.value = await merchantApi.getTopup(detail.value.id);
    await load();
  } catch (e) {
    alert(e.message);
  }
}

function guessReceiptType(url) {
  const lower = String(url || '').toLowerCase();
  if (lower.match(/\.(png|jpe?g|gif|webp|bmp|svg)(\?|#|$)/)) return 'image';
  if (lower.match(/\.pdf(\?|#|$)/)) return 'pdf';
  return 'unknown';
}

function openReceiptPreview(path) {
  const url = resolveFileUrl(path);
  receiptPreview.value = {
    open: true,
    url,
    type: guessReceiptType(url),
  };
}

function closeReceiptPreview() {
  receiptPreview.value = { open: false, url: '', type: 'unknown' };
}

function fmtDate(d) { return d ? new Date(d).toLocaleString() : '—'; }
function normalizeStatus(status) {
  if (status === 'success') return 'confirmed';
  if (status === 'failed') return 'cancelled';
  if (status === 'paid_submitted') return 'partial';
  return status;
}
onMounted(load);
</script>

<style scoped>
.topup-detail-modal {
  max-width: 820px;
  width: 90vw;
}

.topup-detail-header {
  display: flex;
  align-items: center;
  gap: 12px;
  padding-bottom: 12px;
  border-bottom: 1px solid #e2e8f0;
  margin-bottom: 14px;
  flex-wrap: wrap;
}

.topup-detail-no {
  font-weight: 600;
  font-size: 14px;
  letter-spacing: 0.3px;
}

.topup-detail-amount {
  font-size: 15px;
  font-weight: 700;
  color: #0f766e;
}

.topup-detail-expire {
  margin-left: auto;
  font-size: 12px;
  color: #64748b;
}

.topup-detail-remark {
  font-size: 12px;
  color: #94a3b8;
}

.bank-items-table {
  width: 100%;
  font-size: 13px;
}

.bank-items-table td {
  vertical-align: middle;
  padding: 8px 10px;
}

.mono {
  font-family: monospace;
  font-size: 13px;
  letter-spacing: 0.3px;
}

.item-action-row {
  display: flex;
  align-items: center;
  gap: 6px;
  flex-wrap: wrap;
}

.receipt-link {
  font-size: 12px;
  color: #3b82f6;
  text-decoration: underline;
}

.receipt-link-btn {
  border: 0;
  background: transparent;
  color: #3b82f6;
  text-decoration: underline;
  padding: 0;
  font-size: 12px;
}

.receipt-preview-modal {
  width: min(920px, 96vw);
  max-width: 920px;
}

.receipt-preview-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  margin-bottom: 12px;
}

.receipt-preview-header h3 {
  margin: 0;
}

.receipt-preview-frame {
  width: 100%;
  min-height: 60vh;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  overflow: hidden;
  background: #0f172a;
}

.receipt-preview-frame img,
.receipt-preview-frame iframe {
  display: block;
  width: 100%;
  height: 60vh;
  border: 0;
  background: #fff;
  object-fit: contain;
}

.receipt-preview-unsupported {
  min-height: 60vh;
  display: grid;
  place-items: center;
  gap: 10px;
  color: #e2e8f0;
}

.receipt-preview-unsupported a {
  color: #93c5fd;
}

/* Create topup modal */
.create-topup-modal {
  width: min(480px, 94vw);
}

.pm-tabs {
  display: flex;
  gap: 6px;
  margin-bottom: 16px;
}

.pm-tab {
  flex: 1;
  padding: 8px 0;
  border: 1px solid #cbd5e1;
  border-radius: 6px;
  background: #f8fafc;
  color: #64748b;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.15s;
}

.pm-tab.active {
  background: #1d4ed8;
  color: #fff;
  border-color: #1d4ed8;
}

.field-hint {
  font-size: 11px;
  font-weight: 400;
  color: #94a3b8;
  margin-left: 6px;
}

.bank-chips {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  margin-bottom: 12px;
}

.chip {
  padding: 4px 12px;
  border: 1px solid #cbd5e1;
  border-radius: 999px;
  background: #f8fafc;
  font-size: 12px;
  color: #475569;
  cursor: pointer;
  transition: all 0.15s;
}

.chip.selected {
  background: #dbeafe;
  border-color: #93c5fd;
  color: #1d4ed8;
}

.usdt-rate-row {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 12px;
  background: #f0fdf4;
  border: 1px solid #bbf7d0;
  border-radius: 6px;
  margin-bottom: 12px;
}

.usdt-rate-label { font-size: 12px; color: #64748b; }
.usdt-rate-value { font-size: 13px; font-weight: 600; color: #166534; }

.usdt-equiv {
  font-size: 12px;
  color: #0f766e;
  margin-top: -8px;
  margin-bottom: 10px;
}

.usdt-addr-row {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
  background: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  padding: 8px 10px;
}

.usdt-addr-text {
  flex: 1;
  font-size: 12px;
  word-break: break-all;
  color: #1e293b;
}

.copy-btn {
  flex-shrink: 0;
  font-size: 12px;
  padding: 3px 10px;
  border: 1px solid #cbd5e1;
  border-radius: 5px;
  background: #fff;
  cursor: pointer;
}

.usdt-notice {
  font-size: 12px;
  color: #64748b;
  background: #fefce8;
  border: 1px solid #fde68a;
  border-radius: 6px;
  padding: 8px 12px;
  margin-bottom: 12px;
  line-height: 1.6;
}

.hint-text {
  font-size: 13px;
  color: #94a3b8;
  margin-bottom: 12px;
}
</style>
