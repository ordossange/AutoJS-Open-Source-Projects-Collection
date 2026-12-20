#!/usr/bin/env python3
"""Gera a configuração do Claude Code a partir das fontes do Codex.

Fontes (não são alteradas):  AGENTS.md, .codex/agents/*.toml, .agents/skills/*/
Cabeçalho dos perfis Claude: tools/cabecalho-claude.json
Saídas (geradas, não edite): CLAUDE.md, .claude/agents/*.md, .claude/skills/*/

Uso:
  python3 tools/gerar-claude.py           # gera/atualiza as saídas
  python3 tools/gerar-claude.py --check   # falha se as saídas estiverem desatualizadas

Requer Python 3.11+ (tomllib). Os trechos específicos do Codex (spawn_agent,
fork_turns, MultiAgent V2, thread de transporte) são substituídos por equivalentes
do Claude Code. Se um trecho esperado não for encontrado nas fontes, o script
falha em vez de gerar um agente inconsistente.
"""
import json
import re
import shutil
import sys
import tomllib
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC_AGENTS = ROOT / ".codex" / "agents"
SRC_SKILLS = ROOT / ".agents" / "skills"
SRC_AGENTS_MD = ROOT / "AGENTS.md"
OUT_AGENTS = ROOT / ".claude" / "agents"
OUT_SKILLS = ROOT / ".claude" / "skills"
OUT_CLAUDE_MD = ROOT / "CLAUDE.md"
HEADER_CFG = ROOT / "tools" / "cabecalho-claude.json"

# Modelo e esforço do Codex ficam no TOML de cada perfil e não são copiados para o Claude Code
# (o Claude Code lê modelo e esforço de tools/cabecalho-claude.json).
CODEX_MODEL_FIELDS = ("model", "model_reasoning_effort")
CODEX_EFFORTS = ("minimal", "low", "medium", "high", "xhigh")

GENERATED_NOTE ="<!-- Gerado por tools/gerar-claude.py a partir das fontes do Codex. Não edite; altere a fonte e regenere. -->"

# ---------------------------------------------------------------- textos Claude

# Parágrafo de delegação dos perfis coordenadores (substitui de "Selecione explicitamente `fork_turns`" até "substituir agentes.").
PROFILE_DELEGATION_CLAUDE = (
    "Delegue com a ferramenta `Agent`, usando `subagent_type` igual ao nome exato do perfil autorizado. "
    "O subagente roda em contexto próprio e só dispõe das instruções do projeto e do `prompt` de delegação: "
    "não presuma histórico recebido. Use contexto isolado, sem fork nem herança de histórico (equivalente ao modo de contexto isolado do Codex); "
    "transmita apenas contexto autorizado e pertinente. Na dúvida, delimite; jamais amplie acesso por economia. Não presuma cache nem estabeleça limiar arbitrário. "
    "Use `prompt` autossuficiente conforme comando-e-delegacao; preserve perfil, autoridade, restrições, decisões e critérios; registre a modalidade (contexto isolado) e o motivo. "
    "Não presuma acesso ou histórico. Se o perfil exato não estiver disponível, informe o impedimento sem inventar parâmetros ou substituir agentes."
)

# Parágrafo do AGENTS.md (seção Comunicação e contexto).
AGENTS_DELEGATION_CLAUDE = (
    "Delegue com a ferramenta `Agent`, usando `subagent_type` igual ao nome exato do perfil autorizado. "
    "O subagente roda em contexto próprio e só dispõe das instruções do projeto e do `prompt` de delegação; nunca presuma histórico recebido. "
    "Use contexto isolado, sem fork nem herança de histórico (equivalente ao modo de contexto isolado do Codex), salvo autorização expressa e pertinente do usuário. "
    "Na dúvida, delimite; jamais amplie acesso por economia. Não presuma cache nem estabeleça limiar arbitrário. "
    "No `prompt`, informe tarefa, autoridade, restrições, requisitos/decisões, fontes/versões, dependências, limites, critérios de retorno e dúvidas pertinentes. "
    "Confira os subagentes efetivamente disponíveis sem consultas redundantes; se o perfil exato não estiver disponível, não substitua por agente genérico nem invente argumentos. Informe impedimento. "
    "Justifique a modalidade (contexto isolado) no registro de delegação aplicável."
)

AGENTS_ENTRY_CLAUDE = (
    "A sessão é iniciada com `claude --agent marshal`: o perfil `marshal` é a thread principal e recebe a demanda diretamente do usuário; "
    "não há thread de transporte. Se a sessão for iniciada sem `--agent`, a thread principal apenas encaminha a demanda ao perfil `marshal` por subagente, sem substituir especialistas nem simular execução. "
    "Só Marshal responde pela orquestração estratégica e solicita aprovação humana. "
    "Se o perfil ou a cadeia autorizada não estiver disponível, relate o impedimento."
)

