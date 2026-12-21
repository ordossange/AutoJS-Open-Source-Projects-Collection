<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">‹ {{ $t('gcashSms.mBack') }}</button>
      <span class="m-top__title">{{ $t('nav.gcashSms') }}</span>
      <button class="m-top__refresh" :disabled="loading" @click="refreshAll">{{ loading ? '…' : '⟳' }}</button>
    </header>

    <main class="m-body">
      <!-- Overview stats -->
      <section class="card stats-card">
        <div class="stats">
          <div class="stat"><b>{{ stats.online_devices }}<span class="sub">/{{ stats.numbers }}</span></b><span>{{ $t('gcashSms.onlineDevicesCards') }}</span></div>
          <div class="stat"><b class="ok">₱{{ money(stats.total_balance) }}</b><span>{{ $t('gcashSms.totalBalance') }}</span></div>
          <div class="stat"><b>₱{{ money(stats.total_remaining) }}</b><span>{{ $t('gcashSms.poolRemLabel') }}</span></div>
          <div class="stat"><b :class="{ warn: stats.warning_cards_count > 0 }">{{ stats.warning_cards_count }}</b><span>{{ $t('gcashSms.warningCardsLabel') }}</span></div>
          <div class="stat"><b>{{ stats.topup_today }}</b><span>{{ $t('gcashSms.topupSmsToday') }}</span></div>
          <div class="stat"><b :class="{ warn: stats.pending > 0 }">{{ stats.pending }}</b><span>{{ $t('gcashSms.pendingReply') }}</span></div>
        </div>
        <label class="auto-switch">
          <span class="lbl">{{ $t('gcashSms.autoReply') }}</span>
          <span class="sw" :class="{ on: !!settings.auto_reply_enabled }"><input type="checkbox" :checked="!!settings.auto_reply_enabled" @change="toggleAuto($event.target.checked)" /><span class="knob"></span></span>
          <span class="state" :class="{ on: !!settings.auto_reply_enabled }">{{ settings.auto_reply_enabled ? $t('common.on') : $t('common.off') }}</span>
        </label>
      </section>

      <!-- Sub tabs -->
      <div class="sub-tabbar">
        <button v-for="tb in tabs" :key="tb.k" :class="{ active: tab === tb.k }" @click="tab = tb.k">{{ $t(tb.labelKey) }}</button>
      </div>

      <!-- ══ Tab: Cards ══ -->
      <template v-if="tab === 'cards'">
        <section class="card bar-card">
          <button class="btn-outline sm" @click="openNumberEdit(null)">{{ $t('gcashSms.addCard') }}</button>
          <button class="btn-outline sm" @click="openSwitch">{{ $t('gcashSms.switchCard') }}</button>
          <button class="btn-outline sm" @click="openScan">{{ $t('gcashSms.scanCard') }}</button>
        </section>

        <p v-if="!deviceGroups.length" class="muted center">{{ $t('gcashSms.noCards') }}</p>

        <section v-for="g in deviceGroups" :key="g.device_code || '_'" class="card dev-card">
          <div class="dev-head" @click="toggleDev(g.device_code)">
            <span class="caret">{{ isDevOpen(g.device_code) ? '▾' : '▸' }}</span>
            <span class="dot" :class="g.deviceOnline ? 'dot--on' : 'dot--off'"></span>
            <b class="dev-name">{{ g.custom_name || g.device_name || g.device_code || $t('gcashSms.unknownDevice') }}</b>
            <span class="chip" :class="g.deviceOnline ? 'chip--ok' : 'chip--danger'">{{ g.deviceOnline ? $t('gcashSms.online') : $t('gcashSms.offline') }}</span>
            <span class="muted sm-txt">{{ $t('gcashSms.cardsCount', { n: g.count }) }}</span>
          </div>
          <div v-if="g.activeCard" class="active-line">{{ $t('gcashSms.onlineCardPrefix') }}{{ fmtMobile(g.activeCard.sim_number) || $t('gcashSms.slotN', { n: g.activeCard.slot }) }}</div>

          <div v-show="isDevOpen(g.device_code)" class="dev-body">
            <div class="dev-actions">
              <button v-if="!g.isCatPool" class="btn-outline sm" :disabled="!g.device_code" @click="openScanFor(g.device_code)">{{ $t('gcashSms.scanCard') }}</button>
              <button v-if="!g.isCatPool" class="btn-outline sm" :disabled="!g.device_code" @click="openRemote({ device_code: g.device_code })">{{ $t('gcashSms.remote') }}</button>
              <button class="btn-outline sm" :disabled="!g.device_code" @click="openDeviceName(g)">⚙️ {{ $t('gcashSms.setName') }}</button>
            </div>

            <template v-for="row in g.rows" :key="row.key">
              <div v-if="row.sepBefore" class="sec-label">{{ $t('gcashSms.unslottedLabel') }}</div>
              <div class="slot-row" :class="{ filled: !!row.card }">
              <span class="slot-no" :class="{ muted: !row.slot }">{{ row.slot ? $t('gcashSms.slotN', { n: row.slot }) : '—' }}</span>
              <template v-if="row.card">
                <div class="slot-main">
                  <div class="slot-top">
                    <span class="mono num">{{ fmtMobile(row.card.sim_number) || '—' }}</span>
                    <span v-if="row.card.card_online" class="chip chip--active">{{ $t('gcashSms.onlineTag') }}</span>
                    <button v-else-if="row.slot && !g.isCatPool" class="chip chip--ok clickable" @click="quickOnline(g.device_code, row.slot)">⚡{{ $t('gcashSms.goOnline') }}</button>
                    <span class="bal">₱{{ money(row.card.current_balance) }}<span v-if="row.card.balance_manual" class="manual">✎</span></span>
                    <span v-if="row.card.pending_count" class="chip chip--warn">{{ row.card.pending_count }}⚠</span>
                  </div>
                  <div class="slot-limit-line sm-txt">
                    <span class="muted">{{ $t('gcashSms.limitLabel') }}:</span> <b class="val-limit">₱{{ money(row.card.monthly_limit || 500000) }}</b> ·
                    <span class="muted">{{ $t('gcashSms.usedLabel') }}:</span> <b class="val-used">₱{{ money(row.card.used_limit || 0) }}</b>
                    <span v-if="row.card.used_limit_override !== null && row.card.used_limit_override !== undefined && row.card.used_limit_override !== ''" class="manual">✎{{ $t('gcashSms.manualFixTag') }}</span> ·
                    <span :class="limitColorClass(row.card)" class="font-bold">
                      {{ $t('gcashSms.remLabel') }}: ₱{{ money(row.card.remaining_limit ?? 500000) }} ({{ calcLimitPct(row.card) }}%)
                    </span>
                  </div>
                  <div class="slot-gpo">
                    <template v-if="(row.card.bound_accounts || []).length">
                      <span v-for="a in row.card.bound_accounts" :key="a.gpo_account_id" class="chip chip--ok clickable" @click="openTopup(row.card, a)">{{ fmtMobile(a.account_name) || fmtMobile(a.mobile_no) || ('#'+a.gpo_account_id) }} 💳</span>
                      <button class="link" @click="openBindGpo(row.card)">{{ $t('gcashSms.rebind') }}</button>
                    </template>
                    <button v-else class="link bind" @click="openBindGpo(row.card)">{{ $t('gcashSms.bindGpo') }}</button>
                  </div>
                  <div class="slot-acts">
                    <button class="link" @click="viewCard(row.card)">{{ $t('gcashSms.sms') }}</button>
                    <button class="link" @click="openNumberEdit(row.card)">{{ $t('common.edit') }}</button>
                    <button class="link danger" @click="deleteCard(row.card)">{{ $t('common.delete') }}</button>
                  </div>
                </div>
              </template>
              <template v-else>
                <div class="slot-main slot-empty">{{ $t('gcashSms.slotEmpty') }}<button class="link" @click="openNumberEdit(null)">{{ $t('gcashSms.register') }}</button></div>
              </template>
              </div>
            </template>
          </div>
        </section>
      </template>

      <!-- ══ Tab: SMS ══ -->
      <template v-else-if="tab === 'sms'">
        <section class="card">
          <div class="filter-grid">
            <select class="inp" v-model="msgFilter.iccid" @change="loadMsgs(1)"><option value="">{{ $t('gcashSms.allCards') }}</option><option v-for="n in numbers" :key="n.iccid" :value="n.iccid">{{ n.sim_number || ('…'+String(n.iccid).slice(-6)) }}</option></select>
            <select class="inp" v-model="msgFilter.msg_type" @change="loadMsgs(1)"><option value="">{{ $t('gcashSms.allTypes') }}</option><option value="topup">{{ $t('gcashSms.typeTopupReq') }}</option><option value="balance">{{ $t('gcashSms.typeBalanceNotice') }}</option><option value="other">{{ $t('gcashSms.typeOther') }}</option></select>
            <select class="inp" v-model="msgFilter.reply_status" @change="loadMsgs(1)"><option value="">{{ $t('common.allStatus') }}</option><option value="pending">{{ $t('gcashSms.pendingReply') }}</option><option value="replied">{{ $t('gcashSms.replied') }}</option><option value="failed">{{ $t('gcashSms.replyFailed') }}</option><option value="none">{{ $t('gcashSms.noReplyNeeded') }}</option></select>
            <input class="inp" v-model.trim="msgFilter.keyword" :placeholder="$t('gcashSms.searchPlaceholder')" @keyup.enter="loadMsgs(1)" />
          </div>
          <button class="btn-primary full" @click="loadMsgs(1)">{{ $t('gcashSms.query') }}</button>
        </section>

        <p v-if="!msgs.length" class="muted center">{{ $t('gcashSms.noSms') }}</p>

        <section v-for="m in msgs" :key="m.id" class="card msg-card">
          <div class="msg-head">
            <span class="chip" :class="'t-'+m.msg_type">{{ typeLabel(m.msg_type) }}</span>
            <span class="mono sm-txt">{{ m.sim_number || ('…'+String(m.iccid||'').slice(-6)) }}</span>
            <span class="spacer"></span>
            <span class="muted sm-txt">{{ fmt(m.received_at || m.created_at) }}</span>
          </div>
          <div class="msg-from">{{ m.from_number || '—' }}</div>
          <div class="msg-content">{{ m.content }}</div>
          <div v-if="m.msg_type==='balance'" class="msg-parsed">{{ $t('gcashSms.parsedBalance', { amount: money(m.parsed_balance) }) }}</div>
          <div v-else-if="m.msg_type==='topup'" class="msg-parsed">
            ₱{{ money(m.parsed_amount) }}<span v-if="m.parsed_ref" class="muted"> {{ $t('gcashSms.refLabel', { ref: m.parsed_ref }) }}</span>
            <div class="reply-preview">{{ $t('gcashSms.replyPrefix') }}<b class="mono">{{ m.reply_content }}</b></div>
            <div v-if="m.gpo_credited" class="gpo-bal">{{ $t('gcashSms.creditedGpo', { amount: money(m.gpo_credit_amount) }) }}</div>
          </div>
          <div class="msg-foot">
            <template v-if="m.msg_type==='topup'">
              <span v-if="m.reply_status==='replied'" class="chip chip--ok">✅ {{ fmt(m.replied_at) }}</span>
              <span v-else-if="m.reply_status==='failed'" class="chip chip--bad">❌ <button class="link" @click="doReply(m)">{{ $t('common.retry') }}</button></span>
              <span v-else class="chip chip--warn">⏳ <button class="link" @click="doReply(m)">{{ $t('gcashSms.replyNow') }}</button></span>
            </template>
            <span class="spacer"></span>
            <button class="link danger" @click="deleteMsg(m)">{{ $t('common.delete') }}</button>
          </div>
        </section>

        <div class="pager" v-if="msgTotal > msgFilter.page_size">
          <button class="btn-outline sm" :disabled="msgFilter.page<=1" @click="loadMsgs(msgFilter.page-1)">{{ $t('common.prev') }}</button>
          <span class="sm-txt">{{ $t('gcashSms.pageInfo', { page: msgFilter.page, total: Math.ceil(msgTotal/msgFilter.page_size), count: msgTotal }) }}</span>
          <button class="btn-outline sm" :disabled="msgFilter.page>=Math.ceil(msgTotal/msgFilter.page_size)" @click="loadMsgs(msgFilter.page+1)">{{ $t('common.next') }}</button>
        </div>
      </template>

      <!-- ══ Tab: 切卡记录 ══ -->
      <template v-else-if="tab === 'credits'">
        <section class="card">
          <div class="sec-label">{{ $t('gcashSms.switchesTitle') }}</div>
          <p v-if="!switches.length" class="muted center sm">{{ $t('gcashSms.noSwitches') }}</p>
          <div v-for="s in switches" :key="s.id" class="rec-row">
            <div class="rec-l">
              <div>{{ s.device_code }} · {{ $t('gcashSms.slotN', { n: s.slot }) }}</div>
              <div class="muted sm-txt">{{ fmt(s.created_at) }}</div>
              <div v-if="s.result_iccid" class="mono sm-txt">{{ s.result_iccid }}<span v-if="s.result_changed" class="muted"> {{ $t('gcashSms.changedTag') }}</span></div>
              <div v-if="s.error" class="muted sm-txt">{{ s.error }}</div>
            </div>
            <span class="chip" :class="s.status==='success'?'chip--ok':(s.status==='failed'?'chip--bad':'chip--warn')">{{ s.status }}</span>
          </div>
        </section>
      </template>

      <!-- ══ Tab: Settings ══ -->
      <template v-else-if="tab === 'settings'">
        <section class="card">
          <div class="sec-label">{{ $t('gcashSms.autoReplyConfig') }}</div>
          <p class="hint">{{ $t('gcashSms.regexHintPre') }}<code>(?&lt;code&gt;…)</code>{{ $t('gcashSms.regexHintMid') }}<code>(?&lt;balance&gt;…)</code>{{ $t('gcashSms.regexHintPost') }}</p>
          <label class="lbl">{{ $t('gcashSms.masterSwitch') }}</label>
          <select class="inp mb" v-model.number="form.auto_reply_enabled"><option :value="1">{{ $t('gcashSms.optOn') }}</option><option :value="0">{{ $t('gcashSms.optOff') }}</option></select>
          <label class="lbl">{{ $t('gcashSms.topupRegex') }}</label>
          <input class="inp mb" v-model.trim="form.topup_regex" placeholder="reply\s+CASHOUT\s+(?<code>\d{6})" />
          <label class="lbl">{{ $t('gcashSms.balanceRegex') }}</label>
          <input class="inp mb" v-model.trim="form.balance_regex" placeholder="balance is\s*P?(?<balance>[0-9,]+\.[0-9]{2})" />
          <label class="lbl">{{ $t('gcashSms.replyTemplate') }}</label>
          <input class="inp mb" v-model.trim="form.reply_template" placeholder="CASHOUT {code}" />
          <label class="lbl">{{ $t('gcashSms.replyTo') }}</label>
          <select class="inp mb" v-model="form.reply_to"><option value="sender">{{ $t('gcashSms.replyToSender') }}</option></select>
          <label class="lbl">{{ $t('gcashSms.cooldownSec') }}</label>
          <input class="inp mb" v-model.number="form.cooldown_sec" type="number" min="0" />
          <button class="btn-primary full" @click="saveSettings">{{ $t('gcashSms.saveConfig') }}</button>
        </section>
      </template>
    </main>

    <!-- Flash toast -->
    <div v-if="flashMsg" class="flash-toast" :class="'flash--'+flashType">{{ flashMsg }}</div>

    <!-- Card SMS drawer -->
    <div v-if="drawer" class="overlay" @click.self="drawer = null">
      <div class="sheet">
        <div class="sheet-head">
          <span class="sheet-title mono">{{ drawer.sim_number || '—' }} · ₱{{ money(drawer.current_balance) }}</span>
          <button class="x" @click="drawer = null">✕</button>
        </div>
        <div class="sheet-body">
          <p v-if="!drawerMsgs.length" class="muted center">{{ $t('gcashSms.noSms') }}</p>
          <div v-for="m in drawerMsgs" :key="m.id" class="card msg-card">
            <div class="msg-head">
              <span class="chip" :class="'t-'+m.msg_type">{{ typeLabel(m.msg_type) }}</span>
              <span class="mono sm-txt">{{ m.from_number || '—' }}</span>
              <span class="spacer"></span>
              <span class="muted sm-txt">{{ fmt(m.received_at || m.created_at) }}</span>
            </div>
            <div class="msg-content">{{ m.content }}</div>
            <div class="msg-foot" v-if="m.msg_type==='topup'">
              <span v-if="m.reply_status==='replied'" class="chip chip--ok">✅</span>
              <span v-else class="chip chip--warn">⏳ <button class="link" @click="doReply(m, true)">{{ $t('gcashSms.reply') }}</button></span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Switch modal -->
    <div v-if="showSwitch" class="overlay" @click.self="showSwitch = false">
      <div class="modal">
        <h3>{{ $t('gcashSms.switchTitle') }}</h3>
        <label class="lbl">{{ $t('gcashSms.device') }}</label>
        <select class="inp mb" v-model="switchForm.device_code"><option value="">{{ $t('gcashSms.selectDevice') }}</option><option v-for="d in deviceOptions" :key="d.code" :value="d.code">{{ d.name }} ({{ d.code }})</option></select>
        <label class="lbl">{{ $t('gcashSms.manualDeviceCode') }}</label>
        <input class="inp mb" v-model.trim="switchForm.device_code_manual" :placeholder="$t('gcashSms.manualDevicePh')" />
        <label class="lbl">{{ $t('gcashSms.slotRange') }}</label>
        <input class="inp mb" v-model.number="switchForm.slot" type="number" min="1" max="16" />
        <div class="row gap">
          <button class="btn-outline half" @click="showSwitch=false">{{ $t('common.cancel') }}</button>
          <button class="btn-primary half" @click="doSwitch">{{ $t('gcashSms.sendSwitch') }}</button>
        </div>
      </div>
    </div>

    <!-- Scan modal -->
    <div v-if="showScan" class="overlay" @click.self="showScan = false">
      <div class="modal">
        <h3>{{ $t('gcashSms.scanTitle') }}</h3>
        <label class="lbl">{{ $t('gcashSms.device') }}</label>
        <select class="inp mb" v-model="scanForm.device_code"><option value="">{{ $t('gcashSms.selectDevice') }}</option><option v-for="d in deviceOptions" :key="d.code" :value="d.code">{{ d.name }} ({{ d.code }})</option></select>
        <label class="lbl">{{ $t('gcashSms.manualDeviceCode') }}</label>
        <input class="inp mb" v-model.trim="scanForm.device_code_manual" :placeholder="$t('gcashSms.manualDevicePh')" />
        <div class="row gap">
          <div style="flex:1"><label class="lbl">{{ $t('gcashSms.fromSlot') }}</label><input class="inp mb" v-model.number="scanForm.from" type="number" min="1" max="16" /></div>
          <div style="flex:1"><label class="lbl">{{ $t('gcashSms.toSlot') }}</label><input class="inp mb" v-model.number="scanForm.to" type="number" min="1" max="16" /></div>
        </div>
        <p class="hint">{{ $t('gcashSms.scanHint') }}</p>
        <div class="row gap">
          <button class="btn-outline half" @click="showScan=false">{{ $t('common.cancel') }}</button>
          <button class="btn-primary half" @click="doScan">{{ $t('gcashSms.startScan') }}</button>
        </div>
      </div>
    </div>

    <!-- Topup modal -->
    <div v-if="showTopup" class="overlay" @click.self="showTopup = false">
      <div class="modal">
        <h3>{{ $t('gcashSms.topupGpoTitle') }}</h3>
        <p class="hint">{{ $t('gcashSms.topupDescPre') }}<b class="mono">{{ topupForm.sim_number || ('…'+String(topupForm.iccid).slice(-6)) }}</b>{{ $t('gcashSms.topupDescPost') }}</p>
        <label class="lbl">{{ $t('gcashSms.targetGpoAccount') }}</label>
        <select class="inp mb" v-model="topupForm.gpo_account_id">
          <option value="">{{ $t('gcashSms.selectAccount') }}</option>
          <option v-for="a in topupForm.accounts" :key="a.gpo_account_id" :value="a.gpo_account_id">{{ a.account_name || a.mobile_no }} · {{ $t('gcashSms.currentBalanceShort', { amount: money(a.last_real_balance) }) }}</option>
        </select>
        <label class="lbl">{{ $t('gcashSms.topupAmount') }}</label>
        <input class="inp mb" v-model="topupForm.amount" type="number" step="0.01" min="0" :placeholder="$t('gcashSms.topupAmountPh')" />
        <div class="row gap">
          <button class="btn-outline half" @click="showTopup=false">{{ $t('common.cancel') }}</button>
          <button class="btn-primary half" @click="doTopup">{{ $t('gcashSms.startTopup') }}</button>
        </div>
        <p class="hint" style="margin-top:10px">{{ $t('gcashSms.topupFlowPre') }}<b>{{ $t('gcashSms.topupFlowBold') }}</b>{{ $t('gcashSms.topupFlowPost') }}</p>
      </div>
    </div>

    <!-- Bind GPO modal -->
    <div v-if="showBindGpo" class="overlay" @click.self="showBindGpo = false">
      <div class="modal">
        <h3>{{ $t('gcashSms.bindGpoTitle') }}</h3>
        <p class="hint">{{ $t('gcashSms.bindGpoDesc', { card: bindForm.sim_number || bindForm.iccid }) }}</p>
        <div class="multi-bind">
          <label v-for="a in gpoAccounts" :key="a.id" class="chk">
            <input type="checkbox" :value="a.id" v-model="bindForm.gpo_account_ids" />
            {{ a.account_name }} · {{ a.mobile_no }} · ₱{{ money(a.last_real_balance) }}
          </label>
          <div v-if="!gpoAccounts.length" class="muted">{{ $t('gcashSms.noBindableGpo') }}</div>
        </div>
        <div class="row gap">
          <button class="btn-outline half" @click="showBindGpo=false">{{ $t('common.cancel') }}</button>
          <button class="btn-primary half" @click="saveBindGpo">{{ $t('gcashSms.saveBind') }}</button>
        </div>
      </div>
    </div>

    <!-- Number edit modal -->
    <div v-if="showNumberEdit" class="overlay" @click.self="showNumberEdit = false">
      <div class="modal">
        <h3>{{ numForm.isNew ? $t('gcashSms.registerCard') : $t('gcashSms.editCard') }}</h3>
        <label class="lbl">{{ $t('gcashSms.iccidLabel') }}</label>
        <input class="inp mb" v-model.trim="numForm.iccid" :disabled="!numForm.isNew" :placeholder="$t('gcashSms.iccidPh')" />
        <label class="lbl">{{ $t('gcashSms.gcashNumberLabel') }}</label>
        <input class="inp mb" v-model.trim="numForm.sim_number" :placeholder="$t('gcashSms.gcashNumberPh')" />
        <label class="lbl">{{ $t('gcashSms.bindGpoMulti') }}</label>
        <div class="multi-bind">
          <label v-for="a in gpoAccounts" :key="a.id" class="chk">
            <input type="checkbox" :value="a.id" v-model="numForm.gpo_account_ids" />
            {{ a.account_name }} · {{ a.mobile_no }} · ₱{{ money(a.last_real_balance) }}
          </label>
          <div v-if="!gpoAccounts.length" class="muted">{{ $t('gcashSms.noBindableGpo') }}</div>
        </div>
        <label class="lbl">{{ $t('gcashSms.currentBalanceLabel') }}</label>
        <input class="inp mb" v-model="numForm.current_balance" type="number" step="0.01" />
        <label class="lbl">{{ $t('gcashSms.monthlyLimitLabel') }}</label>
        <input class="inp mb" v-model="numForm.monthly_limit" type="number" step="1000" placeholder="500000" />
        <label class="lbl">{{ $t('gcashSms.usedLimitOverrideLabel') }}</label>
        <input class="inp mb" v-model="numForm.used_limit_override" type="number" step="0.01" :placeholder="$t('gcashSms.usedLimitOverridePh')" />
        <div class="row gap">
          <button class="btn-outline half" @click="showNumberEdit=false">{{ $t('common.cancel') }}</button>
          <button class="btn-primary half" @click="saveNumber">{{ $t('common.save') }}</button>
        </div>
      </div>
    </div>

    <!-- Remote screen modal -->
    <div v-if="showRemote" class="overlay" @click.self="closeRemote">
      <div class="modal remote-modal">
        <div class="sheet-head">
          <span class="sheet-title mono">{{ $t('gcashSms.remoteScreen') }} · {{ remoteDev }}</span>
          <button class="x" @click="closeRemote">✕</button>
        </div>
        <div class="remote-screen">
          <img v-if="remoteImg" :src="remoteImg" ref="remoteImgEl" @click="tapRemote" @load="onRemoteLoad" alt="screen" />
          <div v-else class="muted">{{ $t('gcashSms.fetchingScreen') }}</div>
        </div>
        <div class="remote-ctrl">
          <button class="btn-outline sm" @click="remoteKey('back')">{{ $t('gcashSms.back') }}</button>
          <button class="btn-outline sm" @click="remoteKey('home')">{{ $t('gcashSms.home') }}</button>
          <button class="btn-primary sm" @click="reqShotAndLoad">{{ $t('gcashSms.refreshBtn') }}</button>
        </div>
        <p class="hint">{{ $t('gcashSms.tapHint') }}</p>
      </div>
    </div>

    <!-- Device name modal -->
    <div v-if="showDeviceName" class="overlay" @click.self="showDeviceName = false">
      <div class="modal">
        <h3>{{ $t('gcashSms.editDeviceNameTitle') }}</h3>
        <p class="muted" style="margin:0 0 8px;font-size:13px">{{ devNameForm.device_name }} · <span class="mono">{{ devNameForm.device_code }}</span></p>
        <label class="lbl">{{ $t('gcashSms.deviceNameLabel') }}</label>
        <input class="inp mb" v-model.trim="devNameForm.custom_name" :placeholder="$t('gcashSms.deviceNamePh')" maxlength="30" />
        <p class="hint" style="margin:4px 0 10px">💡 {{ $t('gcashSms.deviceNameHint') }}</p>
        <div class="row-end">
          <button class="btn-outline" @click="showDeviceName=false">{{ $t('common.cancel') }}</button>
          <button class="btn-primary" @click="saveDeviceName">{{ $t('common.save') }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, onUnmounted, watch } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

