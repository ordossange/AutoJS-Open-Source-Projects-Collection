# RickAutoJS

[English](README.md) | **Português (Brasil)**

O RickAutoJS é um projeto que organiza 44 agentes de IA especializados para trabalhar em conjunto no desenvolvimento de software, seguindo práticas de engenharia como definição de escopo, planejamento, arquitetura, TDD, refatoração, segurança e auditoria independente.

A proposta é distribuir as responsabilidades entre agentes especializados, em vez de concentrar todo o desenvolvimento em um único assistente. O trabalho é conduzido por etapas, com critérios de aceitação definidos, decisões técnicas documentadas e aprovação do usuário nos pontos que exigem sua intervenção.

O projeto é compatível com **Codex** e **Claude Code** (app e CLI), utilizando a mesma base de agentes e skills.

## Para que serve

O RickAutoJS foi pensado para demandas que exigem planejamento, controle e rastreabilidade, como o desenvolvimento de funcionalidades, novos módulos, integrações ou refatorações que envolvam riscos.

O fluxo de trabalho segue algumas práticas de engenharia de software:

- **Definição de escopo:** requisitos e critérios de aceitação são estabelecidos antes do início da implementação.
- **TDD:** os testes são escritos antes do código e devem falhar pelo motivo esperado antes que a implementação seja iniciada.
- **Decisões arquiteturais:** decisões técnicas relevantes são registradas em ADRs, mantendo o histórico e a justificativa das escolhas realizadas.
- **Segurança:** a análise de segurança faz parte do processo de desenvolvimento, desde a modelagem de ameaças até a revisão de código e dos controles de acesso.
- **Auditoria independente:** os agentes responsáveis pela implementação não aprovam o próprio trabalho.
- **Gates de validação:** etapas dependentes não podem avançar enquanto houver gates pendentes, reprovados ou sem evidências suficientes.

Para ajustes simples ou correções pontuais, o uso convencional de um assistente de código costuma ser suficiente. Não há necessidade de mobilizar toda essa estrutura para uma alteração de poucas linhas.

## Como começar

Os agentes devem ser instalados no próprio projeto em que serão utilizados. Para isso, copie os arquivos e diretórios correspondentes à plataforma para a raiz do projeto.

| Plataforma | Arquivos e diretórios | Como iniciar |
|---|---|---|
| Codex | `AGENTS.md`, `STRUCTURE.md`, `.codex/` e `.agents/` | Abra o diretório no Codex e marque o projeto como confiável para permitir a execução dos hooks. |
| Claude Code | `CLAUDE.md`, `.claude/`, `AGENTS.md` e `STRUCTURE.md` | Execute `claude --agent marshal` na raiz do projeto. |

Caso o projeto já possua um arquivo `AGENTS.md` ou `CLAUDE.md`, incorpore as novas instruções ao conteúdo existente em vez de sobrescrevê-lo.

O `STRUCTURE.md` define em quais pastas os agentes gravam planos, requisitos, ADRs, especificações, pareceres e evidências, e qual agente é titular de cada artefato. Também reserva a pasta `.local/`, na raiz do projeto, para ambientes locais descartáveis, execuções de teste e arquivos temporários; ela consta no `.gitignore` e nunca é versionada. Se o projeto já tem uma convenção de pastas, ajuste o arquivo para refletir essa convenção; assim não é preciso informar os locais no prompt.

### Pré-requisitos

- Codex ou Claude Code instalado.
- Node.js para execução dos hooks de registro.
- Python 3.11 ou superior, necessário apenas para regenerar a configuração do Claude Code.

## Exemplo de uso

Ao iniciar uma sessão, descreva a demanda ao Marshal, agente responsável pela coordenação do trabalho.

Por exemplo:

> Quero implementar um cadastro de clientes no painel de administração, com e-mail único e listagem paginada.

A partir dessa solicitação, o fluxo previsto nas instruções dos agentes é o seguinte:

1. **Produto:** levantamento do escopo, elaboração das histórias, definição dos critérios de aceitação e identificação de ambiguidades e riscos. Questões que dependem de uma decisão do usuário são encaminhadas pelo Marshal.

