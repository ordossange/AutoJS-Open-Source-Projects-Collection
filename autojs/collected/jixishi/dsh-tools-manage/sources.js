/**
 * dsh-tools-manage — tool → owning plugin attribution.
 *
 * DSH's tool registry stores definitions, not owners, so attribution is built
 * from three sources, strongest first:
 *
 *   1. MCP names: `mcp__<server>__<tool>` names the server outright.
 *   2. A registration probe installed while this plugin is loaded: it records
 *      `this.ctx.fiber.entry.options.name` for every tool registered after us.
 *   3. A bounded static scan of the loaded packages' Host JavaScript. A tool
 *      name is matched inside `defineTool({ name: ... })` / `register({ name })`
 *      and, when that is ambiguous, the tool description is matched against the
 *      package text.
 *
 * The scan is lazy and cached: opening the panel is the only time it runs.
 */
import fs from 'node:fs'
import path from 'node:path'
import { createRequire } from 'node:module'

import { defaultTiersForSource, tiersForTool } from './catalog.js'

export const UNKNOWN_SOURCE = Object.freeze({
  id: 'unknown',
  label: '未识别来源',
  detail: '',
  package: '',
  kind: 'unknown',
})

const NATIVE_SOURCE = Object.freeze({
  id: 'native',
  label: 'DSH 原生',
  detail: '官方工具',
  package: '@deepseek-ai/dsh',
  kind: 'native',
})

/** Friendly names for packages whose npm name is too long for a row. */
export const SOURCE_LABELS = {
  'dsh-logcat': 'dsh-logcat',
  'dsh-ffmpeg': 'dsh-ffmpeg',
  'dsh-sql': 'dsh-sql',
  'dsh-server-deck': 'dsh-server-deck',
  'dsh-laya': 'dsh-laya',
  'dsh-adapter-qq': 'dsh-adapter-qq',
  'dsh-live-terminal': 'dsh-live-terminal',
  'dsh-mnemon': 'dsh-mnemon',
  'dsh-unlag': 'dsh-unlag',
  'dsh-ide-git': 'dsh-ide-git',
  'dsh-taskboard': 'dsh-taskboard',
  'dsh-prompt-library': 'dsh-prompt-library',
  '@hyzyn/dsh-docker': 'dsh-docker',
  '@xxxyz/dsh-mcp-manager': 'dsh-mcp-manager',
  '@changfenhuang/dsh-genui': 'dsh-genui',
  '@xiaohuangbo/dsh-root-bridge': 'dsh-root-bridge',
  '@yh4922/dsh-workspace': 'dsh-workspace',
  '@doctor-pan-code/ncm-player5': 'dsh-ncm-player',
  '@michengai/dsh-archive-manager': 'dsh-archive-manager',
  '@deepseek-ai/dsh-subagent-claude-code': 'dsh-subagent-claude-code',
}

