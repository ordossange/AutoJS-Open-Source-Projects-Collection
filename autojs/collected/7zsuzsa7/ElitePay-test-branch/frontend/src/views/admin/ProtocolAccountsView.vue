<template>
  <div class="stack">

    <!-- Toolbar -->
    <div class="panel table-toolbar">
      <button class="primary" @click="openCreate">{{ $t('protocolAccounts.addBtn') }}</button>
      <select v-model="filterChannel" style="max-width:140px" @change="load">
        <option value="">{{ $t('protocolAccounts.allChannels') }}</option>
        <option value="gpo">GPO</option>
        <option value="gcash">GCash</option>
        <option value="maya">Maya</option>
      </select>
      <select v-model="filterStatus" style="max-width:140px" @change="load">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option value="active">{{ $t('common.active') }}</option>
        <option value="inactive">{{ $t('common.disabled') }}</option>
        <option value="suspended">{{ $t('protocolAccounts.statusSuspended') }}</option>
      </select>
      <select v-model="filterPayout" style="max-width:130px">
        <option value="">{{ $t('protocolAccounts.payoutAll') }}</option>
        <option value="on">{{ $t('protocolAccounts.payoutFilterOn') }}</option>
        <option value="off">{{ $t('protocolAccounts.payoutFilterOff') }}</option>
      </select>
      <select v-model="filterRegion" style="max-width:170px" @change="load">
        <option value="">{{ $t('protocolAccounts.allRegions') }}</option>
        <option v-for="r in regions" :key="r.value" :value="r.value">{{ r.label }}</option>
      </select>
      <select v-model="filterCardVendor" style="max-width:160px" @change="load">
        <option value="">{{ $t('protocolAccounts.allCardVendors') }}</option>
        <option v-for="p in providers" :key="p.id" :value="p.provider_name">{{ p.provider_name }}</option>
      </select>
      <select v-model="filterLevel" style="max-width:140px">
        <option value="">{{ $t('protocolAccounts.allLevels') }}</option>
        <option value="Full User">Full User</option>
        <option value="Basic User">Basic User</option>
      </select>
      <select v-model="filterTag" style="max-width:150px">
        <option value="">{{ $t('protocolAccounts.allTags') }}</option>
        <option v-for="tag in allTags" :key="tag" :value="tag">{{ tag }}</option>
      </select>
      <select v-model="filterProxyProvider" style="max-width:160px">
        <option value="">{{ $t('protocolAccounts.allProxyProviders') }}</option>
        <option value="ipdeep">IPDeep</option>
        <option value="ipfoxy">IPFoxy</option>
        <option value="manual">{{ $t('ipProxies.providerManual') }}</option>
        <option value="none">{{ $t('protocolAccounts.proxyNone') }}</option>
      </select>
      <select v-model="filterShift" style="max-width:150px">
        <option value="">{{ $t('protocolAccounts.allShifts') }}</option>
        <option value="0-8">0-8</option>
        <option value="8-16">8-16</option>
        <option value="16-24">16-24</option>
        <option value="unset">{{ $t('protocolAccounts.shiftUnset') }}</option>
      </select>
      <select v-model="filterRestDay" style="max-width:150px">
        <option value="">{{ $t('protocolAccounts.allRestDays') }}</option>
        <option value="today-work">{{ $t('protocolAccounts.todayWorking') }}</option>
        <option value="today-rest">{{ $t('protocolAccounts.todayResting') }}</option>
        <option v-for="d in DAY_KEYS" :key="d" :value="'d' + d">{{ $t('protocolAccounts.restLabel') }}{{ $t('protocolAccounts.day' + d) }}</option>
      </select>
      <select v-model="filterRetention" style="max-width:170px">
        <option value="">{{ $t('protocolAccounts.retentionAll') }}</option>
        <option value="due">{{ $t('protocolAccounts.retentionDue') }}</option>
        <option value="soon">{{ $t('protocolAccounts.retentionSoon') }}</option>
        <option value="active">{{ $t('protocolAccounts.retentionActive') }}</option>
        <option value="unset">{{ $t('protocolAccounts.retentionUnset') }}</option>
      </select>
      <input v-model.trim="filterKeyword" :placeholder="$t('protocolAccounts.searchPlaceholder')" style="max-width:230px" />
      <button @click="load">{{ $t('common.refresh') }}</button>
      <button class="export-btn" @click="exportAccounts">{{ $t('protocolAccounts.exportCsv') }}</button>
      <button @click="ipOverview = true">{{ $t('protocolAccounts.ipOverview') }}</button>
      <template v-if="selectedIds.length">
        <span style="font-size:12px;color:#64748b;font-weight:600">{{ $t('protocolAccounts.selectedN', { n: selectedIds.length }) }}</span>
        <LoadingButton class="primary" :loading="batchReconciling" @click="batchReconcile">{{ $t('protocolAccounts.batchReconcile') }}</LoadingButton>
        <button @click="openBatchEdit">{{ $t('protocolAccounts.batchEditLimits') }}</button>
        <LoadingButton :loading="batchLoggingIn" @click="batchLogin">{{ $t('protocolAccounts.batchLogin') }}</LoadingButton>
        <LoadingButton :loading="batchLoggingOut" @click="batchLogout">{{ $t('protocolAccounts.batchLogout') }}</LoadingButton>
      </template>
      <div style="background:#fff7ed;border:1px solid #fed7aa;border-radius:6px;padding:6px 12px;font-size:12px;color:#92400e">
        {{ $t('protocolAccounts.mpinWarning') }}
      </div>
    </div>

    <!-- Summary stats -->
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-value">{{ accountStats.total }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.statTotal') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#2563eb">{{ accountStats.active }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.statActive') }}</div>
      </div>
      <div class="stat-card clickable" :style="filterView==='loggedin' ? 'border-color:#16a34a' : ''" @click="setView('loggedin')">
        <div class="stat-value" style="color:#16a34a">{{ accountStats.loggedIn }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.statLoggedIn') }}</div>
      </div>
      <div class="stat-card clickable" :style="filterView==='notloggedin' ? 'border-color:#dc2626' : ''" @click="setView('notloggedin')">
        <div class="stat-value" style="color:#dc2626">{{ accountStats.notLoggedIn }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.statNotLoggedIn') }}</div>
      </div>
      <div class="stat-card clickable" :style="filterView==='fulluser' ? 'border-color:#7c3aed' : ''" @click="setView('fulluser')">
        <div class="stat-value" style="color:#7c3aed">{{ accountStats.fullUser }}</div>
        <div class="stat-label">Full User</div>
      </div>
      <div class="stat-card clickable" :style="filterView==='basicuser' ? 'border-color:#d97706' : ''" @click="setView('basicuser')">
        <div class="stat-value" style="color:#d97706">{{ accountStats.basicUser }}</div>
        <div class="stat-label">Basic User</div>
      </div>
      <div class="stat-card clickable" :style="filterView==='overmax' ? 'border-color:#7c3aed' : ''" @click="setView('overmax')">
        <div class="stat-value" style="color:#7c3aed">{{ accountStats.overMax }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.statOverMax') }}</div>
      </div>
      <div class="stat-card clickable" :style="filterView==='lowbalance' ? 'border-color:#dc2626' : ''" @click="setView('lowbalance')">
        <div class="stat-value" style="color:#dc2626">{{ accountStats.lowBalance }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.statLowBalance') }}</div>
      </div>
      <div class="stat-card clickable" :style="filterView==='mismatch' ? 'border-color:#dc2626' : ''" @click="setView('mismatch')">
        <div class="stat-value" style="color:#dc2626">{{ statMismatch }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.statMismatch') }}</div>
      </div>
      <div class="stat-card clickable" :style="filterView==='retention_due' ? 'border-color:#dc2626' : ''" @click="setView('retention_due')">
        <div class="stat-value" style="color:#dc2626">{{ accountStats.retentionDue }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.retentionDue') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#16a34a;font-size:18px">₱{{ formatMoney(accountStats.totalBalance) }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.statTotalBalance') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#0ea5e9;font-size:18px">₱{{ formatMoney(accountStats.availableBalance) }}</div>
        <div class="stat-label">{{ $t('protocolAccounts.colAvailableBalance') }}</div>
      </div>
    </div>

    <!-- Table -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th style="width:32px"><input type="checkbox" :checked="allSelected" @change="toggleSelectAll" /></th>
            <th class="th-sort" @click="sortBy('channel')">{{ $t('protocolAccounts.colAccountType') }}<span class="sort-ind">{{ sortArrow('channel') }}</span></th>
            <th class="th-sort" @click="sortBy('card_vendor')">{{ $t('protocolAccounts.colCardVendor') }}<span class="sort-ind">{{ sortArrow('card_vendor') }}</span></th>
            <th class="th-sort" @click="sortBy('gpo_region')">{{ $t('protocolAccounts.colRegionGroup') }}<span class="sort-ind">{{ sortArrow('gpo_region') }}</span></th>
            <th class="th-sort" @click="sortBy('mobile_no')">{{ $t('protocolAccounts.colMobile') }}<span class="sort-ind">{{ sortArrow('mobile_no') }}</span></th>
            <th class="th-sort" @click="sortBy('retailer_id')">Retailer ID<span class="sort-ind">{{ sortArrow('retailer_id') }}</span></th>
            <th>{{ $t('protocolAccounts.colProxy') }}</th>
            <th class="th-sort" @click="sortBy('daily_amount_limit')">{{ $t('protocolAccounts.colDailyLimit') }}<span class="sort-ind">{{ sortArrow('daily_amount_limit') }}</span></th>
            <th class="th-sort" @click="sortBy('work_shifts')">{{ $t('protocolAccounts.colSchedule') }}<span class="sort-ind">{{ sortArrow('work_shifts') }}</span></th>
            <!-- 最低/最高余额合并一列;表头内分别可点排序 -->
            <th>
              {{ $t('protocolAccounts.colBalanceLimits') }}
              <span class="th-sub-sort" @click.stop="sortBy('min_balance')">{{ $t('protocolAccounts.minShort') }}{{ sortArrow('min_balance') }}</span>
              <span class="th-sub-sort" @click.stop="sortBy('max_balance')">{{ $t('protocolAccounts.maxShort') }}{{ sortArrow('max_balance') }}</span>
            </th>
            <!-- 剩余额度/剩余笔数合并一列;表头内分别可点排序 -->
            <th>
              {{ $t('protocolAccounts.colRemaining') }}
              <span class="th-sub-sort" @click.stop="sortBy('remaining_amount')">{{ $t('protocolAccounts.amtShort') }}{{ sortArrow('remaining_amount') }}</span>
              <span class="th-sub-sort" @click.stop="sortBy('remaining_count')">{{ $t('protocolAccounts.cntShort') }}{{ sortArrow('remaining_count') }}</span>
            </th>
            <th class="th-sort" @click="sortBy('gpo_session_at')">{{ $t('protocolAccounts.colLoginStatus') }}<span class="sort-ind">{{ sortArrow('gpo_session_at') }}</span></th>
            <!-- 真实/平台/可用余额合并一列;表头内分别可点排序 -->
            <th>
              {{ $t('protocolAccounts.colBalances') }}
              <span class="th-sub-sort" @click.stop="sortBy('last_real_balance')">{{ $t('protocolAccounts.realShort') }}{{ sortArrow('last_real_balance') }}</span>
              <span class="th-sub-sort" @click.stop="sortBy('platform_balance')">{{ $t('protocolAccounts.platShort') }}{{ sortArrow('platform_balance') }}</span>
              <span class="th-sub-sort" @click.stop="sortBy('available_balance')">{{ $t('protocolAccounts.availShort') }}{{ sortArrow('available_balance') }}</span>
            </th>
            <th class="th-sort" @click="sortBy('payout_enabled')">{{ $t('protocolAccounts.colPayout') }}<span class="sort-ind">{{ sortArrow('payout_enabled') }}</span></th>
            <th class="th-sort" @click="sortBy('deposit_enabled')">{{ $t('protocolAccounts.colDeposit') }}<span class="sort-ind">{{ sortArrow('deposit_enabled') }}</span></th>
            <th class="th-sort" @click="sortBy('status')">{{ $t('common.status') }}<span class="sort-ind">{{ sortArrow('status') }}</span></th>
            <th class="th-sort" @click="sortBy('retention_days')">{{ $t('protocolAccounts.retention') }}<span class="sort-ind">{{ sortArrow('retention_days') }}</span></th>
            <th>{{ $t('common.notes') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading">
            <td colspan="18" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.loading') }}</td>
          </tr>
          <tr v-else-if="!accounts.length">
            <td colspan="18" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('protocolAccounts.noData') }}</td>
          </tr>
          <tr v-for="a in pagedAccounts" :key="a.id">
            <td style="text-align:center"><input type="checkbox" :value="a.id" v-model="selectedIds" /></td>
            <td>
              <span :style="channelStyle(a.channel)">{{ channelLabel(a.channel) }}</span>
            </td>
            <td>
              <span>{{ a.card_vendor || '—' }}</span>
            </td>
            <td>
              <span v-if="a.gpo_region" style="font-size:11px;background:#ecfdf5;color:#047857;padding:2px 8px;border-radius:4px">{{ regionLabel(a.gpo_region) }}</span>
              <span v-else style="color:#94a3b8">—</span>
            </td>
            <td style="font-family:monospace;font-weight:600">
              {{ fmtMobile(a.mobile_no) }}
              <!-- MPIN 建号必填,单列无信息量已删;只保留缺失警示(无 MPIN 无法登录/出款) -->
              <span v-if="!a.has_mpin" style="font-size:10px;background:#fee2e2;color:#dc2626;padding:1px 6px;border-radius:4px;font-weight:600;vertical-align:middle">{{ $t('protocolAccounts.noMpinTag') }}</span>
              <div style="font-size:11px;font-weight:400;color:#94a3b8">{{ a.gpo_code || '—' }}</div>
              <div v-if="accountTags(a).length" class="mobile-tag-list">
                <span v-for="tag in accountTags(a)" :key="tag" class="acct-tag compact">{{ tag }}</span>
              </div>
            </td>
            <td style="font-family:monospace;font-size:12px;color:#475569">
              {{ a.retailer_id || '—' }}
              <div v-if="a.account_level"
                   :style="`font-size:10px;font-weight:600;margin-top:2px;${/full/i.test(a.account_level) ? 'color:#16a34a' : 'color:#d97706'}`">
                {{ a.account_level }}
              </div>
            </td>
            <!-- 极简展示:只显示绑定代理编号(颜色=在线状态),点击弹详情;IP共用风险保留红色警示 -->
            <td style="font-size:12px;white-space:nowrap">
              <template v-if="a.proxy_id">
                <span class="proxy-chip"
                      :style="a.proxy_online === 1 ? 'color:#16a34a;border-color:#86efac' : a.proxy_online === 0 ? 'color:#dc2626;border-color:#fca5a5' : 'color:#64748b;border-color:#e2e8f0'"
                      :title="$t('protocolAccounts.proxyClickDetail')"
                      @click="proxyDetail = a">#{{ a.proxy_id }}</span>
                <span v-if="a.proxy_online === 1" style="font-size:10px;color:#16a34a;margin-left:4px">● {{ $t('protocolAccounts.proxyOnline') }}</span>
                <span v-else-if="a.proxy_online === 0" style="font-size:10px;color:#dc2626;margin-left:4px">● {{ $t('protocolAccounts.proxyOffline') }}</span>
                <span v-else style="font-size:10px;color:#94a3b8;margin-left:4px">○ {{ $t('protocolAccounts.proxyUntested') }}</span>
                <span v-if="a.proxy_exit_ip && duplicateAccountExitIps.has(a.proxy_exit_ip)"
                      style="font-size:10px;background:#fee2e2;color:#dc2626;padding:1px 5px;border-radius:4px;font-weight:700;margin-left:4px"
                      :title="`${$t('protocolAccounts.exitIpShared')} — ${a.proxy_exit_ip}`">⚠ IP</span>
              </template>
              <span v-else style="color:#94a3b8">{{ $t('protocolAccounts.proxyNone') }}</span>
            </td>
            <td style="font-family:monospace;font-size:12px">
              <div v-if="a.daily_amount_limit">₱{{ a.daily_amount_limit }}</div>
              <div v-if="a.daily_count_limit" style="color:#64748b">{{ a.daily_count_limit }}tx</div>
              <div v-if="a.min_interval_sec || a.max_interval_sec" style="color:#7c3aed">{{ $t('protocolAccounts.intervalShort') }} {{ a.min_interval_sec || 0 }}-{{ a.max_interval_sec || 0 }}s</div>
              <span v-if="!a.daily_amount_limit && !a.daily_count_limit && !a.min_interval_sec && !a.max_interval_sec" style="color:#94a3b8">—</span>
            </td>
            <!-- 排班:班次 + 休息日 -->
            <td style="font-family:monospace;font-size:11px;white-space:nowrap">
              <div v-if="a.work_shifts" style="color:#7c3aed;font-weight:600">{{ $t('protocolAccounts.shiftLabel') }} {{ a.work_shifts }}</div>
              <div v-else style="color:#94a3b8">{{ $t('protocolAccounts.shiftLabel') }} 8-24 <span style="font-size:10px">({{ $t('protocolAccounts.shiftDefault') }})</span></div>
              <div style="color:#dc2626">{{ $t('protocolAccounts.restLabel') }} {{ restDaysLabel(a) || ($t('protocolAccounts.day7') + ' (' + $t('protocolAccounts.shiftDefault') + ')') }}</div>
            </td>
            <!-- 余额上下限:低(留底不出款)/高(超出停收款) -->
            <td style="font-family:monospace;font-size:11px;white-space:nowrap">
              <div v-if="a.min_balance" style="color:#b45309;font-weight:600"><span style="color:#94a3b8;font-weight:400">{{ $t('protocolAccounts.minShort') }}</span> ₱{{ formatMoney(a.min_balance) }}</div>
              <div v-if="a.max_balance" style="color:#7c3aed;font-weight:600"><span style="color:#94a3b8;font-weight:400">{{ $t('protocolAccounts.maxShort') }}</span> ₱{{ formatMoney(a.max_balance) }}</div>
              <span v-if="!a.min_balance && !a.max_balance" style="color:#94a3b8">—</span>
            </td>
            <!-- 剩余:额度/笔数 -->
            <td style="font-family:monospace;font-size:11px;white-space:nowrap">
              <div>
                <span style="color:#94a3b8">{{ $t('protocolAccounts.amtShort') }}</span>
                <span v-if="a.remaining_amount != null" :style="a.remaining_amount > 0 ? 'color:#16a34a;font-weight:600' : 'color:#dc2626;font-weight:600'">₱{{ formatMoney(a.remaining_amount) }}</span>
                <span v-else style="color:#94a3b8">{{ $t('protocolAccounts.noLimit') }}</span>
              </div>
              <div>
                <span style="color:#94a3b8">{{ $t('protocolAccounts.cntShort') }}</span>
                <span v-if="a.remaining_count != null" :style="a.remaining_count > 0 ? 'color:#16a34a;font-weight:600' : 'color:#dc2626;font-weight:600'">{{ a.remaining_count }}</span>
                <span v-else style="color:#94a3b8">{{ $t('protocolAccounts.noLimit') }}</span>
              </div>
            </td>
            <!-- 登录状态列 -->
            <td style="font-size:11px">
              <div v-if="a.gpo_session_at" style="color:#16a34a;font-weight:600">● {{ $t('protocolAccounts.rowLoggedIn') }}</div>
              <div v-else style="color:#94a3b8">○ {{ $t('protocolAccounts.rowNotLoggedIn') }}</div>
              <div v-if="a.gpo_session_at" style="color:#94a3b8">{{ fmtTime(a.gpo_session_at) }}</div>
            </td>
            <!-- 余额合并列:实(GPO 官方,可刷新)/平(财务记录)/可用(实-低,派单依据) -->
            <td style="font-size:11px;min-width:150px">
              <div style="display:flex;align-items:center;gap:6px">
                <div style="flex:1;white-space:nowrap">
                  <span style="color:#94a3b8">{{ $t('protocolAccounts.realShort') }}</span>
                  <span v-if="balanceMap[a.id]?.loading" style="color:#94a3b8">{{ $t('protocolAccounts.balanceQuerying') }}</span>
                  <span v-else-if="a.last_real_balance != null"
                        :style="{ color: balanceColor(a), fontFamily: 'monospace', fontWeight: '700', fontSize: '13px' }"
                        :title="balanceTitle(a)">
                    ₱{{ formatMoney(a.last_real_balance) }}
                    <span v-if="balanceCategory(a) === 'over_max'" style="font-size:10px;background:#f3e8ff;color:#7c3aed;padding:1px 5px;border-radius:3px;margin-left:2px;font-weight:600">MAX+</span>
                    <span v-else-if="balanceCategory(a) === 'low'" style="font-size:10px;background:#fee2e2;color:#dc2626;padding:1px 5px;border-radius:3px;margin-left:2px;font-weight:600">LOW</span>
                  </span>
                  <span v-else style="color:#94a3b8">—</span>
                </div>
                <button class="icon-btn" :class="{ loading: balanceMap[a.id]?.loading }" :disabled="balanceMap[a.id]?.loading"
                        :title="$t('protocolAccounts.queryBalance')" style="width:24px;height:24px" @click="fetchBalanceInline(a)">
                  <svg xmlns="http://www.w3.org/2000/svg" width="13" height="13" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" :class="{ spin: balanceMap[a.id]?.loading }"><path d="M21 12a9 9 0 1 1-6.219-8.56"/><polyline points="21 3 21 9 15 9" transform="translate(-2 0)"/></svg>
                </button>
              </div>
              <div v-if="balanceMap[a.id]?.error" style="color:#dc2626;font-size:10px;max-width:150px;word-break:break-all">{{ balanceMap[a.id].error }}</div>
              <div style="font-family:monospace;white-space:nowrap" :style="balanceMismatch(a) ? 'color:#dc2626;font-weight:700' : 'color:#334155;font-weight:600'">
                <span style="color:#94a3b8;font-weight:400">{{ $t('protocolAccounts.platShort') }}</span> ₱{{ formatMoney(a.platform_balance) }}
                <span v-if="balanceMismatch(a)" style="font-size:10px;color:#dc2626">⚠ {{ $t('protocolAccounts.balanceMismatchShort') }}</span>
              </div>
              <div style="font-family:monospace;white-space:nowrap" :style="Number(a.available_balance || 0) > 0 ? (balanceCategory(a) === 'over_max' ? 'color:#7c3aed;font-weight:700' : 'color:#2563eb;font-weight:700') : 'color:#dc2626;font-weight:700'">
                <span style="color:#94a3b8;font-weight:400">{{ $t('protocolAccounts.availShort') }}</span> ₱{{ formatMoney(a.available_balance) }}
              </div>
              <div v-if="a.last_balance_at" style="color:#94a3b8;font-size:10px">{{ fmtTime(a.last_balance_at) }}</div>
            </td>
            <td>
              <div class="toggle-wrap" :title="a.payout_enabled != 0 ? $t('protocolAccounts.payoutClickOff') : $t('protocolAccounts.payoutClickOn')"
                   @click="togglePayout(a)">
                <div class="toggle-track" :class="{ on: a.payout_enabled != 0 }">
                  <div class="toggle-thumb"></div>
                </div>
              </div>
            </td>
            <td>
              <div class="toggle-wrap" :title="a.deposit_enabled != 0 ? $t('protocolAccounts.depositClickOff') : $t('protocolAccounts.depositClickOn')"
                   @click="toggleDeposit(a)">
                <div class="toggle-track" :class="{ on: a.deposit_enabled != 0 }">
                  <div class="toggle-thumb"></div>
                </div>
              </div>
            </td>
            <td>
              <div class="toggle-wrap" :title="a.status === 'active' ? $t('protocolAccounts.clickDisable') : $t('protocolAccounts.clickEnable')"
                   @click="toggleStatus(a)">
                <div class="toggle-track" :class="{ on: a.status === 'active' }">
                  <div class="toggle-thumb"></div>
                </div>
              </div>
            </td>
            <td style="font-size:11px;white-space:nowrap">
              <template v-if="retentionRemainingDays(a) != null">
                <div :style="retentionRemainingDays(a) <= 0 ? 'color:#dc2626;font-weight:700' : retentionRemainingDays(a) <= 7 ? 'color:#d97706;font-weight:600' : 'color:#16a34a;font-weight:600'">
                  {{ retentionRemainingDays(a) <= 0 ? $t('protocolAccounts.retentionDue') : $t('protocolAccounts.retentionDaysLeft', { n: retentionRemainingDays(a) }) }}
                </div>
                <div style="color:#94a3b8">{{ a.retention_days }}d · {{ fmtTime(a.last_admin_activity_at) }}</div>
              </template>
              <span v-else style="color:#94a3b8">{{ $t('protocolAccounts.retentionUnset') }}</span>
            </td>
            <td style="min-width:180px;max-width:260px">
              <div v-if="a.notes" class="account-note" :title="a.notes">{{ a.notes }}</div>
              <span v-else style="color:#94a3b8">—</span>
            </td>
            <td>
              <div style="display:flex;gap:5px;align-items:center">
                <!-- 登录 -->
                <button class="icon-btn" :class="{ loading: loginLoadingId === a.id }"
                  :disabled="loginLoadingId === a.id"
                  :title="loginLoadingId === a.id ? $t('protocolAccounts.loggingIn') : $t('protocolAccounts.login')"
                  @click="loginAccount(a)">
                  <svg v-if="loginLoadingId !== a.id" xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M15 3h4a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2h-4"/><polyline points="10 17 15 12 10 7"/><line x1="15" y1="12" x2="3" y2="12"/></svg>
                  <svg v-else xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="spin"><path d="M21 12a9 9 0 1 1-6.219-8.56"/></svg>
                </button>
                <!-- 编辑 -->
                <button class="icon-btn" :title="$t('protocolAccounts.editInfo')" @click="openEdit(a)">
                  <svg xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"/><path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"/></svg>
                </button>
                <!-- 账号资料 -->
                <button class="icon-btn" :title="$t('protocolAccounts.profileTitle')" @click="openProfile(a)">
                  <svg xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="7" r="4"/><path d="M5.5 21a8.38 8.38 0 0 1 13 0"/></svg>
                </button>
                <!-- 更多 -->
                <button class="icon-btn" :title="$t('protocolAccounts.moreActions')" @click.stop="openMenu($event, a)">
                  <svg xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="5" r="1"/><circle cx="12" cy="12" r="1"/><circle cx="12" cy="19" r="1"/></svg>
                </button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="panel">
      <Pagination v-model:page="page" v-model:page-size="pageSize" :total="sortedAccounts.length" />
    </div>
  </div>

  <!-- 代理详情弹窗(列表只显示编号,点击查看) -->
  <div v-if="proxyDetail" class="modal-overlay" @click.self="proxyDetail = null">
    <div class="modal" style="width:min(420px,92vw)">
      <h3 style="margin:0 0 12px">{{ $t('protocolAccounts.proxyDetailTitle') }} #{{ proxyDetail.proxy_id }}</h3>
      <div style="display:grid;grid-template-columns:auto 1fr;gap:6px 14px;font-size:13px">
        <span style="color:#64748b">{{ $t('protocolAccounts.proxyDetailName') }}</span>
        <span style="font-weight:600">{{ proxyDetail.proxy_label || `#${proxyDetail.proxy_id}` }}</span>
        <span style="color:#64748b">{{ $t('protocolAccounts.proxyDetailProvider') }}</span>
        <span><span v-if="proxyDetail.proxy_provider" :style="proxyProviderStyle(proxyDetail.proxy_provider)">{{ proxyProviderLabel(proxyDetail.proxy_provider) }}</span><span v-else>—</span></span>
        <span style="color:#64748b">{{ $t('protocolAccounts.proxyDetailStatus') }}</span>
        <span :style="proxyDetail.proxy_online === 1 ? 'color:#16a34a;font-weight:600' : proxyDetail.proxy_online === 0 ? 'color:#dc2626;font-weight:600' : 'color:#94a3b8'">
          {{ proxyDetail.proxy_online === 1 ? '● ' + $t('protocolAccounts.proxyOnline') : proxyDetail.proxy_online === 0 ? '● ' + $t('protocolAccounts.proxyOffline') : '○ ' + $t('protocolAccounts.proxyUntested') }}
        </span>
        <span style="color:#64748b">{{ $t('protocolAccounts.proxyDetailExitIp') }}</span>
        <span style="font-family:monospace" :style="proxyDetail.proxy_exit_ip && duplicateAccountExitIps.has(proxyDetail.proxy_exit_ip) ? 'color:#dc2626;font-weight:700' : ''">
          {{ proxyDetail.proxy_exit_ip || '—' }}
          <span v-if="proxyDetail.proxy_exit_ip && duplicateAccountExitIps.has(proxyDetail.proxy_exit_ip)" style="font-size:11px"> ⚠ {{ $t('protocolAccounts.exitIpShared') }}</span>
        </span>
        <span style="color:#64748b">{{ $t('protocolAccounts.proxyDetailHost') }}</span>
        <span style="font-family:monospace;word-break:break-all">{{ proxyDetail.proxy_host || '—' }}</span>
        <span style="color:#64748b">{{ $t('protocolAccounts.proxyDetailCheckedAt') }}</span>
        <span>{{ proxyDetail.proxy_checked_at ? new Date(proxyDetail.proxy_checked_at).toLocaleString() : '—' }}<span v-if="proxyCheckStale(proxyDetail)" style="color:#d97706;font-size:11px"> ({{ $t('protocolAccounts.proxyStale') }})</span></span>
      </div>
      <div style="display:flex;justify-content:flex-end;margin-top:16px">
        <button @click="proxyDetail = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- Exit IP overview: every account's current exit IP, on demand -->
  <div v-if="ipOverview" class="modal-overlay" @click.self="ipOverview = false">
    <div class="modal" style="width:min(680px,96vw);max-height:88vh;display:flex;flex-direction:column">
      <h3 style="margin:0 0 6px">{{ $t('protocolAccounts.ipOverview') }}</h3>
      <div style="font-size:12px;color:#64748b;margin-bottom:10px">
        {{ $t('protocolAccounts.ipOverviewSummary', { online: ipOverviewStats.online, distinct: ipOverviewStats.distinct }) }}
        <span v-if="ipOverviewStats.dupGroups" style="color:#dc2626;font-weight:700">· {{ $t('protocolAccounts.ipOverviewDup', { n: ipOverviewStats.dupGroups }) }}</span>
        <span v-else style="color:#16a34a">· {{ $t('protocolAccounts.ipOverviewClean') }}</span>
      </div>
      <div style="overflow:auto;flex:1">
        <table class="ip-table" style="width:100%;border-collapse:collapse;font-size:13px">
          <thead>
            <tr style="text-align:left;color:#64748b;border-bottom:1px solid #e2e8f0">
              <th style="padding:6px 8px">{{ $t('protocolAccounts.ipColAccount') }}</th>
              <th style="padding:6px 8px">{{ $t('protocolAccounts.ipColStatus') }}</th>
              <th style="padding:6px 8px">{{ $t('protocolAccounts.ipColExitIp') }}</th>
              <th style="padding:6px 8px">{{ $t('protocolAccounts.proxyDetailProvider') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="r in ipOverviewRows" :key="r.id" style="border-bottom:1px solid #f1f5f9">
              <td style="padding:6px 8px;font-family:monospace">{{ r.mobile || ('#' + r.id) }}</td>
              <td style="padding:6px 8px">
                <span v-if="r.online" style="color:#16a34a">● {{ $t('protocolAccounts.proxyOnline') }}</span>
                <span v-else style="color:#94a3b8">○ {{ $t('protocolAccounts.proxyOffline') }}</span>
              </td>
              <td style="padding:6px 8px;font-family:monospace"
                  :style="r.online && ipOverviewDupIps.has(r.ip) ? 'color:#dc2626;font-weight:700' : ''">
                {{ r.ip }}
                <span v-if="r.online && ipOverviewDupIps.has(r.ip)" style="font-size:11px"> ⚠ {{ $t('protocolAccounts.exitIpShared') }}</span>
              </td>
              <td style="padding:6px 8px">
                <span v-if="r.provider" :style="proxyProviderStyle(r.provider)">{{ proxyProviderLabel(r.provider) }}</span>
                <span v-else>—</span>
              </td>
            </tr>
            <tr v-if="!ipOverviewRows.length">
              <td colspan="4" style="padding:16px;text-align:center;color:#94a3b8">{{ $t('protocolAccounts.ipOverviewEmpty') }}</td>
            </tr>
          </tbody>
        </table>
      </div>
      <div style="display:flex;justify-content:flex-end;margin-top:14px">
        <button @click="ipOverview = false">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- Per-account exit-IP history -->
  <div v-if="exitIpHistory.show" class="modal-overlay" @click.self="exitIpHistory.show = false">
    <div class="modal" style="width:min(560px,96vw);max-height:88vh;display:flex;flex-direction:column">
      <h3 style="margin:0 0 4px">{{ $t('protocolAccounts.exitIpHistory') }}</h3>
      <div style="font-size:12px;color:#64748b;margin-bottom:10px">{{ exitIpHistory.mobile }}</div>
      <div v-if="exitIpHistory.loading" style="padding:20px;text-align:center;color:#94a3b8">{{ $t('common.loading') }}</div>
      <div v-else style="overflow:auto;flex:1">
        <table style="width:100%;border-collapse:collapse;font-size:13px">
          <thead>
            <tr style="text-align:left;color:#64748b;border-bottom:1px solid #e2e8f0">
              <th style="padding:6px 8px">{{ $t('protocolAccounts.ipColExitIp') }}</th>
              <th style="padding:6px 8px">{{ $t('protocolAccounts.exitIpFirstSeen') }}</th>
              <th style="padding:6px 8px">{{ $t('protocolAccounts.exitIpLastSeen') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="r in exitIpHistory.rows" :key="r.exit_ip" style="border-bottom:1px solid #f1f5f9">
              <td style="padding:6px 8px;font-family:monospace">
                {{ r.exit_ip }}
                <span v-if="r.exit_ip === exitIpHistory.current" style="font-size:11px;color:#16a34a;font-weight:600"> ● {{ $t('protocolAccounts.exitIpCurrent') }}</span>
              </td>
              <td style="padding:6px 8px;color:#64748b">{{ r.first_seen ? new Date(r.first_seen).toLocaleString() : '—' }}</td>
              <td style="padding:6px 8px;color:#64748b">{{ r.last_seen ? new Date(r.last_seen).toLocaleString() : '—' }}</td>
            </tr>
            <tr v-if="!exitIpHistory.rows.length">
              <td colspan="3" style="padding:16px;text-align:center;color:#94a3b8">{{ $t('protocolAccounts.exitIpHistoryEmpty') }}</td>
            </tr>
          </tbody>
        </table>
      </div>
      <div style="display:flex;justify-content:flex-end;margin-top:14px">
        <button @click="exitIpHistory.show = false">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- Account Profile Modal -->
  <div v-if="profileModal.show" class="modal-overlay" @click.self="profileModal.show=false">
    <div class="modal" style="width:min(620px,96vw);max-height:90vh;overflow-y:auto">
      <div style="display:flex;align-items:center;justify-content:space-between;gap:12px">
        <h3 style="margin:0">{{ $t('protocolAccounts.profileTitle') }} — {{ profileModal.account?.mobile_no }}</h3>
        <LoadingButton style="font-size:12px;padding:4px 10px" :loading="profileModal.refreshing" @click="refreshProfile">
          ⟳ {{ $t('protocolAccounts.refreshProfile') }}
        </LoadingButton>
      </div>
      <div v-if="profileModal.loading" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('protocolAccounts.loading') }}</div>
      <template v-else-if="profileModal.data">
        <div v-if="!profileModal.data.profile" style="color:#94a3b8;font-size:13px;margin:12px 0">
          {{ $t('protocolAccounts.noProfileHint') }}
        </div>
        <template v-else>
          <div class="pf-section">{{ $t('protocolAccounts.secBasic') }}</div>
          <div class="pf-grid">
            <div><span>{{ $t('protocolAccounts.fName') }}</span><b>{{ profileModal.data.profile.name || '—' }}</b></div>
            <div><span>{{ $t('protocolAccounts.colMobile') }}</span><b>{{ profileModal.data.profile.mobile || profileModal.data.mobile_no }}</b></div>
            <div><span>{{ $t('protocolAccounts.fEmail') }}</span><b>{{ profileModal.data.profile.email || '—' }}</b></div>
            <div><span>Retailer ID</span><b>{{ profileModal.data.retailer_id || '—' }}</b></div>
            <div><span>{{ $t('protocolAccounts.fAccessType') }}</span><b>{{ profileModal.data.profile.accessType || '—' }}</b></div>
            <div><span>{{ $t('protocolAccounts.colLevel') }}</span><b :style="/full/i.test(profileModal.data.account_level||'') ? 'color:#16a34a' : 'color:#d97706'">{{ profileModal.data.account_level || '—' }}</b></div>
          </div>

          <div class="pf-section">{{ $t('protocolAccounts.secVerify') }}</div>
          <div class="pf-grid">
            <div><span>{{ $t('protocolAccounts.fEcpayVerify') }}</span><b :style="/approv/i.test(profileModal.data.profile.verificationEcpayStatus||'') ? 'color:#16a34a' : 'color:#dc2626'">{{ profileModal.data.profile.verificationEcpayStatus || '—' }}</b></div>
            <div><span>{{ $t('protocolAccounts.fTdApp') }}</span><b>{{ profileModal.data.profile.applicationTDStatus || '—' }}</b></div>
            <div><span>{{ $t('protocolAccounts.fActivated') }}</span><b>{{ boolText(profileModal.data.profile.isActivated) }}</b></div>
            <div><span>{{ $t('protocolAccounts.fAppActive') }}</span><b>{{ boolText(profileModal.data.profile.isAppActive) }}</b></div>
            <div><span>{{ $t('protocolAccounts.fNeedResubmit') }}</span><b :style="profileModal.data.profile.isNeedRequirementsResubmit ? 'color:#dc2626' : ''">{{ boolText(profileModal.data.profile.isNeedRequirementsResubmit) }}</b></div>
            <div><span>{{ $t('protocolAccounts.fNeedRenewal') }}</span><b>{{ boolText(profileModal.data.profile.isNeedRequirementsRenewal) }}</b></div>
          </div>
          <div v-if="(profileModal.data.profile.verificationEcpayDeclinedReason || []).length" style="font-size:11px;color:#dc2626;background:#fef2f2;border:1px solid #fecaca;border-radius:6px;padding:8px;margin:6px 0;white-space:pre-line">
            {{ (profileModal.data.profile.verificationEcpayDeclinedReason || []).join('\n') }}
          </div>

          <div class="pf-section">{{ $t('protocolAccounts.secTrialAmla') }}</div>
          <div class="pf-grid">
            <div><span>{{ $t('protocolAccounts.fTrialStatus') }}</span><b>{{ profileModal.data.profile.trialPeriodStatus || '—' }}</b></div>
            <div><span>{{ $t('protocolAccounts.fTrialDays') }}</span><b>{{ profileModal.data.profile.trialPeriodDays ?? '—' }}</b></div>
            <div><span>{{ $t('protocolAccounts.fTrialExpire') }}</span><b>{{ fmtDateStr(profileModal.data.profile.trialPeriodExpirationDate) }}</b></div>
            <div><span>{{ $t('protocolAccounts.fAmlaValidity') }}</span><b>{{ fmtDateStr(profileModal.data.profile.lastAMLAPermitValidityDate) }}</b></div>
            <div><span>{{ $t('protocolAccounts.fAmlaDays') }}</span><b>{{ profileModal.data.profile.amlaValidityPeriodDays ?? '—' }}</b></div>
            <div><span>{{ $t('protocolAccounts.fNeedAmla') }}</span><b :style="profileModal.data.profile.isNeedForAMLARenewal ? 'color:#dc2626' : ''">{{ boolText(profileModal.data.profile.isNeedForAMLARenewal) }}</b></div>
          </div>

          <details style="margin-top:10px">
            <summary style="cursor:pointer;font-size:12px;color:#64748b">{{ $t('protocolAccounts.rawProfileJson') }}</summary>
            <pre style="margin:6px 0 0;padding:10px;background:#f8fafc;border:1px solid #e2e8f0;border-radius:6px;font-size:11px;white-space:pre-wrap;word-break:break-all;max-height:40vh;overflow:auto;user-select:text">{{ JSON.stringify(profileModal.data.profile, null, 2) }}</pre>
          </details>
        </template>
      </template>
      <div class="modal-footer" style="padding:0;margin-top:12px">
        <button @click="profileModal.show=false">{{ $t('protocolAccounts.close') }}</button>
      </div>
    </div>
  </div>

  <!-- Result Modal (balance / orders / errors) -->
  <div v-if="resultModal.show" class="modal-overlay" @click.self="resultModal.show=false">
    <div class="modal" style="width:min(680px,96vw)">
      <h3>{{ resultModal.title }}</h3>
      <pre style="margin:14px 0;padding:12px;background:#f8fafc;border:1px solid #e2e8f0;border-radius:6px;font-size:12px;white-space:pre-wrap;word-break:break-all;user-select:text;max-height:65vh;overflow-y:auto">{{ resultModal.content }}</pre>
      <div class="modal-footer" style="padding:0">
        <button @click="resultModal.show=false">{{ $t('protocolAccounts.close') }}</button>
        <button class="primary" @click="copyResult">{{ $t('protocolAccounts.copy') }}</button>
      </div>
    </div>
  </div>

  <!-- 订单存档 (对账) Modal -->
  <div v-if="ordersArchive.show" class="modal-overlay" @click.self="ordersArchive.show=false">
    <div class="modal" style="width:min(900px,97vw)">
      <h3 style="display:flex;align-items:center;gap:10px;flex-wrap:wrap">
        {{ $t('protocolAccounts.ordersArchive') }} — {{ ordersArchive.account?.mobile_no }}
        <span style="font-size:12px;color:#64748b;font-weight:400">{{ $t('protocolAccounts.totalN', { n: ordersArchive.total }) }}</span>
        <span v-if="ordersArchive.unmatched" style="font-size:12px;font-weight:600;color:#dc2626">{{ $t('protocolAccounts.matchUnmatched') }} {{ ordersArchive.unmatched }}</span>
        <span v-if="ordersArchive.duplicate" style="font-size:12px;font-weight:600;color:#b45309">{{ $t('protocolAccounts.matchDuplicate') }} {{ ordersArchive.duplicate }}</span>
        <select v-model="ordersArchive.match" style="font-size:12px;max-width:130px" @change="reloadArchive">
          <option value="">{{ $t('protocolAccounts.all') }}</option>
          <option value="unmatched">{{ $t('protocolAccounts.matchUnmatched') }}</option>
          <option value="matched">{{ $t('protocolAccounts.matchMatched') }}</option>
          <option value="duplicate">{{ $t('protocolAccounts.matchDuplicate') }}</option>
        </select>
        <LoadingButton :loading="ordersArchive.pulling" style="font-size:12px;margin-left:auto" @click="pullOrdersNow">{{ $t('protocolAccounts.pullFromGpo') }}</LoadingButton>
      </h3>
      <div style="margin-top:12px;max-height:62vh;overflow:auto">
        <table class="data-table" style="font-size:12px">
          <thead>
            <tr>
              <th>{{ $t('protocolAccounts.orderNo') }}</th><th>{{ $t('protocolAccounts.type') }}</th><th style="text-align:right">{{ $t('protocolAccounts.amount') }}</th><th style="text-align:right">{{ $t('protocolAccounts.fee') }}</th>
              <th>{{ $t('protocolAccounts.status') }}</th><th>{{ $t('protocolAccounts.receiver') }}</th><th>{{ $t('protocolAccounts.matchCol') }}</th><th>{{ $t('protocolAccounts.time') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="ordersArchive.loading"><td colspan="8" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('common.loading') }}</td></tr>
            <tr v-else-if="!ordersArchive.list.length"><td colspan="8" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('protocolAccounts.noRecords') }}</td></tr>
            <tr v-for="o in ordersArchive.list" :key="o.id" :style="o.match_type==='unmatched' ? 'background:#fef2f2' : o.match_type==='duplicate' ? 'background:#fffbeb' : ''">
              <td style="font-family:monospace">{{ o.order_no }}</td>
              <td>{{ o.order_type === '6' ? 'Pa-Cash Out' : o.order_type === '4' ? 'Pa-Cash In' : (o.order_type || '—') }}</td>
              <td style="text-align:right;font-family:monospace">{{ o.amount != null ? '₱' + formatMoney(o.amount) : '—' }}</td>
              <td style="text-align:right;font-family:monospace;color:#64748b">{{ o.fee != null ? '₱' + formatMoney(o.fee) : '—' }}</td>
              <td>{{ o.status || '—' }}</td>
              <td style="font-size:11px"><div style="font-family:monospace">{{ o.receiver_no || '—' }}</div><div style="color:#94a3b8">{{ o.receiver_name || '' }}</div></td>
              <td style="font-size:11px">
                <span v-if="o.match_type==='task'" style="color:#16a34a" :title="o.task_no">{{ $t('protocolAccounts.matchTask') }}</span>
                <span v-else-if="o.match_type==='manual'" style="color:#2563eb">{{ $t('protocolAccounts.matchManual') }}</span>
                <span v-else-if="o.match_type==='duplicate'" style="color:#b45309;font-weight:600">{{ $t('protocolAccounts.matchDuplicateTag') }}</span>
                <span v-else style="color:#dc2626;font-weight:600">{{ $t('protocolAccounts.matchUnmatchedTag') }}</span>
              </td>
              <td style="font-size:11px;color:#64748b">{{ o.order_at ? fmtTime(o.order_at) : '—' }}</td>
            </tr>
          </tbody>
        </table>
      </div>
      <div class="modal-footer" style="padding:0;margin-top:12px">
        <button :disabled="ordersArchive.page<=1" @click="changeArchivePage(-1)">{{ $t('protocolAccounts.prevPage') }}</button>
        <span style="font-size:12px;color:#64748b">{{ $t('protocolAccounts.pageN', { n: ordersArchive.page }) }}</span>
        <button :disabled="ordersArchive.page * ordersArchive.page_size >= ordersArchive.total" @click="changeArchivePage(1)">{{ $t('protocolAccounts.nextPage') }}</button>
        <button style="margin-left:auto" @click="ordersArchive.show=false">{{ $t('protocolAccounts.close') }}</button>
      </div>
    </div>
  </div>

  <!-- 批量改限额/状态 Modal -->
  <div v-if="batchEdit.show" class="modal-overlay" @click.self="batchEdit.show=false">
    <div class="modal" style="width:min(460px,92vw)">
      <h3>{{ $t('protocolAccounts.batchEditTitle', { n: selectedIds.length }) }}</h3>
      <p style="margin:8px 0 14px;font-size:12px;color:#64748b">{{ $t('protocolAccounts.blankNotModified') }}</p>
      <div style="display:grid;gap:12px">
        <label>{{ $t('protocolAccounts.status') }}
          <select v-model="batchEdit.status">
            <option value="">{{ $t('protocolAccounts.noChange') }}</option>
            <option value="active">{{ $t('common.active') }}</option>
            <option value="inactive">{{ $t('common.disabled') }}</option>
            <option value="suspended">{{ $t('protocolAccounts.statusSuspended') }}</option>
          </select>
        </label>
        <label>{{ $t('protocolAccounts.fDailyAmount') }}
          <input v-model="batchEdit.daily_amount_limit" type="number" step="1" style="font-family:monospace" :placeholder="$t('protocolAccounts.phLeaveBlankClear')" />
        </label>
        <label>{{ $t('protocolAccounts.fDailyCount') }}
          <input v-model="batchEdit.daily_count_limit" type="number" step="1" style="font-family:monospace" :placeholder="$t('protocolAccounts.phLeaveBlankClear')" />
        </label>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('protocolAccounts.fMinBalance') }}
            <input v-model="batchEdit.min_balance" type="number" step="1" style="font-family:monospace" :placeholder="$t('protocolAccounts.phLeaveBlankClear')" />
          </label>
          <label>{{ $t('protocolAccounts.fMaxBalance') }}
            <input v-model="batchEdit.max_balance" type="number" step="1" style="font-family:monospace" :placeholder="$t('protocolAccounts.phLeaveBlankClear')" />
          </label>
        </div>
        <label>{{ $t('protocolAccounts.fieldWorkShifts') }}
          <select v-model="batchEdit.work_shifts">
            <option value="NO_CHANGE">{{ $t('protocolAccounts.shiftNoChange') }}</option>
            <option value="0-8">0-8</option>
            <option value="8-16">8-16</option>
            <option value="16-24">16-24</option>
            <option value="0-8,8-16">0-8 + 8-16</option>
            <option value="8-16,16-24">8-16 + 16-24</option>
            <option value="0-8,16-24">0-8 + 16-24</option>
            <option value="">{{ $t('protocolAccounts.shiftClear') }}</option>
          </select>
        </label>
        <label>{{ $t('protocolAccounts.fieldRestDays') }}
          <select v-model="batchEdit.work_days_mode">
            <option value="NO_CHANGE">{{ $t('protocolAccounts.daysNoChange') }}</option>
            <option value="ALL">{{ $t('protocolAccounts.daysDefault') }}</option>
            <option value="CUSTOM">{{ $t('protocolAccounts.daysCustom') }}</option>
          </select>
          <div v-if="batchEdit.work_days_mode === 'CUSTOM'" class="shift-checks" style="margin-top:6px">
            <label v-for="d in DAY_KEYS" :key="d" class="shift-check rest" :class="{ on: batchEdit.rest_days.includes(d) }">
              <input type="checkbox" :value="d" v-model="batchEdit.rest_days"
                     :disabled="!batchEdit.rest_days.includes(d) && batchEdit.rest_days.length >= 6" /> {{ $t('protocolAccounts.day' + d) }}
            </label>
          </div>
        </label>
        <label>{{ $t('protocolAccounts.colCardVendor') }}
          <select v-model="batchEdit.card_vendor">
            <option value="NO_CHANGE">{{ $t('protocolAccounts.cardVendorNoChange') }}</option>
            <option value="CLEAR">{{ $t('protocolAccounts.cardVendorClear') }}</option>
            <option v-for="p in providers" :key="p.id" :value="p.provider_name">{{ p.provider_name }}</option>
          </select>
        </label>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('protocolAccounts.fMinInterval') }}
            <input v-model="batchEdit.min_interval_sec" type="number" step="1" min="0" style="font-family:monospace" :placeholder="$t('protocolAccounts.phLeaveBlank')" />
          </label>
          <label>{{ $t('protocolAccounts.fMaxInterval') }}
            <input v-model="batchEdit.max_interval_sec" type="number" step="1" min="0" style="font-family:monospace" :placeholder="$t('protocolAccounts.phLeaveBlank')" />
          </label>
        </div>
        <div v-if="batchEdit.error" style="color:#dc2626;font-size:13px">{{ batchEdit.error }}</div>
      </div>
      <div class="modal-footer" style="padding:0;margin-top:14px">
        <button @click="batchEdit.show=false">{{ $t('protocolAccounts.cancel') }}</button>
        <LoadingButton class="primary" :loading="batchEdit.loading" @click="submitBatchEdit">{{ $t('protocolAccounts.confirmEdit') }}</LoadingButton>
      </div>
    </div>
  </div>

  <!-- Wallet History (内充记录) Modal -->
  <div v-if="walletHistory.show" class="modal-overlay" @click.self="walletHistory.show=false">
    <div class="modal" style="width:min(720px,96vw)">
      <h3>{{ $t('protocolAccounts.walletHistoryTitle') }} — {{ walletHistory.account?.mobile_no }}</h3>
      <div v-if="walletHistory.loading" style="padding:24px;text-align:center;color:#94a3b8">{{ $t('protocolAccounts.querying') }}</div>
      <div v-else-if="walletHistory.error" style="padding:16px;color:#dc2626">{{ walletHistory.error }}</div>
      <template v-else>
        <div v-if="!walletHistory.rows.length" style="padding:24px;text-align:center;color:#94a3b8">{{ $t('protocolAccounts.noRecords') }}</div>
        <div v-else style="overflow-x:auto;margin-top:10px">
          <table style="font-size:12px">
            <thead><tr><th>{{ $t('protocolAccounts.time') }}</th><th>{{ $t('protocolAccounts.amount') }}</th><th>{{ $t('protocolAccounts.status') }}</th><th>{{ $t('protocolAccounts.channel') }}</th><th>{{ $t('protocolAccounts.refNo') }}</th></tr></thead>
            <tbody>
              <tr v-for="(d, i) in walletHistory.rows" :key="i">
                <td>{{ histField(d, ['loanpayDate','simppayDate','payDate','createTime','transactionTime','date']) }}</td>
                <td style="font-family:monospace">₱{{ Number(histField(d, ['money','amount','creditsAmount','dealAmount','value']) || 0).toFixed(2) }}</td>
                <td>{{ d.loanStatus === '1' ? $t('common.success') : histField(d, ['creditsStatus','status','statusName','state']) }}</td>
                <td>{{ d.payType === '1' ? '711' : histField(d, ['channelName','channel','paymentChannel','payType']) }}</td>
                <td style="font-family:monospace;font-size:11px">{{ histField(d, ['transId','loanId','referenceNo','orderNo','refNo','dealNo']) }}</td>
              </tr>
            </tbody>
          </table>
        </div>
        <details style="margin-top:10px"><summary style="font-size:11px;color:#94a3b8;cursor:pointer">{{ $t('protocolAccounts.rawResp') }}</summary>
          <pre style="font-size:11px;white-space:pre-wrap;word-break:break-all;margin:6px 0 0;user-select:text;max-height:240px;overflow:auto">{{ JSON.stringify(walletHistory.raw, null, 2) }}</pre>
        </details>
      </template>
      <div class="modal-footer" style="padding:0;margin-top:14px">
        <button @click="walletHistory.show=false">{{ $t('protocolAccounts.close') }}</button>
      </div>
    </div>
  </div>

  <!-- 内充 Fund In Modal -->
  <div v-if="fundInModal.show" class="modal-overlay" @click.self="closeFundIn">
    <div class="modal" style="width:min(520px,94vw)">
      <h3>{{ $t('protocolAccounts.fundInTitle') }} — {{ fundInModal.account?.mobile_no }}</h3>
      <p style="margin:8px 0 14px;font-size:12px;color:#64748b">{{ $t('protocolAccounts.fundInDesc') }}</p>
      <div style="display:grid;gap:12px">
        <label>{{ $t('protocolAccounts.fFundChannel') }}
          <select v-model="fundInModal.channel_id" :disabled="fundInModal.loadingChannels" @change="onFundInChannelChange">
            <option value="">{{ fundInModal.loadingChannels ? $t('protocolAccounts.loading') : $t('protocolAccounts.selectChannel') }}</option>
            <option v-for="c in fundInModal.channels" :key="c.value" :value="c.value">{{ c.label }}</option>
          </select>
          <span v-if="fundInModal.loadingBanks" style="font-size:11px;color:#94a3b8">{{ $t('protocolAccounts.loadingBanks') }}</span>
          <span v-else-if="fundInModal.mode" style="font-size:11px;color:#94a3b8">{{ fundInModal.mode === 'dragonpay' ? $t('protocolAccounts.fundInbank') : $t('protocolAccounts.fundInbarcode') }}</span>
        </label>
        <label v-if="fundInModal.mode === 'dragonpay'">{{ $t('protocolAccounts.selectBank') }} <span style="color:#dc2626">*</span>
          <select v-model="fundInModal.bank_code">
            <option value="">{{ $t('protocolAccounts.pleaseSelectBank') }}</option>
            <option v-for="b in fundInModal.banks" :key="b.value" :value="b.value">{{ b.label }}</option>
          </select>
        </label>
        <label v-if="fundInModal.mode === 'dragonpay'">{{ $t('protocolAccounts.fEmail') }} <span style="color:#dc2626">*</span>
          <span style="font-size:11px;color:#94a3b8;font-weight:400"> {{ $t('protocolAccounts.dragonpayEmailHint') }}</span>
          <div style="display:flex;gap:6px">
            <input v-model.trim="fundInModal.email" type="email" placeholder="name@example.com" style="flex:1" />
            <button type="button" style="white-space:nowrap;font-size:12px" @click="fundInModal.email = randomEmail()">{{ $t('protocolAccounts.random') }}</button>
          </div>
        </label>
        <label>{{ $t('protocolAccounts.fundInAmount') }} <span style="color:#dc2626">*</span>
          <input v-model="fundInModal.amount" type="number" step="1" min="1" style="font-family:monospace" placeholder="0" @input="fundInModal.result = null" />
        </label>
        <div v-if="fundInModal.error" style="color:#dc2626;font-size:13px;padding:8px;background:#fef2f2;border-radius:6px">{{ fundInModal.error }}</div>
        <div v-if="fundInModal.result" style="font-size:13px;padding:10px;background:#f0fdf4;border:1px solid #bbf7d0;border-radius:6px">
          <div style="font-weight:600;color:#15803d;margin-bottom:6px">{{ $t('protocolAccounts.generated') }}</div>
          <div v-if="fundInLink(fundInModal.result)" style="margin-bottom:8px;word-break:break-all">
            {{ $t('protocolAccounts.payLink') }}
            <a v-if="/^https?:/.test(fundInLink(fundInModal.result))" :href="fundInLink(fundInModal.result)" target="_blank" style="color:#2563eb">{{ fundInLink(fundInModal.result) }}</a>
            <span v-else style="font-family:monospace">{{ fundInLink(fundInModal.result) }}</span>
            <button style="font-size:10px;padding:2px 8px;margin-left:6px" @click="copyText(fundInLink(fundInModal.result))">{{ $t('protocolAccounts.copy') }}</button>
          </div>
          <div v-if="fundInRef(fundInModal.result)" style="font-size:12px;color:#475569">{{ $t('protocolAccounts.referenceNo') }} <span style="font-family:monospace">{{ fundInRef(fundInModal.result) }}</span></div>
          <div v-if="fundInExpiry(fundInModal.result)" style="font-size:12px;color:#475569">{{ $t('protocolAccounts.expiresAt') }} {{ fmtTime(fundInExpiry(fundInModal.result)) }}</div>
          <details style="margin-top:6px"><summary style="font-size:11px;color:#94a3b8;cursor:pointer">{{ $t('protocolAccounts.rawResp') }}</summary>
            <pre style="font-size:11px;white-space:pre-wrap;word-break:break-all;margin:6px 0 0;user-select:text;max-height:200px;overflow:auto">{{ JSON.stringify(fundInModal.result, null, 2) }}</pre>
          </details>
        </div>
      </div>
      <div class="modal-footer" style="padding:0;margin-top:14px">
        <button @click="closeFundIn">{{ $t('protocolAccounts.close') }}</button>
        <button v-if="fundInModal.result" @click="resetFundInForNext">{{ $t('protocolAccounts.generateAnother') }}</button>
        <LoadingButton v-if="!fundInModal.result" class="primary" :loading="fundInModal.loading" @click="submitFundIn">{{ $t('protocolAccounts.genFundIn') }}</LoadingButton>
      </div>
    </div>
  </div>

  <!-- Pa-Cash Out Modal -->
  <div v-if="cashOutModal.show" class="modal-overlay" @click.self="cashOutModal.show = false">
    <div class="modal" style="width:min(480px,92vw)">
      <h3>{{ $t('protocolAccounts.cashOutTitle') }} — {{ cashOutModal.account?.mobile_no }}</h3>
      <p style="margin:8px 0 14px;font-size:12px;color:#64748b">{{ $t('protocolAccounts.cashOutDesc') }}</p>
      <div style="display:grid;gap:10px">
        <label>{{ $t('protocolAccounts.customerMobile') }} <span style="color:#dc2626">*</span>
          <input v-model.trim="cashOutModal.customer_mobile" type="tel" inputmode="tel" style="font-family:monospace" placeholder="09xxxxxxxxx" />
        </label>
        <div style="display:flex;gap:16px;align-items:center;white-space:nowrap">
          <label style="font-size:12px;display:inline-flex;gap:4px;align-items:center;cursor:pointer" @click="cashOutModal.mode = 'send'">
            <input type="radio" :checked="cashOutModal.mode === 'send'" /> {{ $t('protocolAccounts.modeSend') }}</label>
          <label style="font-size:12px;display:inline-flex;gap:4px;align-items:center;cursor:pointer" @click="cashOutModal.mode = 'receive'">
            <input type="radio" :checked="cashOutModal.mode === 'receive'" /> {{ $t('protocolAccounts.modeReceive') }}</label>
        </div>
        <label>{{ cashOutModal.mode === 'receive' ? $t('protocolAccounts.expectReceive') : $t('protocolAccounts.sendAmount') }} <span style="color:#dc2626">*</span>
          <div class="pct-input"><input v-model="cashOutModal.amount" type="number" step="1" min="1" style="font-family:monospace" placeholder="0" /><span>₱</span></div>
        </label>
        <label>{{ $t('protocolAccounts.customerName') }} <span style="color:#dc2626">*</span>
          <div style="display:flex;gap:6px">
            <input v-model.trim="cashOutModal.account_name" placeholder="Account holder name" style="flex:1" />
            <button type="button" style="white-space:nowrap;font-size:12px" @click="cashOutModal.account_name = randomFilipinoName()">{{ $t('protocolAccounts.random') }}</button>
          </div>
        </label>
        <div v-if="cashOutFee.send > 0" style="font-size:13px;padding:8px 12px;background:#f8fafc;border:1px solid #e2e8f0;border-radius:6px;line-height:1.8">
          <div>{{ $t('protocolAccounts.feeSend') }}: <b>₱{{ cashOutFee.send.toFixed(2) }}</b></div>
          <div>{{ $t('protocolAccounts.feeCharge2') }}: <span style="color:#e6a23c">₱{{ cashOutFee.fee.toFixed(2) }}</span></div>
          <div>{{ $t('protocolAccounts.feeCustomerPay') }}: ₱{{ cashOutFee.customerPay.toFixed(2) }}</div>
          <div style="font-size:14px;color:#16a34a;font-weight:700;margin-top:4px">{{ $t('protocolAccounts.feeReceive') }}: ₱{{ cashOutFee.receive.toFixed(2) }}</div>
        </div>
        <div v-if="cashOutModal.error" style="color:#dc2626;font-size:13px;padding:8px;background:#fef2f2;border-radius:6px">{{ cashOutModal.error }}</div>
        <div v-if="cashOutModal.result?.pending" style="color:#b45309;font-size:13px;padding:8px;background:#fffbeb;border:1px solid #fde68a;border-radius:6px">
          <div style="font-weight:600;margin-bottom:4px">{{ $t('protocolAccounts.cashOutPending') }}</div>
          <div>{{ cashOutModal.result.message || $t('protocolAccounts.cashOutPendingHint') }}</div>
        </div>
        <div v-else-if="cashOutModal.result" style="color:#15803d;font-size:13px;padding:8px;background:#f0fdf4;border:1px solid #bbf7d0;border-radius:6px">
          <div style="font-weight:600;margin-bottom:4px">{{ $t('protocolAccounts.cashOutSubmittedSms') }}</div>
          <div>{{ $t('protocolAccounts.cashOutSummaryLine', { send: cashOutModal.result._summary?.send, fee: cashOutModal.result._summary?.fee, receive: cashOutModal.result._summary?.receive }) }}</div>
        </div>
      </div>
      <div class="modal-footer" style="padding:0;margin-top:16px">
        <button @click="cashOutModal.show = false">{{ $t('protocolAccounts.close') }}</button>
        <LoadingButton v-if="!cashOutModal.result" class="primary" :loading="cashOutModal.loading" @click="submitCashOutOrder">
          {{ $t('protocolAccounts.submitCashOutBtn', { amount: cashOutFee.receive.toFixed(2) }) }}
        </LoadingButton>
      </div>
    </div>
  </div>

  <!-- 手动付款 (Pa-Cash In) Modal -->
  <div v-if="transferModal.show" class="modal-overlay" @click.self="transferModal.show=false">
    <div class="modal" style="width:min(460px,92vw)">
      <h3>{{ $t('protocolAccounts.transferTitle') }} — {{ transferModal.account?.mobile_no }}</h3>
      <p style="margin:8px 0 14px;font-size:12px;color:#64748b">{{ $t('protocolAccounts.transferDesc') }}</p>
      <div style="display:grid;gap:12px">
        <label>{{ $t('protocolAccounts.receiverGcashMobile') }} <span style="color:#dc2626">*</span>
          <input v-model.trim="transferModal.receiver_mobile" type="tel" inputmode="tel"
                 style="font-family:monospace" placeholder="09xxxxxxxxx"
                 @blur="lookupReceiver" @keyup.enter="lookupReceiver" />
        </label>
        <div v-if="transferModal.lastInfo" style="font-size:12px;color:#475569;background:#f8fafc;border:1px solid #e2e8f0;border-radius:6px;padding:7px 10px;display:flex;flex-wrap:wrap;gap:4px 14px">
          <span>{{ $t('protocolAccounts.lastReceiverName') }}: <b>{{ transferModal.lastInfo.account_name || '—' }}</b></span>
          <span>{{ $t('protocolAccounts.lastPayoutGpo') }}: <b>{{ transferModal.lastInfo.last_gpo_code || '—' }}</b></span>
          <span>{{ $t('protocolAccounts.lastPayoutAt') }}: <b>{{ transferModal.lastInfo.last_payout_at ? fmtTime(transferModal.lastInfo.last_payout_at) : '—' }}</b></span>
        </div>
        <label>{{ $t('protocolAccounts.transferAmount') }} <span style="color:#dc2626">*</span>
          <input v-model="transferModal.amount" type="number" step="1" min="1"
                 style="font-family:monospace" placeholder="0" />
        </label>
        <label>{{ $t('protocolAccounts.fReceiverName') }}
          <div style="display:flex;gap:6px">
            <input v-model.trim="transferModal.receiver_name" :placeholder="$t('protocolAccounts.phCanRandom')" style="flex:1" />
            <button type="button" style="white-space:nowrap;font-size:12px" @click="transferModal.receiver_name = randomFilipinoName()">{{ $t('protocolAccounts.random') }}</button>
          </div>
        </label>
        <div v-if="transferModal.error" style="color:#dc2626;font-size:13px;padding:8px;background:#fef2f2;border-radius:6px">{{ transferModal.error }}</div>
        <div v-if="transferModal.result?.pending" style="color:#b45309;font-size:13px;padding:8px;background:#fffbeb;border:1px solid #fde68a;border-radius:6px">
          <div style="font-weight:600;margin-bottom:4px">{{ $t('protocolAccounts.cashOutPending') }}</div>
          <div>{{ transferModal.result.message || $t('protocolAccounts.cashOutPendingHint') }}</div>
        </div>
        <div v-else-if="transferModal.result" style="color:#15803d;font-size:13px;padding:8px;background:#f0fdf4;border:1px solid #bbf7d0;border-radius:6px">
          <div style="font-weight:600;margin-bottom:4px">{{ $t('protocolAccounts.transferSubmitted') }}</div>
          <pre style="font-size:11px;white-space:pre-wrap;word-break:break-all;margin:0;user-select:text;max-height:200px;overflow:auto">{{ JSON.stringify(transferModal.result, null, 2) }}</pre>
        </div>
      </div>
      <div class="modal-footer" style="padding:0;margin-top:14px">
        <button @click="transferModal.show=false">{{ $t('protocolAccounts.close') }}</button>
        <LoadingButton v-if="!transferModal.result" class="primary" :loading="transferModal.loading" @click="submitTransfer">{{ $t('protocolAccounts.confirmTransfer') }}</LoadingButton>
      </div>
    </div>
  </div>

  <!-- 收支信息 Modal -->
  <div v-if="statsModal.show" class="modal-overlay" @click.self="statsModal.show=false">
    <div class="modal" style="width:min(440px,92vw)">
      <h3>{{ $t('protocolAccounts.statsTitle') }} — {{ statsModal.account?.mobile_no }}</h3>
      <div v-if="statsModal.loading" style="padding:24px;text-align:center;color:#94a3b8">{{ $t('protocolAccounts.querying') }}</div>
      <div v-else-if="statsModal.error" style="padding:16px;color:#dc2626">{{ statsModal.error }}</div>
      <div v-else style="display:grid;gap:14px;margin:16px 0">
        <div style="border:1px solid #e2e8f0;border-radius:8px;padding:12px">
          <div style="font-size:12px;color:#64748b;margin-bottom:8px;font-weight:600">{{ $t('protocolAccounts.today') }}</div>
          <div style="display:flex;justify-content:space-between;font-size:13px;margin-bottom:4px">
            <span style="color:#16a34a">{{ $t('protocolAccounts.fundInShort') }}</span>
            <span style="font-family:monospace;font-weight:600">₱ {{ formatMoney(statsModal.data.today_in) }}</span>
          </div>
          <div style="display:flex;justify-content:space-between;font-size:13px">
            <span style="color:#dc2626">{{ $t('protocolAccounts.outN', { n: statsModal.data.today_out_count }) }}</span>
            <span style="font-family:monospace;font-weight:600">₱ {{ formatMoney(statsModal.data.today_out) }}</span>
          </div>
        </div>
        <div style="border:1px solid #e2e8f0;border-radius:8px;padding:12px">
          <div style="font-size:12px;color:#64748b;margin-bottom:8px;font-weight:600">{{ $t('protocolAccounts.thisMonth') }}</div>
          <div style="display:flex;justify-content:space-between;font-size:13px;margin-bottom:4px">
            <span style="color:#16a34a">{{ $t('protocolAccounts.fundInShort') }}</span>
            <span style="font-family:monospace;font-weight:600">₱ {{ formatMoney(statsModal.data.month_in) }}</span>
          </div>
          <div style="display:flex;justify-content:space-between;font-size:13px">
            <span style="color:#dc2626">{{ $t('protocolAccounts.outN', { n: statsModal.data.month_out_count }) }}</span>
            <span style="font-family:monospace;font-weight:600">₱ {{ formatMoney(statsModal.data.month_out) }}</span>
          </div>
        </div>
      </div>
      <div class="modal-footer" style="padding:0">
        <button @click="statsModal.show=false">{{ $t('protocolAccounts.close') }}</button>
      </div>
    </div>
  </div>

  <!-- Login Error Modal -->
  <div v-if="loginError" class="modal-overlay" @click.self="loginError = null">
    <div class="modal" style="width:min(600px,94vw)">
      <h3 style="color:#dc2626">{{ $t('protocolAccounts.loginFailTitle') }}</h3>
      <pre style="margin:14px 0;padding:12px;background:#fef2f2;border:1px solid #fecaca;border-radius:6px;font-size:12px;white-space:pre-wrap;word-break:break-all;user-select:text;max-height:60vh;overflow-y:auto">{{ loginError }}</pre>
      <div class="modal-footer" style="padding:0">
        <button @click="loginError = null">{{ $t('protocolAccounts.close') }}</button>
        <button class="primary" @click="copyLoginError">{{ $t('protocolAccounts.copyError') }}</button>
      </div>
    </div>
  </div>

  <!-- OTP Verification Modal -->
  <div v-if="otpModal.show" class="modal-overlay" @click.self="otpModal.show = false">
    <div class="modal" style="width:min(480px,92vw)">
      <h3>{{ $t('protocolAccounts.otpTitle') }}</h3>
      <p style="margin:10px 0;font-size:13px;color:#64748b">
        {{ $t('protocolAccounts.otpDescPre') }}<strong>{{ otpModal.account?.mobile_no }}</strong>{{ $t('protocolAccounts.otpDescPost') }}
      </p>
      <label style="display:grid;gap:6px;margin:14px 0">
        {{ $t('protocolAccounts.smsCode') }}
        <input v-model.trim="otpModal.code" type="text" inputmode="numeric" maxlength="8"
               style="font-family:monospace;font-size:20px;letter-spacing:0.25em;text-align:center"
               placeholder="000000" @keyup.enter="submitOtp" autofocus />
      </label>
      <div v-if="otpModal.error" style="color:#dc2626;font-size:13px;margin-bottom:8px">{{ otpModal.error }}</div>
      <!-- GPO 原始回包诊断 -->
      <details v-if="otpModal.gpoBody" style="margin-bottom:10px">
        <summary style="font-size:11px;color:#94a3b8;cursor:pointer">{{ $t('protocolAccounts.rawRespGpo') }}</summary>
        <pre style="margin:6px 0 0;padding:8px;background:#f8fafc;border:1px solid #e2e8f0;border-radius:5px;font-size:11px;white-space:pre-wrap;word-break:break-all;user-select:text;max-height:160px;overflow-y:auto">code: {{ otpModal.gpoCode }}\n{{ JSON.stringify(otpModal.gpoBody, null, 2) }}</pre>
      </details>
      <div class="modal-footer" style="padding:0">
        <button @click="otpModal.show = false">{{ $t('protocolAccounts.cancel') }}</button>
        <LoadingButton class="primary" :loading="otpModal.loading" @click="submitOtp">{{ $t('protocolAccounts.confirmVerify') }}</LoadingButton>
      </div>
    </div>
  </div>

  <!-- Global action dropdown (Teleport avoids overflow:auto clipping) -->
  <Teleport to="body">
    <template v-if="menuAccount">
      <div style="position:fixed;inset:0;z-index:9998" @click="closeMenu" @contextmenu.prevent="closeMenu" />
      <div class="dropdown-menu" :style="menuPos.openUp
        ? { position:'fixed', bottom: menuPos.bottom+'px', top: 'auto', right: menuPos.right+'px', zIndex:9999 }
        : { position:'fixed', top: menuPos.top+'px', bottom: 'auto', right: menuPos.right+'px', zIndex:9999 }">
        <div class="dropdown-item" @click="openFundIn(menuAccount); closeMenu()">{{ $t('protocolAccounts.fundIn') }}</div>
        <div class="dropdown-item" @click="openWalletHistory(menuAccount); closeMenu()">{{ $t('protocolAccounts.walletHistory') }}</div>
        <div class="dropdown-item" @click="fetchWallet(menuAccount); closeMenu()">{{ $t('protocolAccounts.fetchWalletMenu') }}</div>
        <div class="dropdown-item" @click="openCashOut(menuAccount); closeMenu()">{{ $t('protocolAccounts.cashOutTitle') }}</div>
        <div class="dropdown-item" @click="openTransfer(menuAccount); closeMenu()">{{ $t('protocolAccounts.transferTitle') }}</div>
        <div class="dropdown-item" @click="reconcileBalance(menuAccount); closeMenu()">{{ $t('protocolAccounts.reconcileBalance') }}</div>
        <div class="dropdown-item" @click="openStats(menuAccount); closeMenu()">{{ $t('protocolAccounts.viewStats') }}</div>
        <div class="dropdown-item" @click="openExitIpHistory(menuAccount); closeMenu()">{{ $t('protocolAccounts.exitIpHistory') }}</div>
        <div class="dropdown-sep"></div>
        <div class="dropdown-item" @click="fetchOrders(menuAccount); closeMenu()">{{ $t('protocolAccounts.recentOrders') }}</div>
        <div class="dropdown-item" @click="openOrdersArchive(menuAccount); closeMenu()">{{ $t('protocolAccounts.ordersArchive') }}</div>
        <div class="dropdown-item" @click="openRekey(menuAccount); closeMenu()">{{ $t('protocolAccounts.editMpin') }}</div>
        <div v-if="menuAccount.gpo_code" class="dropdown-item" @click="syncFromGpo(menuAccount); closeMenu()">{{ $t('protocolAccounts.gpoSync') }}</div>
        <div v-if="menuAccount.gpo_session_at" class="dropdown-item" @click="clearSession(menuAccount); closeMenu()">{{ $t('protocolAccounts.clearSession2') }}</div>
        <div class="dropdown-sep"></div>
        <div class="dropdown-item" @click="logoutAccount(menuAccount); closeMenu()">{{ $t('protocolAccounts.logout') }}</div>
        <div class="dropdown-sep"></div>
        <div class="dropdown-item danger" @click="remove(menuAccount); closeMenu()">{{ $t('protocolAccounts.deleteAccount') }}</div>
      </div>
    </template>
  </Teleport>

  <!-- Create / Edit Modal -->
  <div v-if="form.show" class="modal-overlay" @click.self="form.show = false">
    <div class="modal" style="width:min(520px,92vw)">
      <h3>{{ form.rekey ? $t('protocolAccounts.modalRekey') : form.id ? $t('protocolAccounts.modalEdit') : $t('protocolAccounts.modalCreate') }}</h3>
      <div style="display:grid;gap:10px;margin-top:14px">

        <template v-if="!form.id || form.rekey">
          <div v-if="!form.id" style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
            <label>{{ $t('protocolAccounts.colMobile') }} <span style="color:#dc2626">*</span>
              <input v-model.trim="form.mobile_no" style="font-family:monospace" placeholder="+63xxxxxxxxxx" />
            </label>
            <label>{{ $t('protocolAccounts.colChannel') }} <span style="color:#dc2626">*</span>
              <select v-model="form.channel">
                <option value="gpo">GPO</option>
                <option value="gcash">GCash</option>
                <option value="maya">Maya</option>
              </select>
            </label>
          </div>

          <label>{{ $t('protocolAccounts.fieldMpin') }} <span style="color:#dc2626">*</span>
            <span v-if="form.rekey" style="font-size:11px;color:#94a3b8;font-weight:400"> — {{ $t('protocolAccounts.mpinReplaceHint') }}</span>
            <input v-model="form.mpin" type="password" autocomplete="new-password"
                   :placeholder="$t('protocolAccounts.mpinPlaceholder')" style="font-family:monospace;letter-spacing:0.1em" />
          </label>
        </template>

        <template v-if="!form.rekey">
          <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
            <label>{{ $t('protocolAccounts.colGpoCode') }}
              <input v-model.trim="form.gpo_code" style="font-family:monospace" placeholder="e.g. 2037" />
            </label>
            <label>{{ $t('common.status') }}
              <select v-model="form.status">
                <option value="active">{{ $t('common.active') }}</option>
                <option value="inactive">{{ $t('common.disabled') }}</option>
                <option value="suspended">{{ $t('protocolAccounts.statusSuspended') }}</option>
              </select>
            </label>
            <label>{{ $t('protocolAccounts.fieldWorkShifts') }}
              <div class="shift-checks">
                <label v-for="sk in SHIFT_KEYS" :key="sk" class="shift-check" :class="{ on: form.work_shifts.includes(sk) }">
                  <input type="checkbox" :value="sk" v-model="form.work_shifts"
                         :disabled="!form.work_shifts.includes(sk) && form.work_shifts.length >= 2" /> {{ sk }}
                </label>
              </div>
              <small style="color:#94a3b8;font-weight:400">{{ $t('protocolAccounts.workShiftsHint') }}</small>
            </label>
            <label>{{ $t('protocolAccounts.fieldRestDays') }}
              <div class="shift-checks">
                <label v-for="d in DAY_KEYS" :key="d" class="shift-check rest" :class="{ on: form.rest_days.includes(d) }">
                  <input type="checkbox" :value="d" v-model="form.rest_days"
                         :disabled="!form.rest_days.includes(d) && form.rest_days.length >= 6" /> {{ $t('protocolAccounts.day' + d) }}
                </label>
              </div>
              <small style="color:#94a3b8;font-weight:400">{{ $t('protocolAccounts.restDaysHint') }}</small>
            </label>
          </div>
          <label>{{ $t('protocolAccounts.retention') }}
            <div class="pct-input">
              <input v-model="form.retention_days" type="number" min="1" step="1" style="font-family:monospace" :placeholder="$t('protocolAccounts.retentionUnset')" />
              <span>{{ $t('protocolAccounts.days') }}</span>
            </div>
            <small style="color:#94a3b8;font-weight:400">{{ $t('protocolAccounts.retentionHint') }}</small>
          </label>
          <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
            <label>{{ $t('protocolAccounts.fieldDailyAmount') }}
              <div class="pct-input">
                <input v-model="form.daily_amount_limit" type="number" step="1" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
                <span>₱</span>
              </div>
            </label>
            <label>{{ $t('protocolAccounts.fieldDailyCount') }}
              <div class="pct-input">
                <input v-model="form.daily_count_limit" type="number" step="1" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
                <span>{{ $t('protocolAccounts.txPerDay') }}</span>
              </div>
            </label>
          </div>
          <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
            <label>{{ $t('protocolAccounts.fieldMinBalance') }}
              <div class="pct-input">
                <input v-model="form.min_balance" type="number" step="1" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
                <span>₱</span>
              </div>
            </label>
            <label>{{ $t('protocolAccounts.fieldMaxBalance') }}
              <div class="pct-input">
                <input v-model="form.max_balance" type="number" step="1" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
                <span>₱</span>
              </div>
            </label>
          </div>
          <div>
            <div style="font-size:13px;margin-bottom:4px">{{ $t('protocolAccounts.intervalRandom') }}
              <span style="font-size:11px;color:#94a3b8;font-weight:400"> {{ $t('protocolAccounts.intervalHint') }}</span>
            </div>
            <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
              <label style="font-size:12px;color:#64748b">{{ $t('protocolAccounts.minSec') }}
                <div class="pct-input">
                  <input v-model="form.min_interval_sec" type="number" step="1" min="0" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
                  <span>s</span>
                </div>
              </label>
              <label style="font-size:12px;color:#64748b">{{ $t('protocolAccounts.maxSec') }}
                <div class="pct-input">
                  <input v-model="form.max_interval_sec" type="number" step="1" min="0" style="font-family:monospace" :placeholder="$t('gateway.noLimit')" />
                  <span>s</span>
                </div>
              </label>
            </div>
          </div>
          <label>{{ $t('protocolAccounts.fieldProxy') }}
            <div style="font-size:11px;color:#94a3b8;font-weight:400;margin-bottom:4px">{{ $t('protocolAccounts.proxySelectHint') }}</div>
            <select v-model="form.proxy_id">
              <option :value="null">{{ $t('protocolAccounts.proxyUnbound') }}</option>
              <option v-for="px in selectableProxies" :key="px.id" :value="px.id">
                {{ px.label }} — {{ px.host }}:{{ px.port }}
                {{ px.last_check_ok === 1 ? '● Online' : px.last_check_ok === 0 ? '● Offline' : '○' }}
                {{ px.id === form.proxy_id ? $t('protocolAccounts.proxyCurrent') : '' }}
              </option>
            </select>
          </label>
          <label>{{ $t('protocolAccounts.colRegionGroup') }}
            <span style="font-size:11px;color:#94a3b8;font-weight:400"> {{ $t('protocolAccounts.fromGpoMgmtRegion') }}</span>
            <select v-model="form.gpo_region">
              <option value="">{{ $t('protocolAccounts.noGroup') }}</option>
              <option v-for="r in regions" :key="r.value" :value="r.value">{{ r.label }}</option>
            </select>
          </label>
          <label>{{ $t('protocolAccounts.colCardVendor') }}
            <select v-model="form.card_vendor">
              <option value="">{{ $t('protocolAccounts.cardVendorNone') }}</option>
              <option v-for="p in providers" :key="p.id" :value="p.provider_name">{{ p.provider_name }}</option>
            </select>
          </label>
          <label v-if="form.id">{{ $t('protocolAccounts.latLng') }}
            <span style="font-size:11px;color:#94a3b8;font-weight:400"> {{ $t('protocolAccounts.fromDeviceReadonly') }}</span>
            <input :value="form.device_lat != null && form.device_lng != null ? form.device_lat + ', ' + form.device_lng : $t('protocolAccounts.noGps')"
                   readonly disabled style="font-family:monospace;background:#f8fafc;color:#475569" />
          </label>
          <label>{{ $t('common.notes') }}
            <textarea v-model="form.notes" rows="2" />
          </label>
          <label>{{ $t('protocolAccounts.fieldTags') }}
            <div class="tag-editor">
              <span v-for="tag in form.tags" :key="tag" class="acct-tag editable">
                {{ tag }}
                <button type="button" @click="removeFormTag(tag)">×</button>
              </span>
              <input v-model.trim="form.tagInput" :placeholder="$t('protocolAccounts.tagInputPlaceholder')" @keydown.enter.prevent="addFormTag" />
            </div>
            <div v-if="suggestedTags.length" class="tag-suggestions">
              <button v-for="tag in suggestedTags" :key="tag" type="button" @click="addTagValue(tag)">{{ tag }}</button>
            </div>
          </label>
        </template>

        <div v-if="form.error" style="color:#dc2626;font-size:13px">{{ form.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="form.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="saving" @click="save">
            {{ form.rekey ? $t('protocolAccounts.rekeyMpin') : form.id ? $t('common.save') : $t('common.create') }}
          </LoadingButton>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import { copyText as copyToClipboard } from '../../utils/clipboard.js';
import LoadingButton from '../../components/LoadingButton.vue';
import Pagination from '../../components/Pagination.vue';
import { useToast } from '../../toast.js';

const { t } = useI18n();
const { toast } = useToast();
const accounts      = ref([]);
const regions       = ref([]);
const accountStats  = computed(() => {
  // 计数类(总数/在线/离线/等级/余额分类)= 全站口径,不随筛选变化 —— 它们是分类导航
  // 计数(与 statMismatch 同口径),点卡片切换下方列表,数字本身要稳定。
  const all = accounts.value;
  const allActive = all.filter(a => a.status === 'active');
  // 仅总余额/可用余额跟随当前筛选(班次/标签/关键字/卡片视图…):筛了 0-8 就是该班次账号的合计。
  const filteredActive = filteredAccounts.value.filter(a => a.status === 'active');
  return {
    total:        all.length,
    active:       allActive.length,
    loggedIn:     allActive.filter(a => a.gpo_session_at).length,
    notLoggedIn:  allActive.filter(a => !a.gpo_session_at).length,
    fullUser:     allActive.filter(a => a.account_level === 'Full User').length,
    basicUser:    allActive.filter(a => a.account_level === 'Basic User').length,
    overMax:      allActive.filter(a => balanceCategory(a) === 'over_max').length,
    lowBalance:   allActive.filter(a => balanceCategory(a) === 'low').length,
    retentionDue: all.filter(a => retentionRemainingDays(a) != null && retentionRemainingDays(a) <= 0).length,
    totalBalance: filteredActive.reduce((s, a) => s + Number(a.platform_balance || 0), 0),
    availableBalance: filteredActive.reduce((s, a) => s + Number(a.available_balance || 0), 0),
  };
});
const proxies       = ref([]);
// One proxy serves exactly one account (uq_protocol_proxy), so offering a proxy
// another account already holds would only produce a duplicate-key error on
// save. The account's own current proxy stays in the list.
const selectableProxies = computed(() =>
  proxies.value.filter(px => !px.is_used || px.id === form.value.proxy_id)
);
const loading       = ref(false);
const saving        = ref(false);
const loginLoadingId   = ref(null);
const syncGpoLoadingId = ref(null);
const loginError       = ref(null);
const menuAccount      = ref(null);
const menuPos          = ref({ top: 0, bottom: 0, right: 0, openUp: false });
const actionLoadingId  = ref(null);
const balanceMap       = ref({});
const selectedIds      = ref([]);
const batchReconciling = ref(false);
const batchLoggingIn   = ref(false);
const batchLoggingOut  = ref(false);
const batchEdit        = ref({ show: false, loading: false, error: '', status: '', daily_amount_limit: '', daily_count_limit: '', min_balance: '', max_balance: '', online_hours_limit: '', work_shifts: 'NO_CHANGE', work_days_mode: 'NO_CHANGE', rest_days: [7], min_interval_sec: '', max_interval_sec: '' });
const sortKey          = ref('');
const sortDir          = ref('asc');
const resultModal      = ref({ show: false, title: '', content: '' });
const statsModal       = ref({ show: false, account: null, loading: false, error: '', data: {} });
const transferModal    = ref({ show: false, account: null, loading: false, error: '', result: null, receiver_mobile: '', amount: '', receiver_name: '' });
const fundInModal      = ref({ show: false, account: null, loadingChannels: false, channels: [], channelRaw: null, channel_id: '', mode: '', loadingBanks: false, banks: [], bank_code: '', email: '', amount: '', loading: false, error: '', result: null });
const fundInOpenSeq    = ref(0);
const walletHistory    = ref({ show: false, account: null, loading: false, error: '', rows: [], raw: null });
const otpModal         = ref({ show: false, account: null, code: '', loading: false, error: '', gpoBody: null, gpoCode: null });
const filterChannel = ref('');
const filterStatus  = ref('active');
const filterPayout  = ref('');   // '' 全部 / 'on' 代付开 / 'off' 代付关
const filterRegion  = ref('');
const filterCardVendor = ref('');
const filterKeyword = ref('');
const filterTag     = ref('');
const filterLevel   = ref('');
const filterProxyProvider = ref('');
const filterShift = ref('');
const filterRestDay = ref('');
const filterRetention = ref('');
// 当前马尼拉星期(周一=1..周日=7),与后端 workShift.currentDay 同口径
function manilaDay() { return ((new Date(Date.now() + 8 * 3600 * 1000).getUTCDay() + 6) % 7) + 1; }
// 账号生效工作日(未配置 = 默认休周日)
function effectiveWorkDays(a) { return String(a.work_days || '1,2,3,4,5,6').split(',').filter(Boolean).map(Number); }
const SHIFT_KEYS = ['0-8', '8-16', '16-24'];
const DAY_KEYS = [1, 2, 3, 4, 5, 6, 7];
const filterView    = ref(''); // '' | 'loggedin' | 'notloggedin' | 'fulluser' | 'basicuser' | 'overmax' | 'lowbalance' | 'mismatch' | 'retention_due'
const providers     = ref([]);
const page          = ref(1);
const pageSize      = ref(50);

function balanceCategory(a) {
  if (a?.last_real_balance == null) return 'unknown';
  const real = Number(a.last_real_balance);
  const min = a.min_balance != null && a.min_balance !== '' ? Number(a.min_balance) : null;
  const max = a.max_balance != null && a.max_balance !== '' ? Number(a.max_balance) : null;
  if (min != null && min > 0 && real < min) return 'low';
  if (max != null && max > 0 && real > max) return 'over_max';
  return 'normal';
}

function balanceColor(a) {
  const cat = balanceCategory(a);
  if (cat === 'low') return '#dc2626'; // 红色：低于最低余额
  if (cat === 'over_max') return '#7c3aed'; // 紫色：高于最高余额
  if (cat === 'normal') return '#2563eb'; // 蓝色：正常区间
  return '#64748b';
}

function balanceTitle(a) {
  const cat = balanceCategory(a);
  if (cat === 'low') return t('protocolAccounts.balanceLowTip');
  if (cat === 'over_max') return t('protocolAccounts.balanceOverMaxTip');
  if (cat === 'normal') return t('protocolAccounts.balanceNormalTip');
  return '';
}
// Reset to first page whenever the visible set or page size changes.
watch([filterKeyword, filterTag, filterView, filterLevel, filterRetention, pageSize], () => { page.value = 1; });

// Summary stats over the loaded accounts.
const statMismatch = computed(() => accounts.value.filter(a => balanceMismatch(a)).length);
function setView(v) { filterView.value = filterView.value === v ? '' : v; }

function retentionRemainingDays(a) {
  if (a?.retention_days == null || !a.last_admin_activity_at) return null;
  const activityAt = new Date(a.last_admin_activity_at).getTime();
  if (!Number.isFinite(activityAt)) return null;
  return Math.ceil((activityAt + Number(a.retention_days) * 86400000 - Date.now()) / 86400000);
}

const allSelected = computed(() => pagedAccounts.value.length > 0 && pagedAccounts.value.every(a => selectedIds.value.includes(a.id)));

// ── Client-side sorting ─────────────────────────────────────────────────────────
function sortBy(key) {
  if (sortKey.value === key) sortDir.value = sortDir.value === 'asc' ? 'desc' : 'asc';
  else { sortKey.value = key; sortDir.value = 'asc'; }
  page.value = 1;
}
function sortArrow(key) {
  if (sortKey.value !== key) return '';
  return sortDir.value === 'asc' ? ' ▲' : ' ▼';
}
function fmtMobile(mobile) {
  if (!mobile) return '—';
  let str = String(mobile).trim().replace(/\s+/g, '');
  if (str.startsWith('+63')) str = str.slice(3);
  else if (str.startsWith('63') && str.length === 12) str = str.slice(2);
  else if (str.startsWith('0')) str = str.slice(1);
  return str;
}

// 休息日展示:work_days 有配置时,列出不工作的星期
function restDaysLabel(a) {
  if (!a.work_days) return '';
  const days = effectiveWorkDays(a);
  return DAY_KEYS.filter(d => !days.includes(d)).map(d => t('protocolAccounts.day' + d)).join(',');
}

function cmpVal(x, y) {
  if (x == null && y == null) return 0;
  if (x == null) return -1;
  if (y == null) return 1;
  if (typeof x === 'number' && typeof y === 'number') return x - y;
  return String(x).localeCompare(String(y), undefined, { numeric: true });
}
const filteredAccounts = computed(() => {
  const kw = filterKeyword.value.trim().toLowerCase();
  return accounts.value.filter(a => {
    if (filterView.value === 'loggedin' && !a.gpo_session_at) return false;
    if (filterView.value === 'notloggedin' && (a.gpo_session_at || a.status !== 'active')) return false;
    if (filterView.value === 'fulluser' && a.account_level !== 'Full User') return false;
    if (filterView.value === 'basicuser' && a.account_level !== 'Basic User') return false;
    if (filterView.value === 'overmax' && balanceCategory(a) !== 'over_max') return false;
    if (filterView.value === 'lowbalance' && balanceCategory(a) !== 'low') return false;
    if (filterView.value === 'mismatch' && !balanceMismatch(a)) return false;
    if (filterView.value === 'retention_due' && !(retentionRemainingDays(a) != null && retentionRemainingDays(a) <= 0)) return false;
    if (filterLevel.value && a.account_level !== filterLevel.value) return false;
    if (filterTag.value && !accountTags(a).some(tag => tag === filterTag.value)) return false;
    if (filterPayout.value === 'on'  && a.payout_enabled == 0) return false;
    if (filterPayout.value === 'off' && a.payout_enabled != 0) return false;
    if (filterShift.value === 'unset' && a.work_shifts) return false;
    if (filterShift.value && filterShift.value !== 'unset'
        && !String(a.work_shifts || '8-16,16-24').split(',').includes(filterShift.value)) return false;
    if (filterRestDay.value === 'today-work' && !effectiveWorkDays(a).includes(manilaDay())) return false;
    if (filterRestDay.value === 'today-rest' && effectiveWorkDays(a).includes(manilaDay())) return false;
    if (filterRestDay.value.startsWith('d') && effectiveWorkDays(a).includes(Number(filterRestDay.value.slice(1)))) return false;
    const retentionDays = retentionRemainingDays(a);
    if (filterRetention.value === 'due' && !(retentionDays != null && retentionDays <= 0)) return false;
    if (filterRetention.value === 'soon' && !(retentionDays != null && retentionDays > 0 && retentionDays <= 7)) return false;
    if (filterRetention.value === 'active' && !(retentionDays != null && retentionDays > 7)) return false;
    if (filterRetention.value === 'unset' && retentionDays != null) return false;
    if (filterProxyProvider.value === 'none' && a.proxy_id) return false;
    if (filterProxyProvider.value && filterProxyProvider.value !== 'none'
        && (!a.proxy_id || (a.proxy_provider || 'manual') !== filterProxyProvider.value)) return false;
    if (kw && !`${a.mobile_no || ''} ${a.gpo_code || ''} ${a.retailer_id || ''} ${a.notes || ''} ${accountTags(a).join(' ')}`.toLowerCase().includes(kw)) return false;
    return true;
  });
});
const sortedAccounts = computed(() => {
  let list = filteredAccounts.value;
  if (sortKey.value) {
    const k = sortKey.value, dir = sortDir.value === 'asc' ? 1 : -1;
    list = [...list].sort((a, b) => cmpVal(a[k], b[k]) * dir);
  }
  return list;
});

// Current page slice (client-side pagination over the filtered+sorted list).
const pagedAccounts = computed(() => {
  const start = (page.value - 1) * pageSize.value;
  return sortedAccounts.value.slice(start, start + pageSize.value);
});

const allTags = computed(() => {
  const map = new Map();
  for (const a of accounts.value) {
    for (const tag of accountTags(a)) {
      const key = tag.toLowerCase();
      if (!map.has(key)) map.set(key, tag);
    }
  }
  return [...map.values()].sort((a, b) => a.localeCompare(b, undefined, { numeric: true }));
});

const suggestedTags = computed(() => {
  const selected = new Set(form.value.tags.map(tag => tag.toLowerCase()));
  return allTags.value.filter(tag => !selected.has(tag.toLowerCase())).slice(0, 12);
});

const form = ref({
  show: false, id: null, rekey: false,
  mobile_no: '', channel: 'gpo', gpo_region: '', region: '',
  gpo_code: '', online_hours_limit: '', work_shifts: [], rest_days: [7],
  retention_days: '',
  min_interval_sec: '', max_interval_sec: '',
  mpin: '', daily_amount_limit: '', daily_count_limit: '', min_balance: '', max_balance: '',
  status: 'active', notes: '', proxy_id: null, error: '',
  tags: [], tagInput: '',
  device_lat: null, device_lng: null,   // read-only, sourced from bound device
});

function accountTags(a) {
  if (Array.isArray(a?.tags)) return a.tags.filter(Boolean);
  if (typeof a?.tags === 'string' && a.tags) {
    try {
      const parsed = JSON.parse(a.tags);
      return Array.isArray(parsed) ? parsed.filter(Boolean) : [];
    } catch {
      return a.tags.split(',').map(x => x.trim()).filter(Boolean);
    }
  }
  return [];
}

function normalizeTagInput(v) {
  return String(v || '').trim().replace(/\s+/g, ' ').slice(0, 50);
}

function addTagValue(value) {
  const tag = normalizeTagInput(value);
  if (!tag) return;
  const exists = form.value.tags.some(x => x.toLowerCase() === tag.toLowerCase());
  if (!exists && form.value.tags.length < 20) form.value.tags.push(tag);
}

function addFormTag() {
  addTagValue(form.value.tagInput);
  form.value.tagInput = '';
}

function removeFormTag(tag) {
  form.value.tags = form.value.tags.filter(x => x !== tag);
}

// Map a region value to its Management label (falls back to the raw value).
function regionLabel(v) {
  const r = regions.value.find(x => x.value === v);
  return r ? r.label : v;
}

const CHANNEL_LABELS = { gpo: 'GPO', gcash: 'GCash', maya: 'Maya' };
const CHANNEL_COLORS = { gpo: '#7c3aed', gcash: '#1d4ed8', maya: '#16a34a' };
// Two accounts answering from one address is the correlation the
// one-proxy-per-account rule exists to prevent — worth flagging on sight, even
// though the reading may predate the current sticky window.
const duplicateAccountExitIps = computed(() => {
  const seen = new Map();
  for (const a of accounts.value) {
    if (!a.proxy_exit_ip) continue;
    seen.set(a.proxy_exit_ip, (seen.get(a.proxy_exit_ip) || 0) + 1);
  }
  return new Set([...seen].filter(([, n]) => n > 1).map(([ip]) => ip));
});

// Routine probing is off, so an exit IP is only as fresh as whatever last
// touched the proxy. Past the sticky window it is history, not current state.
function proxyCheckStale(a) {
  if (!a.proxy_checked_at) return true;
  return Date.now() - new Date(a.proxy_checked_at).getTime() > 10 * 60 * 1000;
}

// Exit IP overview modal (on-demand list of every account's current exit IP).
const ipOverview = ref(false);
const ipOverviewRows = computed(() => {
  const rows = accounts.value
    .map(a => ({
      id: a.id,
      mobile: a.mobile_no,
      online: !!a.gpo_session_at,
      // Logged-in accounts show the IP they actually logged in from; others fall
      // back to the bound proxy's last-known exit IP.
      ip: a.gpo_session_ip || a.proxy_exit_ip || null,
      provider: a.proxy_provider,
    }))
    .filter(r => r.ip);
  rows.sort((x, y) => String(x.ip).localeCompare(String(y.ip)) || x.id - y.id);
  return rows;
});
// Duplicate scope = logged-in accounts only (that's what the checkout model
// guarantees unique); should always be empty.
const ipOverviewDupIps = computed(() => {
  const seen = new Map();
  for (const r of ipOverviewRows.value) {
    if (!r.online) continue;
    seen.set(r.ip, (seen.get(r.ip) || 0) + 1);
  }
  return new Set([...seen].filter(([, n]) => n > 1).map(([ip]) => ip));
});
const ipOverviewStats = computed(() => {
  const online = ipOverviewRows.value.filter(r => r.online);
  return {
    online: online.length,
    distinct: new Set(online.map(r => r.ip)).size,
    dupGroups: ipOverviewDupIps.value.size,
  };
});

// Per-account exit-IP history modal.
const exitIpHistory = ref({ show: false, loading: false, mobile: '', current: null, rows: [] });
async function openExitIpHistory(a) {
  exitIpHistory.value = { show: true, loading: true, mobile: a.mobile_no || ('#' + a.id), current: null, rows: [] };
  try {
    const r = await adminApi.getProtocolExitIps(a.id);
    exitIpHistory.value.current = r.current_ip || null;
    exitIpHistory.value.rows = r.history || [];
  } catch (e) {
    exitIpHistory.value.rows = [];
  } finally {
    exitIpHistory.value.loading = false;
  }
}

// 代理列只显示编号,点击弹出详情
const proxyDetail = ref(null);

// Vendor chip next to the bound proxy — shows at a glance which accounts are
// still on the old (pricier) vendor while a migration is in progress.
// 代理商标签:认 ipdeep/ipfoxy/b2proxy/manual,其它按原值显示(不再一律默认 IPFoxy)。
function proxyProviderLabel(provider) {
  const map = { manual: t('ipProxies.providerManual'), ipdeep: 'IPDeep', ipfoxy: 'IPFoxy', b2proxy: 'B2Proxy' };
  return map[provider] || provider || '—';
}
function proxyProviderStyle(provider) {
  const c = provider === 'ipdeep'  ? ['#ecfdf5', '#047857']
          : provider === 'ipfoxy'  ? ['#eff6ff', '#1d4ed8']
          : provider === 'b2proxy' ? ['#fef3c7', '#b45309']
          : ['#f1f5f9', '#64748b'];
  return `font-size:10px;background:${c[0]};color:${c[1]};padding:1px 6px;border-radius:3px;font-weight:600;margin-left:6px`;
}

function channelLabel(ch) { return CHANNEL_LABELS[ch] || ch; }
function channelStyle(ch) { return `color:${CHANNEL_COLORS[ch] || '#475569'};font-size:12px;font-weight:600`; }

async function load() {
  loading.value = true;
  const q = {};
  if (filterChannel.value) q.channel    = filterChannel.value;
  if (filterStatus.value)  q.status     = filterStatus.value;
  if (filterRegion.value)  q.gpo_region = filterRegion.value;
  if (filterCardVendor.value) q.card_vendor = filterCardVendor.value;
  if (filterTag.value) q.tag = filterTag.value.trim();
  try {
    const r = await adminApi.getProtocolAccounts(q);
    // Precompute remaining daily quota as sortable row fields (null = no limit set).
    accounts.value = (r.accounts || []).map(a => ({
      ...a,
      tags: accountTags(a),
      remaining_amount: a.daily_amount_limit != null ? Math.max(0, Number(a.daily_amount_limit) - Number(a.today_amount || 0)) : null,
      remaining_count:  a.daily_count_limit  != null ? Math.max(0, Number(a.daily_count_limit)  - Number(a.today_count  || 0)) : null,
      // 可用余额 = 实际余额(last_real_balance) - 最低余额，下限 0（与后端一致；平台余额仅用于对账）
      available_balance: a.available_balance != null
        ? Number(a.available_balance)
        : Math.max(0, Number(a.last_real_balance || 0) - Number(a.min_balance || 0)),
    }));
    regions.value  = r.regions  || [];
    page.value = 1;
    // Drop selections that are no longer visible
    const visible = new Set(accounts.value.map(a => a.id));
    selectedIds.value = selectedIds.value.filter(id => visible.has(id));
  }
  catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

function toggleSelectAll(e) {
  selectedIds.value = e.target.checked ? pagedAccounts.value.map(a => a.id) : [];
}

function formatMoney(v) {
  return Number(v || 0).toLocaleString('en-PH', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

// Format a timestamp in Manila time (the value arrives as UTC ISO from the API).
function fmtTime(v) {
  if (!v) return '';
  return new Date(v).toLocaleString('zh-CN', {
    timeZone: 'Asia/Manila',
    year: 'numeric', month: '2-digit', day: '2-digit',
    hour: '2-digit', minute: '2-digit', hour12: false,
  }).replace(/\//g, '-');
}

// Real (official) balance most recently fetched for an account, as a number.
function realBalanceOf(a) {
  return a.last_real_balance != null ? Number(a.last_real_balance) : null;
}

// True when we have both balances and they differ — flags an account to check.
function balanceMismatch(a) {
  const real = realBalanceOf(a);
  if (real == null || a.platform_balance == null) return false;
  return Math.abs(real - Number(a.platform_balance)) > 0.009;
}

function csvCell(value) {
  const text = value == null ? '' : String(value);
  return `"${text.replace(/"/g, '""')}"`;
}

function exportAccounts() {
  const headers = [
    t('protocolAccounts.colAccountType'),
    t('protocolAccounts.colRegionGroup'),
    t('protocolAccounts.colMobile'),
    'GPO Code',
    'Retailer ID',
    t('protocolAccounts.colLoginStatus'),
    t('protocolAccounts.colProxy'),
    t('protocolAccounts.colRealBalance'),
    t('protocolAccounts.colPlatformBalance'),
    t('protocolAccounts.colAvailableBalance'),
    t('protocolAccounts.fieldTags'),
    t('common.notes'),
    t('common.status'),
    t('protocolAccounts.colDailyLimit'),
    t('protocolAccounts.colMinBalance'),
    t('protocolAccounts.colMaxBalance'),
    t('protocolAccounts.colRemainAmount'),
    t('protocolAccounts.colRemainCount'),
  ];
  const rows = sortedAccounts.value.map(a => [
    channelLabel(a.channel),
    regionLabel(a.gpo_region) || '',
    a.mobile_no || '',
    a.gpo_code || '',
    a.retailer_id || '',
    a.gpo_session_at ? t('protocolAccounts.rowLoggedIn') : t('protocolAccounts.rowNotLoggedIn'),
    a.proxy_id ? `${a.proxy_label || a.proxy_host || ''}${a.proxy_online === 1 ? ' Online' : a.proxy_online === 0 ? ' Offline' : ' Untested'}` : t('protocolAccounts.proxyNone'),
    a.last_real_balance != null ? formatMoney(a.last_real_balance) : '',
    a.platform_balance != null ? formatMoney(a.platform_balance) : '',
    a.available_balance != null ? formatMoney(a.available_balance) : '',
    accountTags(a).join('|'),
    a.notes || '',
    a.status || '',
    a.daily_amount_limit || '',
    a.min_balance || '',
    a.max_balance || '',
    a.remaining_amount != null ? formatMoney(a.remaining_amount) : '',
    a.remaining_count ?? '',
  ]);
  const csv = [headers, ...rows].map(row => row.map(csvCell).join(',')).join('\n');
  const blob = new Blob(['\ufeff' + csv], { type: 'text/csv;charset=utf-8;' });
  const url = URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = `protocol-accounts-${new Date().toISOString().slice(0, 10)}.csv`;
  document.body.appendChild(a);
  a.click();
  a.remove();
  URL.revokeObjectURL(url);
  toast(t('protocolAccounts.exportedN', { n: rows.length }), 'success');
}

async function loadProxies() {
  try { proxies.value = await adminApi.getIpProxies({ status: 'active' }); }
  catch { proxies.value = []; }
}

function openCreate() {
  Object.assign(form.value, {
    show: true, id: null, rekey: false,
    mobile_no: '', channel: 'gpo', gpo_region: '', region: '',
    gpo_code: '', online_hours_limit: '', work_shifts: [], rest_days: [7],
    retention_days: '',
    min_interval_sec: '', max_interval_sec: '',
    mpin: '', daily_amount_limit: '', daily_count_limit: '', min_balance: '', max_balance: '',
    status: 'active', notes: '', proxy_id: null, card_vendor: '', tags: [], tagInput: '', error: '',
  });
}
// ── Account Profile ──────────────────────────────────────────────────────────
const profileModal = ref({ show: false, loading: false, refreshing: false, account: null, data: null });
function boolText(v) { return v === true ? t('protocolAccounts.boolYes') : v === false ? t('protocolAccounts.boolNo') : '—'; }
function fmtDateStr(v) { return v ? String(v).slice(0, 10) : '—'; }
async function openProfile(a) {
  profileModal.value = { show: true, loading: true, refreshing: false, account: a, data: null };
  try { profileModal.value.data = await adminApi.getProtocolProfile(a.id); }
  catch (e) { toast(e.message, 'error'); }
  finally { profileModal.value.loading = false; }
}
async function refreshProfile() {
  const a = profileModal.value.account;
  if (!a) return;
  profileModal.value.refreshing = true;
  try {
    const result = await adminApi.refreshProtocolProfile(a.id);
    if (result.needs_otp) {
      otpModal.value = { show: true, account: a, code: '', loading: false, error: '', gpoBody: result.gpo_body ?? null, gpoCode: result.gpo_code ?? null };
      toast(t('protocolAccounts.otpSent'), 'info');
    } else {
      profileModal.value.data = result;
      toast(t('protocolAccounts.profileRefreshed'), 'success');
      await load();
    }
  } catch (e) {
    toast(e.message, 'error');
  } finally {
    profileModal.value.refreshing = false;
  }
}

function openEdit(a) {
  Object.assign(form.value, {
    show: true, id: a.id, rekey: false,
    gpo_region:         a.gpo_region || '',
    region:             a.region || '',
    gpo_code:           a.gpo_code || '',
    online_hours_limit: a.online_hours_limit ?? '',
    retention_days: a.retention_days ?? '',
    work_shifts: String(a.work_shifts || '').split(',').filter(Boolean),
    rest_days: a.work_days
      ? [1, 2, 3, 4, 5, 6, 7].filter(d => !String(a.work_days).split(',').map(Number).includes(d))
      : [7],
    min_interval_sec:   a.min_interval_sec ?? '',
    max_interval_sec:   a.max_interval_sec ?? '',
    daily_amount_limit: a.daily_amount_limit ?? '',
    daily_count_limit:  a.daily_count_limit  ?? '',
    min_balance:        a.min_balance        ?? '',
    max_balance:        a.max_balance        ?? '',
    status: a.status, notes: a.notes || '', proxy_id: a.proxy_id || null, card_vendor: a.card_vendor || '', tags: accountTags(a), tagInput: '', mpin: '', error: '',
    device_lat: a.device_lat ?? null, device_lng: a.device_lng ?? null,
  });
}
function openRekey(a) {
  Object.assign(form.value, { show: true, id: a.id, rekey: true, mpin: '', error: '' });
}

async function save() {
  form.value.error = '';
  if (!form.value.id && !form.value.mobile_no) {
    form.value.error = t('protocolAccounts.requiredFields');
    return;
  }
  if (!form.value.rekey && !form.value.rest_days.length) {
    form.value.error = t('protocolAccounts.restDaysRequired');
    return;
  }
  if (form.value.rekey && !form.value.mpin) {
    form.value.error = t('protocolAccounts.mpinRequired');
    return;
  }
  addFormTag();
  saving.value = true;
  try {
    if (form.value.id) {
      const body = form.value.rekey
        ? { mpin: form.value.mpin }
        : {
            gpo_region:         form.value.gpo_region || null,
            region:             form.value.region || null,
            gpo_code:           form.value.gpo_code || null,
            work_shifts:        form.value.work_shifts,
            work_days:          DAY_KEYS.filter(d => !form.value.rest_days.includes(d)),
            min_interval_sec:   form.value.min_interval_sec !== '' ? Number(form.value.min_interval_sec) : null,
            max_interval_sec:   form.value.max_interval_sec !== '' ? Number(form.value.max_interval_sec) : null,
            daily_amount_limit: form.value.daily_amount_limit !== '' ? Number(form.value.daily_amount_limit) : null,
            daily_count_limit:  form.value.daily_count_limit  !== '' ? Number(form.value.daily_count_limit)  : null,
            min_balance:        form.value.min_balance        !== '' ? Number(form.value.min_balance)        : null,
            max_balance:        form.value.max_balance        !== '' ? Number(form.value.max_balance)        : null,
            retention_days:     form.value.retention_days     !== '' ? Number(form.value.retention_days)     : null,
            status:             form.value.status,
            notes:              form.value.notes || null,
            tags:               form.value.tags,
            proxy_id:           form.value.proxy_id || null,
            card_vendor:        form.value.card_vendor || null,
          };
      await adminApi.updateProtocolAccount(form.value.id, body);
      toast(form.value.rekey ? t('protocolAccounts.mpinUpdated') : t('protocolAccounts.updated'), 'success');
    } else {
      await adminApi.createProtocolAccount({
        mobile_no:          form.value.mobile_no,
        channel:            form.value.channel,
        gpo_region:         form.value.gpo_region || null,
        region:             form.value.region || null,
        gpo_code:           form.value.gpo_code || null,
        work_shifts:        form.value.work_shifts,
        work_days:          DAY_KEYS.filter(d => !form.value.rest_days.includes(d)),
        min_interval_sec:   form.value.min_interval_sec !== '' ? Number(form.value.min_interval_sec) : null,
        max_interval_sec:   form.value.max_interval_sec !== '' ? Number(form.value.max_interval_sec) : null,
        mpin:               form.value.mpin || undefined,
        daily_amount_limit: form.value.daily_amount_limit !== '' ? Number(form.value.daily_amount_limit) : null,
        daily_count_limit:  form.value.daily_count_limit  !== '' ? Number(form.value.daily_count_limit)  : null,
        min_balance:        form.value.min_balance        !== '' ? Number(form.value.min_balance)        : null,
        max_balance:        form.value.max_balance        !== '' ? Number(form.value.max_balance)        : null,
        retention_days:     form.value.retention_days        !== '' ? Number(form.value.retention_days)        : null,
        status:             form.value.status,
        notes:              form.value.notes || null,
        tags:               form.value.tags,
        proxy_id:           form.value.proxy_id || null,
        card_vendor:        form.value.card_vendor || null,
      });
      toast(t('protocolAccounts.created'), 'success');
    }
    form.value.show = false;
    await load();
  } catch (e) {
    form.value.error = e.message;
  } finally {
    saving.value = false;
  }
}

// ── Dropdown menu ──────────────────────────────────────────────────────────────
function estimateMenuHeight(account) {
  // Each menu item ~36px tall, each separator ~10px, container padding 8px
  // Always-visible items: fundIn, walletHistory, fetchWallet, cashOut, transfer,
  //   reconcile, stats, recentOrders, ordersArchive, rekey, logout, delete = 12
  // Separators: 3
  // Conditional items:
  //   gpoSync (+1 if gpo_code)
  //   clearSession (+1 if gpo_session_at)
  const ITEM_H = 36;
  const SEP_H  = 10;
  const PAD    = 8;
  let items = 12;
  if (account?.gpo_code)       items++;
  if (account?.gpo_session_at) items++;
  return items * ITEM_H + 3 * SEP_H + PAD;
}
function openMenu(event, account) {
  if (menuAccount.value?.id === account.id) { menuAccount.value = null; return; }
  const rect  = event.currentTarget.getBoundingClientRect();
  const right = window.innerWidth - rect.right;
  const estimatedH = estimateMenuHeight(account);
  const spaceBelow = window.innerHeight - rect.bottom;
  const openUp     = spaceBelow < estimatedH + 8;
  menuPos.value = {
    top:    openUp ? 0               : rect.bottom + 4,
    bottom: openUp ? (window.innerHeight - rect.top + 4) : 0,
    right,
    openUp,
  };
  menuAccount.value = account;
}
function closeMenu() { menuAccount.value = null; }

// ── Result modal ───────────────────────────────────────────────────────────────
function showResult(title, data) {
  resultModal.value = { show: true, title, content: JSON.stringify(data, null, 2) };
}
async function copyResult() {
  if (await copyToClipboard(resultModal.value.content)) toast(t('protocolAccounts.copied'), 'success');
  else toast(t('protocolAccounts.copyFailed'), 'warning');
}
async function copyText(text) {
  if (await copyToClipboard(text)) toast(t('protocolAccounts.copied'), 'success');
  else toast(t('protocolAccounts.copyFailed'), 'warning');
}

// GPO searchCredits returns { retailerId, creditSourceId, creditsBalance }.
// creditsBalance is the only money field — retailerId is an account ID, NOT a balance.
function realBalanceNum(data) {
  if (!data || typeof data !== 'object') return null;
  const v = data.creditsBalance ?? data.credits ?? data.balance ?? data.availableBalance;
  return v != null && !isNaN(Number(v)) ? Number(v) : null;
}
function formatBalance(data) {
  const v = realBalanceNum(data);
  return v != null ? '₱ ' + formatMoney(v) : JSON.stringify(data).slice(0, 50);
}

async function fetchBalanceInline(a) {
  balanceMap.value[a.id] = { loading: true, error: null };
  try {
    const data = await adminApi.getProtocolBalance(a.id);
    const real = realBalanceNum(data);
    // Write onto the row so it persists in the table (and survives a reload via DB).
    if (real != null) { a.last_real_balance = real; a.last_balance_at = new Date().toISOString(); }
    if (data?.retailerId != null && !a.retailer_id) a.retailer_id = data.retailerId;
    balanceMap.value[a.id] = { loading: false, error: null };
  } catch (e) {
    balanceMap.value[a.id] = { loading: false, error: e.message };
  }
}

// 归正平台余额: snap this account's platform balance to its official GPO balance.
async function reconcileBalance(a) {
  try {
    const r = await adminApi.reconcileProtocolBalance(a.id);
    a.platform_balance = r.after;
    // Refresh the shown real balance so the mismatch flag clears immediately.
    if (r.real_balance != null) { a.last_real_balance = r.real_balance; a.last_balance_at = new Date().toISOString(); }
    const sign = r.delta > 0 ? '+' : '';
    toast(`${t('protocolAccounts.fixedPrefix')} ${a.mobile_no}: ₱${formatMoney(r.before ?? 0)} → ₱${formatMoney(r.after)} (${sign}${formatMoney(r.delta)})`, 'success');
  } catch (e) {
    toast(`${t('protocolAccounts.fixFailed')}: ${e.message}`, 'error');
  }
}

async function batchReconcile() {
  if (!selectedIds.value.length || batchReconciling.value) return;
  if (!confirm(t('protocolAccounts.confirmBatchFix', { n: selectedIds.value.length }))) return;
  batchReconciling.value = true;
  try {
    const r = await adminApi.batchReconcileProtocolBalance(selectedIds.value);
    toast(t('protocolAccounts.batchFixDone', { s: r.succeeded, t: r.total }), r.succeeded === r.total ? 'success' : 'warning');
    const failed = (r.results || []).filter(x => !x.ok);
    if (failed.length) showResult(t('protocolAccounts.batchFixFailDetail'), failed);
    selectedIds.value = [];
    await load();
  } catch (e) {
    toast(`${t('protocolAccounts.batchFixFailed')}: ${e.message}`, 'error');
  } finally {
    batchReconciling.value = false;
  }
}

// Common Filipino given + family names for auto-filling the receiver name.
const PH_FIRST = ['Jose','Juan','Maria','Ana','Mark','John','Michael','Angelo','Christian','Joshua','Daniel','Rico','Carlo','Paolo','Andrea','Grace','Jenny','Rose','Cristina','Liza','Nicole','Kim','Aiza','Reymar','Jericho','Marites','Divine','Joy','Ramon','Eduardo'];
const PH_LAST  = ['Santos','Reyes','Cruz','Bautista','Garcia','Mendoza','Torres','Flores','Villanueva','Ramos','Gonzales','Castillo','Aquino','Dela Cruz','Fernandez','Rivera','Aguilar','Pascual','Domingo','Navarro','Salazar','Mercado','Diaz','Manalo','Tolentino'];
function randomFilipinoName() {
  const pick = arr => arr[Math.floor(Math.random() * arr.length)];
  return `${pick(PH_FIRST)} ${pick(PH_LAST)}`;
}

// Complete a GPO-masked name (e.g. "WA**E", "Mar*** Sant*s") into a plausible
// Filipino name: keep the known letters, fill the stars. First try to match a
// real name from the dictionaries by length + known letters; otherwise fill the
// stars with alternating vowels/consonants so it reads like a name.
function completeMaskedName(masked) {
  if (!masked || !String(masked).includes('*')) return masked;
  const VOWELS = 'aeiou', CONS = 'lmnrstbcd';
  const matchPool = (word, pool) => {
    const lw = word.toLowerCase();
    return pool.find(c => c.length === word.length &&
      [...lw].every((ch, i) => ch === '*' || ch === c[i].toLowerCase()));
  };
  const fill = (word) => {
    let out = '';
    for (const ch of word) {
      if (ch !== '*') { out += ch; continue; }
      const prev = (out[out.length - 1] || '').toLowerCase();
      const set = VOWELS.includes(prev) ? CONS : VOWELS; // alternate for readability
      out += set[Math.floor(Math.random() * set.length)];
    }
    return out.charAt(0).toUpperCase() + out.slice(1);
  };
  return String(masked).split(/\s+/).map(word => {
    if (!word.includes('*')) return word;
    return matchPool(word, PH_FIRST) || matchPool(word, PH_LAST) || fill(word);
  }).join(' ');
}
const EMAIL_DOMAINS = ['yahoo.com', 'gmail.com', 'outlook.com'];
function randomEmail() {
  const pick = arr => arr[Math.floor(Math.random() * arr.length)];
  const local = `${pick(PH_FIRST)}${pick(PH_LAST)}${Math.floor(Math.random() * 900 + 100)}`
    .toLowerCase().replace(/[^a-z0-9]/g, '');
  return `${local}@${pick(EMAIL_DOMAINS)}`;
}

// Pick the first present key from a record (field names unverified).
function histField(obj, keys) {
  for (const k of keys) if (obj && obj[k] != null && obj[k] !== '') return obj[k];
  return '—';
}
async function openWalletHistory(a) {
  walletHistory.value = { show: true, account: a, loading: true, error: '', rows: [], raw: null };
  try {
    const data = await adminApi.fundInHistory(a.id);
    walletHistory.value.raw = data;
    walletHistory.value.rows = Array.isArray(data) ? data : (data?.list || data?.dataList || data?.records || data?.rows || []);
  } catch (e) {
    walletHistory.value.error = e.message;
  } finally {
    walletHistory.value.loading = false;
  }
}

// Extract the payment link. DragonPay nests it at dragonpayResponse.message
// (a redirect URL); barcode/OTC channels use other fields.
function fundInLink(r) {
  if (!r || typeof r !== 'object') return '';
  const dp = r.dragonpayResponse ?? r.data?.dragonpayResponse;
  return dp?.message ?? r.paymentUrl ?? r.payUrl ?? r.url ?? r.link ?? r.dragonpayUrl ?? r.barcode ?? r.barCode ?? r.barcodeUrl ?? r.qrCode ?? r.qrcode ?? r.message ?? r.referenceNo ?? r.refNo ?? '';
}
function fundInRef(r) {
  const dp = r?.dragonpayResponse ?? r?.data?.dragonpayResponse;
  return dp?.serviceReference ?? dp?.ecptracenumber ?? r?.referenceNo ?? r?.refNo ?? '';
}
function fundInExpiry(r) {
  return r?.expiryDate ?? r?.data?.expiryDate ?? r?.expireAt ?? '';
}
async function openFundIn(a) {
  const seq = fundInOpenSeq.value + 1;
  fundInOpenSeq.value = seq;
  fundInModal.value = { show: true, account: a, loadingChannels: true, channels: [], channelRaw: null, channel_id: '', mode: '', loadingBanks: false, banks: [], bank_code: '', email: '', amount: '', loading: false, error: '', result: null };
  try {
    const data = await adminApi.fundInChannels(a.id);
    if (fundInOpenSeq.value !== seq || !fundInModal.value.show || fundInModal.value.account?.id !== a.id) return;
    fundInModal.value.channelRaw = data;
    const list = Array.isArray(data) ? data : (data?.list || data?.dataList || data?.channels || []);
    fundInModal.value.channels = (list || []).map(c => ({
      value: c.id ?? c.channelId ?? c.creditsChannelId ?? c.code ?? c.channelCode ?? JSON.stringify(c),
      label: c.channelName ?? c.name ?? c.label ?? c.title ?? String(c.id ?? c.channelId ?? t('protocolAccounts.channel')),
      raw: c,
    }));
  } catch (e) {
    if (fundInOpenSeq.value !== seq || !fundInModal.value.show || fundInModal.value.account?.id !== a.id) return;
    fundInModal.value.error = t('protocolAccounts.channelLoadFailed') + ': ' + e.message;
  } finally {
    if (fundInOpenSeq.value !== seq || !fundInModal.value.show || fundInModal.value.account?.id !== a.id) return;
    fundInModal.value.loadingChannels = false;
  }
}

function closeFundIn() {
  fundInOpenSeq.value++;
  fundInModal.value = { show: false, account: null, loadingChannels: false, channels: [], channelRaw: null, channel_id: '', mode: '', loadingBanks: false, banks: [], bank_code: '', email: '', amount: '', loading: false, error: '', result: null };
}

function resetFundInForNext() {
  const m = fundInModal.value;
  m.amount = '';
  m.error = '';
  m.result = null;
}

// DragonPay online-bank fallback codes (from GPO Management's gpo_dragonpay_banks).
const ONLINE_BANKS = [
  { value: 'BPIA', label: 'BPI' },
  { value: 'MAYB', label: 'Maybank' },
  { value: 'RCBC', label: 'RCBC' },
];

function normalizeBanks(data) {
  const list = Array.isArray(data) ? data : (data?.list || data?.dataList || data?.banks || data?.bankList || []);
  return (Array.isArray(list) ? list : []).map(b => (typeof b === 'string'
    ? { value: b, label: b }
    : { value: b.code ?? b.bankCode ?? b.bankCd ?? b.id ?? b.value ?? JSON.stringify(b), label: b.name ?? b.bankName ?? b.label ?? String(b.code ?? b.bankCode ?? t('protocolAccounts.bank')) }));
}

// On channel change: only an Online Bank (DragonPay) channel pulls the bank
// list; other channels (barcode / OTC) keep the channel dropdown as-is.
async function onFundInChannelChange() {
  const m = fundInModal.value;
  const seq = fundInOpenSeq.value;
  m.bank_code = ''; m.banks = []; m.mode = ''; m.result = null; m.error = '';
  if (!m.channel_id) return;
  const sel = m.channels.find(c => String(c.value) === String(m.channel_id));
  const txt = `${sel?.label || ''} ${sel?.value || ''} ${JSON.stringify(sel?.raw || {})}`.toLowerCase();
  const isOnlineBank = /online|bank|dragon/.test(txt);
  if (!isOnlineBank) { m.mode = 'barcode'; return; }

  m.mode = 'dragonpay';
  if (!m.email) m.email = randomEmail();   // auto-fill email for DragonPay
  m.loadingBanks = true;
  try {
    const data = await adminApi.fundInDragonpayBanks(m.account.id, { channel_id: m.channel_id });
    if (fundInOpenSeq.value !== seq || !fundInModal.value.show || fundInModal.value.account?.id !== m.account.id) return;
    m.banks = normalizeBanks(data);
    // Use ONLY GPO's own bank codes — the static list is for Beidou and won't match.
    if (!m.banks.length) m.error = t('protocolAccounts.bankListEmpty');
  } catch (e) {
    if (fundInOpenSeq.value !== seq || !fundInModal.value.show || fundInModal.value.account?.id !== m.account.id) return;
    m.banks = [];
    m.error = t('protocolAccounts.bankListFailed') + ': ' + e.message;
  } finally {
    if (fundInOpenSeq.value !== seq || !fundInModal.value.show || fundInModal.value.account?.id !== m.account.id) return;
    m.loadingBanks = false;
  }
}
async function submitFundIn() {
  const m = fundInModal.value;
  m.error = '';
  if (!m.amount || Number(m.amount) <= 0) { m.error = t('protocolAccounts.invalidAmount'); return; }
  if (m.mode === 'dragonpay' && !m.bank_code) { m.error = t('protocolAccounts.selectBank'); return; }
  if (m.mode === 'dragonpay' && !m.email) { m.error = t('protocolAccounts.enterEmail'); return; }
  m.loading = true;
  try {
    if (m.mode === 'dragonpay') {
      m.result = await adminApi.fundInDragonpay(m.account.id, { amount: Number(m.amount), bank_code: m.bank_code, email: m.email, channel_id: m.channel_id || undefined });
    } else {
      m.result = await adminApi.fundInGenerate(m.account.id, { amount: Number(m.amount), channel_id: m.channel_id || undefined });
    }
    toast(t('protocolAccounts.fundInGenerated'), 'success');
  } catch (e) {
    m.error = e.message;
  } finally {
    m.loading = false;
  }
}

// ── 抓取内充→底层订单 ──
async function fetchWallet(a) {
  try {
    const data = await adminApi.fetchWalletHistory(a.id);
    toast(t('protocolAccounts.fetchWalletDone', { records: data.records || 0, inserted: data.inserted || 0 }), 'success');
  } catch (e) { toast(e.message, 'error'); }
}

// ── Pa-Cash Out ──
const FEE_RATE = 0.02;
const cashOutModal = ref({
  show: false, account: null, customer_mobile: '', amount: '', account_name: '',
  mode: 'send', loading: false, error: '', result: null,
});
const cashOutFee = computed(() => {
  const amt = Number(cashOutModal.value.amount) || 0;
  if (amt <= 0) return { send: 0, fee: 0, receive: 0, customerPay: 0 };
  if (cashOutModal.value.mode === 'receive') {
    const send = Math.ceil(amt / (1 + FEE_RATE) * 100) / 100;
    const fee = Math.round(send * FEE_RATE * 100) / 100;
    return { send, fee, receive: send + fee, customerPay: send + fee };
  }
  const fee = Math.round(amt * FEE_RATE * 100) / 100;
  return { send: amt, fee, receive: amt + fee, customerPay: amt + fee };
});
function openCashOut(a) {
  Object.assign(cashOutModal.value, {
    show: true, account: a, customer_mobile: '', amount: '', account_name: randomFilipinoName(),
    mode: 'send', loading: false, error: '', result: null,
  });
}
async function submitCashOutOrder() {
  const m = cashOutModal.value;
  const f = cashOutFee.value;
  m.error = '';
  if (!m.customer_mobile) { m.error = t('protocolAccounts.enterCustomerMobile'); return; }
  if (!m.account_name) { m.error = t('protocolAccounts.enterCustomerName'); return; }
  if (f.send <= 0) { m.error = t('protocolAccounts.enterValidAmount'); return; }
  if (!confirm(t('protocolAccounts.confirmCashOut', { mobile: m.customer_mobile, send: f.send.toFixed(2), fee: f.fee.toFixed(2), pay: f.customerPay.toFixed(2), receive: f.receive.toFixed(2) }))) return;
  m.loading = true;
  try {
    m.result = await adminApi.cashOutProtocol(m.account.id, {
      customer_mobile: m.customer_mobile.trim(), amount: f.send, account_name: m.account_name.trim() || undefined,
    });
    m.result._summary = { send: f.send, fee: f.fee, receive: f.receive };
    if (m.result?.pending) {
      toast(m.result.message || t('protocolAccounts.cashOutSlowWarn'), 'warning');
    } else {
      toast(t('protocolAccounts.cashOutSubmittedToast', { amount: f.receive.toFixed(2) }), 'success');
    }
    await load();
  } catch (e) { m.error = e.message; }
  finally { m.loading = false; }
}

function openTransfer(a) {
  const rnd = randomFilipinoName();
  transferModal.value = {
    show: true, account: a, loading: false, error: '', result: null,
    receiver_mobile: '', amount: '', receiver_name: rnd, autoName: rnd,
    lastInfo: null, looking: false,
  };
}
async function lookupReceiver() {
  const m = transferModal.value;
  const no = (m.receiver_mobile || '').trim();
  m.lastInfo = null;
  if (no.length < 7) return;
  m.looking = true;
  try {
    const info = await adminApi.lookupReceiver(no);
    if (info) {
      m.lastInfo = info;
      // Prefill the real (callback-resolved) name — only if the operator hasn't
      // typed a custom one (still equal to the auto/random value).
      if (info.account_name && m.receiver_name === m.autoName) {
        // Masked names (带星) get completed into a plausible Filipino name.
        const completed = completeMaskedName(info.account_name);
        m.receiver_name = completed;
        m.autoName = completed;
      }
    }
  } catch { /* best-effort */ }
  finally { m.looking = false; }
}

async function submitTransfer() {
  const m = transferModal.value;
  m.error = '';
  if (!m.receiver_mobile) { m.error = t('protocolAccounts.enterReceiverMobile'); return; }
  if (!m.amount || Number(m.amount) <= 0) { m.error = t('protocolAccounts.invalidAmount'); return; }
  m.loading = true;
  try {
    const r = await adminApi.transferProtocolAccount(m.account.id, {
      receiver_mobile: m.receiver_mobile,
      amount:          Number(m.amount),
      receiver_name:   m.receiver_name || '',
    });
    m.result = r.result ?? r;
    if (r?.pending) {
      toast(r.message || t('protocolAccounts.cashOutSlowWarn'), 'warning');
    } else {
      toast(`${t('protocolAccounts.transferSubmitted')}: ₱${formatMoney(Number(m.amount))} → ${m.receiver_mobile}`, 'success');
    }
    // Refresh the real balance from GPO (updates last_real_balance) so it doesn't
    // stay mismatched with the just-decremented platform balance, then reload.
    try { await adminApi.getProtocolBalance(m.account.id); } catch { /* best-effort */ }
    await load();
  } catch (e) {
    m.error = e.message;
  } finally {
    m.loading = false;
  }
}

function openBatchEdit() {
  batchEdit.value = { show: true, loading: false, error: '', status: '', daily_amount_limit: '', daily_count_limit: '', min_balance: '', max_balance: '', online_hours_limit: '', work_shifts: 'NO_CHANGE', work_days_mode: 'NO_CHANGE', rest_days: [7], min_interval_sec: '', max_interval_sec: '', card_vendor: 'NO_CHANGE' };
}
async function submitBatchEdit() {
  const b = batchEdit.value;
  const fields = {};
  if (b.status) fields.status = b.status;
  if (b.daily_amount_limit !== '') fields.daily_amount_limit = Number(b.daily_amount_limit);
  if (b.daily_count_limit  !== '') fields.daily_count_limit  = Number(b.daily_count_limit);
  if (b.min_balance        !== '') fields.min_balance        = Number(b.min_balance);
  if (b.max_balance        !== '') fields.max_balance        = Number(b.max_balance);
  if (b.online_hours_limit !== '') fields.online_hours_limit = Number(b.online_hours_limit);
  if (b.work_shifts !== 'NO_CHANGE') fields.work_shifts = b.work_shifts;
  if (b.work_days_mode === 'ALL') fields.work_days = '';
  else if (b.work_days_mode === 'CUSTOM') {
    if (!b.rest_days.length) { batchEdit.value.error = t('protocolAccounts.restDaysRequired'); return; }
    fields.work_days = DAY_KEYS.filter(d => !b.rest_days.includes(d));
  }
  if (b.min_interval_sec   !== '') fields.min_interval_sec   = Number(b.min_interval_sec);
  if (b.max_interval_sec   !== '') fields.max_interval_sec   = Number(b.max_interval_sec);
  if (b.card_vendor !== 'NO_CHANGE') {
    fields.card_vendor = b.card_vendor === 'CLEAR' ? '' : b.card_vendor;
  }
  if (!Object.keys(fields).length) { b.error = t('protocolAccounts.fillOneField'); return; }
  b.loading = true; b.error = '';
  try {
    const r = await adminApi.batchUpdateProtocolAccounts(selectedIds.value, fields);
    toast(t('protocolAccounts.updatedN', { n: r.updated }), 'success');
    b.show = false;
    await load();
  } catch (e) {
    b.error = e.message;
  } finally {
    b.loading = false;
  }
}

async function batchLogin() {
  if (!selectedIds.value.length || batchLoggingIn.value) return;
  if (!confirm(t('protocolAccounts.confirmBatchLogin', { n: selectedIds.value.length }))) return;
  batchLoggingIn.value = true;
  try {
    const r = await adminApi.batchLoginProtocolAccounts(selectedIds.value);
    toast(t('protocolAccounts.batchLoginDone', { s: r.succeeded, t: r.total }), r.succeeded === r.total ? 'success' : 'warning');
    const failed = (r.results || []).filter(x => !x.ok);
    if (failed.length) showResult(t('protocolAccounts.batchLoginFailDetail'), failed);
    await load();
  } catch (e) {
    toast(`${t('protocolAccounts.batchLoginFailed')}: ${e.message}`, 'error');
  } finally {
    batchLoggingIn.value = false;
  }
}

async function batchLogout() {
  if (!selectedIds.value.length || batchLoggingOut.value) return;
  if (!confirm(t('protocolAccounts.confirmBatchLogout', { n: selectedIds.value.length }))) return;
  batchLoggingOut.value = true;
  try {
    const r = await adminApi.batchLogoutProtocolAccounts(selectedIds.value);
    toast(t('protocolAccounts.batchLogoutDone', { s: r.succeeded, t: r.total }), r.succeeded === r.total ? 'success' : 'warning');
    await load();
  } catch (e) {
    toast(`${t('protocolAccounts.batchLogoutFailed')}: ${e.message}`, 'error');
  } finally {
    batchLoggingOut.value = false;
  }
}

async function openStats(a) {
  statsModal.value = { show: true, account: a, loading: true, error: '', data: {} };
  try {
    statsModal.value.data = await adminApi.getProtocolStats(a.id);
    statsModal.value.loading = false;
  } catch (e) {
    statsModal.value.loading = false;
    statsModal.value.error = e.message;
  }
}

async function fetchBalance(a) {
  actionLoadingId.value = 'balance-' + a.id;
  try {
    const data = await adminApi.getProtocolBalance(a.id);
    showResult(`${t('protocolAccounts.balanceTitle')} — ${a.mobile_no}`, data);
  } catch (e) { loginError.value = e.message; }
  finally { actionLoadingId.value = null; }
}

async function fetchOrders(a) {
  actionLoadingId.value = 'orders-' + a.id;
  try {
    const data = await adminApi.getProtocolOrders(a.id);
    // Backend now returns { live, saved } — live is the GPO order list, saved = rows persisted.
    showResult(`${t('protocolAccounts.recentOrdersTitle')} — ${a.mobile_no}${data?.saved != null ? t('protocolAccounts.archivedN', { n: data.saved }) : ''}`, data?.live ?? data);
  } catch (e) { loginError.value = e.message; }
  finally { actionLoadingId.value = null; }
}

// ── 订单存档 (对账) ───────────────────────────────────────────────────────────
const ordersArchive = ref({ show: false, account: null, list: [], total: 0, unmatched: 0, duplicate: 0, match: '', page: 1, page_size: 50, loading: false, pulling: false });

function openOrdersArchive(a) {
  Object.assign(ordersArchive.value, { show: true, account: a, list: [], total: 0, unmatched: 0, duplicate: 0, match: '', page: 1 });
  loadOrdersArchive();
}
async function loadOrdersArchive() {
  ordersArchive.value.loading = true;
  try {
    const q = { page: ordersArchive.value.page, page_size: ordersArchive.value.page_size };
    if (ordersArchive.value.match) q.match = ordersArchive.value.match;
    const d = await adminApi.getStoredOrders(ordersArchive.value.account.id, q);
    ordersArchive.value.list = d.list || [];
    ordersArchive.value.total = d.total || 0;
    ordersArchive.value.unmatched = d.unmatched || 0;
    ordersArchive.value.duplicate = d.duplicate || 0;
  } catch (e) { toast(e.message, 'error'); }
  finally { ordersArchive.value.loading = false; }
}
function reloadArchive() {
  ordersArchive.value.page = 1;
  loadOrdersArchive();
}
function changeArchivePage(delta) {
  ordersArchive.value.page = Math.max(1, ordersArchive.value.page + delta);
  loadOrdersArchive();
}
async function pullOrdersNow() {
  ordersArchive.value.pulling = true;
  try {
    const r = await adminApi.getProtocolOrders(ordersArchive.value.account.id);
    toast(t('protocolAccounts.fetchedArchivedN', { n: r?.saved ?? 0 }), 'success');
    ordersArchive.value.page = 1;
    await loadOrdersArchive();
  } catch (e) { toast(e.message, 'error'); }
  finally { ordersArchive.value.pulling = false; }
}

async function logoutAccount(a) {
  if (!confirm(t('protocolAccounts.confirmLogout', { m: a.mobile_no }))) return;
  actionLoadingId.value = 'logout-' + a.id;
  try {
    await adminApi.logoutProtocolAccount(a.id);
    toast(t('protocolAccounts.loggedOutM', { m: a.mobile_no }), 'success');
    await load();
  } catch (e) { loginError.value = e.message; }
  finally { actionLoadingId.value = null; }
}

async function copyLoginError() {
  if (await copyToClipboard(loginError.value)) toast(t('protocolAccounts.copied'), 'success');
  else toast(t('protocolAccounts.copyFailed'), 'warning');
}

async function loginAccount(a) {
  if (loginLoadingId.value) return;
  loginLoadingId.value = a.id;
  loginError.value = null;
  try {
    const result = await adminApi.loginProtocolAccount(a.id);
    if (result.needs_otp) {
      otpModal.value = { show: true, account: a, code: '', loading: false, error: '', gpoBody: result.gpo_body ?? null, gpoCode: result.gpo_code ?? null };
      toast(t('protocolAccounts.otpSent'), 'info');
    } else {
      toast(`Login OK — session at ${result.session_at ? fmtTime(result.session_at) : 'now'}`, 'success');
      await load();
    }
  } catch (e) {
    loginError.value = e.message;
  } finally {
    loginLoadingId.value = null;
  }
}

async function submitOtp() {
  if (!otpModal.value.code.trim()) { otpModal.value.error = t('protocolAccounts.enterCode'); return; }
  otpModal.value.loading = true;
  otpModal.value.error = '';
  try {
    const result = await adminApi.verifyProtocolOtp(otpModal.value.account.id, otpModal.value.code.trim());
    toast(`${t('protocolAccounts.verifiedLoggedIn')} — session at ${result.session_at ? fmtTime(result.session_at) : 'now'}`, 'success');
    otpModal.value.show = false;
    await load();
  } catch (e) {
    otpModal.value.error = e.message;
  } finally {
    otpModal.value.loading = false;
  }
}

async function syncFromGpo(a) {
  if (syncGpoLoadingId.value) return;
  syncGpoLoadingId.value = a.id;
  try {
    const result = await adminApi.syncProtocolFromGpo(a.id);
    const parts = [result.region && `region: ${result.region}`, result.has_mpin && 'MPIN: ✓'].filter(Boolean);
    toast(`${t('protocolAccounts.syncOk')} — ${parts.join('，') || t('protocolAccounts.noChange')}`, 'success');
    await load();
  } catch (e) {
    toast(`${t('protocolAccounts.syncFailed')}: ${e.message}`, 'error');
  } finally {
    syncGpoLoadingId.value = null;
  }
}

async function clearSession(a) {
  if (!confirm(t('protocolAccounts.clearSessionConfirm', { mobile: a.mobile_no }))) return;
  try { await adminApi.clearProtocolSession(a.id); toast(t('protocolAccounts.sessionCleared'), 'success'); await load(); }
  catch (e) { toast(e.message, 'error'); }
}

async function toggleStatus(a) {
  const newStatus = a.status === 'active' ? 'inactive' : 'active';
  try {
    await adminApi.updateProtocolAccount(a.id, { status: newStatus });
    a.status = newStatus;
    toast(newStatus === 'active' ? t('protocolAccounts.enabled') : t('protocolAccounts.disabled'), 'success');
  } catch (e) { toast(e.message, 'error'); }
}

// 代付开关:关掉后该账号不再接派单(手动内充时用),与 status 独立。
async function togglePayout(a) {
  const next = a.payout_enabled != 0 ? 0 : 1;
  try {
    await adminApi.updateProtocolAccount(a.id, { payout_enabled: next });
    a.payout_enabled = next;
    toast(next ? t('protocolAccounts.payoutOn') : t('protocolAccounts.payoutOff'), 'success');
  } catch (e) { toast(e.message, 'error'); }
}

// 代收开关:关掉后该账号不再被 GPO 代收分配选中,与代付开关/status 独立。
async function toggleDeposit(a) {
  const next = a.deposit_enabled != 0 ? 0 : 1;
  try {
    await adminApi.updateProtocolAccount(a.id, { deposit_enabled: next });
    a.deposit_enabled = next;
    toast(next ? t('protocolAccounts.depositOn') : t('protocolAccounts.depositOff'), 'success');
  } catch (e) { toast(e.message, 'error'); }
}

async function remove(a) {
  if (!confirm(t('protocolAccounts.deleteConfirm', { mobile: a.mobile_no }))) return;
  try { await adminApi.deleteProtocolAccount(a.id); toast(t('protocolAccounts.deleted'), 'success'); await load(); }
  catch (e) { toast(e.message, 'error'); }
}

async function loadProviders() {
  try {
    const res = await adminApi.getProviders({ page_size: 1000 });
    providers.value = res.list || [];
  } catch (e) {
    console.error('Failed to load card providers:', e);
  }
}

onMounted(() => { load(); loadProxies(); loadProviders(); });
</script>

<style>
.th-sort { cursor: pointer; user-select: none; white-space: nowrap; }
.th-sort:hover { color: #2563eb; }
/* 班次复选:三段时段,最多勾2个 */
.shift-checks { display: flex; gap: 6px; margin: 4px 0; }
.shift-check {
  display: flex; align-items: center; gap: 4px; padding: 3px 10px;
  border: 1px solid #e2e8f0; border-radius: 8px; font-size: 12px;
  font-family: monospace; cursor: pointer; user-select: none;
}
.shift-check.on { background: #ede9fe; border-color: #c4b5fd; color: #6d28d9; font-weight: 600; }
.shift-check.rest.on { background: #fee2e2; border-color: #fca5a5; color: #dc2626; }
/* 代理编号小圆片:颜色随在线状态,点击看详情 */
.proxy-chip {
  display: inline-block; padding: 1px 8px; border: 1px solid;
  border-radius: 10px; font-size: 11px; font-weight: 700;
  font-family: monospace; cursor: pointer; user-select: none;
}
.proxy-chip:hover { background: #f8fafc; }
/* 合并列表头里的分字段排序小按钮:点哪个按哪个字段排 */
.th-sub-sort {
  display: inline-block; margin-left: 3px; padding: 0 5px;
  border: 1px solid #e2e8f0; border-radius: 8px;
  font-size: 10px; font-weight: 500; color: #64748b;
  cursor: pointer; user-select: none; white-space: nowrap; line-height: 16px;
}
.th-sub-sort:hover { color: #2563eb; border-color: #93c5fd; background: #eff6ff; }
.pf-section { font-size: 12px; font-weight: 700; color: #64748b; margin: 14px 0 6px; text-transform: uppercase; letter-spacing: .04em; }
.pf-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 8px 18px; font-size: 13px; }
.pf-grid > div { display: flex; justify-content: space-between; gap: 10px; border-bottom: 1px dashed #eef2f7; padding-bottom: 4px; }
.pf-grid > div > span { color: #94a3b8; white-space: nowrap; }
.pf-grid > div > b { text-align: right; word-break: break-all; }
.sort-ind { color: #2563eb; font-size: 11px; }
.export-btn {
  background: #16a34a;
  border-color: #15803d;
  color: #fff;
}
.export-btn:hover {
  background: #15803d;
}
.tag-list {
  display: flex;
  flex-wrap: wrap;
  gap: 4px;
  max-width: 180px;
}
.mobile-tag-list {
  display: flex;
  flex-wrap: wrap;
  gap: 3px;
  max-width: 170px;
  margin-top: 4px;
  font-family: system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
}
.acct-tag {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  max-width: 140px;
  padding: 2px 7px;
  border: 1px solid #bfdbfe;
  border-radius: 5px;
  background: #eff6ff;
  color: #1d4ed8;
  font-size: 11px;
  font-weight: 600;
  line-height: 1.4;
  word-break: break-all;
}
.acct-tag.compact {
  max-width: 120px;
  padding: 1px 5px;
  font-size: 10px;
  font-weight: 600;
}
.acct-tag.editable button {
  border: 0;
  background: transparent;
  color: #1d4ed8;
  cursor: pointer;
  padding: 0 1px;
  font-weight: 700;
}
.tag-editor {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  min-height: 38px;
  padding: 6px;
  border: 1px solid #cbd5e1;
  border-radius: 6px;
  background: #fff;
}
.tag-editor input {
  flex: 1 1 130px;
  min-width: 120px;
  border: 0;
  padding: 2px;
  outline: none;
}
.tag-suggestions {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  margin-top: 6px;
}
.tag-suggestions button {
  border: 1px solid #e2e8f0;
  border-radius: 5px;
  background: #f8fafc;
  color: #475569;
  padding: 3px 8px;
  font-size: 11px;
  cursor: pointer;
}
.tag-suggestions button:hover {
  border-color: #93c5fd;
  background: #eff6ff;
  color: #1d4ed8;
}
.account-note {
  max-width: 260px;
  color: #475569;
  font-size: 12px;
  white-space: pre-wrap;
  word-break: break-word;
}
.toggle-wrap { display: inline-flex; align-items: center; cursor: pointer; }
.toggle-track {
  position: relative;
  width: 42px;
  height: 24px;
  background: #cbd5e1;
  border-radius: 12px;
  transition: background 0.2s;
}
.toggle-track.on { background: #16a34a; }
.toggle-thumb {
  position: absolute;
  top: 3px;
  left: 3px;
  width: 18px;
  height: 18px;
  background: #fff;
  border-radius: 50%;
  box-shadow: 0 1px 3px rgba(0,0,0,.25);
  transition: transform 0.2s;
}
.toggle-track.on .toggle-thumb { transform: translateX(18px); }

.icon-btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 28px;
  height: 28px;
  border: 1px solid #e2e8f0;
  border-radius: 6px;
  background: #f8fafc;
  color: #475569;
  cursor: pointer;
  transition: background 0.15s, color 0.15s, border-color 0.15s;
  padding: 0;
}
.icon-btn:hover:not(:disabled) { background: #e2e8f0; color: #1e293b; border-color: #cbd5e1; }
.icon-btn:disabled { opacity: 0.4; cursor: default; }
@keyframes spin { to { transform: rotate(360deg); } }
.spin { animation: spin 0.9s linear infinite; }

/* Not scoped — dropdown is Teleport'd to body */
.dropdown-menu {
  background: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  box-shadow: 0 8px 24px rgba(0,0,0,.13);
  min-width: 160px;
  padding: 4px 0;
}
.dropdown-item {
  padding: 8px 16px;
  font-size: 13px;
  cursor: pointer;
  white-space: nowrap;
  color: #374151;
}
.dropdown-item:hover { background: #f1f5f9; }
.dropdown-item.danger { color: #dc2626; }
.dropdown-sep { height: 1px; background: #e2e8f0; margin: 3px 0; }
</style>
