// 免 Key 通道实测：逐个打 /models 与 /chat/completions，看谁真的不填 Key 就能用
// 用法：node tools/probe.js [--chat]
const https = require('https');
const http = require('http');

const TARGETS = [
  // ---- 已知免 Key 候选 ----
  { id: 'pollinations', name: 'Pollinations', base: 'https://text.pollinations.ai/openai', model: 'openai' },
  { id: 'pollinations-alt', name: 'Pollinations(alt)', base: 'https://text.pollinations.ai', model: 'openai' },

  // ---- 脚本内 20 家预设 ----
  { id: 'zhipu', name: '智谱 GLM', base: 'https://open.bigmodel.cn/api/paas/v4', model: 'glm-4-flash' },
  { id: 'siliconflow', name: '硅基流动', base: 'https://api.siliconflow.cn/v1', model: 'Qwen/Qwen3-8B' },
  { id: 'modelscope', name: '魔搭 ModelScope', base: 'https://api-inference.modelscope.cn/v1', model: 'Qwen/Qwen3-8B' },
  { id: 'spark', name: '讯飞星火', base: 'https://spark-api-open.xf-yun.com/v1', model: 'lite' },
  { id: 'qianfan', name: '百度千帆', base: 'https://qianfan.baidubce.com/v2', model: 'ernie-speed-128k' },
  { id: 'dashscope', name: '阿里百炼', base: 'https://dashscope.aliyuncs.com/compatible-mode/v1', model: 'qwen-plus' },
  { id: 'deepseek', name: 'DeepSeek', base: 'https://api.deepseek.com/v1', model: 'deepseek-chat' },
  { id: 'ark', name: '火山方舟', base: 'https://ark.cn-beijing.volces.com/api/v3', model: 'doubao-seed-1-6-flash' },
  { id: 'moonshot', name: 'Kimi', base: 'https://api.moonshot.cn/v1', model: 'moonshot-v1-8k' },
  { id: 'sensenova', name: '商汤日日新', base: 'https://api.sensenova.cn/compatible-mode/v1', model: 'SenseChat-5' },
  { id: 'hunyuan', name: '腾讯混元', base: 'https://api.hunyuan.cloud.tencent.com/v1', model: 'hunyuan-lite' },
  { id: 'minimax', name: 'MiniMax', base: 'https://api.minimax.chat/v1', model: 'abab6.5s-chat' },
  { id: 'miaowu', name: '妙悟 AI', base: 'https://api.miaowu.ai/v1', model: 'miaowu-chat' },
  { id: 'miaowu2', name: '妙悟(备选1)', base: 'https://miaowu.ai/v1', model: 'miaowu-chat' },
  { id: 'miaowu3', name: '妙悟(备选2)', base: 'https://api.miaowu.cn/v1', model: 'miaowu-chat' },
  { id: 'miaowu4', name: '妙悟(备选3)', base: 'https://api.mwai.cc/v1', model: 'miaowu-chat' },
  { id: 'openrouter', name: 'OpenRouter', base: 'https://openrouter.ai/api/v1', model: 'meta-llama/llama-3.3-70b-instruct:free' },
  { id: 'groq', name: 'Groq', base: 'https://api.groq.com/openai/v1', model: 'llama-3.3-70b-versatile' },
  { id: 'cerebras', name: 'Cerebras', base: 'https://api.cerebras.ai/v1', model: 'llama3.1-8b' },
  { id: 'github', name: 'GitHub Models', base: 'https://models.inference.ai.azure.com', model: 'gpt-4o-mini' },
  { id: 'nvidia', name: 'NVIDIA NIM', base: 'https://integrate.api.nvidia.com/v1', model: 'meta/llama-3.1-8b-instruct' },
  { id: 'together', name: 'Together', base: 'https://api.together.xyz/v1', model: 'meta-llama/Llama-3.3-70B-Instruct-Turbo-Free' },
  { id: 'ollama', name: '本地 Ollama', base: 'http://127.0.0.1:11434/v1', model: 'qwen2.5:7b' }
];

const TIMEOUT = 12000;

