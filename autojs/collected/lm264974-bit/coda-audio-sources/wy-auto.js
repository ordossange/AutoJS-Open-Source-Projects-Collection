/*!
 * @name 网易云云端热更音源
 * @description 网易云专精云端热更音源：动态读取 GitHub routes.json 路由表（支持超清母带/沉浸环绕声/Hi-Res/无损 + 灰歌严格匹配 QQ 换源 + 多线容灾），失败自动强刷云端配置并重试，兼容电脑 YesPlayMusic 与手机 Coda
 * @version 2.1.0
 * @author Coda Local
 */

'use strict'

const { EVENT_NAMES, request, on, send, env } = globalThis.lx

const IS_DESKTOP = env === 'desktop'
const CLIENT_HEADER = IS_DESKTOP ? 'LX-Music-Desktop' : 'LX-Music-Mobile'

const ROUTES_URLS = [
  'https://raw.githubusercontent.com/lm264974-bit/coda-audio-sources/main/routes.json',
  'https://cdn.jsdelivr.net/gh/lm264974-bit/coda-audio-sources@main/routes.json',
  'https://fastly.jsdelivr.net/gh/lm264974-bit/coda-audio-sources@main/routes.json',
]

const ROUTES_TTL_MS = 15 * 60 * 1000
const ROUTES_FAIL_COOLDOWN_MS = 5 * 60 * 1000
const ROUTES_COLD_WAIT_MS = 600
const FORCE_REFRESH_MIN_AGE_MS = 60 * 1000
const HEDGE_DELAY_MS = 900
const QQ_PREWARM_DELAY_MS = 1200
const QQ_FALLBACK_DELAY_MS = 1800
const KXWA_404_TTL_MS = 10 * 60 * 1000
const KXWA_TIMEOUT_TTL_MS = 2 * 60 * 1000
const QQ_SEARCH_TTL_MS = 15 * 60 * 1000
const TOKEN_TTL_MS = 4 * 60 * 1000
const CACHE_TTL_MS = 15 * 60 * 1000
const CACHE_MAX = 200

const DEFAULT_ROUTES = {
  schemaVersion: 1,
  updatedAt: 'builtin',
  wy: {
    primary: { type: 'kxwa', base: 'https://yy.kxwa.top/lx/api' },
    backups: [
      { type: 'hyw', url: 'https://23.254.145.153/api/music/url', key: '6C1F-53W0-GRKI-EVFG' },
      { type: 'haitang', url: 'https://musicapi.haitangw.net/music/wy_song_kw.php' },
    ],
    qqSearch: [
      { type: 'vkeys', url: 'https://api.vkeys.cn/v2/music/tencent/search/song' },
      { type: 'cyqq', url: 'https://c.y.qq.com/soso/fcgi-bin/client_search_cp' },
    ],
    fallback320: [
      { type: 'meting_head', url: 'https://api.qijieya.cn/meting/?type=url&id={id}' },
    ],
  },
  tx: {
    endpoints: [
      { type: 'vkeys_v3', url: 'https://api.vkeys.cn/music/tencent/song/link?mid={mid}&quality={q}' },
    ],
  },
}

const MOBILE_TIERS = {
  '128k': ['128k'],
  '192k': ['320k'],
  '320k': ['320k'],
  flac: ['flac'],
  flac24bit: ['hires'],
  '24bit': ['hires'],
  hires: ['hires'],
  jyeffect: ['atmos'],
  sky: ['atmos'],
  spatial: ['atmos'],
  atmos: ['atmos'],
  master: ['master'],
  jymaster: ['master'],
}

// Desktop YesPlayMusic resolves once per track and maps "最好音质" to flac24bit.
const DESKTOP_TIERS = {
  '128k': ['128k'],
  '192k': ['320k', '128k'],
  '320k': ['320k', '128k'],
  flac: ['flac', '320k', '128k'],
  flac24bit: ['master', 'hires', 'flac', '320k', '128k'],
  '24bit': ['master', 'hires', 'flac', '320k', '128k'],
  hires: ['master', 'hires', 'flac', '320k', '128k'],
  jyeffect: ['atmos', 'flac', '320k', '128k'],
  sky: ['atmos', 'flac', '320k', '128k'],
  spatial: ['atmos', 'flac', '320k', '128k'],
  atmos: ['atmos', 'flac', '320k', '128k'],
  master: ['master', 'hires', 'flac', '320k', '128k'],
  jymaster: ['master', 'hires', 'flac', '320k', '128k'],
}

const LOSSLESS_TIERS = {
  flac: true,
  hires: true,
  atmos: true,
  master: true,
}

