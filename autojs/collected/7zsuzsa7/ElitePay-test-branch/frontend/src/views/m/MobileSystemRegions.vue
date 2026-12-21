<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mSystemRegions.back') }}</button>
      <span class="m-top__title">{{ $t('mSystemRegions.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <div class="toolbar">
        <button class="btn btn--primary" :disabled="loading" @click="load">
          {{ loading ? $t('common.loading') : $t('common.refresh') }}
        </button>
      </div>

      <p v-if="error" class="err">{{ error }}</p>
      <p v-if="loading && !data" class="muted">{{ $t('common.loading') }}</p>

      <template v-if="data">
        <!-- Summary KPIs -->
        <section class="card">
          <h2 class="card__title">{{ $t('mSystemRegions.summary') }}</h2>
          <div class="grid">
            <div class="kpi">
              <div class="kpi__label">{{ $t('mSystemRegions.totalRegions') }}</div>
              <div class="kpi__val">{{ num(totalRegions) }}</div>
            </div>
            <div class="kpi">
              <div class="kpi__label">{{ $t('mSystemRegions.attentionRegions') }}</div>
              <div class="kpi__val" :class="attentionCount ? 'kpi__val--danger' : 'kpi__val--ok'">
                {{ num(attentionCount) }}
              </div>
            </div>
            <div class="kpi">
              <div class="kpi__label">{{ $t('mSystemRegions.commonReceivers') }}</div>
              <div class="kpi__val">{{ num(data.common_receiver_count) }}</div>
            </div>
            <div class="kpi">
              <div class="kpi__label">{{ $t('mSystemRegions.activeReceivers') }}</div>
              <div class="kpi__val kpi__val--ok">{{ num(totalActiveReceivers) }}</div>
            </div>
          </div>
        </section>

        <!-- Filters -->
        <section class="card">
          <div class="filters">
            <input
              v-model.trim="keyword"
              class="field"
              type="text"
              :placeholder="$t('mSystemRegions.phSearch')"
            />
            <select v-model="statusFilter" class="field">
              <option value="">{{ $t('common.allStatus') }}</option>
              <option value="attention">{{ $t('mSystemRegions.attention') }}</option>
              <option value="ok">{{ $t('mSystemRegions.normal') }}</option>
            </select>
          </div>
        </section>

        <!-- Region cards -->
        <p v-if="filtered.length === 0" class="muted">{{ $t('common.noData') }}</p>

        <section v-for="r in filtered" :key="r.region" class="card region">
          <div class="region__head">
            <span class="region__name">{{ r.region || $t('mSystemRegions.unnamed') }}</span>
            <span
              class="chip"
              :class="r.need_attention ? 'chip--danger' : 'chip--ok'"
            >
              {{ r.need_attention ? $t('mSystemRegions.attention') : $t('mSystemRegions.normal') }}
            </span>
          </div>
          <div class="region__grid">
            <div class="cell">
              <div class="cell__label">{{ $t('mSystemRegions.gpoCount') }}</div>
              <div class="cell__val">{{ num(r.gpo_count) }}</div>
            </div>
            <div class="cell">
              <div class="cell__label">{{ $t('mSystemRegions.receiverCount') }}</div>
              <div class="cell__val">{{ num(r.receiver_count) }}</div>
            </div>
            <div class="cell">
              <div class="cell__label">{{ $t('mSystemRegions.activeReceiver') }}</div>
              <div class="cell__val cell__val--ok">{{ num(r.active_receiver_count) }}</div>
            </div>
          </div>
        </section>
      </template>

      <p v-if="!loading && !data && !error" class="muted">{{ $t('common.noData') }}</p>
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

const data = ref(null);
const loading = ref(false);
const error = ref('');
const keyword = ref('');
const statusFilter = ref('');

function num(x) {
  return Number(x || 0).toLocaleString();
}

const regions = computed(() => (data.value && data.value.regions) || []);
const totalRegions = computed(() => regions.value.length);
const attentionCount = computed(() => regions.value.filter((r) => r.need_attention).length);
const totalActiveReceivers = computed(() =>
  regions.value.reduce((s, r) => s + Number(r.active_receiver_count || 0), 0)
);

const filtered = computed(() => {
  const kw = keyword.value.toLowerCase();
  return regions.value.filter((r) => {
    if (kw && !String(r.region || '').toLowerCase().includes(kw)) return false;
    if (statusFilter.value === 'attention' && !r.need_attention) return false;
    if (statusFilter.value === 'ok' && r.need_attention) return false;
    return true;
  });
});

async function load() {
  loading.value = true;
  error.value = '';
  try {
    data.value = await adminApi.getSystemRegionOverview();
  } catch (e) {
    error.value = e.message || t('mSystemRegions.loadFailed');
  } finally {
    loading.value = false;
  }
}

onMounted(load);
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
  height: 48px;
  padding: 0 8px;
}
.m-top__back {
  background: none;
  border: none;
  color: #fff;
  font-size: 16px;
  padding: 6px 10px;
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
.m-body {
  flex: 1;
  padding: 14px;
  overflow-y: auto;
}
.toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
  flex-wrap: wrap;
}
.card {
  background: #fff;
  border-radius: 14px;
  padding: 14px;
  margin-bottom: 12px;
  box-shadow: 0 2px 8px rgba(15, 118, 110, 0.06);
}
.card__title {
  margin: 0 0 10px;
  font-size: 15px;
  font-weight: 600;
  color: #134e4a;
}
.grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
}
.kpi {
  background: #f4f7f6;
  border-radius: 10px;
  padding: 10px 12px;
}
.kpi__label {
  font-size: 12px;
  color: #5a6478;
  margin-bottom: 4px;
}
.kpi__val {
  font-size: 20px;
  font-weight: 700;
  color: #134e4a;
}
.kpi__val--ok {
  color: #0e8a63;
}
.kpi__val--danger {
  color: #e64340;
}
.filters {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
}
.field {
  flex: 1;
  min-width: 130px;
  height: 44px;
  border: 1px solid #d8dce6;
  border-radius: 10px;
  padding: 0 12px;
  font-size: 16px;
  background: #fff;
  color: #134e4a;
  box-sizing: border-box;
}
.field:focus {
  outline: none;
  border-color: #0f766e;
}
.region__head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 10px;
}
.region__name {
  font-size: 16px;
  font-weight: 700;
  color: #134e4a;
}
.region__grid {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  gap: 8px;
}
.cell {
  background: #f4f7f6;
  border-radius: 10px;
  padding: 8px 10px;
}
.cell__label {
  font-size: 11px;
  color: #5a6478;
  margin-bottom: 4px;
}
.cell__val {
  font-size: 17px;
  font-weight: 700;
  color: #134e4a;
}
.cell__val--ok {
  color: #0e8a63;
}
.chip {
  display: inline-block;
  border-radius: 999px;
  background: #e6f3f1;
  color: #0f766e;
  font-size: 12px;
  padding: 2px 8px;
}
.chip--ok {
  background: #e6f7f0;
  color: #0e8a63;
}
.chip--danger {
  background: #fdeaea;
  color: #e64340;
}
.muted {
  color: #8a93a6;
  font-size: 14px;
  text-align: center;
  margin: 24px 0;
}
.err {
  color: #e64340;
  font-size: 13px;
  margin: 0 0 12px;
}
.btn {
  height: 40px;
  padding: 0 16px;
  border-radius: 10px;
  border: 1px solid #d8dce6;
  background: #fff;
  color: #134e4a;
  font-size: 14px;
  font-weight: 600;
}
.btn:disabled {
  opacity: 0.6;
}
.btn--primary {
  background: #0f766e;
  border-color: #0f766e;
  color: #fff;
}
</style>
