<template>
  <div class="stack">

    <!-- ══ Summary cards ══ -->
    <div class="ro-cards">
      <div class="ro-card">
        <div class="ro-card-value">{{ regions.length }}</div>
        <div class="ro-card-label">{{ $t('regionOverview.totalRegions') }}</div>
      </div>
      <div class="ro-card" :class="attentionCount > 0 ? 'ro-card-danger' : 'ro-card-ok'">
        <div class="ro-card-value">{{ attentionCount }}</div>
        <div class="ro-card-label">{{ $t('regionOverview.needAttention') }}</div>
      </div>
      <div class="ro-card">
        <div class="ro-card-value">{{ data.common_receiver_count ?? '—' }}</div>
        <div class="ro-card-label">{{ $t('regionOverview.commonReceivers') }}</div>
      </div>
      <div class="ro-card">
        <div class="ro-card-value">{{ totalActiveReceivers }}</div>
        <div class="ro-card-label">{{ $t('regionOverview.activeReceiversTotal') }}</div>
      </div>
    </div>

    <!-- ══ Toolbar ══ -->
    <div class="panel ro-toolbar">
      <div class="ro-toolbar-left">
        <button @click="load" :disabled="loading">
          {{ loading ? $t('common.loading') : $t('common.refresh') }}
        </button>
        <div class="ro-filter-btns">
          <button
            v-for="f in filterOptions"
            :key="f.value"
            class="ro-filter-btn"
            :class="{ active: filter === f.value }"
            @click="filter = f.value"
          >{{ f.label }}</button>
        </div>
      </div>
      <div class="ro-toolbar-right">
        <input
          v-model.trim="keyword"
          :placeholder="$t('regionOverview.searchPlaceholder')"
          class="ro-search"
        />
      </div>
    </div>

    <!-- ══ Error ══ -->
    <div v-if="error" class="panel ro-error">
      <span>{{ error }}</span>
      <button @click="load">{{ $t('regionOverview.retry') }}</button>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <div v-if="loading" class="ro-loading">{{ $t('common.loading') }}</div>

      <table v-else class="ro-table">
        <thead>
          <tr>
            <th class="col-region">{{ $t('regionOverview.region') }}</th>
            <th class="col-num">{{ $t('regionOverview.gpoCount') }}</th>
            <th class="col-num">{{ $t('regionOverview.receiverCount') }}</th>
            <th class="col-num">{{ $t('regionOverview.activeReceiverCount') }}</th>
            <th class="col-status">{{ $t('regionOverview.coverageStatus') }}</th>
            <th class="col-suggestion">{{ $t('regionOverview.suggestion') }}</th>
            <th class="col-actions">{{ $t('regionOverview.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!filtered.length && !loading">
            <td colspan="7" class="ro-empty">{{ $t('regionOverview.noData') }}</td>
          </tr>
          <tr
            v-for="row in filtered"
            :key="row.region"
            :class="{ 'ro-row-attention': row.need_attention }"
          >
            <!-- Region -->
            <td class="col-region">
              <span v-if="row.need_attention" class="ro-dot"></span>
              <span class="ro-region-name">{{ row.region }}</span>
            </td>

            <!-- GPO -->
            <td class="col-num ro-num-primary">{{ row.gpo_count }}</td>

            <!-- Receivers -->
            <td class="col-num">{{ row.receiver_count }}</td>

            <!-- Active Receivers -->
            <td class="col-num" :class="row.active_receiver_count === 0 && row.gpo_count > 0 ? 'ro-zero' : ''">
              {{ row.active_receiver_count }}
            </td>

            <!-- Coverage Status -->
            <td class="col-status">
              <span v-if="row.active_receiver_count > 0" class="ro-badge ro-badge-covered">
                {{ $t('regionOverview.covered') }}
              </span>
              <span v-else-if="row.gpo_count > 0" class="ro-badge ro-badge-attention">
                {{ $t('regionOverview.needAttention') }}
              </span>
              <span v-else class="ro-badge ro-badge-nogpo">
                {{ $t('regionOverview.noGpo') }}
              </span>
            </td>

            <!-- Suggestion -->
            <td class="col-suggestion">
              <span class="ro-suggestion" :class="row.need_attention ? 'ro-suggestion-warn' : 'ro-suggestion-ok'">
                {{ row.need_attention ? $t('regionOverview.suggestionAdd') : $t('regionOverview.suggestionOk') }}
              </span>
            </td>

            <!-- Actions -->
            <td class="col-actions">
              <div class="ro-actions">
                <RouterLink
                  class="ro-action-btn"
                  :to="`/ops/receiver-accounts?region=${encodeURIComponent(row.region)}`"
                >{{ $t('regionOverview.viewReceivers') }}</RouterLink>
                <RouterLink
                  class="ro-action-btn ro-action-add"
                  :to="`/ops/receiver-accounts?region=${encodeURIComponent(row.region)}`"
                >{{ $t('regionOverview.addReceiver') }}</RouterLink>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const { t } = useI18n();

const data = ref({ regions: [], common_receiver_count: 0 });
const loading = ref(false);
const error = ref('');
const filter = ref('all');
const keyword = ref('');

const regions = computed(() => data.value.regions || []);
const attentionCount = computed(() => regions.value.filter((r) => r.need_attention).length);
const totalActiveReceivers = computed(() => regions.value.reduce((s, r) => s + (r.active_receiver_count || 0), 0));

const filterOptions = computed(() => [
  { value: 'all', label: t('regionOverview.filterAll') },
  { value: 'attention', label: t('regionOverview.filterAttention') },
  { value: 'covered', label: t('regionOverview.filterCovered') },
]);

const filtered = computed(() => {
  let list = regions.value;
  if (filter.value === 'attention') list = list.filter((r) => r.need_attention);
  if (filter.value === 'covered') list = list.filter((r) => r.active_receiver_count > 0);
  if (keyword.value) {
    const kw = keyword.value.toLowerCase();
    list = list.filter((r) => r.region.toLowerCase().includes(kw));
  }
  return list;
});

async function load() {
  loading.value = true;
  error.value = '';
  try {
    data.value = await adminApi.getSystemRegionOverview();
  } catch (e) {
    error.value = t('regionOverview.loadError') + ': ' + e.message;
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

<style scoped>
/* ── Summary cards ── */
.ro-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 12px;
}

@media (max-width: 768px) {
  .ro-cards { grid-template-columns: repeat(2, 1fr); }
}
@media (max-width: 480px) {
  .ro-cards { grid-template-columns: 1fr; }
}

.ro-card {
  background: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  padding: 16px 20px;
  text-align: center;
}

.ro-card-value {
  font-size: 28px;
  font-weight: 700;
  color: #1e293b;
  line-height: 1.2;
}

.ro-card-label {
  font-size: 12px;
  color: #64748b;
  margin-top: 4px;
}

.ro-card-danger .ro-card-value { color: #dc2626; }
.ro-card-ok .ro-card-value { color: #16a34a; }

/* ── Toolbar ── */
.ro-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
  flex-wrap: wrap;
}

.ro-toolbar-left,
.ro-toolbar-right {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
}

.ro-filter-btns {
  display: flex;
  gap: 4px;
}

.ro-filter-btn {
  height: 30px;
  padding: 0 12px;
  font-size: 12px;
  border-radius: 4px;
  border: 1px solid #cbd5e1;
  background: #fff;
  color: #475569;
  cursor: pointer;
  transition: all 0.15s;
}

.ro-filter-btn.active {
  background: #2563eb;
  border-color: #2563eb;
  color: #fff;
}

.ro-search {
  height: 34px;
  padding: 0 10px;
  font-size: 13px;
  border-radius: 5px;
  border: 1px solid #cbd5e1;
  min-width: 180px;
}

/* ── Error ── */
.ro-error {
  display: flex;
  align-items: center;
  gap: 12px;
  color: #dc2626;
  font-size: 13px;
}

/* ── Loading / Empty ── */
.ro-loading,
.ro-empty {
  text-align: center;
  color: #94a3b8;
  padding: 40px;
  font-size: 13px;
}

/* ── Table ── */
.ro-table { width: 100%; white-space: nowrap; }
.ro-table th,
.ro-table td { vertical-align: middle; }

.col-region    { min-width: 120px; }
.col-num       { width: 100px; text-align: right; }
.col-status    { width: 110px; text-align: center; }
.col-suggestion { min-width: 200px; white-space: normal; }
.col-actions   { width: 200px; white-space: nowrap; }

/* ── Region cell ── */
.ro-dot {
  display: inline-block;
  width: 7px;
  height: 7px;
  border-radius: 50%;
  background: #dc2626;
  margin-right: 6px;
  vertical-align: middle;
}

.ro-region-name {
  font-weight: 600;
  font-size: 13px;
}

/* ── Numbers ── */
.ro-num-primary { font-weight: 600; color: #1d4ed8; }
.ro-zero        { color: #dc2626; font-weight: 600; }

/* ── Badges ── */
.ro-badge {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 99px;
  font-size: 11px;
  font-weight: 600;
  letter-spacing: 0.02em;
}

.ro-badge-covered   { background: #dcfce7; color: #166534; }
.ro-badge-attention { background: #fee2e2; color: #991b1b; }
.ro-badge-nogpo     { background: #f1f5f9; color: #64748b; }

/* ── Suggestion ── */
.ro-suggestion {
  font-size: 12px;
  line-height: 1.5;
  display: block;
}

.ro-suggestion-ok   { color: #16a34a; }
.ro-suggestion-warn { color: #92400e; }

/* ── Actions ── */
.ro-actions {
  display: flex;
  gap: 6px;
}

.ro-action-btn {
  display: inline-block;
  padding: 3px 10px;
  border-radius: 4px;
  font-size: 12px;
  border: 1px solid #cbd5e1;
  background: #fff;
  color: #374151;
  text-decoration: none;
  white-space: nowrap;
  cursor: pointer;
  transition: background 0.15s;
}

.ro-action-btn:hover { background: #f1f5f9; }
.ro-action-add { border-color: #2563eb; color: #2563eb; }
.ro-action-add:hover { background: #eff6ff; }

/* ── Attention row ── */
.ro-row-attention td { background: #fff7f7; }
.ro-row-attention:hover td { background: #fee2e2; }

/* ── Mobile ── */
@media (max-width: 768px) {
  .ro-toolbar {
    flex-direction: column;
    align-items: stretch;
  }
  .ro-toolbar-left,
  .ro-toolbar-right { width: 100%; }
  .ro-search { flex: 1; }
}
</style>
