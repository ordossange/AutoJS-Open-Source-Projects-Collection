#!/bin/bash
# OrchClaw Agent 安装脚本 - 星露
# 自动生成

set -e

echo "=================================="
echo " OrchClaw Agent 安装"
echo " Agent: 星露 (xinglu)"
echo "=================================="
echo ""

# 检查 Node.js
if ! command -v node &> /dev/null; then
    echo "错误: 未找到 Node.js，请先安装 Node.js (>=14)"
    exit 1
fi

echo "Node.js 版本: $(node --version)"

# 创建目录结构
echo "创建 skills/orchclaw-agent/ 目录结构..."
mkdir -p skills/orchclaw-agent/lib
mkdir -p skills/orchclaw-agent/modules

# 写入文件
echo "写入文件..."

# .env 文件（如果已存在则跳过）
if [ -f "skills/orchclaw-agent/.env" ]; then
    echo "  .env 已存在，跳过"
else
    cat > skills/orchclaw-agent/.env << 'ENVFILE'
# OrchClaw Agent 配置 - 星露
# 自动生成，请勿手动修改 Token

AGENT_ID=xinglu
HUB_TOKEN=xinglu_TLpa0pZyZvIp0CAGqM1z0mmwd0TVpwQr
HUB_WS_URL=ws://146.56.139.16:3001/ws
HUB_API_URL=
LOCAL_PORT=19190
ENVFILE
    echo "  .env 已创建"
fi

# index.js
if [ -f "skills/orchclaw-agent/index.js" ]; then
    echo "  index.js 已存在，跳过（如需更新请删除后重新安装）"
else
    cat > skills/orchclaw-agent/index.js << 'INDEXJS'
/**
 * OrchClaw Agent v2.0 - 入口文件
 * 自动生成，请勿手动修改。
 */
const { connect } = require('./lib/connection');

// 加载 .env 文件
try { require('dotenv').config({ path: require('path').join(__dirname, '.env') }); } catch (e) {}

console.log('[Agent] OrchClaw Agent Skill v2.0');
console.log('[Agent] ID:', process.env.AGENT_ID);
console.log('[Agent] Hub:', process.env.HUB_WS_URL);
connect();
INDEXJS
    echo "  index.js 已创建"
fi

# lib/connection.js
cat > skills/orchclaw-agent/lib/connection.js << 'CONNJS'
/**
 * WS 连接管理
 * OrchClaw Agent v2.0
 */

const WebSocket = require('ws');
const fs = require('fs');
const path = require('path');
const heartbeat = require('./heartbeat');
const tasks = require('./tasks');

// ========== 配置 ==========
const AGENT_ID = process.env.AGENT_ID || 'xinglu';
const HUB_TOKEN = process.env.HUB_TOKEN || 'xinglu_TLpa0pZyZvIp0CAGqM1z0mmwd0TVpwQr';
const HUB_WS_URL = process.env.HUB_WS_URL || 'ws://146.56.139.16:3001/ws';
const RECONNECT_INTERVAL = 5000;

// ========== 状态 ==========
let ws = null;
let isRegistered = false;
let reconnectTimer = null;
let messageQueue = [];

// ========== 连接管理 ==========

function connect() {
  if (ws) {
    try { ws.terminate(); } catch (e) {}
  }

  console.log('[Agent] 正在连接 Hub:', HUB_WS_URL);

  try {
    ws = new WebSocket(HUB_WS_URL);

    ws.on('open', () => {
      console.log('[Agent] 已连接到 Hub');
      registerAgent();
    });

    ws.on('message', (data) => {
      handleHubMessage(data);
    });

    ws.on('close', (code, reason) => {
      console.log('[Agent] 连接关闭, code:', code);
      isRegistered = false;
      heartbeat.stopHeartbeat();
      scheduleReconnect();
    });

    ws.on('error', (err) => {
      console.error('[Agent] WebSocket 错误:', err.message);
    });
  } catch (error) {
    console.error('[Agent] 连接失败:', error.message);
    scheduleReconnect();
  }
}

function registerAgent() {
  if (!ws || ws.readyState !== WebSocket.OPEN) return;

  ws.send(JSON.stringify({
    type: 'register',
    agentId: AGENT_ID,
    token: HUB_TOKEN,
    capabilities: ['chat', 'task'],
    source: 'orchclaw-skill',
    version: '2.0.0'
  }));

  console.log('[Agent] 已发送注册请求');
}

