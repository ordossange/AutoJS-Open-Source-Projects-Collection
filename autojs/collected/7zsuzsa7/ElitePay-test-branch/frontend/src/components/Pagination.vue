<template>
  <div class="pagination-bar">
    <span class="page-size">
      {{ $t('pagination.perPage') }}
      <select :value="pageSize" @change="$emit('update:pageSize', Number($event.target.value))">
        <option v-for="n in sizes" :key="n" :value="n">{{ n }}</option>
      </select>
      {{ $t('pagination.items') }}
    </span>
    <span class="page-total">{{ $t('pagination.total', { n: total }) }}</span>
    <div class="page-nav">
      <button :disabled="page <= 1" @click="$emit('update:page', page - 1)">{{ $t('pagination.prev') }}</button>
      <span>{{ $t('pagination.pageOf', { page, total: totalPages }) }}</span>
      <button :disabled="page >= totalPages" @click="$emit('update:page', page + 1)">{{ $t('pagination.next') }}</button>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue';
const props = defineProps({
  page:     { type: Number, default: 1 },
  pageSize: { type: Number, default: 50 },
  total:    { type: Number, default: 0 },
  sizes:    { type: Array,  default: () => [20, 50, 100, 200] },
});
defineEmits(['update:page', 'update:pageSize']);
const totalPages = computed(() => Math.max(1, Math.ceil(props.total / props.pageSize)));
</script>

<style scoped>
.pagination-bar { display: flex; align-items: center; justify-content: center; gap: 18px; flex-wrap: wrap; }
.page-size { display: inline-flex; flex-direction: row; align-items: center; font-size: 13px; color: #64748b; white-space: nowrap; }
.page-size select { display: inline-block; width: auto; margin: 0 6px; }
.page-total { font-size: 13px; color: #64748b; white-space: nowrap; }
.page-nav { display: flex; align-items: center; gap: 10px; font-size: 13px; color: #64748b; white-space: nowrap; }
</style>
