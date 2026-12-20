# Projeto híbrido: Codex (app e CLI) + Claude Code (CLI e app)

Fonte única de verdade: `AGENTS.md`, `.codex/agents/*.toml` e `.agents/skills/`.
A configuração do Claude Code é **gerada** a partir delas; não edite os arquivos gerados.

| Plataforma | Instruções | Perfis | Skills | Hooks |
|---|---|---|---|---|
| Codex (app e CLI) | `AGENTS.md` | `.codex/agents/*.toml` | `.agents/skills/` | `.codex/hooks.json` |
| Claude Code (CLI e app) | `CLAUDE.md` (gerado) | `.claude/agents/*.md` (gerados) | `.claude/skills/` (geradas) | `.claude/settings.json` |

## Uso
- Codex: como antes.
- Claude Code: `claude --agent marshal` na raiz do projeto.
- Depois de alterar `AGENTS.md`, um perfil ou uma skill: `python3 tools/gerar-claude.py` (Python 3.11+).
- Conferir se está em dia: `python3 tools/gerar-claude.py --check`.

## Diferenças tratadas na geração
- Delegação: `spawn_agent`/`fork_turns` (Codex) viram a ferramenta `Agent` com `subagent_type` e contexto isolado (Claude Code).
- Entrada: com `--agent marshal` não há thread de transporte; o Marshal fala direto com o usuário.
- Cabeçalho dos perfis (modelo, esforço, ferramentas, permissionMode) vem de `tools/cabecalho-claude.json`: Marshal e Audit em Opus/medium (o Audit audita o que foi implementado e exige mais rigor); os comandantes (Intel, Scout e Hive), os 5 ADRs e os 4 executores do núcleo (core, domain, contract, pulse) em Sonnet/medium; os 6 gates e o tokens em Haiku/low; os demais 23 especialistas em Haiku/medium (a documentação atual do Claude Code lista o Haiku 5.5 com suporte a `effort`; o alias `haiku` só resolve para o 5.5 na API da Anthropic); `permissionMode: default`; sem `maxTurns`. A ferramenta `Agent` existe só em Marshal, Intel, Scout e Hive; no Marshal, restrita a Intel, Scout, Hive e Audit.
- Modelo e esforço no Codex: ficam nos campos `model` e `model_reasoning_effort` do TOML de cada perfil (Marshal e Audit em gpt-6.2-sol/medium; comandantes, ADRs e núcleo em gpt-6.1-terra/medium; gates e tokens em gpt-6-luna/low; demais em gpt-6-luna/medium). O gerador exige os dois campos em todos os perfis, valida o esforço e não os copia para o Claude Code. Subagentes do Codex sem esses campos herdam o modelo da sessão; relatos não oficiais indicam herança mesmo com os campos definidos, ainda não verificada neste projeto.
- Caminhos `.agents/skills/` viram `.claude/skills/` nos arquivos gerados.
- Fork: `.claude/settings.json` define `CLAUDE_CODE_FORK_SUBAGENT=0` (o modo fork é padrão no Claude Code e herda todo o histórico; sem isso a regra de contexto isolado não seria aplicada e o Claude não aguardaria os subagentes).
- Sessão `--agent marshal`: o prompt do perfil substitui o prompt padrão do Claude Code; o `CLAUDE.md` continua carregando.
- Hooks: `.claude/hooks/handler.cjs` é a versão portada (escrito à mão; mantenha em paralelo com `.codex/hooks/handler.cjs`). `Interrupt` e `PostModelRequest` não foram portados por não constarem na lista de eventos do Claude Code. Eventos gravados em `.claude/hook-events/` (sugestão: ignorar no Git).

## Limites conhecidos
- Endurecimento opcional, não aplicado: na sessão `--agent marshal`, `tools: Agent(intel, scout, hive, audit), ...` limita quem o Marshal cria (a lista entre parênteses só vale para a thread principal) e `permissions.deny` com `Agent(general-purpose)`, `Agent(Explore)` etc. bloqueia agentes genéricos. Exigem lista explícita de ferramentas e afetam também sessões comuns neste repositório.
- A hierarquia entre coordenadores (quem pode delegar a quem) é aplicada por instruções; o bloqueio técnico existe só para os perfis folha.
- Hooks registram metadados; não são sandbox nem prova de sucesso.
- Paridade de comportamento entre as plataformas não foi testada em execução real.
