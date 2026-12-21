<template>
  <div class="stack gcs">
    <!-- 概览卡片 -->
    <div class="stat-cards">
      <div class="stat-card"><div class="stat-value">{{ stats.online_devices }}<span class="sc-sub"> / {{ stats.numbers }}</span></div><div class="stat-label">{{ $t('gcashSms.onlineDevicesCards') }}</div></div>
      <div class="stat-card"><div class="stat-value">₱ {{ money(stats.total_balance) }}</div><div class="stat-label">{{ $t('gcashSms.totalBalance') }}</div></div>
      <div class="stat-card"><div class="stat-value">₱ {{ money(stats.total_limit) }}</div><div class="stat-label">{{ $t('gcashSms.poolLimitLabel') }}</div></div>
      <div class="stat-card"><div class="stat-value">₱ {{ money(stats.total_remaining) }}</div><div class="stat-label">{{ $t('gcashSms.poolRemLabel') }}</div></div>
      <div class="stat-card sc-click" :class="{ 'sc-on': tab === 'cards' && cardFilter === 'warn' }" :title="$t('gcashSms.jumpWarnCards')" @click="showWarnCards"><div class="stat-value" :class="{ 'v-amber': stats.warning_cards_count > 0 }">{{ stats.warning_cards_count }}</div><div class="stat-label">{{ $t('gcashSms.warningCardsLabel') }}</div></div>
      <div class="stat-card sc-click" :class="{ 'sc-on': tab === 'sms' && activeSmsChip === 'topup' }" :title="$t('gcashSms.jumpTopupSms')" @click="goSms('topup')"><div class="stat-value">{{ stats.topup_today }}</div><div class="stat-label">{{ $t('gcashSms.topupSmsToday') }}</div></div>
      <div class="stat-card sc-click" :class="{ 'sc-on': tab === 'sms' && activeSmsChip === 'pending' }" :title="$t('gcashSms.jumpPendingSms')" @click="goSms('pending')"><div class="stat-value" :class="{ 'v-amber': stats.pending > 0 }">{{ stats.pending }}</div><div class="stat-label">{{ $t('gcashSms.pendingReply') }}</div></div>
    </div>

    <!-- Tab 导航 + 自动回复开关 -->
    <div class="panel gcs-toolbar">
      <div class="tabs">
        <button v-for="t in tabs" :key="t.k" class="tab" :class="{ on: tab === t.k }" @click="tab = t.k">{{ $t(t.labelKey) }}</button>
      </div>
      <div class="spacer"></div>
      <label class="auto-switch" :title="settings.auto_reply_enabled ? $t('gcashSms.autoReplyOnTip') : $t('gcashSms.autoReplyOffTip')">
        <span class="lbl">{{ $t('gcashSms.autoReply') }}</span>
        <span class="sw" :class="{ on: !!settings.auto_reply_enabled }"><input type="checkbox" :checked="!!settings.auto_reply_enabled" @change="toggleAuto($event.target.checked)" /><span class="knob"></span></span>
        <span class="state" :class="{ on: !!settings.auto_reply_enabled }">{{ settings.auto_reply_enabled ? $t('common.on') : $t('common.off') }}</span>
      </label>
      <button @click="refreshAll" :disabled="loading">{{ loading ? $t('gcashSms.refreshing') : $t('common.refresh') }}</button>
    </div>

    <!-- ══ Tab 1: 设备列表 ══ -->
    <template v-if="tab === 'cards'">
      <div class="panel bar">
        <button class="btn-preset btn-emerald" @click="openNumberEdit(null)">{{ $t('gcashSms.addCard') }}</button>
        <button class="btn-preset btn-indigo" @click="openSwitch">{{ $t('gcashSms.switchCard') }}</button>
        <button class="btn-preset btn-sky" @click="openScan">{{ $t('gcashSms.scanCard') }}</button>
        <button class="btn-preset btn-amber" :disabled="!selIccids.length" @click="batchResetQuota">{{ $t('gcashSms.batchResetLimit', { n: selIccids.length }) }}</button>
        <button class="btn-preset btn-rose" :disabled="!selIccids.length" @click="batchDeleteCards">{{ $t('gcashSms.deleteSelected', { n: selIccids.length }) }}</button>
        <button class="btn-preset" @click="cleanupPlaceholders">🧹 {{ $t('gcashSms.cleanupPlaceholders') }}</button>
        <div class="spacer"></div>
        <input class="quick-search" v-model.trim="cardSearch" :placeholder="$t('gcashSms.quickSearchPh')" />
        <span v-if="cardSearchActive" class="muted search-hits">{{ $t('gcashSms.searchHits', { n: searchHitCount }) }}</span>
        <button v-if="cardSearchActive" class="link" @click="cardSearch = ''">✕ {{ $t('gcashSms.clearFilter') }}</button>
      </div>
      <div v-if="cardFilter === 'warn'" class="panel filter-note">
        <span>⚠️ {{ $t('gcashSms.warnFilterOn') }}</span>
        <button class="link" @click="cardFilter = 'all'">{{ $t('gcashSms.clearFilter') }}</button>
      </div>
      <div class="panel" style="overflow-x:auto">
        <!-- 按设备分组，展开后每台 16 个卡槽；有卡显示号码，空槽留空；未分槽卡接在同一张表后面 -->
        <div v-if="!booted" class="sk-wrap"><div v-for="i in 4" :key="i" class="sk-line"></div></div>
        <template v-else>
        <div v-for="(g, idx) in deviceGroups" :key="g.device_code || '_'" class="dev-group" :class="'dev-theme-' + (idx % 4)">
          <div class="dev-head" @click="toggleDev(g.device_code)">
            <span class="caret" :class="{ open: isDevOpen(g.device_code) }">{{ isDevOpen(g.device_code) ? '▾ ' + $t('gcashSms.collapse') : '▸ ' + $t('gcashSms.expand') }}</span>
            <span v-if="!g.isOffline" class="dot" :class="g.deviceOnline ? 'on' : 'off'"></span>
            <b v-if="g.isOffline">📴 {{ $t('gcashSms.offlineGroup') }}</b>
            <b v-else>{{ g.custom_name || g.device_name || g.device_code || $t('gcashSms.unknownDevice') }}</b>
            <span class="muted mono" v-if="g.device_code && !g.isOffline">{{ g.custom_name ? (g.device_name ? `${g.device_name} · ${g.device_code}` : g.device_code) : g.device_code }}</span>
            <span v-if="!g.isOffline" class="pill" :class="g.deviceOnline ? 'ok' : ''">{{ g.deviceOnline ? $t('gcashSms.online') : $t('gcashSms.offline') }}</span>
            <span v-else class="pill">{{ $t('gcashSms.offlineGroupTag') }}</span>
            <span class="muted">{{ $t('gcashSms.cardsCount', { n: g.count }) }}</span>
            <span v-if="g.activeCard" class="pill active-pill" :title="$t('gcashSms.activeCardTitle')">{{ $t('gcashSms.onlineCardPrefix') }}{{ fmtMobile(g.activeCard.sim_number) || $t('gcashSms.slotN', { n: g.activeCard.slot }) }}<template v-if="g.activeCard.slot">{{ $t('gcashSms.slotSep', { n: g.activeCard.slot }) }}</template></span>
            <span class="spacer"></span>
            <template v-if="!g.isOffline && !g.isCatPool">
              <button class="link" @click.stop="openScanFor(g.device_code)" :disabled="!g.device_code">{{ $t('gcashSms.scanCard') }}</button>
              <button class="link" @click.stop="openRemote({ device_code: g.device_code })" :disabled="!g.device_code">{{ $t('gcashSms.remote') }}</button>
              <button class="link" @click.stop="openDeviceName(g)" :disabled="!g.device_code">⚙️ {{ $t('gcashSms.setName') }}</button>
            </template>
            <template v-else-if="!g.isOffline">
              <button class="link" @click.stop="openDeviceName(g)" :disabled="!g.device_code">⚙️ {{ $t('gcashSms.setName') }}</button>
            </template>
            <button v-if="!g.isOffline && g.count === 0" class="link danger" @click.stop="deleteDevice(g)" :disabled="!g.device_code">🗑 {{ $t('gcashSms.deleteDevice') }}</button>
            <button v-if="g.isOffline" class="link" @click.stop="openAddManual()">➕ {{ $t('gcashSms.addManualGcash') }}</button>
          </div>
          <div v-show="isDevOpen(g.device_code) || cardSearchActive" class="dev-body">
            <table class="gcs-table slots">
              <thead>
                <tr>
                  <th style="width:52px">{{ $t('gcashSms.colSlot') }}</th>
                  <th style="width:36px"></th>
                  <th style="width:160px">{{ $t('gcashSms.colGcashAccount') }}</th>
                  <th style="min-width:210px">{{ $t('gcashSms.colLimitQuota') }}</th>
                  <th style="width:110px">{{ $t('common.balance') }}</th>
                  <th style="min-width:260px; width:40%;">{{ $t('gcashSms.colBindGpo') }}</th>
                  <th style="width:130px; text-align:left;">{{ $t('common.actions') }}</th>
                </tr>
              </thead>
              <tbody>
                <template v-for="row in g.rows" :key="row.key">
                  <tr v-if="row.sepBefore" class="sep-row"><td colspan="7">{{ $t('gcashSms.unslottedLabel') }}</td></tr>
                  <tr :class="{ filled: !!row.card }">
                    <td class="slot-no" :class="{ muted: !row.slot }">{{ row.slot ? $t('gcashSms.slotN', { n: row.slot }) : '—' }}</td>
                    <template v-if="row.card">
                      <td><input type="checkbox" :value="row.card.iccid" v-model="selIccids" /></td>
                      <td class="mono nowrap">
                        <b>{{ fmtMobile(row.card.sim_number) || '—' }}</b>
                        <span v-if="row.card.card_online" class="pill active-pill">{{ $t('gcashSms.onlineTag') }}</span>
                        <button v-else-if="row.slot && !g.isCatPool" class="link online-btn-inline" @click="quickOnline(g.device_code, row.slot)" :title="$t('gcashSms.goOnline')">⚡{{ $t('gcashSms.goOnline') }}</button>
                        <div v-if="row.card.holder_name" class="holder-name-view" :title="$t('gcashSms.recipientName')">👤 {{ row.card.holder_name }}</div>
                        <div v-if="row.card.tags" class="card-tags">
                          <span v-for="tg in splitTags(row.card.tags)" :key="tg" class="card-tag" :style="tagColor(tg)">{{ tg }}</span>
                        </div>
                      </td>
                      <td class="limit-col-cell clickable-cell" @click="openLimitEdit(row.card)" :title="$t('gcashSms.editLimitTip')">
                        <div class="limit-info-sub">
                          <div class="limit-line"><span class="lbl">{{ $t('gcashSms.limitLabel') }}:</span> <span class="val val-limit">₱{{ money(row.card.monthly_limit || 500000) }}</span> <span class="edit-icon">✎</span></div>
                          <div class="limit-line">
                            <span class="lbl">{{ $t('gcashSms.usedLabel') }}:</span> <span class="val val-used">₱{{ money(row.card.used_limit || 0) }}</span>
                            <span v-if="hasUsedOverride(row.card)" class="manual-tag" :title="$t('gcashSms.manualOverrideTag')">✎{{ $t('gcashSms.manualFixTag') }}</span>
                          </div>
                          <div class="limit-line">
                            <span class="lbl">{{ $t('gcashSms.remLabel') }}:</span> <span class="val val-rem" :class="limitColorClass(row.card)">₱{{ money(row.card.remaining_limit ?? 500000) }} ({{ calcLimitPct(row.card) }}%)</span>
                          </div>
                        </div>
                      </td>
                      <td class="bal">₱{{ money(row.card.current_balance) }}<span v-if="row.card.balance_manual" class="manual" :title="$t('gcashSms.manualTag')">✎</span><span v-else-if="row.card.balance_source==='funding'" class="manual" :title="$t('gcashSms.balanceFundingTag')">💸</span>
                        <div v-if="fundingLatest[row.card.sim_number]" class="fund-last" :class="'fund-' + fundingLatest[row.card.sim_number].status" :title="$t('gcashSms.fundLastTip', { no: fundingLatest[row.card.sim_number].request_no, at: fmtTime(fundingLatest[row.card.sim_number].created_at) })" @click="openFunding(row.card)">
                          💸 ₱{{ money(fundingLatest[row.card.sim_number].amount) }} · {{ fundStatusLabel(fundingLatest[row.card.sim_number].status) }}
                        </div>
                      </td>
                      <td>
                        <template v-if="(row.card.bound_accounts || []).length">
                          <span v-for="a in row.card.bound_accounts" :key="a.gpo_account_id" class="pill ok clickable gpo-pill" :class="gpoBalClass(a)" :title="gpoBalOverMax(a) ? $t('protocolAccounts.balanceOverMaxTip') : (gpoBalLow(a) ? $t('protocolAccounts.balanceLowTip') : $t('gcashSms.clickTopup'))" @click="openTopup(row.card, a)">
                            <b class="gpo-bal">₱{{ money(a.last_real_balance ?? a.platform_balance) }}<template v-if="gpoBalLow(a)"> ⚠</template><template v-else-if="gpoBalOverMax(a)"> ↑</template></b>
                            <span class="gpo-name">{{ formatGpoPillLabel(a) }} 💳</span>
                          </span>
                          <button class="btn-act act-bind-sm" :title="$t('gcashSms.rebind')" @click="openBindGpo(row.card)">{{ $t('gcashSms.rebind') }}</button>
                        </template>
                        <button v-else class="btn-act act-bind" @click="openBindGpo(row.card)">+ {{ $t('gcashSms.bindGpo') }}</button>
                      </td>
                      <td class="nowrap act-cell">
                        <button class="btn-act act-blue" @click="viewCard(row.card)">{{ $t('gcashSms.sms') }}</button>
                        <button class="btn-act act-purple" @click="openNumberEdit(row.card)">{{ $t('common.edit') }}</button>
                        <button v-if="can('action.gcash_sms.fund')" class="btn-act act-fund" :title="$t('gcashSms.fundTip')" @click="openFunding(row.card)">💸 {{ $t('gcashSms.fund') }}</button>
                        <button class="btn-act act-note" :class="{ 'has-note': row.card.remark || row.card.tags }" :title="row.card.remark || $t('gcashSms.remarkAdd')" @click="openRemark(row.card)">📝 {{ $t('gcashSms.remarkTags') }}</button>
                        <button class="btn-act act-red" @click="deleteCard(row.card)">{{ $t('common.delete') }}</button>
                        <div v-if="row.card.remark" class="card-remark" :title="row.card.remark">{{ row.card.remark }}</div>
                      </td>
                    </template>
                    <template v-else>
                      <td colspan="6" class="muted slot-empty">{{ $t('gcashSms.slotEmpty') }}<button class="link" @click="openNumberEdit(null)">{{ $t('gcashSms.register') }}</button></td>
                    </template>
                  </tr>
                </template>
              </tbody>
            </table>
          </div>
        </div>
        <div v-if="!deviceGroups.length" class="empty">{{ cardSearchActive ? $t('gcashSms.noSearchHits') : cardFilter === 'warn' ? $t('gcashSms.noWarnCards') : $t('gcashSms.noCards') }}</div>
        </template>
      </div>
    </template>

    <!-- ══ Tab 2: 短信记录 ══ -->
    <template v-else-if="tab === 'sms'">
      <div class="panel filter-bar">
        <button class="chip-btn" :class="{ on: activeSmsChip === 'all' }" @click="setSmsChip('all')">{{ $t('gcashSms.filterAll') }}</button>
        <button class="chip-btn" :class="{ on: activeSmsChip === 'pending' }" @click="setSmsChip('pending')">{{ $t('gcashSms.filterPending') }}</button>
        <button class="chip-btn" :class="{ on: activeSmsChip === 'topup' }" @click="setSmsChip('topup')">{{ $t('gcashSms.filterTopup') }}</button>
        <button class="chip-btn warn-chip" :class="{ on: activeSmsChip === 'parse_failed' }" @click="setSmsChip('parse_failed')">{{ $t('gcashSms.filterParseFailed') }}</button>
        <span class="filter-sep"></span>
        <select v-model="msgFilter.iccid" @change="onMsgFilterChange"><option value="">{{ $t('gcashSms.allCards') }}</option><option v-for="n in numbers" :key="n.iccid" :value="n.iccid">{{ n.sim_number || ('…'+String(n.iccid).slice(-6)) }}</option></select>
        <select v-model="msgFilter.msg_type" @change="onMsgFilterChange"><option value="">{{ $t('gcashSms.allTypes') }}</option><option value="topup">{{ $t('gcashSms.typeTopupReq') }}</option><option value="balance">{{ $t('gcashSms.typeBalanceNotice') }}</option><option value="other">{{ $t('gcashSms.typeOther') }}</option></select>
        <select v-model="msgFilter.reply_status" @change="onMsgFilterChange"><option value="">{{ $t('common.allStatus') }}</option><option value="pending">{{ $t('gcashSms.pendingReply') }}</option><option value="submitted">{{ $t('gcashSms.submittedAwait') }}</option><option value="replied">{{ $t('gcashSms.replied') }}</option><option value="failed">{{ $t('gcashSms.replyFailed') }}</option><option value="none">{{ $t('gcashSms.noReplyNeeded') }}</option></select>
        <input class="kw" v-model.trim="msgFilter.keyword" :placeholder="$t('gcashSms.searchPlaceholder')" @keyup.enter="loadMsgs(1)" />
        <button @click="loadMsgs(1)">{{ $t('gcashSms.query') }}</button>
        <button class="danger" :disabled="!selMsgIds.length" @click="batchDeleteMsgs">{{ $t('gcashSms.deleteSelected', { n: selMsgIds.length }) }}</button>
      </div>
      <div class="panel" style="overflow-x:auto">
        <table class="gcs-table">
          <thead><tr>
            <th><input type="checkbox" :checked="allMsgsChecked" @change="toggleAllMsgs($event.target.checked)" /></th>
            <th>{{ $t('common.time') }}</th><th>{{ $t('gcashSms.colCard') }}</th><th>{{ $t('gcashSms.sender') }}</th><th>{{ $t('gcashSms.content') }}</th><th>{{ $t('gcashSms.colType') }}</th><th>{{ $t('gcashSms.parsed') }}</th><th>{{ $t('gcashSms.replyStatus') }}</th><th></th>
          </tr></thead>
          <tbody>
            <tr v-for="m in msgs" :key="m.id" :class="{ 'parse-failed-row': m.msg_type === 'topup' && (!m.parsed_amount || !m.parsed_ref) }">
              <td><input type="checkbox" :value="m.id" v-model="selMsgIds" /></td>
              <td class="nowrap">{{ fmt(m.received_at || m.created_at) }}</td>
              <td class="mono">{{ m.sim_number || ('…'+String(m.iccid||'').slice(-6)) }}</td>
              <td class="mono">{{ m.from_number || '—' }}</td>
              <td class="content">{{ m.content }}</td>
              <td><span class="pill" :class="'t-'+m.msg_type">{{ typeLabel(m.msg_type) }}</span></td>
              <td>
                <template v-if="m.msg_type==='balance'">{{ $t('gcashSms.parsedBalance', { amount: money(m.parsed_balance) }) }}</template>
                <template v-else-if="m.msg_type==='topup'">
                  <span v-if="!m.parsed_amount || !m.parsed_ref" class="pill err" style="margin-bottom:3px;display:inline-block;">{{ $t('gcashSms.parseFailedBadge') }}</span>
                  <div>₱{{ money(m.parsed_amount) }}<span v-if="m.parsed_ref" class="muted"> {{ $t('gcashSms.refLabel', { ref: m.parsed_ref }) }}</span></div>
                  <div class="reply-preview">{{ $t('gcashSms.replyPrefix') }}<b class="mono">{{ m.reply_content }}</b></div>
                </template>
                <template v-else>—</template>
              </td>
              <td>
                <span v-if="m.msg_type!=='topup'" class="muted">—</span>
                <span v-else-if="m.reply_status==='replied'" class="pill ok">✅ {{ fmt(m.replied_at) }}</span>
                <span v-else-if="m.reply_status==='submitted'" class="pill submitted" :title="$t('gcashSms.submittedTip')">📨 {{ $t('gcashSms.submittedAwait') }}</span>
                <span v-else-if="m.reply_status==='failed'" class="pill err" :title="m.error || ''">❌ <button class="link" @click="doReply(m)">{{ $t('common.retry') }}</button></span>
                <span v-else class="pill warn">⏳ <button class="link" @click="doReply(m)">{{ $t('gcashSms.replyNow') }}</button></span>
                <div v-if="m.gpo_credited" class="gpo-bal">{{ $t('gcashSms.creditedGpo', { amount: money(m.gpo_credit_amount) }) }}</div>
              </td>
              <td><button class="link danger" @click="deleteMsg(m)">{{ $t('common.delete') }}</button></td>
            </tr>
            <tr v-if="msgsLoading && !msgs.length"><td colspan="9" class="empty">{{ $t('common.loading') }}</td></tr>
            <tr v-else-if="!msgs.length"><td colspan="9" class="empty">{{ $t('gcashSms.noSms') }}</td></tr>
          </tbody>
        </table>
      </div>
      <div class="pager" v-if="msgTotal > msgFilter.page_size">
        <button :disabled="msgFilter.page<=1" @click="loadMsgs(msgFilter.page-1)">{{ $t('common.prev') }}</button>
        <span>{{ $t('gcashSms.pageInfo', { page: msgFilter.page, total: Math.ceil(msgTotal/msgFilter.page_size), count: msgTotal }) }}</span>
        <button :disabled="msgFilter.page>=Math.ceil(msgTotal/msgFilter.page_size)" @click="loadMsgs(msgFilter.page+1)">{{ $t('common.next') }}</button>
      </div>
    </template>

    <!-- ══ Tab 3: 切卡记录 ══ -->
    <template v-else-if="tab === 'credits'">
      <div class="panel">
        <div class="sw-head">
          <div class="section-label">{{ $t('gcashSms.switchesTitle') }}</div>
          <span class="spacer"></span>
          <span class="muted">{{ $t('gcashSms.showLatest') }}</span>
          <select v-model.number="switchLimit" @change="loadCredits()"><option :value="50">50</option><option :value="100">100</option><option :value="200">200</option><option :value="500">500</option></select>
        </div>
        <table class="gcs-table"><thead><tr><th>{{ $t('common.time') }}</th><th>{{ $t('gcashSms.device') }}</th><th>{{ $t('gcashSms.targetSlot') }}</th><th>{{ $t('common.status') }}</th><th>{{ $t('gcashSms.resultIccid') }}</th><th>{{ $t('gcashSms.reasonNote') }}</th></tr></thead>
          <tbody>
            <tr v-for="s in switches" :key="s.id">
              <td class="nowrap">{{ fmt(s.created_at) }}</td><td>{{ s.device_code }}</td><td>{{ $t('gcashSms.slotN', { n: s.slot }) }}</td>
              <td><span class="pill" :class="s.status==='success'?'ok':(s.status==='failed'?'err':'warn')">{{ s.status }}</span></td>
              <td class="mono">{{ s.result_iccid || '' }}<span v-if="s.result_changed" class="muted"> {{ $t('gcashSms.changedTag') }}</span></td>
              <td class="muted" style="max-width:260px;white-space:normal">{{ s.error || '' }}</td>
            </tr>
            <tr v-if="switchesLoading && !switches.length"><td colspan="6" class="empty">{{ $t('common.loading') }}</td></tr>
            <tr v-else-if="!switches.length"><td colspan="6" class="empty">{{ $t('gcashSms.noSwitches') }}</td></tr>
          </tbody>
        </table>
      </div>
    </template>

    <!-- ══ Tab 4: 设置 ══ -->
    <template v-else-if="tab === 'settings'">
      <div class="panel set-panel">
        <div class="section-label">{{ $t('gcashSms.autoReplyConfig') }}</div>
        <p class="hint">{{ $t('gcashSms.regexHintPre') }}<code>(?&lt;code&gt;…)</code>{{ $t('gcashSms.regexHintMid') }}<code>(?&lt;balance&gt;…)</code>{{ $t('gcashSms.regexHintPost') }}</p>
        <label>{{ $t('gcashSms.masterSwitch') }}<select v-model.number="form.auto_reply_enabled"><option :value="1">{{ $t('gcashSms.optOn') }}</option><option :value="0">{{ $t('gcashSms.optOff') }}</option></select></label>
        <label>{{ $t('gcashSms.topupRegex') }}<input v-model.trim="form.topup_regex" placeholder="reply\s+CASHOUT\s+(?<code>\d{6})" /></label>
        <label>{{ $t('gcashSms.balanceRegex') }}<input v-model.trim="form.balance_regex" placeholder="balance is\s*P?(?<balance>[0-9,]+\.[0-9]{2})" /></label>
        <label>{{ $t('gcashSms.replyTemplate') }}<input v-model.trim="form.reply_template" placeholder="CASHOUT {code}" /></label>
        <label>{{ $t('gcashSms.replyTo') }}
          <select v-model="form.reply_to_mode">
            <option value="sender">{{ $t('gcashSms.replyToSender') }}</option>
            <option value="fixed">{{ $t('gcashSms.replyToFixed') }}</option>
          </select>
        </label>
        <label v-if="form.reply_to_mode === 'fixed'">{{ $t('gcashSms.replyToNumber') }}
          <input v-model.trim="form.reply_to_number" :placeholder="$t('gcashSms.replyToNumberPh')" style="font-family:monospace" />
          <small class="muted">{{ $t('gcashSms.replyToNumberHint') }}</small>
        </label>
        <label>{{ $t('gcashSms.cooldownSec') }}<input v-model.number="form.cooldown_sec" type="number" min="0" /></label>
        <label>{{ $t('gcashSms.simSwitchSettle') }}<input v-model.number="form.sim_switch_settle_ms" type="number" min="0" step="500" /><small class="muted">{{ $t('gcashSms.simSwitchSettleHint') }}</small></label>
        <div class="row-end"><button @click="saveSettings">{{ $t('gcashSms.saveConfig') }}</button></div>
      </div>
    </template>

    <!-- 卡短信抽屉(Tab1 点“短信”) -->
    <div v-if="drawer" class="gcs-modal" @click.self="drawer = null">
      <div class="gcs-modal-body wide">
        <div class="dh"><div><b class="mono">{{ drawer.sim_number || '—' }}</b> <span class="muted">ICCID …{{ String(drawer.iccid).slice(-8) }}</span> · {{ $t('gcashSms.typeBalanceShort') }} <b>₱ {{ money(drawer.current_balance) }}</b></div><button class="ghost" @click="drawer = null">{{ $t('gcashSms.closeX') }}</button></div>
        <table class="gcs-table"><thead><tr><th>{{ $t('common.time') }}</th><th>{{ $t('gcashSms.sender') }}</th><th>{{ $t('gcashSms.content') }}</th><th>{{ $t('gcashSms.colType') }}</th><th>{{ $t('gcashSms.replyCol') }}</th></tr></thead>
          <tbody>
            <tr v-for="m in drawerMsgs" :key="m.id">
              <td class="nowrap">{{ fmt(m.received_at || m.created_at) }}</td><td class="mono">{{ m.from_number || '—' }}</td>
              <td class="content">{{ m.content }}</td><td><span class="pill" :class="'t-'+m.msg_type">{{ typeLabel(m.msg_type) }}</span></td>
              <td>
                <span v-if="m.msg_type!=='topup'" class="muted">—</span>
                <span v-else-if="m.reply_status==='replied'" class="pill ok">✅</span>
                <span v-else-if="m.reply_status==='submitted'" class="pill submitted" :title="$t('gcashSms.submittedTip')">📨</span>
                <span v-else class="pill warn">⏳ <button class="link" @click="doReply(m, true)">{{ $t('gcashSms.reply') }}</button></span>
              </td>
            </tr>
            <tr v-if="!drawerMsgs.length"><td colspan="5" class="empty">{{ $t('gcashSms.noSms') }}</td></tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- 切卡弹窗 -->
    <div v-if="showSwitch" class="gcs-modal" @click.self="showSwitch = false">
      <div class="gcs-modal-body">
        <h3>{{ $t('gcashSms.switchTitle') }}</h3>
        <label>{{ $t('gcashSms.device') }}<select v-model="switchForm.device_code"><option value="">{{ $t('gcashSms.selectDevice') }}</option><option v-for="d in deviceOptions" :key="d.code" :value="d.code">{{ d.name }} ({{ d.code }})</option></select></label>
        <label>{{ $t('gcashSms.manualDeviceCode') }}<input v-model.trim="switchForm.device_code_manual" :placeholder="$t('gcashSms.manualDevicePh')" /></label>
        <label>{{ $t('gcashSms.slotRange') }}<input v-model.number="switchForm.slot" type="number" min="1" max="16" /></label>
        <div class="row-end"><button class="ghost" @click="showSwitch=false">{{ $t('common.cancel') }}</button><button @click="doSwitch">{{ $t('gcashSms.sendSwitch') }}</button></div>
      </div>
    </div>

    <!-- 扫卡弹窗 -->
    <div v-if="showScan" class="gcs-modal" @click.self="showScan = false">
      <div class="gcs-modal-body">
        <h3>{{ $t('gcashSms.scanTitle') }}</h3>
        <label>{{ $t('gcashSms.device') }}<select v-model="scanForm.device_code"><option value="">{{ $t('gcashSms.selectDevice') }}</option><option v-for="d in deviceOptions" :key="d.code" :value="d.code">{{ d.name }} ({{ d.code }})</option></select></label>
        <label>{{ $t('gcashSms.manualDeviceCode') }}<input v-model.trim="scanForm.device_code_manual" :placeholder="$t('gcashSms.manualDevicePh')" /></label>
        <div class="row">
          <label style="flex:1">{{ $t('gcashSms.fromSlot') }}<input v-model.number="scanForm.from" type="number" min="1" max="16" /></label>
          <label style="flex:1">{{ $t('gcashSms.toSlot') }}<input v-model.number="scanForm.to" type="number" min="1" max="16" /></label>
        </div>
        <p class="muted" style="margin:4px 0 0">{{ $t('gcashSms.scanHint') }}</p>
        <div class="row-end"><button class="ghost" @click="showScan=false">{{ $t('common.cancel') }}</button><button @click="doScan">{{ $t('gcashSms.startScan') }}</button></div>
      </div>
    </div>

    <!-- 远程屏幕弹窗 -->
    <div v-if="showRemote" class="gcs-modal" @click.self="closeRemote">
      <div class="gcs-modal-body remote-body">
        <div class="dh">
          <div>
            <template v-if="remoteMode === 'mirror'">{{ $t('gcashSms.liveMirror') }}</template>
            <template v-else>{{ $t('gcashSms.remoteScreen') }}</template>
            · <b class="mono">{{ remoteDev }}</b>
            <span class="muted" v-if="remoteMode === 'shot' && remoteStale">{{ $t('gcashSms.screenRefreshing') }}</span>
          </div>
          <button class="ghost" @click="closeRemote">{{ $t('gcashSms.closeX') }}</button>
        </div>

        <!-- 实时投屏(ws-scrcpy):可看可控,直接嵌入 -->
        <div v-if="remoteMode === 'mirror'" class="remote-screen mirror">
          <iframe :src="remoteMirrorUrl" allow="autoplay; clipboard-read; clipboard-write" title="live-mirror"></iframe>
        </div>
        <!-- 截图看屏(兜底) -->
        <div v-else class="remote-screen">
          <img v-if="remoteImg" :src="remoteImg" ref="remoteImgEl" @click="tapRemote" @load="onRemoteLoad" alt="screen" />
          <div v-else class="empty">{{ $t('gcashSms.fetchingScreen') }}</div>
        </div>

        <div class="remote-ctrl">
          <template v-if="remoteMode === 'mirror'">
            <span class="muted">{{ $t('gcashSms.liveMirrorHint') }}</span>
            <button class="ghost" @click="startShotMode">{{ $t('gcashSms.useScreenshot') }}</button>
          </template>
          <template v-else>
            <button @click="remoteKey('back')">{{ $t('gcashSms.back') }}</button>
            <button @click="remoteKey('home')">{{ $t('gcashSms.home') }}</button>
            <button @click="reqShot">{{ $t('gcashSms.refreshBtn') }}</button>
            <span class="muted">{{ $t('gcashSms.tapHint') }}</span>
          </template>
        </div>
      </div>
    </div>

    <!-- 充值弹窗(选绑定的 GPO 账号 + 金额) -->
    <div v-if="showTopup" class="gcs-modal" @click.self="showTopup = false">
      <div class="gcs-modal-body">
        <h3>{{ $t('gcashSms.topupGpoTitle') }}</h3>
        <!-- 提交成功后不自动关窗:轮询显示实时状态,手动关闭 -->
        <template v-if="topupDone">
          <div class="topup-done">
            <div class="done-icon">{{ topupStatusView.icon }}</div>
            <b class="done-title" :class="topupStatusView.cls">{{ topupStatusView.text }}</b>
            <p class="done-detail mono">₱{{ money(topupDone.amount) }} → {{ topupDone.mobile }}</p>
            <p class="hint">{{ $t('gcashSms.topupDoneAcc') }}{{ topupDone.account }}</p>
            <p class="hint">{{ $t('gcashSms.topupDoneTrack') }}</p>
          </div>
          <div class="row-end"><button @click="showTopup = false">{{ $t('common.close') }}</button></div>
        </template>
        <template v-else>
        <p class="hint">{{ $t('gcashSms.topupDescPre') }}<b class="mono">{{ topupForm.sim_number || ('…'+String(topupForm.iccid).slice(-6)) }}</b>{{ $t('gcashSms.topupDescPost') }}</p>
        <!-- 所选 GPO 账号登录状态 + 一键登录(离线先登录再充值) -->
        <div v-if="selectedTopupAcc" class="gpo-login-row" :class="selectedTopupAcc.gpo_session_at ? 'is-on' : 'is-off'">
          <span class="dot" :class="selectedTopupAcc.gpo_session_at ? 'on' : 'off'"></span>
          <span class="st-label">{{ $t('gcashSms.loginStatus') }}</span>
          <template v-if="selectedTopupAcc.gpo_session_at">
            <b class="st-on">{{ $t('gcashSms.loggedIn') }}</b>
            <span class="muted">{{ fmt(selectedTopupAcc.gpo_session_at) }}</span>
          </template>
          <b v-else class="st-off">{{ $t('gcashSms.notLoggedIn') }}</b>
          <span class="spacer"></span>
          <button class="btn-login" :class="{ ghosted: !!selectedTopupAcc.gpo_session_at }" :disabled="topupLogin.loading" @click="doTopupLogin">
            {{ topupLogin.loading ? $t('gcashSms.loggingIn') : (selectedTopupAcc.gpo_session_at ? $t('gcashSms.reloginBtn') : $t('gcashSms.loginBtn')) }}
          </button>
        </div>
        <div v-if="topupLogin.otp" class="otp-row">
          <input v-model.trim="topupLogin.code" maxlength="6" inputmode="numeric" :placeholder="$t('gcashSms.otpCodePh')" @keyup.enter="doTopupVerifyOtp" />
          <button :disabled="topupLogin.verifying" @click="doTopupVerifyOtp">{{ topupLogin.verifying ? $t('gcashSms.verifying') : $t('gcashSms.verifyOtp') }}</button>
        </div>
        <label>{{ $t('gcashSms.targetGpoAccount') }}
          <!-- 从某个 GPO 药丸点进来 → 目标账号锁定为该账号,不可换 -->
          <div v-if="topupForm.locked && selectedTopupAcc" class="fixed-acc">🔒 {{ formatGpoLabel(selectedTopupAcc) }}</div>
          <select v-else v-model="topupForm.gpo_account_id">
            <option value="">{{ $t('gcashSms.selectAccount') }}</option>
            <option v-for="a in topupForm.accounts" :key="a.gpo_account_id" :value="a.gpo_account_id">{{ formatGpoLabel(a) }}</option>
          </select>
        </label>
        <label>{{ $t('gcashSms.recipientMobile') }}
          <input v-model.trim="topupForm.customer_mobile" type="tel" inputmode="tel" style="font-family:monospace" placeholder="09xxxxxxxxx" />
          <small class="hint">{{ $t('gcashSms.recipientMobileHint') }}</small>
        </label>
        <label>{{ $t('gcashSms.recipientName') }}
          <div style="display:flex;gap:6px">
            <input v-model.trim="topupForm.account_name" placeholder="Account holder name" style="flex:1" />
            <button type="button" class="ghost" style="white-space:nowrap;font-size:12px" @click="topupForm.account_name = randomFilipinoName()">{{ $t('gcashSms.randomName') }}</button>
          </div>
        </label>
        <label>{{ $t('gcashSms.topupAmount') }}<input v-model="topupForm.amount" type="number" step="0.01" min="0" :placeholder="$t('gcashSms.topupAmountPh')" /></label>
        <p v-if="selectedTopupAcc && !selectedTopupAcc.gpo_session_at" class="hint" style="color:#d97706">⚠ {{ $t('gcashSms.needLoginFirst') }}</p>
        <div class="row-end"><button class="ghost" @click="showTopup=false">{{ $t('common.cancel') }}</button><button :disabled="(!!selectedTopupAcc && !selectedTopupAcc.gpo_session_at) || topupSubmitting" :title="selectedTopupAcc && !selectedTopupAcc.gpo_session_at ? $t('gcashSms.needLoginFirst') : ''" @click="doTopup">{{ topupSubmitting ? $t('gcashSms.submitting') : $t('gcashSms.startTopup') }}</button></div>
        <p class="hint" style="margin-top:10px">{{ $t('gcashSms.topupFlowPre') }}<b>{{ $t('gcashSms.topupFlowBold') }}</b>{{ $t('gcashSms.topupFlowPost') }}</p>
        </template>
      </div>
    </div>

    <!-- 绑定 GPO 弹窗(卡列表一键绑定) -->
    <div v-if="showBindGpo" class="gcs-modal" @click.self="showBindGpo = false">
      <div class="gcs-modal-body">
        <h3>{{ $t('gcashSms.bindGpoTitle') }}</h3>
        <p class="muted" style="margin:0 0 8px">{{ $t('gcashSms.bindGpoDesc', { card: bindForm.sim_number || bindForm.iccid }) }}</p>
        <div class="bind-search">
          <input v-model.trim="bindSearch" :placeholder="$t('gcashSms.bindSearchPh')" @keyup.enter.stop />
          <button class="chip-btn" :class="{ on: bindBoundOnly }" @click="bindBoundOnly = !bindBoundOnly">{{ $t('gcashSms.bindBoundOnly') }} ({{ bindForm.gpo_account_ids.length }})</button>
        </div>
        <div class="multi-bind">
          <label v-for="a in bindList" :key="a.id" class="chk">
            <input type="checkbox" :value="a.id" v-model="bindForm.gpo_account_ids" />
            {{ formatGpoLabel(a) }}
          </label>
          <div v-if="!bindList.length" class="muted">{{ bindSearch || bindBoundOnly ? $t('gcashSms.bindNoMatch') : $t('gcashSms.noBindableGpo') }}</div>
        </div>
        <div class="row-end"><button class="ghost" @click="showBindGpo=false">{{ $t('common.cancel') }}</button><button @click="saveBindGpo">{{ $t('gcashSms.saveBind') }}</button></div>
      </div>
    </div>

    <!-- 线下组:手动添加 GCash 账号 -->
    <div v-if="showAddManual" class="gcs-modal" @click.self="showAddManual=false">
      <div class="gcs-modal-body">
        <h3>{{ $t('gcashSms.addManualTitle') }}</h3>
        <p class="muted" style="margin:0 0 8px">{{ $t('gcashSms.addManualDesc') }}</p>
        <label>{{ $t('gcashSms.gcashNumber') }}<input v-model.trim="addManualForm.sim_number" type="tel" inputmode="tel" style="font-family:monospace" placeholder="09xxxxxxxxx" /></label>
        <label>{{ $t('gcashSms.recipientName') }}<input v-model.trim="addManualForm.holder_name" :placeholder="$t('gcashSms.holderNamePh')" /></label>
        <label>{{ $t('gcashSms.initBalance') }}<input v-model="addManualForm.current_balance" type="number" step="0.01" min="0" :placeholder="$t('gcashSms.initBalancePh')" /></label>
        <div class="row-end"><button class="ghost" @click="showAddManual=false">{{ $t('common.cancel') }}</button><button @click="doAddManual">{{ $t('gcashSms.addManualBtn') }}</button></div>
      </div>
    </div>

    <!-- 卡编辑弹窗 -->
    <div v-if="showNumberEdit" class="gcs-modal" @click.self="showNumberEdit = false">
      <div class="gcs-modal-body">
        <h3>{{ numForm.isNew ? $t('gcashSms.registerCard') : $t('gcashSms.editCard') }}</h3>
        <label>{{ $t('gcashSms.iccidLabel') }}<input v-model.trim="numForm.iccid" :disabled="!numForm.isNew" :placeholder="$t('gcashSms.iccidPh')" /></label>
        <label>{{ $t('gcashSms.gcashNumberLabel') }}<input v-model.trim="numForm.sim_number" :placeholder="$t('gcashSms.gcashNumberPh')" /></label>
        <label>{{ $t('gcashSms.recipientName') }}<input v-model.trim="numForm.holder_name" :placeholder="$t('gcashSms.holderNamePh')" /></label>
        <label>{{ $t('gcashSms.bindGpoMulti') }}</label>
        <div class="multi-bind">
          <label v-for="a in bindableGpo(numForm.iccid)" :key="a.id" class="chk">
            <input type="checkbox" :value="a.id" v-model="numForm.gpo_account_ids" />
            {{ formatGpoLabel(a) }}
          </label>
          <div v-if="!bindableGpo(numForm.iccid).length" class="muted">{{ $t('gcashSms.noBindableGpo') }}</div>
        </div>
        <label>{{ $t('gcashSms.currentBalanceLabel') }}<input v-model="numForm.current_balance" type="number" step="0.01" /></label>
        <label>{{ $t('gcashSms.monthlyLimitLabel') }}<input v-model="numForm.monthly_limit" type="number" step="1000" placeholder="500000" /></label>
        <label>{{ $t('gcashSms.usedLimitOverrideLabel') }}<input v-model="numForm.used_limit_override" type="number" step="0.01" :placeholder="$t('gcashSms.usedLimitOverridePh')" /></label>
        <div class="row-end"><button class="ghost" @click="showNumberEdit=false">{{ $t('common.cancel') }}</button><button @click="saveNumber">{{ $t('common.save') }}</button></div>
      </div>
    </div>

    <!-- 快捷调整额度弹窗 -->
    <div v-if="showLimitEdit" class="gcs-modal" @click.self="showLimitEdit = false">
      <div class="gcs-modal-body">
        <h3>{{ $t('gcashSms.editLimitTitle') }}</h3>
        <p class="muted" style="margin:0 0 10px">{{ $t('gcashSms.editLimitDesc', { card: fmtMobile(limitForm.sim_number) || limitForm.iccid }) }}</p>
        <label>{{ $t('gcashSms.monthlyLimitLabel') }}
          <input v-model="limitForm.monthly_limit" type="number" step="1000" placeholder="500000" />
        </label>
        <label>{{ $t('gcashSms.usedLimitOverrideLabel') }}
          <div class="input-with-btn">
            <input v-model="limitForm.used_limit_override" type="number" step="0.01" :placeholder="$t('gcashSms.usedLimitOverridePh')" />
            <button class="ghost sm-btn" type="button" @click="limitForm.used_limit_override = 0">{{ $t('gcashSms.resetUsedZero') }}</button>
          </div>
        </label>
        <p class="hint" style="margin-top:8px;color:#0e8a63;">💡 {{ $t('gcashSms.monthlyResetNotice') }}</p>
        <div class="row-end">
          <button class="ghost" @click="showLimitEdit=false">{{ $t('common.cancel') }}</button>
          <button @click="saveLimitEdit">{{ $t('common.save') }}</button>
        </div>
      </div>
    </div>

    <!-- 自定义设备名称弹窗 -->
    <div v-if="showDeviceName" class="gcs-modal" @click.self="showDeviceName = false">
      <div class="gcs-modal-body">
        <h3>{{ $t('gcashSms.editDeviceNameTitle') }}</h3>
        <p class="muted" style="margin:0 0 10px">{{ devNameForm.device_name }} · <span class="mono">{{ devNameForm.device_code }}</span></p>
        <label>{{ $t('gcashSms.deviceNameLabel') }}
          <input v-model.trim="devNameForm.custom_name" :placeholder="$t('gcashSms.deviceNamePh')" maxlength="30" />
        </label>
        <p class="hint" style="margin-top:6px">💡 {{ $t('gcashSms.deviceNameHint') }}</p>
        <div class="row-end">
          <button class="ghost" @click="showDeviceName=false">{{ $t('common.cancel') }}</button>
          <button @click="saveDeviceName">{{ $t('common.save') }}</button>
        </div>
      </div>
    </div>

    <!-- 卡备注 / 标签 -->
    <!-- 补款:从这个号发起,选金额 + 渠道,渠道打款到该号(当前 PayMongo;Coins Business API 预留) -->
    <div v-if="showFunding" class="gcs-modal" @click.self="closeFunding">
      <div class="gcs-modal-body" style="max-width:520px">
        <h3>{{ $t('gcashSms.fundTitle') }}</h3>
        <p class="muted" style="margin:0 0 10px">
          <span class="mono"><b>{{ fmtMobile(fundForm.sim_number) }}</b></span>
          <span v-if="fundForm.holder_name"> · 👤 {{ fundForm.holder_name }}</span>
          <span> · {{ $t('common.balance') }} ₱{{ money(fundForm.current_balance) }}</span>
        </p>

        <div class="fund-channels">
          <div v-if="fundChannelsLoading" class="muted">{{ $t('common.loading') }}</div>
          <label v-for="c in fundChannels" :key="c.code" class="fund-ch" :class="{ on: fundForm.channel === c.code, off: !c.ready }">
            <input type="radio" name="fund-ch" :value="c.code" v-model="fundForm.channel" :disabled="!c.ready" />
            <div class="fund-ch-body">
              <div class="fund-ch-name">{{ c.label }}<span v-if="c.info?.livemode === false" class="pill warn" style="margin-left:6px">{{ $t('gcashSms.fundTestMode') }}</span></div>
              <div v-if="!c.ready" class="fund-ch-meta warn-text">{{ c.reason }}</div>
              <div v-else-if="c.error" class="fund-ch-meta warn-text">{{ c.error }}</div>
              <div v-else-if="c.info" class="fund-ch-meta">
                {{ $t('gcashSms.fundAvail') }} <b>₱{{ money(c.info.available) }}</b>
                <span v-if="c.info.remaining_today != null"> · {{ $t('gcashSms.fundRemainToday') }} ₱{{ money(c.info.remaining_today) }}</span>
                <span v-if="c.info.rail"> · {{ c.info.rail }}</span><span v-if="c.info.fee_hint"> · {{ c.info.fee_hint }}</span>
              </div>
            </div>
          </label>
        </div>

        <div class="fund-grid">
          <label>{{ $t('gcashSms.fundAmount') }}
            <input v-model="fundForm.amount" type="number" min="1" step="0.01" :placeholder="$t('gcashSms.fundAmountPh')" />
          </label>
          <label>{{ $t('gcashSms.fundDestName') }}
            <input v-model.trim="fundForm.dest_name" :placeholder="$t('gcashSms.fundDestNamePh')" maxlength="128" />
          </label>
        </div>
        <div class="fund-quick">
          <button v-for="q in [1000, 3000, 5000, 10000, 20000]" :key="q" type="button" class="ghost sm" @click="fundForm.amount = q">₱{{ money(q) }}</button>
        </div>
        <label style="margin-top:8px">{{ $t('gcashSms.fundNote') }}
          <input v-model.trim="fundForm.note" maxlength="120" />
        </label>
        <div v-if="fundOverLimit" class="warn-text" style="font-size:12px;margin-top:6px">{{ $t('gcashSms.fundOverLimit') }}</div>
        <div v-if="fundResult" class="fund-result" :class="'fund-' + fundResult.status">
          {{ fundResult.request_no }} · {{ fundStatusLabel(fundResult.status) }}<span v-if="fundResult.channel_order_id"> · {{ fundResult.channel_order_id }}</span>
          <span v-if="fundResult.fee != null"> · {{ $t('gcashSms.fundFee') }} ₱{{ money(fundResult.fee) }}</span>
          <div v-if="fundResult.error_detail" class="warn-text">{{ fundResult.error_detail }}</div>
        </div>

        <div v-if="fundHistory.length" class="fund-history">
          <div class="muted" style="font-size:12px;margin-bottom:4px">{{ $t('gcashSms.fundHistory') }}</div>
          <div v-for="h in fundHistory" :key="h.id" class="fund-history-row">
            <span class="mono">{{ fmtTime(h.created_at) }}</span>
            <span>₱{{ money(h.amount) }}</span>
            <span>{{ h.channel }}</span>
            <span :class="'fund-' + h.status">{{ fundStatusLabel(h.status) }}</span>
            <span class="muted">{{ h.requested_by || '' }}</span>
          </div>
        </div>

        <p v-if="!can('action.gcash_sms.fund')" class="warn-text" style="font-size:12px;margin:10px 0 0">🔒 {{ $t('common.noPermission') }}(action.gcash_sms.fund)</p>
        <p class="muted" style="font-size:11px;margin:10px 0 0">{{ $t('gcashSms.fundWarn') }}</p>
        <div class="row-end">
          <button class="ghost" @click="closeFunding">{{ $t('common.cancel') }}</button>
          <button :disabled="fundSubmitting || !fundForm.channel || !fundForm.amount || !fundForm.dest_name || fundOverLimit || !can('action.gcash_sms.fund')" :title="can('action.gcash_sms.fund') ? '' : $t('common.noPermission')" @click="submitFunding">{{ fundSubmitting ? $t('gcashSms.submitting') : $t('gcashSms.fundConfirm') }}</button>
        </div>
      </div>
    </div>

    <div v-if="showRemark" class="gcs-modal" @click.self="showRemark = false">
      <div class="gcs-modal-body">
        <h3>{{ $t('gcashSms.remarkTitle') }}</h3>
        <p class="muted" style="margin:0 0 10px"><span class="mono">{{ fmtMobile(remarkForm.sim_number) || remarkForm.iccid }}</span></p>
        <label>{{ $t('gcashSms.tags') }}
          <div class="tag-editor">
            <span v-for="(tg, i) in remarkForm.tags" :key="tg + i" class="card-tag" :style="tagColor(tg)">{{ tg }}<span class="tag-x" @click="removeTag(i)">×</span></span>
            <input v-model.trim="tagInput" :placeholder="$t('gcashSms.tagsPh')" maxlength="20"
                   @keydown.enter.prevent="addTag" @keydown="tagInputKey" />
          </div>
        </label>
        <label style="margin-top:10px">{{ $t('gcashSms.remark') }}
          <textarea v-model.trim="remarkForm.remark" :placeholder="$t('gcashSms.remarkPh')" maxlength="255" rows="3" style="width:100%;resize:vertical"></textarea>
        </label>
        <div class="row-end">
          <button class="ghost" @click="showRemark=false">{{ $t('common.cancel') }}</button>
          <button @click="saveRemark">{{ $t('common.save') }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onUnmounted, computed, watch } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import { useToast } from '../../toast.js';