/** Short native family labels, so the source column says more than "DSH 原生". */
export const NATIVE_DETAIL = {
  '@deepseek-ai/dsh-tool-fs': '文件',
  '@deepseek-ai/dsh-tool-fs-search': '搜索',
  '@deepseek-ai/dsh-tool-bash': 'Bash',
  '@deepseek-ai/dsh-tool-pwsh': 'PowerShell',
  '@deepseek-ai/dsh-tool-todo': '待办',
  '@deepseek-ai/dsh-tool-ask-user': '提问',
  '@deepseek-ai/dsh-tool-web': '网页',
  '@deepseek-ai/dsh-tool-skill': '技能',
  '@deepseek-ai/dsh-tool-subagent': '子代理',
  '@deepseek-ai/dsh-tool-subagent-control': '子代理控制',
  '@deepseek-ai/dsh-tool-workflow': '工作流',
  '@deepseek-ai/dsh-tool-jobs': '后台任务',
  '@deepseek-ai/dsh-tool-goal': '目标',
  '@deepseek-ai/dsh-tool-schedule': '定时',
  '@deepseek-ai/dsh-tool-terminal': '终端',
  '@deepseek-ai/dsh-tool-present': '交付',
  '@deepseek-ai/dsh-tool-session-query': '会话检索',
  '@deepseek-ai/dsh-tool-agent-team': '团队',
  '@deepseek-ai/dsh-tool-working-directory': '工作目录',
  '@deepseek-ai/dsh-tool-ralph': 'Ralph',
  '@deepseek-ai/dsh-mcp-resources': 'MCP 资源',
  '@deepseek-ai/dsh-tool-cordis': 'Cordis',
  '@deepseek-ai/dsh-action-cards': '操作卡',
  '@deepseek-ai/dsh-plugin-manager': '插件管理',
  '@deepseek-ai/dsh-plugin-market': '插件市场',
  '@deepseek-ai/dsh-terminal-panel': '终端面板',
  '@deepseek-ai/dsh-plan-mode': '计划模式',
  '@deepseek-ai/dsh-experimental-tool-worktree': '工作树',
  '@deepseek-ai/dsh-tool-office': 'Office',
  '@deepseek-ai/dsh-subagent-claude-code': 'Claude Code 子代理',
}

