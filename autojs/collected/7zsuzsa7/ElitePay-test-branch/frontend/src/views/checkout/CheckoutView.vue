<script setup>
import { ref, computed, onMounted, onBeforeUnmount } from 'vue';
import { useRoute } from 'vue-router';
import { checkoutApi } from '../../api/checkout.js';
import OrderNumber from './OrderNumber.vue';

const POLL_MS = 4000;
const DEFAULT_WINDOW = 300; // 5 minutes

const route = useRoute();
const token = String(route.params.token || '');

// ── State ──────────────────────────────────────────────────────────────────
const loading = ref(true);          // initial page load
const fatalError = ref('');         // page could not load at all
const fatalNotFound = ref(false);   // 404:链接本身无效,重试没有意义
const session = ref(null);          // full session payload from GET /:token
const busy = ref(false);            // an action request is in-flight
const actionError = ref('');        // transient, friendly, inline error
const visualStepOverride = ref(''); // customer-only screen change while backend keeps polling

const localNumber = ref('');        // the 9XXXXXXXXX part (leading 0 is fixed UI)
const selectedMode = ref('');   // 未选:不展开明细,主按钮禁用
const chosenMode = ref('');         // the mode actually submitted to /start

const secondsLeft = ref(0);
// cancel_review 那个圈能转多久(秒)。窗口由后端下发 —— 它是后端的
// DEPOSIT_CASHOUT_CONFIRM_WINDOW_MIN,两边各写一个数一定会飘。
const reviewSecondsLeft = ref(null);
let countdownTimer = null;
let pollTimer = null;
let reviewTimer = null;

// ── Derived ────────────────────────────────────────────────────────────────
const step = computed(() => visualStepOverride.value || session.value?.step || null);
const isSandbox = computed(() => session.value?.environment === 'sandbox');
const currency = computed(() => session.value?.currency || 'PHP');
const orderAmount = computed(() => session.value?.amount || '0.00');
const quote = computed(() => session.value?.quote || null);
const fullCredit = computed(() => quote.value?.full_credit || null);
const fitBalance = computed(() => quote.value?.fit_balance || null);
const fitAvailable = computed(() => fitBalance.value?.available !== false);

// 每商户付款模式配置:offer(both|full_credit|fit_balance)+ default(both 时预选/排左)
const feeConfig = computed(() => session.value?.fee_mode_config || { offer: 'both', default: null });
function modeQuote(m) { return m === 'fit_balance' ? fitBalance.value : fullCredit.value; }
function modeAvailable(m) { return modeQuote(m)?.available !== false; }
function modeName(m) { return m === 'fit_balance' ? 'Option B' : 'Option A'; }
// 展示顺序:单一模式只列该项;both 时默认项排左、另一项排右。
const orderedModes = computed(() => {
  const offer = feeConfig.value.offer;
  if (offer === 'full_credit') return ['full_credit'];
  if (offer === 'fit_balance') return ['fit_balance'];
  const def = feeConfig.value.default;
  return def === 'fit_balance' ? ['fit_balance', 'full_credit'] : ['full_credit', 'fit_balance'];
});
const singleMode = computed(() => orderedModes.value.length === 1);
const chooseTitle = computed(() =>
  singleMode.value ? 'Confirm your amount to credit' : 'Choose your amount to credit'
);

const activeQuote = computed(() =>
  selectedMode.value === 'fit_balance' ? fitBalance.value : fullCredit.value
);

const resultKind = computed(() => {
  // 提交后取消 = 取消页。状态本身是 cancel_review,列表里匹配不到,得先认出来。
  if (step.value === 'cancel_review') return 'cancelled';
  const s = String(session.value?.status || '').toLowerCase();
  if (['success', 'succeeded', 'completed', 'paid', 'credited'].includes(s)) return 'success';
  if (['expired', 'timeout', 'timed_out'].includes(s)) return 'expired';
  if (['cancelled', 'canceled'].includes(s)) return 'cancelled';
  return 'failed';
});

// 核实窗口走完了:停止轮询,页面改说实话。
// manual 只有人工能推动 —— 无限转圈 = 页面在撒谎。要么给结果,要么诚实地说"要人工了"。
const reviewWindowClosed = computed(() =>
  typeof reviewSecondsLeft.value === 'number' && reviewSecondsLeft.value <= 0
);

const countdownLabel = computed(() => {
  const s = Math.max(0, secondsLeft.value | 0);
  const m = Math.floor(s / 60);
  const r = s % 60;
  return `${m}:${String(r).padStart(2, '0')}`;
});

// 等待页顶部：显示所选付款模式 + 实付金额，客户确认心里有数。
const waitingSummary = computed(() => {
  const mode = session.value?.fee_mode || chosenMode.value;
  const q = session.value?.quote?.[mode];
  if (!q) return '';
  const label = mode === 'fit_balance' ? 'Option B' : 'Option A';
  return `${label} · Pay ${money(q.pay)}`;
});

