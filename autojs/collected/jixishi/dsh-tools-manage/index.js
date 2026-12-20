/**
 * dsh-tools-manage — Host half.
 *
 * One axis: which global tools a session sees. The plugin declares no presets
 * and never touches the preset registry.
 *
 * A profile is either a policy mode (basic / dev-software / dev-hardware /
 * dev-embedded / office / modeling / full) whose deny list is derived from the
 * current tool list and each tool's owning source, or a custom deny list. The
 * chosen profile is stored per session and applied with
 * `ctx.tools.restrict()` on the agent scope when the agent is created.
 *
 * Read-only routes:
 *   GET  /api/tools-manage/status?sessionId=<id>
 *   GET  /api/tools-manage/detail?sessionId=<id>
 *   GET  /api/tools-manage/verify?sessionId=<id>
 * Mutating routes:
 *   POST /api/tools-manage/select?sessionId=<id>&toolset=<id>
 *   POST /api/tools-manage/modes
 *   POST /api/tools-manage/auto
 *   POST /api/tools-manage/rescan
 */

import fs from 'node:fs'
import path from 'node:path'

import {
  TIERS,
  TIER_BY_ID,
  catalogPath,
  effectiveDeny,
  loadCatalog,
  matchesAny,
  modePolicy,
  normalizeCatalogInput,
  tiersForTool,
} from './catalog.js'
import { attributeTools, groupTools, sourceForToolName } from './sources.js'
import { suggestAssignments } from './auto.js'
import { findSessionLog, sessionEvidence } from './session-log.js'

export const name = 'tools-manage'

/** `webServer` serves the routes; `tools` owns the registry we trim. */
export const inject = ['webServer', 'tools']

const STATUS_PATH = '/api/tools-manage/status'
const DETAIL_PATH = '/api/tools-manage/detail'
const SELECT_PATH = '/api/tools-manage/select'
const VERIFY_PATH = '/api/tools-manage/verify'
const MODES_PATH = '/api/tools-manage/modes'
const AUTO_PATH = '/api/tools-manage/auto'
const RESCAN_PATH = '/api/tools-manage/rescan'

/** Rough token estimate: one token per four characters of the serialized schema. */
const CHARS_PER_TOKEN = 4

/** Profile used for sessions that never chose one. */
const DEFAULT_TOOLSET = 'mode-basic'