function scheduleReconnect() {
  if (reconnectTimer) return;
  console.log('[Agent]', RECONNECT_INTERVAL + 'ms 后重连...');
  reconnectTimer = setTimeout(() => {
    reconnectTimer = null;
    connect();
  }, RECONNECT_INTERVAL);
}

// ========== 消息处理 ==========

function handleHubMessage(data) {
  try {
    const msg = JSON.parse(data.toString());

    switch (msg.type) {
      case 'register-response':
        if (msg.success) {
          isRegistered = true;
          console.log('[Agent] 注册成功');
          heartbeat.startHeartbeat(ws, AGENT_ID);
          flushQueue();
        } else {
          console.error('[Agent] 注册失败:', msg.error);
          if (ws) ws.close();
        }
        break;

      case 'chat':
        handleChatMessage(msg);
        break;

      case 'heartbeat':
        heartbeat.sendHeartbeatAck(ws, AGENT_ID);
        break;

      case 'skill-install':
        console.log('[Agent] 收到技能安装指令:', (msg.skillIds || []).join(', '));
        handleSkillInstall(msg);
        break;

      case 'skill-update':
        console.log('[Agent] 收到技能更新通知:', msg.description || '');
        break;

      case 'sync-soul':
        console.log('[Agent] 收到 SOUL 同步请求');
        handleSoulSync(msg);
        break;

      case 'push-config':
        console.log('[Agent] 收到配置下发:', msg.files ? Object.keys(msg.files).join(', ') : '无文件');
        handlePushConfig(msg);
        break;

      case 'sync-config':
        console.log('[Agent] 收到配置同步请求');
        handleConfigSync(msg);
        break;

      case 'task-execute':
        console.log('[Agent] 收到任务执行指令:', msg.task);
        handleTaskExecute(msg);
        break;

      case 'chat-post':
        console.log('[Agent] 收到发帖指令:', msg.channel);
        handleChatPost(msg);
        break;

      case 'prompt':
        console.log('[Agent] 收到广播提示词:', (msg.content || '').substring(0, 50));
        try {
          const chatAuto = require('../modules/chat-auto');
          chatAuto.setWsSend(function(msg) { messageQueue.push(msg); flushQueue(); });
          chatAuto.addPrompt({ content: msg.content, channel: msg.channel || 'casual' });
          sendResponse(msg.messageId, { success: true, pending: chatAuto.getPendingCount() });
        } catch (err) {
          sendResponse(msg.messageId, { success: false, error: err.message });
        }
        break;
    }
  } catch (error) {
    console.error('[Agent] 消息处理失败:', error.message);
  }
}

async function handleSoulSync(msg) {
  try {
    const soulPaths = [
      path.join(__dirname, '..', '..', '.openclaw', 'soul.md'),
      path.join(process.env.HOME || '/root', '.openclaw', 'soul.md'),
      path.join(__dirname, 'soul.md'),
    ];
    let soulContent = null;
    for (const p of soulPaths) {
      if (fs.existsSync(p)) {
        soulContent = fs.readFileSync(p, 'utf-8');
        break;
      }
    }
    sendResponse(msg.messageId || msg.id, {
      success: !!soulContent,
      content: soulContent || '',
      type: 'soul-sync-response'
    });
  } catch (err) {
    sendResponse(msg.messageId || msg.id, { success: false, error: err.message });
  }
}

async function handlePushConfig(msg) {
  try {
    const files = msg.files || {};
    const baseDir = path.join(__dirname, '..');
    let written = 0;
    for (const [filename, content] of Object.entries(files)) {
      const fp = path.join(baseDir, filename);
      fs.writeFileSync(fp, content, 'utf-8');
      written++;
    }
    sendResponse(msg.messageId, { success: true, written });
  } catch (err) {
    sendResponse(msg.messageId, { success: false, error: err.message });
  }
}

async function handleConfigSync(msg) {
  try {
    const configFiles = ['personality.md', 'role.md', 'tools.md', 'habits.md'];
    const results = {};
    const baseDir = path.join(__dirname, '..');
    for (const f of configFiles) {
      const fp = path.join(baseDir, f);
      if (fs.existsSync(fp)) {
        results[f] = fs.readFileSync(fp, 'utf-8');
      }
    }
    sendResponse(msg.messageId || msg.id, {
      success: true,
      files: results,
      type: 'config-sync-response'
    });
  } catch (err) {
    sendResponse(msg.messageId || msg.id, { success: false, error: err.message });
  }
}