// 沙盒屏的语言。只影响这一屏 —— 客户看得到的每一屏都恒为英文,不给切。
// 对接人员多半读中文,但也有商户是英文团队,所以给个开关而不是替他们决定。
// 记在 localStorage:同一个人往往要反复跑几十次联调,不该每次都切一遍。
const SANDBOX_LANG_KEY = 'gpo_sandbox_lang';
const sandboxLang = ref('zh');
try {
  const v = localStorage.getItem(SANDBOX_LANG_KEY);
  if (v === 'zh' || v === 'en') sandboxLang.value = v;
} catch { /* 隐私模式/禁用站点数据:用默认值,不影响页面 */ }
function setSandboxLang(v) {
  sandboxLang.value = v;
  try { localStorage.setItem(SANDBOX_LANG_KEY, v); } catch { /* 同上 */ }
}
const SANDBOX_TEXT = {
  zh: {
    badge: 'SANDBOX 沙盒',
    title: '沙盒收银台',
    lead1: '这是一笔测试订单，不会产生任何真实资金变动。',
    lead2: '选一个结果，模拟客户支付完成。',
    hint: '点击后订单会翻到该状态，并按正式签名规则向你的 notify_url 发送回调。',
    ok: '模拟支付成功',
    fail: '模拟支付失败',
  },
  en: {
    badge: 'SANDBOX',
    title: 'Sandbox checkout',
    lead1: 'This is a test order. No real money will move.',
    lead2: 'Choose an outcome to simulate the customer paying.',
    hint: 'The order flips to that status and we send a signed callback to your notify_url.',
    ok: 'Simulate payment success',
    fail: 'Simulate payment failure',
  },
};
const sb = computed(() => SANDBOX_TEXT[sandboxLang.value] || SANDBOX_TEXT.zh);

function money(v) {
  return `${currency.value} ${v ?? '0.00'}`;
}

// ── Mobile helpers ───────────────────────────────────────────────────────────
// Reduce any pasted/typed value to the 10-digit local part (starts with 9).
function toLocal(raw) {
  let d = String(raw || '').replace(/\D/g, '');
  if (d.startsWith('0063')) d = d.slice(4);      // 0063917...
  else if (d.startsWith('63')) d = d.slice(2);   // 63917..., +63917...
  else if (d.startsWith('0')) d = d.slice(1);    // 0917...
  return d.slice(0, 10);
}
function onMobileInput(e) {
  localNumber.value = toLocal(e.target.value);
}
const mobileValid = computed(() =>
  localNumber.value.length === 10 && localNumber.value[0] === '9'
);
// 号码不合法时给一句**看得见**的话。原来只有 aria-invalid 和一个灰掉的按钮 ——
// 客户打完 10 位、按钮还是点不动、屏幕上一个字的解释都没有(实测 81234567890 就是这样)。
// 只在"开头就不对"时出声。位数不够不提示 —— 客户看得见自己还在打字,那是噪音。
// 但开头不对必须说:填 81234567890 会得到一个满格 10 位的输入框 + 一个灰按钮,
// 没有这句的话屏幕上零解释,客户不知道卡在哪。
const mobileHint = computed(() => {
  const n = localNumber.value;
  return n && n[0] !== '9' ? 'Philippine mobile numbers start with 9.' : '';
});
const fullMobile = computed(() =>
  mobileValid.value ? `+63${localNumber.value}` : ''
);

// ── Timers ───────────────────────────────────────────────────────────────────
function clearTimers() {
  if (countdownTimer) { clearInterval(countdownTimer); countdownTimer = null; }
  if (pollTimer) { clearInterval(pollTimer); pollTimer = null; }
  if (reviewTimer) { clearInterval(reviewTimer); reviewTimer = null; }
}

// 本地也走一遍核实窗口,这样即使轮询请求全挂了,那个圈照样会到点停下来。
function startReviewCountdown() {
  if (reviewTimer) return;
  reviewTimer = setInterval(() => {
    if (typeof reviewSecondsLeft.value !== 'number') return;
    if (reviewSecondsLeft.value > 0) reviewSecondsLeft.value -= 1;
    if (reviewSecondsLeft.value <= 0 && pollTimer) { clearInterval(pollTimer); pollTimer = null; }
  }, 1000);
}

function startCountdown() {
  if (countdownTimer) return;
  countdownTimer = setInterval(() => {
    if (secondsLeft.value > 0) secondsLeft.value -= 1;
    if (secondsLeft.value <= 0) {
      clearInterval(countdownTimer);
      countdownTimer = null;
      // Window elapsed — let the server confirm the terminal state.
      refresh().catch(() => {});
    }
  }, 1000);
}

// Statuses the page keeps polling on: the customer's payment is not finished yet.
// cancel_review 也轮询,但**有上限** —— 见 startReviewCountdown / reviewWindowClosed。
const LIVE_STATUS = ['waiting_sms', 'waiting', 'pending', 'processing', 'confirming', 'cancel_review'];

function startPolling() {
  if (pollTimer) return;
  pollTimer = setInterval(async () => {
    try {
      const data = await checkoutApi.status(token);
      if (typeof data?.seconds_left === 'number') secondsLeft.value = data.seconds_left;
      if (typeof data?.review_seconds_left === 'number') reviewSecondsLeft.value = data.review_seconds_left;
      const s = String(data?.status || '').toLowerCase();
      if (s && !LIVE_STATUS.includes(s)) {
        clearTimers();
        await refresh();
      } else if (s === 'cancel_review' && step.value !== 'cancel_review') {
        await refresh();
      } else if (s === 'confirming' && step.value !== 'confirming') {
        // The payment window closed with the cash-out already submitted. Move to
        // the in-flight screen — never to a failure screen: the customer cannot
        // tell "did not go through" from "went through, still confirming", and
        // the correct action for those two is the exact opposite.
        await refresh();
      }
    } catch {
      // Transient poll error — keep trying; do not disturb the customer.
      // Nothing is shown to them here: a failed poll says nothing about the payment.
    }
  }, POLL_MS);
}

// Align running timers with the current step.
function syncTimers() {
  if (step.value === 'waiting') {
    const s = session.value?.seconds_left;
    secondsLeft.value = typeof s === 'number' ? s : DEFAULT_WINDOW;
    startCountdown();
    startPolling();
  } else if (step.value === 'confirming') {
    // No countdown here — the customer's window is over and there is nothing
    // left for them to do. We are waiting on the upstream, so only poll.
    if (countdownTimer) { clearInterval(countdownTimer); countdownTimer = null; }
    startPolling();
  } else if (step.value === 'cancel_review') {
    if (countdownTimer) { clearInterval(countdownTimer); countdownTimer = null; }
    startReviewCountdown();
    if (!reviewWindowClosed.value) startPolling();
  } else {
    clearTimers();
  }
}

