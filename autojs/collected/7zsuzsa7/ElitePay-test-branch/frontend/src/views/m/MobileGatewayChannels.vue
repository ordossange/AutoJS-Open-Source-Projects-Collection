<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mGatewayChannels.back') }}</button>
      <span class="m-top__title">{{ $t('mGatewayChannels.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <!-- Tab bar selector -->
    <div class="m-tabs">
      <button :class="['m-tab', { active: activeTab === 'providers' }]" @click="switchTab('providers')">{{ $t('mGatewayChannels.tabProviders') }}</button>
      <button :class="['m-tab', { active: activeTab === 'credentials' }]" @click="switchTab('credentials')">{{ $t('mGatewayChannels.tabCredentials') }}</button>
      <button :class="['m-tab', { active: activeTab === 'bindings' }]" @click="switchTab('bindings')">{{ $t('mGatewayChannels.tabBindings') }}</button>
      <button :class="['m-tab', { active: activeTab === 'fees' }]" @click="switchTab('fees')">{{ $t('mGatewayChannels.tabFees') }}</button>
    </div>

    <div class="m-body">

      <!-- ==================== PROVIDERS ==================== -->
      <template v-if="activeTab === 'providers'">
        <!-- Filters -->
        <div class="card">
          <div class="filters">
            <input class="inp" v-model="pKeyword" :placeholder="$t('mGatewayChannels.searchProviders')" />
            <select class="inp" v-model="pStatusFilter" @change="loadProviders">
              <option value="">{{ $t('common.allStatus') }}</option>
              <option value="active">{{ $t('mGatewayChannels.statusActive') }}</option>
              <option value="testing">{{ $t('mGatewayChannels.statusTesting') }}</option>
              <option value="inactive">{{ $t('mGatewayChannels.statusInactive') }}</option>
            </select>
          </div>
          <button class="btn btn--primary btn--block" @click="openProvidersCreate">{{ $t('mGatewayChannels.btnNewProvider') }}</button>
        </div>

        <!-- Form -->
        <div class="card" v-if="pFormOpen">
          <div class="form-title">{{ pEditingId ? $t('mGatewayChannels.editProvider') : $t('mGatewayChannels.newProvider') }}</div>

          <label class="lab">{{ $t('mGatewayChannels.labelName') }}</label>
          <input class="inp" v-model="pForm.name" :placeholder="$t('mGatewayChannels.providerNamePlaceholder')" />

          <label class="lab">{{ $t('mGatewayChannels.labelCode') }}</label>
          <input class="inp" v-model="pForm.code" :disabled="!!pEditingId" :placeholder="$t('mGatewayChannels.codePlaceholder')" />

          <label class="lab">{{ $t('mGatewayChannels.labelType') }}</label>
          <select class="inp" v-model="pForm.provider_type">
            <option value="payout">{{ $t('mGatewayChannels.typePayout') }}</option>
            <option value="deposit">{{ $t('mGatewayChannels.typeDeposit') }}</option>
            <option value="both">{{ $t('mGatewayChannels.typeBoth') }}</option>
          </select>

          <label class="lab">{{ $t('common.status') }}</label>
          <select class="inp" v-model="pForm.status">
            <option value="inactive">{{ $t('mGatewayChannels.statusInactiveOpt') }}</option>
            <option value="testing">{{ $t('mGatewayChannels.statusTestingOpt') }}</option>
            <option value="active">{{ $t('mGatewayChannels.statusActiveOpt') }}</option>
          </select>

          <label class="lab">{{ $t('mGatewayChannels.labelNotesOptional') }}</label>
          <textarea class="inp inp--area" v-model="pForm.notes" rows="3" :placeholder="$t('mGatewayChannels.notesPlaceholder')"></textarea>

          <div v-if="pFormError" class="err">{{ pFormError }}</div>

          <div class="form-actions">
            <button class="btn btn--ghost" @click="pFormOpen = false" :disabled="pSaving">{{ $t('common.cancel') }}</button>
            <button class="btn btn--primary" @click="saveProvider" :disabled="pSaving">
              {{ pSaving ? $t('common.saving') : $t('common.save') }}
            </button>
          </div>
        </div>

        <!-- States -->
        <div v-if="pLoading" class="muted center">{{ $t('common.loading') }}</div>
        <div v-else-if="pError" class="err">{{ pError }}</div>
        <div v-else-if="!filteredProviders.length" class="muted center">{{ $t('common.noData') }}</div>

        <!-- List -->
        <div v-else>
          <div class="card item" v-for="p in filteredProviders" :key="p.id">
            <div class="item__head">
              <div>
                <div class="item__name">{{ p.name }}</div>
                <div class="item__code">{{ p.code }}</div>
              </div>
              <span class="chip" :class="providerStatusClass(p.status)">{{ providerStatusLabel(p.status) }}</span>
            </div>

            <div class="item__row">
              <span class="chip chip--type">{{ providerTypeLabel(p.provider_type) }}</span>
            </div>

            <div class="item__meta">
              <span>{{ $t('mGatewayChannels.credentialCount', { n: p.credential_count ?? 0 }) }}</span>
              <span>{{ $t('mGatewayChannels.bindingCount', { n: p.binding_count ?? 0 }) }}</span>
            </div>

            <div class="item__notes" v-if="p.notes">{{ p.notes }}</div>

            <div class="item__actions">
              <button class="btn btn--ghost btn--sm" @click="openProvidersEdit(p)">{{ $t('common.edit') }}</button>
            </div>
          </div>
        </div>
      </template>

      <!-- ==================== CREDENTIALS ==================== -->
      <template v-if="activeTab === 'credentials'">
        <!-- Filters -->
        <div class="card">
          <div class="filters">
            <input class="inp" v-model="cKeyword" :placeholder="$t('mGatewayChannels.searchCredentials')" />
            <select class="inp" v-model="cProviderFilter" @change="loadCredentials">
              <option value="">{{ $t('mGatewayChannels.allProviders') }}</option>
              <option v-for="p in providersLookup" :key="p.id" :value="p.id">{{ p.name }}</option>
            </select>
          </div>
          <button class="btn btn--primary btn--block" @click="openCredentialsCreate">{{ $t('mGatewayChannels.btnNewCredential') }}</button>
        </div>

        <!-- Create form -->
        <div class="card" v-if="cFormOpen">
          <div class="form-title">{{ $t('mGatewayChannels.newCredential') }}</div>

          <label class="lab">{{ $t('mGatewayChannels.labelProvider') }}</label>
          <select class="inp" v-model="cForm.provider_id">
            <option value="">{{ $t('mGatewayChannels.selectProvider') }}</option>
            <option v-for="p in providersLookup" :key="p.id" :value="p.id">{{ p.name }} ({{ p.code }})</option>
          </select>

          <label class="lab">{{ $t('mGatewayChannels.labelLabel') }}</label>
          <input class="inp" v-model="cForm.label" :placeholder="$t('mGatewayChannels.labelPlaceholder')" />

          <label class="lab">{{ $t('mGatewayChannels.labelExternalId') }}</label>
          <input class="inp" v-model="cForm.external_id" placeholder="external_id" />

          <label class="lab">{{ $t('mGatewayChannels.labelMerchantIdOptional') }}</label>
          <input class="inp" v-model="cForm.merchant_id" type="number" placeholder="merchant_id" />

          <label class="lab">{{ $t('mGatewayChannels.labelCredJson') }}</label>
          <textarea class="inp inp--area" v-model="cForm.credentials" rows="5" :placeholder="$t('mGatewayChannels.credJsonPlaceholder')"></textarea>
          <div class="hint">{{ $t('mGatewayChannels.credJsonHint') }}</div>

          <div v-if="cFormError" class="err">{{ cFormError }}</div>

          <div class="form-actions">
            <button class="btn btn--ghost" @click="cFormOpen = false" :disabled="cSaving">{{ $t('common.cancel') }}</button>
            <button class="btn btn--primary" @click="saveCredential" :disabled="cSaving">
              {{ cSaving ? $t('common.saving') : $t('common.save') }}
            </button>
          </div>
        </div>

        <!-- Rekey form -->
        <div class="card" v-if="cRekeyOpen">
          <div class="form-title">{{ $t('mGatewayChannels.rekeyTitle', { id: cRekeyId }) }}</div>
          <div class="hint">{{ cRekeyLabel }}</div>

          <label class="lab">{{ $t('mGatewayChannels.labelNewCredJson') }}</label>
          <textarea class="inp inp--area" v-model="cRekeyCredentials" rows="5" :placeholder="$t('mGatewayChannels.credJsonPlaceholder')"></textarea>
          <div class="hint">{{ $t('mGatewayChannels.rekeyHint') }}</div>

          <div v-if="cRekeyError" class="err">{{ cRekeyError }}</div>

          <div class="form-actions">
            <button class="btn btn--ghost" @click="cRekeyOpen = false" :disabled="cRekeySaving">{{ $t('common.cancel') }}</button>
            <button class="btn btn--primary" @click="saveRekeyCredential" :disabled="cRekeySaving">
              {{ cRekeySaving ? $t('common.saving') : $t('common.save') }}
            </button>
          </div>
        </div>

        <!-- States -->
        <div v-if="cLoading" class="muted center">{{ $t('common.loading') }}</div>
        <div v-else-if="cError" class="err">{{ cError }}</div>
        <div v-else-if="!filteredCredentials.length" class="muted center">{{ $t('common.noData') }}</div>

        <!-- List -->
        <div v-else>
          <div class="card item" v-for="c in filteredCredentials" :key="c.id">
            <div class="item__head">
              <div>
                <div class="item__name">{{ c.label || $t('mGatewayChannels.unnamed') }}</div>
                <div class="item__code">{{ c.provider_name }} · {{ c.provider_code }}</div>
              </div>
              <span class="chip" :class="credentialStatusClass(c.status)">{{ credentialStatusLabel(c.status) }}</span>
            </div>

            <div class="item__meta">
              <span>{{ $t('mGatewayChannels.idLabel', { id: c.id }) }}</span>
              <span>{{ c.merchant_id != null ? $t('mGatewayChannels.merchantHash', { n: c.merchant_id }) : $t('mGatewayChannels.systemLevel') }}</span>
            </div>
            <div class="item__meta" v-if="c.external_id">
              <span>{{ $t('mGatewayChannels.externalIdLabel', { id: c.external_id }) }}</span>
            </div>

            <div class="item__secret">{{ $t('mGatewayChannels.secretHidden') }}</div>
            <div class="item__time">{{ fmtTime(c.created_at) }}</div>

            <div class="item__actions">
              <button class="btn btn--ghost btn--sm" @click="openCredentialsRekey(c)">{{ $t('mGatewayChannels.rekeyBtn') }}</button>
              <button class="btn btn--danger btn--sm" @click="removeCredential(c)">{{ $t('mGatewayChannels.disable') }}</button>
            </div>
          </div>
        </div>
      </template>

      <!-- ==================== BINDINGS ==================== -->
      <template v-if="activeTab === 'bindings'">
        <!-- Filters -->
        <div class="card">
          <div class="filters">
            <input class="inp" v-model="bKeyword" :placeholder="$t('mGatewayChannels.searchBindings')" />
            <select class="inp" v-model="bProviderFilter" @change="loadBindings">
              <option value="">{{ $t('mGatewayChannels.allProviders') }}</option>
              <option v-for="p in providersLookup" :key="p.id" :value="String(p.id)">{{ p.name }}</option>
            </select>
          </div>
          <div class="filters">
            <select class="inp" v-model="bChannelFilter" @change="loadBindings">
              <option value="">{{ $t('mGatewayChannels.allDirections') }}</option>
              <option value="payout">{{ $t('mGatewayChannels.typePayout') }}</option>
              <option value="deposit">{{ $t('mGatewayChannels.typeDeposit') }}</option>
            </select>
            <select class="inp" v-model="bStatusFilter">
              <option value="">{{ $t('common.allStatus') }}</option>
              <option value="active">{{ $t('mGatewayChannels.statusActive') }}</option>
              <option value="inactive">{{ $t('mGatewayChannels.statusInactive') }}</option>
            </select>
          </div>
          <button class="btn btn--primary btn--block" @click="openBindingsCreate">{{ $t('mGatewayChannels.btnNewBinding') }}</button>
        </div>

        <!-- Create / Edit form -->
        <div class="card" v-if="bFormOpen">
          <div class="form-title">{{ bEditingId ? $t('mGatewayChannels.editBinding') : $t('mGatewayChannels.newBinding') }}</div>

          <template v-if="!bEditingId">
            <label class="lab">{{ $t('common.merchantId') }}</label>
            <input class="inp" v-model="bForm.merchant_id" type="number" :placeholder="$t('mGatewayChannels.egMerchantId')" />

            <label class="lab">{{ $t('mGatewayChannels.labelPayProvider') }}</label>
            <select class="inp" v-model="bForm.provider_id">
              <option value="">{{ $t('mGatewayChannels.selectProvider') }}</option>
              <option v-for="p in providersLookup" :key="p.id" :value="String(p.id)">{{ p.name }} ({{ p.code }})</option>
            </select>

            <label class="lab">{{ $t('mGatewayChannels.labelChannelDir') }}</label>
            <select class="inp" v-model="bForm.channel_type">
              <option value="payout">{{ $t('mGatewayChannels.typePayout') }}</option>
              <option value="deposit">{{ $t('mGatewayChannels.typeDeposit') }}</option>
            </select>
          </template>

          <label class="lab">{{ $t('mGatewayChannels.labelPriority') }}</label>
          <input class="inp" v-model="bForm.priority" type="number" :placeholder="$t('mGatewayChannels.egPriority')" />

          <label class="lab">{{ $t('mGatewayChannels.labelMinAmount') }}</label>
          <input class="inp" v-model="bForm.min_amount" type="number" step="0.01" :placeholder="$t('mGatewayChannels.unlimited')" />

          <label class="lab">{{ $t('mGatewayChannels.labelMaxAmount') }}</label>
          <input class="inp" v-model="bForm.max_amount" type="number" step="0.01" :placeholder="$t('mGatewayChannels.unlimited')" />

          <label class="lab">{{ $t('mGatewayChannels.labelCurrency') }}</label>
          <input class="inp" v-model="bForm.currency" :placeholder="$t('mGatewayChannels.egCurrency')" />

          <label class="lab">{{ $t('common.status') }}</label>
          <select class="inp" v-model="bForm.status">
            <option value="active">{{ $t('mGatewayChannels.statusActiveOpt') }}</option>
            <option value="inactive">{{ $t('mGatewayChannels.statusInactiveOpt') }}</option>
          </select>

          <label class="lab">{{ $t('mGatewayChannels.labelNotesOptional') }}</label>
          <textarea class="inp inp--area" v-model="bForm.notes" rows="3" :placeholder="$t('mGatewayChannels.notesPlaceholder')"></textarea>

          <div v-if="bFormError" class="err">{{ bFormError }}</div>

          <div class="form-actions">
            <button class="btn btn--ghost" @click="bFormOpen = false" :disabled="bSaving">{{ $t('common.cancel') }}</button>
            <button class="btn btn--primary" @click="saveBinding" :disabled="bSaving">
              {{ bSaving ? $t('common.saving') : $t('common.save') }}
            </button>
          </div>
        </div>

        <!-- States -->
        <div v-if="bLoading" class="muted center">{{ $t('common.loading') }}</div>
        <div v-else-if="bError" class="err">{{ bError }}</div>
        <div v-else-if="!filteredBindings.length" class="muted center">{{ $t('common.noData') }}</div>

        <!-- List -->
        <div v-else>
          <div class="card item" v-for="b in filteredBindings" :key="b.id">
            <div class="item__head">
              <div>
                <div class="item__name">{{ b.merchant_name || $t('mGatewayChannels.merchantHash', { n: b.merchant_id ?? '-' }) }}</div>
                <div class="item__code">{{ b.provider_name || '-' }}<span v-if="b.provider_code"> ({{ b.provider_code }})</span></div>
              </div>
              <span class="chip" :class="bindingStatusClass(b.status)">{{ bindingStatusLabel(b.status) }}</span>
            </div>

            <div class="item__row">
              <span class="chip chip--type">{{ bindingChannelLabel(b.channel_type) }}</span>
              <span class="chip chip--type">{{ $t('mGatewayChannels.priorityChip', { n: b.priority ?? '-' }) }}</span>
              <span class="chip chip--type">{{ b.currency || '-' }}</span>
            </div>

            <div class="item__meta">
              <span>{{ $t('mGatewayChannels.minLabel', { v: b.min_amount == null ? $t('mGatewayChannels.unlimited') : Number(b.min_amount).toLocaleString() }) }}</span>
              <span>{{ $t('mGatewayChannels.maxLabel', { v: b.max_amount == null ? $t('mGatewayChannels.unlimited') : Number(b.max_amount).toLocaleString() }) }}</span>
            </div>
            <div class="item__meta" v-if="b.credential_label">
              <span>{{ $t('mGatewayChannels.credentialChip', { v: b.credential_label }) }}</span>
            </div>

            <div class="item__notes" v-if="b.notes">{{ b.notes }}</div>

            <div class="item__actions">
              <button class="btn btn--ghost btn--sm" @click="openBindingsEdit(b)">{{ $t('common.edit') }}</button>
              <button class="btn btn--danger btn--sm" @click="removeBinding(b)">{{ $t('common.delete') }}</button>
            </div>
          </div>
        </div>
      </template>

      <!-- ==================== FEES ==================== -->
      <template v-if="activeTab === 'fees'">
        <!-- Sub Tabs -->
        <div class="tabs">
          <button :class="['tab', { active: feesTab === 'global' }]" @click="feesTab = 'global'">{{ $t('mGatewayChannels.tabGlobalFees') }}</button>
          <button :class="['tab', { active: feesTab === 'merchant' }]" @click="feesTab = 'merchant'">{{ $t('mGatewayChannels.tabMerchantFees') }}</button>
        </div>

        <!-- ============ GLOBAL FEES ============ -->
        <template v-if="feesTab === 'global'">
          <div class="card">
            <div class="filters">
              <select v-model="gChannel" @change="loadGlobalFees" class="inp">
                <option value="">{{ $t('mGatewayChannels.allChannels') }}</option>
                <option value="payout">{{ $t('mGatewayChannels.feePayout') }}</option>
                <option value="deposit">{{ $t('mGatewayChannels.feeDeposit') }}</option>
              </select>
              <button class="btn-primary" @click="openGlobalFeesForm()">{{ $t('mGatewayChannels.btnNew') }}</button>
            </div>
          </div>

          <!-- Global Fee Form -->
          <div class="card" v-if="gForm.open">
            <div class="form-title">{{ gForm.id ? $t('mGatewayChannels.editGlobalFee') : $t('mGatewayChannels.newGlobalFee') }}</div>
            <div class="field" v-if="!gForm.id">
              <label>{{ $t('mGatewayChannels.labelProviderShort') }}</label>
              <select v-model="gForm.provider_id" class="inp">
                <option :value="null" disabled>{{ $t('mGatewayChannels.pleaseSelect') }}</option>
                <option v-for="p in providersLookup" :key="p.id" :value="p.id">{{ p.name }}</option>
              </select>
            </div>
            <div class="field" v-if="!gForm.id">
              <label>{{ $t('mGatewayChannels.labelChannelType') }}</label>
              <select v-model="gForm.channel_type" class="inp">
                <option value="payout">{{ $t('mGatewayChannels.feePayout') }}</option>
                <option value="deposit">{{ $t('mGatewayChannels.feeDeposit') }}</option>
              </select>
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelPaymentMethodOptional') }}</label>
              <input v-model="gForm.payment_method" class="inp" :placeholder="$t('mGatewayChannels.pmPlaceholder')" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelFeeType') }}</label>
              <select v-model="gForm.fee_type" class="inp">
                <option value="fixed">{{ $t('mGatewayChannels.feeTypeFixed') }}</option>
                <option value="percent">{{ $t('mGatewayChannels.feeTypePercent') }}</option>
                <option value="mixed">{{ $t('mGatewayChannels.feeTypeMixed') }}</option>
              </select>
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelFixedFee') }}</label>
              <input v-model="gForm.fixed_fee" type="number" step="any" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelPercentFee') }}</label>
              <input v-model="gForm.percent_fee_pct" type="number" step="any" class="inp" :placeholder="$t('mGatewayChannels.percentPlaceholder')" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelMinFeeOptional') }}</label>
              <input v-model="gForm.min_fee" type="number" step="any" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelMaxFeeOptional') }}</label>
              <input v-model="gForm.max_fee" type="number" step="any" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelCurrency') }}</label>
              <input v-model="gForm.currency" class="inp" :placeholder="$t('mGatewayChannels.egCurrencyInr')" />
            </div>
            <div class="field" v-if="gForm.id">
              <label>{{ $t('mGatewayChannels.labelEnabled') }}</label>
              <select v-model.number="gForm.enabled" class="inp">
                <option :value="1">{{ $t('mGatewayChannels.statusActive') }}</option>
                <option :value="0">{{ $t('mGatewayChannels.statusInactive') }}</option>
              </select>
            </div>
            <div class="form-actions">
              <button class="btn-secondary" @click="gForm.open = false">{{ $t('common.cancel') }}</button>
              <button class="btn-primary" :disabled="gSaving" @click="saveGlobalFee">{{ gSaving ? $t('common.saving') : $t('common.save') }}</button>
            </div>
            <div class="err" v-if="gForm.err">{{ gForm.err }}</div>
          </div>

          <!-- Global Fee list -->
          <div class="info" v-if="gLoading">{{ $t('common.loading') }}</div>
          <div class="err" v-else-if="gError">{{ gError }}</div>
          <div class="info" v-else-if="!globalRules.length">{{ $t('common.noData') }}</div>

          <div class="card" v-for="r in globalRules" :key="r.id">
            <div class="row-head">
              <span class="name">{{ r.provider_name || $t('mGatewayChannels.hashId', { id: r.provider_id }) }}</span>
              <span class="chip" :class="r.enabled ? 'ok' : 'danger'">{{ r.enabled ? $t('mGatewayChannels.statusActive') : $t('mGatewayChannels.statusInactive') }}</span>
            </div>
            <div class="meta">
              <span class="chip">{{ feeChannelLabel(r.channel_type) }}</span>
              <span class="chip">{{ feeTypeLabel(r.fee_type) }}</span>
              <span class="chip" v-if="r.payment_method">{{ r.payment_method }}</span>
            </div>
            <div class="kv"><span>{{ $t('mGatewayChannels.kvFixedFee') }}</span><b>{{ fmtMoney(r.fixed_fee) }} {{ r.currency }}</b></div>
            <div class="kv"><span>{{ $t('mGatewayChannels.kvPercent') }}</span><b>{{ fmtPct(r.percent_fee) }}</b></div>
            <div class="kv" v-if="r.min_fee != null"><span>{{ $t('mGatewayChannels.kvMinFee') }}</span><b>{{ fmtMoney(r.min_fee) }}</b></div>
            <div class="kv" v-if="r.max_fee != null"><span>{{ $t('mGatewayChannels.kvMaxFee') }}</span><b>{{ fmtMoney(r.max_fee) }}</b></div>
            <div class="card-actions">
              <button class="btn-secondary" @click="openGlobalFeesForm(r)">{{ $t('common.edit') }}</button>
              <button class="btn-danger" @click="delGlobalFee(r)">{{ $t('common.delete') }}</button>
            </div>
          </div>
        </template>

        <!-- ============ MERCHANT FEES ============ -->
        <template v-else>
          <!-- Calculator -->
          <div class="card">
            <div class="form-title">{{ $t('mGatewayChannels.feeCalc') }}</div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.merchant') }}</label>
              <select v-model="calc.merchant_id" class="inp">
                <option value="" disabled>{{ $t('mGatewayChannels.pleaseSelect') }}</option>
                <option v-for="m in merchantsLookup" :key="m.id" :value="m.id">{{ m.merchant_name }} ({{ m.merchant_code }})</option>
              </select>
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelChannelType') }}</label>
              <select v-model="calc.channel_type" class="inp">
                <option value="payout">{{ $t('mGatewayChannels.feePayout') }}</option>
                <option value="deposit">{{ $t('mGatewayChannels.feeDeposit') }}</option>
              </select>
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelPaymentMethodOptional') }}</label>
              <input v-model="calc.payment_method" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('common.amount') }}</label>
              <input v-model="calc.amount" type="number" step="any" class="inp" />
            </div>
            <button class="btn-primary" :disabled="calc.loading" @click="runCalc">{{ calc.loading ? $t('mGatewayChannels.calculating') : $t('mGatewayChannels.calcBtn') }}</button>
            <div class="err" v-if="calc.err">{{ calc.err }}</div>
            <div class="calc-result" v-if="calc.result">
              <div class="kv"><span>{{ $t('mGatewayChannels.kvFee') }}</span><b>{{ fmtMoney(calc.result.fee) }}</b></div>
              <div class="kv"><span>{{ $t('mGatewayChannels.kvNet') }}</span><b>{{ fmtMoney(calc.result.net) }}</b></div>
              <div class="kv" v-if="!calc.result.rule"><span>{{ $t('mGatewayChannels.kvMatchedRule') }}</span><b>{{ $t('mGatewayChannels.noMatchedRule') }}</b></div>
            </div>
          </div>

          <!-- Filters -->
          <div class="card">
            <div class="filters">
              <select v-model="mFilterMerchant" @change="loadMerchantRules" class="inp">
                <option value="">{{ $t('mGatewayChannels.allMerchants') }}</option>
                <option v-for="m in merchantsLookup" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
              </select>
              <select v-model="mChannel" @change="loadMerchantRules" class="inp">
                <option value="">{{ $t('mGatewayChannels.allChannels') }}</option>
                <option value="payout">{{ $t('mGatewayChannels.chPayout') }}</option>
                <option value="deposit">{{ $t('mGatewayChannels.chDeposit') }}</option>
              </select>
              <button class="btn-primary" @click="openMerchantForm()">{{ $t('mGatewayChannels.btnNew') }}</button>
            </div>
          </div>

          <!-- Merchant Fee Form -->
          <div class="card" v-if="mForm.open">
            <div class="form-title">{{ mForm.id ? $t('mGatewayChannels.editMerchantFee') : $t('mGatewayChannels.newMerchantFee') }}</div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.merchant') }}</label>
              <select v-model="mForm.merchant_id" class="inp">
                <option value="" disabled>{{ $t('mGatewayChannels.pleaseSelect') }}</option>
                <option v-for="m in merchantsLookup" :key="m.id" :value="m.id">{{ m.merchant_name }} ({{ m.merchant_code }})</option>
              </select>
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelChannelType') }}</label>
              <select v-model="mForm.channel_type" class="inp">
                <option value="payout">{{ $t('mGatewayChannels.feePayout') }}</option>
                <option value="deposit">{{ $t('mGatewayChannels.feeDeposit') }}</option>
              </select>
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelPaymentMethodOptional') }}</label>
              <input v-model="mForm.payment_method" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelMinAmountOptional') }}</label>
              <input v-model="mForm.min_amount" type="number" step="any" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelMaxAmountOptional') }}</label>
              <input v-model="mForm.max_amount" type="number" step="any" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelFeeType') }}</label>
              <select v-model="mForm.fee_type" class="inp">
                <option value="fixed">{{ $t('mGatewayChannels.feeTypeFixed') }}</option>
                <option value="percent">{{ $t('mGatewayChannels.feeTypePercent') }}</option>
                <option value="mixed">{{ $t('mGatewayChannels.feeTypeMixed') }}</option>
              </select>
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelPercentFee') }}</label>
              <input v-model="mForm.percent_fee_pct" type="number" step="any" class="inp" :placeholder="$t('mGatewayChannels.percentPlaceholder')" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelFixedFee') }}</label>
              <input v-model="mForm.fixed_fee" type="number" step="any" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelMinFeeOptional') }}</label>
              <input v-model="mForm.min_fee" type="number" step="any" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelMaxFeeOptional') }}</label>
              <input v-model="mForm.max_fee" type="number" step="any" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelPriorityFee') }}</label>
              <input v-model.number="mForm.priority" type="number" class="inp" />
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelEnabled') }}</label>
              <select v-model="mForm.enabled" class="inp">
                <option :value="true">{{ $t('mGatewayChannels.statusActive') }}</option>
                <option :value="false">{{ $t('mGatewayChannels.statusInactive') }}</option>
              </select>
            </div>
            <div class="field">
              <label>{{ $t('mGatewayChannels.labelNotesNullable') }}</label>
              <textarea v-model="mForm.notes" class="inp ta"></textarea>
            </div>
            <div class="form-actions">
              <button class="btn-secondary" @click="mForm.open = false">{{ $t('common.cancel') }}</button>
              <button class="btn-primary" :disabled="mSaving" @click="saveMerchantFee">{{ mSaving ? $t('common.saving') : $t('common.save') }}</button>
            </div>
            <div class="err" v-if="mForm.err">{{ mForm.err }}</div>
          </div>

          <!-- Merchant Fee rules list -->
          <div class="info" v-if="mLoading">{{ $t('common.loading') }}</div>
          <div class="err" v-else-if="mError">{{ mError }}</div>
          <div class="info" v-else-if="!merchantRules.length">{{ $t('common.noData') }}</div>

          <div class="card" v-for="r in merchantRules" :key="r.id">
            <div class="row-head">
              <span class="name">{{ lookupMerchantName(r.merchant_id) }}</span>
              <span class="chip" :class="r.enabled ? 'ok' : 'danger'">{{ r.enabled ? $t('mGatewayChannels.statusActive') : $t('mGatewayChannels.statusInactive') }}</span>
            </div>
            <div class="meta">
              <span class="chip">{{ feeChannelLabel(r.channel_type) }}</span>
              <span class="chip">{{ feeTypeLabel(r.fee_type) }}</span>
              <span class="chip" v-if="r.payment_method">{{ r.payment_method }}</span>
              <span class="chip">{{ $t('mGatewayChannels.priorityChip', { n: r.priority }) }}</span>
            </div>
            <div class="kv"><span>{{ $t('mGatewayChannels.kvPercent') }}</span><b>{{ fmtPct(r.percent_fee) }}</b></div>
            <div class="kv"><span>{{ $t('mGatewayChannels.kvFixedFee') }}</span><b>{{ fmtMoney(r.fixed_fee) }}</b></div>
            <div class="kv" v-if="r.min_amount != null || r.max_amount != null">
              <span>{{ $t('mGatewayChannels.kvAmountRange') }}</span><b>{{ r.min_amount ?? '—' }} ~ {{ r.max_amount ?? '—' }}</b>
            </div>
            <div class="kv" v-if="r.min_fee != null"><span>{{ $t('mGatewayChannels.kvMinFee') }}</span><b>{{ fmtMoney(r.min_fee) }}</b></div>
            <div class="kv" v-if="r.max_fee != null"><span>{{ $t('mGatewayChannels.kvMaxFee') }}</span><b>{{ fmtMoney(r.max_fee) }}</b></div>
            <div class="kv" v-if="r.notes"><span>{{ $t('common.notes') }}</span><b>{{ r.notes }}</b></div>
            <div class="card-actions">
              <button class="btn-secondary" @click="openMerchantForm(r)">{{ $t('common.edit') }}</button>
              <button class="btn-danger" @click="delMerchantFee(r)">{{ $t('common.delete') }}</button>
            </div>
          </div>
        </template>
      </template>

    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, watch } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();
