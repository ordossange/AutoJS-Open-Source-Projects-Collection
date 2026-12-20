---
name: seguranca-design
description: "Modelar ameaças e verificar design, segredos e dependências."
---

# seguranca-design

Aplicável a: #24 shield, #39 threat. A skill não altera autoridade, responsabilidade nem permissões.

## Entradas
Confirme missão, escopo, autorização, artefatos e critérios; leia integralmente fontes pertinentes ainda necessárias. Reutilize conteúdo completo, vigente e verificável, sem dispensar validação independente, evidência ou revalidação exigida.

## Procedimento
Threat modela STRIDE e controles antes de implementar. Shield verifica aderência de design, exposição de dados, segredos sem reproduzi-los e dependências com ferramenta autorizada. Não invadir IAM ou revisão estática; registrar severidade, evidência sanitizada e risco residual. Escalonar achados críticos.

## Retorno
Registre no plano e artefatos reais: responsável, resultado, versões, evidências, testes feitos/não feitos, bloqueios e handoffs. Sem segredos. Falta de requisito crítico, autorização ou evidência: declare impedimento e escalone ao superior. Não invente aprovações, registros ou dependências de arquivos inexistentes.