// ── Data ─────────────────────────────────────────────────────────────────────
function hydrateFromSession() {
  const s = session.value;
  if (!s) return;
  // Prefill the mobile field if the server already has one.
  if (s.customer_mobile && !localNumber.value) {
    localNumber.value = toLocal(s.customer_mobile);
  }
  // 按商户配置定预选:单一模式自动选中;both 有默认则预选默认;否则不预选。
  const modes = orderedModes.value;
  if (singleMode.value) {
    selectedMode.value = modeAvailable(modes[0]) ? modes[0] : '';
  } else if (!selectedMode.value) {
    const def = feeConfig.value.default;
    if (def && modeAvailable(def)) selectedMode.value = def;
  } else if (!modeAvailable(selectedMode.value)) {
    // 之前选的现在不可用(如 fit 门槛/被商户关闭)→ 撤销选择
    selectedMode.value = '';
  }
}

async function refresh() {
  const data = await checkoutApi.get(token);
  if (data?.step !== 'waiting') visualStepOverride.value = '';
  session.value = data;
  reviewSecondsLeft.value = typeof data?.review_seconds_left === 'number' ? data.review_seconds_left : null;
  hydrateFromSession();
  syncTimers();
}

async function load() {
  loading.value = true;
  fatalError.value = '';
  fatalNotFound.value = false;
  try {
    await refresh();
  } catch (e) {
    fatalError.value = e?.message || 'This payment link could not be opened.';
    // 404 = 这个 token 不存在或已作废。给"再试一次"是在骗人:点一百次也是 404。
    fatalNotFound.value = e?.status === 404;
  } finally {
    loading.value = false;
  }
}

// ── Actions ──────────────────────────────────────────────────────────────────
async function submitMobile() {
  if (!mobileValid.value || busy.value) return;
  busy.value = true;
  actionError.value = '';
  try {
    await checkoutApi.setMobile(token, fullMobile.value);
    await refresh();
  } catch (e) {
    actionError.value = e?.message || 'Please check the mobile number and try again.';
  } finally {
    busy.value = false;
  }
}

function selectMode(mode) {
  if (mode === 'fit_balance' && !fitAvailable.value) return;
  selectedMode.value = mode;
  actionError.value = '';
}

async function startPayment() {
  if (busy.value) return;
  if (selectedMode.value === 'fit_balance' && !fitAvailable.value) return;
  busy.value = true;
  actionError.value = '';
  try {
    chosenMode.value = selectedMode.value;
    await checkoutApi.start(token, selectedMode.value);
    await refresh();
  } catch (e) {
    // Includes the "temporarily unavailable" friendly message — stay on choose.
    actionError.value = e?.message || 'Payment could not be started. Please try again.';
  } finally {
    busy.value = false;
  }
}

async function cancelPayment() {
  if (busy.value) return;
  busy.value = true;
  actionError.value = '';
  try {
    const data = await checkoutApi.cancel(token);
    clearTimers();
    visualStepOverride.value = '';
    // 先用取消接口自己回的 step 就地切页 —— 客户点完到页面变化之间不能有
    // "什么都没发生"的空窗(2026-09-07 订单 10:点了 Cancel,页面一个像素都没变)。
    // 随后的 refresh 再把完整状态补齐。
    if (data?.step && session.value) {
      session.value = { ...session.value, step: data.step, status: data.status };
      if (typeof data.review_seconds_left === 'number') reviewSecondsLeft.value = data.review_seconds_left;
      syncTimers();
    }
    await refresh();
  } catch (e) {
    actionError.value = e?.message || 'Could not cancel right now. Please try again.';
  } finally {
    busy.value = false;
  }
}

function confirmPaid() {
  if (busy.value) return;
  actionError.value = '';
  visualStepOverride.value = 'confirming';
  syncTimers();
}

// Sandbox checkout: simulate the payment outcome instead of a real cash-out.
async function sandboxPay(result) {
  if (busy.value) return;
  busy.value = true;
  actionError.value = '';
  try {
    await checkoutApi.sandboxPay(token, result);
    await refresh();
  } catch (e) {
    actionError.value = e?.message || 'Could not simulate. Please try again.';
  } finally {
    busy.value = false;
  }
}

// ── Lifecycle ────────────────────────────────────────────────────────────────
onMounted(load);
onBeforeUnmount(clearTimers);
</script>

