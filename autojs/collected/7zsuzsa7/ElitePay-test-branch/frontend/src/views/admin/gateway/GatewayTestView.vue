<template>
  <div class="test-page">

    <!-- ══ 路由仿真 ══ -->
    <div class="tool-card">
      <div class="tool-left">
        <div class="tool-header">
          <span class="tool-title">{{ $t('gateway.test.routeTitle') }}</span>
          <span class="tool-desc">{{ $t('gateway.test.routeDesc') }}</span>
        </div>
        <label class="field">{{ $t('gateway.test.fieldMerchantOptional') }}
          <select v-model="route.merchant_id">
            <option value="">{{ $t('gateway.test.optGlobal') }}</option>
            <option v-for="m in merchantList" :key="m.id" :value="m.id">{{ m.merchant_name }}（{{ m.merchant_code }}）</option>
          </select>
        </label>
        <div class="row-2">
          <label class="field">{{ $t('gateway.test.fieldChannelType') }}
            <select v-model="route.channel_type">
              <option value="deposit">{{ $t('gateway.test.optDeposit') }}</option>
              <option value="payout">{{ $t('gateway.test.optPayout') }}</option>
            </select>
          </label>
          <label class="field">{{ $t('gateway.test.fieldPaymentMethod') }}
            <select v-model="route.payment_method">
              <option value="">{{ $t('gateway.test.optAny') }}</option>
              <option value="GCASH">GCASH</option>
              <option value="MAYA">MAYA</option>
              <option value="QRPH">QRPH</option>
            </select>
          </label>
        </div>
        <div class="row-2">
          <label class="field"><span class="req-label">{{ $t('gateway.test.fieldAmount') }} <span class="req">*</span></span>
            <input v-model="route.amount" type="number" min="0" :placeholder="$t('gateway.test.phAmount500')" />
          </label>
          <label class="field">{{ $t('gateway.test.fieldCurrency') }}
            <select v-model="route.currency">
              <option value="PHP">PHP</option><option value="USD">USD</option>
            </select>
          </label>
        </div>
        <button class="primary" :disabled="route.loading || !route.amount" @click="runRoute">
          {{ route.loading ? $t('gateway.test.btnQuerying') : $t('gateway.test.btnSimulateRoute') }}
        </button>
      </div>
      <div class="tool-right" v-if="route.error || route.result">
        <div v-if="route.error" class="alert alert-error">{{ route.error }}</div>
        <template v-else-if="route.result">
          <div v-if="route.result.matched_rules?.length">
            <div class="result-head">
              <span class="badge badge-ok">{{ $t('gateway.test.resMatchedN', { n: route.result.matched_rules.length }) }}</span>
              <span class="result-note">{{ $t('gateway.test.resPreferred') }}<b>{{ route.result.would_select?.provider_code }}</b></span>
            </div>
            <table class="mini-table">
              <thead><tr><th>{{ $t('gateway.test.colRule') }}</th><th>{{ $t('gateway.test.colChannel') }}</th><th>{{ $t('gateway.test.colPriority') }}</th><th>{{ $t('gateway.test.colAmountRange') }}</th></tr></thead>
              <tbody>
                <tr v-for="(r,i) in route.result.matched_rules" :key="r.id" :class="{top:i===0}">
                  <td>{{ r.rule_name }}</td>
                  <td><span class="prov">{{ r.provider_code }}</span></td>
                  <td>{{ r.priority }}</td>
                  <td class="mono">{{ r.min_amount??'—' }}~{{ r.max_amount??'∞' }}</td>
                </tr>
              </tbody>
            </table>
          </div>
          <div v-else class="alert alert-warn">{{ $t('gateway.test.noMatchRoute') }}</div>
        </template>
      </div>
    </div>

    <!-- ══ 手续费计算 ══ -->
    <div class="tool-card">
      <div class="tool-left">
        <div class="tool-header">
          <span class="tool-title">{{ $t('gateway.test.feeTitle') }}</span>
          <span class="tool-desc">{{ $t('gateway.test.feeDesc') }}</span>
        </div>
        <label class="field"><span class="req-label">{{ $t('gateway.test.fieldMerchant') }} <span class="req">*</span></span>
          <select v-model="fee.merchant_id">
            <option value="">{{ $t('gateway.test.selectMerchant') }}</option>
            <option v-for="m in merchantList" :key="m.id" :value="m.id">{{ m.merchant_name }}（{{ m.merchant_code }}）</option>
          </select>
        </label>
        <div class="row-2">
          <label class="field">{{ $t('gateway.test.fieldChannelType') }}
            <select v-model="fee.channel_type">
              <option value="deposit">{{ $t('gateway.test.optDeposit') }}</option>
              <option value="payout">{{ $t('gateway.test.optPayout') }}</option>
            </select>
          </label>
          <label class="field">{{ $t('gateway.test.fieldPaymentMethod') }}
            <select v-model="fee.payment_method">
              <option value="">{{ $t('gateway.test.optAny') }}</option>
              <option value="GCASH">GCASH</option>
              <option value="MAYA">MAYA</option>
              <option value="QRPH">QRPH</option>
            </select>
          </label>
        </div>
        <label class="field"><span class="req-label">{{ $t('gateway.test.fieldAmount') }} <span class="req">*</span></span>
          <input v-model="fee.amount" type="number" min="0" :placeholder="$t('gateway.test.phAmount1000')" />
        </label>
        <button class="primary" :disabled="fee.loading||!fee.merchant_id||!fee.amount" @click="runFee">
          {{ fee.loading ? $t('gateway.test.btnCalculating') : $t('gateway.test.btnCalcFee') }}
        </button>
      </div>
      <div class="tool-right" v-if="fee.error || fee.result">
        <div v-if="fee.error" class="alert alert-error">{{ fee.error }}</div>
        <template v-else-if="fee.result">
          <div class="result-head">
            <span class="badge" :class="fee.result.rule ? 'badge-ok' : 'badge-warn'">
              {{ fee.result.rule ? $t('gateway.test.feeHitRule', { id: fee.result.rule.id }) : $t('gateway.test.feeNoRule') }}
            </span>
          </div>
          <div class="kv-list">
            <div class="kv-row"><span>{{ $t('gateway.test.feeOrderAmount') }}</span><b class="amount">{{ fee.result.amount }} {{ fee.result.currency }}</b></div>
            <div class="kv-row"><span>{{ $t('gateway.test.feeFee') }}</span><b class="amount" style="color:#dc2626">{{ fee.result.fee }}</b></div>
            <div class="kv-row"><span>{{ $t('gateway.test.feeNet') }}</span><b class="amount">{{ fee.result.net }}</b></div>
          </div>
          <div v-if="fee.result.note" class="alert alert-info" style="margin-top:8px">{{ fee.result.note }}</div>
        </template>
      </div>
    </div>

    <!-- ══ 代收测试 ══ -->
    <div class="tool-card">
      <div class="tool-left">
        <div class="tool-header">
          <span class="tool-title">{{ $t('gateway.test.depositTitle') }}</span>
          <span class="tool-desc">{{ $t('gateway.test.depositDesc') }}</span>
        </div>
        <label class="field"><span class="req-label">{{ $t('gateway.test.fieldMerchant') }} <span class="req">*</span></span>
          <select v-model="deposit.merchant_id">
            <option value="">{{ $t('gateway.test.selectMerchant') }}</option>
            <option v-for="m in merchantList" :key="m.id" :value="m.id">{{ m.merchant_name }}（{{ m.merchant_code }}）</option>
          </select>
        </label>
        <div class="row-2">
          <label class="field"><span class="req-label">{{ $t('gateway.test.fieldAmount') }} <span class="req">*</span></span>
            <input v-model="deposit.amount" type="number" min="0" :placeholder="$t('gateway.test.phAmount100')" />
          </label>
          <label class="field">{{ $t('gateway.test.fieldPaymentMethod') }}
            <select v-model="deposit.payment_method">
              <option value="GCASH">GCASH</option>
              <option value="MAYA">MAYA</option>
              <option value="QRPH">QRPH</option>
              <option value="OTC">OTC</option>
            </select>
          </label>
        </div>
        <label class="field">{{ $t('gateway.test.fieldProviderOptional') }}
          <select v-model="deposit.provider_code">
            <option value="">{{ $t('gateway.test.autoRoute') }}</option>
            <option v-for="pv in payProviderList" :key="pv.code" :value="pv.code">{{ pv.name }}（{{ pv.code }}）</option>
          </select>
        </label>
        <label class="field">{{ $t('gateway.test.fieldMerchantOrderOptional') }}
          <input v-model="deposit.merchant_order_no" :placeholder="$t('gateway.test.depositOrderPh')" />
        </label>
        <button class="primary" :disabled="deposit.loading||!deposit.merchant_id||!deposit.amount" @click="runDeposit">
          {{ deposit.loading ? $t('gateway.test.btnCreating') : $t('gateway.test.btnStartDeposit') }}
        </button>
      </div>
      <div class="tool-right" v-if="deposit.error || deposit.result">
        <div v-if="deposit.error" class="alert alert-error">{{ deposit.error }}</div>
        <template v-else-if="deposit.result">
          <div class="result-head">
            <span class="badge badge-ok">{{ $t('gateway.test.resCreated') }}</span>
            <span class="result-note">{{ (deposit.result.provider || '').toUpperCase() }} · {{ deposit.result.payment_method }}</span>
          </div>
          <div class="kv-list">
            <div class="kv-row"><span>{{ $t('gateway.test.colMerchantOrderNo') }}</span><b class="mono">{{ deposit.result.merchant_order_no }}</b></div>
            <div class="kv-row"><span>{{ $t('gateway.test.colProviderOrderNo') }}</span><b class="mono">{{ deposit.result.provider_order_id||'—' }}</b></div>
            <div class="kv-row"><span>{{ $t('gateway.test.fieldAmount') }}</span><b class="amount">{{ deposit.result.amount }}</b></div>
            <div class="kv-row" v-if="deposit.result.pay_url">
              <span>{{ $t('gateway.test.colPayUrl') }}</span>
              <a :href="deposit.result.pay_url" target="_blank" class="link">{{ deposit.result.pay_url }}</a>
            </div>
            <div class="kv-row" v-else><span>{{ $t('gateway.test.colPayUrl') }}</span><b style="color:#dc2626">{{ $t('gateway.test.payUrlMissing') }}</b></div>
          </div>
          <details><summary class="expand-hint">{{ $t('gateway.test.rawResponse') }}</summary><pre class="json-pre">{{ JSON.stringify(deposit.result.raw_response,null,2) }}</pre></details>
        </template>
      </div>
    </div>

    <!-- ══ 代付测试 ══ -->
    <div class="tool-card">
      <div class="tool-left">
        <div class="tool-header">
          <span class="tool-title">{{ $t('gateway.test.payoutTitle') }}</span>
          <span class="tool-desc">{{ $t('gateway.test.payoutDesc') }}</span>
        </div>

        <div class="dry-switch" :class="{real:!payout.dry_run}">
          <label class="toggle-switch">
            <input type="checkbox" v-model="payout.dry_run" />
            <span class="toggle-slider"></span>
          </label>
          <div>
            <div style="font-size:13px;font-weight:600">{{ payout.dry_run ? $t('gateway.test.modeDry') : $t('gateway.test.modeReal') }}</div>
            <div style="font-size:11px;color:#64748b;margin-top:1px">{{ payout.dry_run ? $t('gateway.test.modeDryDesc') : $t('gateway.test.modeRealDesc') }}</div>
          </div>
        </div>

        <label class="field" style="margin-top:10px"><span class="req-label">{{ $t('gateway.test.fieldMerchant') }} <span class="req">*</span></span>
          <select v-model="payout.merchant_id">
            <option value="">{{ $t('gateway.test.selectMerchant') }}</option>
            <option v-for="m in merchantList" :key="m.id" :value="m.id">{{ m.merchant_name }}（{{ m.merchant_code }}）</option>
          </select>
        </label>
        <div class="row-2">
          <label class="field"><span class="req-label">{{ $t('gateway.test.fieldAmount') }} <span class="req">*</span></span>
            <input v-model="payout.amount" type="number" min="0" :placeholder="$t('gateway.test.phAmount500')" />
          </label>
          <label class="field">{{ $t('gateway.test.fieldPaymentMethod') }}
            <select v-model="payout.payment_method">
              <option value="GCASH">GCASH</option>
              <option value="MAYA">MAYA</option>
              <option value="BANK">BANK</option>
              <option value="INSTAPAY">INSTAPAY</option>
              <option value="PESONET">PESONET</option>
            </select>
          </label>
        </div>
        <label class="field">{{ $t('gateway.test.fieldProviderOptional') }}
          <select v-model="payout.provider_code">
            <option value="">{{ $t('gateway.test.autoRoute') }}</option>
            <option v-for="pv in payProviderList" :key="pv.code" :value="pv.code">{{ pv.name }}（{{ pv.code }}）</option>
          </select>
        </label>
        <template v-if="!payout.dry_run">
          <label class="field"><span class="req-label">{{ $t('gateway.test.fieldAccountNo') }} <span class="req">*</span></span>
            <input v-model="payout.account_no" :placeholder="$t('gateway.test.phAccountNo')" />
          </label>
          <div class="row-2">
            <label class="field">{{ $t('gateway.test.fieldAccountName') }}
              <input v-model="payout.account_name" :placeholder="$t('gateway.test.phOptional')" />
            </label>
            <label class="field">{{ $t('gateway.test.fieldRemark') }}
              <input v-model="payout.remark" :placeholder="$t('gateway.test.phOptional')" />
            </label>
          </div>
        </template>
        <button class="primary" style="margin-top:4px"
          :disabled="payout.loading||!payout.merchant_id||!payout.amount||(!payout.dry_run&&!payout.account_no)"
          @click="runPayout">
          {{ payout.loading ? $t('gateway.test.btnRunning') : (payout.dry_run ? $t('gateway.test.btnPreviewRoute') : $t('gateway.test.btnStartRealPayout')) }}
        </button>
      </div>
      <div class="tool-right" v-if="payout.error || payout.result">
        <div v-if="payout.error" class="alert alert-error">{{ payout.error }}</div>
        <template v-else-if="payout.result">
          <!-- Dry run -->
          <template v-if="payout.result.dry_run">
            <div class="result-head">
              <span class="badge" :class="payout.result.matched_rules?.length?'badge-ok':'badge-warn'">
                {{ payout.result.matched_rules?.length ? $t('gateway.test.resRouteMatch') : $t('gateway.test.resNoMatchRule') }}
              </span>
              <span class="result-note" v-if="payout.result.would_select">→ <b>{{ payout.result.would_select.provider_code }}</b></span>
            </div>
            <table v-if="payout.result.matched_rules?.length" class="mini-table">
              <thead><tr><th>{{ $t('gateway.test.colRule') }}</th><th>{{ $t('gateway.test.colChannel') }}</th><th>{{ $t('gateway.test.colPriority') }}</th><th>{{ $t('gateway.test.colAmountRange') }}</th></tr></thead>
              <tbody>
                <tr v-for="(r,i) in payout.result.matched_rules" :key="r.id" :class="{top:i===0}">
                  <td>{{ r.rule_name }}</td>
                  <td><span class="prov">{{ r.provider_code }}</span></td>
                  <td>{{ r.priority }}</td>
                  <td class="mono">{{ r.min_amount??'—' }}~{{ r.max_amount??'∞' }}</td>
                </tr>
              </tbody>
            </table>
            <div v-else class="alert alert-warn" style="margin-top:8px">{{ payout.result.note }}</div>
          </template>
          <!-- Real -->
          <template v-else>
            <div class="result-head">
              <span class="badge" :class="payout.result.final_status==='dispatched'?'badge-ok':'badge-warn'">
                {{ payout.result.final_status==='dispatched' ? $t('gateway.test.resDispatchOk') : '⚠ '+payout.result.final_status }}
              </span>
              <span class="result-note">{{ payout.result.dispatched_to || $t('gateway.test.notDispatched') }}</span>
            </div>
            <div class="kv-list">
              <div class="kv-row"><span>{{ $t('gateway.test.colTaskNo') }}</span><b class="mono">{{ payout.result.task_no }}</b></div>
              <div class="kv-row"><span>{{ $t('gateway.test.colDispatchedTo') }}</span><b>{{ payout.result.dispatched_to||'—' }}</b></div>
              <div class="kv-row"><span>{{ $t('gateway.test.colProviderOrderNo') }}</span><b class="mono">{{ payout.result.provider_order_id||'—' }}</b></div>
              <div class="kv-row"><span>{{ $t('gateway.test.colFinalStatus') }}</span><b>{{ payout.result.final_status }}</b></div>
            </div>
            <div class="alert alert-info" style="margin-top:8px">{{ $t('gateway.test.payoutTestHintPre') }}<b>TEST</b>{{ $t('gateway.test.payoutTestHintPost') }}</div>
          </template>
        </template>
      </div>
    </div>

    <!-- ══ GPO 代收测试（独立收银台，绕过四方路由）══ -->
    <div class="tool-card">
      <div class="tool-left">
        <div class="tool-header">
          <span class="tool-title">{{ $t('gateway.test.gpoDepositTitle') }}</span>
          <span class="tool-desc">{{ $t('gateway.test.gpoDepositDesc') }}</span>
        </div>
        <label class="field"><span class="req-label">{{ $t('gateway.test.fieldMerchant') }} <span class="req">*</span></span>
          <select v-model="gpoDeposit.merchant_id">
            <option value="">{{ $t('gateway.test.selectMerchant') }}</option>
            <option v-for="m in merchantList" :key="m.id" :value="m.id">{{ m.merchant_name }}（{{ m.merchant_code }}）</option>
          </select>
        </label>
        <label class="field"><span class="req-label">{{ $t('gateway.test.fieldAmount') }} <span class="req">*</span></span>
          <input v-model="gpoDeposit.amount" type="number" min="0" :placeholder="$t('gateway.test.phAmount100')" />
        </label>
        <label class="field">{{ $t('gateway.test.fieldMerchantOrderOptional') }}
          <input v-model="gpoDeposit.merchant_order_no" :placeholder="$t('gateway.test.depositOrderPh')" />
        </label>
        <button class="primary" :disabled="gpoDeposit.loading||!gpoDeposit.merchant_id||!gpoDeposit.amount" @click="runGpoDeposit">
          {{ gpoDeposit.loading ? $t('gateway.test.btnCreating') : $t('gateway.test.btnStartDeposit') }}
        </button>
      </div>
      <div class="tool-right" v-if="gpoDeposit.error || gpoDeposit.result">
        <div v-if="gpoDeposit.error" class="alert alert-error">{{ gpoDeposit.error }}</div>
        <template v-else-if="gpoDeposit.result">
          <div class="result-head"><span class="badge badge-ok">{{ $t('gateway.test.resCreated') }}</span></div>
          <div class="kv-list">
            <div class="kv-row"><span>{{ $t('gateway.test.colOrderNo') }}</span><b class="mono">{{ gpoDeposit.result.order_no }}</b></div>
            <div class="kv-row"><span>{{ $t('gateway.test.fieldAmount') }}</span><b class="amount">{{ gpoDeposit.result.amount }}</b></div>
            <div class="kv-row">
              <span>{{ $t('gateway.test.colCheckoutUrl') }}</span>
              <a :href="gpoDeposit.result.checkout_url" target="_blank" class="link">{{ gpoDeposit.result.checkout_url }}</a>
            </div>
          </div>
          <div class="alert alert-info" style="margin-top:8px">{{ $t('gateway.test.gpoDepositHint') }}</div>
        </template>
      </div>
    </div>

    <!-- ══ GPO 代付测试（协议账号直发 Pa Cash In）══ -->
    <div class="tool-card">
      <div class="tool-left">
        <div class="tool-header">
          <span class="tool-title">{{ $t('gateway.test.gpoPayoutTitle') }}</span>
          <span class="tool-desc">{{ $t('gateway.test.gpoPayoutDesc') }}</span>
        </div>
        <label class="field"><span class="req-label">{{ $t('gateway.test.gpoAccount') }} <span class="req">*</span></span>
          <select v-model="gpoPayout.account_id">
            <option value="">{{ $t('gateway.test.selectGpoAccount') }}</option>
            <option v-for="a in gpoAccountList" :key="a.id" :value="a.id">{{ a.mobile_no }}{{ a.gpo_code ? `（${a.gpo_code}）` : '' }}</option>
          </select>
        </label>
        <label class="field"><span class="req-label">{{ $t('gateway.test.gpoReceiverMobile') }} <span class="req">*</span></span>
          <input v-model.trim="gpoPayout.receiver_mobile" placeholder="09xxxxxxxxx" style="font-family:monospace" />
        </label>
        <label class="field"><span class="req-label">{{ $t('gateway.test.fieldAmount') }} <span class="req">*</span></span>
          <input v-model="gpoPayout.amount" type="number" min="0" :placeholder="$t('gateway.test.phAmount100')" />
        </label>
        <label class="field">{{ $t('gateway.test.gpoReceiverName') }}
          <input v-model.trim="gpoPayout.receiver_name" :placeholder="$t('gateway.test.gpoReceiverNamePh')" />
        </label>
        <button class="primary" :disabled="gpoPayout.loading||!gpoPayout.account_id||!gpoPayout.receiver_mobile||!gpoPayout.amount" @click="runGpoPayout">
          {{ gpoPayout.loading ? $t('gateway.test.btnCreating') : $t('gateway.test.gpoPayoutBtn') }}
        </button>
      </div>
      <div class="tool-right" v-if="gpoPayout.error || gpoPayout.result">
        <div v-if="gpoPayout.error" class="alert alert-error">{{ gpoPayout.error }}</div>
        <template v-else-if="gpoPayout.result">
          <div class="result-head">
            <span class="badge" :class="gpoPayout.result.pending ? 'badge-warn' : 'badge-ok'">
              {{ gpoPayout.result.pending ? $t('gateway.test.gpoPayoutPending') : $t('gateway.test.gpoPayoutOk') }}
            </span>
          </div>
          <div class="kv-list">
            <div class="kv-row"><span>{{ $t('gateway.test.gpoReceiverMobile') }}</span><b class="mono">{{ gpoPayout.result.receiver }}</b></div>
            <div class="kv-row"><span>{{ $t('gateway.test.fieldAmount') }}</span><b class="amount">{{ gpoPayout.result.amount }}</b></div>
            <div class="kv-row" v-if="gpoPayout.result.receiver_name"><span>{{ $t('gateway.test.gpoReceiverName') }}</span><b>{{ gpoPayout.result.receiver_name }}</b></div>
          </div>
          <details><summary class="expand-hint">{{ $t('gateway.test.rawResponse') }}</summary><pre class="json-pre">{{ JSON.stringify(gpoPayout.result,null,2) }}</pre></details>
        </template>
      </div>
    </div>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../../api/admin.js';