export function apply(ctx) {
  const log = (message) => ctx.logger?.('tools-manage')?.warn?.(message)
  let catalog = loadCatalog(log)
  const live = new Map()
  const diag = { lastError: null, applied: [], sourceScan: null, auto: null }

  /** Per-plugin state directory, next to catalog.json. */
  const stateDir = () => path.dirname(catalogPath())

  let catalogRev = 0
  let sourceCache = { key: '', at: 0, value: undefined }

  const invalidateSources = () => {
    sourceCache = { key: '', at: 0, value: undefined }
  }

  /** Attribute the current global tools, cached by tool list + catalog revision. */
  const sourceIndexFor = (schemas) => {
    const names = schemas
      .map((schema) => (typeof schema?.name === 'string' ? schema.name : ''))
      .filter((toolName) => toolName !== '')
    const key = `${catalogRev}|${names.join(',')}`
    if (sourceCache.value !== undefined && sourceCache.key === key && Date.now() - sourceCache.at < 60_000) {
      return sourceCache.value
    }
    const value = attributeTools(schemas, ctx, catalog)
    sourceCache = { key, at: Date.now(), value }
    diag.sourceScan = {
      ms: value.ms,
      packages: value.packages.length,
      ambiguous: value.ambiguous.length,
      at: new Date().toISOString(),
    }
    // A session may have been trimmed with the fast (name-only) rules before
    // the scan was ready. Re-apply now that exact sources are known; restrict()
    // can tighten a live agent, so this only removes the remaining leaks.
    refreshLiveAgents()
    refreshPromptFilters()
    return value
  }

  /** The cached scan for exactly this tool list and catalog revision, if any. */
  const cachedIndexFor = (schemas) => {
    if (sourceCache.value === undefined) return undefined
    const names = schemas
      .map((schema) => (typeof schema?.name === 'string' ? schema.name : ''))
      .filter((toolName) => toolName !== '')
    const key = `${catalogRev}|${names.join(',')}`
    return sourceCache.key === key ? sourceCache.value : undefined
  }

  /**
   * Fast, disk-free tiers for one tool.
   *
   * `undefined` means "no rule matched, and the static scan has not attributed
   * this tool yet". Policy modes keep such a tool rather than guessing; a later
   * scan can only tighten the session.
   */
  const fastTiers = (toolName) => {
    const source = sourceForToolName(toolName, catalog.sourceOverrides)
    if (source.kind !== 'unknown') return tiersForTool(toolName, source, catalog)
    const tiers = tiersForTool(toolName, source, catalog)
    return tiers.length > 0 ? tiers : undefined
  }

  const fastDenyFor = (mode, names) => effectiveDeny(mode, names, fastTiers)

  /** Re-apply the profile to every agent this plugin already trimmed. */
  function refreshLiveAgents() {
    if (applying) return
    try {
      for (const agent of ctx.get('agents')?.list() ?? []) {
        if (live.has(agent.id)) applyToolset(agent, toolsetFor(agent.id))
      }
    } catch (error) {
      log(`toolset refresh skipped: ${error?.message ?? error}`)
    }
  }

  /** Install/refresh the prompt filter for every live agent after a scan. */
  function refreshPromptFilters() {
    try {
      for (const agent of ctx.get('agents')?.list() ?? []) {
        const modeId = displayedToolset(ctx, catalog, agent, live, agent.id)
        if (typeof modeId === 'string') installPromptFilter(agent, modeId)
      }
    } catch (error) {
      log(`prompt filter refresh skipped: ${error?.message ?? error}`)
    }
  }

  /** Re-read the user-editable catalog. */
  const refreshCatalog = () => {
    const next = loadCatalog(log)
    if (next !== catalog) {
      catalog = next
      catalogRev += 1
      invalidateSources()
    }
    return catalog
  }

  /** Replace the whole catalog (modes + overrides), atomically. */
  const saveCatalog = (body) => {
    const normalized = normalizeCatalogInput({
      modes: body?.modes,
      groupTiers: body?.groupTiers,
      toolTiers: body?.toolTiers,
      sourceOverrides: body?.sourceOverrides,
    })
    if (normalized.error !== undefined) return { ok: false, reason: normalized.error }
    const file = catalogPath()
    const next = {
      ...normalized.catalog,
      updatedAt: new Date().toISOString(),
    }
    try {
      fs.mkdirSync(path.dirname(file), { recursive: true })
      const temp = `${file}.tmp`
      fs.writeFileSync(temp, `${JSON.stringify(next, null, 2)}\n`, 'utf8')
      fs.renameSync(temp, file)
    } catch (error) {
      return { ok: false, reason: `write-failed: ${error?.message ?? error}` }
    }
    catalog = next
    catalogRev += 1
    invalidateSources()
    return {
      ok: true,
      modes: catalog.modes.map((mode) => ({ ...mode })),
      groupTiers: catalog.groupTiers,
      toolTiers: catalog.toolTiers,
      sourceOverrides: catalog.sourceOverrides,
    }
  }

  /** Tool names in the current global registry. */
  const globalSchemas = () => {
    try {
      return ctx.get('tools')?.schemas() ?? []
    } catch {
      return []
    }
  }

  /** The schemas this session would send. */
  const visibleSchemas = (agent) => {
    const tools = ctx.get('tools')
    if (tools === undefined) return []
    if (agent !== undefined) {
      try {
        return tools.schemas(agent) ?? []
      } catch {
        // Fall through to the process-wide view.
      }
    }
    return globalSchemas()
  }

  const tokensOf = (schema) => Math.round(JSON.stringify(schema).length / CHARS_PER_TOKEN)

  const denyFor = (mode, names, index) =>
    effectiveDeny(mode, names, (toolName) => index.tiers.get(toolName) ?? [])

  /** Estimate one mode from the global registry alone. */
  const estimateTools = (schemas, deny) => {
    const denied = new Set(deny)
    let tools = 0
    let chars = 0
    for (const schema of schemas) {
      const toolName = typeof schema?.name === 'string' ? schema.name : ''
      if (toolName === '' || denied.has(toolName)) continue
      tools += 1
      chars += JSON.stringify(schema).length
    }
    return { tools, estimatedTokens: Math.round(chars / CHARS_PER_TOKEN) }
  }

  let applying = false

  /** Same tool names, order-independent. */
  const sameNames = (left, right) => {
    if (left.length !== right.length) return false
    const sortedLeft = [...left].sort()
    const sortedRight = [...right].sort()
    return sortedLeft.every((toolName, index) => toolName === sortedRight[index])
  }

  /** Apply one profile to one agent, replacing whatever it carried before. */
  const applyToolset = (agent, toolsetId) => {
    if (applying) return false
    refreshCatalog()
    const tools = ctx.get('tools')
    if (tools === undefined) return false
    const id = resolveModeId(catalog, toolsetId)
    const mode = catalog.modes.find((entry) => entry.id === id)
    if (mode === undefined) return false
    let globals
    try {
      globals = tools.schemas() ?? []
    } catch {
      return false
    }
    const names = globals.map((schema) => (typeof schema.name === 'string' ? schema.name : '')).filter((toolName) => toolName !== '')
    const index = cachedIndexFor(globals)
    const drop = index === undefined ? fastDenyFor(mode, names) : denyFor(mode, names, index)

    const previous = live.get(agent.id)
    if (previous !== undefined && sameNames(previous.deny ?? [], drop)) return true

    applying = true
    try {
      live.delete(agent.id)
      if (previous !== undefined) {
        try {
          previous.dispose?.()
        } catch {
          // A disposer that already ran is not an error.
        }
      }
      if (drop.length === 0) {
        diag.applied.push({ sessionId: agent.id, toolset: mode.id, dropped: 0, at: new Date().toISOString() })
        if (diag.applied.length > 20) diag.applied.shift()
        return true
      }
      const dispose = agent.ctx.tools.restrict({ deny: drop })
      live.set(agent.id, { dispose, toolset: mode.id, deny: drop })
      diag.applied.push({ sessionId: agent.id, toolset: mode.id, dropped: drop.length, at: new Date().toISOString() })
      if (diag.applied.length > 20) diag.applied.shift()
      return true
    } catch (error) {
      diag.lastError = String(error?.message ?? error)
      log(`restrict failed for ${mode.id}: ${error?.message ?? error}`)
      return false
    } finally {
      applying = false
    }
  }

  /**
   * Prompt sections owned by tool families this mode drops entirely.
   *
   * This is the fast, scan-free form: a family is the prefix before the first
   * underscore (`logcat_recent` → `logcat`). A family is filtered only when
   * every tool with that prefix is denied, so a kept sibling never loses its
   * narration. Native sections are not special-cased here; their names rarely
   * match a tool prefix, and a false positive would be visible immediately.
   */
  const sectionFamiliesFast = (mode, names, denied) => {
    const families = new Set()
    const addFamily = (family) => {
      const base = String(family ?? '').trim().toLowerCase()
      if (base === '') return
      families.add(base)
      families.add(`dsh-${base}`)
      families.add(`plugin:dsh-${base}`)
      families.add(`plugin:${base}`)
      families.add(base.replace(/-/g, '_'))
    }
    for (const pattern of mode?.deny ?? []) {
      if (typeof pattern === 'string' && pattern.endsWith('*')) {
        addFamily(pattern.slice(0, -1).replace(/_+$/, ''))
      }
    }
    const byPrefix = new Map()
    for (const toolName of names) {
      const prefix = toolName.includes('_') ? toolName.slice(0, toolName.indexOf('_')).toLowerCase() : ''
      if (prefix.length < 3) continue
      if (!byPrefix.has(prefix)) byPrefix.set(prefix, [])
      byPrefix.get(prefix).push(toolName)
    }
    for (const [prefix, tools] of byPrefix) {
      if (!tools.every((toolName) => denied.has(toolName))) continue
      addFamily(prefix)
      if (prefix === 'server') {
        for (const alias of ['server-deck', 'server_deck', 'dsh-server-deck', 'plugin:dsh-server-deck']) families.add(alias)
      }
    }
    return [...families]
  }

  const promptFilters = new Map()

  /** Install (or refresh) this agent's prompt-section filter for one profile. */
  const installPromptFilter = (agent, modeId) => {
    const mode = catalog.modes.find((entry) => entry.id === modeId)
    if (mode === undefined) return
    const globals = globalSchemas()
    const names = globals.map((schema) => (typeof schema?.name === 'string' ? schema.name : '')).filter((toolName) => toolName !== '')
    const denied = new Set(fastDenyFor(mode, names))
    const families = new Set(sectionFamiliesFast(mode, names, denied))
    const index = cachedIndexFor(globals)
    if (index !== undefined) {
      for (const group of index.groups) {
        if (group.kind === 'native' || group.kind === 'unknown') continue
        if (group.tools.length === 0) continue
        if (!group.tools.every((tool) => denied.has(tool.name))) continue
        const base = group.kind === 'mcp'
          ? String(group.server ?? group.label ?? '').replace(/^MCP · /, '')
          : String(group.package ?? group.label ?? '').split('/').pop().replace(/^dsh-/, '')
        const family = base.toLowerCase()
        if (family !== '') {
          families.add(family)
          families.add(`dsh-${family}`)
          families.add(`plugin:dsh-${family}`)
          families.add(`plugin:${family}`)
          families.add(family.replace(/-/g, '_'))
        }
      }
    }
    const familyList = [...families]
    const filterKey = `${familyList.join(',')}|${[...denied].sort().join(',')}`
    const current = promptFilters.get(agent.id)
    if (current !== undefined && current.key === filterKey) return
    if (current !== undefined) {
      try {
        current.dispose?.()
      } catch {
        // A disposer that already ran is not an error.
      }
      promptFilters.delete(agent.id)
    }
    if (familyList.length === 0 && denied.size === 0) return
    const on = agent.ctx?.on
    if (typeof on !== 'function') return
    try {
      const dispose = on.call(
        agent.ctx,
        'system-prompt/assemble',
        async (_assembly, _context, next) => {
          const assembled = await next()
          try {
            return trimToolSdkSection(trimPromptSections(assembled, familyList), denied)
          } catch (error) {
            log(`prompt section filter skipped: ${error?.message ?? error}`)
            return assembled
          }
        },
        { prepend: true },
      )
      promptFilters.set(agent.id, { key: filterKey, families: familyList, dispose })
    } catch (error) {
      diag.lastError = String(error?.message ?? error)
      log(`prompt filter failed for ${mode.id}: ${error?.message ?? error}`)
    }
  }

  /** Profile this session should run: its stored choice, else the default. */
  const toolsetFor = (sessionId) => {
    refreshCatalog()
    const store = readSessions()
    const stored = store[sessionId]
    const id = typeof stored === 'string' ? stored : stored !== null && typeof stored === 'object' ? stored.mode : undefined
    return resolveModeId(catalog, typeof id === 'string' ? id : DEFAULT_TOOLSET)
  }

  const RESUMED_SOURCES = new Set(['resume', 'clear', 'compaction'])

  const mayTrimByDefault = (agent, source) => {
    const stored = readSessions()[agent.id]
    if (typeof stored === 'string') return true
    if (stored !== null && typeof stored === 'object' && typeof stored.mode === 'string') return true
    if (RESUMED_SOURCES.has(source)) return false
    return sessionBlank(ctx, agent)
  }

  const ensureToolset = (agent, position) => {
    if (live.has(agent.id)) return
    if (position?.turn !== 1 || position?.step !== 1) return
    if (!mayTrimByDefault(agent)) return
    const chosen = toolsetFor(agent.id)
    if (applyToolset(agent, chosen)) recordApplied(agent.id, chosen)
    installPromptFilter(agent, chosen)
  }

  ctx.on('agent/pre-step', async (payload, next) => {
    try {
      ensureToolset(payload.agent, payload)
    } catch (error) {
      log(`toolset apply skipped: ${error?.message ?? error}`)
    }
    return next()
  })

  ctx.on('agent/created', (payload) => {
    const agent = payload?.agent ?? payload
    if (agent?.id === undefined) return
    // Trim at creation, one macrotask later: inside agent/created the agent's
    // scope is still being bound, and restrict() there would re-link the scope.
    setTimeout(() => {
      try {
        if (live.has(agent.id)) return
        if (!mayTrimByDefault(agent, payload?.source)) return
        const chosen = toolsetFor(agent.id)
        if (applyToolset(agent, chosen)) recordApplied(agent.id, chosen)
        installPromptFilter(agent, chosen)
      } catch (error) {
        log(`toolset apply at creation skipped: ${error?.message ?? error}`)
      }
    }, 0)
  })

  /**
   * Run the source scan outside the session-creation path.
   *
   * The scan reads every loaded package and takes roughly a second; doing it
   * inside `agent/created` would freeze the host's only thread exactly when the
   * user is opening a conversation. It runs once shortly after load, and again
   * after a debounce when tools change (MCP servers connect late).
   */
  let scanTimer
  const scheduleScan = (delay = 1500) => {
    if (scanTimer !== undefined) clearTimeout(scanTimer)
    scanTimer = setTimeout(() => {
      scanTimer = undefined
      try {
        sourceIndexFor(globalSchemas())
      } catch (error) {
        log(`source scan skipped: ${error?.message ?? error}`)
      }
    }, delay)
    scanTimer.unref?.()
  }

  // Tool registration can finish after an agent exists (MCP connects late).
  ctx.on('tools/change', () => {
    invalidateSources()
    try {
      for (const agent of ctx.get('agents')?.list() ?? []) {
        if (live.has(agent.id)) applyToolset(agent, toolsetFor(agent.id))
      }
    } catch (error) {
      log(`toolset refresh skipped: ${error?.message ?? error}`)
    }
    scheduleScan(5000)
  })

  ctx.effect(() => {
    scheduleScan(0)
    return () => {
      if (scanTimer !== undefined) clearTimeout(scanTimer)
    }
  }, 'tools-manage: initial source scan')

  // Session records outlive the sessions they point at.
  diag.prunedSessions = pruneSessions()

  ctx.effect(
    () => ctx.webServer.register({ kind: 'exact', path: STATUS_PATH, handler: route(statusPayload) }),
    'tools-manage: status route',
  )
  ctx.effect(
    () => ctx.webServer.register({ kind: 'exact', path: DETAIL_PATH, handler: route(detailPayload) }),
    'tools-manage: detail route',
  )
  ctx.effect(
    () => ctx.webServer.register({ kind: 'exact', path: VERIFY_PATH, handler: route(verifyPayload) }),
    'tools-manage: verify route',
  )
  ctx.effect(
    () => ctx.webServer.register({ kind: 'exact', path: RESCAN_PATH, handler: route(rescanPayload) }),
    'tools-manage: rescan route',
  )
  ctx.effect(
    () =>
      ctx.webServer.register({
        kind: 'exact',
        path: MODES_PATH,
        handler: async (req, res) => {
          let status = 200
          let payload
          try {
            if (req.method !== 'POST') {
              status = 405
              payload = { ok: false, reason: 'method-not-allowed' }
            } else {
              const body = await readJsonBody(req)
              payload = saveCatalog(body)
              if (payload.ok !== true) status = 400
            }
          } catch (error) {
            status = 500
            payload = { ok: false, reason: error instanceof Error ? error.message : String(error) }
          }
          sendJson(res, status, payload)
        },
      }),
    'tools-manage: modes route',
  )
  ctx.effect(
    () =>
      ctx.webServer.register({
        kind: 'exact',
        path: AUTO_PATH,
        handler: async (req, res) => {
          let status = 200
          let payload
          try {
            if (req.method !== 'POST') {
              status = 405
              payload = { ok: false, reason: 'method-not-allowed' }
            } else {
              const started = Date.now()
              const globals = globalSchemas()
              const index = sourceIndexFor(globals)
              const result = await suggestAssignments(ctx, index.groups, catalog.modes, {
                groupTiers: catalog.groupTiers,
                toolTiers: catalog.toolTiers,
              })
              diag.auto = {
                at: new Date().toISOString(),
                ms: Date.now() - started,
                source: result.source,
                ...(result.error === undefined ? {} : { error: result.error }),
                ...(result.reason === undefined ? {} : { reason: result.reason }),
              }
              payload = {
                ok: true,
                source: result.source,
                groupTiers: result.groupTiers ?? {},
                toolTiers: result.toolTiers ?? {},
                reason: result.reason ?? '',
                changedGroups: result.changedGroups ?? 0,
                changedTools: result.changedTools ?? 0,
                ignoredGroups: result.ignoredGroups ?? 0,
                ignoredTools: result.ignoredTools ?? 0,
                ...(result.error === undefined ? {} : { warning: result.error }),
                ...(result.route === undefined ? {} : { route: result.route }),
              }
            }
          } catch (error) {
            status = 500
            payload = { ok: false, reason: error instanceof Error ? error.message : String(error) }
          }
          sendJson(res, status, payload)
        },
      }),
    'tools-manage: auto route',
  )
  ctx.effect(
    () =>
      ctx.webServer.register({
        kind: 'exact',
        path: SELECT_PATH,
        handler: async (req, res) => {
          let status = 200
          let payload
          try {
            if (req.method !== 'POST') {
              status = 405
              payload = { ok: false, reason: 'method-not-allowed' }
            } else {
              const url = new URL(req.url ?? SELECT_PATH, 'http://localhost')
              const sessionId = url.searchParams.get('sessionId') ?? ''
              const toolset = url.searchParams.get('toolset') ?? ''
              payload = selectPayload(ctx, refreshCatalog(), sessionId, toolset, live)
            }
          } catch (error) {
            status = 500
            payload = { ok: false, reason: error instanceof Error ? error.message : String(error) }
          }
          sendJson(res, status, payload)
        },
      }),
    'tools-manage: select route',
  )

  // Existing live agents predate this plugin instance after a reload. Install
  // their prompt filter now, so the PTC `tools:sdk` block is trimmed on the
  // next request even though their first step already happened.
  try {
    for (const agent of ctx.get('agents')?.list() ?? []) {
      const modeId = displayedToolset(ctx, catalog, agent, live, agent.id)
      if (typeof modeId === 'string') installPromptFilter(agent, modeId)
    }
  } catch (error) {
    log(`existing agent prompt filter skipped: ${error?.message ?? error}`)
  }

  // The route builders close over the live catalog and caches.
  function statusPayload(ctxArg, sessionId) {
    const agent = sessionId === undefined ? undefined : liveAgent(ctxArg, sessionId)
    const toolsetId = displayedToolset(ctxArg, catalog, agent, live, sessionId)
    const mode = catalog.modes.find((entry) => entry.id === toolsetId)
    const projected = agent !== undefined && !live.has(agent.id)
    let schemas = visibleSchemas(agent)
    if (projected && mode !== undefined) {
      const globals = globalSchemas()
      const names = globals.map((schema) => (typeof schema?.name === 'string' ? schema.name : '')).filter((toolName) => toolName !== '')
      const drop = new Set(fastDenyFor(mode, names))
      schemas = schemas.filter((schema) => {
        const toolName = typeof schema?.name === 'string' ? schema.name : ''
        return toolName === '' || !drop.has(toolName)
      })
    }
    const schemaChars = JSON.stringify(schemas).length
    const presetId = officialPreset(ctxArg, agent)
    const applied = agent !== undefined && live.has(agent.id)
    const blank = agent !== undefined ? sessionBlank(ctxArg, agent) : false
    const stored = agent === undefined ? undefined : readSessions()[agent.id]
    const pendingToolset = !applied
      && !blank
      && typeof stored === 'string'
      && stored !== 'mode-full'
      && catalog.modes.some((entry) => entry.id === stored)
      ? stored
      : undefined
    return {
      ok: true,
      sessionId: sessionId ?? null,
      live: agent !== undefined,
      session: agent !== undefined ? 'live' : mode === undefined ? 'unknown' : 'stored',
      nextSessionOnly: pendingToolset !== undefined,
      pendingToolset: pendingToolset === undefined ? undefined : catalog.modes.find((entry) => entry.id === pendingToolset)?.name,
      preset: presetId,
      toolset: mode?.id,
      toolsetName: mode?.name,
      policy: modePolicy(mode),
      blank,
      fixed: agent !== undefined && (!blank || applied),
      applied,
      projected,
      toolsets: [...catalog.modes]
        .sort((a, b) => (a.order ?? 0) - (b.order ?? 0))
        .map((entry) => ({
          id: entry.id,
          name: entry.name,
          short: TIER_BY_ID.get(modePolicy(entry))?.short ?? entry.name,
          category: TIER_BY_ID.get(modePolicy(entry))?.category ?? 'custom',
          policy: modePolicy(entry),
          current: entry.id === mode?.id,
        })),
      toolCount: schemas.length,
      schemaChars,
      estimatedTokens: Math.round(schemaChars / CHARS_PER_TOKEN),
      diag,
    }
  }

  function detailPayload(ctxArg, sessionId) {
    const agent = sessionId === undefined ? undefined : liveAgent(ctxArg, sessionId)
    const globals = globalSchemas()
    const globalNames = globals.map((schema) => (typeof schema?.name === 'string' ? schema.name : '')).filter((toolName) => toolName !== '')
    const globalSet = new Set(globalNames)
    const visible = visibleSchemas(agent)
    // Scoped (preset-owned) tools are visible but cannot be trimmed. Attribute
    // them from the same scan so the panel's tool list shows their source too;
    // `allTools` below stays global-only for the editor.
    const union = [...globals]
    for (const schema of visible) {
      const toolName = typeof schema?.name === 'string' ? schema.name : ''
      if (toolName !== '' && !globalSet.has(toolName)) union.push(schema)
    }
    const index = sourceIndexFor(union)

    const metaOf = (schema) => {
      const toolName = typeof schema?.name === 'string' ? schema.name : '?'
      const source = index.sources.get(toolName) ?? { id: 'unknown', label: '未识别来源', detail: '', package: '', kind: 'unknown' }
      const tiers = index.tiers.get(toolName) ?? []
      return {
        name: toolName,
        tokens: tokensOf(schema),
        source,
        tiers,
        defaultTiers: tiersForTool(toolName, source, {}),
        restrictable: globalSet.has(toolName),
      }
    }

    const tools = visible.map(metaOf).sort((left, right) => right.tokens - left.tokens || left.name.localeCompare(right.name))
    const allTools = globals
      .map(metaOf)
      .sort((left, right) => left.name.localeCompare(right.name))
    const groups = groupTools(allTools.map((tool) => ({ name: tool.name, tokens: tool.tokens, source: tool.source, tiers: tool.tiers })))

    const chars = tools.reduce((sum, tool) => sum + tool.tokens * CHARS_PER_TOKEN, 0)
    const totals = { tools: tools.length, chars, estimatedTokens: Math.round(chars / CHARS_PER_TOKEN) }
    // Preset/agent-scoped tools are visible in every profile and cannot be
    // trimmed. Count them in every mode row, otherwise the measured current
    // row (which includes them) cannot be compared with the estimates.
    const scopedTools = tools.filter((tool) => tool.restrictable === false)
    const scopedTokens = scopedTools.reduce((sum, tool) => sum + tool.tokens, 0)
    const scoped = { tools: scopedTools.length, estimatedTokens: scopedTokens }
    const currentId = displayedToolset(ctxArg, catalog, agent, live, sessionId)
    const applied = agent !== undefined && live.has(agent.id)
    const recorded = agent === undefined ? undefined : recordedToolset(agent.id)
    const trimmed = applied || recorded !== undefined
    const baselineBase = estimateTools(globals, [])
    const baseline = {
      tools: baselineBase.tools + scopedTools.length,
      estimatedTokens: baselineBase.estimatedTokens + scopedTokens,
    }
    const toolsets = []
    for (const mode of [...catalog.modes].sort((a, b) => (a.order ?? 0) - (b.order ?? 0))) {
      const current = mode.id === currentId
      const deny = denyFor(mode, globalNames, index)
      const measured = current && (applied || deny.length === 0 || recorded === mode.id)
      const estimate = estimateTools(globals, deny)
      const footprint = measured
        ? { tools: tools.length, estimatedTokens: Math.round(chars / CHARS_PER_TOKEN), measured: true }
        : { tools: estimate.tools + scopedTools.length, estimatedTokens: estimate.estimatedTokens + scopedTokens }
      const policy = modePolicy(mode)
      toolsets.push({
        id: mode.id,
        name: mode.name,
        order: mode.order ?? 0,
        policy,
        category: TIER_BY_ID.get(policy)?.category ?? 'custom',
        short: TIER_BY_ID.get(policy)?.short ?? mode.name,
        allow: mode.allow ?? [],
        deny: mode.deny ?? [],
        manualCount: (mode.allow?.length ?? 0) + (mode.deny?.length ?? 0),
        current,
        ...footprint,
        savedTokens: Math.max(0, baseline.estimatedTokens - footprint.estimatedTokens),
      })
    }
    return {
      ok: true,
      sessionId: sessionId ?? null,
      live: agent !== undefined,
      applied,
      trimmed,
      preset: officialPreset(ctxArg, agent),
      toolset: currentId,
      toolsetName: catalog.modes.find((mode) => mode.id === currentId)?.name,
      toolsets,
      tools,
      allTools,
      scopedTools,
      groups,
      groupTiers: catalog.groupTiers,
      toolTiers: catalog.toolTiers,
      sourceOverrides: catalog.sourceOverrides,
      tierDefs: TIERS,
      baseline,
      totals,
      scoped,
      sourceScan: diag.sourceScan,
    }
  }

  function verifyPayload(ctxArg, sessionId) {
    if (sessionId === undefined || sessionId === '') return { ok: false, reason: 'no-session' }
    const globals = globalSchemas()
    const index = sourceIndexFor(globals)
    const names = globals.map((schema) => (typeof schema?.name === 'string' ? schema.name : '')).filter((toolName) => toolName !== '')
    const modes = catalog.modes.map((mode) => ({ id: mode.id, deny: denyFor(mode, names, index) }))
    const evidence = sessionEvidence(sessionId, modes)
    const stored = readSessions()[sessionId]
    const recorded = typeof stored === 'string' ? stored : stored?.mode
    return {
      ok: true,
      sessionId,
      log: evidence.log,
      ...(evidence.error === undefined ? {} : { error: evidence.error }),
      requestCount: evidence.requests.length,
      requests: evidence.requests.slice(0, 20),
      first: evidence.first,
      recorded,
    }
  }

  function rescanPayload(ctxArg) {
    invalidateSources()
    const globals = globalSchemas()
    const index = sourceIndexFor(globals)
    return {
      ok: true,
      ms: index.ms,
      packages: index.packages,
      ambiguous: index.ambiguous,
      groups: index.groups.map((group) => ({ id: group.id, label: group.label, count: group.tools.length, tokens: group.tokens })),
    }
  }

  /** Close over the live cache in `route` handlers. */
  function route(build) {
    return async (req, res) => {
      let status = 200
      let payload
      try {
        const url = new URL(req.url ?? '/', 'http://localhost')
        refreshCatalog()
        payload = await build(ctx, url.searchParams.get('sessionId') ?? undefined)
      } catch (error) {
        status = 500
        payload = { ok: false, error: error instanceof Error ? error.message : String(error) }
      }
      sendJson(res, status, payload)
    }
  }
}

