# Estrutura de pastas e documentos

Define **onde os agentes gravam** planos, requisitos, ADRs, especificações, pareceres e documentação no projeto que usa o RickAutoJS. Não é preciso informar esses locais no prompt.

## Como funciona

- A estrutura abaixo também está no `AGENTS.md` (Codex) e no `CLAUDE.md` (Claude Code, gerado a partir do `AGENTS.md`). Os agentes a recebem na entrada, nas duas plataformas.
- Se o projeto já tem uma convenção própria de pastas, ela prevalece. Para adotá-la, altere a árvore abaixo e o bloco igual no `AGENTS.md`; depois rode `python3 tools/gerar-claude.py`. Locais citados também em perfis e skills (`docs/planos/PLANS.md` na skill `contexto-missao`; README, CHANGELOG e visões geral e técnica no perfil `scribe`) devem ser alterados lá. O comando `--check` acusa se os dois blocos divergirem.
- Crie uma pasta somente quando houver um artefato real para gravar. Não crie pastas vazias, arquivos de espaço reservado nem documentos em branco.
- Só o agente titular altera o artefato; os demais pedem a correção a ele, por meio do superior responsável.
- Nunca grave segredos, credenciais ou dados sensíveis.
- `.local/` (na raiz) é exclusiva de ambientes locais, execuções de teste, temporários e recursos não versionáveis. Está no `.gitignore` como `/.local/`; nada que o projeto precise manter vai para lá. O agente que a utiliza confirma, no ambiente em que atua, que a pasta está ignorada e que nada dela está rastreado (`git check-ignore -v .local/` e `git ls-files .local`) e, havendo conteúdo rastreado, informa o superior em vez de removê-lo por conta própria.

## Árvore

```text
README.md                   Scribe
docs/
├── planos/                 PLANS.md: plano, estado, handoffs, delegações, debates, gates, evidências e aprovações (Intel, Hive, Marshal)
├── CHANGELOG.md            Scribe
├── visao-geral.md          funcionamento do sistema (Scribe)
├── requisitos/             escopo, histórias, critérios e descoberta (Scope, Criteria, Discovery)
├── arquitetura/
│   ├── adr/                ADRs (Blueprint, Dataarch, Bounded, Scale, Threat)
│   └── *.md                glossário e mapa de contextos (Bounded), modelo de ameaças (Threat), mapa FSD (Slice), visao-tecnica.md (Scribe)
├── design/                 tokens.md (Tokens) e telas/ (Screen)
├── api/                    openapi.yaml (Contract) e guia-integracao.md (Manual)
├── guias/                  instalacao.md (Guide)
└── pareceres/              um arquivo por parecer (Audit, Shield, Sentry, Guard, Breach, Onion, Slice)
source/                     código; fronteiras por ADR do Blueprint e workspaces do Forge
├── apps/                   landing, admin, portal e api
└── packages/               db
.local/                     ambientes locais, testes, temporários e recursos não versionáveis; ignorada pelo Git (/.local/ no .gitignore)
```

## Quem grava o quê

| Artefato | Local | Agente titular |
|---|---|---|
| Plano, estado da execução, handoffs, delegações, debates, gates, evidências, aprovações e bloqueios | `docs/planos/PLANS.md` | Intel (plano), Hive (execução), Marshal (aprovações) |
| Escopo, épicos e histórias | `docs/requisitos/` | Scope |
| Critérios de aceitação BDD | `docs/requisitos/` | Criteria |
| Premissas, riscos de negócio e dúvidas | `docs/requisitos/` | Discovery |
| ADRs de fronteiras e contratos | `docs/arquitetura/adr/` | Blueprint |
| ADR de dados e migração | `docs/arquitetura/adr/` | Dataarch |
| ADR de integração; glossário e mapa de contextos | `docs/arquitetura/adr/` e `docs/arquitetura/` | Bounded |
| Matriz NFR/custo e ADR de plataforma | `docs/arquitetura/adr/` | Scale |
| ADR de segurança; modelo de ameaças | `docs/arquitetura/adr/` e `docs/arquitetura/` | Threat |
| Mapa FSD | `docs/arquitetura/` | Slice |
| Visão geral do sistema (funcionamento) | `docs/visao-geral.md` | Scribe |
| Visão técnica (arquitetura atual) | `docs/arquitetura/visao-tecnica.md` | Scribe |
| Tokens de design: documentação de uso | `docs/design/tokens.md` | Tokens |
| Especificações de tela | `docs/design/telas/` | Screen |
| Especificação OpenAPI | `docs/api/openapi.yaml` | Contract |
| Guia de integração e referência da API | `docs/api/guia-integracao.md` | Manual |
| Guia de instalação e onboarding | `docs/guias/instalacao.md` | Guide |
| README raiz, READMEs de `source/apps/*` e `source/packages/*`, CHANGELOG | `README.md`, `source/apps/*`, `source/packages/*`, `docs/CHANGELOG.md` | Scribe |
| Pareceres de auditoria, segurança e fronteiras | `docs/pareceres/` | Audit, Shield, Sentry, Guard, Breach, Onion, Slice |
| Código, testes, migrações e configuração | `source/` | Agentes de implementação e de teste |
| Ambientes locais, execuções de teste, temporários e recursos não versionáveis | `.local/` | Qualquer agente autorizado, só para esse fim |

## Nomenclatura

- **ADR:** `NNNN-titulo-curto.md`, numeração sequencial de quatro dígitos.
- **Parecer:** `AAAA-MM-DD-agente-assunto.md`. Uma reavaliação cria um novo arquivo e não apaga o parecer anterior.
- **Superfícies:** `landing`, `admin` e `portal`.

## Código-fonte

A disposição de `source/apps/` e `source/packages/` é uma referência. As fronteiras de módulos e workspaces são decididas pelo Blueprint, por ADR, e os workspaces são configurados pelo Forge. Se o ADR divergir deste arquivo, o ADR prevalece e este arquivo deve ser atualizado.

- **Front-end (`source/apps/landing`, `source/apps/admin`, `source/apps/portal`):** Feature-Sliced Design, na ordem `app → pages → widgets → features → entities → shared`. Tokens e componentes compartilhados ficam em `shared`; o adaptador de API fica em `shared/api`.
- **Back-end (`source/apps/api`):** Clean Architecture, com Domain e Application isolados de Infra e Presentation.
- **Banco de dados (`source/packages/db`):** schema, migrações e acesso a dados.
- **Testes:** junto ao código de cada workspace.