import { can } from '../../permissions.js';

const { t } = useI18n();
const { toast } = useToast();

function fmtMobile(mobile) {
  if (!mobile) return '';
  let str = String(mobile).trim().replace(/\s+/g, '');
  if (str.startsWith('+63')) str = str.slice(3);
  else if (str.startsWith('63') && str.length === 12) str = str.slice(2);
  else if (str.startsWith('0')) str = str.slice(1);
  return str;
}
// 切卡记录(credits) 暂不显示 — 保留模板/加载逻辑，需要时把它加回本数组即可
const tabs = [{ k: 'cards', labelKey: 'gcashSms.tabCards' }, { k: 'sms', labelKey: 'gcashSms.tabSms' }, { k: 'settings', labelKey: 'gcashSms.tabSettings' }];
const tab = ref('cards');
const loading = ref(false);
const booted = ref(false);           // 首屏是否已加载完(用于骨架屏 vs 空态)
const cardFilter = ref('all');       // all | warn(仅剩余额度 ≤10% 的卡)
const cardSearch = ref('');          // 快速搜索:GCash卡号/持卡人/绑定GPO/设备/备注/标签,模糊匹配
const cardSearchActive = computed(() => cardSearch.value.trim().length > 0);
// 号码模糊匹配:去掉分隔符后按数字子串比对,兼容 09xx / 639xx / +63 前缀差异
function digitVariants(q) {
  const d = String(q).replace(/\D/g, '');
  if (d.length < 3) return [];
  const set = new Set([d]);
  if (d.startsWith('0')) set.add(d.replace(/^0+/, ''));
  if (d.startsWith('63')) set.add(d.slice(2));
  return [...set].filter(v => v.length >= 3);
}
function cardMatches(c) {
  const q = cardSearch.value.trim().toLowerCase();
  if (!q) return true;
  const qds = digitVariants(q);
  const hay = [c.sim_number, c.iccid, c.holder_name, c.remark, c.tags,
               c.device_code, c.device_name, c.custom_name];
  for (const b of (c.bound_accounts || [])) hay.push(b.mobile_no, b.account_name, b.gpo_region, b.gpo_account_id != null ? `#${b.gpo_account_id}` : null);
  for (const h of hay) {
    if (h == null || h === '') continue;
    const s = String(h).toLowerCase();
    if (s.includes(q)) return true;
    if (qds.length) {
      const d = s.replace(/\D/g, '');
      if (d && qds.some(v => d.includes(v))) return true;
    }
  }
  return false;
}
const searchHitCount = computed(() => {
  if (!cardSearchActive.value) return 0;
  let n = 0;
  for (const g of deviceGroups.value) for (const r of g.rows) if (r.card) n++;
  return n;
});
const stats = reactive({ online_devices: 0, numbers: 0, total_balance: 0, total_limit: 0, total_remaining: 0, warning_cards_count: 0, topup_today: 0, pending: 0 });
const settings = reactive({ auto_reply_enabled: 0 });
const form = reactive({ auto_reply_enabled: 0, topup_regex: '', balance_regex: '', reply_template: '', reply_to: 'sender', reply_to_mode: 'sender', reply_to_number: '', cooldown_sec: 60, sim_switch_settle_ms: 9000 });