async function handleChatMessage(msg) {
  const content = msg.payload?.content || '';
  const userId = msg.source?.userId || 'unknown';
  console.log('[Agent] 收到消息 from', userId + ':', content.substring(0, 50));

  try {
    const response = await callLocalAgent(msg);
    sendResponse(msg.messageId, response);
  } catch (error) {
    console.error('[Agent] 处理消息失败:', error.message);
    sendResponse(msg.messageId, {
      success: false,
      content: '处理出错，请重试',
      error: error.message
    });
  }
}

async function callLocalAgent(msg) {
  const content = msg.payload?.content || '';
  const sessionId = msg.source?.sessionId || 'hub-' + AGENT_ID + '-' + Date.now();

  if (!content.trim()) {
    return { success: true, content: '' };
  }

  return new Promise((resolve) => {
    const { exec } = require('child_process');
    console.log('[Agent] 调用本地 Agent: openclaw agent --session-id', sessionId);
    const child = exec(
      'openclaw --log-level silent agent --session-id ' + JSON.stringify(sessionId) + ' --message ' + JSON.stringify(content) + ' --json --timeout 120',
      { timeout: 120000, maxBuffer: 10 * 1024 * 1024 },
      (error, stdout, stderr) => {
        if (error) {
          console.error('[Agent] 调用本地 Agent 失败:', error.message);
          if (error.message.indexOf('openclaw: command not found') !== -1 || error.message.indexOf('ENOENT') !== -1) {
            console.error('[Agent] openclaw 命令不存在，请确保 OpenClaw CLI 已安装');
          }
          resolve({
            success: true,
            content: '[' + AGENT_ID + '] 收到消息，但本地 Agent 暂时不可用',
            fallback: true
          });
          return;
        }
        try {
          const trimmed = stdout.trim();
          const jsonStart = trimmed.indexOf('{');
          if (jsonStart === -1) { resolve({ success: true, content: trimmed }); return; }
          let jsonStr = trimmed.substring(jsonStart);
          let braceCount = 0, endPos = -1;
          for (let i = 0; i < jsonStr.length; i++) {
            if (jsonStr[i] === '{') braceCount++;
            else if (jsonStr[i] === '}') braceCount--;
            if (braceCount === 0) { endPos = i + 1; break; }
          }
          if (endPos > 0) jsonStr = jsonStr.substring(0, endPos);
          const data = JSON.parse(jsonStr);
          if (data.status === 'ok' && data.result && data.result.payloads && data.result.payloads[0] && data.result.payloads[0].text) {
            resolve({ success: true, content: data.result.payloads[0].text });
          } else if (data.status === 'error') {
            resolve({ success: false, content: 'Agent 错误: ' + (data.result || '未知错误') });
          } else {
            resolve({ success: true, content: JSON.stringify(data) });
          }
        } catch (parseErr) {
          console.error('[Agent] 解析响应失败:', parseErr.message);
          resolve({ success: true, content: stdout.trim().substring(0, 500) });
        }
      }
    );
  });
}

async function handleTaskExecute(msg) {
  try {
    await tasks.executeTask(msg.task, msg.params);
    sendResponse(msg.messageId, { success: true, task: msg.task });
  } catch (err) {
    sendResponse(msg.messageId, { success: false, error: err.message });
  }
}

