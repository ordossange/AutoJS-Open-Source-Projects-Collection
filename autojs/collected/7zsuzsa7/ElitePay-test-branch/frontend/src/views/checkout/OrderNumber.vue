<script setup>
import { ref, onBeforeUnmount } from 'vue';

// 商户订单号 + 一键复制。四个屏(confirming / cancel_review / success / 其他结果页)
// 都要用,所以抽出来 —— 复制这段逻辑抄四份,迟早会有一份跟其他三份不一样。
defineProps({ value: { type: String, default: '' } });

const copied = ref(false);
let copiedTimer = null;

// 优先 clipboard API,失败(非安全上下文/未获焦点/权限拒绝)再退回 execCommand。
// 不能只试第一条 —— writeText 是会 reject 的,那样按钮点了没反应、也没提示。
async function writeClipboard(v) {
  try {
    if (navigator.clipboard?.writeText) {
      await navigator.clipboard.writeText(v);
      return true;
    }
  } catch { /* 落到下面的兜底 */ }
  try {
    const ta = document.createElement('textarea');
    ta.value = v;
    ta.setAttribute('readonly', '');
    ta.style.cssText = 'position:fixed;top:0;left:0;opacity:0';
    document.body.appendChild(ta);
    ta.select();
    const ok = document.execCommand('copy');
    ta.remove();
    return ok;
  } catch {
    return false;
  }
}

async function copy(v) {
  if (!v) return;
  // 两条路都不行就静默 —— 号码还印在屏幕上,客户能手抄,不该弹个错吓他。
  if (!(await writeClipboard(v))) return;
  copied.value = true;
  if (copiedTimer) clearTimeout(copiedTimer);
  copiedTimer = setTimeout(() => { copied.value = false; }, 1600);
}

onBeforeUnmount(() => { if (copiedTimer) clearTimeout(copiedTimer); });
</script>

<template>
  <p v-if="value" class="co-result-ref">
    <span class="co-ref-label">Order Number</span>
    <span class="co-ref-no">{{ value }}</span>
    <button type="button" class="co-copy" :class="{ 'is-copied': copied }"
            :aria-label="copied ? 'Order number copied' : 'Copy order number'"
            @click="copy(value)">
      <svg v-if="copied" viewBox="0 0 24 24" width="14" height="14" fill="none"
           stroke="currentColor" stroke-width="2.6" stroke-linecap="round" stroke-linejoin="round">
        <path d="M20 6 9 17l-5-5" />
      </svg>
      <svg v-else viewBox="0 0 24 24" width="14" height="14" fill="none"
           stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
        <rect x="9" y="9" width="11" height="11" rx="2" />
        <path d="M5 15V5a2 2 0 0 1 2-2h10" />
      </svg>
    </button>
  </p>
</template>

<style scoped>
.co-result-ref {
  display: flex; align-items: center; justify-content: center; gap: 6px;
  flex-wrap: wrap; font-size: 12px; color: #98a2b3; margin: 2px 0 4px;
}
.co-ref-label { flex-basis: 100%; color: #98a2b3; }
.co-ref-no { font-family: monospace; color: #667085; letter-spacing: .2px; word-break: break-all; }
.co-copy {
  display: inline-flex; align-items: center; justify-content: center;
  width: 24px; height: 24px; padding: 0; flex: none;
  border: 0; border-radius: 6px; background: transparent;
  color: #98a2b3; cursor: pointer;
}
.co-copy:hover { background: #f2f4f7; color: #667085; }
.co-copy.is-copied { color: #0072f0; }
</style>