/** Resolve the profile a session runs: its own choice when it still exists, else the first by order. */
export function resolveModeId(catalog, wanted) {
  const modes = Array.isArray(catalog?.modes) ? catalog.modes : []
  if (modes.length === 0) return wanted ?? DEFAULT_TOOLSET
  if (typeof wanted === 'string' && modes.some((entry) => entry.id === wanted)) return wanted
  const first = [...modes].sort((a, b) => (a.order ?? 0) - (b.order ?? 0))[0]
  return first?.id ?? wanted ?? DEFAULT_TOOLSET
}

/** The profile a session carries when it has no live agent. */
function storedToolsetFor(sessionId, catalog) {
  if (sessionId === undefined || sessionId === '') return undefined
  const recorded = recordedToolset(sessionId)
  if (recorded !== undefined && catalog.modes.some((entry) => entry.id === recorded)) return recorded
  return findSessionLog(sessionId) === undefined ? undefined : 'mode-full'
}

/** The profile this agent actually runs. */
function displayedToolset(ctx, catalog, agent, live, sessionId) {
  if (agent === undefined) return storedToolsetFor(sessionId, catalog)
  const applied = live.get(agent.id)?.toolset
  if (typeof applied === 'string' && catalog.modes.some((entry) => entry.id === applied)) return applied
  const recorded = recordedToolset(agent.id)
  if (recorded !== undefined && catalog.modes.some((entry) => entry.id === recorded)) return recorded
  const blank = sessionBlank(ctx, agent)
  const stored = readSessions()[agent.id]
  if (blank && typeof stored === 'string' && catalog.modes.some((entry) => entry.id === stored)) return stored
  return blank ? DEFAULT_TOOLSET : 'mode-full'
}