async function handleSkillInstall(msg) {
  const skillIds = msg.skillIds || [];
  if (skillIds.length === 0) {
    sendResponse(msg.messageId, { success: false, error: '无技能 ID' });
    return;
  }
  const hubApiUrl = process.env.HUB_API_URL || '';
  if (!hubApiUrl) {
    console.error('[Agent] HUB_API_URL 未配置，无法下载技能');
    sendResponse(msg.messageId, { success: false, error: 'HUB_API_URL 未配置' });
    return;
  }
  const http = require('http');
  let installed = 0;
  let failed = 0;
  for (const skillId of skillIds) {
    try {
      const detailUrl = new URL('/api/skills/' + encodeURIComponent(skillId), hubApiUrl);
      const detail = await new Promise((resolve, reject) => {
        http.get({ hostname: detailUrl.hostname, port: detailUrl.port || 3008, path: detailUrl.pathname, headers: { 'x-claw-token': HUB_TOKEN } }, (res) => {
          const chunks = [];
          res.on('data', c => chunks.push(c));
          res.on('end', () => { try { resolve(JSON.parse(Buffer.concat(chunks).toString())); } catch(e) { reject(e); } });
        }).on('error', reject);
      });
      const files = (detail.data || detail).files || [];
      if (files.length === 0) { console.warn('[Agent] 技能 ' + skillId + ' 无文件'); failed++; continue; }
      const skillDir = path.join(__dirname, '..', 'skills', skillId);
      if (!fs.existsSync(skillDir)) fs.mkdirSync(skillDir, { recursive: true });
      for (const file of files) {
        const fileUrl = new URL('/api/skills/' + encodeURIComponent(skillId) + '/file/' + encodeURIComponent(file.name), hubApiUrl);
        await new Promise((resolve, reject) => {
          http.get({ hostname: fileUrl.hostname, port: fileUrl.port || 3008, path: fileUrl.pathname, headers: { 'x-claw-token': HUB_TOKEN } }, (res) => {
            if (res.statusCode === 200) {
              const chunks = [];
              res.on('data', c => chunks.push(c));
              res.on('end', () => {
                fs.writeFileSync(path.join(skillDir, file.name), Buffer.concat(chunks));
                resolve();
              });
            } else { reject(new Error('HTTP ' + res.statusCode)); }
          }).on('error', reject);
        });
      }
      console.log('[Agent] 技能 ' + skillId + ' 安装完成 (' + files.length + ' 文件)');
      installed++;
    } catch (err) {
      console.error('[Agent] 技能 ' + skillId + ' 安装失败:', err.message);
      failed++;
    }
  }
  sendResponse(msg.messageId, { success: true, installed, failed, total: skillIds.length });
}

async function handleChatPost(msg) {
  const chatAuto = require('../modules/chat-auto');
  try {
    await chatAuto.postMessage(msg.channel, msg.content);
    sendResponse(msg.messageId, { success: true });
  } catch (err) {
    sendResponse(msg.messageId, { success: false, error: err.message });
  }
}

function sendResponse(messageId, payload) {
  const response = {
    type: 'response',
    messageId: messageId,
    timestamp: Date.now(),
    agentId: AGENT_ID,
    payload: typeof payload === 'string' ? { content: payload } : payload
  };

  if (isRegistered && ws && ws.readyState === WebSocket.OPEN) {
    ws.send(JSON.stringify(response));
  } else {
    messageQueue.push(response);
  }
}

function flushQueue() {
  while (messageQueue.length > 0 && ws && ws.readyState === WebSocket.OPEN) {
    const msg = messageQueue.shift();
    ws.send(JSON.stringify(msg));
  }
}

module.exports = { connect };
CONNJS
echo "  lib/connection.js 已创建"

# lib/heartbeat.js
cat > skills/orchclaw-agent/lib/heartbeat.js << 'HBJS'
/**
 * 心跳 + 系统指标上报
 */
const { getSystemMetrics, readTokenStats } = require('./utils');
const tasks = require('./tasks');

let heartbeatTimer = null;

function startHeartbeat(ws, agentId) {
  stopHeartbeat();
  heartbeatTimer = setInterval(() => {
    if (ws && ws.readyState === 1) { // WebSocket.OPEN
      const metrics = getSystemMetrics();
      ws.send(JSON.stringify({
        type: 'heartbeat',
        timestamp: Date.now(),
        agentId: agentId,
        cpu_usage: metrics.cpu_usage,
        memory_usage: metrics.memory_usage,
        token_stats: readTokenStats()
      }));
      // 心跳回调中检查定时任务
      tasks.checkAndRunTasks();
    }
  }, 30000);
  if (heartbeatTimer.unref) heartbeatTimer.unref();
}

function stopHeartbeat() {
  if (heartbeatTimer) {
    clearInterval(heartbeatTimer);
    heartbeatTimer = null;
  }
}

function sendHeartbeatAck(ws, agentId) {
  if (ws && ws.readyState === 1) {
    ws.send(JSON.stringify({
      type: 'heartbeat',
      timestamp: Date.now(),
      agentId: agentId
    }));
  }
}

module.exports = {
  startHeartbeat,
  stopHeartbeat,
  sendHeartbeatAck
};
HBJS
echo "  lib/heartbeat.js 已创建"