const NETEASE_LEVEL = {
  '128k': 'standard',
  '320k': 'exhigh',
  flac: 'lossless',
  hires: 'hires',
  atmos: 'sky',
  master: 'jymaster',
}

const HYW_QUALITY = {
  '128k': '128k',
  '320k': '320k',
  flac: 'flac',
  hires: 'flac24bit',
  atmos: 'flac24bit',
  master: 'flac24bit',
}

const QQ_QUALITY_CODES = {
  '128k': [6],
  '320k': [8],
  flac: [10],
  hires: [10],
  atmos: [10],
  master: [14, 10],
}

const DEVICE_ID = 'lx-wy-' + Math.random().toString(36).slice(2, 12)
let cachedToken = ''
let cachedTokenBase = ''
let tokenExpireAt = 0
let tokenInflight = null

let activeRoutes = DEFAULT_ROUTES
let routesLoadedAt = 0
let routesLastAttemptAt = 0
let routesFromRemote = false
let routesInflight = null

const cache = new Map()
const inflight = new Map()
const kxwa404Cache = new Map()
const qqSearchCache = new Map()
const qqSearchInflight = new Map()

function safeSetTimeout(fn, ms) {
  return typeof setTimeout === 'function' ? setTimeout(fn, ms) : null
}

function safeClearTimeout(id) {
  if (id != null && typeof clearTimeout === 'function') clearTimeout(id)
}

