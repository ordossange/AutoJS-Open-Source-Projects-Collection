// market-auto.js — 纯逻辑脚本（由油猴加载器通过 @require 从 Cloudflare Pages 加载）
// 更新此文件并推送到 Cloudflare Pages 后，油猴脚本无需改动即可获得新逻辑。

(function () {
  'use strict';

  // 防止重复注入：用 window 标记而非 document 属性。
  // 游戏用 document.write 重写 document，document 属性会丢失导致二次注入双实例；
  // window 在重写时保留，能真正保证单实例（真正跳转新页面时 window 重置，干净重启）。
  if (window.__marketAutoRunning) return;
  window.__marketAutoRunning = true;
  document.documentElement.setAttribute('data-market-auto', '1');

  // 脚本版本（面板展示；与油猴脚本头 @version 保持一致）
  const MA_VERSION = '1.8.0';

  // ---------------- 配置 ----------------
  const DEFAULTS = {
    enabled: true,        // 总开关
    interval: 60,         // 心跳间隔（秒）：定期检查一次，各动作按自身周期执行
    coinPeriod: 900,      // 领代币周期（秒）：15 分钟，正好累积到上限 30
    basePeriod: 300,      // 领基础包周期（秒）：5 分钟冷却
    shelfPeriod: 900,     // 买限购包周期（秒）：15 分钟货架重置
    openPeriod: 60,       // 开包检查周期（秒）：有待开包即开
    claimCoins: true,     // 领取代币
    claimBase: true,      // 领基础包（×5）
    claimFree: true,      // 领世界巨星包（达 990 级时）
    buyBlue: true,        // 购买限购卡包·蓝色稀有档（shelf-blue）
    buyPurple: true,      // 购买限购卡包·紫色超大稀有档（shelf-purple）
    buyGold: true,        // 购买限购卡包·金色世界巨星档（shelf-gold）
    buyHero: true,        // 购买限购卡包·英雄包（hero-offer，每轮限购3包）
    buyWish: true,        // 购买限购卡包·许愿包（data-mini="wish:*"，每轮限购1包）
    autoOpenPacks: true,  // 连抽开包（走 #baseBatchButton 五连抽/N连抽，不受每日限次）
    claimLevelReward: true, // 自动领取升级奖励（升级宝箱，主页）
    showPanel: true,      // 显示悬浮面板
    runOnEnable: false,   // 打开(启用)开关后立即执行一次
  };
  let cfg = loadCfg();
  if (cfg.interval < 60) cfg.interval = 60; // 确保默认心跳已调长
  let running = !!cfg.enabled;
  let timer = null;
  let logs = [];
  let claimRecords = loadRecords('claims'); // 领取记录
  let buyRecords = loadRecords('buys');     // 购买记录
  let lastState = { coins: '-', packs: '-', time: '-' };
  const lastRun = { coin: 0, base: 0, shelf: 0, open: 0, reward: 0 }; // 各动作上次成功执行的时间戳

  function loadCfg() {
    const c = { ...DEFAULTS };
    for (const k of Object.keys(DEFAULTS)) {
      try {
        const v = GM_getValue('cfg.' + k, undefined);
        if (v !== undefined) c[k] = v;
      } catch (_) { /* 忽略读取失败 */ }
    }
    return c;
  }
  function saveCfg() {
    for (const k of Object.keys(cfg)) {
      try { GM_setValue('cfg.' + k, cfg[k]); } catch (_) { /* 忽略写入失败 */ }
    }
  }

  // ---------------- 记录持久化 ----------------
  function loadRecords(key) {
    try {
      const raw = GM_getValue('records.' + key, '[]');
      const arr = JSON.parse(raw);
      return Array.isArray(arr) ? arr : [];
    } catch (_) { return []; }
  }
  function saveRecords(key, arr) {
    try { GM_setValue('records.' + key, JSON.stringify(arr.slice(-200))); } catch (_) { /* 忽略写入失败 */ }
  }
  function addRecord(type, text) {
    const ts = new Date().toLocaleString('zh-CN', { hour12: false });
    const rec = { t: ts, text };
    if (type === 'claim') {
      claimRecords.push(rec);
      if (claimRecords.length > 200) claimRecords = claimRecords.slice(-200);
      saveRecords('claims', claimRecords);
    } else if (type === 'buy') {
      buyRecords.push(rec);
      if (buyRecords.length > 200) buyRecords = buyRecords.slice(-200);
      saveRecords('buys', buyRecords);
    }
  }
  function log(msg) {
    const t = new Date().toLocaleTimeString('zh-CN', { hour12: false });
    logs.push('[' + t + '] ' + msg);
    if (logs.length > 60) logs = logs.slice(-60);
    renderPanel();
  }
  const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

  // 卡包等级识别。
  // 蓝/紫/金是 shelf-blue / shelf-purple / shelf-gold；
  // 英雄包 shelf='normal' 但带 hero-offer 类（kind.heroOnly），每轮限购3包，靠 hero-offer 识别。
  // 许愿包 shelf 可能是 normal，没有专门 class，靠 canvas[data-mini] 前缀（wish:）识别，
  // 并用 .offer-name 含「许愿」兜底（不同语言/版本下 class 可能变化）。
  const TIERS = {
    blue:   { cls: 'shelf-blue',   cfg: 'buyBlue',   name: '稀有' },
    purple: { cls: 'shelf-purple', cfg: 'buyPurple', name: '超大稀有' },
    gold:   { cls: 'shelf-gold',   cfg: 'buyGold',   name: '世界巨星' },
    hero:   { cls: 'hero-offer',   cfg: 'buyHero',   name: '英雄' },
    wish:   { mini: 'wish:',       cfg: 'buyWish',   name: '许愿', nameKw: '许愿' },
  };
  function tierOfOffer(o) {
    const mini = o.querySelector('canvas[data-mini]')?.getAttribute('data-mini') || '';
    const name = (o.querySelector('.offer-name')?.textContent || '').trim();
    // 先按 mini 前缀/名字识别带专用标识的包（许愿包 shelf 可能是 normal，无专门 class）
    for (const k of Object.keys(TIERS)) {
      const t = TIERS[k];
      if (t.mini && (mini.indexOf(t.mini) === 0 || (t.nameKw && name.indexOf(t.nameKw) >= 0))) return k;
    }
    // 再按 class 识别蓝/紫/金/英雄
    for (const k of Object.keys(TIERS)) {
      const t = TIERS[k];
      if (t.cls && o.classList.contains(t.cls)) return k;
    }
    return null;
  }

  // ---------------- 核心逻辑 ----------------
  // 连抽开包走 #baseBatchButton（中文界面：基础包显示「N连抽」，其他包显示「五连抽」），
  // 消耗的是「待开卡包」库存，不受每日限次。每日限次的是 #openAllButton（「今日已用」），已弃用。
  // 站点流程：点连抽 → 结果页逐张展示 → 汇总弹窗 #allSheet(#pullFinish) → 关闭回主页。

  // 连抽开包：点击 #baseBatchButton，反复抽到没有可连抽的包为止。
  // 不受每日限次；当前包不足五连（或愿望包）时会自动从托盘切换到可连抽的包。
  async function openPacksByBatch() {
    // 关闭「连抽汇总」弹窗并等待其真正移除（close 事件是异步的）
    async function closeSheet() {
      const sh = document.getElementById('allSheet');
      if (!sh) return;
      const finish = [...sh.querySelectorAll('button')].find((b) => b.id === 'pullFinish' || /完成|查看结果|关闭|知道了|确定/.test(b.textContent || ''));
      if (finish && !finish.disabled) finish.click(); else sh.close?.();
      for (let k = 0; k < 20 && document.getElementById('allSheet'); k++) await sleep(150);
    }
    // 结果页停在「查看结果/返回开包」时，点它推进到主页（可能随后弹出汇总弹窗）
    async function leaveResult() {
      const again = document.getElementById('againButton');
      if (again && again.offsetParent && /查看结果|返回开包|完成/.test(again.textContent || '')) {
        again.click(); await sleep(400);
      }
    }
    // 从托盘读取所有包及数量（实时读取，托盘会随货架刷新变化）
    function trayPacks() {
      return [...document.querySelectorAll('#tray [data-pack]')].map((s) => {
        const key = s.dataset.pack || '';
        const id = key.split(':')[0];
        const count = Number((s.querySelector('.tray-count')?.textContent || '0').replace(/[^\d]/g, '')) || 0;
        return { key, id, count, el: s };
      });
    }
    // 找出一个可连抽的包：基础包需≥1，其它需≥5，仅排除愿望包(wish，站点不允许连抽)。
    // 英雄包(hero)也参与连抽。优先级：基础包优先(N连抽一次开完)，其次数量多的包(能多抽几轮)。
    function batchable(p) {
      if (!p || p.count <= 0) return false;
      if (p.id === 'wish') return false; // 站点不允许愿望包连抽
      return p.id === 'base' ? p.count >= 1 : p.count >= 5;
    }
    function pickPack() {
      const packs = trayPacks().filter(batchable);
      packs.sort((a, b) => (a.id === 'base' ? -1 : 0) - (b.id === 'base' ? -1 : 0) || b.count - a.count);
      return packs[0] || null;
    }
    // 确保连抽按钮可用；不行就切换包。返回是否成功使按钮可用。
    async function ensureBatchable() {
      const btn = document.getElementById('baseBatchButton');
      if (btn && !btn.hidden && !btn.disabled) return true;
      const target = pickPack();
      if (!target) return false; // 所有包都不足连抽门槛
      target.el.click();
      // 等待切换动画完成、连抽按钮解锁
      for (let i = 0; i < 24; i++) {
        await sleep(200);
        const b = document.getElementById('baseBatchButton');
        if (b && !b.hidden && !b.disabled) return true;
      }
      return false;
    }

    let total = 0;
    let noProgress = 0; // 连续无进展轮数，兜底防止死循环
    // 基础包「N连抽」会一次抽完全部基础包；非基础包「五连抽」每次 5 张，需多轮。
    // 待开库存先于结果展示扣减，所以「待开归零」不能当完成信号，必须以弹窗/结果页完成按钮为准。
    for (let round = 0; round < 120; round++) {
      // 确保在主页（上一轮可能停在结果页/汇总弹窗）
      await closeSheet();
      await leaveResult();
      const homeBtn = document.getElementById('homeButton');
      if (homeBtn && !homeBtn.classList.contains('selected')) { homeBtn.click(); await sleep(600); }

      // 当前包不可连抽时自动切换到可连抽的包；没有可连抽的包就结束
      if (!(await ensureBatchable())) break;

      const btn = document.getElementById('baseBatchButton');
      const before = Number((document.body.innerText.match(/待开\s*(\d+)/) || [])[1] || 0);
      btn.click();
      await sleep(300);

      // 等待本轮完成：汇总弹窗出现，或结果页出现「查看结果/返回开包」。上限 ~50s。
      for (let i = 0; i < 200; i++) {
        await sleep(250);
        if (document.getElementById('allSheet')) break;
        const again = document.getElementById('againButton');
        if (again && again.offsetParent && /查看结果|返回开包/.test(again.textContent || '')) break;
      }

      // 收尾：关弹窗 → 离开结果页 → 再关一次可能出现的弹窗 → 回主页
      await closeSheet();
      await leaveResult();
      await closeSheet();
      if (homeBtn && !homeBtn.classList.contains('selected')) { homeBtn.click(); await sleep(500); }

      const after = Number((document.body.innerText.match(/待开\s*(\d+)/) || [])[1] || 0);
      if (before > 0 && after < before) total += before - after;
      // 没减少不代表结束——可能是切包动画未完成，让下一轮 ensureBatchable 再试；
      // 连续多轮无进展才停止（用 progress 计数兜底）。
      if (!(before > 0 && after < before)) {
        if (++noProgress >= 3) break;
      } else noProgress = 0;
    }
    return total;
  }

  // 关闭升级奖励收据弹窗。收据开在通用 <dialog id="dialog"> 里（站点 openDialog().showModal()），
  // 关闭按钮是 #dialogBody form[method=dialog] button.claim「知道了」；#levelDialog 只是无关的隐藏 div。
  // 站点的 collectLevelCoins() 有 dialog.open 守卫：弹窗没关时再点宝箱会被直接忽略，
  // 所以必须确认弹窗真正关闭（open===false）后才能进入下一轮，否则会空转卡死。
  async function closeReceiptDialog(dlg) {
    if (!dlg || !dlg.open) return true;
    const body = dlg.querySelector('#dialogBody') || dlg;
    const btn = body.querySelector('form[method="dialog"] button.claim')
      || [...body.querySelectorAll('button')].find((b) => /知道了|确定|领取|OK|确认/.test(b.textContent || ''));
    if (btn && !btn.disabled) btn.click();
    for (let i = 0; i < 20 && dlg.open; i++) await sleep(100);
    if (dlg.open) { try { dlg.close(); } catch (_) {} await sleep(150); } // 兜底强制关闭
    return !dlg.open;
  }

  // 主页阶段：仅自动领取升级奖励（按钮只在主页可见）。开包不在此处，已移到 tick 收尾阶段，
  // 保证领取/买包主流程先执行完，且开包异常不会波及它们。
  async function rewardPhase(actions, now) {
    const homeBtn = document.getElementById('homeButton');
    const onHome = !!homeBtn?.classList.contains('selected');

    // 待领取档数可从宝箱 aria-label 读取（即使按钮隐藏），用于判断是否值得切主页
    const chest0 = document.getElementById('levelChest');
    const label0 = chest0?.getAttribute('aria-label') || chest0?.getAttribute('title') || '';
    const rewardN = Number((label0.match(/待领取\s*(\d+)/) || [])[1] || 0);

    if (!cfg.claimLevelReward || rewardN <= 0) return; // 无奖励可领，不切主页

    // 切到主页（仅在确实有奖励时）
    if (homeBtn && !onHome) { homeBtn.click(); await sleep(800); }

    // 自动领取升级奖励：点宝箱 → <dialog id="dialog"> 收据弹窗 → 点「知道了」并等它真正关闭。
    if (cfg.claimLevelReward) {
      let guard = 0;
      while (guard++ < 30) {
        const chest = document.getElementById('levelChest');
        if (!chest || chest.disabled) break;
        const label = chest.getAttribute('aria-label') || '';
        const n = Number((label.match(/待领取\s*(\d+)/) || [])[1] || 0);
        if (n <= 0) break; // 待领取归零，停止（防渲染延迟导致空转记假记录）

        // 若上一轮残留未关闭的收据弹窗，先关掉，否则本次宝箱点击会被站点守卫忽略
        const dlg = document.getElementById('dialog');
        if (dlg && dlg.open && !(await closeReceiptDialog(dlg))) break;

        chest.click();

        // 领取是异步 transact()，轮询等收据弹窗出现（最多 ~8s），不依赖固定 sleep
        let receipt = null;
        for (let i = 0; i < 40; i++) {
          await sleep(200);
          const d = document.getElementById('dialog');
          if (d && d.open) { receipt = d; break; }
        }
        if (!receipt) break; // 没等到弹窗（领取失败/宝箱已空），停止避免空转

        // 点「知道了」并确认弹窗真正关闭；关不掉就停止，避免下一轮被 dialog.open 守卫卡死
        if (!(await closeReceiptDialog(receipt))) break;

        actions.push('领升级奖励×' + n);
        addRecord('claim', '[升级奖励] 领取 ' + n + ' 档');
        lastRun.reward = now;
      }
    }
  }

  async function tick() {
    const actions = [];

    const now = Date.now();
    const due = (key, period) => now - lastRun[key] >= period * 1000;
    let gotNewPacks = false; // 本轮是否通过领取/购买拿到了新卡包（拿到则立即触发开包）

    // 主页阶段：仅升级奖励（有事才切主页），独立于开包
    try { await rewardPhase(actions, now); } catch (e) { log('升级奖励阶段异常：' + e.message); }

    // 确保在市场页
    const grid0 = document.getElementById('marketGrid');
    if (!grid0 || !grid0.offsetParent) {
      const mb = document.getElementById('marketButton');
      if (mb && !mb.disabled) { mb.click(); await sleep(700); }
    }
    if (!document.getElementById('marketGrid') || !document.getElementById('marketGrid').offsetParent) {
      if (running) log('市场未就绪（检查是否已登录）');
      // 即使市场未就绪，主页阶段记录 still 有效
      if (actions.length) log(actions.join('、'));
      return;
    }

    // 1) 领代币（每 15 分钟，累积接近上限 30 时领取）
    if (cfg.claimCoins && due('coin', cfg.coinPeriod)) {
      const t = document.getElementById('takeCoins');
      if (t && !t.disabled) {
        const before = Number(document.getElementById('walletBadge')?.textContent || 0);
        t.click(); lastRun.coin = now; await sleep(350);
        const after = Number(document.getElementById('walletBadge')?.textContent || 0);
        const amount = after - before;
        actions.push('领代币 +' + amount);
        addRecord('claim', '代币 +' + amount + '（余额 ' + after + '）');
      }
    }

    // 2) 领基础包（每 5 分钟，配合冷却）
    if (cfg.claimBase && due('base', cfg.basePeriod)) {
      const b = document.querySelector('button[data-base]');
      if (b && !b.disabled) {
        b.click(); lastRun.base = now; gotNewPacks = true; actions.push('领基础包×5'); await sleep(500);
        addRecord('claim', '基础包 ×5（免费领取）');
      }
    }

    // 3) 领世界巨星包（达标时，即时）
    if (cfg.claimFree) {
      const f = document.querySelector('button[data-free]');
      if (f && !f.disabled) { f.click(); gotNewPacks = true; actions.push('领巨星包'); await sleep(500); addRecord('claim', '世界巨星包 ×1（免费领取）'); }
    }

    // 4) 购买限购卡包（每 15 分钟，配合货架重置），按等级开关分别控制
    if (due('shelf', cfg.shelfPeriod) && (cfg.buyBlue || cfg.buyPurple || cfg.buyGold || cfg.buyHero || cfg.buyWish)) {
      const grid = document.getElementById('marketGrid');
      // 匹配「限N包」，排除「不限量」与「已售罄/剩0包」，并按等级开关过滤
      const limited = [...grid.querySelectorAll('.offer')].filter((o) => {
        const size = (o.querySelector('.coin-size')?.textContent || '').trim();
        const btn = o.querySelector('button.claim');
        if (!/^限\d+包$/.test(size) || !btn || btn.disabled) return false;
        const tier = tierOfOffer(o);
        return tier ? cfg[TIERS[tier].cfg] : false; // 无等级标识的限购包跳过
      });
      for (const o of limited) {
        const btn = o.querySelector('button.claim');
        const name = (o.querySelector('.offer-name')?.textContent || '').trim();
        const tier = tierOfOffer(o);
        const tierName = tier ? TIERS[tier].name : '';
        const price = Number(btn.getAttribute('data-price')) || 0;
        btn.click();
        await sleep(350);
        const ci = document.getElementById('buyCount');
        if (!ci) continue; // 弹窗未出现，跳过
        const bal = Number(document.getElementById('buyBalance')?.textContent || 0);
        let max = 99;
        const wrapText = ci.closest('div')?.parentElement?.innerText || '';
        const mm = wrapText.match(/可购买\s*(\d+)\s*包/);
        if (mm) max = Number(mm[1]);
        const setter = Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value').set;
        let qty = Math.max(1, Math.min(max, Math.floor(bal / price)));
        setter.call(ci, String(qty));
        ci.dispatchEvent(new Event('input', { bubbles: true }));
        await sleep(150);
        let total = Number(document.getElementById('buyTotal')?.textContent || price * qty);
        while (total > bal && qty > 1) {
          qty--;
          setter.call(ci, String(qty));
          ci.dispatchEvent(new Event('input', { bubbles: true }));
          await sleep(80);
          total = Number(document.getElementById('buyTotal')?.textContent || price * qty);
        }
        if (total > bal) {
          document.getElementById('buyCancel')?.click();
          await sleep(200);
          continue;
        }
        document.getElementById('buySubmit')?.click();
        lastRun.shelf = now; gotNewPacks = true;
        actions.push('买' + name + '×' + qty);
        addRecord('buy', '[' + tierName + '] ' + name + ' ×' + qty + '，花费 ' + total + '（余额 ' + (bal - total) + '）');
        await sleep(600);
      }
    }

    // 5) 收尾：自动开包（在领取/买包之后才执行，独立 try-catch，绝不影响上面的领取或买包）
    // 触发条件：本轮领到/买到新包立刻开；否则按 openPeriod 周期检查待开库存。
    if (cfg.autoOpenPacks && (gotNewPacks || due('open', cfg.openPeriod || 60))) {
      try {
        const pending = Number((document.body.innerText.match(/待开\s*(\d+)/) || [])[1] || 0);
        if (pending > 0) {
          const opened = await openPacksByBatch();
          if (opened > 0) {
            lastRun.open = now;
            actions.push('连抽开包×' + opened);
            const after = Number((document.body.innerText.match(/已开启\s*([\d,]+)/) || [])[1]?.replace(/,/g, '') || 0);
            addRecord('claim', '[连抽开包] 开 ' + opened + ' 包（累计已开 ' + after + '）');
          }
        }
      } catch (e) { log('开包阶段异常：' + e.message); }
    }

    lastState = {
      coins: document.getElementById('walletBadge')?.textContent || '-',
      packs: (document.body.innerText.match(/待开\s*(\d+)/) || [])[1] || '-',
      time: new Date().toLocaleTimeString('zh-CN', { hour12: false }),
    };
    log(actions.length ? actions.join('、') : '无可执行项');
  }

  function loop() {
    if (timer) clearInterval(timer);
    if (running) timer = setInterval(() => { tick().catch((e) => log('异常：' + e.message)); }, cfg.interval * 1000);
    renderPanel();
  }

  // ---------------- 悬浮面板 ----------------
  const MA_CSS = `
    #ma-panel{position:fixed;top:12px;right:12px;z-index:2147483647;width:230px;
      max-width:calc(100vw - 24px);max-height:calc(100vh - 24px);max-height:calc(100dvh - 24px);
      overflow-y:auto;-webkit-overflow-scrolling:touch;overscroll-behavior:contain;
      background:rgba(4,30,23,.92);border:1px solid #c9a24a;border-radius:12px;
      color:#f6f4df;font:12px/1.5 system-ui;box-shadow:0 6px 22px rgba(0,0,0,.4)}
    #ma-panel .ma-hd{display:flex;align-items:center;justify-content:space-between;gap:8px;
      padding:8px 10px;border-bottom:1px solid rgba(201,162,74,.35);cursor:move;
      touch-action:none;user-select:none;-webkit-user-select:none}
    #ma-panel .ma-hd b{color:#ffda76;font-size:13px;font-weight:500}
    /* 折叠按钮：醒目胶囊 + 箭头 */
    #ma-panel .ma-fold{min-width:30px;height:22px;line-height:22px;text-align:center;
      border-radius:11px;background:#c9a24a;color:#08251b;font-size:13px;font-weight:700;
      padding:0 7px;cursor:pointer;flex:none;user-select:none}
    #ma-panel .ma-fold:active{transform:scale(.94)}
    #ma-panel .ma-dot{width:9px;height:9px;border-radius:50%;display:inline-block;margin-right:6px}
    #ma-panel .ma-on{background:#5ad17a}#ma-panel .ma-off{background:#888}
    #ma-panel .ma-body{padding:8px 10px}
    #ma-panel .ma-row{display:flex;justify-content:space-between;margin:2px 0}
    #ma-panel .ma-row span:last-child{color:#ffda76}
    #ma-panel .ma-btns{display:flex;gap:6px;margin-top:8px}
    #ma-panel button{flex:1;border:0;border-radius:8px;padding:5px 0;cursor:pointer;
      background:#ffda76;color:#08251b;font-size:12px;font-weight:500}
    #ma-panel button.ghost{background:rgba(255,218,118,.18);color:#ffda76}
    #ma-panel .ma-log{margin-top:8px;max-height:120px;overflow:auto;font-size:11px;
      color:#cfe3d6;background:rgba(0,0,0,.25);border-radius:6px;padding:6px}
    #ma-panel .ma-log div{white-space:nowrap;overflow:hidden;text-overflow:ellipsis}
    /* 收起态：缩成紧凑小胶囊 */
    #ma-panel.collapsed{width:auto;min-width:0;border-radius:999px;
      overflow:visible;box-shadow:0 3px 12px rgba(0,0,0,.45)}
    #ma-panel.collapsed .ma-body{display:none}
    #ma-panel.collapsed .ma-hd{border-bottom:0;padding:6px 8px;gap:7px}
    #ma-panel.collapsed .ma-hd b{font-size:12px;white-space:nowrap}
    #ma-panel.collapsed .ma-fold{min-width:24px;height:20px;line-height:20px;font-size:11px;padding:0 5px}
    /* 拖动中 */
    #ma-panel.dragging{opacity:.88;transition:none;box-shadow:0 10px 30px rgba(0,0,0,.6)}
    /* 开关 */
    #ma-panel .ma-switchrow{display:flex;align-items:center;justify-content:space-between;
      margin:6px 0;padding:6px 8px;background:rgba(255,218,118,.08);border-radius:8px}
    #ma-panel .ma-switchrow span{color:#ffda76;font-size:12px}
    #ma-panel .ma-sw{position:relative;width:38px;height:20px;border-radius:10px;
      background:#3a5a4c;cursor:pointer;transition:background .2s;flex:none}
    #ma-panel .ma-sw::after{content:'';position:absolute;top:3px;left:3px;width:14px;height:14px;
      border-radius:50%;background:#f6f4df;transition:transform .2s}
    #ma-panel .ma-sw.on{background:#c9a24a}
    #ma-panel .ma-sw.on::after{transform:translateX(18px)}
    /* 限购等级三开关 */
    #ma-panel .ma-tiers{margin:6px 0;padding:6px 8px;background:rgba(255,218,118,.06);border-radius:8px}
    #ma-panel .ma-tiers-hd{font-size:11px;color:#c9a24a;margin-bottom:4px}
    #ma-panel .ma-tier{display:flex;align-items:center;justify-content:space-between;margin:4px 0}
    #ma-panel .ma-tier .ma-lb{font-size:12px}
    #ma-panel .ma-tier[data-tier=blue] .ma-lb{color:#7ec7ff}
    #ma-panel .ma-tier[data-tier=purple] .ma-lb{color:#c99bff}
    #ma-panel .ma-tier[data-tier=gold] .ma-lb{color:#ffda76}
    #ma-panel .ma-tier[data-tier=hero] .ma-lb{color:#ff9d6b}
    #ma-panel .ma-tier[data-tier=wish] .ma-lb{color:#ff8fc7}
    #ma-panel .ma-minisw{position:relative;width:32px;height:18px;border-radius:9px;
      background:#3a5a4c;cursor:pointer;transition:background .2s;flex:none}
    #ma-panel .ma-minisw::after{content:'';position:absolute;top:3px;left:3px;width:12px;height:12px;
      border-radius:50%;background:#f6f4df;transition:transform .2s}
    #ma-panel .ma-minisw.on{background:#c9a24a}
    #ma-panel .ma-minisw.on::after{transform:translateX(14px)}
    /* 记录窗口 */
    #ma-logview{position:fixed;inset:0;z-index:2147483647;display:none;align-items:center;justify-content:center;
      background:rgba(0,0,0,.5)}
    #ma-logview .ma-box{width:420px;max-width:calc(100vw - 24px);max-height:calc(100vh - 24px);max-height:calc(100dvh - 24px);display:flex;flex-direction:column;
      background:#041e17;border:1px solid #c9a24a;border-radius:14px;padding:16px;color:#f6f4df;font:13px/1.6 system-ui}
    #ma-logview h3{margin:0 0 10px;color:#ffda76;font-size:15px;font-weight:500;display:flex;justify-content:space-between}
    #ma-logview .ma-tabs{display:flex;gap:6px;margin-bottom:8px}
    #ma-logview .ma-tabs button{flex:1;border:0;border-radius:8px;padding:6px 0;cursor:pointer;
      background:rgba(255,218,118,.14);color:#ffda76;font-size:12px}
    #ma-logview .ma-tabs button.active{background:#ffda76;color:#08251b}
    #ma-logview .ma-list{flex:1;overflow:auto;min-height:180px;background:rgba(0,0,0,.3);
      border-radius:8px;padding:8px;font-size:12px}
    #ma-logview .ma-list div{padding:3px 0;border-bottom:1px solid rgba(255,218,118,.08);word-break:break-all}
    #ma-logview .ma-list .empty{color:#7fa090;text-align:center;padding:20px 0;border:0}
    #ma-logview .ma-actions{display:flex;gap:8px;margin-top:10px}
    #ma-logview .ma-actions button{flex:1;border:0;border-radius:8px;padding:7px 0;cursor:pointer;
      background:#ffda76;color:#08251b;font-size:13px}
    #ma-logview .ma-actions button.ghost{background:rgba(255,218,118,.18);color:#ffda76}
    #ma-cfg{position:fixed;inset:0;z-index:2147483647;display:none;align-items:center;justify-content:center;
      background:rgba(0,0,0,.5)}
    #ma-cfg .ma-box{width:300px;max-width:calc(100vw - 24px);max-height:calc(100vh - 24px);max-height:calc(100dvh - 24px);
      overflow-y:auto;-webkit-overflow-scrolling:touch;overscroll-behavior:contain;
      background:#041e17;border:1px solid #c9a24a;border-radius:14px;
      padding:18px;color:#f6f4df;font:13px/1.6 system-ui}
    #ma-cfg h3{margin:0 0 12px;color:#ffda76;font-size:15px;font-weight:500}
    #ma-cfg label{display:flex;align-items:center;justify-content:space-between;margin:8px 0}
    #ma-cfg input[type=number]{width:70px;background:#0a2e23;border:1px solid #c9a24a;
      color:#f6f4df;border-radius:6px;padding:3px 6px}
    #ma-cfg .ma-actions{display:flex;gap:8px;margin-top:14px}
    #ma-cfg button{flex:1;border:0;border-radius:8px;padding:7px 0;cursor:pointer;
      background:#ffda76;color:#08251b;font-size:13px}
    #ma-cfg button.ghost{background:rgba(255,218,118,.18);color:#ffda76}
    /* ============ 移动端适配 ============ */
    @media (max-width: 640px){
      /* 面板：贴边留安全区，宽度自适应，触摸区加大 */
      #ma-panel{top:calc(8px + env(safe-area-inset-top,0px));right:calc(8px + env(safe-area-inset-right,0px));
        width:auto;min-width:150px;max-width:calc(100vw - 16px)}
      #ma-panel .ma-hd{padding:10px 12px}
      #ma-panel .ma-hd b{font-size:14px}
      #ma-panel .ma-body{padding:10px 12px}
      #ma-panel .ma-row{margin:4px 0;font-size:13px}
      #ma-panel button{padding:9px 0;font-size:13px}
      #ma-panel .ma-btns{gap:8px;flex-wrap:wrap}
      #ma-panel .ma-btns button{flex:1 1 calc(50% - 4px)}
      /* 开关触摸区更大 */
      #ma-panel .ma-sw{width:46px;height:26px;border-radius:13px}
      #ma-panel .ma-sw::after{width:20px;height:20px;top:3px;left:3px}
      #ma-panel .ma-sw.on::after{transform:translateX(20px)}
      #ma-panel .ma-switchrow{margin:8px 0;padding:8px 10px;min-height:42px}
      #ma-panel .ma-switchrow span{font-size:13px}
      #ma-panel .ma-minisw{width:40px;height:22px;border-radius:11px}
      #ma-panel .ma-minisw::after{width:16px;height:16px;top:3px;left:3px}
      #ma-panel .ma-minisw.on::after{transform:translateX(18px)}
      #ma-panel .ma-tier{margin:6px 0;min-height:34px}
      #ma-panel .ma-tier .ma-lb{font-size:13px}
      #ma-panel .ma-log{max-height:150px;font-size:12px}
      /* 弹窗：接近全屏，底部留安全区，增大触摸目标 */
      #ma-logview .ma-box,#ma-cfg .ma-box{
        width:calc(100vw - 20px);max-width:calc(100vw - 20px);
        max-height:calc(100vh - 20px);max-height:calc(100dvh - 20px);
        padding:14px calc(12px + env(safe-area-inset-left,0px)) calc(14px + env(safe-area-inset-bottom,0px))}
      #ma-logview .ma-tabs button,#ma-logview .ma-actions button,#ma-cfg button{padding:10px 0;font-size:14px}
      #ma-logview .ma-list{min-height:120px;font-size:13px}
      #ma-cfg label{margin:10px 0;font-size:14px;min-height:30px}
      #ma-cfg input[type=number]{width:90px;padding:6px 8px;font-size:14px}
      #ma-cfg input[type=checkbox]{width:20px;height:20px;accent-color:#c9a24a}
    }
    /* 横屏低矮屏幕：面板限制高度并可滚动 */
    @media (max-height: 480px){
      #ma-panel{max-height:calc(100vh - 16px);max-height:calc(100dvh - 16px)}
      #ma-panel .ma-log{max-height:80px}
    }
  `;
  // GM_addStyle 注入的样式在 document.write 重建后会丢失，用自定义 style 标签并带标记，便于重建
  function ensureStyle() {
    if (!document.getElementById('ma-style')) {
      const s = document.createElement('style');
      s.id = 'ma-style';
      s.textContent = MA_CSS;
      (document.head || document.documentElement).appendChild(s);
    }
  }
  ensureStyle();

  // 折叠/展开（状态持久化）
  function toggleCollapse(p) {
    const collapsed = p.classList.toggle('collapsed');
    const f = p.querySelector('.ma-fold');
    if (f) f.textContent = collapsed ? '▴' : '▾';
    try { GM_setValue('ma.collapsed', collapsed); } catch (_) {}
    clampPanel(p);
  }
  // 把面板夹紧在视口内
  function clampPanel(p) {
    const r = p.getBoundingClientRect();
    const l = Math.min(Math.max(0, r.left), Math.max(0, window.innerWidth - r.width));
    const t = Math.min(Math.max(0, r.top), Math.max(0, window.innerHeight - r.height));
    if (r.left !== l || r.top !== t) {
      p.style.left = l + 'px';
      p.style.top = t + 'px';
      p.style.right = 'auto';
      p.style.bottom = 'auto';
    }
  }
  // 拖动：用 Pointer Events 统一鼠标/触摸；区分点击(折叠)与拖动
  function enableDrag(p) {
    // 恢复折叠状态
    let collapsed = false;
    try { collapsed = !!GM_getValue('ma.collapsed', false); } catch (_) {}
    p.classList.toggle('collapsed', collapsed);
    const f = p.querySelector('.ma-fold');
    if (f) f.textContent = collapsed ? '▴' : '▾';
    // 恢复位置
    let saved = null;
    try { saved = GM_getValue('ma.pos', null); } catch (_) {}
    if (saved && typeof saved === 'object' && Number.isFinite(saved.x) && Number.isFinite(saved.y)) {
      p.style.left = saved.x + 'px';
      p.style.top = saved.y + 'px';
      p.style.right = 'auto';
      p.style.bottom = 'auto';
    }
    const hd = p.querySelector('.ma-hd');
    if (!hd) return;
    let dragging = false, moved = false, sx = 0, sy = 0, ox = 0, oy = 0, pid = null;
    hd.addEventListener('pointerdown', (e) => {
      if (e.button !== 0 && e.pointerType === 'mouse') return;
      dragging = true; moved = false; pid = e.pointerId;
      const r = p.getBoundingClientRect();
      sx = e.clientX; sy = e.clientY; ox = r.left; oy = r.top;
      try { hd.setPointerCapture(e.pointerId); } catch (_) {}
    });
    hd.addEventListener('pointermove', (e) => {
      if (!dragging || e.pointerId !== pid) return;
      const dx = e.clientX - sx, dy = e.clientY - sy;
      if (!moved && Math.abs(dx) < 4 && Math.abs(dy) < 4) return;
      if (!moved) { moved = true; p.classList.add('dragging'); }
      const r = p.getBoundingClientRect();
      const nx = Math.min(Math.max(0, ox + dx), Math.max(0, window.innerWidth - r.width));
      const ny = Math.min(Math.max(0, oy + dy), Math.max(0, window.innerHeight - r.height));
      p.style.left = nx + 'px';
      p.style.top = ny + 'px';
      p.style.right = 'auto';
      p.style.bottom = 'auto';
    });
    const end = (e) => {
      if (!dragging) return;
      dragging = false;
      p.classList.remove('dragging');
      try { hd.releasePointerCapture(pid); } catch (_) {}
      if (moved) {
        const r = p.getBoundingClientRect();
        try { GM_setValue('ma.pos', { x: Math.round(r.left), y: Math.round(r.top) }); } catch (_) {}
      } else {
        toggleCollapse(p); // 未拖动视为点击头部 = 折叠/展开
      }
    };
    hd.addEventListener('pointerup', end);
    hd.addEventListener('pointercancel', () => { dragging = false; p.classList.remove('dragging'); });
    // 视口变化时夹紧，避免面板留在屏幕外
    try { window.addEventListener('resize', () => clampPanel(p)); } catch (_) {}
  }

  function buildPanel() {
    if (document.getElementById('ma-panel')) return;
    const p = document.createElement('div');
    p.id = 'ma-panel';
    p.innerHTML = `
      <div class="ma-hd"><b><span class="ma-dot"></span>市场自动化</b><span class="ma-fold" title="收起面板">▾</span></div>
      <div class="ma-body">
        <div class="ma-row"><span>状态</span><span class="ma-status"></span></div>
        <div class="ma-row"><span>代币</span><span class="ma-coins"></span></div>
        <div class="ma-row"><span>待开包</span><span class="ma-packs"></span></div>
        <div class="ma-row"><span>更新</span><span class="ma-time"></span></div>
        <div class="ma-row"><span>版本</span><span class="ma-ver">v${MA_VERSION}</span></div>
        <div class="ma-switchrow">
          <span>启用后立即执行</span><div class="ma-sw"></div>
        </div>
        <div class="ma-switchrow">
          <span>连抽开包(五连抽)</span><div class="ma-sw" data-ck="autoOpenPacks"></div>
        </div>
        <div class="ma-switchrow">
          <span>自动领取升级奖励</span><div class="ma-sw" data-ck="claimLevelReward"></div>
        </div>
        <div class="ma-tiers">
          <div class="ma-tiers-hd">购买限购卡包（按等级）</div>
          <div class="ma-tier" data-tier="blue"><span class="ma-lb">稀有（蓝）</span><div class="ma-minisw"></div></div>
          <div class="ma-tier" data-tier="purple"><span class="ma-lb">超大稀有（紫）</span><div class="ma-minisw"></div></div>
          <div class="ma-tier" data-tier="gold"><span class="ma-lb">世界巨星（金）</span><div class="ma-minisw"></div></div>
          <div class="ma-tier" data-tier="hero"><span class="ma-lb">英雄（限3）</span><div class="ma-minisw"></div></div>
          <div class="ma-tier" data-tier="wish"><span class="ma-lb">许愿（限1）</span><div class="ma-minisw"></div></div>
        </div>
        <div class="ma-btns">
          <button class="ma-toggle">暂停</button>
          <button class="ma-now">立即执行</button>
          <button class="ma-logbtn ghost">记录</button>
          <button class="ma-cfgbtn ghost">配置</button>
        </div>
        <div class="ma-log"></div>
      </div>`;
    document.body.appendChild(p);
    enableDrag(p);
    p.querySelector('.ma-toggle').addEventListener('click', () => {
      running = !running; loop();
      if (running && cfg.runOnEnable) tick().catch((e) => log('异常：' + e.message));
    });
    p.querySelector('.ma-now').addEventListener('click', () => tick().catch((e) => log('异常：' + e.message)));
    p.querySelector('.ma-logbtn').addEventListener('click', openLog);
    p.querySelector('.ma-cfgbtn').addEventListener('click', openConfig);
    p.querySelector('.ma-sw').addEventListener('click', () => {
      cfg.runOnEnable = !cfg.runOnEnable;
      saveCfg();
      renderPanel();
      log('启用后即执行：' + (cfg.runOnEnable ? '开' : '关'));
    });
    const SW_LABEL = { autoOpenPacks: '连抽开包(五连抽)', claimLevelReward: '自动领取升级奖励' };
    p.querySelectorAll('.ma-sw[data-ck]').forEach((el) => {
      el.addEventListener('click', () => {
        const ck = el.dataset.ck;
        cfg[ck] = !cfg[ck];
        if (ck === 'autoOpenPacks') lastRun.open = 0;
        saveCfg();
        renderPanel();
        log(SW_LABEL[ck] + '：' + (cfg[ck] ? '开' : '关'));
      });
    });
    p.querySelectorAll('.ma-tier').forEach((row) => {
      row.querySelector('.ma-minisw').addEventListener('click', () => {
        const tier = row.dataset.tier;
        const ck = TIERS[tier].cfg;
        cfg[ck] = !cfg[ck];
        // 任一等级开关变动都重置货架计时，让新选择尽快生效
        lastRun.shelf = 0;
        saveCfg();
        renderPanel();
        log('购买' + TIERS[tier].name + '包：' + (cfg[ck] ? '开' : '关'));
      });
    });
    buildConfig();
    buildLogView();
    renderPanel();
  }

  function renderPanel() {
    const p = document.getElementById('ma-panel');
    if (!p) return;
    p.querySelector('.ma-dot').className = 'ma-dot ' + (running ? 'ma-on' : 'ma-off');
    p.querySelector('.ma-status').textContent = running ? '运行中 · 心跳' + cfg.interval + 's' : '已暂停';
    p.querySelector('.ma-toggle').textContent = running ? '暂停' : '启动';
    p.querySelector('.ma-coins').textContent = lastState.coins;
    p.querySelector('.ma-packs').textContent = lastState.packs;
    p.querySelector('.ma-time').textContent = lastState.time;
    p.querySelector('.ma-log').innerHTML = logs.slice(-12).map((l) => '<div>' + l + '</div>').join('');
    const sw = p.querySelector('.ma-sw');
    if (sw) sw.classList.toggle('on', !!cfg.runOnEnable);
    p.querySelectorAll('.ma-sw[data-ck]').forEach((el) => el.classList.toggle('on', !!cfg[el.dataset.ck]));
    p.querySelectorAll('.ma-tier').forEach((row) => {
      row.querySelector('.ma-minisw').classList.toggle('on', !!cfg[TIERS[row.dataset.tier].cfg]);
    });
    // 若记录窗口正打开，实时刷新当前标签
    const lv = document.getElementById('ma-logview');
    if (lv && lv.style.display === 'flex') renderLogView();
  }

  // ---------------- 记录中心 ----------------
  let logTab = 'claim'; // claim | buy | run
  function buildLogView() {
    if (document.getElementById('ma-logview')) return;
    const box = document.createElement('div');
    box.id = 'ma-logview';
    box.innerHTML = `
      <div class="ma-box">
        <h3><span>记录中心</span><span style="font-size:11px;color:#7fa090">共 <span id="ma-total"></span> 条</span></h3>
        <div class="ma-tabs">
          <button data-tab="claim">领取记录</button>
          <button data-tab="buy">购买记录</button>
          <button data-tab="run">运行日志</button>
        </div>
        <div class="ma-list"></div>
        <div class="ma-actions">
          <button id="ma-logclear" class="ghost">清空当前</button>
          <button id="ma-logclose">关闭</button>
        </div>
      </div>`;
    document.body.appendChild(box);
    box.addEventListener('click', (e) => { if (e.target === box) box.style.display = 'none'; });
    box.querySelectorAll('.ma-tabs button').forEach((b) => {
      b.addEventListener('click', () => { logTab = b.dataset.tab; renderLogView(); });
    });
    document.getElementById('ma-logclose').addEventListener('click', () => { box.style.display = 'none'; });
    document.getElementById('ma-logclear').addEventListener('click', () => {
      if (logTab === 'claim') { claimRecords = []; saveRecords('claims', claimRecords); }
      else if (logTab === 'buy') { buyRecords = []; saveRecords('buys', buyRecords); }
      else { logs = []; }
      renderLogView();
      renderPanel();
    });
  }
  function renderLogView() {
    const box = document.getElementById('ma-logview');
    if (!box) return;
    box.querySelectorAll('.ma-tabs button').forEach((b) => b.classList.toggle('active', b.dataset.tab === logTab));
    const list = box.querySelector('.ma-list');
    let arr;
    if (logTab === 'claim') arr = claimRecords;
    else if (logTab === 'buy') arr = buyRecords;
    else arr = logs.map((l) => ({ t: '', text: l }));
    document.getElementById('ma-total').textContent = (logTab === 'claim' ? claimRecords : logTab === 'buy' ? buyRecords : logs).length;
    if (!arr.length) {
      list.innerHTML = '<div class="empty">暂无记录</div>';
    } else {
      list.innerHTML = arr.slice().reverse().map((r) => '<div>' + (r.t ? '[' + r.t + '] ' : '') + r.text + '</div>').join('');
    }
  }
  function openLog() {
    buildLogView();
    renderLogView();
    document.getElementById('ma-logview').style.display = 'flex';
  }

  function buildConfig() {
    if (document.getElementById('ma-cfg')) return;
    const box = document.createElement('div');
    box.id = 'ma-cfg';
    box.innerHTML = `
      <div class="ma-box">
        <h3>自动化配置</h3>
        <label><span>心跳检查（秒）</span><input type="number" id="c-interval" min="5" max="3600"></label>
        <label><span>领代币周期（秒）</span><input type="number" id="c-coinperiod" min="60" max="7200"></label>
        <label><span>基础包周期（秒）</span><input type="number" id="c-baseperiod" min="60" max="7200"></label>
        <label><span>限购包周期（秒）</span><input type="number" id="c-shelfperiod" min="60" max="7200"></label>
        <label><span>领取代币</span><input type="checkbox" id="c-coins"></label>
        <label><span>领基础包（×5）</span><input type="checkbox" id="c-base"></label>
        <label><span>领世界巨星包</span><input type="checkbox" id="c-free"></label>
        <label><span>购买·稀有（蓝）</span><input type="checkbox" id="c-buyblue"></label>
        <label><span>购买·超大稀有（紫）</span><input type="checkbox" id="c-buypurple"></label>
        <label><span>购买·世界巨星（金）</span><input type="checkbox" id="c-buygold"></label>
        <label><span>购买·英雄（限3）</span><input type="checkbox" id="c-buyhero"></label>
        <label><span>购买·许愿（限1）</span><input type="checkbox" id="c-buywish"></label>
        <label><span>连抽开包(五连抽)</span><input type="checkbox" id="c-autoopen"></label>
        <label><span>自动领取升级奖励</span><input type="checkbox" id="c-levelreward"></label>
        <label><span>显示悬浮面板</span><input type="checkbox" id="c-panel"></label>
        <label><span>启用后立即执行</span><input type="checkbox" id="c-runon"></label>
        <div class="ma-actions">
          <button id="c-save">保存</button>
          <button id="c-reset" class="ghost">重置</button>
          <button id="c-cancel" class="ghost">取消</button>
        </div>
      </div>`;
    document.body.appendChild(box);
    box.addEventListener('click', (e) => { if (e.target === box) box.style.display = 'none'; });
    document.getElementById('c-save').addEventListener('click', () => {
      cfg.interval = Math.max(5, Number(document.getElementById('c-interval').value) || 60);
      cfg.coinPeriod = Math.max(60, Number(document.getElementById('c-coinperiod').value) || 900);
      cfg.basePeriod = Math.max(60, Number(document.getElementById('c-baseperiod').value) || 300);
      cfg.shelfPeriod = Math.max(60, Number(document.getElementById('c-shelfperiod').value) || 900);
      // 周期或开关变更时重置计时，让新周期立即生效
      lastRun.coin = 0; lastRun.base = 0; lastRun.shelf = 0; lastRun.open = 0; lastRun.reward = 0;
      cfg.claimCoins = document.getElementById('c-coins').checked;
      cfg.claimBase = document.getElementById('c-base').checked;
      cfg.claimFree = document.getElementById('c-free').checked;
      cfg.buyBlue = document.getElementById('c-buyblue').checked;
      cfg.buyPurple = document.getElementById('c-buypurple').checked;
      cfg.buyGold = document.getElementById('c-buygold').checked;
      cfg.buyHero = document.getElementById('c-buyhero').checked;
      cfg.buyWish = document.getElementById('c-buywish').checked;
      cfg.autoOpenPacks = document.getElementById('c-autoopen').checked;
      cfg.claimLevelReward = document.getElementById('c-levelreward').checked;
      cfg.showPanel = document.getElementById('c-panel').checked;
      cfg.runOnEnable = document.getElementById('c-runon').checked;
      saveCfg();
      box.style.display = 'none';
      loop();
      log('配置已保存');
    });
    document.getElementById('c-reset').addEventListener('click', () => {
      for (const k of Object.keys(DEFAULTS)) { try { GM_deleteValue('cfg.' + k); } catch (_) {} }
      cfg = { ...DEFAULTS };
      running = true;
      lastRun.coin = 0; lastRun.base = 0; lastRun.shelf = 0; lastRun.open = 0; lastRun.reward = 0;
      saveCfg();
      fillConfig();
      loop();
      log('已恢复默认配置');
    });
    document.getElementById('c-cancel').addEventListener('click', () => { box.style.display = 'none'; });
  }

  function fillConfig() {
    const set = (id, v) => { const e = document.getElementById(id); if (e) e.checked = v; };
    document.getElementById('c-interval').value = cfg.interval;
    document.getElementById('c-coinperiod').value = cfg.coinPeriod;
    document.getElementById('c-baseperiod').value = cfg.basePeriod;
    document.getElementById('c-shelfperiod').value = cfg.shelfPeriod;
    set('c-coins', cfg.claimCoins);
    set('c-base', cfg.claimBase);
    set('c-free', cfg.claimFree);
    set('c-buyblue', cfg.buyBlue);
    set('c-buypurple', cfg.buyPurple);
    set('c-buygold', cfg.buyGold);
    set('c-buyhero', cfg.buyHero);
    set('c-buywish', cfg.buyWish);
    set('c-autoopen', cfg.autoOpenPacks);
    set('c-levelreward', cfg.claimLevelReward);
    set('c-panel', cfg.showPanel);
    set('c-runon', cfg.runOnEnable);
  }
  function openConfig() {
    fillConfig();
    document.getElementById('ma-cfg').style.display = 'flex';
  }

  // ---------------- 菜单 ----------------
  GM_registerMenuCommand('⚙ 配置自动化', openConfig);
  GM_registerMenuCommand('▶/⏸ 启动或暂停', () => {
    running = !running; loop();
    log(running ? '已启动' : '已暂停');
    if (running && cfg.runOnEnable) tick().catch((e) => log('异常：' + e.message));
  });
  GM_registerMenuCommand('⟳ 立即执行一次', () => tick().catch((e) => log('异常：' + e.message)));
  GM_registerMenuCommand('📋 查看领取/购买记录', openLog);
  GM_registerMenuCommand('🪟 查看/隐藏面板', () => {
    const p = document.getElementById('ma-panel');
    if (p) p.style.display = p.style.display === 'none' ? 'block' : 'none';
  });

  // ---------------- 启动 ----------------
  // 面板不依赖游戏 UI：DOM 就绪即挂载，避免登录页/加载期看不到面板
  function start() {
    ensureStyle();
    if (cfg.showPanel) buildPanel();
    loop();
    log('已启动：心跳' + cfg.interval + 's / 代币' + cfg.coinPeriod + 's / 基础包' + cfg.basePeriod + 's / 限购' + cfg.shelfPeriod + 's');
    if (running && cfg.runOnEnable) tick().catch((e) => log('异常：' + e.message));
  }

  // 游戏用 document.write 异步重建文档，会冲掉面板/样式/记录窗口。
  // 看护定时器在 window 上持续存在，检测到缺失即恢复（window 标记保证单一看护）。
  if (!window.__marketAutoGuard) {
    window.__marketAutoGuard = setInterval(() => {
      ensureStyle();
      if (cfg.showPanel && document.body && !document.getElementById('ma-panel')) buildPanel();
    }, 1500);
  }

  if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', start, { once: true });
  } else {
    start();
  }
})();
