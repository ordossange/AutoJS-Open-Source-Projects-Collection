<template>
  <div class="stack">

    <!-- Toolbar -->
    <div class="panel table-toolbar">
      <button class="primary" @click="openProviderCreate">{{ $t('gateway.channels.addChannel') }}</button>
      <button @click="loadProviders">{{ $t('common.refresh') }}</button>
    </div>

    <!-- Channel table -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('gateway.providers.colName') }}</th>
            <th>{{ $t('gateway.providers.colCode') }}</th>
            <th>{{ $t('gateway.providers.colType') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('gateway.channels.balance') }}</th>
            <th>{{ $t('common.actions') }}</th>
            <th>{{ $t('gateway.providers.colNotes') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loadingProviders"><td colspan="7" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.loading') }}</td></tr>
          <tr v-else-if="!providers.length"><td colspan="7" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('gateway.providers.noData') }}</td></tr>
          <tr v-for="p in providers" :key="p.id">
            <td style="font-weight:500">{{ p.name }}</td>
            <td><code class="cc-code">{{ p.code }}</code></td>
            <td><span :style="typeStyle(p.provider_type)">{{ typeLabel(p.provider_type) }}</span></td>
            <td><span class="status" :data-status="p.status === 'active' ? 'active' : p.status === 'testing' ? 'running' : 'disabled'">{{ provStatusLabel(p.status) }}</span></td>
            <td style="white-space:nowrap">
              <router-link v-if="isInternal(p)" to="/ops/protocol-accounts" style="font-size:12px;color:#2563eb;text-decoration:none">{{ $t('gateway.channels.viaProtocol') }} →</router-link>
              <template v-else>
                <div style="display:flex;align-items:center;gap:6px">
                  <b v-if="balances[p.id]?.text" style="font-family:monospace;font-weight:700;color:#0f766e">{{ balances[p.id].text }}</b>
                  <span v-else-if="balances[p.id]?.error" style="color:#dc2626;font-size:12px">{{ balances[p.id].error }}</span>
                  <span v-else style="color:#cbd5e1">—</span>
                  <button class="cc-icon" style="padding:2px 6px" :title="$t('common.refresh')" :disabled="balances[p.id]?.loading" @click="refreshBalance(p)">
                    <span :class="{ spin: balances[p.id]?.loading }" style="display:inline-block">⟳</span>
                  </button>
                </div>
                <div v-if="balances[p.id]?.at" style="font-size:11px;color:#94a3b8;margin-top:2px">{{ $t('gateway.channels.updatedAt', { t: balances[p.id].at }) }}</div>
              </template>
            </td>
            <td>
              <div class="row-actions">
                <button v-if="!isInternal(p)" class="cc-pill" @click="openCredList(p)">{{ $t('gateway.channels.tabCredentials') }} <b>{{ p.credential_count }}</b></button>
                <button class="cc-pill" @click="openBindList(p)">{{ $t('gateway.channels.tabBindings') }} <b>{{ p.binding_count }}</b></button>
                <button class="cc-pill" @click="openFeeList(p)">{{ $t('gateway.channels.tabFees') }} <b>{{ p.fee_count }}</b></button>
                <button style="font-size:12px;padding:3px 8px" @click="openProviderEdit(p)">{{ $t('common.edit') }}</button>
                <button class="danger" style="font-size:12px;padding:3px 8px" @click="removeProvider(p)">{{ $t('common.delete') }}</button>
              </div>
            </td>
            <td style="max-width:220px;white-space:normal;font-size:12px;color:#64748b">{{ p.notes || '—' }}</td>
          </tr>
        </tbody>
      </table>
    </div>

  </div>

  <!-- Provider Create / Edit Modal -->
  <div v-if="pForm.show" class="modal-overlay" @click.self="pForm.show = false">
    <div class="modal" style="width:min(520px,92vw)">
      <h3>{{ pForm.id ? $t('gateway.providers.modalEdit') : $t('gateway.providers.modalCreate') }}</h3>
      <div style="display:grid;gap:10px;margin-top:14px">
        <label>{{ $t('gateway.providers.colName') }} <span style="color:#dc2626">*</span>
          <input v-model.trim="pForm.name" required />
        </label>
        <label>{{ $t('gateway.providers.colCode') }} <span style="color:#dc2626">*</span>
          <span style="font-size:11px;color:#94a3b8;font-weight:400"> — {{ $t('gateway.providers.fieldCodeHint') }}</span>
          <input v-model.trim="pForm.code" :disabled="!!pForm.id" style="font-family:monospace" />
        </label>
        <label>{{ $t('gateway.providers.colType') }}
          <select v-model="pForm.provider_type">
            <option value="payout">{{ $t('gateway.providers.typePayoutOnly') }}</option>
            <option value="deposit">{{ $t('gateway.providers.typeDepositOnly') }}</option>
            <option value="both">{{ $t('gateway.providers.typeBoth') }}</option>
          </select>
        </label>
        <label>{{ $t('common.status') }}
          <select v-model="pForm.status">
            <option value="inactive">{{ $t('gateway.providers.statusInactive') }}</option>
            <option value="testing">{{ $t('gateway.providers.statusTesting') }}</option>
            <option value="active">{{ $t('gateway.providers.statusActive') }}</option>
          </select>
        </label>
        <label>{{ $t('gateway.providers.colNotes') }}
          <textarea v-model="pForm.notes" rows="2" />
        </label>
        <div v-if="pForm.error" style="color:#dc2626;font-size:13px">{{ pForm.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="pForm.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="saving" @click="saveProvider">
            {{ pForm.id ? $t('common.save') : $t('common.create') }}
          </LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- Credentials List Modal -->
  <div v-if="credModal.show" class="modal-overlay" @click.self="credModal.show = false">
    <div class="modal" style="width:min(720px,94vw)">
      <div class="list-head">
        <h3 style="margin:0;font-size:15px">{{ credModal.provider?.name }} · {{ $t('gateway.channels.tabCredentials') }}</h3>
        <button class="modal-x" @click="credModal.show = false">✕</button>
      </div>
      <div class="tab-toolbar">
        <button class="primary" style="font-size:12px" @click="openCredCreate">{{ $t('gateway.credentials.addBtn') }}</button>
        <span class="warn-pill">{{ $t('gateway.credentials.writeOnlyWarning') }}</span>
      </div>
      <div style="overflow-x:auto">
        <table>
          <thead>
            <tr>
              <th>{{ $t('gateway.credentials.colId') }}</th>
              <th>{{ $t('gateway.credentials.colLabel') }}</th>
              <th>{{ $t('gateway.credentials.colExternalId') }}</th>
              <th>{{ $t('common.status') }}</th>
              <th>{{ $t('common.createdAt') }}</th>
              <th>{{ $t('common.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loadingList"><td colspan="6" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('common.loading') }}</td></tr>
            <tr v-else-if="!creds.length"><td colspan="6" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('gateway.credentials.noData') }}</td></tr>
            <tr v-for="c in creds" :key="c.id">
              <td style="color:#64748b">{{ c.id }}</td>
              <td style="font-weight:500">{{ c.label }}</td>
              <td style="font-family:monospace;font-size:12px;color:#6d28d9">{{ c.external_id || '—' }}</td>
              <td><span class="status" :data-status="c.status === 'active' ? 'active' : 'disabled'">{{ onOffLabel(c.status) }}</span></td>
              <td style="font-size:12px;color:#64748b;font-family:monospace">{{ c.created_at?.slice(0,16) }}</td>
              <td>
                <div class="row-actions">
                  <button style="font-size:12px;padding:3px 8px" @click="openRekey(c)">{{ $t('gateway.credentials.rekeyBtn') }}</button>
                  <button class="danger" style="font-size:12px;padding:3px 8px" @click="deactivateCred(c)">{{ $t('gateway.credentials.deactivateBtn') }}</button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>

  <!-- Bindings List Modal -->
  <div v-if="bindModal.show" class="modal-overlay" @click.self="bindModal.show = false">
    <div class="modal" style="width:min(720px,94vw)">
      <div class="list-head">
        <h3 style="margin:0;font-size:15px">{{ bindModal.provider?.name }} · {{ $t('gateway.channels.tabBindings') }}</h3>
        <button class="modal-x" @click="bindModal.show = false">✕</button>
      </div>
      <div class="tab-toolbar">
        <button class="primary" style="font-size:12px" @click="openBindingCreate">{{ $t('gateway.bindings.addBtn') }}</button>
      </div>
      <div style="overflow-x:auto">
        <table>
          <thead>
            <tr>
              <th>{{ $t('gateway.bindings.colMerchant') }}</th>
              <th>{{ $t('gateway.bindings.colChannel') }}</th>
              <th>{{ $t('gateway.bindings.colPriority') }}</th>
              <th>{{ $t('gateway.bindings.colAmountRange') }}</th>
              <th>{{ $t('gateway.bindings.colCredential') }}</th>
              <th>{{ $t('common.status') }}</th>
              <th>{{ $t('common.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loadingList"><td colspan="7" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('common.loading') }}</td></tr>
            <tr v-else-if="!bindings.length"><td colspan="7" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('gateway.bindings.noData') }}</td></tr>
            <tr v-for="b in bindings" :key="b.id">
              <td style="font-weight:500">
                <span v-if="b.merchant_name">{{ b.merchant_name }}</span>
                <span v-else style="color:#dc2626">#{{ b.merchant_id }} ({{ $t('gateway.channels.merchantDeleted') }})</span>
              </td>
              <td>
                <span :style="b.channel_type==='payout' ? 'color:#1d4ed8;font-size:12px' : 'color:#15803d;font-size:12px'">
                  {{ b.channel_type === 'payout' ? $t('gateway.channelPayout') : $t('gateway.channelDeposit') }}
                </span>
              </td>
              <td style="text-align:center;font-weight:600">{{ b.priority }}</td>
              <td style="font-family:monospace;font-size:12px">
                {{ b.min_amount != null ? b.min_amount : '—' }} – {{ b.max_amount != null ? b.max_amount : '∞' }}
              </td>
              <td style="font-size:12px;color:#64748b">{{ b.credential_label || '—' }}</td>
              <td><span class="status" :data-status="b.status === 'active' ? 'active' : 'disabled'">{{ onOffLabel(b.status) }}</span></td>
              <td>
                <div class="row-actions">
                  <button style="font-size:12px;padding:3px 8px" @click="openBindingEdit(b)">{{ $t('common.edit') }}</button>
                  <button class="danger" style="font-size:12px;padding:3px 8px" @click="removeBinding(b)">{{ $t('common.delete') }}</button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>

  <!-- Fees List Modal -->
  <div v-if="feeModal.show" class="modal-overlay" @click.self="feeModal.show = false">
    <div class="modal" style="width:min(760px,94vw)">
      <div class="list-head">
        <h3 style="margin:0;font-size:15px">{{ feeModal.provider?.name }} · {{ $t('gateway.channels.tabFees') }}</h3>
        <button class="modal-x" @click="feeModal.show = false">✕</button>
      </div>
      <div class="tab-toolbar">
        <button class="primary" style="font-size:12px" @click="openFeeCreate">{{ $t('gateway.fees.addBtn') }}</button>
        <span style="font-size:12px;color:#94a3b8">{{ $t('gateway.fees.title') }}</span>
      </div>
      <div style="overflow-x:auto">
        <table>
          <thead>
            <tr>
              <th>{{ $t('gateway.fees.colChannel') }}</th>
              <th>{{ $t('gateway.fees.colPaymentMethod') }}</th>
              <th>{{ $t('gateway.fees.colFeeType') }}</th>
              <th>{{ $t('gateway.fees.colFixed') }}</th>
              <th>{{ $t('gateway.fees.colRate') }}</th>
              <th>{{ $t('gateway.fees.colMinMax') }}</th>
              <th>{{ $t('common.enabled') }}</th>
              <th>{{ $t('common.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loadingList"><td colspan="8" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('common.loading') }}</td></tr>
            <tr v-else-if="!fees.length"><td colspan="8" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('gateway.fees.noData') }}</td></tr>
            <tr v-for="f in fees" :key="f.id">
              <td style="font-size:12px">{{ f.channel_type === 'payout' ? $t('gateway.channelPayout') : $t('gateway.channelDeposit') }}</td>
              <td style="font-family:monospace;font-size:12px">
                <span v-if="f.payment_method" class="badge" style="background:#dbeafe;color:#1d4ed8">{{ f.payment_method }}</span>
                <span v-else style="color:#94a3b8">{{ $t('gateway.fees.anyMethod') }}</span>
              </td>
              <td style="font-size:12px">{{ feeTypeLabel(f.fee_type) }}</td>
              <td style="font-family:monospace;font-size:12px">{{ f.fixed_fee > 0 ? f.fixed_fee : '—' }}</td>
              <td style="font-family:monospace;font-size:12px">{{ Number(f.percent_fee) > 0 ? (Number(f.percent_fee) * 100).toFixed(4) + '%' : '—' }}</td>
              <td style="font-family:monospace;font-size:12px">{{ f.min_fee ?? '—' }} / {{ f.max_fee ?? '—' }}</td>
              <td style="text-align:center">
                <label class="toggle-switch">
                  <input type="checkbox" :checked="!!f.enabled" @change="toggleFeeEnabled(f)" />
                  <span class="toggle-slider"></span>
                </label>
              </td>
              <td>
                <div class="row-actions">
                  <button style="font-size:12px;padding:3px 8px" @click="openFeeEdit(f)">{{ $t('common.edit') }}</button>
                  <button class="danger" style="font-size:12px;padding:3px 8px" @click="removeFee(f)">{{ $t('common.delete') }}</button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>

  <!-- Fee Create / Edit Modal -->
  <div v-if="fForm.show" class="modal-overlay" @click.self="fForm.show = false">
    <div class="modal" style="width:min(520px,92vw)">
      <h3>{{ fForm.id ? $t('gateway.fees.modalEdit') : $t('gateway.fees.modalCreate') }}</h3>
      <div style="display:grid;gap:10px;margin-top:14px">
        <template v-if="!fForm.id">
          <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
            <label>{{ $t('gateway.fees.colChannel') }} <span style="color:#dc2626">*</span>
              <select v-model="fForm.channel_type">
                <option value="payout">{{ $t('gateway.channelPayout') }}</option>
                <option value="deposit">{{ $t('gateway.channelDeposit') }}</option>
              </select>
            </label>
            <label>{{ $t('gateway.fees.colPaymentMethod') }}
              <select v-model="fForm.payment_method">
                <option value="">{{ $t('gateway.fees.anyMethod') }}</option>
                <option value="GCASH">GCASH</option>
                <option value="MAYA">MAYA</option>
              </select>
            </label>
          </div>
        </template>

        <label>{{ $t('gateway.fees.colFeeType') }}
          <select v-model="fForm.fee_type">
            <option value="fixed">{{ $t('gateway.fees.feeTypeFixed') }}</option>
            <option value="percent">{{ $t('gateway.fees.feeTypePercent') }}</option>
            <option value="mixed">{{ $t('gateway.fees.feeTypeMixed') }}</option>
          </select>
        </label>

        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('gateway.fees.fieldFixedFee') }}
            <input v-model.number="fForm.fixed_fee" type="number" step="0.01" min="0"
                   style="font-family:monospace"
                   :disabled="fForm.fee_type === 'percent'"
                   :placeholder="fForm.fee_type === 'percent' ? '—' : '0'" />
          </label>
          <label>{{ $t('gateway.fees.fieldPercentRate') }}
            <div class="pct-input">
              <input v-model.number="fForm.percent_pct" type="number" step="0.01" min="0" max="100"
                     style="font-family:monospace"
                     :disabled="fForm.fee_type === 'fixed'"
                     :placeholder="fForm.fee_type === 'fixed' ? '—' : '0'" />
              <span>%</span>
            </div>
          </label>
        </div>

        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('gateway.fees.fieldMinFee') }}
            <input v-model="fForm.min_fee" type="number" step="0.01" min="0"
                   style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
          </label>
          <label>{{ $t('gateway.fees.fieldMaxFee') }}
            <input v-model="fForm.max_fee" type="number" step="0.01" min="0"
                   style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
          </label>
        </div>

        <div v-if="fForm.error" style="color:#dc2626;font-size:13px">{{ fForm.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="fForm.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="saving" @click="saveFee">
            {{ fForm.id ? $t('common.save') : $t('common.create') }}
          </LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- Credential Create / Re-key Modal -->
  <div v-if="cForm.show" class="modal-overlay" @click.self="cForm.show = false">
    <div class="modal" style="width:min(560px,92vw)">
      <h3>{{ cForm.rekey ? $t('gateway.credentials.modalRekey') : $t('gateway.credentials.modalCreate') }}</h3>
      <div style="display:grid;gap:10px;margin-top:14px">
        <template v-if="!cForm.rekey">
          <label>{{ $t('gateway.credentials.colLabel') }} <span style="color:#dc2626">*</span>
            <span style="font-size:11px;color:#94a3b8;font-weight:400"> — {{ $t('gateway.credentials.fieldLabelHint') }}</span>
            <input v-model.trim="cForm.label" />
          </label>
        </template>

        <label>{{ $t('gateway.credentials.fieldCredentials') }} <span style="color:#dc2626">*</span>
          <span style="font-size:11px;color:#94a3b8;font-weight:400"> — {{ $t('gateway.credentials.fieldCredentialsHint') }}</span>
          <textarea v-model="cForm.credentialsRaw" rows="6" style="font-family:monospace;font-size:12px"
            :placeholder="$t('gateway.credentials.credentialsPlaceholder')" />
        </label>

        <template v-if="!cForm.rekey">
          <button type="button" class="adv-toggle" @click="cForm.advanced = !cForm.advanced">
            {{ cForm.advanced ? '▾' : '▸' }} {{ $t('gateway.channels.advancedOptions') }}
          </button>
          <div v-show="cForm.advanced" style="display:grid;gap:10px">
            <label>{{ $t('gateway.credentials.fieldExternalId') }}
              <span style="font-size:11px;color:#94a3b8;font-weight:400"> — {{ $t('gateway.credentials.fieldExternalIdHint') }}</span>
              <input v-model.trim="cForm.external_id" style="font-family:monospace" />
            </label>
          </div>
        </template>

        <div v-if="cForm.error" style="color:#dc2626;font-size:13px">{{ cForm.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="cForm.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="saving" @click="saveCred">
            {{ cForm.rekey ? $t('gateway.credentials.rekeyBtn') : $t('common.save') }}
          </LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- Binding Create / Edit Modal -->
  <div v-if="bForm.show" class="modal-overlay" @click.self="bForm.show = false">
    <div class="modal" style="width:min(560px,92vw)">
      <h3>{{ bForm.id ? $t('gateway.bindings.modalEdit') : $t('gateway.bindings.modalCreate') }}</h3>
      <div style="display:grid;gap:10px;margin-top:14px">
        <template v-if="!bForm.id">
          <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
            <label>{{ $t('gateway.bindings.colMerchant') }} <span style="color:#dc2626">*</span>
              <select v-model="bForm.merchant_id">
                <option value="">— {{ $t('common.select') }} —</option>
                <option v-for="m in merchantList" :key="m.id" :value="m.id">{{ m.merchant_name }} (#{{ m.id }})</option>
              </select>
            </label>
            <label>{{ $t('gateway.bindings.fieldChannelType') }} <span style="color:#dc2626">*</span>
              <select v-model="bForm.channel_type">
                <option value="payout">{{ $t('gateway.channelPayout') }}</option>
                <option value="deposit">{{ $t('gateway.channelDeposit') }}</option>
              </select>
            </label>
          </div>
        </template>

        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('gateway.bindings.fieldPriority') }}
            <span style="font-size:11px;color:#94a3b8;font-weight:400"> {{ $t('gateway.priorityHint') }}</span>
            <input v-model.number="bForm.priority" type="number" style="font-family:monospace" />
          </label>
          <label>{{ $t('common.status') }}
            <select v-model="bForm.status">
              <option value="inactive">{{ $t('common.disabled') }}</option>
              <option value="active">{{ $t('common.active') }}</option>
            </select>
          </label>
        </div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('gateway.bindings.fieldMinAmount') }}
            <input v-model="bForm.min_amount" type="number" step="0.01" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
          </label>
          <label>{{ $t('gateway.bindings.fieldMaxAmount') }}
            <input v-model="bForm.max_amount" type="number" step="0.01" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
          </label>
        </div>
        <label>{{ $t('gateway.providers.colNotes') }}
          <textarea v-model="bForm.notes" rows="2" />
        </label>

        <div v-if="bForm.error" style="color:#dc2626;font-size:13px">{{ bForm.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="bForm.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="saving" @click="saveBinding">
            {{ bForm.id ? $t('common.save') : $t('common.create') }}
          </LoadingButton>
        </div>
      </div>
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

const providers        = ref([]);
const merchantList     = ref([]);
const balances         = ref({});
const loadingProviders = ref(false);
const saving           = ref(false);

const creds       = ref([]);
const bindings    = ref([]);
const fees        = ref([]);
const loadingList = ref(false);
const credModal   = ref({ show: false, provider: null });
const bindModal   = ref({ show: false, provider: null });
const feeModal    = ref({ show: false, provider: null });

function feeTypeLabel(type) {
  if (type === 'fixed')   return t('gateway.fees.feeTypeFixed');
  if (type === 'percent') return t('gateway.fees.feeTypePercent');
  return t('gateway.fees.feeTypeMixed');
}

// ── Labels ──
function typeStyle(type) {
  if (type === 'payout')  return { fontSize: '12px', color: '#1d4ed8', background: '#dbeafe', padding: '2px 8px', borderRadius: '4px' };
  if (type === 'deposit') return { fontSize: '12px', color: '#15803d', background: '#dcfce7', padding: '2px 8px', borderRadius: '4px' };
  return { fontSize: '12px', color: '#854d0e', background: '#fef9c3', padding: '2px 8px', borderRadius: '4px' };
}
function typeLabel(type) {
  if (type === 'payout')  return t('gateway.providers.typePayoutOnly');
  if (type === 'deposit') return t('gateway.providers.typeDepositOnly');
  return t('gateway.providers.typeBoth');
}
function provStatusLabel(status) {
  if (status === 'active')   return t('gateway.providers.statusActive');
  if (status === 'testing')  return t('gateway.providers.statusTesting');
  if (status === 'inactive') return t('gateway.providers.statusInactive');
  return status;
}
function onOffLabel(status) {
  return status === 'active' ? t('common.active') : t('common.disabled');
}

// GPO is our own internal channel — executed via protocol accounts, so it has
// no API credentials and no single channel balance (routing special-cases it).
function isInternal(p) { return p.code === 'gpo'; }

// ── Providers ──
async function loadProviders() {
  loadingProviders.value = true;
  try {
    providers.value = await adminApi.getGatewayProviders();
    // auto-load balances so they're always visible (skip internal GPO channel)
    providers.value.forEach(p => refreshBalance(p));   // GPO 也加载(显示总可用余额)
  }
  catch (e) { toast(e.message, 'error'); }
  finally { loadingProviders.value = false; }
}

const pForm = ref({ show: false, id: null, name: '', code: '', provider_type: 'payout', status: 'inactive', notes: '', error: '' });
function openProviderCreate() {
  Object.assign(pForm.value, { show: true, id: null, name: '', code: '', provider_type: 'payout', status: 'inactive', notes: '', error: '' });
}
function openProviderEdit(p) {
  Object.assign(pForm.value, { show: true, id: p.id, name: p.name, code: p.code, provider_type: p.provider_type, status: p.status, notes: p.notes || '', error: '' });
}
async function saveProvider() {
  if (!pForm.value.name || !pForm.value.code) return toast(t('gateway.providers.requiredNameCode'), 'warning');
  saving.value = true;
  pForm.value.error = '';
  try {
    const body = { name: pForm.value.name, code: pForm.value.code, provider_type: pForm.value.provider_type, status: pForm.value.status, notes: pForm.value.notes };
    if (pForm.value.id) await adminApi.updateGatewayProvider(pForm.value.id, body);
    else                await adminApi.createGatewayProvider(body);
    toast(pForm.value.id ? t('gateway.providers.updated') : t('gateway.providers.created'), 'success');
    pForm.value.show = false;
    await loadProviders();
  } catch (e) { pForm.value.error = e.message; }
  finally { saving.value = false; }
}
async function removeProvider(p) {
  if (!confirm(t('gateway.channels.deleteConfirm', { name: p.name }))) return;
  try {
    await adminApi.deleteGatewayProvider(p.id);
    toast(t('gateway.channels.deleted'), 'success');
    await loadProviders();
  } catch (e) { toast(e.message, 'error'); }
}

// ── Credentials (scoped to credModal.provider) ──
async function openCredList(p) {
  credModal.value = { show: true, provider: p };
  await reloadCreds();
}
async function reloadCreds() {
  if (!credModal.value.provider) return;
  loadingList.value = true;
  try { creds.value = await adminApi.getGatewayCredentials({ provider_id: credModal.value.provider.id }); }
  catch (e) { toast(e.message, 'error'); }
  finally { loadingList.value = false; }
}

const cForm = ref({ show: false, rekey: false, id: null, label: '', external_id: '', credentialsRaw: '', advanced: false, error: '' });
function openCredCreate() {
  Object.assign(cForm.value, { show: true, rekey: false, id: null, label: '', external_id: '', credentialsRaw: '', advanced: false, error: '' });
}
function openRekey(c) {
  Object.assign(cForm.value, { show: true, rekey: true, id: c.id, credentialsRaw: '', advanced: false, error: '' });
}
async function saveCred() {
  saving.value = true;
  cForm.value.error = '';
  try {
    let parsed;
    try { parsed = JSON.parse(cForm.value.credentialsRaw); } catch { throw new Error(t('gateway.credentials.invalidJson')); }
    if (cForm.value.rekey) {
      await adminApi.updateGatewayCredential(cForm.value.id, { credentials: parsed });
      toast(t('gateway.credentials.rekeyed'), 'success');
    } else {
      if (!cForm.value.label) throw new Error(t('gateway.credentials.requiredProviderLabel'));
      await adminApi.createGatewayCredential({
        provider_id: credModal.value.provider.id,
        merchant_id: null,
        label:       cForm.value.label,
        external_id: cForm.value.external_id || null,
        credentials: parsed,
      });
      toast(t('gateway.credentials.created'), 'success');
    }
    cForm.value.show = false;
    await Promise.all([reloadCreds(), loadProviders()]);
  } catch (e) { cForm.value.error = e.message; }
  finally { saving.value = false; }
}
async function deactivateCred(c) {
  if (!confirm(t('gateway.credentials.deactivateConfirm', { label: c.label }))) return;
  try {
    await adminApi.deleteGatewayCredential(c.id);
    toast(t('gateway.credentials.deactivated'), 'success');
    await Promise.all([reloadCreds(), loadProviders()]);
  } catch (e) { toast(e.message, 'error'); }
}

// ── Bindings (scoped to bindModal.provider; currency hidden, always PHP) ──
async function openBindList(p) {
  bindModal.value = { show: true, provider: p };
  await reloadBindings();
}
async function reloadBindings() {
  if (!bindModal.value.provider) return;
  loadingList.value = true;
  try { bindings.value = await adminApi.getGatewayBindings({ provider_id: bindModal.value.provider.id }); }
  catch (e) { toast(e.message, 'error'); }
  finally { loadingList.value = false; }
}

const bForm = ref({ show: false, id: null, merchant_id: '', channel_type: 'payout', priority: 10, min_amount: '', max_amount: '', currency: 'PHP', status: 'inactive', notes: '', error: '' });
function openBindingCreate() {
  Object.assign(bForm.value, { show: true, id: null, merchant_id: '', channel_type: 'payout', priority: 10, min_amount: '', max_amount: '', currency: 'PHP', status: 'inactive', notes: '', error: '' });
}
function openBindingEdit(b) {
  Object.assign(bForm.value, { show: true, id: b.id, priority: b.priority, min_amount: b.min_amount ?? '', max_amount: b.max_amount ?? '', currency: b.currency || 'PHP', status: b.status, notes: b.notes || '', error: '' });
}
async function saveBinding() {
  saving.value = true;
  bForm.value.error = '';
  try {
    const body = {
      priority:   Number(bForm.value.priority),
      min_amount: bForm.value.min_amount !== '' ? Number(bForm.value.min_amount) : null,
      max_amount: bForm.value.max_amount !== '' ? Number(bForm.value.max_amount) : null,
      currency:   bForm.value.currency || 'PHP',
      status:     bForm.value.status,
      notes:      bForm.value.notes,
    };
    if (bForm.value.id) {
      await adminApi.updateGatewayBinding(bForm.value.id, body);
      toast(t('gateway.bindings.updated'), 'success');
    } else {
      if (!bForm.value.merchant_id) throw new Error(t('gateway.bindings.requiredFields'));
      Object.assign(body, { merchant_id: Number(bForm.value.merchant_id), provider_id: bindModal.value.provider.id, channel_type: bForm.value.channel_type });
      await adminApi.createGatewayBinding(body);
      toast(t('gateway.bindings.created'), 'success');
    }
    bForm.value.show = false;
    await Promise.all([reloadBindings(), loadProviders()]);
  } catch (e) { bForm.value.error = e.message; }
  finally { saving.value = false; }
}
async function removeBinding(b) {
  if (!confirm(t('gateway.bindings.deleteConfirm', { merchant: b.merchant_name, provider: bindModal.value.provider?.name, channel: b.channel_type }))) return;
  try {
    await adminApi.deleteGatewayBinding(b.id);
    toast(t('gateway.bindings.deleted'), 'success');
    await Promise.all([reloadBindings(), loadProviders()]);
  } catch (e) { toast(e.message, 'error'); }
}

// ── Fees (渠道成本费率; scoped to feeModal.provider; currency hidden, always PHP) ──
async function openFeeList(p) {
  feeModal.value = { show: true, provider: p };
  await reloadFees();
}
async function reloadFees() {
  if (!feeModal.value.provider) return;
  loadingList.value = true;
  try { fees.value = await adminApi.getFeeRules({ provider_id: feeModal.value.provider.id }); }
  catch (e) { toast(e.message, 'error'); }
  finally { loadingList.value = false; }
}

const fForm = ref({ show: false, id: null, channel_type: 'payout', payment_method: '', fee_type: 'percent', fixed_fee: 0, percent_pct: 0, min_fee: '', max_fee: '', currency: 'PHP', error: '' });
function openFeeCreate() {
  Object.assign(fForm.value, { show: true, id: null, channel_type: 'payout', payment_method: '', fee_type: 'percent', fixed_fee: 0, percent_pct: 0, min_fee: '', max_fee: '', currency: 'PHP', error: '' });
}
function openFeeEdit(f) {
  Object.assign(fForm.value, {
    show: true, id: f.id, channel_type: f.channel_type, payment_method: f.payment_method || '',
    fee_type: f.fee_type, fixed_fee: Number(f.fixed_fee), percent_pct: Number(f.percent_fee) * 100,
    min_fee: f.min_fee ?? '', max_fee: f.max_fee ?? '', currency: f.currency || 'PHP', error: '',
  });
}
async function saveFee() {
  saving.value = true;
  fForm.value.error = '';
  try {
    const body = {
      fee_type:       fForm.value.fee_type,
      fixed_fee:      Number(fForm.value.fixed_fee),
      percent_fee:    Number(fForm.value.percent_pct) / 100,
      min_fee:        fForm.value.min_fee !== '' ? Number(fForm.value.min_fee) : null,
      max_fee:        fForm.value.max_fee !== '' ? Number(fForm.value.max_fee) : null,
      currency:       fForm.value.currency || 'PHP',
      payment_method: fForm.value.payment_method || null,
    };
    if (fForm.value.id) {
      await adminApi.updateFeeRule(fForm.value.id, body);
      toast(t('gateway.fees.updated'), 'success');
    } else {
      Object.assign(body, { provider_id: feeModal.value.provider.id, channel_type: fForm.value.channel_type });
      await adminApi.createFeeRule(body);
      toast(t('gateway.fees.created'), 'success');
    }
    fForm.value.show = false;
    await Promise.all([reloadFees(), loadProviders()]);
  } catch (e) { fForm.value.error = e.message; }
  finally { saving.value = false; }
}
async function toggleFeeEnabled(f) {
  try { await adminApi.updateFeeRule(f.id, { enabled: f.enabled ? 0 : 1 }); await reloadFees(); }
  catch (e) { toast(e.message, 'error'); }
}
async function removeFee(f) {
  if (!confirm(t('gateway.fees.deleteConfirm'))) return;
  try {
    await adminApi.deleteFeeRule(f.id);
    toast(t('gateway.fees.deleted'), 'success');
    await Promise.all([reloadFees(), loadProviders()]);
  } catch (e) { toast(e.message, 'error'); }
}

// ── Channel balance (lazy, on refresh click; reuses per-provider balance APIs) ──
function extractBalance(code, raw) {
  if (code === 'pgpay') {
    const d = raw?.data ?? raw;
    const item = Array.isArray(d) ? d[0] : d;
    const v = item?.available ?? item?.balance ?? item?.availableBalance;
    return v != null ? `₱ ${v}` : null;
  }
  if (code === 'ezpay' || code === 'gpo') {
    const v = raw?.balance?.balance;                   // ping 返回 {balance:{balance,currency}}
    return v != null ? `₱ ${v}` : null;
  }
  const v = raw?.balance ?? raw?.data?.balance;        // beidou / galaxy
  return v != null ? `₱ ${v}` : null;
}
function nowHms() {
  const d = new Date();
  const p2 = (n) => String(n).padStart(2, '0');
  return `${p2(d.getHours())}:${p2(d.getMinutes())}:${p2(d.getSeconds())}`;
}
async function refreshBalance(p) {
  const code = p.code;
  // keep the previous value visible while re-fetching
  balances.value = { ...balances.value, [p.id]: { ...balances.value[p.id], loading: true } };
  const set = (v) => { balances.value = { ...balances.value, [p.id]: { ...v, at: nowHms() } }; };
  try {
    // GPO 是内部虚拟渠道,无凭证:直接 ping 取「所有启用协议账号的总可用余额」。
    if (code === 'gpo') {
      const raw = await adminApi.gatewayTestPing({ provider_id: p.id });
      const text = extractBalance(code, raw);
      return set(text != null ? { text } : { error: t('gateway.channels.balanceUnsupported') });
    }
    const creds = await adminApi.getGatewayCredentials({ provider_id: p.id });
    const active = (creds || []).find(c => c.status === 'active');
    if (!active) return set({ error: t('gateway.channels.balanceNoCred') });
    let raw;
    if (code === 'pgpay')      raw = await adminApi.getPgpayBalance(active.id, '');
    else if (code === 'beidou') raw = await adminApi.getBeidouBalance(active.id);
    else if (code === 'galaxy') raw = await adminApi.getGalaxyBalance(active.id);
    else if (code === 'ezpay')  raw = await adminApi.gatewayTestPing({ provider_id: p.id });
    else return set({ error: t('gateway.channels.balanceUnsupported') });
    const text = extractBalance(code, raw);
    set(text != null ? { text } : { error: t('gateway.channels.balanceUnsupported') });
  } catch (e) {
    set({ error: (e?.message || 'error').slice(0, 30) });
  }
}

async function loadMerchants() {
  try {
    const data = await adminApi.merchants({ page: 1, page_size: 500 });
    merchantList.value = data.list || [];
  } catch { /* non-fatal: dropdown just stays empty */ }
}

onMounted(() => { loadProviders(); loadMerchants(); });
</script>

<style scoped>
.cc-code { font-size: 12px; background: #f1f5f9; padding: 1px 5px; border-radius: 3px; color: #334155; }

.cc-pill {
  font-size: 12px; padding: 3px 9px; border: 1px solid #cbd5e1; background: #f8fafc;
  border-radius: 6px; cursor: pointer; color: #334155;
}
.cc-pill:hover { background: #eef2f7; border-color: #94a3b8; }
.cc-pill b { color: #2563eb; margin-left: 2px; }
.cc-icon {
  font-size: 13px; border: 1px solid #cbd5e1; background: #fff; border-radius: 5px;
  cursor: pointer; color: #475569; line-height: 1;
}
.cc-icon:hover { background: #f1f5f9; }
.cc-icon:disabled { opacity: 0.5; cursor: default; }
.spin { animation: cc-spin 0.8s linear infinite; }
@keyframes cc-spin { to { transform: rotate(360deg); } }

.list-head { display: flex; align-items: center; justify-content: space-between; gap: 12px; margin-bottom: 14px; }
.modal-x { background: none; border: none; font-size: 16px; color: #94a3b8; cursor: pointer; padding: 0 4px; }
.modal-x:hover { color: #475569; }

.tab-toolbar { display: flex; align-items: center; gap: 12px; margin-bottom: 10px; flex-wrap: wrap; }
.warn-pill { background: #fff7ed; border: 1px solid #fed7aa; border-radius: 6px; padding: 4px 10px; font-size: 12px; color: #92400e; }

.adv-toggle {
  align-self: flex-start; background: none; border: none; color: #2563eb;
  font-size: 12px; cursor: pointer; padding: 0;
}
</style>