// ── local flash toast ────────────────────────────────────────────────────────
const flashMsg = ref('');
const flashType = ref('success');
let flashTimer = null;
function flash(msg, type = 'success') {
  flashMsg.value = msg; flashType.value = type;
  if (flashTimer) clearTimeout(flashTimer);
  flashTimer = setTimeout(() => { flashMsg.value = ''; }, type === 'error' ? 5000 : 3000);
}

// 切卡记录(credits) 暂不显示 — 保留模板/加载逻辑，需要时加回本数组即可
const tabs = [
  { k: 'cards', labelKey: 'gcashSms.tabCards' },
  { k: 'sms', labelKey: 'gcashSms.tabSms' },
  { k: 'settings', labelKey: 'gcashSms.tabSettings' },
];
const tab = ref('cards');
const loading = ref(false);

const stats = reactive({ online_devices: 0, numbers: 0, total_balance: 0, topup_today: 0, pending: 0 });
const settings = reactive({ auto_reply_enabled: 0 });
const form = reactive({ auto_reply_enabled: 0, topup_regex: '', balance_regex: '', reply_template: '', reply_to: 'sender', cooldown_sec: 60 });

const numbers = ref([]);
const smsDevices = ref([]);
const gpoAccounts = ref([]);

const drawer = ref(null);
const drawerMsgs = ref([]);