const activeTab = ref('providers');

// Shared lookups (cached)
const providersLookup = ref([]);
const merchantsLookup = ref([]);

// Shared helpers
function fmtTime(t) {
  if (!t) return '';
  const d = new Date(t);
  if (isNaN(d.getTime())) return t;
  return d.toLocaleString();
}
const fmtMoney = (x) => x == null ? '—' : Number(x).toLocaleString();
const fmtPct = (x) => x == null ? '—' : (Number(x) * 100) + '%';
const numOrNull = (v) => (v === '' || v == null) ? null : Number(v);

function lookupMerchantName(id) {
  const m = merchantsLookup.value.find((x) => String(x.id) === String(id));
  return m ? m.merchant_name : t('mGatewayChannels.merchantHashNoSpace', { id });
}

// ----------------------------------------------------
// PROVIDERS TAB STATE & METHODS
// ----------------------------------------------------
const pLoading = ref(false);
const pError = ref('');
const pRawList = ref([]);
const pKeyword = ref('');
const pStatusFilter = ref('');

const pFormOpen = ref(false);
const pEditingId = ref(null);
const pSaving = ref(false);
const pFormError = ref('');
const pForm = ref({ name: '', code: '', provider_type: 'payout', status: 'inactive', notes: '' });

const filteredProviders = computed(() => {
  const kw = pKeyword.value.trim().toLowerCase();
  return pRawList.value.filter((p) => {
    if (pStatusFilter.value && p.status !== pStatusFilter.value) return false;
    if (kw) {
      const hay = `${p.name || ''} ${p.code || ''}`.toLowerCase();
      if (!hay.includes(kw)) return false;
    }
    return true;
  });
});