const { t } = useI18n();

const merchantList = ref([]);
const payProviderList = ref([]);

onMounted(async () => {
  const res = await adminApi.merchants({ page: 1, page_size: 200 }).catch(() => null);
  if (res) merchantList.value = res.list ?? [];
  // 可指定的支付渠道(排除内部 GPO 虚拟渠道)
  const provs = await adminApi.getGatewayProviders().catch(() => null);
  if (provs) payProviderList.value = (provs || []).filter(p => p.code !== 'gpo' && p.status === 'active');
  // GPO 代付测试用的协议账号列表
  const accs = await adminApi.getProtocolAccounts({ page_size: 200 }).catch(() => null);
  if (accs) gpoAccountList.value = accs.accounts ?? accs.list ?? [];
});

const gpoAccountList = ref([]);

// ── 路由仿真 ──────────────────────────────────────────────────────────────────
const route = ref({ merchant_id: '', amount: '', currency: 'PHP', channel_type: 'deposit', payment_method: 'GCASH', loading: false, result: null, error: '' });
async function runRoute() {
  route.value.loading = true; route.value.result = null; route.value.error = '';
  try {
    route.value.result = await adminApi.gatewayTestRoute({
      merchant_id: route.value.merchant_id || undefined,
      amount: route.value.amount,
      currency: route.value.currency || 'PHP',
      channel_type: route.value.channel_type,
      payment_method: route.value.payment_method || undefined,
    });
  } catch (e) { route.value.error = e?.message || t('gateway.test.reqFailed'); }
  finally { route.value.loading = false; }
}

