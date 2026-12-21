'use strict';

/**
 * 进程生命周期:在途工作登记 + 优雅停机(drain)。
 *
 * 为什么:pm2 restart 默认 1.6 秒就 SIGKILL,已被 worker 认领、正在向 GPO 提交的出款会被拦腰打断
 * (2026-09-05 三次部署各打断 2~4 笔,其中一笔最后转人工)。"部署前查在途为 0"救不了:查的是合并那一刻,
 * 真正重启在 2 分多钟后。所以进程自己要会:收到 SIGTERM → 不再认领新任务 → 等在途跑完(有上限)→ 再退出。
 *
 * 用法:
 *   lifecycle.track(label, promise)   登记一件在途工作(worker 每笔任务、任何"打断会留坏账"的操作)
 *   lifecycle.isDraining()            认领入口在开始新工作前先问一句
 *   lifecycle.drain(timeoutMs)        等所有在途结束;超时返回 { done:false, remaining:[labels] }
 */

const inflight = new Map();   // id → { label, startedAt }
let seq = 0;
let draining = false;

function isDraining() { return draining; }
function inflightCount() { return inflight.size; }
function inflightLabels() { return [...inflight.values()].map((x) => x.label); }

/**
 * 先占位、后干活。占位与"是否在排水"的判断在**同一个同步块**里完成:
 * drain() 一旦开始,begin() 就再也发不出新的占位。
 *
 * 为什么需要它而不是只在动手前查一次 isDraining():worker 的 processOne 在"检查"和"登记"之间
 * 隔着一次数据库往返(claimNextTask)。只查一次的话,一个已经越过检查、正卡在认领里的 processOne
 * 会让 drain() 看到 inflight=0 立刻返回 done —— 而那笔任务在库里已经是 running,
 * 紧接着就要向 GPO 提交。进程这时退出,就是本 PR 要消灭的那种坏账:钱可能已经出去,状态停在 running。
 * 窗口宽度 = 一次认领的耗时,平时几毫秒,库一慢就拉长 —— 而"部署"和"库慢"本来就容易同时发生。
 *
 * 返回 null = 正在排水,调用方不要开始新工作。
 */
function begin(label) {
  if (draining) return null;
  const id = ++seq;
  inflight.set(id, { label: String(label), startedAt: Date.now() });
  return {
    id,
    // 认领之前不知道任务号,认到了再把名字换成 task#…,超时告警才点得出名
    label(next) { const e = inflight.get(id); if (e) e.label = String(next); },
    end() { inflight.delete(id); },
  };
}

function track(label, promise) {
  const id = ++seq;
  inflight.set(id, { label: String(label), startedAt: Date.now() });
  return Promise.resolve(promise).finally(() => { inflight.delete(id); });
}

// 开始排水:标记 draining(认领入口据此拒绝新工作),然后等在途归零或超时。
async function drain(timeoutMs) {
  draining = true;
  const t0 = Date.now();
  while (inflight.size > 0 && Date.now() - t0 < timeoutMs) {
    await new Promise((r) => setTimeout(r, 200));
  }
  return { done: inflight.size === 0, remaining: inflightLabels(), waitedMs: Date.now() - t0 };
}

module.exports = { begin, track, isDraining, inflightCount, inflightLabels, drain };