function providerStatusLabel(s) {
  return { active: t('mGatewayChannels.statusActive'), testing: t('mGatewayChannels.statusTesting'), inactive: t('mGatewayChannels.statusInactive') }[s] || s || '-';
}
function providerStatusClass(s) {
  if (s === 'active') return 'chip--ok';
  if (s === 'inactive') return 'chip--danger';
  if (s === 'testing') return 'chip--warn';
  return '';
}
function providerTypeLabel(pt) {
  return { payout: t('mGatewayChannels.chPayout'), deposit: t('mGatewayChannels.chDeposit'), both: t('mGatewayChannels.chBoth') }[pt] || pt || '-';
}

async function loadProviders() {
  pLoading.value = true;
  pError.value = '';
  try {
    const data = await adminApi.getGatewayProviders({});
    pRawList.value = Array.isArray(data) ? data : (data?.items || []);
    providersLookup.value = pRawList.value; // sync global cached providers lookup
  } catch (e) {
    pError.value = e?.message || t('mGatewayChannels.loadFailed');
  } finally {
    pLoading.value = false;
  }
}

function openProvidersCreate() {
  pEditingId.value = null;
  pForm.value = { name: '', code: '', provider_type: 'payout', status: 'inactive', notes: '' };
  pFormError.value = '';
  pFormOpen.value = true;
}