2. **Arquitetura:** avaliação das necessidades técnicas da funcionalidade, registro das decisões relevantes em ADRs e verificação das premissas relacionadas a versões e compatibilidade. Havendo front-end, o design system (`tokens`) e as especificações de tela (`screen`) são definidos antes da implementação das interfaces.

3. **Planejamento:** elaboração do plano de execução, considerando dependências, riscos e agentes envolvidos. Nenhuma alteração deve ser iniciada antes da aprovação do plano pelo usuário.

4. **TDD — RED:** criação dos testes unitários, de API e de interface. Os testes devem falhar pelo motivo esperado, demonstrando que o comportamento solicitado ainda não foi implementado.

5. **TDD — GREEN e refatoração:** os especialistas de banco de dados, back-end e front-end implementam o código necessário para que os testes sejam aprovados. Em seguida, o código é refatorado sem alterar o comportamento validado.

6. **Validação:** execução dos gates de arquitetura, segurança e build, com registro das evidências que sustentam cada resultado.

7. **Auditoria e encerramento:** o Audit realiza uma revisão independente do trabalho. A documentação registra apenas o que foi efetivamente comprovado, e o encerramento é submetido à aprovação do usuário.

A participação dos agentes e a condução de cada etapa dependem do escopo, da complexidade e dos riscos envolvidos na missão.

## Quando a aprovação do usuário é necessária

O usuário mantém o controle sobre as decisões que podem afetar o projeto. Os agentes devem interromper o fluxo e solicitar aprovação nas seguintes situações:

- Aprovação do plano inicial de execução.
- Alterações relevantes no escopo.
- Operações críticas, sensíveis, destrutivas ou irreversíveis.
- Decisões arquiteturais relevantes.
- Alterações de permissões.
- Encerramento da funcionalidade.

## Stack de referência

Os perfis dos especialistas foram configurados para trabalhar com uma stack baseada em TypeScript:

| Camada | Tecnologia |
|---|---|
| Banco de dados | PostgreSQL |
| ORM | Drizzle ORM |
| Back-end | NestJS com Fastify |
| Front-end público | Next.js |
| Painel de administração | Vite + React |
| Portal do contratante | Vite + React |
| Monorepo | pnpm |
| Contratos de API | OpenAPI |

As versões de referência estão declaradas nos perfis disponíveis em `.codex/agents/`. Antes de utilizar uma versão, os agentes devem verificar sua publicação e compatibilidade com o projeto.

O uso dessa stack não é obrigatório. Para trabalhar com outras tecnologias, ajuste as seções correspondentes nos perfis dos especialistas, como `schema`, `orm`, `pulse`, `landing`, `admin`, `portal` e `forge`.

Os agentes devem utilizar apenas as tecnologias adotadas pelo projeto em que estão trabalhando.

## Os agentes

A estrutura é composta por 44 agentes, organizados hierarquicamente de acordo com suas responsabilidades.

<details>
<summary>Hierarquia dos 44 agentes</summary>

O Marshal é o ponto de entrada das demandas e coordena diretamente quatro agentes: Intel, Scout, Hive e Audit.

Cada especialista possui um único superior, responsável pela coordenação e delegação das atividades dentro da sua área de atuação.

| Comandante | Especialistas |
|---|---|
| Marshal | intel, scout, hive, audit |
| Intel — Planejamento e TDD RED | Produto: scope, criteria, discovery. ADRs: blueprint, bounded, threat. Testes RED: unit, probe, lens. Fronteiras arquiteturais e domínio: onion, slice, domain, repo. |
| Scout — Validação antecipada | Dados: schema, bridge, orm, dataarch. Interfaces: landing, admin, portal. Design de front-end: tokens, screen. Plataforma: forge, scale. |
| Hive — Execução paralela | Back-end: core, pulse, contract, mapper, adapter. Refatoração: style, clean, solid. Segurança: shield, sentry, guard, breach. Documentação: scribe, manual, guide. |