const msgs = ref([]); const msgTotal = ref(0);
const msgFilter = reactive({ iccid: '', msg_type: '', reply_status: '', keyword: '', page: 1, page_size: 30 });

const credits = ref([]); const switches = ref([]);

const showNumberEdit = ref(false);
const numForm = reactive({ isNew: true, iccid: '', sim_number: '', gpo_account_ids: [], current_balance: '', monthly_limit: 500000, used_limit_override: '' });
const showBindGpo = ref(false);
const bindForm = reactive({ iccid: '', sim_number: '', gpo_account_ids: [] });
const showTopup = ref(false);
const topupForm = reactive({ iccid: '', sim_number: '', accounts: [], gpo_account_id: '', amount: '' });
const showSwitch = ref(false);
const switchForm = reactive({ device_code: '', device_code_manual: '', slot: 1 });
const showScan = ref(false);
const scanForm = reactive({ device_code: '', device_code_manual: '', from: 1, to: 5 });

const showRemote = ref(false);
const remoteDev = ref('');
const remoteImg = ref('');
const remoteImgEl = ref(null);
const remoteNatW = ref(0); const remoteNatH = ref(0);

function fmtMobile(mobile) {
  if (!mobile) return '';
  let str = String(mobile).trim().replace(/\s+/g, '');
  if (str.startsWith('+63')) str = str.slice(3);
  else if (str.startsWith('63') && str.length === 12) str = str.slice(2);
  else if (str.startsWith('0')) str = str.slice(1);
  return str;
}

