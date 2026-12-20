/**
 * dsh-tools-manage — catalog, tier policy and tool classification.
 *
 * The catalog is user-editable JSON. A mode is either:
 *   - a policy mode (`policy: "basic" | "dev-software" | ... | "full"`), whose
 *     membership is derived from the current tools on every apply, plus small
 *     `allow` / `deny` overrides; or
 *   - a custom mode (no `policy`), whose `deny` list is the explicit rule.
 *
 * Deriving policy modes at apply time is what keeps them correct when a plugin
 * adds or removes tools: a saved list of 170 tool names would go stale.
 */
import fs from 'node:fs'
import path from 'node:path'

export const CATALOG_VERSION = 2

/** Fixed tier ladder. `full` is a mode policy, never a per-tool assignment. */
export const TIERS = [
  { id: 'basic', name: '基础档', short: '基础', order: 10, category: 'basic' },
  { id: 'dev-software', name: '开发档 · 软件', short: '软件', order: 20, category: 'dev' },
  { id: 'dev-hardware', name: '开发档 · 硬件', short: '硬件', order: 30, category: 'dev' },
  { id: 'dev-embedded', name: '开发档 · 嵌入式', short: '嵌入式', order: 40, category: 'dev' },
  { id: 'office', name: '办公档', short: '办公', order: 50, category: 'office' },
  { id: 'modeling', name: '建模档', short: '建模', order: 60, category: 'modeling' },
  { id: 'full', name: '全量档', short: '全量', order: 70, category: 'full' },
]

export const TIER_IDS = new Set(TIERS.map((tier) => tier.id))
export const TIER_BY_ID = new Map(TIERS.map((tier) => [tier.id, tier]))

/** Assignment tiers: `full` is not assignable to a single tool. */
export const ASSIGNABLE_TIERS = TIERS.filter((tier) => tier.id !== 'full').map((tier) => tier.id)
const ASSIGNABLE_SET = new Set(ASSIGNABLE_TIERS)

export const DEFAULT_MODES = [
  { id: 'mode-basic', name: '基础档', order: 10, policy: 'basic', allow: [], deny: [] },
  { id: 'mode-dev-software', name: '开发档 · 软件', order: 20, policy: 'dev-software', allow: [], deny: [] },
  { id: 'mode-dev-hardware', name: '开发档 · 硬件', order: 30, policy: 'dev-hardware', allow: [], deny: [] },
  { id: 'mode-dev-embedded', name: '开发档 · 嵌入式', order: 40, policy: 'dev-embedded', allow: [], deny: [] },
  { id: 'mode-office', name: '办公档', order: 50, policy: 'office', allow: [], deny: [] },
  { id: 'mode-modeling', name: '建模档', order: 60, policy: 'modeling', allow: [], deny: [] },
  { id: 'mode-full', name: '全量档', order: 70, policy: 'full', allow: [], deny: [] },
]

export function defaultCatalog() {
  return {
    version: CATALOG_VERSION,
    modes: DEFAULT_MODES.map((mode) => ({ ...mode, allow: [...mode.allow], deny: [...mode.deny] })),
    groupTiers: {},
    toolTiers: {},
    sourceOverrides: {},
  }
}

export function catalogPath() {
  const home = process.env.DSH_HOME ?? path.join(process.env.USERPROFILE ?? process.env.HOME ?? '.', '.dsh')
  return path.join(home, 'state', 'tools-manage', 'catalog.json')
}

/** Last successful parse, keyed by `mtime + size`. */
let cached = { key: undefined, value: undefined }

/** Read the catalog, creating it from the built-in defaults on first run. */
export function loadCatalog(log) {
  const file = catalogPath()
  try {
    if (!fs.existsSync(file)) {
      fs.mkdirSync(path.dirname(file), { recursive: true })
      fs.writeFileSync(file, `${JSON.stringify(defaultCatalog(), null, 2)}\n`, 'utf8')
      cached = { key: undefined, value: undefined }
    }
    const stat = fs.statSync(file)
    const key = `${file}|${stat.mtimeMs}|${stat.size}`
    if (cached.key === key && cached.value !== undefined) return cached.value
    const parsed = JSON.parse(fs.readFileSync(file, 'utf8'))
    const normalized = normalizeCatalogInput(parsed)
    if (normalized.error !== undefined) {
      log?.(`catalog invalid, keeping the last good copy: ${normalized.error}`)
      return cached.value ?? defaultCatalog()
    }
    cached = { key, value: normalized.catalog }
    return normalized.catalog
  } catch (error) {
    log?.(`catalog unreadable, keeping the last good copy: ${error?.message ?? error}`)
    return cached.value ?? defaultCatalog()
  }
}

