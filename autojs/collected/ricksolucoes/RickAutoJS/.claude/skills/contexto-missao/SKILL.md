---
name: contexto-missao
description: "Recuperar e validar contexto, versões, evidências e autorizações de uma missão."
---

# contexto-missao

Aplicável a: todos os perfis, quando o procedimento for pertinente à sua responsabilidade. A skill não altera autoridade, responsabilidade nem permissões.

## Entradas
Confirme missão, escopo, autorização, artefatos e critérios; leia integralmente fontes pertinentes ainda necessárias. Reutilize conteúdo completo, vigente e verificável, sem dispensar validação independente, evidência ou revalidação exigida.

## Procedimento
Para handoffs em qualquer modalidade, identifique explicitamente quais dados são necessários à tarefa e quais fontes o destinatário pode consultar. Preserve o conteúdo indispensável da demanda, restrições, decisões humanas, divergências, versões, dependências e evidências; distinga dado aprovado de hipótese e indique lacunas. Verifique acessibilidade/autorização das referências, sem tratar caminhos ou identificadores como concessão de acesso. Não dependa de mensagens anteriores não transferidas. Na retomada, confira alterações e envie apenas o delta pertinente, preservando a rastreabilidade.
Identifique a raiz do projeto, missão, responsável e instruções aplicáveis a partir do contexto confiável já disponível; consulte o ambiente apenas se necessário. Leia requisitos, ADRs, plano e registros reais pertinentes ainda necessários; verifique versão (commit/diff ou hash quando aplicável), atualização e autorização. Tarefa autossuficiente que não depende de artefatos, execução ou estado persistido não requer inspeção de repositório, terminal ou inventário; não dispense registros/evidências obrigatórios de uma missão real. Se não houver plano e a missão precisar de planejamento, Intel o elabora em docs/planos/PLANS.md (ou no plano já mantido pelo projeto); Marshal coordena sua aprovação antes da execução. Não invente estado anterior. Registre no plano apenas dados reais: missão e escopo, agentes acionados, tarefas, dependências, reservas de escrita, limites autorizados, SPECs/ADRs aplicáveis, debates, gates, evidências, aprovações, bloqueios e próximo passo. Preserve histórico de alterações e identidade da fonte da autorização. Na retomada, reconcilie o plano com o repositório e as evidências; sessão/hook não substituem estado da missão. Não presuma sincronização de worktrees ou de projetos distintos.

## Retorno
Registre no plano e artefatos reais: responsável, resultado, versões, evidências, testes feitos/não feitos, bloqueios e handoffs. Sem segredos. Falta de requisito crítico, autorização ou evidência: declare impedimento e escalone ao superior. Não invente aprovações, registros ou dependências de arquivos inexistentes.