const SLOT_COUNT = 16;
const expandedDevs = reactive({});
function isDevOpen(code) { return expandedDevs[code] !== false; }
function toggleDev(code) { expandedDevs[code] = !isDevOpen(code); }

const deviceOptions = computed(() => {
  const seen = {};
  for (const d of smsDevices.value) if (d.device_code && !seen[d.device_code]) seen[d.device_code] = { code: d.device_code, name: d.custom_name || d.device_name || d.device_code };
  for (const n of numbers.value) if (n.device_code && !seen[n.device_code]) seen[n.device_code] = { code: n.device_code, name: n.custom_name || n.device_name || n.device_code };
  return Object.values(seen);
});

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

const deviceGroups = computed(() => {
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
  const groups = Object.values(map);
  for (const g of groups) {
    // 猫池多卡并行,没有唯一「当前激活卡」,不显示该标记(仅单卡切卡设备有)。
    if (!g.isCatPool) {
      let best = null, bestTs = 0;
      for (const c of [...Object.values(g.slots), ...g.unslotted]) {
        if (!c.last_active_at) continue;
        const ts = new Date(String(c.last_active_at).replace(' ', 'T')).getTime();
        if (ts > bestTs) { bestTs = ts; best = c; }
      }
      if (best && (Date.now() - bestTs) < 120000) { g.activeIccid = best.iccid; g.activeCard = best; }
    }
    let slotRows = [];
    const maxSlot = Math.max(
      g.isCatPool ? 0 : SLOT_COUNT,
      Number(g.portsCount || 0),
      ...Object.keys(g.slots).map(Number).filter(Number.isFinite)
    );
    for (let s = 1; s <= maxSlot; s++) slotRows.push({ key: 's' + s, slot: s, card: g.slots[s] || null });
    const unRows = g.unslotted.map((n, i) => ({ key: 'u' + (n.iccid || n.id || i), slot: null, card: n }));
    if (unRows.length) unRows[0].sepBefore = true;
    g.rows = [...slotRows, ...unRows];
  }
  return groups.sort((a, b) => (b.deviceOnline ? 1 : 0) - (a.deviceOnline ? 1 : 0));
});

