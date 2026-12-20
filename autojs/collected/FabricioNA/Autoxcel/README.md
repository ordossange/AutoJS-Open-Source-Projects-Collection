# Visualizador/Editor de Planilhas

Programa local para abrir, editar e salvar planilhas: `.xlsx .xlsm .xlsb .xls .ods .csv .tsv .txt`.

## Como usar

### Executável do Windows (sem navegador, sem localhost)

Dê dois cliques em um dos arquivos gerados na pasta `dist/` (não precisa de Node.js):

- `VisualizadorDePlanilhas-1.0.0-instalador.exe`: instala (atalho na área de trabalho e no menu Iniciar) e associa `.xlsx .xls .ods .csv .tsv` ao programa (duplo clique no arquivo ou "Abrir com").
- `VisualizadorDePlanilhas-1.0.0-portatil.exe`: roda direto, sem instalar.

Para gerar de novo: `npm install` e `npm run dist` (Node.js 22+). Para abrir a janela sem empacotar: dê dois cliques em `IniciarApp.bat` (ou `npm run app`).

O executável usa os diálogos nativos de abrir/salvar do Windows, aceita arquivo pela linha de comando (`"Visualizador de Planilhas.exe" arquivo.xlsx`) e pergunta antes de fechar com alterações não salvas.

### Versão no navegador