/** Validate one submitted mode list. */
export function normalizeModes(input) {
  if (!Array.isArray(input)) return { error: 'modes must be an array' }
  const seen = new Set()
  const modes = []
  for (const [index, raw] of input.entries()) {
    const name = typeof raw?.name === 'string' ? raw.name.trim() : ''
    if (name === '') return { error: `mode #${index + 1} needs a name` }
    const wanted = typeof raw?.id === 'string' ? raw.id.trim() : ''
    const id = wanted === '' ? `mode-custom-${index + 1}` : wanted
    if (!/^[a-z0-9][a-z0-9_-]*$/i.test(id)) return { error: `invalid mode id: ${id}` }
    if (seen.has(id)) return { error: `duplicate mode id: ${id}` }
    seen.add(id)
    const rawPolicy = typeof raw?.policy === 'string' ? raw.policy.trim() : ''
    const policy = rawPolicy === '' ? undefined : rawPolicy
    if (policy !== undefined && !TIER_IDS.has(policy)) return { error: `unknown policy: ${policy}` }
    const readPatterns = (value) =>
      Array.isArray(value)
        ? value
            .filter((pattern) => typeof pattern === 'string' && pattern.trim() !== '')
            .map((pattern) => pattern.trim())
            .slice(0, 2000)
        : []
    let allow = readPatterns(raw?.allow)
    let deny = readPatterns(raw?.deny)
    if (policy === 'full') {
      allow = []
      deny = []
    }
    const order = Number.isFinite(raw?.order) ? raw.order : (index + 1) * 10
    const mode = { id, name: name.slice(0, 40), order, allow, deny }
    if (policy !== undefined) mode.policy = policy
    modes.push(mode)
  }
  if (modes.length === 0) return { error: 'at least one mode is required' }
  return { modes }
}

/** Validate a source-id → tier[] map. Unknown keys are accepted; bad tiers are dropped. */
export function normalizeTierMap(input, limit = 5000) {
  if (input === undefined || input === null) return {}
  if (typeof input !== 'object' || Array.isArray(input)) return {}
  const out = {}
  for (const [key, value] of Object.entries(input).slice(0, limit)) {
    if (typeof key !== 'string' || key === '' || !Array.isArray(value)) continue
    const tiers = [...new Set(value.filter((tier) => typeof tier === 'string' && ASSIGNABLE_SET.has(tier)))]
    tiers.sort((a, b) => (TIER_BY_ID.get(a)?.order ?? 0) - (TIER_BY_ID.get(b)?.order ?? 0))
    out[key.slice(0, 200)] = tiers
  }
  return out
}

/** Validate a tool-name → source-id/package map. */
export function normalizeSourceOverrides(input, limit = 5000) {
  if (input === undefined || input === null) return {}
  if (typeof input !== 'object' || Array.isArray(input)) return {}
  const out = {}
  for (const [key, value] of Object.entries(input).slice(0, limit)) {
    if (typeof key !== 'string' || key === '' || typeof value !== 'string' || value.trim() === '') continue
    out[key.slice(0, 200)] = value.trim().slice(0, 300)
  }
  return out
}

/** Validate a complete catalog body. */
export function normalizeCatalogInput(input) {
  if (input === null || typeof input !== 'object') return { error: 'catalog must be an object' }
  const modes = normalizeModes(input.modes)
  if (modes.error !== undefined) return { error: modes.error }
  return {
    catalog: {
      version: CATALOG_VERSION,
      modes: modes.modes,
      groupTiers: normalizeTierMap(input.groupTiers),
      toolTiers: normalizeTierMap(input.toolTiers),
      sourceOverrides: normalizeSourceOverrides(input.sourceOverrides),
      ...(typeof input.updatedAt === 'string' ? { updatedAt: input.updatedAt } : {}),
    },
  }
}

/** `name*` matches a prefix; anything else matches exactly. */
export function matchesAny(toolName, patterns) {
  for (const pattern of patterns ?? []) {
    if (typeof pattern !== 'string' || pattern === '') continue
    if (pattern.endsWith('*')) {
      if (toolName.startsWith(pattern.slice(0, -1))) return true
    } else if (toolName === pattern) return true
  }
  return false
}