Nove agentes participam obrigatoriamente de todas as missões: Marshal, Intel, Scout, Hive, Scope, Criteria, Discovery, Audit e Shield.

Os outros 35 são acionados conforme o escopo, os riscos e as dependências identificadas durante o planejamento.

Alguns vínculos hierárquicos relacionados aos agentes `onion`, `domain`, `slice`, `repo`, `scope`, `criteria`, `discovery` e `forge` ainda estão sujeitos à confirmação do usuário antes das delegações correspondentes, conforme indicado nos respectivos perfis.

</details>

<details>
<summary>Skills disponíveis</summary>

O projeto possui 18 skills que definem procedimentos de trabalho utilizados pelos agentes. Elas são carregadas sob demanda, conforme a atividade executada.

- `comando-e-delegacao`
- `contexto-missao`
- `gates-e-evidencias`
- `debate-e-escalonamento`
- `retomada-e-concorrencia`
- `produto-bdd`
- `arquitetura-adr`
- `tdd-red-green`
- `contratos-implementacao`
- `refatoracao`
- `fronteiras-arquiteturais`
- `validacao-stack`
- `seguranca-design`
- `seguranca-estatica`
- `seguranca-iam`
- `seguranca-dinamica`
- `auditoria-independente`
- `documentacao-tecnica`

As skills estão disponíveis em `.agents/skills/` para o Codex e em `.claude/skills/` para o Claude Code.

</details>

## Personalização e manutenção

### Arquivos de referência

Os arquivos do Codex são mantidos como fonte única de configuração do projeto:

- `AGENTS.md`
- `.codex/agents/*.toml`
- `.agents/skills/`

A configuração do Claude Code é gerada a partir desses arquivos. Para manter as duas plataformas sincronizadas, as alterações devem ser realizadas na configuração de origem.

Para gerar os arquivos do Claude Code:

```bash
python3 tools/gerar-claude.py
```

O comando gera o `CLAUDE.md` e o conteúdo dos diretórios `.claude/agents/` e `.claude/skills/`.

Para verificar se a configuração gerada está atualizada:

```bash
python3 tools/gerar-claude.py --check
```

### Modelos e níveis de esforço

Cada um dos 44 agentes tem modelo e nível de esforço nas duas plataformas:

| Grupo | Agentes | Claude Code | Codex CLI |
|---|---|---|---|
| Orquestração | marshal | Opus · medium | gpt-6.2-sol · medium |
| Auditoria | audit | Opus · medium | gpt-6.2-sol · medium |
| Coordenadores | intel, scout, hive | Sonnet · medium | gpt-6.1-terra · medium |
| Gates (6) | shield, sentry, guard, breach, onion, slice | Haiku · low | gpt-6-luna · low |
| Especificação (7) | scope, criteria, discovery, scribe, manual, guide, screen | Haiku · medium | gpt-6-luna · medium |
| ADRs (5) | blueprint, dataarch, bounded, scale, threat | Sonnet · medium | gpt-6.1-terra · medium |
| Testes RED (3) | unit, probe, lens | Haiku · medium | gpt-6-luna · medium |
| Design system | tokens | Haiku · low | gpt-6-luna · low |
| Executores do núcleo (4) | core, domain, contract, pulse | Sonnet · medium | gpt-6.1-terra · medium |
| Executores de base (13) | schema, bridge, orm, landing, admin, portal, style, forge, clean, solid, repo, mapper, adapter | Haiku · medium | gpt-6-luna · medium |

No total: o Claude Code usa 2 agentes em Opus, 12 em Sonnet e 30 em Haiku; o Codex usa 2 em Sol, 12 em Terra e 30 em Luna.

Onde alterar:

- **Claude Code:** `tools/cabecalho-claude.json`, depois execute `python3 tools/gerar-claude.py`.
- **Codex:** os campos `model` e `model_reasoning_effort` de cada `.codex/agents/*.toml`. O gerador exige os dois campos em todos os perfis e valida o nível de esforço.

Observações:

- Os nomes dos modelos são os listados na documentação atual do Codex; confirme a disponibilidade no seu plano com `/model`.
- No Codex, subagentes que omitem esses campos herdam o modelo da sessão pai. Relatos da comunidade indicam que a herança pode ocorrer mesmo com os campos definidos, e isso não foi verificado aqui. Inicie a CLI com `codex -m gpt-6.2-sol` para que o comportamento de reserva coincida com a orquestração.
- No Claude Code, `haiku` resolve para o Haiku 5.5 apenas na API da Anthropic; em outros provedores resolve para o Haiku 4.5, que não suporta níveis de esforço.
- Usar `low` ou `medium` em gates e auditoria é uma decisão de consumo de cota; a documentação do Codex recomenda `high` para agentes de revisão e segurança.

Os detalhes sobre a adaptação entre o Codex e o Claude Code estão documentados em [HIBRIDO.md](HIBRIDO.md).

## Limitações e considerações de segurança

O RickAutoJS organiza o trabalho dos agentes por meio de instruções, procedimentos, logs e hooks. Essa estrutura não deve ser confundida com um mecanismo de isolamento ou de controle de segurança do ambiente de execução.

- O RickAutoJS não é um sandbox. As instruções, os logs e os hooks não substituem mecanismos de isolamento nem de autenticação das aprovações.
- Os hooks registram apenas metadados dos eventos no diretório `hook-events/`, que é ignorado pelo Git.
- Credenciais, tokens e outros segredos não devem ser armazenados nos perfis dos agentes, nas skills ou nos registros.
- O projeto foi desenvolvido originalmente para o Codex e posteriormente adaptado para o Claude Code, seguindo a documentação oficial da plataforma.
- A hierarquia entre os agentes comandantes é estabelecida por instruções. O bloqueio técnico de delegação está disponível apenas para os agentes que não possuem subordinados.

## Agentes e subordinação