function shortNative(pkg) {
  return pkg
    .replace(/^@deepseek-ai\//, '')
    .replace(/^dsh-/, '')
    .replace(/^tool-/, '')
}

/** Build the source descriptor for a package name. */
export function sourceForPackage(pkg) {
  if (typeof pkg !== 'string' || pkg.trim() === '') return { ...UNKNOWN_SOURCE }
  const name = pkg.trim()
  if (name.startsWith('@deepseek-ai/')) {
    return {
      id: 'native',
      label: 'DSH 原生',
      detail: NATIVE_DETAIL[name] ?? shortNative(name),
      package: name,
      kind: 'native',
    }
  }
  return {
    id: `pkg:${name}`,
    label: SOURCE_LABELS[name] ?? name,
    detail: name,
    package: name,
    kind: 'plugin',
  }
}

/** Build the source descriptor for an MCP server. */
export function sourceForMcp(server) {
  const name = String(server ?? '').trim() || 'mcp'
  return {
    id: `mcp:${name}`,
    label: `MCP · ${name}`,
    detail: 'MCP 服务器',
    package: `mcp:${name}`,
    server: name,
    kind: 'mcp',
  }
}

/** Parse `mcp__<server>__<tool>`; server names may themselves contain `__`. */
export function mcpServerOf(toolName) {
  if (typeof toolName !== 'string' || !toolName.startsWith('mcp__')) return undefined
  const parts = toolName.split('__')
  if (parts.length < 3 || parts[0] !== 'mcp') return undefined
  const server = parts.slice(1, -1).join('__')
  return server === '' ? undefined : server
}

/**
 * Resolve one tool's source without touching the disk.
 *
 * `overrides` is the catalog's `sourceOverrides`: `toolName → package name`,
 * `pkg:<name>`, `mcp:<server>` or `native`.
 */
export function sourceForToolName(toolName, overrides = {}) {
  const server = mcpServerOf(toolName)
  if (server !== undefined) return sourceForMcp(server)
  const override = overrides?.[toolName]
  if (typeof override === 'string' && override.trim() !== '') {
    const value = override.trim()
    if (value === 'native') return { ...NATIVE_SOURCE }
    if (value.startsWith('mcp:')) return sourceForMcp(value.slice(4))
    if (value.startsWith('pkg:')) return sourceForPackage(value.slice(4))
    return sourceForPackage(value)
  }
  return { ...UNKNOWN_SOURCE }
}

function normalizeText(text) {
  return String(text).replace(/\s+/g, ' ')
}

function excludedSegment(rel) {
  return /(^|[\\/])(client|assets|locale|docs|src|test|tests|node_modules|dist|coverage|\.git)([\\/]|$)/i.test(rel)
    || /client[^\\/]*\.js$/i.test(rel)
    || /\.d\.ts$/i.test(rel)
    || /\.map$/i.test(rel)
}

function collectJsFiles(dir, mainFiles) {
  const out = new Set()
  for (const file of mainFiles) {
    if (typeof file !== 'string' || file === '') continue
    const full = path.resolve(dir, file)
    try {
      if (fs.statSync(full).isFile()) out.add(full)
    } catch {
      // A package may point at a missing optional entry.
    }
  }
  const walk = (current, depth) => {
    if (depth > 6) return
    let entries
    try {
      entries = fs.readdirSync(current, { withFileTypes: true })
    } catch {
      return
    }
    for (const entry of entries) {
      const full = path.join(current, entry.name)
      const rel = path.relative(dir, full)
      if (entry.isDirectory()) {
        if (!excludedSegment(rel)) walk(full, depth + 1)
      } else if (entry.name.endsWith('.js') && !excludedSegment(rel)) {
        out.add(full)
      }
    }
  }
  walk(path.join(dir, 'lib'), 0)
  return [...out]
}

function mainFilesOf(pkg) {
  const files = []
  if (typeof pkg.main === 'string') files.push(pkg.main)
  const exp = pkg.exports?.['.']
  if (typeof exp === 'string') files.push(exp)
  else if (exp !== null && typeof exp === 'object') {
    for (const key of ['default', 'import', 'require']) {
      if (typeof exp[key] === 'string') files.push(exp[key])
    }
  }
  return files
}

function packageRootCandidates(name) {
  const out = [name]
  if (name.startsWith('@')) {
    const parts = name.split('/')
    if (parts.length > 2) out.push(parts.slice(0, 2).join('/'))
  } else {
    const parts = name.split('/')
    if (parts.length > 1) out.push(parts[0])
  }
  return [...new Set(out)]
}

function resolvePackageDir(name, requires, roots) {
  if (typeof name !== 'string' || name === '') return undefined
  if (name.startsWith('cordis:') || name.startsWith('github:') || name.startsWith('http:') || name.startsWith('https:')) return undefined
  const raw = name.startsWith('file:') ? name.slice(5) : name
  const looksLikePath = raw.startsWith('.') || raw.startsWith('/') || /^[A-Za-z]:[\\/]/.test(raw)
  if (looksLikePath) {
    const candidates = [path.resolve(raw), path.resolve(process.env.DSH_PROFILE_DIR ?? '.', raw)]
    for (const dir of candidates) {
      try {
        if (fs.statSync(path.join(dir, 'package.json')).isFile()) return dir
      } catch {
        // Try the next candidate.
      }
    }
    return undefined
  }
  for (const candidate of packageRootCandidates(raw)) {
    for (const require of requires) {
      try {
        const file = require.resolve(`${candidate}/package.json`)
        return path.dirname(file)
      } catch {
        // Try the next resolver.
      }
    }
    for (const root of roots) {
      const dir = path.join(root, candidate)
      try {
        if (fs.statSync(path.join(dir, 'package.json')).isFile()) return dir
      } catch {
        // Try the next root.
      }
    }
  }
  return undefined
}

function readPackage(name, requires, roots) {
  const dir = resolvePackageDir(name, requires, roots)
  if (dir === undefined) return undefined
  let pkg
  try {
    pkg = JSON.parse(fs.readFileSync(path.join(dir, 'package.json'), 'utf8'))
  } catch {
    return undefined
  }
  const files = collectJsFiles(dir, mainFilesOf(pkg))
  let text = ''
  let bytes = 0
  for (const file of files) {
    try {
      const stat = fs.statSync(file)
      if (stat.size > 2 * 1024 * 1024) continue
      bytes += stat.size
      if (bytes > 6 * 1024 * 1024) break
      text += `\n${fs.readFileSync(file, 'utf8')}`
    } catch {
      // A missing optional file is not a scan failure.
    }
  }
  if (text === '') return undefined
  return {
    name: typeof pkg.name === 'string' ? pkg.name : name,
    dir,
    description: typeof pkg.description === 'string' ? pkg.description : '',
    text,
    norm: normalizeText(text),
    hasDefine: text.includes('defineTool') || text.includes('.register(') || text.includes('registerTool'),
  }
}

function resolvers(ctx) {
  const requires = []
  const roots = []
  const scanRoots = []
  const addRoot = (dir) => {
    try {
      if (dir !== undefined && fs.statSync(dir).isDirectory()) {
        roots.push(dir)
        scanRoots.push(dir)
      }
    } catch {
      // A missing optional root is normal.
    }
  }
  const profileDir = process.env.DSH_PROFILE_DIR ?? ctx?.get?.('profileContext')?.dir
  if (typeof profileDir === 'string' && profileDir !== '') {
    try {
      requires.push(createRequire(path.join(profileDir, 'package.json')))
    } catch {
      // Ignore.
    }
    const profileRoot = path.join(profileDir, 'node_modules')
    try {
      if (fs.statSync(profileRoot).isDirectory()) roots.push(profileRoot)
    } catch {
      // Ignore.
    }
  }
  try {
    const bin = fs.realpathSync(process.argv[1] ?? '')
    requires.push(createRequire(bin))
    // `.../@deepseek-ai/dsh/lib/bin.js` → the package root.
    const packageRoot = path.resolve(path.dirname(bin), '..')
    addRoot(path.join(packageRoot, 'node_modules'))
    addRoot(path.join(packageRoot, 'node_modules'))
  } catch {
    // A non-file argv (tests, REPL) has no installation root.
  }
  try {
    requires.push(createRequire(import.meta.url))
  } catch {
    // Ignore.
  }
  return { requires, roots, scanRoots }
}

/**
 * Packages worth scanning.
 *
 * The profile loader only knows the rows the profile mounts. Agent presets mount
 * their own rows in a separate composition, so a preset-only plugin (logcat,
 * ffmpeg, docker, …) is absent from `ctx.loader.entries()`. Those packages still
 * live in `node_modules`, so the scan combines three sources:
 *
 *   1. active loader rows (profile + host rows);
 *   2. every package installed in the profile;
 *   3. the tool-bearing packages shipped with DSH.
 *
 * Client/UI packages are skipped: they contain tool names in renderers and
 * would outvote the real owner without ever registering a tool.
 */
const TOOL_PACKAGE_RE = /^@deepseek-ai\/dsh-(tool-|mcp-|plugin-|action-|terminal-panel$|plan-mode$|experimental-tool-|subagent-claude-code$)/

function looksLikeHostPackage(name) {
  if (/(^|[-/])(client|assets|locale|theme)([-/]|$)/i.test(name)) return false
  if (/(^|[-/])ui([-/]|$)/i.test(name)) return false
  return true
}

function listPackages(root) {
  const out = []
  let entries
  try {
    entries = fs.readdirSync(root, { withFileTypes: true })
  } catch {
    return out
  }
  const readName = (dir, fallback) => {
    try {
      const pkg = JSON.parse(fs.readFileSync(path.join(dir, 'package.json'), 'utf8'))
      return typeof pkg.name === 'string' && pkg.name !== '' ? pkg.name : fallback
    } catch {
      return fallback
    }
  }
  for (const entry of entries) {
    if (!entry.isDirectory() || entry.name.startsWith('.')) continue
    const full = path.join(root, entry.name)
    if (entry.name.startsWith('@')) {
      let scoped
      try {
        scoped = fs.readdirSync(full, { withFileTypes: true })
      } catch {
        continue
      }
      for (const sub of scoped) {
        if (!sub.isDirectory()) continue
        out.push(readName(path.join(full, sub.name), `${entry.name}/${sub.name}`))
      }
    } else {
      out.push(readName(full, entry.name))
    }
  }
  return out
}

/** Bundles the profile declares: the plugins that can own a tool. */
function profileDependencyNames(ctx) {
  const dir = process.env.DSH_PROFILE_DIR ?? ctx?.get?.('profileContext')?.dir
  if (typeof dir !== 'string' || dir === '') return []
  try {
    const pkg = JSON.parse(fs.readFileSync(path.join(dir, 'package.json'), 'utf8'))
    const names = new Set(Object.keys(pkg.dependencies ?? {}))
    for (const name of pkg.dsh?.profile?.bundles ?? []) {
      if (typeof name === 'string') names.add(name)
    }
    return [...names]
  } catch {
    return []
  }
}

/** Package names worth scanning: active rows, profile bundles, DSH tool packages. */
export function packageNames(ctx) {
  const names = new Set()
  try {
    for (const entry of ctx.get('loader')?.entries?.() ?? []) {
      try {
        if (entry?.options?.group === true) continue
        if (entry?.disabled === true) continue
        // Only packages whose fiber is live: a disabled or not-yet-mounted row
        // cannot have registered a tool, and scanning it only costs time.
        if (entry?.fiber === undefined || entry.fiber?.uid === null || entry.fiber?.uid === undefined) continue
        const name = entry?.options?.name
        if (typeof name !== 'string' || name === '') continue
        // Host rows include the whole framework (session, storage, llm, …).
        // Only DSH tool-bearing packages and third-party plugins can own a tool.
        const candidate = name.startsWith('@deepseek-ai/') ? TOOL_PACKAGE_RE.test(name) : looksLikeHostPackage(name)
        if (candidate) names.add(name)
      } catch {
        // A disposed entry may throw while reading its options.
      }
    }
  } catch {
    // No loader (for example a bare test context).
  }
  for (const name of profileDependencyNames(ctx)) {
    if (looksLikeHostPackage(name)) names.add(name)
  }
  const { scanRoots } = resolvers(ctx)
  for (const root of scanRoots) {
    for (const name of listPackages(root)) {
      if (TOOL_PACKAGE_RE.test(name)) names.add(name)
    }
  }
  return [...names]
}

function scanPackages(ctx) {
  const { requires, roots } = resolvers(ctx)
  const packages = []
  const seen = new Set()
  for (const name of packageNames(ctx)) {
    const pkg = readPackage(name, requires, roots)
    if (pkg === undefined || seen.has(pkg.name)) continue
    seen.add(pkg.name)
    packages.push(pkg)
  }
  return packages
}

function scorePackage(pkg, name, description) {
  const exact = pkg.norm.includes(`name: "${name}"`)
    || pkg.norm.includes(`name: '${name}'`)
    || pkg.norm.includes(`name: \`${name}\``)
    || pkg.norm.includes(`name:"${name}"`)
    || pkg.norm.includes(`name:'${name}'`)
  const quoted = exact
    || pkg.norm.includes(`"${name}"`)
    || pkg.norm.includes(`'${name}'`)
    || pkg.norm.includes(`\`${name}\``)
  let score = 0
  if (exact) score += 6
  else if (quoted) score += 1
  if (pkg.hasDefine) score += 1
  if (description.length >= 24 && pkg.norm.includes(description.slice(0, 140))) score += 8
  if (pkg.name.startsWith('@deepseek-ai/dsh-tool-') && quoted) score += 2
  return score
}

function pickPreferred(candidates, loaded) {
  const best = candidates[0]?.score
  const top = candidates.filter((candidate) => candidate.score === best)
  if (top.length <= 1) return top[0]
  const loadedTop = top.filter((candidate) => loaded.has(candidate.pkg.name))
  const pool = loadedTop.length > 0 ? loadedTop : top
  const native = pool.filter((candidate) => candidate.pkg.name.startsWith('@deepseek-ai/'))
  const finalists = native.length > 0 ? native : pool
  if (finalists.length === 1) return finalists[0]
  const sorted = [...finalists].sort((left, right) => left.pkg.name.length - right.pkg.name.length || left.pkg.name.localeCompare(right.pkg.name))
  if (sorted.length > 1 && sorted[0].pkg.name.length === sorted[1].pkg.name.length) return undefined
  return sorted[0]
}

function sortGroups(left, right) {
  const rank = (group) => (group.kind === 'native' ? 0 : group.kind === 'mcp' ? 10 : group.kind === 'plugin' ? 20 : 99)
  return rank(left) - rank(right) || left.label.localeCompare(right.label)
}

/** Group tool metadata by owning source. */
export function groupTools(entries) {
  const groups = new Map()
  for (const entry of entries) {
    const source = entry.source ?? { ...UNKNOWN_SOURCE }
    const id = source.id ?? 'unknown'
    let group = groups.get(id)
    if (group === undefined) {
      group = {
        id,
        label: source.label ?? id,
        detail: source.detail ?? '',
        package: source.package ?? '',
        kind: source.kind ?? 'unknown',
        ...(source.server === undefined ? {} : { server: source.server }),
        tools: [],
        tokens: 0,
        tierSet: new Set(),
      }
      groups.set(id, group)
    }
    group.tools.push({ name: entry.name, tokens: entry.tokens ?? 0, description: entry.description ?? '' })
    group.tokens += entry.tokens ?? 0
    for (const tier of entry.tiers ?? []) group.tierSet.add(tier)
  }
  const out = []
  for (const group of groups.values()) {
    group.tools.sort((left, right) => left.name.localeCompare(right.name))
    group.tiers = [...group.tierSet].sort()
    delete group.tierSet
    out.push(group)
  }
  out.sort(sortGroups)
  return out
}

/**
 * Attribute every schema to a source and tier set.
 *
 * @param schemas - model-facing schemas (`{ name, description }`).
 * @param ctx - Host plugin context (for loader entries).
 * @param options - `{ sourceOverrides, groupTiers, toolTiers }`.
 * @returns `{ sources, tiers, groups, packages, ambiguous, ms }`.
 */
export function attributeTools(schemas, ctx, options = {}) {
  const started = Date.now()
  const packages = scanPackages(ctx)
  const loaded = new Set(packages.map((pkg) => pkg.name))
  const sources = new Map()
  const tiers = new Map()
  const ambiguous = []
  for (const schema of schemas) {
    const name = typeof schema?.name === 'string' ? schema.name : ''
    if (name === '') continue
    let source = sourceForToolName(name, options.sourceOverrides)
    if (source.kind === 'unknown') {
      const description = normalizeText(schema?.description ?? '')
      const candidates = []
      for (const pkg of packages) {
        const score = scorePackage(pkg, name, description)
        if (score > 0) candidates.push({ pkg, score })
      }
      candidates.sort((left, right) => right.score - left.score || left.pkg.name.localeCompare(right.pkg.name))
      if (candidates.length > 0) {
        const preferred = pickPreferred(candidates, loaded)
        if (preferred === undefined) {
          ambiguous.push({ name, candidates: candidates.slice(0, 3).map((candidate) => candidate.pkg.name) })
          source = sourceForPackage(candidates[0].pkg.name)
        } else {
          source = sourceForPackage(preferred.pkg.name)
        }
      }
    }
    sources.set(name, source)
    tiers.set(name, tiersForTool(name, source, options))
  }
  const entries = schemas
    .filter((schema) => typeof schema?.name === 'string' && schema.name !== '')
    .map((schema) => ({ name: schema.name, tokens: schema.tokens ?? 0, description: schema.description ?? '', source: sources.get(schema.name), tiers: tiers.get(schema.name) ?? [] }))
  return {
    sources,
    tiers,
    groups: groupTools(entries),
    packages: packages.map((pkg) => pkg.name),
    ambiguous,
    ms: Date.now() - started,
  }
}

/** The default tiers for a source, exported for tests and the AI prompt. */
export { defaultTiersForSource }