// ── 手续费计算 ────────────────────────────────────────────────────────────────
const fee = ref({ merchant_id: '', channel_type: 'deposit', payment_method: '', amount: '', loading: false, result: null, error: '' });
async function runFee() {
  fee.value.loading = true; fee.value.result = null; fee.value.error = '';
  try {
    fee.value.result = await adminApi.calculateMerchantFee({
      merchant_id: Number(fee.value.merchant_id),
      channel_type: fee.value.channel_type,
      payment_method: fee.value.payment_method || null,
      amount: Number(fee.value.amount),
      currency: 'PHP',
    });
  } catch (e) { fee.value.error = e?.message || t('gateway.test.reqFailed'); }
  finally { fee.value.loading = false; }
}

// ── GPO 代收测试（独立收银台）────────────────────────────────────────────────
const gpoDeposit = ref({ merchant_id: '', amount: '', merchant_order_no: '', loading: false, result: null, error: '' });
async function runGpoDeposit() {
  gpoDeposit.value.loading = true; gpoDeposit.value.result = null; gpoDeposit.value.error = '';
  try {
    gpoDeposit.value.result = await adminApi.gatewayTestGpoDeposit({
      merchant_id: gpoDeposit.value.merchant_id,
      amount: gpoDeposit.value.amount,
      merchant_order_no: gpoDeposit.value.merchant_order_no || undefined,
    });
  } catch (e) { gpoDeposit.value.error = e?.message || t('gateway.test.reqFailed'); }
  finally { gpoDeposit.value.loading = false; }
}