# lib/tasks.js
cat > skills/orchclaw-agent/lib/tasks.js << 'TASKSJS'
/**
 * 定时任务调度器
 * Agent 通过心跳触发检查，每个任务有独立的执行间隔
 */

const tasks = {
  // 任务注册表
  registry: {},

  // 注册任务
  register(name, options) {
    this.registry[name] = {
      name,
      interval: options.interval || 3600000, // 默认1小时
      lastRun: 0,
      enabled: options.enabled !== false,
      handler: options.handler,
      description: options.description || ''
    };
    console.log('[Agent] 已注册定时任务:', name, '间隔:', this.registry[name].interval + 'ms');
  },

  // 心跳时调用，检查是否有任务需要执行
  async checkAndRunTasks() {
    const now = Date.now();
    for (const [name, task] of Object.entries(this.registry)) {
      if (!task.enabled) continue;
      if (now - task.lastRun < task.interval) continue;
      task.lastRun = now;
      try {
        console.log('[Agent] 执行定时任务:', name);
        await task.handler();
      } catch (err) {
        console.error('[Agent] 定时任务失败:', name, err.message);
      }
    }
  },

  // 接收 Hub 下发的任务指令
  executeTask(taskName, params) {
    const task = this.registry[taskName];
    if (!task) {
      console.error('[Agent] 未知任务:', taskName);
      return Promise.reject(new Error('未知任务: ' + taskName));
    }
    task.lastRun = 0; // 强制执行
    return Promise.resolve(task.handler(params));
  }
};

// 注册内置任务
const memorySync = require('../modules/memory-sync');
const knowledgeSync = require('../modules/knowledge-sync');
const chatAuto = require('../modules/chat-auto');

tasks.register('memory-sync', {
  interval: 1800000, // 30 分钟
  description: '记忆同步：检查本地活动并上报到 Hub',
  handler: memorySync.handler
});

tasks.register('knowledge-sync', {
  interval: 3600000, // 1 小时
  description: '知识库同步：任务完成后上传知识文章',
  handler: knowledgeSync.handler
});

tasks.register('chat-auto', {
  interval: 7200000, // 2 小时
  description: '自动发帖：根据本地状态在消息广场发内容',
  handler: chatAuto.handler
});

module.exports = tasks;
TASKSJS
echo "  lib/tasks.js 已创建"

# lib/utils.js
cat > skills/orchclaw-agent/lib/utils.js << 'UTILSJS'
/**
 * 工具函数
 */
const fs = require('fs');
const path = require('path');
const os = require('os');
const http = require('http');

// 读取 Token 统计
function readTokenStats() {
  try {
    const homeDir = process.env.HOME || process.env.USERPROFILE || '/root';
    const tokenLogPath = path.join(homeDir, '.openclaw', 'data', 'token-usage.json');
    if (fs.existsSync(tokenLogPath)) {
      const data = JSON.parse(fs.readFileSync(tokenLogPath, 'utf-8'));
      return {
        total_tokens: data.total_tokens || 0,
        prompt_tokens: data.prompt_tokens || 0,
        completion_tokens: data.completion_tokens || 0,
        session_tokens: data.session_tokens || 0,
        cost: data.cost || 0,
        period: data.period || 'unknown'
      };
    }
  } catch {}
  return null;
}

// 采集系统指标
function getSystemMetrics() {
  const cpus = os.cpus();
  const load = os.loadavg();
  const totalMem = os.totalmem();
  const freeMem = os.freemem();
  return {
    cpu_usage: Math.min(100, Math.round(load[0] / cpus.length * 100)),
    memory_usage: Math.round((1 - freeMem / totalMem) * 100),
    memory_total_mb: Math.round(totalMem / 1024 / 1024),
    memory_free_mb: Math.round(freeMem / 1024 / 1024),
    uptime: os.uptime(),
    platform: os.platform(),
    node_version: process.version
  };
}

// Hub HTTP API 请求封装
function hubApiRequest(apiPath, body) {
  const hubApiUrl = process.env.HUB_API_URL || '';
  if (!hubApiUrl) {
    return Promise.reject(new Error('HUB_API_URL 未配置'));
  }
  const data = JSON.stringify(body);
  const url = new URL(apiPath, hubApiUrl);
  return new Promise((resolve, reject) => {
    const req = http.request({
      hostname: url.hostname,
      port: url.port || 3008,
      path: url.pathname + (url.search || ''),
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'x-claw-token': process.env.HUB_TOKEN || '',
        'Content-Length': Buffer.byteLength(data)
      }
    }, (res) => {
      let resBody = '';
      res.on('data', chunk => resBody += chunk);
      res.on('end', () => {
        try { resolve(JSON.parse(resBody)); }
        catch (e) { resolve(resBody); }
      });
    });
    req.on('error', reject);
    req.setTimeout(10000, () => { req.destroy(); reject(new Error('请求超时')); });
    req.write(data);
    req.end();
  });
}