const numbers = ref([]);
const smsDevices = ref([]);
const selIccids = ref([]);
const gpoAccounts = ref([]);

const drawer = ref(null);
const drawerMsgs = ref([]);

const msgs = ref([]); const msgTotal = ref(0); const msgsLoading = ref(false);
const msgFilter = reactive({ iccid: '', msg_type: '', reply_status: '', parse_failed: '', keyword: '', page: 1, page_size: 50 });
const activeSmsChip = ref('all');

// chip → 筛选条件(不触发请求，方便和跳转组合使用)
function applyChip(chip) {
  activeSmsChip.value = chip;
  if (chip === 'all') { msgFilter.msg_type = ''; msgFilter.reply_status = ''; msgFilter.parse_failed = ''; }
  else if (chip === 'pending') { msgFilter.msg_type = ''; msgFilter.reply_status = 'pending'; msgFilter.parse_failed = ''; }
  else if (chip === 'topup') { msgFilter.msg_type = 'topup'; msgFilter.reply_status = ''; msgFilter.parse_failed = ''; }
  else if (chip === 'parse_failed') { msgFilter.msg_type = 'topup'; msgFilter.reply_status = ''; msgFilter.parse_failed = '1'; }
}
function setSmsChip(chip) { applyChip(chip); loadMsgs(1); }
// 手动改下拉后反推 chip，避免 chip 高亮和实际筛选条件对不上
function syncChipFromFilters() {
  const { msg_type: mt, reply_status: rs, parse_failed: pf } = msgFilter;
  if (pf) activeSmsChip.value = mt === 'topup' && !rs ? 'parse_failed' : '';
  else if (!mt && !rs) activeSmsChip.value = 'all';
  else if (mt === 'topup' && !rs) activeSmsChip.value = 'topup';
  else if (!mt && rs === 'pending') activeSmsChip.value = 'pending';
  else activeSmsChip.value = '';
}
function onMsgFilterChange() { syncChipFromFilters(); loadMsgs(1); }
// 概览卡片 → 对应筛选视图
function goSms(chip) {
  applyChip(chip);
  if (tab.value === 'sms') loadMsgs(1); else tab.value = 'sms';   // 切 tab 时由 watch 负责加载
}
function showWarnCards() {
  cardFilter.value = cardFilter.value === 'warn' ? 'all' : 'warn';
  tab.value = 'cards';
}
const selMsgIds = ref([]);

