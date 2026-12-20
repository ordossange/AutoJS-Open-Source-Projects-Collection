import test from 'node:test'
import assert from 'node:assert/strict'
import fs from 'node:fs'
import path from 'node:path'

import {
  DEFAULT_MODES,
  defaultCatalog,
  effectiveDeny,
  normalizeCatalogInput,
  normalizeModes,
  normalizeTierMap,
  tiersForTool,
} from '../catalog.js'
import { groupTools, mcpServerOf, sourceForMcp, sourceForPackage, sourceForToolName } from '../sources.js'
import { buildAutoPrompt, parseAssignmentJson } from '../auto.js'
import { trimToolSdkSection } from '../index.js'

test('MCP names are parsed without losing underscores in the server name', () => {
  assert.equal(mcpServerOf('mcp__solidworks__create_part'), 'solidworks')
  assert.equal(mcpServerOf('mcp__my__server__tool'), 'my__server')
  assert.equal(mcpServerOf('docker_ps'), undefined)
  const source = sourceForMcp('solidworks')
  assert.equal(source.kind, 'mcp')
  assert.equal(source.id, 'mcp:solidworks')
  assert.equal(source.label, 'MCP · solidworks')
})

test('package sources separate native and plugin groups', () => {
  const native = sourceForPackage('@deepseek-ai/dsh-tool-fs')
  assert.equal(native.id, 'native')
  assert.equal(native.kind, 'native')
  assert.equal(native.detail, '文件')
  const plugin = sourceForPackage('dsh-logcat')
  assert.equal(plugin.id, 'pkg:dsh-logcat')
  assert.equal(plugin.kind, 'plugin')
  assert.equal(plugin.label, 'dsh-logcat')
})

test('tier rules put native core in basic and domain plugins in their own tier', () => {
  const native = sourceForPackage('@deepseek-ai/dsh-tool-fs')
  assert.deepEqual(tiersForTool('read', native, {}), ['basic'])
  const officeNative = sourceForPackage('@deepseek-ai/dsh-tool-office')
  assert.deepEqual(tiersForTool('office_docx', officeNative, {}), ['office'])
  const logcat = sourceForPackage('dsh-logcat')
  assert.deepEqual(tiersForTool('logcat_recent', logcat, {}), ['dev-embedded', 'dev-hardware'])
  const ffmpeg = sourceForPackage('dsh-ffmpeg')
  assert.deepEqual(tiersForTool('ffmpeg_cut', ffmpeg, {}), ['office'])
  const docker = sourceForPackage('@hyzyn/dsh-docker')
  assert.deepEqual(tiersForTool('docker_ps', docker, {}), ['dev-software'])
  const genui = sourceForPackage('@changfenhuang/dsh-genui')
  assert.deepEqual(tiersForTool('render_ui', genui, {}), ['basic'])
  const unknown = sourceForPackage('unknown-plugin')
  assert.deepEqual(tiersForTool('mystery_tool', unknown, {}), [])
  assert.deepEqual(tiersForTool('cad_open', unknown, {}), ['modeling'])
})

test('per-tool and per-group overrides win over package rules', () => {
  const logcat = sourceForPackage('dsh-logcat')
  assert.deepEqual(
    tiersForTool('logcat_recent', logcat, { groupTiers: { 'pkg:dsh-logcat': ['dev-software'] } }),
    ['dev-software'],
  )
  assert.deepEqual(
    tiersForTool('logcat_recent', logcat, {
      groupTiers: { 'pkg:dsh-logcat': ['dev-software'] },
      toolTiers: { logcat_recent: ['office'] },
    }),
    ['office'],
  )
})

test('effective deny keeps policy tools and applies manual overrides', () => {
  const names = ['read', 'logcat_recent', 'ffmpeg_cut', 'docker_ps']
  const tiers = new Map([
    ['read', ['basic']],
    ['logcat_recent', ['dev-embedded', 'dev-hardware']],
    ['ffmpeg_cut', ['office']],
    ['docker_ps', ['dev-software']],
  ])
  const tiersOf = (name) => tiers.get(name) ?? []
  const basic = DEFAULT_MODES.find((mode) => mode.id === 'mode-basic')
  assert.deepEqual(effectiveDeny(basic, names, tiersOf), ['logcat_recent', 'ffmpeg_cut', 'docker_ps'])
  const dev = DEFAULT_MODES.find((mode) => mode.id === 'mode-dev-software')
  assert.deepEqual(effectiveDeny(dev, names, tiersOf), ['logcat_recent', 'ffmpeg_cut'])
  const office = DEFAULT_MODES.find((mode) => mode.id === 'mode-office')
  assert.deepEqual(effectiveDeny(office, names, tiersOf), ['logcat_recent', 'docker_ps'])
  const full = DEFAULT_MODES.find((mode) => mode.id === 'mode-full')
  assert.deepEqual(effectiveDeny(full, names, tiersOf), [])
  const manual = { ...basic, allow: ['ffmpeg_cut'], deny: ['read'] }
  assert.deepEqual(effectiveDeny(manual, names, tiersOf), ['read', 'logcat_recent', 'docker_ps'])
})