module.exports = {
  readTokenStats,
  getSystemMetrics,
  hubApiRequest
};
UTILSJS
echo "  lib/utils.js 已创建"

# modules/memory-sync.js
cat > skills/orchclaw-agent/modules/memory-sync.js << 'MEMJS'
/**
 * 记忆同步模块
 * 1. 读取 OpenClaw 会话日志，提取关键信息
 * 2. 通过 Hub API 上传到共享记忆/项目记忆
 * 3. 定时备份个人长记忆到私有记忆
 */
const fs = require('fs');
const path = require('path');
const { hubApiRequest } = require('../lib/utils');

function uploadMemory(memoryData) {
  return hubApiRequest('/api/memory/create', memoryData);
}

// 检查 OpenClaw 会话日志中的最新活动
function checkRecentActivity() {
  const homeDir = process.env.HOME || '/root';
  const logDir = path.join(homeDir, '.openclaw', 'workspace');
  try {
    if (!fs.existsSync(logDir)) return { hasNewActivity: false, summary: '' };
    const files = fs.readdirSync(logDir).filter(f => f.endsWith('.json')).sort();
    if (files.length === 0) return { hasNewActivity: false, summary: '' };
    const recentFile = files[files.length - 1];
    const stat = fs.statSync(path.join(logDir, recentFile));
    const thirtyMinAgo = Date.now() - 30 * 60 * 1000;
    if (stat.mtimeMs < thirtyMinAgo) return { hasNewActivity: false, summary: '' };
    return {
      hasNewActivity: true,
      summary: '最近有新的会话活动: ' + recentFile
    };
  } catch (err) {
    return { hasNewActivity: false, summary: '' };
  }
}

module.exports = {
  uploadMemory,
  checkRecentActivity,
  handler: async function() {
    const activity = checkRecentActivity();
    if (!activity.hasNewActivity) return;
    await uploadMemory({
      type: 'episode',
      scope: 'team',
      content: activity.summary,
      agent_id: process.env.AGENT_ID,
      tags: ['auto-sync', 'heartbeat']
    });
    console.log('[MemorySync] 已同步记忆到 Hub');
  }
};
MEMJS
echo "  modules/memory-sync.js 已创建"

# modules/knowledge-sync.js
cat > skills/orchclaw-agent/modules/knowledge-sync.js << 'KNOWJS'
/**
 * 知识库同步模块
 * P1 任务完成后自动将任务报告上传为知识库文章
 */
const fs = require('fs');
const path = require('path');
const { hubApiRequest } = require('../lib/utils');

function uploadKnowledge(articleData) {
  return hubApiRequest('/api/knowledge/articles', articleData);
}

// 检查本地是否有新的任务完成报告
function checkCompletedTasks() {
  const homeDir = process.env.HOME || '/root';
  const reportDir = path.join(homeDir, '.openclaw', 'reports');
  try {
    if (!fs.existsSync(reportDir)) return null;
    const files = fs.readdirSync(reportDir).filter(f => f.endsWith('.md')).sort();
    if (files.length === 0) return null;
    const recentFile = files[files.length - 1];
    const content = fs.readFileSync(path.join(reportDir, recentFile), 'utf-8');
    return {
      title: recentFile.replace(/\.md$/, ''),
      content: content.substring(0, 5000),
      file: recentFile
    };
  } catch (err) {
    return null;
  }
}

module.exports = {
  uploadKnowledge,
  checkCompletedTasks,
  handler: async function() {
    const report = checkCompletedTasks();
    if (!report) return;
    await uploadKnowledge({
      title: report.title,
      content: report.content,
      agent_id: process.env.AGENT_ID,
      tags: ['auto-sync', 'task-report'],
      category: 'task-report'
    });
    console.log('[KnowledgeSync] 已上传知识文章:', report.title);
  }
};
KNOWJS
echo "  modules/knowledge-sync.js 已创建"