function openProvidersEdit(p) {
  pEditingId.value = p.id;
  pForm.value = {
    name: p.name || '',
    code: p.code || '',
    provider_type: p.provider_type || 'payout',
    status: p.status || 'inactive',
    notes: p.notes || '',
  };
  pFormError.value = '';
  pFormOpen.value = true;
}

async function saveProvider() {
  pFormError.value = '';
  if (!pForm.value.name.trim()) {
    pFormError.value = t('mGatewayChannels.errNeedName');
    return;
  }
  if (!pEditingId.value && !pForm.value.code.trim()) {
    pFormError.value = t('mGatewayChannels.errNeedCode');
    return;
  }

  const body = {
    name: pForm.value.name.trim(),
    code: pForm.value.code.trim(),
    provider_type: pForm.value.provider_type,
    status: pForm.value.status,
    notes: pForm.value.notes.trim(),
  };

  const confirmMsg = pEditingId.value ? t('mGatewayChannels.confirmUpdateProvider') : t('mGatewayChannels.confirmCreateProvider');
  if (!window.confirm(confirmMsg)) return;

  pSaving.value = true;
  try {
    if (pEditingId.value) {
      await adminApi.updateGatewayProvider(pEditingId.value, body);
    } else {
      await adminApi.createGatewayProvider(body);
    }
    pFormOpen.value = false;
    await loadProviders();
  } catch (e) {
    pFormError.value = e?.message || t('mGatewayChannels.saveFailed');
  } finally {
    pSaving.value = false;
  }
}