/** Packages that enhance a native capability and therefore belong in 基础档. */
const BASIC_ENHANCEMENTS = new Set([
  'dsh-live-terminal',
  'dsh-mnemon',
  'dsh-unlag',
  'dsh-rewind-plugin',
  'dsh-context',
  'dsh-prompt-library',
  'dsh-better-sidebar',
  'dsh-better-reasoning-effort',
  'dsh-model-tidy',
  'dsh-goodies',
  'dsh-file-drag',
  '@yh4922/dsh-workspace',
  '@changfenhuang/dsh-genui',
  '@xiaohuangbo/dsh-root-bridge',
  '@xxxyz/dsh-mcp-manager',
  '@deepseek-ai/dsh-subagent-claude-code',
])

/** Known source packages, so a group is classified the same way on every scan. */
const KNOWN_PACKAGE_TIERS = new Map([
  ['dsh-logcat', ['dev-embedded', 'dev-hardware']],
  ['dsh-ffmpeg', ['office']],
  ['dsh-server-deck', ['dev-software', 'dev-hardware']],
  ['dsh-sql', ['dev-software']],
  ['dsh-laya', ['dev-software']],
  ['dsh-adapter-qq', []],
  ['dsh-ide-git', ['dev-software']],
  ['dsh-taskboard', ['dev-software']],
  ['dsh-live-terminal', ['basic']],
  ['dsh-mnemon', ['basic']],
  ['dsh-unlag', ['basic']],
  ['@hyzyn/dsh-docker', ['dev-software']],
  ['@doctor-pan-code/ncm-player5', ['office']],
  ['@michengai/dsh-archive-manager', ['office']],
  ['@yh4922/dsh-workspace', ['basic']],
  ['@changfenhuang/dsh-genui', ['basic']],
  ['@xiaohuangbo/dsh-root-bridge', ['basic']],
  ['@xxxyz/dsh-mcp-manager', ['basic']],
  ['@deepseek-ai/dsh-tool-office', ['office']],
  ['@deepseek-ai/dsh-subagent-claude-code', ['basic']],
])

const OFFICE_TOOL = /^(office|docx|pptx|xlsx|pdf|ppt|wps|excel|word)_/i
const MEDIA_TOOL = /^(ffmpeg|video|audio|ncm|media|subtitle)_/i
const MODELING_TOOL = /^(cad|sw|solidworks|blender|freecad|fusion|sketchup|rhino|revit|catia|onshape|3d|mesh)_/i
const EMBEDDED_TOOL = /^(adb|frida|mem|proc|logcat|device|input|screen|ui|app|crash|serial|flash|jtag|openocd|esptool|gpio)_/i
const SOFTWARE_TOOL = /^(docker|sql|git|server_deck|mcp_manager|taskboard|unlag|laya|ide|workspace)_/i

function hasAny(text, regex) {
  return typeof text === 'string' && regex.test(text)
}

/** Tier assignment for one source package/server, before per-tool overrides. */
export function defaultTiersForSource(source) {
  if (source === undefined || source === null) return []
  if (source.kind === 'mcp') {
    const server = String(source.server ?? source.package ?? '')
    if (hasAny(server, /solidworks|cad|blender|3d|fusion|sketchup|rhino|freecad|revit|catia|onshape|zbrush|maya|mesh/i)) return ['modeling']
    if (hasAny(server, /office|excel|word|powerpoint|ppt|pdf|wps|outlook/i)) return ['office']
    if (hasAny(server, /adb|android|serial|embedded|esp|arduino|jtag|openocd|firmware/i)) return ['dev-embedded', 'dev-hardware']
    return ['dev-software']
  }
  const pkg = typeof source.package === 'string' ? source.package : ''
  if (pkg === '') return []
  if (KNOWN_PACKAGE_TIERS.has(pkg)) return [...KNOWN_PACKAGE_TIERS.get(pkg)]
  if (pkg.startsWith('@deepseek-ai/')) {
    if (hasAny(pkg, /office|docx|pptx|xlsx|pdf|ppt/i)) return ['office']
    return ['basic']
  }
  if (BASIC_ENHANCEMENTS.has(pkg)) return ['basic']
  if (hasAny(pkg, /ffmpeg|office|docx|pptx|xlsx|pdf|video|media|ncm|audio|archive/i)) return ['office']
  if (hasAny(pkg, /cad|solidworks|blender|3d|fusion|sketchup|rhino|freecad|revit|catia|onshape/i)) return ['modeling']
  if (hasAny(pkg, /logcat|adb|frida|android|embedded|serial|arduino|platformio|esptool|openocd|firmware/i)) return ['dev-embedded', 'dev-hardware']
  if (hasAny(pkg, /server-deck|server_deck/i)) return ['dev-software', 'dev-hardware']
  if (hasAny(pkg, /docker|sql|git|ide|terminal|taskboard|context|mnemon|laya|unlag|rewind|workspace|mcp-manager|genui|root-bridge/i)) return ['dev-software']
  return []
}

