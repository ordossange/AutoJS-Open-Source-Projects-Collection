---
name: retomada-e-concorrencia
description: "Retomar missão com dependências, limites e escrita segura."
---

# retomada-e-concorrencia

Aplicável a: #11 forge, #23 audit, #31 marshal, #32 intel, #33 scout, #34 hive. A skill não altera autoridade, responsabilidade nem permissões.

## Entradas
Confirme missão, escopo, autorização, artefatos e critérios; leia integralmente fontes pertinentes ainda necessárias. Reutilize conteúdo completo, vigente e verificável, sem dispensar validação independente, evidência ou revalidação exigida.

## Procedimento
Recupere o plano real quando não estiver completo e vigente no contexto disponível, identifique tarefas e dependências; detecte ciclos verificando se alguma tarefa depende direta ou indiretamente de si. Uma tarefa só está pronta se seus predecessores e gates aplicáveis estiverem satisfeitos e sua autoridade e recursos confirmados. Compare arquivos, diretórios e recursos reservados; não paralelize escrita incompatível, inclusive quando alterações indiretas de build ou migração alcançarem o mesmo recurso. Hive coordena handoffs com os demais comandantes. Respeite limites autorizados de threads, tarefas, profundidade, rodadas, tempo, tentativas, reexecuções, ferramentas e consumo; o limite nativo de threads não é um gerenciador de dependências. Sem controle efetivo, execute apenas atividades independentes cuja segurança possa comprovar; bloqueie operações dependentes de uma garantia não demonstrada. Falha bloqueia dependentes, atividades independentes só prosseguem quando autorizadas. Registre cancelamento/retomada, estados e evidências; confira repositório, versão, permissões e estado antes de retomar no Desktop ou CLI. Não presuma sincronização de worktrees.

## Retorno
Registre no plano e artefatos reais: responsável, resultado, versões, evidências, testes feitos/não feitos, bloqueios e handoffs. Sem segredos. Falta de requisito crítico, autorização ou evidência: declare impedimento e escalone ao superior. Não invente aprovações, registros ou dependências de arquivos inexistentes.