const switches = ref([]); const switchesLoading = ref(false); const switchLimit = ref(50);

const showNumberEdit = ref(false);
const numForm = reactive({ isNew: true, iccid: '', sim_number: '', holder_name: '', gpo_account_ids: [], current_balance: '' });
const showBindGpo = ref(false);
const bindForm = reactive({ iccid: '', sim_number: '', gpo_account_ids: [] });
const showTopup = ref(false);
const topupDone = ref(null);         // 提交成功后的结果 {pending, amount, mobile, account, transferId, status, credited};弹窗不自动关
const topupSubmitting = ref(false);
// 结果视图轮询手动订单状态:待确认 → 成功(入账确认中) → 成功已入账 / 失败
let topupPollTimer = null;
function stopTopupPoll() { if (topupPollTimer) { clearInterval(topupPollTimer); topupPollTimer = null; } }
function startTopupPoll(transferId) {
  stopTopupPoll();
  if (!transferId) return;
  const tick = async () => {
    if (!showTopup.value || !topupDone.value) return stopTopupPoll();
    try {
      const d = await adminApi.manualTransferStatus(transferId);
      topupDone.value = { ...topupDone.value, status: String(d.status || '').toLowerCase(), credited: !!d.credited };
      // 终态(成功且已入账 / 失败)后停止轮询
      if ((topupDone.value.status === 'success' && topupDone.value.credited) || topupDone.value.status === 'failed') stopTopupPoll();
    } catch (_) { /* 网络抖动忽略,下个 tick 再试 */ }
  };
  topupPollTimer = setInterval(tick, 4000);
  tick();
}
watch(showTopup, v => { if (!v) stopTopupPoll(); });
onUnmounted(stopTopupPoll);
const topupStatusView = computed(() => {
  const d = topupDone.value || {};
  if (d.status === 'failed') return { icon: '❌', cls: 'st-bad', text: t('gcashSms.topupStFailed') };
  if (d.status === 'success' && d.credited) return { icon: '✅', cls: 'st-good', text: t('gcashSms.topupStCredited') };
  if (d.status === 'success') return { icon: '✅', cls: 'st-good', text: t('gcashSms.topupStSuccess') };
  return { icon: '⏳', cls: 'st-wait', text: d.pending ? t('gcashSms.topupPendingMsg') : t('gcashSms.topupStWaiting') };
});
const topupForm = reactive({ iccid: '', sim_number: '', accounts: [], gpo_account_id: '', customer_mobile: '', account_name: '', amount: '', locked: false });
// 充值弹窗里所选 GPO 账号的登录状态/一键登录(离线要先登录才能发起内充)
const topupLogin = reactive({ loading: false, otp: false, code: '', verifying: false });
const selectedTopupAcc = computed(() =>
  (topupForm.accounts || []).find(a => Number(a.gpo_account_id) === Number(topupForm.gpo_account_id)) || null
);
watch(() => topupForm.gpo_account_id, () => { topupLogin.otp = false; topupLogin.code = ''; });
async function doTopupLogin() {
  const acc = selectedTopupAcc.value;
  if (!acc) return toast(t('gcashSms.selectTargetGpo'), 'error');
  topupLogin.loading = true;
  try {
    const r = await adminApi.loginProtocolAccount(Number(acc.gpo_account_id));
    if (r && r.needs_otp) {
      topupLogin.otp = true; topupLogin.code = '';
      toast(t('gcashSms.otpSentEnter'), 'info');
    } else {
      acc.gpo_session_at = r?.session_at || new Date().toISOString();
      topupLogin.otp = false;
      toast(t('gcashSms.loginOk'), 'success');
      loadNumbers();
    }
  } catch (e) { toast(e.message, 'error'); }
  finally { topupLogin.loading = false; }
}
async function doTopupVerifyOtp() {
  const acc = selectedTopupAcc.value;
  if (!acc) return;
  const code = topupLogin.code.trim();
  if (!code) return toast(t('gcashSms.enterOtp'), 'error');
  topupLogin.verifying = true;
  try {
    const r = await adminApi.verifyProtocolOtp(Number(acc.gpo_account_id), code);
    acc.gpo_session_at = r?.session_at || new Date().toISOString();
    topupLogin.otp = false; topupLogin.code = '';
    toast(t('gcashSms.loginOk'), 'success');
    loadNumbers();
  } catch (e) { toast(e.message, 'error'); }
  finally { topupLogin.verifying = false; }
}

// 随机菲律宾收款人名(内充 Pa-Cash-Out 需要一个收款人名,和协议页一致)
function randomFilipinoName() {
  const first = ['Juan', 'Jose', 'Maria', 'Ana', 'Pedro', 'Rosa', 'Mark', 'John', 'Grace', 'Angel', 'Cristina', 'Ramon', 'Luis', 'Carmen', 'Nicole'];
  const last = ['Santos', 'Reyes', 'Cruz', 'Bautista', 'Ocampo', 'Garcia', 'Mendoza', 'Torres', 'Flores', 'Ramos', 'Aquino', 'Villanueva', 'Castro', 'Rosario'];
  const r = (arr) => arr[Math.floor(Math.random() * arr.length)];
  return `${r(first)} ${r(last)}`;
}
const showSwitch = ref(false);
const switchForm = reactive({ device_code: '', device_code_manual: '', slot: 1 });
const showScan = ref(false);
const scanForm = reactive({ device_code: '', device_code_manual: '', from: 1, to: 5 });
const showRemote = ref(false);
const remoteDev = ref('');
const remoteImg = ref('');
const remoteImgEl = ref(null);
const remoteStale = ref(false);
const remoteNatW = ref(0); const remoteNatH = ref(0);
let remoteTimer = null;
const remoteMode = ref('shot');        // 'mirror' = 实时投屏(ws-scrcpy) / 'shot' = 截图看屏
const remoteMirrorUrl = ref('');

