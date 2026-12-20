/*!
 * @name QQ音乐云端热更音源
 * @description QQ 音乐专精云端热更音源：动态读取 GitHub routes.json 路由表，严格过滤 RS02 30 秒试听与无密钥加密容器，失败自动强刷云端配置并重试，兼容电脑 YesPlayMusic 与手机 Coda
 * @version 2.1.0
 * @author Coda Local
 */

'use strict'

const { EVENT_NAMES, request, on, send, env } = globalThis.lx

const IS_DESKTOP = env === 'desktop'

const ROUTES_URLS = [
  'https://raw.githubusercontent.com/lm264974-bit/coda-audio-sources/main/routes.json',
  'https://cdn.jsdelivr.net/gh/lm264974-bit/coda-audio-sources@main/routes.json',
  'https://fastly.jsdelivr.net/gh/lm264974-bit/coda-audio-sources@main/routes.json',
]

const ROUTES_TTL_MS = 15 * 60 * 1000
const ROUTES_FAIL_COOLDOWN_MS = 5 * 60 * 1000
const ROUTES_COLD_WAIT_MS = 600
const FORCE_REFRESH_MIN_AGE_MS = 60 * 1000

const DEFAULT_ROUTES = {
  schemaVersion: 1,
  updatedAt: 'builtin',
  tx: {
    endpoints: [
      { type: 'vkeys_v3', url: 'https://api.vkeys.cn/music/tencent/song/link?mid={mid}&quality={q}' },
    ],
  },
}

const MOBILE_QUALITY_MAP = {
  '128k': [6],
  '192k': [8],
  '320k': [8],
  flac: [10],
  flac24bit: [10],
  '24bit': [10],
  hires: [10],
  master: [14],
  jymaster: [14],
}

// Desktop hosts (e.g. YesPlayMusic luoxue.js) make a single call without multi-round stepping,
// and map "最好音质" to flac24bit: cascade down automatically so every song resolves in one shot.
const DESKTOP_QUALITY_MAP = {
  '128k': [6],
  '192k': [8, 6],
  '320k': [8, 6],
  flac: [10, 8, 6],
  flac24bit: [14, 10, 8, 6],
  '24bit': [14, 10, 8, 6],
  hires: [14, 10, 8, 6],
  master: [14, 10, 8, 6],
  jymaster: [14, 10, 8, 6],
}

const CODE_TO_NAME = {
  6: '128k',
  8: '320k',
  10: 'flac',
  14: 'master',
}

const CACHE_TTL_MS = 15 * 60 * 1000
const CACHE_MAX = 200

let activeRoutes = DEFAULT_ROUTES
let routesLoadedAt = 0
let routesLastAttemptAt = 0
let routesFromRemote = false
let routesInflight = null

const cache = new Map()
const inflight = new Map()

function safeSetTimeout(fn, ms) {
  return typeof setTimeout === 'function' ? setTimeout(fn, ms) : null
}

function safeClearTimeout(id) {
  if (id != null && typeof clearTimeout === 'function') clearTimeout(id)
}

function parseJsonBody(raw) {
  if (raw && typeof raw === 'object') return raw
  if (typeof raw === 'string') {
    try {
      return JSON.parse(raw)
    } catch (_) {
      return null
    }
  }
  return null
}

function extractByPath(obj, pathStr) {
  if (!obj || typeof obj !== 'object' || !pathStr) return ''
  const parts = String(pathStr).split('.')
  let cur = obj
  for (let i = 0; i < parts.length; i += 1) {
    if (cur == null || typeof cur !== 'object') return ''
    cur = cur[parts[i]]
  }
  return typeof cur === 'string' ? cur : ''
}

function extractUrl(data, preferredField) {
  if (!data) return ''
  if (typeof data === 'string') return data
  if (preferredField) {
    const byPath = extractByPath(data, preferredField)
    if (byPath) return byPath
  }
  if (typeof data.url === 'string') return data.url
  if (data.data) {
    if (typeof data.data === 'string') return data.data
    if (typeof data.data.url === 'string') return data.data.url
  }
  return ''
}

function fillTemplate(tpl, vars) {
  return String(tpl || '').replace(/\{([a-zA-Z0-9_]+)\}/g, (_, k) => (
    vars[k] !== undefined && vars[k] !== null ? encodeURIComponent(String(vars[k])) : ''
  ))
}