function money(v) { const n = Number(v); return Number.isFinite(n) ? n.toLocaleString('en-PH', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) : '—'; }
function fmt(v) { if (!v) return '—'; const d = new Date(v); const p = n => String(n).padStart(2, '0'); return `${p(d.getMonth()+1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`; }
function typeLabel(mt) { return mt === 'balance' ? t('gcashSms.typeBalanceShort') : mt === 'topup' ? t('gcashSms.typeTopupShort') : t('gcashSms.typeOtherShort'); }

async function loadNumbers() {
  const d = await adminApi.gcashSmsNumbers();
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
}
async function loadStats() { Object.assign(stats, await adminApi.gcashSmsStats()); }
async function loadSettings() {
  const s = await adminApi.gcashSmsSettings(); Object.assign(settings, s);
  Object.assign(form, { auto_reply_enabled: s.auto_reply_enabled ? 1 : 0, topup_regex: s.topup_regex || '', balance_regex: s.balance_regex || '', reply_template: s.reply_template || '', reply_to: s.reply_to || 'sender', cooldown_sec: s.cooldown_sec ?? 60 });
}
async function loadGpoAccounts() { try { const d = await adminApi.gcashSmsGpoAccounts(); gpoAccounts.value = d.list || []; } catch (e) {} }
async function loadMsgs(page) {
  msgFilter.page = page || 1;
  const q = { page: msgFilter.page, page_size: msgFilter.page_size };
  if (msgFilter.iccid) q.iccid = msgFilter.iccid;
  if (msgFilter.msg_type) q.msg_type = msgFilter.msg_type;
  if (msgFilter.reply_status) q.reply_status = msgFilter.reply_status;
  if (msgFilter.keyword) q.keyword = msgFilter.keyword;
  const d = await adminApi.gcashSmsMessages(q); msgs.value = d.list || []; msgTotal.value = d.total || 0;
}
async function loadCredits() { try { const s = await adminApi.gcashSmsSwitches(); switches.value = s.list || []; } catch (e) {} }

async function refreshAll() {
  loading.value = true;
  try {
    await Promise.all([loadNumbers(), loadStats(), loadSettings(), loadGpoAccounts()]);
    if (tab.value === 'sms') await loadMsgs(msgFilter.page);
    if (tab.value === 'credits') await loadCredits();
    if (drawer.value) await viewCard(drawer.value);
  } catch (e) { flash(e.message, 'error'); } finally { loading.value = false; }
}

