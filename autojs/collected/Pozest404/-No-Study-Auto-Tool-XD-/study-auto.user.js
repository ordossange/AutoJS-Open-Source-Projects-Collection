// ==UserScript==
// @name         跨平台课程助手 · Study Auto
// @namespace    https://workbuddy.local/study-auto
// @version      3.10.0
// @description  智慧树/中国大学MOOC/慕课/雨课堂/学习通/U校园：视频自动播放·倍速·静音·自动下一节，作业读题→模型作答→自动填充→一键提交。自动识别课程、扫章节树、跳过已刷过的、学完自动进下一门。跨域 iframe 协同。解除复制粘贴限制、课件/资料一键打包下载、题库导出、答案解析回填、考试模式、验证码/登录失效守卫。内置 13 家国产模型通道，免费优先、失败自动切换，全程不收费。
// @author       WorkBuddy
// @license      MIT
// @match        *://*.zhihuishu.com/*
// @match        *://*.icourse163.org/*
// @match        *://*.icourse.cn/*
// @match        *://*.yuketang.cn/*
// @match        *://*.xuetangx.com/*
// @match        *://*.chaoxing.com/*
// @match        *://*.chaoxing.cn/*
// @match        *://*.icve.com.cn/*
// @match        *://*.edu.cn/*
// @match        *://*.unipus.cn/*
// @grant        GM_getValue
// @grant        GM_setValue
// @grant        GM_deleteValue
// @grant        GM_registerMenuCommand
// @grant        GM_xmlhttpRequest
// @connect      *
// @run-at       document-idle
// ==/UserScript==

/*
 * ============================================================
 *  结构
 *   1. 存储 / 配置
 *   2. 平台适配器（选择器表 + 通用兜底）
 *   3. DOM 工具（穿透 iframe 的查询）
 *   4. 视频引擎（播放 / 倍速 / 静音 / 结束进下一节）
 *   5. 答题引擎（读题 → 调模型 → 解析 → 填充 → 提交）
 *   6. UI 面板
 *   7. 启动
 * ============================================================
 */

(function () {
  'use strict';

  var VERSION = '3.12';
  var NS = 'cwb_auto_v2';
  // 页面上下文（有些站点的 React/Vue 只认同 realm 的事件对象，必须借它派发）
  var UW = (typeof unsafeWindow !== 'undefined') ? unsafeWindow : window;
  var HOST_ID = 'cwb-auto-host';

  /* ==========================================================
   * 1. 存储 / 配置
   * ========================================================== */

  var hasGM = (typeof GM_getValue === 'function') && (typeof GM_setValue === 'function');

  var store = {
    get: function (k, def) {
      try {
        if (hasGM) {
          var v = GM_getValue(NS + ':' + k, null);
          return (v === null || v === undefined) ? def : v;
        }
        var raw = localStorage.getItem(NS + ':' + k);
        return raw == null ? def : JSON.parse(raw);
      } catch (e) { return def; }
    },
    set: function (k, v) {
      try {
        if (hasGM) GM_setValue(NS + ':' + k, v);
        else localStorage.setItem(NS + ':' + k, JSON.stringify(v));
      } catch (e) { /* quota */ }
    }
  };

  /* ---- 国产模型通道预设（免费优先排序，数据核对于 2026-12） ----
   * free 字段只作提示，实际额度以各家控制台为准。
   */
  var PRESETS = [
    // 实测（2026-12）：唯一「不填 Key 就能答题」的通道，匿名限速 45 秒/次，适合当兜底
    { id: 'pollinations', name: 'Pollinations（免 Key）', base: 'https://text.pollinations.ai/openai',
      model: 'openai', noKey: true,
      // OpenAI 兼容端点在 /openai，模型列表却在根路径，探测时要分开请求
      modelsBase: 'https://text.pollinations.ai',
      free: '完全免 Key，开箱即用；匿名限速 45 秒/次，只当最后兜底', url: 'https://pollinations.ai' },
    { id: 'zhipu', name: '智谱 GLM', base: 'https://open.bigmodel.cn/api/paas/v4', model: 'glm-4-flash',
      free: 'GLM-4-Flash / GLM-4.7-Flash 永久免费', url: 'https://open.bigmodel.cn' },
    { id: 'siliconflow', name: '硅基流动', base: 'https://api.siliconflow.cn/v1', model: 'Qwen/Qwen3-8B',
      free: 'Qwen3-8B / GLM-4-9B / Qwen2.5-7B 等标价 0 元', url: 'https://cloud.siliconflow.cn/account/ak' },
    { id: 'modelscope', name: '魔搭 ModelScope', base: 'https://api-inference.modelscope.cn/v1', model: 'Qwen/Qwen3-8B',
      free: '每日 2000 次，0 点重置', url: 'https://modelscope.cn' },
    { id: 'spark', name: '讯飞星火', base: 'https://spark-api-open.xf-yun.com/v1', model: 'lite',
      free: 'Spark Lite 永久免费，QPS 2', url: 'https://console.xfyun.cn' },
    { id: 'qianfan', name: '百度千帆', base: 'https://qianfan.baidubce.com/v2', model: 'ernie-speed-128k',
      free: 'ERNIE-Speed / Lite 长期免费', url: 'https://console.bce.baidu.com/qianfan' },
    { id: 'dashscope', name: '阿里百炼', base: 'https://dashscope.aliyuncs.com/compatible-mode/v1', model: 'qwen-plus',
      free: '每模型 100 万 token / 90 天', url: 'https://bailian.console.aliyun.com' },
    { id: 'deepseek', name: 'DeepSeek', base: 'https://api.deepseek.com/v1', model: 'deepseek-chat',
      free: '新用户 300 万 token / 30 天', url: 'https://platform.deepseek.com' },
    { id: 'ark', name: '火山方舟 豆包', base: 'https://ark.cn-beijing.volces.com/api/v3', model: 'doubao-seed-1-6-flash',
      free: '每模型 50 万 + 每日刷新（需控制台开通）', url: 'https://console.volcengine.com/ark' },
    { id: 'moonshot', name: 'Kimi Moonshot', base: 'https://api.moonshot.cn/v1', model: 'moonshot-v1-8k',
      free: '新用户 15 元券 / 3 个月', url: 'https://platform.moonshot.cn' },
    { id: 'sensenova', name: '商汤日日新', base: 'https://api.sensenova.cn/compatible-mode/v1', model: 'SenseChat-5',
      free: '公测免费，1500 次 / 5 小时', url: 'https://platform.sensenova.cn' },
    { id: 'hunyuan', name: '腾讯混元 TokenHub', base: 'https://api.hunyuan.cloud.tencent.com/v1', model: 'hunyuan-lite',
      free: 'Lite 免费；旧平台 2026-09 已停服，用 TokenHub', url: 'https://console.cloud.tencent.com/hunyuan' },
    { id: 'minimax', name: 'MiniMax', base: 'https://api.minimax.chat/v1', model: 'abab6.5s-chat',
      free: '新用户赠送额度', url: 'https://platform.minimaxi.com' },
    // 妙悟：域名实测全都不通（api.miaowu.ai / miaowu.ai / api.miaowu.cn / api.mwai.cc 均 ENOTFOUND），
    // 所以不预填地址，留空让你从控制台复制。接口是 OpenAI 兼容的，填 Base URL + Key 即可直接用。
    { id: 'miaowu', name: '妙悟 AI', base: '', model: '', needBase: true,
      free: 'OpenAI 兼容：把你控制台里的 Base URL 和 Key 填进来就能用（域名我不瞎猜）', url: '' },
    { id: 'openrouter', name: 'OpenRouter 免费池', base: 'https://openrouter.ai/api/v1',
      model: 'meta-llama/llama-3.3-70b-instruct:free',
      free: '带 :free 后缀的模型 0 成本，限速约 20 次/分', url: 'https://openrouter.ai/keys' },
    { id: 'groq', name: 'Groq', base: 'https://api.groq.com/openai/v1', model: 'llama-3.3-70b-versatile',
      free: '免费额度，出字极快，适合答题', url: 'https://console.groq.com/keys' },
    { id: 'cerebras', name: 'Cerebras', base: 'https://api.cerebras.ai/v1', model: 'llama3.1-8b',
      free: '每天约 100 万 token 免费', url: 'https://cloud.cerebras.ai' },
    { id: 'github', name: 'GitHub Models', base: 'https://models.inference.ai.azure.com', model: 'gpt-4o-mini',
      free: 'GitHub 账号自带免费额度，PAT 当 Key', url: 'https://github.com/settings/tokens' },
    { id: 'nvidia', name: 'NVIDIA NIM', base: 'https://integrate.api.nvidia.com/v1',
      model: 'meta/llama-3.1-8b-instruct', free: '注册送 1000 次调用', url: 'https://build.nvidia.com' },
    { id: 'together', name: 'Together', base: 'https://api.together.xyz/v1',
      model: 'meta-llama/Llama-3.3-70B-Instruct-Turbo-Free',
      free: '带 -Free 后缀的模型免费', url: 'https://api.together.ai/settings/api-keys' },
    { id: 'ollama', name: '本地 Ollama', base: 'http://127.0.0.1:11434/v1', model: 'qwen2.5:7b',
      free: '本地跑，不花钱也不限速', url: 'https://ollama.com' }
  ];

  function presetById(id) {
    if (!id) return null;
    for (var i = 0; i < PRESETS.length; i++) {
      if (PRESETS[i].id === id || PRESETS[i].name === id) return PRESETS[i];
    }
    // 自定义通道 id 形如 custom1699…，按名字里含关键字回退匹配
    for (var j = 0; j < PRESETS.length; j++) {
      if (String(id).indexOf(PRESETS[j].id) === 0) return PRESETS[j];
    }
    return null;
  }

  var DEFAULT_CFG = {
    // ---- 模型通道池（按顺序自动切换） ----
    pool: [],               // [{id,name,base,key,model,enabled}]
    autoFallback: true,     // 一家挂了自动换下一家
    temperature: 0.2,
    maxTokens: 1024,
    /* prompt 体积直接等于每票成本：一轮 20 题按 1-2 票算，模板瘦 100 字就是几千 token。
     * v3.10 从 200 字压到 90 字，砍掉的全是模型本来就懂的常识说明，只留会改变输出的约束。 */
    promptTpl: [
      '答题专家。只输出一行 JSON：{"answer":["A"],"conf":{"A":0.9},"reason":"≤15字"}',
      '多选给全部正确项，conf 为每项把握；填空/简答文本放 answer；反向题先确认问反向；没把握也选一个，别留空。'
    ].join('\n'),

    // ---- 视频 ----
    videoAutoPlay: true,
    videoRate: 1.0,
    videoMute: true,
    videoNext: true,        // 视频结束自动下一节
    videoSkip: false,       // 检测到已看完的节点直接跳过
    nextDelay: 2500,        // 进下一节前的等待 ms

    // ---- 答题精度（多次采样投票，抵消模型随机性与位置偏差）----
    answerMode: 'balanced', // fallback 票数档位：fast=1 / balanced=3 / strict=5（v3.10 起被 goalMode 覆盖）
    /* v3.10「及格优先」：真机跑一份 21 题作业拿 97.6 分，代价是 63 次请求 16 分钟。
     * 目标不是满分而是「稳稳超过及格线」，所以把预算按题型和分值重新分配。 */
    goalMode: 'pass',       // pass=够目标分就停手（省 token）/ full=每题都往满票打
    goalScore: 70,          // pass 模式的目标分；决定允许多少题失手，从而决定要不要投第 2 票
    voteShuffle: true,      // 每次采样打乱选项顺序：同一题不同位置，抵消位置偏差
    crossModel: true,       // 多个通道时把采样分散到不同家，避免同一模型的系统性错误
    judgeOnTie: true,       // 票数打平时再补一轮复核（pass 模式下默认改成取第一票）
    earlyStop: true,        // 第一票干净且高置信就不再补票（大约省掉半数请求）
    multiVote: 2,           // 多选题票数：真机唯一失分项是多选漏选，这里给第 2 票
    multiConfMin: 0.55,     // 多选分项入选阈值：低于它就不勾（漏选给一半，错选得 0，0.5 是理论盈亏平衡点）
    crossCheck: true,       // 整页答完后做一次全卷一致性校验（真机第 5 题与第 17 题互相矛盾就是没这步）
    maxVotes: 5,            // 单题最多请求次数（含复核），防跑飞
    learnFromMark: true,    // 平台判分后回填正确答案，纠正题库
    garbleGuard: true,      // 识别「字体反爬」页面（题干是替换字），给模型加推断提示
    garbleDecode: true,     // 字体反爬自动解码：用 canvas 比对字形，把替换字还原成真字
    soloPanel: true,        // 子帧父页无应答时允许自己出面板（全局仍只保留一个）

    // ---- 答题 ----
    quizAuto: true,         // 进入页面自动读题并作答（填好不提交）
    quizAutoSubmit: false,  // 填完自动点提交（默认关）
    quizSubmitDelay: 800,
    quizMaxPerPage: 30,
    autoRetryMax: 2,        // 同一批题自动重试上限（超过就停手，避免空转烧 token）
    autoNavMax: 2,          // 同一目标最多尝试导航几次，超了标记坏任务跳过
    autoRetryBackoff: [20000, 45000, 120000],  // 同一批题重试的退避（毫秒），超出用最后一个
    navTimeout: 12000,      // 跳转后多久还没到就判失败（毫秒）

    // ---- 章节调度 ----
    chapterSkip: true,      // 跳过已完成的章节
    courseAutoNext: false,  // 当前课程学完自动进队列下一门

    // ---- 自动巡航（自己找活干） ----
    autopilot: false,       // 总开关：本页没事干就自己翻到下一个未完成任务
    autoPlan: [],           // [{u,t,k}] 任务 URL 计划，跨页面存活
    autoDone: {},           // k → 1，已完成的任务
    autoPages: 0,           // 本次巡航已翻页数（防跑飞）
    autoMaxPages: 40,       // 单次巡航最多翻多少页
    autoIdle: 9000,         // 本页连续多少毫秒没事干才翻页
    autoDwell: 900000,      // 单页最长停留 15 分钟，超时强制换页
    autoHome: '',           // 巡航起点（目录/课程页），没任务时回这里重新规划
    autoSubmitOnCruise: false, // 巡航时答完就提交（默认关：交卷不可逆）
    autoPending: null,      // {u,k,at} 已发起但未确认到达的跳转（落盘，reload 后仍能结清）
    lockRate: true,         // 用 defineProperty 焊死倍速，防播放器改回
    crossFrame: true,       // 跨域 iframe 协同（目录/视频/题目在别的域时靠它）
    courses: {},            // key → {name, platform, url, total, done, updated}
    queue: [],              // [{key, name, url}]

    // ---- 杂项 ----
    paused: false,          // 总闸：暂停全部自动化
    panelCollapsed: false,
    theme: 'auto',          // 界面主题：auto 跟随系统/页面底色 · light 强制浅色 · dark 强制深色
    uiWide: false,          // 面板加宽（468 → 640）
    logH: 0,                // 日志区高度（0 = 用默认值），拖动后记住
    panelPos: null,         // {left, top}，拖动后记住
    pane: 'course',         // 侧栏当前页：course / video / quiz / mat / set

    // ---- 风控守则（v3.4）：宁可慢，别封号 ----
    riskOn: true,           // 总开关：自评风险 + 自动降速 + 强制休息
    riskBudget: 240,        // 今日学习预算（分钟），超了当天不再自动跑
    riskSession: 45,        // 连续学习多少分钟后强制休息
    riskRest: 8,            // 休息多少分钟
    riskQuiet: true,        // 凌晨 2:00-6:00 不自动跑（这个时段最容易被审）
    riskRateCap: 1.5,       // 安全倍速上限：超过就提示，可自动压回来
    riskHuman: true,        // 拟人化：鼠标轨迹 / 随机停顿 / 轻滚动
    riskHumanP: 0.35,       // 每个关键动作前先"走一趟鼠标"的概率
    riskAutoSlow: true,     // 风险分升高时自动降速
    riskPace: true,         // 作答节奏：把「秒答」压回人类速度（一页 21 题 7 秒是最大破绽）
    riskPaceMin: 5,         // 每题之间最短等待（秒）
    riskPaceMax: 16,        // 每题之间最长等待（秒）
    riskQuizBurst: 10,      // 连续答多少题后来一次长停顿
    riskReqGap: 1200,       // 两次模型请求的最小间隔（毫秒），避免同一秒并发多请求
    riskDay: '',            // 今日标记 YYYY-MM-DD（跨天重置）
    riskUsed: 0,            // 今日已学习秒数
    riskScore: 0,           // 上次算出的风险分
    riskEvents: [],         // 风控事件 [{t,k,m}]

    // ---- 增强（v2.7） ----
    unlockPaste: true,      // 解除复制/粘贴/右键/选择限制
    guardOn: true,          // 验证码 / 登录失效守卫：命中就暂停，不白烧 token
    examMode: true,         // 考试页：未答统计、一页一题自动下一题、交卷前检查
    autoNextQuestion: true, // 一页一题时答完自动点「下一题」
    answerTip: true,        // 把 AI 的解析小标签贴在题目旁
    zipName: ''             // 资料包文件名，空则自动取课程名
  };

  var CFG = (function () {
    var saved = store.get('cfg', {}) || {};
    var out = {};
    for (var k in DEFAULT_CFG) out[k] = (k in saved) ? saved[k] : DEFAULT_CFG[k];
    return out;
  })();

  // 老版本配置迁移：只有老配置里根本没有 pool 字段时才造一个，空数组表示用户主动清空过
  var _savedCfg = store.get('cfg', {}) || {};
  if (!('pool' in _savedCfg) || !Array.isArray(CFG.pool)) {
    CFG.pool = [{
      id: 'custom', name: '自定义通道',
      base: _savedCfg.apiBase || 'https://open.bigmodel.cn/api/paas/v4',
      key: _savedCfg.apiKey || '',
      model: _savedCfg.model || 'glm-4-flash',
      enabled: true
    }];
  }

  // 写盘：关键动作（暂停/开关）立即写，输入框打字用 saveCfgSoon 合并，
  // 否则每敲一个字符就把整个 CFG（含所有 Key）序列化一遍。
  var saveTimer = 0;
  function saveCfg() {
    if (saveTimer) { clearTimeout(saveTimer); saveTimer = 0; }
    store.set('cfg', CFG);
  }
  function saveCfgSoon() {
    if (saveTimer) clearTimeout(saveTimer);
    saveTimer = setTimeout(function () { saveTimer = 0; store.set('cfg', CFG); }, 400);
  }

  // 总闸：暂停时所有自动化动作直接短路
  function isPaused() { return !!CFG.paused; }

  // 迁移结果落盘，下次不再走老字段
  if (!(store.get('cfg', {}) || {}).pool) saveCfg();

  /* ==========================================================
   * 2. 平台适配器
   * ========================================================== */

  var PLATFORMS = [
    {
      key: 'zhihuishu', name: '智慧树',
      re: /(^|\.)zhihuishu\.com$/,
      video: ['#vjs_container video', '.videoArea video', '.video-box video', 'video'],
      next: ['.next-btn', '.nextChapter', '.controlsBar .next', '[class*="next"]'],
      nextText: ['下一节', '下一课', '下一章', '继续学习', '下一讲'],
      quizBox: ['.examPaper', '.topic-item', '.subject_describe', '.ques_detail', '[class*="question"]'],
      option: ['.answerList li', '.option-item', '.answer-item', 'li.option', 'label'],
      submit: ['.btn-submit', '.submit-btn', '[class*="submit"]']
    },
    {
      key: 'icourse163', name: '中国大学MOOC',
      re: /(^|\.)icourse163\.org$/,
      video: ['.video-wrap video', '#vjs-container video', '.ux-mooc-player video', 'video'],
      next: ['.next-btn', '.u-btn-next', '[class*="next"]'],
      nextText: ['下一节', '下一课', '下一讲', '下一个'],
      quizBox: ['.j-question', '.m-question', '.question-item', '.u-questionItem', '[class*="question"]'],
      option: ['.j-option', '.option', 'li.option', 'label'],
      submit: ['.u-btn-submit', '.j-submit', '[class*="submit"]']
    },
    {
      key: 'icourse', name: '慕课',
      re: /(^|\.)icourse\.cn$/,
      video: ['video'],
      next: ['[class*="next"]'],
      nextText: ['下一节', '下一课', '下一讲'],
      quizBox: ['[class*="question"]', '[class*="quiz"]', '[class*="topic"]'],
      option: ['li.option', '.option', 'label'],
      submit: ['[class*="submit"]']
    },
    {
      key: 'yuketang', name: '雨课堂',
      re: /(^|\.)yuketang\.cn$/,
      video: ['video', '.video-js video'],
      next: ['[class*="next"]', '.next-section'],
      nextText: ['下一节', '下一课', '继续'],
      quizBox: ['[class*="question"]', '[class*="problem"]', '[class*="exercise"]'],
      option: ['[class*="option"]', 'li.option', 'label'],
      submit: ['[class*="submit"]']
    },
    {
      key: 'xuetangx', name: '学堂在线',
      re: /(^|\.)xuetangx\.com$/,
      video: ['.video-wrapper video', 'video'],
      next: ['.next-unit', '[class*="next"]'],
      nextText: ['下一节', '下一单元', '下一讲'],
      quizBox: ['.problem', '.question', '[class*="question"]'],
      option: ['.option', 'label'],
      submit: ['.submit', '[class*="submit"]']
    },
    {
      key: 'chaoxing', name: '学习通',
      re: /(^|\.)chaoxing\.com$/,
      video: ['#video', '.vjs-tech', '.video-js video', 'video'],
      next: ['.nextChapter', '.orientationright', '#prevNextFocusNext', '.nextDiv a', '.jb_btn_blue', '[class*="next"]'],
      nextText: ['下一节', '下一章', '下一课', '下一任务点', '下一题', '下一頁', '下一页'],
      quizBox: ['.TiMu', '.questionLi', '.Zy_TItle', '.Cy_TItle', '.mark_item', '[class*="question"]', '[class*="TiMu"]'],
      option: ['.answerList li', '.Zy_ulTop li', '.answerBg', '.answer_p', 'li.clearfix', 'label'],
      submit: ['.completeBtn', '.btnSubmit', '.Btn_blue_1', '#answerSubmit', '[class*="submit"]', 'a[onclick*="submit"]']
    },
    {
      key: 'unipus', name: 'U校园',
      re: /(^|\.)unipus\.cn$/,
      video: ['video'],
      next: ['[class*="next"]'],
      nextText: ['下一节', '下一课', '继续'],
      quizBox: ['[class*="question"]', '[class*="item"]', '[class*="topic"]'],
      option: ['[class*="option"]', 'li', 'label'],
      submit: ['[class*="submit"]', '[class*="confirm"]']
    }
  ];

  function detectPlatform() {
    var host = location.hostname;
    for (var i = 0; i < PLATFORMS.length; i++) {
      if (PLATFORMS[i].re.test(host)) return PLATFORMS[i];
    }
    return null;
  }

  var PF = detectPlatform();

  // 通用兜底：没命中适配器也能跑（自建域名 / 改版）
  var GENERIC = {
    key: 'generic', name: PF ? PF.name : '通用',
    video: ['video'],
    next: ['[class*="next"]', '[aria-label*="下一"]', 'button'],
    nextText: ['下一节', '下一课', '下一章', '下一讲', '继续学习', '下一个'],
    quizBox: ['[class*="question"]', '[class*="quiz"]', '[class*="topic"]', '[class*="problem"]'],
    option: ['li', 'label', '[class*="option"]'],
    submit: ['[class*="submit"]', 'button']
  };

  var AD = PF || GENERIC;

  function sel(list) { return (list && list.length) ? list.join(',') : ''; }

  /* ==========================================================
   * 3. DOM 工具：穿透同源 iframe
   * ========================================================== */

  // 收集所有可见文档（含同源 iframe），按深度优先
  // 文档列表缓存：qsa 每次都要重扫 iframe 树，而页面上一个 iframe 都没有时这是纯浪费。
  // 校验必须成对：iframe 元素还在 ≠ 它里面的 document 还是同一个。
  // 学习通切章节常是 iframe 内部导航（元素不变、contentDocument 换新），只查 isConnected
  // 会一直返回已卸载的旧 document，扫出来永远是空 —— 表现就是「切章节后不答题」。
  var DOCS = { at: 0, list: null, pairs: null };
  function docsAlive() {
    for (var i = 0; i < DOCS.pairs.length; i++) {
      var p = DOCS.pairs[i];
      if (!p.frame.isConnected) return false;
      var d = null;
      try { d = p.frame.contentDocument; } catch (e) { d = null; }
      if (d !== p.doc) return false;
    }
    return true;
  }
  function allDocs() {
    var now = Date.now();
    if (DOCS.list && now - DOCS.at < 1000 && docsAlive()) return DOCS.list;
    var out = [document];
    var pairs = [];
    var walk = function (doc, depth) {
      if (depth > 3) return;
      var list = doc.querySelectorAll('iframe, frame');
      for (var i = 0; i < list.length; i++) {
        var fr = list[i];
        var d = null;
        try { d = fr.contentDocument; } catch (e) { d = null; }
        if (d && d.body) {
          out.push(d);
          pairs.push({ frame: fr, doc: d });
          walk(d, depth + 1);
        }
      }
    };
    walk(document, 0);
    DOCS.at = now;
    DOCS.list = out;
    DOCS.pairs = pairs;
    return out;
  }

  // 跨文档 querySelectorAll（统一排除脚本自己的面板）
  function qsa(selector) {
    var res = [];
    if (!selector) return res;
    var host = document.getElementById(HOST_ID);
    var docs = allDocs();
    for (var i = 0; i < docs.length; i++) {
      try {
        var list = docs[i].querySelectorAll(selector);
        for (var j = 0; j < list.length; j++) {
          var el = list[j];
          if (host && host.contains(el)) continue;   // 别把自己的面板当目标
          res.push(el);
        }
      } catch (e) { /* 非法选择器 */ }
    }
    return res;
  }

  function qs(selector) { var r = qsa(selector); return r.length ? r[0] : null; }

  // 脚本自己的面板，所有扫描都要排除，否则会把自己当题目
  function isOwn(el) {
    if (!el) return true;
    try {
      if (el.closest && el.closest('#' + HOST_ID)) return true;
      var doc = el.ownerDocument;
      if (doc && doc.getElementById && doc.getElementById(HOST_ID)) {
        var host = doc.getElementById(HOST_ID);
        if (host && host.contains(el)) return true;
      }
    } catch (e) { /* ignore */ }
    return false;
  }

  function visible(el) {
    if (!el || !el.getBoundingClientRect) return false;
    var r = el.getBoundingClientRect();
    if (r.width < 2 || r.height < 2) return false;
    var st = null;
    try { st = (el.ownerDocument.defaultView || window).getComputedStyle(el); } catch (e) { return true; }
    if (!st) return true;
    return st.display !== 'none' && st.visibility !== 'hidden' && st.opacity !== '0';
  }

  function text(el) {
    if (!el) return '';
    return (el.innerText || el.textContent || '').replace(/\s+/g, ' ').trim();
  }

  // 题干文本：扣掉我们贴上去的解析标签，否则同一个题每次算出不同 key
  function boxText(box) {
    var t = text(box);
    if (!box || !box.querySelector) return t;
    var tip = null;
    try { tip = box.querySelector('[data-cwb-tip]'); } catch (e) { tip = null; }
    if (!tip) return t;
    var tt = text(tip);
    if (tt && t.indexOf(tt) >= 0) t = t.replace(tt, '').replace(/\s+/g, ' ').trim();
    return t;
  }

  /* 题干（不含作答区）：填空/简答填完答案后，boxText 会把「填进去的内容」也算进来，
   * questionKey 跟着变 → 同一道题被当成新题再答一遍（实测：填空填完立刻重答一次，
   * 第二次还走了选项逻辑，把答案文本当选项勾了 A）。
   * 所以指纹必须只取题干：扣掉 textarea / contenteditable / 各家的富文本容器。
   */
  var ANSWER_ZONE_SEL = 'textarea,[contenteditable="true"],[contenteditable=""],'
    + '.edui-editor,.edui-body-container,.ql-editor,.w-e-text,.ProseMirror,'
    + '.ck-editor,.tox-tinymce,.ke-edit,[class*="editor-body"]';

  function stemText(box) {
    var t = boxText(box);
    if (!box || !box.querySelector) return t;
    var zones = [];
    try { zones = Array.prototype.slice.call(box.querySelectorAll(ANSWER_ZONE_SEL)); } catch (e) { zones = []; }
    for (var i = 0; i < zones.length; i++) {
      var z = zones[i];
      if (!z || isOwn(z)) continue;
      var zt = text(z);
      if (zt && t.indexOf(zt) >= 0) t = t.replace(zt, '');
    }
    return t.replace(/\s+/g, ' ').trim();
  }

  // 按文案找可点元素（只扫按钮类节点，别把整页 div 都遍历一遍）
  function byText(words, roots) {
    roots = roots || allDocs();
    var hits = [];
    var NODE_SEL = 'button, a, [role="button"], input[type="button"], input[type="submit"], [class*="btn"], [class*="button"], [class*="Btn"]';
    for (var r = 0; r < roots.length; r++) {
      var doc = roots[r];
      var nodes;
      try { nodes = doc.querySelectorAll(NODE_SEL); } catch (e) { continue; }
      for (var i = 0; i < nodes.length; i++) {
        var el = nodes[i];
        var t = text(el);
        if (!t || t.length > 20) continue;
        for (var w = 0; w < words.length; w++) {
          if (t.indexOf(words[w]) === 0 || t === words[w]) {
            if (visible(el) && !isOwn(el)) hits.push(el);
            break;
          }
        }
      }
    }
    return hits;
  }

  // 危险词：出现即判定不是提交按钮
  var DANGER_RE = /取消|关闭|删除|重置|返回|上一步|放弃|退出|退出考试|清空|撤销/;

  // 点元素：先 scroll 到视野，再原生 click
  function clickEl(el) {
    if (!el) return false;
    try {
      el.scrollIntoView({ block: 'center', behavior: 'instant' });
    } catch (e) { try { el.scrollIntoView(); } catch (e2) {} }
    try {
      el.click();
      return true;
    } catch (e) {
      try {
        var ev = new MouseEvent('click', { bubbles: true, cancelable: true, view: window });
        el.dispatchEvent(ev);
        return true;
      } catch (e2) { return false; }
    }
  }

  function fireInput(el) {
    try {
      el.dispatchEvent(new Event('input', { bubbles: true }));
      el.dispatchEvent(new Event('change', { bubbles: true }));
      el.dispatchEvent(new KeyboardEvent('keyup', { bubbles: true }));
    } catch (e) {}
  }

  /* ==========================================================
   * 4. 视频引擎
   * ========================================================== */

  var videoState = {
    el: null,
    ended: false,
    lastNext: 0
  };

  function findVideo() {
    var sels = sel(AD.video) || 'video';
    var cands = qsa(sels).filter(function (v) {
      return v.tagName === 'VIDEO' && (v.duration > 0 || v.readyState > 0 || visible(v));
    });
    if (!cands.length) cands = qsa('video');
    // 取面积最大的
    cands.sort(function (a, b) {
      var ra = a.getBoundingClientRect(), rb = b.getBoundingClientRect();
      return (rb.width * rb.height) - (ra.width * ra.height);
    });
    return cands[0] || null;
  }

  function applyVideo(v) {
    if (!v || isPaused()) return;
    try {
      if (CFG.videoMute && !v.muted) { v.muted = true; v.volume = 0; }
      if (!CFG.videoMute && v.muted) { v.muted = false; v.volume = 1; }
      if (CFG.lockRate) {
        lockPlaybackRate(v);          // 焊死 setter，播放器改不动
      } else if (Math.abs((v.playbackRate || 1) - CFG.videoRate) > 0.01) {
        v.playbackRate = CFG.videoRate;
      }
      if (CFG.videoAutoPlay && v.paused && v.ended === false && !RISK.idling) {
        var p = v.play();
        if (p && p.catch) p.catch(function () { log('自动播放被浏览器拦截，点一下页面再试', 'warn'); });
      }
    } catch (e) { /* ignore */ }
  }

  function goNext() {
    if (isPaused()) return false;   // 暂停期间别偷偷翻页
    var now = Date.now();
    if (now - videoState.lastNext < 1500) return;
    videoState.lastNext = now;

    // 1) 平台自己的「下一节」按钮
    //    注意：通用适配器的 next 里有裸 `button`，直接点会命中页面上第一个按钮，
    //    在作业页上很可能就是「提交」。所以这里必须校验文案/属性，不能盲点。
    var NEXT_RE = /下一|next|继续|下一个/i;
    var nextSels = sel(AD.next) || [];
    var bareIncluded = nextSels.indexOf('button') >= 0;   // 通用适配器里有裸 button
    var btns = qsa(nextSels).filter(visible);
    for (var i = 0; i < btns.length; i++) {
      var b = btns[i];
      if (/disabled|is-disabled/.test(b.className || '') || b.disabled) continue;
      var bTxt = text(b).slice(0, 20);
      var bMeta = (b.className || '') + ' ' + (b.getAttribute('aria-label') || '')
        + ' ' + (b.getAttribute('title') || '') + ' ' + (b.id || '');
      var looksNext = NEXT_RE.test(bTxt) || NEXT_RE.test(bMeta);
      if (bareIncluded && !looksNext) continue;   // 裸 button 必须看起来像「下一节」
      if (clickEl(b)) { log('→ 下一节'); setTimeout(recordProgress, 1200); return true; }
    }
    var t = byText(AD.nextText || GENERIC.nextText);
    for (var j = 0; j < t.length; j++) {
      if (/disabled|is-disabled/.test(t[j].className || '')) continue;
      if (clickEl(t[j])) { log('→ 下一节（文案命中）'); setTimeout(recordProgress, 1200); return true; }
    }

    // 2) 退一步：从章节树里找下一个未完成的，顺带跳过已刷过的
    if (gotoNextUnfinished()) return true;

    return false;
  }

  function bindVideo(v) {
    if (!v || videoState.el === v) return;
    videoState.el = v;
    videoState.ended = false;

    v.addEventListener('loadedmetadata', function () { applyVideo(v); });
    v.addEventListener('play', function () { applyVideo(v); });

    // 关键：平台会在 ratechange 里把倍速打回 1，这里立刻纠回
    v.addEventListener('ratechange', function () {
      if (Math.abs((v.playbackRate || 1) - CFG.videoRate) > 0.01) {
        try { v.playbackRate = CFG.videoRate; } catch (e) {}
      }
    });

    // 有些平台静音会被监听改回，volumechange 里补
    v.addEventListener('volumechange', function () {
      if (CFG.videoMute && !v.muted) { try { v.muted = true; v.volume = 0; } catch (e) {} }
    });

    v.addEventListener('timeupdate', function () {
      if (Math.abs((v.playbackRate || 1) - CFG.videoRate) > 0.01) applyVideo(v);
    });

    v.addEventListener('ended', function () {
      videoState.ended = true;
      log('视频播放结束');
      if (!CFG.videoNext) return;
      setTimeout(function () {
        if (!goNext()) log('自动下一节失败，请手动点', 'warn');
      }, Math.max(300, CFG.nextDelay));
    });

    applyVideo(v);
    log('已接管视频：时长 ' + (isFinite(v.duration) ? Math.round(v.duration) + 's' : '未知'));
  }

  /* ---- 视频猎人：本页看不到 video 时，自己点进去、翻目录、喊邻居帧 ----
   * 触发场景：进了课程页但视频在子帧 / 要点「开始学习」才加载 / 目录页还没进章节。
   * 原则：一次只点一个，同一个元素只点一次，连续没进展就降频，绝不盲点整页。
   */

  var HUNT = {
    tried: (typeof WeakSet === 'function') ? new WeakSet() : null,
    seen: {},            // WeakSet 不可用时的退化表
    last: 0,
    round: 0,            // 连续没找到 video 的轮数（用于降频）
    awaitUntil: 0,
    lastCall: 0,
    lastLog: 0,
    total: 0,            // 累计点击次数，超预算就收手，避免一直戳页面
    stallSince: 0        // 视频卡在 paused 的起始时间
  };

  var PLAY_BTN_SEL = [
    '.vjs-big-play-button', '.prism-big-play-btn', '.xgplayer-start',
    '.dplayer-play-icon', '.jw-display-icon-container',
    '[class*="big-play"]', '[class*="bigPlay"]', '[class*="play-btn"]',
    '[class*="playBtn"]', '[class*="play-button"]', '[class*="playButton"]',
    '[class*="poster"] [class*="play"]', '[class*="cover"] [class*="play"]'
  ].join(',');

  var START_WORDS = /^(开始学习|继续学习|进入学习|开始观看|继续观看|立即学习|去学习|进入课程|开始播放|继续播放|播放|观看|进入课堂|去完成|继续观看视频)$/;

  function huntKey(el) {
    var cls = '';
    try { cls = String(el.className || ''); } catch (e) { cls = ''; }
    return el.tagName + '#' + (el.id || '') + '.' + cls.slice(0, 80) + '@' + (el.textContent || '').slice(0, 16);
  }

  var HUNT_MAX_CLICKS = 40;

  function huntClick(el, why) {
    if (!el || isOwn(el)) return false;
    if (HUNT.total >= HUNT_MAX_CLICKS) {
      if (!HUNT.warned) {
        HUNT.warned = true;
        log('已自动尝试 ' + HUNT_MAX_CLICKS + ' 次仍未找到视频，先停手，请手动点进章节后我接着接管', 'warn');
      }
      return false;
    }
    if (HUNT.tried) {
      if (HUNT.tried.has(el)) return false;
      HUNT.tried.add(el);
    } else {
      var k = huntKey(el);
      if (HUNT.seen[k]) return false;
      HUNT.seen[k] = 1;
    }
    if (!clickEl(el)) return false;
    HUNT.total++;
    HUNT.awaitUntil = Date.now() + 2600;    // 点完给页面一点时间加载
    log('自己找视频 · ' + why, 'ok');
    return true;
  }

  function huntVideo(tag) {
    if (isPaused()) return false;
    var now = Date.now();
    if (now < HUNT.awaitUntil) return false;
    var gap = HUNT.round >= 8 ? 15000 : (HUNT.round >= 4 ? 6000 : 3000);
    if (now - HUNT.last < gap) return false;
    HUNT.last = now;

    // ---- L0：已经有 video 了 ----
    var v = findVideo();
    if (v) {
      HUNT.round = 0;
      if (v.readyState === 0) { try { v.load(); } catch (e) {} }
      if (videoState.el !== v) bindVideo(v);
      applyVideo(v);
      // 自动播放被浏览器拦下时，点一下播放器中央解锁
      if (v.paused && !v.ended) {
        if (!HUNT.stallSince) HUNT.stallSince = now;
        var pb = qsa(PLAY_BTN_SEL).filter(function (el) { return visible(el) && !isOwn(el); })[0];
        if (pb) huntClick(pb, '点播放按钮解除自动播放限制');
        else if (now - HUNT.stallSince > 5000) huntClick(v, '点视频本体触发播放');
      } else {
        HUNT.stallSince = 0;
      }
      return true;
    }

    HUNT.round++;

    // ---- L1：播放器大播放键 ----
    var btns = qsa(PLAY_BTN_SEL).filter(function (el) { return visible(el) && !isOwn(el); });
    for (var i = 0; i < btns.length; i++) {
      if (huntClick(btns[i], '点播放键')) return true;
    }

    // ---- L2：点播放器/封面容器本体（很多平台整块可点才 load）----
    var holders = qsa('[class*="player"],[class*="poster"],[class*="video-box"],[class*="videoBox"],[class*="videoArea"],[class*="video-area"]')
      .filter(function (el) {
        if (!visible(el) || isOwn(el)) return false;
        var r = el.getBoundingClientRect();
        return r.width > 240 && r.height > 130;
      })
      .sort(function (a, b) {
        var ra = a.getBoundingClientRect(), rb = b.getBoundingClientRect();
        return (ra.width * ra.height) - (rb.width * rb.height);   // 取最小那块，别点外层整页
      });
    if (holders.length && huntClick(holders[0], '点播放器区域')) return true;

    // ---- L3：开始/继续学习类按钮 ----
    var starters = qsa('button,a,[role="button"],span[class*="btn"],div[class*="btn"]').filter(function (el) {
      if (!visible(el) || isOwn(el)) return false;
      var t = text(el);
      if (!t || t.length > 12) return false;
      if (DANGER_RE.test(t)) return false;
      if (START_WORDS.test(t)) return true;
      var meta = String(el.className || '') + ' ' + (el.id || '');
      return /start|enter|continue|begin|study|learn/i.test(meta) && /学习|观看|播放|进入/.test(t);
    });
    if (starters.length && huntClick(starters[0], '点「' + text(starters[0]).slice(0, 8) + '」')) return true;

    // ---- L4：目录里的视频任务点 ----
    var nodes = qsa('.ans-attach-ct,[class*="video-task"],[class*="videoTask"],[class*="video-node"],[class*="videoNode"],a[href*="video"],a[href*="task"]')
      .filter(function (el) {
        if (!visible(el) || isOwn(el)) return false;
        if (isDoneNode(el)) return false;         // 已完成的不点
        var t = text(el);
        return !DANGER_RE.test(t);
      });
    if (nodes.length && huntClick(nodes[0], '点未完成的视频任务点')) return true;

    // ---- L5：从章节树跳下一个未完成 ----
    // 子帧且父页在线时不自己跳：父页手里有全局镜像，让它统一调度，避免父子各跳一次
    var canJump = FRAME.isTop || FRAME.solo || !FRAME.parentAlive;
    if (canJump && now - (HUNT.lastLog || 0) > 12000) {
      HUNT.lastLog = now;
      if (gotoNextUnfinished()) return true;
    }

    // ---- L6：自己这帧真没有 → 让邻居帧找 ----
    if (now - HUNT.lastCall > 10000) {
      HUNT.lastCall = now;
      if (FRAME.isTop && CFG.crossFrame) {
        var n = broadcastCmd('video');
        if (n) { log('本页没有视频，已让 ' + n + ' 个子帧去找', ''); return true; }
      } else if (!FRAME.isTop) {
        bridgePost(window.parent, { type: 'noVideo' });
        log('本帧没有视频，已告知父页去别的帧找', '');
      }
    }

    return false;
  }

  var videoTimer = null;
  var videoTick = 0;
  function videoLoop() {
    if (videoTimer) return;
    videoTimer = setInterval(function () {
      // 已接管的 video 还挂在 DOM 上就直接用，别再全文档 + 所有 iframe 搜一遍；
      // 只有它被换掉（换节/换源）才重扫，且最多每 8 秒兜底重扫一次。
      var v = videoState.el;
      videoTick++;
      var stale = !v || !v.isConnected;
      if (stale || videoTick % 4 === 0) {
        var nv = findVideo();
        if (nv && nv !== v) { bindVideo(nv); v = nv; }
        else if (stale) v = null;
      }
      if (v) {
        applyVideo(v);
        if (v.paused) handlePopup(v);
      } else {
        // 本帧没视频：自己点进去 / 翻目录 / 喊邻居帧，别等人工
        try { huntVideo('loop'); } catch (e) {}
      }
    }, 2000);
  }

  /* ---- 视频弹题浮层（智慧树 / 学习通 / U校园 都会弹） ---- */

  var popup = { last: 0 };

  // 判断元素是否处在浮层里：祖先链上有 fixed/absolute + 较高 z-index
  function inOverlay(el) {
    var node = el, depth = 0;
    while (node && node.nodeType === 1 && depth < 10) {
      var st = null;
      try { st = (node.ownerDocument.defaultView || window).getComputedStyle(node); } catch (e) { break; }
      if (st) {
        var z = parseInt(st.zIndex, 10);
        if ((st.position === 'fixed' || st.position === 'absolute') && (z > 10 || st.position === 'fixed')) return true;
      }
      node = node.parentElement;
      depth++;
    }
    return false;
  }

  // 在浮层容器内部按优先级找关闭按钮并点击。
  // 不能用全局 byText：页面上任何「确定/关闭」都会命中，
  // 实测会把正文里的「确定」点掉（提交确认框、平台弹窗都可能被误触）。
  var CLOSER_WORDS = ['继续播放', '继续学习', '继续观看', '我知道了', '知道了', '关闭', '确定'];
  function closeOverlayRoots(boxes) {
    var roots = [];
    for (var b = 0; b < boxes.length; b++) {
      var r = overlayRoot(boxes[b]);
      if (r && roots.indexOf(r) < 0) roots.push(r);
    }
    var NODE_SEL = 'button, a, [role="button"], input[type="button"], input[type="submit"], [class*="btn"], [class*="button"]';
    for (var w = 0; w < CLOSER_WORDS.length; w++) {
      for (var i = 0; i < roots.length; i++) {
        var nodes = [];
        try { nodes = roots[i].querySelectorAll(NODE_SEL); } catch (e) { continue; }
        for (var j = 0; j < nodes.length; j++) {
          var el = nodes[j];
          var t = text(el);
          if (!t || t.length > 20) continue;
          if (t.indexOf(CLOSER_WORDS[w]) !== 0 && t !== CLOSER_WORDS[w]) continue;
          if (!visible(el) || isOwn(el)) continue;
          if (clickEl(el)) return true;
        }
      }
    }
    return false;
  }

  async function handlePopup(v) {
    if (!CFG.quizAuto) return;
    if (quizState.running) return;
    if (v && v.ended) return;
    if (Date.now() - popup.last < 8000) return;

    var boxes = collectQuestions().filter(inOverlay);
    if (!boxes.length) return;

    popup.last = Date.now();
    log('检测到弹题浮层（视频已暂停），开始作答', 'warn');
    try { v.pause(); } catch (e) {}

    quizState.running = true;
    try {
      for (var i = 0; i < boxes.length; i++) {
        await solveOne(boxes[i], i);
        await sleep(200);
      }
      await sleep(400);
      if (closeOverlayRoots(boxes)) log('✓ 已关闭弹题');
      else log('浮层题已答，但没找到关闭按钮', 'warn');
    } finally {
      quizState.running = false;
      setTimeout(function () {
        if (isPaused()) return;
        try { if (v.paused && !v.ended && CFG.videoAutoPlay) v.play(); } catch (e) {}
      }, 1200);
    }
  }

  /* ==========================================================
   * 5. 答题引擎
   * ========================================================== */

  var quizState = { running: false, done: {}, answers: {}, qtext: {}, count: 0, cached: 0, failed: 0, failedKeys: [], skipped: 0, skipKeys: [], total: 0, lastRun: 0, lastErr: '' };
  // 已处理过的题目元素：页面不重绘时，即使 key 因为页面自身变化而变了，也不再答第二遍
  var answeredBox = (typeof WeakSet === 'function') ? new WeakSet() : null;

  /* ---- 答案缓存：同题不重复烧 token ---- */

  function hash(s) {
    var h = 5381;
    for (var i = 0; i < s.length; i++) h = ((h << 5) + h + s.charCodeAt(i)) | 0;
    return 'h' + (h >>> 0).toString(36);
  }

  var answerCache = (function () {
    var raw = store.get('cache', {}) || {};
    return {
      get: function (k) { return raw[k] || null; },
      set: function (k, v) {
        // 先删再插，让刚用过的键排到末尾（原来直接赋值，顺序不变，
        // 砍的是「最早写入」而不是「最久没用」，LRU 名不副实）
        if (k in raw) delete raw[k];
        raw[k] = v;
        var keys = Object.keys(raw);
        if (keys.length > 500) {
          keys.slice(0, keys.length - 500).forEach(function (x) { delete raw[x]; });
        }
        store.set('cache', raw);
      },
      size: function () { return Object.keys(raw).length; },
      clear: function () { raw = {}; store.set('cache', {}); }
    };
  })();

  // 简易并发池
  async function pool(items, limit, fn) {
    var idx = 0, out = new Array(items.length);
    var n = Math.min(limit, items.length) || 1;
    var workers = [];
    for (var w = 0; w < n; w++) {
      workers.push((async function () {
        while (true) {
          var i = idx++;
          if (i >= items.length) return;
          try { out[i] = await fn(items[i], i); }
          catch (e) { out[i] = { error: e }; }
        }
      })());
    }
    await Promise.all(workers);
    return out;
  }

  /* ---- 通道池：自动切换 ---- */

  // 运行时冷却表（不落盘）：通道 id → 解禁时间戳
  var cooldown = {};
  var provState = {};   // id → {ok:次数, fail:次数, lastErr:''}

  function enabledProviders() {
    return (CFG.pool || []).filter(function (p) {
      return p && p.enabled && p.base && p.model;
    });
  }

  // 一条通道「能不能立刻用来答题」：勾了启用 + 有地址 + 有模型 + 有 Key（或本身免 Key）
  function usableProviders() {
    return (CFG.pool || []).filter(function (p) {
      if (!p || !p.enabled || !p.base || !p.model) return false;
      if (p.key) return true;
      var ps = presetById(p.id);
      return p.id === 'ollama' || p.noKey || !!(ps && ps.noKey);
    });
  }

  // 不能答题时，把「差在哪」说清楚，而不是一句「没有可用通道」
  function providerProblem() {
    var all = (CFG.pool || []).filter(function (p) { return p; });
    if (!all.length) return '还没有任何模型通道，去「设置 → 导入全部免费通道」';
    var noBase = all.filter(function (p) { return !p.base; }).length;
    var noModel = all.filter(function (p) { return p.base && !p.model; }).length;
    var off = all.filter(function (p) { return !p.enabled; }).length;
    var noKey = all.filter(function (p) {
      if (!p.base || !p.model || !p.enabled || p.key) return false;
      var ps = presetById(p.id);
      return !(p.id === 'ollama' || p.noKey || (ps && ps.noKey));
    }).length;
    var bits = [];
    if (off) bits.push(off + ' 个未勾选');
    if (noBase) bits.push(noBase + ' 个缺 Base URL');
    if (noModel) bits.push(noModel + ' 个缺模型 ID（点「自动探测模型 ID」）');
    if (noKey) bits.push(noKey + ' 个缺 Key');
    return bits.length ? ('通道都不可用：' + bits.join(' · ')) : '通道配置异常';
  }

  function coolLeft(p) {
    var until = cooldown[p.id] || 0;
    var left = until - Date.now();
    return left > 0 ? Math.ceil(left / 1000) : 0;
  }

  function markFail(p, kind, msg) {
    var now = Date.now();
    var ms = 15000;
    if (kind === 'auth') ms = 30 * 60 * 1000;
    else if (kind === 'quota') ms = 10 * 60 * 1000;
    else if (kind === 'server') ms = 30 * 1000;
    // Pollinations 这类匿名限速是「每 45 秒一次」，按 10 分钟冷却就白等了
    if (/FREE_LIMIT|free limit|one reply every/i.test(String(msg || ''))) ms = 50 * 1000;
    cooldown[p.id] = now + ms;
    provState[p.id] = provState[p.id] || {};
    provState[p.id].fail = (provState[p.id].fail || 0) + 1;
    if (window.__cwbRefreshPool) window.__cwbRefreshPool();
  }

  function markOK(p) {
    delete cooldown[p.id];
    provState[p.id] = provState[p.id] || {};
    provState[p.id].ok = (provState[p.id].ok || 0) + 1;
    provState[p.id].lastErr = '';
    if (window.__cwbRefreshPool) window.__cwbRefreshPool();
  }

  function classify(msg) {
    var m = String(msg || '');
    if (/HTTP 401|HTTP 403|invalid.*key|unauthorized|api.?key/i.test(m)) return 'auth';
    if (/HTTP 402|HTTP 429|quota|额度|余额|insufficient|rate.?limit|限流/i.test(m)) return 'quota';
    if (/HTTP 5\d\d/.test(m)) return 'server';
    if (/网络|超时|timeout|failed to fetch|HTTP 0/i.test(m)) return 'network';
    return 'other';
  }

  /* ---- 通道探测：拉 /models 自动填模型 ID，自动试多个候选 base ---- */

  function reqRaw(o) {
    return new Promise(function (resolve, reject) {
      var headers = o.headers || {};
      var timeout = o.timeout || 15000;
      if (typeof GM_xmlhttpRequest === 'function') {
        GM_xmlhttpRequest({
          method: o.method || 'GET', url: o.url, headers: headers,
          data: o.body || undefined, timeout: timeout,
          onload: function (r) {
            if (r.status >= 200 && r.status < 300) resolve(r.responseText);
            else reject(new Error('HTTP ' + r.status + ' ' + String(r.responseText).slice(0, 120)));
          },
          onerror: function () { reject(new Error('网络错误')); },
          ontimeout: function () { reject(new Error('超时')); }
        });
        return;
      }
      var ctl = (typeof AbortController === 'function') ? new AbortController() : null;
      var tm = setTimeout(function () { if (ctl) ctl.abort(); }, timeout);
      fetch(o.url, {
        method: o.method || 'GET', headers: headers, body: o.body || undefined,
        signal: ctl ? ctl.signal : undefined
      }).then(function (r) {
        clearTimeout(tm);
        return r.text().then(function (t) {
          if (r.ok) resolve(t); else reject(new Error('HTTP ' + r.status + ' ' + t.slice(0, 120)));
        });
      }).catch(function (e) {
        clearTimeout(tm);
        reject(new Error('网络错误 ' + (e && e.message || '')));
      });
    });
  }

  function authHeaders(p) {
    var h = { 'Content-Type': 'application/json' };
    if (p.key) h['Authorization'] = 'Bearer ' + p.key;
    if (p.id === 'openrouter') {
      // OpenRouter 不强制，但带上更容易通过
      h['HTTP-Referer'] = location.origin;
      h['X-Title'] = 'study-auto';
    }
    return h;
  }

  // 免费倾向打分：越像免费/小模型越靠前，向量/语音/绘图类直接排后
  function freeScore(id) {
    var t = String(id || '').toLowerCase(), s = 0;
    if (/(:free|-free|\/free|_free)$/.test(t) || /(^|[-/:])free($|[-/:])/.test(t)) s += 120;
    if (/flash|lite|turbo|mini|small|tiny|nano|speed|fast/.test(t)) s += 30;
    if (/(^|[^\d])(1b|1\.5b|2b|3b|4b|7b|8b|9b|14b)([^\d]|$)/.test(t)) s += 18;
    if (/glm-4|qwen|deepseek|llama|ernie/.test(t)) s += 8;
    if (/embed|rerank|whisper|tts|audio|image|dall|flux|stable|vision-only|moderation/.test(t)) s -= 200;
    if (/coder|code/.test(t)) s -= 10;         // 代码模型答语文题容易跑偏
    if (/reason|think|r1|o1|o3/.test(t)) s -= 6; // 推理模型慢，答题用不上
    return s;
  }

  function pickBestModel(ids) {
    var best = null, bestS = -1e9;
    for (var i = 0; i < ids.length; i++) {
      var sc = freeScore(ids[i]);
      if (sc > bestS) { bestS = sc; best = ids[i]; }
    }
    return best;
  }

  // 探测一个通道：依次试 base / alt，取第一个能返回模型列表的
  async function probeModels(p) {
    var bases = [p.modelsBase, p.base].concat(p.alt || []).filter(Boolean);
    var seen = {}, lastErr = null, got = null;
    for (var i = 0; i < bases.length; i++) {
      var base = String(bases[i]).replace(/\/+$/, '');
      if (!/^https?:\/\//i.test(base) || seen[base]) continue;
      seen[base] = 1;
      try {
        var raw = await reqRaw({ method: 'GET', url: base + '/models', headers: authHeaders(p), timeout: 12000 });
        var j = JSON.parse(raw);
        // 有的服务（如 Pollinations）直接返回裸数组，不是 {data:[...]}
        var arr = Array.isArray(j) ? j : (j.data || j.models || j.result || []);
        var ids = [];
        for (var k = 0; k < arr.length; k++) {
          var it = arr[k];
          var id = (typeof it === 'string') ? it : (it.id || it.model || it.name);
          if (id && typeof id === 'string') ids.push(id);
        }
        ids = ids.filter(function (x, idx) { return ids.indexOf(x) === idx; });
        if (ids.length) { got = { base: base, models: ids }; break; }
        lastErr = new Error('模型列表为空');
      } catch (e) { lastErr = e; }
    }
    if (!got) throw (lastErr || new Error('探测失败'));
    return got;
  }

  // 批量：给所有填了 Key 的通道自动选模型
  async function autoFillModels(silent) {
    var list = (CFG.pool || []).filter(function (p) { return p && p.base; });
    var done = 0, fail = 0;
    for (var i = 0; i < list.length; i++) {
      var p = list[i];
      try {
        var r = await probeModels(p);
        var best = pickBestModel(r.models) || r.models[0];
        if (r.base !== p.base) p.base = r.base;    // 候选 base 命中了就回写
        if (best && best !== p.model) {
          p.model = best;
          if (!silent) log('✓ ' + p.name + ' → ' + best + '（共 ' + r.models.length + ' 个可选）', 'ok');
          done++;
        } else if (!silent) {
          log('· ' + p.name + ' 模型已是 ' + p.model, 'ok');
        }
      } catch (e) {
        fail++;
        if (!silent) log('✗ ' + p.name + ' 探测失败：' + String(e.message).slice(0, 60), 'warn');
      }
    }
    saveCfg();
    if (window.__cwbRefreshPool) window.__cwbRefreshPool();
    if (!silent) log('模型探测完成：更新 ' + done + ' 个，失败 ' + fail + ' 个', done ? 'ok' : 'warn');
    return { done: done, fail: fail };
  }

  // 批量粘贴导入：每行 name|base|key|model 或 base,key 或 直接 URL
  function importBulk(text) {
    var lines = String(text || '').split(/\r?\n/);
    var added = 0, skipped = 0;
    for (var i = 0; i < lines.length; i++) {
      var line = lines[i].trim();
      if (!line || line.charAt(0) === '#') continue;
      var parts = line.split(/\s*[|,;\t]\s*/);
      var base = '', key = '', model = '', name = '';
      for (var j = 0; j < parts.length; j++) {
        var seg = parts[j];
        if (!seg) continue;
        if (/^https?:\/\//i.test(seg)) { if (!base) base = seg; }
        else if (/^[A-Za-z0-9._\-\/:]+$/.test(seg) && seg.length > 20 && !model) key = seg;
        else if (!model && /[\w.-]+\/[\w.:-]+|[\w.-]+-\w+/.test(seg)) model = seg;
        else if (!name) name = seg;
      }
      if (!base) { skipped++; continue; }
      var dup = (CFG.pool || []).some(function (p) { return p.base === base; });
      if (dup) { skipped++; continue; }
      CFG.pool.push({
        id: 'custom' + Date.now() + '_' + added,
        name: name || ('通道 ' + (CFG.pool.length + 1)),
        base: base, key: key, model: model, enabled: true
      });
      added++;
    }
    saveCfg();
    return { added: added, skipped: skipped };
  }

  // 单通道调用
  function callOne(p, prompt, opt) {
    opt = opt || {};
    return new Promise(function (resolve, reject) {
      // 用户常把「完整 endpoint」当 Base 填进来：.../v1/chat/completions
      // 再拼一次就成 .../chat/completions/chat/completions → 404
      var baseUrl = String(p.base || '').replace(/\/+$/, '').replace(/\/chat\/completions$/i, '');
      var url = baseUrl + '/chat/completions';
      var ps0 = presetById(p.id);
      var model = p.model || (ps0 && ps0.model) || '';
      if (!model) { reject(new Error('没有填模型 ID')); return; }
      var body = JSON.stringify({
        model: model,
        temperature: (typeof opt.temperature === 'number') ? opt.temperature
          : (Number(CFG.temperature) || 0.2),
        max_tokens: Number(opt.maxTokens || CFG.maxTokens) || 1024,
        messages: [
          { role: 'system', content: '你只输出 JSON，不输出任何其它文字。' },
          { role: 'user', content: prompt }
        ]
      });
      var headers = { 'Content-Type': 'application/json' };
      if (p.key) headers['Authorization'] = 'Bearer ' + p.key;

      var done = function (rawText) {
        try { resolve(pickContent(rawText)); } catch (e) { reject(e); }
      };

      if (typeof GM_xmlhttpRequest === 'function') {
        GM_xmlhttpRequest({
          method: 'POST', url: url, headers: headers, data: body, timeout: 60000,
          onload: function (r) {
            if (r.status >= 200 && r.status < 300) done(r.responseText);
            else reject(new Error('HTTP ' + r.status + ' ' + String(r.responseText).slice(0, 160)));
          },
          onerror: function () { reject(new Error('网络错误')); },
          ontimeout: function () { reject(new Error('请求超时')); }
        });
      } else {
        fetch(url, { method: 'POST', headers: headers, body: body })
          .then(function (r) { return r.text().then(function (t) {
            if (r.ok) done(t); else reject(new Error('HTTP ' + r.status + ' ' + t.slice(0, 160)));
          }); })
          .catch(function (e) { reject(new Error('网络错误 ' + (e && e.message || ''))); });
      }
    });
  }

  // 对外统一入口：按池顺序试，失败自动切下一家
  async function callModel(prompt, opt) {
    opt = opt || {};
    var cands = enabledProviders();
    // 多通道交叉验证：第 i 次采样从第 i 家开始试，避免所有票都来自同一家
    var start = Math.max(0, Math.min(Number(opt.start) || 0, cands.length - 1));
    if (start > 0) cands = cands.slice(start).concat(cands.slice(0, start));
    if (!cands.length) throw new Error('没有启用任何模型通道，去设置里加一个');

    var allNoKey = cands.every(function (x) {
      var ps = presetById(x.id);
      return x.noKey || (ps && ps.noKey);
    });
    if (allNoKey) logOnce('nokey-only', '当前只有免 Key 通道，匿名限速约 45 秒/题，题多会很慢；填一个免费 Key 能快很多', 'warn', true);

    var errs = [];
    for (var i = 0; i < cands.length; i++) {
      var p = cands[i];
      var left = coolLeft(p);
      if (left > 0) { errs.push(p.name + ' 冷却中(' + left + 's)'); continue; }

      var attempt = 0, maxAttempt = 2, bigger = false, freeWaited = false;
      while (attempt < maxAttempt) {
        attempt++;
        try {
          await riskGateModel();   // 请求级节流：同一秒并发多个请求太扎眼
          var out = await callOne(p, prompt, opt);
          markOK(p);
          return out;
        } catch (e) {
          // 输出被截断 / 内容为空：不是通道的错，把 max_tokens 放大再试一次同一家
          if (e && (e.truncated || e.empty) && !bigger) {
            bigger = true;
            attempt--;
            opt = {
              temperature: opt.temperature, start: opt.start,
              maxTokens: Math.min(4096, (Number(CFG.maxTokens) || 1024) * 3)
            };
            logOnce(p.id + ':big', '「' + p.name + '」' + e.message + '，已把 max_tokens 提到 '
              + opt.maxTokens + ' 重试', 'warn');
            continue;
          }
          var kind = classify(e.message);
          var msg = String(e.message || '').slice(0, 60);

          // 匿名限速（Pollinations 的 402 FREE_LIMIT）：对方明说「Retry after N 秒」，
          // 等够再试一次，比直接把这一题判失败有用得多
          var waitM = /retry after\s*(\d+)\s*s/i.exec(String(e.message || ''));
          if (waitM && !freeWaited) {
            freeWaited = true;
            attempt--;
            var waitS = Math.max(2, Math.min(60, Number(waitM[1]) + 2));
            logOnce(p.id + ':free', '「' + p.name + '」被匿名限速，等 ' + waitS + ' 秒后重试这一题', 'warn');
            await sleep(waitS * 1000);
            continue;
          }

          // 网络抖动在同一条通道上再试一次，其它错误直接换家
          if (kind === 'network' && attempt < maxAttempt) {
            await sleep(600 * attempt);
            continue;
          }
          markFail(p, kind, e.message);
          provState[p.id].lastErr = msg;
          errs.push(p.name + '(' + kind + ')');
          logOnce(p.id + ':' + kind, '通道「' + p.name + '」失败：' + msg + '，' + (CFG.autoFallback ? '切下一家' : '已停止'), 'warn');
          if (kind === 'quota' && (CFG.answerMode || 'balanced') !== 'fast') {
            logOnce('quota-hint', '免费额度/频率被限：把「答题精度」调成「快速 1 次」能少 2/3 请求', 'warn');
          }
          if (!CFG.autoFallback) throw e;
          break;
        }
      }
    }
    throw new Error('全部通道不可用：' + errs.join(' | '));
  }

  // 兼容旧调用点
  async function callModelRetry(prompt, opt) { return callModel(prompt, opt); }

  // 判断一段文本是不是题干
  function looksLikeQuestion(t) {
    if (!t || t.length < 6) return false;
    return /(\(|（)?\s*(单选题|多选题|判断题|填空题|简答题|问答题|不定项)/.test(t)
      || /^\s*\d+\s*[.、．]/.test(t)
      || /[？?]\s*$/.test(t);
  }

  /* ---- 找选项：以原生 input 为准，没有 input 再退回 class 特征 ----
   * 老版本只认 AD.option（通用站是 li/label/[class*=option]），
   * 遇到 `<div class="answerBg">A. xx</div>` 这种一个都扫不到，
   * 于是整题落到「找输入框」分支 → 日志「没找到输入框」，选择题直接做不了。
   */

  // 选项的「可点宿主」：input 外面那层 li / label / .answerBg，点它才有效
  var OPT_HOST_SEL = 'li,label,dd,tr,[class*="answer"],[class*="option"],[class*="choice"],'
    + '[class*="select-item"],[class*="selectItem"],[role="radio"],[role="checkbox"]';

  function optionHost(input) {
    var node = input, depth = 0;
    while (node && node.nodeType === 1 && depth < 5) {
      if (node !== input) {
        var t = text(node);
        var ins = node.querySelectorAll ? node.querySelectorAll('input[type="radio"],input[type="checkbox"]') : [];
        if (t && t.length <= 200 && ins.length <= 1) return node;
      }
      var p = node.parentElement;
      if (!p) break;
      node = p;
      depth++;
      if (node && node.matches && node.matches(OPT_HOST_SEL)) {
        var tt = text(node);
        var ii = node.querySelectorAll ? node.querySelectorAll('input[type="radio"],input[type="checkbox"]') : [];
        if (tt && tt.length <= 200 && ii.length <= 1) return node;
      }
    }
    return input.parentElement || input;
  }

  function optText(el) {
    // 选项文字：剥掉内部 input 的 value，避免 "A" 这种 value 混进文本
    var t = text(el);
    return t.length > 200 ? t.slice(0, 200) : t;
  }

  // 从一堆候选里挑出「同一个选项组」：按父元素分组，取兄弟数 ≥2 且最多的那组
  function biggestSiblingGroup(cands) {
    var byParent = new Map();
    cands.forEach(function (el) {
      var p = el.parentElement;
      if (!p) return;
      if (!byParent.has(p)) byParent.set(p, []);
      byParent.get(p).push(el);
    });
    var best = [];
    byParent.forEach(function (arr) {
      if (arr.length >= 2 && arr.length > best.length) best = arr;
    });
    return best;
  }

  /* 结构兜底：自绘选项组
   * 真实案例（学习通系 / 智慧树系的一部分考试页）：选项是
   *   <div class="list"><div>xxx</div><div>yyy</div>…</div>
   * 没有 input、class 不含 answer/option/choice、文字也没有「A.」前缀。
   * 前四层全落空 → 题目被判成「无选项」走自由文本 → 模型答出来也没地方填，
   * 日志表现就是「既没有可点选项也没有输入框」或「模型没给出可用答案」。
   * 判据：同一父节点下 2-8 个兄弟、文本 2-120 字、长度同量级、竖向堆叠、不是操作按钮。
   */
  var OPT_SKIP_TEXT = /^(提交|交卷|保存|下一题|上一题|上一步|下一步|确定|取消|返回|继续|开始|暂停|重做|查看解析|收藏|纠错|标记)$/;
  var STEM_HINT_RE = /(单选题|多选题|判断题|填空题|不定项|简答题|问答题)|[？?]\s*$/;

  function structOptions(box) {
    // 这一层只在「前四层全落空」时才跑，而且会被 collectQuestions 的兜底扫描反复调用，
    // 所以先做一次廉价规模检查：单题容器不可能塞几百个节点，超了直接放弃，别把页面拖卡。
    var total = 0;
    try { total = box.getElementsByTagName('*').length; } catch (e) { return []; }
    if (total < 2 || total > 160) return [];

    var cands = [];
    try {
      cands = Array.prototype.slice.call(box.querySelectorAll('div,span,p,li,dd,a,button'));
    } catch (e) { return []; }
    if (cands.length > 200) cands = cands.slice(0, 200);

    var byParent = new Map();
    for (var i = 0; i < cands.length; i++) {
      var el = cands[i];
      if (el === box || isOwn(el) || !visible(el)) continue;
      // 带 input 的交给第 1 层，这里不重复收
      if (el.querySelector('input[type="radio"],input[type="checkbox"]')) continue;
      // 作答区（填空框 / 富文本 / 编辑器容器）不是选项：
      // 填完答案后它就有文本了，会被当成「和题干并列的第二个选项」
      try { if (el.closest && el.closest(ANSWER_ZONE_SEL)) continue; } catch (e) {}
      var t = optText(el);
      if (!t || t.length < 2 || t.length > 120) continue;
      if (OPT_SKIP_TEXT.test(t.replace(/\s+/g, ''))) continue;
      var p = el.parentElement;
      if (!p) continue;
      if (!byParent.has(p)) byParent.set(p, []);
      byParent.get(p).push(el);
    }

    var best = [];
    byParent.forEach(function (arr) {
      if (arr.length < 2 || arr.length > 8) return;
      // 去掉互相包含的（外层容器 + 内层文字）
      var inner = arr.filter(function (el) {
        return !arr.some(function (o) { return o !== el && el.contains(o); });
      });
      if (inner.length < 2) return;
      // 混进来的题干：题干一般带题型标记或问号，选项不会。
      // 注意：剔除后不足 2 个时必须放弃这组——否则「题干 + 作答区」两兄弟会被当成一组选项
      // （填空/简答填完答案后就是这个样子，实测会把答案文本当选项勾 A）。
      var noStem = inner.filter(function (el) { return !STEM_HINT_RE.test(optText(el)); });
      if (noStem.length >= 2) inner = noStem;
      else if (noStem.length < inner.length) return;
      var lens = inner.map(function (e) { return optText(e).length; });
      var mx = Math.max.apply(null, lens), mn = Math.min.apply(null, lens);
      if (!mx || mn / mx < 0.12) return;   // 一个 2 字一个 90 字：不是同组选项
      // 竖排：文档顺序里 top 递增；横排：top 基本齐平
      var tops = inner.map(function (e) {
        try { return e.getBoundingClientRect().top; } catch (x) { return 0; }
      });
      var asc = true;
      for (var k = 1; k < tops.length; k++) if (tops[k] < tops[k - 1] - 2) { asc = false; break; }
      var flat = (Math.max.apply(null, tops) - Math.min.apply(null, tops)) < 8;
      if (!asc && !flat) return;
      if (inner.length > best.length) best = inner;
    });
    return best;
  }

  function findOptions(box) {
    if (!box || !box.querySelectorAll) return [];

    // 1) 有原生 radio / checkbox —— 最可靠，以 input 为准反推可点宿主
    var ins = [];
    try {
      ins = Array.prototype.slice.call(box.querySelectorAll('input[type="radio"],input[type="checkbox"]'));
    } catch (e) { ins = []; }
    ins = ins.filter(function (i) { return !isOwn(i); });
    if (ins.length >= 2) {
      var out = [], seen = [];
      for (var i = 0; i < ins.length; i++) {
        var host = optionHost(ins[i]);
        if (!host || seen.indexOf(host) >= 0) continue;
        seen.push(host);
        out.push(host);
      }
      if (out.length >= 2) return out.slice(0, 10);
    }

    // 2) 平台适配器给的选项选择器
    var sels = sel(AD.option) || '';
    if (sels) {
      var got = [];
      try { got = Array.prototype.slice.call(box.querySelectorAll(sels)); } catch (e) { got = []; }
      got = got.filter(function (o) {
        return o !== box && !isOwn(o) && visible(o) && optText(o);
      });
      got = got.filter(function (o) {
        return !got.some(function (p) { return p !== o && p.contains(o); });
      });
      if (got.length >= 2) return got.slice(0, 10);
    }

    // 3) 兜底：纯 div 选项（没有 input、class 也不规整）
    var EXTRA = 'li,dd,tr,[class*="answer"],[class*="Answer"],[class*="option"],[class*="Option"],'
      + '[class*="choice"],[class*="Choice"],[class*="select"],[role="radio"],[role="checkbox"]';
    var cands = [];
    try { cands = Array.prototype.slice.call(box.querySelectorAll(EXTRA)); } catch (e) { cands = []; }
    cands = cands.filter(function (el) {
      if (el === box || isOwn(el) || !visible(el)) return false;
      var t = optText(el);
      if (!t || t.length < 1) return false;
      if (t.length > 200) return false;
      // 含 ≥2 个同组候选的是容器（.answerList / ul），不是选项
      return true;
    });
    // 剔除「包含 ≥2 个其它候选」的容器
    var kept = cands.filter(function (el) {
      var n = 0;
      for (var j = 0; j < cands.length; j++) {
        if (cands[j] !== el && el.contains(cands[j])) n++;
      }
      return n < 2;
    });
    var group = biggestSiblingGroup(kept);
    if (group.length >= 2) return group.slice(0, 10);

    // 4) 实在没有：把带 input 的单个选项也认下来（判断题常常只有一个「正确/错误」组）
    if (ins.length === 1) {
      var one = optionHost(ins[0]);
      if (one && optText(one)) return [one];
    }

    // 5) 结构兜底：自绘选项组（无 input、无类名特征、无「A.」前缀）
    var st = structOptions(box);
    if (st.length >= 2) return st.slice(0, 10);
    return [];
  }

  // 从选项文本里剥离 "A." / "A、" 前缀
  function stripLabel(t) {
    return t.replace(/^\s*[A-Ha-h]\s*[.、．)）:：]\s*/, '').trim();
  }

  var scanCache = { at: 0, boxes: [] };

  // 全量扫描结果共享：quizTick(2.5s) / renderQuizList(3s) / renderBadges(1.5s) / autoStep(2.5s)
  // 四个消费者各自扫一遍，同一道题每秒被 text()+visible() 反复读 3-4 次，
  // 而 text() 走 innerText、visible() 走 getBoundingClientRect —— 两个都是强制布局。
  // 400ms 内的结果直接复用；容器被替换（isConnected=false）或换页立即失效。
  var QMEMO = { at: 0, url: '', boxes: null, n: 0, scan: 0 };
  function invalidateQs() { QMEMO.at = 0; QMEMO.boxes = null; }
  function qmemoHit(now) {
    if (!QMEMO.boxes) return false;
    // 空结果也要缓存：挂机时大部分时间在视频页/资料页（本页没题），
    // 如果空结果不缓存，每 400ms 就重扫一遍全页 —— 实测单次 20ms，等于 3% CPU 永远在证明「这页没题」。
    // 反过来题目新出现时靠 quizTick(2.5s) 兜住，晚 1.2 秒发现不影响什么。
    var ttl = QMEMO.boxes.length ? 400 : 1200;
    if (now - QMEMO.at > ttl) return false;
    if (QMEMO.url !== location.href) return false;
    for (var i = 0; i < QMEMO.boxes.length; i++) if (!QMEMO.boxes[i].isConnected) return false;
    return true;
  }

  function collectQuestions(force) {
    var now0 = Date.now();
    if (!force && qmemoHit(now0)) {
      QMEMO.n++;
      return QMEMO.boxes.slice(0, CFG.quizMaxPerPage);
    }

    var sels = sel(AD.quizBox) || '';
    var boxes = sels ? qsa(sels) : [];
    boxes = boxes.filter(function (b) {
      var t = text(b);
      return t.length > 8 && t.length < 3000 && visible(b) && !isOwn(b);
    });
    // 去嵌套：保留最内层（最贴近单题的容器），丢掉包含其它候选的大盒子
    boxes = boxes.filter(function (b) {
      return !boxes.some(function (c) { return c !== b && b.contains(c); });
    });

    // 兜底：没命中就按文本特征扫（最贵的一条路径，加缓存 + 候选上限）
    if (!boxes.length) {
      var now = Date.now();
      if (now - scanCache.at < 1500 && scanCache.boxes.length
          && scanCache.boxes.every(function (b) { return b.isConnected; })) {
        boxes = scanCache.boxes;
      } else {
        var all = qsa('div,li,section,article').slice(0, 1200);
        // 两阶段筛选：先用 textContent 粗筛（不触发同步布局），命中后才做 visible / findOptions。
        // 老写法对全部 1200 个元素先 visible()（getBoundingClientRect + getComputedStyle）再读 innerText，
        // 而其中 99% 只是课程目录行 —— 单次扫描实测 20ms，几乎全耗在这上面。
        var cands = [];
        for (var ci = 0; ci < all.length; ci++) {
          var el = all[ci];
          var raw = el.textContent || '';
          if (raw.length < 10 || raw.length > 1400) continue;
          if (!looksLikeQuestion(raw)) continue;
          cands.push(el);
        }
        boxes = cands.filter(function (el) {
          if (isOwn(el) || !visible(el)) return false;
          var t = text(el);
          if (t.length < 10 || t.length > 1200) return false;
          if (findOptions(el).length >= 2) return true;
          // 填空 / 简答：没有选项，但有输入框
          var hasInput = el.querySelector('textarea, input[type="text"], input:not([type]), '
            + '[contenteditable="true"], [contenteditable=""]');
          return !!hasInput && /填空|简答|问答|论述|______|_{4,}/.test(t);
        });
        boxes = boxes.filter(function (b) {
          return !boxes.some(function (c) { return c !== b && b.contains(c); });
        });
        scanCache.at = Date.now();
        scanCache.boxes = boxes;
      }
    }

    QMEMO.at = Date.now();
    QMEMO.url = location.href;
    QMEMO.boxes = boxes;
    QMEMO.n++;
    QMEMO.scan++;
    return boxes.slice(0, CFG.quizMaxPerPage);
  }

  function buildPrompt(qText, opts) {
    var texts = (opts || []).map(function (o) { return stripLabel(optText(o)); });
    return buildPromptOrdered(qText, texts, null);
  }

  // 选项按指定顺序渲染（乱序采样用）：order[i] 是第 i 个位置放的原选项下标
  function buildPromptOrdered(qText, texts, order, hint) {
    var lines = [CFG.promptTpl];
    if (hint) lines.push(hint);
    lines.push('', '题目：', qText);
    if (texts && texts.length) {
      var ord = order || texts.map(function (_, i) { return i; });
      lines.push('', '选项：');
      for (var i = 0; i < ord.length; i++) {
        // 单项截断：真机上最长的选项也就 40 字，超过 100 字的多半是把题干并进了选项
        lines.push(String.fromCharCode(65 + i) + '. ' + String(texts[ord[i]] || '').slice(0, 100));
      }
    } else {
      lines.push('', '（无选项，直接作答）');
    }
    return lines.join('\n');
  }

  /* ---- 字体反爬识别 ----
   * 有些平台把题干里的常用字换成同部首生僻字，再用自定义 woff 把它们渲染成正常字形：
   *   DOM 里是「理埏的实堚埉一个过墋」，屏幕上却是「理想的实现是一个过程」。
   * 这种页面里 textContent 全是替换字，模型读不懂题干，答错不是模型的问题。
   * 判据取最硬的一条：题干元素真的套了一个非系统字体，而且这个字体已经加载成功。
   */
  var SYS_FONT_RE = /^(serif|sans-serif|monospace|cursive|fantasy|system-ui|-apple-system|BlinkMacSystemFont|Segoe UI|Helvetica|Arial|Tahoma|Verdana|Roboto|PingFang|Hiragino|Microsoft YaHei|微软雅黑|SimSun|宋体|SimHei|黑体|Noto|Source Han|WenQuanYi|Droid Sans|Ubuntu|Cantarell|Menlo|Consolas)/i;

  function customFontOn(el) {
    try {
      var fam = (el.ownerDocument.defaultView || window).getComputedStyle(el).fontFamily || '';
      var first = String(fam).split(',')[0].replace(/["']/g, '').trim();
      if (!first || SYS_FONT_RE.test(first)) return '';
      var found = false;
      try {
        document.fonts.forEach(function (f) {
          if (String(f.family || '').replace(/["']/g, '') === first) found = true;
        });
      } catch (e) {}
      return found ? first : '';
    } catch (e) { return ''; }
  }

  // 命中返回字体名，否则返回空串
  function garbleInfo(box) {
    if (!box || !CFG.garbleGuard) return '';
    var f = customFontOn(box);
    if (f) return f;
    // 题干在子节点上带字体（题目容器本身是默认字体）
    var kids = [];
    try { kids = box.querySelectorAll('p,span,div,em,i,font'); } catch (e) { return ''; }
    for (var i = 0; i < kids.length && i < 8; i++) {
      if (optText(kids[i]).length < 6) continue;
      var g = customFontOn(kids[i]);
      if (g) return g;
    }
    return '';
  }

  var GARBLE_HINT = '注意：下面题干可能含「形近替换字」（平台字体反爬，例如把「想」写成「埏」），'
    + '请按上下文推断原意，再对照选项语义作答，不要被个别怪字卡住。';

  /* ---- 字体反爬自动解码 ----
   * 平台的把戏：DOM 里放生僻字（「理埏」），再用自定义 woff 把「埏」画成「想」的字形。
   * 反推很直接：屏幕字形 = 平台字体(码位)。那么把候选字用系统字体画一遍，
   * 谁的字形跟它最像，这个码位真正要显示的就是谁。
   * 全程离屏 canvas，不解析 woff/woff2 二进制，字体格式换了也不用改代码。
   */
  var GLYPH_CHARS = ('的一是不了在人有我他这个们中来上大为和国地到以说时要就出会可也你对生能而子那得于着下自之年过发后作里用道行所然家种事成方多经么去法学如都同现当没动面起看定天分还进好小部其些主样理心她本前开但因只从想实日军者意无力它与长把机十民第公此已工使情明性知全三又关点正业外将两高间由问很最重并物手应战向头文体政美相见被利什二等产或新己制身果加西斯月话合回特代内信表化老给世位次度门任常先海通教儿原东声提立及比员解水名真论处走义各入几口认条平系气题活尔更别打女变四神总何电数安少报才结反受目太量再感建务做接必场件计管期市直德资命山金指克许统区保至队形社便空决治展马科司五基眼书非则听白却界达光放强即像难且权思王象完设式色路记南品住告类求据程北边死张该交规万取拉格望觉术领共确传师观清今切院让识候带导争运笑飞风步改收根干造言联持组每济车亲极林服快办议往元英士证近失转夫令准布始怎呢存未远叫台单影具罗字爱击流备兵连调深商算质团集百需价花党华城石级整府离况亚请技际约示复病息究线似官火断精满支视消越器容照须九增研写称企八功吗包片史委乎查轻易早曾除农找装广显吧阿李标谈吃图念六引历首医局突专费号尽另周较注语仅考落青随选列武红响虽推势参希古众构房半节土投某案黑维革划敌致陈律足态护七兴派孩验责营星够章音跟志底站严巴例防族供效续施留讲型料终答紧黄绝奇察母京段依批群项故按河米围江织害斗双境客纪采举杀攻父苏密低朝友诉止细愿千值仍男钱破网热助倒育属坐帝限船脸职速刻乐否刚威毛状率甚独球般普怕弹校苦创假久错承印晚兰试股拿脑预谁益阳若哪微尼继送急血惊伤素药适波夜省初喜卫源食险待述陆习置居劳财环排福纳欢雷警获模充负云停木游龙树疑层冷洲冲射略范竟句室异激汉村哈策演简卡罪判担州静退既衣您宗积余痛检差富灵协角占配征修皮挥胜降阶审沉坚善妈刘读超免压银买皇养怀执副乱抗犯追帮宣佛岁航优怪香著田铁控税左右份穿艺背阵草脚概恶块顿敢守酒岛托央户烈洋哥索胡款靠评版宝座释景顾弟登货互付伯慢欧换闻危忙核暗姐介坏讨丽良序升监临亮露永呼味野架域沙掉括舰鱼杂误湾吉减编楚肯测败屋跑梦散温困剑渐封救贵枪缺楼县尚毫移娘朋画班智亦耳恩短掌恐遗固席松秘谢鲁遇康虑幸均销钟诗藏赶剧票损忽巨炮旧端探湖录叶春乡附吸予礼港雨呀板庭妇归睛饭额含顺输摇招婚脱补谓督毒油疗旅泽材灭逐莫笔亡鲜词圣择寻厂睡博勒烟授诺伦岸奥唐卖俄炸载洛健堂旁宫喝借君禁阴园谋宋避抓荣姑孙逃牙束跳顶玉镇雪午练迫爷篇肉嘴馆遍凡础洞卷坦牛宁纸诸训私庄祖丝翻暴森塔默握戏隐熟骨访弱蒙歌店鬼软典欲萨伙遭盘爸扩盖弄雄稳忘亿刺拥徒姆杨齐赛趣曲刀床迎冰虚玩析窗醒妻透购替塞努休虎扬途侵刑绿兄迅套贸毕唯谷轮库迹尤竞街促延震弃甲伟麻川申缓潜闪售灯针哲络抵朱埃抱鼓植纯夏忍页杰筑折郑贝尊吴秀混臣雅振染盛怒舞圆搞狂措姓残秋培迷诚宽宇猛摆梅毁伸摩盟末乃悲拍丁赵硬麦蒋操耶阻订彩抽赞魔纷沿喊违妹浪汇币丰蓝殊献桌瓦莱援译夺汽烧距裁偏符勇触课敬哭懂墙袭召罚侠厅拜巧侧韩冒债曼融惯享戴童犹乘挂奖绍厚纵障讯涉彻刊丈爆乌役描洗玛患妙镜唱烦签仙彼弗症仿倾牌陷鸟轰咱菜闭奋庆撤泪茶疾缘播朗杜奶季丹狗尾仪偷奔珠虫驻孔宜艾桥淡翼恨繁寒伴叹旦愈潮粮缩罢聚径恰挑袋灰捕徐珍幕映裂泰隔启尖忠累炎暂估泛荒偿横拒瑞忆孤鼻闹羊呆厉衡胞零穷舍码赫婆魂灾洪腿胆津俗辩胸晓劲贫仁偶辑邦恢赖圈摸仰润堆碰艇稍迟辆废净凶署壁御奉旋冬矿抬蛋晨伏吹鸡倍糊秦盾杯租骑乏隆诊奴摄丧污渡旗甘耐凭扎抢绪粗肩梁幻菲皆碎宙叔岩荡综爬荷悉蒂返井壮薄悄扫敏碍殖详迪矛霍允幅撒剩凯颗骂赏液番箱贴漫酸郎腰舒眉忧浮辛恋餐吓挺励辞艘键伍峰尺昨黎辈贯侦滑券崇扰宪绕趋慈乔阅汗枝拖墨胁插箭腊粉泥氏彭拔骗凤慧媒佩愤扑龄驱惜豪掩兼跃尸肃帕驶堡届欣惠册储飘桑闲惨洁踪勃宾频仇磨递邪撞拟滚奏巡颜剂绩贡疯坡瞧截燃焦殿伪柳锁逼颇昏劝呈搜勤戒驾漂饮曹朵仔柔俩孟腐幼践籍牧凉牲佳娜浓芳稿竹腹跌逻垂遵脉貌柏狱猜怜惑陶兽帐饰贷昌叙躺钢沟寄扶铺邓寿惧询汤盗肥尝匆辉奈扣廷澳嘛董迁凝慰厌脏腾幽怨鞋丢埋泉涌辖躲晋紫艰魏吾慌祝邮吐狠鉴械咬邻赤挤弯椅陪割揭韦悟聪雾锋梯猫祥阔誉筹丛牵鸣沈阁穆屈旨袖猎臂蛇贺柱抛鼠瑟戈牢逊迈欺吨琴衰瓶恼燕仲诱狼池疼卢仗冠粒遥吕玄尘冯抚浅敦纠钻晶岂峡苍喷耗凌敲菌赔涂粹扁亏寂煤熊恭湿循暖糖赋抑秩帽哀宿踏烂袁侯抖夹昆肝擦猪炼恒慎搬纽纹玻渔磁铜齿跨押怖漠疲叛遣兹祭醉拳弥斜档稀捷肤疫肿豆削岗晃吞宏癌肚隶履涨耀扭坛拨沃绘伐堪仆郭牺歼墓雇廉契拼惩捉覆刷劫嫌瓜歇雕闷乳串娃缴唤赢莲霸桃妥瘦搭赴岳嘉舱俊址庞耕锐缝悔邀玲惟斥宅添挖呵讼氧浩羽斤酷掠妖祸侍乙妨贪挣汪尿莉悬唇翰仓轨枚盐览傅帅庙芬屏寺胖璃愚滴疏萧姿颤丑劣柯寸扔盯辱匹俱辨饿蜂哦腔郁溃谨糟葛苗肠忌溜鸿爵鹏鹰笼丘桂滋聊挡纲肌茨壳痕碗穴膀卓贤卧膜毅锦欠哩函茫昂薛皱夸豫胃舌剥傲拾窝睁携陵哼棉晴铃填饲渴吻扮逆脆喘罩卜炉柴愉绳胎蓄眠竭喂傻慕浑奸扇柜悦拦诞饱乾泡贼亭夕爹酬儒姻卵氛泄杆挨僧蜜吟猩遂狭肖甜霞驳裕顽摘矮秒卿畜咽披辅勾盆疆赌塑畏吵囊嗯泊肺骤缠冈羞瞪吊贾漏斑涛悠鹿俘锡卑葬铭滩嫁催璇翅盒蛮矣潘歧赐鲍锅廊拆灌勉盲宰佐啥胀扯禧辽抹筒棋裤唉朴咐孕誓喉妄拘链驰栏逝窃艳臭纤棵趁匠盈翁愁瞬婴孝颈倘浙谅蔽畅赠妮莎尉冻跪闯葡厨鸭颠遮谊圳吁仑辟瘤嫂陀框谭亨钦庸歉芝吼甫衫摊宴嘱衷娇陕矩浦讶耸裸碧摧薪淋耻胶屠鹅饥盼脖虹翠崩账萍逢赚撑翔倡绵猴枯巫昭怔渊凑溪蠢禅阐旺寓藤匪伞碑挪琼脂谎慨菩萄狮掘抄岭晕逮砍掏狄晰罕挽脾舟痴蔡剪脊弓懒叉拐喃僚捐姊骚拓歪粘柄坑陌窄湘兆崖骄刹鞭芒筋聘钩棍嚷腺弦焰耍俯厘愣厦恳饶钉寡憾摔叠惹喻谱愧煌徽溶坠煞巾滥洒堵瓷咒姨棒郡浴媚淮哎屁漆淫巢吩撰啸滞玫硕钓蝶膝姚茂躯吏猿寨恕渠戚辰舶颁惶狐讽笨袍嘲啡泼衔倦涵雀旬僵撕肢垄夷逸茅侨舆窑涅蒲谦杭弊勋刮郊凄捧浸砖鼎篮蒸饼亩肾陡爪兔殷贞荐哑炭坟眨搏咳拢舅昧擅爽咖搁禄雌哨巩绢螺裹昔轩谬谍龟媳姜瞎冤鸦蓬巷琳栽沾诈斋瞒彪厄咨纺罐桶壤糕颂膨谐垒咕隙辣绑宠嘿兑霉挫稽辐乞纱裙嘻哇绣杖塘衍轴攀膊譬斌祈踢肆坎轿棚泣屡躁邱凰溢椎砸趟帘帆栖窜丸斩堤塌贩厢掀喀乖谜捏阎滨虏匙芦苹卸沼钥株祷剖熙哗劈怯棠胳桩瑰娱娶沫嗓蹲焚淘嫩韵衬匈钧竖峻豹捞菊鄙魄兜哄颖镑屑蚁壶怡渗秃迦旱哟咸焉谴宛稻铸锻伽詹毙恍贬烛骇芯汁桓坊驴朽靖佣汝碌迄冀荆崔雁绅珊榜诵傍彦醇笛禽勿娟瞄幢寇睹贿踩霆呜拱妃蔑谕缚诡篷淹腕煮倩卒勘馨逗甸贱炒灿敞蜡囚栗辜垫妒魁谣寞蜀甩涯枕丐泳奎泌逾叮黛燥掷藉枢憎鲸弘倚侮藩拂鹤蚀浆芙垃烤晒霜剿蕴圾绸屿氢驼妆捆铅逛淑榴丙痒钞蹄犬躬昼藻蛛褐颊奠募耽蹈陋侣魅岚侄虐堕陛莹荫狡阀绞膏垮茎缅喇绒搅凳梭丫姬诏钮棺耿缔懈嫉灶匀嗣鸽澡凿纬沸畴刃遏烁嗅叭熬瞥骸奢拙栋毯桐砂莽泻坪梳杉晤稚蔬蝇捣顷麽尴镖诧尬硫嚼羡沦沪旷彬芽狸冥碳咧惕暑咯萝汹腥窥俺潭崎麟捡拯厥澄萎哉涡滔暇溯鳞酿茵愕瞅暮衙诫斧兮焕棕佑嘶妓喧蓉删樱伺嗡娥梢坝蚕敷澜杏绥冶庇挠搂倏聂婉噪稼鳍菱盏匿吱寝揽髓秉哺矢啪帜邵嗽挟缸揉腻驯缆晌瘫贮觅朦僻隋蔓咋嵌虔畔琐碟涩胧嘟蹦冢浏裔襟叨诀旭虾簿啤擒枣嘎苑牟呕骆凸熄兀喔裳凹赎屯膛浇灼裘砰棘橡碱聋姥瑜毋镰呛弛咙瞩屎绣琶爹跚吏').split('');

  var GLYPH = {
    CELL: 48,      // 单字格 48px
    GRID: 16,      // 一张图 16×16 个字
    SIG: 12,       // 12×12 灰度签名（144 维）
    refSig: null,  // 系统字体签名表
    refChars: null,
    refDen: null,  // 每张签名的墨量，用来先粗筛
    famSig: {},    // fam -> { chars, sig }
    map: {},       // fam -> { 码位: 真字 }（跨题累积）
    dead: {},      // fam -> 1（画不出/没替换，别再试）
    job: {}        // fam -> Promise
  };

  var REF_FONT = '"Microsoft YaHei","PingFang SC","Noto Sans CJK SC","Source Han Sans SC","WenQuanYi Micro Hei","Heiti SC",sans-serif';

  function famCss(f) {
    var s = String(f || '').trim();
    if (!s) return 'sans-serif';
    // 已经是字体栈（参考字体）就别再套引号，否则整串会被当成一个不存在的家族名
    if (s.indexOf(',') >= 0) return s;
    s = s.replace(/["']/g, '');
    return /[\s]/.test(s) ? '"' + s + '"' : s;
  }

  // 一批字画进一张大图，返回每字的归一化灰度签名（一次 getImageData，快）
  function glyphSigs(chars, fam) {
    var per = GLYPH.GRID * GLYPH.GRID;
    var step = GLYPH.CELL / GLYPH.SIG;
    var out = new Array(chars.length);
    for (var start = 0; start < chars.length; start += per) {
      var chunk = chars.slice(start, start + per);
      var w = GLYPH.GRID * GLYPH.CELL;
      var h = Math.ceil(chunk.length / GLYPH.GRID) * GLYPH.CELL;
      var cv = document.createElement('canvas');
      cv.width = w; cv.height = h;
      var ctx = null;
      try { ctx = cv.getContext('2d', { willReadFrequently: true }); } catch (e) { ctx = null; }
      if (!ctx) return null;
      ctx.fillStyle = '#fff';
      ctx.fillRect(0, 0, w, h);
      ctx.fillStyle = '#000';
      ctx.font = Math.round(GLYPH.CELL * 0.76) + 'px ' + famCss(fam);
      ctx.textAlign = 'center';
      ctx.textBaseline = 'middle';
      for (var i = 0; i < chunk.length; i++) {
        if (!chunk[i]) continue;
        ctx.fillText(chunk[i], (i % GLYPH.GRID) * GLYPH.CELL + GLYPH.CELL / 2,
          Math.floor(i / GLYPH.GRID) * GLYPH.CELL + GLYPH.CELL / 2);
      }
      var data;
      try { data = ctx.getImageData(0, 0, w, h).data; } catch (e) { return null; }
      for (var k = 0; k < chunk.length; k++) {
        var ox = (k % GLYPH.GRID) * GLYPH.CELL;
        var oy = Math.floor(k / GLYPH.GRID) * GLYPH.CELL;
        var s = new Float32Array(GLYPH.SIG * GLYPH.SIG);
        var mx = 0;
        for (var y = 0; y < GLYPH.SIG; y++) {
          for (var x = 0; x < GLYPH.SIG; x++) {
            var sum = 0;
            for (var yy = 0; yy < step; yy++) {
              var row = oy + y * step + yy;
              for (var xx = 0; xx < step; xx++) {
                sum += 255 - data[(row * w + ox + x * step + xx) * 4];
              }
            }
            var v = sum / (step * step);
            s[y * GLYPH.SIG + x] = v;
            if (v > mx) mx = v;
          }
        }
        // 归一化：字号、抗锯齿强度不同也能比
        if (mx > 6) for (var q = 0; q < s.length; q++) s[q] /= mx;
        out[start + k] = s;
      }
    }
    return out;
  }

  function sigDot(a, b) {
    var dot = 0, na = 0, nb = 0;
    for (var i = 0; i < a.length; i++) {
      var x = a[i], y = b[i];
      dot += x * y; na += x * x; nb += y * y;
    }
    if (na < 1e-6 || nb < 1e-6) return 0;
    return dot / Math.sqrt(na * nb);
  }

  function sigInk(s) {
    var t = 0;
    for (var i = 0; i < s.length; i++) t += s[i];
    return t / s.length;
  }

  function ensureRef() {
    if (GLYPH.refSig) return GLYPH.refSig;
    var chars = [], seen = {};
    for (var i = 0; i < GLYPH_CHARS.length; i++) {
      var c = GLYPH_CHARS[i];
      if (!c || seen[c]) continue;
      seen[c] = 1; chars.push(c);
    }
    var sig = glyphSigs(chars, REF_FONT);
    if (!sig) return null;
    GLYPH.refChars = chars;
    GLYPH.refSig = sig;
    GLYPH.refDen = sig.map(sigInk);
    return sig;
  }

  // 码位 → 真字。判据是「比原字更像」：字体只是换皮时，原字自比分数最高，一个都不会改。
  function buildGlyphMap(codes, fam) {
    var ref = ensureRef();
    if (!ref) return null;
    var src = glyphSigs(codes, famCss(fam));
    if (!src) return null;
    // 字体缺字时每个码位都画成同一个「豆腐块」，这种没法解，直接放弃
    var uniq = {}, un = 0;
    for (var u = 0; u < src.length; u++) {
      if (!src[u]) continue;
      var key = '';
      for (var z = 0; z < 16; z++) key += Math.round(src[u][z * 9] * 9);
      if (!uniq[key]) { uniq[key] = 1; un++; }
    }
    if (un < Math.max(2, Math.ceil(codes.length * 0.4))) return null;
    var idx = {}, j;
    for (j = 0; j < GLYPH.refChars.length; j++) idx[GLYPH.refChars[j]] = j;
    var map = {}, ok = 0, self = 0, sumBest = 0, sumMargin = 0;
    for (var i = 0; i < codes.length; i++) {
      var s = src[i];
      var den = sigInk(s);
      if (den < 0.02) continue;            // 空字形（豆腐块/空格），别猜
      var own = idx[codes[i]];
      var ownScore = (own === undefined) ? 0 : sigDot(s, ref[own]);
      var best = 0, second = 0, bi = -1;
      for (j = 0; j < ref.length; j++) {
        if (Math.abs(GLYPH.refDen[j] - den) > 0.22) continue;   // 墨量差太多直接跳过
        var v = sigDot(s, ref[j]);
        if (v > best) { second = best; best = v; bi = j; }
        else if (v > second) second = v;
      }
      if (bi < 0 || best < 0.66 || best - second < 0.015) continue;
      // 跟「原字」一样像 → 这个码位根本没被替换
      if (best - ownScore < 0.08) { self++; continue; }
      var ch = GLYPH.refChars[bi];
      if (!ch) continue;
      map[codes[i]] = ch;
      ok++;
      sumBest += best;
      sumMargin += (best - second);
    }
    return {
      map: map, ok: ok, self: self, total: codes.length,
      avg: ok ? sumBest / ok : 0, margin: ok ? sumMargin / ok : 0
    };
  }

  function decodeByMap(s, map) {
    if (!map) return s;
    return String(s).replace(/[\u4e00-\u9fa5]/g, function (c) { return map[c] || c; });
  }

  // 主入口：把题干和选项一起还原。返回 null 表示没法解（走原来的「提示模型推断」）
  // 等字体真的可用再画。canvas 在字体没就绪时会静默回落到默认字体，
  // 画出来是「原字」而不是「替换后的字形」，比不出来还会误判。
  async function waitFont(fam, sample) {
    var spec = Math.round(GLYPH.CELL * 0.76) + 'px ' + famCss(fam);
    try {
      if (!document.fonts || !document.fonts.load) return true;
      await document.fonts.load(spec, sample);
      if (!document.fonts.check || document.fonts.check(spec, sample)) return true;
      await document.fonts.ready;
      if (document.fonts.check(spec, sample)) return true;
      await new Promise(function (r) { setTimeout(r, 400); });
      return !document.fonts.check || document.fonts.check(spec, sample);
    } catch (e) { return false; }
  }

  async function decodeWithFont(qText, texts, fam) {
    if (!CFG.garbleDecode) return null;
    if (GLYPH.dead[fam]) return null;
    var src = qText + ' ' + (texts || []).join(' ');
    var all = src.match(/[\u4e00-\u9fa5]/g) || [];
    if (!all.length) return null;

    // 同一个字体跨题复用：已经解出来的字不再重算（一页 20 题，重算是几十倍的浪费）
    var memo = GLYPH.map[fam];
    if (!memo) {
      memo = {};
      try {
        var raw = sessionStorage.getItem('cwb_dec:' + hash(fam));
        if (raw) memo = JSON.parse(raw) || {};
      } catch (e) {}
      GLYPH.map[fam] = memo;
    }

    var todo = [], seen = {};
    for (var i = 0; i < all.length && todo.length < 260; i++) {
      var c = all[i];
      if (seen[c] || memo[c]) continue;
      seen[c] = 1;
      todo.push(c);
    }

    if (todo.length) {
      var sample = todo.slice(0, 60).join('');
      if (!(await waitFont(fam, sample))) return null;   // 字体还没到，下一题再试
      var r = null;
      try { r = buildGlyphMap(todo, fam); } catch (e) { r = null; }
      if (!r) { GLYPH.dead[fam] = 1; return null; }      // 字体缺字/画不出，别再试
      // 质量闸：分数太低说明画出来的不是这个字体（canvas 回落了），宁可不改也别乱改
      if (r.ok && (r.avg < 0.78 || r.margin < 0.02)) {
        logOnce('garble-low', '字体反爬解码置信度偏低（' + r.avg.toFixed(2) + '），'
          + '这次不自动改题干，仍按「让模型按上下文推断」处理', 'warn', true);
        return null;
      }
      for (var k in r.map) memo[k] = r.map[k];
      if (r.ok) {
        try { sessionStorage.setItem('cwb_dec:' + hash(fam), JSON.stringify(memo)); } catch (e) {}
      }
    }

    var n = 0, kk;
    for (kk in memo) if (memo[kk]) n++;
    if (!n) return null;   // 一个码位都没被替换 → 这个字体只是换皮，按正常题处理

    /* 改动率闸（v3.9.2，v3.11.1 收窄量算范围）
     * 实测踩坑：学习通正常题干的字体就是 CXChineseQuote，customFontOn 一命中就判「反爬」，
     * 接着字形比对把一批正常字误当成「形近替换字」，整句被改成「(早选题)…既矛牟着…」。
     * 真反爬是**整段逐字替换**（命中率接近 100%），换皮字体只会零星误判（实测约 40%）。
     * 所以再要一道硬阈值：低于 85% 一律按正常题处理，并把这个字体拉黑，后面不再试。
     *
     * v3.11.1 bug：这里原来拿 qText（整题盒文本）算比率。qText 里还混着**正常字体的选项**
     * 和「单选题」标注，它们不可能被替换，把真反爬的命中率稀释到 46%，直接被误拒。
     * 现在只量题干段（选项之前的文本），并扣掉题型标注/题号——它们本来就不该算替换。
     */
    var stemOnly = qText, cut = stemOnly.length;
    for (var si = 0; si < (texts || []).length; si++) {
      var ot = String(texts[si] || '').trim();
      if (ot.length < 2) continue;                 // 「对」「错」这种单字太容易撞题干，别拿来切
      var at = stemOnly.indexOf(ot);
      if (at > 0 && at < cut) cut = at;            // 取最早出现的选项位置，题干里碰巧含选项词也不怕
    }
    stemOnly = stemOnly.slice(0, cut);
    stemOnly = stemOnly
      .replace(/[（(]\s*(?:单选|多选|判断|填空|简答|不定项|单项选择|多项选择)[题]?\s*[）)]/g, ' ')
      .replace(/(^|\s)\d+\s*[.、．)]\s*/g, ' ');
    var han = stemOnly.match(/[\u4e00-\u9fa5]/g) || [];
    var hit = 0;
    for (var hi = 0; hi < han.length; hi++) if (memo[han[hi]]) hit++;
    var ratio = han.length ? (hit / han.length) : 0;
    if (han.length >= 8 && ratio < 0.85) {
      GLYPH.dead[fam] = 1;
      logOnce('garble-ratio', '题干套了自定义字体（' + fam + '）但只有 '
        + Math.round(ratio * 100) + '% 的字像替换字，判定为「换皮字体」，不改题干', 'warn', true);
      return null;
    }

    return {
      qText: decodeByMap(qText, memo),
      texts: (texts || []).map(function (t) { return decodeByMap(t, memo); }),
      n: n, fam: fam
    };
  }

  // 调试钩子：控制台里 __cwbGlyph.probe('埏','ObfTest') 能直接看匹配结果
  window.__cwbGlyph = {
    sigs: glyphSigs, ref: ensureRef, build: buildGlyphMap, map: GLYPH.map,
    probe: function (ch, fam, top) {
      var r = ensureRef();
      if (!r) return 'no ref';
      var s = glyphSigs([ch], famCss(fam))[0];
      var arr = [];
      for (var i = 0; i < r.length; i++) {
        arr.push({ c: GLYPH.refChars[i], v: +sigDot(s, r[i]).toFixed(4), d: +Math.abs(GLYPH.refDen[i] - sigInk(s)).toFixed(3) });
      }
      arr.sort(function (a, b) { return b.v - a.v; });
      return arr.slice(0, top || 5);
    }
  };

  // 从 OpenAI 兼容响应里取出正文
  // 把各家的返回格式统一成纯文本。
  // 实测踩过的坑：推理模型（DeepSeek-R1 / GLM-Z1 / QwQ）把正文放在 reasoning_content，
  // content 是空串；被 max_tokens 截断时 content 也可能是空；有的网关返回 choices[0].text。
  function pickContent(rawText) {
    var j = null;
    try { j = JSON.parse(rawText); } catch (e) { return String(rawText || ''); }
    if (!j) return String(rawText || '');
    if (j.error) {
      throw new Error(typeof j.error === 'string' ? j.error : (j.error.message || '模型返回错误'));
    }
    if (j.choices && j.choices[0]) {
      var ch = j.choices[0];
      var c = ch.message || ch.delta || {};
      var txt = '';
      if (typeof c.content === 'string') txt = c.content;
      else if (Array.isArray(c.content)) {
        txt = c.content.map(function (p) { return (p && p.text) || ''; }).join('');
      }
      if (!txt && typeof c.reasoning_content === 'string') txt = c.reasoning_content;
      if (!txt && typeof ch.text === 'string') txt = ch.text;
      if (!txt && ch.finish_reason === 'length') {
        var e1 = new Error('输出被 max_tokens 截断（多半是推理模型把额度花在思考上）');
        e1.truncated = true;
        throw e1;
      }
      if (!txt) {
        var e2 = new Error('模型返回了空内容（finish_reason=' + (ch.finish_reason || '?') + '）');
        e2.empty = true;
        throw e2;
      }
      return txt;
    }
    if (typeof j.content === 'string') return j.content;      // ollama / 部分网关
    if (typeof j.response === 'string') return j.response;    // 部分本地推理服务
    if (typeof j.text === 'string') return j.text;
    return String(rawText || '');
  }

  // 全角字母 → 半角（模型偶尔会吐 Ａ Ｂ Ｃ，JSON.parse 出来是另一套码位）
  function toHalfWidthLetters(s) {
    return String(s || '').replace(/[\uFF21-\uFF3A\uFF41-\uFF5A]/g, function (c) {
      return String.fromCharCode(c.charCodeAt(0) - 0xFEE0);
    });
  }

  // 「B」「ABD」「A,C」「A、B 和 C」都拆成 ['A','B','C']
  function splitAnswerToken(s) {
    var t = toHalfWidthLetters(String(s || '')).trim();
    if (!t) return [];
    var out = [];
    var push = function (x) { if (x && out.indexOf(x) < 0) out.push(x); };
    // 连写：ABD / abc
    if (/^[A-Ha-h]{2,8}$/.test(t)) {
      for (var i = 0; i < t.length; i++) push(t.charAt(i).toUpperCase());
      return out;
    }
    // 带分隔符：A,B / A、B / A 和 B / A/B
    var parts = t.split(/\s*[,，、;；\/|和及与]\s*/);
    if (parts.length > 1) {
      for (var j = 0; j < parts.length; j++) {
        var p = parts[j].trim();
        var m = p.match(/^([A-Ha-h])(?:\s*[.、．)）:：].*)?$/);
        if (m) push(m[1].toUpperCase());
      }
      if (out.length) return out;
    }
    return out;
  }

  // 模型明确说「不知道」时别把它当答案，否则会被映射成 A 白白丢分
  var NO_ANSWER_RE = /^(无法|不能|难以|不好|暂|暂无)?(确定|判断|回答|作答|识别|分辨|得出结论)$|^(不知道|不确定|无法确定|无法判断|暂无答案|没有答案|无)$/;

  function parseAnswer(raw) {
    var s = toHalfWidthLetters(String(raw || '')).trim();
    // 去掉 ```json 包裹（有些模型爱加，且大小写不一）
    s = s.replace(/```[a-zA-Z]*\s*/g, '').replace(/```/g, '').trim();
    var obj = null;
    try { obj = JSON.parse(s); } catch (e) {
      var m = s.match(/\{[\s\S]*\}/);
      if (m) { try { obj = JSON.parse(m[0]); } catch (e2) {} }
    }
    var ans = null, reason = '';
    if (obj) {
      ans = (obj.answer !== undefined) ? obj.answer
        : (obj.answers !== undefined) ? obj.answers
          : (obj.result !== undefined) ? obj.result
            : (obj.choice !== undefined) ? obj.choice
              : (obj.option !== undefined) ? obj.option
                : (obj.selected !== undefined) ? obj.selected
                  : obj.ans;
      reason = obj.reason || obj.explain || obj.explanation || obj.analysis || '';
    }
    if (ans === null || ans === undefined) {
      // 退化 1：文本里找「答案：B」「正确选项是 C」「选项 B」「选 A」
      var m2 = s.match(/(?:答案|正确选项|应选|选择|选项|选)\s*(?:是|为)?\s*[:：]?\s*([A-Ha-h](?:\s*[,，、和/]\s*[A-Ha-h])*)/);
      if (m2) ans = m2[1];
      // 退化 1b：整段就是「ABD」这种连写
      if (ans === null && /^[A-Ha-h]{1,8}$/.test(s)) ans = s;
      // 退化 2：整段就是「正确 / 错误」（判断题最常见的裸回答）
      if (ans === null) {
        var bare = s.replace(/^[^:：]{0,8}[:：]/, '').trim();
        if (/^(正确|错误|对|错|√|×|✓|✗|是|否|true|false)$/i.test(bare)) ans = bare;
      }
      // 退化 3：整段里的大写字母（英文单词里的不算，\b 已经挡掉了）
      if (ans === null) ans = (s.match(/\b[A-H]\b/g) || []).slice(0, 8);
      if (!reason) reason = s.slice(0, 60);
    }

    // 统一成字符串数组，并展开连写/分隔写法
    var list = [];
    if (Array.isArray(ans)) {
      for (var i = 0; i < ans.length; i++) {
        var one = String(ans[i] === null || ans[i] === undefined ? '' : ans[i]).trim();
        if (!one) continue;
        var sp = splitAnswerToken(one);
        if (sp.length) { for (var k = 0; k < sp.length; k++) if (list.indexOf(sp[k]) < 0) list.push(sp[k]); }
        else if (list.indexOf(one) < 0) list.push(one);
      }
    } else if (ans !== null && ans !== undefined) {
      list = splitAnswerToken(ans);
      if (!list.length) list = [String(ans).trim()];
    }
    // 过滤「不确定」这类非答案
    list = list.filter(function (x) { return x && !NO_ANSWER_RE.test(String(x).replace(/\s+/g, '')); });

    /* 分项把握（v3.10）。多选题的判分是「全对满分 / 漏选给一半 / 错选 0」，
     * 所以「某一项要不要勾」不是靠票数，而是靠这一项本身的把握：
     * 漏选只丢一半，错选整题归零，盈亏平衡点正好在 p=0.5，阈值取 0.55 留一点余量。 */
    var conf = {};
    if (obj) {
      var co = obj.conf || obj.confidence || obj.probs || obj.prob || obj.scores;
      if (co && typeof co === 'object' && !Array.isArray(co)) {
        for (var ck in co) {
          var cv = Number(co[ck]);
          if (!isFinite(cv)) continue;
          if (cv > 1 && cv <= 100) cv = cv / 100;   // 有的模型给百分数
          if (cv < 0 || cv > 1) continue;
          conf[String(ck).trim()] = cv;
        }
      }
    }
    return { answer: list, reason: String(reason || '').slice(0, 80), conf: conf };
  }

  // 把字母答案映射到选项索引
  function letterToIndex(a, optCount) {
    var m = String(a).match(/^([A-Ha-h])$/);
    if (m) return m[1].toUpperCase().charCodeAt(0) - 65;
    // 可能是 "A. xxx" 或直接文本
    var m2 = String(a).match(/^\s*([A-Ha-h])\s*[.、．)）:：]/);
    if (m2) return m2[1].toUpperCase().charCodeAt(0) - 65;
    // 数字
    if (/^\d+$/.test(a)) return parseInt(a, 10) - 1;
    return -1;
  }

  /* ================= 精度引擎：多次采样 + 乱序投票 + 复核 =================
   * 依据：
   *  - Self-Consistency（Wang et al., ICLR 2023）：同一题采样多条推理路径再投票，
   *    ARC-challenge +3.9%、AQuA +12.2%；前提是「有唯一答案」的封闭题，正好是选择题。
   *  - LLMs Sensitivity to Option Order（NAACL 2024 Findings, arXiv 2308.11483）：
   *    只调换选项位置，GPT-4 的准确率最多差 75%（零样本），因为模型有位置偏差；
   *    论文给出的最有效缓解办法就是「随机重排选项 + 多数投票」，提升可达 8 个百分点。
   * 所以这里每次采样都把选项换个顺序，模型只能靠内容判断，再把字母映射回原位置计票。
   */

  var TRUE_WORDS = /^(正确|对|是|√|✓|true|t|yes|y)$/i;
  var FALSE_WORDS = /^(错误|错|否|×|✗|false|f|no|n)$/i;

  function voteCount() {
    var m = String(CFG.answerMode || 'balanced');
    var n = m === 'fast' ? 1 : (m === 'strict' ? 5 : 3);
    return Math.max(1, Math.min(n, Number(CFG.maxVotes) || 5));
  }

  /* 单题票数预算（v3.10 核心）。
   * 真机数据：21 题 63 次请求拿 97.6 分。失分只有 1 题、是「多选漏选」，
   * 单选 9 题和判断 6 题全对——也就是说 balanced 的三票对它们纯属重复扣费。
   * 于是按题型重分配：
   *   单选/判断 1 票（本来就全对，且判断题只有两个选项，位置偏差影响最小）
   *   多选 multiVote 票（唯一真实失分点，值得多花一次）
   *   填空/简答 1 票（自由文本投票没有意义）
   */
  function voteBudget(multi, hasOpts) {
    if (String(CFG.goalMode || 'pass') === 'full') return voteCount();
    if (!hasOpts) return 1;
    if (multi) return Math.max(1, Math.min(Number(CFG.multiVote) || 2, Number(CFG.maxVotes) || 5));
    return 1;
  }

  // 选项文本（剥掉 input 的 value 和 A. 前缀）
  function optStrings(opts) {
    return (opts || []).map(function (o) { return stripLabel(optText(o)).trim(); });
  }

  // 选择题比较用归一化：去空白/标点，是非题统一成「正确 / 错误」
  function normalizeChoiceText(t) {
    var s = stripLabel(String(t || '')).trim().toLowerCase();
    s = s.replace(/[\s\u3000]+/g, '').replace(/[。．.，,、；;：:！!？?"'“”‘’()（）\[\]【】<>《》]/g, '');
    if (!s) return '';
    if (TRUE_WORDS.test(s)) return '正确';
    if (FALSE_WORDS.test(s)) return '错误';
    return s;
  }

  // 确定性洗牌：seed 0 表示原序
  function permOf(n, seed) {
    var a = [], i;
    for (i = 0; i < n; i++) a.push(i);
    if (!seed || n < 2) return a;
    var st = Math.abs(Math.floor(seed)) % 2147483647 || 1;
    for (i = n - 1; i > 0; i--) {
      st = (st * 1103515245 + 12345) % 2147483648;
      var k = st % (i + 1);
      var t = a[i]; a[i] = a[k]; a[k] = t;
    }
    return a;
  }

  // 把模型给的答案（字母 / 选项文本 / 是非词）映射回「原始选项下标」
  function mapAnswerToIdx(ans, texts, order) {
    var out = [];
    var n = texts.length;
    var ord = order || texts.map(function (_, i) { return i; });
    for (var i = 0; i < ans.length; i++) {
      var a = ans[i];
      var li = letterToIndex(a, ord.length);
      if (li >= 0 && li < ord.length) {
        var oi = ord[li];
        if (out.indexOf(oi) < 0) out.push(oi);
        continue;
      }
      var at = normalizeChoiceText(a);
      if (!at) continue;
      var best = -1, j;
      for (j = 0; j < n; j++) {
        if (normalizeChoiceText(texts[j]) === at) { best = j; break; }
      }
      if (best < 0) {
        for (j = 0; j < n; j++) {
          var ot = normalizeChoiceText(texts[j]);
          if (ot && (ot.indexOf(at) >= 0 || at.indexOf(ot) >= 0)) { best = j; break; }
        }
      }
      if (best >= 0 && out.indexOf(best) < 0) out.push(best);
    }
    return out;
  }

  // 一次采样
  async function askVote(qText, texts, order, temp, start, hint) {
    var prompt = buildPromptOrdered(qText, texts, order, hint);
    var raw = await callModelRetry(prompt, { temperature: temp, start: start || 0 });
    var parsed = parseAnswer(raw);
    return {
      idxs: mapAnswerToIdx(parsed.answer, texts, order), parsed: parsed,
      order: order, raw: raw, confIdx: mapConfToIdx(parsed.conf, texts, order)
    };
  }

  /* conf 的 key 可能是字母（"A"）也可能是选项原文，统一映射回「原始选项下标」。
   * 同一项在多票里出现时取最大值——保守起见宁可高估把握，别把确定项漏掉。 */
  function mapConfToIdx(conf, texts, order) {
    var out = {}, k;
    if (!conf) return out;
    for (k in conf) {
      var v = conf[k];
      var len = (order || texts).length;
      var li = letterToIndex(k, len);
      if (li >= 0) {
        var oi = order ? order[li] : li;
        if (oi >= 0 && oi < texts.length) out[oi] = Math.max(out[oi] || 0, v);
        continue;
      }
      var nt = normalizeChoiceText(k);
      if (!nt) continue;
      for (var j = 0; j < texts.length; j++) {
        if (normalizeChoiceText(texts[j]) === nt) { out[j] = Math.max(out[j] || 0, v); break; }
      }
    }
    return out;
  }

  /* 多选计票（v3.10）：优先用分项把握，把握缺失时才回落「过半票」。
   * 返回 low 便于日志里说明「哪几项被判为不勾、把握多少」。 */
  function tallyMultiWithConf(votes, confs, nOpts) {
    var best = {}, i, o;
    for (i = 0; i < confs.length; i++) {
      var c = confs[i] || {};
      for (o in c) {
        var oi = +o;
        if (!(oi >= 0 && oi < nOpts)) continue;
        best[oi] = Math.max(best[oi] || 0, c[oi]);
      }
    }
    var keys = Object.keys(best);
    var thr = Number(CFG.multiConfMin);
    if (!isFinite(thr)) thr = 0.55;
    var chosen = [], low = [];
    for (i = 0; i < keys.length; i++) {
      o = +keys[i];
      if (best[o] >= thr) chosen.push(o);
      else low.push(String.fromCharCode(65 + o) + String(best[o].toFixed(2)));
    }
    if (chosen.length) {
      chosen.sort(function (a, b) { return a - b; });
      var minC = Infinity;
      for (i = 0; i < chosen.length; i++) minC = Math.min(minC, best[chosen[i]] || 0);
      return { idxs: chosen, conf: minC, cnt: best, N: confs.length, low: low, byConf: true };
    }
    // 模型没给 conf，或给了但一项都没过阈值：退回原来的过半投票
    return tallyVotes(votes, nOpts, true);
  }

  // 计票：单选取票最多的那个；多选逐项过半
  function tallyVotes(votes, nOpts, multi) {
    var N = votes.length, cnt = {}, i, j;
    for (i = 0; i < N; i++) {
      var v = votes[i] || [], uniq = [];
      for (j = 0; j < v.length; j++) {
        if (v[j] >= 0 && v[j] < nOpts && uniq.indexOf(v[j]) < 0) uniq.push(v[j]);
      }
      if (!multi && uniq.length > 1) uniq = [uniq[0]];   // 单选给了多个：只认第一个
      for (j = 0; j < uniq.length; j++) cnt[uniq[j]] = (cnt[uniq[j]] || 0) + 1;
    }
    var keys = Object.keys(cnt).map(Number);
    if (!keys.length) return { idxs: [], conf: 0, cnt: cnt, N: N };

    var chosen = [];
    if (multi) {
      var thr = Math.ceil(N / 2);
      for (i = 0; i < keys.length; i++) if (cnt[keys[i]] >= thr) chosen.push(keys[i]);
      if (!chosen.length) {
        var mx = 0;
        for (i = 0; i < keys.length; i++) mx = Math.max(mx, cnt[keys[i]]);
        for (i = 0; i < keys.length; i++) if (cnt[keys[i]] === mx) chosen.push(keys[i]);
      }
    } else {
      var best = -1, bc = 0;
      for (i = 0; i < keys.length; i++) {
        if (cnt[keys[i]] > bc) { bc = cnt[keys[i]]; best = keys[i]; }
      }
      chosen = [best];
    }
    chosen.sort(function (a, b) { return a - b; });
    var minC = Infinity;
    for (i = 0; i < chosen.length; i++) minC = Math.min(minC, cnt[chosen[i]] || 0);
    return { idxs: chosen, conf: N ? minC / N : 0, cnt: cnt, N: N };
  }

  // 复核：把分歧摆给模型，让它只做一件事——重新判断
  function buildJudgePrompt(qText, texts, cand, cnt, N) {
    var lines = [CFG.promptTpl, '', '题目：', qText, '', '选项：'];
    for (var i = 0; i < texts.length; i++) {
      lines.push(String.fromCharCode(65 + i) + '. ' + texts[i]);
    }
    var dis = cand.length
      ? cand.map(function (i) {
        return String.fromCharCode(65 + i) + '（' + (cnt[i] || 0) + '/' + N + ' 票）';
      }).join('、')
      : '暂时没有';
    lines.push('', '前几次作答出现了分歧：' + dis + '。');
    lines.push('请抛开前面的结论，重新逐项核对，只输出一行 JSON。');
    return lines.join('\n');
  }

  // 修复：上一次的回复解析不出选项字母时，用最短的指令再要一次
  // 这不是「再答一遍」，是「把你已经想好的结论换个格式给我」，所以 temp=0、字数很少
  function buildRepairPrompt(qText, texts, raw) {
    var lines = ['你上一条回答无法被程序解析。现在只做一件事：给出选项字母，不要任何解释。', '', '题目：', qText, '', '选项：'];
    for (var i = 0; i < texts.length; i++) {
      lines.push(String.fromCharCode(65 + i) + '. ' + texts[i]);
    }
    var prev = String(raw || '').replace(/\s+/g, ' ').slice(0, 200);
    if (prev) lines.push('', '你上一条回答：' + prev);
    lines.push('', '只允许两种输出格式（不要代码块、不要换行说明）：');
    lines.push('单选 {"answer":"B"}');
    lines.push('多选 {"answer":["A","C"]}');
    lines.push('如果确实无法判断，输出 {"answer":""}。');
    return lines.join('\n');
  }

  // 主入口：返回 { parsed, idxs, conf, votes }
  // 约定：真的调不通 → throw；调通了但答不出可解析的东西 → 返回 empty:true，由调用方降级处理
  async function askEngine(qText, texts, multi, hint) {
    var n = texts.length;
    if (!n) {
      // 填空/简答：自由文本投票没意义，单次即可
      var raw0 = await callModelRetry(buildPromptOrdered(qText, null, null, hint));
      var p0 = parseAnswer(raw0);
      return { parsed: p0, idxs: [], conf: 1, votes: 1, empty: !p0.answer.length, raw: raw0 };
    }

    var N = voteBudget(multi, true);
    // 免 Key 通道匿名限速约 45 秒/题。v3.10 起不再一刀切砍到 1 票：
    // 多选占分最重（真机 6 题 28.8 分，唯一失分也在这里），值得为它多花 45 秒。
    var ups = usableProviders();
    var onlyFree = ups.length > 0 && ups.every(function (x) {
      var ps = presetById(x.id);
      return x.noKey || (ps && ps.noKey);
    });
    if (onlyFree && N > 2) {
      N = 2;
      logOnce('acc-nokey', '只有免 Key 通道（限速约 45 秒/题），免答题降到 2 票；填一个免费 Key 能快很多', 'warn', true);
    }
    var votes = [], confs = [], raws = [], first = null, lastErr = null, i;

    for (i = 0; i < N; i++) {
      // 第 1 票用原顺序（最自然的读法），其余打乱；seed 跟题目绑定，同题可复现
      var order = (CFG.voteShuffle && i > 0) ? permOf(n, i * 7919 + (qText.length * 31) % 997) : permOf(n, 0);
      var temp = i === 0 ? (Number(CFG.temperature) || 0.2) : 0.75;
      try {
        var r = await askVote(qText, texts, order, temp, CFG.crossModel ? i : 0, hint);
        votes.push(r.idxs);
        confs.push(r.confIdx || {});
        raws.push(r.raw);
        if (!first || (!first.idxs.length && r.idxs.length)) first = r;
      } catch (e) { lastErr = e; }
    }
    if (!votes.length) throw (lastErr || new Error('全部采样失败'));

    var t = multi ? tallyMultiWithConf(votes, confs, n) : tallyVotes(votes, n, multi);
    var judged = false, repaired = false;

    // 一票都没落到选项上：先要一次「纯格式修复」，比换通道重答一遍便宜得多。
    // 实测模型经常已经想对了，只是把结论写成了中文句子（"应选 B，因为…"），
    // 老版本直接判失败，日志里就是连片的「模型没给出可用答案」。
    if (!t.idxs.length) {
      var prevRaw = String(raws.filter(Boolean)[0] || '');
      if (prevRaw) {
        try {
          var fr = await callModelRetry(buildRepairPrompt(qText, texts, prevRaw),
            { temperature: 0, start: 0, maxTokens: 128 });
          var fidx = mapAnswerToIdx(parseAnswer(fr).answer, texts, null);
          if (fidx.length) {
            votes.push(fidx);
            confs.push({});
            t = multi ? tallyMultiWithConf(votes, confs, n) : tallyVotes(votes, n, multi);
            repaired = true;
          }
        } catch (e) { /* 修复也失败就走降级 */ }
      }
    }

    /* 复核只在「值得复核」时才发（v3.10）。
     * pass 模式的目标是过线而不是满分：单选/判断本来 1 票就够，再复核一次等于白花一次请求；
     * 只有多选（唯一真实失分点）且把握不足时才补。full 模式保持原逻辑。 */
    var passMode = String(CFG.goalMode || 'pass') !== 'full';
    var cap = Math.max(3, Number(CFG.maxVotes) || 5);
    var wantJudge = CFG.judgeOnTie && votes.length < cap && (t.conf < 0.6 || !t.idxs.length)
      && (!passMode || multi || !t.idxs.length);
    if (wantJudge) {
      try {
        var jr = await callModelRetry(buildJudgePrompt(qText, texts, t.idxs, t.cnt, votes.length),
          { temperature: 0.2, start: 0 });
        var jidx = mapAnswerToIdx(parseAnswer(jr).answer, texts, null);
        if (jidx.length) {
          votes.push(jidx);
          confs.push({});
          t = multi ? tallyMultiWithConf(votes, confs, n) : tallyVotes(votes, n, multi);
          judged = true;
        }
      } catch (e) { /* 复核失败就用原票 */ }
    }

    if (!t.idxs.length) {
      // 答不出来不是「调用失败」：把模型原话带回去，让上层记成「待人工」而不是报错刷屏
      var sample = String(raws.filter(Boolean)[0] || '').replace(/\s+/g, ' ').slice(0, 160);
      return {
        parsed: { answer: [], reason: '' }, idxs: [], conf: 0,
        votes: votes.length, judged: judged, repaired: repaired,
        empty: true, raw: sample
      };
    }

    var letters = t.idxs.map(function (x) { return String.fromCharCode(65 + x); });
    return {
      parsed: { answer: letters, reason: (first && first.parsed.reason) || '' },
      idxs: t.idxs, conf: t.conf, votes: votes.length, judged: judged,
      repaired: repaired, cnt: t.cnt, low: t.low || [], byConf: !!t.byConf
    };
  }

  /* ---- 全卷一致性校验（v3.10）----
   * 真机教训：第 5 题「社会主义核心价值观的『底色』是」我们答了「中华文明」，
   * 而同一张卷子的第 17 题判断题「『社会主义』是社会主义核心价值观的底色」被判「对」。
   * 两题自相矛盾，模型答每一题时都只看得到自己那道题，永远不会自己发现。
   * 逐题重新投一遍要 45 秒×N；把整卷压成一份清单让模型横向比对，只要一次请求。
   * 成本约 1500 token，收益是抓出这类「跨题矛盾」，比多投几票划算得多。
   */
  var XCHECK = { url: '', at: 0, done: 0 };

  function buildXCheckPrompt(rows) {
    var lines = [
      '下面是同一份试卷已作答的记录（清单序号 + 题干 + 选项 + 我的答案）。',
      '只做一件事：找出题与题之间自相矛盾的答案（同一知识点，两题给出相反结论），',
      '并指出你认为错误的题、给出正确选项字母。没有矛盾就返回空数组。',
      'q 必须照抄清单里那道题的题干开头（20 字左右）；n 只是清单行号，',
      '若题干自带别的序号，一律以 q 为准，我们会按题干把它认回对应的题。',
      '只输出一行 JSON：{"fix":[{"q":"题干开头20字","n":5,"answer":["B"]}],"why":"≤20字"}'
    ];
    lines.push('', '清单：');
    for (var i = 0; i < rows.length; i++) {
      var r = rows[i];
      lines.push(r.n + '. ' + (r.multi ? '[多选] ' : '') + r.q);
      lines.push('   选项 ' + r.opts);
      lines.push('   我的答案 ' + (r.mine || '空'));
    }
    return lines.join('\n');
  }

  function parseXCheck(raw) {
    var s = toHalfWidthLetters(String(raw || '')).replace(/```[a-zA-Z]*\s*/g, '').replace(/```/g, '').trim();
    var obj = null;
    try { obj = JSON.parse(s); } catch (e) {
      var m = s.match(/\{[\s\S]*\}/);
      if (m) { try { obj = JSON.parse(m[0]); } catch (e2) {} }
    }
    if (!obj) return [];
    var arr = obj.fix || obj.fixes || obj.wrong || obj.change || [];
    if (!Array.isArray(arr)) return [];
    var out = [];
    for (var i = 0; i < arr.length; i++) {
      var it = arr[i] || {};
      // q 是模型照抄的题干开头，用来认回题目；旧模型只给 n 的仍兼容
      var qRaw = it.q !== undefined ? it.q : (it.stem !== undefined ? it.stem
        : (it.title !== undefined ? it.title : (it.question !== undefined ? it.question : '')));
      var qNum = /^\s*\d+\s*$/.test(String(qRaw));   // 旧模型把 q 当题号
      var q = (typeof qRaw === 'string' && !qNum) ? qRaw.replace(/\s+/g, ' ').trim() : '';
      var nRaw = it.n !== undefined ? it.n : (it.num !== undefined ? it.num
        : (it.no !== undefined ? it.no : (qNum ? qRaw : '')));
      var n = Number(nRaw);
      var ans = it.answer !== undefined ? it.answer : (it.a !== undefined ? it.a : it.correct);
      if (!(n >= 1) && !q) continue;
      var list = Array.isArray(ans) ? ans : splitAnswerToken(ans);
      list = (list || []).map(function (x) { return String(x).trim(); })
        .filter(function (x) { return x && !NO_ANSWER_RE.test(String(x).replace(/\s+/g, '')); });
      if (list.length) out.push({ n: n >= 1 ? n : 0, q: q, answer: list });
    }
    return out;
  }

  /* 题干匹配（v3.11）：绝不把 collectQuestions 的下标当平台题号用。
   * 模型回传的 q 是它从清单里照抄的题干开头，按它认回对应的 row。
   * 短串覆盖率而非全串 Dice：20 字题干对 70 字清单行，全串 Dice 只有 0.45，会漏。 */
  function xcheckNorm(s) {
    return String(s || '').replace(/\s+/g, '')
      // 题号/题型前缀会挡住开头比对（清单行自带「5. 5.（单选题）…」）
      .replace(/^[0-9０-９]+[.．、)]?/, '')
      .replace(/^[\[（(]?(单选|多选|判断|填空|简答|不定项)[题]?[\]）)]?/, '')
      .replace(/[，。、；：？！,.;:?!"'“”‘’()（）\[\]【】《》<>·—\-_]/g, '');
  }

  function xcheckStemScore(q, stem) {
    var qn = xcheckNorm(q), sn = xcheckNorm(stem);
    if (qn.length < 4 || !sn) return 0;
    // 覆盖率：q 的二元组有多少落进 stem（模型可能多抄/少抄几个字）
    var A = bigramsOf(qn), B = bigramsOf(sn), inter = 0, k;
    for (k in A.set) if (B.set[k]) inter++;
    var cover = A.n ? inter / A.n : 0;
    // 开头相似度：共享长串的两道题靠开头区分
    // （「社会主义核心价值观的底色」 vs 「社会主义是社会主义核心价值观的底色」）
    var headLen = Math.min(qn.length, sn.length, 12), headHit = 0, i;
    for (i = 0; i < headLen - 1; i++) {
      if (qn.slice(i, i + 2) === sn.slice(i, i + 2)) headHit++;
    }
    var head = headLen > 1 ? headHit / (headLen - 1) : (qn.slice(0, 1) === sn.slice(0, 1) ? 1 : 0);
    return 0.45 * cover + 0.55 * head;
  }

  function matchXCheckRow(fx, rows) {
    var q = String((fx && fx.q) || '').replace(/\s+/g, ' ').trim();
    if (xcheckNorm(q).length < 6) return null;   // 太短会撞题，宁可走 n 兜底
    var hits = [], i;
    for (i = 0; i < rows.length; i++) {
      var stem = String(rows[i].q || '').replace(/\s+/g, ' ').trim();
      if (!stem) continue;
      var score = xcheckStemScore(q, stem);
      if (score >= 0.8) hits.push({ row: rows[i], score: score });
    }
    if (!hits.length) return null;
    hits.sort(function (a, b) { return b.score - a.score; });
    // 两题题干恰好很像：用模型给的清单序号做二次确认，对不上就不动
    if (hits.length > 1 && hits[0].score - hits[1].score < 0.08) {
      var byNum = null;
      for (i = 0; i < hits.length; i++) {
        if (hits[i].row.n === Number(fx.n)) byNum = hits[i].row;
      }
      return byNum || null;
    }
    return hits[0].row;
  }

  async function crossCheckPage() {
    if (!CFG.crossCheck || isPaused()) return 0;
    if (XCHECK.busy) return 0;                       // quizTick 每 2.5 秒一跑，别并发起来
    if (XCHECK.url !== location.href) { XCHECK.url = location.href; XCHECK.done = 0; XCHECK.at = 0; }
    if (XCHECK.done) return 0;
    XCHECK.busy = 1;
    try {
      return await crossCheckOnce();
    } finally {
      XCHECK.busy = 0;
    }
  }

  async function crossCheckOnce() {
    var qs = collectQuestions();
    if (qs.length < 4) return 0;

    var rows = [], boxesOf = {}, modelSourced = 0;
    for (var i = 0; i < qs.length; i++) {
      var b = qs[i];
      var k = questionKey(b);
      var a = quizState.answers[k];
      var opts = findOptions(b);
      if (opts.length < 2 || !a || !a.a) continue;
      // 全是题库/缓存来的答案说明这一页本来就没花请求，再为它花一次校验费不值
      if (!/题库/.test(String(a.why || '')) && !a.cached) modelSourced++;
      var texts = optStrings(opts);
      var row = {
        n: i + 1,
        q: stemText(b).replace(/\s+/g, ' ').slice(0, 70),
        opts: texts.map(function (t, j) { return String.fromCharCode(65 + j) + '.' + t.slice(0, 26); }).join(' '),
        mine: String(a.a).replace(/[^A-H]/g, ''),
        multi: isMultiBox(b, opts)
      };
      rows.push(row);
      boxesOf[row.n] = { box: b, opts: opts };
    }
    if (rows.length < 4) return 0;
    if (modelSourced < 2) {
      XCHECK.done = 1;
      log('全卷校验跳过：这一页的答案基本都来自题库/缓存，没必要再花一次请求');
      return 0;
    }

    XCHECK.done = 1;   // 先标记：失败了这一页也不再重试，避免反复烧钱
    XCHECK.at = Date.now();
    log('全卷校验：' + rows.length + ' 题横向比对一次，找跨题矛盾（1 次请求）');

    var fixes = [];
    try {
      var raw = await callModelRetry(buildXCheckPrompt(rows), { temperature: 0, start: 0, maxTokens: 200 });
      fixes = parseXCheck(raw);
    } catch (e) {
      log('全卷校验失败（' + (e && e.message ? e.message : e) + '），保留原答案', 'warn');
      return 0;
    }

    var applied = 0;
    for (var f = 0; f < fixes.length; f++) {
      var fx = fixes[f];
      // v3.11：先按题干认回题目——页面顺序 ≠ 平台题号时，照 n 改会改到别的题
      var row = matchXCheckRow(fx, rows);
      var byStem = !!row;
      if (!row && fx.n >= 1) {
        for (var j = 0; j < rows.length; j++) if (rows[j].n === fx.n) { row = rows[j]; break; }
      }
      if (!row) {
        log('全卷校验跳过一条改判：题干「' + String(fx.q || '').slice(0, 24)
          + '」在本页认不出对应的题（n=' + fx.n + '）', 'warn');
        continue;
      }
      var tgt = boxesOf[row.n];
      if (!tgt) continue;
      var idxs = pickOption(tgt.opts, fx.answer);
      if (!idxs.length) continue;
      var cur = String((quizState.answers[questionKey(tgt.box)] || {}).a || '').replace(/[^A-H]/g, '');
      var nxt = idxs.map(function (x) { return String.fromCharCode(65 + x); }).join(',');
      if (cur === nxt.replace(/,/g, '')) continue;
      log('全卷校验改判：' + (byStem ? '题干「' + String(fx.q).slice(0, 20) + '」' : '第 ' + fx.n + ' 题')
        + ' ' + (cur || '空') + ' → ' + nxt, 'warn');
      try {
        var ok = await applyAnswer(tgt.box, {
          parsed: { answer: fx.answer, reason: '全卷校验改判' }, opts: tgt.opts, idxs: idxs
        });
        if (ok) {
          quizState.answers[questionKey(tgt.box)] = { a: nxt.replace(/,/g, ''), conf: 1, why: '全卷校验' };
          applied++;
        }
      } catch (e) { /* 单题改判失败不影响其它 */ }
      await sleep(400 + Math.floor(Math.random() * 400));
    }
    if (!fixes.length) log('全卷校验没发现跨题矛盾', 'ok');
    return applied;
  }

  /* 字符二元组 Dice 系数：中文选项/题干匹配最稳的轻量算法。
   * 参考 xu20060420fan-cell/chaoxing-auto-answer-script 的 lib/matcher.js：
   * 归一化后相等 = 1；短串是长串子串 = 0.85+；否则 bigram Dice。
   * 用它替掉「includes 就算命中」的粗糙匹配，能少一批「答案对但选项没勾上」。
   */
  function bigramsOf(str) {
    var t = String(str || '')
      .replace(/[\s\u3000·,，。.、;；:：!！?？\-—_－—()（）\[\]【】《》<>{}~～|｜\/\\+=*&^%$#@`"'“”‘’]/g, '')
      .toLowerCase();
    var set = {}, n = 0;
    if (t.length === 1) { set[t] = 1; return { set: set, n: 1 }; }
    for (var i = 0; i < t.length - 1; i++) {
      var g = t.slice(i, i + 2);
      if (!set[g]) { set[g] = 1; n++; }
    }
    return { set: set, n: n };
  }

  function diceSim(a, b) {
    var A = bigramsOf(a), B = bigramsOf(b);
    if (!A.n && !B.n) return a === b ? 1 : 0;
    if (!A.n || !B.n) return 0;
    var inter = 0, k;
    for (k in A.set) if (B.set[k]) inter++;
    return (2 * inter) / (A.n + B.n);
  }

  function pickOption(opts, ansList) {
    var picked = [];
    for (var i = 0; i < ansList.length; i++) {
      var a = ansList[i];
      var idx = letterToIndex(a, opts.length);
      if (idx >= 0 && idx < opts.length) { picked.push(idx); continue; }
      // 文本匹配
      var at = stripLabel(String(a)).toLowerCase();
      if (!at) continue;
      for (var j = 0; j < opts.length; j++) {
        var ot = stripLabel(text(opts[j])).toLowerCase();
        if (ot && (ot === at || ot.indexOf(at) >= 0 || at.indexOf(ot) >= 0)) {
          if (picked.indexOf(j) < 0) picked.push(j);
          break;
        }
      }
    }

    // 兜底：整段答案文本与哪个选项最像（≥0.5 才认，避免乱配到无关选项）
    if (!picked.length && ansList.length) {
      var joined = ansList.join(' ');
      var best = -1, bestScore = 0.5;
      for (var k = 0; k < opts.length; k++) {
        var sc = diceSim(joined, stripLabel(text(opts[k])));
        if (sc > bestScore) { bestScore = sc; best = k; }
      }
      if (best >= 0) picked.push(best);
    }
    return picked;
  }

  /* ---- 选项点击：多策略 + 点完校验 ----
   * 踩过的坑（每个都真实存在）：
   *  1. 选项是 div/li，事件绑在 mousedown / pointerdown 上，单发 click 无效
   *  2. input 被 CSS 藏起来（width:0/opacity:0），input.click() 被页面 preventDefault
   *  3. React/Vue 受控组件只认「页面 realm」的 MouseEvent，userscript 沙箱里 new 的不认
   *  4. 多选题重复点同一项 = 取消勾选，不能盲目再点一次
   * 所以：每次尝试后都要校验选中状态，没选中才换下一种打法。
   */

  function optionInput(el) {
    if (!el || el.nodeType !== 1) return null;
    if (el.tagName === 'INPUT' && /^(radio|checkbox)$/i.test(el.type)) return el;
    var inp = null;
    try { inp = el.querySelector('input[type="radio"],input[type="checkbox"]'); } catch (e) { inp = null; }
    if (inp) return inp;
    try {
      var lab = el.closest && el.closest('label');
      if (lab && lab.control) return lab.control;
    } catch (e) {}
    return null;
  }

  /* 是否已选中：input.checked → aria → class → 内部勾选图标 → 祖先节点的平台自定义态
   *
   * 学习通/超星这类平台不写 input，选中态画在**选项父级 span 的 class** 上：
   *   <li><span class="check_answer">A</span><span class="answer_p">…</span></li>
   * 单选/判断是 check_answer，多选是 check_answer_dx。
   * 参考开源实现（Khihl-lucky/ChaoXing-AutoAnswer）确认：它判「是否已选」就是读这两个 class，
   * 完全不看 input.checked。我们原来只看自身和内部，所以这类页面永远判「没选中」，
   * 于是一题点四遍、最后判失败 —— 这就是「点了没反应」的一大来源。
   */
  var OPT_ON_ANY = /(^|[\s_-])(on|active|checked|selected|cur|current|right|choose|chosen|correct|is-checked|is-selected)([\s_-]|$)/i;
  // 必须按「类名 token」精确匹配：学习通的未选中态叫 check_answer_no，
  // 用子串匹配会把「未选」判成「已选」，整题跳过不点（实测踩到）。
  var OPT_ON_STRICT = /(^|\s)(check_answer|check_answer_dx|answer_checked|option_selected|option_checked|choose_ok|select_ok)(\s|$)|(^|\s)icon[-_]?(dui|right|ok|check)(\s|$)/i;

  function optionState(el) {
    if (!el) return false;
    var inp = optionInput(el);
    if (inp) return !!inp.checked;

    var nodes = [el];
    try {
      var inner = el.querySelectorAll('[aria-checked],[aria-selected],[class]');
      for (var i = 0; i < inner.length && i < 12; i++) nodes.push(inner[i]);
    } catch (e) {}
    for (var j = 0; j < nodes.length; j++) {
      var n = nodes[j];
      if (!n.getAttribute) continue;
      if (n.getAttribute('aria-checked') === 'true' || n.getAttribute('aria-selected') === 'true') return true;
      // 内部既认泛词（on/active/checked），也认平台专用词（check_answer…）：
      // 选项宿主是 li 时，状态画在它的子 span 上，只认泛词会永远读不到。
      var c = clsOf(n);
      if (OPT_ON_ANY.test(c) || OPT_ON_STRICT.test(c)) return true;
    }

    // 祖先层：只认「明确表示选项被选中」的词，不用 on/active/cur 这些泛词，
    // 否则题目容器本身带 active（当前题高亮）就会把整题判成已选。
    var up = el.parentElement, d = 0;
    while (up && d < 3) {
      if (OPT_ON_STRICT.test(clsOf(up))) return true;
      up = up.parentElement;
      d++;
    }

    // 兄弟节点：学习通把状态画在**兄弟** span 上
    //   <li><span class="check_answer"></span><span class="answer_p">A. xxx</span></li>
    // 只看自身/内部/祖先都读不到，于是判「没选中」→ 换策略再点 → 多选题被点成取消。
    if (el.parentElement) {
      var sibs = el.parentElement.children || [];
      for (var k = 0; k < sibs.length; k++) {
        if (sibs[k] !== el && OPT_ON_STRICT.test(clsOf(sibs[k]))) return true;
      }
    }
    return false;
  }

  /* 页面上下文桥：把点击逻辑注入页面 realm，绕开沙箱事件对象不被 React 识别的问题 */
  function PAGE_BRIDGE() {
    if (window.__cwbClick) return;
    window.__cwbClick = function (el, mode) {
      try {
        if (!el || !el.dispatchEvent) return false;
        if (mode === 'jq') {
          var $ = window.jQuery || window.$;
          if ($ && $.fn) { $(el).trigger('click'); return true; }
          return false;
        }
        var r = el.getBoundingClientRect();
        var x = Math.round(r.left + r.width / 2) || 0;
        var y = Math.round(r.top + r.height / 2) || 0;
        var fire = function (type, Ctor, extra) {
          var ev = null;
          try {
            var init = {
              bubbles: true, cancelable: true, view: window, detail: 1,
              clientX: x, clientY: y, screenX: x, screenY: y, button: 0,
              buttons: (type === 'mousedown' || type === 'pointerdown') ? 1 : 0
            };
            if (extra) for (var k in extra) init[k] = extra[k];
            ev = new Ctor(type, init);
          } catch (e) {
            try {
              ev = document.createEvent('MouseEvents');
              ev.initMouseEvent(type, true, true, window, 1, x, y, x, y, false, false, false, false, 0, null);
            } catch (e2) { return; }
          }
          el.dispatchEvent(ev);
        };
        if (window.PointerEvent) fire('pointerdown', PointerEvent, { pointerId: 1, pointerType: 'mouse', isPrimary: true });
        fire('mousedown', MouseEvent);
        try { el.focus(); } catch (e) {}
        if (window.PointerEvent) fire('pointerup', PointerEvent, { pointerId: 1, pointerType: 'mouse', isPrimary: true });
        fire('mouseup', MouseEvent);
        fire('click', MouseEvent);
        return true;
      } catch (e) { return false; }
    };
  }

  var bridge = { tried: false, ok: false };

  function ensureBridge() {
    if (bridge.tried) return bridge.ok;
    bridge.tried = true;
    try {
      var s = document.createElement('script');
      s.textContent = '(' + PAGE_BRIDGE.toString() + ')();';
      (document.head || document.documentElement).appendChild(s);
      if (s.parentNode) s.parentNode.removeChild(s);
      bridge.ok = typeof UW.__cwbClick === 'function';
    } catch (e) { bridge.ok = false; }
    if (!bridge.ok) log('页面禁止内联脚本，改用本地事件派发（多数站点仍有效）', 'warn');
    return bridge.ok;
  }

  function pageClick(el, mode) {
    if (!ensureBridge()) return false;
    try { return !!UW.__cwbClick(el, mode); } catch (e) { return false; }
  }

  // 本地 realm 的指针序列（页面桥被 CSP 拦掉时的替补）
  function localSeq(el) {
    if (!el || !el.dispatchEvent) return false;
    try {
      var r = el.getBoundingClientRect();
      var x = Math.round(r.left + r.width / 2) || 0;
      var y = Math.round(r.top + r.height / 2) || 0;
      var mk = function (type, extra) {
        var init = { bubbles: true, cancelable: true, view: window, detail: 1, clientX: x, clientY: y, button: 0 };
        if (extra) for (var k in extra) init[k] = extra[k];
        var ev;
        try { ev = new MouseEvent(type, init); }
        catch (e) { ev = document.createEvent('MouseEvents'); ev.initMouseEvent(type, true, true, window, 1, x, y, x, y, false, false, false, false, 0, null); }
        el.dispatchEvent(ev);
      };
      mk('mousedown', { buttons: 1 });
      try { el.focus(); } catch (e) {}
      mk('mouseup', { buttons: 0 });
      mk('click', { buttons: 0 });
      return true;
    } catch (e) { return false; }
  }

  function labelFor(el) {
    try {
      if (el.tagName === 'LABEL') return el;
      var lab = el.closest && el.closest('label');
      if (lab) return lab;
      var inp = optionInput(el);
      if (inp && inp.id) {
        var doc = el.ownerDocument || document;
        var q = doc.querySelector('label[for="' + String(inp.id).replace(/["\\]/g, '') + '"]');
        if (q) return q;
      }
    } catch (e) {}
    return null;
  }

  // 单选（radio）判定：用来防「模型给多个字母把单选点成最后一个」
  function isRadioGroup(opts) {
    for (var i = 0; i < opts.length; i++) {
      var inp = optionInput(opts[i]);
      if (inp && inp.type === 'radio') return true;
    }
    return false;
  }

  async function selectOption(optEl, want) {
    if (!optEl) return false;
    want = want !== false;
    // 已经是要的状态就直接算成功：多选题再点一次会被取消
    if (optionState(optEl) === want) return true;

    // 风控：按概率先走一段鼠标轨迹 + 犹豫再点。
    // 注意这是"形状像人"，不是绕过 isTrusted——脚本派发的事件 isTrusted 恒为 false。
    if (CFG.riskOn && CFG.riskHuman && Math.random() < (Number(CFG.riskHumanP) || 0.35)) {
      try { await humanMove(optEl); } catch (e) {}
      await humanPause(0.6);
    }
    riskAct('opt');

    var inp = optionInput(optEl);
    var lab = labelFor(optEl);
    var tries = [
      ['input', function () { if (!inp) return false; inp.click(); return true; }],
      ['label', function () { if (!lab) return false; lab.click(); return true; }],
      ['seq', function () { return pageClick(optEl, 'seq'); }],
      ['mouse', function () { return localSeq(optEl); }],
      ['jq', function () { return pageClick(optEl, 'jq'); }],
      ['host', function () { return clickEl(optEl); }],
      // 父元素兜底：学习通的 click 绑在 .answer_p 的父级 li 上，点 .answer_p 本身不触发。
      // 但必须严格限制——父元素要是「整组选项的容器」，点它会触发页面重绘，
      // 把我们手里的 optEl 变成游离节点，后面写 checked 就全写到孤儿节点上了（实测踩到）。
      ['parent', function () {
        var p = optEl.parentElement;
        if (!p || isOwn(p)) return false;
        var t = text(p), own = text(optEl);
        if (!t || !own) return false;
        if (t.length > own.length + 12) return false;             // 父元素明显包了别的内容
        var ins = 0;
        try { ins = p.querySelectorAll('input[type="radio"],input[type="checkbox"]').length; } catch (e) { ins = 0; }
        if (ins > 1) return false;                                // 包了一整组选项
        return pageClick(p, 'jq') || pageClick(p, 'seq') || clickEl(p);
      }]
    ];

    for (var i = 0; i < tries.length; i++) {
      var ok = false;
      try { ok = tries[i][1](); } catch (e) { ok = false; }
      await sleep(70);
      if (optionState(optEl) === want) return true;
    }

    // 最后兜底：直接写状态（React 受控组件要绕开原型上的 value tracking）
    if (inp) {
      try {
        var proto = Object.getPrototypeOf(inp);
        var desc = proto && Object.getOwnPropertyDescriptor(proto, 'checked');
        if (desc && desc.set) desc.set.call(inp, want); else inp.checked = want;
        inp.dispatchEvent(new Event('input', { bubbles: true }));
        inp.dispatchEvent(new Event('change', { bubbles: true }));
        try { inp.dispatchEvent(new MouseEvent('click', { bubbles: true, cancelable: true, view: window })); } catch (e) {}
      } catch (e) {}
      await sleep(60);
      if (optionState(optEl) === want) return true;
      return false;   // 有 input 就能可靠判定，没变就是真失败
    }

    // 纯 DOM 选项（没有 input）：选中状态可能画在 canvas / 伪元素 / 内联样式里，
    // 我们无法判定。这种情况下「点过一次」就当成功，否则会整题判失败、进度不涨。
    return true;
  }

  // 兼容旧调用（同步语义保留，内部走完整策略）
  function clickOption(optEl) {
    var inp = optionInput(optEl);
    if (inp) {
      try { inp.click(); fireInput(inp); return true; } catch (e) {}
    }
    return clickEl(optEl);
  }

  /* ---- 富文本编辑器：textarea 只是壳，直接写 value 页面读不到 ----
   * 学习通/超星的填空简答用 UEditor：真正的编辑器实例挂在 window.UE 上，
   * 必须 UE.getEditor(id).setContent(val) 才生效（参考 Khihl-lucky/ChaoXing-AutoAnswer）。
   * 同类还有 UMEditor / KindEditor / TinyMCE / CKEditor / wangEditor，一并适配。
   */
  function richEditorSet(ta, val) {
    var W = UW || window;
    var id = '';
    try { id = ta.id || ta.getAttribute('name') || ''; } catch (e) { id = ''; }
    if (!id) return false;

    // 1) UEditor
    try {
      if (W.UE && W.UE.getEditor) {
        var ed = W.UE.getEditor(id);
        if (ed && typeof ed.setContent === 'function') {
          ed.setContent(String(val));
          if (typeof ed.fireEvent === 'function') { try { ed.fireEvent('contentchange'); } catch (e) {} }
          return true;
        }
      }
    } catch (e) {}
    // 2) UMEditor
    try {
      if (W.UM && W.UM.getEditor) {
        var um = W.UM.getEditor(id);
        if (um && typeof um.setContent === 'function') { um.setContent(String(val)); return true; }
      }
    } catch (e) {}
    // 3) KindEditor
    try {
      if (W.KindEditor && W.KindEditor.instances) {
        var arr = W.KindEditor.instances;
        for (var i = 0; i < arr.length; i++) {
          var k = arr[i];
          if (k && k.textarea && k.textarea[0] === ta && typeof k.html === 'function') {
            k.html(String(val));
            return true;
          }
        }
      }
    } catch (e) {}
    // 4) TinyMCE / CKEditor
    try {
      if (W.tinymce && W.tinymce.get) {
        var tm = W.tinymce.get(id);
        if (tm && typeof tm.setContent === 'function') { tm.setContent(String(val)); return true; }
      }
    } catch (e) {}
    try {
      if (W.CKEDITOR && W.CKEDITOR.instances && W.CKEDITOR.instances[id]) {
        W.CKEDITOR.instances[id].setData(String(val));
        return true;
      }
    } catch (e) {}
    return false;
  }

  // React/Vue 受控输入框：直接改 .value 会被框架的 value tracking 判成「没变」
  function setNativeValue(el, val) {
    try {
      var proto = Object.getPrototypeOf(el);
      var desc = proto && Object.getOwnPropertyDescriptor(proto, 'value');
      if (desc && desc.set) desc.set.call(el, val);
      else el.value = val;
    } catch (e) {
      try { el.value = val; } catch (e2) { return false; }
    }
    return true;
  }

  // 富文本容器（contenteditable）：Quill / ProseMirror / 自研都用这套
  function fillContentEditable(box, val) {
    var ce = null;
    try {
      ce = box.querySelector('[contenteditable="true"], [contenteditable=""]');
    } catch (e) { ce = null; }
    if (!ce) return false;
    try {
      ce.focus();
      var sel = (ce.ownerDocument.defaultView || window).getSelection();
      var range = ce.ownerDocument.createRange();
      range.selectNodeContents(ce);
      sel.removeAllRanges();
      sel.addRange(range);
      var ok = false;
      try { ok = ce.ownerDocument.execCommand('insertText', false, String(val)); } catch (e) { ok = false; }
      if (!ok) ce.textContent = String(val);
      ce.dispatchEvent(new Event('input', { bubbles: true }));
      ce.dispatchEvent(new Event('change', { bubbles: true }));
      return true;
    } catch (e) { return false; }
  }

  function fillTextAnswer(box, ansList) {
    var all = Array.prototype.slice.call(
      box.querySelectorAll('textarea, input[type="text"], input:not([type])')
    ).filter(function (el) {
      return !el.readOnly && !el.disabled && !isOwn(el);
    });

    var tas = all.filter(function (el) { return el.tagName === 'TEXTAREA'; });

    // 多空填空：一空一个编辑器（UEditor 常见 name=answerEditor{题号}{序号}），按顺序对位
    if (tas.length > 1) {
      var filled = 0;
      for (var i = 0; i < tas.length; i++) {
        var v = String(ansList[i] !== undefined ? ansList[i] : (ansList[0] || ''))
          .replace(/^[A-Ha-h]\s*[.、．)）]\s*/, '');
        var done = richEditorSet(tas[i], v);
        if (!done) {
          try {
            tas[i].focus();
            setNativeValue(tas[i], v);
            fireInput(tas[i]);
            done = true;
          } catch (e) { done = false; }
        }
        if (done) filled++;
      }
      if (filled) {
        if (filled < tas.length) log('答案 ' + ansList.length + ' 个，作答框 ' + tas.length + ' 个，后 ' + (tas.length - filled) + ' 空留空', 'warn');
        return true;
      }
    }

    var ta = tas[0];
    if (ta) {
      var one = ansList.join('；').replace(/^[A-Ha-h]\s*[.、．)）]\s*/, '');
      // 先走富文本编辑器 API：UEditor 页面里写 textarea.value 是无效的（值不会被提交）
      if (richEditorSet(ta, one)) return true;
      try {
        ta.focus();
        setNativeValue(ta, one);
        fireInput(ta);
        try { ta.blur(); } catch (e) {}
        return true;
      } catch (e) { return false; }
    }

    var inputs = all.filter(function (el) { return el.tagName === 'INPUT'; });
    if (inputs.length > 1) {
      var n = Math.min(inputs.length, ansList.length);
      for (var j = 0; j < n; j++) {
        try {
          inputs[j].focus();
          setNativeValue(inputs[j], String(ansList[j] || '').replace(/^[A-Ha-h]\s*[.、．)）]\s*/, ''));
          fireInput(inputs[j]);
        } catch (e) {}
      }
      if (n < inputs.length) {
        log('答案 ' + ansList.length + ' 个，填空框 ' + inputs.length + ' 个，后 '
          + (inputs.length - n) + ' 空留空', 'warn');
      }
      return n > 0;
    }

    if (inputs.length === 1) {
      try {
        inputs[0].focus();
        setNativeValue(inputs[0], ansList.join('；').replace(/^[A-Ha-h]\s*[.、．)）]\s*/, ''));
        fireInput(inputs[0]);
        return true;
      } catch (e) { return false; }
    }

    // 没有 textarea / input：可能是 contenteditable 富文本
    return fillContentEditable(box, ansList.join('；'));
  }

  /* ---- 原生弹窗接管 ----
   * 平台的「确认提交？」「还有未做完的题，确定提交？」是 window.confirm。
   * 脚本点完提交就永久卡在这个弹窗上：人不在电脑前时，整晚都停在这一步。
   * 参考开源实现的做法（劫持 confirm 返回 true、吞掉「保存成功」alert）。
   * 只在提交这几秒内接管，事后立刻还原，不影响用户自己操作。
   */
  var DIALOG_GUARD = { on: false, timer: 0 };

  function bypassNativeDialogs(ms) {
    if (DIALOG_GUARD.on) return;
    var W = UW || window;
    var oldConfirm = W.confirm, oldAlert = W.alert;
    DIALOG_GUARD.on = true;
    try {
      W.confirm = function (msg) {
        log('已自动确认弹窗：' + String(msg || '').slice(0, 40), '');
        return true;
      };
      W.alert = function (msg) {
        var m = String(msg || '');
        if (/保存成功|提交成功|操作成功|已保存|答案已保存/.test(m)) {
          log('平台提示：' + m.slice(0, 40), 'ok');
          return;
        }
        return oldAlert.apply(W, arguments);
      };
    } catch (e) {}
    DIALOG_GUARD.timer = setTimeout(function () {
      try { W.confirm = oldConfirm; W.alert = oldAlert; } catch (e) {}
      DIALOG_GUARD.on = false;
    }, ms || 9000);
  }

  var SUBMIT_EXACT = /^(提交|交卷|提交答案|提交作业|确认提交|保存并提交|保存答案|完成作业|提交试卷)$/;
  var SUBMIT_FUZZY = /提交|交卷/;

  function doSubmit() {
    if (isPaused()) { log('已暂停，先点「继续」', 'warn'); return false; }
    var cands = qsa(sel(AD.submit)).filter(visible);
    var extra = byText(['提交', '交卷', '提交答案', '确认提交', '保存并提交']);
    cands = cands.concat(extra);

    // 去重 + 过滤危险词
    var seen = [];
    cands = cands.filter(function (el) {
      if (seen.indexOf(el) >= 0) return false;
      seen.push(el);
      var t = text(el).replace(/\s+/g, '');
      if (DANGER_RE.test(t)) return false;
      if (!t) return false;
      return true;
    });

    // 一轮：精确文案
    var pick = cands.filter(function (el) {
      return SUBMIT_EXACT.test(text(el).replace(/\s+/g, ''));
    });
    // 二轮：含「提交/交卷」但不含危险词，且不是纯图标按钮
    if (!pick.length) {
      pick = cands.filter(function (el) {
        var t = text(el).replace(/\s+/g, '');
        return SUBMIT_FUZZY.test(t) && t.length <= 10;
      });
    }

    if (!pick.length) {
      log('没找到提交按钮（已排除取消/关闭等）', 'warn');
      return false;
    }

    // 优先最靠后的（通常提交在右下）
    pick.sort(function (a, b) {
      var ra = a.getBoundingClientRect(), rb = b.getBoundingClientRect();
      return (rb.top + rb.left) - (ra.top + ra.left);
    });

    var target = pick[0];
    bypassNativeDialogs(9000);   // 点之前先接管 confirm，否则弹窗一出来就卡死
    if (clickEl(target)) {
      log('✓ 已点击提交：' + text(target).slice(0, 12));
      confirmDialog();
      return true;
    }
    log('提交按钮点击失败', 'err');
    return false;
  }

  // 提交后的二次确认弹窗（"确定提交吗？"）
  function confirmDialog() {
    var MODAL = '[class*="modal"],[class*="dialog"],[class*="confirm"],[class*="popup"],[class*="message-box"],[role="dialog"]';
    setTimeout(function () {
      var scopes = qsa(MODAL).filter(visible);
      if (!scopes.length) return;
      var OK = /^(确定|确认|是|继续提交|仍要提交|提交|好)$/;
      for (var s = 0; s < scopes.length; s++) {
        var btns = scopes[s].querySelectorAll('button, a, [role="button"], [class*="btn"]');
        for (var i = 0; i < btns.length; i++) {
          var t = text(btns[i]).replace(/\s+/g, '');
          if (OK.test(t) && !DANGER_RE.test(t) && visible(btns[i])) {
            clickEl(btns[i]);
            log('✓ 已确认弹窗：' + t);
            return;
          }
        }
      }
    }, 700);
  }

  // 计数只为压测用（__cwbDebug.qk.n），一次自增不影响性能
  var QK = { n: 0 };
  function questionKey(box) {
    QK.n++;
    // 用 hash 而不是前 120 字：同类题目开头一样（"1.（单选题）下列说法正确的是"）会撞 key，
    // 撞了就整题被跳过，白丢分。
    // 文本走 boxText：解析标签贴进题目后 text() 会变，不扣掉就会算出新 key 再答一遍。
    var t = stemText(box).slice(0, 800);
    var opts = findOptions(box).map(function (o) { return stripLabel(text(o)); }).join('|');
    return hash(t + '||' + opts);
  }

  // 取答案：先查缓存，未命中再问模型
  // 题库归一化：去掉所有空白，同题不同排版也能对上
  function normQ(t) {
    return String(t || '').replace(/\s+/g, '').slice(0, 300);
  }

  // 本地题库查找（省 token 的第一道闸）：题干 + 选项都要对上，对不上宁可不用
  function bankLookup(qText, opts) {
    var all = answerBank.all();
    if (!all.length) return null;
    var key = normQ(qText);
    if (!key) return null;
    var optKey = opts.map(function (o) { return stripLabel(optText(o)); }).join('|');
    for (var i = all.length - 1; i >= 0; i--) {
      var it = all[i];
      if (!it || !it.a) continue;
      if (normQ(it.q) !== key) continue;
      if (it.opts && it.opts.length && optKey) {
        if (it.opts.join('|') !== optKey) continue;   // 同题干不同选项，不是同一道题
      }
      var ans = String(it.a).split(/[,，\s]+/).filter(Boolean);
      if (!ans.length) continue;
      return { answer: ans, reason: ('题库命中 ' + (it.why || '')).slice(0, 60) };
    }
    return null;
  }

  // 这道题是不是多选（决定投票是「逐项过半」还是「取最多」）
  function isMultiBox(box, opts) {
    try { if (box.querySelector('input[type="checkbox"]')) return true; } catch (e) {}
    for (var i = 0; i < (opts || []).length; i++) {
      try { if (opts[i].querySelector && opts[i].querySelector('input[type="checkbox"]')) return true; } catch (e) {}
    }
    return /多选题|不定项|多项选择|多选/.test(boxText(box).slice(0, 300));
  }

  async function answerFor(box) {
    // 题干截断 600 字：真机 21 题的题干最长 120 字，1500 只是给极端情况兜底，
    // 但每一票都按 1500 计费，等于为「可能存在的长题」多付 3 倍 input token
    var qText = boxText(box).slice(0, 600);
    var opts = findOptions(box);
    var texts = optStrings(opts);
    var multi = isMultiBox(box, opts);

    // 0) 字体反爬：先把替换字还原成真字，再做缓存/题库/模型
    //    （不还原的话缓存 key 和题干都是乱的，模型也读不懂）
    var fontName = '';
    try { fontName = garbleInfo(box); } catch (e) { fontName = ''; }
    var hint = '';
    if (fontName) {
      var dec = null;
      try { dec = await decodeWithFont(qText, texts, fontName); } catch (e) { dec = null; }
      if (dec) {
        qText = dec.qText;
        texts = dec.texts;
        try { box.__cwbDec = qText; } catch (e) {}
        logOnce('garble-ok', '字体反爬已解码（' + dec.n + ' 字还原，' + fontName + '）：'
          + qText.replace(/\s+/g, ' ').slice(0, 26) + '…', 'ok', true);
        try { renderQuizList(true); } catch (e) {}
      } else {
        hint = GARBLE_HINT;
        logOnce('garble', '这个页面用自定义字体（' + fontName + '）渲染题干，抓到的是替换字（字体反爬），'
          + '自动解码没成功，已让模型按上下文推断；正确率会下降，重要考试建议人工核对', 'warn', true);
      }
    }
    var ck = hash(qText + '||' + texts.join('|'));

    // 1) 本次会话缓存（同页重复扫描）
    var hit = answerCache.get(ck);
    if (hit && hit.answer && hit.answer.length) {
      return { parsed: hit, opts: opts, idxs: pickOption(opts, hit.answer), cached: true, qText: qText };
    }

    // 2) 本地题库（上次答过的题，不再烧 token）
    var bk = bankLookup(qText, opts);
    if (bk) {
      answerCache.set(ck, bk);
      return {
        parsed: bk, opts: opts, idxs: pickOption(opts, bk.answer),
        cached: true, fromBank: true, conf: 1, qText: qText
      };
    }

    // 3) 模型：多次采样 + 乱序投票 + 复核
    var res = await askEngine(qText, texts, multi, hint);
    // 调通了但没解析出东西：不抛异常（抛了会变成连片的「调用失败」刷屏），
    // 交回上层记成「待人工」，并保留模型原话方便排查
    if (res.empty || (!res.idxs.length && !res.parsed.answer.length)) {
      return { empty: true, raw: res.raw || '', qText: qText, opts: opts, votes: res.votes || 0 };
    }
    // 票数不齐的答案只用于本次填写，不写缓存：下次重跑还能重新问一遍
    if (!(res.votes > 1 && res.conf < 0.6)) answerCache.set(ck, res.parsed);
    return {
      parsed: res.parsed, opts: opts, idxs: res.idxs, conf: res.conf,
      votes: res.votes, judged: res.judged, repaired: res.repaired, cached: false, qText: qText
    };
  }

  // 应用答案到 DOM
  async function applyAnswer(box, r) {
    var parsed = r.parsed, opts = r.opts;
    if (opts.length) {
      var idxs = (r.idxs && r.idxs.length) ? r.idxs.slice() : pickOption(opts, parsed.answer);
      if (!idxs.length) {
        log('答案无法匹配选项：' + parsed.answer.join(',')
          + ' · 页面选项：' + opts.map(function (o, i) {
            return String.fromCharCode(65 + i) + '.' + stripLabel(optText(o)).slice(0, 12);
          }).join(' / ').slice(0, 120), 'warn');
        return false;
      }
      // 单选却给了多个字母：只认第一个，否则会把答案点成最后一个
      if (isRadioGroup(opts) && idxs.length > 1) {
        log('单选只认第一个答案 ' + String.fromCharCode(65 + idxs[0]), 'warn');
        idxs = [idxs[0]];
      }

      var okN = 0, failIdx = [];
      for (var i = 0; i < idxs.length; i++) {
        var ok = await selectOption(opts[idxs[i]], true);
        if (ok) okN++; else failIdx.push(String.fromCharCode(65 + idxs[i]));
        // 拟人节奏：固定 120ms 太机械，30 个选项连点也容易被风控盯上
        await sleep(90 + Math.floor(Math.random() * 120));
      }

      var letters = idxs.map(function (i) { return String.fromCharCode(65 + i); }).join(',');
      if (!okN) {
        log('选项点不动（' + letters + '）：已试过 input/label/指针序列/jQuery/直接赋值，'
          + '仍没选中。多半是平台把选项包在 canvas 或自绘组件里', 'err');
        return false;
      }
      log('已勾选 ' + letters + (r.votes > 1 ? '（' + Math.round((r.conf || 0) * 100) + '% 票一致）' : '')
        + (failIdx.length ? '（' + failIdx.join(',') + ' 未生效）' : ''),
        failIdx.length ? 'warn' : '');
    } else {
      if (!fillTextAnswer(box, parsed.answer)) {
        log('这题既没有可点选项也没有输入框（' + optText(box).slice(0, 24) + '…），跳过', 'warn');
        return false;
      }
      log('已填入文本答案');
    }
    return true;
  }

  async function solveOne(box, index) {
    if (isPaused()) return;   // 暂停后排队中的题不再烧 token
    if (answeredBox && answeredBox.has(box)) return;
    var key = questionKey(box);
    if (quizState.done[key]) return;
    quizState.done[key] = true;

    // 节奏：读题、比对选项、点选，真人要几秒。缓存命中的题不占节奏（本来就没请求）
    var t0 = Date.now();
    await riskPaceWait();

    log('答题中 [' + (index + 1) + '] ' + boxText(box).slice(0, 30) + '…');
    var r;
    try {
      r = await answerFor(box);
    } catch (e) {
      log('模型调用失败：' + e.message, 'err');
      quizState.failed++;
      quizState.failedKeys.push(key);
      delete quizState.done[key];
      return;
    }

    // 调通了但模型没给可解析的答案：记「待人工」，不当失败刷屏
    if (r && r.empty) {
      quizState.skipped++;
      quizState.skipKeys.push(key);
      quizState.done[key] = true;       // 同页不再反复烧 token，重试入口单独给
      logOnce('skip-empty', '模型没给出可解析的答案（原话：'
        + (r.raw ? r.raw.slice(0, 90) : '空') + '）。已记「待人工」，同类提示只打一条', 'warn');
      renderQuizList(true);
      return;
    }

    var srcTag = r.fromBank ? '（题库）' : (r.cached ? '（缓存）' : '');
    var confTag = (r.votes > 1)
      ? '（' + r.votes + ' 票 · 一致度 ' + Math.round((r.conf || 0) * 100) + '%'
      + (r.judged ? ' · 已复核' : '') + '）'
      : '';
    log('答案：' + r.parsed.answer.join(',') + (r.parsed.reason ? ' — ' + r.parsed.reason : '') + srcTag + confTag,
      r.cached ? '' : (r.votes > 1 && r.conf < 0.6 ? 'warn' : 'ok'));
    if (r.cached) quizState.cached++;
    else { RISK.quizMs += Date.now() - t0; RISK.quizN++; }
    if (!r.cached && r.votes > 1 && r.conf < 0.6) {
      log('  这一题票数不齐，交卷前建议人工看一眼', 'warn');
    }

    if (await applyAnswer(box, r)) {
      if (answeredBox) answeredBox.add(box);
      quizState.count++;
      quizState.answers[key] = {
        a: r.parsed.answer.join(','), why: r.parsed.reason || '',
        conf: (r.votes > 1 ? r.conf : 1), votes: r.votes || 1
      };
      quizState.qtext[key] = r.qText || '';
      recordAnswer(box, r);
      renderProgress();
      renderQuizList(true);
    } else {
      // 填不进去就别占着 done：否则进度显示已答，实际是空的，也不会再重试
      quizState.failed++;
      quizState.failedKeys.push(key);
      delete quizState.done[key];
      renderQuizList(true);
    }
  }

  function sleep(ms) { return new Promise(function (r) { setTimeout(r, ms); }); }

  // 找元素所在的浮层根节点（最近的 fixed/absolute 祖先）
  function overlayRoot(el) {
    var node = el, depth = 0, fallback = el;
    while (node && node.nodeType === 1 && depth < 10) {
      var st = null;
      try { st = (node.ownerDocument.defaultView || window).getComputedStyle(node); } catch (e) { break; }
      if (st && (st.position === 'fixed' || st.position === 'absolute')) return node;
      fallback = node;
      node = node.parentElement;
      depth++;
    }
    return fallback;
  }

  // 关掉浮层并恢复播放（答题结束后调用，防止视频卡在暂停）
  function dismissOverlay() {
    var boxes = collectQuestions().filter(inOverlay);
    if (!boxes.length) return false;
    if (closeOverlayRoots(boxes)) {
      log('✓ 已关闭弹题浮层');
      var v = findVideo();
      if (v && CFG.videoAutoPlay && !isPaused() && !v.ended) {
        setTimeout(function () { try { v.play(); } catch (e) {} }, 800);
      }
      return true;
    }
    log('浮层题已答，但没找到关闭按钮', 'warn');
    return false;
  }

  async function runQuiz(autoSubmit, opts) {
    opts = opts || {};
    if (quizState.running) return;
    if (isPaused()) { log('已暂停，先点「继续」', 'warn'); return; }
    // 风控休息中 / 静默时段：不答题，别在"该休息的时候"还在跑
    if (CFG.riskOn && RISK.restUntil && RISK.restUntil > Date.now()) {
      log('风控休息中（还剩 ' + Math.ceil((RISK.restUntil - Date.now()) / 60000) + ' 分钟），这轮不答题', 'warn');
      return;
    }
    if (CFG.riskOn && riskQuietNow()) {
      logOnce('risk-quiet-q', '现在是凌晨时段，按风控守则不做题', 'warn', true);
      return;
    }
    var usable = usableProviders();
    if (!usable.length) {
      log(providerProblem(), 'err');
      quizState.lastErr = 'no-provider';
      return;
    }
    if (!opts.force && !opts.silent) log('使用通道：' + usable.map(function (p) { return p.name; }).slice(0, 3).join(' / ')
      + (usable.length > 3 ? ' 等 ' + usable.length + ' 家' : ''));
    // 所有通道都在冷却：逐题去撞只会刷一屏「模型调用失败」，先停手
    var ready = usable.filter(function (p) { return coolLeft(p) === 0; });
    if (!ready.length) {
      var minLeft = Math.min.apply(null, usable.map(function (p) { return coolLeft(p); }));
      log('所有通道都在冷却，最快 ' + minLeft + ' 秒后才能用；这段时间不答题，免得白跑', 'warn');
      return;
    }

    quizState.running = true;
    quizState.count = 0; quizState.cached = 0; quizState.failed = 0; quizState.failedKeys = [];
    quizState.skipped = 0; quizState.skipKeys = [];
    var t0 = Date.now();
    try {
      var boxes = collectQuestions();
      if (!boxes.length) { log('当前页没检测到题目'); return; }
      quizState.total = boxes.length;
      // 上一轮已答过的题（缓存命中）也要算进进度，否则二次进来显示 0/N
      quizState.count = boxes.filter(function (b) { return quizState.done[questionKey(b)]; }).length;
      renderProgress();

      // 只跑没答过的：以前会把整页再「答」一遍，日志刷两遍，白算 key
      var pending = boxes.filter(function (b) { return !quizState.done[questionKey(b)]; });
      if (!pending.length) {
        log('本页 ' + boxes.length + ' 道题都已答过，跳过', '');
        return;
      }
      var conc = 3;
      // 节奏控制必须串行：并发 3 时三道题同时「等 8 秒」，等于没等，请求还是挤在同一秒
      if (riskPaceOn()) {
        conc = 1;
        log('作答节奏已开（每题间隔 ' + (Number(CFG.riskPaceMin) || 5) + '-'
          + (Number(CFG.riskPaceMax) || 16) + ' 秒，串行处理），题多会慢，但秒答是最容易被判的特征');
      }
      if (usable.every(function (x) { var ps = presetById(x.id); return x.noKey || (ps && ps.noKey); })) {
        conc = 1;   // 匿名限速通道并发 3 只会互相撞 402
        log('检测到 ' + pending.length + ' 道待答题（共 ' + boxes.length + '），免 Key 通道限速，逐题串行处理');
      } else {
        log('检测到 ' + pending.length + ' 道待答题（共 ' + boxes.length + '），并发 ' + conc + ' 处理');
      }

      await pool(pending, conc, solveOne);

      var used = ((Date.now() - t0) / 1000).toFixed(1);
      log('完成：成功 ' + quizState.count + ' · 缓存命中 ' + quizState.cached
        + ' · 失败 ' + quizState.failed
        + (quizState.skipped ? ' · 待人工 ' + quizState.skipped : '')
        + ' · 耗时 ' + used + 's',
        (quizState.failed || quizState.skipped) ? 'warn' : 'ok');
      if (quizState.skipped) {
        log(quizState.skipped + ' 道题模型没给出可解析的答案，已跳过；去「作业」页点「重试待人工」可再问一遍', 'warn');
      }

      if (autoSubmit || CFG.quizAutoSubmit) {
        if (quizState.failed || quizState.skipped) { log('有未答/失败题目，跳过自动提交', 'warn'); return; }
        await sleep(CFG.quizSubmitDelay);
        doSubmit();
      } else {
        log('已填好，确认后点「提交」按钮', 'ok');
        // 一页一题（考试最常见）：答完自动点下一题，否则得人一直盯着点
        if (CFG.autoNextQuestion && !quizState.failed && !quizState.skipped && collectQuestions().length <= 1) {
          setTimeout(gotoNextQuestion, 1200);
        }
      }
      // 浮层题（视频弹题）答完必须关掉，否则视频一直停着
      setTimeout(dismissOverlay, 900);
    } catch (e) {
      // 以前这里是 finally-only：抛异常就成了 unhandled rejection，界面上什么都不显示，
      // 表现就是「接了模型但一直不答题」。现在必须落日志。
      quizState.lastErr = String(e && e.message || e);
      log('答题流程异常：' + quizState.lastErr, 'err');
    } finally {
      quizState.running = false;
      quizState.lastRun = Date.now();
    }
  }

  /* ---- 自动作答哨兵：页面晚渲染 / 后填 Key / SPA 局部刷新都能兜住 ---- */

  var quizWatch = { lastScan: 0, lastKick: 0, lastWarn: 0, lastSig: '', lastRun: 0 };

  function unansweredBoxes() {
    var boxes = collectQuestions();
    if (!boxes.length) return [];
    return boxes.filter(function (b) { return !quizState.done[questionKey(b)]; });
  }

  // 手动/配置变化后立即踢一次（合并 800ms 内的多次调用）
  function kickQuiz(delay, why) {
    if (!CFG.quizAuto && !why) return;
    var wait = delay == null ? 800 : delay;
    if (quizWatch.lastKick && Date.now() - quizWatch.lastKick < 400) return;
    quizWatch.lastKick = Date.now();
    setTimeout(function () {
      if (isPaused() || quizState.running) return;
      if (!unansweredBoxes().length) return;
      runQuiz(false, { silent: true });
    }, wait);
  }

  function quizTick() {
    if (isPaused() || quizState.running) return;
    var now = Date.now();
    if (now - quizWatch.lastScan < 1800) return;
    quizWatch.lastScan = now;

    var boxes;
    try { boxes = collectQuestions(); } catch (e) { return; }
    if (!boxes.length) return;

    var fresh = boxes.filter(function (b) { return !quizState.done[questionKey(b)]; });
    if (!fresh.length) {
      /* 全部答完 → 做一次全卷一致性校验，然后收手。
       * 这一步是 v3.10 加的：真机上第 5 题与第 17 题自相矛盾，逐题投票永远发现不了。
       * 每次只跑一次（XCHECK.done 落位），失败也不重试，避免空转烧 token。 */
      if (CFG.crossCheck && !XCHECK.done && !XCHECK.busy
          && Object.keys(quizState.answers || {}).length >= 4) {
        try { crossCheckPage(); } catch (e) {}
      }
      return;
    }

    // 没通道就说清楚差在哪，别静默不动（每 30 秒最多提示一次）
    if (!usableProviders().length) {
      if (now - quizWatch.lastWarn > 30000) {
        quizWatch.lastWarn = now;
        log('本页有 ' + fresh.length + ' 道题待答，但' + providerProblem(), 'err');
      }
      return;
    }
    if (!CFG.quizAuto) return;

    // 题没变化就别反复起流程；更要紧的是——失败题不能无限重试。
    // 老逻辑是「20 秒后再来一轮」，模型答不出的题（图片题/无选项）会整夜空转。
    var sig = fresh.length + '|' + fresh.map(function (b) { return questionKey(b); }).join(',');
    var same = (sig === quizWatch.lastSig);
    var rec = LOOP.quiz[sig] || (LOOP.quiz[sig] = { n: 0, stop: false });
    if (rec.stop) return;                       // 这批题已经放弃自动重试，等人工

    if (same) {
      var bks = CFG.autoRetryBackoff && CFG.autoRetryBackoff.length
        ? CFG.autoRetryBackoff : [20000, 45000, 120000];
      var backoff = bks[Math.min(rec.n, bks.length - 1)];
      if (now - quizWatch.lastRun < backoff) return;
      rec.n++;
      var cap = Math.max(1, Number(CFG.autoRetryMax) || 2);
      if (rec.n > cap) {
        rec.stop = true;
        log('同一批 ' + fresh.length + ' 道题已自动重试 ' + cap + ' 次仍未答上，停止自动重试（避免空转烧 token）。'
          + '去「作业」页点「重试待人工」可手动再来一轮', 'warn');
        return;
      }
      log('这批题上次没答上，' + Math.round(backoff / 1000) + ' 秒后第 ' + rec.n + '/' + cap + ' 次重试', 'warn');
    } else {
      rec.n = 0;                                 // 题目变了，重新计数
      // 只保留最近 30 个签名，否则一整天下来这张表会无限长
      var ks = Object.keys(LOOP.quiz);
      if (ks.length > 30) ks.slice(0, ks.length - 30).forEach(function (k) { delete LOOP.quiz[k]; });
    }
    quizWatch.lastSig = sig;
    quizWatch.lastRun = now;
    log('发现 ' + fresh.length + ' 道未答题，自动开始作答', '');
    // 巡航模式下按用户开关决定答完是否提交（交卷不可逆，默认还是关）
    runQuiz(!!(CFG.autopilot && CFG.autoSubmitOnCruise), { silent: true });
  }

  /* ==========================================================
   * 6. 章节树 · 课程识别 · 队列调度
   * ========================================================== */

  // 章节标题特征（类名天天变，这个不变）
  var CHAPTER_TEXT_RE = new RegExp(
    '(第\\s*[一二三四五六七八九十百千零〇\\d]+\\s*[讲章节篇部单元课])' +   // 第1讲 / 第三章
    '|(^\\s*\\d+\\s*[.、．]\\s*\\S)' +                                    // 1.2 标题
    '|(^\\s*\\d+\\s*$)' +                                                 // 纯数字序号
    '|(导论|绪论|引言|总结|复习|考试|测验|作业|讨论|实验)' +
    '|(chapter\\s*\\d+)' +
    '|(unit\\s*\\d+)' +
    '|(week\\s*\\d+)' +
    '|(第\\s*\\d+\\s*周)', 'i'
  );

  var DONE_HINT_RE = /(已完成|已学完|已通过|已看完|已学习|100\s*%)/;
  var DONE_CLASS_RE = /(^|[\s_-])(done|finish|finished|complete|completed|passed|duihao|ok|check|success)([\s_-]|$)/i;
  var NEG_CLASS_RE = /(incomplete|unfinish|undone|not-?done|notstart|未完成|未开始)/i;
  var ACTIVE_CLASS_RE = /(^|[\s_-])(active|current|selected|cur|on|playing)([\s_-]|$)/i;

  var CATALOG_SELS = [
    '.posCatalog_select', '#coursetree', '.posCatalog', '.chapter_list',
    '.catalog', '.catalogue', '.chapterList', '.m-tree', '.j-chapter',
    '[class*="catalog"]', '[class*="chapter-list"]', '[class*="chapterList"]',
    '[class*="catalogue"]', '[class*="chapter_tree"]', '[class*="chapterTree"]',
    '[class*="section-list"]', '[class*="menuList"]'
  ].join(',');

  var chapterTree = {
    items: [], cursor: -1, scannedAt: 0, stuck: 0, url: '',
    source: 'local',    // local | remote
    remote: null        // { peerId, items:[{title,done,active}] }
  };

  function clsOf(el) {
    if (!el) return '';
    var c = el.className;
    if (c && typeof c === 'object' && c.baseVal !== undefined) c = c.baseVal;  // SVG
    return String(c || '');
  }

  // 单节点是否已完成
  function isDoneNode(el) {
    if (!el) return false;
    var cls = clsOf(el);
    if (NEG_CLASS_RE.test(cls)) return false;
    if (DONE_CLASS_RE.test(cls)) return true;

    // 内部图标 / 图片
    var kids = el.querySelectorAll('i,em,span,b,img,svg,use');
    for (var i = 0; i < kids.length && i < 14; i++) {
      var k = kids[i];
      var s = clsOf(k) + ' ' + (k.getAttribute ? (k.getAttribute('src') || k.getAttribute('xlink:href') || '') : '');
      if (NEG_CLASS_RE.test(s)) continue;
      if (DONE_CLASS_RE.test(s)) return true;
    }

    // 文本
    var t = text(el);
    if (t.length <= 100 && DONE_HINT_RE.test(t)) return true;

    // 进度条宽度 100%
    var bar = el.querySelector('[class*="progress"],[class*="percent"],[class*="rate"]');
    if (bar) {
      var st = bar.getAttribute('style') || '';
      var m = st.match(/width\s*:\s*(\d+(?:\.\d+)?)%/);
      if (m && parseFloat(m[1]) >= 99) return true;
    }
    return false;
  }

  // 去掉嵌套：只留最内层
  function outermost(list) {
    return list.filter(function (b) {
      return !list.some(function (c) { return c !== b && b.contains(c); });
    });
  }

  // 从一个容器里取章节项
  function itemsFromContainer(root) {
    var nodes = Array.prototype.slice.call(
      root.querySelectorAll('li, a, dd, tr, [class*="item"], [class*="node"], [class*="chapter"]')
    );
    var hits = nodes.filter(function (n) {
      if (isOwn(n)) return false;
      var t = text(n);
      return t && t.length <= 120 && CHAPTER_TEXT_RE.test(t);
    });
    hits = outermost(hits);
    return hits;
  }

  // 全页兜底：找「同一父级下 ≥3 个章节特征兄弟」的最大组
  function itemsGlobal() {
    var nodes = qsa('li, a, dd, tr, [class*="item"], [class*="chapter"]');
    var byParent = new Map();
    nodes.forEach(function (n) {
      if (isOwn(n)) return;
      var t = text(n);
      if (!t || t.length > 120 || !CHAPTER_TEXT_RE.test(t)) return;
      var p = n.parentElement;
      if (!p) return;
      if (!byParent.has(p)) byParent.set(p, []);
      byParent.get(p).push(n);
    });
    var best = null;
    byParent.forEach(function (arr) {
      if (arr.length >= 3 && (!best || arr.length > best.length)) best = arr;
    });
    return best ? outermost(best) : [];
  }

  // 只收集本页（含同源 iframe）里的章节元素，不写 chapterTree
  function collectChapterEls() {
    var items = [];

    // 1) 平台目录容器
    var roots = qsa(CATALOG_SELS).filter(function (el) {
      return visible(el) && !isOwn(el) && el.children.length >= 3;
    });
    var best = null;
    for (var i = 0; i < roots.length; i++) {
      var got = itemsFromContainer(roots[i]);
      if (got.length >= 3 && (!best || got.length > best.length)) best = got;
    }
    if (best) items = best;

    // 2) 兜底
    if (items.length < 3) {
      var g = itemsGlobal();
      if (g.length > items.length) items = g;
    }
    return items;
  }

  function scanChapters(force) {
    // SPA 里会被高频调用，400ms 内复用结果，避免反复全页 querySelector
    var nowMs = Date.now();
    if (!force && chapterTree.items.length && chapterTree.url === location.href
        && nowMs - chapterTree.scannedAt < 400) {
      return chapterTree.items;
    }

    var els = collectChapterEls();

    if (els.length >= 3) {
      // 本地有目录，本地优先
      chapterTree.source = 'local';
      chapterTree.items = els.map(function (el, idx) {
        var raw = text(el);
        // 剥掉开头的状态符号（✓ ○ ● 等），标题才好认
        var clean = raw.replace(/^[✓✔√○●◯·•*\-—–\s]+/, '').trim();
        return {
          el: el,
          idx: idx,
          title: (clean || raw).slice(0, 60),
          done: isDoneNode(el),
          active: ACTIVE_CLASS_RE.test(clsOf(el)) || !!el.querySelector('[class*="active"],[class*="current"]')
        };
      });
    } else if (chapterTree.remote && chapterTree.remote.items.length >= 3) {
      // 本地没有 → 用跨域帧上报的目录（这是 v2.4 的关键）
      chapterTree.source = 'remote';
      chapterTree.items = chapterTree.remote.items.map(function (x, idx) {
        return {
          el: null, idx: idx, remote: true,
          title: String(x.title || '').slice(0, 60),
          done: !!x.done,
          active: !!x.active
        };
      });
    } else {
      chapterTree.source = 'local';
      chapterTree.items = els.map(function (el, idx) {
        var raw = text(el);
        var clean = raw.replace(/^[✓✔√○●◯·•*\-—–\s]+/, '').trim();
        return {
          el: el, idx: idx,
          title: (clean || raw).slice(0, 60),
          done: isDoneNode(el),
          active: ACTIVE_CLASS_RE.test(clsOf(el)) || !!el.querySelector('[class*="active"],[class*="current"]')
        };
      });
    }

    chapterTree.cursor = -1;
    for (var k = 0; k < chapterTree.items.length; k++) {
      if (chapterTree.items[k].active) { chapterTree.cursor = k; break; }
    }
    chapterTree.scannedAt = Date.now();
    chapterTree.url = location.href;
    return chapterTree.items;
  }

  function chapterStats() {
    var items = chapterTree.items;
    var done = items.filter(function (x) { return x.done; }).length;
    return { total: items.length, done: done };
  }

  // 进入下一个未完成章节
  function gotoNextUnfinished() {
    if (isPaused()) { log('已暂停，先点「继续」', 'warn'); return false; }
    var items = scanChapters();
    if (!items.length) { log('没扫到章节列表（可能是单页无目录）', 'warn'); return false; }

    var cur = chapterTree.cursor;
    var order = [];
    for (var i = cur + 1; i < items.length; i++) order.push(i);
    for (var j = 0; j <= cur && j < items.length; j++) order.push(j);

    // 目录来自跨域帧 → 让子帧自己算自己跳（它手里是实时 DOM，父帧镜像会滞后）
    if (chapterTree.source === 'remote') {
      var peerId = chapterTree.remote && chapterTree.remote.peerId;
      if (!peerId || !bridgeCmdTo(peerId, 'nextUnfinished')) {
        log('跨域帧已断开，跳转失败', 'err');
        return false;
      }
      log('已通知子帧跳到下一个未完成', 'ok');
      return true;
    }

    var skipped = 0;
    for (var n = 0; n < order.length; n++) {
      var it = items[order[n]];
      if (CFG.chapterSkip && it.done) { skipped++; continue; }
      riskAct('next');
      if (clickEl(it.el)) {
        chapterTree.cursor = order[n];
        log('→ ' + (skipped ? '跳过 ' + skipped + ' 节已完成，' : '') + '进入：' + it.title.slice(0, 28), 'ok');
        recordProgress();
        return true;
      }
    }
    if (skipped) log('剩余 ' + skipped + ' 节全部已完成', 'ok');
    onCourseDone();
    return false;
  }

  /* ---- 课程识别与进度 ---- */

  function detectCourse() {
    var nameEl = qs('.course-name,.course-title,.courseName,.course_name,.title-text,.coursetitle,h1');
    var name = nameEl ? text(nameEl) : '';
    if (!name) name = (document.title || '').split(/[-_|｜·]/)[0].trim();
    if (name.length > 40) name = name.slice(0, 40);

    var q = null;
    try { q = new URLSearchParams(location.search); } catch (e) {}
    var id = '';
    if (q) {
      id = q.get('courseId') || q.get('courseid') || q.get('clazzid') || q.get('clazzId')
        || q.get('cid') || q.get('course_id') || '';
    }
    var key = (PF ? PF.key : 'generic') + ':' + (id || name || 'unknown');
    return { key: key, name: name || '未命名课程', platform: AD.name, url: location.href, id: id };
  }

  function recordProgress() {
    // 子帧只干活不记账，进度统一由主控写，否则会把课程名记成子帧的标题
    if (!FRAME.isTop && FRAME.parentAlive && !FRAME.solo) return null;
    var c = detectCourse();
    var st = chapterStats();
    CFG.courses = CFG.courses || {};
    var old = CFG.courses[c.key] || {};
    CFG.courses[c.key] = {
      name: c.name,
      platform: c.platform,
      url: old.url || c.url,
      total: st.total || old.total || 0,
      done: st.done || 0,
      updated: Date.now()
    };
    saveCfg();
    renderCourse();
    return CFG.courses[c.key];
  }

  function onCourseDone() {
    // 子帧不做课程级跳转，否则会把整个 iframe 导航走
    if (!FRAME.isTop && FRAME.parentAlive && !FRAME.solo) return;
    // 没有章节树就别断言「学完了」：单页课程/扫描失败都会走到这里，
    // 直接标 done=total 会把没学完的课记成已完成，还会跳走下一门。
    if (!chapterTree.items.length) {
      log('没有章节树，无法判定课程是否学完，不做跳转', 'warn');
      return;
    }
    var c = detectCourse();
    log('本课程已无未完成章节：' + c.name, 'ok');
    var rec = recordProgress();
    if (rec && rec.total > 0) { rec.done = rec.total; saveCfg(); }

    if (!CFG.courseAutoNext) return;
    var q = (CFG.queue || []).filter(function (x) { return x.key !== c.key; });
    var next = q.filter(function (x) {
      var r = (CFG.courses || {})[x.key];
      return !r || !r.total || r.done < r.total;
    })[0];
    if (!next) { log('队列里没有待学课程了', 'ok'); return; }
    log('10 秒后进入下一门：' + next.name, 'ok');
    setTimeout(function () { location.href = next.url; }, 10000);
  }

  /* ---- 课程队列 ---- */

  function queueAddCurrent() {
    var c = detectCourse();
    CFG.queue = CFG.queue || [];
    if (CFG.queue.some(function (x) { return x.key === c.key; })) {
      log('已在队列里：' + c.name, 'warn');
      return;
    }
    CFG.queue.push({ key: c.key, name: c.name, url: c.url });
    saveCfg();
    renderQueue();
    log('已加入队列：' + c.name, 'ok');
  }

  /* ==========================================================
   * 5.5 自动巡航：本页干完活，自己翻到下一个任务
   * ----------------------------------------------------------
   * 设计取舍：
   * - 计划只存 URL（跨页面导航后 DOM 全没了，元素引用存不住）；
   * - 计划合并而不是覆盖：进了作业页也别忘了目录页排的其它作业；
   * - 每一步先问「本页真的没事干了吗」：视频没播完、题没答完、章节还能往下点，都不许走；
   * - 三道安全阀：翻页上限、单页停留上限、同一 URL 不连跳。
   * ========================================================== */

  var AUTO = {
    startedAt: 0,     // 本页开始巡航的时间（用于单页停留上限）
    idleSince: 0,     // 本页从什么时候开始「没事干」
    lastTick: 0,
    lastNav: 0,
    navTo: '',
    lastPlan: 0,
    replanned: false,
    lastLog: 0,
    pending: null      // {u,k,at} 已发起但还没确认到达的跳转（跳转被拦时不能算完成）
  };

  /* ---- 循环守卫 ----
   * 真实踩到的三类死循环，都在这里钉死：
   *  1. 题永远答不出来（图片题 / 无选项题）→ 哨兵每 20 秒重跑一轮，整夜烧 token
   *  2. 跳转被平台拦（SPA router 拦截、必须从 iframe 打开）→ 目标已标 done 却仍在原页，
   *     nextTask 又返回同一个 URL，来回撞同一个地址
   *  3. A→B→A：B 页扫到「返回目录」，回 A 又扫到 B（autoDone 被多帧覆盖时）
   * 判据都用「最近 N 次」而不是永久标记：误判一次不至于把整门课卡死。
   */
  var LOOP = {
    quiz: {},                                     // sig → {n, stop}
    nav: [],                                      // 最近导航 [{u,at}]
    navFail: {},                                  // k → 连续失败次数
    chapter: { cursor: -1, n: 0, at: 0 }          // 章节点击无效检测
  };

  // 值得当成「活」的链接文案
  var TASK_WORD_RE = /作业|考试|测验|测试|练习|讨论|任务点|章节|第\s*[一二三四五六七八九十百\d]+\s*[讲章节]|单元|视频|课件|实验/;
  var SKIP_URL_RE = /^(?:javascript|mailto|tel):|^#|logout|login|passwd|passport|\.(?:pdf|docx?|pptx?|xlsx?|zip|rar|7z|png|jpe?g|gif|mp4|avi|mov|mp3)(?:$|\?)/i;

  function autoKey(url) { return hash(String(url || '').split('#')[0]); }

  function planTasks(force) {
    var now = Date.now();
    if (!force && now - AUTO.lastPlan < 6000) return CFG.autoPlan || [];
    AUTO.lastPlan = now;

    var map = {};
    // 老计划先留着（还没做完的），6 小时前的丢掉，免得越积越多
    (CFG.autoPlan || []).forEach(function (x) {
      if (!x || !x.u || !x.k) return;
      if (CFG.autoDone[x.k]) return;
      if (x.at && now - x.at > 6 * 3600 * 1000) return;
      map[x.k] = x;
    });

    var cur = String(location.href).split('#')[0];
    var added = 0;

    function add(url, title, kind) {
      if (!url) return;
      var u;
      try { u = new URL(url, location.href); } catch (e) { return; }
      if (!/^https?:$/.test(u.protocol)) return;
      u.hash = '';
      var href = u.href;
      if (href === cur) return;                       // 当前页不排
      if (SKIP_URL_RE.test(href)) return;
      var k = autoKey(href);
      if (CFG.autoDone[k] || map[k]) return;
      map[k] = { u: href, t: String(title || shortUrl(href)).replace(/\s+/g, ' ').slice(0, 60), k: k, kind: kind || 'page', at: now };
      added++;
    }

    // 1) 页面上的任务链接（作业 / 考试 / 章节 / 任务点）
    var links = qsa('a[href]');
    for (var i = 0; i < links.length && added < 120; i++) {
      var a = links[i];
      if (isOwn(a) || !visible(a)) continue;
      var t = text(a);
      if (!t || t.length > 60) continue;
      if (DANGER_RE.test(t)) continue;
      var hrefAttr = a.getAttribute('href') || '';
      if (!TASK_WORD_RE.test(t) && !/task|work|exam|homework|chapter|video|study/i.test(hrefAttr)) continue;
      if (isDoneNode(a)) continue;
      if (a.parentElement && isDoneNode(a.parentElement)) continue;
      add(a.href, t, 'link');
    }

    // 2) 章节树里未完成、且拿得到 URL 的
    (chapterTree.items || []).forEach(function (it) {
      if (!it || it.done) return;
      var el = it.el;
      var href = '';
      try {
        if (el && el.href) href = el.href;
        else if (el && el.querySelector) {
          var inner = el.querySelector('a[href]');
          if (inner) href = inner.href;
        }
      } catch (e) { href = ''; }
      if (href) add(href, it.title, 'chapter');
    });

    // 3) 课程队列
    (CFG.queue || []).forEach(function (q) { if (q && q.url) add(q.url, q.name, 'course'); });

    CFG.autoPlan = Object.keys(map).map(function (k) { return map[k]; })
      .sort(function (a, b) { return (a.at || 0) - (b.at || 0); })
      .slice(0, 120);
    saveCfg();
    renderAuto();
    return CFG.autoPlan;
  }

  function autoStats() {
    var plan = CFG.autoPlan || [];
    var done = plan.filter(function (x) { return CFG.autoDone[x.k]; }).length;
    return { total: plan.length, done: done, left: plan.length - done };
  }

  function nextTask(skip) {
    var plan = CFG.autoPlan || [];
    var cur = String(location.href).split('#')[0];
    for (var i = 0; i < plan.length; i++) {
      var x = plan[i];
      if (!x || !x.u) continue;
      if (CFG.autoDone[x.k]) continue;
      if (skip && skip[x.k]) continue;
      if (x.u === cur) continue;
      return x;
    }
    return null;
  }

  // 到达确认：跳转前只记 pending，真到了才算完成。
  // 老逻辑在 navTo 里直接 markTaskDone，一旦跳转被平台拦下来（SPA 拦截 / 必须从 iframe 打开），
  // 那个任务就永远被标成「已完成」，整章漏做还没人知道。
  function confirmArrival() {
    var p = AUTO.pending || CFG.autoPending;
    if (!p || !p.u) return;
    AUTO.pending = p;
    var cur = String(location.href).split('#')[0];
    if (cur === p.u) {
      markTaskDone(p.u);
      LOOP.navFail[p.k] = 0;
      AUTO.pending = null;
      CFG.autoPending = null;
      saveCfg();
      return;
    }
    if (Date.now() - p.at < (Number(CFG.navTimeout) || 12000)) return;   // 还在路上，别急着判失败
    LOOP.navFail[p.k] = (LOOP.navFail[p.k] || 0) + 1;
    var maxTry = Math.max(1, Number(CFG.autoNavMax) || 2);
    if (LOOP.navFail[p.k] >= maxTry) {
      CFG.autoDone[p.k] = 1;                      // 标成坏任务，别再来回撞
      log('跳转连续 ' + LOOP.navFail[p.k] + ' 次没生效（仍在 ' + shortUrl(cur) + '），已跳过：'
        + shortUrl(p.u), 'warn');
    } else {
      log('跳转没生效（仍在 ' + shortUrl(cur) + '），下次再试一次', 'warn');
    }
    AUTO.pending = null;
    CFG.autoPending = null;
    saveCfg();
    renderAuto();
  }

  function markTaskDone(url) {
    if (!url) return;
    var k = autoKey(url);
    if (CFG.autoDone[k]) return;
    CFG.autoDone[k] = 1;
    saveCfg();
    renderAuto();
  }

  function navTo(url, title) {
    if (!url) return false;
    if (CFG.autoPages >= CFG.autoMaxPages) {
      stopAutopilot('已翻 ' + CFG.autoPages + ' 页，到单次上限，先停下（可清空计数继续）');
      return false;
    }
    if (AUTO.navTo === url && Date.now() - AUTO.lastNav < 20000) return false;   // 防连跳

    var k = autoKey(url);
    var isHome = CFG.autoHome && url === CFG.autoHome;
    var recent = 0;
    for (var i = 0; i < LOOP.nav.length; i++) if (LOOP.nav[i].u === url) recent++;
    // 绕圈判据：最近 6 次导航里同一个目标出现过 → 起点页允许回 3 次（回目录重扫是正常流程）
    if (recent >= (isHome ? 3 : 1)) {
      CFG.autoDone[k] = 1;
      saveCfg();
      log('检测到绕圈：' + shortUrl(url) + ' 最近已到过 ' + recent + ' 次，标记为坏任务跳过', 'warn');
      renderAuto();
      return false;
    }
    if ((LOOP.navFail[k] || 0) >= Math.max(1, Number(CFG.autoNavMax) || 2)) {
      CFG.autoDone[k] = 1;
      saveCfg();
      log('这个地址已经跳失败过 ' + LOOP.navFail[k] + ' 次，跳过：' + shortUrl(url), 'warn');
      return false;
    }

    CFG.autoPages = (CFG.autoPages || 0) + 1;
    AUTO.navTo = url;
    AUTO.lastNav = Date.now();
    AUTO.idleSince = 0;
    AUTO.replanned = false;
    // 不在这里 markTaskDone：跳转可能被拦。先记 pending，到了才算完成
    AUTO.pending = { u: url, k: k, at: Date.now() };
    CFG.autoPending = AUTO.pending;
    LOOP.nav.push({ u: url, at: Date.now() });
    if (LOOP.nav.length > 8) LOOP.nav.shift();
    saveCfg();
    log('→ 换页 ' + CFG.autoPages + '/' + CFG.autoMaxPages + '：' + (title || shortUrl(url)), 'ok');
    renderAuto();
    riskAct('nav');
    // 风控：换页间隔别恒定。原来固定 1 秒，连翻十几页就是教科书式的等距特征
    var wait = 1000;
    if (CFG.riskOn) wait = 2500 + Math.random() * 7000;
    setTimeout(function () {
      if (AUTO.navTo !== url) return;
      try { location.href = url; } catch (e) { log('跳转失败：' + e.message, 'err'); }
    }, wait);
    return true;
  }

  function stopAutopilot(why) {
    if (!CFG.autopilot) return;
    CFG.autopilot = false;
    saveCfg();
    log('自动巡航已停' + (why ? '：' + why : ''), 'warn');
    renderAuto();
  }

  function startAutopilot() {
    if (isPaused()) { log('已暂停，先点「继续」', 'warn'); return; }
    if (!usableProviders().length) { log('先接一个能用的模型通道：' + providerProblem(), 'err'); return; }
    CFG.autopilot = true;
    CFG.autoPages = 0;
    AUTO.startedAt = Date.now();
    AUTO.idleSince = 0;
    AUTO.replanned = false;
    AUTO.lastNav = 0;
    AUTO.navTo = '';
    if (!CFG.autoHome) CFG.autoHome = location.href;
    planTasks(true);
    saveCfg();
    log('自动巡航已开：本页干完活就自己翻到下一个任务（最多 ' + CFG.autoMaxPages + ' 页）', 'ok');
    renderAuto();
  }

  // 本页是否还有活要干（有活就不许换页）
  function pageBusy() {
    if (quizState.running) return true;

    var v = videoState.el || findVideo();
    if (v && !v.ended) {
      var dur = isFinite(v.duration) ? v.duration : 0;
      if (!dur || v.currentTime < dur - 2) return true;   // 视频还没看完
    }

    var boxes = [];
    try { boxes = collectQuestions(); } catch (e) { boxes = []; }
    if (boxes.length) {
      for (var i = 0; i < boxes.length; i++) {
        if (!quizState.done[questionKey(boxes[i])]) return true;   // 有题没答
      }
    }

    // 目录里还有未完成章节，且刚刚真的点过一次「下一节」→ 交给章节驱动，别抢
    var items = chapterTree.items || [];
    var unfinished = 0;
    for (var j = 0; j < items.length; j++) if (!items[j].done) unfinished++;
    if (unfinished && Date.now() - ((autoJumped && autoJumped.at) || 0) < 20000) {
      // 同一章节连点 3 次还没进展 → 点击无效（或平台不让跳），别把整页拖到 15 分钟上限
      if (LOOP.chapter.n >= 3) {
        logOnce('chapter-stuck', '同一章节连点 ' + LOOP.chapter.n
          + ' 次仍未完成，可能点击无效；不再等它，交给巡航换页', 'warn', true);
      } else {
        return true;
      }
    }

    return false;
  }

  function autoStep() {
    if (!CFG.autopilot || isPaused()) return;
    if (CFG.riskOn && RISK.restUntil && RISK.restUntil > Date.now()) return;
    var now = Date.now();
    if (now - AUTO.lastTick < 2500) return;
    AUTO.lastTick = now;
    if (!AUTO.startedAt) AUTO.startedAt = now;

    confirmArrival();   // 上一次跳转到底到没到，先结清

    if (pageBusy()) {
      AUTO.idleSince = 0;
      // 忙的时候顺手把计划补全（页面可能是后加载的）
      if (now - AUTO.lastPlan > 15000) planTasks();
      return;
    }

    if (!AUTO.idleSince) AUTO.idleSince = now;
    var idle = now - AUTO.idleSince;
    var dwell = now - AUTO.startedAt > CFG.autoDwell;
    if (idle < CFG.autoIdle && !dwell) return;

    if (dwell) log('本页已停留 ' + Math.round((now - AUTO.startedAt) / 60000) + ' 分钟，强制换页', 'warn');

    // 本页确实没事干了 → 记完成，别再来
    markTaskDone(location.href);

    planTasks();
    // navTo 可能拒绝（绕圈 / 坏任务 / 防连跳）：拒绝就换下一个，不能原地 return 卡死
    var skip = {}, tried = 0, next = null;
    while (tried < 6) {
      next = nextTask(skip);
      if (!next) break;
      skip[next.k] = 1;
      tried++;
      if (navTo(next.u, next.t)) return;
    }

    // 没活了：回目录页重新扫一次，可能之前没加载全
    if (CFG.autoHome && String(location.href).split('#')[0] !== CFG.autoHome && !AUTO.replanned) {
      AUTO.replanned = true;
      log('计划里的任务都做完了，回目录页再扫一遍', 'ok');
      navTo(CFG.autoHome, '回目录页');
      return;
    }
    stopAutopilot('没找到更多可做的任务');
  }

  function renderAuto() {
    var box = document.getElementById('cwb-ap-box');
    var stat = document.getElementById('cwb-ap-stat');
    var list = document.getElementById('cwb-ap-list');
    var btn = document.getElementById('cwb-ap-toggle');
    if (btn) {
      btn.textContent = CFG.autopilot ? '停止巡航' : '开始巡航';
      btn.classList.toggle('danger', !!CFG.autopilot);
      btn.classList.toggle('primary', !CFG.autopilot);
    }
    var st = autoStats();
    if (stat) {
      stat.textContent = (CFG.autopilot ? '巡航中' : '未开启')
        + ' · 任务 ' + st.done + '/' + st.total
        + ' · 已翻 ' + (CFG.autoPages || 0) + '/' + CFG.autoMaxPages + ' 页'
        + (CFG.autoHome ? ' · 起点 ' + shortUrl(CFG.autoHome) : '');
      stat.className = 'cwb-ap-stat' + (CFG.autopilot ? ' on' : '');
    }
    if (!list) return;
    var plan = CFG.autoPlan || [];
    if (!plan.length) {
      list.innerHTML = '<div class="cwb-empty">还没规划任务。点「扫描任务」从本页找出作业 / 考试 / 未完成章节</div>';
      return;
    }
    var KIND_CN = { link: '页面', chapter: '章节', course: '课程', page: '页面' };
    var cur = String(location.href).split('#')[0];
    list.innerHTML = plan.slice(0, 12).map(function (x) {
      var done = !!CFG.autoDone[x.k];
      var here = x.u === cur;
      return '<div class="cwb-qrow' + (here ? ' cur' : '') + '">' +
        '<span class="cwb-qname" title="' + escapeHtml(x.u) + '">' + escapeHtml(x.t) + '</span>' +
        '<span class="cwb-qtag ' + (done ? 'ok' : '') + '">' + (done ? '✓ 完成' : (here ? '当前页' : (KIND_CN[x.kind] || '任务'))) + '</span>' +
        '</div>';
    }).join('') + (plan.length > 12 ? '<div class="cwb-empty">…还有 ' + (plan.length - 12) + ' 个</div>' : '');
  }

  /* ---- 本页题目卡片：一眼看清哪题答了、哪题卡住 ---- */

  var qlist = { sig: '', at: 0 };

  function qType(t) {
    if (/多选题|不定项/.test(t)) return '多选';
    if (/判断题/.test(t)) return '判断';
    if (/填空题/.test(t)) return '填空';
    if (/简答|问答|论述/.test(t)) return '简答';
    if (/单选题/.test(t)) return '单选';
    return '选择';
  }

  function renderQuizList(force) {
    var box = document.getElementById('cwb-q-list');
    if (!box) return;
    var now = Date.now();
    if (!force && now - qlist.at < 1200) return;
    qlist.at = now;

    var qs = [];
    try { qs = collectQuestions(); } catch (e) { qs = []; }

    var meta = document.getElementById('cwb-q-meta');
    if (meta) {
      var np = usableProviders().length;
      meta.textContent = '通道 ' + np + ' 可用 · 题库 ' + answerBank.size() + ' 条 · ' + AD.name;
      meta.className = 'cwb-q-meta' + (np ? '' : ' bad');
    }

    if (!qs.length) {
      if (qlist.sig !== 'empty') {
        qlist.sig = 'empty';
        box.innerHTML = '<div class="cwb-empty">本页没检测到题目。若页面上确实有题，点「读题并作答」重扫，或把题目容器发我适配</div>';
      }
      return;
    }

    // questionKey 每次要读题干 innerText + 每个选项 innerText，是这条渲染链上最贵的调用。
    // 原来 rows / doneN / sig 各算一遍 = 3n 次，21 题就是 63 次强制布局；现在只算 n 次。
    var keys = qs.map(function (b) { return questionKey(b); });

    var rows = qs.map(function (b, i) {
      var k = keys[i];
      var done = !!quizState.done[k];
      var failed = (quizState.failedKeys || []).indexOf(k) >= 0;
      var skipped = (quizState.skipKeys || []).indexOf(k) >= 0;
      var ans = quizState.answers[k];
      // 字体反爬的题：列表里显示解码后的题干，否则满屏怪字看不出是哪道题
      var raw = (b.__cwbDec || boxText(b)).replace(/\s+/g, ' ');
      // 题干和选项拼在一起，摘要里把选项切掉，只留题干
      var cut = raw.search(/\s[A-H][.、．)）]\s/);
      var stem = cut > 8 ? raw.slice(0, cut) : raw;
      var brief = stem.replace(/^\s*\d+\s*[.、．]\s*/, '').replace(/（(单选题|多选题|判断题|填空题|简答题)）/, '').slice(0, 34);
      var st = failed ? 'fail' : (skipped ? 'low' : (done ? 'ok' : 'wait'));
      var tag = failed ? '失败' : (skipped ? '待人工' : (done ? (ans ? ans.a : '已答') : '待答'));
      var pct = (ans && ans.votes > 1) ? Math.round((ans.conf || 0) * 100) : 0;
      if (pct && pct < 60) st = 'low';                    // 票数不齐的题单独标黄
      if (pct) tag = ans.a + '·' + pct + '%';
      return '<div class="cwb-qi" data-i="' + i + '" title="' + escapeHtml(raw.slice(0, 120)) + '">' +
        '<span class="cwb-qi-n">' + (i + 1) + '</span>' +
        '<span class="cwb-qi-ty">' + qType(raw) + '</span>' +
        '<span class="cwb-qi-t">' + escapeHtml(brief) + '</span>' +
        '<span class="cwb-qi-s ' + st + '" title="' + (pct ? (ans.votes + ' 次采样，一致度 ' + pct + '%') : '') + '">'
        + escapeHtml(tag) + '</span>' +
        '</div>';
    }).join('');

    var doneN = 0;
    for (var di = 0; di < keys.length; di++) if (quizState.done[keys[di]]) doneN++;
    var head = '<div class="cwb-q-sum">共 ' + qs.length + ' 题 · 已答 ' + doneN
      + (quizState.failed ? ' · 失败 ' + quizState.failed : '')
      + (quizState.skipped ? ' · 待人工 ' + quizState.skipped : '') + '</div>';

    var sig = qs.length + '|' + doneN + '|' + (quizState.failed || 0) + '|' + (quizState.failedKeys || []).length
      + '|' + (quizState.skipped || 0)
      + '|' + qs.filter(function (b) { return !!b.__cwbDec; }).length
      + '|' + keys.map(function (k) {
        var a = quizState.answers[k];
        return a ? (a.a + ':' + Math.round((a.conf || 0) * 100)) : '';
      }).join(',');
    if (sig === qlist.sig && !force) return;
    qlist.sig = sig;
    // 重建 innerHTML 会把列表滚动位置清零，答到第 15 题时列表突然跳回顶部很打断
    var keepTop = box.scrollTop;
    box.innerHTML = head + rows;
    if (keepTop) box.scrollTop = keepTop;

    Array.prototype.forEach.call(box.querySelectorAll('.cwb-qi'), function (el) {
      el.onclick = function () {
        var i = parseInt(el.dataset.i, 10);
        var target = qs[i];
        if (!target) return;
        try { target.scrollIntoView({ block: 'center', behavior: 'smooth' }); } catch (e) {}
        el.classList.add('flash');
        setTimeout(function () { el.classList.remove('flash'); }, 1200);
      };
    });
  }

  /* ---- 课程 / 队列的渲染（模块级，UI 未建好时静默返回） ---- */
  function renderCourse() {
    var el = document.getElementById('cwb-course-box');
    if (!el) return;
    var c = detectCourse();
    var st = chapterStats();
    var rec = (CFG.courses || {})[c.key] || {};
    var total = st.total || rec.total || 0;
    var done = st.done || 0;
    var pct = total ? Math.round(done / total * 100) : 0;

    var peerN = 0;
    for (var k in FRAME.peers) peerN++;

    var tips = [];
    if (peerN) tips.push('跨域帧 ' + peerN + ' 个已接入');
    if (chapterTree.source === 'remote') tips.push('目录取自子帧');
    else if (chapterTree.remote) tips.push('子帧也上报了目录');
    if (FRAME.solo) tips.push('独立模式');

    el.innerHTML =
      '<div class="cwb-course-name" title="' + escapeHtml(c.name) + '">' + escapeHtml(c.name) + '</div>' +
      '<div class="cwb-prog"><i style="width:' + pct + '%"></i></div>' +
      '<div class="cwb-prog-txt">' + (total ? ('已完成 ' + done + ' / ' + total + ' 节 · ' + pct + '%')
        : (chapterTree.scannedAt ? '本页没有章节列表（作业/资料页正常）' : '正在识别章节…')) + '</div>' +
      (tips.length ? '<div class="cwb-frame-tip">' + escapeHtml(tips.join(' · ')) + '</div>' : '');
  }

  function renderQueue() {
    var el = document.getElementById('cwb-queue-box');
    if (!el) return;
    var q = CFG.queue || [];
    if (!q.length) { el.innerHTML = '<div class="cwb-empty">队列为空</div>'; return; }
    el.innerHTML = q.map(function (x, i) {
      var r = (CFG.courses || {})[x.key] || {};
      var total = r.total || 0, done = r.done || 0;
      var tag = total ? (done >= total ? '✓ 已完成' : done + '/' + total) : '未开始';
      var cls = total && done >= total ? 'ok' : '';
      return '<div class="cwb-qrow">' +
        '<span class="cwb-qname" title="' + escapeHtml(x.name) + '">' + escapeHtml(x.name) + '</span>' +
        '<span class="cwb-qtag ' + cls + '">' + tag + '</span>' +
        '<button class="cwb-qx" data-q="' + i + '" title="移除">×</button>' +
      '</div>';
    }).join('');
  }

  function renderMaterials() {
    var el = document.getElementById('cwb-mat-box');
    if (!el) return [];
    var list = scanMaterials();
    if (!list.length) {
      el.innerHTML = '<div class="cwb-empty">本页没扫到课件/附件链接</div>';
      return list;
    }
    el.innerHTML = list.map(function (x) {
      return '<div class="cwb-qrow">' +
        '<span class="cwb-qname" title="' + escapeHtml(x.url) + '">' + escapeHtml(x.name) + '</span>' +
        '<span class="cwb-qtag">' + escapeHtml((x.label || '').slice(0, 12)) + '</span>' +
      '</div>';
    }).join('');
    return list;
  }

  /* ---- 倍速焊死（播放器改不回去） ---- */

  // 沿原型链找原生 playbackRate 的 setter —— 实例上的会被我们自己覆盖掉
  function nativeRateSetter(v) {
    var proto = Object.getPrototypeOf(v), d = null;
    while (proto && !d) {
      d = Object.getOwnPropertyDescriptor(proto, 'playbackRate');
      proto = Object.getPrototypeOf(proto);
    }
    return d && d.set ? d.set : null;
  }

  // 绕过实例上的覆盖，直接设真实倍速
  function setRealRate(v, rate) {
    var set = nativeRateSetter(v);
    if (!set) return false;
    try { set.call(v, rate); return true; } catch (e) { return false; }
  }

  function lockPlaybackRate(v) {
    if (!CFG.lockRate || !v) return;
    try {
      if (!v.__cwbLocked) {
        // 关键顺序：先把真实倍速设上去，再焊 getter。
        // 反了的话 getter 报 4x、实际还在 1x，看起来生效其实没动。
        setRealRate(v, CFG.videoRate);
        Object.defineProperty(v, 'playbackRate', {
          configurable: true,
          get: function () { return CFG.videoRate; },
          set: function () { /* 播放器想改？不答应 */ }
        });
        v.__cwbLocked = true;
        v.__cwbRate = CFG.videoRate;
        log('倍速已锁定 ' + CFG.videoRate + 'x');
      } else if (v.__cwbRate !== CFG.videoRate) {
        // 用户改了倍速：绕过自己的 setter，用原生 setter 更新真实值
        if (setRealRate(v, CFG.videoRate)) {
          v.__cwbRate = CFG.videoRate;
          log('倍速改为 ' + CFG.videoRate + 'x', 'ok');
        }
      }
    } catch (e) { /* 某些内核不允许重定义，退回事件监听 */ }
  }

  // 暂停时把控制权还给用户和播放器
  function unlockPlaybackRate(v) {
    if (!v || !v.__cwbLocked) return;
    try {
      var rate = v.__cwbRate || CFG.videoRate;
      delete v.playbackRate;      // 删掉自有属性，回落到原型上的原生访问器
      v.__cwbLocked = false;
      v.__cwbRate = 0;
      setRealRate(v, rate);
      log('倍速已解锁，恢复手动控制');
    } catch (e) { /* ignore */ }
  }

  /* ==========================================================
   * 6.5 跨域帧协同
   *   父页与子 iframe 各自跑一份实例，用 postMessage 交换状态。
   *   顶层帧当主控（出 UI、汇总进度），子帧当执行体（干活 + 上报）。
   *   子帧 4 次喊话没人应 → 自己当主控，保证单独打开也能用。
   * ========================================================== */

  var FRAME = {
    isTop: (function () { try { return window.top === window.self; } catch (e) { return false; } })(),
    id: 'f' + Math.random().toString(36).slice(2, 8),
    peers: {},         // id -> { win, snap, at }
    parentAlive: false,
    solo: false,       // 子帧独立模式（自己出 UI）
    helloTimer: null,
    lastPush: 0
  };

  function shortUrl(u) {
    if (!u) return '';
    try {
      var x = new URL(u);
      return x.hostname + (x.pathname.length > 26 ? x.pathname.slice(0, 26) + '…' : x.pathname);
    } catch (e) { return String(u).slice(0, 40); }
  }

  function bridgePost(win, msg) {
    if (!win) return false;
    try {
      var d = { __cwb: 1, from: FRAME.id, at: Date.now() };
      for (var k in msg) d[k] = msg[k];
      win.postMessage(d, '*');
      return true;
    } catch (e) { return false; }
  }

  // 全局只留一个面板：同源祖先链上已经有面板 → 本帧绝不再出
  function panelAbove() {
    try {
      var w = window.parent;
      for (var i = 0; i < 12 && w && w !== window; i++) {
        var d = null;
        try { d = w.document; } catch (e) { d = null; }      // 跨域读不到，交给 ack 判定
        if (d) {
          if (d.getElementById(HOST_ID)) return true;
          try { if (w.__cwbPanelOwner) return true; } catch (e) {}
        }
        if (w === w.parent) break;
        w = w.parent;
      }
    } catch (e) {}
    return false;
  }

  function dropOwnPanel() {
    if (FRAME.isTop) return;
    try {
      var h = document.getElementById(HOST_ID);
      if (h && h.parentNode) h.parentNode.removeChild(h);
      window.__cwbPanelOwner = false;
      var st = document.getElementById('cwb-style');
      if (st && st.parentNode) st.parentNode.removeChild(st);
    } catch (e) {}
  }

  // 向本页所有 iframe 广播（含跨域，contentWindow 可拿）
  function bridgeBroadcast(msg) {
    var frames = document.querySelectorAll('iframe, frame');
    for (var i = 0; i < frames.length; i++) {
      var w = null;
      try { w = frames[i].contentWindow; } catch (e) { w = null; }
      if (w) bridgePost(w, msg);
    }
  }

  // 向指定子帧下发指令
  function bridgeCmdTo(peerId, cmd, extra) {
    var p = FRAME.peers[peerId];
    if (!p || !p.win) return false;
    var msg = { type: 'cmd', cmd: cmd };
    if (extra) for (var k in extra) msg[k] = extra[k];
    return bridgePost(p.win, msg);
  }

  // 本页找不到目标（视频/题目在子帧里）→ 让所有子帧各试一遍，返回成功下发数
  function broadcastCmd(cmd, extra) {
    var n = 0;
    for (var k in FRAME.peers) {
      if (bridgeCmdTo(k, cmd, extra)) n++;
    }
    return n;
  }

  // 子帧状态快照（可结构化克隆，不能带 DOM）
  function frameSnapshot() {
    var v = findVideo();
    var items = [];
    try {
      items = chapterTree.items.map(function (x) {
        return { title: x.title, done: !!x.done, active: !!x.active };
      });
    } catch (e) { /* ignore */ }

    // 本地扫不到就现扫一次（子帧常常只放目录）
    if (items.length < 3) {
      var els = collectChapterEls();
      if (els.length >= 3) {
        items = els.map(function (el) {
          var raw = text(el);
          return {
            title: raw.replace(/^[✓✔√○●◯·•*\-—–\s]+/, '').trim().slice(0, 60) || raw.slice(0, 60),
            done: isDoneNode(el),
            active: ACTIVE_CLASS_RE.test(clsOf(el)) || !!el.querySelector('[class*="active"],[class*="current"]')
          };
        });
      }
    }

    return {
      platform: AD.name,
      href: location.href,
      title: (document.title || '').slice(0, 80),
      course: detectCourse().name,
      chapters: items,
      cursor: chapterTree.cursor,
      source: chapterTree.source,
      video: v ? { paused: !!v.paused, t: Math.round(v.currentTime || 0), d: Math.round(v.duration || 0) } : null
    };
  }

  // 父帧：挑一个章节最全的跨域帧当目录源
  function adoptRemoteChapters() {
    var bestId = null, bestSnap = null;
    for (var k in FRAME.peers) {
      var p = FRAME.peers[k];
      if (!p.snap || !p.snap.chapters || p.snap.chapters.length < 3) continue;
      if (!bestSnap || p.snap.chapters.length > bestSnap.chapters.length) {
        bestSnap = p.snap; bestId = k;
      }
    }
    var changed = false;
    if (bestSnap) {
      chapterTree.remote = { peerId: bestId, items: bestSnap.chapters };
      changed = true;
    } else if (chapterTree.remote) {
      chapterTree.remote = null;
      changed = true;
    }
    if (changed) {
      scanChapters(true);
      if (chapterTree.source === 'remote') recordProgress();
      renderCourse();
    }
  }

  // 子帧：执行父帧下发的指令
  function handleFrameCmd(d) {
    switch (d.cmd) {
      case 'gotoChapter': {
        var items = scanChapters();
        var it = items[d.index];
        if (!it) { log('父页指定的章节不存在', 'warn'); return; }
        if (it.el && clickEl(it.el)) {
          chapterTree.cursor = d.index;
          log('父页指令 → ' + it.title.slice(0, 26), 'ok');
          setTimeout(recordProgress, 800);
          // 立刻回报新状态，父页的镜像才不会滞后
          setTimeout(function () {
            bridgePost(window.parent, { type: 'state', snap: frameSnapshot() });
          }, 600);
        } else {
          log('章节元素点不动：' + it.title.slice(0, 26), 'warn');
        }
        break;
      }
      case 'state':
        bridgePost(window.parent, { type: 'state', snap: frameSnapshot() });
        break;
      case 'pause':
        CFG.paused = !!d.value;
        log(CFG.paused ? '主控已暂停' : '主控已继续', CFG.paused ? 'warn' : 'ok');
        break;
      case 'nextUnfinished':
        gotoNextUnfinished();
        break;
      case 'quiz':
        runQuiz(!!d.submit);
        break;
      case 'submit':
        doSubmit();
        break;
      case 'video': {
        var v = findVideo();
        if (v) {
          videoState.el = null; bindVideo(v); applyVideo(v);
          log('父页指令 → 接管视频', 'ok');
          bridgePost(window.parent, { type: 'videoOk' });
        } else {
          // 不再只是记一行日志：本帧自己往深里找一遍，找不到再让父页去别的帧
          HUNT.last = 0; HUNT.awaitUntil = 0;
          var got = huntVideo('parent-cmd');
          if (!got) {
            log('本帧没有视频，自己找过也没找到，已回报父页', 'warn');
            bridgePost(window.parent, { type: 'noVideo' });
          }
        }
        break;
      }
      case 'rescan':
        scanChapters(); recordProgress(); renderCourse();
        break;
    }
  }

  function bridgeInit() {
    if (!CFG.crossFrame) return;

    window.addEventListener('message', function (ev) {
      var d = ev.data;
      if (!d || typeof d !== 'object' || d.__cwb !== 1) return;
      if (d.from === FRAME.id) return;

      if (FRAME.isTop) {
        if (d.type === 'hello' || d.type === 'state') {
          var known = FRAME.peers[d.from];
          if (!known) {
            log('跨域帧接入 · ' + (d.snap ? d.snap.platform : '?') + ' · ' + shortUrl(d.snap && d.snap.href), 'ok');
          }
          FRAME.peers[d.from] = { win: ev.source, snap: d.snap || null, at: Date.now() };
          bridgePost(ev.source, { type: 'ack' });   // 告诉子帧：父页活着，别自己出 UI
          if (d.snap) adoptRemoteChapters();
        } else if (d.type === 'noVideo') {
          if (FRAME.peers[d.from]) FRAME.peers[d.from].noVideo = true;
          log('子帧报告没有视频，换别的帧继续找', '');
          // 把指令转给还没报过 noVideo 的帧
          var sent = 0;
          for (var pk in FRAME.peers) {
            if (pk === d.from || FRAME.peers[pk].noVideo) continue;
            if (bridgeCmdTo(pk, 'video')) sent++;
          }
          if (!sent) {
            // 所有子帧都没视频 → 父页自己再深挖一层（可能是目录页，需要点进章节）
            HUNT.last = 0; HUNT.awaitUntil = 0;
            huntVideo('all-frames-miss');
          }
        } else if (d.type === 'videoOk') {
          if (FRAME.peers[d.from]) FRAME.peers[d.from].noVideo = false;
        } else if (d.type === 'log') {
          log('[帧] ' + d.m, d.k);
        }
        return;
      }

      // ---- 子帧 ----
      // 多层嵌套时，中间那层也可能被更里层的帧当成「父页」。谁被问都要应答，
      // 否则孙帧等不到 ack 就自己再出一个面板 —— 这就是「每个界面都弹一个」的来源。
      if (d.type === 'hello') {
        FRAME.peers[d.from] = { win: ev.source, snap: d.snap || null, at: Date.now() };
        bridgePost(ev.source, { type: 'ack' });
        return;
      }
      if (d.type === 'ack' || d.type === 'cmd' || d.type === 'ping') FRAME.parentAlive = true;
      if (FRAME.helloTimer) { clearInterval(FRAME.helloTimer); FRAME.helloTimer = null; }
      if (d.type === 'ack') {
        FRAME.solo = false;
        dropOwnPanel();          // 上面已经有面板了，自己这份撤掉，全局只留一个
        return;
      }
      if (d.type === 'ping') { bridgePost(window.parent, { type: 'state', snap: frameSnapshot() }); return; }
      if (d.type === 'cmd') handleFrameCmd(d);
    });

    if (FRAME.isTop) {
      // 主控：一个定时器干完三件事 —— 握手、拉状态、清理掉线
      setInterval(function () {
        if (!CFG.crossFrame) return;
        bridgeBroadcast({ type: 'ping' });
        var now = Date.now(), dropped = false;
        for (var k in FRAME.peers) {
          if (now - FRAME.peers[k].at > 15000) { delete FRAME.peers[k]; dropped = true; }
        }
        if (dropped) {
          log('有跨域帧掉线', 'warn');
          adoptRemoteChapters();
        }
      }, 4000);

      return;
    }

    // 子帧：反复喊话，直到父帧应答
    var tries = 0;
    bridgePost(window.parent, { type: 'hello', snap: frameSnapshot() });
    FRAME.helloTimer = setInterval(function () {
      tries++;
      if (FRAME.parentAlive) { clearInterval(FRAME.helloTimer); FRAME.helloTimer = null; return; }
      if (tries >= 4) {
        clearInterval(FRAME.helloTimer); FRAME.helloTimer = null;
        FRAME.solo = true;
        // 父页没应答，但要先确认上方真的没有面板：同源能直接看，跨域靠 ack。
        // 全局只允许存在一个面板，宁可这一帧不出界面，也不能到处弹。
        if (CFG.soloPanel === false || panelAbove()) {
          log('父页无应答，但上方已有面板，本帧只干活不出界面', '');
          return;
        }
        log('父页无应答，本帧独立运行', 'warn');
        buildUI();
        renderCourse();
        renderQueue();
        return;
      }
      bridgePost(window.parent, { type: 'hello', snap: frameSnapshot() });
    }, 900);

    // 子帧：状态变化时推给父帧（节流 3 秒）
    setInterval(function () {
      if (!CFG.crossFrame || FRAME.solo || !FRAME.parentAlive) return;
      var now = Date.now();
      if (now - FRAME.lastPush < 3000) return;
      FRAME.lastPush = now;
      bridgePost(window.parent, { type: 'state', snap: frameSnapshot() });
    }, 3000);
  }

  /* ==========================================================
   * 7. UI 面板
   * ========================================================== */

  var logs = [];
  var lastLogAt = {};
  // 面板建好之前这里是空壳，建好之后由 buildUI 填进来（避免各处都判 null）
  var uiHooks = { badges: null, chip: null };
  function touchUI() {
    try { if (uiHooks.badges) uiHooks.badges(); } catch (e) {}
  }
  // 日志时间戳：toLocaleTimeString 每次调用都会重建 Intl 内部对象，
  // 一轮 21 题要打 60+ 条日志，复用一个 formatter 快一个数量级。
  var TIME_FMT = null;
  try {
    TIME_FMT = new Intl.DateTimeFormat('zh-CN', { hour12: false, hour: '2-digit', minute: '2-digit', second: '2-digit' });
  } catch (e) { TIME_FMT = null; }
  function stamp() {
    var d = new Date();
    if (TIME_FMT) { try { return TIME_FMT.format(d); } catch (e) { TIME_FMT = null; } }
    return d.toLocaleTimeString('zh-CN', { hour12: false });
  }

  function log(msg, kind) {
    var time = stamp();
    logs.push({ t: time, m: msg, k: kind || '' });
    if (logs.length > 200) logs.shift();
    renderLog();
    // 子帧的日志送到父帧面板，别只留在自己肚子里
    if (!FRAME.isTop && !FRAME.solo) bridgePost(window.parent, { type: 'log', m: msg, k: kind || '' });
    if (kind === 'err' && window.console) console.warn('[StudyAuto]', msg);
  }

  // 并发时同一条消息 3 秒内只打一次
  var onceEver = {};
  function logOnce(key, msg, kind, forever) {
    var now = Date.now();
    if (forever) {
      if (onceEver[key]) return;
      onceEver[key] = 1;
    } else {
      if (lastLogAt[key] && now - lastLogAt[key] < 3000) return;
      lastLogAt[key] = now;
    }
    log(msg, kind);
  }

  // 并发答题时日志是高频写入，用 rAF 合并，别每次都重建 innerHTML
  var logRaf = 0;
  var logRafLast = '';        // 上一次渲染的 HTML，内容没变就不重排
  var logFilter = 'all';
  function renderLog() {
    if (logRaf) return;
    var raf = window.requestAnimationFrame || function (f) { return setTimeout(f, 16); };
    logRaf = raf(function () {
      logRaf = 0;
      var box = document.getElementById('cwb-auto-log');
      if (!box) return;
      var src = logs;
      if (logFilter === 'issue') {
        src = logs.filter(function (l) { return l.k === 'warn' || l.k === 'err'; });
      }
      var last = src.slice(-60);
      var html = '';
      if (!last.length) {
        html = '<div class="cwb-log-empty">' + (logFilter === 'issue' ? '暂时没有警告/错误' : '') + '</div>';
      } else {
        html = last.map(function (l) {
          var color = l.k === 'err' ? '#e5484d' : l.k === 'warn' ? '#f5a623' : l.k === 'ok' ? '#2ea043' : '#8b949e';
          return '<div style="color:' + color + '">' + l.t + ' ' + escapeHtml(l.m) + '</div>';
        }).join('');
      }
      if (html === logRafLast) return;                 // 内容没变就不碰 DOM，省一次重排
      logRafLast = html;
      // 用户往上翻看历史时不强行拽回底部，只有本来就贴着底才自动滚
      var nearBottom = box.scrollTop + box.clientHeight >= box.scrollHeight - 8;
      box.innerHTML = html;
      if (nearBottom) box.scrollTop = box.scrollHeight;
    });
  }

  function escapeHtml(s) {
    return String(s).replace(/[&<>"']/g, function (c) {
      return { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c];
    });
  }

  var CSS = [
    '#cwb-auto-host{position:fixed;right:16px;bottom:16px;z-index:2147483000;font:13px/1.5 -apple-system,BlinkMacSystemFont,"Segoe UI","PingFang SC","Microsoft YaHei",sans-serif;color:#1f2328;}',
    '#cwb-auto-panel{width:382px;max-height:calc(100vh - 32px);display:flex;flex-direction:column;background:#fff;border:1px solid #d0d7de;border-radius:12px;box-shadow:0 8px 28px rgba(0,0,0,.14);overflow:hidden;}',
    '#cwb-auto-panel.dark{background:#161b22;border-color:#30363d;color:#e6edf3;}',
    '#cwb-auto-head{display:flex;align-items:center;gap:8px;padding:10px 12px;background:#f6f8fa;border-bottom:1px solid #d0d7de;cursor:move;user-select:none;}',
    '#cwb-auto-panel.dark #cwb-auto-head{background:#21262d;border-color:#30363d;}',
    '#cwb-auto-head b{font-size:13px;font-weight:600;}',
    '#cwb-auto-head .dot{width:8px;height:8px;border-radius:50%;background:#2ea043;}',
    '#cwb-auto-head .sp{flex:1}',
    '#cwb-auto-head button{border:0;background:transparent;cursor:pointer;font-size:15px;color:inherit;padding:2px 6px;border-radius:6px;}',
    '#cwb-auto-head button:hover{background:rgba(127,127,127,.15)}',
    '#cwb-auto-body{flex:1;min-height:0;overflow:auto;}',
    '#cwb-auto-body.collapsed{display:none;}',
    '.cwb-row{display:flex;align-items:center;justify-content:space-between;gap:8px;padding:7px 12px;border-bottom:1px solid rgba(127,127,127,.12);}',
    '.cwb-row label{flex:1;}',
    '.cwb-row small{display:block;color:#8b949e;font-size:11px;font-weight:400;}',
    '.cwb-sec{padding:6px 12px;font-size:11px;font-weight:600;color:#8b949e;letter-spacing:.04em;text-transform:uppercase;background:rgba(127,127,127,.06);}',
    '.cwb-btn{display:block;width:calc(100% - 24px);margin:8px 12px;padding:8px;border:1px solid #d0d7de;border-radius:8px;background:#f6f8fa;cursor:pointer;font-size:13px;color:inherit;}',
    '.cwb-btn:hover{background:#eef1f4;}',
    '.cwb-btn.primary{background:#1f6feb;border-color:#1f6feb;color:#fff;font-weight:600;}',
    '.cwb-btn.primary:hover{background:#1a5fd0;}',
    '.cwb-btn.pause{background:#fff8e6;border-color:#f0c36d;color:#8a5a00;font-weight:600;}',
    '.cwb-btn.pause.on{background:#e5484d;border-color:#e5484d;color:#fff;}',
    '.cwb-btn.danger{color:#e5484d;}',
    '.cwb-btn.danger.armed{background:#e5484d;border-color:#e5484d;color:#fff;font-weight:600;}',
    '.cwb-sec.cwb-log-head{display:flex;align-items:center;cursor:pointer;}',
    '.cwb-sec.cwb-log-head .sp{flex:1;}',
    '.cwb-mini{border:1px solid rgba(127,127,127,.3);background:transparent;color:inherit;font-size:10px;padding:1px 6px;border-radius:5px;cursor:pointer;margin-left:4px;text-transform:none;letter-spacing:0;}',
    '.cwb-mini:hover{background:rgba(127,127,127,.15);}',
    '#cwb-auto-log{font:11px/1.6 ui-monospace,SFMono-Regular,Menlo,monospace;padding:8px 12px;max-height:104px;overflow:auto;background:rgba(127,127,127,.05);white-space:pre-wrap;word-break:break-all;}',
    '.cwb-in{width:100%;box-sizing:border-box;padding:5px 7px;border:1px solid #d0d7de;border-radius:6px;font-size:12px;background:#fff;color:inherit;}',
    '.cwb-sel{flex:none;width:64px;padding:2px 4px;border:1px solid #d0d7de;border-radius:6px;font-size:11px;background:#fff;color:inherit;cursor:pointer;}',
    '.cwb-sel-wide{width:auto;min-width:92px;}',
    '#cwb-auto-panel.dark .cwb-in{background:#0d1117;border-color:#30363d;}',
    '.cwb-set{padding:8px 12px;display:block;}',
    '.cwb-set .f{margin-bottom:7px;}',
    '.cwb-set .f span{display:block;font-size:11px;color:#8b949e;margin-bottom:3px;}',
    '#cwb-pool{display:flex;flex-direction:column;gap:6px;margin-bottom:6px;}',
    '.cwb-prov{flex:none;border:1px solid #d0d7de;border-radius:8px;overflow:hidden;background:rgba(127,127,127,.03);}',
    '.cwb-prov.off{opacity:.55;}',
    '.cwb-prov-h{display:flex;align-items:center;gap:6px;padding:5px 8px;cursor:pointer;font-size:12px;}',
    '.cwb-prov-h b{font-weight:600;flex:1;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;}',
    '.cwb-prov-h .p-state{font-size:10px;padding:1px 6px;border-radius:9px;background:rgba(127,127,127,.14);color:#8b949e;white-space:nowrap;}',
    '.cwb-prov-h .p-state.ok{background:rgba(46,160,67,.15);color:#2ea043;}',
    '.cwb-prov-h .p-state.warn{background:rgba(245,166,35,.18);color:#b57608;}',
    '.cwb-prov-h .p-state.miss{background:rgba(229,72,77,.14);color:#e5484d;}',
    '.cwb-prov-h .p-x{border:0;background:transparent;cursor:pointer;color:#8b949e;font-size:14px;line-height:1;padding:0 2px;}',
    '.cwb-prov-h .p-x:hover{color:#e5484d;}',
    '.cwb-prov-b{display:none;padding:4px 8px 8px;gap:4px;flex-direction:column;}',
    '.cwb-prov.open .cwb-prov-b{display:flex;}',
    '.cwb-prov-b .cwb-in{font-size:11px;padding:3px 6px;}',
    '.cwb-prov-b .p-free{font-size:10px;color:#8b949e;line-height:1.4;}',
    '.cwb-prov-b .p-free a{color:#1f6feb;text-decoration:none;}',
    '.cwb-course{padding:2px 12px 8px;}',
    '.cwb-course-name{font-size:13px;font-weight:600;margin-bottom:5px;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;}',
    '.cwb-prog{height:6px;border-radius:3px;background:rgba(127,127,127,.18);overflow:hidden;}',
    '.cwb-prog i{display:block;height:100%;width:0;background:#2ea043;border-radius:3px;transition:width .3s;}',
    '.cwb-prog-txt{font-size:11px;color:#8b949e;margin-top:4px;}',
    '.cwb-frame-tip{font-size:10px;color:#0969da;margin-top:3px;background:rgba(9,105,218,.08);border-radius:5px;padding:2px 6px;display:inline-block;}',
    '.cwb-queue{padding:0 12px 8px;}',
    '.cwb-qrow{display:flex;align-items:center;gap:6px;font-size:11px;padding:3px 0;border-bottom:1px dashed rgba(127,127,127,.15);}',
    '.cwb-qrow.cur{background:rgba(31,111,235,.08);border-radius:4px;}',
    '.cwb-q-meta{font-size:10px;color:#8b949e;padding:3px 12px 5px;}',
    '.cwb-q-meta.bad{color:#d29922;}',
    '#cwb-q-list{max-height:200px;overflow:auto;margin:0 0 4px;border-top:1px solid rgba(127,127,127,.12);border-bottom:1px solid rgba(127,127,127,.12);}',
    '.cwb-q-sum{font-size:10px;color:#8b949e;padding:3px 12px;position:sticky;top:0;background:inherit;}',
    '.cwb-qi{display:flex;align-items:center;gap:6px;padding:4px 12px;font-size:11px;cursor:pointer;border-bottom:1px dashed rgba(127,127,127,.13);}',
    '.cwb-qi:hover{background:rgba(127,127,127,.08);}',
    '.cwb-qi.flash{animation:cwbFlash 1.2s ease;}',
    '@keyframes cwbFlash{0%,100%{background:transparent}25%{background:rgba(31,111,235,.28)}}',
    '.cwb-qi-n{flex:none;width:15px;color:#8b949e;font-size:10px;text-align:right;}',
    '.cwb-qi-ty{flex:none;font-size:9px;padding:0 3px;border-radius:3px;background:rgba(127,127,127,.16);color:#8b949e;}',
    '.cwb-qi-t{flex:1;min-width:0;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;}',
    '.cwb-qi-s{flex:none;font-size:10px;padding:0 4px;border-radius:3px;}',
    '.cwb-qi-s.ok{color:#2ea043;background:rgba(46,160,67,.13);}',
    '.cwb-qi-s.fail{color:#f85149;background:rgba(248,81,73,.13);}',
    '.cwb-qi-s.wait{color:#8b949e;background:rgba(127,127,127,.13);}',
    '.cwb-qi-s.low{color:#d29922;background:rgba(210,153,34,.16);}',
    '.cwb-ap-stat{font-size:11px;line-height:1.5;color:#8b949e;padding:6px 8px;margin:2px 0 6px;border-radius:5px;background:rgba(127,127,127,.08);}',
    '.cwb-risk-top{display:flex;align-items:center;gap:10px;padding:6px 12px 2px;}',
    '.cwb-risk-num{font-size:30px;font-weight:600;line-height:1;font-variant-numeric:tabular-nums;}',
    '.cwb-risk-num.low{color:#2ea043;}',
    '.cwb-risk-num.mid{color:#d29922;}',
    '.cwb-risk-num.high{color:#f85149;}',
    '.cwb-risk-meta{flex:1;min-width:0;}',
    '.cwb-risk-lv{font-size:12px;font-weight:600;}',
    '.cwb-risk-lv.low{color:#2ea043;}',
    '.cwb-risk-lv.mid{color:#d29922;}',
    '.cwb-risk-lv.high{color:#f85149;}',
    '.cwb-risk-cap{font-size:9px;color:#8b949e;margin-top:2px;}',
    '.cwb-risk-bar{height:4px;margin:6px 12px 4px;border-radius:2px;background:rgba(127,127,127,.18);overflow:hidden;}',
    '.cwb-risk-fill{height:100%;border-radius:2px;transition:width .4s ease,background .3s;}',
    '.cwb-risk-fill.low{background:#2ea043;}',
    '.cwb-risk-fill.mid{background:#d29922;}',
    '.cwb-risk-fill.high{background:#f85149;}',
    '#cwb-risk-list{max-height:190px;overflow:auto;margin:0 0 6px;border-top:1px solid rgba(127,127,127,.12);}',
    '.cwb-rk-row{display:flex;align-items:baseline;gap:8px;padding:2px 12px;font-size:11px;}',
    '.cwb-rk-k{flex:none;width:74px;color:#8b949e;}',
    '.cwb-rk-v{flex:1;min-width:0;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;font-variant-numeric:tabular-nums;}',
    '.cwb-rk-v.bad{color:#f85149;}',
    '.cwb-rk-hd{font-size:10px;color:#8b949e;padding:5px 12px 2px;border-top:1px dashed rgba(127,127,127,.16);margin-top:3px;}',
    '.cwb-rk-item{font-size:11px;line-height:1.5;padding:1px 12px;color:inherit;}',
    '.cwb-rk-item b{color:#d29922;font-weight:600;margin-right:3px;}',
    '.cwb-rk-item.bad{color:#f85149;}',
    '.cwb-rk-rest{font-size:11px;color:#d29922;padding:5px 12px;margin-top:4px;border-radius:4px;background:rgba(210,153,34,.1);}',
    '.cwb-ap-stat.on{color:#1f6feb;background:rgba(31,111,235,.10);}',
    '#cwb-auto-panel.dark .cwb-ap-stat.on{color:#58a6ff;}',
    '.cwb-num{width:64px;flex:none;text-align:center;}',
    '.cwb-sec small{font-weight:400;text-transform:none;letter-spacing:0;margin-left:6px;opacity:.8;}',
    '.cwb-qname{flex:1;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;}',
    '.cwb-qtag{font-size:10px;color:#8b949e;white-space:nowrap;}',
    '.cwb-qtag.ok{color:#2ea043;}',
    '.cwb-qx{border:0;background:transparent;cursor:pointer;color:#8b949e;font-size:13px;line-height:1;padding:0 2px;}',
    '.cwb-qx:hover{color:#e5484d;}',
    '.cwb-empty{font-size:11px;color:#8b949e;padding:2px 0;}',

    /* ---- 顶栏暂停按钮 ---- */
    '#cwb-auto-head .cwb-pf{font-size:11px;color:#8b949e;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;max-width:120px;}',
    '#cwb-auto-head .cwb-pp{padding:3px 7px!important;line-height:0;}',
    '#cwb-auto-head .cwb-pp svg{width:14px;height:14px;fill:currentColor;display:block;}',
    '#cwb-auto-head .cwb-pp.on{background:#e5484d!important;color:#fff!important;}',

    /* ---- 常驻总进度 ---- */
    '#cwb-prog{padding:8px 12px 9px;border-bottom:1px solid rgba(127,127,127,.12);background:linear-gradient(180deg,rgba(31,111,235,.06),transparent);}',
    '.cwb-prog-top{display:flex;align-items:baseline;gap:8px;margin-bottom:5px;}',
    '.cwb-prog-top b{font-size:17px;font-weight:700;font-variant-numeric:tabular-nums;letter-spacing:-.5px;}',
    '#cwb-prog-txt{flex:1;min-width:0;font-size:11px;color:#8b949e;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;}',
    '.cwb-prog-bar{height:6px;border-radius:3px;background:rgba(127,127,127,.18);overflow:hidden;}',
    '.cwb-prog-bar i{display:block;height:100%;width:0;border-radius:3px;background:linear-gradient(90deg,#2ea043,#1f6feb);transition:width .35s ease;}',
    '.cwb-prog-bar i.warn{background:linear-gradient(90deg,#f0c36d,#e5484d);}',
    '.cwb-prog-sub{display:flex;gap:12px;margin-top:5px;font-size:10px;color:#8b949e;font-variant-numeric:tabular-nums;}',
    '.cwb-prog-sub span{white-space:nowrap;}',

    /* ---- 侧栏 ---- */
    '.cwb-shell{display:flex;align-items:stretch;min-height:0;}',
    '.cwb-nav{flex:none;width:58px;display:flex;flex-direction:column;border-right:1px solid rgba(127,127,127,.15);background:rgba(127,127,127,.035);}',
    '.cwb-tab{display:flex;flex-direction:column;align-items:center;gap:3px;padding:10px 0;border:0;border-left:2px solid transparent;background:transparent;color:#8b949e;font:inherit;cursor:pointer;transition:background .15s,color .15s;}',
    '.cwb-tab i{display:block;line-height:0;}',
    '.cwb-tab i svg{width:17px;height:17px;display:block;fill:none;stroke:currentColor;stroke-width:2;stroke-linecap:round;stroke-linejoin:round;}',
    '.cwb-tab b{font-size:10px;font-weight:500;}',
    '.cwb-tab:hover{background:rgba(127,127,127,.10);color:inherit;}',
    '.cwb-tab.on{color:#1f6feb;border-left-color:#1f6feb;background:rgba(31,111,235,.09);font-weight:600;}',
    '#cwb-auto-panel.dark .cwb-tab.on{color:#58a6ff;border-left-color:#58a6ff;}',
    '.cwb-panes{flex:1;min-width:0;}',
    '.cwb-pane{display:none;}',
    '.cwb-pane.on{display:block;}',
    '.cwb-pane>.cwb-sec:first-child{margin-top:0;}',
    '.cwb-note{font-size:10px;line-height:1.5;color:#8b949e;padding:2px 0 5px;}',
    '.cwb-btns{display:flex;gap:6px;margin:4px 0;}',
    '.cwb-btns .cwb-btn{flex:1;min-width:0;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;}',
    '.cwb-import{width:100%;box-sizing:border-box;resize:vertical;font:11px/1.5 ui-monospace,Menlo,monospace;margin:4px 0 2px;}',
    '.cwb-poollist{max-height:236px;overflow:auto;margin-top:4px;border-radius:6px;}',
    '.cwb-note.warn{color:#e5484d;}',

    /* ---- v3.5 菜单 / 交互 ---- */
    '.cwb-nav{width:62px;gap:2px;padding:6px 0 8px;}',
    '.cwb-tab{position:relative;padding:8px 0 7px;}',
    '.cwb-tab i{width:28px;height:28px;display:flex;align-items:center;justify-content:center;border-radius:9px;transition:background .16s;}',
    '.cwb-tab i svg{width:17px;height:17px;}',
    '.cwb-tab:hover i{background:rgba(127,127,127,.12);}',
    '.cwb-tab.on i{background:rgba(31,111,235,.13);}',
    '#cwb-auto-panel.dark .cwb-tab.on i{background:rgba(88,166,255,.16);}',
    '.cwb-tab.on::after{content:"";position:absolute;right:0;top:9px;bottom:9px;width:2px;border-radius:2px;background:currentColor;}',
    '.cwb-tab em.cwb-badge{position:absolute;top:3px;right:7px;min-width:15px;height:15px;padding:0 3px;border-radius:8px;font:600 9px/15px ui-monospace,Menlo,monospace;font-style:normal;text-align:center;background:#1f6feb;color:#fff;}',
    '.cwb-tab em.cwb-badge.warn{background:#d29922;}',
    '.cwb-tab em.cwb-badge.bad{background:#e5484d;}',
    '.cwb-tab em.cwb-badge.hide{display:none;}',
    '#cwb-auto-head .cwb-chip{display:inline-flex;align-items:center;gap:3px;font-size:10px;padding:1px 7px;border-radius:9px;background:rgba(127,127,127,.12);color:#8b949e;white-space:nowrap;flex:none;}',
    '#cwb-auto-head .cwb-chip.ok{background:rgba(46,160,67,.14);color:#2ea043;}',
    '#cwb-auto-head .cwb-chip.warn{background:rgba(210,153,34,.16);color:#b57608;}',
    '#cwb-auto-head .cwb-chip.bad{background:rgba(229,72,77,.14);color:#e5484d;}',
    '.cwb-log-grip{height:6px;cursor:ns-resize;flex:none;background:linear-gradient(180deg,rgba(127,127,127,.18),transparent);}',
    '.cwb-log-grip:hover{background:rgba(31,111,235,.35);}',
    '.cwb-sec.cwb-log-head .cwb-mini.on{background:rgba(31,111,235,.16);color:#1f6feb;border-color:rgba(31,111,235,.42);}',
    '.cwb-log-empty{color:#8b949e;}',

    /* ---- v3.7 双层两列：第一层横向标签栏，第二层内容双列，一屏看全 ---- */
    '#cwb-auto-host{font-size:14px;right:14px;bottom:14px;}',
    '#cwb-auto-panel{width:min(960px,calc(100vw - 24px));max-height:calc(100vh - 24px);border-radius:14px;}',
    '#cwb-auto-panel.wide{width:min(1280px,calc(100vw - 24px));}',
    '#cwb-auto-head{padding:10px 14px;gap:9px;}',
    '#cwb-auto-head b{font-size:15px;}',
    '#cwb-auto-head button{font-size:16px;padding:3px 8px;}',
    '#cwb-prog{padding:8px 16px 9px;}',
    '.cwb-prog-top b{font-size:21px;}',
    '.cwb-prog-sub{gap:16px;margin-top:5px;font-size:11px;}',

    /* 第一层：横向标签栏（原来 70px 竖栏只放 7 个图标，太浪费宽度） */
    '#cwb-auto-body{display:flex;flex-direction:column;overflow:hidden;}',
    '.cwb-shell{flex:1 1 auto;min-height:0;display:flex;flex-direction:column;}',
    '.cwb-nav{flex:none;flex-direction:row;align-items:stretch;width:auto;border-right:0;border-bottom:1px solid rgba(127,127,127,.16);background:rgba(127,127,127,.03);padding:0 8px;gap:2px;overflow-x:auto;overflow-y:hidden;scrollbar-width:none;}',
    '.cwb-nav::-webkit-scrollbar{height:0;display:none;}',
    '.cwb-tab{flex:none;flex-direction:row;align-items:center;gap:7px;padding:8px 13px 7px;border:0;border-bottom:2px solid transparent;border-radius:0;}',
    '.cwb-tab i{width:26px;height:26px;border-radius:8px;}',
    '.cwb-tab i svg{width:17px;height:17px;}',
    '.cwb-tab b{font-size:13px;font-weight:500;}',
    '.cwb-tab.on{border-bottom-color:currentColor;background:rgba(31,111,235,.08);}',
    '.cwb-tab.on::after{display:none;}',
    '.cwb-tab em.cwb-badge{position:static;top:auto;right:auto;margin-left:5px;}',

    /* 第二层：内容双列 */
    '.cwb-panes{flex:1 1 auto;min-width:0;min-height:0;overflow:auto;}',
    '.cwb-pane.on{display:grid;grid-template-columns:repeat(2,minmax(0,1fr));gap:0 22px;align-content:start;padding:8px 16px 10px;}',
    '.cwb-col{display:flex;flex-direction:column;min-width:0;}',
    '.cwb-pane>.cwb-sec,.cwb-pane>.cwb-note{grid-column:1/-1;}',
    '.cwb-sec{padding:6px 0;margin:0 0 8px;background:none;border-bottom:1px solid rgba(127,127,127,.15);font-size:11.5px;}',
    '.cwb-sec.cwb-log-head{padding:7px 14px;margin:0;border-bottom:0;}',
    '.cwb-row{border:1px solid rgba(127,127,127,.15);border-radius:9px;padding:5px 10px;margin:0 0 6px;background:rgba(127,127,127,.025);}',
    '.cwb-row label{line-height:1.3;}',
    '.cwb-row small{display:inline;margin-left:6px;font-size:11.5px;opacity:.85;}',
    '.cwb-btn{width:100%;margin:0 0 6px;padding:8px 12px;font-size:13px;border-radius:9px;}',
    '.cwb-btns{display:flex;gap:8px;margin:0 0 6px;}',
    '.cwb-btns .cwb-btn{margin:0;font-size:12.5px;padding:7px;}',
    '.cwb-btns>.cwb-row{flex:1;min-width:0;margin:0;}',
    '.cwb-btns>.cwb-row .cwb-num{width:56px;}',
    '.cwb-btns>.cwb-row label{font-size:12px;}',
    '.cwb-course{padding:0 0 4px;}',
    '.cwb-course-name{font-size:14px;}',
    '.cwb-queue{padding:0 0 4px;}',
    '.cwb-q-meta{padding:0 0 7px;font-size:11px;}',
    '#cwb-q-list{flex:1 1 auto;min-height:150px;max-height:min(430px,54vh);border:1px solid rgba(127,127,127,.15);border-radius:9px;margin-bottom:6px;}',
    '.cwb-qi{padding:6px 10px;font-size:12px;gap:7px;}',
    '.cwb-qi-n{width:18px;font-size:11px;}',
    '.cwb-qi-ty{font-size:10px;padding:1px 4px;}',
    '.cwb-qi-s{font-size:11px;padding:1px 5px;}',
    '.cwb-q-sum{font-size:11px;padding:5px 10px;}',
    '#cwb-risk-list{flex:1 1 auto;min-height:140px;max-height:min(340px,44vh);}',
    '.cwb-risk-top{padding:0 0 4px;}',
    '.cwb-risk-bar{margin:4px 0 6px;}',
    '.cwb-rk-row{padding:3px 0;font-size:12px;}',
    '.cwb-rk-k{width:86px;}',
    '.cwb-rk-hd{padding:6px 0 2px;}',
    '.cwb-rk-item{padding:1px 0;font-size:12px;}',
    '.cwb-rk-rest{padding:6px 9px;}',
    '.cwb-note{font-size:11.5px;padding:0 0 9px;}',
    '.cwb-in{padding:7px 9px;font-size:13px;}',
    '.cwb-pane .f{margin:0 0 6px;min-width:0;}',
    '.cwb-pane .f span{display:block;font-size:12px;color:#8b949e;margin-bottom:4px;}',
    '.cwb-pane .f textarea{resize:vertical;}',
    '.cwb-col>.cwb-note{margin-bottom:6px;}',
    '#cwb-pool{max-height:min(250px,30vh);}',
    '.cwb-prov-h{padding:7px 10px;font-size:13px;}',
    '.cwb-prov-h .p-state{font-size:11px;padding:2px 7px;}',
    '.cwb-prov-b .cwb-in{font-size:12px;padding:5px 7px;}',
    '#cwb-auto-log{font-size:12px;line-height:1.6;padding:8px 14px;flex:none;max-height:min(112px,17vh);}',
    '.cwb-ap-stat{font-size:12px;padding:7px 10px;}',
    '#cwb-auto-head .cwb-chip{font-size:11px;padding:2px 8px;}',
    '#cwb-auto-head .cwb-pf{font-size:12px;max-width:180px;}',
    '#cwb-auto-head .cwb-pp svg{width:16px;height:16px;}',
    '@media (max-width:880px){#cwb-auto-panel,#cwb-auto-panel.wide{width:calc(100vw - 20px);}',
    '.cwb-pane.on{grid-template-columns:1fr;gap:0;}}',

    /* ---- v3.12 流畅度：过渡 + 重排隔离 ---- */
    // 只过渡颜色，不碰 width/max-height：拖动和折叠时改尺寸必须即时，过渡会拖影
    '#cwb-auto-panel{transition:background-color .18s ease,border-color .18s ease,color .18s ease;contain:layout style;}',
    '.cwb-pane.on{animation:cwbPaneIn .16s ease both;}',
    '@keyframes cwbPaneIn{from{opacity:0;transform:translateY(3px)}to{opacity:1;transform:none}}',
    '.cwb-tab i{transition:background .16s ease,color .16s ease;}',
    '.cwb-btn{transition:background-color .15s ease,border-color .15s ease,color .15s ease;}',
    // 滚动容器做内容隔离，内部重绘不触发面板整体重排
    '#cwb-q-list,#cwb-risk-list,#cwb-auto-log,.cwb-panes,.cwb-poollist{contain:content;overscroll-behavior:contain;}',
    '.cwb-qi{transition:background-color .12s ease;}',
    // 系统开了「减少动态效果」就全关，别跟系统设置对着干
    '@media (prefers-reduced-motion:reduce){.cwb-pane.on{animation:none;}#cwb-auto-panel,.cwb-tab i,.cwb-btn,.cwb-qi{transition:none;}}',

    /* ---- v3.12 深色模式：补全控件，原来只有面板/头部/输入框三处 ---- */
    '#cwb-auto-panel.dark{background:#161b22;border-color:#30363d;color:#e6edf3;}',
    '#cwb-auto-panel.dark #cwb-auto-head{background:#21262d;border-color:#30363d;}',
    '#cwb-auto-panel.dark .cwb-btn{background:#21262d;border-color:#30363d;color:#e6edf3;}',
    '#cwb-auto-panel.dark .cwb-btn:hover{background:#30363d;}',
    '#cwb-auto-panel.dark .cwb-btn.primary{background:#1f6feb;border-color:#1f6feb;color:#fff;}',
    '#cwb-auto-panel.dark .cwb-btn.primary:hover{background:#388bfd;}',
    '#cwb-auto-panel.dark .cwb-btn.pause{background:rgba(210,153,34,.14);border-color:#9e6a03;color:#e3b341;}',
    '#cwb-auto-panel.dark .cwb-in,#cwb-auto-panel.dark .cwb-sel,#cwb-auto-panel.dark .cwb-import{background:#0d1117;border-color:#30363d;color:#e6edf3;}',
    '#cwb-auto-panel.dark .cwb-sel option{background:#0d1117;color:#e6edf3;}',
    '#cwb-auto-panel.dark .cwb-sec{color:#8b949e;background:rgba(255,255,255,.03);border-color:rgba(255,255,255,.12);}',
    '#cwb-auto-panel.dark .cwb-row{background:rgba(255,255,255,.02);border-color:rgba(255,255,255,.10);}',
    '#cwb-auto-panel.dark .cwb-row small{color:#8b949e;}',
    '#cwb-auto-panel.dark .cwb-prov{background:rgba(255,255,255,.02);border-color:#30363d;}',
    '#cwb-auto-panel.dark .cwb-nav{background:rgba(255,255,255,.025);border-color:rgba(255,255,255,.10);}',
    '#cwb-auto-panel.dark .cwb-tab{color:#8b949e;}',
    '#cwb-auto-panel.dark .cwb-tab:hover i{background:rgba(255,255,255,.08);}',
    '#cwb-auto-panel.dark .cwb-tab:hover{color:#e6edf3;}',
    '#cwb-auto-panel.dark .cwb-tab.on{color:#58a6ff;background:rgba(88,166,255,.10);}',
    '#cwb-auto-panel.dark .cwb-tab.on i{background:rgba(88,166,255,.16);}',
    '#cwb-auto-panel.dark #cwb-prog{background:linear-gradient(180deg,rgba(88,166,255,.07),transparent);border-color:rgba(255,255,255,.08);}',
    '#cwb-auto-panel.dark .cwb-prog-bar,#cwb-auto-panel.dark .cwb-risk-bar{background:rgba(255,255,255,.12);}',
    '#cwb-auto-panel.dark #cwb-q-list{border-color:rgba(255,255,255,.10);}',
    '#cwb-auto-panel.dark .cwb-qi:hover{background:rgba(255,255,255,.05);}',
    '#cwb-auto-panel.dark .cwb-qi{border-color:rgba(255,255,255,.07);}',
    '#cwb-auto-panel.dark .cwb-qi-ty{background:rgba(255,255,255,.10);color:#8b949e;}',
    '#cwb-auto-panel.dark .cwb-qi-s.ok{color:#3fb950;background:rgba(63,185,80,.15);}',
    '#cwb-auto-panel.dark .cwb-qi-s.fail{color:#f85149;background:rgba(248,81,73,.15);}',
    '#cwb-auto-panel.dark .cwb-qi-s.wait{color:#8b949e;background:rgba(255,255,255,.08);}',
    '#cwb-auto-panel.dark .cwb-qi-s.low{color:#e3b341;background:rgba(210,153,34,.16);}',
    '#cwb-auto-panel.dark #cwb-auto-log{background:rgba(255,255,255,.03);}',
    '#cwb-auto-panel.dark .cwb-chip{background:rgba(255,255,255,.08);color:#8b949e;}',
    '#cwb-auto-panel.dark .cwb-mini:hover{background:rgba(255,255,255,.10);}',
    '#cwb-auto-panel.dark .cwb-frame-tip{color:#58a6ff;background:rgba(88,166,255,.12);}',
    '#cwb-auto-panel.dark .cwb-prov-b .p-free a{color:#58a6ff;}',
    '#cwb-auto-panel.dark .cwb-log-grip{background:linear-gradient(180deg,rgba(255,255,255,.10),transparent);}',
    '#cwb-auto-panel.dark .cwb-note{color:#8b949e;}',
    '#cwb-auto-panel.dark .cwb-qx:hover,#cwb-auto-panel.dark .cwb-prov-h .p-x:hover{color:#f85149;}',
    // 深色下的滚动条，默认白色轨道在暗背景上很扎眼
    '#cwb-auto-panel.dark #cwb-q-list::-webkit-scrollbar,#cwb-auto-panel.dark #cwb-risk-list::-webkit-scrollbar,#cwb-auto-panel.dark #cwb-auto-log::-webkit-scrollbar,#cwb-auto-panel.dark .cwb-panes::-webkit-scrollbar,#cwb-auto-panel.dark .cwb-poollist::-webkit-scrollbar{width:8px;height:8px;}',
    '#cwb-auto-panel.dark #cwb-q-list::-webkit-scrollbar-thumb,#cwb-auto-panel.dark #cwb-risk-list::-webkit-scrollbar-thumb,#cwb-auto-panel.dark #cwb-auto-log::-webkit-scrollbar-thumb,#cwb-auto-panel.dark .cwb-panes::-webkit-scrollbar-thumb,#cwb-auto-panel.dark .cwb-poollist::-webkit-scrollbar-thumb{background:rgba(255,255,255,.16);border-radius:4px;}',
    '#cwb-auto-panel.dark #cwb-q-list::-webkit-scrollbar-thumb:hover,#cwb-auto-panel.dark .cwb-panes::-webkit-scrollbar-thumb:hover{background:rgba(255,255,255,.26);}',
    '#cwb-auto-panel.dark #cwb-q-list::-webkit-scrollbar-track,#cwb-auto-panel.dark .cwb-panes::-webkit-scrollbar-track{background:transparent;}'
  ].join('\n');

  var PAUSE_SVG = '<svg viewBox="0 0 24 24" aria-hidden="true"><rect x="6" y="4" width="4" height="16" rx="1"/><rect x="14" y="4" width="4" height="16" rx="1"/></svg>';
  var PLAY_SVG = '<svg viewBox="0 0 24 24" aria-hidden="true"><polygon points="7 4 20 12 7 20"/></svg>';

  /* ---- 深色模式判定（v3.12）----
   * 优先级：CFG.theme 强制 → 系统 prefers-color-scheme → 页面自身底色亮度。
   * 只认页面底色而不是 <body> 的 color：很多课程站 body 是浅色但正文有深色卡片，
   * 拿背景色判断更接近「用户看到的是不是暗色界面」。
   */
  function pageBgLuma() {
    var el = document.body || document.documentElement;
    if (!el) return null;
    var bg = '';
    try { bg = (document.defaultView || window).getComputedStyle(el).backgroundColor || ''; } catch (e) { return null; }
    var m = bg.match(/rgba?\(([\d.]+)\s*,\s*([\d.]+)\s*,\s*([\d.]+)(?:\s*,\s*([\d.]+))?\)/i);
    if (!m) return null;
    var a = m[4] === undefined ? 1 : parseFloat(m[4]);
    if (!a) return null;                              // 透明背景看不出，交给系统偏好
    var r = parseFloat(m[1]), g = parseFloat(m[2]), b = parseFloat(m[3]);
    return (0.299 * r + 0.587 * g + 0.114 * b) / 255;  // 0 = 黑，1 = 白
  }

  function wantDark() {
    if (CFG.theme === 'dark') return true;
    if (CFG.theme === 'light') return false;
    try {
      if (window.matchMedia && window.matchMedia('(prefers-color-scheme: dark)').matches) return true;
    } catch (e) {}
    var l = pageBgLuma();
    return l !== null && l < 0.42;
  }

  function applyTheme() {
    var panel = document.getElementById('cwb-auto-panel');
    if (!panel) return false;
    var dark = wantDark();
    if (panel.classList.contains('dark') !== dark) panel.classList.toggle('dark', dark);
    // 浏览器原生控件（滚动条 / 下拉箭头 / checkbox）跟着主题走，不然深色下还是白块
    try { panel.style.colorScheme = dark ? 'dark' : 'light'; } catch (e) {}
    return dark;
  }

  // 系统主题切换时实时跟上（用户改系统设置，不用刷新页面）
  try {
    var mqDark = window.matchMedia && window.matchMedia('(prefers-color-scheme: dark)');
    if (mqDark) {
      var onScheme = function () { applyTheme(); };
      if (mqDark.addEventListener) mqDark.addEventListener('change', onScheme);
      else if (mqDark.addListener) mqDark.addListener(onScheme);
    }
  } catch (e) {}

  function buildUI() {
    if (document.getElementById(HOST_ID)) return;
    var style = document.createElement('style');
    style.id = 'cwb-style';
    style.textContent = CSS;
    (document.head || document.documentElement).appendChild(style);
    window.__cwbPanelOwner = true;

    var host = document.createElement('div');
    host.id = HOST_ID;
    var RATES = [1, 1.25, 1.5, 2, 2.5, 3, 4, 6, 8, 12, 16];
    function rateOptions() {
      var cur = CFG.videoRate;
      var has = RATES.indexOf(cur) >= 0;
      var list = has ? RATES : RATES.concat([cur]).sort(function (a, b) { return a - b; });
      return list.map(function (r) {
        return '<option value="' + r + '"' + (Math.abs(r - cur) < 0.001 ? ' selected' : '') + '>' + r + 'x</option>';
      }).join('');
    }

    host.innerHTML = [
      '<div id="cwb-auto-panel">',
      '  <div id="cwb-auto-head">',
      '    <span class="dot"></span><b>课程助手</b><span class="cwb-chip" id="cwb-hd-chip">就绪</span><span class="cwb-pf">' + escapeHtml(AD.name) + '</span>',
      '    <span class="sp"></span>',
      '    <button id="cwb-pause" class="cwb-pp" title="暂停全部自动化">' + PAUSE_SVG + '</button>',
      '    <button id="cwb-auto-set" title="设置">⚙</button>',
      '    <button id="cwb-auto-wide" title="加宽 / 标准宽度">⤢</button>',
      '    <button id="cwb-auto-min" title="折叠">–</button>',
      '  </div>',
      '  <div id="cwb-prog">',
      '    <div class="cwb-prog-top"><b id="cwb-prog-pct">0%</b><span id="cwb-prog-txt">尚未扫描</span></div>',
      '    <div class="cwb-prog-bar"><i id="cwb-prog-fill"></i></div>',
      '    <div class="cwb-prog-sub"><span id="cwb-prog-ch">章节 –</span><span id="cwb-prog-vid">视频 –</span><span id="cwb-prog-q">答题 –</span></div>',
      '  </div>',
      '  <div id="cwb-auto-body">',
      '    <div class="cwb-shell">',
      '      <nav class="cwb-nav">',
      '        <button class="cwb-tab" data-pane="course" title="课程与章节（快捷键 1）"><i><svg viewBox="0 0 24 24" aria-hidden="true"><path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"/><path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"/></svg></i><b>课程</b><em class="cwb-badge hide"></em></button>',
      '        <button class="cwb-tab" data-pane="video" title="视频（快捷键 2）"><i><svg viewBox="0 0 24 24" aria-hidden="true"><circle cx="12" cy="12" r="10"/><polygon points="10 8 16 12 10 16 10 8"/></svg></i><b>视频</b><em class="cwb-badge hide"></em></button>',
      '        <button class="cwb-tab" data-pane="quiz" title="作业与考试（快捷键 3）"><i><svg viewBox="0 0 24 24" aria-hidden="true"><path d="M12 20h9"/><path d="M16.5 3.5a2.12 2.12 0 0 1 3 3L7 19l-4 1 1-4z"/></svg></i><b>作业</b><em class="cwb-badge hide"></em></button>',
      '        <button class="cwb-tab" data-pane="mat" title="资料与题库（快捷键 4）"><i><svg viewBox="0 0 24 24" aria-hidden="true"><rect x="2" y="3" width="20" height="5" rx="1"/><path d="M4 8v11a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8"/><path d="M10 12h4"/></svg></i><b>资料</b><em class="cwb-badge hide"></em></button>',
      '        <button class="cwb-tab" data-pane="risk" title="风控守则（快捷键 5）"><i><svg viewBox="0 0 24 24" aria-hidden="true"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/><path d="M9 12l2 2 4-4"/></svg></i><b>风控</b><em class="cwb-badge hide"></em></button>',
      '        <button class="cwb-tab" data-pane="auto" title="自动巡航（快捷键 6）"><i><svg viewBox="0 0 24 24" aria-hidden="true"><circle cx="12" cy="12" r="9"/><polygon points="15.5 8.5 13 13 8.5 15.5 11 11 15.5 8.5"/></svg></i><b>巡航</b><em class="cwb-badge hide"></em></button>',
      '        <button class="cwb-tab" data-pane="set" title="设置（快捷键 7）"><i><svg viewBox="0 0 24 24" aria-hidden="true"><path d="M4 21v-7M4 10V3M12 21v-9M12 8V3M20 21v-5M20 12V3"/><path d="M1 14h6M9 8h6M17 16h6"/></svg></i><b>设置</b><em class="cwb-badge hide"></em></button>',
      '      </nav>',
      '      <div class="cwb-panes">',
      '        <section class="cwb-pane" data-pane="course">',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">当前课程</div>',
      '            <div id="cwb-course-box" class="cwb-course"></div>',
      '            <div class="cwb-row"><label>跳过已完成章节</label><input type="checkbox" id="cwb-ch-skip" ' + (CFG.chapterSkip ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>学完自动进队列下一门<small>延迟 10 秒跳转</small></label><input type="checkbox" id="cwb-course-next" ' + (CFG.courseAutoNext ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>跨域帧协同<small>目录/视频在别的域名 iframe 时用</small></label><input type="checkbox" id="cwb-cross-frame" ' + (CFG.crossFrame ? 'checked' : '') + '></div>',
      '          </div>',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">操作</div>',
      '            <button class="cwb-btn" id="cwb-ch-scan">扫描章节</button>',
      '            <button class="cwb-btn" id="cwb-ch-next">跳到下一个未完成</button>',
      '            <button class="cwb-btn" id="cwb-frame-scan">重新握手跨域帧</button>',
      '            <button class="cwb-btn" id="cwb-q-add">把当前课程加入队列</button>',
      '            <div class="cwb-sec">课程队列</div>',
      '            <div id="cwb-queue-box" class="cwb-queue"></div>',
      '          </div>',
      '        </section>',
      '        <section class="cwb-pane" data-pane="video">',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">播放</div>',
      '            <div class="cwb-row"><label>自动播放<small>静音 ' + (CFG.videoMute ? '开' : '关') + ' · 倍速即时生效</small></label><select class="cwb-sel" id="cwb-rate-sel">' + rateOptions() + '</select><input type="checkbox" id="cwb-v-auto" ' + (CFG.videoAutoPlay ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>结束后自动下一节</label><input type="checkbox" id="cwb-v-next" ' + (CFG.videoNext ? 'checked' : '') + '></div>',
      '            <button class="cwb-btn" id="cwb-v-now">立即接管当前视频</button>',
      '          </div>',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">增强</div>',
      '            <div class="cwb-row"><label>解除复制 / 粘贴限制</label><input type="checkbox" id="cwb-unlock" ' + (CFG.unlockPaste ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>验证码 / 登录失效守卫<small>命中自动暂停</small></label><input type="checkbox" id="cwb-guard" ' + (CFG.guardOn ? 'checked' : '') + '></div>',
      '          </div>',
      '        </section>',
      '        <section class="cwb-pane" data-pane="quiz">',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">题目</div>',
      '            <div id="cwb-q-meta" class="cwb-q-meta">通道 – 可用 · 题库 – 条</div>',
      '            <div id="cwb-q-list" class="cwb-q-list"><div class="cwb-empty">正在扫描题目…</div></div>',
      '          </div>',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">作答设置</div>',
      '            <div class="cwb-row"><label>进页面自动读题作答<small>填好不提交</small></label><input type="checkbox" id="cwb-q-auto" ' + (CFG.quizAuto ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>作答后自动提交<small>谨慎开启</small></label><input type="checkbox" id="cwb-q-sub" ' + (CFG.quizAutoSubmit ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>考试模式<small>未答统计 · 自动下一题</small></label><input type="checkbox" id="cwb-exam" ' + (CFG.examMode ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>作答目标<small>够分就停手，省 token</small></label><select class="cwb-sel cwb-sel-wide" id="cwb-q-goal">'
        + [['pass', '及格优先（按题型分预算）'], ['full', '冲满分（每题打满票）']].map(function (x) {
          return '<option value="' + x[0] + '"' + ((CFG.goalMode || 'pass') === x[0] ? ' selected' : '') + '>' + x[1] + '</option>';
        }).join('') + '</select></div>',
      '            <div class="cwb-row"><label>目标分<small>及格优先时的过线分</small></label><input type="number" min="60" max="100" step="5" class="cwb-sel" id="cwb-q-goalscore" value="' + (Number(CFG.goalScore) || 70) + '"></div>',
      '            <div class="cwb-row"><label>全卷一致性校验<small>抓跨题自相矛盾，1 次请求</small></label><input type="checkbox" id="cwb-q-xcheck" ' + (CFG.crossCheck ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>答题精度<small>full 模式下的票数</small></label><select class="cwb-sel cwb-sel-wide" id="cwb-q-mode">'
        + [['fast', '快速 1 次'], ['balanced', '均衡 3 次'], ['strict', '稳妥 5 次']].map(function (x) {
          return '<option value="' + x[0] + '"' + ((CFG.answerMode || 'balanced') === x[0] ? ' selected' : '') + '>' + x[1] + '</option>';
        }).join('') + '</select></div>',
      '            <div class="cwb-row"><label>选项乱序投票<small>抵消位置偏差</small></label><input type="checkbox" id="cwb-q-shuffle" ' + (CFG.voteShuffle ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>多通道交叉验证<small>票分散到不同家</small></label><input type="checkbox" id="cwb-q-cross" ' + (CFG.crossModel ? 'checked' : '') + '></div>',
      '            <button class="cwb-btn primary" id="cwb-q-run">读题并作答</button>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn" id="cwb-q-retry">重试待人工</button>',
      '              <button class="cwb-btn" id="cwb-exam-check">检查未答</button>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn" id="cwb-check">一键体检</button>',
      '              <button class="cwb-btn" id="cwb-q-acc">准确率自检</button>',
      '            </div>',
      '            <button class="cwb-btn danger" id="cwb-q-submit">提交当前页答案</button>',
      '          </div>',
      '        </section>',
      '        <section class="cwb-pane" data-pane="mat">',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">本页资料</div>',
      '            <div id="cwb-mat-box" class="cwb-queue"><div class="cwb-empty">点下面「扫描」看本页能下什么</div></div>',
      '          </div>',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">下载 / 题库</div>',
      '            <button class="cwb-btn" id="cwb-mat-scan">扫描课件资料</button>',
      '            <button class="cwb-btn" id="cwb-mat-zip">打包下载全部资料</button>',
      '            <button class="cwb-btn" id="cwb-bank-json">导出题库（<span id="cwb-bank-n">0</span> 条）</button>',
      '            <button class="cwb-btn" id="cwb-bank-in">导入题库 JSON</button>',
      '            <input type="file" id="cwb-bank-file" accept=".json,application/json" style="display:none">',
      '          </div>',
      '        </section>',
      '        <section class="cwb-pane" data-pane="risk">',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">风险评分<small>宁可慢，别封号</small></div>',
      '            <div class="cwb-risk-top">',
      '              <div class="cwb-risk-num low" id="cwb-risk-num">0</div>',
      '              <div class="cwb-risk-meta"><div class="cwb-risk-lv low" id="cwb-risk-lv">低 · 正常</div><div class="cwb-risk-cap">风险自评分（0-100，越高越危险）</div></div>',
      '            </div>',
      '            <div class="cwb-risk-bar"><div class="cwb-risk-fill low" id="cwb-risk-fill" style="width:2%"></div></div>',
      '            <div id="cwb-risk-list" class="cwb-risk-list"></div>',
      '          </div>',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">守则设置</div>',
      '            <div class="cwb-row"><label>风控守则<small>自动降速 / 强制休息 / 停巡航</small></label><input type="checkbox" id="cwb-rk-on" ' + (CFG.riskOn ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>拟人化操作<small>鼠标轨迹 · 随机离开 · 轻滚动</small></label><input type="checkbox" id="cwb-rk-human" ' + (CFG.riskHuman ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>作答节奏<small>每题间隔随机 · 连续答题后长停顿（秒答是最硬的机器特征）</small></label><input type="checkbox" id="cwb-rk-pace" ' + (CFG.riskPace ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>凌晨 2-6 点不跑<small>这个时段最容易被人工复核</small></label><input type="checkbox" id="cwb-rk-quiet" ' + (CFG.riskQuiet ? 'checked' : '') + '></div>',
      '            <div class="cwb-row"><label>风险高时自动降速<small>压回安全倍速</small></label><input type="checkbox" id="cwb-rk-slow" ' + (CFG.riskAutoSlow ? 'checked' : '') + '></div>',
      '            <div class="cwb-btns">',
      '              <div class="cwb-row" style="flex:1"><label>每题间隔<small>最短 / 最长 秒</small></label><input class="cwb-in cwb-num" id="cwb-rk-pacemin" type="number" min="0" max="120" style="margin-bottom:3px"><input class="cwb-in cwb-num" id="cwb-rk-pacemax" type="number" min="1" max="300"></div>',
      '              <div class="cwb-row" style="flex:1"><label>连续题数<small>到量长停顿</small></label><input class="cwb-in cwb-num" id="cwb-rk-burst" type="number" min="3" max="60"></div>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <div class="cwb-row" style="flex:1"><label>今日预算<small>分钟</small></label><input class="cwb-in cwb-num" id="cwb-rk-budget" type="number" min="0" max="1440"></div>',
      '              <div class="cwb-row" style="flex:1"><label>连续上限<small>分钟</small></label><input class="cwb-in cwb-num" id="cwb-rk-sess" type="number" min="0" max="300"></div>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <div class="cwb-row" style="flex:1"><label>每次休息<small>分钟</small></label><input class="cwb-in cwb-num" id="cwb-rk-rest" type="number" min="1" max="120"></div>',
      '              <div class="cwb-row" style="flex:1"><label>倍速上限<small>超过压回</small></label><input class="cwb-in cwb-num" id="cwb-rk-cap" type="number" step="0.25" min="1" max="16"></div>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn" id="cwb-rk-audit">环境体检</button>',
      '              <button class="cwb-btn" id="cwb-rk-restnow">休息 15 分钟</button>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn" id="cwb-rk-reset">重置今日时长</button>',
      '              <button class="cwb-btn danger" id="cwb-rk-clear">清除平台信号</button>',
      '            </div>',
      '            <div class="cwb-note">评分只看本机能看到的信号（倍速、时长、动作规律、时段、多标签、页面提示）。平台还会看心跳时序、参数签名、TLS/指纹，以及事后离线审计——脚本无法保证不被识别，只能把明显的机器特征压下去。</div>',
      '          </div>',
      '        </section>',
      '        <section class="cwb-pane" data-pane="auto">',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">巡航设置<small>本页干完就自己翻到下一个任务</small></div>',
      '            <div id="cwb-ap-stat" class="cwb-ap-stat">未开启</div>',
      '            <div class="cwb-row"><label>本页空闲多久换页<small>视频/答题还在跑就不会走</small></label><select class="cwb-sel" id="cwb-ap-idle">',
      '              <option value="5000">5 秒</option><option value="9000">9 秒</option><option value="15000">15 秒</option><option value="30000">30 秒</option>',
      '            </select></div>',
      '            <div class="cwb-btns">',
      '              <div class="cwb-row" style="flex:1"><label>单次最多翻页<small>防跑飞</small></label><input class="cwb-in cwb-num" id="cwb-ap-max" type="number" min="1" max="300"></div>',
      '              <div class="cwb-row" style="flex:1"><label>答完自动提交<small>默认关</small></label><input type="checkbox" id="cwb-ap-sub" ' + (CFG.autoSubmitOnCruise ? 'checked' : '') + '></div>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn" id="cwb-ap-plan">扫描任务</button>',
      '              <button class="cwb-btn primary" id="cwb-ap-toggle">开始巡航</button>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn" id="cwb-ap-home">把本页设为起点</button>',
      '              <button class="cwb-btn danger" id="cwb-ap-clear">清空计划</button>',
      '            </div>',
      '            <div class="cwb-note">巡航只跳同源页面上的作业 / 考试 / 未完成章节；遇到验证码或掉登录会立刻停。</div>',
      '          </div>',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">任务计划</div>',
      '            <div id="cwb-ap-list" class="cwb-queue"></div>',
      '          </div>',
      '        </section>',
      '        <section class="cwb-pane" data-pane="set">',
      '          <div class="cwb-col" id="cwb-set-box">',
      '            <div class="cwb-sec">模型通道<small>按顺序自动切换</small></div>',
      '            <div class="cwb-note" id="cwb-keynote"></div>',
      '            <div class="cwb-row"><label>失败自动换下一家</label><input type="checkbox" id="cwb-s-fallback"></div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn primary" id="cwb-pool-free">导入免费通道</button>',
      '              <button class="cwb-btn" id="cwb-pool-probe">自动探测模型</button>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn" id="cwb-pool-add">+ 自定义通道</button>',
      '              <button class="cwb-btn" id="cwb-pool-import">批量粘贴导入</button>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn" id="cwb-pool-nokey">测试免 Key 通道</button>',
      '            </div>',
      '            <textarea class="cwb-in cwb-import" id="cwb-import-txt" rows="2" placeholder="每行一个通道：名称|BaseURL|Key|模型ID&#10;只填 BaseURL 也行，导入后点「自动探测模型 ID」"></textarea>',
      '            <div id="cwb-pool" class="cwb-poollist"></div>',
      '          </div>',
      '          <div class="cwb-col">',
      '            <div class="cwb-sec">全局设置</div>',
      '            <div class="cwb-row"><label>界面主题<small>跟随系统 / 强制浅色 / 强制深色</small></label><select class="cwb-sel cwb-sel-wide" id="cwb-s-theme">'
        + [['auto', '跟随系统'], ['light', '浅色'], ['dark', '深色']].map(function (x) {
          return '<option value="' + x[0] + '"' + ((CFG.theme || 'auto') === x[0] ? ' selected' : '') + '>' + x[1] + '</option>';
        }).join('') + '</select></div>',
      '            <div class="cwb-row"><label>倍速<small>0.5 - 16</small></label><input class="cwb-in cwb-num" id="cwb-s-rate" type="number" step="0.25" min="0.5" max="16"></div>',
      '            <div class="f"><span>系统提示词</span><textarea class="cwb-in" id="cwb-s-prompt" rows="7"></textarea></div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn primary" id="cwb-s-save">保存</button>',
      '              <button class="cwb-btn" id="cwb-s-test">测试全部通道</button>',
      '            </div>',
      '            <div class="cwb-btns">',
      '              <button class="cwb-btn" id="cwb-s-diag">诊断请求</button>',
      '              <button class="cwb-btn" id="cwb-s-cache">清空缓存（<span id="cwb-cache-n">0</span>）</button>',
      '            </div>',
      '          </div>',
      '        </section>',
      '      </div>',
      '    </div>',
      '    <div class="cwb-log-grip" id="cwb-log-grip" title="拖动调整日志高度"></div>',
      '    <div class="cwb-sec cwb-log-head">日志<span class="sp"></span>'
      + '<button class="cwb-mini" id="cwb-log-filt" title="只看问题日志">仅问题</button>'
      + '<button class="cwb-mini" id="cwb-log-fold">收起</button>'
      + '<button class="cwb-mini" id="cwb-log-copy">复制</button>'
      + '<button class="cwb-mini" id="cwb-log-clear">清空</button></div>',
      '    <div id="cwb-auto-log"></div>',
      '  </div>',
      '</div>'
    ].join('');
    document.body.appendChild(host);
    applyTheme();

    var $ = function (id) { return document.getElementById(id); };
    var body = $('cwb-auto-body');

    // ---- 侧栏切换 ----
    var tabs = host.querySelectorAll('.cwb-tab');
    var panes = host.querySelectorAll('.cwb-pane');

    function showPane(name) {
      var hit = false;
      Array.prototype.forEach.call(panes, function (p) {
        if (p.dataset.pane === name) hit = true;
      });
      if (!hit) name = 'course';
      Array.prototype.forEach.call(tabs, function (t) {
        t.classList.toggle('on', t.dataset.pane === name);
      });
      Array.prototype.forEach.call(panes, function (p) {
        p.classList.toggle('on', p.dataset.pane === name);
      });
      CFG.pane = name;
      saveCfgSoon();
      if (name === 'set') {
        renderPool();
        var fbEl = $('cwb-s-fallback'); if (fbEl) fbEl.checked = !!CFG.autoFallback;
        var cnEl = $('cwb-cache-n'); if (cnEl) cnEl.textContent = answerCache.size();
        // 直接点侧栏「设置」也要把值填上，不能只有点齿轮才填
        var srEl = $('cwb-s-rate'); if (srEl) srEl.value = CFG.videoRate;
        var spEl = $('cwb-s-prompt'); if (spEl) spEl.value = CFG.promptTpl;
        var thEl = $('cwb-s-theme'); if (thEl) thEl.value = CFG.theme || 'auto';
      }
      if (name === 'quiz') { try { renderQuizList(true); } catch (e) {} }
      if (name === 'auto') { try { renderAuto(); } catch (e) {} }
      if (name === 'risk') {
        try {
          var e1 = $('cwb-rk-on'); if (e1) e1.checked = !!CFG.riskOn;
          var e2 = $('cwb-rk-human'); if (e2) e2.checked = !!CFG.riskHuman;
          var e3 = $('cwb-rk-quiet'); if (e3) e3.checked = !!CFG.riskQuiet;
          var e4 = $('cwb-rk-slow'); if (e4) e4.checked = !!CFG.riskAutoSlow;
          var e5 = $('cwb-rk-budget'); if (e5) e5.value = String(CFG.riskBudget);
          var e6 = $('cwb-rk-sess'); if (e6) e6.value = String(CFG.riskSession);
          var e7 = $('cwb-rk-rest'); if (e7) e7.value = String(CFG.riskRest);
          var e8 = $('cwb-rk-cap'); if (e8) e8.value = String(CFG.riskRateCap);
          var e9 = $('cwb-rk-pace'); if (e9) e9.checked = CFG.riskPace !== false;
          var e10 = $('cwb-rk-pacemin'); if (e10) e10.value = String(CFG.riskPaceMin);
          var e11 = $('cwb-rk-pacemax'); if (e11) e11.value = String(CFG.riskPaceMax);
          var e12 = $('cwb-rk-burst'); if (e12) e12.value = String(CFG.riskQuizBurst);
          renderRisk(true);
        } catch (e) {}
      }
      renderProgress();
    }

    Array.prototype.forEach.call(tabs, function (t) {
      t.onclick = function () { showPane(t.dataset.pane); };
    });
    showPane(CFG.pane);

    // ---- 菜单徽标：把「有多少活没干」直接顶在图标上 ----
    function setBadge(pane, text, cls) {
      var el = host.querySelector('.cwb-tab[data-pane="' + pane + '"] em.cwb-badge');
      if (!el) return;
      // 值没变就别写 DOM：写 textContent/className 会触发样式重算，
      // 而 renderBadges 每 1.5 秒跑一次、4 个徽标全量写，等于每 1.5 秒白重排一次顶栏。
      var want = text ? String(text) : '';
      var wantCls = 'cwb-badge' + (text && cls ? ' ' + cls : '') + (text ? '' : ' hide');
      if (el.__cwbT === want && el.__cwbC === wantCls) return;
      el.__cwbT = want;
      el.__cwbC = wantCls;
      if (!want) { el.className = wantCls; return; }
      el.textContent = want;
      el.className = wantCls;
    }

    var badgeAt = 0;
    function renderBadges(force) {
      var now = Date.now();
      if (!force && now - badgeAt < 1500) return;
      badgeAt = now;
      // 作业：还没答的题
      var left = 0;
      try {
        var qs = collectQuestions();
        left = qs.filter(function (b) { return !quizState.done[questionKey(b)]; }).length;
      } catch (e) { left = 0; }
      setBadge('quiz', left > 99 ? '99+' : (left || ''), '');
      // 风控：分数（低于 35 不打扰）
      var sc = 0;
      try { sc = riskScore(); } catch (e) { sc = 0; }
      setBadge('risk', sc >= 35 ? String(sc) : '', sc >= 65 ? 'bad' : 'warn');
      // 巡航：剩余任务数
      var st = null;
      try { st = autoStats(); } catch (e) { st = null; }
      setBadge('auto', (st && st.total) ? String(Math.max(0, st.total - st.done)) : '', '');
      // 视频：接管中给个点
      setBadge('video', (videoState.el && !videoState.el.paused) ? '▶' : '', '');
      renderChip();
    }
    uiHooks.badges = renderBadges;

    // ---- 顶栏状态胶囊：一眼看到「能不能干活」 ----
    function renderChip() {
      var el = $('cwb-hd-chip');
      if (!el) return;
      if (isPaused()) { el.textContent = '已暂停'; el.className = 'cwb-chip bad'; return; }
      var np = 0, ready = 0;
      try {
        np = usableProviders().length;
        ready = usableProviders().filter(function (p) { return coolLeft(p) === 0; }).length;
      } catch (e) {}
      var sc = 0;
      try { sc = riskScore(); } catch (e) {}
      if (!np) { el.textContent = '无通道'; el.className = 'cwb-chip bad'; return; }
      if (!ready) { el.textContent = '冷却中'; el.className = 'cwb-chip warn'; return; }
      el.textContent = (sc >= 65 ? '风控偏高' : '就绪') + ' · 通道 ' + ready + '/' + np;
      el.className = 'cwb-chip ' + (sc >= 65 ? 'bad' : sc >= 35 ? 'warn' : 'ok');
    }
    window.__cwbChip = renderChip;
    renderChip();
    // ---- 日志：只看问题 / 拖拽调高 ----
    var fbtn = $('cwb-log-filt');
    if (fbtn) {
      fbtn.onclick = function () {
        logFilter = (logFilter === 'issue') ? 'all' : 'issue';
        fbtn.classList.toggle('on', logFilter === 'issue');
        fbtn.textContent = logFilter === 'issue' ? '全部' : '仅问题';
        logRaf = 0;
        renderLog();
      };
    }

    var grip = $('cwb-log-grip');
    var logBox = $('cwb-auto-log');
    if (grip && logBox) {
      if (CFG.logH) { logBox.style.maxHeight = CFG.logH + 'px'; }
      grip.addEventListener('mousedown', function (e) {
        e.preventDefault();
        var startY = e.clientY;
        var startH = logBox.getBoundingClientRect().height;
        var move = function (ev) {
          var h = Math.max(40, Math.min(520, startH - (ev.clientY - startY)));
          logBox.style.maxHeight = h + 'px';
          logBox.style.height = h + 'px';
        };
        var up = function () {
          document.removeEventListener('mousemove', move);
          document.removeEventListener('mouseup', up);
          CFG.logH = Math.round(logBox.getBoundingClientRect().height);
          saveCfgSoon();
        };
        document.addEventListener('mousemove', move);
        document.addEventListener('mouseup', up);
      });
    }

    // ---- 快捷键 1-7 切页：只在面板获得过焦点时生效，不抢页面的数字键 ----
    var panelHot = false;
    var PANE_KEYS = ['course', 'video', 'quiz', 'mat', 'risk', 'auto', 'set'];
    host.addEventListener('mousedown', function () { panelHot = true; });
    document.addEventListener('mousedown', function (e) {
      if (!host.contains(e.target)) panelHot = false;
    }, true);
    document.addEventListener('keydown', function (e) {
      if (!panelHot || e.altKey || e.ctrlKey || e.metaKey || e.shiftKey) return;
      var t = e.target;
      if (t && (/^(INPUT|TEXTAREA|SELECT)$/.test(t.tagName) || t.isContentEditable)) return;
      var i = parseInt(e.key, 10);
      if (!(i >= 1 && i <= PANE_KEYS.length)) return;
      showPane(PANE_KEYS[i - 1]);
      e.preventDefault();
    });

    // Key 存在哪里，说清楚
    var kn = $('cwb-keynote');
    if (kn) {
      kn.textContent = hasGM
        ? 'Key 存在油猴隔离存储，页面脚本读不到；通道按顺序自动降级。'
        : '未检测到油猴存储：Key 落在页面 localStorage，同源脚本可读，建议用 Tampermonkey。';
      if (!hasGM) kn.classList.add('warn');
    }

    if (CFG.panelCollapsed) body.classList.add('collapsed');

    var panelEl = $('cwb-auto-panel');
    if (panelEl && CFG.uiWide) panelEl.classList.add('wide');
    var wideBtn = $('cwb-auto-wide');
    if (wideBtn) wideBtn.onclick = function () {
      CFG.uiWide = !CFG.uiWide;
      if (panelEl) panelEl.classList.toggle('wide', !!CFG.uiWide);
      saveCfg();
    };

    $('cwb-auto-min').onclick = function () {
      body.classList.toggle('collapsed');
      CFG.panelCollapsed = body.classList.contains('collapsed');
      saveCfg();
    };

    // ---- 总闸 ----

    function renderPauseBtn() {
      var b = $('cwb-pause');
      if (!b) return;
      b.classList.toggle('on', isPaused());
      b.innerHTML = isPaused() ? PLAY_SVG : PAUSE_SVG;
      b.title = isPaused() ? '继续全部自动化' : '暂停全部自动化';
      var dot = host.querySelector('#cwb-auto-head .dot');
      if (dot) dot.style.background = isPaused() ? '#e5484d' : '#2ea043';
    }

    $('cwb-pause').onclick = function () {
      CFG.paused = !CFG.paused;
      saveCfg();
      renderPauseBtn();
      try { renderChip(); } catch (e) {}
      // 同步给子帧，否则它们还在闷头干活
      broadcastCmd('pause', { value: CFG.paused });
      if (isPaused()) {
        // 真暂停：光停自动化不够，正在播的视频也得停，否则一晚上照样在放
        var v0 = videoState.el || findVideo();
        if (v0) {
          try { v0.pause(); } catch (e) {}
          unlockPlaybackRate(v0);   // 把倍速控制权还给播放器，用户能自己拖
        }
        log('已暂停：视频、答题、跳章节全部停止', 'warn');
      } else {
        log('已继续', 'ok');
        if (videoState.el) applyVideo(videoState.el);
      }
    };
    renderPauseBtn();

    // ---- 日志操作 ----

    $('cwb-log-clear').onclick = function () {
      logs.length = 0;
      renderLog();
    };

    $('cwb-log-fold').onclick = function () {
      var box = $('cwb-auto-log');
      var folded = box.style.display !== 'none';
      box.style.display = folded ? 'none' : '';
      this.textContent = folded ? '展开' : '收起';
    };

    $('cwb-log-copy').onclick = function () {
      var txt = logs.map(function (l) { return l.t + ' ' + l.m; }).join('\n');
      var done = function () { log('日志已复制', 'ok'); };
      try {
        if (navigator.clipboard && navigator.clipboard.writeText) {
          navigator.clipboard.writeText(txt).then(done, function () { fallbackCopy(txt, done); });
        } else fallbackCopy(txt, done);
      } catch (e) { fallbackCopy(txt, done); }
    };

    function fallbackCopy(txt, cb) {
      var ta = document.createElement('textarea');
      ta.value = txt;
      ta.style.cssText = 'position:fixed;left:-9999px;top:0';
      document.body.appendChild(ta);
      ta.select();
      try { document.execCommand('copy'); cb(); } catch (e) { log('复制失败，手动选中日志区复制', 'warn'); }
      document.body.removeChild(ta);
    }

    $('cwb-auto-set').onclick = function () {
      showPane('set');
      $('cwb-s-rate').value = CFG.videoRate;
      $('cwb-s-prompt').value = CFG.promptTpl;
      $('cwb-s-fallback').checked = !!CFG.autoFallback;
      var th = $('cwb-s-theme'); if (th) th.value = CFG.theme || 'auto';
      var cn = $('cwb-cache-n'); if (cn) cn.textContent = answerCache.size();
      renderPool();
    };

    // 主题即时生效（下拉就切，不必点保存）
    var themeSel = $('cwb-s-theme');
    if (themeSel) {
      themeSel.onchange = function () {
        CFG.theme = this.value || 'auto';
        applyTheme();
        saveCfgSoon();
        log('界面主题：' + (CFG.theme === 'auto' ? '跟随系统' : CFG.theme === 'dark' ? '深色' : '浅色'), 'ok');
      };
    }

    // ---- 通道池渲染 ----

    function isNoKey(p) {
      var ps = presetById(p.id);
      return !!(p.noKey || (ps && ps.noKey));
    }

    function provStatus(p) {
      var left = coolLeft(p);
      if (left > 0) return { t: '冷却 ' + left + 's', c: 'warn' };
      if (!p.enabled) return { t: '已停用', c: '' };
      if (!p.base) return { t: '待填地址', c: 'miss' };
      if (isNoKey(p)) {
        var s0 = provState[p.id] || {};
        return { t: s0.ok ? '免 Key ·' + s0.ok : '免 Key', c: 'ok' };
      }
      if (!p.key && p.id !== 'ollama') return { t: '缺 Key', c: 'miss' };
      var st = provState[p.id] || {};
      // 成功次数放 title 里，徽章上只留状态词，否则「就绪 ·12」看不出 12 是什么
      return { t: '就绪', c: 'ok', tip: st.ok ? ('已成功调用 ' + st.ok + ' 次') : '' };
    }

    function renderPool() {
      var box = $('cwb-pool');
      if (!box) return;
      box.innerHTML = '';
      (CFG.pool || []).forEach(function (p, i) {
        var ps = presetById(p.id);
        var st = provStatus(p);
        var el = document.createElement('div');
        el.className = 'cwb-prov' + (p.enabled ? '' : ' off');
        el.dataset.i = String(i);
        el.innerHTML =
          '<div class="cwb-prov-h">' +
            '<input type="checkbox" data-f="enabled" ' + (p.enabled ? 'checked' : '') + '>' +
            '<b>' + escapeHtml(p.name || '未命名') + '</b>' +
            '<span class="p-state ' + st.c + '"' + (st.tip ? ' title="' + escapeHtml(st.tip) + '"' : '') + '>' + st.t + '</span>' +
            '<button class="p-x" title="删除">×</button>' +
          '</div>' +
          '<div class="cwb-prov-b">' +
            '<input class="cwb-in" data-f="base" placeholder="' +
              (p.base ? 'Base URL' : 'Base URL（必填，如 https://xxx/v1）') + '" value="' + escapeHtml(p.base || '') + '">' +
            '<input class="cwb-in" data-f="key" type="password" placeholder="' +
              (isNoKey(p) ? 'API Key（免 Key，可留空）' : 'API Key') + '" value="' + escapeHtml(p.key || '') + '">' +
            '<input class="cwb-in" data-f="model" placeholder="模型 ID" value="' + escapeHtml(p.model || '') + '">' +
            (ps ? '<div class="p-free">' + escapeHtml(ps.free) +
              (/^https?:\/\//.test(ps.url || '')
                ? ' · <a href="' + escapeHtml(ps.url) + '" target="_blank" rel="noopener noreferrer">拿 Key</a>'
                : '') + '</div>'
              : '<div class="p-free">自定义通道，填 OpenAI 兼容地址</div>') +
          '</div>';
        box.appendChild(el);
      });
    }

    // 只刷状态徽章，避免打字时被重建打断
    function refreshPoolStatus() {
      var box = $('cwb-pool');
      if (!box) return;
      Array.prototype.forEach.call(box.children, function (el) {
        var i = parseInt(el.dataset.i, 10);
        var p = CFG.pool[i];
        if (!p) return;
        var badge = el.querySelector('.p-state');
        if (!badge) return;
        var st = provStatus(p);
        badge.className = 'p-state ' + st.c;
        badge.textContent = st.t;
        if (st.tip) badge.title = st.tip; else badge.removeAttribute('title');
        el.classList.toggle('off', !p.enabled);
      });
    }
    window.__cwbRefreshPool = refreshPoolStatus;

    $('cwb-pool').addEventListener('input', function (e) {
      var t = e.target;
      var f = t.dataset && t.dataset.f;
      if (!f) return;
      var el = t.closest('.cwb-prov');
      var i = parseInt(el.dataset.i, 10);
      if (!CFG.pool[i]) return;
      CFG.pool[i][f] = (f === 'enabled') ? t.checked : t.value.trim();
      if (f === 'enabled') el.classList.toggle('off', !t.checked);
      saveCfgSoon();
      refreshPoolStatus();
    });
    $('cwb-pool').addEventListener('change', function (e) {
      if (e.target.dataset && e.target.dataset.f === 'enabled') {
        var el = e.target.closest('.cwb-prov');
        var i = parseInt(el.dataset.i, 10);
        if (CFG.pool[i]) { CFG.pool[i].enabled = e.target.checked; saveCfg(); refreshPoolStatus(); }
      }
      // 刚填完 Key / 模型，本页要是有题就立刻答，不用等刷新
      kickQuiz(1200, 'cfg');
    });

    $('cwb-pool').addEventListener('click', function (e) {
      var x = e.target.closest('.p-x');
      if (x) {
        var el = x.closest('.cwb-prov');
        var i = parseInt(el.dataset.i, 10);
        CFG.pool.splice(i, 1);
        saveCfg(); renderPool();
        return;
      }
      if (e.target.matches('input[type="checkbox"]')) return;
      var head = e.target.closest('.cwb-prov-h');
      if (head) head.parentElement.classList.toggle('open');
    });

    $('cwb-pool-free').onclick = function () {
      var have = {};
      CFG.pool.forEach(function (p) { if (p && p.id) have[p.id] = true; });
      var added = 0;
      PRESETS.forEach(function (ps) {
        if (have[ps.id]) return;
        CFG.pool.push({
          id: ps.id, name: ps.name, base: ps.base, key: '', model: ps.model,
          noKey: !!ps.noKey, needBase: !!ps.needBase,
          modelsBase: ps.modelsBase || null, enabled: true
        });
        added++;
      });
      // 免 Key 的排最前面，没 Key 时先拿它顶
      CFG.pool.sort(function (a, b) {
        var na = isNoKey(a) ? 0 : 1, nb = isNoKey(b) ? 0 : 1;
        return na - nb;
      });
      saveCfg(); renderPool();
      log(added
        ? '已导入 ' + added + ' 家：Pollinations 免 Key 可直接用，其余填 Key 后点「自动探测模型 ID」'
        : '通道已全部导入过了', added ? 'ok' : 'warn');
      kickQuiz(1500, 'import');
    };

    $('cwb-pool-probe').onclick = async function () {
      var btn = this;
      var list = (CFG.pool || []).filter(function (p) { return p && p.base; });
      if (!list.length) { log('先导入或添加通道', 'warn'); return; }
      btn.disabled = true;
      btn.textContent = '探测中 0/' + list.length;
      var n = 0;
      // 逐个探，实时刷新按钮文案，避免全静默
      for (var i = 0; i < list.length; i++) {
        var p = list[i];
        n++;
        btn.textContent = '探测中 ' + n + '/' + list.length + '：' + (p.name || '').slice(0, 8);
        try {
          var r = await probeModels(p);
          var best = pickBestModel(r.models) || r.models[0];
          if (r.base !== p.base) p.base = r.base;
          p.model = best;
          log('✓ ' + p.name + ' → ' + best + '（' + r.models.length + ' 个可选）', 'ok');
        } catch (e) {
          log('✗ ' + p.name + '：' + String(e.message).slice(0, 60), 'warn');
        }
      }
      saveCfg(); renderPool();
      btn.disabled = false;
      btn.textContent = '自动探测模型 ID';
      kickQuiz(1500, 'probe');
    };

    $('cwb-pool-nokey').onclick = async function () {
      var btn = this;
      var list = (CFG.pool || []).filter(function (p) { return p && p.enabled && p.base && isNoKey(p); });
      if (!list.length) {
        log('池里没有免 Key 通道。点「导入全部免费通道」，Pollinations 会排在最前面', 'warn');
        return;
      }
      btn.disabled = true;
      for (var i = 0; i < list.length; i++) {
        var p = list[i];
        btn.textContent = '测免 Key ' + (i + 1) + '/' + list.length;
        var t0 = Date.now();
        try {
          var r = await callOne(p, '只回复两个字：可用');
          delete cooldown[p.id];
          markOK(p);
          log('✓ ' + p.name + ' 免 Key 可用 · ' + (Date.now() - t0) + 'ms · 回「' + String(r).slice(0, 12) + '」', 'ok');
        } catch (e) {
          var k = classify(e.message);
          markFail(p, k);
          log('✗ ' + p.name + '（' + k + '）' + String(e.message).slice(0, 70), 'err');
          if (/FREE_LIMIT|45/.test(String(e.message))) log('该通道匿名限速 45 秒/次，等一会儿再测，或去注册个免费 Key 解限', 'warn');
        }
      }
      refreshPoolStatus();
      btn.disabled = false;
      btn.textContent = '测试免 Key 通道';
    };

    $('cwb-pool-import').onclick = function () {
      var box = $('cwb-import-txt');
      if (!box || !box.value.trim()) { log('先把通道信息粘到下面的框里', 'warn'); return; }
      var r = importBulk(box.value);
      box.value = '';
      renderPool();
      log('批量导入：新增 ' + r.added + ' 个，跳过 ' + r.skipped + ' 个', r.added ? 'ok' : 'warn');
      if (r.added) log('提示：没填模型 ID 的通道，点「自动探测模型 ID」自动补', '');
    };

    $('cwb-pool-add').onclick = function () {
      CFG.pool.push({ id: 'custom' + Date.now(), name: '自定义通道', base: '', key: '', model: '', enabled: true });
      saveCfg(); renderPool();
      var last = $('cwb-pool').lastElementChild;
      if (last) last.classList.add('open');
    };

    $('cwb-s-fallback').onchange = function () { CFG.autoFallback = this.checked; saveCfg(); };

    $('cwb-s-test').onclick = async function () {
      var btn = this;
      var list = enabledProviders();
      if (!list.length) { log('没有启用的通道', 'warn'); return; }
      btn.disabled = true;
      for (var i = 0; i < list.length; i++) {
        var p = list[i];
        btn.textContent = '测试 ' + (i + 1) + '/' + list.length + '：' + p.name;
        var t0 = Date.now();
        try {
          var r = await callOne(p, '只回复两个字：可用');
          var ms = Date.now() - t0;
          delete cooldown[p.id];
          markOK(p);
          log('✓ ' + p.name + ' ' + ms + 'ms · ' + String(r).slice(0, 20), 'ok');
        } catch (e) {
          var k = classify(e.message);
          markFail(p, k);
          log('✗ ' + p.name + '（' + k + '）' + String(e.message).slice(0, 50), 'err');
        }
      }
      refreshPoolStatus();
      btn.disabled = false;
      btn.textContent = '测试全部通道';
    };

    $('cwb-s-cache').onclick = function () {
      answerCache.clear();
      var cn = $('cwb-cache-n'); if (cn) cn.textContent = 0;
      log('答案缓存已清空', 'ok');
    };

    $('cwb-s-diag').onclick = function () { diagnose(); };

    $('cwb-s-save').onclick = function () {
      var r = parseFloat($('cwb-s-rate').value);
      if (r >= 0.5 && r <= 16) CFG.videoRate = r;
      CFG.promptTpl = $('cwb-s-prompt').value;
      saveCfg();
      log('设置已保存 · 通道 ' + enabledProviders().length + ' 个启用', 'ok');
      var rv = $('cwb-rate-v'); if (rv) rv.textContent = CFG.videoRate;
      var rs = $('cwb-rate-sel');
      if (rs) {
        if (!Array.prototype.some.call(rs.options, function (o) { return Math.abs(parseFloat(o.value) - CFG.videoRate) < 0.001; })) {
          rs.insertAdjacentHTML('beforeend', '<option value="' + CFG.videoRate + '" selected>' + CFG.videoRate + 'x</option>');
        }
        rs.value = String(CFG.videoRate);
      }
      if (videoState.el) applyVideo(videoState.el);
    };

    $('cwb-v-auto').onchange = function () { CFG.videoAutoPlay = this.checked; saveCfg(); if (videoState.el) applyVideo(videoState.el); };

    $('cwb-rate-sel').onchange = function () {
      var r = parseFloat(this.value);
      if (!(r >= 0.5 && r <= 16)) { this.value = String(CFG.videoRate); return; }
      CFG.videoRate = r;
      saveCfg();
      var rv = $('cwb-rate-v'); if (rv) rv.textContent = r;
      var sr = $('cwb-s-rate'); if (sr) sr.value = r;
      if (videoState.el) applyVideo(videoState.el);
      else log('倍速已设为 ' + r + 'x，接管视频后生效', 'ok');
    };

    // ---- 课程 / 章节 ----
    $('cwb-ch-skip').onchange = function () { CFG.chapterSkip = this.checked; saveCfg(); };
    $('cwb-course-next').onchange = function () { CFG.courseAutoNext = this.checked; saveCfg(); };
    $('cwb-cross-frame').onchange = function () {
      CFG.crossFrame = this.checked; saveCfg();
      log(CFG.crossFrame ? '跨域帧协同已开启（刷新页面生效）' : '跨域帧协同已关闭（刷新页面生效）', 'warn');
    };

    $('cwb-frame-scan').onclick = function () {
      bridgeBroadcast({ type: 'ping' });
      var n = 0; for (var k in FRAME.peers) n++;
      log(n ? ('已连接 ' + n + ' 个跨域帧') : '还没收到跨域帧应答，确认目录/视频确实在 iframe 里', n ? 'ok' : 'warn');
      adoptRemoteChapters();
      renderCourse();
    };

    $('cwb-ch-scan').onclick = function () {
      var items = scanChapters();
      if (!items.length) {
        log('没扫到章节列表：本页和子帧都没有目录', 'warn');
        bridgeBroadcast({ type: 'ping' });
        return;
      }
      var st = chapterStats();
      log('扫到 ' + st.total + ' 节，已完成 ' + st.done + ' 节' + (chapterTree.source === 'remote' ? '（来自跨域帧）' : ''), 'ok');
      items.slice(0, 6).forEach(function (x) {
        log((x.done ? '✓ ' : '· ') + x.title.slice(0, 40));
      });
      if (items.length > 6) log('… 其余 ' + (items.length - 6) + ' 节省略');
      recordProgress();
    };

    $('cwb-ch-next').onclick = function () { gotoNextUnfinished(); };

    $('cwb-q-add').onclick = function () { queueAddCurrent(); };

    $('cwb-queue-box').addEventListener('click', function (e) {
      var b = e.target.closest('.cwb-qx');
      if (!b) return;
      var i = parseInt(b.dataset.q, 10);
      CFG.queue.splice(i, 1);
      saveCfg(); renderQueue();
    });

    renderCourse();
    renderQueue();
    $('cwb-v-next').onchange = function () { CFG.videoNext = this.checked; saveCfg(); };
    $('cwb-q-auto').onchange = function () { CFG.quizAuto = this.checked; saveCfg(); };
    $('cwb-q-sub').onchange = function () { CFG.quizAutoSubmit = this.checked; saveCfg(); };
    $('cwb-q-goal').onchange = function () {
      CFG.goalMode = this.value; saveCfg();
      log(this.value === 'pass'
        ? '作答目标：及格优先 — 单选/判断 1 票、多选 2 票，够目标分就不再补票'
        : '作答目标：冲满分 — 每题按「答题精度」打满票，token 消耗最高', 'ok');
      kickQuiz();
    };
    $('cwb-q-goalscore').onchange = function () {
      var v = Math.max(60, Math.min(100, Number(this.value) || 70));
      this.value = v; CFG.goalScore = v; saveCfg();
      log('目标分：' + v + ' 分（及格优先模式下按它决定允许多少题失手）', 'ok');
    };
    $('cwb-q-xcheck').onchange = function () {
      CFG.crossCheck = this.checked; saveCfg();
      log(this.checked ? '已开启全卷一致性校验：答完一页后 1 次请求横向比对，抓跨题自相矛盾'
        : '已关闭全卷一致性校验', this.checked ? 'ok' : 'warn');
    };
    $('cwb-q-mode').onchange = function () {
      CFG.answerMode = this.value; saveCfg();
      log('答题精度：' + (this.value === 'fast' ? '每题只问 1 次（快，但正确率最低）'
        : this.value === 'strict' ? '每题 5 次采样投票（最稳，token 约 5 倍）'
          : '每题 3 次采样投票（推荐改回「及格优先」更省）'), 'ok');
      kickQuiz();
    };
    $('cwb-q-shuffle').onchange = function () {
      CFG.voteShuffle = this.checked; saveCfg();
      log(this.checked ? '已开启选项乱序投票：每次采样换选项顺序，抵消位置偏差' : '已关闭选项乱序（模型可能因选项位置而选错）',
        this.checked ? 'ok' : 'warn');
    };
    $('cwb-q-cross').onchange = function () {
      CFG.crossModel = this.checked; saveCfg();
      log(this.checked ? '已开启多通道交叉验证：不同采样尽量走不同家' : '只用第一个可用通道采样', this.checked ? 'ok' : 'warn');
    };
    $('cwb-q-acc').onclick = function () { accSelfTest(); };

    // ---- 增强模块 ----

    $('cwb-unlock').onchange = function () {
      CFG.unlockPaste = this.checked;
      saveCfg();
      if (this.checked) { unlockPaste(); log('已解除复制/粘贴/右键限制', 'ok'); }
      else log('已关闭解除限制（刷新页面彻底还原）', 'warn');
    };

    $('cwb-guard').onchange = function () {
      CFG.guardOn = this.checked;
      saveCfg();
      log(this.checked ? '验证码/登录失效守卫已开' : '守卫已关，登录掉了也不会自动停', this.checked ? 'ok' : 'warn');
    };

    $('cwb-exam').onchange = function () {
      CFG.examMode = this.checked;
      saveCfg();
      log(this.checked ? '考试模式已开（一页一题自动下一题）' : '考试模式已关', 'ok');
    };

    $('cwb-exam-check').onclick = function () { examCheck(); };

    $('cwb-mat-scan').onclick = function () {
      var list = renderMaterials();
      if (list.length) log('扫到 ' + list.length + ' 个资料，可直接打包', 'ok');
      else log('本页没扫到课件/附件链接（进课程资料页再试）', 'warn');
    };

    $('cwb-mat-zip').onclick = function () { downloadAll(); };

    $('cwb-bank-json').onclick = function () { exportBank(false); };

    $('cwb-bank-in').onclick = function () { $('cwb-bank-file').click(); };
    $('cwb-bank-file').onchange = function () {
      var f = this.files && this.files[0];
      if (!f) return;
      var rd = new FileReader();
      rd.onload = function () {
        var r = importBank(rd.result);
        if (r.err) log('题库导入失败：' + r.err, 'err');
        else log('已导入 ' + r.added + ' 条题库，当前共 ' + answerBank.size() + ' 条', 'ok');
        renderQuizList(true);
      };
      rd.readAsText(f);
      this.value = '';
    };

    $('cwb-check').onclick = function () { selfCheck(); };

    // ---- 风控守则 ----

    function rkSync() {
      var e;
      e = $('cwb-rk-on'); if (e) e.checked = !!CFG.riskOn;
      e = $('cwb-rk-human'); if (e) e.checked = !!CFG.riskHuman;
      e = $('cwb-rk-quiet'); if (e) e.checked = !!CFG.riskQuiet;
      e = $('cwb-rk-slow'); if (e) e.checked = !!CFG.riskAutoSlow;
      e = $('cwb-rk-budget'); if (e) e.value = String(CFG.riskBudget);
      e = $('cwb-rk-sess'); if (e) e.value = String(CFG.riskSession);
      e = $('cwb-rk-rest'); if (e) e.value = String(CFG.riskRest);
      e = $('cwb-rk-cap'); if (e) e.value = String(CFG.riskRateCap);
      e = $('cwb-rk-pace'); if (e) e.checked = CFG.riskPace !== false;
      e = $('cwb-rk-pacemin'); if (e) e.value = String(CFG.riskPaceMin);
      e = $('cwb-rk-pacemax'); if (e) e.value = String(CFG.riskPaceMax);
      e = $('cwb-rk-burst'); if (e) e.value = String(CFG.riskQuizBurst);
    }

    $('cwb-rk-on').onchange = function () {
      CFG.riskOn = this.checked; saveCfg();
      log(this.checked ? '风控守则已开：会按风险分自动降速/休息/停巡航' : '风控守则已关（不推荐：倍速和时长完全没人管）',
        this.checked ? 'ok' : 'warn');
      if (this.checked) startRisk();
    };
    $('cwb-rk-human').onchange = function () {
      CFG.riskHuman = this.checked; saveCfg();
      log(this.checked ? '拟人化已开：答题/翻页前会走一段鼠标轨迹，偶尔模拟离开' : '拟人化已关（动作会很机械）',
        this.checked ? 'ok' : 'warn');
    };
    var paceEl = $('cwb-rk-pace');
    if (paceEl) paceEl.onchange = function () {
      CFG.riskPace = this.checked; saveCfg();
      log(this.checked
        ? '作答节奏已开：每题间隔 ' + CFG.riskPaceMin + '-' + CFG.riskPaceMax + ' 秒，连续 ' + CFG.riskQuizBurst + ' 题后长停顿'
        : '作答节奏已关（一页几十题几秒答完，平台只看耗时分布就能判定）',
        this.checked ? 'ok' : 'warn');
    };
    $('cwb-rk-quiet').onchange = function () {
      CFG.riskQuiet = this.checked; saveCfg();
      log(this.checked ? '凌晨 2-6 点不会自动跑' : '已允许凌晨自动跑（这个时段被人工复核的概率最高）',
        this.checked ? 'ok' : 'warn');
    };
    $('cwb-rk-slow').onchange = function () { CFG.riskAutoSlow = this.checked; saveCfg(); };

    function rkNum(id, key, min, max) {
      var el = $(id);
      if (!el) return;
      el.onchange = function () {
        var v = Number(this.value);
        if (!isFinite(v)) { this.value = String(CFG[key]); return; }
        v = Math.max(min, Math.min(max, v));
        CFG[key] = v;
        this.value = String(v);
        saveCfg();
        renderRisk(true);
      };
    }
    rkNum('cwb-rk-budget', 'riskBudget', 0, 1440);
    rkNum('cwb-rk-sess', 'riskSession', 0, 300);
    rkNum('cwb-rk-rest', 'riskRest', 1, 120);
    rkNum('cwb-rk-cap', 'riskRateCap', 1, 16);
    rkNum('cwb-rk-pacemin', 'riskPaceMin', 0, 120);
    rkNum('cwb-rk-pacemax', 'riskPaceMax', 1, 300);
    rkNum('cwb-rk-burst', 'riskQuizBurst', 3, 60);

    $('cwb-rk-audit').onclick = function () { envAudit(); };

    $('cwb-rk-restnow').onclick = function () {
      restForRisk('手动休息 15 分钟');
      RISK.restUntil = Date.now() + 15 * 60000;
      renderRisk(true);
    };

    $('cwb-rk-reset').onclick = function () {
      CFG.riskUsed = 0;
      RISK.sessionStart = 0;
      saveCfg();
      log('今日学习时长已重置（平台侧记录不会因此改变）', 'ok');
      renderRisk(true);
    };

    $('cwb-rk-clear').onclick = function () {
      RISK.signals = [];
      renderRisk(true);
      log('平台信号已清空（只清本地记录）', 'warn');
    };

    rkSync();

    var bn = $('cwb-bank-n');
    if (bn) bn.textContent = answerBank.size();
    if (isExamPage()) log('识别为考试页：一页一题会自动点「下一题」，交卷前先点「检查未答题目」', 'warn');

    $('cwb-v-now').onclick = function () {
      if (isPaused()) { log('已暂停，先点「继续」', 'warn'); return; }
      var v = findVideo();
      if (v) {
        videoState.el = null;
        bindVideo(v);
        log('已接管', 'ok');
        return;
      }
      var n = broadcastCmd('video');
      log(n ? ('本页无视频，已让 ' + n + ' 个子帧各自接管') : '本页和子帧都没有视频', n ? 'ok' : 'warn');
    };

    // ---- 答题按钮：本页找不到就广播给子帧 ----

    $('cwb-q-run').onclick = function () {
      if (isPaused()) { log('已暂停，先点「继续」', 'warn'); return; }
      if (collectQuestions().length) { runQuiz(false); return; }
      var n = broadcastCmd('quiz', { submit: false });
      log(n ? ('本页无题，已让 ' + n + ' 个子帧各自读题作答') : '本页和子帧都没检测到题目', n ? 'ok' : 'warn');
    };

    $('cwb-q-retry').onclick = function () {
      if (isPaused()) { log('已暂停，先点「继续」', 'warn'); return; }
      var keys = (quizState.failedKeys || []).slice();
      var sk = (quizState.skipKeys || []).slice();
      keys = keys.concat(sk).filter(function (k, i, a) { return a.indexOf(k) === i; });
      if (!keys.length) { log('没有失败/待人工的题', 'ok'); return; }
      keys.forEach(function (k) { delete quizState.done[k]; });
      quizState.failedKeys = [];
      quizState.skipKeys = [];
      // 重试是用户主动的，允许把答案缓存清掉重问（否则同一题还是拿到同一个空结果）
      log('重试 ' + keys.length + ' 道题（失败 ' + (quizState.failed || 0) + ' · 待人工 ' + sk.length + '）', 'warn');
      runQuiz(false);
    };

    // 提交是破坏性操作：点一次变红，4 秒内再点才真提交
    var submitArmAt = 0;
    $('cwb-q-submit').onclick = function () {
      var btn = this;
      if (isPaused()) { log('已暂停，先点「继续」', 'warn'); return; }
      var now = Date.now();
      if (now - submitArmAt > 4000) {
        submitArmAt = now;
        btn.textContent = '再点一次确认提交';
        btn.classList.add('armed');
        setTimeout(function () {
          if (Date.now() - submitArmAt >= 3900) {
            submitArmAt = 0;
            btn.textContent = '提交当前页答案';
            btn.classList.remove('armed');
          }
        }, 4100);
        return;
      }
      submitArmAt = 0;
      btn.textContent = '提交当前页答案';
      btn.classList.remove('armed');

      if (doSubmit()) return;
      var n = broadcastCmd('submit');
      log(n ? ('本页没找到提交按钮，已让 ' + n + ' 个子帧各自提交') : '没找到提交按钮', n ? 'warn' : 'err');
    };

    // ---- 自动巡航 ----

    var apIdle = $('cwb-ap-idle'), apMax = $('cwb-ap-max');
    if (apIdle) {
      var iv = String(CFG.autoIdle || 9000);
      var hasOpt = false;
      Array.prototype.forEach.call(apIdle.options, function (o) { if (o.value === iv) hasOpt = true; });
      if (!hasOpt) {
        var o = document.createElement('option');
        o.value = iv; o.textContent = Math.round(Number(iv) / 1000) + ' 秒';
        apIdle.appendChild(o);
      }
      apIdle.value = iv;
      apIdle.onchange = function () { CFG.autoIdle = Number(this.value) || 9000; saveCfg(); };
    }
    if (apMax) {
      apMax.value = String(CFG.autoMaxPages || 40);
      apMax.onchange = function () {
        CFG.autoMaxPages = Math.max(1, Math.min(300, Number(this.value) || 40));
        this.value = String(CFG.autoMaxPages);
        saveCfg(); renderAuto();
      };
    }

    var apSub = $('cwb-ap-sub');
    if (apSub) {
      apSub.onchange = function () {
        CFG.autoSubmitOnCruise = this.checked;
        saveCfg();
        log(this.checked ? '巡航时答完会直接提交（交卷不可逆，确认过再开）' : '巡航时只填答案不提交', this.checked ? 'warn' : 'ok');
      };
    }

    $('cwb-ap-plan').onclick = function () {
      var plan = planTasks(true);
      if (!plan.length) { log('本页没找到可排的任务（作业/考试/未完成章节）', 'warn'); return; }
      var st = autoStats();
      log('已规划 ' + st.total + ' 个任务，完成 ' + st.done + '，待做 ' + st.left, 'ok');
    };

    $('cwb-ap-toggle').onclick = function () {
      if (CFG.autopilot) stopAutopilot('手动停止');
      else startAutopilot();
    };

    $('cwb-ap-home').onclick = function () {
      CFG.autoHome = location.href;
      saveCfg(); renderAuto();
      log('巡航起点设为：' + shortUrl(CFG.autoHome), 'ok');
    };

    $('cwb-ap-clear').onclick = function () {
      CFG.autoPlan = [];
      CFG.autoDone = {};
      CFG.autoPages = 0;
      AUTO.replanned = false;
      AUTO.idleSince = 0;
      saveCfg(); renderAuto();
      log('巡航计划已清空', 'warn');
    };

    renderAuto();

    // 拖动（记住位置，且不允许拖出视口）
    var head = $('cwb-auto-head'), panel = $('cwb-auto-panel');
    var drag = null;

    function clampPanel() {
      var r = panel.getBoundingClientRect();
      var maxL = Math.max(0, window.innerWidth - r.width - 4);
      var maxT = Math.max(0, window.innerHeight - Math.min(r.height, 60) - 4);
      var left = Math.min(Math.max(0, r.left), maxL);
      var top = Math.min(Math.max(0, r.top), maxT);
      panel.style.left = left + 'px';
      panel.style.top = top + 'px';
      panel.style.right = 'auto';
      panel.style.bottom = 'auto';
      panel.style.position = 'fixed';
      // 高度跟着位置走，否则拖到下面会被视口切掉一截
      panel.style.maxHeight = Math.max(240, window.innerHeight - top - 10) + 'px';
      return { left: left, top: top };
    }

    // 恢复上次位置（越界的丢弃，比如换了分辨率）
    if (CFG.panelPos && typeof CFG.panelPos.left === 'number') {
      var p0 = CFG.panelPos;
      if (p0.left < window.innerWidth - 80 && p0.top < window.innerHeight - 40 && p0.left > -10 && p0.top > -10) {
        panel.style.left = p0.left + 'px';
        panel.style.top = p0.top + 'px';
        panel.style.right = 'auto';
        panel.style.bottom = 'auto';
        panel.style.position = 'fixed';
        clampPanel();
      }
    }

    head.addEventListener('mousedown', function (e) {
      if (e.target.tagName === 'BUTTON') return;
      var r = panel.getBoundingClientRect();
      drag = { x: e.clientX - r.left, y: e.clientY - r.top, left: r.left, top: r.top };
      // 拖动期间用 transform 走合成层，不逐帧改 left/top 触发重排；松手再落回 left/top
      panel.style.willChange = 'transform';
      panel.style.transition = 'none';
      e.preventDefault();
    });
    // 每个 mousemove 都写样式会让面板每秒重排上百次（拖动发涩的主因），
    // 这里只记位置，rAF 里合并成一次写入。
    var dragRaf = 0;
    function flushDrag() {
      dragRaf = 0;
      if (!drag || !drag.at) return;
      var dx = drag.at.x - drag.left, dy = drag.at.y - drag.top;
      panel.style.transform = 'translate3d(' + Math.round(dx) + 'px,' + Math.round(dy) + 'px,0)';
    }
    document.addEventListener('mousemove', function (e) {
      if (!drag) return;
      drag.at = { x: e.clientX - drag.x, y: e.clientY - drag.y };   // 保存最后一帧，mouseup 用它结算
      if (dragRaf) return;
      if (window.requestAnimationFrame) dragRaf = requestAnimationFrame(flushDrag);
      else flushDrag();
    }, { passive: true });
    document.addEventListener('mouseup', function () {
      if (!drag) return;
      if (dragRaf) { try { cancelAnimationFrame(dragRaf); } catch (e) {} dragRaf = 0; }
      // 把 transform 的位移结算成 left/top，再清 transform——否则 clampPanel 量到的还是原位
      var dx = drag.at ? (drag.at.x - drag.left) : 0;
      var dy = drag.at ? (drag.at.y - drag.top) : 0;
      panel.style.transform = '';
      panel.style.willChange = '';
      panel.style.transition = '';
      panel.style.left = Math.round(drag.left + dx) + 'px';
      panel.style.top = Math.round(drag.top + dy) + 'px';
      panel.style.right = 'auto';
      panel.style.bottom = 'auto';
      panel.style.position = 'fixed';
      drag = null;
      CFG.panelPos = clampPanel();
      saveCfg();
    });
    window.addEventListener('resize', function () {
      if (CFG.panelPos) clampPanel();
    });

    renderLog();
  }

  /* ==========================================================
   * 6.5 增强模块（对齐商业脚本的免费功能）
   *   1) 解除复制 / 粘贴 / 右键 / 选择限制
   *   2) 验证码 · 登录失效守卫：命中即暂停，不白烧 token
   *   3) 课件 / 资料扫描 + 打包 ZIP 下载（纯前端，零依赖）
   *   4) 答案解析回填 + 题库导出
   *   5) 考试模式：未答统计 / 一页一题自动下一题
   * ========================================================== */

  /* ---- 总闸（UI 与守卫共用） ---- */
  function setPaused(v, why) {
    v = !!v;
    if (CFG.paused === v) return;
    CFG.paused = v;
    saveCfg();
    try { broadcastCmd('pause', { value: v }); } catch (e) {}
    var b = document.getElementById('cwb-pause');
    if (b) {
      b.classList.toggle('on', v);
      b.textContent = v ? '▶ 继续全部自动化' : '⏸ 暂停全部自动化';
    }
    if (v) {
      var v0 = videoState.el || findVideo();
      if (v0) {
        try { v0.pause(); } catch (e) {}
        unlockPlaybackRate(v0);
      }
      log('已暂停' + (why ? '：' + why : ''), 'warn');
    } else {
      log('已继续' + (why ? '：' + why : ''), 'ok');
      if (videoState.el) applyVideo(videoState.el);
    }
  }

  /* ---- 1) 解除复制 / 粘贴 / 右键 / 选择限制 ---- */

  var BLOCK_EV = ['paste', 'copy', 'cut', 'contextmenu', 'selectstart', 'dragstart'];

  function hardenDoc(doc) {
    if (!doc || !doc.documentElement || doc.__cwbHardened) return;
    doc.__cwbHardened = true;
    var win = doc.defaultView || window;
    // window 捕获阶段拦在页面自己的处理器前面，stopImmediatePropagation 让 preventDefault 失效
    BLOCK_EV.forEach(function (t) {
      try {
        win.addEventListener(t, function (e) {
          if (isOwn(e.target)) return;
          e.stopImmediatePropagation();
        }, true);
      } catch (err) {}
    });
    // 内联属性也要拔掉，否则某些站点靠 oncopy="return false" 生效
    try {
      var els = doc.querySelectorAll('[onpaste],[oncopy],[oncut],[oncontextmenu],[onselectstart],[ondragstart]');
      for (var i = 0; i < els.length && i < 3000; i++) {
        els[i].removeAttribute('onpaste');
        els[i].removeAttribute('oncopy');
        els[i].removeAttribute('oncut');
        els[i].removeAttribute('oncontextmenu');
        els[i].removeAttribute('onselectstart');
        els[i].removeAttribute('ondragstart');
      }
    } catch (err) {}
    // CSS 层面放开选择（很多站点是 user-select:none）
    try {
      var st = doc.createElement('style');
      st.setAttribute('data-cwb-unlock', '1');
      st.textContent = 'body,body *{-webkit-user-select:text!important;user-select:text!important;-webkit-touch-callout:default!important;}';
      (doc.head || doc.documentElement).appendChild(st);
    } catch (err) {}
  }

  function unlockPaste() {
    if (!CFG.unlockPaste) return;
    var docs = allDocs();
    for (var i = 0; i < docs.length; i++) hardenDoc(docs[i]);
  }

  /* ---- 2) 验证码 / 登录失效守卫 ---- */

  var guardState = { last: 0, hits: 0 };
  var guardBody = { at: 0, txt: '' };

  // innerText 会强制整页 layout，长页面每 3 秒来一次就是白烧 CPU：缓存 8 秒
  // 整页文本（扣掉自己的面板）：不扣的话日志里那句「交卷前先点检查未答题目」
  // 会被 isExamPage 当成考试页，守卫也会把自己写的「请重新登录」当成掉登录。
  function pageText(n) {
    var all = text(document.body);
    var host = document.getElementById(HOST_ID);
    if (host) {
      var own = text(host);
      if (own && all.indexOf(own) >= 0) all = all.replace(own, ' ');
    }
    return n ? all.slice(0, n) : all;
  }

  function guardBodyText() {
    var now = Date.now();
    if (now - guardBody.at < 8000) return guardBody.txt;
    guardBody.at = now;
    guardBody.txt = pageText(3000);
    return guardBody.txt;
  }

  var CAPTCHA_SEL = 'img[src*="verify"],img[src*="captcha"],img[src*="ValidateCode"],'
    + '#numVerCode,.verifyCode,.verify-code,[class*="captcha"],[id*="captcha"]';

  function guardCheck() {
    if (!CFG.guardOn || Date.now() - guardState.last < 2000) return;
    guardState.last = Date.now();
    if (isPaused()) return;

    var why = '';
    if (/processVerify|antispiderShowVerify|showVerify/i.test(location.href)) {
      why = '跳到了验证码 / 反爬校验页';
    } else {
      // 验证码基本都在顶层文档，不必穿透 iframe 扫
      var cap = [];
      try {
        cap = Array.prototype.slice.call(document.querySelectorAll(CAPTCHA_SEL));
      } catch (e) { cap = []; }
      var capHit = cap.some(function (el) {
        return visible(el) && !/icon|logo/i.test(el.className || '');
      });
      if (capHit) why = '页面出现验证码，需要人工输入';
      else if (/登录已失效|登录状态已失效|请重新登录|请先登录/.test(guardBodyText())) why = '登录已失效';
    }
    if (!why) return;

    guardState.hits++;
    log('⚠ ' + why + '，已自动暂停，处理完再点继续', 'err');
    setPaused(true, why);
    // 巡航期间撞上验证码必须彻底停：暂停解除后没人盯着，接着翻页只会越翻越死
    if (CFG.autopilot) { CFG.autopilot = false; saveCfg(); log('自动巡航已停（需要人工处理验证码）', 'warn'); }
    renderAuto();
    try {
      document.title = '【需处理】' + document.title.replace(/^【需处理】/, '');
    } catch (e) {}
  }

  function startGuard() {
    if (!CFG.guardOn) return;
    setInterval(function () {
      if (document.visibilityState === 'hidden') return;   // 后台标签页不扫
      try { guardCheck(); } catch (e) {}
    }, 4000);
  }

  /* ==========================================================
   * 2.5) 风控守则：把自己当成「随时可能被审的账号」来管
   *
   * 机制（公开资料 + 平台公告，逐条对应下面的判据）：
   *  1. 学习速度：几小时的课几分钟刷完 —— 最容易抓、最先抓
   *  2. 心跳/进度上报时序：固定周期、间隔方差极小 = 机器特征
   *  3. 交互缺失：整段学习没有鼠标移动、没有切窗、没有滚动
   *  4. 浏览器指纹：webdriver / 无头 UA / plugins 为空 / 语言为空
   *  5. 同账号多会话：同一 IP 下多个标签同时跑
   *  6. 时段：凌晨集中刷课是人工复核的重点
   *  7. 离线审计：数据进数据湖做长周期回溯，不是「今天没封就没事」
   *
   * 本模块只做三件事：把上面这些算成一个分数、在分数高时自动踩刹车、
   * 把动作改得像人。它不能、也不声称能「破解」平台风控。
   * ========================================================== */

  var RISK = {
    at: 0, score: 0, level: 'low',
    sessionStart: 0, lastActive: 0,
    restUntil: 0, restWhy: '',
    acts: [], lastAct: 0,
    mm: 0, km: 0, vis: 0, pages: 0,
    mx: 0, my: 0, idling: false,
    tabs: 1, tabId: '', tabAt: 0,
    lastProg: {}, signals: [], audit: null,
    quizMs: 0, quizN: 0,    // 真实请求答题的累计耗时/题数（算「秒答」用）
    burst: 0                // 本轮连续答题数（到上限强制停顿）
  };
  var riskRender = { at: 0 };

  function riskToday() {
    var d = new Date();
    return d.getFullYear() + '-' + (d.getMonth() + 1) + '-' + d.getDate();
  }

  function riskRollDay() {
    var t = riskToday();
    if (CFG.riskDay !== t) {
      CFG.riskDay = t;
      CFG.riskUsed = 0;
      saveCfgSoon();
    }
  }

  // 真正在「学习」的判据：视频在播，或答题池在跑
  function studyActive() {
    if (isPaused()) return false;
    if (quizState.running) return true;
    var v = videoState.el;
    if (v && !v.paused && !v.ended && !RISK.idling) return true;
    return false;
  }

  function riskQuietNow() {
    if (!CFG.riskQuiet) return false;
    var h = new Date().getHours();
    return h >= 2 && h < 6;
  }

  /* ---- 作答节奏：一页 21 题 7.7 秒答完，是整份脚本最容易被识别的特征 ----
   * 平台侧不需要任何指纹：只看「答题耗时分布」，人类读一道四选项的题最快也要 4-5 秒，
   * 连续几十题都在 1 秒内完成，判定机器不需要第二条证据。
   * 这里不追求「像人」，只把不可能的速度压回人类区间；宁可慢，别封号。
   */
  var PACE = { q: 0, at: 0, lastWait: 0, hist: [], mod: 0 };
  try { window.__cwbPace = PACE; } catch (e) {}

  function riskPaceOn() { return CFG.riskOn && CFG.riskPace !== false; }

  // 本地夹具（127.0.0.1 / localhost）把间隔压到 1/20：逻辑照跑（照样 await、照样打长停顿日志），
  // 只是不让人等 4 分钟。真实站点不受影响。
  function paceScale() {
    try {
      var h = location.hostname;
      if (h === '127.0.0.1' || h === 'localhost' || h === '::1') return 0.05;
    } catch (e) {}
    return 1;
  }

  async function riskPaceWait() {
    if (!riskPaceOn()) return 0;
    var lo = Number(CFG.riskPaceMin) || 5;
    var hi = Math.max(lo + 1, Number(CFG.riskPaceMax) || 16);
    var lvl = RISK.level;
    var k = lvl === 'high' ? 1.8 : lvl === 'mid' ? 1.3 : 1;
    var wait = (lo + Math.random() * (hi - lo)) * k * 1000;

    // 连续答 burst 题后插一次长停顿：真人会走神、接水、回消息。
    // 周期必须固定下来（PACE.mod），每次调用都重新 random 会导致「一直不整除、永远不停顿」。
    PACE.q++;
    var burst = Math.max(3, Number(CFG.riskQuizBurst) || 10);
    if (!PACE.mod) PACE.mod = burst + Math.floor(Math.random() * 2);
    var hit = (PACE.q % PACE.mod === 0);
    if (hit) {
      PACE.mod = 0;                       // 下一次停顿重新随机周期
      var extra = (25000 + Math.random() * 65000) * (k > 1 ? 1.2 : 1);
      wait += extra;
      log('连续答了 ' + PACE.q + ' 题，按节奏停顿 ' + Math.round(wait / 1000) + ' 秒', '');
    }
    wait = Math.min(wait, 180000);
    PACE.lastWait = wait;
    PACE.hist.push(Math.round(wait));
    if (PACE.hist.length > 20) PACE.hist.shift();
    PACE.at = Date.now();
    logOnce('pace-on', '作答节奏已生效：每题之间 ' + lo + '-' + hi + ' 秒随机，连续 ' + burst + ' 题后长停顿', '', true);
    await sleep(wait * paceScale());
    return wait;
  }

  // 两次模型请求之间的最小间隔：并发 3 时同一秒打 3 个请求，是最容易被限流/标记的特征
  var GATE = { at: 0, n: 0 };
  async function riskGateModel() {
    if (!CFG.riskOn) return;
    var base = Number(CFG.riskReqGap);
    if (!base) return;                     // 0 = 关闭节流（本地测试/调试用）
    var gap = base + Math.random() * 900;
    var wait = GATE.at + gap - Date.now();
    if (wait > 0) await sleep(wait);
    GATE.at = Date.now();
    GATE.n++;
  }

  // 关键动作打点：用来算「间隔有多规律」，越规律越像机器
  function riskAct(tag) {
    var now = Date.now();
    RISK.acts.push(now);
    if (RISK.acts.length > 40) RISK.acts.shift();
    RISK.lastAct = now;
  }

  function actRegularity() {
    var a = RISK.acts;
    if (a.length < 5) return 0;
    var gaps = [], i, sum = 0;
    for (i = 1; i < a.length; i++) {
      var g = a[i] - a[i - 1];
      if (g <= 0) continue;
      gaps.push(g); sum += g;
    }
    if (gaps.length < 4) return 0;
    var mean = sum / gaps.length;
    if (mean <= 0) return 0;
    var sq = 0;
    for (i = 0; i < gaps.length; i++) sq += (gaps[i] - mean) * (gaps[i] - mean);
    var cv = Math.sqrt(sq / gaps.length) / mean;    // 变异系数
    return Math.min(1, Math.max(0, 1 - cv));        // cv=0 → 1（完全等距）
  }

  function riskLevelOf(score) {
    return score >= 65 ? 'high' : score >= 35 ? 'mid' : 'low';
  }

  // 打分：每条都给出「为什么加分」，面板上直接列出来，不玩黑箱
  function riskScore() {
    var items = [], score = 0;
    function add(k, v, m) { if (v > 0) { score += v; items.push({ k: k, v: v, m: m }); } }

    var rate = Number(CFG.videoRate) || 1;
    var cap = Number(CFG.riskRateCap) || 1.5;
    if (rate > cap) add('rate', Math.min(45, Math.round((rate - cap) * 18)),
      '倍速 ' + rate + '× 超过安全线 ' + cap + '×');

    var sess = RISK.sessionStart ? (Date.now() - RISK.sessionStart) / 60000 : 0;
    if (sess > 90) add('sess', 40, '连续学习 ' + Math.round(sess) + ' 分钟，中间没休息');
    else if (sess > 45) add('sess', 25, '连续学习 ' + Math.round(sess) + ' 分钟');
    else if (sess > 30) add('sess', 10, '连续学习 ' + Math.round(sess) + ' 分钟');

    var usedMin = (Number(CFG.riskUsed) || 0) / 60;
    var budget = Number(CFG.riskBudget) || 240;
    if (usedMin > budget) add('used', 30, '今日已学 ' + Math.round(usedMin) + ' 分钟，超预算 ' + budget);
    else if (usedMin > budget * 0.75) add('used', 18, '今日已学 ' + Math.round(usedMin) + ' 分钟（预算 ' + budget + '）');
    else if (usedMin > budget * 0.5) add('used', 8, '今日已学 ' + Math.round(usedMin) + ' 分钟（预算 ' + budget + '）');

    var reg = actRegularity();
    if (RISK.acts.length >= 5 && reg > 0.85) add('reg', 25, '动作间隔几乎等距（规律性 ' + Math.round(reg * 100) + '%），机器特征明显');
    else if (RISK.acts.length >= 5 && reg > 0.7) add('reg', 12, '动作间隔偏规律（' + Math.round(reg * 100) + '%）');

    // 秒答：平台不需要任何指纹，只看答题耗时分布就能判定是机器。
    // 开了作答节奏就不再重复扣分（已经在防了），否则同一件事被算两遍。
    var qn = riskPaceOn() ? 0 : (RISK.quizN || 0);
    if (qn >= 5) {
      var per = RISK.quizMs / qn;
      if (per > 0 && per < 1500) add('pace', 30, '平均每题 ' + (per / 1000).toFixed(1)
        + ' 秒答完（' + qn + ' 题），正常读题不可能这么快');
      else if (per > 0 && per < 3500) add('pace', 15, '平均每题 ' + (per / 1000).toFixed(1) + ' 秒，偏快');
    }

    if (sess > 5 && RISK.mm === 0) add('mouse', 20, '学了 ' + Math.round(sess) + ' 分钟，一次鼠标移动都没有');

    if (sess > 20 && RISK.vis === 0) add('vis', 10, '长时间一直停在当前页，没有切过窗口');

    var h = new Date().getHours();
    if (h >= 2 && h < 6) add('time', 15, '当前 ' + h + ' 点，凌晨时段是人工复核重点');
    else if (h >= 23 || h < 2) add('time', 8, '当前 ' + h + ' 点，深夜时段');

    if ((RISK.tabs || 1) > 1) add('tabs', 15, '同一浏览器开了 ' + RISK.tabs + ' 个页面在跑（同账号多会话）');

    if (RISK.signals.length) add('sig', Math.min(40, RISK.signals.length * 20),
      '页面出现 ' + RISK.signals.length + ' 条平台风控信号');

    if (score > 100) score = 100;
    return { score: score, items: items };
  }

  function riskEvent(kind, msg) {
    RISK.signals.push({ t: Date.now(), k: kind, m: String(msg).slice(0, 140) });
    if (RISK.signals.length > 20) RISK.signals.shift();
    log('⚠ 风控信号：' + msg, 'err');
    try { renderRisk(true); } catch (e) {}
  }

  // 平台侧的「已经发现你了」信号：页面提示 + 进度被回退
  // 平台提示的措辞五花八门（「检测到您使用了第三方插件」「学习记录已标记异常」），
  // 用「关键词 + 短距离通配」比逐字写死靠谱，距离限 10 字以内防误伤正文
  var RISK_TEXT = /(检测到|发现)[^。\n]{0,10}(插件|脚本|外挂|第三方(软件|工具|插件)|辅助工具)|禁止使用(插件|脚本|第三方)|学习(记录|数据|行为)[^。\n]{0,6}异常|异常(学习|操作)行为|成绩(无效|作废|记零|清零)|账号(被)?(锁定|冻结|封禁)/;

  function riskScanSignals() {
    var t = '';
    try { t = guardBodyText(); } catch (e) { return; }
    var m = t.match(RISK_TEXT);
    if (m) {
      var dup = RISK.signals.some(function (x) { return x.m.indexOf(m[0]) >= 0; });
      if (!dup) riskEvent('page', '页面出现「' + m[0] + '」');
    }
    // 进度被回退：平台把已看时长清零了
    var v = videoState.el;
    if (v && v.currentTime > 0 && !v.seeking) {
      var key = location.href.split('#')[0];
      var last = RISK.lastProg[key];
      if (last && last > 60 && v.currentTime + 30 < last) {
        riskEvent('rollback', '视频进度从 ' + Math.round(last) + 's 退回 '
          + Math.round(v.currentTime) + 's（平台可能清零了观看时长）');
      }
      RISK.lastProg[key] = v.currentTime;
    }
  }

  /* ---- 网络层信号：进度/心跳上报被拒，是最早、最硬的风控证据 ----
   * 只加监听不改行为：任何 4xx 都可能是偶发，所以连续 3 次才算数。
   * 走页面上下文（UW）而不是沙箱 window，否则 hook 不到页面自己的 XHR。
   */
  var RISK_NET_RE = /(report|progress|heartbeat|playlog|study|learn(ing)?|behavior|track)/i;

  function riskHookNet() {
    if (RISK.netHooked) return;
    RISK.netHooked = true;
    var W = UW || window;
    RISK.netBad = RISK.netBad || 0;

    function note(url, status) {
      if (status < 400) { RISK.netBad = 0; return; }
      RISK.netBad++;
      if (RISK.netBad < 3) return;
      RISK.netBad = 0;
      riskEvent('net', '进度上报连续被拒：HTTP ' + status + ' ' + shortUrl(String(url)));
    }

    try {
      var XO = W.XMLHttpRequest;
      if (XO && XO.prototype && !XO.prototype.__cwbHooked) {
        var op = XO.prototype.open, se = XO.prototype.send;
        XO.prototype.open = function (m, u) {
          try { this.__cwbUrl = u; } catch (e) {}
          return op.apply(this, arguments);
        };
        XO.prototype.send = function () {
          var xhr = this;
          try {
            if (RISK_NET_RE.test(String(xhr.__cwbUrl || ''))) {
              xhr.addEventListener('loadend', function () {
                try { note(xhr.__cwbUrl, xhr.status || 0); } catch (e) {}
              });
            }
          } catch (e) {}
          return se.apply(this, arguments);
        };
        XO.prototype.__cwbHooked = 1;
      }
    } catch (e) {}

    try {
      var rf = W.fetch;
      if (rf && !rf.__cwbHooked) {
        W.fetch = function (input, init) {
          var url = (typeof input === 'string') ? input : ((input && input.url) || '');
          return rf.apply(this, arguments).then(function (res) {
            try { if (RISK_NET_RE.test(String(url))) note(url, res.status); } catch (e) {}
            return res;
          }, function (e) { throw e; });
        };
        W.fetch.__cwbHooked = 1;
      }
    } catch (e) {}

    try {
      var sb = W.navigator && W.navigator.sendBeacon;
      if (sb && !sb.__cwbHooked) {
        var wrapped = function (url, data) {
          var r = sb.call(W.navigator, url, data);
          try { if (!r && RISK_NET_RE.test(String(url))) note(url, 0); } catch (e) {}
          return r;
        };
        wrapped.__cwbHooked = 1;
        try { W.navigator.sendBeacon = wrapped; } catch (e) {}
      }
    } catch (e) {}

    RISK.hookOk = true;
  }

  // 同域多标签：平台看到同一账号同一时刻多个会话，是最硬的异常证据之一
  function riskTabs() {
    var now = Date.now();
    if (now - RISK.tabAt < 20000) return;
    RISK.tabAt = now;
    try {
      if (!RISK.tabId) RISK.tabId = Math.random().toString(36).slice(2, 10);
      var all = store.get('tabping', {}) || {};
      all[RISK.tabId] = now;
      var n = 0, k;
      for (k in all) {
        if (!all[k] || now - all[k] > 40000) delete all[k];
        else n++;
      }
      store.set('tabping', all);
      RISK.tabs = Math.max(1, n);
    } catch (e) { RISK.tabs = 1; }
  }

  function stopForRisk(why) {
    if (isPaused()) return;
    RISK.restWhy = '风控：' + why;
    setPaused(true, '风控：' + why);
    if (CFG.autopilot) {
      CFG.autopilot = false;
      saveCfg();
      log('自动巡航已停（风控触发，别让它继续翻页）', 'warn');
      try { renderAuto(); } catch (e) {}
    }
    try { renderRisk(true); } catch (e) {}
  }

  function restForRisk(why) {
    var min = Math.max(1, Number(CFG.riskRest) || 8);
    RISK.restUntil = Date.now() + min * 60000;
    RISK.restWhy = '风控：' + why;
    setPaused(true, '风控：' + why + '，' + min + ' 分钟后自动继续');
    log('休息期间建议真的离开一下电脑（不要只关标签页）', 'warn');
    try { renderRisk(true); } catch (e) {}
  }

  function riskSlowDown(score) {
    var cap = Number(CFG.riskRateCap) || 1.5;
    if ((Number(CFG.videoRate) || 1) <= cap) return;
    CFG.videoRate = cap;
    saveCfg();
    logOnce('risk-slow', '风险分 ' + score + '，倍速已压回安全线 ' + cap + '×', 'warn');
    var v = videoState.el;
    if (v) { try { applyVideo(v); } catch (e) {} }
    var rs = document.getElementById('cwb-rate-sel');
    if (rs) rs.value = String(cap);
    try { renderRisk(true); } catch (e) {}
  }

  /* ---- 拟人化：不求骗过轨迹模型，只求「不是一条直线 + 不是等距」 ---- */

  function bezierPath(x0, y0, x1, y1, n) {
    var cx1 = x0 + (x1 - x0) * 0.3 + (Math.random() - 0.5) * 70;
    var cy1 = y0 + (y1 - y0) * 0.3 + (Math.random() - 0.5) * 70;
    var cx2 = x0 + (x1 - x0) * 0.7 + (Math.random() - 0.5) * 45;
    var cy2 = y0 + (y1 - y0) * 0.7 + (Math.random() - 0.5) * 45;
    var pts = [], i, t, u, x, y, j;
    for (i = 0; i <= n; i++) {
      t = i / n; u = 1 - t;
      x = u * u * u * x0 + 3 * u * u * t * cx1 + 3 * u * t * t * cx2 + t * t * t * x1;
      y = u * u * u * y0 + 3 * u * u * t * cy1 + 3 * u * t * t * cy2 + t * t * t * y1;
      j = (1 - t) * 2.6 + 0.4;                      // 越接近目标抖动越小
      pts.push({ x: x + (Math.random() - 0.5) * j, y: y + (Math.random() - 0.5) * j, t: t });
    }
    return pts;
  }

  // 在目标元素上走一串 mousemove。注意：脚本派发的事件 isTrusted 恒为 false，
  // 这一步改善的是「轨迹形状与时间分布」，不是绕过 isTrusted 校验。
  async function humanMove(el) {
    if (!CFG.riskHuman || !el) return false;
    var r = null;
    try { r = el.getBoundingClientRect(); } catch (e) { return false; }
    if (!r || !r.width || !r.height) return false;

    var tx = r.left + r.width * (0.35 + Math.random() * 0.3);
    var ty = r.top + r.height * (0.35 + Math.random() * 0.3);
    var sx = RISK.mx || (window.innerWidth * (0.2 + Math.random() * 0.6));
    var sy = RISK.my || (window.innerHeight * (0.3 + Math.random() * 0.5));
    if (Math.abs(tx - sx) < 4 && Math.abs(ty - sy) < 4) { sx -= 60; sy -= 40; }

    var doc = el.ownerDocument || document;
    var pts = bezierPath(sx, sy, tx, ty, 10 + Math.floor(Math.random() * 8));
    for (var i = 0; i < pts.length; i++) {
      var p = pts[i];
      try {
        doc.dispatchEvent(new MouseEvent('mousemove', {
          bubbles: true, cancelable: true, clientX: Math.round(p.x), clientY: Math.round(p.y), view: window
        }));
      } catch (e) {}
      // 人会在目标前减速：前段 8-22ms，后段 20-60ms
      await sleep(p.t < 0.7 ? 8 + Math.random() * 14 : 20 + Math.random() * 40);
    }
    RISK.mm += pts.length;
    RISK.mx = tx; RISK.my = ty;
    return true;
  }

  // 动作前的「犹豫」：人不会元素一出现就点
  async function humanPause(scale) {
    if (!CFG.riskHuman) return;
    var k = scale || 1;
    await sleep((120 + Math.random() * 380) * k);
  }

  // 随机「人离开」：暂停几十秒再续播，打断等距心跳
  async function humanIdle(ms) {
    if (!CFG.riskHuman || isPaused() || RISK.idling) return false;
    var v = videoState.el;
    if (!v || v.paused || v.ended) return false;
    var d = ms || (15000 + Math.random() * 45000);
    RISK.idling = true;
    try { v.pause(); } catch (e) { RISK.idling = false; return false; }
    log('模拟离开 ' + Math.round(d / 1000) + ' 秒（打断规律心跳）', '');
    await sleep(d);
    RISK.idling = false;
    if (!isPaused() && CFG.videoAutoPlay) {
      try { v.play(); } catch (e) {}
      var p = v.play();
      if (p && p.catch) p.catch(function () {});
    }
    return true;
  }

  // 轻微滚动：真人看课会上下滚，纯播放页一动不动很扎眼
  function humanScroll() {
    if (!CFG.riskHuman) return;
    try {
      var dy = (Math.random() - 0.3) * 260;
      window.scrollBy({ top: dy, behavior: 'smooth' });
    } catch (e) {}
  }

  /* ---- 环境体检：只报不改（改了指纹反而制造矛盾） ---- */

  function envAudit() {
    var nav = navigator;
    var W = UW || window;
    var rows = [];
    function row(k, v, ok, hint) { rows.push({ k: k, v: String(v), ok: !!ok, hint: hint || '' }); }

    var ua = nav.userAgent || '';
    row('navigator.webdriver', String(nav.webdriver), !nav.webdriver,
      'true 表示浏览器由自动化驱动；手动开的 Chrome 是 undefined');
    row('User-Agent', ua.slice(0, 60), !/Headless|PhantomJS|Electron|jsdom/i.test(ua),
      '含 Headless 就是无头浏览器');
    var pl = (nav.plugins || []).length;
    row('navigator.plugins', pl, pl > 0, '真实 Chrome 至少有 PDF 相关插件');
    var hasRt = !!(W.chrome && W.chrome.runtime);
    row('chrome.runtime', hasRt ? '存在' : '缺失', hasRt, '缺失说明环境不完整');
    var langs = (nav.languages || []).join(',');
    row('languages', langs || '（空）', !!langs, '空数组是自动化环境典型特征');
    var tz = '';
    try { tz = Intl.DateTimeFormat().resolvedOptions().timeZone || ''; } catch (e) {}
    row('时区', tz || '（取不到）', !!tz, '');
    row('hardwareConcurrency', nav.hardwareConcurrency || 0, (nav.hardwareConcurrency || 0) > 1,
      '1 核是虚拟机/容器常见值');
    row('窗口外尺寸', window.outerWidth + '×' + window.outerHeight,
      window.outerWidth > 0 && window.outerHeight > 0, 'outer 为 0 说明无头');
    row('网络监听', RISK.netHooked ? '已挂载' : '未挂载', !!RISK.netHooked,
      '挂不上就看不到「进度上报被拒」这类最早的信号');
    var ch = canvasHash();
    row('canvas 指纹', ch || '（取不到）', !!ch, '同一台机器每次应一致，变了就是环境被改过');

    RISK.audit = rows;
    log('—— 环境体检 ——', '');
    for (var i = 0; i < rows.length; i++) {
      log((rows[i].ok ? '✓ ' : '✗ ') + rows[i].k + '：' + rows[i].v
        + (rows[i].ok ? '' : '  → ' + rows[i].hint), rows[i].ok ? '' : 'warn');
    }
    var bad = rows.filter(function (x) { return !x.ok; }).length;
    log(bad ? '体检有 ' + bad + ' 项异常：这些是平台侧最容易识别的特征，建议用正常安装的 Chrome + 手动登录'
      : '体检全部通过', bad ? 'warn' : 'ok');
    log('—— 体检结束 ——', '');
    try { renderRisk(true); } catch (e) {}
  }

  function canvasHash() {
    try {
      var c = document.createElement('canvas');
      c.width = 160; c.height = 40;
      var g = c.getContext('2d');
      g.textBaseline = 'top';
      g.font = '14px Arial';
      g.fillStyle = '#f60'; g.fillRect(0, 0, 160, 20);
      g.fillStyle = '#069'; g.fillText('cwb-fp-风控', 2, 2);
      var d = c.toDataURL().slice(-64);
      var h = 0;
      for (var i = 0; i < d.length; i++) h = (h * 31 + d.charCodeAt(i)) % 0xffffff;
      return h.toString(16);
    } catch (e) { return ''; }
  }

  /* ---- 主循环：每 10 秒一次 ---- */

  function riskTick() {
    if (!CFG.riskOn) return;
    riskRollDay();

    // 休息到点自动恢复（只恢复自己因为风控暂停的）
    if (RISK.restUntil && Date.now() >= RISK.restUntil) {
      RISK.restUntil = 0;
      RISK.sessionStart = Date.now();
      if (isPaused() && /风控/.test(RISK.restWhy || '')) setPaused(false, '休息结束，继续');
      RISK.restWhy = '';
      log('休息结束，连续时长已重置', 'ok');
    }

    var active = studyActive();
    // 时长只由顶层帧统计：多帧同时 read-modify-write 会互相覆盖，预算就不准了。
    // 代价是视频在跨域子帧时可能少计——方向上是保守的（更晚触发上限）。
    var countTime = (FRAME.isTop || FRAME.solo);
    if (active) {
      RISK.lastActive = Date.now();
      if (countTime) {
        CFG.riskUsed = (Number(CFG.riskUsed) || 0) + 10;
        saveCfgSoon();
      }
      if (!RISK.sessionStart) RISK.sessionStart = Date.now();
    } else if (RISK.sessionStart && Date.now() - (RISK.lastActive || 0) > 600000) {
      // 空闲超过 10 分钟：视为已经休息过，连续时长重算
      RISK.sessionStart = 0;
    }

    riskTabs();
    riskScanSignals();

    var usedMin = (Number(CFG.riskUsed) || 0) / 60;
    if (!isPaused()) {
      if (Number(CFG.riskBudget) > 0 && usedMin >= Number(CFG.riskBudget)) {
        stopForRisk('今日预算 ' + CFG.riskBudget + ' 分钟已用完，明天再跑');
        return;
      }
      if (riskQuietNow()) {
        stopForRisk('现在是 ' + new Date().getHours() + ' 点，凌晨时段最容易被人工复核');
        return;
      }
      var sess = RISK.sessionStart ? (Date.now() - RISK.sessionStart) / 60000 : 0;
      if (Number(CFG.riskSession) > 0 && sess >= Number(CFG.riskSession)) {
        restForRisk('已连续学习 ' + Math.round(sess) + ' 分钟');
        return;
      }
    }

    var r = riskScore();
    RISK.score = r.score;
    var lv = riskLevelOf(r.score);
    RISK.level = lv;

    if (lv === 'high') {
      var top = (r.items[0] && r.items[0].m) || '';
      stopForRisk('风险分 ' + r.score + (top ? '（' + top + '）' : '') + '，自动暂停');
    } else if (lv === 'mid' && CFG.riskAutoSlow) {
      riskSlowDown(r.score);
    }

    try { renderRisk(); } catch (e) {}
  }

  function startRisk() {
    if (!CFG.riskOn) return;
    if (RISK.started) return;
    RISK.started = true;
    riskRollDay();
    RISK.sessionStart = 0;
    RISK.lastActive = Date.now();

    // 交互打点：只计数，不拦事件
    var onMove = function () { RISK.mm++; };
    var onKey = function () { RISK.km++; };
    try {
      document.addEventListener('mousemove', onMove, { passive: true, capture: true });
      document.addEventListener('keydown', onKey, { passive: true, capture: true });
      document.addEventListener('visibilitychange', function () {
        if (document.visibilityState === 'hidden') RISK.vis++;
      });
    } catch (e) {}

    try { riskHookNet(); } catch (e) {}

    setInterval(function () { try { riskTick(); } catch (e) {} }, 10000);

    // 随机「人离开」：每 8~20 分钟一次，只在有视频在播时生效
    setInterval(function () {
      if (!CFG.riskOn || !CFG.riskHuman) return;
      if (Math.random() > 0.45) return;
      if (!studyActive()) return;
      if (RISK.restUntil) return;
      humanIdle();
    }, 600000);

    // 随机滚动
    setInterval(function () {
      if (!CFG.riskOn || !CFG.riskHuman) return;
      if (Math.random() > 0.3) return;
      if (studyActive()) humanScroll();
    }, 240000);

    // 自查钩子：控制台里 __cwbRisk.tick() 立刻重算一次，__cwbRisk.state 看原始指标
    try {
      window.__cwbRisk = {
        tick: function () { riskTick(); return RISK.score; },
        score: function () { return riskScore(); },
        state: RISK,
        audit: envAudit,
        rescan: function () { guardBody.at = 0; guardBody.txt = ''; },   // 清整页文本缓存，立刻重扫
        rest: function (min) { RISK.restUntil = Date.now() + (min || 15) * 60000; restForRisk('手动休息'); }
      };
    } catch (e) {}

    var rs = RISK.score;
    log('风控守则已启用：今日预算 ' + CFG.riskBudget + ' 分钟 · 连续 ' + CFG.riskSession
      + ' 分钟强制休息 · 安全倍速 ≤ ' + CFG.riskRateCap + '×'
      + (CFG.riskQuiet ? ' · 凌晨 2-6 点不跑' : ''), 'ok');
  }

  /* ---- 风控面板渲染 ---- */

  function renderRisk(force) {
    var num = document.getElementById('cwb-risk-num');
    if (!num) return;
    var now = Date.now();
    if (!force && now - riskRender.at < 1500) return;
    riskRender.at = now;

    riskRollDay();
    var r = riskScore();
    RISK.score = r.score;
    var lv = riskLevelOf(r.score);
    RISK.level = lv;

    var lvCn = lv === 'high' ? '高 · 建议立刻停' : lv === 'mid' ? '中 · 已自动降速' : '低 · 正常';
    num.textContent = String(r.score);
    num.className = 'cwb-risk-num ' + lv;
    var lvl = document.getElementById('cwb-risk-lv');
    if (lvl) { lvl.textContent = lvCn; lvl.className = 'cwb-risk-lv ' + lv; }
    var fill = document.getElementById('cwb-risk-fill');
    if (fill) {
      fill.style.width = Math.max(2, Math.min(100, r.score)) + '%';
      fill.className = 'cwb-risk-fill ' + lv;
    }

    var sess = RISK.sessionStart ? (Date.now() - RISK.sessionStart) / 60000 : 0;
    var usedMin = Math.round((Number(CFG.riskUsed) || 0) / 60);
    var reg = actRegularity();
    var h = new Date().getHours();
    var rows = [
      ['连续学习', Math.round(sess) + ' / ' + CFG.riskSession + ' 分钟'],
      ['今日累计', usedMin + ' / ' + CFG.riskBudget + ' 分钟'],
      ['当前倍速', (Number(CFG.videoRate) || 1) + '× / 安全线 ' + CFG.riskRateCap + '×'],
      ['动作规律性', RISK.acts.length >= 5 ? (Math.round(reg * 100) + '%（越高越像机器）') : '样本不足'],
      ['鼠标 / 键盘', RISK.mm + ' / ' + RISK.km + ' 次'],
      ['切后台', RISK.vis + ' 次'],
      ['同域标签', (RISK.tabs || 1) + ' 个'],
      ['时段', h + ' 点' + (riskQuietNow() ? '（静默时段）' : '')],
      ['平台信号', RISK.signals.length ? (RISK.signals.length + ' 条') : '无']
    ];
    var html = rows.map(function (x) {
      var warn = /（静默时段）|条$/.test(x[1]) && x[1] !== '无' && x[1] !== '样本不足';
      return '<div class="cwb-rk-row"><span class="cwb-rk-k">' + escapeHtml(x[0]) + '</span>'
        + '<span class="cwb-rk-v' + (warn ? ' bad' : '') + '">' + escapeHtml(x[1]) + '</span></div>';
    }).join('');

    if (r.items.length) {
      html += '<div class="cwb-rk-hd">风险来源</div>';
      html += r.items.map(function (it) {
        return '<div class="cwb-rk-item"><b>+' + it.v + '</b> ' + escapeHtml(it.m) + '</div>';
      }).join('');
    } else {
      html += '<div class="cwb-rk-hd">风险来源</div><div class="cwb-rk-item">暂无，继续保持</div>';
    }

    if (RISK.signals.length) {
      html += '<div class="cwb-rk-hd">平台侧信号（这些最危险）</div>';
      html += RISK.signals.slice(-5).map(function (x) {
        return '<div class="cwb-rk-item bad">' + escapeHtml(x.m) + '</div>';
      }).join('');
    }

    if (RISK.restUntil && RISK.restUntil > Date.now()) {
      html += '<div class="cwb-rk-rest">休息中，还剩 '
        + Math.ceil((RISK.restUntil - Date.now()) / 60000) + ' 分钟自动继续</div>';
    }

    var box = document.getElementById('cwb-risk-list');
    if (box) box.innerHTML = html;
  }

  /* ---- 3) 课件 / 资料下载 + 打包 ZIP ---- */

  var ATT_SEL = [
    '.ans-attach-ct a', '.ans-attach-ct', '.attach a', '.fj a', '.zy_fj a',
    'a[href*="/ananas/"]', 'a[href*="/ueditor/"]', 'a[href*="/attachment/"]',
    'a[href$=".pdf"]', 'a[href*=".pdf?"]', 'a[href$=".doc"]', 'a[href$=".docx"]',
    'a[href$=".ppt"]', 'a[href$=".pptx"]', 'a[href$=".xls"]', 'a[href$=".xlsx"]',
    'a[href$=".zip"]', 'a[href$=".rar"]', 'a[href$=".txt"]', 'a[href$=".mp4"]'
  ].join(',');

  var LABEL_EXT = /\.(pdf|docx?|pptx?|xlsx?|zip|rar|7z|txt|md|csv|mp4|avi|mov|png|jpe?g|gif)$/i;

  function fileNameFrom(url, label) {
    var base = '';
    try {
      base = decodeURIComponent((new URL(url, location.href).pathname.split('/').pop() || ''));
    } catch (e) {}
    var lab = String(label || '').replace(/[\\/:*?"<>|\r\n\t]+/g, '_').replace(/^[.\s]+|[.\s]+$/g, '').slice(0, 60);

    // 标签本身就是文件名时优先用它：学习通的 href 常常是 hash/数字 id，存下来没法看
    var name = '';
    if (lab && LABEL_EXT.test(lab)) name = lab;
    else if (base && /\.[a-z0-9]{2,5}$/i.test(base)) name = base;
    else if (lab) name = lab;
    else name = base;

    if (!name) name = 'file_' + Date.now();
    if (!/\.[a-z0-9]{2,5}$/i.test(name)) {
      var m = base.match(/\.([a-z0-9]{2,5})$/i);
      name += m ? '.' + m[1] : '.bin';
    }
    // 防 ZIP 条目路径穿越：解压时 ../ 会写到上级目录，控制字符会毁掉文件名
    name = name
      .replace(/[\u0000-\u001f\u007f]/g, '')
      .replace(/[\\/]/g, '_')
      .replace(/\.{2,}/g, '.')
      .replace(/^[.\s]+/, '')
      .slice(0, 80);
    if (!name || name === '.') name = 'file_' + Date.now();
    return name;
  }

  function scanMaterials() {
    var out = [], seen = {};
    var nodes = qsa(ATT_SEL);
    for (var i = 0; i < nodes.length; i++) {
      var el = nodes[i];
      if (isOwn(el)) continue;
      var a = (el.tagName === 'A') ? el : (el.querySelector && el.querySelector('a[href]'));
      var href = a ? (a.getAttribute('href') || '') : (el.getAttribute('data-url') || '');
      if (!href || /^(javascript|#|mailto|tel):/i.test(href)) continue;
      var abs;
      try { abs = new URL(href, location.href).href; } catch (e) { continue; }
      if (seen[abs]) continue;
      seen[abs] = 1;
      var label = text(a || el) || (a && a.getAttribute('title')) || '';
      out.push({ url: abs, name: fileNameFrom(abs, label), label: label.slice(0, 50) });
    }
    return out;
  }

  var CRC_TABLE = (function () {
    var t = new Uint32Array(256);
    for (var n = 0; n < 256; n++) {
      var c = n;
      for (var k = 0; k < 8; k++) c = (c & 1) ? (0xEDB88320 ^ (c >>> 1)) : (c >>> 1);
      t[n] = c >>> 0;
    }
    return t;
  })();

  function crc32(u8) {
    var c = 0xFFFFFFFF;
    for (var i = 0; i < u8.length; i++) c = CRC_TABLE[(c ^ u8[i]) & 0xFF] ^ (c >>> 8);
    return (c ^ 0xFFFFFFFF) >>> 0;
  }

  // 只做 store（不压缩）：够用、无依赖、任何解压软件都认
  function makeZip(files) {
    var enc = new TextEncoder();
    var parts = [], central = [], offset = 0;
    for (var i = 0; i < files.length; i++) {
      var f = files[i];
      var nameU8 = enc.encode(f.name);
      var data = f.data || new Uint8Array(0);
      var crc = crc32(data);

      var lh = new Uint8Array(30 + nameU8.length);
      var dv = new DataView(lh.buffer);
      dv.setUint32(0, 0x04034b50, true);
      dv.setUint16(4, 20, true);
      dv.setUint16(6, 0x0800, true);   // UTF-8 文件名
      dv.setUint16(8, 0, true);
      dv.setUint16(10, 0, true);
      dv.setUint16(12, 0, true);
      dv.setUint32(14, crc, true);
      dv.setUint32(18, data.length, true);
      dv.setUint32(22, data.length, true);
      dv.setUint16(26, nameU8.length, true);
      dv.setUint16(28, 0, true);
      lh.set(nameU8, 30);
      parts.push(lh, data);

      var ch = new Uint8Array(46 + nameU8.length);
      var cv = new DataView(ch.buffer);
      cv.setUint32(0, 0x02014b50, true);
      cv.setUint16(4, 20, true);
      cv.setUint16(6, 20, true);
      cv.setUint16(8, 0x0800, true);
      cv.setUint16(10, 0, true);
      cv.setUint16(12, 0, true);
      cv.setUint16(14, 0, true);
      cv.setUint32(16, crc, true);
      cv.setUint32(20, data.length, true);
      cv.setUint32(24, data.length, true);
      cv.setUint16(28, nameU8.length, true);
      cv.setUint16(30, 0, true);
      cv.setUint16(32, 0, true);
      cv.setUint16(34, 0, true);
      cv.setUint16(36, 0, true);
      cv.setUint32(38, 0, true);
      cv.setUint32(42, offset, true);
      ch.set(nameU8, 46);
      central.push(ch);

      offset += lh.length + data.length;
    }

    var cdSize = central.reduce(function (a, b) { return a + b.length; }, 0);
    var eocd = new Uint8Array(22);
    var ev = new DataView(eocd.buffer);
    ev.setUint32(0, 0x06054b50, true);
    ev.setUint16(8, files.length, true);
    ev.setUint16(10, files.length, true);
    ev.setUint32(12, cdSize, true);
    ev.setUint32(16, offset, true);

    var all = parts.concat(central, [eocd]);
    var total = all.reduce(function (a, b) { return a + b.length; }, 0);
    var out = new Uint8Array(total), pos = 0;
    for (var j = 0; j < all.length; j++) { out.set(all[j], pos); pos += all[j].length; }
    return new Blob([out], { type: 'application/zip' });
  }

  function saveBlob(blob, name) {
    var url = URL.createObjectURL(blob);
    var a = document.createElement('a');
    a.href = url;
    a.download = name;
    a.style.display = 'none';
    document.body.appendChild(a);
    a.click();
    setTimeout(function () {
      try { URL.revokeObjectURL(url); a.remove(); } catch (e) {}
    }, 8000);
  }

  function fetchBin(url) {
    return new Promise(function (resolve, reject) {
      if (!/^https?:\/\//i.test(String(url))) { reject(new Error('仅支持 http(s) 链接')); return; }
      if (typeof GM_xmlhttpRequest === 'function') {
        GM_xmlhttpRequest({
          method: 'GET', url: url, responseType: 'arraybuffer', timeout: 180000,
          onload: function (r) {
            if (r.status >= 200 && r.status < 300) {
              resolve(new Uint8Array(r.response));
            } else {
              reject(new Error('HTTP ' + r.status));
            }
          },
          onerror: function () { reject(new Error('网络错误')); },
          ontimeout: function () { reject(new Error('超时')); }
        });
      } else {
        fetch(url, { credentials: 'include' })
          .then(function (r) {
            if (!r.ok) throw new Error('HTTP ' + r.status);
            return r.arrayBuffer();
          })
          .then(function (b) { resolve(new Uint8Array(b)); })
          .catch(function (e) { reject(new Error(e.message || '网络错误')); });
      }
    });
  }

  function fmtSize(n) {
    if (n < 1024) return n + 'B';
    if (n < 1048576) return (n / 1024).toFixed(1) + 'KB';
    return (n / 1048576).toFixed(1) + 'MB';
  }

  function courseName() {
    var el = qs('.course-name, .courseName, .tit, h1, .title');
    var t = el ? text(el) : '';
    t = t.replace(/[\\/:*?"<>|\s]+/g, '_').slice(0, 40);
    return t || ('资料_' + new Date().toISOString().slice(0, 10));
  }

  var matBusy = false;

  async function downloadAll() {
    if (matBusy) { log('正在打包，别急', 'warn'); return; }
    var list = scanMaterials();
    if (!list.length) { log('本页没扫到课件 / 附件链接', 'warn'); return; }

    matBusy = true;
    log('扫到 ' + list.length + ' 个资料，开始下载…');
    var MAX_FILE = 80 * 1024 * 1024;      // 单文件 80MB
    var MAX_TOTAL = 300 * 1024 * 1024;    // 整包 300MB
    var totalBytes = 0;
    var files = [], ok = 0, fail = 0, used = {};
    for (var i = 0; i < list.length; i++) {
      var it = list[i];
      var nm = it.name;
      if (used[nm]) {
        var dot = nm.lastIndexOf('.');
        nm = (dot > 0 ? nm.slice(0, dot) + '_' + used[it.name] : nm + '_' + used[it.name])
          + (dot > 0 ? nm.slice(dot) : '');
      }
      used[it.name] = (used[it.name] || 0) + 1;
      try {
        var u8 = await fetchBin(it.url);
        if (!u8.length) throw new Error('空文件');
        if (u8.length > MAX_FILE) throw new Error('超过单文件 80MB 上限，跳过');
        if (totalBytes + u8.length > MAX_TOTAL) {
          log('已达 300MB 总量上限，剩余文件不再下载', 'warn');
          break;
        }
        totalBytes += u8.length;
        files.push({ name: nm, data: u8 });
        ok++;
        log('✓ ' + nm + ' (' + fmtSize(u8.length) + ')');
      } catch (e) {
        fail++;
        log('× ' + nm + '：' + e.message, 'warn');
      }
    }
    if (!files.length) {
      log('全部下载失败：链接可能已过期或需要重新登录', 'err');
      matBusy = false;
      return;
    }
    try {
      var bank = exportBank(true);
      if (bank) files.push({ name: '题库_' + new Date().toISOString().slice(0, 10) + '.json', data: new TextEncoder().encode(bank) });
    } catch (e) {}

    var name = (CFG.zipName || courseName()) + '.zip';
    saveBlob(makeZip(files), name);
    log('打包完成：' + ok + ' 个文件' + (fail ? '，失败 ' + fail : '') + ' → ' + name, 'ok');
    matBusy = false;
  }

  /* ---- 4) 答案解析回填 + 题库 ---- */

  var answerBank = (function () {
    var arr = store.get('answers', []) || [];
    return {
      push: function (rec) {
        arr.push(rec);
        if (arr.length > 600) arr.splice(0, arr.length - 600);
        store.set('answers', arr);
      },
      all: function () { return arr.slice(); },
      size: function () { return arr.length; },
      clear: function () { arr = []; store.set('answers', []); }
    };
  })();

  function injectTip(box, r) {
    if (!CFG.answerTip) return;
    try {
      if (!box.querySelector('[data-cwb-tip]')) {
        var d = box.ownerDocument.createElement('div');
        d.setAttribute('data-cwb-tip', '1');
        d.textContent = 'AI：' + (r.parsed.answer || []).join(',')
          + (r.parsed.reason ? ' · ' + r.parsed.reason : '');
        d.style.cssText = 'margin:6px 0 0;padding:3px 8px;font-size:12px;line-height:1.5;'
          + 'color:#0a6b2e;background:rgba(46,160,67,.10);border-left:3px solid #2ea043;border-radius:4px;';
        box.appendChild(d);
      }
    } catch (e) {}
  }

  function recordAnswer(box, r) {
    var q = boxText(box).slice(0, 300);   // 先取题干：贴完标签 text() 就带上解析了
    injectTip(box, r);
    // 一致度低于 60% 的不进题库：宁可下次再算，也别把错的背下来
    if (r.votes > 1 && (r.conf || 0) < 0.6) return;
    try {
      answerBank.push({
        q: q,
        opts: (r.opts || []).map(function (o) { return stripLabel(text(o)); }).slice(0, 10),
        a: (r.parsed.answer || []).join(','),
        why: r.parsed.reason || '',
        url: location.href.slice(0, 200),
        t: Date.now()
      });
      var bn = document.getElementById('cwb-bank-n');
      if (bn) bn.textContent = answerBank.size();
    } catch (e) {}
  }

  // 导入题库 JSON（自己导出的、或别人分享的都能吃）
  function importBank(text) {
    var j = null;
    try { j = JSON.parse(String(text || '')); } catch (e) { return { added: 0, err: 'JSON 解析失败' }; }
    var items = Array.isArray(j) ? j : (j && j.items) || [];
    if (!items.length) return { added: 0, err: '没有 items 数组' };
    var n = 0;
    for (var i = 0; i < items.length; i++) {
      var it = items[i];
      if (!it || !it.q || !it.a) continue;
      answerBank.push({
        q: String(it.q).slice(0, 300),
        opts: (it.opts || []).map(function (x) { return String(x); }).slice(0, 10),
        a: String(it.a),
        why: it.why || '',
        t: Date.now()
      });
      n++;
    }
    var bn = document.getElementById('cwb-bank-n');
    if (bn) bn.textContent = answerBank.size();
    return { added: n };
  }

  // 一键体检：答不上来时，先看这一屏就知道卡在哪
  function selfCheck() {
    var boxes = [];
    try { boxes = collectQuestions(); } catch (e) { boxes = []; }
    var optCounts = boxes.map(function (b) {
      try { return findOptions(b).length; } catch (e) { return 0; }
    });
    var noOpt = optCounts.filter(function (n) { return n === 0; }).length;
    // 0 选项不一定是 bug：填空题、简答题本来就没有选项。分开算，别把正常情况报成故障。
    var fillN = 0, realNoOpt = 0, realIdx = [];
    for (var fi = 0; fi < boxes.length; fi++) {
      if (optCounts[fi]) continue;
      var ft = boxText(boxes[fi]);
      var isFill = /填空|简答|问答|论述|_{4,}|______/.test(ft);
      if (!isFill) {
        try { isFill = !!boxes[fi].querySelector('textarea, input[type="text"], input:not([type])'); } catch (e) {}
      }
      if (isFill) fillN++; else { realNoOpt++; if (realIdx.length < 3) realIdx.push(fi); }
    }
    var garbleN = 0;
    try {
      garbleN = boxes.filter(function (b) { return !!garbleInfo(b); }).length;
    } catch (e) { garbleN = 0; }

    log('—— 体检 ——', '');
    log('平台 ' + AD.name + ' · ' + location.hostname + (FRAME.isTop ? '' : '（子帧）'));
    log('题目 ' + boxes.length + ' 道，选项识别 ' + (optCounts.join(' / ') || '—')
      + (realNoOpt ? '（' + realNoOpt + ' 道疑似漏认）' : '')
      + (fillN ? '（' + fillN + ' 道填空/简答，本来没选项）' : ''), realNoOpt ? 'warn' : 'ok');
    // 漏认的把题干开头打出来：一眼能看出是「自绘组件」还是「整题都是图」
    for (var ri = 0; ri < realIdx.length; ri++) {
      var bi = realIdx[ri], bx = boxes[bi];
      var bt = boxText(bx).replace(/\s+/g, ' ');
      var hasImg = false, hasCv = false;
      try {
        hasImg = !!bx.querySelector('img');
        hasCv = !!bx.querySelector('canvas');
      } catch (e) {}
      log('  第 ' + (bi + 1) + ' 题 0 选项' + (hasImg ? ' · 含图片' : '') + (hasCv ? ' · 含 canvas' : '')
        + '：' + bt.slice(0, 40), 'warn');
    }
    if (garbleN) {
      log('  → ' + garbleN + ' 道题的题干套了非系统字体（字体反爬），抓到的是替换字：'
        + '模型只能按上下文猜，正确率会明显下降', 'warn');
    }
    log('通道 ' + usableProviders().length + ' 可用 / ' + (CFG.pool || []).length + ' 总'
      + ' · 题库 ' + answerBank.size() + ' 条 · 缓存 ' + answerCache.size() + ' 条');
    log('精度 ' + (CFG.answerMode === 'fast' ? '快速 1 次' : CFG.answerMode === 'strict' ? '稳妥 5 次' : '均衡 3 次')
      + ' · 乱序投票 ' + (CFG.voteShuffle ? '开' : '关')
      + ' · 交叉验证 ' + (CFG.crossModel ? '开' : '关')
      + ' · 判分回填 ' + (CFG.learnFromMark ? '开' : '关'));
    if (!usableProviders().length) log('  → ' + providerProblem(), 'warn');
    log('跨域帧 ' + Object.keys(FRAME.peers).length + ' 个 · 页面注入 '
      + (bridge.ok ? '可用' : (bridge.tried ? '被 CSP 拦，已降级为本地派发' : '未尝试')));
    if (realNoOpt) {
      log('  → 漏认选项的题：先手动点一次——能选中就是选择器问题（把该题容器 HTML 发我适配）；'
        + '选项是图片/canvas 的脚本点不了，只能人工', 'warn');
    }
    log('—— 体检结束 ——', '');
  }

  /* ---- 诊断请求：把「模型调用失败」拆成能照做的结论 ---- */

  async function diagnose() {
    var ups = usableProviders();
    if (!ups.length) { log('没有可用通道：' + providerProblem(), 'err'); return; }
    var p = ups[0];
    log('—— 诊断 ——', '');
    log('通道「' + p.name + '」' + p.base + ' · 模型 ' + (p.model || '—')
      + (p.key ? ' · Key …' + String(p.key).slice(-4) : ' · 无 Key'));

    var url = String(p.base).replace(/\/+$/, '') + '/chat/completions';
    var headers = { 'Content-Type': 'application/json' };
    if (p.key) headers['Authorization'] = 'Bearer ' + p.key;
    var body = JSON.stringify({
      model: p.model, temperature: 0, max_tokens: 64,
      messages: [{ role: 'user', content: '只输出一行 JSON：{"answer":["A"]}' }]
    });

    var t0 = Date.now();
    try {
      var raw = await reqRaw({ method: 'POST', url: url, headers: headers, body: body, timeout: 30000 });
      log('HTTP 200 · ' + (Date.now() - t0) + 'ms · 原始返回：'
        + String(raw).replace(/\s+/g, ' ').slice(0, 280), 'ok');
      try {
        var c = pickContent(raw);
        log('提取到的正文：' + (c ? String(c).replace(/\s+/g, ' ').slice(0, 160) : '（空）'), c ? 'ok' : 'err');
        var pa = parseAnswer(c);
        log('解析结果：answer=' + JSON.stringify(pa.answer) + ' reason=' + JSON.stringify(pa.reason).slice(0, 60),
          pa.answer.length ? 'ok' : 'err');
        if (!pa.answer.length) log('  → 返回内容里找不到选项字母：多半是模型没按要求输出 JSON，换模型或改提示词', 'warn');
      } catch (e2) {
        log('响应结构异常：' + e2.message, 'err');
      }
    } catch (e) {
      var msg = String(e.message || e).slice(0, 300);
      log('失败 · ' + (Date.now() - t0) + 'ms · ' + msg, 'err');
      var k = classify(msg);
      log('判断：' + (k === 'auth' ? 'Key 无效或没权限 —— 去服务商控制台确认 Key、模型是否开通'
        : k === 'quota' ? '额度/频率限制 —— 换一家通道，或等 1~10 分钟'
          : k === 'server' ? '对方服务异常 —— 稍后重试或换一家'
            : k === 'network' ? '网络不通 —— 检查 Base URL；浏览器直连有 CORS 限制，油猴用 GM_xmlhttpRequest 可绕开'
              : '看上面的原文 —— 常见是模型 ID 写错、Base 多了或少了 /v1、路径重复'), 'warn');
    }
    log('—— 诊断结束 ——', '');
  }

  /* ---- 判分回填：平台给出「正确答案：B」时，把真值写回题库 ---- */

  function harvestMarks() {
    if (!CFG.learnFromMark) return 0;
    var boxes = [];
    try { boxes = collectQuestions(); } catch (e) { return 0; }
    var fixed = 0;
    for (var i = 0; i < boxes.length; i++) {
      var b = boxes[i];
      var m = boxText(b).match(/正确答案\s*[:：]?\s*([A-Ha-h](?:\s*[,，、\/]\s*[A-Ha-h])*)/);
      if (!m) continue;
      var right = m[1].toUpperCase().replace(/[^A-H]/g, '');
      if (!right) continue;
      var key = questionKey(b);
      var mine = quizState.answers[key];
      if (mine && String(mine.a).replace(/[^A-H]/g, '') === right) continue;
      // 题干必须用「判分前」那份，否则题库 key 对不上，下次命中不了
      var q = quizState.qtext[key] || '';
      if (!q) continue;
      var opts = findOptions(b);
      answerBank.push({
        q: q.slice(0, 300),
        opts: optStrings(opts).slice(0, 10),
        a: right.split('').join(','),
        why: '平台判分回填',
        t: Date.now()
      });
      // 本地也改过来，卡片上直接显示真值
      if (mine) { mine.a = right.split('').join(','); mine.why = '平台判分回填'; }
      fixed++;
    }
    if (fixed) {
      log('平台判分回填 ' + fixed + ' 题正确答案，题库已更新', 'ok');
      renderQuizList(true);
    }
    return fixed;
  }

  /* ---- 准确率自检：拿 10 道有标准答案的题跑一遍当前通道 ---- */

  var ACC_SAMPLES = [
    { q: 'TCP 三次握手中，第二次握手发送的标志位是：', o: ['SYN', 'SYN+ACK', 'ACK', 'FIN'], a: [1] },
    { q: 'HTTP 状态码 404 表示：', o: ['服务器内部错误', '请求成功', '请求的资源不存在', '永久重定向'], a: [2] },
    { q: '下列哪个是私有 IP 地址？', o: ['8.8.8.8', '10.0.0.1', '172.15.0.1', '203.0.113.1'], a: [1] },
    { q: '二分查找的时间复杂度是：', o: ['O(n)', 'O(log n)', 'O(n log n)', 'O(1)'], a: [1] },
    { q: '以下哪些属于传输层协议？', o: ['TCP', 'UDP', 'IP', 'HTTP'], a: [0, 1] },
    { q: '进程是资源分配的基本单位。', o: ['正确', '错误'], a: [0] },
    { q: '在关系数据库中，主键可以为 NULL。', o: ['正确', '错误'], a: [1] },
    { q: '面向对象的三大基本特征是：', o: ['封装、继承、多态', '编译、链接、运行', '输入、处理、输出', '抽象、重载、覆盖'], a: [0] },
    { q: '光合作用的暗反应发生在：', o: ['类囊体薄膜', '细胞质基质', '叶绿体基质', '线粒体'], a: [2] },
    { q: '下列哪些属于操作系统？', o: ['Linux', 'Windows', 'MySQL', 'macOS'], a: [0, 1, 3] }
  ];

  async function accSelfTest() {
    if (isPaused()) { log('已暂停，先点「继续」', 'warn'); return; }
    var usable = usableProviders();
    if (!usable.length) { log('没有可用通道：' + providerProblem(), 'err'); return; }
    var total = ACC_SAMPLES.length, ok = 0, i;
    var per = voteCount();
    log('—— 准确率自检 · ' + total + ' 题 · 每题 ' + per + ' 次采样 ——');
    log('会消耗约 ' + (total * per) + ' 次模型调用，免 Key 通道可能要几分钟', 'warn');
    for (i = 0; i < total; i++) {
      var sm = ACC_SAMPLES[i];
      try {
        var r = await askEngine(sm.q, sm.o, sm.a.length > 1);
        var got = r.idxs.join(',');
        var want = sm.a.join(',');
        var hit = got === want;
        if (hit) ok++;
        log((hit ? '✓ ' : '✗ ') + (i + 1) + '. 答 ' + (got || '—') + ' / 应 ' + want
          + (r.votes > 1 ? '（' + r.votes + ' 票 · ' + Math.round(r.conf * 100) + '%）' : ''),
          hit ? 'ok' : 'warn');
      } catch (e) {
        log('✗ ' + (i + 1) + '. ' + String(e.message || e).slice(0, 60), 'err');
      }
    }
    var pct = Math.round(ok / total * 100);
    log('准确率 ' + ok + '/' + total + ' = ' + pct + '% · '
      + (pct >= 80 ? '良好，可以直接跑' : pct >= 60 ? '达到及格线，建议关键考试人工抽查'
        : '不及格：换更强的模型（如 DeepSeek/GLM-4-Plus），或把答题精度调到「稳妥」'),
      pct >= 60 ? 'ok' : 'err');
  }

  function exportBank(asString) {
    var all = answerBank.all();
    if (!all.length) {
      if (!asString) log('题库还是空的：先答几道题', 'warn');
      return asString ? '' : null;
    }
    var json = JSON.stringify({ version: VERSION, exported: new Date().toISOString(), count: all.length, items: all }, null, 2);
    if (asString) return json;
    saveBlob(new Blob([json], { type: 'application/json' }), '题库_' + new Date().toISOString().slice(0, 10) + '.json');
    log('已导出 ' + all.length + ' 条题库', 'ok');
    return json;
  }

  /* ---- 5) 考试模式 ---- */

  function isExamPage() {
    if (!CFG.examMode) return false;
    if (/exam|examination|ksmk|\/ks\//i.test(location.pathname + location.search)) return true;
    var t = pageText(2500);
    return /交卷|考试剩余|剩余时间|答题卡/.test(t);
  }

  function unansweredCount() {
    var boxes = collectQuestions();
    var n = 0;
    for (var i = 0; i < boxes.length; i++) {
      var b = boxes[i];
      var radios = b.querySelectorAll('input[type="radio"],input[type="checkbox"]');
      if (radios.length) {
        var any = false;
        for (var j = 0; j < radios.length; j++) if (radios[j].checked) { any = true; break; }
        if (!any && !b.querySelector('.answerBg.on,.answerBg.cur,.mark_answer.on')) n++;
      } else {
        var filled = false;
        var ins = b.querySelectorAll('textarea,input[type="text"],input:not([type])');
        for (var k = 0; k < ins.length; k++) {
          if (String(ins[k].value || '').trim()) { filled = true; break; }
        }
        if (!filled) n++;
      }
    }
    return n;
  }

  function examCheck() {
    var boxes = collectQuestions();
    if (!boxes.length) { log('当前页没检测到题目', 'warn'); return; }
    var left = unansweredCount();
    var t = pageText(3000);
    var m = t.match(/(?:剩余时间|倒计时|考试剩余)[:：\s]*([0-9]{1,3})[:：时]([0-9]{1,2})?/);
    var tm = m ? (m[1] + ' 分' + (m[2] ? ' ' + m[2] + ' 秒' : '')) : '';
    log('本页 ' + boxes.length + ' 题，未答 ' + left + ' 题' + (tm ? '，剩余 ' + tm : ''),
      left ? 'warn' : 'ok');
  }

  var nextQAt = 0;

  function gotoNextQuestion() {
    if (!CFG.autoNextQuestion || Date.now() - nextQAt < 4000) return false;
    if (isPaused()) return false;
    var words = ['下一题', '下一頁', '下一页', '下一道'];
    var cands = byText(words).filter(function (el) {
      var t = text(el).replace(/\s+/g, '');
      return t.length <= 6 && !DANGER_RE.test(t);
    });
    // 选择器兜底（学习通 #prevNextFocusNext / .nextDiv a）
    if (!cands.length) {
      var sels = '#prevNextFocusNext,.nextDiv a,[class*="nextQuestion"],[class*="next-topic"]';
      cands = qsa(sels).filter(visible).filter(function (el) {
        return !DANGER_RE.test(text(el));
      });
    }
    if (!cands.length) return false;
    nextQAt = Date.now();
    if (clickEl(cands[0])) {
      log('→ 已点下一题', 'ok');
      return true;
    }
    return false;
  }

  /* ---- 6) 总进度：章节 65% + 视频 20% + 答题 15% ---- */

  function renderProgress() {
    var pctEl = document.getElementById('cwb-prog-pct');
    if (!pctEl) return;

    var ch = chapterStats();
    var v = videoState.el;
    var vp = (v && isFinite(v.duration) && v.duration > 0)
      ? Math.max(0, Math.min(1, v.currentTime / v.duration)) : 0;
    var qt = quizState.total || 0;
    var qd = quizState.count || 0;
    var qp = qt ? Math.max(0, Math.min(1, qd / qt)) : 0;

    var chP = ch.total ? ch.done / ch.total : 0;
    var pct;
    if (ch.total) pct = chP * 0.65 + vp * 0.2 + qp * 0.15;
    else pct = Math.max(vp, qp);
    pct = Math.max(0, Math.min(1, pct));

    pctEl.textContent = Math.round(pct * 100) + '%';

    var fill = document.getElementById('cwb-prog-fill');
    if (fill) {
      fill.style.width = (pct * 100).toFixed(1) + '%';
      fill.classList.toggle('warn', isPaused());
    }

    var txt = document.getElementById('cwb-prog-txt');
    if (txt) {
      var ast = CFG.autopilot ? autoStats() : null;
      txt.textContent = isPaused() ? '已暂停'
        : CFG.autopilot ? ('巡航中 · 任务 ' + ast.done + '/' + ast.total + ' · 已翻 ' + (CFG.autoPages || 0) + ' 页')
          : (qt && qd >= qt) ? ('答题完成 ' + qd + '/' + qt + (quizState.failed ? ' · 失败 ' + quizState.failed : ''))
            : ch.total ? ('章节 ' + ch.done + '/' + ch.total + (ch.done >= ch.total ? ' · 全部完成' : ''))
              : (vp ? '视频播放中' : '待开始');
    }

    var e1 = document.getElementById('cwb-prog-ch');
    if (e1) e1.textContent = ch.total ? '章节 ' + ch.done + '/' + ch.total : '章节 未识别';
    var e2 = document.getElementById('cwb-prog-vid');
    if (e2) e2.textContent = vp ? '视频 ' + Math.round(vp * 100) + '%' : '视频 待接管';
    var e3 = document.getElementById('cwb-prog-q');
    if (e3) e3.textContent = qt ? '答题 ' + qd + '/' + qt : '答题 待开始';
    touchUI();
  }

  /* ==========================================================
   * 7. 启动
   * ========================================================== */

  var started = false;

  /* ---- 周期任务统一入口 ----
   * 为什么不用裸 setInterval：
   *  1) 切到别的标签页时，浏览器只把定时器节流到 1 秒，DOM 扫描照跑 —— 白烧 CPU；
   *  2) 真人切走标签页，页面绝不会每 2.5 秒重扫一次题，这本身就是机器特征。
   * 所以后台降频到 1/4，回前台立刻补一拍（用户正看着，不该等一个周期）。
   */
  var TICKS = [];

  // 静默吞异常是排查噩梦：「刷到一半不动了」在日志里一个字都没有。
  // 这里留一个 20 条的环形缓冲，同类 60 秒只播报一次，避免刷屏。
  var ERRS = [];
  var errLastAt = 0;
  function noteErr(e, where) {
    var msg = (e && e.message) ? ((e.name ? e.name + ': ' : '') + e.message) : String(e);
    if (where) msg = where + ' · ' + msg;
    var now = Date.now();
    ERRS.push({ t: now, m: msg });
    if (ERRS.length > 20) ERRS.shift();
    if (now - errLastAt > 60000) {
      errLastAt = now;
      try { log('内部异常：' + msg + '（同类 60 秒内只提示一次，全部记录见 __cwbDebug.errs）', 'err'); } catch (x) {}
    }
  }

  // 自动化环境（Playwright/Selenium）里 document.hidden 恒为 true，但页面其实"在跑"，
  // 这时候降频只会让回归测试莫名超时。navigator.webdriver 是标准标志，真实用户浏览器为 false。
  function bgIdle() {
    try { if (navigator.webdriver) return false; } catch (e) {}
    return !!document.hidden;
  }

  function every(ms, fn, bgSlow, name) {
    var slow = Math.max(1, bgSlow || 4);
    var n = 0;
    var rec = { fn: fn, name: name || '', bgSlow: slow };
    rec.id = setInterval(function () {
      n++;
      if (bgIdle() && (n % slow)) return;
      try { fn(); } catch (e) { noteErr(e, name); }
    }, ms);
    TICKS.push(rec);
    return rec.id;
  }
  try {
    document.addEventListener('visibilitychange', function () {
      if (document.hidden || (function () { try { return !!navigator.webdriver; } catch (e) { return false; } })()) return;
      TICKS.forEach(function (t, i) {
        setTimeout(function () { try { t.fn(); } catch (e) {} }, i * 120);
      });
    });
  } catch (e) {}

  var autoJumped = { url: '', at: 0 };

  function boot() {
    if (started) return;
    started = true;
    // 同一个 window 只允许注入一份：脚本被重复安装/被平台二次加载时，
    // 两份会各建一个面板、各答一遍题（日志成对出现就是这么来的）
    try {
      if (window.__cwbBooted) return;
      window.__cwbBooted = 1;
    } catch (e) {}

    // 跨域帧：只有顶层帧出 UI，子帧干活并上报
    bridgeInit();
    if (FRAME.isTop) buildUI();
    log('已加载 · ' + AD.name + ' · v' + VERSION + (FRAME.isTop ? '' : '（子帧）'));

    // 解除复制粘贴：iframe 会后加载，隔几秒补一遍（WeakSet 去重，不会重复绑）
    if (CFG.unlockPaste) {
      unlockPaste();
      every(5000, unlockPaste, 2, 'unlockPaste');
    }

    // 验证码 / 登录失效守卫
    startGuard();

    // 总进度：2 秒刷一次，纯读内存状态，不扫 DOM
    if (FRAME.isTop || FRAME.solo) {
      renderProgress();
      every(2000, renderProgress, 1, 'renderProgress');
    }

    if (CFG.videoAutoPlay || CFG.videoNext) videoLoop();

    // 调试钩子：控制台里 __cwbDebug.loop / .auto / .quiz 能直接看运行时状态
    try {
      window.__cwbDebug = {
        version: VERSION, CFG: CFG, RISK: RISK, LOOP: LOOP, AUTO: AUTO,
        quiz: quizState, pace: PACE,
        riskScore: riskScore, pageBusy: pageBusy, navTo: navTo,
        confirmArrival: confirmArrival, planTasks: planTasks,
        nextTask: nextTask, riskPaceWait: riskPaceWait, riskGateModel: riskGateModel,
        collectQuestions: collectQuestions, invalidateQs: invalidateQs, qmemo: QMEMO, qk: QK,
        questionKey: questionKey, stemText: stemText,
        allDocs: allDocs, qsa: qsa, docs: DOCS,
        voteBudget: voteBudget, tallyMultiWithConf: tallyMultiWithConf, mapConfToIdx: mapConfToIdx,
        crossCheckPage: crossCheckPage, xcheck: XCHECK, parseXCheck: parseXCheck,
        matchXCheckRow: matchXCheckRow, xcheckStemScore: xcheckStemScore,
        buildXCheckPrompt: buildXCheckPrompt, askEngine: askEngine, parseAnswer: parseAnswer,
        renderQuizList: renderQuizList, renderBadges: function () { try { return uiHooks.badges && uiHooks.badges(true); } catch (e) {} },
        log: log, applyTheme: applyTheme, wantDark: wantDark, pageBgLuma: pageBgLuma,
        every: every, ticks: TICKS, errs: ERRS
      };
    } catch (e) {}

    // 上一次巡航跳转到底到没到：到 = 才算完成，没到 = 记一次失败（下次换目标）
    if (CFG.autopilot || CFG.autoPending) {
      try { confirmArrival(); } catch (e) {}
    }

    // 章节扫描：识别课程、记进度、当前节已刷过就自动跳
    setTimeout(function () {
      var items = scanChapters();
      if (!items.length) { renderCourse(); return; }

      // 子帧且父帧在线 → 只上报，不抢着做决定，避免父子各跳一次
      var workerOnly = (!FRAME.isTop && FRAME.parentAlive && !FRAME.solo);
      var st = chapterStats();
      log('章节：' + st.done + ' / ' + st.total + ' 已完成' + (chapterTree.source === 'remote' ? '（目录来自跨域帧）' : ''));
      if (!workerOnly) recordProgress();

      var cur = chapterTree.cursor;
      var now = Date.now();
      var sameUrl = (autoJumped.url === location.href);
      var canJump = CFG.chapterSkip && cur >= 0 && items[cur].done && (!sameUrl || now - autoJumped.at > 30000);
      if (canJump && !workerOnly) {
        var hasUnfinished = items.some(function (x) { return !x.done; });
        if (hasUnfinished) {
          autoJumped.url = location.href;
          autoJumped.at = now;
          if (LOOP.chapter.cursor === cur && now - LOOP.chapter.at < 120000) LOOP.chapter.n++;
          else { LOOP.chapter.cursor = cur; LOOP.chapter.n = 1; }
          LOOP.chapter.at = now;
          log('当前节已刷过，自动跳到下一个未完成', 'warn');
          gotoNextUnfinished();
          return;
        }
      }
      if (workerOnly) bridgePost(window.parent, { type: 'state', snap: frameSnapshot() });
    }, 4000);

    if (CFG.quizAuto) {
      // 等页面渲染完先扫一次（有视频也照扫，题目常在视频下方/弹层）
      setTimeout(function () {
        if (collectQuestions().length) { runQuiz(false, { silent: true }); return; }
        // 本页没题但接了子帧 → 让子帧各自读题，别直接放弃
        var n = FRAME.isTop ? broadcastCmd('quiz', { submit: false }) : 0;
        if (n) log('本页无题，已通知 ' + n + ' 个子帧各自作答', 'ok');
        else log('本页暂无题目，盯着页面，出现题目就自动答');
      }, 3500);
    }

    // 常驻哨兵：题目晚渲染 / 后填 Key / 局部刷新，全靠它兜住。
    // 以前只在 boot 扫一次，页面 3.5 秒后才出题就永远不答了。
    every(2500, quizTick, 1, 'quizTick');

    // 巡航：每 2.5 秒问一次「本页还有活吗」，没活就翻页
    every(2500, autoStep, 1, 'autoStep');

    // 风控守则：每 10 秒自评一次，高就踩刹车
    try { startRisk(); } catch (e) {}
    every(5000, renderRisk, 2, 'renderRisk');

    // 题目卡片：3 秒刷一次（比进度条慢，collectQuestions 不便宜）
    if (FRAME.isTop || FRAME.solo) {
      setTimeout(function () { try { renderQuizList(true); } catch (e) {} }, 2000);
      every(3000, renderQuizList, 4, 'renderQuizList');
      // 判分回填：平台出分后页面上会有「正确答案：X」，抓到就修正题库
      every(6000, harvestMarks, 1, 'harvestMarks');
    }
    if (CFG.autopilot) {
      AUTO.startedAt = Date.now();
      AUTO.idleSince = 0;
      setTimeout(function () {
        if (!CFG.autopilot) return;
        planTasks(true);
        var st = autoStats();
        log('巡航恢复：任务 ' + st.done + '/' + st.total + ' · 已翻 ' + (CFG.autoPages || 0) + ' 页', 'ok');
      }, 2000);
    }
  }

  if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', boot);
  } else {
    boot();
  }

  // SPA 路由变化重扫（学习通/智慧树切章节不刷新页面）
  var lastHref = location.href;
  var routePending = null;
  setInterval(function () {
    if (location.href === lastHref) return;
    lastHref = location.href;
    quizState.done = {};
    quizState.answers = {};
    quizState.count = 0;
    quizState.failedKeys = [];
    quizState.failed = 0;
    qlist.sig = '';
    invalidateQs();          // 换页了，题目扫描结果作废（SPA 换页 URL 会变但 DOM 元素还在，isConnected 拦不住）
    HUNT.seen = {};
    HUNT.round = 0;
    HUNT.awaitUntil = 0;
    HUNT.total = 0;          // 换页重新给点击预算
    HUNT.warned = false;
    HUNT.stallSince = 0;
    if (HUNT.tried && typeof WeakSet === 'function') HUNT.tried = new WeakSet();
    AUTO.startedAt = Date.now();     // 换了页，单页停留计时重来
    AUTO.idleSince = 0;
    AUTO.navTo = '';
    quizWatch.lastSig = '';
    log('页面切换，重新扫描');
    if (isPaused()) return;                    // 暂停中只清状态，不干活
    if (quizState.running) {
      // 上一页的并发池还在跑，硬起会撞 running 锁导致新页永远不答
      clearTimeout(routePending);
      routePending = setTimeout(function () {
        if (!quizState.running && !isPaused() && CFG.quizAuto) runQuiz(false, { silent: true });
      }, 3000);
      return;
    }
    setTimeout(function () {
      if (isPaused()) return;
      scanChapters(true);
      recordProgress();
      renderCourse();
      if (CFG.autopilot) planTasks(true);
      if (CFG.quizAuto) runQuiz(false, { silent: true });
    }, 2500);
  }, 1500);

  if (typeof GM_registerMenuCommand === 'function') {
    GM_registerMenuCommand('读题并作答', function () { runQuiz(false); });
    GM_registerMenuCommand('接管当前视频', function () {
      var v = findVideo();
      if (v) { videoState.el = null; bindVideo(v); }
    });
  }

})();