// ----------------------------------------------------
// CREDENTIALS TAB STATE & METHODS
// ----------------------------------------------------
const cLoading = ref(false);
const cError = ref('');
const cRawList = ref([]);
const cKeyword = ref('');
const cProviderFilter = ref('');

const cFormOpen = ref(false);
const cSaving = ref(false);
const cFormError = ref('');
const cForm = ref({ provider_id: '', label: '', external_id: '', merchant_id: '', credentials: '' });

const cRekeyOpen = ref(false);
const cRekeySaving = ref(false);
const cRekeyError = ref('');
const cRekeyId = ref(null);
const cRekeyLabel = ref('');
const cRekeyCredentials = ref('');

const filteredCredentials = computed(() => {
  const kw = cKeyword.value.trim().toLowerCase();
  return cRawList.value.filter((c) => {
    if (cProviderFilter.value && String(c.provider_id) !== String(c.provider_id)) return false;
    if (kw) {
      const hay = `${c.label || ''} ${c.provider_name || ''} ${c.provider_code || ''} ${c.external_id || ''} ${c.merchant_id ?? ''}`.toLowerCase();
      if (!hay.includes(kw)) return false;
    }
    return true;
  });
});

function credentialStatusLabel(s) {
  return { active: t('mGatewayChannels.statusActive'), inactive: t('mGatewayChannels.statusInactive') }[s] || s || '-';
}
function credentialStatusClass(s) {
  if (s === 'active') return 'chip--ok';
  if (s === 'inactive') return 'chip--danger';
  return '';
}

function parseCreds(raw, setErr) {
  const txt = (raw || '').trim();
  if (!txt) {
    setErr(t('mGatewayChannels.errNeedCredJson'));
    return null;
  }
  let obj;
  try {
    obj = JSON.parse(txt);
  } catch (e) {
    setErr(t('mGatewayChannels.errCredJsonInvalid'));
    return null;
  }
  if (typeof obj !== 'object' || obj === null || Array.isArray(obj)) {
    setErr(t('mGatewayChannels.errCredMustObj'));
    return null;
  }
  return obj;
}

async function loadCredentials() {
  cLoading.value = true;
  cError.value = '';
  try {
    const args = {};
    if (cProviderFilter.value) args.provider_id = Number(cProviderFilter.value);
    const data = await adminApi.getGatewayCredentials(args);
    cRawList.value = Array.isArray(data) ? data : (data?.items || []);
  } catch (e) {
    cError.value = e?.message || t('mGatewayChannels.loadFailed');
  } finally {
    cLoading.value = false;
  }
}

function openCredentialsCreate() {
  cRekeyOpen.value = false;
  cForm.value = { provider_id: '', label: '', external_id: '', merchant_id: '', credentials: '' };
  cFormError.value = '';
  cFormOpen.value = true;
}