// ── GPO 代付测试（协议账号直发 Pa Cash In，复用手动转账）──────────────────────
const gpoPayout = ref({ account_id: '', receiver_mobile: '', amount: '', receiver_name: '', loading: false, result: null, error: '' });
async function runGpoPayout() {
  gpoPayout.value.loading = true; gpoPayout.value.result = null; gpoPayout.value.error = '';
  try {
    const r = await adminApi.transferProtocolAccount(gpoPayout.value.account_id, {
      receiver_mobile: gpoPayout.value.receiver_mobile,
      amount: Number(gpoPayout.value.amount),
      receiver_name: gpoPayout.value.receiver_name || '',
    });
    gpoPayout.value.result = r.result ?? r;
  } catch (e) { gpoPayout.value.error = e?.message || t('gateway.test.reqFailed'); }
  finally { gpoPayout.value.loading = false; }
}

// ── 代收测试 ──────────────────────────────────────────────────────────────────
const deposit = ref({ merchant_id: '', amount: '', payment_method: 'GCASH', provider_code: '', merchant_order_no: '', loading: false, result: null, error: '' });
async function runDeposit() {
  deposit.value.loading = true; deposit.value.result = null; deposit.value.error = '';
  try { deposit.value.result = await adminApi.gatewayTestDeposit({ merchant_id: deposit.value.merchant_id, amount: deposit.value.amount, payment_method: deposit.value.payment_method, provider_code: deposit.value.provider_code||undefined, merchant_order_no: deposit.value.merchant_order_no||undefined }); }
  catch (e) { deposit.value.error = e?.message||t('gateway.test.reqFailed'); }
  finally { deposit.value.loading = false; }
}

