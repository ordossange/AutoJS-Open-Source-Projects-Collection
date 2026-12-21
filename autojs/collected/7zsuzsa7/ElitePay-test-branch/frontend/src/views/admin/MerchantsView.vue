<template>
  <div class="stack">

    <!-- ══ Stats ══ -->
    <div class="stat-cards">
      <div class="stat-card"><div class="stat-value">{{ total }}</div><div class="stat-label">{{ $t('merchants.total') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#16a34a">{{ list.filter(m=>m.status==='active').length }}</div><div class="stat-label">{{ $t('merchants.active') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#64748b">{{ list.filter(m=>m.status==='disabled').length }}</div><div class="stat-label">{{ $t('merchants.disabled') }}</div></div>
    </div>

    <!-- ══ Toolbar ══ -->
    <div class="panel table-toolbar">
      <button class="primary" @click="openCreate">{{ $t('merchants.createMerchant') }}</button>
      <button @click="load">{{ $t('common.refresh') }}</button>
      <select v-model="filters.status" style="max-width:140px" @change="search">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option value="active">{{ $t('common.active') }}</option>
        <option value="disabled">{{ $t('common.disabled') }}</option>
      </select>
      <input v-model.trim="filters.keyword" :placeholder="$t('merchants.codeOrName')" style="max-width:180px" @keyup.enter="search" />
      <button @click="search">{{ $t('common.search') }}</button>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('merchants.code') }}</th>
            <th>{{ $t('merchants.name') }}</th>
            <th>{{ $t('merchants.services') }}</th>
            <th>{{ $t('merchants.feeRules.colDeposit') }}</th>
            <th>{{ $t('merchants.feeRules.colPayout') }}</th>
            <th>{{ $t('merchants.topupFeeRate') }}</th>
            <th>{{ $t('merchants.balance') }}</th>
            <th>{{ $t('merchants.agent') }}</th>
            <th>{{ $t('merchants.environment') }}</th>
            <th>{{ $t('common.enabled') }}</th>
            <th>{{ $t('merchants.created') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length">
            <td colspan="11" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('merchants.noMerchantsFound') }}</td>
          </tr>
          <tr v-for="m in list" :key="m.id">
            <td><code style="font-size:12px">{{ m.merchant_code }}</code></td>
            <td style="font-weight:500">{{ m.merchant_name }}</td>
            <td>
              <div style="display:flex;gap:4px;flex-wrap:wrap">
                <span v-if="m.deposit_enabled" style="display:inline-block;padding:1px 6px;border-radius:10px;font-size:11px;font-weight:600;background:#dcfce7;color:#166534">{{ $t('merchants.depositService') }}</span>
                <span v-if="m.payout_enabled" style="display:inline-block;padding:1px 6px;border-radius:10px;font-size:11px;font-weight:600;background:#dbeafe;color:#1e40af">{{ $t('merchants.payoutService') }}</span>
                <span v-if="!m.deposit_enabled && !m.payout_enabled" style="color:#94a3b8;font-size:12px">—</span>
              </div>
            </td>
            <!-- 费率代收 -->
            <td style="font-size:12px;color:#166534">
              <template v-if="feeRulesByMerchant[m.id]?.deposit?.length">
                <div v-for="r in feeRulesByMerchant[m.id].deposit" :key="r.id">
                  {{ r.payment_method || $t('merchants.feeRules.allMethods') }}: {{ fmtFeeRule(r) }}
                </div>
              </template>
              <span v-else style="color:#94a3b8">—</span>
            </td>
            <!-- 费率代付 -->
            <td style="font-size:12px;color:#1e40af">
              <template v-if="feeRulesByMerchant[m.id]?.payout?.length">
                <div v-for="r in feeRulesByMerchant[m.id].payout" :key="r.id">
                  {{ r.payment_method || $t('merchants.feeRules.allMethods') }}: {{ fmtFeeRule(r) }}
                </div>
              </template>
              <span v-else style="color:#94a3b8">—</span>
            </td>
            <!-- 费率内充 / GPO代收 -->
            <td style="font-size:12px;color:#0f766e;font-weight:600">
              <div>{{ $t('merchants.topupShort') }}: {{ Number(m.topup_fee_rate) > 0 ? (Number(m.topup_fee_rate) * 100).toFixed(2) + '%' : '—' }}</div>
              <div style="color:#7c3aed">{{ $t('merchants.depositShort') }}: {{ Number(m.deposit_fee_rate) > 0 ? (Number(m.deposit_fee_rate) * 100).toFixed(2) + '%' : '—' }}</div>
            </td>
            <td style="font-weight:600">{{ Number(m.available_balance).toFixed(2) }} {{ m.currency }}</td>
            <td>
              <span v-if="m.agent_name" style="display:inline-block;padding:2px 8px;border-radius:10px;font-size:11px;font-weight:600;background:#ede9fe;color:#6d28d9">{{ m.agent_name }}</span>
              <span v-else style="color:#94a3b8;font-size:12px">—</span>
            </td>
            <td>
              <button
                style="font-size:11px;font-weight:600;padding:2px 10px;border-radius:10px;border:1px solid;cursor:pointer"
                :style="m.environment === 'sandbox'
                  ? 'background:#fef3c7;color:#92400e;border-color:#fcd34d'
                  : 'background:#dcfce7;color:#166534;border-color:#86efac'"
                :title="$t('merchants.envToggleTip')"
                @click="toggleEnvironment(m)"
              >{{ m.environment === 'sandbox' ? $t('merchants.envSandbox') : $t('merchants.envLive') }}</button>
            </td>
            <td>
              <div style="display:flex;align-items:center;gap:6px;white-space:nowrap">
                <span style="font-size:12px;color:#94a3b8">{{ $t('common.off') }}</span>
                <label class="toggle-switch">
                  <input type="checkbox" :checked="m.status === 'active'" @change="toggleStatus(m)" />
                  <span class="toggle-slider"></span>
                </label>
                <span style="font-size:12px;color:#16a34a">{{ $t('common.on') }}</span>
              </div>
            </td>
            <td style="font-size:12px;color:#64748b">{{ fmtDate(m.created_at) }}</td>
            <td>
              <div class="row-actions">
                <button style="font-size:12px;padding:3px 8px" @click="openDetail(m.id)">{{ $t('common.detail') }}</button>
                <button style="font-size:12px;padding:3px 8px" @click="openEdit(m)">{{ $t('common.edit') }}</button>
                <button style="font-size:12px;padding:3px 8px" @click="openFeeRules(m)">{{ $t('merchants.feeRules.btn') }}</button>
                <button style="font-size:12px;padding:3px 8px" @click="openChannels(m)">{{ $t('merchants.channels.btn') }}</button>
                <button style="font-size:12px;padding:3px 8px" @click="openSettlement(m)">{{ $t('merchants.settlement.btn') }}</button>
                <button style="font-size:12px;padding:3px 8px" @click="openAdjust(m)">{{ $t('merchants.adjust.btn') }}</button>
                <button style="font-size:12px;padding:3px 8px" @click="doResetApiSecret(m)">{{ $t('merchants.resetSecret') }}</button>
                <button style="font-size:12px;padding:3px 8px" @click="copyLoginUrl(m)">🔗 {{ $t('merchants.loginLink') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Pagination -->
    <div class="panel">
      <div class="pagination">
        <span style="color:#64748b;font-size:13px">{{ $t('common.total') }}: {{ total }}</span>
        <select v-model.number="pageSize" @change="search">
          <option v-for="n in [20, 50, 100, 200]" :key="n" :value="n">{{ n }} {{ $t('common.perPage') }}</option>
        </select>
        <button :disabled="page <= 1" @click="goPage(page - 1)">‹ {{ $t('common.prev') }}</button>
        <span style="font-size:13px">{{ page }} / {{ totalPages }}</span>
        <button :disabled="page >= totalPages" @click="goPage(page + 1)">{{ $t('common.next') }} ›</button>
      </div>
    </div>

  </div>

  <!-- ══ Create Modal ══ -->
  <div v-if="showCreate" class="modal-overlay" @click.self="showCreate = false">
    <div class="modal" style="width:min(560px,92vw)">
      <h3>{{ $t('merchants.createTitle') }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px;margin-top:14px">

        <label style="grid-column:1/-1">{{ $t('merchants.merchantName') }} <span style="color:#dc2626">*</span>
          <input v-model.trim="newM.merchant_name" />
        </label>
        <div style="grid-column:1/-1;font-size:12px;color:#64748b">
          {{ $t('merchants.merchantCodeAutoGenerated') }}
        </div>

        <!-- Services toggles -->
        <div style="grid-column:1/-1;border-top:1px solid #e2e8f0;padding-top:10px;font-weight:600;font-size:13px">
          {{ $t('merchants.services') }}
        </div>
        <label style="display:flex;align-items:center;gap:10px;cursor:pointer">
          <input type="checkbox" v-model="newM.deposit_enabled" style="width:auto;margin:0" />
          <span>{{ $t('merchants.depositEnabled') }}</span>
        </label>
        <label style="display:flex;align-items:center;gap:10px;cursor:pointer">
          <input type="checkbox" v-model="newM.payout_enabled" style="width:auto;margin:0" />
          <span>{{ $t('merchants.payoutEnabled') }}</span>
        </label>

        <label>{{ $t('common.currency') }}<input v-model.trim="newM.currency" /></label>
        <label>{{ $t('merchants.notifyUrl') }}<input v-model.trim="newM.notify_url" placeholder="https://…" /></label>
        <label>{{ $t('merchants.payinNotifyUrl') }}<input v-model.trim="newM.payin_notify_url" /></label>
        <label>{{ $t('merchants.payoutNotifyUrl') }}<input v-model.trim="newM.payout_notify_url" /></label>
        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="showCreate = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="creating" @click="doCreate">{{ $t('common.create') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- ══ API Key Modal (shown after create / secret reset) ══ -->
  <div v-if="createdKeys" class="modal-overlay">
    <div class="modal" style="width:min(480px,92vw)">
      <h3>{{ createdKeys.title || $t('merchants.apiCredentials') }}</h3>
        <div style="background:#fff7ed;border:1px solid #fed7aa;border-radius:6px;padding:14px;margin-top:14px;font-size:13px">
        <div style="color:#dc2626;font-weight:600;margin-bottom:10px">{{ $t('merchants.apiCredentialsSaved') }}</div>
        <div v-if="createdKeys.merchant_code" style="margin-bottom:8px">
          <span style="color:#64748b">{{ $t('merchants.merchantCode') }}:</span><br/>
          <code style="word-break:break-all;font-size:12px">{{ createdKeys.merchant_code }}</code>
        </div>
        <div v-if="createdKeys.api_key" style="margin-bottom:8px">
          <span style="color:#64748b">{{ $t('merchants.apiKey') }}:</span><br/>
          <code style="word-break:break-all;font-size:12px">{{ createdKeys.api_key }}</code>
        </div>
        <div>
          <span style="color:#64748b">{{ $t('merchants.apiSecret') }}:</span><br/>
          <code style="word-break:break-all;font-size:12px">{{ createdKeys.api_secret }}</code>
        </div>
      </div>
      <div class="modal-footer">
        <button class="primary" @click="createdKeys = null">{{ $t('common.done') }}</button>
      </div>
    </div>
  </div>

  <!-- ══ Reset Password Modal ══ -->
  <div v-if="resetPwdModal.open" class="modal-overlay" @click.self="resetPwdModal.open = false">
    <div class="modal" style="width:min(420px,92vw)">
      <h3>{{ $t('merchants.resetPwd') }} ({{ resetPwdModal.username }})</h3>
      <div style="margin-top:14px">
        <label style="display:block;margin-bottom:12px">
          <span>{{ $t('merchants.newPasswordPrompt', { username: resetPwdModal.username }) }}</span>
          <input
            v-model="resetPwdModal.newPassword"
            type="password"
            placeholder="请输入新密码（至少8位）"
            style="width:100%;margin-top:6px;padding:8px 10px;border:1px solid #cbd5e1;border-radius:6px;font-size:14px"
          />
        </label>
      </div>
      <div class="modal-footer" style="margin-top:16px;display:flex;justify-content:flex-end;gap:8px">
        <button @click="resetPwdModal.open = false">{{ $t('common.cancel') }}</button>
        <LoadingButton class="primary" :loading="resetPwdModal.submitting" @click="doSubmitResetPwd">{{ $t('common.confirm') }}</LoadingButton>
      </div>
    </div>
  </div>

  <!-- ══ Edit Modal ══ -->
  <div v-if="editForm.id" class="modal-overlay" @click.self="editForm.id = null">
    <div class="modal" style="width:min(600px,92vw);max-height:90vh;overflow-y:auto">
      <h3>{{ $t('merchants.editMerchant', { name: editForm.merchant_name }) }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px;margin-top:14px">

        <!-- Basic -->
        <label style="grid-column:1/-1">{{ $t('merchants.merchantCode') }}<input v-model.trim="editForm.merchant_code" readonly style="background:#f8fafc;color:#475569" /></label>
        <label style="grid-column:1/-1">{{ $t('merchants.merchantName') }}<input v-model.trim="editForm.merchant_name" /></label>

        <!-- Services -->
        <div style="grid-column:1/-1;border-top:1px solid #e2e8f0;padding-top:10px;font-weight:600;font-size:13px">{{ $t('merchants.services') }}</div>
        <label style="display:flex;align-items:center;gap:10px;cursor:pointer">
          <input type="checkbox" v-model="editForm.deposit_enabled" style="width:auto;margin:0" />
          <span>{{ $t('merchants.depositEnabled') }}</span>
        </label>
        <label style="display:flex;align-items:center;gap:10px;cursor:pointer">
          <input type="checkbox" v-model="editForm.payout_enabled" style="width:auto;margin:0" />
          <span>{{ $t('merchants.payoutEnabled') }}</span>
        </label>

        <label>{{ $t('merchants.topupFeeRate') }}
          <input v-model.number="editForm.topup_fee_rate_pct" type="number" step="0.01" min="0" placeholder="0" />
          <small style="color:#94a3b8">{{ $t('merchants.topupFeeRateHint') }}</small>
        </label>
        <label>{{ $t('merchants.depositFeeRate') }}
          <input v-model.number="editForm.deposit_fee_rate_pct" type="number" step="0.01" min="0" placeholder="0" />
          <small style="color:#94a3b8">{{ $t('merchants.depositFeeRateHint') }}</small>
        </label>
        <label>{{ $t('merchants.depositMinAmount') }}
          <input v-model="editForm.deposit_min_amount" type="number" step="1" min="0" :placeholder="$t('merchants.depositLimitPh')" />
        </label>
        <label>{{ $t('merchants.depositMaxAmount') }}
          <input v-model="editForm.deposit_max_amount" type="number" step="1" min="0" :placeholder="$t('merchants.depositLimitPh')" />
        </label>
        <label>{{ $t('merchants.depositFeeMode') }}
          <select v-model="editForm.deposit_fee_mode">
            <option value="both">{{ $t('merchants.depositModeBoth') }}</option>
            <option value="full_credit">{{ $t('merchants.depositModeFullOnly') }}</option>
            <option value="fit_balance">{{ $t('merchants.depositModeFitOnly') }}</option>
          </select>
        </label>
        <label v-if="editForm.deposit_fee_mode === 'both'">{{ $t('merchants.depositDefaultMode') }}
          <select v-model="editForm.deposit_default_mode">
            <option value="">{{ $t('merchants.depositDefaultNone') }}</option>
            <option value="full_credit">{{ $t('merchants.depositModeFull') }}</option>
            <option value="fit_balance">{{ $t('merchants.depositModeFit') }}</option>
          </select>
        </label>
        <label>{{ $t('merchants.notifyUrl') }}<input v-model.trim="editForm.notify_url" placeholder="https://…" /></label>
        <label>{{ $t('merchants.payinNotifyUrl') }}<input v-model.trim="editForm.payin_notify_url" /></label>
        <label>{{ $t('merchants.payoutNotifyUrl') }}<input v-model.trim="editForm.payout_notify_url" /></label>
        <label style="grid-column:1/-1">{{ $t('merchants.tgGroup') }}
          <input v-model.trim="editForm.tg_group" :placeholder="$t('merchants.tgGroupHint')" />
        </label>
        <label style="grid-column:1/-1">{{ $t('common.remark') }}<input v-model.trim="editForm.remark" /></label>

        <!-- USDT -->
        <div style="grid-column:1/-1;border-top:1px solid #e2e8f0;padding-top:10px;font-weight:600;font-size:13px">USDT</div>
        <label style="grid-column:1/-1">{{ $t('merchants.usdtAddress') }}
          <span style="font-size:11px;color:#64748b;font-weight:400"> — {{ $t('merchants.usdtAddressHint') }}</span>
          <input v-model.trim="editForm.usdt_address" :placeholder="$t('merchants.usdtAddress')" style="font-family:monospace;font-size:12px" />
        </label>

        <!-- Payout API IP whitelist -->
        <div style="grid-column:1/-1;border-top:1px solid #e2e8f0;padding-top:10px;font-weight:600;font-size:13px">{{ $t('merchants.payoutIpWhitelist') }}</div>
        <label style="grid-column:1/-1">
          <span style="font-size:11px;color:#64748b;font-weight:400">{{ $t('merchants.payoutIpWhitelistHint') }}</span>
          <textarea v-model.trim="editForm.ip_whitelist" rows="2" style="font-family:monospace;font-size:12px" />
        </label>

        <!-- Login security -->
        <div style="grid-column:1/-1;border-top:1px solid #e2e8f0;padding-top:10px;font-weight:600;font-size:13px">{{ $t('merchants.loginSecurity') }}</div>
        <label style="grid-column:1/-1;display:flex;align-items:center;gap:10px;cursor:pointer">
          <input type="checkbox" v-model="editForm.login_ip_restriction" style="width:auto;margin:0" />
          {{ $t('merchants.loginIpRestriction') }}
        </label>
        <label v-if="editForm.login_ip_restriction" style="grid-column:1/-1">
          {{ $t('merchants.loginIpWhitelist') }}
          <span style="font-size:11px;color:#64748b;font-weight:400"> — {{ $t('merchants.loginIpWhitelistHint') }}</span>
          <textarea v-model.trim="editForm.login_ip_whitelist" rows="2" style="font-family:monospace;font-size:12px" />
        </label>

        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="editForm.id = null">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="saving" @click="doEdit">{{ $t('common.save') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <div v-if="false">
  </div>

  <!-- ══ 费率规则 Modal ══ -->
  <div v-if="feeTarget" class="modal-overlay" @click.self="feeTarget = null">
    <div class="modal" style="width:min(820px,96vw);max-height:90vh;overflow-y:auto">
      <div style="display:flex;align-items:center;justify-content:space-between;margin-bottom:14px">
        <h3>{{ feeTarget.merchant_name }} — {{ $t('merchants.feeRules.title') }}</h3>
        <button class="primary" style="font-size:13px;padding:5px 14px" @click="openFeeCreate">{{ $t('merchants.feeRules.addRule') }}</button>
      </div>

      <table style="font-size:12px;width:100%;border-collapse:collapse">
        <thead>
          <tr style="background:#f8fafc">
            <th style="padding:7px 10px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('merchants.feeRules.colDirection') }}</th>
            <th style="padding:7px 10px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('merchants.feeRules.colMethod') }}</th>
            <th style="padding:7px 10px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('merchants.feeRules.colAmountBand') }}</th>
            <th style="padding:7px 10px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('merchants.feeRules.colType') }}</th>
            <th style="padding:7px 10px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('merchants.feeRules.colPercent') }}</th>
            <th style="padding:7px 10px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('merchants.feeRules.colFixed') }}</th>
            <th style="padding:7px 10px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('merchants.feeRules.colMinMax') }}</th>
            <th style="padding:7px 10px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('merchants.feeRules.colPriority') }}</th>
            <th style="padding:7px 10px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('common.status') }}</th>
            <th style="padding:7px 10px;border-bottom:1px solid #e2e8f0"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="feeLoading">
            <td colspan="10" style="text-align:center;padding:24px;color:#94a3b8">{{ $t('common.loading') }}</td>
          </tr>
          <tr v-else-if="!feeRules.length">
            <td colspan="10" style="text-align:center;padding:24px;color:#94a3b8">{{ $t('merchants.feeRules.noRulesHint') }}</td>
          </tr>
          <tr v-for="r in feeRules" :key="r.id" style="border-bottom:1px solid #f1f5f9">
            <td style="padding:7px 10px">
              <span v-if="r.channel_type==='deposit'" style="display:inline-block;padding:1px 7px;border-radius:10px;font-size:11px;font-weight:600;background:#dcfce7;color:#166534">{{ $t('merchants.feeRules.tagDeposit') }}</span>
              <span v-else-if="r.channel_type==='topup'" style="display:inline-block;padding:1px 7px;border-radius:10px;font-size:11px;font-weight:600;background:#fef3c7;color:#92400e">{{ $t('merchants.feeRules.tagTopup') }}</span>
              <span v-else style="display:inline-block;padding:1px 7px;border-radius:10px;font-size:11px;font-weight:600;background:#dbeafe;color:#1e40af">{{ $t('merchants.feeRules.tagPayout') }}</span>
            </td>
            <td style="padding:7px 10px;font-weight:500">{{ r.payment_method || $t('merchants.feeRules.allMethods') }}</td>
            <td style="padding:7px 10px;color:#64748b">
              <span v-if="r.min_amount || r.max_amount">{{ r.min_amount ?? '0' }} ~ {{ r.max_amount ?? '∞' }}</span>
              <span v-else>—</span>
            </td>
            <td style="padding:7px 10px">
              <span v-if="r.fee_type==='percent'" style="display:inline-block;padding:1px 7px;border-radius:10px;font-size:11px;background:#fef9c3;color:#713f12">{{ $t('merchants.feeRules.tagPercent') }}</span>
              <span v-else-if="r.fee_type==='fixed'" style="display:inline-block;padding:1px 7px;border-radius:10px;font-size:11px;background:#f3e8ff;color:#6b21a8">{{ $t('merchants.feeRules.tagFixed') }}</span>
              <span v-else style="display:inline-block;padding:1px 7px;border-radius:10px;font-size:11px;background:#fce7f3;color:#9d174d">{{ $t('merchants.feeRules.tagMixed') }}</span>
            </td>
            <td style="padding:7px 10px">{{ Number(r.percent_fee) > 0 ? (Number(r.percent_fee)*100).toFixed(3) + '%' : '—' }}</td>
            <td style="padding:7px 10px">{{ Number(r.fixed_fee) > 0 ? Number(r.fixed_fee).toFixed(2) : '—' }}</td>
            <td style="padding:7px 10px;color:#64748b">{{ r.min_fee != null ? r.min_fee : '—' }} / {{ r.max_fee != null ? r.max_fee : '—' }}</td>
            <td style="padding:7px 10px">{{ r.priority }}</td>
            <td style="padding:7px 10px">
              <span :style="r.enabled ? {color:'#16a34a',fontWeight:'600'} : {color:'#94a3b8'}">{{ r.enabled ? $t('merchants.feeRules.on') : $t('merchants.feeRules.off') }}</span>
            </td>
            <td style="padding:7px 10px">
              <div class="row-actions">
                <button style="font-size:11px;padding:2px 6px" @click="openFeeEdit(r)">{{ $t('common.edit') }}</button>
                <button style="font-size:11px;padding:2px 6px;color:#dc2626" @click="doDeleteFeeRule(r)">{{ $t('common.delete') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>

      <div style="margin-top:12px;padding:10px 12px;background:#f8fafc;border-radius:6px;font-size:12px;color:#64748b">
        {{ $t('merchants.feeRules.matchOrderHint') }}
      </div>

      <div class="modal-footer">
        <button @click="feeTarget = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- ══ 费率规则 新增/编辑 Sub-Modal ══ -->
  <div v-if="feeForm.open" class="modal-overlay" @click.self="feeForm.open = false">
    <div class="modal" style="width:min(520px,92vw)">
      <h3>{{ feeForm.id ? $t('merchants.feeRules.editTitle') : $t('merchants.feeRules.addTitle') }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px;margin-top:14px">

        <label>{{ $t('merchants.feeRules.colDirection') }} <span style="color:#dc2626">*</span>
          <!-- 内充费率是「一条百分比」,在编辑商户弹窗里设(calcFee 读 gateway_merchants.topup_fee_rate);
               费率规则只管代收/代付的按方式/金额段规则,故此处不提供内充选项。 -->
          <select v-model="feeForm.channel_type">
            <option value="deposit">{{ $t('merchants.feeRules.optDeposit') }}</option>
            <option value="payout">{{ $t('merchants.feeRules.optPayout') }}</option>
          </select>
        </label>
        <label>{{ $t('merchants.feeRules.fieldMethodOptional') }}
          <select v-model="feeForm.payment_method">
            <option value="">{{ $t('merchants.feeRules.allMethods') }}</option>
            <option value="GCASH">GCASH</option>
            <option value="MAYA">MAYA</option>
            <option value="BANK">BANK</option>
            <option value="INSTAPAY">INSTAPAY</option>
            <option value="PESONET">PESONET</option>
          </select>
        </label>

        <label>{{ $t('merchants.feeRules.fieldMinAmount') }}
          <input v-model.number="feeForm.min_amount" type="number" step="0.01" min="0" :placeholder="$t('merchants.feeRules.phOptionalNoLimit')" />
        </label>
        <label>{{ $t('merchants.feeRules.fieldMaxAmount') }}
          <input v-model.number="feeForm.max_amount" type="number" step="0.01" min="0" :placeholder="$t('merchants.feeRules.phOptionalNoLimit')" />
        </label>

        <label style="grid-column:1/-1">{{ $t('merchants.feeRules.fieldFeeType') }} <span style="color:#dc2626">*</span>
          <select v-model="feeForm.fee_type">
            <option value="percent">{{ $t('merchants.feeRules.feeTypePercent') }}</option>
            <option value="fixed">{{ $t('merchants.feeRules.feeTypeFixed') }}</option>
            <option value="mixed">{{ $t('merchants.feeRules.feeTypeMixed') }}</option>
          </select>
        </label>

        <label v-if="feeForm.fee_type !== 'fixed'">{{ $t('merchants.feeRules.fieldPercentRate') }}
          <div class="pct-input">
            <input v-model.number="feeForm.percent_fee_pct" type="number" step="0.001" min="0" max="100" placeholder="0.000" />
            <span>%</span>
          </div>
        </label>
        <label v-if="feeForm.fee_type !== 'percent'">{{ $t('merchants.feeRules.fieldFixedFee') }}
          <input v-model.number="feeForm.fixed_fee" type="number" step="0.01" min="0" placeholder="0.00" />
        </label>

        <label>{{ $t('merchants.feeRules.fieldMinFee') }}
          <input v-model.number="feeForm.min_fee" type="number" step="0.01" min="0" :placeholder="$t('common.optional')" />
        </label>
        <label>{{ $t('merchants.feeRules.fieldMaxFee') }}
          <input v-model.number="feeForm.max_fee" type="number" step="0.01" min="0" :placeholder="$t('common.optional')" />
        </label>

        <label>{{ $t('merchants.feeRules.fieldPriorityHint') }}
          <input v-model.number="feeForm.priority" type="number" placeholder="0" />
        </label>
        <label style="display:flex;align-items:center;gap:10px;padding-top:20px;cursor:pointer">
          <input type="checkbox" v-model="feeForm.enabled" style="width:auto;margin:0" />
          <span>{{ $t('merchants.feeRules.fieldEnabled') }}</span>
        </label>

        <label style="grid-column:1/-1">{{ $t('merchants.feeRules.fieldNotes') }}
          <input v-model.trim="feeForm.notes" :placeholder="$t('common.optional')" />
        </label>

        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="feeForm.open = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="feeSaving" @click="saveFeeRule">{{ $t('common.save') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- ══ 商户通道开关 Modal ══ -->
  <div v-if="chTarget" class="modal-overlay" @click.self="chTarget = null">
    <div class="modal" style="width:min(560px,92vw)">
      <h3>{{ chTarget.merchant_name }} — {{ $t('merchants.channels.title') }}</h3>
      <p style="font-size:12px;color:#64748b;margin:4px 0 12px">{{ $t('merchants.channels.hint') }}</p>
      <div v-if="chLoading" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('common.loading') }}</div>
      <table v-else style="width:100%">
        <thead>
          <tr>
            <th style="text-align:left">{{ $t('merchants.channels.colChannel') }}</th>
            <th style="text-align:center">{{ $t('gateway.channelDeposit') }}</th>
            <th style="text-align:center">{{ $t('gateway.channelPayout') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="p in chProviders" :key="p.id">
            <td style="font-weight:500">{{ p.name }} <code style="font-size:11px">{{ p.code }}</code></td>
            <td v-for="ct in ['deposit','payout']" :key="ct" style="text-align:center">
              <label v-if="providerSupports(p, ct)" class="toggle-switch">
                <input type="checkbox" :checked="isChannelOn(p.id, ct)" :disabled="chBusy" @change="toggleChannel(p, ct)" />
                <span class="toggle-slider"></span>
              </label>
              <span v-else style="color:#cbd5e1">—</span>
            </td>
          </tr>
        </tbody>
      </table>
      <div class="modal-footer" style="padding:0;margin-top:16px">
        <button @click="chTarget = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- ══ 金额调整 Modal ══ -->
  <div v-if="adjTarget" class="modal-overlay" @click.self="adjTarget = null">
    <div class="modal" style="width:min(440px,92vw)">
      <h3>{{ adjTarget.merchant_name }} — {{ $t('merchants.adjust.title') }}</h3>
      <div style="font-size:13px;margin:8px 0">{{ $t('merchants.settlement.available') }}: <b style="font-family:monospace;color:#0f766e">{{ fmtMoney(adjTarget.available_balance) }}</b></div>
      <div style="display:grid;gap:10px;margin-top:6px">
        <label>{{ $t('merchants.adjust.direction') }}
          <select v-model="adjForm.direction">
            <option value="add">{{ $t('merchants.adjust.add') }}</option>
            <option value="deduct">{{ $t('merchants.adjust.deduct') }}</option>
          </select>
        </label>
        <label>{{ $t('merchants.adjust.amount') }} <span style="color:#dc2626">*</span>
          <input v-model.number="adjForm.amount" type="number" step="0.01" min="0" style="font-family:monospace" />
        </label>
        <label>{{ $t('merchants.adjust.remark') }} <span style="color:#dc2626">*</span>
          <input v-model.trim="adjForm.remark" :placeholder="$t('merchants.adjust.remarkPh')" />
        </label>
        <div v-if="adjForm.amount > 0" style="font-size:12px;color:#64748b">
          {{ $t('merchants.adjust.preview') }}:
          <b :style="{ color: adjForm.direction==='add' ? '#16a34a' : '#dc2626', fontFamily:'monospace' }">
            {{ adjForm.direction==='add' ? '+' : '−' }}{{ Number(adjForm.amount).toFixed(2) }}
          </b>
          → <b style="font-family:monospace">{{ fmtMoney(Number(adjTarget.available_balance) + (adjForm.direction==='add' ? 1 : -1) * Number(adjForm.amount)) }}</b>
        </div>
        <div class="modal-footer" style="padding:0">
          <button @click="adjTarget = null">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="adjSaving" @click="doAdjust">{{ $t('common.confirm') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- ══ 下发 (Settlement) Modal ══ -->
  <div v-if="stTarget" class="modal-overlay" @click.self="stTarget = null">
    <div class="modal" style="width:min(680px,94vw);max-height:90vh;overflow-y:auto">
      <h3>{{ stTarget.merchant_name }} — {{ $t('merchants.settlement.title') }}</h3>
      <div style="display:flex;gap:20px;margin:10px 0 4px;font-size:13px">
        <span>{{ $t('merchants.settlement.available') }}: <b style="font-family:monospace;color:#0f766e">{{ fmtMoney(stTarget.available_balance) }}</b></span>
        <span style="color:#64748b">{{ $t('merchants.settlement.frozen') }}: <b style="font-family:monospace">{{ fmtMoney(stTarget.frozen_balance) }}</b></span>
      </div>

      <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px;border:1px solid #e2e8f0;border-radius:8px;padding:12px;margin:10px 0">
        <label>{{ $t('merchants.settlement.amount') }} <span style="color:#dc2626">*</span>
          <input v-model.number="stForm.amount" type="number" step="0.01" min="0" style="font-family:monospace" />
        </label>
        <label>{{ $t('merchants.settlement.method') }}
          <input v-model.trim="stForm.settle_method" :placeholder="$t('merchants.settlement.methodPh')" />
        </label>
        <label style="grid-column:1/-1">{{ $t('merchants.settlement.account') }}
          <input v-model.trim="stForm.settle_account" :placeholder="$t('merchants.settlement.accountPh')" />
        </label>
        <label style="grid-column:1/-1">{{ $t('merchants.settlement.remark') }}
          <input v-model.trim="stForm.remark" :placeholder="$t('common.optional')" />
        </label>
        <div style="grid-column:1/-1;display:flex;justify-content:flex-end">
          <LoadingButton class="primary" :loading="stSaving" @click="createSettlement">{{ $t('merchants.settlement.create') }}</LoadingButton>
        </div>
      </div>

      <table style="width:100%;font-size:12px">
        <thead>
          <tr>
            <th>ID</th><th>{{ $t('merchants.settlement.amount') }}</th><th>{{ $t('common.status') }}</th>
            <th>{{ $t('merchants.settlement.account') }}</th><th>{{ $t('common.createdAt') }}</th><th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="stLoading"><td colspan="6" style="text-align:center;color:#94a3b8;padding:18px">{{ $t('common.loading') }}</td></tr>
          <tr v-else-if="!stList.length"><td colspan="6" style="text-align:center;color:#94a3b8;padding:18px">{{ $t('merchants.settlement.noData') }}</td></tr>
          <tr v-for="s in stList" :key="s.id">
            <td>{{ s.id }}</td>
            <td style="font-family:monospace;font-weight:600">{{ fmtMoney(s.amount) }}</td>
            <td><span class="status" :data-status="s.status==='paid'?'active':s.status==='cancelled'?'disabled':'running'">{{ $t('merchants.settlement.status_' + s.status) }}</span></td>
            <td style="font-size:11px;color:#64748b">{{ s.settle_account || '—' }}</td>
            <td style="font-size:11px;color:#64748b;font-family:monospace">{{ s.created_at?.slice(0,16) }}</td>
            <td>
              <div v-if="s.status==='pending'" class="row-actions">
                <button class="primary" style="font-size:11px;padding:2px 6px" @click="paySettlement(s)">{{ $t('merchants.settlement.pay') }}</button>
                <button class="danger" style="font-size:11px;padding:2px 6px" @click="cancelSettlement(s)">{{ $t('common.cancel') }}</button>
              </div>
              <span v-else style="color:#cbd5e1">—</span>
            </td>
          </tr>
        </tbody>
      </table>
      <div class="modal-footer" style="padding:0;margin-top:14px">
        <button @click="stTarget = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- ══ Detail Modal ══ -->
  <div v-if="detail" class="modal-overlay" @click.self="detail = null">
    <div class="modal" style="width:min(660px,92vw);max-height:90vh;overflow-y:auto">
      <h3>{{ detail.merchant_name }} <span style="font-size:13px;color:#64748b;font-weight:400">#{{ detail.id }}</span></h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;margin-top:14px;font-size:13px">

        <!-- Services -->
        <div>
          <span style="color:#64748b">{{ $t('merchants.services') }}</span>
          <div style="display:flex;gap:6px;margin-top:4px">
            <span :style="detail.deposit_enabled ? {display:'inline-block',padding:'2px 8px',borderRadius:'10px',fontSize:'12px',fontWeight:'600',background:'#dcfce7',color:'#166534'} : {display:'inline-block',padding:'2px 8px',borderRadius:'10px',fontSize:'12px',background:'#f1f5f9',color:'#94a3b8'}">
              {{ $t('merchants.depositService') }}{{ detail.deposit_enabled ? ' ✓' : ' ✗' }}
            </span>
            <span :style="detail.payout_enabled ? {display:'inline-block',padding:'2px 8px',borderRadius:'10px',fontSize:'12px',fontWeight:'600',background:'#dbeafe',color:'#1e40af'} : {display:'inline-block',padding:'2px 8px',borderRadius:'10px',fontSize:'12px',background:'#f1f5f9',color:'#94a3b8'}">
              {{ $t('merchants.payoutService') }}{{ detail.payout_enabled ? ' ✓' : ' ✗' }}
            </span>
          </div>
        </div>

        <!-- Balance -->
        <div>
          <span style="color:#64748b">{{ $t('merchants.balance_detail') }}</span>
          <div style="font-weight:600;font-size:15px;margin-top:4px">{{ Number(detail.available_balance).toFixed(2) }} {{ detail.currency }}</div>
        </div>
        <div>
          <span style="color:#64748b">{{ $t('merchants.frozen') }}</span>
          <div style="margin-top:4px">{{ Number(detail.frozen_balance).toFixed(2) }} {{ detail.currency }}</div>
        </div>

        <div style="grid-column:1/-1"><span style="color:#64748b">{{ $t('merchants.merchantCode') }}</span>
          <div><code style="font-size:11px;word-break:break-all">{{ detail.merchant_code }}</code></div>
        </div>
        <div style="grid-column:1/-1"><span style="color:#64748b">{{ $t('merchants.apiKey') }}</span>
          <div><code style="font-size:11px;word-break:break-all">{{ detail.api_key }}</code></div>
        </div>
        <div style="grid-column:1/-1"><span style="color:#64748b">{{ $t('merchants.notifyUrl') }}</span>
          <div style="font-size:12px;word-break:break-all">{{ detail.notify_url || '—' }}</div>
        </div>
        <div style="grid-column:1/-1"><span style="color:#64748b">{{ $t('merchants.tgGroup') }}</span>
          <div style="font-size:12px">{{ detail.tg_group || '—' }}</div>
        </div>
        <div style="grid-column:1/-1"><span style="color:#64748b">{{ $t('merchants.payoutIpWhitelist') }}</span>
          <div style="font-size:12px;font-family:monospace;word-break:break-all">{{ detail.ip_whitelist || '—' }}</div>
        </div>
        <div style="grid-column:1/-1"><span style="color:#64748b">{{ $t('merchants.usdtAddress') }}</span>
          <div style="font-size:12px;font-family:monospace;word-break:break-all">{{ detail.usdt_address || '—' }}</div>
        </div>
        <div style="grid-column:1/-1"><span style="color:#64748b">{{ $t('merchants.loginSecurity') }}</span>
          <div style="display:flex;gap:12px;align-items:center;font-size:12px">
            <span :style="detail.login_ip_restriction ? {color:'#16a34a'} : {color:'#94a3b8'}">
              {{ detail.login_ip_restriction ? $t('merchants.loginIpRestriction') + ' ✓' : $t('common.disabled') }}
            </span>
            <span v-if="detail.login_ip_restriction && detail.login_ip_whitelist" style="font-family:monospace;color:#374151">{{ detail.login_ip_whitelist }}</span>
          </div>
        </div>
      </div>

      <div style="border-top:1px solid #e2e8f0;margin:16px 0 10px;font-weight:600;font-size:13px">{{ $t('merchants.users') }}</div>
      <table style="font-size:13px">
        <thead>
          <tr>
            <th>{{ $t('login.username') }}</th>
            <th>{{ $t('merchants.role') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('merchants.twoFA') }}</th>
            <th>{{ $t('merchants.lastLogin') }}</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="u in detail.users" :key="u.id">
            <td>{{ u.username }}</td>
            <td>{{ u.role }}</td>
            <td><StatusBadge :status="u.status" /></td>
            <td>
              <span :style="u.has_2fa ? {color:'#16a34a',fontSize:'12px'} : {color:'#94a3b8',fontSize:'12px'}">
                {{ u.has_2fa ? $t('merchants.twoFAEnabled') : '—' }}
              </span>
            </td>
            <td style="font-size:12px">{{ fmtDate(u.last_login_at) }}</td>
            <td>
              <div class="row-actions">
                <button style="font-size:12px;padding:2px 6px" @click="promptResetPwd(detail.id, u)">{{ $t('merchants.resetPwd') }}</button>
                <button v-if="u.has_2fa" style="font-size:12px;padding:2px 6px" @click="doReset2fa(detail.id, u)">{{ $t('merchants.resetTwoFA') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>

      <div style="display:flex;gap:8px;margin-top:10px;align-items:flex-end">
        <label style="flex:1">{{ $t('login.username') }}<input v-model.trim="newUser.username" /></label>
        <label style="flex:1">{{ $t('login.password') }}<input v-model="newUser.password" type="password" /></label>
        <label>{{ $t('merchants.role') }}
          <select v-model="newUser.role">
            <option value="staff">staff</option>
            <option value="owner">owner</option>
          </select>
        </label>
        <button class="primary" style="margin-bottom:1px" @click="doAddUser">{{ $t('merchants.addUser') }}</button>
      </div>

      <div class="modal-footer">
        <button @click="detail = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import StatusBadge from '../../components/StatusBadge.vue'
import LoadingButton from '../../components/LoadingButton.vue'
import { adminApi } from '../../api/admin.js'
import { copyText as copyToClipboard } from '../../utils/clipboard.js';
import { useToast } from '../../toast.js'

const { t } = useI18n()
const { toast } = useToast()

const list = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(20)
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)))
const allFeeRules = ref([])
const feeRulesByMerchant = computed(() => {
  const map = {}
  for (const r of allFeeRules.value) {
    if (!map[r.merchant_id]) map[r.merchant_id] = { deposit: [], payout: [] }
    if (r.enabled) map[r.merchant_id][r.channel_type]?.push(r)
  }
  return map
})
function fmtFeeRule(r) {
  if (r.fee_type === 'percent') return (Number(r.percent_fee) * 100).toFixed(2) + '%'
  if (r.fee_type === 'fixed')   return Number(r.fixed_fee).toFixed(2)
  return (Number(r.percent_fee) * 100).toFixed(2) + '%+' + Number(r.fixed_fee).toFixed(2)
}

const filters = reactive({ status: '', keyword: '' })
const showCreate = ref(false)
const creating = ref(false)
const saving = ref(false)
const createdKeys = ref(null)
const detail = ref(null)

const resetPwdModal = reactive({
  open: false,
  mid: null,
  userId: null,
  username: '',
  newPassword: '',
  submitting: false
})

const newMDefault = () => ({
  merchant_name: '',
  deposit_enabled: true, payout_enabled: true,
  currency: 'PHP', notify_url: '', payin_notify_url: '', payout_notify_url: ''
})
const newM = reactive(newMDefault())

const editForm = reactive({
  id: null, merchant_code: '', merchant_name: '',
  deposit_enabled: true, payout_enabled: true,
  topup_fee_rate_pct: 0,
  deposit_fee_rate_pct: 0,
  deposit_min_amount: '', deposit_max_amount: '',
  deposit_fee_mode: 'both', deposit_default_mode: '',
  notify_url: '', payin_notify_url: '', payout_notify_url: '', remark: '',
  ip_whitelist: '', usdt_address: '', tg_group: '',
  login_ip_restriction: false, login_ip_whitelist: '',
})

const newUser = reactive({ username: '', password: '', role: 'staff' })

// ── 费率规则 ──────────────────────────────────────────────────────────────────
const feeTarget  = ref(null)
const feeRules   = ref([])
const feeLoading = ref(false)
const feeSaving  = ref(false)

const feeFormBlank = () => ({
  open: false, id: null,
  channel_type: 'payout', payment_method: '',
  min_amount: null, max_amount: null,
  fee_type: 'percent',
  percent_fee_pct: 0, fixed_fee: 0,
  min_fee: null, max_fee: null,
  priority: 0, enabled: true, notes: '',
})
const feeForm = reactive(feeFormBlank())

function fmtDate(d) { return d ? new Date(d).toLocaleString() : '—' }
function openCreate() { Object.assign(newM, newMDefault()); showCreate.value = true }
function search() { page.value = 1; load() }
function goPage(p) { page.value = p; load() }

function openEdit(m) {
  Object.assign(editForm, {
    id: m.id, merchant_code: m.merchant_code || '', merchant_name: m.merchant_name,
    deposit_enabled: !!m.deposit_enabled, payout_enabled: !!m.payout_enabled,
    topup_fee_rate_pct: Math.round(Number(m.topup_fee_rate || 0) * 100 * 10000) / 10000,
    deposit_fee_rate_pct: Math.round(Number(m.deposit_fee_rate || 0) * 100 * 10000) / 10000,
    deposit_min_amount: m.deposit_min_amount != null ? Number(m.deposit_min_amount) : '',
    deposit_max_amount: m.deposit_max_amount != null ? Number(m.deposit_max_amount) : '',
    deposit_fee_mode: m.deposit_fee_mode || 'both',
    deposit_default_mode: m.deposit_default_mode || '',
    notify_url: m.notify_url || '', payin_notify_url: m.payin_notify_url || '', payout_notify_url: m.payout_notify_url || '', remark: m.remark || '',
    ip_whitelist: m.ip_whitelist || '', usdt_address: m.usdt_address || '', tg_group: m.tg_group || '',
    login_ip_restriction: !!m.login_ip_restriction,
    login_ip_whitelist: m.login_ip_whitelist || '',
  })
}

async function load() {
  try {
    const q = { page: page.value, page_size: pageSize.value }
    if (filters.status) q.status = filters.status
    if (filters.keyword) q.keyword = filters.keyword
    const [data, feeData] = await Promise.all([
      adminApi.merchants(q),
      adminApi.getMerchantFeeRules({}).catch(() => []),
    ])
    list.value = data.list
    total.value = data.total
    allFeeRules.value = Array.isArray(feeData) ? feeData : []
  } catch (e) { toast(e.message, 'error') }
}

async function doCreate() {
  if (!newM.merchant_name) return toast(t('merchants.merchantNameRequired'), 'warning')
  creating.value = true
  try {
    const data = await adminApi.createMerchant({
      ...newM,
      deposit_enabled: newM.deposit_enabled ? 1 : 0,
      payout_enabled:  newM.payout_enabled  ? 1 : 0,
    })
    showCreate.value = false
    createdKeys.value = { title: t('merchants.merchantCreated'), merchant_code: data.merchant_code, api_key: data.api_key, api_secret: data.api_secret }
    await load()
  } catch (e) { toast(e.message, 'error') }
  finally { creating.value = false }
}

async function doEdit() {
  saving.value = true
  try {
    await adminApi.updateMerchant(editForm.id, {
      ...editForm,
      deposit_enabled: editForm.deposit_enabled ? 1 : 0,
      payout_enabled:  editForm.payout_enabled  ? 1 : 0,
      topup_fee_rate:  (Number(editForm.topup_fee_rate_pct) || 0) / 100,   // 百分比 → rate
      deposit_fee_rate: (Number(editForm.deposit_fee_rate_pct) || 0) / 100, // 百分比 → rate
      deposit_min_amount: editForm.deposit_min_amount === '' ? null : Number(editForm.deposit_min_amount),
      deposit_max_amount: editForm.deposit_max_amount === '' ? null : Number(editForm.deposit_max_amount),
      deposit_fee_mode: editForm.deposit_fee_mode || 'both',
      deposit_default_mode: editForm.deposit_fee_mode === 'both' ? (editForm.deposit_default_mode || null) : null,
    })
    toast(t('merchants.merchantUpdated'), 'success')
    editForm.id = null
    await load()
  } catch (e) { toast(e.message, 'error') }
  finally { saving.value = false }
}

async function toggleEnvironment(m) {
  const next = m.environment === 'sandbox' ? 'live' : 'sandbox';
  const msg = next === 'live'
    ? t('merchants.envToLiveConfirm', { name: m.merchant_name })
    : t('merchants.envToSandboxConfirm', { name: m.merchant_name });
  if (!confirm(msg)) return;
  try { await adminApi.merchantSetEnvironment(m.id, next); toast(t('merchants.envSwitched', { env: next }), 'success'); await load(); }
  catch (e) { toast(e.message, 'error'); }
}

async function toggleStatus(m) {
  const s = m.status === 'active' ? 'disabled' : 'active'
  if (!confirm(t('merchants.setStatusConfirm', { name: m.merchant_name, status: s }))) return
  try { await adminApi.setStatus(m.id, s); await load() }
  catch (e) { toast(e.message, 'error') }
}

const MERCHANT_PORTAL_URL = (import.meta.env.VITE_MERCHANT_PORTAL_URL || '').replace(/\/$/, '');
function copyLoginUrl(m) {
  const base = MERCHANT_PORTAL_URL || window.location.origin.replace('admin.', 'merchant.');
  const url = `${base}/login`;
  copyToClipboard(url).then(ok =>
    ok ? toast(`${t('merchants.loginCopied')}${url}`, 'success') : toast(url, 'info')
  );
}

async function doResetApiSecret(m) {
  if (!confirm(t('merchants.resetSecretConfirm', { name: m.merchant_name }))) return
  try {
    const data = await adminApi.resetApiSecret(m.id)
    createdKeys.value = { title: t('merchants.apiSecretReset', { name: m.merchant_name }), api_secret: data.api_secret }
  } catch (e) { toast(e.message, 'error') }
}

async function openDetail(id) {
  try {
    detail.value = await adminApi.getMerchant(id)
    Object.assign(newUser, { username: '', password: '', role: 'staff' })
  } catch (e) { toast(e.message, 'error') }
}

async function doAddUser() {
  if (!newUser.username || !newUser.password) return toast(t('merchants.usernamePasswordRequired'), 'warning')
  try {
    await adminApi.createUser(detail.value.id, newUser)
    toast(t('merchants.userCreated'), 'success')
    Object.assign(newUser, { username: '', password: '', role: 'staff' })
    detail.value = await adminApi.getMerchant(detail.value.id)
  } catch (e) { toast(e.message, 'error') }
}

function promptResetPwd(mid, u) {
  Object.assign(resetPwdModal, {
    open: true,
    mid,
    userId: u.id,
    username: u.username,
    newPassword: '',
    submitting: false
  })
}

async function doSubmitResetPwd() {
  if (!resetPwdModal.newPassword || resetPwdModal.newPassword.length < 8) {
    return toast(t('merchants.passwordMinLength', '密码长度至少为 8 位'), 'error')
  }
  resetPwdModal.submitting = true
  try {
    await adminApi.resetPwd(resetPwdModal.mid, resetPwdModal.userId, resetPwdModal.newPassword)
    toast(t('merchants.passwordReset'), 'success')
    resetPwdModal.open = false
  } catch (e) {
    toast(e.message, 'error')
  } finally {
    resetPwdModal.submitting = false
  }
}


async function openFeeRules(m) {
  feeTarget.value = m
  feeRules.value = []
  feeLoading.value = true
  try {
    feeRules.value = await adminApi.getMerchantFeeRules({ merchant_id: m.id })
  } catch (e) { toast(e.message, 'error') }
  finally { feeLoading.value = false }
}

function openFeeCreate() {
  Object.assign(feeForm, feeFormBlank(), { open: true })
}

function openFeeEdit(r) {
  Object.assign(feeForm, {
    open: true, id: r.id,
    channel_type: r.channel_type,
    payment_method: r.payment_method || '',
    min_amount: r.min_amount ?? null,
    max_amount: r.max_amount ?? null,
    fee_type: r.fee_type,
    percent_fee_pct: +(Number(r.percent_fee) * 100).toFixed(6),
    fixed_fee: Number(r.fixed_fee) || 0,
    min_fee: r.min_fee ?? null,
    max_fee: r.max_fee ?? null,
    priority: r.priority || 0,
    enabled: !!r.enabled,
    notes: r.notes || '',
  })
}

async function saveFeeRule() {
  feeSaving.value = true
  try {
    const body = {
      merchant_id:    feeTarget.value.id,
      channel_type:   feeForm.channel_type,
      payment_method: feeForm.payment_method || null,
      min_amount:     feeForm.min_amount || null,
      max_amount:     feeForm.max_amount || null,
      fee_type:       feeForm.fee_type,
      percent_fee:    feeForm.fee_type !== 'fixed' ? feeForm.percent_fee_pct / 100 : 0,
      fixed_fee:      feeForm.fee_type !== 'percent' ? feeForm.fixed_fee : 0,
      min_fee:        feeForm.min_fee || null,
      max_fee:        feeForm.max_fee || null,
      priority:       feeForm.priority || 0,
      enabled:        feeForm.enabled ? 1 : 0,
      notes:          feeForm.notes || null,
    }
    if (feeForm.id) {
      await adminApi.updateMerchantFeeRule(feeForm.id, body)
    } else {
      await adminApi.createMerchantFeeRule(body)
    }
    toast(t('merchants.feeRules.saved'), 'success')
    feeForm.open = false
    feeRules.value = await adminApi.getMerchantFeeRules({ merchant_id: feeTarget.value.id })
  } catch (e) { toast(e.message, 'error') }
  finally { feeSaving.value = false }
}

async function doDeleteFeeRule(r) {
  if (!confirm(t('merchants.feeRules.deleteConfirm'))) return
  try {
    await adminApi.deleteMerchantFeeRule(r.id)
    toast(t('merchants.feeRules.deleted'), 'success')
    feeRules.value = await adminApi.getMerchantFeeRules({ merchant_id: feeTarget.value.id })
  } catch (e) { toast(e.message, 'error') }
}

async function doReset2fa(mid, u) {
  if (!confirm(t('merchants.reset2faConfirm', { username: u.username }))) return
  try { await adminApi.reset2fa(mid, u.id); toast(t('merchants.twoFAReset'), 'success'); detail.value = await adminApi.getMerchant(mid) }
  catch (e) { toast(e.message, 'error') }
}

// ── 商户通道开关 ──────────────────────────────────────────────────────────────
const chTarget    = ref(null)
const chProviders = ref([])
const chBindings  = ref([])
const chLoading   = ref(false)
const chBusy      = ref(false)

function providerSupports(p, ct) {
  return p.provider_type === 'both' || p.provider_type === ct
}
function findBinding(providerId, ct) {
  return chBindings.value.find(b => b.provider_id === providerId && b.channel_type === ct)
}
function isChannelOn(providerId, ct) {
  return findBinding(providerId, ct)?.status === 'active'
}

async function openChannels(m) {
  chTarget.value = m
  chProviders.value = []
  chBindings.value = []
  chLoading.value = true
  try {
    const [provs, binds] = await Promise.all([
      adminApi.getGatewayProviders(),
      adminApi.getGatewayBindings({ merchant_id: m.id }),
    ])
    chProviders.value = provs
    chBindings.value = binds
  } catch (e) { toast(e.message, 'error') }
  finally { chLoading.value = false }
}

async function toggleChannel(p, ct) {
  chBusy.value = true
  try {
    const existing = findBinding(p.id, ct)
    if (existing) {
      await adminApi.updateGatewayBinding(existing.id, { status: existing.status === 'active' ? 'inactive' : 'active' })
    } else {
      await adminApi.createGatewayBinding({ merchant_id: chTarget.value.id, provider_id: p.id, channel_type: ct, status: 'active', priority: 10, currency: 'PHP' })
    }
    chBindings.value = await adminApi.getGatewayBindings({ merchant_id: chTarget.value.id })
  } catch (e) { toast(e.message, 'error') }
  finally { chBusy.value = false }
}

// ── 金额调整 ──────────────────────────────────────────────────────────────────
const adjTarget = ref(null)
const adjSaving = ref(false)
const adjForm   = reactive({ direction: 'add', amount: null, remark: '' })

function openAdjust(m) {
  adjTarget.value = m
  Object.assign(adjForm, { direction: 'add', amount: null, remark: '' })
}
async function doAdjust() {
  if (!adjForm.amount || adjForm.amount <= 0) return toast(t('merchants.adjust.amountRequired'), 'warning')
  if (!adjForm.remark) return toast(t('merchants.adjust.remarkRequired'), 'warning')
  const signed = adjForm.direction === 'add' ? Number(adjForm.amount) : -Number(adjForm.amount)
  adjSaving.value = true
  try {
    await adminApi.adjustMerchantBalance(adjTarget.value.id, { amount: signed, remark: adjForm.remark })
    toast(t('merchants.adjust.done'), 'success')
    const id = adjTarget.value.id
    adjTarget.value = null
    await load()
    if (stTarget.value?.id === id) syncStTarget()
  } catch (e) { toast(e.message, 'error') }
  finally { adjSaving.value = false }
}

// ── 下发 (Settlement) ─────────────────────────────────────────────────────────
const stTarget  = ref(null)
const stList    = ref([])
const stLoading = ref(false)
const stSaving  = ref(false)
const stForm    = reactive({ amount: null, settle_method: '', settle_account: '', remark: '' })

function fmtMoney(v) {
  const n = Number(v)
  return '₱' + (isFinite(n) ? n.toFixed(2) : '0.00')
}

async function openSettlement(m) {
  stTarget.value = m
  Object.assign(stForm, { amount: null, settle_method: 'USDT', settle_account: m.usdt_address || '', remark: '' })
  await reloadSettlements()
}
function syncStTarget() {
  if (!stTarget.value) return
  const fresh = list.value.find(x => x.id === stTarget.value.id)
  if (fresh) stTarget.value = fresh
}
async function reloadSettlements() {
  if (!stTarget.value) return
  stLoading.value = true
  try { stList.value = await adminApi.getMerchantSettlements({ merchant_id: stTarget.value.id }) }
  catch (e) { toast(e.message, 'error') }
  finally { stLoading.value = false }
}
async function createSettlement() {
  if (!stForm.amount || stForm.amount <= 0) return toast(t('merchants.settlement.amountRequired'), 'warning')
  stSaving.value = true
  try {
    await adminApi.createMerchantSettlement({
      merchant_id: stTarget.value.id,
      amount: stForm.amount,
      settle_method: stForm.settle_method || null,
      settle_account: stForm.settle_account || null,
      remark: stForm.remark || null,
    })
    toast(t('merchants.settlement.created'), 'success')
    stForm.amount = null
    await Promise.all([reloadSettlements(), load()]); syncStTarget()
  } catch (e) { toast(e.message, 'error') }
  finally { stSaving.value = false }
}
async function paySettlement(s) {
  if (!confirm(t('merchants.settlement.payConfirm', { amount: fmtMoney(s.amount) }))) return
  try {
    await adminApi.payMerchantSettlement(s.id)
    toast(t('merchants.settlement.paid'), 'success')
    await Promise.all([reloadSettlements(), load()]); syncStTarget()
  } catch (e) { toast(e.message, 'error') }
}
async function cancelSettlement(s) {
  if (!confirm(t('merchants.settlement.cancelConfirm'))) return
  try {
    await adminApi.cancelMerchantSettlement(s.id)
    toast(t('merchants.settlement.cancelled'), 'success')
    await Promise.all([reloadSettlements(), load()]); syncStTarget()
  } catch (e) { toast(e.message, 'error') }
}

onMounted(load)
</script>
