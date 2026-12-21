const mysql = require('mysql2/promise');
require('dotenv').config();

/**
 * 连接池。这里的三个超时/上限参数是 2026-09-06 事故的直接产物,改动前请先读完这段。
 *
 * 那天数据库主机内存耗尽卡死约 6 分钟,而业务中断了 20 分钟,三个进程全部要人工 pm2 restart 才活过来。
 * 多出来的时间不在库上,在应用连不回来:池的 queueLimit 是 0(无上限队列)、又没有任何获取连接的超时,
 * 于是库不可用时请求**不是失败,而是无限期排队** ——
 *   · 对调用方:挂死。PGPay 看到的是 15 秒超时而不是明确失败,它没法据此重试或转其他通道
 *   · 对监控:一切正常。/api/health 当时完全不查库,pm2、告警、部署观察期全绿而系统已死
 *   · 对恢复:库回来了也不自愈 —— 请求全卡在队列里,走不到"发现这条连接是坏的"那一步
 *
 * 三个参数各管一段,缺一个都会重新堵上:
 *   connectionLimit  同时可用的连接数。**不要为了"更安全"调大它** ——
 *                    事故当天实测 max_connections=200、A 上两个进程共 20 条,连接数从来不是瓶颈。
 *   connectTimeout   建立一条连接的上限。没有它,建连接这一步可以挂很久,队列照样排不空。
 *   queueLimit       队列满之后的新请求立刻失败,而不是无限期等下去。
 *
 * 为什么 queueLimit 取 25(≈ connectionLimit 的 2.5 倍):正常负载下队列几乎不排队
 * (实测峰值 263 笔/小时 ≈ 4.4 笔/分钟,而单条查询是毫秒级),25 已经覆盖突发;
 * 库真的不可用时,25 个在排 + 10 个在连,后面的请求会在 connectTimeout(3s)内被拒,
 * 而不是所有请求一起挂到上游超时。宁可明确失败,也不要假装还活着。
 */
const pool = mysql.createPool({
  host: process.env.DB_HOST || '127.0.0.1',
  port: Number(process.env.DB_PORT || 3306),
  user: process.env.DB_USER || 'root',
  password: process.env.DB_PASSWORD || '',
  database: process.env.DB_NAME || 'gpo_payout_gateway',
  waitForConnections: true,
  connectionLimit: Number(process.env.DB_POOL_SIZE) > 0 ? Number(process.env.DB_POOL_SIZE) : 10,
  queueLimit: Number(process.env.DB_QUEUE_LIMIT) >= 0 ? Number(process.env.DB_QUEUE_LIMIT) : 25,
  connectTimeout: Number(process.env.DB_CONNECT_TIMEOUT_MS) > 0 ? Number(process.env.DB_CONNECT_TIMEOUT_MS) : 3000,
  decimalNumbers: true,
  timezone: '+08:00'
});

/**
 * 上面那个 `timezone: '+08:00'` 只说了一半:它是**读**的规则 ——「服务端返回的
 * DATETIME 按 +08 解释」。它并不会让服务端**用** +08 去产出时间。
 *
 * 两边不一致时,库里读出来的每个时间都会偏,而且是**静默地**偏,一行报错都没有:
 *
 *   gpoProtocol.cachedSession    会话一建好就被判成早已过期 → 无限重登
 *                                (2026-09-07 那 1878 次 100005 就是这个形状)
 *   deposit.inConfirmWindow      出款确认窗口永远算已关闭 → 防同卡双请求双扣的闸门失效
 *   checkout.reviewSecondsLeft   取消复核页的倒计时永远是 0
 *
 * 前两个是**动钱**的判断。生产机的系统时区恰好是 +08 所以一直没显形,但那是运气 ——
 * 库一旦搬到别的机器、或者在 UTC 的 CI 容器里跑,判断就会集体反过来。
 *
 * 所以每条连接一建立就把会话时区钉到 +08:让「怎么解释」和「怎么产出」永远是同一个时区,
 * 不再依赖服务端自己在哪个时区。生产上这是个 no-op(本来就是 +08)。
 */
pool.on('connection', (conn) => {
  conn.query("SET SESSION time_zone='+08:00'", (err) => {
    if (err) {
      // 设不上不能装作没事:此后这条连接读出来的所有时间都可能偏,而且不会有别的报错。
      console.error(`[db] 无法把会话时区设为 +08:00(${err.message})—— 所有基于时间的判断都可能偏移`);
    }
  });
});

/**
 * 这次拿不到连接是"库不可用",还是别的 SQL 错误?
 * 队列满(ER_CON_COUNT_ERROR / "Queue limit reached")和连不上(ECONNREFUSED / ETIMEDOUT / 连接丢失)
 * 都属于前者 —— 调用方应该翻译成明确的 5xx 让上游去重试,而不是把裸的 mysql 错误栈丢给商户。
 */
function isDbUnavailable(err) {
  if (!err) return false;
  const code = String(err.code || '');
  const msg = String(err.message || '');
  return code === 'PROTOCOL_CONNECTION_LOST'
    || code === 'ECONNREFUSED' || code === 'ETIMEDOUT' || code === 'EHOSTUNREACH' || code === 'ENOTFOUND'
    || code === 'ER_CON_COUNT_ERROR' || code === 'PROTOCOL_SEQUENCE_TIMEOUT'
    || /queue limit reached|pool is closed|connect etimedout|can't connect|closed state/i.test(msg);
}

/**
 * readiness 探针用:真的碰一次库,带独立超时。
 * 超时必须比 connectTimeout 长一点(要覆盖"排队 + 建连接 + 一次往返"),但不能长到让探测自己变成挂死。
 */
async function ping(timeoutMs = 2000) {
  const t0 = Date.now();
  try {
    await Promise.race([
      pool.query('SELECT 1'),
      new Promise((_, reject) => setTimeout(() => reject(new Error(`db ping timeout after ${timeoutMs}ms`)), timeoutMs)),
    ]);
    return { ok: true, latency_ms: Date.now() - t0 };
  } catch (e) {
    return { ok: false, latency_ms: Date.now() - t0, error: e.message, code: e.code || null };
  }
}

module.exports = pool;
module.exports.isDbUnavailable = isDbUnavailable;
module.exports.ping = ping;