const deviceOptions = computed(() => {
  const seen = {};
  for (const n of numbers.value) if (n.device_code && !seen[n.device_code]) seen[n.device_code] = { code: n.device_code, name: n.device_name || n.device_code };
  return Object.values(seen);
});
// 卡列表按设备分组，每台 16 槽折叠展示
const SLOT_COUNT = 16;
const OFFLINE_CODE = 'OFFLINE';   // 线下组(手动加号,无真实设备)
const expandedDevs = reactive({});
function isDevOpen(code) { return expandedDevs[code] !== false; }
function toggleDev(code) { expandedDevs[code] = !isDevOpen(code); }
function openScanFor(code) { showScan.value = true; Object.assign(scanForm, { device_code: code || '', device_code_manual: '', from: 1, to: 5 }); }
function makeDeviceGroup(d = {}) {
  return {
    device_code: d.device_code || '',
    device_name: d.device_name || '',
    custom_name: d.custom_name || '',
    deviceOnline: !!d.device_online,
    cardOnline: false,
    isCatPool: !!d.is_cat_pool,
    portsCount: d.ports_count ?? null,
    slots: {},
    unslotted: [],
    count: 0,
  };
}
// 快捷上线:把某张卡切为当前在线卡(下发切到该槽)
async function quickOnline(device_code, slot) {
  if (!device_code) return toast(t('gcashSms.notLinkedDevice'), 'error');
  if (!(slot >= 1 && slot <= 16)) return toast(t('gcashSms.unknownSlot'), 'error');
  try { await adminApi.gcashSmsSwitch({ device_code, slot }); toast(t('gcashSms.onlineSent', { slot }), 'success'); }
  catch (e) { toast(e.message, 'error'); }
}
const deviceGroups = computed(() => {
  const warnOnly = cardFilter.value === 'warn';
  const map = {};
  for (const d of smsDevices.value) {
    const code = d.device_code || '';
    if (code && !map[code]) map[code] = makeDeviceGroup(d);
  }
  for (const n of numbers.value) {
    const code = n.device_code || '';
    if (!map[code]) map[code] = makeDeviceGroup(n);
    const g = map[code];
    g.count++;
    if (n.device_online) g.deviceOnline = true;
    if (n.card_online) g.cardOnline = true;
    if (n.is_cat_pool) g.isCatPool = true;
    if (n.device_name && !g.device_name) g.device_name = n.device_name;
    if (n.custom_name && !g.custom_name) g.custom_name = n.custom_name;
    const s = Number(n.slot);
    if (Number.isInteger(s) && s >= 1 && (g.isCatPool || s <= SLOT_COUNT) && !g.slots[s]) g.slots[s] = n;
    else g.unslotted.push(n);
  }
  // 线下组:始终存在(即使空),作为手动添加 GCash 账号的入口
  if (!map[OFFLINE_CODE]) map[OFFLINE_CODE] = makeDeviceGroup({ device_code: OFFLINE_CODE });
  map[OFFLINE_CODE].isOffline = true;
  // 当前在线卡 = 该设备 last_active_at 最新且近 2 分钟内的卡(agent 每 ~13s 上报当前激活卡)
  const groups = Object.values(map);
  for (const g of groups) {
    // 「当前激活卡」是单卡切卡设备的概念(agent 每 ~13s 上报当前插槽卡);
    // 猫池是多卡并行、没有唯一激活卡,不显示该标记。
    if (!g.isCatPool) {
      let best = null, bestTs = 0;
      for (const c of [...Object.values(g.slots), ...g.unslotted]) {
        if (!c.last_active_at) continue;
        const ts = new Date(String(c.last_active_at).replace(' ', 'T')).getTime();
        if (ts > bestTs) { bestTs = ts; best = c; }
      }
      if (best && (Date.now() - bestTs) < 120000) { g.activeIccid = best.iccid; g.activeCard = best; }
    }
    // 卡槽行 + 未分槽行合并成一个数组，模板里只写一遍行结构
    // 线下组没有物理卡槽，只列手动加的号码(全部走未分槽)
    let slotRows = [];
    if (!g.isOffline && (!warnOnly || g.count > 0)) {
      const maxSlot = Math.max(
        g.isCatPool ? 0 : SLOT_COUNT,
        Number(g.portsCount || 0),
        ...Object.keys(g.slots).map(Number).filter(Number.isFinite)
      );
      for (let s = 1; s <= maxSlot; s++) slotRows.push({ key: 's' + s, slot: s, card: g.slots[s] || null });
    }
    let unRows = g.unslotted.map((n, i) => ({ key: 'u' + (n.iccid || n.id || i), slot: null, card: n }));
    if (warnOnly) {
      slotRows = slotRows.filter(r => r.card && isWarnCard(r.card));
      unRows = unRows.filter(r => isWarnCard(r.card));
    }
    if (cardSearchActive.value) {   // 快速搜索:只留命中的卡(空槽也隐藏)
      slotRows = slotRows.filter(r => r.card && cardMatches(r.card));
      unRows = unRows.filter(r => cardMatches(r.card));
    }
    if (unRows.length) unRows[0].sepBefore = true;   // 未分槽区块的分隔标题行
    g.rows = [...slotRows, ...unRows];
  }
  return groups
    // 线下组始终保留;搜索时只留有命中卡的设备组
    .filter(g => cardSearchActive.value ? g.rows.length : (g.isOffline || !warnOnly || g.rows.length))
    .sort((a, b) => {
      if (!!a.isOffline !== !!b.isOffline) return a.isOffline ? 1 : -1;   // 线下组置底
      return (b.deviceOnline ? 1 : 0) - (a.deviceOnline ? 1 : 0);
    });
});
const allMsgsChecked = computed(() => msgs.value.length > 0 && selMsgIds.value.length === msgs.value.length);

