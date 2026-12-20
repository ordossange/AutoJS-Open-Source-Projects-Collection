/**
 * dsh-tools-manage — Client half.
 *
 * One compact control in `conversation.input.left` (the composer tool row): the
 * current profile. It opens a native <dialog> with every profile, the sources
 * that own the tools, and the per-tool cost. A dialog is used instead of an
 * inline popover because the composer clips overflow; <dialog> lives in the
 * browser top layer, so it needs no portal and no fixed-position workaround.
 *
 * Theme rule (why this file has no colour literals):
 * DSH switches light/dark by overriding `--dsw-*` tokens on
 * `body[data-ds-dark-theme]`. A plugin that copies those tokens into its own
 * `:root` variables freezes the light value at the declaring element, so the
 * UI stops following the host theme. Every colour below is read directly on the
 * element that paints it, so a theme switch is picked up by the browser.
 */

window.__ModuleLoader__.load({
  id: 'dsh-tools-manage',
  factory(require) {
    const React = require('react')
    const h = React.createElement

    const NS = 'toolsManage'
    const API = '/api/tools-manage'

    const zh = {
      'chip.label': '档位',
      'chip.tools': '工具',
      'chip.schema': 'schema',
      'chip.loading': '读取中',
      'chip.error': '状态不可用',
      'chip.noSession': '无会话',
      'chip.unknownMode': '未知档',
      'chip.title': '只读：当前会话的档位、可见工具数与工具 schema 的 token 估算。点击查看明细',
      'chip.pending': '所选「{name}」未生效 · 需新会话',
      'chip.applied': '已应用',
      'chip.open': '打开档位面板',
      'dialog.title': '工具档位',
      'dialog.close': '关闭',
      'dialog.scopeHint': '只列出可裁剪的全局工具；preset / agent 作用域工具不在此列。',
      'panel.modes': '档位',
      'panel.devGroup': '开发档',
      'panel.customGroup': '自定义档位',
      'panel.tools': '工具 schema 明细',
      'panel.sources': '来源插件',
      'panel.verify': '请求证据',
      'panel.verify.first': '首个请求带 {n} 个工具 · 本档泄漏 {leaks}',
      'panel.verify.none': '还没有请求记录（发一条消息后再看）',
      'panel.verify.failed': '证据读取失败',
      'panel.saved': '比全量档省下的 schema token',
      'panel.edit': '编辑档位',
      'panel.edit.done': '完成',
      'panel.edit.add': '新建档位',
      'panel.edit.auto': 'AI 分配',
      'panel.edit.auto.busy': '分析中…',
      'panel.edit.auto.done': 'AI 已按来源分组给出方案，确认后点保存',
      'panel.edit.auto.local': 'AI 不可用，已保留本地规则',
      'panel.edit.auto.failed': 'AI 分配失败：',
      'panel.edit.auto.changed': '已调整 {groups} 个来源分组、{tools} 个工具；保存后生效',
      'panel.edit.auto.ignored': '忽略 {n} 个未知项',
      'panel.edit.delete': '删除该档',
      'panel.edit.name': '名称',
      'panel.edit.search': '搜索工具或来源',
      'panel.edit.source': '来源',
      'panel.edit.allSources': '全部来源',
      'panel.edit.save': '保存',
      'panel.edit.cancel': '取消',
      'panel.edit.saving': '保存中…',
      'panel.edit.saved': '已保存，新会话生效',
      'panel.edit.failed': '保存失败：',
      'panel.edit.all': '全选',
      'panel.edit.none': '全不选',
      'panel.edit.count': '可裁剪全局工具 {n}/{total}',
      'panel.edit.scopeCount': '当前会话可见 {visible} 个；其中 {scoped} 个为 preset / agent 作用域工具，不可裁剪',
      'panel.edit.scopedTitle': '作用域工具 {n} 个 · 始终可见，不可裁剪',
      'panel.edit.scopedDesc': '这些工具由 preset / agent 作用域注册，任何档位都裁不掉；这里只展示来源和开销。',
      'panel.edit.visibleCount': '本档包含 {n} 个工具',
      'panel.edit.manualCount': '{n} 个手动覆盖',
      'panel.edit.last': '至少保留一个档位',
      'panel.edit.title': '增删档位、改名、勾选该档包含的工具；工具按来源插件分组',
      'panel.edit.policy': '档位策略',
      'panel.edit.custom': '自定义',
      'panel.edit.reset': '恢复策略默认',
      'panel.edit.resetTitle': '清除本档的手动覆盖，回到按来源自动分配',
      'panel.edit.policyHint': '勾选会作为手动覆盖保存；恢复策略默认可回到按来源自动分配。',
      'panel.edit.customHint': '自定义档位按勾选结果保存，不随来源策略自动变化。',
      'panel.edit.saveHint': '保存后对新会话生效；当前会话的档位在首次请求后固定。',
      'panel.edit.groupAll': '整组',
      'panel.edit.groupCount': '{n} 个工具',
      'panel.edit.noTools': '没有匹配的工具',
      'panel.edit.package': '包',
      'panel.edit.tokens': 'tok',
      'panel.edit.groupLabel': '来源插件分组',
      'panel.edit.autoHint': '按来源插件分组交给默认模型分类，不覆盖你手工改过的档位',
      'panel.loading': '读取明细中…',
      'panel.error': '明细读取失败',
      'panel.empty': '无可见工具',
      'panel.more': '还有 {n} 个未展开',
      'panel.total': '实际可见 {n} 个工具 · ≈{tok} tok',
      'panel.trimmable': '可裁剪 {n}',
      'panel.current': '当前',
      'panel.readonly': '只读：档位在新建会话时选择',
      'panel.legacy': '这是档位功能上线前的会话：工具集不受档位限制。新建会话即可选档。',
      'panel.sourceSummary': '{n} 个工具 · ≈{tok} tok',
      'panel.toolSource': '来源',
      'pill.switch': '切换到这一档',
      'pill.current': '当前档位',
      'pill.locked': '会话已开始，不能切档',
      'pill.fixed': '本会话档位已固定，新开会话可选',
      'pill.busy': '切换中…',
      'pill.failed': '切换失败：',
      'reason.toolset-fixed': '本会话档位已固定（工具目录一经组装就不再变），请新开会话选择',
      'preset.standard': '标准模式',
      'preset.ptc': 'PTC 模式',
      'preset.minimal': '极简模式',
      'preset.cordis': '创造模式',
      'source.unknown': '未识别来源',
      'source.native': 'DSH 原生',
      'source.mcp': 'MCP',
      'tier.basic': '基础档',
      'tier.dev-software': '开发档 · 软件',
      'tier.dev-hardware': '开发档 · 硬件',
      'tier.dev-embedded': '开发档 · 嵌入式',
      'tier.office': '办公档',
      'tier.modeling': '建模档',
      'tier.full': '全量档',
    }

    const en = {
      'chip.label': 'Profile',
      'chip.tools': 'tools',
      'chip.schema': 'schema',
      'chip.loading': 'reading',
      'chip.error': 'unavailable',
      'chip.noSession': 'no session',
      'chip.unknownMode': 'unknown',
      'chip.title': 'Read-only: session profile, visible tool count and estimated tool-schema tokens. Click for details',
      'chip.pending': 'Chosen "{name}" not applied — needs a new session',
      'chip.applied': 'applied',
      'chip.open': 'Open tool profiles',
      'dialog.title': 'Tool profiles',
      'dialog.close': 'Close',
      'dialog.scopeHint': 'Only global tools can be trimmed; preset / agent-scoped tools are not listed here.',
      'panel.modes': 'Profiles',
      'panel.devGroup': 'Development',
      'panel.customGroup': 'Custom profiles',
      'panel.tools': 'Tool schema cost',
      'panel.sources': 'Source plugins',
      'panel.verify': 'Request evidence',
      'panel.verify.first': 'first request carried {n} tools · leaks {leaks}',
      'panel.verify.none': 'No request yet — send a message, then look again',
      'panel.verify.failed': 'Could not read evidence',
      'panel.saved': 'schema tokens saved vs. the full profile',
      'panel.edit': 'Edit profiles',
      'panel.edit.done': 'Done',
      'panel.edit.add': 'New profile',
      'panel.edit.auto': 'AI assign',
      'panel.edit.auto.busy': 'Analysing…',
      'panel.edit.auto.done': 'The model proposed group assignments; review and save',
      'panel.edit.auto.local': 'AI unavailable; local rules kept',
      'panel.edit.auto.failed': 'AI assign failed: ',
      'panel.edit.auto.changed': 'Adjusted {groups} source groups and {tools} tools; save to apply',
      'panel.edit.auto.ignored': 'ignored {n} unknown entries',
      'panel.edit.delete': 'Delete this profile',
      'panel.edit.name': 'Name',
      'panel.edit.search': 'Search tools or sources',
      'panel.edit.source': 'Source',
      'panel.edit.allSources': 'All sources',
      'panel.edit.save': 'Save',
      'panel.edit.cancel': 'Cancel',
      'panel.edit.saving': 'Saving…',
      'panel.edit.saved': 'Saved — applies to new sessions',
      'panel.edit.failed': 'Save failed: ',
      'panel.edit.all': 'All',
      'panel.edit.none': 'None',
      'panel.edit.count': 'trimmable global tools {n}/{total}',
      'panel.edit.scopeCount': '{visible} visible in this session; {scoped} are preset / agent-scoped and cannot be trimmed',
      'panel.edit.scopedTitle': '{n} scoped tools · always visible, cannot be trimmed',
      'panel.edit.scopedDesc': 'These tools are registered by the preset / agent scope, so no profile can trim them; this section only shows their source and cost.',
      'panel.edit.visibleCount': 'this profile keeps {n} tools',
      'panel.edit.manualCount': '{n} manual overrides',
      'panel.edit.last': 'Keep at least one profile',
      'panel.edit.title': 'Add or remove profiles, rename them, and tick the tools each profile keeps; tools are grouped by source plugin',
      'panel.edit.policy': 'Policy',
      'panel.edit.custom': 'Custom',
      'panel.edit.reset': 'Reset to policy',
      'panel.edit.resetTitle': 'Clear this profile’s manual overrides and follow the source policy again',
      'panel.edit.policyHint': 'Ticks are saved as manual overrides; reset to return to automatic source assignment.',
      'panel.edit.customHint': 'A custom profile keeps exactly the ticked tools and does not follow the source policy.',
      'panel.edit.saveHint': 'Saving applies to new sessions; a started session keeps its profile.',
      'panel.edit.groupAll': 'Group',
      'panel.edit.groupCount': '{n} tools',
      'panel.edit.noTools': 'No matching tools',
      'panel.edit.package': 'package',
      'panel.edit.tokens': 'tok',
      'panel.edit.groupLabel': 'Source plugin groups',
      'panel.edit.autoHint': 'Classify source groups with the default model; your manual profile edits are preserved',
      'panel.loading': 'Reading details…',
      'panel.error': 'Could not read details',
      'panel.empty': 'No visible tools',
      'panel.more': '{n} more not shown',
      'panel.total': 'visible now {n} tools · ≈{tok} tok',
      'panel.trimmable': '{n} trimmable',
      'panel.current': 'Current',
      'panel.readonly': 'Read-only: the profile is chosen when a session is created',
      'panel.legacy': 'This session predates profiles: its tools are not trimmed. Create a new session to pick one.',
      'panel.sourceSummary': '{n} tools · ≈{tok} tok',
      'panel.toolSource': 'Source',
      'pill.switch': 'Switch to this profile',
      'pill.current': 'Current profile',
      'pill.locked': 'Session started; the profile is locked',
      'pill.fixed': 'This session is fixed; open a new one to change it',
      'pill.busy': 'Switching…',
      'pill.failed': 'Switch failed: ',
      'reason.toolset-fixed': 'This session is fixed (the tool catalog is assembled once); open a new session to change it',
      'preset.standard': 'Standard mode',
      'preset.ptc': 'PTC mode',
      'preset.minimal': 'Minimal mode',
      'preset.cordis': 'Creator mode',
      'source.unknown': 'Unknown source',
      'source.native': 'DSH native',
      'source.mcp': 'MCP',
      'tier.basic': 'Basic',
      'tier.dev-software': 'Development · software',
      'tier.dev-hardware': 'Development · hardware',
      'tier.dev-embedded': 'Development · embedded',
      'tier.office': 'Office',
      'tier.modeling': 'Modeling',
      'tier.full': 'Full',
    }

    const TIER_FALLBACK = [
      { id: 'basic', name: '基础档', short: '基础', order: 10, category: 'basic' },
      { id: 'dev-software', name: '开发档 · 软件', short: '软件', order: 20, category: 'dev' },
      { id: 'dev-hardware', name: '开发档 · 硬件', short: '硬件', order: 30, category: 'dev' },
      { id: 'dev-embedded', name: '开发档 · 嵌入式', short: '嵌入式', order: 40, category: 'dev' },
      { id: 'office', name: '办公档', short: '办公', order: 50, category: 'office' },
      { id: 'modeling', name: '建模档', short: '建模', order: 60, category: 'modeling' },
      { id: 'full', name: '全量档', short: '全量', order: 70, category: 'full' },
    ]

    /** 15234 → "15.2k"; keeps sub-thousand counts exact. */
    function compact(value) {
      const count = Math.max(0, Math.round(value))
      if (count < 1000) return String(count)
      const scaled = count / 1000
      return `${scaled >= 100 ? Math.round(scaled) : Math.round(scaled * 10) / 10}k`
    }

    const SHIPPED_LABELS = {
      standard: 'preset.standard',
      ptc: 'preset.ptc',
      minimal: 'preset.minimal',
      cordis: 'preset.cordis',
    }

    function presetLabel(t, id) {
      if (typeof id !== 'string' || id === '') return undefined
      const key = SHIPPED_LABELS[id]
      if (key === undefined) return id
      const value = t(key)
      return value === key ? id : value
    }

    function endpoint(path, sessionId) {
      return `${path}?sessionId=${encodeURIComponent(sessionId)}`
    }

    function fetchJson(path, sessionId, timeoutMs = 8000) {
      const controller = typeof AbortController === 'function' ? new AbortController() : undefined
      const timer = controller === undefined ? undefined : setTimeout(() => controller.abort(), timeoutMs)
      return fetch(endpoint(path, sessionId), {
        cache: 'no-store',
        ...(controller === undefined ? {} : { signal: controller.signal }),
      })
        .then((response) => (response.ok ? response.json() : Promise.reject(new Error(String(response.status)))))
        .finally(() => {
          if (timer !== undefined) clearTimeout(timer)
        })
    }

    function postJson(path, body) {
      return fetch(path, {
        method: 'POST',
        headers: { 'content-type': 'application/json' },
        cache: 'no-store',
        body: JSON.stringify(body ?? {}),
      }).then(async (response) => {
        const payload = await response.json().catch(() => undefined)
        if (!response.ok || payload?.ok === false) throw new Error(payload?.reason ?? payload?.error ?? String(response.status))
        return payload
      })
    }

    const matchAny = (name, patterns) =>
      (patterns ?? []).some((pattern) =>
        typeof pattern === 'string' && pattern !== ''
          ? pattern.endsWith('*')
            ? name.startsWith(pattern.slice(0, -1))
            : name === pattern
          : false,
      )

    /** Rebuild one custom profile's deny list from the tools the user ticked. */
    function buildDeny(mode, allNames, checked) {
      const kept = (mode?.deny ?? []).filter(
        (pattern) => !allNames.some((name) => checked.has(name) && matchAny(name, [pattern])),
      )
      const covered = (name) => matchAny(name, kept)
      const extra = allNames.filter((name) => !checked.has(name) && !covered(name))
      return [...kept, ...extra]
    }

    function useStatus(sessionId, nonce) {
      const [state, setState] = React.useState({ phase: 'loading', data: undefined })
      React.useEffect(() => {
        if (!sessionId) {
          setState({ phase: 'no-session', data: undefined })
          return undefined
        }
        let cancelled = false
        let settleTimer
        let settleTries = 0
        const load = () => {
          fetchJson(`${API}/status`, sessionId)
            .then((data) => {
              if (cancelled) return
              setState({ phase: 'ready', data })
              const unnamed = typeof data?.toolsetName !== 'string' && typeof data?.preset !== 'string'
              if (unnamed && settleTries < 6) {
                settleTries += 1
                clearTimeout(settleTimer)
                settleTimer = setTimeout(load, 1500)
                return
              }
              settleTries = 0
            })
            .catch(() => {
              if (!cancelled) setState((previous) => (previous.phase === 'ready' ? previous : { phase: 'error', data: undefined }))
            })
        }
        load()
        const timer = setInterval(load, 8000)
        const onFocus = () => load()
        window.addEventListener('focus', onFocus)
        return () => {
          cancelled = true
          clearInterval(timer)
          clearTimeout(settleTimer)
          window.removeEventListener('focus', onFocus)
        }
      }, [sessionId, nonce])
      return state
    }

    function useDetail(sessionId, open, nonce) {
      const [state, setState] = React.useState({ phase: 'idle', data: undefined })
      React.useEffect(() => {
        if (!open || !sessionId) return undefined
        let cancelled = false
        setState((previous) => (previous.phase === 'ready' ? previous : { phase: 'loading', data: undefined }))
        fetchJson(`${API}/detail`, sessionId)
          .then((data) => {
            if (!cancelled) setState({ phase: 'ready', data })
          })
          .catch(() => {
            if (!cancelled) setState({ phase: 'error', data: undefined })
          })
        return () => {
          cancelled = true
        }
      }, [open, sessionId, nonce])
      return state
    }

    function useVerify(sessionId, open, nonce) {
      const [state, setState] = React.useState({ phase: 'idle', data: undefined })
      React.useEffect(() => {
        if (!open || !sessionId) return undefined
        let cancelled = false
        setState({ phase: 'loading', data: undefined })
        fetchJson(`${API}/verify`, sessionId)
          .then((data) => {
            if (!cancelled) setState({ phase: 'ready', data })
          })
          .catch(() => {
            if (!cancelled) setState({ phase: 'error', data: undefined })
          })
        return () => {
          cancelled = true
        }
      }, [open, sessionId, nonce])
      return state
    }

    function verifyLine(t, verify, toolsetId) {
      if (verify === undefined || verify.phase === 'idle' || verify.phase === 'loading') return t('panel.loading')
      if (verify.phase === 'error') return t('panel.verify.failed')
      const first = verify.data?.first
      if (first === undefined) return t('panel.verify.none')
      const leaks = first.leaks?.[toolsetId] ?? '?'
      return t('panel.verify.first').replace('{n}', String(first.tools)).replace('{leaks}', String(leaks))
    }

    function Sep() {
      return h('span', { style: { color: 'var(--dsw-alias-border-l2)' } }, '·')
    }

    function SectionLabel(props) {
      return h(
        'div',
        {
          style: {
            fontSize: 10.5,
            letterSpacing: '0.02em',
            textTransform: 'uppercase',
            color: 'var(--dsw-alias-label-secondary)',
            margin: '8px 0 4px',
          },
        },
        props.children,
      )
    }

    function tierDefsOf(data) {
      return Array.isArray(data?.tierDefs) && data.tierDefs.length > 0 ? data.tierDefs : TIER_FALLBACK
    }

    function tierLabel(t, defs, id) {
      const found = (defs ?? []).find((tier) => tier.id === id)
      if (found !== undefined) return found.name
      const key = `tier.${id}`
      const value = t(key)
      return value === key ? id : value
    }

    function sourceText(t, source) {
      if (source === undefined || source === null) return t('source.unknown')
      if (source.kind === 'unknown') return t('source.unknown')
      if (source.kind === 'native') {
        const label = source.label ?? t('source.native')
        return source.detail ? `${label} · ${source.detail}` : label
      }
      if (source.kind === 'mcp') return source.label ?? `${t('source.mcp')} · ${source.server ?? ''}`
      return source.label ?? source.package ?? t('source.unknown')
    }

    function sourceDetail(source) {
      if (source === undefined || source === null) return ''
      if (source.kind === 'native') return source.detail ?? ''
      if (source.kind === 'mcp') return source.detail ?? ''
      return source.package ?? ''
    }

    function modeDisplayName(t, defs, mode) {
      if (typeof mode?.name === 'string' && mode.name !== '') return mode.name
      if (typeof mode?.policy === 'string') return tierLabel(t, defs, mode.policy)
      return mode?.id ?? '?'
    }

    function groupBySource(tools) {
      const groups = new Map()
      for (const tool of tools ?? []) {
        const source = tool.source ?? { id: 'unknown', label: '未识别来源', kind: 'unknown', package: '' }
        const id = source.id ?? 'unknown'
        let group = groups.get(id)
        if (group === undefined) {
          group = { id, label: source.label ?? id, detail: source.detail ?? '', package: source.package ?? '', kind: source.kind ?? 'unknown', tools: [], tokens: 0 }
          groups.set(id, group)
        }
        group.tools.push(tool)
        group.tokens += tool.tokens ?? 0
      }
      const rank = (group) => (group.kind === 'native' ? 0 : group.kind === 'mcp' ? 10 : group.kind === 'plugin' ? 20 : 99)
      return [...groups.values()]
        .map((group) => {
          group.tools.sort((left, right) => left.name.localeCompare(right.name))
          return group
        })
        .sort((left, right) => rank(left) - rank(right) || left.label.localeCompare(right.label))
    }

    function ModeRow(props) {
      const t = props.t
      const mode = props.mode
      const current = mode.current === true
      return h(
        'div',
        {
          style: {
            display: 'flex',
            alignItems: 'baseline',
            gap: 8,
            padding: '1.5px 0',
            fontSize: 11,
            lineHeight: '15px',
          },
        },
        h(
          'span',
          {
            style: {
              flex: '1 1 auto',
              minWidth: 0,
              overflow: 'hidden',
              textOverflow: 'ellipsis',
              whiteSpace: 'nowrap',
              fontWeight: current ? 600 : 400,
              color: 'var(--dsw-alias-label-primary)',
            },
          },
          mode.name ?? mode.id,
          mode.policy === undefined
            ? h('span', { style: { marginLeft: 6, fontSize: 9.5, color: 'var(--dsw-alias-label-secondary)' } }, t('panel.edit.custom'))
            : null,
        ),
        h(
          'span',
          {
            style: {
              flex: '0 0 auto',
              color: 'var(--dsw-alias-label-secondary)',
              fontSize: 10.5,
              fontVariantNumeric: 'tabular-nums',
            },
          },
          typeof mode.tools === 'number' ? `${mode.tools} ${t('chip.tools')}` : '—',
        ),
        h(
          'span',
          {
            style: {
              flex: '0 0 60px',
              textAlign: 'right',
              color: 'var(--dsw-alias-label-secondary)',
              fontSize: 10.5,
              fontVariantNumeric: 'tabular-nums',
            },
          },
          typeof mode.estimatedTokens === 'number'
            ? `${mode.measured ? '' : '≈'}${compact(mode.estimatedTokens)}`
            : '—',
        ),
        h(
          'span',
          {
            title: t('panel.saved'),
            style: {
              flex: '0 0 62px',
              textAlign: 'right',
              fontSize: 10.5,
              color: 'var(--dsw-alias-state-success-primary)',
              fontVariantNumeric: 'tabular-nums',
            },
          },
          typeof mode.savedTokens === 'number' && mode.savedTokens > 0 ? `−${compact(mode.savedTokens)}` : '',
        ),
        h(
          'span',
          {
            style: {
              flex: '0 0 28px',
              textAlign: 'right',
              fontSize: 10.5,
              color: current ? 'var(--dsw-alias-brand-primary)' : 'transparent',
            },
          },
          current ? t('panel.current') : '',
        ),
      )
    }

    function SourceSummary(props) {
      const t = props.t
      const groups = (props.groups ?? []).slice(0, 6)
      const max = groups.reduce((value, group) => Math.max(value, group.tokens ?? 0), 0)
      if (groups.length === 0) return null
      return h(
        React.Fragment,
        null,
        h(SectionLabel, null, t('panel.sources')),
        groups.map((group) =>
          h(
            'div',
            {
              key: group.id,
              style: { display: 'flex', alignItems: 'center', gap: 8, fontSize: 11, lineHeight: '16px' },
            },
            h(
              'span',
              {
                title: group.package,
                style: {
                  flex: '1 1 auto',
                  minWidth: 0,
                  overflow: 'hidden',
                  textOverflow: 'ellipsis',
                  whiteSpace: 'nowrap',
                  color: 'var(--dsw-alias-label-primary)',
                },
              },
              group.label,
            ),
            h(
              'span',
              {
                'aria-hidden': true,
                style: { flex: '0 0 70px', height: 4, borderRadius: 2, background: 'var(--dsw-alias-bg-layer-2)', overflow: 'hidden' },
              },
              h('span', {
                style: {
                  display: 'block',
                  width: `${max > 0 ? Math.max(3, Math.round(((group.tokens ?? 0) / max) * 100)) : 0}%`,
                  height: '100%',
                  borderRadius: 2,
                  background: 'var(--dsw-alias-brand-primary)',
                  opacity: 0.5,
                },
              }),
            ),
            h(
              'span',
              {
                style: {
                  flex: '0 0 92px',
                  textAlign: 'right',
                  color: 'var(--dsw-alias-label-secondary)',
                  fontSize: 10,
                  fontVariantNumeric: 'tabular-nums',
                },
              },
              t('panel.sourceSummary').replace('{n}', String(group.tools.length)).replace('{tok}', compact(group.tokens)),
            ),
          ),
        ),
      )
    }

    function ToolRow(props) {
      const t = props.t
      const share = props.maxTokens > 0 ? Math.max(2, Math.round((props.tool.tokens / props.maxTokens) * 100)) : 0
      return h(
        'div',
        {
          style: { display: 'flex', alignItems: 'center', gap: 8, padding: '1.5px 0', fontSize: 11, lineHeight: '15px' },
        },
        h(
          'span',
          {
            title: props.tool.name,
            style: {
              flex: '1 1 auto',
              minWidth: 0,
              overflow: 'hidden',
              textOverflow: 'ellipsis',
              whiteSpace: 'nowrap',
              color: 'var(--dsw-alias-label-primary)',
            },
          },
          props.tool.name,
        ),
        h(
          'span',
          {
            title: sourceDetail(props.tool.source),
            style: {
              flex: '0 0 auto',
              maxWidth: 130,
              overflow: 'hidden',
              textOverflow: 'ellipsis',
              whiteSpace: 'nowrap',
              fontSize: 9.5,
              color: 'var(--dsw-alias-label-secondary)',
            },
          },
          sourceText(t, props.tool.source),
        ),
        h(
          'span',
          {
            'aria-hidden': true,
            style: { flex: '0 0 78px', height: 4, borderRadius: 2, background: 'var(--dsw-alias-bg-layer-2)', overflow: 'hidden' },
          },
          h('span', {
            style: {
              display: 'block',
              width: `${share}%`,
              height: '100%',
              borderRadius: 2,
              background: 'var(--dsw-alias-brand-primary)',
              opacity: 0.55,
            },
          }),
        ),
        h(
          'span',
          {
            style: {
              flex: '0 0 42px',
              textAlign: 'right',
              color: 'var(--dsw-alias-label-secondary)',
              fontVariantNumeric: 'tabular-nums',
            },
          },
          compact(props.tool.tokens),
        ),
      )
    }

    function GroupCheckbox(props) {
      const ref = React.useRef(null)
      React.useEffect(() => {
        if (ref.current !== null) ref.current.indeterminate = props.some === true && props.all !== true
      }, [props.some, props.all])
      return h('input', {
        ref,
        type: 'checkbox',
        checked: props.all === true,
        onChange: (event) => props.onChange(event.target.checked),
        style: { accentColor: 'var(--dsw-alias-brand-primary)', margin: 0 },
      })
    }

    function Editor(props) {
      const t = props.t
      const draft = props.draft
      const active = draft.find((mode) => mode.id === props.activeId) ?? draft[0]
      const allTools = props.allTools
      const tierDefs = props.tierDefs
      const policy = typeof active?.policy === 'string' ? active.policy : undefined
      const query = props.search.trim().toLowerCase()
      const sourceFilter = props.sourceFilter

      const tiersOf = (tool) => {
        const override = props.toolTiers?.[tool.name]
        if (Array.isArray(override)) return override
        const group = props.groupTiers?.[tool.source?.id]
        if (Array.isArray(group)) return group
        return tool.defaultTiers ?? []
      }

      const policyKeeps = (tool) => {
        if (policy === undefined) return false
        if (policy === 'full') return true
        const tiers = tiersOf(tool)
        return tiers.includes(policy) || (policy !== 'basic' && tiers.includes('basic'))
      }

      const modeKeeps = (tool) => {
        if (policy === undefined) {
          return (!matchAny(tool.name, active?.deny) || matchAny(tool.name, active?.allow))
        }
        return (policyKeeps(tool) || matchAny(tool.name, active?.allow)) && !matchAny(tool.name, active?.deny)
      }

      const checkedNames = new Set(allTools.filter((tool) => modeKeeps(tool)).map((tool) => tool.name))
      const sourceGroups = groupBySource(allTools)
      const sourceOptions = sourceGroups.map((group) => ({ id: group.id, label: group.label }))
      const shown = allTools.filter((tool) => {
        if (sourceFilter !== 'all' && (tool.source?.id ?? 'unknown') !== sourceFilter) return false
        if (query === '') return true
        const text = `${tool.name} ${sourceText(t, tool.source)} ${sourceDetail(tool.source)}`.toLowerCase()
        return text.includes(query)
      })
      const shownGroups = groupBySource(shown)

      const field = {
        boxSizing: 'border-box',
        padding: '3px 7px',
        border: '0.5px solid var(--dsw-alias-border-l1)',
        borderRadius: 6,
        background: 'var(--dsw-alias-bg-layer-1)',
        color: 'var(--dsw-alias-label-primary)',
        font: 'inherit',
        fontSize: 11,
      }
      const button = {
        ...field,
        cursor: 'pointer',
        whiteSpace: 'nowrap',
      }

      const patch = (next) => props.onPatch(next)

      const toggleTool = (tool, checked) => {
        if (policy === undefined) {
          const next = new Set(checkedNames)
          if (checked) next.add(tool.name)
          else next.delete(tool.name)
          patch({ deny: buildDeny(active, allTools.map((entry) => entry.name), next) })
          return
        }
        const def = policyKeeps(tool)
        const allow = (active?.allow ?? []).filter((pattern) => pattern !== tool.name)
        const deny = (active?.deny ?? []).filter((pattern) => pattern !== tool.name)
        if (checked && !def) allow.push(tool.name)
        if (!checked && def) deny.push(tool.name)
        patch({ allow, deny })
      }

      const setGroup = (groupTools, checked) => {
        if (policy === undefined) {
          const next = new Set(checkedNames)
          for (const tool of groupTools) {
            if (checked) next.add(tool.name)
            else next.delete(tool.name)
          }
          patch({ deny: buildDeny(active, allTools.map((entry) => entry.name), next) })
          return
        }
        let allow = [...(active?.allow ?? [])]
        let deny = [...(active?.deny ?? [])]
        for (const tool of groupTools) {
          const def = policyKeeps(tool)
          allow = allow.filter((pattern) => pattern !== tool.name)
          deny = deny.filter((pattern) => pattern !== tool.name)
          if (checked && !def) allow.push(tool.name)
          if (!checked && def) deny.push(tool.name)
        }
        patch({ allow, deny })
      }

      const setAll = (on) => {
        if (policy === undefined) {
          const next = new Set(checkedNames)
          for (const tool of shown) {
            if (on) next.add(tool.name)
            else next.delete(tool.name)
          }
          patch({ deny: buildDeny(active, allTools.map((entry) => entry.name), next) })
          return
        }
        const allow = [...(active?.allow ?? [])]
        const deny = [...(active?.deny ?? [])]
        const shownNames = new Set(shown.map((tool) => tool.name))
        const keep = (list) => list.filter((pattern) => !shownNames.has(pattern))
        const nextAllow = keep(allow)
        const nextDeny = keep(deny)
        for (const tool of shown) {
          const def = policyKeeps(tool)
          if (on && !def) nextAllow.push(tool.name)
          if (!on && def) nextDeny.push(tool.name)
        }
        patch({ allow: nextAllow, deny: nextDeny })
      }

      const checkedCount = checkedNames.size
      const manualCount = (active?.allow?.length ?? 0) + (active?.deny?.length ?? 0)

      return h(
        React.Fragment,
        null,
        h(
          'div',
          { style: { display: 'flex', alignItems: 'center', gap: 6, flexWrap: 'wrap' } },
          h('span', { style: { fontSize: 12, fontWeight: 650 } }, t('panel.edit')),
          h('span', { style: { flex: '1 1 auto' } }),
          h('button', { type: 'button', style: button, onClick: props.onDone }, t('panel.edit.done')),
        ),
        h(
          'div',
          { style: { display: 'flex', alignItems: 'center', gap: 6, flexWrap: 'wrap', paddingTop: 4 } },
          draft.map((mode) => {
            const activeTab = active?.id === mode.id
            return h(
              'button',
              {
                key: mode.id,
                type: 'button',
                title: `${modeDisplayName(t, tierDefs, mode)}${mode.policy ? ` · ${t('panel.edit.policy')}` : ` · ${t('panel.edit.custom')}`}`,
                onClick: () => props.onSelect(mode.id),
                style: {
                  ...button,
                  borderColor: activeTab ? 'var(--dsw-alias-brand-primary)' : 'var(--dsw-alias-border-l1)',
                  color: activeTab ? 'var(--dsw-alias-label-primary)' : 'var(--dsw-alias-label-secondary)',
                },
              },
              mode.policy ? (tierDefs.find((tier) => tier.id === mode.policy)?.short ?? mode.name) : mode.name,
            )
          }),
          h('button', { type: 'button', style: button, onClick: props.onAdd }, `+ ${t('panel.edit.add')}`),
          h(
            'button',
            {
              type: 'button',
              disabled: props.autoBusy,
              title: t('panel.edit.autoHint'),
              onClick: props.onAuto,
              style: { ...button, opacity: props.autoBusy ? 0.5 : 1 },
            },
            props.autoBusy ? t('panel.edit.auto.busy') : t('panel.edit.auto'),
          ),
        ),
        h(
          'div',
          { style: { display: 'flex', alignItems: 'center', gap: 6, paddingTop: 6, flexWrap: 'wrap' } },
          h('span', { style: { fontSize: 10.5, color: 'var(--dsw-alias-label-secondary)' } }, t('panel.edit.name')),
          h('input', {
            value: active?.name ?? '',
            onChange: (event) => props.onRename(event.target.value),
            style: { ...field, flex: '1 1 120px' },
          }),
          policy !== undefined
            ? h(
                'span',
                {
                  style: {
                    fontSize: 10,
                    padding: '1px 6px',
                    borderRadius: 999,
                    border: '0.5px solid var(--dsw-alias-border-l1)',
                    color: 'var(--dsw-alias-label-secondary)',
                  },
                },
                `${t('panel.edit.policy')} · ${tierLabel(t, tierDefs, policy)}`,
              )
            : h(
                'span',
                {
                  style: {
                    fontSize: 10,
                    padding: '1px 6px',
                    borderRadius: 999,
                    border: '0.5px solid var(--dsw-alias-border-l1)',
                    color: 'var(--dsw-alias-label-secondary)',
                  },
                },
                t('panel.edit.custom'),
              ),
          policy !== undefined && manualCount > 0
            ? h(
                'button',
                { type: 'button', title: t('panel.edit.resetTitle'), style: button, onClick: () => patch({ allow: [], deny: [] }) },
                t('panel.edit.reset'),
              )
            : null,
          h(
            'button',
            {
              type: 'button',
              title: t('panel.edit.delete'),
              disabled: draft.length <= 1,
              onClick: props.onDelete,
              style: { ...button, opacity: draft.length <= 1 ? 0.4 : 1 },
            },
            '×',
          ),
        ),
        h(
          'div',
          { style: { display: 'flex', alignItems: 'center', gap: 6, paddingTop: 6, flexWrap: 'wrap' } },
          h('input', {
            value: props.search,
            placeholder: t('panel.edit.search'),
            onChange: (event) => props.onSearch(event.target.value),
            style: { ...field, flex: '1 1 140px' },
          }),
          h(
            'select',
            {
              value: sourceFilter,
              onChange: (event) => props.onSourceFilter(event.target.value),
              title: t('panel.edit.source'),
              style: { ...field, maxWidth: 150 },
            },
            h('option', { value: 'all' }, t('panel.edit.allSources')),
            sourceOptions.map((option) => h('option', { key: option.id, value: option.id }, option.label)),
          ),
          h('button', { type: 'button', style: button, onClick: () => setAll(true) }, t('panel.edit.all')),
          h('button', { type: 'button', style: button, onClick: () => setAll(false) }, t('panel.edit.none')),
          h(
            'span',
            { style: { fontSize: 10.5, color: 'var(--dsw-alias-label-secondary)' } },
            t('panel.edit.count').replace('{n}', String(checkedCount)).replace('{total}', String(allTools.length)),
          ),
        ),
        h(
          'div',
          {
            style: {
              fontSize: 10.5,
              color: 'var(--dsw-alias-label-secondary)',
              paddingTop: 2,
              display: 'flex',
              gap: 8,
              flexWrap: 'wrap',
            },
          },
          h('span', null, t('panel.edit.visibleCount').replace('{n}', String(checkedCount))),
          manualCount > 0 ? h('span', null, t('panel.edit.manualCount').replace('{n}', String(manualCount))) : null,
          (props.scopedCount ?? 0) > 0
            ? h(
                'span',
                null,
                t('panel.edit.scopeCount')
                  .replace('{visible}', String(props.visibleTotal ?? allTools.length))
                  .replace('{scoped}', String(props.scopedCount)),
              )
            : null,
          h('span', null, policy !== undefined ? t('panel.edit.policyHint') : t('panel.edit.customHint')),
        ),
        h(
          'div',
          { style: { fontSize: 10, color: 'var(--dsw-alias-label-secondary)', paddingTop: 2 } },
          t('dialog.scopeHint'),
        ),
        h(
          'div',
          { style: { maxHeight: 250, overflow: 'auto', paddingTop: 4, overscrollBehavior: 'contain' } },
          shownGroups.length === 0
            ? h('div', { style: { fontSize: 11, color: 'var(--dsw-alias-label-secondary)' } }, t('panel.edit.noTools'))
            : shownGroups.map((group) => {
                const groupChecked = group.tools.filter((tool) => checkedNames.has(tool.name)).length
                const all = groupChecked === group.tools.length
                const some = groupChecked > 0 && !all
                return h(
                  'div',
                  { key: group.id, style: { paddingTop: 3 } },
                  h(
                    'div',
                    {
                      style: {
                        display: 'flex',
                        alignItems: 'center',
                        gap: 6,
                        padding: '2px 0',
                        borderBottom: '0.5px solid var(--dsw-alias-border-l1)',
                      },
                    },
                    h(GroupCheckbox, { all, some, onChange: (checked) => setGroup(group.tools, checked) }),
                    h(
                      'span',
                      {
                        title: group.package,
                        style: {
                          flex: '1 1 auto',
                          minWidth: 0,
                          overflow: 'hidden',
                          textOverflow: 'ellipsis',
                          whiteSpace: 'nowrap',
                          fontSize: 10.5,
                          fontWeight: 600,
                          color: 'var(--dsw-alias-label-primary)',
                        },
                      },
                      group.label,
                    ),
                    h(
                      'span',
                      { style: { fontSize: 9.5, color: 'var(--dsw-alias-label-secondary)' } },
                      `${t('panel.edit.groupCount').replace('{n}', String(group.tools.length))} · ${compact(group.tokens)} ${t('panel.edit.tokens')}`,
                    ),
                  ),
                  group.tools.map((tool) =>
                    h(
                      'label',
                      {
                        key: tool.name,
                        style: { display: 'flex', alignItems: 'center', gap: 6, fontSize: 11, lineHeight: '17px', cursor: 'pointer', paddingLeft: 18 },
                      },
                      h('input', {
                        type: 'checkbox',
                        checked: checkedNames.has(tool.name),
                        onChange: () => toggleTool(tool, !checkedNames.has(tool.name)),
                        style: { accentColor: 'var(--dsw-alias-brand-primary)', margin: 0 },
                      }),
                      h(
                        'span',
                        {
                          style: {
                            flex: '1 1 auto',
                            minWidth: 0,
                            overflow: 'hidden',
                            textOverflow: 'ellipsis',
                            whiteSpace: 'nowrap',
                            color: 'var(--dsw-alias-label-primary)',
                          },
                        },
                        tool.name,
                      ),
                      h(
                        'span',
                        {
                          title: sourceDetail(tool.source),
                          style: {
                            flex: '0 0 auto',
                            maxWidth: 110,
                            overflow: 'hidden',
                            textOverflow: 'ellipsis',
                            whiteSpace: 'nowrap',
                            fontSize: 9.5,
                            color: 'var(--dsw-alias-label-secondary)',
                          },
                        },
                        sourceText(t, tool.source),
                      ),
                      h(
                        'span',
                        { style: { flex: '0 0 38px', textAlign: 'right', fontSize: 10, color: 'var(--dsw-alias-label-secondary)', fontVariantNumeric: 'tabular-nums' } },
                        compact(tool.tokens),
                      ),
                    ),
                  ),
                )
              }),
        ),
        (props.scopedTools ?? []).length > 0
          ? h(
              'details',
              { style: { paddingTop: 6, borderTop: '0.5px solid var(--dsw-alias-border-l1)', marginTop: 4 } },
              h(
                'summary',
                { style: { cursor: 'pointer', fontSize: 10.5, fontWeight: 600, color: 'var(--dsw-alias-label-primary)' } },
                t('panel.edit.scopedTitle').replace('{n}', String(props.scopedTools.length)),
              ),
              h(
                'div',
                { style: { fontSize: 10, color: 'var(--dsw-alias-label-secondary)', paddingTop: 2 } },
                t('panel.edit.scopedDesc'),
              ),
              h(
                'div',
                { style: { maxHeight: 160, overflow: 'auto', paddingTop: 2 } },
                groupBySource(props.scopedTools).map((group) =>
                  h(
                    'div',
                    { key: group.id, style: { paddingTop: 2 } },
                    h(
                      'div',
                      { style: { fontSize: 10, fontWeight: 600, color: 'var(--dsw-alias-label-secondary)' } },
                      `${group.label} · ${group.tools.length}`,
                    ),
                    group.tools.map((tool) =>
                      h(
                        'div',
                        {
                          key: tool.name,
                          style: { display: 'flex', alignItems: 'center', gap: 6, fontSize: 10.5, lineHeight: '16px', paddingLeft: 12, opacity: 0.8 },
                        },
                        h('span', { style: { flex: '1 1 auto', minWidth: 0, overflow: 'hidden', textOverflow: 'ellipsis', whiteSpace: 'nowrap' } }, tool.name),
                        h('span', { style: { flex: '0 0 auto', fontSize: 9.5, color: 'var(--dsw-alias-label-secondary)' } }, sourceText(t, tool.source)),
                        h('span', { style: { flex: '0 0 38px', textAlign: 'right', fontSize: 10, color: 'var(--dsw-alias-label-secondary)', fontVariantNumeric: 'tabular-nums' } }, compact(tool.tokens)),
                      ),
                    ),
                  ),
                ),
              ),
            )
          : null,
        h(
          'div',
          { style: { display: 'flex', alignItems: 'center', gap: 8, paddingTop: 6, flexWrap: 'wrap' } },
          h(
            'button',
            {
              type: 'button',
              disabled: props.saving,
              onClick: props.onSave,
              style: {
                ...button,
                padding: '3px 12px',
                borderColor: 'var(--dsw-alias-brand-primary)',
                color: 'var(--dsw-alias-label-primary)',
                opacity: props.saving ? 0.5 : 1,
              },
            },
            props.saving ? t('panel.edit.saving') : t('panel.edit.save'),
          ),
          h('button', { type: 'button', style: button, onClick: props.onCancel }, t('panel.edit.cancel')),
          h(
            'span',
            {
              style: {
                fontSize: 10.5,
                color: props.note === undefined
                  ? 'var(--dsw-alias-label-secondary)'
                  : props.note.kind === 'error'
                    ? 'var(--dsw-alias-state-error-primary)'
                    : 'var(--dsw-alias-state-success-primary)',
              },
            },
            props.note?.text ?? t('panel.edit.saveHint'),
          ),
        ),
      )
    }

    function Panel(props) {
      const t = props.t
      const { phase, data } = props.detail
      const tools = phase === 'ready' && Array.isArray(data?.tools) ? data.tools : []
      const modes = phase === 'ready' && Array.isArray(data?.toolsets) ? data.toolsets : []
      const allTools = phase === 'ready' && Array.isArray(data?.allTools) ? data.allTools : []
      const tierDefs = tierDefsOf(data)
      const [editing, setEditing] = React.useState(false)
      const [draft, setDraft] = React.useState([])
      const [groupTiers, setGroupTiers] = React.useState({})
      const [toolTiers, setToolTiers] = React.useState({})
      const [activeId, setActiveId] = React.useState(undefined)
      const [search, setSearch] = React.useState('')
      const [sourceFilter, setSourceFilter] = React.useState('all')
      const [saving, setSaving] = React.useState(false)
      const [autoBusy, setAutoBusy] = React.useState(false)
      const [note, setNote] = React.useState(undefined)

      const activeDraft = draft.find((mode) => mode.id === activeId) ?? draft[0]

      const beginEdit = () => {
        const next = modes.map((mode) => ({
          id: mode.id,
          name: mode.name ?? mode.id,
          order: mode.order ?? 0,
          ...(mode.policy === undefined ? {} : { policy: mode.policy }),
          allow: [...(mode.allow ?? [])],
          deny: [...(mode.deny ?? [])],
        }))
        setDraft(next)
        setGroupTiers({ ...(data?.groupTiers ?? {}) })
        setToolTiers({ ...(data?.toolTiers ?? {}) })
        setActiveId(next.find((mode) => modes.find((entry) => entry.id === mode.id)?.current)?.id ?? next[0]?.id)
        setSourceFilter('all')
        setSearch('')
        setEditing(true)
        setNote(undefined)
      }

      const patchActive = (patch) => {
        setDraft((previous) => previous.map((mode) => (mode.id === activeDraft?.id ? { ...mode, ...patch } : mode)))
      }

      const visibleGroups = groupBySource(tools)
      const maxTokens = tools.length > 0 ? tools[0].tokens : 0

      const modeGroups = (() => {
        const order = ['basic', 'dev', 'office', 'modeling', 'full', 'custom']
        const map = new Map()
        for (const mode of modes) {
          const category = mode.category ?? 'custom'
          if (!map.has(category)) map.set(category, [])
          map.get(category).push(mode)
        }
        return order.filter((category) => map.has(category)).map((category) => ({ category, modes: map.get(category) }))
      })()

      if (editing) {
        return h(
          'div',
          {
            id: props.id,
            style: {
              boxSizing: 'border-box',
              width: '100%',
              color: 'var(--dsw-alias-label-primary)',
            },
          },
          h(Editor, {
            t,
            draft,
            activeId,
            search,
            sourceFilter,
            saving,
            note,
            allTools,
            scopedTools: data?.scopedTools ?? [],
            visibleTotal: data?.totals?.tools ?? tools.length,
            scopedCount: data?.scoped?.tools ?? Math.max(0, (data?.totals?.tools ?? tools.length) - allTools.length),
            tierDefs,
            groupTiers,
            toolTiers,
            autoBusy,
            onSelect: setActiveId,
            onPatch: patchActive,
            onAdd: () => {
              const id = `mode-custom-${Date.now().toString(36)}`
              const order = Math.max(0, ...draft.map((mode) => mode.order ?? 0)) + 10
              setDraft((previous) => [...previous, { id, name: t('panel.edit.add'), order, allow: [], deny: [] }])
              setActiveId(id)
            },
            onDelete: () => {
              if (draft.length <= 1) {
                setNote({ kind: 'error', text: t('panel.edit.last') })
                return
              }
              const remaining = draft.filter((mode) => mode.id !== activeDraft?.id)
              setDraft(remaining)
              setActiveId(remaining[0]?.id)
            },
            onRename: (value) => patchActive({ name: value }),
            onSearch: setSearch,
            onSourceFilter: setSourceFilter,
            onAuto: async () => {
              setAutoBusy(true)
              setNote(undefined)
              try {
                const payload = await postJson(`${API}/auto`, { groupTiers, toolTiers })
                setGroupTiers(payload.groupTiers ?? {})
                setToolTiers(payload.toolTiers ?? {})
                const changedGroups = payload.changedGroups ?? 0
                const changedTools = payload.changedTools ?? 0
                const ignored = (payload.ignoredGroups ?? 0) + (payload.ignoredTools ?? 0)
                if (payload.source === 'local') {
                  setNote({
                    kind: 'error',
                    text: `${t('panel.edit.auto.local')}${payload.warning ? ` · ${payload.warning}` : ''}`,
                  })
                } else {
                  const suffix = ignored > 0 ? ` · ${t('panel.edit.auto.ignored').replace('{n}', String(ignored))}` : ''
                  setNote({
                    kind: 'ok',
                    text: `${t('panel.edit.auto.changed').replace('{groups}', String(changedGroups)).replace('{tools}', String(changedTools))}${suffix}${payload.reason ? ` · ${payload.reason}` : ''}`,
                  })
                }
              } catch (error) {
                setNote({ kind: 'error', text: `${t('panel.edit.auto.failed')}${error?.message ?? error}` })
              } finally {
                setAutoBusy(false)
              }
            },
            onCancel: () => {
              setEditing(false)
              setNote(undefined)
            },
            onDone: () => {
              setEditing(false)
            },
            onSave: async () => {
              setSaving(true)
              setNote(undefined)
              try {
                await postJson(`${API}/modes`, {
                  modes: draft,
                  groupTiers,
                  toolTiers,
                  sourceOverrides: data?.sourceOverrides ?? {},
                })
                setNote({ kind: 'ok', text: t('panel.edit.saved') })
                props.onChanged?.()
              } catch (error) {
                setNote({ kind: 'error', text: `${t('panel.edit.failed')}${error?.message ?? error}` })
              } finally {
                setSaving(false)
              }
            },
          }),
        )
      }

      return h(
        'div',
        {
          id: props.id,
          style: {
            boxSizing: 'border-box',
            width: '100%',
            color: 'var(--dsw-alias-label-primary)',
          },
        },
        phase === 'loading' || phase === 'idle'
          ? h('div', { style: { fontSize: 11, color: 'var(--dsw-alias-label-secondary)' } }, t('panel.loading'))
          : phase === 'error'
            ? h('div', { style: { fontSize: 11, color: 'var(--dsw-alias-state-error-primary)' } }, t('panel.error'))
            : h(
                React.Fragment,
                null,
                h(
                  'div',
                  { style: { display: 'flex', alignItems: 'baseline', justifyContent: 'space-between', gap: 8, flexWrap: 'wrap' } },
                  h(
                    'span',
                    { style: { fontSize: 12, fontWeight: 650 } },
                    data?.toolsetName ?? tierLabel(t, tierDefs, data?.toolset) ?? t('chip.unknownMode'),
                    data?.preset
                      ? h('span', { style: { fontWeight: 400, color: 'var(--dsw-alias-label-secondary)' } }, `  ${presetLabel(t, data.preset) ?? data.preset}`)
                      : null,
                  ),
                  h(
                    'span',
                    { style: { fontSize: 11, color: 'var(--dsw-alias-label-secondary)' } },
                    `${t('panel.total').replace('{n}', String(data?.totals?.tools ?? 0)).replace('{tok}', compact(data?.totals?.estimatedTokens ?? 0))} · ${t('panel.trimmable').replace('{n}', String(allTools.length))}`,
                  ),
                  h(
                    'button',
                    {
                      type: 'button',
                      title: t('panel.edit.title'),
                      onClick: beginEdit,
                      style: {
                        boxSizing: 'border-box',
                        margin: 0,
                        padding: '2px 9px',
                        borderRadius: 999,
                        border: '0.5px solid var(--dsw-alias-border-l1)',
                        background: 'transparent',
                        color: 'var(--dsw-alias-label-secondary)',
                        font: 'inherit',
                        fontSize: 10.5,
                        lineHeight: '15px',
                        cursor: 'pointer',
                      },
                    },
                    t('panel.edit'),
                  ),
                ),
                h(SectionLabel, null, t('panel.modes')),
                modeGroups.map((group) =>
                  h(
                    React.Fragment,
                    { key: group.category },
                    group.category === 'dev' || group.category === 'custom'
                      ? h(
                          'div',
                          { style: { fontSize: 10, color: 'var(--dsw-alias-label-secondary)', paddingTop: 3 } },
                          group.category === 'dev' ? t('panel.devGroup') : t('panel.customGroup'),
                        )
                      : null,
                    group.modes.map((mode) => h(ModeRow, { key: mode.id, mode, t })),
                  ),
                ),
                h(SourceSummary, { t, groups: visibleGroups.slice(0, 6) }),
                h(SectionLabel, null, t('panel.verify')),
                h('div', { style: { fontSize: 11, color: 'var(--dsw-alias-label-secondary)' } }, verifyLine(t, props.verify, data?.toolset)),
                h(
                  'div',
                  { style: { fontSize: 10.5, color: 'var(--dsw-alias-label-secondary)', paddingTop: 2 } },
                  data?.legacy ? t('panel.legacy') : t('panel.readonly'),
                ),
                h(SectionLabel, null, t('panel.tools')),
                tools.length === 0
                  ? h('div', { style: { fontSize: 11, color: 'var(--dsw-alias-label-secondary)' } }, t('panel.empty'))
                  : visibleGroups.map((group) =>
                      h(
                        'details',
                        { key: group.id, style: { paddingTop: 2 } },
                        h(
                          'summary',
                          {
                            style: {
                              cursor: 'pointer',
                              fontSize: 10.5,
                              fontWeight: 600,
                              color: 'var(--dsw-alias-label-primary)',
                              padding: '2px 0',
                            },
                          },
                          `${group.label} · ${group.tools.length} ${t('chip.tools')} · ≈${compact(group.tokens)}`,
                        ),
                        group.tools.slice(0, 10).map((tool) => h(ToolRow, { key: tool.name, tool, maxTokens, t })),
                        group.tools.length > 10
                          ? h(
                              'div',
                              { style: { fontSize: 10, color: 'var(--dsw-alias-label-secondary)', paddingLeft: 8 } },
                              t('panel.more').replace('{n}', String(group.tools.length - 10)),
                            )
                          : null,
                      ),
                    ),
              ),
      )
    }

    function reasonText(t, reason) {
      if (typeof reason !== 'string' || reason === '') return 'unknown'
      const key = `reason.${reason}`
      const value = t(key)
      return value === key ? reason : value
    }

    function ModePill(props) {
      const { t, mode, canSelect, busy, onSelect } = props
      const active = mode.current === true
      const disabled = active || !canSelect || busy
      return h(
        'button',
        {
          type: 'button',
          disabled,
          title: active ? t('pill.current') : canSelect ? t('pill.switch') : props.fixed ? t('pill.fixed') : t('pill.locked'),
          onClick: () => {
            if (!disabled) onSelect(mode.id)
          },
          style: {
            display: 'inline-flex',
            alignItems: 'center',
            boxSizing: 'border-box',
            margin: 0,
            padding: '3px 8px',
            borderRadius: 999,
            border: active ? '0.5px solid var(--dsw-alias-brand-primary)' : '0.5px solid var(--dsw-alias-border-l1)',
            background: active ? 'var(--dsw-alias-bg-layer-2)' : 'transparent',
            color: active ? 'var(--dsw-alias-label-primary)' : 'var(--dsw-alias-label-secondary)',
            font: 'inherit',
            fontSize: 10.5,
            lineHeight: '15px',
            whiteSpace: 'nowrap',
            cursor: disabled ? 'default' : 'pointer',
            opacity: active || canSelect ? 1 : 0.45,
            userSelect: 'none',
          },
        },
        mode.short ?? mode.name,
      )
    }

    function ProfileDialog(props) {
      const t = props.t
      const dialogRef = React.useRef(null)
      const [nonce, setNonce] = React.useState(0)
      const [busy, setBusy] = React.useState(false)
      const [notice, setNotice] = React.useState(undefined)
      const detail = useDetail(props.sessionId, true, nonce)
      const verify = useVerify(props.sessionId, true, nonce)
      const { phase, data } = props.status
      const modes = phase === 'ready' && Array.isArray(data?.toolsets) ? data.toolsets : []
      const canSelect = phase === 'ready' && data?.live !== false && data?.blank === true && data?.fixed !== true

      React.useEffect(() => {
        const dialog = dialogRef.current
        if (dialog !== null && !dialog.open) {
          try {
            dialog.showModal()
          } catch {
            // A browser without <dialog> support still shows the inline panel.
          }
        }
      }, [])

      const switchTo = (toolsetId) => {
        if (!props.sessionId || busy) return
        setBusy(true)
        setNotice(undefined)
        fetch(
          `${API}/select?sessionId=${encodeURIComponent(props.sessionId)}&toolset=${encodeURIComponent(toolsetId)}`,
          { method: 'POST', cache: 'no-store' },
        )
          .then(async (response) => {
            const result = await response.json().catch(() => undefined)
            if (!response.ok) throw new Error(result?.reason ?? result?.error ?? String(response.status))
            return result
          })
          .then((result) => {
            if (!result?.ok) setNotice(`${t('pill.failed')}${reasonText(t, result?.reason)}`)
          })
          .catch((error) => setNotice(`${t('pill.failed')}${reasonText(t, error?.message ?? String(error))}`))
          .finally(() => {
            setBusy(false)
            setNonce((value) => value + 1)
            props.onChanged?.()
          })
      }

      const closeButton = {
        boxSizing: 'border-box',
        margin: 0,
        padding: '1px 7px',
        borderRadius: 999,
        border: '0.5px solid var(--dsw-alias-border-l1)',
        background: 'transparent',
        color: 'var(--dsw-alias-label-secondary)',
        font: 'inherit',
        fontSize: 13,
        lineHeight: '18px',
        cursor: 'pointer',
      }

      return h(
        'dialog',
        {
          ref: dialogRef,
          'aria-label': t('dialog.title'),
          onClose: props.onClose,
          onClick: (event) => {
            if (event.target === dialogRef.current) props.onClose()
          },
          style: {
            boxSizing: 'border-box',
            width: 'min(820px, calc(100vw - 32px))',
            maxHeight: 'min(82vh, 760px)',
            overflow: 'auto',
            padding: 0,
            border: '0.5px solid var(--dsw-alias-border-l1)',
            borderRadius: 14,
            background: 'var(--dsw-alias-bg-layer-1)',
            color: 'var(--dsw-alias-label-primary)',
            boxShadow: 'var(--dsw-elevation-panel, none)',
            font: 'inherit',
            fontSize: 12,
          },
        },
        h(
          'div',
          {
            style: {
              display: 'flex',
              alignItems: 'baseline',
              gap: 8,
              flexWrap: 'wrap',
              padding: '10px 14px 0',
            },
          },
          h('span', { style: { fontSize: 13, fontWeight: 650 } }, t('dialog.title')),
          typeof data?.toolsetName === 'string'
            ? h('span', { style: { fontSize: 11, color: 'var(--dsw-alias-label-secondary)' } }, data.toolsetName)
            : null,
          typeof data?.preset === 'string'
            ? h('span', { style: { fontSize: 10.5, color: 'var(--dsw-alias-label-secondary)' } }, presetLabel(t, data.preset) ?? data.preset)
            : null,
          h('span', { style: { flex: '1 1 auto' } }),
          h('button', { type: 'button', title: t('dialog.close'), 'aria-label': t('dialog.close'), onClick: props.onClose, style: closeButton }, '×'),
        ),
        modes.length > 0
          ? h(
              'div',
              { style: { display: 'flex', alignItems: 'center', gap: 4, flexWrap: 'wrap', padding: '8px 14px 0' } },
              modes.map((mode) => h(ModePill, { key: mode.id, t, mode, canSelect, busy, fixed: data?.fixed === true, onSelect: switchTo })),
            )
          : null,
        notice ? h('div', { style: { fontSize: 10.5, color: 'var(--dsw-alias-state-error-primary)', padding: '6px 14px 0' } }, notice) : null,
        h(
          'div',
          { style: { padding: '6px 14px 14px' } },
          h(Panel, {
            id: 'tools-manage-dialog',
            t,
            detail,
            verify,
            onChanged: () => {
              setNonce((value) => value + 1)
              props.onChanged?.()
            },
          }),
        ),
      )
    }

    function ProfileButton(props) {
      const t = props.t
      const [open, setOpen] = React.useState(false)
      const [nonce, setNonce] = React.useState(0)
      const status = useStatus(props.sessionId, nonce)
      const { phase, data } = status
      const current = phase === 'ready' && Array.isArray(data?.toolsets)
        ? data.toolsets.find((mode) => mode.current === true)
        : undefined
      const label = (() => {
        if (phase === 'no-session') return t('chip.noSession')
        if (phase === 'error') return t('chip.error')
        if (phase === 'loading') return t('chip.loading')
        return current?.short ?? data?.toolsetName ?? t('chip.unknownMode')
      })()
      const title = phase === 'ready'
        ? `${t('chip.label')} · ${data?.toolsetName ?? label} · ${data?.toolCount ?? 0} ${t('chip.tools')} · ≈${compact(data?.estimatedTokens ?? 0)} tok ${t('chip.schema')}`
        : t('chip.open')
      return h(
        React.Fragment,
        null,
        h(
          'button',
          {
            type: 'button',
            title,
            'aria-haspopup': 'dialog',
            'aria-expanded': open,
            onClick: () => setOpen(true),
            style: {
              boxSizing: 'border-box',
              display: 'inline-flex',
              alignItems: 'center',
              gap: 5,
              maxWidth: 168,
              margin: 0,
              padding: '0 8px',
              height: 24,
              borderRadius: 999,
              border: '0.5px solid var(--dsw-alias-border-l1)',
              background: 'transparent',
              color: 'var(--dsw-alias-label-secondary)',
              font: 'inherit',
              fontSize: 11,
              lineHeight: '15px',
              whiteSpace: 'nowrap',
              overflow: 'hidden',
              textOverflow: 'ellipsis',
              cursor: 'pointer',
              userSelect: 'none',
            },
          },
          h('span', {
            'aria-hidden': true,
            style: {
              width: 6,
              height: 6,
              borderRadius: 3,
              flex: '0 0 auto',
              background: phase === 'ready' ? 'var(--dsw-alias-brand-primary)' : 'var(--dsw-alias-state-idle-primary)',
            },
          }),
          h('span', null, t('chip.label')),
          h('strong', { style: { fontWeight: 600, color: 'var(--dsw-alias-label-primary)', overflow: 'hidden', textOverflow: 'ellipsis' } }, label),
        ),
        open
          ? h(ProfileDialog, {
              t,
              sessionId: props.sessionId,
              status,
              onClose: () => setOpen(false),
              onChanged: () => setNonce((value) => value + 1),
            })
          : null,
      )
    }

    return {
      inject: ['slots', 'locale'],
      apply(ctx) {
        ctx.effect(() => ctx.locale.register(NS, { zh, en }), 'tools-manage: dictionaries')
        const t = ctx.locale.bind(NS)
        ctx.slots.inject('conversation.input.left', () =>
          ctx.slots.register(
            { name: 'conversation.input.left', id: 'tools-manage', order: 5 },
            (props) => h(ProfileButton, { sessionId: props.sessionId, t }),
          ),
        )
      },
    }
  },
})