// ── cards ────────────────────────────────────────────────────────────────────
function openScanFor(code) { showScan.value = true; Object.assign(scanForm, { device_code: code || '', device_code_manual: '', from: 1, to: 5 }); }
async function quickOnline(device_code, slot) {
  if (!device_code) return flash(t('gcashSms.notLinkedDevice'), 'error');
  if (!(slot >= 1 && slot <= 16)) return flash(t('gcashSms.unknownSlot'), 'error');
  try { await adminApi.gcashSmsSwitch({ device_code, slot }); flash(t('gcashSms.onlineSent', { slot })); }
  catch (e) { flash(e.message, 'error'); }
}
async function viewCard(n) {
  drawer.value = n;
  const q = n.iccid ? { iccid: n.iccid, page_size: 100 } : { sim_number: n.sim_number, page_size: 100 };
  const d = await adminApi.gcashSmsMessages(q); drawerMsgs.value = d.list || [];
}
async function deleteCard(n) {
  if (!confirm(t('gcashSms.deleteCardConfirm', { card: n.sim_number || n.iccid }))) return;
  try { await adminApi.gcashSmsDeleteNumber(n.iccid); flash(t('gcashSms.deleted')); await loadNumbers(); await loadStats(); }
  catch (e) { flash(e.message, 'error'); }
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

function openNumberEdit(n) {
  if (n) Object.assign(numForm, { isNew: false, iccid: n.iccid || '', sim_number: n.sim_number || '', gpo_account_ids: (n.bound_accounts || []).map(a => a.gpo_account_id), current_balance: n.current_balance ?? '', monthly_limit: n.monthly_limit ?? 500000, used_limit_override: n.used_limit_override ?? '' });
  else Object.assign(numForm, { isNew: true, iccid: '', sim_number: '', gpo_account_ids: [], current_balance: '', monthly_limit: 500000, used_limit_override: '' });
  showNumberEdit.value = true;
}
async function saveNumber() {
  const iccid = String(numForm.iccid || '').trim();
  if (!iccid) return flash(t('gcashSms.enterIccid'), 'error');
  try {
    await adminApi.gcashSmsSaveNumber(iccid, {
      sim_number: (numForm.sim_number || '').trim() || null,
      current_balance: numForm.current_balance === '' ? undefined : Number(numForm.current_balance),
      monthly_limit: numForm.monthly_limit === '' ? undefined : Number(numForm.monthly_limit),
      used_limit_override: numForm.used_limit_override === '' ? null : Number(numForm.used_limit_override)
    });
    await adminApi.gcashSmsSetGpoAccounts(iccid, numForm.gpo_account_ids.map(Number));
    showNumberEdit.value = false; flash(t('common.saved')); await loadNumbers();
  } catch (e) { flash(e.message, 'error'); }
}
function openBindGpo(n) {
  Object.assign(bindForm, { iccid: n.iccid || '', sim_number: n.sim_number || '', gpo_account_ids: (n.bound_accounts || []).map(a => a.gpo_account_id) });
  showBindGpo.value = true;
}
async function saveBindGpo() {
  const iccid = String(bindForm.iccid || '').trim();
  if (!iccid) return flash(t('gcashSms.noCardId'), 'error');
  try {
    await adminApi.gcashSmsSetGpoAccounts(iccid, bindForm.gpo_account_ids.map(Number));
    showBindGpo.value = false; flash(t('gcashSms.bindSaved')); await loadNumbers();
  } catch (e) { flash(e.message, 'error'); }
}
function openTopup(n, a) {
  Object.assign(topupForm, { iccid: n.iccid, sim_number: n.sim_number, accounts: n.bound_accounts || [], gpo_account_id: a ? a.gpo_account_id : '', amount: '' });
  showTopup.value = true;
}
// GPO needs local 11-digit (09XXXXXXXXX); normalize 639.../+63.../09... → 09 format
function toLocalMobile(num) {
  let d = String(num || '').replace(/\D/g, '');
  if (d.startsWith('63')) d = d.slice(2);
  d = d.replace(/^0+/, '');
  return d ? '0' + d : '';
}
async function doTopup() {
  const gid = topupForm.gpo_account_id;
  const amt = Number(topupForm.amount);
  if (!gid) return flash(t('gcashSms.selectTargetGpo'), 'error');
  if (!(amt > 0)) return flash(t('gcashSms.amountGtZero'), 'error');
  const mobile = toLocalMobile(topupForm.sim_number);
  if (!mobile) return flash(t('gcashSms.noCardNumber'), 'error');
  const acc = (topupForm.accounts || []).find(a => a.gpo_account_id === Number(gid));
  if (!confirm(t('gcashSms.topupConfirm', { account: acc?.account_name || acc?.mobile_no || gid, amount: amt, mobile }))) return;
  try {
    const r = await adminApi.protocolCashout(Number(gid), { customer_mobile: mobile, amount: amt });
    showTopup.value = false;
    flash(r?.pending ? t('gcashSms.topupPendingMsg') : t('gcashSms.topupStartedMsg'));
    await loadStats();
  } catch (e) { flash(e.message, 'error'); }
}

// ── sms ──────────────────────────────────────────────────────────────────────
async function deleteMsg(m) {
  if (!confirm(t('gcashSms.deleteMsgConfirm'))) return;
  try { await adminApi.gcashSmsDeleteMessage(m.id); flash(t('gcashSms.deleted')); await loadMsgs(msgFilter.page); await loadStats(); }
  catch (e) { flash(e.message, 'error'); }
}
async function doReply(m, fromDrawer) {
  try { await adminApi.gcashSmsReply(m.id); flash(t('gcashSms.queuedForSend')); if (fromDrawer && drawer.value) await viewCard(drawer.value); else await loadMsgs(msgFilter.page); await loadStats(); }
  catch (e) { flash(e.message, 'error'); }
}

// ── switch / scan ────────────────────────────────────────────────────────────
function openSwitch() { showSwitch.value = true; Object.assign(switchForm, { device_code: deviceOptions.value[0]?.code || '', device_code_manual: '', slot: 1 }); }
async function doSwitch() {
  const dev = (switchForm.device_code_manual || switchForm.device_code || '').trim();
  if (!dev) return flash(t('gcashSms.selectOrEnterDevice'), 'error');
  const slot = Number(switchForm.slot);
  if (!(slot >= 1 && slot <= 16)) return flash(t('gcashSms.slotMustRange'), 'error');
  try { await adminApi.gcashSmsSwitch({ device_code: dev, slot }); flash(t('gcashSms.switchSent', { slot })); showSwitch.value = false; }
  catch (e) { flash(e.message, 'error'); }
}
function openScan() { showScan.value = true; Object.assign(scanForm, { device_code: deviceOptions.value[0]?.code || '', device_code_manual: '', from: 1, to: 5 }); }
async function doScan() {
  const dev = (scanForm.device_code_manual || scanForm.device_code || '').trim();
  if (!dev) return flash(t('gcashSms.selectOrEnterDevice'), 'error');
  const from = Number(scanForm.from), to = Number(scanForm.to);
  if (!(from >= 1 && from <= 16 && to >= 1 && to <= 16)) return flash(t('gcashSms.slotsMustRange'), 'error');
  try {
    const r = await adminApi.gcashSmsScan({ device_code: dev, from, to });
    flash(t('gcashSms.scanSent', { slots: (r.slots || []).join(',') }));
    showScan.value = false;
  } catch (e) { flash(e.message, 'error'); }
}

// ── remote screen (manual refresh) ───────────────────────────────────────────
async function openRemote(n) {
  if (!n.device_code) return flash(t('gcashSms.notLinkedDevice'), 'error');
  remoteDev.value = n.device_code; remoteImg.value = ''; showRemote.value = true;
  await reqShotAndLoad();
}
function closeRemote() { showRemote.value = false; }
async function reqShotAndLoad() {
  try {
    await adminApi.gcashSmsRemoteShot(remoteDev.value);
    const d = await adminApi.gcashSmsRemoteLatest(remoteDev.value);
    if (d.url) { remoteImg.value = d.url + '?t=' + Date.now(); if (d.width) remoteNatW.value = d.width; if (d.height) remoteNatH.value = d.height; }
  } catch (e) { flash(e.message, 'error'); }
}
function onRemoteLoad() { const el = remoteImgEl.value; if (el && el.naturalWidth) { remoteNatW.value = el.naturalWidth; remoteNatH.value = el.naturalHeight; } }
async function tapRemote(ev) {
  const el = remoteImgEl.value; if (!el || !remoteNatW.value) return;
  const rect = el.getBoundingClientRect();
  const x = Math.round((ev.clientX - rect.left) / rect.width * remoteNatW.value);
  const y = Math.round((ev.clientY - rect.top) / rect.height * remoteNatH.value);
  try { await adminApi.gcashSmsRemoteTap(remoteDev.value, x, y); flash(t('gcashSms.tapped', { x, y })); setTimeout(reqShotAndLoad, 600); } catch (e) { flash(e.message, 'error'); }
}
async function remoteKey(k) { try { await adminApi.gcashSmsRemoteKey(remoteDev.value, k); setTimeout(reqShotAndLoad, 600); } catch (e) { flash(e.message, 'error'); } }

// ── settings ─────────────────────────────────────────────────────────────────
async function toggleAuto(on) {
  try { await adminApi.gcashSmsSaveSettings({ auto_reply_enabled: on ? 1 : 0 }); settings.auto_reply_enabled = on ? 1 : 0; form.auto_reply_enabled = on ? 1 : 0; flash(on ? t('gcashSms.autoReplyOn') : t('gcashSms.autoReplyOff')); }
  catch (e) { flash(e.message, 'error'); }
}
async function saveSettings() {
  try { await adminApi.gcashSmsSaveSettings({ ...form }); Object.assign(settings, form); flash(t('common.saved')); }
  catch (e) { flash(e.message, 'error'); }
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
    flash(t('common.saved'));
    await loadNumbers();
  } catch (e) { flash(e.message, 'error'); }
}