<template>
  <div class="co-page">
    <!-- 品牌区在卡片**外面**,坐在整页顶部那块 GCash 蓝里(参考版式的骨架) -->
    <header class="co-head"><span class="co-head-brand">GCash</span></header>

    <div class="co-card">
      <!-- Header -->


      <!-- Loading -->
      <section v-if="loading" class="co-body co-center">
        <div class="co-spinner" aria-hidden="true"></div>
        <p class="co-muted">Loading your payment…</p>
      </section>

      <!-- Fatal load error -->
      <section v-else-if="fatalError" class="co-body co-center">
        <div class="co-icon co-icon-warn" aria-hidden="true">
          <svg viewBox="0 0 24 24" width="28" height="28" fill="none"
               stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M10.29 3.86 1.82 18a2 2 0 0 0 1.71 3h16.94a2 2 0 0 0 1.71-3L13.71 3.86a2 2 0 0 0-3.42 0z" />
            <line x1="12" y1="9" x2="12" y2="13" />
            <line x1="12" y1="17" x2="12.01" y2="17" />
          </svg>
        </div>
        <!-- 两种完全不同的失败,别用同一句话打发:
             404 → 链接本身无效,重试一万次也是 404,所以不给按钮;
             其它(断网/5xx)→ 是暂时的,重试才有意义。 -->
        <template v-if="fatalNotFound">
          <h1 class="co-h1">Payment link not valid</h1>
          <p class="co-muted">
            This payment link does not exist or has already been closed.
            Please go back to the merchant and start a new payment.
          </p>
          <p class="co-muted">Please contact customer support if you need help.</p>
        </template>
        <template v-else>
          <h1 class="co-h1">Payment unavailable</h1>
          <p class="co-muted">
            This payment channel is temporarily unavailable.
            Please contact customer support.
          </p>
          <!-- 这条路是断网/5xx,和 404 不同,重试是真有可能成的,所以按钮留着。 -->
          <button class="co-btn co-btn-ghost" @click="load">Try again</button>
        </template>
      </section>

      <template v-else>
        <!-- Amount summary (shared across active steps) -->
        <!-- 等待/确认/取消复核三屏不显示这块:那时客户要看的是短信和倒计时,
             订单号在需要它的地方(取消复核屏正文、结果页)另有显示。
             少一块也给小屏省出高度。 -->
        <div v-if="!['result', 'waiting', 'confirming', 'cancel_review'].includes(step)" class="co-amount">
          <dl class="co-summary">
            <div v-if="session?.merchant" class="co-summary-row">
              <dt>Merchant</dt><dd>{{ session.merchant }}</dd>
            </div>
            <div class="co-summary-row co-summary-amount">
              <dt>Order Amount</dt><dd>{{ money(orderAmount) }}</dd>
            </div>
          </dl>
        </div>

        <!-- SANDBOX: simulate instead of the real payment flow

             这一屏只有商户的对接人员会看到,真实客户永远走不到 —— 所以用中文。
             收银台其它每一屏都必须是英文:那是给菲律宾客户看的。
             模拟之后的结果页也留英文,那正是商户要预览的客户实际所见。 -->
        <section v-if="isSandbox && step !== 'result'" class="co-body co-center">
          <div class="co-lang" role="group" aria-label="Language">
            <button type="button" :class="{ 'is-on': sandboxLang === 'zh' }" @click="setSandboxLang('zh')">中文</button>
            <button type="button" :class="{ 'is-on': sandboxLang === 'en' }" @click="setSandboxLang('en')">EN</button>
          </div>
          <div class="co-sandbox-badge">{{ sb.badge }}</div>
          <h1 class="co-h1">{{ sb.title }}</h1>
          <p class="co-muted">{{ sb.lead1 }}<br />{{ sb.lead2 }}</p>
          <p class="co-muted co-sandbox-hint">{{ sb.hint }}</p>
          <p v-if="actionError" class="co-alert" role="alert">{{ actionError }}</p>
          <button class="co-btn co-btn-primary" :disabled="busy" @click="sandboxPay('success')">{{ sb.ok }}</button>
          <button class="co-btn co-btn-ghost" :disabled="busy" @click="sandboxPay('failed')">{{ sb.fail }}</button>
        </section>

        <!-- STEP: mobile -->
        <section v-else-if="step === 'mobile'" class="co-body">
          <h1 class="co-h1 co-h1-center">Pay with GCash</h1>

          <!-- 警告放在输入框**之前**:先看到再动手,而不是填完了才被提醒。 -->
          <p class="co-help co-help-warn">Must be the GCash number you will pay from. A wrong number cannot be paid.</p>

          <span class="co-field-label">Mobile number</span>
          <label class="co-field co-field-line" :class="{ 'co-field-err': actionError }">
            <span class="co-field-prefix">+63</span>
            <input
              class="co-field-input"
              type="tel"
              inputmode="numeric"
              autocomplete="tel-national"
              maxlength="10"
              pattern="9[0-9]{9}"
              placeholder="9XXXXXXXXX"
              :aria-invalid="localNumber.length > 0 && !mobileValid"
              :value="localNumber"
              @input="onMobileInput"
              @keyup.enter="submitMobile"
            />
          </label>

          <p v-if="mobileHint && !actionError" class="co-field-hint">{{ mobileHint }}</p>
          <p v-if="actionError" class="co-alert" role="alert">{{ actionError }}</p>

          <button
            class="co-btn co-btn-primary"
            :disabled="!mobileValid || busy"
            @click="submitMobile"
          >
            {{ busy ? 'Please wait…' : 'NEXT' }}
          </button>
        </section>

        <!-- STEP: choose -->
        <section v-else-if="step === 'choose'" class="co-body">
          <h1 class="co-h1 co-h1-center">{{ chooseTitle }}</h1>


          <!-- 左右单选(segmented);单一模式时只列一项(自动选中) -->
          <div class="co-seg" :class="{ 'co-seg-single': singleMode }" role="radiogroup">
            <button v-for="m in orderedModes" :key="m" type="button" class="co-seg-btn" role="radio"
                    :aria-checked="selectedMode===m"
                    :class="{ on: selectedMode===m, dis: !modeAvailable(m) }"
                    :disabled="!modeAvailable(m)" @click="selectMode(m)">
              <span class="co-seg-name">{{ modeName(m) }}</span>
              <span class="co-seg-pay">{{ modeAvailable(m) ? money(modeQuote(m)?.pay) : 'N/A' }}</span>
            </button>
          </div>

          <!-- 选中后才展开明细;未选只给提示 -->
          <div v-if="selectedMode" class="co-detail">
            <!-- 三行是一条加得起来的账:Request Amount + GCash Fee = Total charged。
                 末行叫 charged 不叫 credit:它和按钮上的数是同一个,
                 一个说扣多少、一个说上分多少,贴在一起看着像算错了。
                 Request Amount 必须绑 principal(本金)。原来绑的是 get(上分金额),
                 而 get 和 pay 恒等 —— 屏幕上就成了两行同一个数中间夹一行手续费。
                 这个 bug 在预览里看不见,因为假数据的 get 填的正好是本金。
                 副标题沿用原设计,同样绑 principal(原来绑的是 get,数字是错的)。 -->
            <p class="co-detail-sub">
              Request Amount: {{ money(activeQuote?.principal) }}. GCash fee is included and shown below for reference only.
            </p>
            <dl class="co-breakdown">
              <div class="co-row"><dt>Request Amount</dt><dd>{{ money(activeQuote?.principal) }}</dd></div>
              <div class="co-row"><dt>GCash Fee (included)</dt><dd>{{ money(activeQuote?.cashout_fee) }}</dd></div>
              <div class="co-row co-row-strong"><dt>Total charged</dt><dd>{{ money(activeQuote?.pay) }}</dd></div>
            </dl>
          </div>


          <p v-if="actionError" class="co-alert" role="alert">{{ actionError }}</p>

          <button
            class="co-btn co-btn-primary"
            :disabled="busy || !selectedMode || !activeQuote"
            @click="startPayment"
          >
            <!-- 不能写 PAY:点这个按钮不扣钱,它只是**提交请求**。真正扣钱是客户回复
                 GCash 那条 CASHOUT 短信之后。写 PAY 会让人以为已经付完、直接关页面。
                 也不写 CONFIRM —— 下一屏就叫 "Confirm via SMS",两个 confirm 会让客户
                 问"我不是刚确认过吗"。SUBMIT 和下一步的 confirm 正好分开。
                 金额也不重复:这一屏上方 Total charged 已经写着。 -->
            {{ !selectedMode ? 'Select an option' : (busy ? 'Please wait…' : 'SUBMIT') }}
          </button>
        </section>

        <!-- STEP: waiting -->
        <section v-else-if="step === 'waiting'" class="co-body co-center">
          <h1 class="co-h1">Confirm via SMS</h1>

          <div v-if="waitingSummary" class="co-wait-sum">{{ waitingSummary }}</div>

          <!-- 这个数字是**回复短信的截止时间**,不是页面自己的计时器。
               光一个跳动的数字说明不了它在倒数什么,得有一行字说清。
               (原来文案里那句 "Code is valid for 5 minutes" 就是它,
               删掉那句之后这个标签就必须补上,否则这个含义在页面上消失了。) -->
          <div class="co-timer-label">Time left to reply</div>
          <div class="co-timer">{{ countdownLabel }}</div>

          <!-- 六行压到四行:有效期由上面的倒计时表达,不再重复一遍;
               "回复免费"和"SIM 要能发短信"合成一行。"reply once only" 保留 ——
               那是有信息量的(别重复回),不是客套话。 -->
          <p class="co-wait-copy">Gcash SMS Already send.<br /><br />