/** The profile a session was actually trimmed to, as written at its first step. */
function recordedToolset(sessionId) {
  const value = readSessions()[sessionId]
  if (value !== null && typeof value === 'object' && typeof value.mode === 'string') return value.mode
  return undefined
}

/** Whether this session has not started a turn yet (informational only). */
function sessionBlank(ctx, agent) {
  try {
    const boundary = ctx.get('sessionProjections')?.stateOf(agent.session, 'turnBoundary')
    if (boundary === undefined) return true
    return boundary.openTurnStartSeq === null && boundary.lastTurn === 0
  } catch {
    return false
  }
}

/** @returns {object | undefined} the live Agent registered for this session id. */
function liveAgent(ctx, sessionId) {
  try {
    return ctx.get('agents')?.get(sessionId)
  } catch {
    return undefined
  }
}

/** The official preset this agent runs (display only; never changed here). */
function officialPreset(ctx, agent) {
  if (agent === undefined) return undefined
  try {
    const composed = ctx.get('agentPresets')?.composedPreset(agent.ctx)
    if (typeof composed === 'string' && composed !== '') return composed
  } catch {
    // Fall through to the session projection.
  }
  try {
    const value = ctx.get('sessionProjections')?.stateOf(agent.session, 'agentPreset')
    if (typeof value === 'string' && value !== '') return value
  } catch {
    // No projection registry.
  }
  return undefined
}

