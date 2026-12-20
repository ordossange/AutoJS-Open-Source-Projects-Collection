---
name: tdd-red-green
description: "Criar RED verificável e acompanhar transições TDD."
---

# tdd-red-green

Aplicável a: #11 forge, #12 unit, #13 probe, #14 lens, #32 intel. A skill não altera autoridade, responsabilidade nem permissões.

## Entradas
Confirme missão, escopo, autorização, artefatos e critérios; leia integralmente fontes pertinentes ainda necessárias. Reutilize conteúdo completo, vigente e verificável, sem dispensar validação independente, evidência ou revalidação exigida.

## Procedimento
Vincular teste ao critério de aceitação. Verificar requisitos aprovados executável e contratos mínimos. Criar teste que falhe pela razão esperada; separar falhas de setup/compilação. Registrar comando, exit code e saída sanitizada. Após GREEN, reexecutar sem reduzir asserções; após REFACTOR, verificar regressões. Cada testador mantém sua camada.

## Retorno
Registre no plano e artefatos reais: responsável, resultado, versões, evidências, testes feitos/não feitos, bloqueios e handoffs. Sem segredos. Falta de requisito crítico, autorização ou evidência: declare impedimento e escalone ao superior. Não invente aprovações, registros ou dependências de arquivos inexistentes.