function req(method, url, body, headers) {
  return new Promise((resolve) => {
    let u;
    try { u = new URL(url); } catch (e) { return resolve({ ok: false, status: 0, err: 'bad url' }); }
    const mod = u.protocol === 'http:' ? http : https;
    const data = body ? Buffer.from(JSON.stringify(body)) : null;
    const h = Object.assign({ 'User-Agent': 'study-auto-probe/1.0', Accept: 'application/json' }, headers || {});
    if (data) { h['Content-Type'] = 'application/json'; h['Content-Length'] = data.length; }

    const t0 = Date.now();
    const r = mod.request({
      method, hostname: u.hostname, port: u.port || (u.protocol === 'http:' ? 80 : 443),
      path: u.pathname + u.search, headers: h, timeout: TIMEOUT
    }, (res) => {
      let buf = '';
      res.setEncoding('utf8');
      res.on('data', (c) => { buf += c; });
      res.on('end', () => resolve({
        ok: res.statusCode >= 200 && res.statusCode < 300,
        status: res.statusCode, body: buf.slice(0, 4000), ms: Date.now() - t0
      }));
    });
    r.on('timeout', () => { r.destroy(); resolve({ ok: false, status: 0, err: 'timeout', ms: Date.now() - t0 }); });
    r.on('error', (e) => resolve({ ok: false, status: 0, err: e.code || e.message, ms: Date.now() - t0 }));
    if (data) r.write(data);
    r.end();
  });
}

function shortErr(r) {
  if (r.err) return r.err;
  const b = String(r.body || '');
  try {
    const j = JSON.parse(b);
    const m = (j.error && (j.error.message || j.error.code)) || j.message || j.msg || '';
    if (m) return 'HTTP ' + r.status + ' · ' + String(m).slice(0, 70);
  } catch (e) {}
  return 'HTTP ' + r.status + ' · ' + b.replace(/\s+/g, ' ').slice(0, 60);
}

async function main() {
  const doChat = process.argv.includes('--chat');
  const rows = [];

  const queue = TARGETS.slice();
  const workers = [];
  const N = 6;

  for (let w = 0; w < N; w++) {
    workers.push((async () => {
      while (queue.length) {
        const t = queue.shift();
        const base = t.base.replace(/\/+$/, '');
        // 1) 模型列表（不填 Key）
        const m = await req('GET', base + '/models');
        const row = { id: t.id, name: t.name, base, model: t.model, models: m, chat: null };

        // 2) 对话（不填 Key）——只对 models 通了、或明确要测的做
        if (doChat) {
          const c = await req('POST', base + '/chat/completions', {
            model: t.model, max_tokens: 16, temperature: 0,
            messages: [{ role: 'user', content: '只回复两个字：可用' }]
          });
          row.chat = c;
        }
        rows.push(row);
      }
    })());
  }
  await Promise.all(workers);

  rows.sort((a, b) => (a.id < b.id ? -1 : 1));

  console.log('目标'.padEnd(22) + '模型列表'.padEnd(46) + '免Key对话');
  console.log('-'.repeat(100));
  for (const r of rows) {
    const mstr = r.models.ok
      ? '✓ 200 · ' + (r.models.ms + 'ms')
      : '✗ ' + shortErr(r.models);
    const cstr = r.chat ? (r.chat.ok ? '✓ 可答题' : '✗ ' + shortErr(r.chat)) : '—';
    console.log(r.name.padEnd(20) + mstr.slice(0, 44).padEnd(46) + cstr.slice(0, 40));
  }

  const freeModels = rows.filter((r) => r.models.ok).map((r) => r.name);
  const freeChat = rows.filter((r) => r.chat && r.chat.ok).map((r) => r.name);
  console.log('\n匿名可列模型：' + (freeModels.join('、') || '无'));
  if (doChat) console.log('免 Key 可对话：' + (freeChat.join('、') || '无'));

  // 把结果落一份 JSON，脚本里的「免 Key」标记据此更新
  require('fs').writeFileSync(
    require('path').join(__dirname, 'probe-result.json'),
    JSON.stringify(rows.map((r) => ({
      id: r.id, name: r.name, base: r.base,
      modelsStatus: r.models.status,
      modelsOk: r.models.ok,
      chatStatus: r.chat ? r.chat.status : null,
      chatOk: r.chat ? r.chat.ok : null,
      note: r.models.ok ? '匿名可列模型' : shortErr(r.models)
    })), null, 2)
  );
}

main();