/** Switch one session's profile: persist the choice, then apply it live. */
function selectPayload(ctx, catalog, sessionId, toolsetId, live) {
  if (sessionId === '') return { ok: false, reason: 'no-session' }
  if (!catalog.modes.some((entry) => entry.id === toolsetId)) return { ok: false, reason: 'unknown-toolset' }
  const agent = liveAgent(ctx, sessionId)
  if (agent === undefined) return { ok: false, reason: 'no-live-agent' }
  if (!sessionBlank(ctx, agent)) {
    return { ok: false, reason: 'session-started', toolset: displayedToolset(ctx, catalog, agent, live, sessionId) }
  }
  writeSession(sessionId, toolsetId)
  return { ok: true, toolset: toolsetId, stored: true, applied: false }
}

/** Per-session profile choices. */
function sessionsPath() {
  return catalogPath().replace(/catalog\.json$/, 'sessions.json')
}

function readSessions() {
  try {
    const file = sessionsPath()
    if (!fs.existsSync(file)) return {}
    const parsed = JSON.parse(fs.readFileSync(file, 'utf8'))
    return parsed !== null && typeof parsed === 'object' ? parsed : {}
  } catch {
    return {}
  }
}

/** Drop records whose session directory no longer exists. */
export function pruneSessions() {
  try {
    const home = path.resolve(catalogPath(), '..', '..', '..')
    const root = path.join(home, 'sessions')
    const buckets = fs.readdirSync(root, { withFileTypes: true }).filter((entry) => entry.isDirectory())
    const known = new Set()
    for (const bucket of buckets) {
      let entries = []
      try {
        entries = fs.readdirSync(path.join(root, bucket.name), { withFileTypes: true })
      } catch {
        continue
      }
      for (const entry of entries) {
        if (entry.isDirectory() && entry.name.startsWith('session-')) known.add(entry.name)
      }
    }
    if (known.size === 0) return { removed: 0, kept: Object.keys(readSessions()).length }
    const store = readSessions()
    const kept = {}
    const removed = []
    for (const [id, value] of Object.entries(store)) {
      if (!id.startsWith('session-') || known.has(id)) kept[id] = value
      else removed.push(id)
    }
    if (removed.length > 0) {
      const file = sessionsPath()
      fs.mkdirSync(path.dirname(file), { recursive: true })
      fs.writeFileSync(file, `${JSON.stringify(kept, null, 2)}\n`, 'utf8')
    }
    return { removed: removed.length, kept: Object.keys(kept).length }
  } catch {
    return { removed: 0 }
  }
}