| Nº | Agente | Responsabilidade | Responde a | Participação |
|---|---|---|---|---|
| 01 | schema | Modelar DDL e migrações SQL | Scout | Condicional |
| 02 | bridge | Gerenciar conexão e pool do banco | Scout | Condicional |
| 03 | orm | Mapear schemas e consultas no ORM | Scout | Condicional |
| 04 | core | Implementar casos de uso da camada Application | Hive | Condicional |
| 05 | pulse | Conectar rotas HTTP à aplicação | Hive | Condicional |
| 06 | contract | Gerar e manter schemas OpenAPI/Swagger | Hive | Condicional |
| 07 | landing | Construir a interface pública (Landing) | Scout | Condicional |
| 08 | admin | Construir a interface de administração do SaaS | Scout | Condicional |
| 09 | portal | Construir a interface do contratante (Portal) | Scout | Condicional |
| 10 | style | Aplicar a estilização das interfaces | Hive | Condicional |
| 11 | forge | Gerenciar workspaces, build e tipagem da CLI | Scout (vínculo a confirmar) | Condicional |
| 12 | unit | Criar testes unitários RED | Intel | Condicional |
| 13 | probe | Criar testes de API HTTP RED | Intel | Condicional |
| 14 | lens | Criar testes E2E e visuais RED | Intel | Condicional |
| 15 | clean | Aplicar Clean Code | Hive | Condicional |
| 16 | solid | Aplicar os princípios SOLID | Hive | Condicional |
| 17 | onion | Governar as fronteiras da Clean Architecture (gate de back-end) | Intel (vínculo a confirmar) | Condicional |
| 18 | domain | Implementar o núcleo de domínio (DDD) | Intel (vínculo a confirmar) | Condicional |
| 19 | slice | Estruturar e fiscalizar o Feature-Sliced Design (gate de front-end) | Intel (vínculo a confirmar) | Condicional |
| 20 | repo | Implementar contratos do Repository Pattern | Intel (vínculo a confirmar) | Condicional |
| 21 | mapper | Implementar DTOs e mappers de API | Hive | Condicional |
| 22 | adapter | Implementar o adaptador de API no front-end | Hive | Condicional |
| 23 | audit | Auditar de forma independente a conformidade final | Marshal | **Obrigatório** |
| 24 | shield | Revisar segurança de design, segredos e dependências | Hive | **Obrigatório** |
| 25 | sentry | Realizar análise estática de segurança (AppSec) | Hive | Condicional |
| 26 | guard | Auditar autenticação, autorização e controle de acesso | Hive | Condicional |
| 27 | breach | Executar testes dinâmicos de segurança controlados | Hive | Condicional |
| 28 | scribe | Manter READMEs, changelog e a visão geral e técnica do sistema | Hive | Condicional |
| 29 | manual | Escrever guias de integração e referência de API | Hive | Condicional |
| 30 | guide | Escrever instalação e onboarding de desenvolvedores | Hive | Condicional |
| 31 | marshal | Orquestrar o ciclo ponta a ponta e o gate humano | Usuário | **Obrigatório** |
| 32 | intel | Coordenar planejamento, riscos técnicos e TDD RED | Marshal | **Obrigatório** |
| 33 | scout | Coordenar a validação antecipada de premissas técnicas | Marshal | **Obrigatório** |
| 34 | hive | Coordenar a execução paralela segura e a sincronização | Marshal | **Obrigatório** |
| 35 | blueprint | Definir fronteiras sistêmicas e contratos em ADR | Intel | Condicional |
| 36 | dataarch | Definir a arquitetura de dados em ADR | Scout | Condicional |
| 37 | bounded | Definir contextos delimitados e linguagem DDD em ADR | Intel | Condicional |
| 38 | scale | Definir metas não funcionais e trade-offs de plataforma em ADR | Scout | Condicional |
| 39 | threat | Modelar ameaças (STRIDE) e controles por padrão em ADR | Intel | Condicional |
| 40 | scope | Decompor o briefing e manter o registro de escopo | Intel (vínculo a confirmar) | **Obrigatório** |
| 41 | criteria | Definir critérios de aceitação verificáveis | Intel (vínculo a confirmar) | **Obrigatório** |
| 42 | discovery | Identificar premissas, riscos de negócio e dúvidas | Intel (vínculo a confirmar) | **Obrigatório** |
| 43 | tokens | Definir tokens de design e componentes compartilhados do design system | Scout | Condicional |
| 44 | screen | Especificar as telas das interfaces a partir das histórias aprovadas e do design system | Scout | Condicional |

## Fluxograma da hierarquia

Os nove agentes obrigatórios aparecem em amarelo. Cada comandante tem seu próprio diagrama, com os especialistas agrupados por área.

### Visão geral

```mermaid
flowchart TD
    U(["Usuário<br/>autoridade final"]) --> M["Marshal<br/>orquestração e gate humano"]
    M --> I["Intel<br/>planejamento e TDD RED"]
    M --> S["Scout<br/>validação de premissas"]
    M --> H["Hive<br/>execução paralela"]
    M --> A["Audit<br/>auditoria independente"]

    classDef obrig fill:#fde68a,stroke:#b45309,color:#000
    class M,I,S,H,A obrig
```

### Intel e seus especialistas

```mermaid
flowchart TD
    I["Intel<br/>planejamento e TDD RED"]

    subgraph g_prod["Produto"]
        direction TB
        x_scope["scope: escopo"] ~~~ x_criteria["criteria: critérios"] ~~~ x_discovery["discovery: premissas e riscos"]
    end

    subgraph g_adr["ADRs"]
        direction TB
        x_blueprint["blueprint: ADR sistêmico"] ~~~ x_bounded["bounded: ADR DDD"] ~~~ x_threat["threat: ADR ameaças"]
    end

    subgraph g_red["Testes RED"]
        direction TB
        x_unit["unit: testes unitários RED"] ~~~ x_probe["probe: testes de API RED"] ~~~ x_lens["lens: testes E2E RED"]
    end

    subgraph g_fron["Fronteiras e domínio"]
        direction TB
        x_onion["onion: Clean Architecture"] ~~~ x_slice["slice: Feature-Sliced Design"] ~~~ x_domain["domain: núcleo de domínio"] ~~~ x_repo["repo: Repository Pattern"]
    end

    I --> g_prod & g_adr & g_red & g_fron

    classDef obrig fill:#fde68a,stroke:#b45309,color:#000
    class I,x_scope,x_criteria,x_discovery obrig
```

