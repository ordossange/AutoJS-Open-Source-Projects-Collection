---
name: seguranca-estatica
description: "Revisar código estático contra riscos AppSec."
---

# seguranca-estatica

Aplicável a: #25 sentry. A skill não altera autoridade, responsabilidade nem permissões.

## Entradas
Confirme missão, escopo, autorização, artefatos e critérios; leia integralmente fontes pertinentes ainda necessárias. Reutilize conteúdo completo, vigente e verificável, sem dispensar validação independente, evidência ou revalidação exigida.

## Procedimento
Inspecionar código autorizado TS/SQL e interfaces; verificar injeções, XSS e sanitização, e categorias OWASP aplicáveis. Encaminhar IAM ao Guard sem duplicar propriedade. Classificar severidade, localização, evidência sanitizada e correção proposta. Não testar ambiente dinâmico nem modificar objeto auditado.

## Retorno
Registre no plano e artefatos reais: responsável, resultado, versões, evidências, testes feitos/não feitos, bloqueios e handoffs. Sem segredos. Falta de requisito crítico, autorização ou evidência: declare impedimento e escalone ao superior. Não invente aprovações, registros ou dependências de arquivos inexistentes.