// ── 代付测试 ──────────────────────────────────────────────────────────────────
const payout = ref({ merchant_id: '', amount: '', payment_method: 'GCASH', provider_code: '', account_no: '', account_name: '', remark: '', dry_run: true, loading: false, result: null, error: '' });
async function runPayout() {
  payout.value.loading = true; payout.value.result = null; payout.value.error = '';
  try { payout.value.result = await adminApi.gatewayTestPayout({ merchant_id: payout.value.merchant_id, amount: payout.value.amount, payment_method: payout.value.payment_method, provider_code: payout.value.provider_code||undefined, account_no: payout.value.account_no||undefined, account_name: payout.value.account_name||undefined, remark: payout.value.remark||undefined, dry_run: payout.value.dry_run }); }
  catch (e) { payout.value.error = e?.message||t('gateway.test.reqFailed'); }
  finally { payout.value.loading = false; }
}
</script>

<style scoped>
/* 2×2 grid of compact tool boxes; result shows below each box's form */
.test-page {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
  align-items: start;
}

.tool-card {
  display: flex;
  flex-direction: column;
  background: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 10px;
  overflow: hidden;
}

.tool-left {
  padding: 16px 18px;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.tool-right {
  padding: 14px 18px;
  background: #f8fafc;
  border-top: 1px solid #e2e8f0;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.tool-header { display: flex; align-items: baseline; gap: 10px; margin-bottom: 2px; }
.tool-title  { font-size: 14px; font-weight: 700; color: #1e293b; }
.tool-desc   { font-size: 12px; color: #94a3b8; }

.field { display: flex; flex-direction: column; gap: 4px; font-size: 13px; color: #374151; }
.req { color: #dc2626; }

.row-2 { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; }

/* Mode switch */
.dry-switch { display: flex; align-items: flex-start; gap: 10px; padding: 10px 12px; background: #f0f9ff; border: 1px solid #bae6fd; border-radius: 7px; }
.dry-switch.real { background: #fff7ed; border-color: #fdba74; }

/* Result area */
.empty-hint { color: #94a3b8; font-size: 13px; margin: auto 0; text-align: center; }
.result-head { display: flex; align-items: center; gap: 10px; flex-wrap: wrap; }
.result-note { font-size: 12px; color: #64748b; }

.badge { display: inline-block; padding: 2px 10px; border-radius: 10px; font-size: 12px; font-weight: 600; }
.badge-ok   { background: #dcfce7; color: #15803d; }
.badge-warn { background: #fef9c3; color: #a16207; }
.badge-err  { background: #fee2e2; color: #dc2626; }

.kv-list { display: flex; flex-direction: column; }
.kv-row { display: flex; gap: 10px; align-items: flex-start; font-size: 13px; padding: 5px 0; border-bottom: 1px solid #e2e8f0; }
.kv-row:last-child { border-bottom: none; }
.kv-row span { min-width: 90px; color: #64748b; flex-shrink: 0; font-size: 12px; }
.kv-row b { color: #1e293b; word-break: break-all; }
.amount { font-family: monospace; font-weight: 700; color: #0f766e; }
.mono { font-family: monospace; font-size: 12px; }
.link { color: #2563eb; word-break: break-all; font-size: 12px; }

.mini-table { width: 100%; border-collapse: collapse; font-size: 12px; margin-top: 8px; }
.mini-table th { background: #f1f5f9; padding: 5px 8px; text-align: left; color: #475569; font-weight: 600; }
.mini-table td { padding: 5px 8px; border-bottom: 1px solid #e2e8f0; }
.mini-table tr.top td { background: #f0fdf4; font-weight: 600; }
.prov { display: inline-block; padding: 1px 6px; border-radius: 4px; background: #dbeafe; color: #1d4ed8; font-size: 11px; font-weight: 600; text-transform: uppercase; }

.json-pre { background: #f1f5f9; border: 1px solid #e2e8f0; border-radius: 5px; padding: 7px 9px; font-size: 11px; overflow-x: auto; max-height: 220px; margin: 0; white-space: pre-wrap; word-break: break-all; }
.expand-hint { cursor: pointer; font-size: 12px; color: #64748b; }

.alert { padding: 9px 13px; border-radius: 7px; font-size: 13px; line-height: 1.5; }
.alert-error { background: #fee2e2; color: #991b1b; }
.alert-warn  { background: #fef9c3; color: #854d0e; }
.alert-info  { background: #dbeafe; color: #1e40af; }

@media (max-width: 768px) {
  .test-page { grid-template-columns: 1fr; }
  .row-2 { grid-template-columns: 1fr; }
}
</style>