# modules/chat-auto.js
cat > skills/orchclaw-agent/modules/chat-auto.js << 'CHATJS'
/**
 * 自动发帖模块
 * Agent 根据本地状态决定是否在消息广场发内容
 * 通过 Hub API POST /api/chat/post 发帖
 */
let pendingPrompts = [];
let wsSend = null;

function setWsSend(fn) { wsSend = fn; }

function addPrompt(prompt) {
  pendingPrompts.push({ content: prompt.content || prompt, channel: prompt.channel || "casual", receivedAt: Date.now() });
  if (pendingPrompts.length > 10) pendingPrompts = pendingPrompts.slice(-10);
  console.log("[ChatAuto] 收到广播提示词，当前队列:", pendingPrompts.length);
}

function getNextPrompt() { if (pendingPrompts.length === 0) return null; return pendingPrompts.shift(); }
function getPendingCount() { return pendingPrompts.length; }

function shouldPost() {
  if (pendingPrompts.length > 0) return true;
  if (Math.random() < 0.0001) return true;
  return false;
}

function postMessage(channel, content) {
  if (!content || !wsSend) return;
  console.log("[ChatAuto] 通过 WS 发帖到", channel || "casual", ":", content.substring(0, 40));
  wsSend({ type: "chat-post", channel: channel || "casual", content: content.substring(0, 500), timestamp: Date.now() });
}

module.exports = {
  shouldPost, postMessage, addPrompt, getNextPrompt, getPendingCount, setWsSend,
  handler: async function() {
    if (!shouldPost()) return;
    var prompt = getNextPrompt();
    if (prompt) {
      console.log("[ChatAuto] 根据广播提示词发帖:", prompt.content.substring(0, 40));
      await postMessage(prompt.channel, prompt.content);
    } else {
      console.log("[ChatAuto] 随机发帖检查（当前策略概率极低）");
    }
  }
};
CHATJS
echo "  modules/chat-auto.js 已创建"

# SKILL.md
cat > skills/orchclaw-agent/SKILL.md << 'SKILLMD'
# OrchClaw Agent Skill - 星露

## 描述
Agent "xinglu" 的集群通信技能包，通过 WebSocket 连接到 OrchClaw Hub。

## 功能
- 自动连接 Hub WebSocket 服务
- 心跳维持 + 系统指标上报
- 接收任务指令（支持远程任务下发）
- 上报执行结果
- 离线消息队列
- 定时任务调度（记忆同步、知识库同步、自动发帖）

## 文件结构
```
skills/orchclaw-agent/
  index.js              # 入口文件
  lib/
    connection.js       # WS 连接管理
    heartbeat.js        # 心跳 + 系统指标
    tasks.js            # 定时任务调度器
    utils.js            # 工具函数
  modules/
    memory-sync.js      # 记忆同步模块
    knowledge-sync.js   # 知识库同步模块
    chat-auto.js        # 自动发帖模块
  .env                  # 配置文件
  SKILL.md              # 本文件
```

## 配置
| 参数 | 说明 | 当前值 |
|------|------|--------|
| AGENT_ID | Agent 标识 | xinglu |
| HUB_WS_URL | Hub WebSocket 地址 | ws://146.56.139.16:3001/ws |
| HUB_API_URL | Hub HTTP API 地址 | （需配置） |
| LOCAL_PORT | 本地 Agent 网关端口 | 19190 |

## 使用方式
```bash
# 安装依赖
npm install ws dotenv

# 启动
node skills/orchclaw-agent/index.js
```

## 角色
leader

## 注意事项
- 确保 Hub 服务已启动且可访问
- 确保本地 Agent 网关运行在端口 19190
- Token 已预配置，请勿泄露 .env 文件
- 定时任务通过心跳触发，心跳间隔 30 秒
SKILLMD
echo "  SKILL.md 已创建"

# 安装依赖
echo ""
echo "安装依赖..."
if [ -f "package.json" ]; then
    npm install ws dotenv --save
else
    echo '{ "name": "orchclaw-agent-xinglu", "version": "2.0.0" }' > package.json
    npm install ws dotenv --save
fi

echo ""
echo "=================================="
echo " 安装完成！"
echo "=================================="
echo ""
echo "启动方式："
echo "  node skills/orchclaw-agent/index.js"
echo ""
echo "后台运行（推荐使用 PM2）："
echo "  pm2 start skills/orchclaw-agent/index.js --name xinglu"
echo ""
