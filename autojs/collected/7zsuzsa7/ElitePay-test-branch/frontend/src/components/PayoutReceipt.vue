<template>
  <div style="max-width:380px;width:92%">
    <div ref="receiptEl" style="background:#fff;border-radius:16px;padding:28px 26px;font-family:'Segoe UI',Roboto,Arial,sans-serif;color:#0f172a">
      <div style="text-align:center">
        <div style="width:56px;height:56px;border-radius:50%;background:#1877f2;display:inline-flex;align-items:center;justify-content:center;color:#fff;font-size:30px;line-height:1">✓</div>
      </div>
      <div style="border-bottom:1px dashed #cbd5e1;margin:16px 0"></div>
      <div style="text-align:center;font-size:17px;font-weight:600;color:#0f172a">Your transaction was successful</div>
      <div style="text-align:center;font-size:13px;color:#1877f2;margin-top:4px">Transaction No. {{ r.orderNo }}</div>

      <div style="display:flex;justify-content:space-between;margin-top:22px">
        <div><div style="font-size:11px;color:#94a3b8;letter-spacing:.5px">DATE</div><div style="font-size:15px;margin-top:2px">{{ r.payDate }}</div></div>
        <div style="text-align:right"><div style="font-size:11px;color:#94a3b8;letter-spacing:.5px">TIME</div><div style="font-size:15px;margin-top:2px">{{ r.payTime }}</div></div>
      </div>

      <div style="margin-top:18px"><div style="font-size:11px;color:#94a3b8;letter-spacing:.5px">11 DIGIT MOBILE NUMBER</div><div style="font-size:15px;margin-top:2px">{{ r.customerPlaintextMobile || r.accountNumber }}</div></div>
      <div style="margin-top:18px"><div style="font-size:11px;color:#94a3b8;letter-spacing:.5px">GCASH ACCOUNT NAME</div><div style="font-size:15px;margin-top:2px">{{ r.identifier || r.accountName || '—' }}</div></div>

      <div style="display:flex;justify-content:space-between;margin-top:18px">
        <div><div style="font-size:11px;color:#94a3b8;letter-spacing:.5px">TRANSACTION TYPE</div><div style="font-size:15px;margin-top:2px">{{ r.type === '6' ? 'Pa-Cash Out' : 'Pa-Cash In' }}</div></div>
        <div style="text-align:right"><div style="font-size:11px;color:#94a3b8;letter-spacing:.5px">MERCHANT</div><div style="font-size:15px;margin-top:2px">{{ r.brand || r.productName || 'GCASH' }}</div></div>
      </div>

      <div style="margin-top:18px;border-top:1px solid #e2e8f0;padding-top:14px"><div style="font-size:11px;color:#94a3b8;letter-spacing:.5px">TRANSACTION AMOUNT</div><div style="font-size:18px;font-weight:700;margin-top:2px">PHP {{ money(r.transAmount) }}</div></div>
    </div>
    <div style="display:flex;gap:8px;margin-top:14px;justify-content:center">
      <button class="primary" @click="copy">{{ $t('taskDetail.receiptCopy') }}</button>
      <button @click="$emit('close')">{{ $t('common.close') }}</button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'
import html2canvas from 'html2canvas'
import { useToast } from '../toast'

const props = defineProps({ receipt: { type: Object, required: true } })
defineEmits(['close'])
const { t } = useI18n()
const { toast } = useToast()
const r = computed(() => props.receipt)
const receiptEl = ref(null)

function money(v) { return Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) }
async function renderCanvas() { return html2canvas(receiptEl.value, { backgroundColor: '#ffffff', scale: 2, useCORS: true }) }

async function copy() {
  if (!receiptEl.value) return
  try {
    const canvas = await renderCanvas()
    await new Promise((resolve, reject) => canvas.toBlob(async (blob) => {
      try { await navigator.clipboard.write([new ClipboardItem({ 'image/png': blob })]); toast(t('taskDetail.receiptCopied'), 'success'); resolve() }
      catch (e) { reject(e) }
    }, 'image/png'))
  } catch (err) { toast(t('taskDetail.receiptCopyFail'), 'error') }
}
</script>