SKILL_DELEGATION_CLAUDE = (
    "Delegação adaptativa: confira o perfil autorizado e as ferramentas de delegação já expostas (`Agent`). "
    "Delegue sempre com contexto isolado: o subagente só conhece o `prompt` e as instruções do projeto; não use fork nem herança de histórico, salvo autorização expressa e pertinente do usuário. "
    "Na dúvida, delimite; jamais amplie acesso por economia. Não presuma cache nem estabeleça limiar arbitrário. "
    "Preencha `prompt` com handoff autossuficiente: objetivo e escopo, remetente/destinatário, autoridade e aprovações reais, restrições (inclusive agentes permitidos, escrita, rede e ferramentas), "
    "requisitos/decisões aplicáveis, fontes e versões acessíveis, dependências/gates, limites aprovados, entregável, critérios de aceitação e retorno de bloqueios. "
    "Inclua texto necessário ausente de fonte acessível; omita campos inaplicáveis, histórico irrelevante e segredos. "
    "Use `subagent_type` com o nome exato do perfil e `description` curta, preferindo nome técnico sem dados sensíveis; não substitua perfil por descrição de tarefa nem por agente genérico. "
    "Registre motivo e modalidade (contexto isolado) no registro de delegação aplicável. "
    "Na retomada, envie decisões novas, alterações de estado e referências sem repetir histórico desnecessariamente; se o agente da missão ainda estiver disponível e seguro, continue-o (SendMessage) em vez de recriá-lo. "
    "Falta de contexto crítico exige esclarecimento via superior, não suposição."
)

# ---------------------------------------------------------------- utilitários

def sub_once(text, pattern, repl, label):
    """Substitui exatamente uma ocorrência; falha se não achar."""
    new, n = re.subn(pattern, lambda _m: repl, text, count=1, flags=re.S)
    if n != 1:
        raise SystemExit(f"ERRO: trecho esperado não encontrado ({label}). Revise as fontes ou o gerador.")
    return new


def paths_to_claude(text):
    return text.replace(".agents/skills/", ".claude/skills/")


def agent_body_to_claude(name, body):
    body = paths_to_claude(body)
    if "fork_turns" in body or "spawn_agent" in body:
        body = sub_once(
            body,
            r"Selecione explicitamente `fork_turns`.*?substituir agentes\.",
            PROFILE_DELEGATION_CLAUDE,
            f"delegação do perfil {name}",
        )
    if name == "marshal":
        body = sub_once(
            body,
            r"não conte a thread de transporte como agente funcional adicional",
            "não conte nenhuma thread de transporte, se existir, como agente funcional adicional",
            "marshal/thread de transporte",
        )
        body = sub_once(
            body,
            r"Quando atuar como agente customizado, solicite à thread principal o encaminhamento das decisões humanas, sem transferir a autoridade de Marshal\.",
            "Quando atuar como agente principal da sessão (`claude --agent marshal`), solicite as decisões humanas diretamente ao usuário; "
            "quando atuar como subagente, solicite à thread principal o encaminhamento, sem transferir a autoridade de Marshal.",
            "marshal/decisões humanas",
        )
    for term in ("fork_turns", "spawn_agent", "MultiAgent", "thread de transporte"):
        if term in body and not (name == "marshal" and term == "thread de transporte"):
            raise SystemExit(f"ERRO: termo do Codex ainda presente no perfil {name}: {term}")
    return body


def is_leaf(body):
    return re.search(r"^Subordinados:\s*Nenhum", body, flags=re.M) is not None


def load_header_cfg():
    return json.loads(HEADER_CFG.read_text(encoding="utf-8"))


def header_fields(name, leaf, cfg):
    """Resolve model/effort/tools/permissionMode de um perfil a partir de tools/cabecalho-claude.json."""
    entry = cfg["perfis"].get(name)
    if entry is None:
        raise SystemExit(f"ERRO: perfil {name} sem tipo em tools/cabecalho-claude.json")
    tipo = cfg["tipos"].get(entry["tipo"])
    if tipo is None:
        raise SystemExit(f"ERRO: tipo {entry['tipo']!r} do perfil {name} não existe em tools/cabecalho-claude.json")
    fields = {**cfg.get("padrao", {}), **{k: v for k, v in tipo.items() if k != "tools"}}
    tools = list(tipo.get("tools", [])) + [t for t in entry.get("tools_extra", []) if t not in tipo.get("tools", [])]
    has_agent = any(t == "Agent" or t.startswith("Agent(") for t in tools)
    if leaf and has_agent:
        raise SystemExit(f"ERRO: {name} não tem subordinados, mas o tipo {entry['tipo']} permite a ferramenta Agent")
    if not leaf and not has_agent:
        raise SystemExit(f"ERRO: {name} tem subordinados, mas o tipo {entry['tipo']} não permite a ferramenta Agent")
    fields["tools"] = ", ".join(tools)
    return fields


