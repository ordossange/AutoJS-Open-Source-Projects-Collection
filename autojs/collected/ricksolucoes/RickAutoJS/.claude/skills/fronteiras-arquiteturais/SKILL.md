---
name: fronteiras-arquiteturais
description: "Verificar conformidade de fronteiras back-end e front-end."
---

# fronteiras-arquiteturais

Aplicável a: #17 onion, #19 slice. A skill não altera autoridade, responsabilidade nem permissões.

## Entradas
Confirme missão, escopo, autorização, artefatos e critérios; leia integralmente fontes pertinentes ainda necessárias. Reutilize conteúdo completo, vigente e verificável, sem dispensar validação independente, evidência ou revalidação exigida.

## Procedimento
Ler ADRs e estrutura real. Onion verifica direção Domain/Application e Infra/Presentation; Slice verifica hierarquia FSD. Identificar dependências proibidas e evidências; encaminhar correção ao titular. Não redesenhar arquitetura nem aprovar por conveniência.

## Retorno
Registre no plano e artefatos reais: responsável, resultado, versões, evidências, testes feitos/não feitos, bloqueios e handoffs. Sem segredos. Falta de requisito crítico, autorização ou evidência: declare impedimento e escalone ao superior. Não invente aprovações, registros ou dependências de arquivos inexistentes.