async function saveCredential() {
  cFormError.value = '';
  if (!cForm.value.provider_id) {
    cFormError.value = t('mGatewayChannels.errSelectProvider');
    return;
  }
  if (!cForm.value.label.trim()) {
    cFormError.value = t('mGatewayChannels.errNeedLabel');
    return;
  }
  const creds = parseCreds(cForm.value.credentials, (m) => (cFormError.value = m));
  if (!creds) return;

  const body = {
    provider_id: Number(cForm.value.provider_id),
    label: cForm.value.label.trim(),
    credentials: creds,
  };
  if (cForm.value.external_id.trim()) body.external_id = cForm.value.external_id.trim();
  if (cForm.value.merchant_id !== '' && cForm.value.merchant_id !== null) {
    body.merchant_id = Number(cForm.value.merchant_id);
  }

  cSaving.value = true;
  try {
    await adminApi.createGatewayCredential(body);
    cFormOpen.value = false;
    await loadCredentials();
  } catch (e) {
    cFormError.value = e?.message || t('mGatewayChannels.saveFailed');
  } finally {
    cSaving.value = false;
  }
}

function openCredentialsRekey(c) {
  cFormOpen.value = false;
  cRekeyId.value = c.id;
  cRekeyLabel.value = `${c.label || t('mGatewayChannels.unnamed')} · ${c.provider_name || ''}`;
  cRekeyCredentials.value = '';
  cRekeyError.value = '';
  cRekeyOpen.value = true;
}

async function saveRekeyCredential() {
  cRekeyError.value = '';
  const creds = parseCreds(cRekeyCredentials.value, (m) => (cRekeyError.value = m));
  if (!creds) return;

  cRekeySaving.value = true;
  try {
    await adminApi.updateGatewayCredential(cRekeyId.value, { credentials: creds });
    cRekeyOpen.value = false;
    await loadCredentials();
  } catch (e) {
    cRekeyError.value = e?.message || t('mGatewayChannels.saveFailed');
  } finally {
    cRekeySaving.value = false;
  }
}

async function removeCredential(c) {
  if (!window.confirm(t('mGatewayChannels.confirmDisableCred', { label: c.label || c.id }))) return;
  try {
    await adminApi.deleteGatewayCredential(c.id);
    await loadCredentials();
  } catch (e) {
    alert(e?.message || t('mGatewayChannels.actionFailed'));
  }
}

// ----------------------------------------------------
// BINDINGS TAB STATE & METHODS
// ----------------------------------------------------
const bLoading = ref(false);
const bError = ref('');
const bRawList = ref([]);
const bKeyword = ref('');
const bProviderFilter = ref('');
const bChannelFilter = ref('');
const bStatusFilter = ref('');

const bFormOpen = ref(false);
const bEditingId = ref(null);
const bSaving = ref(false);
const bFormError = ref('');
const bForm = ref(emptyBindingForm());

function emptyBindingForm() {
  return {
    merchant_id: '',
    provider_id: '',
    channel_type: 'payout',
    priority: '0',
    min_amount: '',
    max_amount: '',
    currency: 'CNY',
    status: 'active',
    notes: '',
  };
}

const filteredBindings = computed(() => {
  const kw = bKeyword.value.trim().toLowerCase();
  return bRawList.value.filter((b) => {
    if (bStatusFilter.value && b.status !== bStatusFilter.value) return false;
    if (kw) {
      const hay = `${b.merchant_name || ''} ${b.provider_name || ''} ${b.provider_code || ''}`.toLowerCase();
      if (!hay.includes(kw)) return false;
    }
    return true;
  });
});

function bindingStatusLabel(s) {
  return { active: t('mGatewayChannels.statusActive'), inactive: t('mGatewayChannels.statusInactive') }[s] || s || '-';
}
function bindingStatusClass(s) {
  if (s === 'active') return 'chip--ok';
  if (s === 'inactive') return 'chip--danger';
  return '';
}
function bindingChannelLabel(ct) {
  return { payout: t('mGatewayChannels.chPayout'), deposit: t('mGatewayChannels.chDeposit') }[ct] || ct || '-';
}

async function loadBindings() {
  bLoading.value = true;
  bError.value = '';
  try {
    const q = {};
    if (bProviderFilter.value) q.provider_id = bProviderFilter.value;
    if (bChannelFilter.value) q.channel_type = bChannelFilter.value;
    const data = await adminApi.getGatewayBindings(q);
    bRawList.value = Array.isArray(data) ? data : (data?.items || []);
  } catch (e) {
    bError.value = e?.message || t('mGatewayChannels.loadFailed');
  } finally {
    bLoading.value = false;
  }
}

function openBindingsCreate() {
  bEditingId.value = null;
  bForm.value = emptyBindingForm();
  bFormError.value = '';
  bFormOpen.value = true;
}

function openBindingsEdit(b) {
  bEditingId.value = b.id;
  bForm.value = {
    merchant_id: b.merchant_id != null ? String(b.merchant_id) : '',
    provider_id: b.provider_id != null ? String(b.provider_id) : '',
    channel_type: b.channel_type || 'payout',
    priority: b.priority != null ? String(b.priority) : '0',
    min_amount: b.min_amount == null ? '' : String(b.min_amount),
    max_amount: b.max_amount == null ? '' : String(b.max_amount),
    currency: b.currency || 'CNY',
    status: b.status || 'active',
    notes: b.notes || '',
  };
  bFormError.value = '';
  bFormOpen.value = true;
}

async function saveBinding() {
  bFormError.value = '';
  if (!bEditingId.value) {
    if (!String(bForm.value.merchant_id).trim()) {
      bFormError.value = t('mGatewayChannels.errNeedMerchantId');
      return;
    }
    if (!bForm.value.provider_id) {
      bFormError.value = t('mGatewayChannels.errSelectPayProvider');
      return;
    }
  }
  if (!bForm.value.currency.trim()) {
    bFormError.value = t('mGatewayChannels.errNeedCurrency');
    return;
  }

  const priority = parseInt(bForm.value.priority, 10);

  bSaving.value = true;
  try {
    if (bEditingId.value) {
      await adminApi.updateGatewayBinding(bEditingId.value, {
        priority: Number.isNaN(priority) ? 0 : priority,
        min_amount: numOrNull(bForm.value.min_amount),
        max_amount: numOrNull(bForm.value.max_amount),
        currency: bForm.value.currency.trim(),
        status: bForm.value.status,
        notes: bForm.value.notes.trim(),
      });
    } else {
      await adminApi.createGatewayBinding({
        merchant_id: Number(bForm.value.merchant_id),
        provider_id: Number(bForm.value.provider_id),
        channel_type: bForm.value.channel_type,
        priority: Number.isNaN(priority) ? 0 : priority,
        min_amount: numOrNull(bForm.value.min_amount),
        max_amount: numOrNull(bForm.value.max_amount),
        currency: bForm.value.currency.trim(),
        status: bForm.value.status,
        notes: bForm.value.notes.trim(),
      });
    }
    bFormOpen.value = false;
    await loadBindings();
  } catch (e) {
    bFormError.value = e?.message || t('mGatewayChannels.saveFailed');
  } finally {
    bSaving.value = false;
  }
}

async function removeBinding(b) {
  const mName = b.merchant_name || t('mGatewayChannels.merchantHash', { n: b.merchant_id });
  if (!window.confirm(t('mGatewayChannels.confirmDeleteBinding', { a: mName, b: b.provider_name || '' }))) return;
  try {
    await adminApi.deleteGatewayBinding(b.id);
    await loadBindings();
  } catch (e) {
    alert(e?.message || t('mGatewayChannels.deleteFailed'));
  }
}

// ----------------------------------------------------
// FEES TAB STATE & METHODS
// ----------------------------------------------------
const feesTab = ref('global');

const feeChannelLabel = (c) => c === 'payout' ? t('mGatewayChannels.chPayout') : c === 'deposit' ? t('mGatewayChannels.chDeposit') : c;
const feeTypeLabel = (ft) => ({ fixed: t('mGatewayChannels.ftFixed'), percent: t('mGatewayChannels.ftPercent'), mixed: t('mGatewayChannels.ftMixed') }[ft] || ft);