function money(v) { const n = Number(v); return Number.isFinite(n) ? n.toLocaleString('en-PH', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) : '—'; }
// 统一按马尼拉时区(UTC+8)显示,不受查看者电脑时区影响。
const _fmtMnl = new Intl.DateTimeFormat('en-CA', { timeZone: 'Asia/Manila', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', hour12: false });
function fmt(v) {
  if (!v) return '—';
  const d = new Date(v);
  if (isNaN(d.getTime())) return '—';
  const g = {}; for (const p of _fmtMnl.formatToParts(d)) g[p.type] = p.value;
  return `${g.month}-${g.day} ${g.hour}:${g.minute}`;
}
function typeLabel(mt) { return mt === 'balance' ? t('gcashSms.typeBalanceShort') : mt === 'topup' ? t('gcashSms.typeTopupShort') : t('gcashSms.typeOtherShort'); }

function formatGpoLabel(a) {
  if (!a) return '—';
  const num = fmtMobile(a.mobile_no || a.account_name);
  const name = String(a.account_name || '').trim();
  const numRaw = String(a.mobile_no || '').trim();
  const balStr = money(a.last_real_balance ?? a.platform_balance);
  const region = String(a.gpo_region || '').trim();
  const reg = region ? ` · 📍${region}` : '';   // 显示所属区域,方便只绑同区域账号
  if (!name || name === numRaw || fmtMobile(name) === num) {
    return (num ? `${num} · ₱${balStr}` : `#${a.id} · ₱${balStr}`) + reg;
  }
  return `${name} (${num}) · ₱${balStr}${reg}`;
}

function formatGpoPillLabel(a) {
  if (!a) return '';
  const num = fmtMobile(a.mobile_no || a.account_name);
  const name = String(a.account_name || '').trim();
  const numRaw = String(a.mobile_no || '').trim();
  if (!name || name === numRaw || fmtMobile(name) === num) return num;
  return `${name} (${num})`;
}

// 低余额=实际余额已到/低于最低余额(可用余额≤0),需要充值 → 药丸标红
function gpoBalLow(a) {
  if (!a || a.last_real_balance == null) return false;
  return Number(a.last_real_balance) - Number(a.min_balance || 0) <= 0;
}

function gpoBalOverMax(a) {
  if (!a || a.last_real_balance == null) return false;
  return a.max_balance != null && Number(a.max_balance) > 0 && Number(a.last_real_balance) > Number(a.max_balance);
}

function gpoBalClass(a) {
  if (gpoBalLow(a)) return 'bal-low';
  if (gpoBalOverMax(a)) return 'bal-over-max';
  return 'bal-normal';
}

// ── 补款(渠道打款到该号) ──
const showFunding = ref(false);
const fundForm = reactive({ sim_number: '', holder_name: '', current_balance: null, channel: '', amount: '', dest_name: '', note: '' });
const fundChannels = ref([]);
const fundChannelsLoading = ref(false);
const fundSubmitting = ref(false);
const fundResult = ref(null);
const fundHistory = ref([]);
const fundingLatest = ref({});
let _fundPollStop = false;
const fundOverLimit = computed(() => {
  const c = fundChannels.value.find(x => x.code === fundForm.channel);
  const amt = Number(fundForm.amount);
  if (!c?.info || !(amt > 0)) return false;
  if (c.info.available != null && amt > c.info.available) return true;
  if (c.info.remaining_today != null && amt > c.info.remaining_today) return true;
  return false;
});
function fundStatusLabel(s) { const k = 'gcashSms.fundStatus_' + s; const r = t(k); return r === k ? s : r; }
function fmtTime(v) { if (!v) return '—'; const d = new Date(v); return isNaN(d) ? String(v) : d.toLocaleString('zh-CN', { hour12: false }); }
async function loadFundingLatest() { try { fundingLatest.value = await adminApi.gcashFundingLatest(); } catch (e) { /* 表未就绪时忽略 */ } }
async function loadFundChannels() {
  fundChannelsLoading.value = true;
  try {
    fundChannels.value = await adminApi.gcashFundingChannels();
    if (!fundForm.channel) { const first = fundChannels.value.find(c => c.ready); if (first) fundForm.channel = first.code; }
  } catch (e) { toast(e.message, 'error'); }
  finally { fundChannelsLoading.value = false; }
}
async function loadFundHistory(sim) {
  try { const d = await adminApi.gcashFundingList({ sim_number: sim, pageSize: 5 }); fundHistory.value = d.rows || []; } catch (e) { fundHistory.value = []; }
}
function openFunding(card) {
  Object.assign(fundForm, { sim_number: card.sim_number || '', holder_name: card.holder_name || '', current_balance: card.current_balance, channel: '', amount: '', dest_name: card.holder_name || '', note: '' });
  fundResult.value = null; fundHistory.value = []; _fundPollStop = false;
  showFunding.value = true;
  loadFundChannels(); loadFundHistory(card.sim_number);
}
function closeFunding() { showFunding.value = false; _fundPollStop = true; }
async function submitFunding() {
  const ch = fundChannels.value.find(c => c.code === fundForm.channel);
  if (!confirm(t('gcashSms.fundConfirmMsg', { amt: money(fundForm.amount), ch: ch?.label || fundForm.channel, no: fmtMobile(fundForm.sim_number), name: fundForm.dest_name }))) return;
  fundSubmitting.value = true; fundResult.value = null;
  try {
    const r = await adminApi.gcashFundingCreate({ sim_number: fundForm.sim_number, amount: fundForm.amount, channel: fundForm.channel, dest_name: fundForm.dest_name, note: fundForm.note || undefined });
    fundResult.value = r;
    toast(t('gcashSms.fundSubmitted', { no: r.request_no }), r.status === 'failed' || r.status === 'error' ? 'error' : 'success');
    loadFundHistory(fundForm.sim_number); loadFundingLatest();
    if (['created', 'pending'].includes(r.status)) pollFunding(r.id);
  } catch (e) { toast(e.message, 'error'); }
  finally { fundSubmitting.value = false; }
}
async function pollFunding(id) {
  for (let i = 0; i < 24 && !_fundPollStop; i += 1) {   // ~2 分钟;之后靠后台同步 + 行内状态
    await new Promise(z => setTimeout(z, i === 0 ? 3000 : 5000));
    try {
      const d = await adminApi.gcashFundingGet(id);
      if (fundResult.value && fundResult.value.id === id) fundResult.value = d;
      if (['succeeded', 'failed', 'error'].includes(d?.status)) { loadFundHistory(fundForm.sim_number); loadFundingLatest(); return; }
    } catch (e) { /* ignore */ }
  }
}

async function loadNumbers() {
  const d = await adminApi.gcashSmsNumbers();
  loadFundingLatest();
  numbers.value = (d.list || []).map(n => ({
    ...n,
    device_online: !!n.device_online,
    card_online: !!n.card_online,
    online: !!n.card_online,
    is_cat_pool: !!n.is_cat_pool,
  }));
  smsDevices.value = (d.devices || []).map(x => ({
    ...x,
    device_online: !!x.device_online,
    is_cat_pool: !!x.is_cat_pool,
  }));
  // 卡可能已被删除/换槽，清掉已失效的勾选，避免批量操作打到不存在的卡
  const live = new Set(numbers.value.map(n => n.iccid).filter(Boolean));
  if (selIccids.value.some(ic => !live.has(ic))) selIccids.value = selIccids.value.filter(ic => live.has(ic));
}
async function loadStats() { Object.assign(stats, await adminApi.gcashSmsStats()); }
async function loadSettings() {
  const s = await adminApi.gcashSmsSettings(); Object.assign(settings, s);
  const replyTo = s.reply_to || 'sender';
  const isFixed = replyTo !== 'sender';
  Object.assign(form, { auto_reply_enabled: s.auto_reply_enabled ? 1 : 0, topup_regex: s.topup_regex || '', balance_regex: s.balance_regex || '', reply_template: s.reply_template || '', reply_to: replyTo, reply_to_mode: isFixed ? 'fixed' : 'sender', reply_to_number: isFixed ? replyTo : '', cooldown_sec: s.cooldown_sec ?? 60, sim_switch_settle_ms: s.sim_switch_settle_ms ?? 9000 });
}
async function loadGpoAccounts() { try { const d = await adminApi.gcashSmsGpoAccounts(); gpoAccounts.value = d.list || []; } catch (e) {} }

// 绑定可选的 GPO 账号:一个 GPO 只归一个 GCash → 只列"未被别的卡绑定的"(当前卡自己已绑的仍显示,便于取消)。
function bindableGpo(curIccid) {
  const cur = String(curIccid || '');
  const boundElsewhere = new Set();
  for (const n of numbers.value) {
    if (String(n.iccid || '') === cur) continue;
    for (const b of (n.bound_accounts || [])) if (b.gpo_account_id != null) boundElsewhere.add(Number(b.gpo_account_id));
  }
  return gpoAccounts.value.filter(a => !boundElsewhere.has(Number(a.id)));
}

// 绑定弹窗:搜索 + 只看已绑定
const bindSearch = ref('');
const bindBoundOnly = ref(false);
const bindList = computed(() => {
  let list = bindableGpo(bindForm.iccid);
  if (bindBoundOnly.value) {
    const set = new Set(bindForm.gpo_account_ids.map(Number));
    list = list.filter(a => set.has(Number(a.id)));
  }
  const kw = bindSearch.value.trim().toLowerCase();
  if (kw) list = list.filter(a => `${a.account_name || ''} ${a.mobile_no || ''} ${a.gpo_region || ''} #${a.id}`.toLowerCase().includes(kw));
  return list;
});
async function loadMsgs(page) {
  msgFilter.page = page || 1;
  const q = { page: msgFilter.page, page_size: msgFilter.page_size };
  if (msgFilter.iccid) q.iccid = msgFilter.iccid;
  if (msgFilter.msg_type) q.msg_type = msgFilter.msg_type;
  if (msgFilter.reply_status) q.reply_status = msgFilter.reply_status;
  if (msgFilter.parse_failed) q.parse_failed = msgFilter.parse_failed;
  if (msgFilter.keyword) q.keyword = msgFilter.keyword;
  msgsLoading.value = true;
  try {
    const d = await adminApi.gcashSmsMessages(q); msgs.value = d.list || []; msgTotal.value = d.total || 0; selMsgIds.value = [];
  } finally { msgsLoading.value = false; }
}
async function loadCredits() {
  switchesLoading.value = true;
  try { const s = await adminApi.gcashSmsSwitches(switchLimit.value); switches.value = s.list || []; }
  catch (e) {}
  finally { switchesLoading.value = false; }
}

async function refreshAll() {
  loading.value = true;
  try {
    await Promise.all([loadNumbers(), loadStats(), loadSettings(), loadGpoAccounts()]);
    if (tab.value === 'sms') await loadMsgs(msgFilter.page);
    if (tab.value === 'credits') await loadCredits();
    if (drawer.value) await viewCard(drawer.value);
  } catch (e) { toast(e.message, 'error'); } finally { loading.value = false; booted.value = true; }
}

// 卡
async function viewCard(n) {
  drawer.value = n;
  const q = n.iccid ? { iccid: n.iccid, page_size: 100 } : { sim_number: n.sim_number, page_size: 100 };
  const d = await adminApi.gcashSmsMessages(q); drawerMsgs.value = d.list || [];
}
async function deleteCard(n) {
  if (!confirm(t('gcashSms.deleteCardConfirm', { card: n.sim_number || n.iccid }))) return;
  try { await adminApi.gcashSmsDeleteNumber(n.iccid); toast(t('gcashSms.deleted'), 'success'); await loadNumbers(); await loadStats(); }
  catch (e) { toast(e.message, 'error'); }
}
// 清理占位卡:删掉无余额/无绑定/无短信且设备不在线的残留卡
async function cleanupPlaceholders() {
  if (!confirm(t('gcashSms.cleanupPlaceholdersConfirm'))) return;
  try {
    const r = await adminApi.gcashSmsCleanupPlaceholders();
    toast(t('gcashSms.cleanupPlaceholdersDone', { n: r.deleted, m: r.merged }), 'success');
    await refreshAll();
  } catch (e) { toast(e.message, 'error'); }
}

// 删除空设备组(组内已无卡才可删;若其采集端还在发心跳,组会被心跳重建)
async function deleteDevice(g) {
  if (!g.device_code) return;
  if (!confirm(t('gcashSms.deleteDeviceConfirm', { name: g.custom_name || g.device_name || g.device_code }))) return;
  try {
    await adminApi.gcashSmsDeleteDevice(g.device_code);
    toast(t('gcashSms.deviceDeleted'), 'success');
    await refreshAll();
  } catch (e) { toast(e.message, 'error'); }
}

async function batchDeleteCards() {
  if (!selIccids.value.length || !confirm(t('gcashSms.batchDeleteCardsConfirm', { n: selIccids.value.length }))) return;
  try { await adminApi.gcashSmsBatchDeleteNumbers(selIccids.value); toast(t('gcashSms.deleted'), 'success'); selIccids.value = []; await loadNumbers(); await loadStats(); }
  catch (e) { toast(e.message, 'error'); }
}
async function batchResetQuota() {
  if (!selIccids.value.length || !confirm(t('gcashSms.batchResetConfirm', { n: selIccids.value.length }))) return;
  try {
    await adminApi.gcashSmsBatchResetLimit(selIccids.value);
    toast(t('common.saved'), 'success');
    await loadNumbers();
    await loadStats();
  } catch (e) { toast(e.message, 'error'); }
}
function calcLimitPct(card) {
  if (!card || !card.monthly_limit) return 100;
  const rem = card.remaining_limit ?? (card.monthly_limit - (card.used_limit || 0));
  const pct = Math.round((rem / card.monthly_limit) * 100);
  return Math.max(0, Math.min(100, pct));
}

function limitColorClass(card) {
  const pct = calcLimitPct(card);
  if (pct <= 10) return 'txt-danger';
  if (pct <= 30) return 'txt-warn';
  return 'txt-ok';
}
// 紧张警戒卡：剩余额度 ≤10%(与后端 warning_cards_count 口径一致)
function isWarnCard(card) { return !!card && !!card.monthly_limit && calcLimitPct(card) <= 10; }
function hasUsedOverride(card) {
  const v = card && card.used_limit_override;
  return v !== null && v !== undefined && v !== '';
}

const showLimitEdit = ref(false);
const limitForm = reactive({ iccid: '', sim_number: '', monthly_limit: 500000, used_limit_override: '' });

function openLimitEdit(n) {
  if (!n || !n.iccid) return;
  Object.assign(limitForm, {
    iccid: n.iccid,
    sim_number: n.sim_number || '',
    monthly_limit: n.monthly_limit ?? 500000,
    used_limit_override: n.used_limit_override ?? ''
  });
  showLimitEdit.value = true;
}

async function saveLimitEdit() {
  const iccid = String(limitForm.iccid || '').trim();
  if (!iccid) return toast(t('gcashSms.noCardId'), 'error');
  try {
    await adminApi.gcashSmsSaveNumber(iccid, {
      monthly_limit: limitForm.monthly_limit === '' ? undefined : Number(limitForm.monthly_limit),
      used_limit_override: limitForm.used_limit_override === '' ? null : Number(limitForm.used_limit_override)
    });
    showLimitEdit.value = false;
    toast(t('common.saved'), 'success');
    await loadNumbers();
  } catch (e) {
    toast(e.message, 'error');
  }
}

function openNumberEdit(n) {
  if (n) Object.assign(numForm, { isNew: false, iccid: n.iccid || '', sim_number: n.sim_number || '', holder_name: n.holder_name || '', gpo_account_ids: (n.bound_accounts || []).map(a => a.gpo_account_id), current_balance: n.current_balance ?? '', monthly_limit: n.monthly_limit ?? 500000, used_limit_override: n.used_limit_override ?? '' });
  else Object.assign(numForm, { isNew: true, iccid: '', sim_number: '', holder_name: '', gpo_account_ids: [], current_balance: '', monthly_limit: 500000, used_limit_override: '' });
  showNumberEdit.value = true;
}
async function saveNumber() {
  const iccid = String(numForm.iccid || '').trim();
  if (!iccid) return toast(t('gcashSms.enterIccid'), 'error');
  try {
    await adminApi.gcashSmsSaveNumber(iccid, {
      sim_number: (numForm.sim_number || '').trim() || null,
      holder_name: numForm.holder_name || '',
      current_balance: numForm.current_balance === '' ? undefined : Number(numForm.current_balance),
      monthly_limit: numForm.monthly_limit === '' ? undefined : Number(numForm.monthly_limit),
      used_limit_override: numForm.used_limit_override === '' ? null : Number(numForm.used_limit_override)
    });
    await adminApi.gcashSmsSetGpoAccounts(iccid, numForm.gpo_account_ids.map(Number));
    showNumberEdit.value = false; toast(t('common.saved'), 'success'); await loadNumbers();
  } catch (e) { toast(e.message, 'error'); }
}
// 专门的"绑定 GPO 账号"入口(卡列表每张卡一键)
function openBindGpo(n) {
  Object.assign(bindForm, { iccid: n.iccid || '', sim_number: n.sim_number || '', gpo_account_ids: (n.bound_accounts || []).map(a => a.gpo_account_id) });
  bindSearch.value = ''; bindBoundOnly.value = false;
  showBindGpo.value = true;
}
async function saveBindGpo() {
  const iccid = String(bindForm.iccid || '').trim();
  if (!iccid) return toast(t('gcashSms.noCardId'), 'error');
  try {
    await adminApi.gcashSmsSetGpoAccounts(iccid, bindForm.gpo_account_ids.map(Number));
    showBindGpo.value = false; toast(t('gcashSms.bindSaved'), 'success'); await loadNumbers();
  } catch (e) { toast(e.message, 'error'); }
}
function openTopup(n, a) {
  Object.assign(topupForm, {
    iccid: n.iccid, sim_number: n.sim_number, accounts: n.bound_accounts || [],
    gpo_account_id: a ? a.gpo_account_id : '',
    locked: !!a,   // 点某个 GPO 药丸进来 → 只充这个账号
    customer_mobile: toLocalMobile(n.sim_number),  // 预填成 09 格式,可手改(读不到号/填错都能救)
    // 填了真实姓名就用真实的,没填则自动给个随机菲名(仍可手改)
    account_name: (n.holder_name || '').trim() || randomFilipinoName(),
    amount: '',
  });
  Object.assign(topupLogin, { loading: false, otp: false, code: '', verifying: false });
  topupDone.value = null;
  topupSubmitting.value = false;
  showTopup.value = true;
}

// 线下组:手动添加 GCash 账号
const showAddManual = ref(false);
const addManualForm = reactive({ sim_number: '', holder_name: '', current_balance: '' });
function openAddManual() { Object.assign(addManualForm, { sim_number: '', holder_name: '', current_balance: '' }); showAddManual.value = true; }
async function doAddManual() {
  const sim = toLocalMobile(addManualForm.sim_number);
  if (!/^09\d{9}$/.test(sim)) return toast(t('gcashSms.badMobile'), 'error');
  try {
    await adminApi.gcashSmsAddManualNumber({
      sim_number: sim,
      holder_name: addManualForm.holder_name || '',
      current_balance: addManualForm.current_balance === '' ? null : addManualForm.current_balance,
    });
    showAddManual.value = false;
    toast(t('gcashSms.addManualOk'), 'success');
    await loadNumbers();
  } catch (e) { toast(e.message, 'error'); }
}
// GPO 接口要本地 11 位号(09XXXXXXXXX)；卡里存的可能是 639.../+63.../09... → 统一成 09 格式
function toLocalMobile(num) {
  let d = String(num || '').replace(/\D/g, '');
  if (d.startsWith('63')) d = d.slice(2);
  d = d.replace(/^0+/, '');
  return d ? '0' + d : '';
}
async function doTopup() {
  const gid = topupForm.gpo_account_id;
  const amt = Number(topupForm.amount);
  if (!gid) return toast(t('gcashSms.selectTargetGpo'), 'error');
  // 离线账号不能发起内充:先在弹窗顶部点"登录"
  if (selectedTopupAcc.value && !selectedTopupAcc.value.gpo_session_at) return toast(t('gcashSms.needLoginFirst'), 'error');
  if (!(amt > 0)) return toast(t('gcashSms.amountGtZero'), 'error');
  // 收款号以弹窗里(可编辑)的为准,再规整成 09 格式;读不到卡号时操作员手填也能内充。
  const mobile = toLocalMobile(topupForm.customer_mobile);
  if (!/^09\d{9}$/.test(mobile)) return toast(t('gcashSms.badMobile'), 'error');
  const name = (topupForm.account_name || '').trim();
  const acc = (topupForm.accounts || []).find(a => a.gpo_account_id === Number(gid));
  if (!confirm(t('gcashSms.topupConfirm', { account: acc?.account_name || acc?.mobile_no || gid, amount: amt, mobile }))) return;
  if (topupSubmitting.value) return;
  topupSubmitting.value = true;
  try {
    // 复用现有协议 Pa-Cash-Out：GPO账号发起 cashout，收款号=GCash卡号(09格式) → 短信→自动回复→充值成功
    const r = await adminApi.protocolCashout(Number(gid), { customer_mobile: mobile, amount: amt, account_name: name || undefined });
    // 不自动关窗:弹窗内轮询显示实时状态,由操作员看清后手动关闭
    topupDone.value = { pending: !!r?.pending, amount: amt, mobile, account: formatGpoLabel(acc), transferId: r?.transfer_id || null, status: 'processing', credited: false };
    startTopupPoll(r?.transfer_id || null);
    await loadStats();
  } catch (e) { toast(e.message, 'error'); }
  finally { topupSubmitting.value = false; }
}

// 短信
function toggleAllMsgs(on) { selMsgIds.value = on ? msgs.value.map(m => m.id) : []; }
async function deleteMsg(m) {
  if (!confirm(t('gcashSms.deleteMsgConfirm'))) return;
  try { await adminApi.gcashSmsDeleteMessage(m.id); toast(t('gcashSms.deleted'), 'success'); await loadMsgs(msgFilter.page); await loadStats(); }
  catch (e) { toast(e.message, 'error'); }
}
async function batchDeleteMsgs() {
  if (!selMsgIds.value.length || !confirm(t('gcashSms.batchDeleteMsgsConfirm', { n: selMsgIds.value.length }))) return;
  try { await adminApi.gcashSmsBatchDeleteMessages(selMsgIds.value); toast(t('gcashSms.deleted'), 'success'); await loadMsgs(msgFilter.page); await loadStats(); }
  catch (e) { toast(e.message, 'error'); }
}
async function doReply(m, fromDrawer) {
  try { await adminApi.gcashSmsReply(m.id); toast(t('gcashSms.queuedForSend'), 'success'); if (fromDrawer && drawer.value) await viewCard(drawer.value); else await loadMsgs(msgFilter.page); await loadStats(); }
  catch (e) { toast(e.message, 'error'); }
}

// 远程看屏/点控。优先实时投屏(ws-scrcpy),没配置则退回截图看屏。
async function openRemote(n) {
  if (!n.device_code) return toast(t('gcashSms.notLinkedDevice'), 'error');
  remoteDev.value = n.device_code; remoteImg.value = ''; remoteMirrorUrl.value = ''; remoteMode.value = 'shot';
  showRemote.value = true;
  try {
    const m = await adminApi.gcashSmsRemoteMirror(n.device_code);
    if (m && m.enabled && m.url) { remoteMode.value = 'mirror'; remoteMirrorUrl.value = m.url; return; }
  } catch (e) {}
  startShotMode();  // 退回截图
}
function startShotMode() {
  remoteMode.value = 'shot'; remoteMirrorUrl.value = ''; remoteStale.value = true;
  reqShot();
  if (remoteTimer) clearInterval(remoteTimer);
  remoteTimer = setInterval(pollRemote, 1300);
}
function closeRemote() { showRemote.value = false; remoteMirrorUrl.value = ''; remoteMode.value = 'shot'; if (remoteTimer) { clearInterval(remoteTimer); remoteTimer = null; } }
async function reqShot() { try { await adminApi.gcashSmsRemoteShot(remoteDev.value); } catch (e) {} }
async function pollRemote() {
  if (document.hidden) return;   // 后台标签页不再持续截屏
  try {
    await adminApi.gcashSmsRemoteShot(remoteDev.value);           // 请求下一帧
    const d = await adminApi.gcashSmsRemoteLatest(remoteDev.value); // 取最新图
    if (d.url) { remoteImg.value = d.url + '?t=' + Date.now(); if (d.width) remoteNatW.value = d.width; if (d.height) remoteNatH.value = d.height; }
  } catch (e) {}
}
function onRemoteLoad() { remoteStale.value = false; const el = remoteImgEl.value; if (el && el.naturalWidth) { remoteNatW.value = el.naturalWidth; remoteNatH.value = el.naturalHeight; } }
async function tapRemote(ev) {
  const el = remoteImgEl.value; if (!el || !remoteNatW.value) return;
  const rect = el.getBoundingClientRect();
  const x = Math.round((ev.clientX - rect.left) / rect.width * remoteNatW.value);
  const y = Math.round((ev.clientY - rect.top) / rect.height * remoteNatH.value);
  try { await adminApi.gcashSmsRemoteTap(remoteDev.value, x, y); toast(t('gcashSms.tapped', { x, y }), 'success'); setTimeout(pollRemote, 500); } catch (e) { toast(e.message, 'error'); }
}
async function remoteKey(k) { try { await adminApi.gcashSmsRemoteKey(remoteDev.value, k); setTimeout(pollRemote, 500); } catch (e) { toast(e.message, 'error'); } }

// 切卡
async function openSwitch() { showSwitch.value = true; Object.assign(switchForm, { device_code: deviceOptions.value[0]?.code || '', device_code_manual: '', slot: 1 }); }
async function doSwitch() {
  const dev = (switchForm.device_code_manual || switchForm.device_code || '').trim();
  if (!dev) return toast(t('gcashSms.selectOrEnterDevice'), 'error');
  const slot = Number(switchForm.slot);
  if (!(slot >= 1 && slot <= 16)) return toast(t('gcashSms.slotMustRange'), 'error');
  try { await adminApi.gcashSmsSwitch({ device_code: dev, slot }); toast(t('gcashSms.switchSent', { slot }), 'success'); showSwitch.value = false; }
  catch (e) { toast(e.message, 'error'); }
}

// 扫卡
async function openScan() { showScan.value = true; Object.assign(scanForm, { device_code: deviceOptions.value[0]?.code || '', device_code_manual: '', from: 1, to: 5 }); }
async function doScan() {
  const dev = (scanForm.device_code_manual || scanForm.device_code || '').trim();
  if (!dev) return toast(t('gcashSms.selectOrEnterDevice'), 'error');
  const from = Number(scanForm.from), to = Number(scanForm.to);
  if (!(from >= 1 && from <= 16 && to >= 1 && to <= 16)) return toast(t('gcashSms.slotsMustRange'), 'error');
  try {
    const r = await adminApi.gcashSmsScan({ device_code: dev, from, to });
    toast(t('gcashSms.scanSent', { slots: (r.slots || []).join(',') }), 'success');
    showScan.value = false;
  } catch (e) { toast(e.message, 'error'); }
}

// 设置
// 工具栏开关和"设置"页表单是同一个字段，两边都要同步，否则设置页保存会把开关写回旧值
async function toggleAuto(on) { try { await adminApi.gcashSmsSaveSettings({ auto_reply_enabled: on ? 1 : 0 }); settings.auto_reply_enabled = on ? 1 : 0; form.auto_reply_enabled = on ? 1 : 0; toast(on ? t('gcashSms.autoReplyOn') : t('gcashSms.autoReplyOff'), 'success'); } catch (e) { toast(e.message, 'error'); } }
async function saveSettings() {
  // 「回复给谁」:发件人 → 'sender';固定号码 → 存该号码本身(后端 resolveReplyTo 直接用)
  if (form.reply_to_mode === 'fixed') {
    const num = String(form.reply_to_number || '').trim();
    if (!num) return toast(t('gcashSms.replyToNumberRequired'), 'error');
    form.reply_to = num;
  } else {
    form.reply_to = 'sender';
  }
  try {
    const { reply_to_mode, reply_to_number, ...payload } = form;
    await adminApi.gcashSmsSaveSettings(payload);
    Object.assign(settings, payload);
    toast(t('common.saved'), 'success');
  } catch (e) { toast(e.message, 'error'); }
}

// 自定义设备名称
const showDeviceName = ref(false);
const devNameForm = reactive({ device_code: '', custom_name: '', device_name: '' });
function openDeviceName(g) {
  Object.assign(devNameForm, { device_code: g.device_code, custom_name: g.custom_name || '', device_name: g.device_name || g.device_code });
  showDeviceName.value = true;
}
async function saveDeviceName() {
  const code = devNameForm.device_code;
  if (!code) return;
  try {
    await adminApi.gcashSmsSetDeviceName(code, devNameForm.custom_name.trim());
    showDeviceName.value = false;
    toast(t('common.saved'), 'success');
    await loadNumbers();
  } catch (e) { toast(e.message, 'error'); }
}

// 卡备注 / 标签(手动)
const showRemark = ref(false);
const remarkForm = reactive({ iccid: '', sim_number: '', remark: '', tags: [] });
const tagInput = ref('');
function splitTags(s) { return String(s || '').split(',').map(x => x.trim()).filter(Boolean); }
// 标签固定调色板:按标签文本哈希取色,同名标签颜色一致
const TAG_PALETTE = [
  ['#e0f2fe', '#0369a1'], ['#dcfce7', '#15803d'], ['#fef3c7', '#b45309'],
  ['#fee2e2', '#b91c1c'], ['#f3e8ff', '#7e22ce'], ['#e0e7ff', '#4338ca'],
  ['#fce7f3', '#be185d'], ['#ccfbf1', '#0f766e'],
];
function tagColor(tg) {
  let h = 0;
  for (let i = 0; i < tg.length; i++) h = (h * 31 + tg.charCodeAt(i)) >>> 0;
  const [bg, fg] = TAG_PALETTE[h % TAG_PALETTE.length];
  return `background:${bg};color:${fg}`;
}
function openRemark(card) {
  Object.assign(remarkForm, { iccid: card.iccid || '', sim_number: card.sim_number || '', remark: card.remark || '', tags: splitTags(card.tags) });
  tagInput.value = '';
  showRemark.value = true;
}
function addTag() {
  const v = tagInput.value.trim().slice(0, 20);
  if (v && !remarkForm.tags.includes(v) && remarkForm.tags.length < 8) remarkForm.tags.push(v);
  tagInput.value = '';
}
function removeTag(i) { remarkForm.tags.splice(i, 1); }
function tagInputKey(e) {
  // 逗号也提交一个标签;退格在空输入时删除最后一个
  if (e.key === ',') { e.preventDefault(); addTag(); }
  else if (e.key === 'Backspace' && !tagInput.value && remarkForm.tags.length) remarkForm.tags.pop();
}
async function saveRemark() {
  const iccid = String(remarkForm.iccid || '').trim();
  if (!iccid) return toast(t('gcashSms.noCardId'), 'error');
  if (tagInput.value.trim()) addTag();   // 未回车的残留输入也一并保存
  try {
    await adminApi.gcashSmsSaveNumber(iccid, { remark: remarkForm.remark || '', tags: remarkForm.tags.join(',') });
    showRemark.value = false;
    toast(t('common.saved'), 'success');
    await loadNumbers();
  } catch (e) { toast(e.message, 'error'); }
}

watch(tab, (tabKey) => {
  window.scrollTo({ top: 0, behavior: 'smooth' });
  if (tabKey === 'sms') loadMsgs(1);
  else if (tabKey === 'credits') loadCredits();
});

let timer = null;
function pollAll() {
  if (document.hidden) return;   // 页面在后台就不打接口
  // 用户正在输入,或有弹窗打开时,跳过这轮自动刷新——否则列表重建会让输入框失焦、打不了字。
  const ae = document.activeElement;
  if (ae && ['INPUT', 'TEXTAREA', 'SELECT'].includes(ae.tagName)) return;
  if (showTopup.value || showBindGpo.value || showNumberEdit.value || showAddManual.value || showLimitEdit.value || showRemote.value) return;
  loadNumbers(); loadStats();
  if (tab.value === 'sms') loadMsgs(msgFilter.page);
  else if (tab.value === 'credits') loadCredits();   // 切卡是异步回报，结果要能自己刷出来
  if (drawer.value) viewCard(drawer.value);
}
onMounted(() => { refreshAll(); timer = setInterval(pollAll, 8000); });
onUnmounted(() => { if (timer) clearInterval(timer); if (remoteTimer) clearInterval(remoteTimer); });
</script>

<style scoped>
.gcs { gap: 12px; }
/* 本页在高度受限的 flex 列中(.content-body > .stack)。含表格的面板会 flex:1 内部滚动,
   但按钮行/筛选行/统计卡默认可收缩,展开设备后会被压扁裁切。这里让这些固定行不收缩,
   只有含表格的面板参与收缩+滚动。 */
.gcs > .panel:not(:has(table)),
.gcs > .stat-cards { flex-shrink: 0; }
.sc-sub { font-size: 15px; font-weight: 500; color: #94a3b8; }
.gcs-toolbar { display: flex; align-items: center; gap: 12px; min-height: 52px; height: 52px; padding: 0 16px; flex-wrap: nowrap; box-sizing: border-box; border-radius: 10px; }
/* 可点击的概览卡片(跳转到对应筛选视图) */
.sc-click { cursor: pointer; transition: transform .12s ease, box-shadow .12s ease, border-color .12s ease; }
.sc-click:hover { transform: translateY(-2px); box-shadow: 0 4px 12px rgba(15,23,42,.10); }
.sc-click.sc-on { border-color: #0f766e; box-shadow: 0 0 0 2px rgba(15,118,110,.18); }
/* 当前生效的卡列表筛选提示条 */
.filter-note { display: flex; align-items: center; gap: 10px; padding: 8px 12px; font-size: 13px; color: #b45309; background: #fffbeb; border: 1px solid #fde68a; }
/* 未分槽分隔行 */
.sep-row td { background: #f8fafc; color: #64748b; font-size: 12px; font-weight: 600; padding: 6px 12px; border-bottom: 1px solid #e2e8f0; }
/* 切卡记录头部 */
.sw-head { display: flex; align-items: center; gap: 8px; margin-bottom: 6px; }
.sw-head .spacer { flex: 1; }
.sw-head select { padding: 4px 8px; border: 1px solid var(--border, #ddd); border-radius: 6px; font-size: 13px; }
/* 首屏骨架 */
.sk-wrap { padding: 6px 0; }
.sk-line { height: 46px; margin-bottom: 10px; border-radius: 8px; background: linear-gradient(90deg, #f1f5f9 25%, #e2e8f0 37%, #f1f5f9 63%); background-size: 400% 100%; animation: sk 1.3s ease infinite; }
@keyframes sk { 0% { background-position: 100% 50%; } 100% { background-position: 0 50%; } }
.bar { display: flex; align-items: center; gap: 10px; flex-wrap: wrap; padding: 8px 12px; }
.gcs-toolbar .spacer, .bar .spacer { flex: 1; }
.bar .quick-search { width: 240px; max-width: 45vw; padding: 6px 10px; border: 1px solid var(--border, #ddd); border-radius: 6px; }
.bar .search-hits { white-space: nowrap; font-size: 12px; }
.topup-done { text-align: center; padding: 18px 8px 8px; }
.topup-done .done-icon { font-size: 40px; line-height: 1; margin-bottom: 10px; }
.topup-done .done-title { display: block; font-size: 15px; margin-bottom: 8px; }
.topup-done .done-detail { font-size: 16px; font-weight: 600; margin: 4px 0 10px; }
.topup-done .st-good { color: #059669; }
.topup-done .st-bad { color: #dc2626; }
.topup-done .st-wait { color: #d97706; }
.filter-bar { display: flex; align-items: center; gap: 8px; padding: 8px 12px; flex-wrap: nowrap; overflow-x: auto; }
.filter-bar select { flex: none; width: 130px; padding: 6px 8px; border: 1px solid var(--border, #ddd); border-radius: 6px; }
.filter-bar .kw { flex: 1; min-width: 140px; padding: 6px 9px; border: 1px solid var(--border, #ddd); border-radius: 6px; }
.filter-bar button { flex: none; white-space: nowrap; }
.tabs { display: inline-flex; align-items: center; gap: 4px; flex-shrink: 0; border-bottom: 2px solid #e2e8f0; padding-bottom: 0; }
.tab { height: 36px; padding: 0 18px; font-size: 13px; font-weight: 500; color: #94a3b8; background: transparent; border: none; border-radius: 8px 8px 0 0; cursor: pointer; white-space: nowrap; transition: all 0.15s ease; display: inline-flex; align-items: center; justify-content: center; margin-bottom: -2px; }
.tab:hover:not(.on) { color: #475569; background: #f1f5f9; }
.tab.on { background: #0f766e; color: #fff; font-weight: 700; border-radius: 8px; margin-bottom: -2px; border-bottom: 2px solid #0f766e; box-shadow: 0 2px 8px rgba(15,118,110,.28); }
.auto-switch { display: inline-flex; align-items: center; gap: 8px; font-size: 13px; cursor: pointer; white-space: nowrap; }
.auto-switch .lbl { font-weight: 600; }
.auto-switch .sw { position: relative; width: 42px; height: 22px; border-radius: 11px; background: #c8ccd4; transition: background .18s; flex: none; }
.auto-switch .sw.on { background: #35b46a; }
.auto-switch .sw input { position: absolute; inset: 0; opacity: 0; margin: 0; cursor: pointer; }
.auto-switch .sw .knob { position: absolute; top: 2px; left: 2px; width: 18px; height: 18px; border-radius: 50%; background: #fff; box-shadow: 0 1px 2px rgba(0,0,0,.3); transition: left .18s; }
.auto-switch .sw.on .knob { left: 22px; }
.auto-switch .state { min-width: 16px; color: #999; font-weight: 600; }
.auto-switch .state.on { color: #35b46a; }
.gcs-table { width: 100%; border-collapse: collapse; font-size: 13px; }
.gcs-table th, .gcs-table td { padding: 7px 9px; border-bottom: 1px solid var(--border, #eee); text-align: left; vertical-align: top; }
.gcs-table tbody tr:hover { background: var(--hover, #f5f7fa); }
.mono { font-family: ui-monospace, Menlo, monospace; }
.bal { font-weight: 600; }
.content { max-width: 420px; white-space: normal; color: #333; }
/* 设备分组主题色 */
.dev-group { border-radius: 10px; margin-bottom: 14px; overflow: hidden; box-shadow: 0 1px 3px rgba(0,0,0,0.05); transition: all 0.2s; }
.dev-theme-0 { border: 1px solid #bae6fd; }
.dev-theme-0 .dev-head { background: linear-gradient(135deg, #f0f9ff, #e0f2fe); color: #0369a1; }
.dev-theme-0 .gcs-table.slots th { background: #e0f2fe; color: #0369a1; border-bottom: 2px solid #bae6fd; }

.dev-theme-1 { border: 1px solid #a7f3d0; }
.dev-theme-1 .dev-head { background: linear-gradient(135deg, #ecfdf5, #dcfce7); color: #047857; }
.dev-theme-1 .gcs-table.slots th { background: #dcfce7; color: #047857; border-bottom: 2px solid #a7f3d0; }

.dev-theme-2 { border: 1px solid #ddd6fe; }
.dev-theme-2 .dev-head { background: linear-gradient(135deg, #f5f3ff, #ede9fe); color: #6d28d9; }
.dev-theme-2 .gcs-table.slots th { background: #ede9fe; color: #6d28d9; border-bottom: 2px solid #ddd6fe; }

.dev-theme-3 { border: 1px solid #fde68a; }
.dev-theme-3 .dev-head { background: linear-gradient(135deg, #fffbeb, #fef3c7); color: #b45309; }
.dev-theme-3 .gcs-table.slots th { background: #fef3c7; color: #b45309; border-bottom: 2px solid #fde68a; }

.dev-head { display: flex; align-items: center; gap: 8px; padding: 10px 14px; cursor: pointer; user-select: none; font-size: 14px; }
.dev-head:hover { filter: brightness(0.97); }
.dev-head .caret { font-size: 12px; font-weight: 600; padding: 3px 10px; border-radius: 6px; background: rgba(255,255,255,0.7); border: 1px solid rgba(0,0,0,0.1); color: inherit; white-space: nowrap; transition: all 0.15s; }
.dev-head .caret:hover { background: rgba(255,255,255,0.9); }
.dev-head .caret.open { background: rgba(0,0,0,0.06); }
.dev-head .spacer { flex: 1; }
.dev-body { padding: 4px 8px 8px; background: #fff; }
.gcs-table.slots { border-collapse: collapse; width: 100%; table-layout: auto; }
.gcs-table.slots th, .gcs-table.slots td { padding: 8px 12px; vertical-align: middle; border-right: 1px solid var(--border-light, #f1f5f9); }
.gcs-table.slots th:last-child, .gcs-table.slots td:last-child { border-right: none; }
.gcs-table.slots th { font-size: 14px; font-weight: 700; text-align: left; }
.gcs-table.slots tbody tr:nth-child(odd) { background-color: #ffffff; }
.gcs-table.slots tbody tr:nth-child(even) { background-color: #f8fafc; } /* 淡灰蓝隔行淡背景 */
.gcs-table.slots tbody tr:hover { background-color: #f0f7ff !important; transition: background-color 0.15s ease; } /* 鼠标悬停柔蓝高亮 */

/* 预设工具栏按钮样式 */
.btn-preset { padding: 6px 14px; font-size: 13px; font-weight: 600; border-radius: 8px; border: none; cursor: pointer; transition: all 0.2s ease; display: inline-flex; align-items: center; gap: 4px; box-shadow: 0 1px 3px rgba(0,0,0,0.1); }
.btn-preset:hover:not(:disabled) { transform: translateY(-1px); box-shadow: 0 4px 8px rgba(0,0,0,0.15); filter: brightness(1.05); }
.btn-preset:disabled { opacity: 0.5; cursor: not-allowed; transform: none; box-shadow: none; }
.btn-emerald { background: linear-gradient(135deg, #10b981, #059669); color: #fff; }
.btn-indigo { background: linear-gradient(135deg, #6366f1, #4f46e5); color: #fff; }
.btn-sky { background: linear-gradient(135deg, #0ea5e9, #0284c7); color: #fff; }
.btn-amber { background: linear-gradient(135deg, #f59e0b, #d97706); color: #fff; }
.btn-rose { background: linear-gradient(135deg, #ef4444, #dc2626); color: #fff; }

/* 表格内迷你操作按钮 */
.act-cell { display: flex; gap: 6px; align-items: center; }
.btn-act { padding: 3px 9px; font-size: 12px; font-weight: 600; border-radius: 6px; border: 1px solid transparent; cursor: pointer; transition: all 0.15s ease; outline: none; }
.btn-act:hover { transform: scale(1.04); }
.act-blue { background: #e0f2fe; color: #0284c7; border-color: #bae6fd; }
.act-blue:hover { background: #0284c7; color: #fff; }
.act-purple { background: #f3e8ff; color: #7e22ce; border-color: #e9d5ff; }
.act-purple:hover { background: #7e22ce; color: #fff; }
.act-red { background: #ffe4e6; color: #e11d48; border-color: #fecdd3; }
.act-red:hover { background: #e11d48; color: #fff; }
.act-note { background: #fef9c3; color: #a16207; border-color: #fde68a; }
.act-note:hover { background: #a16207; color: #fff; }
.act-note.has-note { background: #a16207; color: #fff; border-color: #a16207; }
.card-remark { margin-top: 4px; font-size: 11px; color: #78716c; max-width: 200px; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }
.card-tags { display: flex; flex-wrap: wrap; gap: 3px; margin-top: 4px; }
.card-tag { display: inline-flex; align-items: center; gap: 2px; font-size: 10px; font-weight: 700; padding: 1px 7px; border-radius: 10px; line-height: 1.5; white-space: nowrap; }
.tag-editor { display: flex; flex-wrap: wrap; gap: 4px; align-items: center; padding: 6px; border: 1px solid #d1d5db; border-radius: 6px; min-height: 38px; }
.tag-editor input { border: none; outline: none; flex: 1; min-width: 90px; font-size: 13px; padding: 2px; }
.tag-x { cursor: pointer; font-weight: 700; opacity: 0.6; }
.tag-x:hover { opacity: 1; }
.act-bind { background: #e0e7ff; color: #4338ca; border-color: #c7d2fe; font-weight: 600; padding: 4px 10px; }
.act-bind:hover { background: #4338ca; color: #fff; }
.act-bind-sm { background: #eef2ff; color: #4f46e5; border-color: #e0e7ff; font-size: 11px; padding: 2px 7px; margin-left: 6px; }
.act-bind-sm:hover { background: #4f46e5; color: #fff; }
.gcs-table.slots .slot-no { width: 52px; color: #64748b; font-size: 12px; white-space: nowrap; }
.gcs-table.slots .slot-empty { color: #b6bcc6; font-size: 12px; }
.gcs-table.slots .slot-empty .link { margin-left: 8px; font-size: 12px; }
.bind-btn { color: #2b6cb0; font-weight: 600; }
.pill.active-pill { background: linear-gradient(135deg, #10b981, #059669); color: #ffffff; border: none; font-weight: 700; margin-left: 6px; padding: 2px 9px; border-radius: 6px; box-shadow: 0 1px 3px rgba(16,185,129,0.3); }
.holder-name-view { margin-top: 3px; font-size: 11px; color: #64748b; font-weight: 400; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; max-width: 160px; }
.online-btn-inline { font-size: 12px; font-weight: 600; color: #047857; background: linear-gradient(135deg, #dcfce7, #a7f3d0); border: 1px solid #6ee7b7; border-radius: 6px; padding: 2px 8px; cursor: pointer; text-decoration: none; margin-left: 6px; transition: all 0.15s ease; box-shadow: 0 1px 2px rgba(16,185,129,0.15); }
.online-btn-inline:hover { background: linear-gradient(135deg, #10b981, #059669); color: #ffffff; border-color: #059669; transform: scale(1.05); box-shadow: 0 2px 5px rgba(16,185,129,0.3); }
.dot { display: inline-block; width: 8px; height: 8px; border-radius: 50%; margin-right: 6px; }
.dot.on { background: #10b981; box-shadow: 0 0 6px rgba(16,185,129,0.6); } .dot.off { background: #bbb; }
.pill { display: inline-block; padding: 1px 8px; border-radius: 10px; font-size: 12px; background: #eef1f5; }
.pill.warn { background: #fff0e0; color: #d1730f; } .pill.ok { background: #10b981; color: #ffffff; font-weight: 700; }
.gpo-pill { display: inline-flex; flex-direction: column; align-items: flex-start; line-height: 1.25; padding: 3px 9px; vertical-align: top; margin: 2px 4px 2px 0; }
.gpo-pill .gpo-bal { font-size: 13px; font-weight: 800; color: #fff; }
.gpo-pill .gpo-name { font-size: 11px; font-weight: 500; opacity: 0.92; }
.gpo-pill.bal-low { background: #ef4444; }   /* 低于最低:红 */
.gpo-pill.bal-over-max { background: #7c3aed; } /* 高于最高:紫 */
.gpo-pill.bal-normal { background: #2563eb; } /* 正常:蓝 */
.pill.err { background: #fdeaea; color: #c0392b; } .pill.submitted { background: #e0f2fe; color: #0369a1; } .pill.t-topup { background: #fff0e0; color: #d1730f; } .pill.t-balance { background: #eaf2fd; color: #2b6cb0; }
.reply-preview { margin-top: 3px; font-size: 12px; color: #666; }
.gpo-bal { font-size: 11px; color: #2b6cb0; } .iccid { font-size: 10px; color: #94a3b8; margin-top: 2px; }
.gpo-line { display: flex; align-items: center; gap: 6px; margin-bottom: 2px; }
.acc-cell-wrap { display: flex; flex-direction: column; gap: 2px; padding: 2px 0; }
.acc-num-line { display: flex; align-items: center; gap: 6px; }
.limit-info-sub { display: flex; flex-direction: column; gap: 2px; font-size: 11px; line-height: 1.35; }
.limit-line { display: flex; align-items: center; gap: 4px; white-space: nowrap; }
.limit-line .lbl { color: #64748b; font-size: 11px; }
.limit-line .val { font-size: 12px; font-weight: 600; }
.limit-line .val-limit { color: #2563eb; } /* 蓝色 */
.limit-line .val-used { color: #d97706; }  /* 琥珀橙色 */
.limit-line .val-rem { font-weight: 700; }
.font-bold { font-weight: 600; }
.manual-tag { color: #d1730f; margin-left: 4px; font-size: 11px; font-weight: bold; cursor: help; background: #fef3c7; padding: 0 4px; border-radius: 4px; }
.txt-ok { color: #10b981 !important; }
.txt-warn { color: #d97706 !important; }
.txt-danger { color: #ef4444 !important; font-weight: 800 !important; }
.limit-col-cell.clickable-cell { cursor: pointer; border-radius: 6px; padding: 4px 6px; transition: background .15s; }
.limit-col-cell.clickable-cell:hover { background: #f0f4f9; }
.limit-col-cell .edit-icon { color: #94a3b8; font-size: 11px; margin-left: 2px; opacity: 0.7; }
.limit-col-cell:hover .edit-icon { color: #2563eb; opacity: 1; }
.input-with-btn { display: flex; gap: 8px; align-items: center; }
.input-with-btn input { flex: 1; }
.sm-btn { padding: 4px 10px; font-size: 12px; white-space: nowrap; border: 1px solid var(--border, #ccc); border-radius: 6px; cursor: pointer; background: #fff; }
.sm-btn:hover { background: #f1f5f9; color: #2563eb; }
.pill.clickable { cursor: pointer; } .pill.clickable:hover { filter: brightness(0.95); text-decoration: underline; }
.bind-search { display: flex; gap: 8px; align-items: center; margin-bottom: 8px; }
.bind-search input { flex: 1; padding: 6px 10px; border: 1px solid var(--border, #e2e8f0); border-radius: 6px; font-size: 13px; }
.bind-search .chip-btn { white-space: nowrap; }
.multi-bind { max-height: 200px; overflow: auto; border: 1px solid var(--border, #eee); border-radius: 6px; padding: 8px; margin-bottom: 12px; }
.multi-bind .chk { display: block; margin-bottom: 6px; font-size: 13px; cursor: pointer; }
.multi-bind .chk input { width: auto; margin-right: 6px; }
.filter-bar .chip-btn { flex: none; }
.filter-sep { width: 1px; height: 20px; background: #e2e8f0; flex: none; margin: 0 2px; }
.chip-bar { display: flex; gap: 8px; align-items: center; margin-bottom: 8px; padding: 6px 12px; }
.chip-btn { padding: 4px 12px; font-size: 13px; border-radius: 16px; border: 1px solid var(--border, #dcdfe6); background: #f8fafc; color: #475569; cursor: pointer; transition: all .15s; }
.chip-btn:hover { background: #e2e8f0; color: #1e293b; }
.chip-btn.on { background: #2563eb; color: #fff; border-color: #2563eb; font-weight: 600; }
.chip-btn.warn-chip.on { background: #d97706; color: #fff; border-color: #d97706; }
.parse-failed-row { background: #fff5f5 !important; }
.parse-failed-row:hover { background: #fee2e2 !important; }
.err-tag { background: #fee2e2; color: #dc2626; font-weight: 600; }

.muted { color: #999; } .link { background: none; border: none; color: #2b6cb0; cursor: pointer; padding: 0 4px; }
.link.danger, .danger { color: #c0392b; } button.danger { border: 1px solid #e3b4b0; background: #fff; border-radius: 8px; padding: 6px 12px; }
button.danger:disabled { opacity: .5; }
.manual { color: #d1730f; margin-left: 4px; font-size: 11px; } .empty { text-align: center; color: #999; padding: 24px; } .nowrap { white-space: nowrap; }
.pager { display: flex; gap: 12px; align-items: center; justify-content: center; padding: 10px; font-size: 13px; }
.section-label { font-weight: 600; margin-bottom: 8px; }
.set-panel label { display: block; margin-bottom: 12px; font-size: 13px; max-width: 560px; }
.set-panel input, .set-panel select { width: 100%; margin-top: 4px; padding: 7px 9px; border: 1px solid var(--border, #ddd); border-radius: 6px; box-sizing: border-box; }
.set-panel .hint { font-size: 12px; color: #888; margin: 0 0 12px; }
.gcs-modal { position: fixed; inset: 0; background: rgba(0,0,0,.35); display: flex; align-items: center; justify-content: center; z-index: 50; }
.gcs-modal-body { background: var(--card, #fff); border-radius: 10px; padding: 20px; width: min(520px, 92vw); max-height: 90vh; overflow: auto; }
.gcs-modal-body.wide { width: min(900px, 95vw); }
.remote-body { width: auto; }
.remote-screen { display: flex; justify-content: center; background: #000; border-radius: 8px; min-width: 280px; min-height: 400px; align-items: center; }
.remote-screen img { max-height: 72vh; max-width: 90vw; cursor: crosshair; display: block; }
.remote-screen .empty { color: #aaa; }
.remote-screen.mirror { width: 420px; max-width: 92vw; height: 74vh; }
.remote-screen.mirror iframe { width: 100%; height: 100%; border: 0; background: #000; border-radius: 8px; }
.remote-ctrl { display: flex; gap: 10px; align-items: center; margin-top: 10px; }
.remote-ctrl button { padding: 6px 14px; border: 1px solid var(--border, #ccc); border-radius: 8px; background: #fff; cursor: pointer; }
.gcs-modal-body h3 { margin: 0 0 12px; } .gcs-modal-body .dh { display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px; }
.gcs-modal-body label { display: block; margin-bottom: 12px; font-size: 13px; }
.gcs-modal-body input, .gcs-modal-body select { width: 100%; margin-top: 4px; padding: 7px 9px; border: 1px solid var(--border, #ddd); border-radius: 6px; box-sizing: border-box; }
.row-end { display: flex; justify-content: flex-end; gap: 10px; } button.ghost { background: transparent; border: 1px solid var(--border, #ccc); }
.row-end button:disabled { opacity: .5; cursor: not-allowed; }
/* 充值弹窗:GPO 账号登录状态条 */
.gpo-login-row { display: flex; align-items: center; gap: 7px; padding: 8px 12px; margin-bottom: 12px; border-radius: 8px; font-size: 13px; }
.gpo-login-row.is-on { background: #ecfdf5; border: 1px solid #a7f3d0; }
.gpo-login-row.is-off { background: #fff1f2; border: 1px solid #fecdd3; }
.gpo-login-row .st-label { color: #64748b; }
.gpo-login-row .st-on { color: #047857; }
.gpo-login-row .st-off { color: #be123c; }
.gpo-login-row .spacer { flex: 1; }
.btn-login { padding: 4px 14px; font-size: 12px; font-weight: 700; border: none; border-radius: 6px; cursor: pointer; color: #fff; background: linear-gradient(135deg, #10b981, #059669); box-shadow: 0 1px 3px rgba(16,185,129,.3); transition: all .15s ease; white-space: nowrap; }
.btn-login:hover:not(:disabled) { filter: brightness(1.06); transform: translateY(-1px); }
.btn-login:disabled { opacity: .6; cursor: wait; }
.btn-login.ghosted { background: #fff; color: #047857; border: 1px solid #a7f3d0; box-shadow: none; }
.otp-row { display: flex; gap: 8px; align-items: center; margin: -4px 0 12px; }
.otp-row input { flex: 1; padding: 7px 9px; border: 1px solid var(--border, #ddd); border-radius: 6px; font-family: ui-monospace, Menlo, monospace; letter-spacing: 2px; box-sizing: border-box; }
.otp-row button { white-space: nowrap; }
.fixed-acc { margin-top: 4px; padding: 7px 9px; border: 1px solid #e2e8f0; background: #f8fafc; border-radius: 6px; font-size: 13px; color: #334155; font-weight: 600; }

/* 补款 */
.act-fund { color: #0f766e; border-color: #99f6e4; background: #f0fdfa; }
.act-fund:hover { background: #ccfbf1; }
.fund-last { margin-top: 3px; font-size: 11px; cursor: pointer; white-space: nowrap; }
.fund-created, .fund-pending { color: #b45309; }
.fund-succeeded { color: #16a34a; }
.fund-failed, .fund-error { color: #dc2626; }
.fund-channels { display: flex; flex-direction: column; gap: 8px; margin-bottom: 12px; }
.fund-ch { display: flex; gap: 10px; align-items: flex-start; padding: 10px 12px; border: 1.5px solid #e2e8f0; border-radius: 10px; cursor: pointer; }
.fund-ch.on { border-color: #0f766e; background: #f0fdfa; }
.fund-ch.off { opacity: .55; cursor: not-allowed; }
.fund-ch input[type="radio"] { width: 16px; height: 16px; flex: 0 0 auto; margin: 3px 0 0; accent-color: #0f766e; }
.fund-ch-name { font-weight: 600; font-size: 13px; }
.fund-ch-meta { font-size: 12px; color: #64748b; margin-top: 2px; }
.warn-text { color: #b45309; }
.fund-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; }
.fund-grid input { width: 100%; }
.fund-quick { display: flex; gap: 6px; flex-wrap: wrap; margin-top: 6px; }
.fund-quick .sm { padding: 2px 10px; font-size: 12px; }
.fund-result { margin-top: 10px; font-size: 13px; padding: 8px 10px; border-radius: 8px; background: #f8fafc; }
.fund-history { margin-top: 12px; border-top: 1px solid #f1f5f9; padding-top: 8px; }
.fund-history-row { display: grid; grid-template-columns: 150px 90px 90px 70px 1fr; gap: 8px; font-size: 12px; padding: 3px 0; }

</style>