1. Instale o [Node.js](https://nodejs.org) (sem dependências adicionais).
2. Dê dois cliques em `Iniciar.bat` (ou `npm start`) — abre em http://localhost:5173 (use Chrome ou Edge).

### Usando

Clique em **Abrir** (ou arraste o arquivo para a janela), edite e use:
   - **Salvar** (Ctrl+S): sobrescreve o arquivo aberto.
   - **Salvar como…** (Ctrl+Shift+S): grava um novo arquivo (xlsx, xls, ods, csv, tsv).

## Recursos

Várias abas, edição (duplo clique ou F2 abre o conteúdo inteiro com o cursor no fim; digitar substitui; **Alt+Enter** insere quebra de linha na célula), fórmulas (veja abaixo),
desfazer/refazer (botões ao lado das abas), inserir/excluir linhas e colunas, redimensionar colunas e linhas (arrastar a borda do cabeçalho; **duplo clique na borda autoajusta**).

### Aba Formatar

Fonte, tamanho, **N**egrito, **I**tálico, **S**ublinhado, tachado, cor da fonte, cor de preenchimento, alinhamento horizontal e vertical, quebra de texto,
formato numérico (inteiro, 2 decimais, moeda R$, porcentagem, data, hora, texto) com botões +,0 / −,0, bordas (todas, externa, superior, inferior, esquerda, direita; estilo e cor),
autoajustar largura/altura, ocultar/reexibir linhas e colunas e limpar formatação. Atalhos: Ctrl+B, Ctrl+I, Ctrl+U. Tudo vale para todas as áreas selecionadas e pode ser desfeito.
A formatação é **gravada e lida em arquivos .xlsx** (fonte, tamanho, cores, bordas, alinhamento, larguras, alturas, linhas ocultas e filtro).

### Aba Dados

- **Ordenar** A→Z / Z→A pela coluna da célula ativa (a área de dados é detectada ao redor da célula; opção "A 1ª linha é cabeçalho"; vazios ficam no fim; fórmulas acompanham a linha).
- **Filtro**: liga as setas na linha do cabeçalho; cada seta abre uma lista de valores (com pesquisa e ordenação). "Limpar filtros" mostra tudo de novo.
- **Localizar e substituir** (Ctrl+F / Ctrl+H): diferenciar maiúsculas, célula inteira, procurar dentro das fórmulas, substituir um ou todos (uma ação de desfazer).
- **Congelar painéis**: linha superior, primeira coluna ou até a seleção.

### Copiar, recortar e colar

Ctrl+C / Ctrl+X / Ctrl+V (e botões na aba Início) levam valores, fórmulas (com referências ajustadas) e formatação; a área copiada fica com contorno tracejado (Esc limpa).
**Colar especial**: somente valores, somente fórmulas, somente formatos ou transpor. Colar em uma seleção maior repete o conteúdo. Texto vindo de outros programas também é colado.
**Seleção múltipla**: Ctrl+clique (células, linhas e colunas) — formatar, Delete e a barra de status (contagem/soma/média) valem para todas as áreas.
**Mover**: arraste a borda da seleção para mover as células (com Ctrl, copia). Delete limpa o conteúdo e mantém o formato.

## Fórmulas

Digite `=` em uma célula e comece o nome da função (ex.: `=SU`): aparece uma lista de sugestões. Use ↑/↓ para escolher e **Tab** (ou clique) para inserir.
Os nomes valem em **inglês ou português** e os argumentos podem ser separados por `,` ou `;` (no estilo `;` a vírgula dentro de números é decimal: `=ARRED(2,5;0)`).
Ao gravar, tudo é convertido para o padrão do arquivo (nomes em inglês), então o Excel abre normalmente. Ao reabrir a célula, a fórmula aparece em inglês.

| Categoria | Funções (inglês / português) |
|---|---|
| Matemática | SUM/SOMA, AVERAGE/MÉDIA, MIN/MÍNIMO, MAX/MÁXIMO, MEDIAN/MED, PRODUCT/MULT, SUMPRODUCT/SOMARPRODUTO, ABS, SQRT/RAIZ, POWER/POTÊNCIA, MOD/RESTO, INT, ROUND/ARRED, ROUNDUP/ARREDONDAR.PARA.CIMA, ROUNDDOWN/ARREDONDAR.PARA.BAIXO |
| Contagem e condicionais | COUNT/CONT.NÚM, COUNTA/CONT.VALORES, COUNTBLANK/CONTAR.VAZIO, COUNTIF/CONT.SE, COUNTIFS/CONT.SES, SUMIF/SOMASE, SUMIFS/SOMASES |
| Lógicas | IF/SE, IFS/SES, IFERROR/SEERRO, AND/E, OR/OU, NOT/NÃO, ISBLANK/ÉCÉL.VAZIA, ISNUMBER/ÉNÚM, ISTEXT/ÉTEXTO, ISERROR/ÉERRO |
| Procura | VLOOKUP/PROCV, HLOOKUP/PROCH, XLOOKUP/PROCX, INDEX/ÍNDICE, MATCH/CORRESP |
| Texto | CONCAT, CONCATENATE/CONCATENAR, TEXTJOIN/UNIRTEXTO, LEFT/ESQUERDA, RIGHT/DIREITA, MID/EXT.TEXTO, LEN/NÚM.CARACT, UPPER/MAIÚSCULA, LOWER/MINÚSCULA, PROPER/PRI.MAIÚSCULA, TRIM/ARRUMAR, SUBSTITUTE/SUBSTITUIR, REPLACE/MUDAR, FIND/LOCALIZAR, SEARCH/PROCURAR, REPT, VALUE/VALOR, TEXT/TEXTO |
| Data | TODAY/HOJE, NOW/AGORA, DATE/DATA, DAY/DIA, MONTH/MÊS, YEAR/ANO |

Também funcionam referências a outras abas (`=PROCV(A2;Produtos!A:B;2;0)` ou `'Minha Aba'!A1`), **colunas e linhas inteiras** (`A:A`, `B:D`, `2:5`, também com `$` e entre abas; valem só até a área usada da aba),
operadores (`+ - * / ^ & %` e comparações) e critérios como `">10"`, `"<>x"` e `"A*"`.
Renomear uma aba atualiza as fórmulas que a usam; excluir uma aba deixa essas fórmulas com `#REF!`.

**Preencher arrastando:** selecione a célula (ou várias) e arraste o quadradinho azul do canto inferior direito. Antes, escolha na barra
em **Arrastar:** se quer **Copiar valores** ou **Sequência** (1, 2, 3…; "Item 1" → "Item 2"; "aba" → "abb" → "abc", com "z" virando "aa" como nas colunas do Excel; com 2+ números selecionados, continua o passo, ex. 5, 10 → 15, 20).
Segurar **Ctrl** ao arrastar inverte o modo escolhido. Fórmulas sempre ajustam as referências relativas. Ctrl+D copia a linha de cima.

## Gerador de Dados (segunda aba da faixa de ferramentas)

Clique em **Gerador de Dados** (ao lado de "Início") para gerar massa de dados fictícia, válida pelos algoritmos de dígito verificador:

- **Documentos:** CPF, CNPJ, RG, CNH, PIS/PASEP, Título de eleitor
- **Veículos:** Placa Mercosul, Placa antiga, Chassi (VIN), Renavam, Montadora (26 marcas, de carros, motos e pesados), Modelo (mais de 120), Tipo de veículo (Hatch, Sedã, SUV, Picape, Utilitário, Van, Moto, Caminhão, Ônibus), Ano modelo e **Veículo completo** (montadora, modelo e tipo coerentes entre si, ano de fabricação e do modelo, cor, combustível, placa, chassi com o ano do modelo e renavam). Os botões Montadora, Modelo e Tipo gerados separadamente são independentes entre si; use "Veículo completo" quando precisar de combinações reais.
- **Pessoais:** Nome, E-mail, Celular, Telefone fixo, Nascimento, CEP, Endereço, Pessoa completa (12 colunas)
- **Financeiro / outros:** Nº do cartão (Visa, Mastercard, Elo, Amex, Hipercard, Diners, com Luhn), Cartão completo (bandeira, número, validade, CVV), UUID
- **Lorem Ipsum:** Título (3 a 6 palavras), Palavras, Frases, Parágrafo e Caracteres (texto com tamanho exato, bom para testar limites de campos). O campo **Tamanho** define palavras, frases ou caracteres por célula; "Iniciar com Lorem ipsum" faz a primeira célula começar com o texto clássico.

Como usar: clique em uma célula e em um gerador — ele preenche a **Quantidade** informada para baixo. Se selecionar um intervalo, o intervalo é preenchido.
Opções: quantidade (até 2000), sexo, bandeira, com/sem máscara e cabeçalho (nome do dado, como "CPF", na primeira linha; vale para todos os geradores). Tudo pode ser desfeito com Ctrl+Z.
Sem arquivo aberto, uma planilha nova é criada automaticamente.

## Modo escuro

No rodapé, à direita, o interruptor **Modo claro / Modo escuro** alterna o tema. A escolha fica salva no navegador; na primeira abertura o programa segue o tema do sistema.

## Limitações

- Formatação só é gravada em **.xlsx** (e só lida de .xlsx/.xlsm). Em .xls/.ods/.csv a formatação é ignorada. Cores de tema do Office são convertidas para cores fixas; não há mesclagem de células, formatação condicional, gráficos, tabelas dinâmicas, comentários, hiperlinks nem imagens (o que existir no arquivo e não for suportado é perdido ao salvar).
- **Congelar painéis** vale só para a sessão (não é gravado no arquivo). O filtro grava a faixa e as linhas ocultas, mas não os critérios.
- Recortar e colar move as células sem atualizar fórmulas de **outras** células que apontam para elas. Ordenar usa uma coluna por vez.
- Fórmulas com funções fora da lista acima mantêm o último valor calculado pelo Excel (o Excel recalcula ao abrir); digitadas aqui, mostram `#NAME?`.
- Inserir/excluir linhas ou colunas numa aba não ajusta fórmulas de **outras** abas que apontam para ela (e remove o filtro da aba).
- Números são exibidos no padrão `1,234.56` (a vírgula/ponto do Excel em português não é aplicada); `TEXT/TEXTO` usa os códigos de formato em inglês (`0.00`, `dd/mm/yyyy`; `aaaa` também é aceito para o ano).
- CSV/TSV guardam apenas a aba ativa. Células mescladas de arquivos abertos não são exibidas como mescladas, mas são mantidas ao salvar (e desfeitas ao inserir/excluir linhas ou colunas).
- Sobrescrever o arquivo requer Chrome/Edge; em outros navegadores o arquivo é baixado.
