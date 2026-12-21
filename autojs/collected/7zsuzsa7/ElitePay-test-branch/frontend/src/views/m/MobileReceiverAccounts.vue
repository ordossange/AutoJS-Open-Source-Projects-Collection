<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mReceiverAccounts.back') }}</button>
      <span class="m-top__title">{{ $t('mReceiverAccounts.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Summary -->
      <div class="card summary">
        <div class="summary__item">
          <div class="summary__num">{{ total }}</div>
          <div class="summary__label">{{ $t('mReceiverAccounts.total') }}</div>
        </div>
        <div class="summary__item">
          <div class="summary__num ok">{{ activeCount }}</div>
          <div class="summary__label">{{ $t('mReceiverAccounts.enabled') }}</div>
        </div>
        <div class="summary__item">
          <div class="summary__num danger">{{ disabledCount }}</div>
          <div class="summary__label">{{ $t('mReceiverAccounts.disabled') }}</div>
        </div>
        <div class="summary__item">
          <div class="summary__num warn">{{ noRegionCount }}</div>
          <div class="summary__label">{{ $t('mReceiverAccounts.noRegion') }}</div>
        </div>
      </div>

      <!-- Filters -->
      <div class="card">
        <div class="field">
          <input
            class="inp"
            v-model="keyword"
            :placeholder="$t('mReceiverAccounts.searchPlaceholder')"
            @keyup.enter="applyFilters"
          />
        </div>
        <div class="row">
          <select class="inp" v-model="region" @change="applyFilters">
            <option value="">{{ $t('mReceiverAccounts.allRegion') }}</option>
            <option v-for="r in regionOptions" :key="r" :value="r">{{ r }}</option>
          </select>
          <select class="inp" v-model="status" @change="applyFilters">
            <option value="">{{ $t('common.allStatus') }}</option>
            <option value="active">{{ $t('mReceiverAccounts.enabled') }}</option>
            <option value="disabled">{{ $t('mReceiverAccounts.disabled') }}</option>
          </select>
        </div>
        <div class="row">
          <button class="btn btn--primary" @click="applyFilters">{{ $t('mReceiverAccounts.query') }}</button>
          <button class="btn btn--outline" @click="resetFilters">{{ $t('common.reset') }}</button>
        </div>
      </div>

      <!-- States -->
      <div v-if="loading && list.length === 0" class="muted center">{{ $t('common.loading') }}</div>
      <div v-if="error" class="errline">{{ error }}</div>
      <div v-if="!loading && !error && list.length === 0" class="muted center">{{ $t('common.noData') }}</div>

      <!-- List -->
      <div v-for="item in list" :key="item.id" class="card acct">
        <div class="acct__head">
          <div class="acct__title">{{ item.account_name || $t('mReceiverAccounts.unnamed') }}</div>
          <span class="chip" :class="statusClass(item.status)">{{ statusLabel(item.status) }}</span>
        </div>
        <div class="acct__no">{{ fmtMobile(item.account_no) }}</div>

        <div class="acct__meta">
          <span class="chip" v-if="item.region">{{ item.region }}</span>
          <span class="chip warn" v-else>{{ $t('mReceiverAccounts.noRegion') }}</span>
          <span class="kv" v-if="item.last_gpo_code">GPO: {{ item.last_gpo_code }}</span>
        </div>

        <div class="acct__rows">
          <div class="kvrow"><span class="k">{{ $t('mReceiverAccounts.lastPayout') }}</span><span class="v">{{ fmtDate(item.last_payout_at) }}</span></div>
          <div class="kvrow" v-if="item.last_payout_task_id"><span class="k">{{ $t('mReceiverAccounts.taskId') }}</span><span class="v">{{ item.last_payout_task_id }}</span></div>
          <div class="kvrow"><span class="k">{{ $t('mReceiverAccounts.firstSeen') }}</span><span class="v">{{ fmtDate(item.first_seen_at) }}</span></div>
        </div>

        <div class="acct__actions">
          <button class="btn btn--outline sm" @click="onSetRegion(item)">{{ $t('mReceiverAccounts.setRegion') }}</button>
          <button
            v-if="item.status === 'active'"
            class="btn btn--danger sm"
            @click="onSetStatus(item, 'disabled')"
          >{{ $t('mReceiverAccounts.disable') }}</button>
          <button
            v-else
            class="btn btn--primary sm"
            @click="onSetStatus(item, 'active')"
          >{{ $t('mReceiverAccounts.enable') }}</button>
        </div>
      </div>

      <!-- Load more -->
      <button
        v-if="!loading && list.length > 0 && list.length < total"
        class="btn btn--outline loadmore"
        @click="loadMore"
      >{{ $t('mReceiverAccounts.loadMore', { cur: list.length, total: total }) }}</button>
      <div v-if="loading && list.length > 0" class="muted center">{{ $t('common.loading') }}</div>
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

const list = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = 20;
function fmtMobile(mobile) {
  if (!mobile) return '—';
  let str = String(mobile).trim().replace(/\s+/g, '');
  if (str.startsWith('+63')) str = str.slice(3);
  else if (str.startsWith('63') && str.length === 12) str = str.slice(2);
  else if (str.startsWith('0')) str = str.slice(1);
  return str;
}

const loading = ref(false);
const error = ref('');

const keyword = ref('');
const region = ref('');
const status = ref('');
const regionOptions = ref([]);

const activeCount = computed(() => list.value.filter(i => i.status === 'active').length);
const disabledCount = computed(() => list.value.filter(i => i.status === 'disabled').length);
const noRegionCount = computed(() => list.value.filter(i => !i.region).length);

function statusLabel(s) {
  if (s === 'active') return t('mReceiverAccounts.enabled');
  if (s === 'disabled') return t('mReceiverAccounts.disabled');
  return s || t('mReceiverAccounts.unknown');
}
function statusClass(s) {
  if (s === 'active') return 'success';
  if (s === 'disabled') return 'danger';
  return 'warn';
}
function fmtDate(s) {
  if (!s) return '—';
  const d = new Date(s);
  if (isNaN(d.getTime())) return '—';
  const pad = n => String(n).padStart(2, '0');
  return `${pad(d.getMonth() + 1)}-${pad(d.getDate())} ${pad(d.getHours())}:${pad(d.getMinutes())}`;
}

async function fetchList(reset = false) {
  if (reset) {
    page.value = 1;
    list.value = [];
  }
  loading.value = true;
  error.value = '';
  try {
    const res = await adminApi.receiverAccounts({
      region: region.value,
      status: status.value,
      keyword: keyword.value,
      page: page.value,
      page_size: pageSize,
    });
    const rows = (res && res.list) || [];
    if (reset) list.value = rows;
    else list.value = list.value.concat(rows);
    total.value = (res && res.total) || 0;
    regionOptions.value = [...new Set((res && res.regions) || [])].filter(Boolean).sort();
  } catch (e) {
    error.value = e?.message || t('mReceiverAccounts.loadFailed');
  } finally {
    loading.value = false;
  }
}

function applyFilters() {
  fetchList(true);
}
function resetFilters() {
  keyword.value = '';
  region.value = '';
  status.value = '';
  fetchList(true);
}
function loadMore() {
  page.value += 1;
  fetchList(false);
}

async function onSetRegion(item) {
  const hint = regionOptions.value.length ? t('mReceiverAccounts.regionAvailable', { list: regionOptions.value.join(', ') }) : t('mReceiverAccounts.noRegionAvailable');
  const next = window.prompt(`${t('mReceiverAccounts.setRegion')}\n${hint}`, item.region || regionOptions.value[0] || '');
  if (next === null) return;
  const trimmed = next.trim();
  if (!trimmed) return alert(t('mReceiverAccounts.regionEmpty'));
  if (regionOptions.value.length && !regionOptions.value.includes(trimmed)) return alert(t('mReceiverAccounts.regionMustMatch'));
  if (!window.confirm(t('mReceiverAccounts.confirmSetRegion', { no: item.account_no, region: trimmed }))) return;
  try {
    await adminApi.setReceiverRegion(item.id, trimmed);
    await fetchList(true);
  } catch (e) {
    alert(e?.message || t('mReceiverAccounts.setFailed'));
  }
}

async function onSetStatus(item, nextStatus) {
  const label = nextStatus === 'active' ? t('mReceiverAccounts.enable') : t('mReceiverAccounts.disable');
  if (!window.confirm(t('mReceiverAccounts.confirmSetStatus', { action: label, no: item.account_no }))) return;
  try {
    await adminApi.setReceiverStatus(item.id, nextStatus);
    await fetchList(true);
  } catch (e) {
    alert(e?.message || t('mReceiverAccounts.actionFailed'));
  }
}

onMounted(() => fetchList(true));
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
  background: #0f766e;
  color: #fff;
  height: 50px;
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
.m-top__spacer { width: 56px; }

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

.summary {
  display: flex;
  justify-content: space-between;
  text-align: center;
}
.summary__item { flex: 1; }
.summary__num {
  font-size: 20px;
  font-weight: 700;
  color: #134e4a;
}
.summary__num.ok { color: #0e8a63; }
.summary__num.danger { color: #e64340; }
.summary__num.warn { color: #d98300; }
.summary__label {
  font-size: 12px;
  color: #8a93a6;
  margin-top: 2px;
}

.field { margin-bottom: 10px; }
.row {
  display: flex;
  gap: 10px;
  margin-bottom: 10px;
}
.row:last-child { margin-bottom: 0; }
.row .inp, .row .btn { flex: 1; }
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

.btn {
  height: 44px;
  border-radius: 10px;
  font-size: 15px;
  border: 1px solid transparent;
  background: #fff;
}
.btn--primary {
  background: #0f766e;
  color: #fff;
}
.btn--outline {
  border-color: #0f766e;
  color: #0f766e;
  background: #fff;
}
.btn--danger {
  background: #e64340;
  color: #fff;
}
.btn.sm {
  height: 36px;
  padding: 0 14px;
  font-size: 13px;
}
.loadmore {
  width: 100%;
  margin-top: 4px;
}

.muted { color: #8a93a6; font-size: 14px; }
.center { text-align: center; padding: 16px 0; }
.errline {
  color: #e64340;
  font-size: 14px;
  padding: 10px 0;
  text-align: center;
}

.acct__head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 8px;
}
.acct__title {
  font-size: 16px;
  font-weight: 600;
  color: #134e4a;
}
.acct__no {
  font-size: 14px;
  color: #5a6478;
  margin-top: 2px;
  word-break: break-all;
}
.acct__meta {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 8px;
  margin-top: 8px;
}
.acct__rows { margin-top: 10px; }
.kvrow {
  display: flex;
  justify-content: space-between;
  font-size: 13px;
  padding: 3px 0;
}
.kvrow .k { color: #8a93a6; }
.kvrow .v { color: #5a6478; word-break: break-all; text-align: right; }
.kv { font-size: 12px; color: #5a6478; }

.acct__actions {
  display: flex;
  gap: 10px;
  margin-top: 12px;
}

.chip {
  display: inline-block;
  border-radius: 999px;
  background: #e6f3f1;
  color: #0f766e;
  font-size: 12px;
  padding: 2px 8px;
}
.chip.success { background: #e6f7f0; color: #0e8a63; }
.chip.danger { background: #fdeaea; color: #e64340; }
.chip.warn { background: #fff4e5; color: #d98300; }
</style>