function isEncryptedWithoutKey(url) {
  const s = String(url || '').trim()
  if (/#coda-ekey=/i.test(s)) return false
  return /\.(?:mflac|mgg|mmp4|qmc\d*|kwm|ncm|kgm|kgma|vpr)(?:\?|$)/i.test(s)
}

function isPlayableUrl(url) {
  if (typeof url !== 'string') return false
  const s = url.trim()
  if (!/^https?:\/\//i.test(s)) return false
  if (/(?:^|\/)(?:RS02|C200)/i.test(s)) return false
  if (/[?&](?:fromtag=preview|trial=1)(?:&|$)/i.test(s)) return false
  if (isEncryptedWithoutKey(s)) return false
  return true
}

function normalizeUrl(url) {
  const s = String(url || '').trim()
  if (IS_DESKTOP) return s
  if (/^http:\/\/(?:ws|isure|aqqmusic|dl)\.stream\.qqmusic\.qq\.com\//i.test(s)) {
    return 'https://' + s.slice(7)
  }
  return s
}

function lxRequest(url, options, timeoutMs) {
  return new Promise((resolve, reject) => {
    let settled = false
    const limit = timeoutMs || 6000
    const timer = safeSetTimeout(() => {
      if (!settled) {
        settled = true
        reject(new Error('请求超时'))
      }
    }, limit)

    const opts = Object.assign(
      {
        method: 'GET',
        timeout: limit,
        headers: {
          'User-Agent': 'Mozilla/5.0 (iPhone; CPU iPhone OS 18_0 like Mac OS X) AppleWebKit/605.1.15',
          Accept: 'application/json',
        },
      },
      options || {}
    )

    request(url, opts, (err, resp, body) => {
      if (settled) return
      settled = true
      safeClearTimeout(timer)
      if (err) return reject(err)
      resolve({ resp: resp || {}, body: body !== undefined ? body : resp && resp.body })
    })
  })
}

function firstFulfilled(promises) {
  return new Promise((resolve, reject) => {
    let remaining = promises.length
    const errors = []
    if (!remaining) return reject(new Error('无可用镜像'))
    for (let i = 0; i < promises.length; i += 1) {
      Promise.resolve(promises[i]).then(
        (val) => resolve(val),
        (err) => {
          errors[i] = (err && err.message) || String(err)
          remaining -= 1
          if (remaining === 0) reject(new Error(errors.filter(Boolean).join('；')))
        }
      )
    }
  })
}

async function fetchRemoteRoutes(forceBust) {
  const bust = forceBust ? `?_t=${Date.now()}` : ''
  try {
    return await firstFulfilled(
      ROUTES_URLS.map(async (u) => {
        const { resp, body } = await lxRequest(
          u + bust,
          {
            method: 'GET',
            headers: { 'User-Agent': 'Mozilla/5.0', Accept: 'application/json' },
          },
          2500
        )
        if (Number(resp.statusCode || 0) !== 200) {
          throw new Error(`HTTP ${resp.statusCode || 0}`)
        }
        const parsed = parseJsonBody(body)
        if (parsed && parsed.tx && Array.isArray(parsed.tx.endpoints) && parsed.tx.endpoints.length) {
          return parsed
        }
        throw new Error('routes.json 格式无效')
      })
    )
  } catch (_) {
    return null
  }
}

function refreshRoutesInBackground(forceBust) {
  if (routesInflight) return routesInflight
  routesLastAttemptAt = Date.now()
  routesInflight = (async () => {
    try {
      const remote = await fetchRemoteRoutes(Boolean(forceBust))
      if (remote) {
        activeRoutes = remote
        routesLoadedAt = Date.now()
        routesFromRemote = true
      } else if (!routesLoadedAt) {
        routesLoadedAt = Date.now()
      }
      return activeRoutes
    } catch (_) {
      if (!routesLoadedAt) routesLoadedAt = Date.now()
      return activeRoutes
    } finally {
      routesInflight = null
    }
  })()
  return routesInflight
}

async function getRoutes(forceRefresh) {
  const now = Date.now()
  if (!forceRefresh) {
    if (routesLoadedAt > 0) {
      if (
        (routesFromRemote && now - routesLoadedAt >= ROUTES_TTL_MS) ||
        (!routesFromRemote && now - routesLastAttemptAt >= ROUTES_FAIL_COOLDOWN_MS)
      ) {
        refreshRoutesInBackground(false)
      }
      return activeRoutes
    }

    await new Promise((resolve) => {
      let done = false
      const timer = safeSetTimeout(() => {
        if (!done) {
          done = true
          if (!routesLoadedAt) routesLoadedAt = Date.now()
          resolve()
        }
      }, ROUTES_COLD_WAIT_MS)
      refreshRoutesInBackground(false).then(
        () => {
          if (!done) {
            done = true
            safeClearTimeout(timer)
            resolve()
          }
        },
        () => {
          if (!done) {
            done = true
            safeClearTimeout(timer)
            resolve()
          }
        }
      )
    })
    return activeRoutes
  }

  if (now - routesLastAttemptAt >= FORCE_REFRESH_MIN_AGE_MS) {
    await refreshRoutesInBackground(true)
  }
  return activeRoutes
}

async function fetchEndpoints(endpoints, mid, musicInfo, qualityCode) {
  const qName = CODE_TO_NAME[qualityCode] || 'flac'
  const name = String((musicInfo && (musicInfo.name || musicInfo.title)) || '').trim()
  const singer = String((musicInfo && (musicInfo.singer || musicInfo.artist)) || '').trim()
  const errors = []

  for (let i = 0; i < endpoints.length; i += 1) {
    const ep = endpoints[i]
    if (!ep || !ep.url) continue
    if (ep.type !== 'vkeys_v3' && ep.type !== 'vkeys_v2' && ep.type !== 'json_get') {
      continue
    }
    try {
      const targetUrl = fillTemplate(ep.url, {
        mid: mid,
        q: qualityCode,
        quality: qName,
        name: name,
        singer: singer,
      })
      const headers = Object.assign(
        {
          'User-Agent': 'Mozilla/5.0 (iPhone; CPU iPhone OS 18_0 like Mac OS X) AppleWebKit/605.1.15',
          Accept: 'application/json',
        },
        ep.headers || {}
      )
      const { body } = await lxRequest(targetUrl, { method: 'GET', headers: headers }, 4500)
      const data = parseJsonBody(body)
      const url = extractUrl(data, ep.urlField)
      if (isPlayableUrl(url)) {
        return normalizeUrl(url)
      }
      if (url && /(?:^|\/)(?:RS02|C200)/i.test(url)) {
        errors.push(`线路${i + 1}: 仅返回试听/低码片段`)
      } else if (url && isEncryptedWithoutKey(url)) {
        errors.push(`线路${i + 1}: 无密钥加密文件`)
      } else {
        const msg = (data && (data.message || data.msg)) || '未返回播放地址'
        errors.push(`线路${i + 1}: ${msg}`)
      }
    } catch (e) {
      errors.push(`线路${i + 1}: ${(e && e.message) || String(e)}`)
    }
  }
  throw new Error(errors.join('；') || '无可用 QQ 音乐线路')
}

async function resolveWithRoutes(routes, mid, musicInfo, codes) {
  const endpoints = (routes && routes.tx && Array.isArray(routes.tx.endpoints) && routes.tx.endpoints.length)
    ? routes.tx.endpoints
    : DEFAULT_ROUTES.tx.endpoints
  let lastError = null
  for (let i = 0; i < codes.length; i += 1) {
    try {
      return await fetchEndpoints(endpoints, mid, musicInfo, codes[i])
    } catch (e) {
      lastError = e
    }
  }
  throw lastError || new Error('QQ 音乐解析失败')
}

function pruneCache() {
  const now = Date.now()
  for (const [k, v] of cache) {
    if (v.expire <= now) cache.delete(k)
  }
  while (cache.size > CACHE_MAX) {
    const first = cache.keys().next()
    if (first.done) break
    cache.delete(first.value)
  }
}

async function resolveTxUrl(musicInfo, quality) {
  const mid = String(
    (musicInfo && (musicInfo.songmid || musicInfo.strMediaMid || musicInfo.mediaMid || musicInfo.id)) || ''
  ).trim()
  if (!mid) throw new Error('缺少 QQ 音乐歌曲 mid')

  const table = IS_DESKTOP ? DESKTOP_QUALITY_MAP : MOBILE_QUALITY_MAP
  const codes = table[quality]
  if (!codes || !codes.length) throw new Error('不支持的音质: ' + quality)

  const key = `${mid}:${IS_DESKTOP ? 'd' : 'm'}:${quality}`
  const now = Date.now()
  const hit = cache.get(key)
  if (hit && hit.expire > now) return hit.url

  if (inflight.has(key)) return inflight.get(key)

  const task = (async () => {
    const initialRoutes = await getRoutes(false)
    const prevUpdatedAt = initialRoutes && initialRoutes.updatedAt
    const prevWasRemote = routesFromRemote
    try {
      const url = await resolveWithRoutes(initialRoutes, mid, musicInfo, codes)
      cache.set(key, { url, expire: Date.now() + CACHE_TTL_MS })
      if (cache.size > CACHE_MAX) pruneCache()
      return url
    } catch (firstErr) {
      const age = Date.now() - routesLoadedAt
      if (age >= FORCE_REFRESH_MIN_AGE_MS || !prevWasRemote) {
        const freshRoutes = await getRoutes(true)
        if ((freshRoutes && freshRoutes.updatedAt !== prevUpdatedAt) || (!prevWasRemote && routesFromRemote)) {
          const retryUrl = await resolveWithRoutes(freshRoutes, mid, musicInfo, codes)
          cache.set(key, { url: retryUrl, expire: Date.now() + CACHE_TTL_MS })
          if (cache.size > CACHE_MAX) pruneCache()
          return retryUrl
        }
      }
      throw firstErr
    }
  })()

  inflight.set(key, task)
  try {
    return await task
  } finally {
    inflight.delete(key)
  }
}

on(EVENT_NAMES.request, async ({ source, action, info }) => {
  if (action !== 'musicUrl') throw new Error('不支持的操作: ' + action)
  if (source !== 'tx') throw new Error('此音源仅支持 QQ 音乐')
  return resolveTxUrl(info && info.musicInfo, info && info.type)
})

send(EVENT_NAMES.inited, {
  status: true,
  openDevTools: false,
  sources: {
    tx: {
      name: 'QQ音乐',
      type: 'music',
      actions: ['musicUrl'],
      qualitys: ['128k', '320k', 'flac', 'master'],
    },
  },
})

refreshRoutesInBackground(false)
