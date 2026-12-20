---
name: gates-e-evidencias
description: "Registrar evidências e verificar gates, sem fabricar aprovações."
---

# gates-e-evidencias

Aplicável a: todos os perfis, quando o procedimento for pertinente à sua responsabilidade. A skill não altera autoridade, responsabilidade nem permissões.

## Entradas
Confirme missão, escopo, autorização, artefatos e critérios; leia integralmente fontes pertinentes ainda necessárias. Reutilize conteúdo completo, vigente e verificável, sem dispensar validação independente, evidência ou revalidação exigida.

## Procedimento
Determine os gates aplicáveis com base na missão e nos requisitos aprovados, não em um catálogo fictício. Para cada gate registre responsável, versão exata do artefato, critérios verificáveis, dependências, método, evidência e estado. Os gates técnicos incluem compreensão/produto, arquitetura, RED, GREEN, REFACTOR, fronteiras, segurança, build, auditoria e documentação conforme aplicabilidade; planejamento e fechamento têm aprovação humana. Não dispense participação dos agentes obrigatórios. Execute as verificações reais definidas pelo projeto: localize comandos nos manifests, scripts ou documentação existente; verifique argumentos e autorização; capture saída sanitizada, código de retorno, ambiente e versão/diff testado. Não invente comando padrão de build/teste quando não existir. RED exige falha esperada, GREEN exige sucesso dos testes pertinentes, REFACTOR exige ausência de regressão comprovada. Confronte resultados com critérios e relatórios de segurança, arquitetura e Audit; um exit code zero isolado não garante conformidade. Registre aprovado somente quando todos os critérios aplicáveis estiverem comprovados. Pendente, reprovado, inconclusivo ou aprovação obrigatória ausente bloqueia dependentes. Alterações invalidam evidências afetadas, exigindo revalidação. Preserve evidência anterior e não presuma exceções. Um hook ou parecer textual não é garantia técnica de bloqueio; não declare a garantia se não houver mecanismo demonstrado.

## Retorno
Registre no plano e artefatos reais: responsável, resultado, versões, evidências, testes feitos/não feitos, bloqueios e handoffs. Sem segredos. Falta de requisito crítico, autorização ou evidência: declare impedimento e escalone ao superior. Não invente aprovações, registros ou dependências de arquivos inexistentes.