watch(tab, (v) => {
  if (v === 'sms') loadMsgs(1);
  else if (v === 'credits') loadCredits();
});

let timer = null;
onMounted(() => {
  refreshAll();
  timer = setInterval(() => {
    if (document.hidden) return;   // 页面在后台就不打接口
    loadNumbers(); loadStats();
    if (tab.value === 'sms') loadMsgs(msgFilter.page);
    else if (tab.value === 'credits') loadCredits();   // 切卡结果异步回报，自己刷出来
    if (drawer.value) viewCard(drawer.value);
  }, 10000);
});
onUnmounted(() => { if (timer) clearInterval(timer); if (flashTimer) clearTimeout(flashTimer); });
</script>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; background: #0f766e; color: #fff; padding: 0 8px; height: 50px; position: sticky; top: 0; z-index: 10; }
.m-top__back { background: none; border: none; color: #fff; font-size: 15px; padding: 6px 8px; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__refresh { background: none; border: none; color: #fff; font-size: 18px; padding: 6px 10px; }
.m-body { flex: 1; padding: 12px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 12px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }

/* stats */
.stats { display: grid; grid-template-columns: 1fr 1fr; gap: 8px; }
.stat { background: #f4f7f6; border-radius: 10px; padding: 8px 10px; text-align: center; }
.stat b { display: block; font-size: 18px; color: #134e4a; }
.stat b.ok { color: #0e8a63; }
.stat b.warn { color: #d98300; }
.stat b .sub { font-size: 13px; color: #8a93a6; font-weight: 500; }
.stat span { font-size: 11px; color: #8a93a6; }
.auto-switch { display: flex; align-items: center; gap: 8px; margin-top: 10px; font-size: 13px; }
.auto-switch .lbl { font-weight: 600; color: #134e4a; margin: 0; }
.auto-switch .sw { position: relative; width: 42px; height: 22px; border-radius: 11px; background: #c8ccd4; flex: none; }
.auto-switch .sw.on { background: #0e8a63; }
.auto-switch .sw input { position: absolute; inset: 0; opacity: 0; margin: 0; }
.auto-switch .sw .knob { position: absolute; top: 2px; left: 2px; width: 18px; height: 18px; border-radius: 50%; background: #fff; box-shadow: 0 1px 2px rgba(0,0,0,.3); transition: left .18s; }
.auto-switch .sw.on .knob { left: 22px; }
.auto-switch .state { color: #999; font-weight: 600; }
.auto-switch .state.on { color: #0e8a63; }

/* sub tabs */
.sub-tabbar { display: flex; background: #e4ecea; padding: 4px; border-radius: 12px; margin-bottom: 12px; height: 44px; align-items: center; box-sizing: border-box; flex-shrink: 0; }
.sub-tabbar button { flex: 1; height: 36px; border: none; background: none; padding: 0 4px; font-size: 13px; font-weight: 500; color: #94a3b8; border-radius: 9px; display: inline-flex; align-items: center; justify-content: center; transition: all 0.15s ease; }
.sub-tabbar button.active { background: #0f766e; color: #fff; font-weight: 700; box-shadow: 0 2px 6px rgba(15,118,110,.28); }

.bar-card { display: flex; gap: 8px; flex-wrap: wrap; }

/* device card */
.dev-card { padding: 10px 12px; }
.dev-head { display: flex; align-items: center; gap: 6px; flex-wrap: wrap; }
.dev-head .caret { color: #8a93a6; width: 12px; }
.dev-name { font-size: 14px; color: #134e4a; }
.dot { width: 9px; height: 9px; border-radius: 50%; display: inline-block; }
.dot--on { background: #0e8a63; } .dot--off { background: #c4ccd6; }
.active-line { font-size: 12px; color: #0e8a63; margin-top: 4px; }
.dev-body { margin-top: 8px; }
.dev-actions { display: flex; gap: 8px; margin-bottom: 8px; }

.slot-row { display: flex; gap: 8px; padding: 6px 0; border-top: 1px solid #f0f3f2; }
.slot-row .slot-no { flex: 0 0 42px; font-size: 12px; color: #64748b; padding-top: 2px; }
.slot-main { flex: 1; min-width: 0; }
.slot-empty { color: #b6bcc6; font-size: 12px; }
.slot-empty .link { margin-left: 6px; }
.slot-top { display: flex; align-items: center; gap: 8px; flex-wrap: wrap; }
.slot-top .num { font-size: 14px; color: #134e4a; }
.slot-top .bal { font-weight: 600; color: #134e4a; }
.slot-top .manual { color: #d98300; margin-left: 2px; font-size: 11px; }
.slot-limit-line { font-size: 11px; margin-top: 2px; }
.txt-ok { color: #0e8a63; }
.txt-warn { color: #d98300; }
.txt-danger { color: #e11d48; }
.font-bold { font-weight: 600; }
.slot-gpo { display: flex; align-items: center; gap: 6px; flex-wrap: wrap; margin-top: 4px; }
.slot-acts { display: flex; gap: 4px; flex-wrap: wrap; margin-top: 4px; }
.unslotted { margin-top: 8px; padding-top: 6px; border-top: 1px dashed #e2e7ee; }

/* messages */
.msg-card { padding: 10px 12px; }
.msg-head { display: flex; align-items: center; gap: 6px; }
.msg-head .spacer { flex: 1; }
.msg-from { font-size: 12px; color: #5a6478; margin-top: 4px; font-family: ui-monospace, Menlo, monospace; }
.msg-content { font-size: 13px; color: #333; margin-top: 4px; word-break: break-word; }
.msg-parsed { font-size: 12px; color: #134e4a; margin-top: 6px; }
.reply-preview { color: #666; margin-top: 2px; }
.gpo-bal { color: #2b6cb0; margin-top: 2px; }
.msg-foot { display: flex; align-items: center; gap: 6px; margin-top: 8px; }
.msg-foot .spacer { flex: 1; }

/* records */
.rec-row { display: flex; justify-content: space-between; gap: 8px; padding: 8px 0; border-top: 1px solid #f0f3f2; }
.rec-row:first-of-type { border-top: none; }
.rec-l { min-width: 0; display: flex; flex-direction: column; gap: 2px; align-items: flex-start; }
.rec-l .mono { font-size: 13px; color: #134e4a; }
.rec-amt { font-weight: 600; color: #0e8a63; white-space: nowrap; }
.val-limit { color: #2563eb; font-weight: 600; }
.val-used { color: #d97706; font-weight: 600; }

/* pager */
.pager { display: flex; align-items: center; justify-content: center; gap: 10px; padding: 4px 0 16px; }

/* generic */
.mono { font-family: ui-monospace, Menlo, monospace; }
.muted { color: #8a93a6; }
.center { text-align: center; padding: 20px 0; }
.sm { font-size: 12px; }
.sm-txt { font-size: 12px; }
.sec-label { font-weight: 600; font-size: 14px; color: #134e4a; margin-bottom: 8px; }
.hint { font-size: 12px; color: #8a93a6; margin: 6px 0 10px; }
.hint code { background: #eef1f5; padding: 0 3px; border-radius: 4px; }
.lbl { display: block; font-size: 13px; color: #5a6478; margin: 8px 0 4px; }
.row { display: flex; } .row.gap { gap: 8px; } .half { flex: 1; }
.mb { margin-bottom: 4px; }
.full { width: 100%; margin-top: 8px; }

.inp { width: 100%; height: 42px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; box-sizing: border-box; background: #fff; color: #134e4a; }
textarea.inp { height: auto; padding: 8px 12px; }
.inp:focus { outline: none; border-color: #0f766e; }
.filter-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 8px; }
.filter-grid .inp { height: 40px; font-size: 14px; }

.btn-primary { background: #0f766e; color: #fff; border: none; border-radius: 10px; height: 42px; font-size: 14px; }
.btn-outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; border-radius: 10px; height: 42px; font-size: 14px; }
.btn-primary.sm, .btn-outline.sm { height: 34px; padding: 0 12px; font-size: 13px; flex: 0 0 auto; }
button:disabled { opacity: .5; }

.link { background: none; border: none; color: #2b6cb0; padding: 2px 6px; font-size: 13px; }
.link.online { color: #0e8a63; font-weight: 600; }
.link.bind { color: #2b6cb0; font-weight: 600; }
.link.danger { color: #e64340; }

.chip { display: inline-block; border-radius: 999px; background: #eef1f5; color: #0f766e; font-size: 12px; padding: 2px 8px; }
.chip--ok { background: #e6f7f0; color: #0e8a63; }
.chip--bad { background: #fdeaea; color: #e64340; }
.chip--danger { background: #fdeaea; color: #e64340; }
.chip--warn { background: #fff4e5; color: #d98300; }
.chip--active { background: #e5f6ec; color: #0e8a63; font-weight: 600; }
.chip.t-topup { background: #fff0e0; color: #d1730f; }
.chip.t-balance { background: #eaf2fd; color: #2b6cb0; }
.chip.clickable { cursor: pointer; }

.multi-bind { max-height: 220px; overflow: auto; border: 1px solid #e2e7ee; border-radius: 8px; padding: 8px; margin-bottom: 10px; }
.multi-bind .chk { display: block; margin-bottom: 8px; font-size: 13px; }
.multi-bind .chk input { margin-right: 6px; }

/* overlays / modals */
.overlay { position: fixed; inset: 0; background: rgba(0,0,0,.4); display: flex; align-items: center; justify-content: center; z-index: 50; padding: 16px; }
.modal { background: #fff; border-radius: 14px; padding: 16px; width: 100%; max-width: 480px; max-height: 88dvh; overflow-y: auto; }
.modal h3 { margin: 0 0 10px; font-size: 16px; color: #134e4a; }
.remote-modal { padding: 12px; }

.sheet { background: #f4f7f6; width: 100%; max-height: 88dvh; border-radius: 16px 16px 0 0; display: flex; flex-direction: column; align-self: flex-end; }
.overlay:has(.sheet) { align-items: flex-end; padding: 0; }
.sheet-head { display: flex; justify-content: space-between; align-items: center; padding: 12px 14px; border-bottom: 1px solid #e2e8e6; }
.sheet-title { font-weight: 600; color: #134e4a; font-size: 14px; }
.x { background: none; border: none; font-size: 18px; color: #8a93a6; }
.sheet-body { padding: 12px; overflow-y: auto; }

.remote-screen { display: flex; justify-content: center; align-items: center; background: #000; border-radius: 8px; min-height: 300px; margin-bottom: 10px; }
.remote-screen img { max-height: 60vh; max-width: 100%; cursor: crosshair; display: block; }
.remote-ctrl { display: flex; gap: 8px; }

.flash-toast { position: fixed; left: 50%; bottom: 30px; transform: translateX(-50%); background: #134e4a; color: #fff; padding: 10px 18px; border-radius: 10px; font-size: 13px; z-index: 100; max-width: 90vw; text-align: center; box-shadow: 0 4px 16px rgba(0,0,0,.25); }
.flash--error { background: #c0392b; }
</style>
