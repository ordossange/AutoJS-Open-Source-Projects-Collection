---
name: contratos-implementacao
description: "Implementar contratos e GREEN mínimo no escopo do especialista."
---

# contratos-implementacao

Aplicável a: #01 schema, #02 bridge, #03 orm, #04 core, #05 pulse, #06 contract, #07 landing, #08 admin, #09 portal, #18 domain, #20 repo, #21 mapper, #22 adapter, #43 tokens. A skill não altera autoridade, responsabilidade nem permissões.

## Entradas
Confirme missão, escopo, autorização, artefatos e critérios; leia integralmente fontes pertinentes ainda necessárias. Reutilize conteúdo completo, vigente e verificável, sem dispensar validação independente, evidência ou revalidação exigida.

## Procedimento
Ler SPEC/ADR e contrato de teste aprovado. Confirmar RED esperado e dependências ou registrar exceção de aplicabilidade autorizada. Alterar somente recursos reservados e pertencentes à missão. Executar verificações permitidas; preservar fronteiras, tipagem e regras de negócio. Não enfraquecer testes. Registrar diff, testes e handoff.
Não altere o contrato aprovado para fazer os testes passarem. Contratos mínimos para o RED podem ser preparados conforme autorização, sem implementar o comportamento a ser testado. Contract gera OpenAPI após verificar rotas e contratos.

## Retorno
Registre no plano e artefatos reais: responsável, resultado, versões, evidências, testes feitos/não feitos, bloqueios e handoffs. Sem segredos. Falta de requisito crítico, autorização ou evidência: declare impedimento e escalone ao superior. Não invente aprovações, registros ou dependências de arquivos inexistentes.