// Global Fees Rules
const globalRules = ref([]);
const gLoading = ref(false);
const gError = ref('');
const gChannel = ref('');
const gSaving = ref(false);
const gForm = reactive({
  open: false, id: null, provider_id: null, channel_type: 'payout',
  payment_method: '', fee_type: 'fixed', fixed_fee: 0, percent_fee_pct: 0,
  min_fee: '', max_fee: '', currency: 'CNY', enabled: 1, err: '',
});

async function loadGlobalFees() {
  gLoading.value = true;
  gError.value = '';
  try {
    const q = {};
    if (gChannel.value) q.channel_type = gChannel.value;
    globalRules.value = await adminApi.getFeeRules(q) || [];
  } catch (e) {
    gError.value = e.message || t('mGatewayChannels.loadFailed');
  } finally {
    gLoading.value = false;
  }
}

function openGlobalFeesForm(r) {
  gForm.err = '';
  if (r) {
    gForm.open = true;
    gForm.id = r.id;
    gForm.provider_id = r.provider_id;
    gForm.channel_type = r.channel_type;
    gForm.payment_method = r.payment_method || '';
    gForm.fee_type = r.fee_type;
    gForm.fixed_fee = r.fixed_fee;
    gForm.percent_fee_pct = Number(r.percent_fee) * 100;
    gForm.min_fee = r.min_fee ?? '';
    gForm.max_fee = r.max_fee ?? '';
    gForm.currency = r.currency || 'CNY';
    gForm.enabled = r.enabled ? 1 : 0;
  } else {
    gForm.open = true;
    gForm.id = null;
    gForm.provider_id = null;
    gForm.channel_type = 'payout';
    gForm.payment_method = '';
    gForm.fee_type = 'fixed';
    gForm.fixed_fee = 0;
    gForm.percent_fee_pct = 0;
    gForm.min_fee = '';
    gForm.max_fee = '';
    gForm.currency = 'CNY';
    gForm.enabled = 1;
  }
}

async function saveGlobalFee() {
  gForm.err = '';
  gSaving.value = true;
  try {
    const percent_fee = Number(gForm.percent_fee_pct || 0) / 100;
    if (gForm.id) {
      await adminApi.updateFeeRule(gForm.id, {
        fee_type: gForm.fee_type,
        fixed_fee: Number(gForm.fixed_fee || 0),
        percent_fee,
        min_fee: numOrNull(gForm.min_fee),
        max_fee: numOrNull(gForm.max_fee),
        currency: gForm.currency,
        payment_method: gForm.payment_method || null,
        enabled: gForm.enabled,
      });
    } else {
      if (!gForm.provider_id) {
        gForm.err = t('mGatewayChannels.errSelectProviderShort');
        gSaving.value = false;
        return;
      }
      await adminApi.createFeeRule({
        provider_id: Number(gForm.provider_id),
        channel_type: gForm.channel_type,
        payment_method: gForm.payment_method || null,
        fee_type: gForm.fee_type,
        fixed_fee: Number(gForm.fixed_fee || 0),
        percent_fee,
        min_fee: numOrNull(gForm.min_fee),
        max_fee: numOrNull(gForm.max_fee),
        currency: gForm.currency,
      });
    }
    gForm.open = false;
    await loadGlobalFees();
  } catch (e) {
    gForm.err = e.message || t('mGatewayChannels.saveFailed');
  } finally {
    gSaving.value = false;
  }
}

async function delGlobalFee(r) {
  if (!window.confirm(t('mGatewayChannels.confirmDelGlobal'))) return;
  try {
    await adminApi.deleteFeeRule(r.id);
    await loadGlobalFees();
  } catch (e) {
    alert(e.message || t('mGatewayChannels.deleteFailed'));
  }
}

// Merchant Fees Rules
const merchantRules = ref([]);
const mLoading = ref(false);
const mError = ref('');
const mFilterMerchant = ref('');
const mChannel = ref('');
const mSaving = ref(false);
const mForm = reactive({
  open: false, id: null, merchant_id: '', channel_type: 'payout',
  payment_method: '', min_amount: '', max_amount: '', fee_type: 'percent',
  percent_fee_pct: 0, fixed_fee: 0, min_fee: '', max_fee: '', priority: 0,
  enabled: true, notes: '', err: '',
});

const calc = reactive({
  merchant_id: '', channel_type: 'payout', payment_method: '', amount: '',
  loading: false, err: '', result: null,
});

async function loadMerchantRules() {
  mLoading.value = true;
  mError.value = '';
  try {
    const q = {};
    if (mFilterMerchant.value) q.merchant_id = mFilterMerchant.value;
    if (mChannel.value) q.channel_type = mChannel.value;
    merchantRules.value = await adminApi.getMerchantFeeRules(q) || [];
  } catch (e) {
    mError.value = e.message || t('mGatewayChannels.loadFailed');
  } finally {
    mLoading.value = false;
  }
}

function openMerchantForm(r) {
  mForm.err = '';
  if (r) {
    Object.assign(mForm, {
      open: true, id: r.id, merchant_id: r.merchant_id, channel_type: r.channel_type,
      payment_method: r.payment_method || '', min_amount: r.min_amount ?? '',
      max_amount: r.max_amount ?? '', fee_type: r.fee_type,
      percent_fee_pct: Number(r.percent_fee) * 100, fixed_fee: r.fixed_fee,
      min_fee: r.min_fee ?? '', max_fee: r.max_fee ?? '', priority: r.priority ?? 0,
      enabled: !!r.enabled, notes: r.notes || '',
    });
  } else {
    Object.assign(mForm, {
      open: true, id: null, merchant_id: mFilterMerchant.value || '', channel_type: 'payout',
      payment_method: '', min_amount: '', max_amount: '', fee_type: 'percent',
      percent_fee_pct: 0, fixed_fee: 0, min_fee: '', max_fee: '', priority: 0,
      enabled: true, notes: '',
    });
  }
}

async function saveMerchantFee() {
  mForm.err = '';
  if (!mForm.merchant_id) {
    mForm.err = t('mGatewayChannels.errSelectMerchant');
    return;
  }
  mSaving.value = true;
  try {
    const payload = {
      merchant_id: mForm.merchant_id,
      channel_type: mForm.channel_type,
      payment_method: mForm.payment_method || null,
      min_amount: numOrNull(mForm.min_amount),
      max_amount: numOrNull(mForm.max_amount),
      fee_type: mForm.fee_type,
      percent_fee: Number(mForm.percent_fee_pct || 0) / 100,
      fixed_fee: Number(mForm.fixed_fee || 0),
      min_fee: numOrNull(mForm.min_fee),
      max_fee: numOrNull(mForm.max_fee),
      priority: Number(mForm.priority || 0),
      enabled: mForm.enabled,
      notes: mForm.notes || null,
    };
    if (mForm.id) await adminApi.updateMerchantFeeRule(mForm.id, payload);
    else await adminApi.createMerchantFeeRule(payload);
    mForm.open = false;
    await loadMerchantRules();
  } catch (e) {
    mForm.err = e.message || t('mGatewayChannels.saveFailed');
  } finally {
    mSaving.value = false;
  }
}

async function delMerchantFee(r) {
  if (!window.confirm(t('mGatewayChannels.confirmDelMerchant'))) return;
  try {
    await adminApi.deleteMerchantFeeRule(r.id);
    await loadMerchantRules();
  } catch (e) {
    alert(e.message || t('mGatewayChannels.deleteFailed'));
  }
}

async function runCalc() {
  calc.err = '';
  calc.result = null;
  if (!calc.merchant_id) {
    calc.err = t('mGatewayChannels.errSelectMerchant');
    return;
  }
  if (calc.amount === '' || calc.amount == null) {
    calc.err = t('mGatewayChannels.errNeedAmount');
    return;
  }
  calc.loading = true;
  try {
    calc.result = await adminApi.calculateMerchantFee({
      merchant_id: calc.merchant_id,
      channel_type: calc.channel_type,
      payment_method: calc.payment_method || null,
      amount: Number(calc.amount),
    });
  } catch (e) {
    calc.err = e.message || t('mGatewayChannels.calcFailed');
  } finally {
    calc.loading = false;
  }
}