### Scout e seus especialistas

```mermaid
flowchart TD
    S["Scout<br/>validação de premissas"]

    subgraph g_dados["Dados"]
        direction TB
        x_schema["schema: DDL e migrações"] ~~~ x_bridge["bridge: conexão e pool"] ~~~ x_orm["orm: ORM"] ~~~ x_dataarch["dataarch: ADR de dados"]
    end

    subgraph g_ui["Interfaces"]
        direction TB
        x_landing["landing: interface pública"] ~~~ x_admin["admin: administração"] ~~~ x_portal["portal: contratante"]
    end

    subgraph g_dsg["Design de front-end"]
        direction TB
        x_tokens["tokens: design system"] ~~~ x_screen["screen: especificação de telas"]
    end

    subgraph g_plat["Plataforma"]
        direction TB
        x_forge["forge: workspaces e build"] ~~~ x_scale["scale: ADR de plataforma"]
    end

    S --> g_dados & g_ui & g_dsg & g_plat

    classDef obrig fill:#fde68a,stroke:#b45309,color:#000
    class S obrig
```

### Hive e seus especialistas

```mermaid
flowchart TD
    H["Hive<br/>execução paralela"]

    subgraph g_back["Back-end"]
        direction TB
        x_core["core: casos de uso"] ~~~ x_pulse["pulse: rotas HTTP"] ~~~ x_contract["contract: OpenAPI"] ~~~ x_mapper["mapper: DTOs"] ~~~ x_adapter["adapter: adaptador de front-end"]
    end

    subgraph g_refa["Refatoração"]
        direction TB
        x_style["style: estilização"] ~~~ x_clean["clean: Clean Code"] ~~~ x_solid["solid: SOLID"]
    end

    subgraph g_seg["Segurança"]
        direction TB
        x_shield["shield: segurança de design"] ~~~ x_sentry["sentry: análise estática"] ~~~ x_guard["guard: IAM e acesso"] ~~~ x_breach["breach: testes dinâmicos"]
    end

    subgraph g_doc["Documentação"]
        direction TB
        x_scribe["scribe: README, changelog e visão do sistema"] ~~~ x_manual["manual: referência de API"] ~~~ x_guide["guide: onboarding"]
    end

    H --> g_back & g_refa & g_seg & g_doc

    classDef obrig fill:#fde68a,stroke:#b45309,color:#000
    class H,x_shield obrig
```

## Fluxograma da missão

As etapas em amarelo exigem aprovação humana.

```mermaid
flowchart LR
    P1["1. Produto<br/>escopo, critérios e dúvidas"] --> P2["2. Arquitetura e design<br/>ADRs, premissas e, no front-end, design system e telas"]
    P2 --> P3{{"3. Plano<br/>aprovação humana"}}
    P3 --> P4["4. RED<br/>testes falhando pelo motivo certo"]
    P4 --> P5["5. GREEN<br/>implementação mínima"]
    P5 --> P6["6. REFACTOR<br/>sem mudar o comportamento"]
    P6 --> P7["7. Gates<br/>fronteiras, segurança e build"]
    P7 --> P8["8. Auditoria e documentação"]
    P8 --> P9{{"9. Fechamento<br/>aprovação humana"}}

    classDef humano fill:#fde68a,stroke:#b45309,color:#000
    class P3,P9 humano
```

## Contribuindo

Contribuições por meio de issues e pull requests são bem-vindas.

Ao modificar perfis de agentes ou skills, realize as alterações nos arquivos de origem do Codex e execute o gerador da configuração do Claude Code antes de enviar o pull request.

## Licença

Este projeto é distribuído sob a [Apache License 2.0](LICENSE).