Reply with the exact CASHOUT code.<br />
Sample: <strong class="co-sms-code">CASHOUT 123456</strong><br /><br />
SMS reply is free.<br />
Please ensure that your SIM is active.<br />
Code is valid for 5 minutes only.</p>

          <p v-if="actionError" class="co-alert" role="alert">{{ actionError }}</p>

          <!-- 客户做的动作是"回了短信",不是"付了款" —— 钱要等 GPO 那边跑完才算数。
               写 "I have paid" 是让客户断言一件他证明不了、我们也没法立刻核实的事。 -->
          <button class="co-btn co-btn-primary" :disabled="busy" @click="confirmPaid">
            I have replied SMS
          </button>
          <button class="co-btn co-btn-ghost" :disabled="busy" @click="cancelPayment">
            {{ busy ? 'Please wait…' : 'Cancel' }}
          </button>
        </section>

        <!-- STEP: confirming — cash-out submitted, upstream has not answered yet.
             Deliberately offers NO retry / re-pay / cancel control: this is the
             one state where a second payment would actually double-charge. -->
        <section v-else-if="step === 'confirming'" class="co-body co-center">
          <h1 class="co-h1">Payment submitted</h1>

          <div v-if="waitingSummary" class="co-wait-sum">{{ waitingSummary }}</div>


          <p class="co-wait-copy">Your payment has been submitted and we are confirming it with GCash.<br />