test('custom modes use their explicit deny list', () => {
  const names = ['read', 'logcat_recent', 'ffmpeg_cut']
  const custom = { id: 'mode-custom', name: '自定义', order: 99, deny: ['logcat_*'] }
  assert.deepEqual(effectiveDeny(custom, names, () => []), ['logcat_recent'])
})

test('catalog validation accepts the seven policies and rejects unknown ones', () => {
  const ok = normalizeCatalogInput({ modes: defaultCatalog().modes })
  assert.equal(ok.error, undefined)
  assert.equal(ok.catalog.modes.length, 7)
  const bad = normalizeModes([{ id: 'mode-x', name: 'X', policy: 'nope' }])
  assert.match(bad.error, /unknown policy/)
  const full = normalizeModes([{ id: 'mode-full', name: '全量', policy: 'full', deny: ['read'], allow: ['write'] }])
  assert.deepEqual(full.modes[0].deny, [])
  assert.deepEqual(full.modes[0].allow, [])
})

test('tier maps drop full and unknown ids and keep order', () => {
  const map = normalizeTierMap({
    'pkg:x': ['office', 'basic', 'full', 'nope'],
    'pkg:y': 'not-an-array',
    'pkg:z': [],
  })
  assert.deepEqual(map, { 'pkg:x': ['basic', 'office'], 'pkg:z': [] })
})

test('AI prompt names the fixed ladder and source groups', () => {
  const groups = [
    {
      id: 'pkg:dsh-logcat',
      label: 'dsh-logcat',
      kind: 'plugin',
      tiers: ['dev-embedded', 'dev-hardware'],
      tools: [{ name: 'logcat_recent', description: 'Read recent Android logs' }],
    },
  ]
  const { system, user } = buildAutoPrompt(groups, DEFAULT_MODES, {})
  for (const tier of ['basic', 'dev-software', 'dev-hardware', 'dev-embedded', 'office', 'modeling']) {
    assert.match(system, new RegExp(tier))
  }
  assert.match(user, /pkg:dsh-logcat/)
  assert.match(user, /logcat_recent/)
})

test('AI JSON parser drops unknown groups, tools and the full tier', () => {
  const parsed = parseAssignmentJson(
    '{"reason":"ok","groups":{"pkg:dsh-logcat":["dev-embedded","full"],"pkg:nope":["basic"]},"tools":{"logcat_recent":["office"],"nope":["basic"]}}',
    { groupIds: ['pkg:dsh-logcat'], toolNames: ['logcat_recent'] },
  )
  assert.deepEqual(parsed.groups, { 'pkg:dsh-logcat': ['dev-embedded'] })
  assert.deepEqual(parsed.tools, { logcat_recent: ['office'] })
  assert.equal(parsed.ignoredGroups, 1)
  assert.equal(parsed.ignoredTools, 1)
  assert.equal(parsed.error, undefined)
})

test('PTC SDK declarations drop denied tools but keep the rest', () => {
  const text = [
    '```ts',
    'type JsonValue = string | number;',
    'declare const tools: {',
    '  read: {',
    '    path: string;',
    '  } & Record<string, JsonValue>;',
    '  docker_ps: {',
    '    all?: boolean;',
    '  } & Record<string, JsonValue>;',
    '  bash: Record<string, JsonValue>;',
    '};',
    '```',
  ].join('\n')
  const assembled = { sections: [{ name: 'tools:sdk', text }, { name: 'other', text: 'keep' }] }
  const out = trimToolSdkSection(assembled, new Set(['docker_ps']))
  assert.doesNotMatch(out.sections[0].text, /docker_ps/)
  assert.match(out.sections[0].text, /read: \{/)
  assert.match(out.sections[0].text, /bash: Record/)
  assert.equal(out.sections[1].text, 'keep')
})

test('groups sort native first and sum tokens', () => {
  const groups = groupTools([
    { name: 'docker_ps', tokens: 30, source: sourceForPackage('@hyzyn/dsh-docker'), tiers: ['dev-software'] },
    { name: 'read', tokens: 10, source: sourceForPackage('@deepseek-ai/dsh-tool-fs'), tiers: ['basic'] },
    { name: 'logcat_recent', tokens: 20, source: sourceForPackage('dsh-logcat'), tiers: ['dev-embedded'] },
  ])
  assert.deepEqual(groups.map((group) => group.id), ['native', 'pkg:@hyzyn/dsh-docker', 'pkg:dsh-logcat'])
  assert.equal(groups[0].tokens, 10)
  assert.equal(groups[1].tools[0].name, 'docker_ps')
  assert.equal(groups[2].tools[0].name, 'logcat_recent')
})

test('client UI contains no hardcoded colours (host theme tokens only)', () => {
  const client = fs.readFileSync(path.join(import.meta.dirname, '..', 'client.js'), 'utf8')
  assert.doesNotMatch(client, /#[0-9a-fA-F]{3,8}\b/)
  assert.doesNotMatch(client, /\brgba?\(/)
  assert.doesNotMatch(client, /\bhsla?\(/)
  assert.match(client, /var\(--dsw-alias-label-primary\)/)
  assert.match(client, /conversation\.input\.left/)
  assert.doesNotMatch(client, /conversation\.input\.dock/)
})
