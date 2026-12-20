/**
 * dsh-tools-manage — model-assisted tier assignment.
 *
 * The old mode-switch AI pass asked the model to invent deny lists for every
 * tool. That is expensive, lossy and easy to get wrong: a single missed name
 * silently leaks a tool into every mode. This pass asks the model to classify
 * *source groups* (the plugin or MCP server that owns the tools) into the fixed
 * tier ladder, and only falls back to individual tools when a group is mixed.
 *
 * Nothing is written here. The route returns a proposal; the panel merges it
 * into the draft and the normal save route persists it after validation.
 */
import { ASSIGNABLE_TIERS, TIERS, normalizeTierMap } from './catalog.js'

const MAX_GROUPS = 80
const MAX_TOOLS = 240
const MAX_TOOL_CHARS = 90

/** One line per group, trimmed to what a classification decision needs. */
function describeGroups(groups) {
  const lines = []
  for (const group of groups.slice(0, MAX_GROUPS)) {
    const tools = (group.tools ?? []).slice(0, MAX_TOOLS).map((tool) => {
      const text = typeof tool.description === 'string' ? tool.description.replace(/\s+/g, ' ').trim() : ''
      return text === '' ? tool.name : `${tool.name}(${text.slice(0, MAX_TOOL_CHARS)})`
    })
    const current = Array.isArray(group.tiers) && group.tiers.length > 0 ? group.tiers.join(',') : 'full-only'
    lines.push(`- ${group.id} | ${group.label} | ${group.kind} | current=${current} | ${tools.join(', ')}`)
  }
  if (groups.length > MAX_GROUPS) lines.push(`- ... ${groups.length - MAX_GROUPS} more groups omitted`)
  return lines.join('\n')
}

function describeTiers() {
  return TIERS.map((tier) => {
    const meaning = {
      basic: 'DSH native core tools, plus plugins that only enhance a native capability (terminal, memory, workspace, UI rendering, MCP management)',
      'dev-software': 'software development: containers, databases, Git/IDE, remote servers, task boards, code-search extensions',
      'dev-hardware': 'hardware development: device discovery, flashing/serial/board tooling, lab machines',
      'dev-embedded': 'embedded platforms: adb, frida, firmware, device memory/process inspection, on-device debugging',
      office: 'office documents, spreadsheets, presentations, PDF, video/audio editing and media conversion',
      modeling: 'CAD, 3D modeling and rendering extensions (SolidWorks, Blender, Fusion, FreeCAD, SketchUp, Rhino, …)',
      full: 'all tools; not assignable per group',
    }
    return `- ${tier.id} (${tier.name}): ${meaning[tier.id] ?? ''}`
  }).join('\n')
}

export function buildAutoPrompt(groups, modes = [], overrides = {}) {
  const currentGroups = Object.keys(overrides.groupTiers ?? {}).length === 0
    ? '(none yet)'
    : JSON.stringify(overrides.groupTiers)
  const currentTools = Object.keys(overrides.toolTiers ?? {}).length === 0
    ? '(none yet)'
    : JSON.stringify(overrides.toolTiers)
  const system = [
    'You assign tool source groups to fixed profiles in a coding-agent harness.',
    'A source group is the plugin or MCP server that owns a set of tools. Tools inherit their group assignment unless an individual tool is overridden.',
    'Profiles are cumulative in this sense: `basic` is included by every non-full profile, so a tool that belongs to basic does not need `dev-software` as well.',
    'A tool may legitimately belong to several development profiles (for example a device tool used by both hardware and embedded work).',
    'Assign only these tier ids; never assign `full`:',
    describeTiers(),
    '',
    'Rules:',
    '1. Use only the exact group ids and tool names listed by the user. Never invent an id.',
    '2. Prefer changing a group. Use the per-tool map only for a tool that clearly differs from its group.',
    '3. Return only the groups and tools whose assignment should change. Omitted entries keep their current/default assignment.',
    '4. Use an empty array to mean "full profile only".',
    '5. An `mcp:` group is an external capability server, not a DSH native ability: never assign it `basic`. Classify it by its domain; a general-purpose server is `dev-software`.',
    '6. Names are short Chinese labels in the UI; do not rename groups.',
    'Return STRICT JSON only, no prose, no code fence:',
    '{"reason":"one short sentence","groups":{"<group id>":["basic"]},"tools":{"<tool name>":["dev-software"]}}',
  ].join('\n')
  const user = [
    'Fixed profile ladder:',
    TIERS.filter((tier) => tier.id !== 'full').map((tier) => `- ${tier.id}: ${tier.name}`).join('\n'),
    '',
    'Existing group assignments:',
    currentGroups,
    '',
    'Existing per-tool overrides:',
    currentTools,
    '',
    'Source groups on this machine:',
    describeGroups(groups),
    '',
    'Return the assignments that should change. Keep DSH-native core tools in basic; keep domain plugins out of basic unless they only enhance a native capability.',
  ].join('\n')
  return { system, user }
}

