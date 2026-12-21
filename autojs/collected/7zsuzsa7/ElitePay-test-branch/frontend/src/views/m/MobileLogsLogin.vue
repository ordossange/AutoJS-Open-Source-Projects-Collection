<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mLogsLogin.back') }}</button>
      <span class="m-top__title">{{ $t('mLogsLogin.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <main class="m-body">
      <!-- 筛选 -->
      <section class="card">
        <div class="filters">
          <input
            v-model="kw"
            class="inp"
            :placeholder="$t('mLogsLogin.phSearch')"
            @keyup.enter="applyFilters"
          />
          <select v-model="fType" class="inp" @change="applyFilters">
            <option value="">{{ $t('mLogsLogin.typeAll') }}</option>
            <option value="admin">{{ $t('mLogsLogin.roleAdmin') }}</option>
            <option value="merchant">{{ $t('mLogsLogin.roleMerchant') }}</option>
          </select>
          <select v-model="fSuccess" class="inp" @change="applyFilters">
            <option value="">{{ $t('mLogsLogin.resultAll') }}</option>
            <option value="true">{{ $t('common.success') }}</option>
            <option value="false">{{ $t('common.failed') }}</option>
          </select>
          <div class="row2">
            <input v-model="dateFrom" type="date" class="inp" @change="applyFilters" />
            <input v-model="dateTo" type="date" class="inp" @change="applyFilters" />
          </div>
          <select v-model.number="pageSize" class="inp" @change="applyFilters">
            <option :value="20">{{ $t('mLogsLogin.perPageN', { n: 20 }) }}</option>
            <option :value="50">{{ $t('mLogsLogin.perPageN', { n: 50 }) }}</option>
            <option :value="100">{{ $t('mLogsLogin.perPageN', { n: 100 }) }}</option>
          </select>
          <button class="btn btn--primary" @click="applyFilters">{{ $t('mLogsLogin.query') }}</button>
        </div>
      </section>

      <!-- 列表 -->
      <p v-if="listErr" class="err">{{ listErr }}</p>
      <p v-if="listLoading && !logs.length" class="muted">{{ $t('common.loading') }}</p>
      <p v-else-if="!logs.length" class="muted">{{ $t('common.noData') }}</p>

      <section v-for="l in logs" :key="l.id" class="card item">
        <div class="item__top">
          <span class="item__user">{{ l.username || '-' }}</span>
          <span class="chip" :class="l.success ? 'chip--ok' : 'chip--danger'">
            {{ l.success ? $t('common.success') : $t('common.failed') }}
          </span>
        </div>
        <div class="item__row">
          <span class="lbl">{{ $t('mLogsLogin.type') }}</span>
          <span class="val"><span class="chip">{{ typeLabel(l.type) }}</span></span>
        </div>
        <div class="item__row">
          <span class="lbl">IP</span><span class="val">{{ l.ip || '-' }}</span>
        </div>
        <div class="item__row">
          <span class="lbl">{{ $t('common.time') }}</span><span class="val">{{ fmt(l.created_at) }}</span>
        </div>
        <div v-if="!l.success && l.fail_reason" class="item__row">
          <span class="lbl">{{ $t('mLogsLogin.failReason') }}</span>
          <span class="val val--danger">{{ l.fail_reason }}</span>
        </div>
      </section>

      <button
        v-if="logs.length && logs.length < total"
        class="btn btn--outline btn--block"
        :disabled="listLoading"
        @click="loadMore"
      >
        {{ listLoading ? $t('common.loading') : $t('mLogsLogin.loadMoreN', { shown: logs.length, total }) }}
      </button>
    </main>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

function typeLabel(type) {
  if (type === 'admin') return t('mLogsLogin.roleAdmin');
  if (type === 'merchant') return t('mLogsLogin.roleMerchant');
  return type || '-';
}
function fmt(t) {
  if (!t) return '-';
  const d = new Date(t);
  if (isNaN(d.getTime())) return String(t);
  const p = (n) => String(n).padStart(2, '0');
  return `${p(d.getMonth() + 1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

const logs = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(20);
const kw = ref('');
const fType = ref('');
const fSuccess = ref('');
const dateFrom = ref('');
const dateTo = ref('');
const listLoading = ref(false);
const listErr = ref('');

async function fetchList(reset) {
  if (reset) { page.value = 1; logs.value = []; total.value = 0; }
  listLoading.value = true; listErr.value = '';
  try {
    const q = { page: page.value, page_size: pageSize.value };
    if (fType.value) q.type = fType.value;
    if (fSuccess.value !== '') q.success = fSuccess.value;
    if (kw.value.trim()) q.keyword = kw.value.trim();
    if (dateFrom.value) q.date_from = new Date(dateFrom.value + 'T00:00:00').toISOString();
    if (dateTo.value) q.date_to = new Date(dateTo.value + 'T23:59:59').toISOString();
    const r = await adminApi.getLoginLogs(q);
    const list = r?.list || [];
    logs.value = reset ? list : logs.value.concat(list);
    total.value = r?.total ?? logs.value.length;
  } catch (e) {
    listErr.value = e.message || t('mLogsLogin.loadFailed');
  } finally {
    listLoading.value = false;
  }
}
function applyFilters() { fetchList(true); }
function loadMore() { page.value += 1; fetchList(false); }

onMounted(() => { fetchList(true); });
</script>

<style scoped>
.m-page { min-height: 100vh; min-height: 100dvh; display: flex; flex-direction: column; background: #f4f7f6; }
.m-top { display: flex; align-items: center; height: 50px; padding: 0 12px; background: #0f766e; color: #fff; }
.m-top__back { border: none; background: transparent; color: #fff; font-size: 15px; cursor: pointer; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 48px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }

.filters { display: flex; flex-direction: column; gap: 10px; }
.row2 { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; }
.inp { height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; background: #fff; box-sizing: border-box; width: 100%; }
.inp:focus { outline: none; border-color: #0f766e; }

.btn { height: 44px; border-radius: 10px; font-size: 15px; cursor: pointer; border: none; }
.btn--primary { background: #0f766e; color: #fff; }
.btn--outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; }
.btn--block { width: 100%; }
.btn:disabled { opacity: .6; }

.item__top { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; gap: 8px; }
.item__user { font-size: 15px; font-weight: 600; color: #134e4a; word-break: break-all; }
.item__row { display: flex; justify-content: space-between; gap: 12px; padding: 3px 0; }
.lbl { font-size: 13px; color: #5a6478; flex-shrink: 0; }
.val { font-size: 13px; color: #134e4a; text-align: right; word-break: break-all; }
.val--danger { color: #e64340; }

.chip { display: inline-block; border-radius: 999px; background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; }
.chip--ok { background: #e6f7f0; color: #0e8a63; }
.chip--danger { background: #fdeaea; color: #e64340; }

.muted { color: #8a93a6; font-size: 14px; text-align: center; padding: 10px 0; }
.err { color: #e64340; font-size: 13px; margin: 6px 0; }
</style>
