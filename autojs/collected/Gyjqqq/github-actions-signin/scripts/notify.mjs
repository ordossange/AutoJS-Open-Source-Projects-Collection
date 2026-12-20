/**
 * 通知推送：Bark / Telegram / Server酱，都通过环境变量配置，没配就静默跳过。
 * 返回各渠道的推送结果描述数组（空数组表示没配任何渠道）。
 */

export async function notify(title, content) {
  const jobs = [];
  const { BARK_KEY, TELEGRAM_TOKEN, TELEGRAM_CHAT_ID, SERVERCHAN_KEY } = process.env;

  if (BARK_KEY) {
    jobs.push(
      fetch(`https://api.day.app/${BARK_KEY}/${encodeURIComponent(title)}/${encodeURIComponent(content)}`)
        .then(() => 'Bark 已推送')
        .catch((e) => `Bark 失败：${e.message}`)
    );
  }

  if (TELEGRAM_TOKEN && TELEGRAM_CHAT_ID) {
    jobs.push(
      fetch(`https://api.telegram.org/bot${TELEGRAM_TOKEN}/sendMessage`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          chat_id: TELEGRAM_CHAT_ID,
          text: `${title}\n\n${content}`,
          disable_web_page_preview: true,
        }),
      })
        .then(() => 'Telegram 已推送')
        .catch((e) => `Telegram 失败：${e.message}`)
    );
  }

  if (SERVERCHAN_KEY) {
    jobs.push(
      fetch(`https://sctapi.ftqq.com/${SERVERCHAN_KEY}.send`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
        body: new URLSearchParams({ title, desp: content }).toString(),
      })
        .then(() => 'Server酱 已推送')
        .catch((e) => `Server酱 失败：${e.message}`)
    );
  }

  return Promise.all(jobs);
}