/** Pull the first JSON object out of a model answer (fenced or prose-wrapped). */
export function parseAssignmentJson(text, known = {}) {
  if (typeof text !== 'string' || text.trim() === '') return { error: 'empty-model-answer' }
  const withoutFence = text.replace(/^```(?:json)?\s*/i, '').replace(/```\s*$/i, '').trim()
  const start = withoutFence.indexOf('{')
  const end = withoutFence.lastIndexOf('}')
  if (start === -1 || end <= start) return { error: 'model-answer-has-no-json' }
  let parsed
  try {
    parsed = JSON.parse(withoutFence.slice(start, end + 1))
  } catch (error) {
    return { error: `invalid-json: ${error?.message ?? error}` }
  }
  const groupIds = known.groupIds instanceof Set ? known.groupIds : new Set(known.groupIds ?? [])
  const toolNames = known.toolNames instanceof Set ? known.toolNames : new Set(known.toolNames ?? [])
  const allowed = new Set(ASSIGNABLE_TIERS)
  const clean = (value) => {
    if (!Array.isArray(value)) return []
    return [...new Set(value.filter((tier) => typeof tier === 'string' && allowed.has(tier)))]
      .sort((left, right) => ASSIGNABLE_TIERS.indexOf(left) - ASSIGNABLE_TIERS.indexOf(right))
  }
  const groups = {}
  let ignoredGroups = 0
  if (parsed?.groups !== null && typeof parsed?.groups === 'object' && !Array.isArray(parsed.groups)) {
    for (const [id, value] of Object.entries(parsed.groups)) {
      if (!groupIds.has(id)) {
        ignoredGroups += 1
        continue
      }
      groups[id] = clean(value)
    }
  }
  const tools = {}
  let ignoredTools = 0
  if (parsed?.tools !== null && typeof parsed?.tools === 'object' && !Array.isArray(parsed.tools)) {
    for (const [name, value] of Object.entries(parsed.tools)) {
      if (!toolNames.has(name)) {
        ignoredTools += 1
        continue
      }
      tools[name] = clean(value)
    }
  }
  return {
    groups,
    tools,
    reason: typeof parsed?.reason === 'string' ? parsed.reason.slice(0, 200) : '',
    ignoredGroups,
    ignoredTools,
  }
}

/** Resolve the auxiliary call route the same way the deployment selects models. */
export function resolveRoute(ctx) {
  const selector = ctx.get('agentDefaultModel')
  if (selector !== undefined && typeof selector.currentSelection === 'function') {
    try {
      const selection = selector.currentSelection()
      if (selection !== null && typeof selection === 'object'
        && typeof selection.provider === 'string' && selection.provider !== ''
        && typeof selection.model === 'string' && selection.model !== '') {
        return { provider: selection.provider, model: selection.model }
      }
    } catch {
      // Fall through.
    }
  }
  return undefined
}

function localFallback(current, error) {
  return {
    source: 'local',
    groupTiers: normalizeTierMap(current?.groupTiers ?? {}),
    toolTiers: normalizeTierMap(current?.toolTiers ?? {}),
    reason: 'local-rules',
    ...(error === undefined ? {} : { error }),
    changedGroups: 0,
    changedTools: 0,
  }
}