function writeSession(sessionId, toolsetId) {
  try {
    const file = sessionsPath()
    const store = readSessions()
    store[sessionId] = toolsetId
    fs.mkdirSync(path.dirname(file), { recursive: true })
    fs.writeFileSync(file, `${JSON.stringify(store, null, 2)}\n`, 'utf8')
  } catch {
    // A failed write only loses the memory of this choice.
  }
}

/** Remember that this session's tools really were trimmed to `toolsetId`. */
function recordApplied(sessionId, toolsetId) {
  try {
    const file = sessionsPath()
    const store = readSessions()
    const previous = store[sessionId]
    if (previous !== null && typeof previous === 'object' && previous.mode === toolsetId) return
    store[sessionId] = { mode: toolsetId, appliedAt: new Date().toISOString() }
    fs.mkdirSync(path.dirname(file), { recursive: true })
    fs.writeFileSync(file, `${JSON.stringify(store, null, 2)}\n`, 'utf8')
  } catch {
    // Losing this only costs the label after the next plugin reload.
  }
}

/** Drop prompt sections owned by denied tool families. */
export function trimPromptSections(assembled, families) {
  if (!Array.isArray(families) || families.length === 0) return assembled
  const sections = assembled?.sections
  if (!Array.isArray(sections)) return assembled
  const kept = sections.filter((section) => {
    const sectionName = String(section?.name ?? '').toLowerCase()
    return sectionName === '' || !families.includes(sectionName)
  })
  if (kept.length === sections.length) return assembled
  return { ...assembled, sections: kept }
}