function getHeader(headers, name) {
  if (!headers || typeof headers !== 'object') return ''
  const target = String(name).toLowerCase()
  const keys = Object.keys(headers)
  for (let i = 0; i < keys.length; i += 1) {
    if (keys[i].toLowerCase() === target) return String(headers[keys[i]] || '')
  }
  return ''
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

function extractAudioUrl(json, preferredField) {
  if (!json) return ''
  if (typeof json === 'string') return json
  if (preferredField) {
    const byPath = extractByPath(json, preferredField)
    if (byPath) return byPath
  }
  if (typeof json.url === 'string') return json.url
  if (json.data) {
    if (typeof json.data === 'string') return json.data
    if (typeof json.data.url === 'string') return json.data.url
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

function isPlayableAudioUrl(url) {
  if (typeof url !== 'string') return false
  const s = url.trim()
  if (!/^https?:\/\//i.test(s)) return false
  if (/^https?:\/\/(?:music\.163\.com|y\.qq\.com)\//i.test(s)) return false
  if (/(?:^|\/)(?:RS02|C200)/i.test(s)) return false
  if (/[?&](?:trial=1|fromtag=preview)(?:&|$)/i.test(s)) return false
  if (isEncryptedWithoutKey(s)) return false
  return true
}

function upgradeAudioUrl(url) {
  const s = String(url || '').trim()
  if (IS_DESKTOP) return s
  if (/^http:\/\/(?:[a-z0-9-]+\.music\.126\.net|car-[a-z0-9-]+\.kuwo\.cn|(?:ws|isure|aqqmusic|dl)\.stream\.qqmusic\.qq\.com)\//i.test(s)) {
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
          'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36',
          Accept: 'application/json, */*',
        },
      },
      options || {}
    )

    request(url, opts, (err, resp, body) => {
      if (settled) return
      settled = true
      safeClearTimeout(timer)
      if (err) return reject(err)
      resolve({
        resp: resp || {},
        body: body !== undefined ? body : resp && resp.body,
      })
    })
  })
}

function firstFulfilled(promises) {
  return new Promise((resolve, reject) => {
    let remaining = promises.length
    const errors = []
    if (!remaining) return reject(new Error('无可用备用线路'))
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
            headers: {
              'User-Agent': 'Mozilla/5.0',
              Accept: 'application/json',
            },
          },
          2500
        )
        if (Number(resp.statusCode || 0) !== 200) {
          throw new Error(`HTTP ${resp.statusCode || 0}`)
        }
        const parsed = parseJsonBody(body)
        if (parsed && parsed.wy && parsed.tx && Array.isArray(parsed.tx.endpoints)) {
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

async function ensureKxwaToken(base, forceRefresh) {
  const cleanBase = String(base || '').replace(/\/+$/, '')
  if (cachedTokenBase !== cleanBase) {
    cachedToken = ''
    tokenExpireAt = 0
    cachedTokenBase = cleanBase
    tokenInflight = null
  }
  const now = Date.now()
  if (!forceRefresh && cachedToken && tokenExpireAt > now) {
    return cachedToken
  }
  if (tokenInflight) return tokenInflight

  tokenInflight = (async () => {
    const tokenUrl = `${cleanBase}/token.php?device_id=${encodeURIComponent(DEVICE_ID)}`
    const { resp, body } = await lxRequest(
      tokenUrl,
      {
        method: 'GET',
        headers: {
          'User-Agent': 'lx-music',
          'X-Client': CLIENT_HEADER,
          Accept: 'application/json',
        },
      },
      5000
    )
    const status = Number(resp.statusCode || 0)
    if (status && (status < 200 || status >= 300)) {
      throw new Error(`令牌HTTP ${status}`)
    }
    const json = parseJsonBody(body)
    const token = json && json.data && typeof json.data.token === 'string' ? json.data.token.trim() : ''
    if (!token) throw new Error('获取令牌失败')
    cachedToken = token
    tokenExpireAt = Date.now() + TOKEN_TTL_MS
    return token
  })()

  try {
    return await tokenInflight
  } finally {
    tokenInflight = null
  }
}

async function queryKxwa(route, songId, musicInfo, tier, retried) {
  const hit404 = kxwa404Cache.get(songId)
  if (hit404 && hit404 > Date.now()) {
    throw new Error('主线: 404缓存跳过')
  }
  const base = String((route && route.base) || '').replace(/\/+$/, '')
  if (!base) throw new Error('主线地址缺失')
  const token = await ensureKxwaToken(base, Boolean(retried))
  const name = String((musicInfo && (musicInfo.name || musicInfo.title)) || '').trim()
  const singer = String((musicInfo && (musicInfo.singer || musicInfo.artist)) || '').trim()
  const album = String((musicInfo && musicInfo.albumName) || '').trim()
  const interval = String((musicInfo && (musicInfo.interval || musicInfo.duration)) || '').trim()

  const qs =
    `source=wy&name=${encodeURIComponent(name)}&singer=${encodeURIComponent(singer)}` +
    `&songmid=${encodeURIComponent(songId)}&interval=${encodeURIComponent(interval)}` +
    `&albumName=${encodeURIComponent(album)}&quality=${encodeURIComponent(tier)}`

  let resp
  let body
  try {
    ;({ resp, body } = await lxRequest(
      `${base}/?${qs}`,
      {
        method: 'GET',
        headers: {
          'X-Token': token,
          'User-Agent': 'lx-music',
          'X-Client': CLIENT_HEADER,
          Accept: 'application/json',
        },
      },
      4000
    ))
  } catch (reqErr) {
    if (/超时|timeout|abort/i.test((reqErr && reqErr.message) || String(reqErr))) {
      kxwa404Cache.set(songId, Date.now() + KXWA_TIMEOUT_TTL_MS)
    }
    throw reqErr
  }

  const status = Number(resp.statusCode || 0)
  const json = parseJsonBody(body)
  const auth = json && json.auth
  const tokenBad =
    status === 401 ||
    status === 403 ||
    Boolean(auth && (auth.tk_mismatch === true || auth.tk_error || auth.device_id === 'untrusted-token'))

  if (tokenBad && !retried) {
    cachedToken = ''
    tokenExpireAt = 0
    return queryKxwa(route, songId, musicInfo, tier, true)
  }

  if (status && (status < 200 || status >= 300)) {
    const errText = `主线HTTP ${status}`
    if (/404|不存在|无版权/i.test(errText)) {
      kxwa404Cache.set(songId, Date.now() + KXWA_404_TTL_MS)
    }
    throw new Error(errText)
  }
  if (!json || typeof json !== 'object') {
    throw new Error('主线响应无效')
  }

  const audioUrl = extractAudioUrl(json, route.urlField)
  if (isPlayableAudioUrl(audioUrl)) {
    return upgradeAudioUrl(audioUrl)
  }

  const errMsg = String(json.msg || json.message || '未返回播放地址')
  if (/404|不存在|无版权/i.test(errMsg)) {
    kxwa404Cache.set(songId, Date.now() + KXWA_404_TTL_MS)
  }
  throw new Error(`主线: ${errMsg}`)
}

async function queryHyw(route, songId, musicInfo, tier) {
  const baseUrl = String((route && route.url) || '').trim()
  if (!baseUrl) throw new Error('HYW 地址缺失')
  const quality = HYW_QUALITY[tier] || 'flac24bit'
  const name = String((musicInfo && (musicInfo.name || musicInfo.title)) || '').trim()
  const singer = String((musicInfo && (musicInfo.singer || musicInfo.artist)) || '').trim()
  const key = String((route && route.key) || '').trim()
  const qs =
    `source=wy&songId=${encodeURIComponent(songId)}&songmid=${encodeURIComponent(songId)}` +
    `&quality=${encodeURIComponent(quality)}&name=${encodeURIComponent(name)}` +
    `&singer=${encodeURIComponent(singer)}` +
    (key ? `&key=${encodeURIComponent(key)}` : '')

  const sep = baseUrl.indexOf('?') >= 0 ? '&' : '?'
  const { resp, body } = await lxRequest(baseUrl + sep + qs, { method: 'GET' }, 3000)
  const status = Number(resp.statusCode || 0)
  if (status && (status < 200 || status >= 300)) {
    throw new Error(`HYW HTTP ${status}`)
  }
  const json = parseJsonBody(body)
  if (!json || typeof json !== 'object') throw new Error('HYW 响应无效')
  if (Number(json.code) !== 200) throw new Error(String(json.message || json.msg || 'HYW 失败'))

  const audioUrl = extractAudioUrl(json, route.urlField)
  if (!isPlayableAudioUrl(audioUrl)) throw new Error('HYW 返回无效地址')
  if (LOSSLESS_TIERS[tier]) {
    const actualQ = String(json.actualQuality || json.quality || '').toLowerCase()
    if (actualQ === '128k' || actualQ === '192k' || actualQ === '320k' || /\.(?:m4a|aac|mp3)(?:\?|$)/i.test(audioUrl)) {
      throw new Error(`HYW 无损降级(${actualQ || '有损'})`)
    }
  }
  return upgradeAudioUrl(audioUrl)
}

function parseSizeMB(raw) {
  if (typeof raw === 'number' && Number.isFinite(raw)) {
    return raw > 10000 ? raw / (1024 * 1024) : raw
  }
  const s = String(raw || '').trim()
  if (!s) return 0
  const m = s.match(/([\d.]+)\s*(gb|mb|kb|b)?/i)
  if (!m) return 0
  const val = parseFloat(m[1])
  if (!Number.isFinite(val)) return 0
  const unit = (m[2] || 'mb').toLowerCase()
  if (unit === 'gb') return val * 1024
  if (unit === 'kb') return val / 1024
  if (unit === 'b') return val / (1024 * 1024)
  return val
}

async function queryHaitang(route, songId, tier) {
  const baseUrl = String((route && route.url) || '').trim()
  if (!baseUrl) throw new Error('海棠地址缺失')
  const level = NETEASE_LEVEL[tier] || 'lossless'
  const sep = baseUrl.indexOf('?') >= 0 ? '&' : '?'
  const url = `${baseUrl}${sep}type=json&id=${encodeURIComponent(songId)}&level=${encodeURIComponent(level)}`
  const { resp, body } = await lxRequest(url, { method: 'GET' }, 3000)
  const status = Number(resp.statusCode || 0)
  if (status && (status < 200 || status >= 300)) {
    throw new Error(`海棠HTTP ${status}`)
  }
  const json = parseJsonBody(body)
  if (!json || typeof json !== 'object') throw new Error('海棠响应无效')
  if (Number(json.code) !== 200) throw new Error(String(json.msg || json.message || '海棠失败'))

  const data = json.data && typeof json.data === 'object' ? json.data : json
  const audioUrl = String(data.url || '').trim()
  const msg = String(json.msg || json.message || '')
  const sizeMB = parseSizeMB(data.size)

  if (!isPlayableAudioUrl(audioUrl)) throw new Error(msg || '海棠地址无效')
  if (LOSSLESS_TIERS[tier]) {
    if ((sizeMB > 0 && sizeMB < 5) || /\.(?:m4a|aac|mp3)(?:\?|$)/i.test(audioUrl)) {
      throw new Error('海棠文件非无损或体积异常')
    }
  }
  return upgradeAudioUrl(audioUrl)
}

async function queryJsonGetWy(route, songId, musicInfo, tier) {
  const level = NETEASE_LEVEL[tier] || 'lossless'
  const name = String((musicInfo && (musicInfo.name || musicInfo.title)) || '').trim()
  const singer = String((musicInfo && (musicInfo.singer || musicInfo.artist)) || '').trim()
  const url = fillTemplate(route.url, {
    id: songId,
    songId: songId,
    level: level,
    quality: tier,
    name: name,
    singer: singer,
  })
  const headers = Object.assign(
    {
      'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36',
      Accept: 'application/json',
    },
    route.headers || {}
  )
  const { resp, body } = await lxRequest(url, { method: 'GET', headers: headers }, 5500)
  const status = Number(resp.statusCode || 0)
  if (status && (status < 200 || status >= 300)) throw new Error(`HTTP ${status}`)
  const json = parseJsonBody(body)
  const audioUrl = extractAudioUrl(json, route.urlField)
  if (!isPlayableAudioUrl(audioUrl)) throw new Error('JSON节点返回无效地址')
  if (LOSSLESS_TIERS[tier] && !route.allowLossy && /\.(?:m4a|aac|mp3)(?:\?|$)/i.test(audioUrl)) {
    throw new Error('JSON节点返回非无损格式')
  }
  return upgradeAudioUrl(audioUrl)
}

function invokeWyRoute(route, songId, musicInfo, tier) {
  if (!route || typeof route !== 'object') return Promise.reject(new Error('路由配置无效'))
  switch (route.type) {
    case 'kxwa': return queryKxwa(route, songId, musicInfo, tier, false)
    case 'hyw': return queryHyw(route, songId, musicInfo, tier)
    case 'haitang': return queryHaitang(route, songId, tier)
    case 'json_get': return queryJsonGetWy(route, songId, musicInfo, tier)
    default: return Promise.reject(new Error('未知网易云适配器: ' + route.type))
  }
}

function normalizeMatchText(raw) {
  return String(raw || '')
    .toLowerCase()
    .replace(/\([^)]*\)|\[[^\]]*\]|（[^）]*）|【[^】]*】/g, '')
    .replace(/[\s\-_'".,!?/\\·、，。！？:：]+/g, '')
}

function hasSpecialVersionTag(raw) {
  return /(?:live|现场|伴奏|instrumental|dj|remix|翻唱|cover|钢琴|piano|铃声|电音)/i.test(String(raw || ''))
}

function splitArtists(raw) {
  return String(raw || '')
    .toLowerCase()
    .split(/[,/&、;|]+/)
    .map((x) => x.replace(/\s+/g, '').trim())
    .filter(Boolean)
}

function pickBestQqTrack(songs, reqName, reqSinger) {
  const reqNorm = normalizeMatchText(reqName)
  if (!reqNorm) return null
  const reqSpecial = hasSpecialVersionTag(reqName)
  const reqArtists = splitArtists(reqSinger)

  let best = null
  let bestScore = -1

  for (let i = 0; i < songs.length; i += 1) {
    const s = songs[i]
    if (!s || !s.mid) continue
    const title = String(s.title || s.name || '').trim()
    const normTitle = normalizeMatchText(title)
    if (!normTitle) continue

    if (!reqSpecial && hasSpecialVersionTag(title)) continue

    let titleScore = 0
    if (normTitle === reqNorm) titleScore = 100
    else if (normTitle.indexOf(reqNorm) === 0 || reqNorm.indexOf(normTitle) === 0) titleScore = 70
    else continue

    const candArtists = Array.isArray(s.singer)
      ? s.singer.map((a) => String((a && a.name) || '').toLowerCase().replace(/\s+/g, ''))
      : []
    let artistMatched = reqArtists.length === 0
    for (let j = 0; j < reqArtists.length && !artistMatched; j += 1) {
      for (let k = 0; k < candArtists.length; k += 1) {
        if (candArtists[k] && (candArtists[k].indexOf(reqArtists[j]) >= 0 || reqArtists[j].indexOf(candArtists[k]) >= 0)) {
          artistMatched = true
          break
        }
      }
    }
    if (!artistMatched) continue

    const score = titleScore + (candArtists.length ? 20 : 0) - i
    if (score > bestScore) {
      bestScore = score
      best = s
    }
  }
  return best
}

async function searchQqCandidates(routes, keyword) {
  const providers = (routes && routes.wy && Array.isArray(routes.wy.qqSearch) && routes.wy.qqSearch.length)
    ? routes.wy.qqSearch
    : DEFAULT_ROUTES.wy.qqSearch
  const errors = []

  for (let i = 0; i < providers.length; i += 1) {
    const p = providers[i]
    if (!p || !p.url) continue
    try {
      if (p.type === 'vkeys') {
        const sep = p.url.indexOf('?') >= 0 ? '&' : '?'
        const url = `${p.url}${sep}word=${encodeURIComponent(keyword)}&num=6`
        const { resp, body } = await lxRequest(
          url,
          {
            method: 'GET',
            headers: {
              'User-Agent': 'Mozilla/5.0 (iPhone; CPU iPhone OS 18_0 like Mac OS X) AppleWebKit/605.1.15',
              Accept: 'application/json',
            },
          },
          2500
        )
        if (Number(resp.statusCode || 0) === 200) {
          const json = parseJsonBody(body)
          const list = json && Array.isArray(json.data) ? json.data : []
          if (list.length) {
            return list.map((item) => ({
              mid: item && item.mid,
              title: (item && (item.song || item.title)) || '',
              singer:
                item && Array.isArray(item.singer_list) && item.singer_list.length
                  ? item.singer_list
                  : item && item.singer
                    ? [{ name: item.singer }]
                    : [],
            }))
          }
        }
        errors.push('vkeys搜歌无结果')
      } else if (p.type === 'cyqq') {
        const sep = p.url.indexOf('?') >= 0 ? '&' : '?'
        const url = `${p.url}${sep}p=1&n=6&w=${encodeURIComponent(keyword)}&format=json`
        const { resp, body } = await lxRequest(
          url,
          {
            method: 'GET',
            headers: {
              Referer: 'https://y.qq.com/',
              'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36',
              Accept: 'application/json',
            },
          },
          2500
        )
        if (Number(resp.statusCode || 0) === 200) {
          const json = parseJsonBody(body)
          const list = json && json.data && json.data.song && json.data.song.list
          if (Array.isArray(list) && list.length) {
            return list.map((item) => ({
              mid: (item && (item.songmid || item.mid)) || '',
              title: (item && (item.songname || item.title)) || '',
              singer: item && Array.isArray(item.singer) ? item.singer : [],
            }))
          }
        }
        errors.push('cyqq搜歌无结果')
      }
    } catch (e) {
      errors.push((e && e.message) || String(e))
    }
  }

  throw new Error(errors.join('；') || 'QQ 搜歌失败')
}

function getQqSearchKeyword(reqName, reqSinger) {
  return reqSinger ? `${reqName} ${reqSinger}` : reqName
}

async function resolveQqMid(routes, reqName, reqSinger) {
  const cleanName = String(reqName || '').trim()
  if (!cleanName) return null
  const cleanSinger = String(reqSinger || '').trim()
  const keyword = getQqSearchKeyword(cleanName, cleanSinger)
  const now = Date.now()
  const cached = qqSearchCache.get(keyword)
  if (cached && cached.expire > now) {
    return cached.mid
  }
  if (qqSearchInflight.has(keyword)) {
    return qqSearchInflight.get(keyword)
  }

  const task = (async () => {
    const list = await searchQqCandidates(routes, keyword)
    const matched = pickBestQqTrack(list, cleanName, cleanSinger)
    const mid = matched && matched.mid ? String(matched.mid) : null
    qqSearchCache.set(keyword, { mid, expire: Date.now() + QQ_SEARCH_TTL_MS })
    return mid
  })()

  qqSearchInflight.set(keyword, task)
  try {
    return await task
  } finally {
    qqSearchInflight.delete(keyword)
  }
}

async function queryQqCrossSwap(routes, musicInfo, tier) {
  const reqName = String((musicInfo && (musicInfo.name || musicInfo.title)) || '').trim()
  if (!reqName) throw new Error('无歌名，跳过换源')
  const reqSinger = String((musicInfo && (musicInfo.singer || musicInfo.artist)) || '').trim()

  const mid = await resolveQqMid(routes, reqName, reqSinger)
  if (!mid) throw new Error('QQ 严格匹配无结果')

  const codes = QQ_QUALITY_CODES[tier] || [10]
  const txEndpoints = (routes && routes.tx && Array.isArray(routes.tx.endpoints) && routes.tx.endpoints.length)
    ? routes.tx.endpoints
    : DEFAULT_ROUTES.tx.endpoints

  for (let c = 0; c < codes.length; c += 1) {
    const q = codes[c]
    const qName = q === 14 ? 'master' : q === 10 ? 'flac' : q === 8 ? '320k' : '128k'
    for (let e = 0; e < txEndpoints.length; e += 1) {
      const ep = txEndpoints[e]
      if (!ep || !ep.url) continue
      try {
        const url = fillTemplate(ep.url, { mid: mid, q: q, quality: qName })
        const headers = Object.assign(
          {
            'User-Agent': 'Mozilla/5.0 (iPhone; CPU iPhone OS 18_0 like Mac OS X) AppleWebKit/605.1.15',
            Accept: 'application/json',
          },
          ep.headers || {}
        )
        const res = await lxRequest(url, { method: 'GET', headers: headers }, 4500)
        const json = parseJsonBody(res.body)
        const audioUrl = extractAudioUrl(json, ep.urlField)
        if (isPlayableAudioUrl(audioUrl)) return upgradeAudioUrl(audioUrl)
      } catch (_) {
        // try next endpoint/code
      }
    }
  }
  throw new Error('QQ 换源未返回完整流')
}

async function queryMetingHead(route, songId) {
  const tpl = (route && route.url) || DEFAULT_ROUTES.wy.fallback320[0].url
  const url = fillTemplate(tpl, { id: songId, songId: songId })
  const { resp } = await lxRequest(
    url,
    {
      method: 'HEAD',
      headers: {
        'User-Agent': 'Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/69.0.3497.100 Safari/537.36',
      },
    },
    2500
  )
  const status = Number(resp.statusCode || 0)
  if (status !== 200 && status !== 206) {
    throw new Error(`Meting HTTP ${status || 'ERR'}`)
  }
  const ct = getHeader(resp.headers, 'content-type').toLowerCase()
  if (ct.indexOf('text/html') >= 0 || ct.indexOf('application/json') >= 0) {
    throw new Error('Meting 非音频响应')
  }
  const cl = Number(getHeader(resp.headers, 'content-length') || 0)
  if (cl > 0 && cl < 1.5 * 1024 * 1024) {
    throw new Error('Meting 文件过小')
  }
  return url
}

function resolveNativeAndGray(routes, songId, musicInfo, tier) {
  const wy = (routes && routes.wy) || DEFAULT_ROUTES.wy
  const primary = wy.primary || DEFAULT_ROUTES.wy.primary
  const backups = Array.isArray(wy.backups) && wy.backups.length ? wy.backups : DEFAULT_ROUTES.wy.backups

  return new Promise((resolve, reject) => {
    const startTs = Date.now()
    let settled = false
    let backupStarted = false
    let primaryErr = null
    let backupDone = false
    let backupErr = null
    let qqStarted = false
    let qqDone = false
    let qqErr = null
    let hedgeTimer = null
    let qqPrewarmTimer = null
    let qqFallbackTimer = null

    const clearAllTimers = () => {
      safeClearTimeout(hedgeTimer)
      safeClearTimeout(qqPrewarmTimer)
      safeClearTimeout(qqFallbackTimer)
    }

    const finishOk = (url) => {
      if (settled) return
      settled = true
      clearAllTimers()
      resolve({ url, qqTried: qqStarted })
    }

    const maybeFail = () => {
      if (settled) return
      if (primaryErr && backupDone && (!qqStarted || qqDone)) {
        settled = true
        clearAllTimers()
        const parts = [primaryErr, backupErr, qqErr].filter(Boolean)
        reject({ message: parts.join('；'), qqTried: qqStarted })
      }
    }

    const startBackups = () => {
      if (backupStarted || settled) return
      backupStarted = true
      firstFulfilled(backups.map((b) => invokeWyRoute(b, songId, musicInfo, tier))).then(
        (url) => finishOk(url),
        (err) => {
          backupDone = true
          backupErr = (err && err.message) || String(err)
          if (!settled && Date.now() - startTs >= QQ_FALLBACK_DELAY_MS) {
            startQqSwap()
          }
          maybeFail()
        }
      )
    }

    const startQqSwap = () => {
      if (qqStarted || settled) return
      if (!musicInfo || !(musicInfo.name || musicInfo.title)) return
      qqStarted = true
      queryQqCrossSwap(routes, musicInfo, tier).then(
        (url) => finishOk(url),
        (err) => {
          qqDone = true
          qqErr = (err && err.message) || String(err)
          maybeFail()
        }
      )
    }

    const knownKxwa404 = (kxwa404Cache.get(songId) || 0) > Date.now()
    if (knownKxwa404) {
      primaryErr = '主线: 404缓存跳过'
      startBackups()
      startQqSwap()
      maybeFail()
      return
    }

    hedgeTimer = safeSetTimeout(startBackups, HEDGE_DELAY_MS)
    qqPrewarmTimer = safeSetTimeout(() => {
      if (!settled && musicInfo && (musicInfo.name || musicInfo.title)) {
        resolveQqMid(routes, musicInfo.name || musicInfo.title, musicInfo.singer || musicInfo.artist).catch(() => {})
      }
    }, QQ_PREWARM_DELAY_MS)
    qqFallbackTimer = safeSetTimeout(() => {
      if (!settled) {
        startQqSwap()
      }
    }, QQ_FALLBACK_DELAY_MS)

    invokeWyRoute(primary, songId, musicInfo, tier).then(
      (url) => finishOk(url),
      (err) => {
        primaryErr = (err && err.message) || String(err)
        if (/404|不存在|无版权/i.test(primaryErr)) {
          startQqSwap()
        }
        startBackups()
        maybeFail()
      }
    )
  })
}

async function resolveTier(routes, songId, musicInfo, tier) {
  const errors = []
  let qqTried = false
  try {
    const res = await resolveNativeAndGray(routes, songId, musicInfo, tier)
    return res.url
  } catch (e) {
    qqTried = Boolean(e && e.qqTried)
    errors.push((e && e.message) || String(e))
  }

  if (!qqTried && musicInfo && (musicInfo.name || musicInfo.title)) {
    try {
      return await queryQqCrossSwap(routes, musicInfo, tier)
    } catch (e) {
      errors.push((e && e.message) || String(e))
    }
  }

  if (tier === '128k' || tier === '320k' || IS_DESKTOP) {
    const fallbacks = (routes && routes.wy && Array.isArray(routes.wy.fallback320) && routes.wy.fallback320.length)
      ? routes.wy.fallback320
      : DEFAULT_ROUTES.wy.fallback320
    for (let i = 0; i < fallbacks.length; i += 1) {
      try {
        return await queryMetingHead(fallbacks[i], songId)
      } catch (e) {
        errors.push((e && e.message) || String(e))
      }
    }
  }

  throw new Error(errors.join('；'))
}

async function resolveWithRoutes(routes, songId, musicInfo, tiers) {
  let lastError = null
  const reqName = String((musicInfo && (musicInfo.name || musicInfo.title)) || '').trim()
  const reqSinger = String((musicInfo && (musicInfo.singer || musicInfo.artist)) || '').trim()
  const keyword = reqName ? getQqSearchKeyword(reqName, reqSinger) : ''

  for (let i = 0; i < tiers.length; i += 1) {
    try {
      return await resolveTier(routes, songId, musicInfo, tiers[i])
    } catch (e) {
      lastError = e
      const knownKxwa404 = (kxwa404Cache.get(songId) || 0) > Date.now()
      if (knownKxwa404) {
        const errMsg = (e && e.message) || ''
        const qqCached = keyword ? qqSearchCache.get(keyword) : null
        const qqMissed = /QQ 严格匹配无结果/i.test(errMsg) || (qqCached && qqCached.expire > Date.now() && qqCached.mid === null)
        if (qqMissed || tiers[i] === '320k' || tiers[i] === '128k') {
          break
        }
        const idx320 = tiers.indexOf('320k')
        if (idx320 > i) {
          i = idx320 - 1
        } else {
          break
        }
      }
    }
  }
  throw lastError || new Error('网易云解析失败')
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

async function resolveWyUrl(musicInfo, quality) {
  const songId = String((musicInfo && (musicInfo.songmid || musicInfo.id)) || '').trim()
  if (!songId || !/^\d+$/.test(songId)) {
    throw new Error('缺少有效的网易云歌曲 ID')
  }

  const table = IS_DESKTOP ? DESKTOP_TIERS : MOBILE_TIERS
  const tiers = table[quality]
  if (!tiers || !tiers.length) {
    throw new Error('不支持的音质: ' + quality)
  }

  const key = `${songId}:${IS_DESKTOP ? 'd' : 'm'}:${quality}`
  const now = Date.now()
  const hit = cache.get(key)
  if (hit && hit.expire > now) return hit.url

  if (inflight.has(key)) return inflight.get(key)

  const task = (async () => {
    const initialRoutes = await getRoutes(false)
    const prevUpdatedAt = initialRoutes && initialRoutes.updatedAt
    const prevWasRemote = routesFromRemote
    try {
      const url = await resolveWithRoutes(initialRoutes, songId, musicInfo, tiers)
      cache.set(key, { url, expire: Date.now() + CACHE_TTL_MS })
      if (cache.size > CACHE_MAX) pruneCache()
      return url
    } catch (firstErr) {
      const age = Date.now() - routesLoadedAt
      if (age >= FORCE_REFRESH_MIN_AGE_MS || !prevWasRemote) {
        const freshRoutes = await getRoutes(true)
        if ((freshRoutes && freshRoutes.updatedAt !== prevUpdatedAt) || (!prevWasRemote && routesFromRemote)) {
          const retryUrl = await resolveWithRoutes(freshRoutes, songId, musicInfo, tiers)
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
  if (source !== 'wy') throw new Error('此音源仅支持网易云音乐')
  return resolveWyUrl(info && info.musicInfo, info && info.type)
})

send(EVENT_NAMES.inited, {
  status: true,
  openDevTools: false,
  sources: {
    wy: {
      name: '网易云音乐',
      type: 'music',
      actions: ['musicUrl'],
      qualitys: ['128k', '320k', 'flac', 'hires', 'sky', 'master'],
    },
  },
})

refreshRoutesInBackground(false)
