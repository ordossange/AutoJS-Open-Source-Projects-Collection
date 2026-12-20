// Motor de fórmulas (subconjunto do Excel) com nomes de função em inglês e português. Funciona no navegador e no Node.
(function (root, factory) {
  if (typeof module === 'object' && module.exports) module.exports = factory();
  else root.FormulaEngine = factory();
})(typeof self !== 'undefined' ? self : this, function () {
  class FormulaError extends Error {
    constructor(code) {
      super(code);
      this.code = code;
    }
  }
  // Erro dentro de um intervalo: só estoura se o valor for realmente usado
  class ErrVal {
    constructor(code) {
      this.error = code;
    }
  }

  function colToNum(s) {
    let n = 0;
    for (const ch of s) n = n * 26 + (ch.charCodeAt(0) - 64);
    return n - 1;
  }
  function numToCol(n) {
    let s = '';
    n++;
    while (n > 0) {
      const m = (n - 1) % 26;
      s = String.fromCharCode(65 + m) + s;
      n = Math.floor((n - 1) / 26);
    }
    return s;
  }
  const strip = (s) => s.normalize('NFD').replace(/[\u0300-\u036f]/g, '');

  // ---------- catálogo: [inglês, português, argumentos, descrição] ----------
  const CATALOG = [
    ['SUM', 'SOMA', 'núm1; [núm2]; …', 'Soma números e intervalos'],
    ['AVERAGE', 'MÉDIA', 'núm1; [núm2]; …', 'Média aritmética'],
    ['MIN', 'MÍNIMO', 'núm1; [núm2]; …', 'Menor valor'],
    ['MAX', 'MÁXIMO', 'núm1; [núm2]; …', 'Maior valor'],
    ['MEDIAN', 'MED', 'núm1; [núm2]; …', 'Mediana'],
    ['PRODUCT', 'MULT', 'núm1; [núm2]; …', 'Multiplica os números'],
    ['COUNT', 'CONT.NÚM', 'valor1; [valor2]; …', 'Conta células com números'],
    ['COUNTA', 'CONT.VALORES', 'valor1; [valor2]; …', 'Conta células não vazias'],
    ['COUNTBLANK', 'CONTAR.VAZIO', 'intervalo', 'Conta células vazias'],
    ['COUNTIF', 'CONT.SE', 'intervalo; critério', 'Conta células que atendem ao critério'],
    ['COUNTIFS', 'CONT.SES', 'intervalo1; critério1; …', 'Conta com vários critérios'],
    ['SUMIF', 'SOMASE', 'intervalo; critério; [intervalo_soma]', 'Soma células que atendem ao critério'],
    ['SUMIFS', 'SOMASES', 'intervalo_soma; intervalo1; critério1; …', 'Soma com vários critérios'],
    ['SUMPRODUCT', 'SOMARPRODUTO', 'matriz1; [matriz2]; …', 'Soma dos produtos entre matrizes'],
    ['ABS', 'ABS', 'núm', 'Valor absoluto'],
    ['SQRT', 'RAIZ', 'núm', 'Raiz quadrada'],
    ['POWER', 'POTÊNCIA', 'núm; potência', 'Eleva um número a uma potência'],
    ['MOD', 'RESTO', 'núm; divisor', 'Resto da divisão'],
    ['INT', 'INT', 'núm', 'Arredonda para baixo até o inteiro'],
    ['ROUND', 'ARRED', 'núm; núm_dígitos', 'Arredonda um número'],
    ['ROUNDUP', 'ARREDONDAR.PARA.CIMA', 'núm; núm_dígitos', 'Arredonda para cima (afastando do zero)'],
    ['ROUNDDOWN', 'ARREDONDAR.PARA.BAIXO', 'núm; núm_dígitos', 'Arredonda para baixo (em direção ao zero)'],
    ['IF', 'SE', 'teste; valor_se_verdadeiro; [valor_se_falso]', 'Retorna um valor conforme o teste'],
    ['IFS', 'SES', 'teste1; valor1; [teste2; valor2]; …', 'Primeiro valor cujo teste é verdadeiro'],
    ['IFERROR', 'SEERRO', 'valor; valor_se_erro', 'Valor alternativo se houver erro'],
    ['AND', 'E', 'lógico1; [lógico2]; …', 'Verdadeiro se todos forem verdadeiros'],
    ['OR', 'OU', 'lógico1; [lógico2]; …', 'Verdadeiro se algum for verdadeiro'],
    ['NOT', 'NÃO', 'lógico', 'Inverte o valor lógico'],
    ['ISBLANK', 'ÉCÉL.VAZIA', 'valor', 'Verdadeiro se a célula está vazia'],
    ['ISNUMBER', 'ÉNÚM', 'valor', 'Verdadeiro se for número'],
    ['ISTEXT', 'ÉTEXTO', 'valor', 'Verdadeiro se for texto'],
    ['ISERROR', 'ÉERRO', 'valor', 'Verdadeiro se for erro'],
    ['VLOOKUP', 'PROCV', 'valor_procurado; matriz_tabela; núm_índice_coluna; [procurar_intervalo]', 'Procura na 1ª coluna e devolve a coluna indicada'],
    ['HLOOKUP', 'PROCH', 'valor_procurado; matriz_tabela; núm_índice_linha; [procurar_intervalo]', 'Procura na 1ª linha e devolve a linha indicada'],
    ['XLOOKUP', 'PROCX', 'valor_procurado; matriz_procura; matriz_retorno; [se_não_encontrado]', 'Procura exata e devolve o valor correspondente'],
    ['INDEX', 'ÍNDICE', 'matriz; núm_linha; [núm_coluna]', 'Valor em uma posição da matriz'],
    ['MATCH', 'CORRESP', 'valor_procurado; matriz_procurada; [tipo_correspondência]', 'Posição de um valor em um intervalo'],
    ['CONCAT', 'CONCAT', 'texto1; [texto2]; …', 'Junta textos e intervalos'],
    ['CONCATENATE', 'CONCATENAR', 'texto1; [texto2]; …', 'Junta textos'],
    ['TEXTJOIN', 'UNIRTEXTO', 'delimitador; ignorar_vazias; texto1; …', 'Junta textos com delimitador'],
    ['LEFT', 'ESQUERDA', 'texto; [núm_caract]', 'Primeiros caracteres'],
    ['RIGHT', 'DIREITA', 'texto; [núm_caract]', 'Últimos caracteres'],
    ['MID', 'EXT.TEXTO', 'texto; núm_inicial; núm_caract', 'Caracteres do meio'],
    ['LEN', 'NÚM.CARACT', 'texto', 'Quantidade de caracteres'],
    ['UPPER', 'MAIÚSCULA', 'texto', 'Converte para maiúsculas'],
    ['LOWER', 'MINÚSCULA', 'texto', 'Converte para minúsculas'],
    ['PROPER', 'PRI.MAIÚSCULA', 'texto', 'Primeira letra de cada palavra em maiúscula'],
    ['TRIM', 'ARRUMAR', 'texto', 'Remove espaços extras'],
    ['SUBSTITUTE', 'SUBSTITUIR', 'texto; texto_antigo; novo_texto; [núm_ocorrência]', 'Substitui um texto por outro'],
    ['REPLACE', 'MUDAR', 'texto_antigo; núm_inicial; núm_caract; novo_texto', 'Substitui parte do texto por posição'],
    ['FIND', 'LOCALIZAR', 'texto_procurado; no_texto; [núm_inicial]', 'Posição de um texto (diferencia maiúsculas)'],
    ['SEARCH', 'PROCURAR', 'texto_procurado; no_texto; [núm_inicial]', 'Posição de um texto (ignora maiúsculas)'],
    ['REPT', 'REPT', 'texto; núm_vezes', 'Repete um texto'],
    ['VALUE', 'VALOR', 'texto', 'Converte texto em número'],
    ['TEXT', 'TEXTO', 'valor; formato', 'Formata um valor como texto'],
    ['TODAY', 'HOJE', '', 'Data de hoje'],
    ['NOW', 'AGORA', '', 'Data e hora atuais'],
    ['DATE', 'DATA', 'ano; mês; dia', 'Monta uma data'],
    ['DAY', 'DIA', 'núm_série', 'Dia do mês'],
    ['MONTH', 'MÊS', 'núm_série', 'Mês'],
    ['YEAR', 'ANO', 'núm_série', 'Ano'],
  ];

  // nome (EN ou PT, sem acento e maiúsculo) -> nome em inglês
  const ALIAS = new Map();
  for (const [en, pt] of CATALOG) {
    ALIAS.set(strip(en).toUpperCase(), en);
    ALIAS.set(strip(pt).toUpperCase(), en);
  }
  const canonical = (name) => ALIAS.get(strip(name).toUpperCase());

  // Sugestões de funções para o autocompletar (por prefixo, em inglês ou português)
  function suggest(prefix, limit = 8) {
    const p = strip(prefix).toUpperCase();
    if (!p) return [];
    const out = [];
    for (const [en, pt, args, desc] of CATALOG) {
      const seen = new Set();
      for (const name of [en, pt]) {
        const key = strip(name).toUpperCase();
        if (seen.has(key)) continue;
        seen.add(key);
        if (key.startsWith(p)) out.push({ name, args, desc, alias: name === en ? (strip(pt).toUpperCase() === strip(en).toUpperCase() ? '' : pt) : en });
      }
    }
    out.sort((a, b) => a.name.length - b.name.length || a.name.localeCompare(b.name));
    return out.slice(0, limit);
  }

  // Converte o que o usuário digitou para o formato do arquivo: nomes em inglês e "," como separador.
  // No estilo brasileiro (argumentos separados por ";") a vírgula dentro de números é decimal: 2,5 -> 2.5
  function normalizeFormula(f) {
    const ptStyle = f.replace(/"(?:[^"]|"")*"/g, '').includes(';');
    const re = /"(?:[^"]|"")*"|'(?:[^']|'')+'!|(?<![\p{L}\d_.$])\d+,\d+(?![\p{L}\d_(])|[\p{L}_][\p{L}\d_.]*(?=\()|;|\b(?:VERDADEIRO|FALSO)\b/giu;
    return f.replace(re, (m) => {
      if (m[0] === '"' || m[0] === "'") return m;
      if (m === ';') return ',';
      if (/^\d/.test(m)) return ptStyle ? m.replace(',', '.') : m;
      const up = m.toUpperCase();
      if (up === 'VERDADEIRO') return 'TRUE';
      if (up === 'FALSO') return 'FALSE';
      return canonical(m) || m;
    });
  }

  // ---------- tokenizer ----------
  const SHEET = "(?:'(?:[^']|'')+'|[\\p{L}_][\\p{L}\\d_.]*)!";
  const TOKEN_RE = new RegExp(
    [
      '\\s+',
      '(?<str>"(?:[^"]|"")*")',
      '(?<deadref>#REF!)',
      `(?<range>(?:${SHEET})?\\$?[A-Za-z]{1,3}\\$?\\d+:\\$?[A-Za-z]{1,3}\\$?\\d+)`,
      `(?<colrange>(?:${SHEET})?\\$?[A-Za-z]{1,3}:\\$?[A-Za-z]{1,3})(?![\\w(!])`,
      `(?<rowrange>(?:${SHEET})?\\$?\\d+:\\$?\\d+)(?![\\w(.])`,
      `(?<ref>(?:${SHEET})?\\$?[A-Za-z]{1,3}\\$?\\d+)(?![\\w(!])`,
      '(?<num>\\d+\\.?\\d*(?:[eE][+-]?\\d+)?|\\.\\d+)',
      '(?<fn>[\\p{L}_][\\p{L}\\d_.]*)(?=\\()',
      '(?<bool>TRUE|FALSE|VERDADEIRO|FALSO)(?![\\p{L}\\d_])',
      '(?<op><>|<=|>=|[-+*/^&=<>%(),;])',
    ].join('|'),
    'iuy'
  );

  function tokenize(src) {
    const tokens = [];
    TOKEN_RE.lastIndex = 0;
    while (TOKEN_RE.lastIndex < src.length) {
      const start = TOKEN_RE.lastIndex;
      const m = TOKEN_RE.exec(src);
      if (!m || m.index !== start) throw new FormulaError('#NAME?');
      const g = m.groups;
      if (g.deadref !== undefined) throw new FormulaError('#REF!');
      if (g.str !== undefined) tokens.push({ t: 'str', v: g.str.slice(1, -1).replace(/""/g, '"') });
      else if (g.range !== undefined) tokens.push({ t: 'range', v: g.range });
      else if (g.colrange !== undefined) tokens.push({ t: 'colrange', v: g.colrange });
      else if (g.rowrange !== undefined) tokens.push({ t: 'rowrange', v: g.rowrange });
      else if (g.fn !== undefined) tokens.push({ t: 'fn', v: canonical(g.fn) || strip(g.fn).toUpperCase() });
      else if (g.bool !== undefined) tokens.push({ t: 'bool', v: /^(TRUE|VERDADEIRO)$/i.test(g.bool) });
      else if (g.ref !== undefined) tokens.push({ t: 'ref', v: g.ref });
      else if (g.num !== undefined) tokens.push({ t: 'num', v: parseFloat(g.num) });
      else if (g.op !== undefined) tokens.push({ t: 'op', v: g.op });
    }
    return tokens;
  }

  // "Aba 1"!A1 -> { sheet: 'Aba 1', c, r }
  function splitSheet(s) {
    const i = s.lastIndexOf('!');
    if (i < 0) return { sheet: null, rest: s };
    let sheet = s.slice(0, i);
    if (sheet[0] === "'") sheet = sheet.slice(1, -1).replace(/''/g, "'");
    return { sheet, rest: s.slice(i + 1) };
  }
  function parseRef(s) {
    const { sheet, rest } = splitSheet(s);
    const m = /^\$?([A-Za-z]{1,3})\$?(\d+)$/.exec(rest);
    return { sheet, c: colToNum(m[1].toUpperCase()), r: parseInt(m[2], 10) - 1 };
  }
  // A:C -> coluna(s) inteira(s); 2:5 -> linha(s) inteira(s). full = 'col' | 'row' (limite real vem da área usada da aba)
  function parseFullRange(s, full) {
    const { sheet, rest } = splitSheet(s);
    const [a, b] = rest.replace(/\$/g, '').split(':');
    if (full === 'col') {
      const x = colToNum(a.toUpperCase());
      const y = colToNum(b.toUpperCase());
      return { k: 'range', sheet, full, r1: 0, r2: 0, c1: Math.min(x, y), c2: Math.max(x, y) };
    }
    const x = parseInt(a, 10) - 1;
    const y = parseInt(b, 10) - 1;
    return { k: 'range', sheet, full, c1: 0, c2: 0, r1: Math.min(x, y), r2: Math.max(x, y) };
  }

  // Parser de precedência: comparação < & < +- < */ < ^ < unário < %
  function parse(tokens) {
    let i = 0;
    const peek = () => tokens[i];
    const isOp = (...ops) => peek() && peek().t === 'op' && ops.includes(peek().v);

    function binary(next, ops) {
      return function () {
        let left = next();
        while (isOp(...ops)) {
          const op = tokens[i++].v;
          left = { k: 'bin', op, a: left, b: next() };
        }
        return left;
      };
    }

    const primary = () => {
      const tk = tokens[i++];
      if (!tk) throw new FormulaError('#ERROR!');
      if (tk.t === 'num' || tk.t === 'str' || tk.t === 'bool') return { k: 'lit', v: tk.v };
      if (tk.t === 'ref') return { k: 'ref', ...parseRef(tk.v) };
      if (tk.t === 'range') {
        const j = tk.v.lastIndexOf(':');
        const a = parseRef(tk.v.slice(0, j));
        const b = parseRef(tk.v.slice(j + 1));
        return {
          k: 'range', sheet: a.sheet,
          r1: Math.min(a.r, b.r), r2: Math.max(a.r, b.r), c1: Math.min(a.c, b.c), c2: Math.max(a.c, b.c),
        };
      }
      if (tk.t === 'colrange') return parseFullRange(tk.v, 'col');
      if (tk.t === 'rowrange') return parseFullRange(tk.v, 'row');
      if (tk.t === 'fn') {
        i++; // '('
        const args = [];
        if (!isOp(')')) {
          for (;;) {
            args.push(isOp(',', ';', ')') ? { k: 'lit', v: null } : cmp());
            if (!isOp(',', ';')) break;
            i++;
          }
        }
        if (!isOp(')')) throw new FormulaError('#ERROR!');
        i++;
        return { k: 'fn', name: tk.v, args };
      }
      if (tk.t === 'op' && tk.v === '(') {
        const e = cmp();
        if (!isOp(')')) throw new FormulaError('#ERROR!');
        i++;
        return e;
      }
      throw new FormulaError('#ERROR!');
    };
    const percent = () => {
      let e = primary();
      while (isOp('%')) {
        i++;
        e = { k: 'bin', op: '/', a: e, b: { k: 'lit', v: 100 } };
      }
      return e;
    };
    const unary = () => {
      if (isOp('-', '+')) {
        const op = tokens[i++].v;
        const e = unary();
        return op === '-' ? { k: 'neg', a: e } : e;
      }
      return percent();
    };
    const pow = binary(unary, ['^']);
    const mul = binary(pow, ['*', '/']);
    const add = binary(mul, ['+', '-']);
    const cat = binary(add, ['&']);
    const cmp = binary(cat, ['=', '<>', '<', '>', '<=', '>=']);

    const ast = cmp();
    if (i < tokens.length) throw new FormulaError('#ERROR!');
    return ast;
  }

  // ---------- conversões ----------
  const check = (v) => {
    if (v instanceof ErrVal) throw new FormulaError(v.error);
    return v;
  };
  const scalar = (v) => (v && v.range ? check(v.range[0][0] ?? null) : check(v));
  const num = (v) => {
    v = scalar(v);
    if (v === null || v === undefined || v === '') return 0;
    if (typeof v === 'boolean') return v ? 1 : 0;
    if (typeof v === 'number') return v;
    const n = Number(String(v).trim().replace(',', '.'));
    if (Number.isNaN(n)) throw new FormulaError('#VALUE!');
    return n;
  };
  const str = (v) => {
    v = scalar(v);
    if (v === null || v === undefined) return '';
    if (typeof v === 'boolean') return v ? 'TRUE' : 'FALSE';
    if (typeof v === 'number') return String(+v.toPrecision(15));
    return String(v);
  };
  const truthy = (v) => {
    v = scalar(v);
    if (typeof v === 'string') {
      if (/^(true|verdadeiro)$/i.test(v)) return true;
      if (/^(false|falso)$/i.test(v)) return false;
      throw new FormulaError('#VALUE!');
    }
    return !!v;
  };
  const rowsOf = (v) => (v && v.range ? v.range : [[v]]);
  const flat = (args) => {
    const out = [];
    for (const a of args) {
      if (a && a.range) for (const row of a.range) for (const v of row) out.push({ v, fromRange: true });
      else out.push({ v: a, fromRange: false });
    }
    return out;
  };
  const numbers = (args) =>
    flat(args)
      .filter((x) => (x.fromRange ? typeof x.v === 'number' : x.v !== null && x.v !== ''))
      .map((x) => num(x.v));
  const intArg = (v, dflt) => (v === undefined || v === null ? dflt : Math.trunc(num(v)));

  // ---------- comparações / critérios ----------
  const norm = (v) => (typeof v === 'string' ? v.toLowerCase() : v);
  const same = (a, b) => a !== null && b !== null && !(a instanceof ErrVal) && !(b instanceof ErrVal) && typeof a === typeof b;
  const eq = (a, b) => same(a, b) && norm(a) === norm(b);

  function compare(op, a, b) {
    a = a ?? (typeof b === 'string' ? '' : 0);
    b = b ?? (typeof a === 'string' ? '' : 0);
    if (typeof a === 'string' && typeof b === 'string') {
      a = a.toLowerCase();
      b = b.toLowerCase();
    } else if (typeof a !== typeof b) {
      // número < texto < lógico, como no Excel
      const rank = (x) => (typeof x === 'number' ? 0 : typeof x === 'string' ? 1 : 2);
      a = rank(a);
      b = rank(b);
    }
    switch (op) {
      case '=': return a === b;
      case '<>': return a !== b;
      case '<': return a < b;
      case '>': return a > b;
      case '<=': return a <= b;
      default: return a >= b;
    }
  }

  // Critério de CONT.SE/SOMASE: ">5", "<>x", "=abc", "a*", 10…
  function makeCriteria(c) {
    c = scalar(c);
    if (typeof c !== 'string') return (v) => same(v, c) && v === c;
    const m = /^(<=|>=|<>|=|<|>)?([\s\S]*)$/.exec(c);
    const op = m[1] || '=';
    const rhs = m[2];
    const n = rhs.trim() !== '' && !Number.isNaN(Number(rhs.replace(',', '.'))) ? Number(rhs.replace(',', '.')) : null;
    if (n !== null) {
      return (v) => {
        if (typeof v !== 'number') return op === '<>';
        return compare(op, v, n);
      };
    }
    if (op === '=' || op === '<>') {
      const re = new RegExp('^' + rhs.replace(/[.+^${}()|[\]\\]/g, '\\$&').replace(/\*/g, '.*').replace(/\?/g, '.') + '$', 'i');
      return (v) => {
        const hit = rhs === '' ? v === null || v === '' : v !== null && typeof v !== 'object' && re.test(String(v));
        return op === '=' ? hit : !hit;
      };
    }
    return (v) => typeof v === 'string' && compare(op, v, rhs);
  }

  const matchMask = (pairs) => {
    const first = rowsOf(pairs[0][0]);
    const mask = first.map((row) => row.map(() => true));
    for (const [range, crit] of pairs) {
      const rows = rowsOf(range);
      if (rows.length !== first.length || rows[0].length !== first[0].length) throw new FormulaError('#VALUE!');
      const test = makeCriteria(crit);
      rows.forEach((row, r) => row.forEach((v, c) => (mask[r][c] = mask[r][c] && test(v))));
    }
    return mask;
  };
  const maskedValues = (mask, range) => {
    const rows = rowsOf(range);
    const out = [];
    mask.forEach((row, r) => row.forEach((ok, c) => ok && out.push(rows[r] ? rows[r][c] : null)));
    return out;
  };

  // ---------- procura ----------
  // última posição cujo valor <= x (série crescente) ou menor valor >= x (decrescente)
  function approxIndex(arr, x, desc) {
    let idx = -1;
    for (let i = 0; i < arr.length; i++) {
      const v = arr[i];
      if (!same(v, x)) continue;
      const a = norm(v);
      const b = norm(x);
      if (desc ? a >= b : a <= b) idx = i;
      else break;
    }
    return idx;
  }
  const notFound = () => new FormulaError('#N/A');

  function lookup(args, byRow) {
    const key = scalar(args[0]);
    const t = rowsOf(args[1]);
    const idx = Math.trunc(num(args[2]));
    const exact = args.length > 3 && args[3] !== null && !truthy(args[3]);
    const size = byRow ? t.length : t[0].length;
    if (idx < 1) throw new FormulaError('#VALUE!');
    if (idx > size) throw new FormulaError('#REF!');
    const keys = byRow ? t[0] : t.map((row) => row[0]);
    const pos = exact ? keys.findIndex((v) => eq(v, key)) : approxIndex(keys, key, false);
    if (pos < 0) throw notFound();
    return byRow ? t[idx - 1][pos] : t[pos][idx - 1];
  }

  // ---------- datas (serial do Excel, base 1900) ----------
  const serialOf = (d) => d.getTime() / 86400000 + 25569 - d.getTimezoneOffset() / 1440;
  const fromSerial = (s) => new Date(Math.floor(num(s)) * 86400000 - 25569 * 86400000);
  const DATE_FMT = { TODAY: 'dd/mm/yyyy', DATE: 'dd/mm/yyyy', NOW: 'dd/mm/yyyy hh:mm' };

  let formatter = null; // (formato, valor) => texto; definido por quem carrega a biblioteca de formatos
  const setFormatter = (fn) => (formatter = fn);

  const round = (n, d, mode) => {
    const f = Math.pow(10, d);
    const x = n * f;
    const r = mode === 'up' ? Math.sign(x) * Math.ceil(Math.abs(x) - 1e-12) : mode === 'down' ? Math.sign(x) * Math.floor(Math.abs(x) + 1e-12) : Math.sign(x) * Math.round(Math.abs(x) + 1e-12);
    return r / f;
  };

  // ---------- funções ----------
  const FUNCS = {
    SUM: (a) => numbers(a).reduce((s, n) => s + n, 0),
    AVERAGE: (a) => {
      const n = numbers(a);
      if (!n.length) throw new FormulaError('#DIV/0!');
      return n.reduce((s, x) => s + x, 0) / n.length;
    },
    MIN: (a) => {
      const n = numbers(a);
      return n.length ? Math.min(...n) : 0;
    },
    MAX: (a) => {
      const n = numbers(a);
      return n.length ? Math.max(...n) : 0;
    },
    MEDIAN: (a) => {
      const n = numbers(a).sort((x, y) => x - y);
      if (!n.length) throw new FormulaError('#NUM!');
      const m = n.length >> 1;
      return n.length % 2 ? n[m] : (n[m - 1] + n[m]) / 2;
    },
    PRODUCT: (a) => numbers(a).reduce((s, n) => s * n, 1),
    COUNT: (a) => flat(a).filter((x) => typeof x.v === 'number').length,
    COUNTA: (a) => flat(a).filter((x) => x.v !== null && x.v !== '').length,
    COUNTBLANK: (a) => flat(a).filter((x) => x.v === null || x.v === '').length,
    COUNTIF: (a) => matchMask([[a[0], a[1]]]).flat().filter(Boolean).length,
    COUNTIFS: (a) => {
      const pairs = [];
      for (let i = 0; i + 1 < a.length; i += 2) pairs.push([a[i], a[i + 1]]);
      if (!pairs.length) throw new FormulaError('#VALUE!');
      return matchMask(pairs).flat().filter(Boolean).length;
    },
    SUMIF: (a) => {
      const mask = matchMask([[a[0], a[1]]]);
      return maskedValues(mask, a.length > 2 && a[2] !== null ? a[2] : a[0]).filter((v) => typeof v === 'number').reduce((s, n) => s + n, 0);
    },
    SUMIFS: (a) => {
      const pairs = [];
      for (let i = 1; i + 1 < a.length; i += 2) pairs.push([a[i], a[i + 1]]);
      if (!pairs.length) throw new FormulaError('#VALUE!');
      return maskedValues(matchMask(pairs), a[0]).filter((v) => typeof v === 'number').reduce((s, n) => s + n, 0);
    },
    SUMPRODUCT: (a) => {
      const arrs = a.map((x) => flat([x]).map((y) => (typeof y.v === 'number' ? y.v : 0)));
      if (arrs.some((x) => x.length !== arrs[0].length)) throw new FormulaError('#VALUE!');
      return arrs[0].reduce((s, _, i) => s + arrs.reduce((p, x) => p * x[i], 1), 0);
    },
    ABS: (a) => Math.abs(num(a[0])),
    SQRT: (a) => {
      const n = num(a[0]);
      if (n < 0) throw new FormulaError('#NUM!');
      return Math.sqrt(n);
    },
    POWER: (a) => Math.pow(num(a[0]), num(a[1])),
    MOD: (a) => {
      const d = num(a[1]);
      if (d === 0) throw new FormulaError('#DIV/0!');
      const n = num(a[0]);
      return n - d * Math.floor(n / d);
    },
    INT: (a) => Math.floor(num(a[0])),
    ROUND: (a) => round(num(a[0]), intArg(a[1], 0)),
    ROUNDUP: (a) => round(num(a[0]), intArg(a[1], 0), 'up'),
    ROUNDDOWN: (a) => round(num(a[0]), intArg(a[1], 0), 'down'),
    AND: (a) => flat(a).filter((x) => !x.fromRange || (x.v !== null && typeof x.v !== 'string')).every((x) => truthy(x.v)),
    OR: (a) => flat(a).filter((x) => !x.fromRange || (x.v !== null && typeof x.v !== 'string')).some((x) => truthy(x.v)),
    NOT: (a) => !truthy(a[0]),
    ISBLANK: (a) => scalar(a[0]) === null,
    ISNUMBER: (a) => typeof scalar(a[0]) === 'number',
    ISTEXT: (a) => typeof scalar(a[0]) === 'string',
    VLOOKUP: (a) => lookup(a, false),
    HLOOKUP: (a) => lookup(a, true),
    XLOOKUP: (a) => {
      const key = scalar(a[0]);
      const look = rowsOf(a[1]);
      const ret = rowsOf(a[2]);
      const vertical = look.length > 1 || look[0].length === 1;
      const keys = vertical ? look.map((r) => r[0]) : look[0];
      const pos = keys.findIndex((v) => eq(v, key));
      if (pos < 0) {
        if (a.length > 3 && a[3] !== null) return scalar(a[3]);
        throw notFound();
      }
      const out = vertical ? (ret[pos] || [])[0] : ret[0][pos];
      if (out === undefined) throw new FormulaError('#REF!');
      return out;
    },
    INDEX: (a) => {
      const t = rowsOf(a[0]);
      let r = intArg(a[1], 1);
      let c = intArg(a[2], 1);
      if (a.length < 3 || a[2] === null) {
        // vetor de uma linha: o único índice é a coluna
        if (t.length === 1 && t[0].length > 1) [r, c] = [1, r];
      }
      if (r < 1 || c < 1 || r > t.length || c > t[0].length) throw new FormulaError('#REF!');
      return t[r - 1][c - 1];
    },
    MATCH: (a) => {
      const key = scalar(a[0]);
      const arr = flat([a[1]]).map((x) => x.v);
      const type = a.length > 2 && a[2] !== null ? Math.sign(num(a[2])) : 1;
      const pos = type === 0 ? arr.findIndex((v) => eq(v, key)) : approxIndex(arr, key, type < 0);
      if (pos < 0) throw notFound();
      return pos + 1;
    },
    CONCAT: (a) => flat(a).map((x) => str(x.v)).join(''),
    CONCATENATE: (a) => a.map((x) => str(x)).join(''),
    TEXTJOIN: (a) => {
      const delim = str(a[0]);
      const ignore = truthy(a[1]);
      return flat(a.slice(2)).map((x) => x.v).filter((v) => !ignore || (v !== null && v !== '')).map(str).join(delim);
    },
    LEFT: (a) => str(a[0]).slice(0, Math.max(0, intArg(a[1], 1))),
    RIGHT: (a) => {
      const s = str(a[0]);
      const n = Math.max(0, intArg(a[1], 1));
      return n ? s.slice(-n) : '';
    },
    MID: (a) => {
      const start = intArg(a[1], 1);
      const n = intArg(a[2], 0);
      if (start < 1 || n < 0) throw new FormulaError('#VALUE!');
      return str(a[0]).substr(start - 1, n);
    },
    LEN: (a) => str(a[0]).length,
    UPPER: (a) => str(a[0]).toUpperCase(),
    LOWER: (a) => str(a[0]).toLowerCase(),
    PROPER: (a) => str(a[0]).toLowerCase().replace(/\p{L}[\p{L}']*/gu, (w) => w[0].toUpperCase() + w.slice(1)),
    TRIM: (a) => str(a[0]).trim().replace(/ {2,}/g, ' '),
    SUBSTITUTE: (a) => {
      const text = str(a[0]);
      const from = str(a[1]);
      const to = str(a[2]);
      if (!from) return text;
      if (a.length > 3 && a[3] !== null) {
        const nth = intArg(a[3]);
        let pos = -from.length;
        for (let i = 0; i < nth; i++) {
          pos = text.indexOf(from, pos + from.length);
          if (pos < 0) return text;
        }
        return text.slice(0, pos) + to + text.slice(pos + from.length);
      }
      return text.split(from).join(to);
    },
    REPLACE: (a) => {
      const text = str(a[0]);
      const start = intArg(a[1], 1);
      if (start < 1) throw new FormulaError('#VALUE!');
      return text.slice(0, start - 1) + str(a[3]) + text.slice(start - 1 + Math.max(0, intArg(a[2], 0)));
    },
    FIND: (a) => {
      const pos = str(a[1]).indexOf(str(a[0]), intArg(a[2], 1) - 1);
      if (pos < 0) throw new FormulaError('#VALUE!');
      return pos + 1;
    },
    SEARCH: (a) => {
      const pos = str(a[1]).toLowerCase().indexOf(str(a[0]).toLowerCase(), intArg(a[2], 1) - 1);
      if (pos < 0) throw new FormulaError('#VALUE!');
      return pos + 1;
    },
    REPT: (a) => {
      const n = intArg(a[1], 0);
      if (n < 0 || str(a[0]).length * n > 32767) throw new FormulaError('#VALUE!');
      return str(a[0]).repeat(n);
    },
    VALUE: (a) => {
      const v = scalar(a[0]);
      if (typeof v === 'number') return v;
      let s = str(v).trim();
      if (s.includes(',')) s = s.replace(/\./g, '');
      const n = Number(s.replace(',', '.'));
      if (s === '' || Number.isNaN(n)) throw new FormulaError('#VALUE!');
      return n;
    },
    TEXT: (a) => {
      const v = scalar(a[0]);
      const fmt = str(a[1]).replace(/a{2,4}/g, (m) => 'y'.repeat(m.length)); // "aaaa" (pt-BR) -> "yyyy"
      if (!formatter) return str(v);
      try {
        return String(formatter(fmt, typeof v === 'string' && v.trim() !== '' && !Number.isNaN(Number(v)) ? Number(v) : v));
      } catch (e) {
        throw new FormulaError('#VALUE!');
      }
    },
    TODAY: () => Math.floor(serialOf(new Date())),
    NOW: () => serialOf(new Date()),
    DATE: (a) => {
      const serial = Date.UTC(intArg(a[0], 0), intArg(a[1], 1) - 1, intArg(a[2], 1)) / 86400000 + 25569;
      if (Number.isNaN(serial)) throw new FormulaError('#NUM!');
      return Math.round(serial);
    },
    DAY: (a) => fromSerial(a[0]).getUTCDate(),
    MONTH: (a) => fromSerial(a[0]).getUTCMonth() + 1,
    YEAR: (a) => fromSerial(a[0]).getUTCFullYear(),
  };

  // Funções que avaliam os argumentos só quando necessário
  const LAZY = {
    IF: (args, ev) => {
      if (!truthy(ev(args[0]))) return args[2] ? ev(args[2]) : false;
      return args[1] ? ev(args[1]) : true;
    },
    IFS: (args, ev) => {
      for (let i = 0; i + 1 < args.length; i += 2) if (truthy(ev(args[i]))) return ev(args[i + 1]);
      throw notFound();
    },
    IFERROR: (args, ev) => {
      try {
        return ev(args[0]);
      } catch (e) {
        if (e instanceof FormulaError) return ev(args[1]);
        throw e;
      }
    },
    ISERROR: (args, ev) => {
      try {
        scalar(ev(args[0]));
        return false;
      } catch (e) {
        if (e instanceof FormulaError) return true;
        throw e;
      }
    },
  };

  function run(node, getCell, extent) {
    const ev = (n) => run(n, getCell, extent);
    switch (node.k) {
      case 'lit': return node.v;
      case 'ref': return getCell(node.r, node.c, node.sheet);
      case 'range': {
        let { r1, r2, c1, c2 } = node;
        if (node.full) {
          // coluna/linha inteira: limita à área usada da aba
          const ext = extent ? extent(node.sheet) : { nrows: 0, ncols: 0 };
          if (node.full === 'col') r2 = Math.max(r1, ext.nrows - 1);
          else c2 = Math.max(c1, ext.ncols - 1);
        }
        const rows = [];
        for (let r = r1; r <= r2; r++) {
          const row = [];
          for (let c = c1; c <= c2; c++) {
            try {
              row.push(getCell(r, c, node.sheet));
            } catch (e) {
              if (!(e instanceof FormulaError) || e.fatal) throw e;
              row.push(new ErrVal(e.code));
            }
          }
          rows.push(row);
        }
        return { range: rows };
      }
      case 'neg': return -num(ev(node.a));
      case 'bin': {
        const a = scalar(ev(node.a));
        const b = scalar(ev(node.b));
        switch (node.op) {
          case '+': return num(a) + num(b);
          case '-': return num(a) - num(b);
          case '*': return num(a) * num(b);
          case '/': {
            const d = num(b);
            if (d === 0) throw new FormulaError('#DIV/0!');
            return num(a) / d;
          }
          case '^': return Math.pow(num(a), num(b));
          case '&': return str(a) + str(b);
          default: return compare(node.op, a, b);
        }
      }
      case 'fn': {
        if (LAZY[node.name]) return LAZY[node.name](node.args, ev);
        const fn = FUNCS[node.name];
        if (!fn) throw new FormulaError('#NAME?');
        return fn(node.args.map((a) => (a.k === 'lit' && a.v === null ? null : ev(a))));
      }
    }
    throw new FormulaError('#ERROR!');
  }

  // Retorna { value, fmt? } ou { error: '#CODE' }. getCell(r, c, aba) devolve o valor (já calculado) da célula;
  // extent(aba) devolve { nrows, ncols } da área usada (para A:A e 1:1).
  function evaluate(formula, getCell, extent) {
    try {
      const ast = parse(tokenize(formula.replace(/^=/, '')));
      let v = run(ast, getCell, extent);
      if (v && v.range) v = v.range[0][0] ?? null;
      check(v);
      if (typeof v === 'number' && !Number.isFinite(v)) throw new FormulaError('#NUM!');
      const out = { value: v };
      if (ast.k === 'fn' && DATE_FMT[ast.name]) out.fmt = DATE_FMT[ast.name];
      return out;
    } catch (e) {
      if (e instanceof FormulaError) return { error: e.code };
      if (e instanceof RangeError) return { error: '#ERROR!' };
      throw e;
    }
  }

  // ---------- ajuste de referências ----------
  // Casa texto entre aspas ou uma referência (com aba opcional): célula/intervalo, colunas inteiras (A:C) ou linhas inteiras (2:5)
  const NB = "(?<![\\w.$'!])";
  const REF_RE = new RegExp(
    `"(?:[^"]|"")*"` +
      `|${NB}(?<sheet>${SHEET})?(?<d1>\\$?)(?<col1>[A-Za-z]{1,3})(?<d2>\\$?)(?<row1>\\d+)(?::(?<d3>\\$?)(?<col2>[A-Za-z]{1,3})(?<d4>\\$?)(?<row2>\\d+))?(?![\\w(!])` +
      `|${NB}(?<csheet>${SHEET})?(?<cd1>\\$?)(?<cc1>[A-Za-z]{1,3}):(?<cd2>\\$?)(?<cc2>[A-Za-z]{1,3})(?![\\w(!])` +
      `|${NB}(?<rsheet>${SHEET})?(?<rd1>\\$?)(?<rr1>\\d+):(?<rd2>\\$?)(?<rr2>\\d+)(?![\\w(.])`,
    'gu'
  );

  // Ajuste de um intervalo [lo, hi] após inserir/excluir; devolve null se tudo foi excluído
  function shiftSpan(lo, hi, op, at, n) {
    const last = at + n - 1;
    const shiftOne = (i) => (op === 'insert' ? (i >= at ? i + n : i) : i > last ? i - n : i);
    if (op === 'delete') {
      if (lo >= at && hi <= last) return null;
      return [lo >= at && lo <= last ? at : shiftOne(lo), hi >= at && hi <= last ? at - 1 : shiftOne(hi)];
    }
    return [shiftOne(lo), shiftOne(hi)];
  }

  // Ajusta as referências após inserir/excluir linhas ou colunas.
  // axis: 'r' | 'c'; op: 'insert' | 'delete'; at: índice (base 0); n: quantidade.
  // Referências para outras abas não são alteradas.
  function shiftFormula(formula, axis, op, at, n) {
    const last = at + n - 1;
    const shiftOne = (i) => (op === 'insert' ? (i >= at ? i + n : i) : i > last ? i - n : i);
    return formula.replace(REF_RE, (m, ...rest) => {
      const g = rest[rest.length - 1];
      if (m[0] === '"' || g.sheet || g.csheet || g.rsheet) return m;
      if (g.cc1 !== undefined) {
        // colunas inteiras (A:C): só mudam ao inserir/excluir colunas
        if (axis !== 'c') return m;
        const x = colToNum(g.cc1.toUpperCase());
        const y = colToNum(g.cc2.toUpperCase());
        const span = shiftSpan(Math.min(x, y), Math.max(x, y), op, at, n);
        if (!span) return '#REF!';
        return x <= y ? `${g.cd1}${numToCol(span[0])}:${g.cd2}${numToCol(span[1])}` : `${g.cd1}${numToCol(span[1])}:${g.cd2}${numToCol(span[0])}`;
      }
      if (g.rr1 !== undefined) {
        // linhas inteiras (2:5): só mudam ao inserir/excluir linhas
        if (axis !== 'r') return m;
        const x = parseInt(g.rr1, 10) - 1;
        const y = parseInt(g.rr2, 10) - 1;
        const span = shiftSpan(Math.min(x, y), Math.max(x, y), op, at, n);
        if (!span) return '#REF!';
        return x <= y ? `${g.rd1}${span[0] + 1}:${g.rd2}${span[1] + 1}` : `${g.rd1}${span[1] + 1}:${g.rd2}${span[0] + 1}`;
      }
      const a = { c: colToNum(g.col1.toUpperCase()), r: parseInt(g.row1, 10) - 1 };
      const b = g.col2 ? { c: colToNum(g.col2.toUpperCase()), r: parseInt(g.row2, 10) - 1 } : null;
      const fmt = (p, dc, dr) => `${dc}${numToCol(p.c)}${dr}${p.r + 1}`;
      if (!b) {
        if (op === 'delete' && a[axis] >= at && a[axis] <= last) return '#REF!';
        return fmt({ ...a, [axis]: shiftOne(a[axis]) }, g.d1, g.d2);
      }
      const span = shiftSpan(Math.min(a[axis], b[axis]), Math.max(a[axis], b[axis]), op, at, n);
      if (!span) return '#REF!';
      const swapped = a[axis] > b[axis];
      const pa = { ...a, [axis]: swapped ? span[1] : span[0] };
      const pb = { ...b, [axis]: swapped ? span[0] : span[1] };
      return `${fmt(pa, g.d1, g.d2)}:${fmt(pb, g.d3, g.d4)}`;
    });
  }

  // Move uma fórmula (dr linhas, dc colunas) como ao copiar/arrastar: só referências relativas ($ fixa).
  function translateFormula(formula, dr, dc) {
    return formula.replace(REF_RE, (m, ...rest) => {
      const g = rest[rest.length - 1];
      if (m[0] === '"') return m;
      if (g.cc1 !== undefined) {
        const x = colToNum(g.cc1.toUpperCase()) + (g.cd1 ? 0 : dc);
        const y = colToNum(g.cc2.toUpperCase()) + (g.cd2 ? 0 : dc);
        if (x < 0 || y < 0) return '#REF!';
        return `${g.csheet || ''}${g.cd1}${numToCol(x)}:${g.cd2}${numToCol(y)}`;
      }
      if (g.rr1 !== undefined) {
        const x = parseInt(g.rr1, 10) + (g.rd1 ? 0 : dr);
        const y = parseInt(g.rr2, 10) + (g.rd2 ? 0 : dr);
        if (x < 1 || y < 1) return '#REF!';
        return `${g.rsheet || ''}${g.rd1}${x}:${g.rd2}${y}`;
      }
      const move = (dCol, col, dRow, row) => ({
        c: colToNum(col.toUpperCase()) + (dCol ? 0 : dc),
        r: parseInt(row, 10) - 1 + (dRow ? 0 : dr),
      });
      const a = move(g.d1, g.col1, g.d2, g.row1);
      const b = g.col2 ? move(g.d3, g.col2, g.d4, g.row2) : null;
      if (a.c < 0 || a.r < 0 || (b && (b.c < 0 || b.r < 0))) return '#REF!';
      const fmt = (p, x, y) => `${x}${numToCol(p.c)}${y}${p.r + 1}`;
      return (g.sheet || '') + (b ? `${fmt(a, g.d1, g.d2)}:${fmt(b, g.d3, g.d4)}` : fmt(a, g.d1, g.d2));
    });
  }

  // Atualiza referências a uma aba que foi renomeada
  function renameSheet(formula, oldName, newName) {
    const quoted = /^[\p{L}_][\p{L}\d_.]*$/u.test(newName) && !/^[A-Za-z]{1,3}\d+$/.test(newName) ? newName : `'${newName.replace(/'/g, "''")}'`;
    return formula.replace(/"(?:[^"]|"")*"|('(?:[^']|'')+'|[\p{L}_][\p{L}\d_.]*)!/gu, (m, name) => {
      if (!name) return m;
      const plain = name[0] === "'" ? name.slice(1, -1).replace(/''/g, "'") : name;
      return plain.toLowerCase() === oldName.toLowerCase() ? quoted + '!' : m;
    });
  }

  return {
    evaluate, FormulaError, shiftFormula, translateFormula, renameSheet, normalizeFormula, suggest, setFormatter,
    CATALOG, colToNum, numToCol,
  };
});