/**
 * Remove denied tools from the PTC `tools:sdk` declaration block.
 *
 * PTC mode sends only `run_code` as a direct tool; the generated SDK block is
 * the model's only declaration of every tool. That block is assembled from the
 * tool provider and can race the per-agent restriction (the first prompt may be
 * assembled before `tools.restrict()` lands). Trimming the block here keeps the
 * model's declared API aligned with the profile even when the restriction lands
 * late. Only the `tools:sdk` section is touched.
 */
export function trimToolSdkSection(assembled, denied) {
  if (!(denied instanceof Set) || denied.size === 0) return assembled
  const sections = assembled?.sections
  if (!Array.isArray(sections)) return assembled
  let changed = false
  const next = sections.map((section) => {
    if (section?.name !== 'tools:sdk' || typeof section.text !== 'string') return section
    const text = trimSdkDeclarations(section.text, denied)
    if (text === section.text) return section
    changed = true
    return { ...section, text }
  })
  return changed ? { ...assembled, sections: next } : assembled
}

/** Remove top-level `name: ...` declarations for denied tools from one SDK block. */
function trimSdkDeclarations(text, denied) {
  const lines = text.split('\n')
  const out = []
  let index = 0
  while (index < lines.length) {
    const line = lines[index]
    const match = /^  ([A-Za-z_$][A-Za-z0-9_$]*)\??: /.exec(line)
    if (match === null || !denied.has(match[1])) {
      out.push(line)
      index += 1
      continue
    }
    // Skip the declaration and its nested lines. The next top-level
    // declaration starts with exactly two spaces + an identifier; the tools
    // object ends with `};`. A closing `  } & Record...;` belongs to the
    // removed declaration and is skipped.
    index += 1
    while (index < lines.length) {
      const candidate = lines[index]
      if (/^  [A-Za-z_$][A-Za-z0-9_$]*\??: /.test(candidate) || /^};?\s*$/.test(candidate)) break
      index += 1
    }
  }
  return out.join('\n')
}

/** Read a bounded JSON request body. */
function readJsonBody(req, limit = 512 * 1024) {
  return new Promise((resolve, reject) => {
    let text = ''
    req.setEncoding?.('utf8')
    req.on('data', (chunk) => {
      text += chunk
      if (text.length > limit) {
        reject(new Error('payload-too-large'))
        req.destroy?.()
      }
    })
    req.on('end', () => {
      if (text === '') {
        resolve({})
        return
      }
      try {
        resolve(JSON.parse(text))
      } catch {
        reject(new Error('invalid-json'))
      }
    })
    req.on('error', reject)
  })
}

function sendJson(res, status, payload) {
  res.statusCode = status
  res.setHeader('content-type', 'application/json; charset=utf-8')
  res.setHeader('cache-control', 'no-store')
  res.end(JSON.stringify(payload))
}