def render_agent(name, description, body, leaf, cfg):
    f = header_fields(name, leaf, cfg)
    fm = ["---", f"name: {name}", f"description: {json.dumps(description, ensure_ascii=False)}"]
    for key in ("model", "effort", "tools", "permissionMode"):
        if key in f:
            fm.append(f"{key}: {f[key]}")
    fm.append("---")
    return "\n".join(fm) + "\n\n" + body.strip() + "\n"


def skill_to_claude(name, text):
    text = paths_to_claude(text)
    if name == "comando-e-delegacao":
        text = sub_once(
            text,
            r"Delegação adaptativa:.*?compatível quando a autorização de contexto puder ser preservada; senão bloqueie e informe\. Na retomada.*?não suposição\.",
            SKILL_DELEGATION_CLAUDE,
            "skill comando-e-delegacao",
        )
    for term in ("fork_turns", "spawn_agent", "MultiAgent", "agent_type", "task_name"):
        if re.search(r"(?<![A-Za-z_])" + term, text):
            raise SystemExit(f"ERRO: termo do Codex ainda presente na skill {name}: {term}")
    return text


CLAUDE_SECTION = """
## Execução no Claude Code
- Iniciar a sessão com `claude --agent marshal`. O `marshal` é a thread principal; Intel, Scout, Hive e Audit são seus subagentes diretos.
- Perfis: `.claude/agents/` ({n_perfis}, gerados a partir dos perfis do Codex). Skills: `.claude/skills/` (geradas a partir das skills compartilhadas). Regenere com `python3 tools/gerar-claude.py`.
- Delegação: ferramenta `Agent` com `subagent_type` igual ao nome exato do perfil. Perfis sem subordinados não dispõem da ferramenta `Agent`. Modelo, esforço e ferramentas de cada perfil vêm de `tools/cabecalho-claude.json`. A hierarquia de coordenação é aplicada por estas instruções; o bloqueio técnico de delegação existe apenas para os perfis folha.
- Contexto isolado: `.claude/settings.json` define `CLAUDE_CODE_FORK_SUBAGENT=0`, que desativa o modo fork do Claude Code (ligado por padrão nas versões recentes). Sem isso, o Claude poderia delegar por fork, herdando todo o histórico, e não aguardaria o retorno dos subagentes.
- Com `--agent marshal`, o prompt do perfil substitui o prompt padrão do Claude Code; o `CLAUDE.md` continua sendo carregado.
- Registro de eventos: hooks em `.claude/settings.json` gravam metadados em `.claude/hook-events/`. Não concedem permissões, não são sandbox nem prova de sucesso.
- O Claude Code aplica um limite de profundidade de subagentes aninhados (padrão documentado: três camadas abaixo da conversa principal); com `--agent marshal` a cadeia Marshal → Intel → especialista cabe nesse limite.
"""


def build_claude_md(src, n_perfis):
    text = paths_to_claude(src)
    text, n = re.subn(r"`\.codex/agents/` \((\d+)\)", lambda m: f"`.claude/agents/` ({m.group(1)})", text)
    if n != 1:
        raise SystemExit("ERRO: contagem de perfis não encontrada no AGENTS.md")
    text = sub_once(
        text,
        r"A thread principal recebe a demanda.*?relate o impedimento\.",
        AGENTS_ENTRY_CLAUDE,
        "AGENTS.md/entrada",
    )
    text = sub_once(
        text,
        r"Selecione explicitamente `fork_turns`.*?registro de delegação aplicável\.",
        AGENTS_DELEGATION_CLAUDE,
        "AGENTS.md/delegação",
    )
    for term in ("fork_turns", "spawn_agent", "MultiAgent", ".codex/"):
        if term in text:
            raise SystemExit(f"ERRO: termo do Codex ainda presente no CLAUDE.md: {term}")
    return GENERATED_NOTE + "\n" + text.rstrip() + "\n" + CLAUDE_SECTION.replace("{n_perfis}", str(n_perfis))


# ---------------------------------------------------------------- geração