/**
 * Tiers for one tool.
 *
 * Order matters: a per-tool override wins, then a group override, then a native
 * package, then the curated package table, then generic tool-name rules.
 */
export function tiersForTool(name, source, overrides = {}) {
  const toolTiers = overrides.toolTiers?.[name]
  if (Array.isArray(toolTiers)) return toolTiers
  const groupTiers = source?.id === undefined ? undefined : overrides.groupTiers?.[source.id]
  if (Array.isArray(groupTiers)) return groupTiers
  if (source?.kind === 'native' || (typeof source?.package === 'string' && source.package.startsWith('@deepseek-ai/'))) {
    return defaultTiersForSource(source)
  }
  if (source?.package !== undefined && KNOWN_PACKAGE_TIERS.has(source.package)) {
    return [...KNOWN_PACKAGE_TIERS.get(source.package)]
  }
  if (OFFICE_TOOL.test(name)) return ['office']
  if (MEDIA_TOOL.test(name)) return ['office']
  if (MODELING_TOOL.test(name)) return ['modeling']
  if (EMBEDDED_TOOL.test(name)) return ['dev-embedded', 'dev-hardware']
  if (SOFTWARE_TOOL.test(name)) return ['dev-software']
  return defaultTiersForSource(source)
}

/** The policy a mode follows; custom modes have no policy. */
export function modePolicy(mode) {
  return typeof mode?.policy === 'string' && TIER_IDS.has(mode.policy) ? mode.policy : undefined
}

/**
 * Compute the deny list one mode needs for the given tool names.
 *
 * @param mode - catalog mode.
 * @param allNames - every global tool name.
 * @param tiersOf - `(name) => string[]` effective tiers.
 */
export function effectiveDeny(mode, allNames, tiersOf) {
  const allow = mode?.allow ?? []
  const deny = mode?.deny ?? []
  const policy = modePolicy(mode)
  if (policy === undefined) {
    return allNames.filter((name) => matchesAny(name, deny) && !matchesAny(name, allow))
  }
  if (policy === 'full') return []
  // 基础档 is the base layer of every domain profile: a tool tagged `basic`
  // stays in dev / office / modeling as well.
  const includeBasic = policy !== 'basic'
  const out = []
  for (const name of allNames) {
    const tiers = tiersOf(name)
    // `undefined` means "not attributed yet". Keep the tool until the source
    // scan finishes, so a session never loses a tool merely because the scan
    // has not run; a later re-apply can only tighten.
    if (tiers === undefined) continue
    const inPolicy = Array.isArray(tiers)
      && (tiers.includes(policy) || (includeBasic && tiers.includes('basic')))
    const kept = (inPolicy || matchesAny(name, allow)) && !matchesAny(name, deny)
    if (!kept) out.push(name)
  }
  return out
}

/** Whether a tool is kept by a policy mode before its manual overrides. */
export function policyKeeps(mode, tiers) {
  const policy = modePolicy(mode)
  if (policy === undefined) return false
  if (policy === 'full') return true
  if (!Array.isArray(tiers)) return false
  if (tiers.includes(policy)) return true
  return policy !== 'basic' && tiers.includes('basic')
}

/** Effective keep state for one tool, including manual overrides. */
export function modeKeeps(mode, name, tiers) {
  const policy = modePolicy(mode)
  if (policy === undefined) return !matchesAny(name, mode?.deny) || matchesAny(name, mode?.allow)
  const inPolicy = policyKeeps(mode, tiers)
  return (inPolicy || matchesAny(name, mode?.allow)) && !matchesAny(name, mode?.deny)
}
