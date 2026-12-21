<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mManualTransfers.back') }}</button>
      <span class="m-top__title">{{ $t('mManualTransfers.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <ManualTransfersView />
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router';
import ManualTransfersView from '../admin/gateway/ManualTransfersView.vue';

const router = useRouter();
</script>

<style scoped>
.m-page { background: #f4f7f6; height: 100vh; height: 100dvh; overflow: hidden; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; height: 50px; background: #0f766e; color: #fff; padding: 0 8px; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; padding: 8px; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 56px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }
</style>