/**
 * Ask the default model for group assignments.
 *
 * @returns a proposal `{ source, groupTiers, toolTiers, reason, ... }`; never writes.
 */
export async function suggestAssignments(ctx, groups, modes, current = {}, options = {}) {
  const llm = ctx.get('llm')
  if (llm === undefined || typeof llm.stream !== 'function') return localFallback(current, 'no-llm-service')
  const route = resolveRoute(ctx)
  if (route === undefined) return localFallback(current, 'no-model-route')
  const groupIds = new Set(groups.map((group) => group.id))
  const toolNames = new Set()
  for (const group of groups) for (const tool of group.tools ?? []) if (typeof tool.name === 'string') toolNames.add(tool.name)
  const { system, user } = buildAutoPrompt(groups, modes, current)
  const timeoutMs = options.timeoutMs ?? 120_000
  const controller = typeof AbortController === 'function' ? new AbortController() : undefined
  let timedOut = false
  const timer = controller === undefined ? undefined : setTimeout(() => {
    timedOut = true
    controller.abort()
  }, timeoutMs)
  let collected = ''
  let finish
  try {
    const request = {
      provider: route.provider,
      model: route.model,
      system,
      messages: [{ role: 'user', content: [{ type: 'text', text: user }] }],
      maxTokens: 3000,
      ...(controller === undefined ? {} : { signal: controller.signal }),
    }
    for await (const chunk of llm.stream(request)) {
      if (chunk === null || typeof chunk !== 'object') continue
      if (chunk.type === 'text-delta' && typeof chunk.text === 'string') collected += chunk.text
      else if (chunk.type === 'finish') finish = chunk.reason
    }
  } catch (error) {
    return localFallback(current, timedOut ? `model-timeout:${timeoutMs}` : `model-failed: ${error?.message ?? error}`)
  } finally {
    if (timer !== undefined) clearTimeout(timer)
  }
  const kind = finish !== null && typeof finish === 'object' && typeof finish.kind === 'string' ? finish.kind : 'stop'
  if (kind === 'aborted' || kind === 'error') {
    const failure = finish !== null && typeof finish === 'object' ? finish.failure : undefined
    const message = failure !== null && typeof failure === 'object' && typeof failure.message === 'string'
      ? failure.message
      : timedOut ? `model-timeout:${timeoutMs}` : 'model-aborted'
    return localFallback(current, `model-failed: ${message}`)
  }
  const parsed = parseAssignmentJson(collected, { groupIds, toolNames })
  if (parsed.error !== undefined) return localFallback(current, parsed.error)
  // An MCP server is an external capability, never a DSH-native enhancement.
  // If the model insists on `basic` for one, drop that assignment so the
  // server keeps its domain default instead of becoming full-only.
  const parsedGroups = {}
  for (const [id, tiers] of Object.entries(parsed.groups)) {
    const next = id.startsWith('mcp:') ? tiers.filter((tier) => tier !== 'basic') : tiers
    if (id.startsWith('mcp:') && next.length === 0) continue
    parsedGroups[id] = next
  }
  const mergedGroups = { ...(current.groupTiers ?? {}), ...parsedGroups }
  const mergedTools = { ...(current.toolTiers ?? {}), ...parsed.tools }
  const groupTiers = normalizeTierMap(mergedGroups)
  const toolTiers = normalizeTierMap(mergedTools)
  const same = (left, right) => JSON.stringify(left ?? []) === JSON.stringify(right ?? [])
  const changedGroups = Object.keys(parsedGroups).filter((id) => !same(current.groupTiers?.[id], parsedGroups[id])).length
  const changedTools = Object.keys(parsed.tools).filter((name) => !same(current.toolTiers?.[name], parsed.tools[name])).length
  return {
    source: 'model',
    groupTiers,
    toolTiers,
    reason: parsed.reason,
    route,
    changedGroups,
    changedTools,
    ignoredGroups: parsed.ignoredGroups,
    ignoredTools: parsed.ignoredTools,
  }
}
