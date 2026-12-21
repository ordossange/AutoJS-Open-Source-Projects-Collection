<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mLogsTasks.back') }}</button>
      <span class="m-top__title">{{ $t('mLogsTasks.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <main class="m-body">
      <!-- Filters -->
      <section class="card">
        <label class="lbl">{{ $t('mLogsTasks.taskIdLabel') }}</label>
        <input class="inp mb" v-model="f.task_id" :placeholder="$t('mLogsTasks.phTaskId')" @keyup.enter="reload" />
        <label class="lbl">{{ $t('mLogsTasks.action') }}</label>
        <input class="inp mb" v-model="f.action" :placeholder="$t('mLogsTasks.phAction')" @keyup.enter="reload" />
        <div class="row gap">
          <div class="half">
            <label class="lbl">{{ $t('mLogsTasks.actor') }}</label>
            <select class="inp" v-model="f.actor_type">
              <option value="">{{ $t('common.all') }}</option>
              <option v-for="a in ACTOR_TYPES" :key="a" :value="a">{{ actorText(a) }}</option>
            </select>
          </div>
          <div class="half">
            <label class="lbl">{{ $t('mLogsTasks.perPage') }}</label>
            <select class="inp" v-model.number="pageSize" @change="reload">
              <option :value="20">20</option>
              <option :value="50">50</option>
              <option :value="100">100</option>
            </select>
          </div>
        </div>
        <div class="row gap">
          <div class="half">
            <label class="lbl">{{ $t('mLogsTasks.dateFrom') }}</label>
            <input class="inp" type="date" v-model="f.date_from" />
          </div>
          <div class="half">
            <label class="lbl">{{ $t('mLogsTasks.dateTo') }}</label>
            <input class="inp" type="date" v-model="f.date_to" />
          </div>
        </div>
        <div class="row gap mt">
          <button class="btn-primary half" @click="reload">{{ $t('mLogsTasks.query') }}</button>
          <button class="btn-outline half" @click="resetFilters">{{ $t('common.reset') }}</button>
        </div>
      </section>

      <!-- List -->
      <p v-if="loading" class="muted">{{ $t('common.loading') }}</p>
      <p v-else-if="listErr" class="err">{{ listErr }}</p>
      <p v-else-if="!items.length" class="muted">{{ $t('common.noData') }}</p>

      <section v-for="(l, i) in items" :key="l.id || i" class="card item">
        <div class="item-head">
          <span class="no">{{ l.action || '-' }}</span>
          <span class="chip" :class="chipClass(l.action)">{{ actionKind(l.action) }}</span>
        </div>
        <div class="item-row"><span class="k">{{ $t('mLogsTasks.actor') }}</span><span class="v">{{ actorText(l.actor_type) }}</span></div>
        <div class="item-row" v-if="l.task_no"><span class="k">{{ $t('mLogsTasks.taskNo') }}</span><span class="v">{{ l.task_no }}</span></div>
        <div class="item-row" v-if="l.task_id"><span class="k">{{ $t('mLogsTasks.taskId') }}</span><span class="v">{{ l.task_id }}</span></div>
        <div class="item-row" v-if="l.payout_account_no"><span class="k">{{ $t('mLogsTasks.payoutAccount') }}</span><span class="v">{{ l.payout_account_no }}</span></div>
        <div class="item-row" v-if="l.message"><span class="k">{{ $t('mLogsTasks.message') }}</span><span class="v msg">{{ l.message }}</span></div>
        <div class="item-row"><span class="k">{{ $t('common.time') }}</span><span class="v">{{ l.created_at }}</span></div>
      </section>

      <button v-if="!loading && items.length < total" class="btn-outline full" :disabled="loadingMore" @click="loadMore">
        {{ loadingMore ? $t('common.loading') : $t('mLogsTasks.loadMore') }}
      </button>
      <p v-if="!loading && items.length" class="muted small">{{ $t('mLogsTasks.summary', { total, shown: items.length }) }}</p>
    </main>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const ACTOR_TYPES = ['system', 'admin', 'device', 'merchant'];
const ACTOR_TEXT = computed(() => ({ system: t('mLogsTasks.actorSystem'), admin: t('mLogsTasks.actorAdmin'), device: t('mLogsTasks.actorDevice'), merchant: t('mLogsTasks.actorMerchant') }));
function actorText(a) { return ACTOR_TEXT.value[a] || a || '-'; }

function actionKind(a) {
  const s = String(a || '').toLowerCase();
  if (/success|complete/.test(s)) return t('mLogsTasks.kindSuccess');
  if (/fail|cancel|error/.test(s)) return t('mLogsTasks.kindFailed');
  if (/force/.test(s)) return t('mLogsTasks.kindForce');
  return t('mLogsTasks.kindRecord');
}
function chipClass(a) {
  const s = String(a || '').toLowerCase();
  if (/success|complete/.test(s)) return 'chip--ok';
  if (/fail|cancel|error/.test(s)) return 'chip--bad';
  if (/force/.test(s)) return 'chip--warn';
  return '';
}

const items = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(50);
const loading = ref(false);
const loadingMore = ref(false);
const listErr = ref('');

const f = reactive({ task_id: '', action: '', actor_type: '', date_from: '', date_to: '' });

async function fetchList(reset) {
  listErr.value = '';
  if (reset) { loading.value = true; page.value = 1; }
  else loadingMore.value = true;
  try {
    const q = { page: page.value, page_size: pageSize.value };
    if (f.task_id.trim()) q.task_id = f.task_id.trim();
    if (f.action.trim()) q.action = f.action.trim();
    if (f.actor_type) q.actor_type = f.actor_type;
    if (f.date_from) q.date_from = f.date_from;
    if (f.date_to) q.date_to = f.date_to;
    const res = await adminApi.getTaskLogs(q);
    const list = res.list || [];
    items.value = reset ? list : items.value.concat(list);
    total.value = res.total ?? items.value.length;
  } catch (e) {
    listErr.value = e.message || t('mLogsTasks.loadFailed');
  } finally {
    loading.value = false;
    loadingMore.value = false;
  }
}
function reload() { fetchList(true); }
function loadMore() { page.value += 1; fetchList(false); }
function resetFilters() {
  f.task_id = ''; f.action = ''; f.actor_type = ''; f.date_from = ''; f.date_to = '';
  reload();
}

onMounted(() => { reload(); });
</script>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; background: #0f766e; color: #fff; padding: 0 12px; height: 50px; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 48px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }
.row { display: flex; }
.row.gap { gap: 8px; }
.mt { margin-top: 10px; }
.full { width: 100%; margin-top: 8px; }
.half { flex: 1; min-width: 0; }

.inp { width: 100%; height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; box-sizing: border-box; background: #fff; }
.inp:focus { outline: none; border-color: #0f766e; }
.mb { margin-bottom: 10px; }
.lbl { display: block; font-size: 13px; color: #5a6478; margin-bottom: 4px; }

.btn-primary { background: #0f766e; color: #fff; border: none; border-radius: 10px; height: 44px; font-size: 15px; }
.btn-outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; border-radius: 10px; height: 44px; font-size: 15px; }
button:disabled { opacity: .6; }

.muted { color: #8a93a6; text-align: center; padding: 16px 0; }
.muted.small { font-size: 12px; padding: 8px 0; }
.err { color: #e64340; font-size: 13px; margin: 6px 0; text-align: center; }

.item-head { display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px; gap: 8px; }
.no { font-weight: 600; color: #134e4a; font-size: 14px; word-break: break-all; }
.item-row { display: flex; justify-content: space-between; font-size: 13px; padding: 3px 0; }
.item-row .k { color: #5a6478; flex-shrink: 0; }
.item-row .v { color: #134e4a; text-align: right; max-width: 70%; word-break: break-all; }
.item-row .v.msg { white-space: pre-wrap; }

.chip { border-radius: 999px; background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; flex-shrink: 0; }
.chip--ok { background: #e6f7f0; color: #0e8a63; }
.chip--bad { background: #fdeaea; color: #e64340; }
.chip--warn { background: #fff4e5; color: #d98300; }
</style>