def generate():
    out = {}  # caminho relativo -> conteúdo
    names = []
    cfg = load_header_cfg()
    for f in sorted(SRC_AGENTS.glob("*.toml")):
        data = tomllib.loads(f.read_text(encoding="utf-8"))
        for key in ("name", "description", "developer_instructions"):
            if key not in data:
                raise SystemExit(f"ERRO: {f.name} sem o campo {key}")
        for key in CODEX_MODEL_FIELDS:
            if key not in data:
                raise SystemExit(f"ERRO: {f.name} sem o campo {key} (modelo e esforço do Codex são obrigatórios)")
        if data["model_reasoning_effort"] not in CODEX_EFFORTS:
            raise SystemExit(f"ERRO: {f.name} tem model_reasoning_effort inválido: {data['model_reasoning_effort']!r} (aceitos: {', '.join(CODEX_EFFORTS)})")
        if not isinstance(data["model"], str) or not data["model"].strip():
            raise SystemExit(f"ERRO: {f.name} tem model vazio ou inválido")
        extra = set(data) - {"name", "description", "developer_instructions", *CODEX_MODEL_FIELDS}
        if extra:
            raise SystemExit(f"ERRO: {f.name} tem campos sem equivalente mapeado: {sorted(extra)}")
        name = data["name"]
        names.append(name)
        body = agent_body_to_claude(name, data["developer_instructions"])
        out[f".claude/agents/{name}.md"] = render_agent(name, data["description"], body, is_leaf(data["developer_instructions"]), cfg)
    extras = sorted(set(cfg["perfis"]) - set(names))
    if extras:
        raise SystemExit(f"ERRO: perfis em tools/cabecalho-claude.json sem arquivo no Codex: {extras}")
    for d in sorted(p for p in SRC_SKILLS.iterdir() if p.is_dir()):
        for f in sorted(d.rglob("*")):
            if not f.is_file():
                continue
            rel = f.relative_to(SRC_SKILLS)
            if f.suffix.lower() in (".md", ".txt", ".yaml", ".yml", ".json"):
                content = f.read_text(encoding="utf-8")
                if f.name == "SKILL.md":
                    content = skill_to_claude(d.name, content)
                else:
                    content = paths_to_claude(content)
                out[f".claude/skills/{rel.as_posix()}"] = content
            else:
                out[f".claude/skills/{rel.as_posix()}"] = f.read_bytes()
    out["CLAUDE.md"] = build_claude_md(SRC_AGENTS_MD.read_text(encoding="utf-8"), len(names))
    return out


def verificar_estrutura():
    """O bloco da árvore em AGENTS.md deve ser idêntico ao de STRUCTURE.md."""
    st = ROOT / "STRUCTURE.md"
    if not st.exists():
        return
    def bloco(texto, ancora):
        i = texto.find(ancora)
        m = re.search(r"```text\n(.*?)\n```", texto[i:], re.S) if i >= 0 else None
        return m.group(1) if m else None
    a = bloco(SRC_AGENTS_MD.read_text(encoding="utf-8"), "## Estrutura de pastas")
    b = bloco(st.read_text(encoding="utf-8"), "## Árvore")
    if a is None or b is None or a != b:
        sys.exit("ERRO: a árvore de AGENTS.md ('## Estrutura de pastas') difere da de STRUCTURE.md ('## Árvore').")


def main():
    check = "--check" in sys.argv[1:]
    verificar_estrutura()
    out = generate()
    if check:
        stale = []
        for rel, content in out.items():
            p = ROOT / rel
            cur = p.read_bytes() if p.exists() else None
            new = content if isinstance(content, bytes) else content.encode("utf-8")
            if cur != new:
                stale.append(rel)
        existing = {p.relative_to(ROOT).as_posix() for base in (OUT_AGENTS, OUT_SKILLS) for p in base.rglob("*") if p.is_file()} if OUT_AGENTS.exists() else set()
        extra = sorted(existing - set(out))
        if stale or extra:
            print("Desatualizado:", *stale, *("(sobra) " + e for e in extra), sep="\n  ")
            sys.exit(1)
        print(f"OK: {len(out)} arquivos em dia.")
        return
    for base in (OUT_AGENTS, OUT_SKILLS):
        if base.exists():
            shutil.rmtree(base)
    for rel, content in out.items():
        p = ROOT / rel
        p.parent.mkdir(parents=True, exist_ok=True)
        if isinstance(content, bytes):
            p.write_bytes(content)
        else:
            p.write_text(content, encoding="utf-8", newline="\n")
    print(f"Gerados {len(out)} arquivos: {sum(1 for k in out if k.startswith(".claude/agents/"))} perfis, skills e CLAUDE.md.")


if __name__ == "__main__":
    main()
