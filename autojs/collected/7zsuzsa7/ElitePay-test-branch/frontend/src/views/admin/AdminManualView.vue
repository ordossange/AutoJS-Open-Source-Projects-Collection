<template>
  <div class="manual-layout">
    <!-- TOC Sidebar -->
    <nav class="manual-toc">
      <div class="manual-toc-title">{{ isZh ? '目录' : 'Contents' }}</div>
      <a v-for="s in sections" :key="s.id" :href="'#' + s.id"
         :class="['manual-toc-link', { active: activeSection === s.id }]"
         :style="s.level === 2 ? 'padding-left:24px;font-size:12px' : ''">
        {{ isZh ? s.zh : s.en }}
      </a>
    </nav>

    <!-- Content -->
    <div class="manual-content" ref="contentRef" @scroll="onScroll">

      <!-- Header -->
      <div style="display:flex;align-items:center;justify-content:space-between;margin-bottom:24px;flex-wrap:wrap;gap:12px">
        <div>
          <h1 style="font-size:22px;font-weight:700;margin:0">
            {{ isZh ? 'ElitePay 后台管理系统使用手册' : 'ElitePay Admin System — Operations Manual' }}
          </h1>
          <div style="font-size:12px;color:#94a3b8;margin-top:4px">v1.0 · 2026-05</div>
        </div>
        <div style="display:flex;gap:8px">
          <button :class="['lang-btn', { active: isZh }]" @click="setLang('zh-CN')">中文</button>
          <button :class="['lang-btn', { active: !isZh }]" @click="setLang('en-US')">EN</button>
        </div>
      </div>

      <!-- ══════════════════════ 1. System Overview ══════════════════════ -->
      <section id="overview">
        <h2 class="manual-h2">{{ isZh ? '1. 系统概述' : '1. System Overview' }}</h2>
        <template v-if="isZh">
          <p>ElitePay 是一套面向菲律宾市场的代付网关平台，支持通过 GPO 云手机账户、协议模式以及第三方四方支付通道（北斗、银河等）执行代付任务。系统对商户提供标准化 REST API，由后台统一调度、执行、监控。</p>
          <h3 class="manual-h3">整体架构</h3>
          <div class="manual-code">商户 API 请求
    ↓
  [API 网关 / 鉴权]
    ↓
  [代付任务队列] ─── pending → running → success/failed/manual
    ↓                              ↓               ↓
  [GPO 协议模式]          [渠道代付]      [人工处理队列]
  [Geelark 云手机]        北斗 / 银河         Manual Fallback
    ↓
  [状态回调 → 商户 notify_url]</div>
          <h3 class="manual-h3">代付任务状态机</h3>
          <table class="manual-table">
            <thead><tr><th>状态</th><th>说明</th><th>可流转至</th></tr></thead>
            <tbody>
              <tr><td><span class="badge b-pending">pending</span></td><td>等待执行</td><td>running / manual / cancelled</td></tr>
              <tr><td><span class="badge b-running">running</span></td><td>执行中（GPO / 四方已提交）</td><td>success / failed / manual</td></tr>
              <tr><td><span class="badge b-manual">manual</span></td><td>需人工处理</td><td>success / pending / cancelled</td></tr>
              <tr><td><span class="badge b-success">success</span></td><td>代付成功</td><td>—（终态）</td></tr>
              <tr><td><span class="badge b-failed">failed</span></td><td>代付失败</td><td>pending（重试）/ cancelled</td></tr>
              <tr><td><span class="badge b-cancelled">cancelled</span></td><td>已取消</td><td>—（终态）</td></tr>
            </tbody>
          </table>
          <p class="manual-tip">所有状态变更必须通过系统状态机，不可直接修改数据库。成功/取消后系统自动触发商户回调。</p>
        </template>
        <template v-else>
          <p>ElitePay is a payout gateway platform targeting the Philippine market. It supports executing payout tasks via GPO cloud-phone accounts (protocol mode or Geelark), as well as third-party payment channels (Beidou, Galaxy, etc.). Merchants access the system via a standardized REST API; the backend handles scheduling, execution, and monitoring.</p>
          <h3 class="manual-h3">Architecture Overview</h3>
          <div class="manual-code">Merchant API Request
    ↓
  [API Gateway / Auth]
    ↓
  [Payout Task Queue] ─── pending → running → success/failed/manual
    ↓                              ↓               ↓
  [GPO Protocol Mode]      [3rd-Party Gateway]  [Manual Queue]
  [Geelark Cloud Phone]    Beidou / Galaxy      Manual Fallback
    ↓
  [Status Callback → Merchant notify_url]</div>
          <h3 class="manual-h3">Payout Task State Machine</h3>
          <table class="manual-table">
            <thead><tr><th>Status</th><th>Description</th><th>Can transition to</th></tr></thead>
            <tbody>
              <tr><td><span class="badge b-pending">pending</span></td><td>Queued, awaiting execution</td><td>running / manual / cancelled</td></tr>
              <tr><td><span class="badge b-running">running</span></td><td>Submitted to GPO / 3rd-party</td><td>success / failed / manual</td></tr>
              <tr><td><span class="badge b-manual">manual</span></td><td>Requires manual intervention</td><td>success / pending / cancelled</td></tr>
              <tr><td><span class="badge b-success">success</span></td><td>Payout completed successfully</td><td>— (terminal)</td></tr>
              <tr><td><span class="badge b-failed">failed</span></td><td>Payout failed</td><td>pending (retry) / cancelled</td></tr>
              <tr><td><span class="badge b-cancelled">cancelled</span></td><td>Cancelled</td><td>— (terminal)</td></tr>
            </tbody>
          </table>
          <p class="manual-tip">All status changes must go through the system state machine. Never modify the database directly. Merchant callbacks are triggered automatically on success or cancellation.</p>
        </template>
      </section>

      <!-- ══════════════════════ 2. Dashboard ══════════════════════ -->
      <section id="dashboard">
        <h2 class="manual-h2">{{ isZh ? '2. 控制台 Dashboard' : '2. Dashboard' }}</h2>
        <template v-if="isZh">
          <p>控制台提供实时概览，无需操作，刷新页面或进入后台即可看到最新数据。</p>
          <table class="manual-table">
            <thead><tr><th>指标</th><th>说明</th></tr></thead>
            <tbody>
              <tr><td>Pending 待处理</td><td>还未被系统领取的代付任务数</td></tr>
              <tr><td>Running 执行中</td><td>当前正在执行（已提交到 GPO 或四方）的任务数</td></tr>
              <tr><td>Manual 人工处理</td><td>需要人工干预的任务，需及时处理避免超时</td></tr>
              <tr><td>Today Success / Failed</td><td>今日成功/失败任务数量</td></tr>
              <tr><td>Today Volume</td><td>今日代付总金额（₱）</td></tr>
              <tr><td>Total Volume</td><td>全部历史代付总金额</td></tr>
              <tr><td>Active Bindings</td><td>当前活跃的 GPO 设备绑定数</td></tr>
              <tr><td>Protocol Ready</td><td>已配置协议模式（自动代付）的绑定数</td></tr>
            </tbody>
          </table>
          <p class="manual-tip">Manual 数值较高时，请及时前往「运营中心 → 代付任务」或「渠道管理 → 人工队列」处理。</p>
        </template>
        <template v-else>
          <p>The Dashboard gives a real-time operational overview. No actions are taken here — refresh the page to see the latest metrics.</p>
          <table class="manual-table">
            <thead><tr><th>Metric</th><th>Description</th></tr></thead>
            <tbody>
              <tr><td>Pending</td><td>Tasks queued but not yet picked up for execution</td></tr>
              <tr><td>Running</td><td>Tasks actively executing (submitted to GPO or 3rd-party)</td></tr>
              <tr><td>Manual</td><td>Tasks requiring human intervention — handle promptly to avoid SLA breach</td></tr>
              <tr><td>Today Success / Failed</td><td>Today's completed/failed task counts</td></tr>
              <tr><td>Today Volume</td><td>Total payout volume today (₱)</td></tr>
              <tr><td>Total Volume</td><td>All-time cumulative payout volume</td></tr>
              <tr><td>Active Bindings</td><td>Number of currently active GPO device bindings</td></tr>
              <tr><td>Protocol Ready</td><td>Bindings configured for automated protocol-mode payout</td></tr>
            </tbody>
          </table>
          <p class="manual-tip">If the Manual count is elevated, go to Operations → Payout Tasks or Gateway → Manual Queue to clear the backlog.</p>
        </template>
      </section>

      <!-- ══════════════════════ 3. Merchant System ══════════════════════ -->
      <section id="merchants">
        <h2 class="manual-h2">{{ isZh ? '3. 商户系统' : '3. Merchant System' }}</h2>

        <section id="merchants-list">
          <h3 class="manual-h3">{{ isZh ? '3.1 商户管理' : '3.1 Merchants' }}</h3>
          <template v-if="isZh">
            <p>管理接入平台的商户账号，每个商户独立计费、独立 API 密钥、独立余额。</p>
            <table class="manual-table">
              <thead><tr><th>操作</th><th>说明</th></tr></thead>
              <tbody>
                <tr><td>新建商户</td><td>点击「+ Add Merchant」，填写名称、代码（唯一标识）、初始余额。</td></tr>
                <tr><td>编辑</td><td>修改商户名称、费率、状态（active/inactive）。Inactive 商户无法发起新的代付。</td></tr>
                <tr><td>调整余额</td><td>点击「Adjust」，输入金额（正数充值，负数扣减）及备注，操作记录会写入余额日志。</td></tr>
                <tr><td>API 密钥</td><td>每个商户有独立 API Key / Secret，可在商户详情中重置。</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">余额不足时商户代付请求将被直接拒绝（HTTP 402）。建议设置低余额预警。</p>
          </template>
          <template v-else>
            <p>Manages all merchant accounts on the platform. Each merchant has an independent balance, API credentials, and billing configuration.</p>
            <table class="manual-table">
              <thead><tr><th>Action</th><th>Description</th></tr></thead>
              <tbody>
                <tr><td>Create Merchant</td><td>Click "+ Add Merchant", enter name, code (unique identifier), and initial balance.</td></tr>
                <tr><td>Edit</td><td>Modify name, fee rate, or status (active/inactive). Inactive merchants cannot submit new payouts.</td></tr>
                <tr><td>Adjust Balance</td><td>Click "Adjust", enter amount (positive = top-up, negative = deduct) and a remark. The adjustment is logged in Balance Logs.</td></tr>
                <tr><td>API Credentials</td><td>Each merchant has an independent API Key/Secret. Reset via merchant detail.</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">Payout requests from merchants with insufficient balance are rejected immediately (HTTP 402). Consider configuring low-balance alerts.</p>
          </template>
        </section>

        <section id="topups">
          <h3 class="manual-h3">{{ isZh ? '3.2 充值记录' : '3.2 Merchant Topups' }}</h3>
          <template v-if="isZh">
            <p>查看和管理商户的人工充值申请记录。充值审核通过后，余额自动到账并写入余额日志。</p>
            <p>可按商户、状态（pending/approved/rejected）、日期筛选。支持导出记录。</p>
          </template>
          <template v-else>
            <p>View and manage manual top-up requests submitted by merchants. Once approved, the balance is credited automatically and logged in Balance Logs.</p>
            <p>Filter by merchant, status (pending / approved / rejected), or date range. Export is supported.</p>
          </template>
        </section>

        <section id="payment-orders">
          <h3 class="manual-h3">{{ isZh ? '3.3 支付订单' : '3.3 Payment Orders' }}</h3>
          <template v-if="isZh">
            <p>代收订单记录（Deposit），与代付任务相对。记录商户通过 API 发起的收款订单状态。</p>
            <p>字段包括：订单号、商户、金额、状态（pending/success/failed/expired）、回调状态、创建时间。</p>
          </template>
          <template v-else>
            <p>Deposit order records (incoming payments). These are the counterpart to payout tasks — they represent merchant-initiated collection orders.</p>
            <p>Fields include: order number, merchant, amount, status (pending/success/failed/expired), callback status, and timestamp.</p>
          </template>
        </section>
      </section>

      <!-- ══════════════════════ 4. Operations ══════════════════════ -->
      <section id="operations">
        <h2 class="manual-h2">{{ isZh ? '4. 运营中心' : '4. Operations' }}</h2>

        <section id="ops-devices">
          <h3 class="manual-h3">{{ isZh ? '4.1 云手机设备' : '4.1 Cloud Devices' }}</h3>
          <template v-if="isZh">
            <p>管理 Geelark 云手机实例，每台云手机对应一个菲律宾 GCash/Maya 账户，用于执行代付。</p>
            <table class="manual-table">
              <thead><tr><th>字段/操作</th><th>说明</th></tr></thead>
              <tbody>
                <tr><td>设备状态</td><td>online（在线）/ offline（离线）/ busy（执行中）</td></tr>
                <tr><td>绑定账户</td><td>每台设备绑定一个 GPO 账户（手机号 + MPIN）</td></tr>
                <tr><td>协议模式</td><td>绑定是否配置了协议自动代付（绿色标签表示已启用）</td></tr>
                <tr><td>解绑/重绑</td><td>如账户失效，可解绑并重新绑定新账户</td></tr>
                <tr><td>任务历史</td><td>点击设备可查看该设备最近执行的任务列表</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">云手机使用 Android 12 或 Android 15，Android 14 存在兼容问题，请勿使用。</p>
          </template>
          <template v-else>
            <p>Manages Geelark cloud-phone instances. Each cloud phone corresponds to one Philippine GCash/Maya account and is used to execute payouts.</p>
            <table class="manual-table">
              <thead><tr><th>Field / Action</th><th>Description</th></tr></thead>
              <tbody>
                <tr><td>Device Status</td><td>online / offline / busy (executing a task)</td></tr>
                <tr><td>Bound Account</td><td>Each device is bound to one GPO account (phone number + MPIN)</td></tr>
                <tr><td>Protocol Mode</td><td>Whether the binding is configured for automated protocol payout (green badge = enabled)</td></tr>
                <tr><td>Unbind / Rebind</td><td>If an account becomes invalid, unbind and rebind to a new account</td></tr>
                <tr><td>Task History</td><td>Click on a device to view its recent task execution history</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">Use Android 12 or Android 15 for cloud phones. Android 14 has compatibility issues and should not be used.</p>
          </template>
        </section>

        <section id="ops-monitor">
          <h3 class="manual-h3">{{ isZh ? '4.2 自动监控' : '4.2 Auto Monitor' }}</h3>
          <template v-if="isZh">
            <p>实时监控所有 GPO 设备（物理设备 + 云手机）的在线状态与任务执行情况。页面自动刷新，显示每台设备的：</p>
            <ul class="manual-ul">
              <li>当前状态（idle 空闲 / busy 执行中 / offline 离线）</li>
              <li>最近一次心跳时间</li>
              <li>当前正在处理的任务（如有）</li>
              <li>今日成功/失败次数</li>
            </ul>
            <p>监控页面不提供手动操作，仅用于状态巡检。如发现设备长时间离线，请检查 Geelark 后台或联系运维。</p>
          </template>
          <template v-else>
            <p>Real-time monitoring of all GPO devices (physical + cloud phones). The page auto-refreshes and shows for each device:</p>
            <ul class="manual-ul">
              <li>Current status: idle / busy (executing) / offline</li>
              <li>Last heartbeat timestamp</li>
              <li>Current task being processed (if any)</li>
              <li>Today's success/failure count</li>
            </ul>
            <p>This page is read-only — for status inspection only. If a device is offline for an extended period, check the Geelark dashboard or contact operations.</p>
          </template>
        </section>

        <section id="ops-tasks">
          <h3 class="manual-h3">{{ isZh ? '4.3 代付任务' : '4.3 Payout Tasks' }}</h3>
          <template v-if="isZh">
            <p>代付任务列表是日常运营最核心的页面。可按状态、商户、设备、日期筛选。</p>
            <h4 class="manual-h4">任务操作</h4>
            <table class="manual-table">
              <thead><tr><th>操作</th><th>条件</th><th>说明</th></tr></thead>
              <tbody>
                <tr><td>Force Success</td><td>manual / pending / running</td><td>人工确认已付款，强制标记成功并触发商户回调</td></tr>
                <tr><td>Retry（重新排队）</td><td>manual / failed</td><td>将任务重置为 pending，等待系统重新执行</td></tr>
                <tr><td>Cancel</td><td>非 success/cancelled 的任务</td><td>取消任务，触发商户回调（失败回调）</td></tr>
                <tr><td>北斗代付</td><td>pending / manual</td><td>手动指定使用北斗通道提交代付，选择凭证后执行</td></tr>
                <tr><td>银河代付</td><td>pending / manual</td><td>手动指定使用银河通道提交代付，选择凭证后执行</td></tr>
                <tr><td>Resend Callback</td><td>success / failed / cancelled</td><td>重新向商户 notify_url 发送回调通知</td></tr>
              </tbody>
            </table>
            <h4 class="manual-h4">任务详情</h4>
            <p>点击任务编号进入详情页，可查看完整信息：账户、金额、费用、执行结果、回调状态、执行日志（每一步操作记录）。</p>
            <p class="manual-tip">「执行日志」记录任务生命周期中所有关键节点（创建、领取、提交、回调等），排查问题时优先查看此处。</p>
          </template>
          <template v-else>
            <p>The payout task list is the most critical daily operations page. Filter by status, merchant, device, or date range.</p>
            <h4 class="manual-h4">Task Actions</h4>
            <table class="manual-table">
              <thead><tr><th>Action</th><th>When available</th><th>Description</th></tr></thead>
              <tbody>
                <tr><td>Force Success</td><td>manual / pending / running</td><td>Manually confirm payment sent; marks task success and triggers merchant callback</td></tr>
                <tr><td>Retry (Requeue)</td><td>manual / failed</td><td>Resets task to pending so the system can re-attempt execution</td></tr>
                <tr><td>Cancel</td><td>Any non-terminal status</td><td>Cancels the task and sends a failure callback to the merchant</td></tr>
                <tr><td>Beidou Payout</td><td>pending / manual</td><td>Manually submit to the Beidou channel; select a credential then execute</td></tr>
                <tr><td>Galaxy Payout</td><td>pending / manual</td><td>Manually submit to the Galaxy channel; select a credential then execute</td></tr>
                <tr><td>Resend Callback</td><td>success / failed / cancelled</td><td>Re-send the callback notification to the merchant's notify_url</td></tr>
              </tbody>
            </table>
            <h4 class="manual-h4">Task Detail</h4>
            <p>Click a task number to open the detail view, which shows the full record: account, amount, fee, result, callback status, and the complete execution log.</p>
            <p class="manual-tip">The execution log records every key lifecycle event (created, claimed, submitted, callback, etc.). Always check this first when troubleshooting.</p>
          </template>
        </section>

        <section id="ops-receiver">
          <h3 class="manual-h3">{{ isZh ? '4.4 收款账户' : '4.4 Receiver Accounts' }}</h3>
          <template v-if="isZh">
            <p>管理系统内注册的收款账户（GPO 绑定账户的对外信息）。字段包括账户号码、账户名称、所属渠道（GCash/Maya）、所在区域、状态。</p>
            <p>收款账户与云手机设备绑定后方可执行代付，状态需为 active。</p>
          </template>
          <template v-else>
            <p>Manages the receiving accounts registered in the system (the externally-visible information for GPO-bound accounts). Fields include: account number, account name, channel (GCash/Maya), region, and status.</p>
            <p>A receiver account must be bound to a cloud-phone device and set to active before it can execute payouts.</p>
          </template>
        </section>
      </section>

      <!-- ══════════════════════ 5. Partner System ══════════════════════ -->
      <section id="partner">
        <h2 class="manual-h2">{{ isZh ? '5. 代理系统' : '5. Partner System' }}</h2>

        <section id="partner-providers">
          <h3 class="manual-h3">{{ isZh ? '5.1 账户供应商' : '5.1 Account Providers' }}</h3>
          <template v-if="isZh">
            <p>管理提供 GPO 账户来源的供应商信息（如代理商、运营商）。每个供应商关联若干 GPO 账户，在账户归属统计和结算时使用。</p>
          </template>
          <template v-else>
            <p>Manages suppliers that provide GPO accounts (e.g., agents, operators). Each provider is linked to a set of GPO accounts and is used for attribution and settlement calculations.</p>
          </template>
        </section>

        <section id="partner-agents">
          <h3 class="manual-h3">{{ isZh ? '5.2 代理商' : '5.2 Agents' }}</h3>
          <template v-if="isZh">
            <p>代理商是平台的业务合作伙伴，负责招募商户和管理 GPO 账户资源。后台可管理：</p>
            <ul class="manual-ul">
              <li>代理商基本信息（名称、联系方式、分润比例）</li>
              <li>绑定的 GPO 账户数量与余额</li>
              <li>累计代付量与分润金额</li>
            </ul>
          </template>
          <template v-else>
            <p>Agents are business partners who recruit merchants and manage GPO account resources. The admin can manage:</p>
            <ul class="manual-ul">
              <li>Agent profile (name, contact, commission rate)</li>
              <li>Number and balance of bound GPO accounts</li>
              <li>Cumulative payout volume and commission earned</li>
            </ul>
          </template>
        </section>

        <section id="partner-settlements">
          <h3 class="manual-h3">{{ isZh ? '5.3 结算记录' : '5.3 Settlements' }}</h3>
          <template v-if="isZh">
            <p>代理商与平台之间的结算记录，按周期（日/周/月）汇总代付量、手续费分润、净结算金额。可按代理商、时间段筛选，支持导出。</p>
          </template>
          <template v-else>
            <p>Settlement records between agents and the platform, summarized by period (daily/weekly/monthly): payout volume, commission split, and net settlement amount. Filter by agent or time range; export supported.</p>
          </template>
        </section>
      </section>

      <!-- ══════════════════════ 6. Channel Management ══════════════════════ -->
      <section id="gateway">
        <h2 class="manual-h2">{{ isZh ? '6. 渠道管理' : '6. Channel Management' }}</h2>
        <template v-if="isZh">
          <p>渠道管理模块负责与第三方支付通道的对接配置。目前已接入北斗支付（Beidou）和银河系统（Galaxy），未来可扩展更多通道。</p>
          <div class="manual-code">商户代付请求
    ↓
  [路由规则匹配] ← 按金额范围 / 商户 / 优先级自动选择通道
    ↓
  [选定通道（Provider）]
    ↓
  [使用对应凭证调用三方 API]
    ↓
  [三方回调 → 系统自动更新任务状态]</div>
        </template>
        <template v-else>
          <p>The Channel Management module manages all third-party channel integrations. Currently integrated: Beidou (北斗支付) and Galaxy (銀河系統). Additional channels can be added in the future.</p>
          <div class="manual-code">Merchant Payout Request
    ↓
  [Routing Rule Match] ← Selects channel by amount range / merchant / priority
    ↓
  [Selected Provider (Channel)]
    ↓
  [Call 3rd-party API with matching credential]
    ↓
  [3rd-party Callback → System auto-updates task status]</div>
        </template>

        <section id="gateway-providers">
          <h3 class="manual-h3">{{ isZh ? '6.1 支付通道 (Providers)' : '6.1 Payment Providers' }}</h3>
          <template v-if="isZh">
            <p>登记系统支持的第三方支付通道基本信息。</p>
            <table class="manual-table">
              <thead><tr><th>字段</th><th>说明</th></tr></thead>
              <tbody>
                <tr><td>Code</td><td>系统内部唯一代码（如 <code>beidou</code>、<code>galaxy</code>），用于路由和代码引用</td></tr>
                <tr><td>Name</td><td>显示名称（如 北斗支付、銀河系統）</td></tr>
                <tr><td>Type</td><td>通道类型：both（代付+代收）/ payout only / deposit only</td></tr>
                <tr><td>Status</td><td>active = 可用；inactive = 停用（不影响已有凭证和规则，但不会被路由选中）</td></tr>
                <tr><td>Notes</td><td>备注（如 API 版本、限制说明）</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">通道基本信息仅作登记用途，真正控制代付行为的是「凭证」和「路由规则」。</p>
          </template>
          <template v-else>
            <p>Registers the basic profile of each supported third-party payment channel.</p>
            <table class="manual-table">
              <thead><tr><th>Field</th><th>Description</th></tr></thead>
              <tbody>
                <tr><td>Code</td><td>Unique internal code (e.g., <code>beidou</code>, <code>galaxy</code>); used in routing logic and code references</td></tr>
                <tr><td>Name</td><td>Display name (e.g., Beidou Payment, Galaxy System)</td></tr>
                <tr><td>Type</td><td>Channel capability: both (payout+deposit) / payout only / deposit only</td></tr>
                <tr><td>Status</td><td>active = usable; inactive = disabled (existing credentials/rules are unaffected, but the channel won't be selected by routing)</td></tr>
                <tr><td>Notes</td><td>Remarks (API version, limits, etc.)</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">Provider records are informational. Payout behavior is actually controlled by Credentials and Routing Rules.</p>
          </template>
        </section>

        <section id="gateway-credentials">
          <h3 class="manual-h3">{{ isZh ? '6.2 通道凭证 (Credentials)' : '6.2 Provider Credentials' }}</h3>
          <template v-if="isZh">
            <p>凭证存储调用三方 API 所需的密钥信息（加密保存，写入后不可读取明文）。一个通道可有多套凭证（不同商户账号、不同限额账号等）。</p>
            <table class="manual-table">
              <thead><tr><th>字段</th><th>说明</th></tr></thead>
              <tbody>
                <tr><td>Provider</td><td>所属通道（北斗 / 银河 / 其他）</td></tr>
                <tr><td>Label</td><td>凭证标识名，便于区分（如「北斗-主账号」「银河-备用」）</td></tr>
                <tr><td>External ID</td><td>三方平台分配的商户 ID（merchantId），用于回调匹配，必填</td></tr>
                <tr><td>Merchant ID</td><td>若凭证仅限某商户使用，填入商户 ID；留空=所有商户可用</td></tr>
                <tr><td>Credentials JSON</td><td>API 密钥 JSON，写入后即加密，无法再查看</td></tr>
                <tr><td>Status</td><td>active / inactive</td></tr>
              </tbody>
            </table>
            <h4 class="manual-h4">北斗凭证 JSON 格式</h4>
            <div class="manual-code">{{ beidouCredJson }}</div>
            <h4 class="manual-h4">银河凭证 JSON 格式</h4>
            <div class="manual-code">{{ galaxyCredJson }}</div>
            <p class="manual-tip">凭证一旦保存即加密，如需更新密钥请使用「Re-key」功能重新写入，不能查看旧值。</p>
          </template>
          <template v-else>
            <p>Credentials store the API keys required to call third-party APIs (encrypted at rest; plaintext is never readable after saving). One provider can have multiple credential sets (different merchant accounts, different quota accounts, etc.).</p>
            <table class="manual-table">
              <thead><tr><th>Field</th><th>Description</th></tr></thead>
              <tbody>
                <tr><td>Provider</td><td>Which channel this credential belongs to</td></tr>
                <tr><td>Label</td><td>Human-readable name to identify the credential (e.g., "Beidou-Main", "Galaxy-Backup")</td></tr>
                <tr><td>External ID</td><td>The merchantId assigned by the third-party platform; required for callback matching</td></tr>
                <tr><td>Merchant ID</td><td>If this credential is restricted to one merchant, enter their ID; blank = usable by all merchants</td></tr>
                <tr><td>Credentials JSON</td><td>API key JSON — encrypted immediately on save; plaintext cannot be retrieved later</td></tr>
                <tr><td>Status</td><td>active / inactive</td></tr>
              </tbody>
            </table>
            <h4 class="manual-h4">Beidou Credential JSON</h4>
            <div class="manual-code">{{ beidouCredJson }}</div>
            <h4 class="manual-h4">Galaxy Credential JSON</h4>
            <div class="manual-code">{{ galaxyCredJson }}</div>
            <p class="manual-tip">Credentials are encrypted on save. To update a key, use the "Re-key" function to write new values — you cannot read the old ones.</p>
          </template>
        </section>

        <section id="gateway-bindings">
          <h3 class="manual-h3">{{ isZh ? '6.3 商户绑定 (Bindings)' : '6.3 Merchant Bindings' }}</h3>
          <template v-if="isZh">
            <p>商户绑定定义哪个商户可以使用哪个通道，以及该通道的金额范围、优先级。</p>
            <table class="manual-table">
              <thead><tr><th>字段</th><th>说明</th></tr></thead>
              <tbody>
                <tr><td>Merchant</td><td>绑定的商户</td></tr>
                <tr><td>Provider</td><td>绑定的支付通道</td></tr>
                <tr><td>Channel Type</td><td>payout（代付）/ deposit（代收）</td></tr>
                <tr><td>Priority</td><td>数字越小优先级越高（1 最高）。同一商户有多个绑定时，按优先级依次尝试</td></tr>
                <tr><td>Amount Range</td><td>最小/最大金额限制，超出范围的任务不会使用此绑定</td></tr>
                <tr><td>Status</td><td>active = 启用；inactive = 停用（路由时跳过）</td></tr>
              </tbody>
            </table>
          </template>
          <template v-else>
            <p>Merchant bindings define which channel a given merchant can use, along with the amount range and priority for that channel.</p>
            <table class="manual-table">
              <thead><tr><th>Field</th><th>Description</th></tr></thead>
              <tbody>
                <tr><td>Merchant</td><td>The bound merchant</td></tr>
                <tr><td>Provider</td><td>The bound payment channel</td></tr>
                <tr><td>Channel Type</td><td>payout / deposit</td></tr>
                <tr><td>Priority</td><td>Lower number = higher priority (1 = highest). When a merchant has multiple bindings, they are tried in priority order</td></tr>
                <tr><td>Amount Range</td><td>Min/max amount limits — tasks outside this range won't use this binding</td></tr>
                <tr><td>Status</td><td>active = enabled; inactive = disabled (skipped during routing)</td></tr>
              </tbody>
            </table>
          </template>
        </section>

        <section id="gateway-routing">
          <h3 class="manual-h3">{{ isZh ? '6.4 路由规则 (Routing Rules)' : '6.4 Routing Rules' }}</h3>
          <template v-if="isZh">
            <p>全局路由规则，优先于商户绑定，用于跨商户的统一路由策略。路由匹配逻辑：</p>
            <ol class="manual-ol">
              <li>优先匹配有商户 ID 限制的规则（精确匹配）</li>
              <li>再匹配全局规则（无商户 ID 限制）</li>
              <li>同等条件下，优先级数字小的先匹配</li>
              <li>金额范围必须满足（min_amount ≤ 请求金额 ≤ max_amount）</li>
            </ol>
            <p><strong>Dry Run 功能：</strong>点击「Dry Run」可模拟某个金额在当前规则配置下会匹配到哪个通道，方便验证规则配置是否正确。</p>
            <p class="manual-tip">路由规则属于第一阶段架构配置能力，当前系统尚未完全启用自动路由，手动代付（北斗/银河按钮）是主要执行方式。</p>
          </template>
          <template v-else>
            <p>Global routing rules take precedence over merchant bindings and define cross-merchant routing strategies. Matching logic:</p>
            <ol class="manual-ol">
              <li>Merchant-specific rules (with a merchant ID) are matched first</li>
              <li>Global rules (no merchant ID restriction) are matched next</li>
              <li>Within the same tier, lower priority number wins</li>
              <li>The amount must fall within min_amount ≤ request ≤ max_amount</li>
            </ol>
            <p><strong>Dry Run:</strong> Click "Dry Run" to simulate which channel a given amount would be routed to under the current configuration — useful for validating rule setup.</p>
            <p class="manual-tip">Routing rules are Phase 1 architecture configuration. Automatic routing is not yet fully active; manual payout (Beidou/Galaxy buttons) is the primary execution method.</p>
          </template>
        </section>

        <section id="gateway-fees">
          <h3 class="manual-h3">{{ isZh ? '6.5 费率规则 (Fee Rules)' : '6.5 Fee Rules' }}</h3>
          <template v-if="isZh">
            <p>配置各通道的手续费计算规则，支持固定费、百分比费、混合费三种模式。</p>
            <table class="manual-table">
              <thead><tr><th>类型</th><th>计算方式</th><th>示例</th></tr></thead>
              <tbody>
                <tr><td>Fixed（固定费）</td><td>每笔固定收取</td><td>每笔 ₱5.00</td></tr>
                <tr><td>Percent（百分比）</td><td>按金额比例收取</td><td>金额 × 0.5%</td></tr>
                <tr><td>Mixed（混合）</td><td>固定 + 百分比，取较大值或叠加</td><td>₱2.00 + 0.3%</td></tr>
              </tbody>
            </table>
            <p>还可设置 Min Fee（最低费用）和 Max Fee（最高费用）对计算结果进行上下限约束。</p>
            <p><strong>费率计算器：</strong>在页面底部输入通道和金额，可实时预览费用计算结果，方便对账和报价。</p>
          </template>
          <template v-else>
            <p>Configures fee calculation rules for each channel. Supports three modes: fixed, percentage, and mixed.</p>
            <table class="manual-table">
              <thead><tr><th>Type</th><th>Calculation</th><th>Example</th></tr></thead>
              <tbody>
                <tr><td>Fixed</td><td>Flat fee per transaction</td><td>₱5.00 per transaction</td></tr>
                <tr><td>Percent</td><td>Percentage of transaction amount</td><td>Amount × 0.5%</td></tr>
                <tr><td>Mixed</td><td>Fixed + percentage combined</td><td>₱2.00 + 0.3%</td></tr>
              </tbody>
            </table>
            <p>Optional Min Fee and Max Fee cap the calculated result to a floor and ceiling.</p>
            <p><strong>Fee Calculator:</strong> Enter a channel and amount at the bottom of the page to preview the computed fee in real time — useful for reconciliation and quoting.</p>
          </template>
        </section>

        <section id="gateway-manual">
          <h3 class="manual-h3">{{ isZh ? '6.6 人工处理队列' : '6.6 Manual Fallback Queue' }}</h3>
          <template v-if="isZh">
            <p>当代付任务无法通过自动化流程完成时（账户异常、通道超时、需人工确认），系统将任务转入人工队列。</p>
            <h4 class="manual-h4">处理流程</h4>
            <ol class="manual-ol">
              <li>进入「渠道管理 → 人工队列」，查看 <span class="badge b-pending">waiting</span> 状态的任务</li>
              <li>点击「Claim」领取任务（状态变为 processing，记录操作人）</li>
              <li>人工登录对应支付平台完成代付</li>
              <li>点击「Resolve」，选择结果：
                <ul>
                  <li><strong>Success</strong>：代付成功，可上传凭证 URL</li>
                  <li><strong>Failed</strong>：代付失败，填写原因</li>
                  <li><strong>Skip</strong>：跳过（暂不处理，保留在队列）</li>
                </ul>
              </li>
              <li>提交后，系统自动更新代付任务状态并触发商户回调</li>
            </ol>
            <p class="manual-tip">Waiting 状态的任务每隔一段时间会有 Telegram 告警通知，请及时处理，避免商户超时投诉。</p>
          </template>
          <template v-else>
            <p>When a payout task cannot be completed automatically (account anomaly, channel timeout, manual confirmation required), the system moves it to the manual queue.</p>
            <h4 class="manual-h4">Processing Steps</h4>
            <ol class="manual-ol">
              <li>Go to Gateway → Manual Queue, find tasks in <span class="badge b-pending">waiting</span> status</li>
              <li>Click "Claim" to take ownership (status → processing, operator recorded)</li>
              <li>Log in to the relevant payment platform and complete the payout manually</li>
              <li>Click "Resolve" and select the outcome:
                <ul>
                  <li><strong>Success</strong>: Payout sent; optionally upload an evidence URL</li>
                  <li><strong>Failed</strong>: Payout failed; enter the reason</li>
                  <li><strong>Skip</strong>: Defer processing; task remains in queue</li>
                </ul>
              </li>
              <li>On submit, the system updates the payout task status and triggers the merchant callback</li>
            </ol>
            <p class="manual-tip">Waiting tasks trigger a Telegram alert after a timeout period. Process them promptly to avoid merchant SLA breaches.</p>
          </template>
        </section>

        <section id="gateway-beidou">
          <h3 class="manual-h3">{{ isZh ? '6.7 北斗代付操作' : '6.7 Beidou Payout Operations' }}</h3>
          <template v-if="isZh">
            <h4 class="manual-h4">手动执行代付</h4>
            <ol class="manual-ol">
              <li>进入代付任务列表，找到 <span class="badge b-pending">pending</span> 或 <span class="badge b-manual">manual</span> 状态的任务</li>
              <li>点击「北斗代付」（紫色按钮）</li>
              <li>在弹窗中选择要使用的北斗凭证（需提前在「通道凭证」中配置）</li>
              <li>点击「Submit」，系统调用北斗 API 提交代付，任务状态变为 running</li>
              <li>等待北斗回调（通常 1-10 分钟），系统自动更新状态</li>
            </ol>
            <h4 class="manual-h4">签名规则（技术参考）</h4>
            <div class="manual-code">1. 过滤 null/undefined 字段
2. 按 ASCII 升序排列 key
3. 拼接: key=value&key=value&...
4. 末尾追加: &{secretKey}（注意：直接拼接，不加 = 号）
5. MD5(上述字符串) 转小写十六进制</div>
            <h4 class="manual-h4">代付状态映射</h4>
            <table class="manual-table">
              <thead><tr><th>北斗状态码</th><th>系统状态</th></tr></thead>
              <tbody>
                <tr><td>3</td><td>success（成功）</td></tr>
                <tr><td>4 / 5</td><td>failed（失败）</td></tr>
                <tr><td>2</td><td>manual（人工处理）</td></tr>
                <tr><td>1</td><td>running（处理中，等待回调）</td></tr>
              </tbody>
            </table>
          </template>
          <template v-else>
            <h4 class="manual-h4">Manual Execution</h4>
            <ol class="manual-ol">
              <li>Go to the payout task list and find a task in <span class="badge b-pending">pending</span> or <span class="badge b-manual">manual</span> status</li>
              <li>Click "Beidou Payout" (purple button)</li>
              <li>Select the Beidou credential to use (must be pre-configured in Provider Credentials)</li>
              <li>Click "Submit" — the system calls the Beidou API; the task status changes to running</li>
              <li>Wait for the Beidou callback (typically 1–10 minutes); the system updates the status automatically</li>
            </ol>
            <h4 class="manual-h4">Signature Algorithm (Technical Reference)</h4>
            <div class="manual-code">1. Filter out null/undefined fields
2. Sort keys in ASCII ascending order
3. Concatenate: key=value&amp;key=value&amp;...
4. Append: &amp;{secretKey}  (direct append, no = sign)
5. MD5(above string) → lowercase hex</div>
            <h4 class="manual-h4">Status Mapping</h4>
            <table class="manual-table">
              <thead><tr><th>Beidou Status Code</th><th>System Status</th></tr></thead>
              <tbody>
                <tr><td>3</td><td>success</td></tr>
                <tr><td>4 / 5</td><td>failed</td></tr>
                <tr><td>2</td><td>manual</td></tr>
                <tr><td>1</td><td>running (awaiting callback)</td></tr>
              </tbody>
            </table>
          </template>
        </section>

        <section id="gateway-galaxy">
          <h3 class="manual-h3">{{ isZh ? '6.8 银河代付操作' : '6.8 Galaxy Payout Operations' }}</h3>
          <template v-if="isZh">
            <h4 class="manual-h4">手动执行代付</h4>
            <p>操作步骤与北斗一致，点击「银河代付」（蓝色按钮），选择银河凭证后提交。</p>
            <h4 class="manual-h4">渠道映射</h4>
            <table class="manual-table">
              <thead><tr><th>收款渠道</th><th>bank 参数</th><th>特殊说明</th></tr></thead>
              <tbody>
                <tr><td>GCash</td><td>gcash</td><td>bank_card_name / remark 均填手机号</td></tr>
                <tr><td>Maya (PayMaya)</td><td>PMP</td><td>bank_card_name 填收款人姓名</td></tr>
              </tbody>
            </table>
            <h4 class="manual-h4">签名规则（技术参考）</h4>
            <div class="manual-code">1. 过滤 null 和空字符串字段（排除 sign 本身）
2. 按 ASCII 升序排列 key
3. 拼接: key=value&key=value&...
4. 末尾追加: &key={secretKey}（注意：使用 &key= 格式）
5. MD5(上述字符串) 转小写十六进制</div>
            <h4 class="manual-h4">代付状态映射</h4>
            <table class="manual-table">
              <thead><tr><th>银河状态码</th><th>系统状态</th></tr></thead>
              <tbody>
                <tr><td>5</td><td>success（成功）</td></tr>
                <tr><td>3 / 0</td><td>failed（失败）</td></tr>
                <tr><td>其他</td><td>running（等待）</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">银河回调使用 FormData（application/x-www-form-urlencoded）格式，回调响应需返回大写 "SUCCESS"。</p>
          </template>
          <template v-else>
            <h4 class="manual-h4">Manual Execution</h4>
            <p>Same steps as Beidou — click "Galaxy Payout" (blue button), select a Galaxy credential, and submit.</p>
            <h4 class="manual-h4">Channel Mapping</h4>
            <table class="manual-table">
              <thead><tr><th>Payment Channel</th><th>bank param</th><th>Notes</th></tr></thead>
              <tbody>
                <tr><td>GCash</td><td>gcash</td><td>bank_card_name and remark must both be set to the phone number</td></tr>
                <tr><td>Maya (PayMaya)</td><td>PMP</td><td>bank_card_name is set to the recipient's real name</td></tr>
              </tbody>
            </table>
            <h4 class="manual-h4">Signature Algorithm (Technical Reference)</h4>
            <div class="manual-code">1. Filter null and empty string fields (exclude sign itself)
2. Sort keys in ASCII ascending order
3. Concatenate: key=value&amp;key=value&amp;...
4. Append: &amp;key={secretKey}  (use &amp;key= format)
5. MD5(above string) → lowercase hex</div>
            <h4 class="manual-h4">Status Mapping</h4>
            <table class="manual-table">
              <thead><tr><th>Galaxy Status Code</th><th>System Status</th></tr></thead>
              <tbody>
                <tr><td>5</td><td>success</td></tr>
                <tr><td>3 / 0</td><td>failed</td></tr>
                <tr><td>other</td><td>running (waiting)</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">Galaxy callbacks use FormData (application/x-www-form-urlencoded) format. The callback response must return uppercase "SUCCESS".</p>
          </template>
        </section>
      </section>

      <!-- ══════════════════════ 7. Logs ══════════════════════ -->
      <section id="logs">
        <h2 class="manual-h2">{{ isZh ? '7. 日志系统' : '7. Logs' }}</h2>
        <template v-if="isZh">
          <table class="manual-table">
            <thead><tr><th>日志类型</th><th>内容</th><th>常用场景</th></tr></thead>
            <tbody>
              <tr><td>余额日志</td><td>商户余额所有变动（充值、代付扣费、退款）</td><td>对账、余额异常排查</td></tr>
              <tr><td>回调日志</td><td>系统向商户 notify_url 发送的每次回调记录</td><td>商户说没收到回调、重复回调排查</td></tr>
              <tr><td>任务日志</td><td>代付任务关键节点的操作记录（创建/领取/提交/完成）</td><td>任务异常排查、审计</td></tr>
              <tr><td>API 日志</td><td>商户调用平台 API 的请求/响应记录</td><td>商户对接问题排查、安全审计</td></tr>
              <tr><td>登录日志</td><td>管理员后台登录记录（IP、时间、结果）</td><td>安全审计、异常登录告警</td></tr>
            </tbody>
          </table>
          <p>所有日志支持按时间段、商户（或管理员）、状态筛选，日志数据只读，不可删除。</p>
        </template>
        <template v-else>
          <table class="manual-table">
            <thead><tr><th>Log Type</th><th>Contents</th><th>Common Use Cases</th></tr></thead>
            <tbody>
              <tr><td>Balance Logs</td><td>All merchant balance changes (top-ups, payout deductions, refunds)</td><td>Reconciliation, balance discrepancy investigation</td></tr>
              <tr><td>Callback Logs</td><td>Every callback sent by the system to a merchant's notify_url</td><td>Merchant reports missing callback; duplicate callback investigation</td></tr>
              <tr><td>Task Logs</td><td>Key lifecycle events for each payout task</td><td>Task anomaly investigation, audit trail</td></tr>
              <tr><td>API Logs</td><td>Request/response records for all merchant API calls</td><td>Merchant integration debugging, security audit</td></tr>
              <tr><td>Login Logs</td><td>Admin login records (IP, timestamp, result)</td><td>Security audit, abnormal login detection</td></tr>
            </tbody>
          </table>
          <p>All logs support filtering by time range, merchant (or admin), and status. Log data is read-only and cannot be deleted.</p>
        </template>
      </section>

      <!-- ══════════════════════ 8. System Management ══════════════════════ -->
      <section id="system">
        <h2 class="manual-h2">{{ isZh ? '8. 系统管理' : '8. System Management' }}</h2>

        <section id="system-settings">
          <h3 class="manual-h3">{{ isZh ? '8.1 系统设置' : '8.1 System Settings' }}</h3>
          <template v-if="isZh">
            <p>全局系统参数配置，包括：</p>
            <ul class="manual-ul">
              <li>代付任务超时时间（超时后自动转 manual）</li>
              <li>回调重试次数和间隔</li>
              <li>最大并发任务数</li>
              <li>手续费默认费率</li>
              <li>Telegram 告警开关和阈值</li>
            </ul>
            <p class="manual-tip">修改系统设置立即生效，无需重启服务，但请谨慎操作，错误参数可能影响全局代付流程。</p>
          </template>
          <template v-else>
            <p>Global system parameters, including:</p>
            <ul class="manual-ul">
              <li>Payout task timeout (tasks auto-transition to manual after timeout)</li>
              <li>Callback retry count and interval</li>
              <li>Maximum concurrent task count</li>
              <li>Default fee rate</li>
              <li>Telegram alert toggle and thresholds</li>
            </ul>
            <p class="manual-tip">Changes take effect immediately without a service restart. Exercise caution — incorrect parameters can affect the entire payout flow.</p>
          </template>
        </section>

        <section id="system-regions">
          <h3 class="manual-h3">{{ isZh ? '8.2 区域概览' : '8.2 Region Overview' }}</h3>
          <template v-if="isZh">
            <p>展示各区域（如 Metro Manila、Cebu、Davao 等）的代付任务分布、成功率、设备在线情况。用于区域层面的运营监控和资源调配。</p>
          </template>
          <template v-else>
            <p>Displays payout task distribution, success rates, and device online status broken down by region (e.g., Metro Manila, Cebu, Davao). Used for regional-level operational monitoring and resource allocation.</p>
          </template>
        </section>

        <section id="system-schedulers">
          <h3 class="manual-h3">{{ isZh ? '8.3 定时任务状态' : '8.3 Scheduler Status' }}</h3>
          <template v-if="isZh">
            <p>查看后台所有定时任务的运行状态和最近执行记录：</p>
            <table class="manual-table">
              <thead><tr><th>任务</th><th>频率</th><th>作用</th></tr></thead>
              <tbody>
                <tr><td>Task Dispatcher</td><td>每 30 秒</td><td>从 pending 队列领取任务分配给空闲设备</td></tr>
                <tr><td>Timeout Checker</td><td>每 2 分钟</td><td>检查超时的 running 任务，转为 manual</td></tr>
                <tr><td>Callback Retry</td><td>每 5 分钟</td><td>重试发送失败的商户回调</td></tr>
                <tr><td>Device Heartbeat</td><td>每分钟</td><td>检查设备心跳，标记离线设备</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">如某个定时任务长时间未执行或报错，请联系技术人员检查 Node.js 进程是否正常。</p>
          </template>
          <template v-else>
            <p>View the run status and recent execution history of all backend scheduled jobs:</p>
            <table class="manual-table">
              <thead><tr><th>Job</th><th>Frequency</th><th>Purpose</th></tr></thead>
              <tbody>
                <tr><td>Task Dispatcher</td><td>Every 30s</td><td>Picks up pending tasks and assigns them to idle devices</td></tr>
                <tr><td>Timeout Checker</td><td>Every 2 min</td><td>Detects running tasks that have timed out and moves them to manual</td></tr>
                <tr><td>Callback Retry</td><td>Every 5 min</td><td>Retries failed merchant callback deliveries</td></tr>
                <tr><td>Device Heartbeat</td><td>Every 1 min</td><td>Checks device heartbeats and marks offline devices</td></tr>
              </tbody>
            </table>
            <p class="manual-tip">If a scheduled job hasn't run in a long time or is erroring, contact engineering to check the Node.js process.</p>
          </template>
        </section>

        <section id="system-telegram">
          <h3 class="manual-h3">{{ isZh ? '8.4 Telegram 机器人' : '8.4 Telegram Bot' }}</h3>
          <template v-if="isZh">
            <p>配置 Telegram Bot 告警，当以下事件发生时推送通知到指定群组：</p>
            <ul class="manual-ul">
              <li>代付任务转入 manual 状态</li>
              <li>人工队列积压超过阈值（默认 5 条）</li>
              <li>设备离线超过指定时长</li>
              <li>商户余额低于预警线</li>
              <li>四方通道回调失败</li>
            </ul>
            <p>配置项：Bot Token、Chat ID（可为群组 ID）、告警开关、各类告警阈值。</p>
          </template>
          <template v-else>
            <p>Configure Telegram Bot alerts. Notifications are pushed to a specified group when the following events occur:</p>
            <ul class="manual-ul">
              <li>A payout task transitions to manual status</li>
              <li>Manual queue backlog exceeds threshold (default: 5 items)</li>
              <li>A device goes offline for longer than a configured duration</li>
              <li>Merchant balance falls below alert threshold</li>
              <li>Third-party channel callback fails</li>
            </ul>
            <p>Configuration: Bot Token, Chat ID (can be a group ID), alert toggle, and per-event thresholds.</p>
          </template>
        </section>
      </section>

      <!-- ══════════════════════ 9. Daily SOP ══════════════════════ -->
      <section id="sop">
        <h2 class="manual-h2">{{ isZh ? '9. 日常运营 SOP' : '9. Daily Operations SOP' }}</h2>

        <section id="sop-morning">
          <h3 class="manual-h3">{{ isZh ? '9.1 每日巡检' : '9.1 Daily Inspection' }}</h3>
          <template v-if="isZh">
            <ol class="manual-ol">
              <li>查看控制台：确认 Running / Pending 数量正常，Manual 为 0 或尽快清空</li>
              <li>检查「自动监控」：确认活跃设备数量在预期范围内</li>
              <li>检查「人工队列」：有 waiting 任务立即处理</li>
              <li>检查「回调日志」：有 failed 回调记录需手动重发</li>
              <li>确认各通道（北斗/银河）余额充足（可通过任务详情页查询余额）</li>
            </ol>
          </template>
          <template v-else>
            <ol class="manual-ol">
              <li>Check Dashboard: Confirm Running/Pending counts are normal; Manual should be 0 or cleared ASAP</li>
              <li>Check Auto Monitor: Confirm the active device count is within expected range</li>
              <li>Check Manual Queue: Process any waiting tasks immediately</li>
              <li>Check Callback Logs: Manually resend any failed callbacks</li>
              <li>Verify channel balances (Beidou/Galaxy) are sufficient (query via task detail page)</li>
            </ol>
          </template>
        </section>

        <section id="sop-failed">
          <h3 class="manual-h3">{{ isZh ? '9.2 失败任务处理' : '9.2 Handling Failed Tasks' }}</h3>
          <template v-if="isZh">
            <ol class="manual-ol">
              <li>进入「代付任务」，筛选 <span class="badge b-failed">failed</span> 状态</li>
              <li>点击任务查看「执行日志」，确认失败原因（账户余额不足？通道拒绝？超时？）</li>
              <li>判断是否可重试：
                <ul>
                  <li>余额不足 → 充值后点「Retry」</li>
                  <li>通道拒绝 → 换另一个通道手动代付（北斗/银河按钮）</li>
                  <li>账户异常 → 检查设备状态，如账户已封禁则取消任务通知商户</li>
                </ul>
              </li>
              <li>如确认无法完成：点「Cancel」，触发商户失败回调，商户自行退款给用户</li>
            </ol>
          </template>
          <template v-else>
            <ol class="manual-ol">
              <li>Go to Payout Tasks, filter by <span class="badge b-failed">failed</span> status</li>
              <li>Click the task and review the execution log to identify the failure reason (insufficient balance? channel rejection? timeout?)</li>
              <li>Determine if retry is viable:
                <ul>
                  <li>Insufficient balance → Top up, then click "Retry"</li>
                  <li>Channel rejected → Switch channels using the manual Beidou/Galaxy buttons</li>
                  <li>Account anomaly → Check device status; if account is banned, cancel the task and notify the merchant</li>
                </ul>
              </li>
              <li>If completion is impossible: click "Cancel" to trigger a failure callback; the merchant refunds the end user</li>
            </ol>
          </template>
        </section>

        <section id="sop-credential">
          <h3 class="manual-h3">{{ isZh ? '9.3 凭证轮换（更新密钥）' : '9.3 Credential Rotation' }}</h3>
          <template v-if="isZh">
            <ol class="manual-ol">
              <li>在三方平台重置 API 密钥，获取新的 secretKey 等信息</li>
              <li>进入「通道凭证」，找到对应凭证行</li>
              <li>点击「Re-key」，将新凭证 JSON 粘贴到文本框，点击提交</li>
              <li>旧密钥立即失效，新密钥生效</li>
              <li>测试一笔代付任务验证凭证可用性</li>
            </ol>
            <p class="manual-tip">密钥轮换期间，如有进行中的代付任务（running），等待完成后再轮换，避免回调验签失败。</p>
          </template>
          <template v-else>
            <ol class="manual-ol">
              <li>Reset the API key on the third-party platform and obtain the new secretKey</li>
              <li>Go to Provider Credentials, find the relevant credential row</li>
              <li>Click "Re-key", paste the new credentials JSON, and submit</li>
              <li>The old key is immediately invalidated; the new key takes effect</li>
              <li>Run a test payout task to verify the new credential works</li>
            </ol>
            <p class="manual-tip">If there are running tasks during rotation, wait for them to complete first — rotating mid-flight can cause callback signature verification failures.</p>
          </template>
        </section>

        <section id="sop-reconcile">
          <h3 class="manual-h3">{{ isZh ? '9.4 对账流程' : '9.4 Reconciliation' }}</h3>
          <template v-if="isZh">
            <ol class="manual-ol">
              <li>在三方平台导出当日代付流水</li>
              <li>在「代付任务」按日期+通道筛选，导出系统记录</li>
              <li>以「商户订单号（merchant_order_no）」或「三方订单号（provider_order_id）」对比</li>
              <li>差异情况：
                <ul>
                  <li>系统成功但三方无记录：检查 API 返回，可能是网络超时未提交</li>
                  <li>三方成功但系统显示 running：可能回调未到达，手动 Force Success</li>
                  <li>三方失败但系统无记录：检查签名和账号配置</li>
                </ul>
              </li>
              <li>使用「费率计算器」核验手续费是否与三方账单一致</li>
            </ol>
          </template>
          <template v-else>
            <ol class="manual-ol">
              <li>Export the day's payout records from the third-party platform</li>
              <li>In Payout Tasks, filter by date + channel and export the system records</li>
              <li>Match records using merchant_order_no or provider_order_id</li>
              <li>Discrepancy scenarios:
                <ul>
                  <li>System shows success but 3rd-party has no record: Check API response — likely a network timeout that prevented submission</li>
                  <li>3rd-party shows success but system shows running: Callback probably didn't arrive — manually Force Success</li>
                  <li>3rd-party shows failure but nothing in system: Check signature configuration and account setup</li>
                </ul>
              </li>
              <li>Use the Fee Calculator to verify that fee amounts match the third-party statement</li>
            </ol>
          </template>
        </section>
      </section>

      <div style="margin-top:48px;padding-top:16px;border-top:1px solid #e2e8f0;font-size:12px;color:#94a3b8;text-align:center">
        ElitePay Admin Manual · v1.0 · {{ isZh ? '仅供内部运营人员使用，请勿对外分享' : 'For authorized personnel only — do not distribute externally' }}
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue';
import { useI18n } from 'vue-i18n';

const { locale } = useI18n();
const contentRef = ref(null);
const activeSection = ref('overview');

const isZh = computed(() => String(locale.value || 'en-US').toLowerCase().startsWith('zh'));

function setLang(lang) {
  locale.value = lang;
  try { localStorage.setItem('gw_locale', lang); } catch {}
}

const beidouCredJson = `{
  "merchantId": "your_merchant_id",
  "secretKey":  "your_secret_key",
  "baseUrl":    "https://api.beidou-example.com"
}`;

const galaxyCredJson = `{
  "merchant":  "your_merchant_code",
  "secretKey": "your_secret_key",
  "baseUrl":   "https://api.galaxy-example.com"
}`;

const sections = [
  { id: 'overview',           en: '1. System Overview',       zh: '1. 系统概述',      level: 1 },
  { id: 'dashboard',          en: '2. Dashboard',             zh: '2. 控制台',        level: 1 },
  { id: 'merchants',          en: '3. Merchant System',       zh: '3. 商户系统',      level: 1 },
  { id: 'merchants-list',     en: '3.1 Merchants',            zh: '3.1 商户管理',     level: 2 },
  { id: 'topups',             en: '3.2 Topups',               zh: '3.2 充值记录',     level: 2 },
  { id: 'payment-orders',     en: '3.3 Payment Orders',       zh: '3.3 支付订单',     level: 2 },
  { id: 'operations',         en: '4. Operations',            zh: '4. 运营中心',      level: 1 },
  { id: 'ops-devices',        en: '4.1 Cloud Devices',        zh: '4.1 云手机设备',   level: 2 },
  { id: 'ops-monitor',        en: '4.2 Auto Monitor',         zh: '4.2 自动监控',     level: 2 },
  { id: 'ops-tasks',          en: '4.3 Payout Tasks',         zh: '4.3 代付任务',     level: 2 },
  { id: 'ops-receiver',       en: '4.4 Receiver Accounts',    zh: '4.4 收款账户',     level: 2 },
  { id: 'partner',            en: '5. Partner System',        zh: '5. 代理系统',      level: 1 },
  { id: 'partner-providers',  en: '5.1 Account Providers',    zh: '5.1 账户供应商',   level: 2 },
  { id: 'partner-agents',     en: '5.2 Agents',               zh: '5.2 代理商',       level: 2 },
  { id: 'partner-settlements',en: '5.3 Settlements',          zh: '5.3 结算记录',     level: 2 },
  { id: 'gateway',            en: '6. Channel Management',    zh: '6. 渠道管理',      level: 1 },
  { id: 'gateway-providers',  en: '6.1 Providers',            zh: '6.1 支付通道',     level: 2 },
  { id: 'gateway-credentials',en: '6.2 Credentials',          zh: '6.2 通道凭证',     level: 2 },
  { id: 'gateway-bindings',   en: '6.3 Bindings',             zh: '6.3 商户绑定',     level: 2 },
  { id: 'gateway-routing',    en: '6.4 Routing Rules',        zh: '6.4 路由规则',     level: 2 },
  { id: 'gateway-fees',       en: '6.5 Fee Rules',            zh: '6.5 费率规则',     level: 2 },
  { id: 'gateway-manual',     en: '6.6 Manual Queue',         zh: '6.6 人工队列',     level: 2 },
  { id: 'gateway-beidou',     en: '6.7 Beidou',               zh: '6.7 北斗代付',     level: 2 },
  { id: 'gateway-galaxy',     en: '6.8 Galaxy',               zh: '6.8 银河代付',     level: 2 },
  { id: 'logs',               en: '7. Logs',                  zh: '7. 日志系统',      level: 1 },
  { id: 'system',             en: '8. System Management',     zh: '8. 系统管理',      level: 1 },
  { id: 'system-settings',    en: '8.1 Settings',             zh: '8.1 系统设置',     level: 2 },
  { id: 'system-regions',     en: '8.2 Region Overview',      zh: '8.2 区域概览',     level: 2 },
  { id: 'system-schedulers',  en: '8.3 Schedulers',           zh: '8.3 定时任务',     level: 2 },
  { id: 'system-telegram',    en: '8.4 Telegram Bot',         zh: '8.4 Telegram',     level: 2 },
  { id: 'sop',                en: '9. Daily SOP',             zh: '9. 日常运营SOP',   level: 1 },
  { id: 'sop-morning',        en: '9.1 Daily Inspection',     zh: '9.1 每日巡检',     level: 2 },
  { id: 'sop-failed',         en: '9.2 Failed Tasks',         zh: '9.2 失败任务处理', level: 2 },
  { id: 'sop-credential',     en: '9.3 Credential Rotation',  zh: '9.3 凭证轮换',     level: 2 },
  { id: 'sop-reconcile',      en: '9.4 Reconciliation',       zh: '9.4 对账流程',     level: 2 },
];

function onScroll() {
  if (!contentRef.value) return;
  const scrollTop = contentRef.value.scrollTop + 80;
  for (let i = sections.length - 1; i >= 0; i--) {
    const el = contentRef.value.querySelector('#' + sections[i].id);
    if (el && el.offsetTop <= scrollTop) {
      activeSection.value = sections[i].id;
      break;
    }
  }
}
</script>

<style scoped>
.manual-layout {
  display: grid;
  grid-template-columns: 200px 1fr;
  gap: 0;
  height: calc(100vh - 64px);
  overflow: hidden;
}

.manual-toc {
  overflow-y: auto;
  border-right: 1px solid #e2e8f0;
  padding: 16px 0;
  background: #f8fafc;
  position: sticky;
  top: 0;
}
.manual-toc-title {
  font-size: 11px;
  font-weight: 700;
  text-transform: uppercase;
  color: #94a3b8;
  letter-spacing: 0.06em;
  padding: 0 14px 8px;
}
.manual-toc-link {
  display: block;
  padding: 4px 14px;
  font-size: 12px;
  color: #475569;
  text-decoration: none;
  border-radius: 0;
  transition: background 0.1s, color 0.1s;
  line-height: 1.5;
}
.manual-toc-link:hover { background: #e2e8f0; color: #1e293b; }
.manual-toc-link.active { color: #2563eb; font-weight: 600; background: #eff6ff; }

.manual-content {
  overflow-y: auto;
  padding: 24px 32px 48px;
  max-width: 900px;
}

.manual-h2 {
  font-size: 18px;
  font-weight: 700;
  color: #1e293b;
  margin: 32px 0 12px;
  padding-bottom: 8px;
  border-bottom: 2px solid #e2e8f0;
}
.manual-h3 {
  font-size: 15px;
  font-weight: 600;
  color: #334155;
  margin: 20px 0 8px;
}
.manual-h4 {
  font-size: 13px;
  font-weight: 600;
  color: #475569;
  margin: 14px 0 6px;
}

.manual-table {
  width: 100%;
  border-collapse: collapse;
  font-size: 13px;
  margin: 10px 0;
}
.manual-table th {
  background: #f1f5f9;
  color: #374151;
  font-weight: 600;
  text-align: left;
  padding: 7px 12px;
  border: 1px solid #e2e8f0;
}
.manual-table td {
  padding: 6px 12px;
  border: 1px solid #e2e8f0;
  vertical-align: top;
  line-height: 1.5;
}
.manual-table tr:nth-child(even) td { background: #fafafa; }

.manual-code {
  background: #0f172a;
  color: #e2e8f0;
  border-radius: 6px;
  padding: 12px 16px;
  font-family: monospace;
  font-size: 12px;
  white-space: pre-wrap;
  margin: 8px 0;
  line-height: 1.6;
}

.manual-tip {
  background: #fffbeb;
  border-left: 3px solid #f59e0b;
  padding: 8px 12px;
  font-size: 13px;
  color: #92400e;
  border-radius: 0 4px 4px 0;
  margin: 8px 0;
}

.manual-ul, .manual-ol {
  font-size: 13px;
  padding-left: 20px;
  line-height: 1.8;
  color: #374151;
}
.manual-ul li, .manual-ol li { margin-bottom: 2px; }
.manual-ul ul, .manual-ol ul { margin-top: 4px; }

p { font-size: 13px; line-height: 1.7; color: #374151; margin: 6px 0; }

.badge {
  display: inline-block;
  padding: 1px 8px;
  border-radius: 4px;
  font-size: 11px;
  font-weight: 600;
}
.b-pending  { background: #fef3c7; color: #92400e; }
.b-running  { background: #dbeafe; color: #1e40af; }
.b-manual   { background: #fce7f3; color: #9d174d; }
.b-success  { background: #dcfce7; color: #14532d; }
.b-failed   { background: #fee2e2; color: #7f1d1d; }
.b-cancelled{ background: #f1f5f9; color: #475569; }

.lang-btn {
  padding: 4px 12px;
  border: 1px solid #cbd5e1;
  border-radius: 4px;
  background: #fff;
  font-size: 12px;
  cursor: pointer;
  color: #475569;
}
.lang-btn.active {
  background: #2563eb;
  color: #fff;
  border-color: #2563eb;
}

@media (max-width: 768px) {
  .manual-layout {
    grid-template-columns: 1fr;
    height: auto;
  }
  .manual-toc {
    display: none;
  }
  .manual-content {
    padding: 16px;
    max-width: 100%;
  }
}
</style>
