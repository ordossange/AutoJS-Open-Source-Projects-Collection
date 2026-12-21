<template>
  <div class="stack">

    <!-- Stats Bar -->
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-value" style="color:#d97706">{{ stats.pending ?? '—' }}</div>
        <div class="stat-label">{{ $t('common.pending') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#2563eb">{{ stats.running ?? '—' }}</div>
        <div class="stat-label">{{ $t('gatewayPayoutTasks.processing') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#7c3aed">{{ stats.manual ?? '—' }}</div>
        <div class="stat-label">{{ $t('gatewayPayoutTasks.manual') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#dc2626">{{ stats.failed ?? '—' }}</div>
        <div class="stat-label">{{ $t('common.failed') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#94a3b8">{{ stats.today_cancelled ?? 0 }}</div>
        <div class="stat-label">{{ $t('gatewayPayoutTasks.todayCancelled') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#16a34a">{{ stats.today_count ?? '—' }}</div>
        <div class="stat-label">{{ $t('gatewayPayoutTasks.todayCount') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#16a34a;font-size:18px">{{ stats.today_amount != null ? Number(stats.today_amount).toLocaleString() : '—' }}</div>
        <div class="stat-label">{{ $t('gatewayPayoutTasks.todayAmount') }}</div>
      </div>
    </div>

    <!-- Toolbar -->
    <div class="panel table-toolbar">
      <select v-model="filter.merchant_id" style="max-width:180px" @change="doSearch">
        <option value="">{{ $t('gatewayPayoutTasks.allMerchants') }}</option>
        <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
      </select>
      <select v-model="filter.status" style="max-width:140px" @change="doSearch">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option value="pending">{{ $t('common.pending') }}</option>
        <option value="running">{{ $t('gatewayPayoutTasks.processing') }}</option>
        <option value="submitted">{{ $t('gatewayPayoutTasks.statusSubmitted') }}</option>
        <option value="manual">{{ $t('gatewayPayoutTasks.manual') }}</option>
        <option value="success">{{ $t('common.success') }}</option>
        <option value="failed">{{ $t('common.failed') }}</option>
        <option value="cancelled">{{ $t('common.cancelled') }}</option>
      </select>
      <select v-model="filter.provider_code" style="max-width:130px" @change="doSearch">
        <option value="">{{ $t('gatewayPayoutTasks.allProviders') }}</option>
        <option value="pgpay">PGPay</option>
        <option value="beidou">{{ $t('gatewayPayoutTasks.beidou') }}</option>
        <option value="galaxy">{{ $t('gatewayPayoutTasks.galaxy') }}</option>
        <option value="gpo">GPO</option>
      </select>
      <select v-model="filter.environment" style="max-width:110px" @change="doSearch">
        <option value="">{{ $t('common.envAll') }}</option>
        <option value="live">{{ $t('common.envLive') }}</option>
        <option value="sandbox">{{ $t('common.envSandbox') }}</option>
      </select>
      <input
        v-model="filter.keyword"
        :placeholder="$t('gatewayPayoutTasks.keywordPlaceholder')"
        style="max-width:220px"
        @keyup.enter="doSearch"
      />
      <button @click="doSearch">{{ $t('common.refresh') }}</button>
    </div>

    <!-- Table -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('gatewayPayoutTasks.orderNo') }}</th>
            <th>{{ $t('gatewayPayoutTasks.merchant') }}</th>
            <th>{{ $t('common.amount') }}</th>
            <th>{{ $t('gatewayPayoutTasks.payoutMethod') }}</th>
            <th>{{ $t('gatewayPayoutTasks.payoutAccount') }}</th>
            <th>{{ $t('gatewayPayoutTasks.provider') }}</th>
            <th>{{ $t('gatewayPayoutTasks.executionMode') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('gatewayPayoutTasks.providerOrderNo') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading">
            <td colspan="11" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.loading') }}</td>
          </tr>
          <tr v-else-if="!list.length">
            <td colspan="11" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.noData') }}</td>
          </tr>
          <tr v-for="task in list" :key="task.id">
            <td>
              <code style="font-size:11px">{{ task.task_no }}</code>
              <span v-if="task.environment === 'sandbox'" class="env-tag-sandbox">{{ $t('common.envSandbox') }}</span>
              <div style="font-size:10px;color:#94a3b8">ID:{{ task.id }}</div>
            </td>
            <td style="font-size:12px">
              <div>{{ task.merchant_name }}</div>
              <div style="color:#94a3b8">{{ task.merchant_code }}</div>
            </td>
            <td style="font-weight:600;font-family:monospace;white-space:nowrap">
              {{ task.currency }} {{ Number(task.amount).toLocaleString() }}
            </td>
            <td style="font-size:12px">{{ task.payout_channel || task.payment_method || '—' }}</td>
            <td style="font-size:12px">
              <div style="font-family:monospace">{{ task.payout_account_no || '—' }}</div>
              <div style="color:#64748b;font-size:11px">{{ task.payout_account_name || '' }}</div>
            </td>
            <td style="font-size:12px">{{ task.provider_code || '—' }}</td>
            <td style="font-size:12px">{{ executionModeLabel(task) }}</td>
            <td>
              <span class="status" :data-status="task.status">{{ statusLabel(task.status) }}</span>
              <div v-if="failureReason(task) && ['manual','failed','cancelled'].includes(task.status)"
                   class="reason-preview"
                   :title="failureReason(task)">
                {{ failureReason(task) }}
              </div>
            </td>
            <td style="font-size:11px;font-family:monospace;max-width:140px;word-break:break-all">
              {{ task.provider_order_id || '—' }}
            </td>
            <td style="font-size:12px;color:#64748b;white-space:nowrap">{{ fmtDate(task.created_at) }}</td>
            <td>
              <div class="row-actions">
                <button style="font-size:12px;padding:3px 8px" @click="openDetail(task.id)">{{ $t('common.detail') }}</button>
                <!-- 沙盒单:只提供模拟按钮(真实强制操作会动余额,后端也已挡) -->
                <template v-if="task.environment === 'sandbox'">
                  <button v-if="['pending','processing','running'].includes(task.status)" class="success-btn" style="font-size:12px;padding:3px 8px" @click="sandboxSimulate(task, 'success')">{{ $t('common.simulateSuccess') }}</button>
                  <button v-if="['pending','processing','running'].includes(task.status)" class="danger-btn" style="font-size:12px;padding:3px 8px" @click="sandboxSimulate(task, 'failed')">{{ $t('common.simulateFail') }}</button>
                </template>
                <button
                  v-if="task.environment !== 'sandbox' && ['pending','running','submitted','manual'].includes(task.status)"
                  class="success-btn"
                  style="font-size:12px;padding:3px 8px"
                  @click="openRemark(task, 'complete')"
                >{{ $t('gatewayPayoutTasks.forceSuccess') }}</button>
                <button
                  v-if="task.environment !== 'sandbox' && ['pending','running','manual'].includes(task.status)"
                  class="danger-btn"
                  style="font-size:12px;padding:3px 8px"
                  @click="openRemark(task, 'cancel')"
                >{{ $t('gatewayPayoutTasks.forceCancel') }}</button>
                <button
                  v-if="['manual','failed','cancelled'].includes(task.status)"
                  style="font-size:12px;padding:3px 8px"
                  @click="openRemark(task, 'requeue')"
                >{{ $t('gatewayPayoutTasks.requeue') }}</button>
                <button
                  v-if="['pending','manual'].includes(task.status)"
                  class="primary"
                  style="font-size:12px;padding:3px 8px"
                  @click="openExecute(task)"
                >{{ $t('gatewayPayoutTasks.execute') }}</button>
                <button
                  v-if="['success','failed','cancelled'].includes(task.status) && task.notify_url"
                  style="font-size:12px;padding:3px 8px"
                  @click="doRetryCallback(task)"
                >{{ $t('gatewayPayoutTasks.retryCallback') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>

      <!-- Pagination -->
      <div class="pagination" style="margin-top:12px">
        <span style="color:#64748b;font-size:13px">{{ $t('common.totalCount', { n: total }) }}</span>
        <button :disabled="page <= 1" @click="goPage(page - 1)">‹ {{ $t('common.prev') }}</button>
        <span style="font-size:13px">{{ page }} / {{ Math.max(1, Math.ceil(total / pageSize)) }}</span>
        <button :disabled="page >= Math.ceil(total / pageSize)" @click="goPage(page + 1)">{{ $t('common.next') }} ›</button>
      </div>
    </div>

  </div>

  <!-- ── Remark / Confirm Modal ──────────────────────────────────────────────── -->
  <div v-if="remarkModal.show" class="modal-overlay" @click.self="remarkModal.show = false">
    <div class="modal" style="width:min(460px,92vw)">
      <h3>{{ remarkModal.title }}</h3>
      <div style="background:#f8fafc;border-radius:6px;padding:10px 12px;font-size:13px;margin:10px 0 14px;display:grid;gap:4px">
        <div>{{ $t('gatewayPayoutTasks.orderNo') }}：<strong>{{ remarkModal.task?.task_no }}</strong></div>
        <div>{{ $t('common.amount') }}：<strong>{{ remarkModal.task?.currency }} {{ Number(remarkModal.task?.amount || 0).toLocaleString() }}</strong></div>
        <div>{{ $t('common.status') }}：<span class="status" :data-status="remarkModal.task?.status">{{ statusLabel(remarkModal.task?.status) }}</span></div>
      </div>
      <div style="display:grid;gap:10px">
        <label>{{ $t('gatewayPayoutTasks.remarkOptional') }}
          <textarea
            v-model="remarkModal.remark"
            rows="3"
            :placeholder="$t('gatewayPayoutTasks.remarkPlaceholder')"
            style="width:100%;box-sizing:border-box;resize:vertical"
          ></textarea>
        </label>
        <div v-if="remarkModal.error" style="color:#dc2626;font-size:13px">{{ remarkModal.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button :disabled="remarkModal.saving" @click="remarkModal.show = false">{{ $t('common.cancel') }}</button>
          <button class="primary" :disabled="remarkModal.saving" @click="submitRemark">
            {{ remarkModal.saving ? $t('gatewayPayoutTasks.processingEllipsis') : $t('common.confirm') }}
          </button>
        </div>
      </div>
    </div>
  </div>

  <!-- ── Execute Modal ───────────────────────────────────────────────────────── -->
  <div v-if="execModal.show" class="modal-overlay" @click.self="execModal.show = false">
    <div class="modal" style="width:min(480px,92vw)">
      <h3>{{ $t('gatewayPayoutTasks.execute') }}</h3>
      <div style="background:#f8fafc;border-radius:6px;padding:10px 12px;font-size:13px;margin:10px 0 14px;display:grid;gap:4px">
        <div>{{ $t('gatewayPayoutTasks.orderNo') }}：<strong>{{ execModal.task?.task_no }}</strong></div>
        <div>{{ $t('common.amount') }}：<strong>{{ execModal.task?.currency }} {{ Number(execModal.task?.amount || 0).toLocaleString() }}</strong></div>
        <div>{{ $t('gatewayPayoutTasks.payoutAccount') }}：<code>{{ execModal.task?.payout_account_no }}</code></div>
      </div>
      <div style="display:grid;gap:12px">
        <label>{{ $t('gatewayPayoutTasks.selectProvider') }}
          <select v-model="execModal.provider" @change="execModal.credential_id = ''">
            <option value="">{{ $t('gatewayPayoutTasks.selectProviderOption') }}</option>
            <option value="pgpay">PGPay</option>
            <option value="beidou">{{ $t('gatewayPayoutTasks.providerBeidouFull') }}</option>
            <option value="galaxy">{{ $t('gatewayPayoutTasks.providerGalaxyFull') }}</option>
          </select>
        </label>
        <label v-if="execModal.provider">{{ $t('gatewayPayoutTasks.selectCredential') }}
          <select v-model="execModal.credential_id">
            <option value="">{{ $t('gatewayPayoutTasks.selectCredentialOption') }}</option>
            <option
              v-for="c in filteredCredentials"
              :key="c.id"
              :value="c.id"
            >{{ c.label }} ({{ c.provider_name }})</option>
          </select>
        </label>
        <div v-if="filteredCredentials.length === 0 && execModal.provider" style="font-size:12px;color:#dc2626">
          {{ $t('gatewayPayoutTasks.noCredential') }}
        </div>
        <div v-if="execModal.error" style="color:#dc2626;font-size:13px">{{ execModal.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button :disabled="execModal.saving" @click="execModal.show = false">{{ $t('common.cancel') }}</button>
          <button
            class="primary"
            :disabled="execModal.saving || !execModal.provider || !execModal.credential_id"
            @click="submitExecute"
          >{{ execModal.saving ? $t('gatewayPayoutTasks.executingEllipsis') : $t('gatewayPayoutTasks.executeAction') }}</button>
        </div>
      </div>
    </div>
  </div>

  <!-- ── Detail Modal ────────────────────────────────────────────────────────── -->
  <div v-if="detailModal.show" class="modal-overlay" @click.self="detailModal.show = false">
    <div class="modal" style="width:min(820px,96vw);max-height:90vh;overflow-y:auto">
      <h3>{{ $t('gatewayPayoutTasks.taskDetailTitle') }} <span style="font-size:14px;color:#64748b;font-weight:400">{{ detailModal.task?.task_no }}</span></h3>

      <div v-if="detailModal.loading" style="text-align:center;padding:32px;color:#94a3b8">{{ $t('common.loading') }}</div>
      <template v-else-if="detailModal.task">
        <!-- Two-column info grid -->
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;font-size:13px;margin-bottom:16px">
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.orderNo') }}：</span><code>{{ detailModal.task.task_no }}</code></div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.merchantOrderNo') }}：</span><code>{{ detailModal.task.merchant_order_no || '—' }}</code></div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.merchant') }}：</span>{{ detailModal.task.merchant_name }} ({{ detailModal.task.merchant_code }})</div>
          <div><span style="color:#64748b">{{ $t('common.status') }}：</span><span class="status" :data-status="detailModal.task.status">{{ statusLabel(detailModal.task.status) }}</span></div>
          <div><span style="color:#64748b">{{ $t('common.amount') }}：</span><strong>{{ detailModal.task.currency }} {{ Number(detailModal.task.amount || 0).toLocaleString() }}</strong></div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.priority') }}：</span>{{ detailModal.task.priority ?? '—' }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.payoutMethod') }}：</span>{{ detailModal.task.payout_channel || detailModal.task.payment_method || '—' }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.payoutAccount') }}：</span><code>{{ detailModal.task.payout_account_no || '—' }}</code></div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.payoutName') }}：</span>{{ detailModal.task.payout_account_name || '—' }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.payoutBank') }}：</span>{{ detailModal.task.payout_bank_name || '—' }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.provider') }}：</span>{{ detailModal.task.provider_code || '—' }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.executionMode') }}：</span>{{ executionModeLabel(detailModal.task) }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.providerOrderNo') }}：</span><code style="font-size:11px;word-break:break-all">{{ detailModal.task.provider_order_id || '—' }}</code></div>
          <div><span style="color:#64748b">{{ $t('common.remark') }}：</span>{{ detailModal.task.remark || '—' }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.notifyUrl') }}：</span><span style="font-size:11px;word-break:break-all">{{ detailModal.task.notify_url || '—' }}</span></div>
          <div><span style="color:#64748b">{{ $t('common.createdAt') }}：</span>{{ fmtDate(detailModal.task.created_at) }}</div>
          <div><span style="color:#64748b">{{ $t('common.updatedAt') }}：</span>{{ fmtDate(detailModal.task.updated_at) }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.claimedAt') }}：</span>{{ fmtDate(detailModal.task.claimed_at) }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayPayoutTasks.lockVersion') }}：</span>{{ detailModal.task.lock_version ?? '—' }}</div>
        </div>

        <div v-if="failureReason(detailModal.task)" class="reason-box">
          <div class="reason-title">{{ $t('gatewayPayoutTasks.failureReasonTitle') }}</div>
          <div class="reason-text">{{ failureReason(detailModal.task) }}</div>
        </div>

        <!-- Task logs -->
        <h4 style="margin:0 0 8px;font-size:14px">{{ $t('gatewayPayoutTasks.operationLog') }}</h4>
        <div style="overflow-x:auto">
          <table style="font-size:12px">
            <thead>
              <tr>
                <th>{{ $t('gatewayPayoutTasks.logAction') }}</th>
                <th>{{ $t('gatewayPayoutTasks.logMessage') }}</th>
                <th>{{ $t('gatewayPayoutTasks.logActor') }}</th>
                <th>{{ $t('common.time') }}</th>
              </tr>
            </thead>
            <tbody>
              <tr v-if="!detailModal.task.task_logs?.length">
                <td colspan="4" style="text-align:center;color:#94a3b8;padding:16px">{{ $t('gatewayPayoutTasks.noLog') }}</td>
              </tr>
              <tr v-for="log in detailModal.task.task_logs" :key="log.id">
                <td><code>{{ log.action }}</code></td>
                <td style="max-width:360px;white-space:normal;word-break:break-all">
                  <div>{{ log.message || '—' }}</div>
                  <details v-if="log.payload_json" class="log-payload">
                    <summary>{{ $t('common.detail') }}</summary>
                    <pre>{{ prettyPayload(log.payload_json) }}</pre>
                  </details>
                </td>
                <td style="white-space:nowrap">{{ log.actor_type || '—' }}{{ log.actor_id ? ' #' + log.actor_id : '' }}</td>
                <td style="white-space:nowrap;color:#64748b">{{ fmtDate(log.created_at) }}</td>
              </tr>
            </tbody>
          </table>
        </div>

        <!-- Action buttons -->
        <div class="modal-footer" style="margin-top:16px">
          <button @click="detailModal.show = false">{{ $t('common.close') }}</button>
          <template v-if="detailModal.task">
            <button
              v-if="['pending','running','submitted','manual'].includes(detailModal.task.status)"
              class="success-btn"
              @click="openRemarkFromDetail('complete')"
            >{{ $t('gatewayPayoutTasks.forceSuccess') }}</button>
            <button
              v-if="['pending','running','manual'].includes(detailModal.task.status)"
              class="danger-btn"
              @click="openRemarkFromDetail('cancel')"
            >{{ $t('gatewayPayoutTasks.forceCancel') }}</button>
            <button
              v-if="['manual','failed','cancelled'].includes(detailModal.task.status)"
              @click="openRemarkFromDetail('requeue')"
            >{{ $t('gatewayPayoutTasks.requeue') }}</button>
            <button
              v-if="['pending','manual'].includes(detailModal.task.status)"
              class="primary"
              @click="openExecuteFromDetail"
            >{{ $t('gatewayPayoutTasks.execute') }}</button>
            <button
              v-if="['success','failed','cancelled'].includes(detailModal.task.status) && detailModal.task.notify_url"
              @click="doRetryCallbackFromDetail"
            >{{ $t('gatewayPayoutTasks.retryCallback') }}</button>
          </template>
        </div>
      </template>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../../api/admin.js';
import { useToast } from '../../../toast.js';

const { t } = useI18n();
const { toast } = useToast();

// ── State ──────────────────────────────────────────────────────────────────────
const list    = ref([]);
const total   = ref(0);
const page    = ref(1);
const pageSize = 20;
const loading = ref(false);
const stats   = ref({});
const merchants = ref([]);
const credentials = ref([]);

const filter = reactive({
  merchant_id:   '',
  status:        '',
  provider_code: '',
  environment:   '',
  keyword:       '',
});

// ── Status label map ───────────────────────────────────────────────────────────
const STATUS_LABEL_KEYS = {
  pending:   'common.pending',
  running:   'gatewayPayoutTasks.processing',
  submitted: 'gatewayPayoutTasks.statusSubmitted',
  manual:    'gatewayPayoutTasks.manual',
  success:   'common.success',
  failed:    'common.failed',
  cancelled: 'common.cancelled',
};
function statusLabel(s) { return STATUS_LABEL_KEYS[s] ? t(STATUS_LABEL_KEYS[s]) : (s || '—'); }

function executionModeLabel(task) {
  if (!task) return '—';
  if (task.status === 'manual') return t('gatewayPayoutTasks.modeManual');
  if (Number(task.protocol_enabled || 0) === 1) return t('gatewayPayoutTasks.modeProtocol');
  if (task.protocol_account_id) return t('gatewayPayoutTasks.modeProtocol');
  if (task.provider_code && task.provider_code !== 'gpo') return t('gatewayPayoutTasks.modeProvider');
  return '—';
}

function failureReason(task) {
  return task?.failure_reason || task?.result_message || '';
}

// ── Date format ────────────────────────────────────────────────────────────────
function fmtDate(d) { return d ? new Date(d).toLocaleString() : '—'; }
function prettyPayload(value) {
  if (!value) return '';
  try {
    const parsed = typeof value === 'string' ? JSON.parse(value) : value;
    return JSON.stringify(parsed, null, 2);
  } catch {
    return String(value);
  }
}

// ── Load data ──────────────────────────────────────────────────────────────────
async function load() {
  loading.value = true;
  try {
    const q = { page: page.value, page_size: pageSize };
    if (filter.merchant_id)   q.merchant_id   = filter.merchant_id;
    if (filter.status)        q.status        = filter.status;
    if (filter.provider_code) q.provider_code = filter.provider_code;
    if (filter.environment)   q.environment   = filter.environment;
    if (filter.keyword)       q.keyword       = filter.keyword;
    const data = await adminApi.getGatewayPayoutTasks(q);
    list.value  = data.list;
    total.value = data.total;
  } catch (e) {
    toast(e.message, 'error');
  } finally {
    loading.value = false;
  }
}

async function loadStats() {
  try {
    stats.value = await adminApi.getGatewayPayoutStats();
  } catch (e) {
    // non-fatal
  }
}

async function loadMerchants() {
  try {
    const data = await adminApi.merchants({ page_size: 200 });
    merchants.value = data.list || [];
  } catch (e) {
    // non-fatal
  }
}

async function loadCredentials() {
  try {
    const data = await adminApi.getGatewayCredentials();
    // getGatewayCredentials may return the array directly or wrapped
    credentials.value = Array.isArray(data) ? data : (data?.list || []);
  } catch (e) {
    // non-fatal
  }
}

function doSearch() { page.value = 1; load(); loadStats(); }
function goPage(p)  { page.value = p; load(); }

// ── Remark / Confirm Modal ─────────────────────────────────────────────────────
const remarkModal = reactive({
  show:   false,
  saving: false,
  error:  '',
  task:   null,
  action: '',  // 'complete' | 'cancel' | 'requeue'
  remark: '',
  get title() {
    if (this.action === 'complete') return t('gatewayPayoutTasks.forceSuccessConfirm');
    if (this.action === 'cancel')   return t('gatewayPayoutTasks.forceCancelConfirm');
    if (this.action === 'requeue')  return t('gatewayPayoutTasks.requeueConfirm');
    return t('gatewayPayoutTasks.operationConfirm');
  },
});

function openRemark(task, action) {
  Object.assign(remarkModal, { show: true, saving: false, error: '', task, action, remark: '' });
}

async function submitRemark() {
  remarkModal.saving = true;
  remarkModal.error  = '';
  try {
    const id = remarkModal.task.id;
    const body = { remark: remarkModal.remark };
    if (remarkModal.action === 'complete') {
      await adminApi.forceCompleteTask(id, body);
      toast(t('gatewayPayoutTasks.toastForceSuccess'), 'success');
    } else if (remarkModal.action === 'cancel') {
      await adminApi.forceCancelTask(id, body);
      toast(t('gatewayPayoutTasks.toastForceCancelled'), 'success');
    } else if (remarkModal.action === 'requeue') {
      await adminApi.requeueTask(id, body);
      toast(t('gatewayPayoutTasks.toastRequeued'), 'success');
    }
    remarkModal.show = false;
    // Refresh detail if open
    if (detailModal.show && detailModal.task?.id === id) {
      await loadDetail(id);
    }
    await load();
    await loadStats();
  } catch (e) {
    remarkModal.error = e.message;
  } finally {
    remarkModal.saving = false;
  }
}

// ── Execute Modal ──────────────────────────────────────────────────────────────
const execModal = reactive({
  show:          false,
  saving:        false,
  error:         '',
  task:          null,
  provider:      '',
  credential_id: '',
});

const filteredCredentials = computed(() => {
  if (!execModal.provider) return [];
  return credentials.value.filter(c => c.provider_code === execModal.provider && c.status === 'active');
});

function openExecute(task) {
  Object.assign(execModal, { show: true, saving: false, error: '', task, provider: '', credential_id: '' });
}

async function submitExecute() {
  if (!execModal.provider || !execModal.credential_id) return;
  execModal.saving = true;
  execModal.error  = '';
  try {
    const id  = execModal.task.id;
    const cid = execModal.credential_id;
    if (execModal.provider === 'beidou') {
      await adminApi.executeBeidouTask(id, { credential_id: cid });
    } else if (execModal.provider === 'galaxy') {
      await adminApi.executeGalaxyTask(id, { credential_id: cid });
    } else if (execModal.provider === 'pgpay') {
      await adminApi.executePgpayTask(id, { credential_id: cid });
    }
    toast(t('gatewayPayoutTasks.toastExecuteTriggered'), 'success');
    execModal.show = false;
    if (detailModal.show && detailModal.task?.id === id) {
      await loadDetail(id);
    }
    await load();
    await loadStats();
  } catch (e) {
    execModal.error = e.message;
  } finally {
    execModal.saving = false;
  }
}

// ── Retry Callback ─────────────────────────────────────────────────────────────
async function doRetryCallback(task) {
  try {
    await adminApi.retryPayoutCallback(task.id);
    toast(t('gatewayPayoutTasks.toastCallbackRetried'), 'success');
    await load();
  } catch (e) {
    toast(e.message, 'error');
  }
}

// ── Detail Modal ───────────────────────────────────────────────────────────────
const detailModal = reactive({
  show:    false,
  loading: false,
  task:    null,
});

async function loadDetail(id) {
  detailModal.loading = true;
  try {
    detailModal.task = await adminApi.getGatewayPayoutTask(id);
  } catch (e) {
    toast(e.message, 'error');
    detailModal.show = false;
  } finally {
    detailModal.loading = false;
  }
}

async function sandboxSimulate(task, result) {
  if (!confirm(t('gatewayPayoutTasks.sandboxSimConfirm', { no: task.task_no, result: result === 'success' ? t('common.success') : t('common.failed') }))) return;
  try { await adminApi.payoutTaskSandboxSimulate(task.id, result); toast(t('gatewayPayoutTasks.sandboxSimDone'), 'success'); await load(); }
  catch (e) { toast(e.message, 'error'); }
}

async function openDetail(id) {
  detailModal.show    = true;
  detailModal.task    = null;
  detailModal.loading = true;
  await loadDetail(id);
}

function openRemarkFromDetail(action) {
  openRemark(detailModal.task, action);
}

function openExecuteFromDetail() {
  openExecute(detailModal.task);
}

async function doRetryCallbackFromDetail() {
  try {
    await adminApi.retryPayoutCallback(detailModal.task.id);
    toast(t('gatewayPayoutTasks.toastCallbackRetried'), 'success');
    await loadDetail(detailModal.task.id);
    await load();
  } catch (e) {
    toast(e.message, 'error');
  }
}

// ── Init ───────────────────────────────────────────────────────────────────────
onMounted(() => {
  load();
  loadStats();
  loadMerchants();
  loadCredentials();
});
</script>

<style scoped>
.success-btn {
  background: #16a34a;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.success-btn:hover { background: #15803d; }

.danger-btn {
  background: #dc2626;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.danger-btn:hover { background: #b91c1c; }

.reason-preview {
  margin-top: 4px;
  max-width: 220px;
  color: #b45309;
  font-size: 11px;
  line-height: 1.35;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.reason-box {
  margin: 0 0 16px;
  padding: 10px 12px;
  background: #fff7ed;
  border: 1px solid #fed7aa;
  border-radius: 6px;
}

.reason-title {
  color: #9a3412;
  font-weight: 700;
  font-size: 13px;
  margin-bottom: 6px;
}

.reason-text {
  color: #7c2d12;
  font-size: 12px;
  line-height: 1.55;
  white-space: pre-wrap;
  word-break: break-word;
}

.log-payload {
  margin-top: 6px;
  color: #475569;
}

.log-payload summary {
  cursor: pointer;
  color: #2563eb;
  font-size: 11px;
}

.log-payload pre {
  margin: 6px 0 0;
  padding: 8px;
  max-height: 220px;
  overflow: auto;
  background: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 4px;
  font-size: 11px;
  white-space: pre-wrap;
}
.env-tag-sandbox { display:inline-block; margin-left:4px; padding:1px 6px; border-radius:8px; font-size:10px; font-weight:700; background:#fef3c7; color:#92400e; vertical-align:middle; }
</style>