This usually takes less than a minute.<br />
This page updates by itself — you can leave it open.</p>


          <div class="co-spinner" aria-hidden="true"></div>
          <OrderNumber :value="session?.reference" />
        </section>

        <!-- STEP: result（cancel_review 也走这里）

             「出款已提交之后客户点了取消」用的就是这一页,不再单独做一套 ——
             客户点了取消,看到的就该是取消页。安全性由这一页本来就有的条件保住:
               · 这一页对钱只字不提,不会对着可能已扣款的客户说"没扣钱"
               · 这一页已经没有 Retry —— 任何重付控件都不存在
             区别只在看不见的地方:这一屏还活着,后台仍在轮询,对上账会翻成
             Payment Successful(见 LIVE_STATUS / syncTimers)。 -->
        <section v-else-if="step === 'result' || step === 'cancel_review'" class="co-body co-center">
          <template v-if="resultKind === 'success'">
            <div class="co-icon co-icon-ok" aria-hidden="true">
              <svg viewBox="0 0 24 24" width="40" height="40" fill="none"
                   stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
                <path d="M20 6 9 17l-5-5" />
              </svg>
            </div>
            <h1 class="co-h1">Payment Successful</h1>
            <!-- 标题已经说了成功,收尾又说了全额到账 —— 中间不需要第三句同义的话。
                 成功页也不给订单号:钱已经上分,客户没有要去核实的事,
                 订单号只在"结果不确定、需要找客服"的那几页才有意义。 -->
            <div class="co-credited">
              <span class="co-credited-label">Amount Credited</span>
              <span class="co-credited-value">{{ money(session?.credited_amount) }}</span>
              <!-- GCash 的 Ref. No.:客户自己那条 "You have successfully sent..." 短信里
                   是同一个号,拿它就能和 GCash 里的记录对上。拿不到就整行不显示 —— 
                   订单号我们刚从这一页拿掉,不能再摆一个客户对不上的号回来。 -->
              <span v-if="session?.receipt_ref" class="co-credited-ref">Ref. No. {{ session.receipt_ref }}</span>
            </div>
            <!-- 不给「返回商户」按钮:钱已经上分,这页没有任何客户还需要做的事。
                 说满额到账是有底的 —— 走到这一步 evidence.inspect 已经过闸,
                 商户余额也已 creditDeposit 落账(deposit.service:575)。 -->
            <p class="co-close-note">The full amount has been credited to your account. You may close this page.</p>
          </template>

          <template v-else>
            <div class="co-icon co-icon-warn" aria-hidden="true">
              <svg viewBox="0 0 24 24" width="28" height="28" fill="none"
                   stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                <circle cx="12" cy="12" r="9" />
                <line x1="12" y1="8" x2="12" y2="12" />
                <line x1="12" y1="16" x2="12.01" y2="16" />
              </svg>
            </div>
            <!-- 过期不是一个单独的结局,并进来。用 Incomplete 而不是 Failed/Unsuccessful:
                 这条路上我们**不确定**钱有没有离开客户的账户(旧短信可能被回复),
                 说"失败"是在断言一件我们不知道的事。 -->
            <h1 class="co-h1">
              <template v-if="resultKind === 'cancelled'">Payment Cancelled</template>
              <template v-else>Payment Incomplete</template>
            </h1>
            <p class="co-muted">
              <template v-if="resultKind === 'cancelled'">You cancelled this payment.</template>
              <template v-else>Payment status is incomplete.</template>
            </p>
            <!-- 这一页对钱只字不提。我们并不知道客户回没回那条 CASHOUT 短信、
                 扣没扣钱,所以既不说"已扣款",也不说"没扣钱" —— 只把核实的路
                 指给他。这句因此**一直显示**,不带任何条件。 -->
            <p class="co-muted">
              Please contact customer support if payment has been deducted to your account
              to verify the payment status.
            </p>

            <OrderNumber :value="session?.reference" />

            <!-- 没有 Retry:这一页是终点。过期的单后端一定抛 EXPIRED,按钮点下去
                 只会得到一条红字;失败的单要再付,客户回商户那边重新下一笔,
                 那是一个新订单号,跟这一笔无关。 -->
            <a v-if="session?.return_url" class="co-return-link" :href="session.return_url">Return to merchant</a>
            <p v-else-if="resultKind === 'cancelled'" class="co-close-note">You may close this page.</p>
          </template>
        </section>

        <!-- Unknown / transitional step -->
        <section v-else class="co-body co-center">
          <div class="co-spinner" aria-hidden="true"></div>
          <p class="co-muted">Preparing your payment…</p>
        </section>
      </template>

    </div>
  </div>
</template>

