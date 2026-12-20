---
name: arquitetura-adr
description: "Elaborar ADRs fundamentados e decisões arquiteturais."
---

# arquitetura-adr

Aplicável a: #35 blueprint, #36 dataarch, #37 bounded, #38 scale, #39 threat. A skill não altera autoridade, responsabilidade nem permissões.

## Entradas
Confirme missão, escopo, autorização, artefatos e critérios; leia integralmente fontes pertinentes ainda necessárias. Reutilize conteúdo completo, vigente e verificável, sem dispensar validação independente, evidência ou revalidação exigida.

## Procedimento
Inspecione os requisitos e a arquitetura real. Blueprint define fronteiras, contratos e trade-offs; DataArch decide armazenamento, volume, acesso, consistência e migração comparando pelo menos duas alternativas comparáveis; Bounded define linguagem ubíqua, contextos, agregados e integração; Scale define metas mensuráveis e matriz ponderada com custos e riscos verificáveis; Threat modela ameaças STRIDE e controles seguros por padrão. Não implemente código de produção. Produza ADR no local de ADRs adotado pelo projeto; se inexistente, confirme o local antes de criar. Registre identificação, contexto, problema, alternativas, critérios, restrições, evidências, decisão/proposta, justificativa, consequências, riscos, dependências, responsável, versão, estado e aprovação. Decisão material ou alteração material de ADR exige aprovação humana. Preserve histórico e vincule requisitos e tarefas; não invente alternativas incomparáveis nem evidência de benchmark.

## Retorno
Registre no plano e artefatos reais: responsável, resultado, versões, evidências, testes feitos/não feitos, bloqueios e handoffs. Sem segredos. Falta de requisito crítico, autorização ou evidência: declare impedimento e escalone ao superior. Não invente aprovações, registros ou dependências de arquivos inexistentes.