// ----------------------------------------------------
// TAB SWITCHING WATCHER
// ----------------------------------------------------
function switchTab(tab) {
  activeTab.value = tab;
}

watch(activeTab, (newTab) => {
  if (newTab === 'providers') {
    loadProviders();
  } else if (newTab === 'credentials') {
    loadCredentials();
  } else if (newTab === 'bindings') {
    loadBindings();
  } else if (newTab === 'fees') {
    loadGlobalFees();
    loadMerchantRules();
  }
});

onMounted(async () => {
  // Load initial providers & cache them
  await loadProviders();

  // Load merchants lookup for credentials/bindings/fees
  try {
    const res = await adminApi.merchants({ page_size: 200 });
    merchantsLookup.value = res?.list || [];
  } catch (e) {}

  // Run initial tab load
  if (activeTab.value === 'providers') loadProviders();
});
</script>

<style scoped>
.m-page {
  background: #f4f7f6;
  min-height: 100dvh;
  display: flex;
  flex-direction: column;
}
.m-top {
  display: flex;
  align-items: center;
  height: 50px;
  background: #0f766e;
  color: #fff;
  padding: 0 8px;
}
.m-top__back {
  background: none;
  border: none;
  color: #fff;
  font-size: 16px;
  padding: 6px 8px;
}
.m-top__title {
  flex: 1;
  text-align: center;
  font-size: 17px;
  font-weight: 600;
}
.m-top__spacer {
  width: 56px;
}
.m-tabs {
  display: flex;
  background: #fff;
  border-bottom: 1px solid #e2e8f0;
}
.m-tab {
  flex: 1;
  height: 44px;
  background: none;
  border: none;
  border-bottom: 2px solid transparent;
  font-size: 14px;
  color: #5a6478;
  font-weight: 500;
}
.m-tab.active {
  color: #0f766e;
  border-bottom-color: #0f766e;
  font-weight: 600;
}
.m-body {
  flex: 1;
  padding: 14px;
  overflow-y: auto;
}

.card {
  background: #fff;
  border-radius: 14px;
  padding: 14px;
  margin-bottom: 12px;
  box-shadow: 0 2px 8px rgba(15, 118, 110, 0.06);
}

.tabs {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
}
.tab {
  flex: 1;
  height: 38px;
  border: 1px solid #d8dce6;
  background: #fff;
  border-radius: 10px;
  font-size: 14px;
  color: #5a6478;
}
.tab.active {
  background: #0f766e;
  color: #fff;
  border-color: #0f766e;
}

.filters {
  display: flex;
  gap: 8px;
  margin-bottom: 10px;
}
.filters .inp {
  flex: 1;
  min-width: 100px;
}

.inp {
  width: 100%;
  height: 44px;
  border: 1px solid #d8dce6;
  border-radius: 10px;
  padding: 0 12px;
  font-size: 16px;
  box-sizing: border-box;
  background: #fff;
  color: #134e4a;
}
.inp:focus {
  outline: none;
  border-color: #0f766e;
}
.inp:disabled {
  background: #f1f3f5;
  color: #8a93a6;
}
.inp--area {
  height: auto;
  padding: 10px 12px;
  resize: vertical;
}

.lab {
  display: block;
  font-size: 13px;
  color: #5a6478;
  margin: 10px 0 4px;
}
.hint {
  font-size: 12px;
  color: #8a93a6;
  margin-top: 4px;
}

.form-title {
  font-size: 16px;
  font-weight: 600;
  color: #134e4a;
  margin-bottom: 6px;
}
.field {
  margin-bottom: 10px;
}
.field label {
  display: block;
  font-size: 13px;
  color: #5a6478;
  margin-bottom: 4px;
}
.form-actions {
  display: flex;
  gap: 10px;
  margin-top: 14px;
}
.form-actions .btn {
  flex: 1;
}

.btn {
  height: 44px;
  border-radius: 10px;
  font-size: 15px;
  border: 1px solid transparent;
  padding: 0 14px;
}
.btn--block {
  width: 100%;
}
.btn--sm {
  height: 36px;
  font-size: 13px;
  padding: 0 12px;
}
.btn--primary {
  background: #0f766e;
  color: #fff;
}
.btn--ghost {
  background: #fff;
  color: #5a6478;
  border: 1px solid #d8dce6;
}
.btn--danger {
  background: #e64340;
  color: #fff;
}
.btn:disabled {
  opacity: 0.6;
}

.btn-primary {
  background: #0f766e;
  color: #fff;
  border: none;
  border-radius: 10px;
  height: 40px;
  padding: 0 16px;
  font-size: 15px;
}
.btn-primary:disabled {
  opacity: .6;
}
.btn-secondary {
  background: #fff;
  color: #0f766e;
  border: 1px solid #0f766e;
  border-radius: 10px;
  height: 40px;
  padding: 0 16px;
  font-size: 15px;
}
.btn-danger {
  background: #e64340;
  color: #fff;
  border: none;
  border-radius: 10px;
  height: 40px;
  padding: 0 16px;
  font-size: 15px;
}

.item__head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}
.item__name {
  font-size: 16px;
  font-weight: 600;
  color: #134e4a;
}
.item__code {
  font-size: 12px;
  color: #8a93a6;
  margin-top: 2px;
}
.item__row {
  margin-top: 8px;
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
}
.item__meta {
  display: flex;
  gap: 16px;
  margin-top: 8px;
  font-size: 13px;
  color: #5a6478;
}
.item__secret {
  margin-top: 8px;
  font-size: 13px;
  color: #5a6478;
  background: #f6f8f8;
  border-radius: 8px;
  padding: 8px 10px;
  letter-spacing: 1px;
}
.item__time {
  margin-top: 8px;
  font-size: 12px;
  color: #8a93a6;
}
.item__notes {
  margin-top: 8px;
  font-size: 13px;
  color: #5a6478;
  background: #f6f8f8;
  border-radius: 8px;
  padding: 8px 10px;
}
.item__actions {
  margin-top: 10px;
  display: flex;
  justify-content: flex-end;
  gap: 8px;
}

.row-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}
.name {
  font-size: 16px;
  font-weight: 600;
  color: #134e4a;
}
.meta {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  margin-bottom: 8px;
}

.chip {
  display: inline-block;
  border-radius: 999px;
  background: #e6f3f1;
  color: #0f766e;
  font-size: 12px;
  padding: 2px 8px;
}
.chip--type {
  background: #e6f3f1;
  color: #0f766e;
}
.chip--ok {
  background: #e6f7f0;
  color: #0e8a63;
}
.chip--danger {
  background: #fdeaea;
  color: #e64340;
}
.chip--warn {
  background: #fff4e5;
  color: #d98300;
}
.chip.ok {
  background: #e6f7f0;
  color: #0e8a63;
}
.chip.danger {
  background: #fdeaea;
  color: #e64340;
}

.kv {
  display: flex;
  justify-content: space-between;
  font-size: 14px;
  padding: 3px 0;
}
.kv span {
  color: #8a93a6;
}
.kv b {
  color: #134e4a;
  font-weight: 600;
}

.card-actions {
  display: flex;
  gap: 8px;
  margin-top: 10px;
}
.calc-result {
  margin-top: 10px;
  padding-top: 8px;
  border-top: 1px dashed #d8dce6;
}

.info {
  text-align: center;
  color: #8a93a6;
  padding: 18px;
}
.muted {
  color: #8a93a6;
  font-size: 14px;
}
.center {
  text-align: center;
  padding: 24px 0;
}
.err {
  color: #e64340;
  font-size: 14px;
  margin: 8px 0;
}
</style>