<style scoped>
.co-page {
  /* 蓝带 = 头部高度 + 卡片顶部压进去的一段。写成变量,和屏高解耦 ——
     改头部高度时不用再手算那个魔数。 */
  /* 随屏高平滑缩放:矮屏(568)约 76px 不挤,高屏(932)约 130px 才不会让卡片吊在顶上。
     用 clamp 而不是断点,避免某个尺寸上突然跳一下。 */
  --gcash-blue: #0072f0;
  --head-h: clamp(76px, 14vh, 150px);
  --hero-h: calc(var(--head-h) + 93px);
  min-height: 100vh;
  min-height: 100dvh;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 0 16px 32px;
  /* 上方一整块 GCash 蓝,卡片压在它和灰底的交界上 */
  background: linear-gradient(var(--gcash-blue) 0, var(--gcash-blue) var(--hero-h), #f2f4f7 var(--hero-h));
  color: #1f2430;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
}

.co-card {
  width: 100%;
  max-width: 420px;
  margin: 0;
  background: #fff;
  border-radius: 6px;
  box-shadow: 0 8px 28px rgba(10, 30, 80, 0.12);
  overflow: hidden;
}

/* Header */
.co-head {
  height: var(--head-h);
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  flex: none;
}

.co-head-brand {
  font-size: clamp(22px, 6.5vw, 30px);
  font-weight: 800;
  letter-spacing: -0.5px;
  color: #fff;
}

/* Amount summary */
.co-amount { padding: 0; }

/* Body */
.co-body { padding: clamp(16px, 5vw, 24px) clamp(16px, 5.5vw, 24px) clamp(20px, 6vw, 30px); }
.co-center { display: flex; flex-direction: column; align-items: center; text-align: center; gap: 10px; }
.co-h1 { font-size: clamp(17px, 4.6vw, 20px); font-weight: 700; margin: 0 0 12px; color: #101828; }
.co-h1-center { text-align: center; }
.co-field-hint { font-size: 12.5px; color: #b54708; margin: 6px 0 0; }
/* 警告要真的像警告。原来是灰色小字,和普通说明混在一起。 */
.co-help.co-help-warn {
  color: #d92d20;
  font-weight: 700;
  text-align: center;
  margin: 0 auto 12px;
  line-height: 1.5;
  max-width: 30ch;
  font-size: clamp(11.5px, 3.1vw, 12.5px);
}
/* 顶部信息表:给谁付 / 付多少 / 单号 */
.co-summary { margin: 0; padding: clamp(12px, 4vw, 18px) clamp(16px, 5.5vw, 24px); background: #f4f5f7; }
.co-summary-row { display: flex; justify-content: space-between; align-items: baseline; gap: 12px; padding: 5px 0; }
.co-summary-row dt { font-size: 13px; color: #7a8598; margin: 0; }
.co-summary-row dd { font-size: 14px; color: #10203a; font-weight: 600; margin: 0; text-align: right; word-break: break-all; }
/* 金额是这块的视觉重心,上下都要透气 */
.co-summary-amount { padding: 4px 0 9px; }
.co-summary-amount dd { font-size: clamp(18px, 5.4vw, 22px); font-weight: 700; color: var(--gcash-blue); line-height: 1.25; }
.co-field-label { display: block; font-size: 13px; color: #667085; margin: 18px 0 0 8px; text-align: left; }
/* 下划线式输入框(对齐参考版式):去掉方框,只留一条底线。
   用 .co-field.co-field-line 提权重 —— .co-field 定义在后面,同权重会盖掉。 */
.co-field.co-field-line {
  background: transparent;
  border: none;
  border-bottom: 1.5px solid #d0d5dd;
  border-radius: 0;
  padding: 4px 2px;
  margin-top: 2px;
}
.co-field.co-field-line:focus-within { border-bottom-color: var(--gcash-blue); box-shadow: none; }
.co-field.co-field-line { margin-bottom: 46px; }
.co-field.co-field-line .co-field-prefix { background: transparent; border: none; padding-left: 2px; }
.co-wait-sum { font-size: 14px; font-weight: 700; color: #1b64f2; background: #eff4ff; border-radius: 8px; padding: 6px 12px; margin: 2px 0 8px; }
.co-muted { font-size: 14px; color: #667085; line-height: 1.5; margin: 0; }

/* Mobile field */
.co-field {
  display: flex;
  align-items: center;
  border: 1.5px solid #d3d9e2;
  border-radius: 12px;
  overflow: hidden;
  margin-bottom: 10px;
  transition: border-color 0.15s, box-shadow 0.15s;
}
.co-field.co-field-line {
  border: none;
  border-bottom: 1px solid #c9ced6;
  border-radius: 0;
  padding: 0;
  margin: 2px 8px 0;
}
.co-field.co-field-line:focus-within { border-bottom-color: var(--gcash-blue); box-shadow: none; }
.co-field.co-field-line { margin-bottom: 46px; }
.co-field.co-field-line .co-field-prefix {
  background: transparent;
  border: none;
  border-right: 1px solid #d5dae1;
  padding: 8px 14px 8px 6px;
  font-size: 17px;
  color: #344054;
}
.co-field:focus-within { border-color: #1b64f2; box-shadow: 0 0 0 3px rgba(27, 100, 242, 0.14); }
.co-field-err { border-color: #e5484d; }
.co-field-prefix {
  padding: 14px 10px 14px 14px;
  font-size: 17px;
  font-weight: 600;
  color: #475467;
  background: #f6f8fb;
  border-right: 1px solid #e6eaf0;
}
.co-field-input {
  flex: 1;
  min-width: 0;
  border: none;
  outline: none;
  padding: 10px clamp(8px, 3vw, 14px);
  /* 不能低于 16px:iOS Safari 聚焦小于 16px 的输入框会把整页放大 */
  font-size: clamp(16px, 4.6vw, 18px);
  letter-spacing: 1px;
  color: #101828;
  background: transparent;
}

.co-help { font-size: 12.5px; color: #667085; line-height: 1.55; margin: 0 0 14px; }

/* Options */
/* 左右单选(segmented) */
.co-seg { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; margin-bottom: 14px; }
.co-seg.co-seg-single { grid-template-columns: 1fr; }
.co-seg-btn {
  display: flex; flex-direction: column; align-items: center; gap: 4px;
  padding: 14px 10px; border: 1.5px solid #e0e5ee; background: #fff; border-radius: 14px;
  cursor: pointer; font: inherit; color: inherit; transition: border-color 0.15s, box-shadow 0.15s, background 0.15s;
}
.co-seg-btn.on { border-color: #1b64f2; background: #f5f8ff; box-shadow: 0 0 0 3px rgba(27, 100, 242, 0.10); }
.co-seg-btn.dis { opacity: 0.5; cursor: not-allowed; }
.co-seg-name { font-size: 14px; font-weight: 700; color: #101828; }
.co-seg-pay { font-size: 16px; font-weight: 800; color: #1b64f2; }
.co-seg-btn.dis .co-seg-pay { color: #98a2b3; }
.co-detail { border: 1.5px solid #e0e5ee; border-radius: 14px; padding: 12px 14px; margin-bottom: 12px; background: #fbfcfe; }
.co-detail-sub { font-size: 12.5px; color: #667085; margin: 0 0 6px; }


.co-breakdown { margin: 12px 0 0; padding: 10px 0 0; border-top: 1px dashed #e6eaf0; }
.co-row { display: flex; justify-content: space-between; align-items: baseline; padding: 3px 0; font-size: 13.5px; }
.co-row dt { color: #667085; margin: 0; }
.co-row dd { color: #344054; margin: 0; font-variant-numeric: tabular-nums; }
.co-row-strong dt, .co-row-strong dd { font-weight: 700; color: #101828; }

/* Waiting */
.co-timer {
  font-size: 32px;
  font-weight: 700;
  font-variant-numeric: tabular-nums;
  color: #1b64f2;
  letter-spacing: 1px;
}
.co-timer-label { font-size: 12px; color: #7a8598; letter-spacing: 0.3px; margin-bottom: -2px; }
.co-wait-copy { font-size: 13.5px; color: #475467; line-height: 1.7; margin: 4px 0 4px; }
.co-sms-code { color: #1b64f2; font-weight: 800; }

/* Result */
.co-icon {
  width: 56px; height: 56px;
  border-radius: 50%;
  display: flex; align-items: center; justify-content: center;
  margin-bottom: 2px;
}
/* 成功这一枚比别的大一圈:它是整条支付流程的落点,客户扫一眼要先看到它。
   警示图标保持小 —— 那几页真正要读的是下面的字。 */
.co-icon-ok { width: 76px; height: 76px; background: #e7f7ee; color: #12934a; }
.co-icon-warn { background: #fdecec; color: #d92d20; }
.co-sandbox-hint { font-size: 12.5px; color: #98a2b3; }
.co-lang { align-self: flex-end; display: inline-flex; gap: 2px; padding: 2px; border-radius: 999px; background: #f2f4f7; }
.co-lang button {
  border: 0; background: transparent; cursor: pointer;
  padding: 3px 10px; border-radius: 999px;
  font-size: 12px; font-weight: 600; color: #98a2b3;
}
.co-lang button.is-on { background: #fff; color: #344054; box-shadow: 0 1px 2px rgba(16,24,40,.08); }
.co-credited {
  margin-top: 8px;
  padding: 14px 20px;
  background: #f5f8ff;
  border-radius: 12px;
  display: flex;
  flex-direction: column;
  gap: 2px;
  width: 100%;
}
.co-credited-label { font-size: 12px; color: #7a8598; text-transform: uppercase; letter-spacing: 0.6px; }
.co-credited-ref {
  display: block; margin-top: 6px;
  font-family: monospace; font-size: 12px; color: #667085; letter-spacing: .2px;
}
.co-credited-value { font-size: 24px; font-weight: 700; color: #12934a; }
/* 这是一句陈述,不是一个可点的东西。原来是蓝色加粗 —— 在一张已经没有按钮的
   页面上,它就成了最像按钮的那块,客户会去戳它。改成中性灰。 */
.co-close-note {
  margin: 16px 0 0;
  padding-top: 12px;
  border-top: 1px solid #eef1f5;
  color: #98a2b3;
  font-size: 13px;
  line-height: 1.5;
}

/* 矮屏:头部和大留白都收一收 —— 320x568 上等待屏原来要滚到折叠线以下才看得到按钮 */
@media (max-height: 640px) {
  .co-head-brand { font-size: 22px; }
  /* 等待屏在 320x568 上内容比视口高,两个按钮会掉到折叠线以下 ——
     Cancel 是客户唯一的退出口,不该要滚动才找得到。 */
  .co-icon { width: 44px; height: 44px; }
  .co-icon-ok { width: 60px; height: 60px; }
  .co-timer { font-size: 30px; margin: 2px 0; }
  .co-timer-label { font-size: 11px; }
  .co-wait-copy { font-size: 12.5px; line-height: 1.5; margin: 2px 0; }
  .co-wait-sum { margin: 0 0 4px; padding: 4px 10px; }
  .co-center { gap: 6px; }
  .co-body { padding: 16px 18px 22px; }
  .co-field.co-field-line { margin-bottom: 26px; }
}

/* Alerts */
.co-alert {
  margin: 0 0 12px;
  font-size: 13px;
  color: #b42318;
  background: #fef3f2;
  border: 1px solid #fecdca;
  border-radius: 10px;
  padding: 10px 12px;
  line-height: 1.45;
  text-align: left;
}

/* Buttons */
.co-btn {
  display: block;
  width: 88%;
  max-width: 320px;
  min-width: 180px;
  margin: 0 auto;
  padding: clamp(13px, 3.8vw, 16px) 16px;
  border-radius: 999px;
  font-size: clamp(15px, 4.2vw, 17px);
  font-weight: 700;
  letter-spacing: 0.5px;
  border: none;
  cursor: pointer;
  transition: background 0.15s, opacity 0.15s, transform 0.05s;
  font-family: inherit;
}
.co-btn:active { transform: translateY(1px); }
/* 禁用态要读起来像"不可用",而不是"同一个蓝褪了色"。
   原来是 opacity .55,屏幕上就是一个淡蓝主按钮 —— 而它是全屏唯一的行动点,
   客户会反复戳它却不知道为什么没反应。改成中性灰。 */
.co-btn:disabled { background: #f0f2f5; color: #b4bbc6; cursor: not-allowed; }
.co-btn-primary { background: var(--gcash-blue); color: #fff; }
.co-btn-primary:not(:disabled):hover { background: #0060cc; }
.co-return-link { display: inline-block; margin-top: 14px; font-size: 14px; color: #1b64f2; text-decoration: none; font-weight: 600; }
.co-return-link:hover { text-decoration: underline; }
.co-btn-ghost {
  background: #fff;
  color: #475467;
  border: 1.5px solid #d3d9e2;
  margin-top: 6px;
}
.co-btn-ghost:not(:disabled):hover { background: #f6f8fb; }

/* Spinner */
.co-spinner {
  width: 34px; height: 34px;
  border: 3px solid #e4e8ef;
  border-top-color: #1b64f2;
  border-radius: 50%;
  animation: co-spin 0.8s linear infinite;
}
@keyframes co-spin { to { transform: rotate(360deg); } }

/* Footer */

@media (max-width: 380px) {
  .co-h1 { font-size: 17px; }
}
.co-sandbox-badge {
  display: inline-block;
  margin-bottom: 10px;
  padding: 3px 12px;
  border-radius: 999px;
  background: #fef3c7;
  color: #92400e;
  border: 1px solid #fcd34d;
  font-size: 12px;
  font-weight: 800;
  letter-spacing: 2px;
}
</style>
