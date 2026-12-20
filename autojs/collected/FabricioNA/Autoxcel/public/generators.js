// Geradores de massa de dados (válidos pelos algoritmos oficiais de dígito verificador). Dados fictícios, só para testes.
(function (root, factory) {
  if (typeof module === 'object' && module.exports) module.exports = factory();
  else root.DataGen = factory();
})(typeof self !== 'undefined' ? self : this, function () {
  const rand = () => {
    const c = typeof crypto !== 'undefined' && crypto.getRandomValues;
    return c ? crypto.getRandomValues(new Uint32Array(1))[0] / 4294967296 : Math.random();
  };
  const rnd = (n) => Math.floor(rand() * n);
  const between = (a, b) => a + rnd(b - a + 1);
  const pick = (arr) => arr[rnd(arr.length)];
  const digits = (n) => Array.from({ length: n }, () => rnd(10));
  const pad = (n, w) => String(n).padStart(w, '0');
  const strip = (s) => s.normalize('NFD').replace(/[\u0300-\u036f]/g, '');
  const allSame = (d) => d.every((x) => x === d[0]);
  const LETTERS = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ';

  // ---------- documentos ----------
  const mod11 = (d, weights) => {
    const r = d.reduce((s, x, i) => s + x * weights[i], 0) % 11;
    return r < 2 ? 0 : 11 - r;
  };

  function cpf(mask) {
    let d;
    do d = digits(9);
    while (allSame(d));
    d.push(mod11(d, [10, 9, 8, 7, 6, 5, 4, 3, 2]));
    d.push(mod11(d, [11, 10, 9, 8, 7, 6, 5, 4, 3, 2]));
    const s = d.join('');
    return mask ? `${s.slice(0, 3)}.${s.slice(3, 6)}.${s.slice(6, 9)}-${s.slice(9)}` : s;
  }

  function cnpj(mask) {
    let d;
    do d = digits(8);
    while (allSame(d));
    d.push(0, 0, 0, 1);
    const w1 = [5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2];
    d.push(mod11(d, w1));
    d.push(mod11(d, [6, ...w1]));
    const s = d.join('');
    return mask ? `${s.slice(0, 2)}.${s.slice(2, 5)}.${s.slice(5, 8)}/${s.slice(8, 12)}-${s.slice(12)}` : s;
  }

  // RG no padrão de São Paulo: 8 dígitos + DV (módulo 11, "X" quando 10)
  function rg(mask) {
    const d = digits(8);
    const r = 11 - (d.reduce((s, x, i) => s + x * (i + 2), 0) % 11);
    const dv = r === 10 ? 'X' : r === 11 ? '0' : String(r);
    const s = d.join('');
    return mask ? `${s.slice(0, 2)}.${s.slice(2, 5)}.${s.slice(5, 8)}-${dv}` : s + dv;
  }

  function cnh() {
    let d;
    do d = digits(9);
    while (allSame(d));
    let v = d.reduce((s, x, i) => s + x * (9 - i), 0) % 11;
    let dsc = 0;
    if (v >= 10) {
      v = 0;
      dsc = 2;
    }
    const dv1 = v;
    const x = d.reduce((s, y, i) => s + y * (i + 1), 0) % 11;
    let dv2 = x >= dsc ? x - dsc : x - dsc + 11;
    if (dv2 >= 10) dv2 = 0;
    return d.join('') + dv1 + dv2;
  }

  function pis(mask) {
    const d = digits(10);
    const r = 11 - (d.reduce((s, x, i) => s + x * [3, 2, 9, 8, 7, 6, 5, 4, 3, 2][i], 0) % 11);
    d.push(r >= 10 ? 0 : r);
    const s = d.join('');
    return mask ? `${s.slice(0, 3)}.${s.slice(3, 8)}.${s.slice(8, 10)}-${s.slice(10)}` : s;
  }

  function tituloEleitor(mask) {
    for (;;) {
      const seq = digits(8);
      const uf = between(1, 27);
      const ufd = [Math.floor(uf / 10), uf % 10];
      const r1 = seq.reduce((s, x, i) => s + x * (i + 2), 0) % 11;
      const dv1 = r1 === 10 ? 0 : r1;
      const r2 = (ufd[0] * 7 + ufd[1] * 8 + dv1 * 9) % 11;
      const dv2 = r2 === 10 ? 0 : r2;
      // SP/MG têm regra especial quando o resto é 0; evita esses casos para o número valer em qualquer validador
      if (uf <= 2 && (r1 === 0 || r2 === 0)) continue;
      const s = seq.join('') + pad(uf, 2) + dv1 + dv2;
      return mask ? `${s.slice(0, 4)} ${s.slice(4, 8)} ${s.slice(8)}` : s;
    }
  }

  // ---------- veículos ----------
  const letters = (n) => Array.from({ length: n }, () => LETTERS[rnd(26)]).join('');

  function placa(kind, mask) {
    const mercosul = kind === 'mercosul' || (kind !== 'antiga' && rnd(2) === 0);
    if (mercosul) return letters(3) + rnd(10) + letters(1) + pad(rnd(100), 2);
    return letters(3) + (mask ? '-' : '') + pad(rnd(10000), 4);
  }

  const VIN_MAP = { A: 1, B: 2, C: 3, D: 4, E: 5, F: 6, G: 7, H: 8, J: 1, K: 2, L: 3, M: 4, N: 5, P: 7, R: 9, S: 2, T: 3, U: 4, V: 5, W: 6, X: 7, Y: 8, Z: 9 };
  const VIN_W = [8, 7, 6, 5, 4, 3, 2, 10, 0, 9, 8, 7, 6, 5, 4, 3, 2];
  const VIN_CHARS = 'ABCDEFGHJKLMNPRSTUVWXYZ0123456789';
  const VIN_YEARS = 'ABCDEFGHJKLMNPRSTVWXY123456789'; // 2010 em diante
  const WMI = ['9BW', '9BG', '9BD', '93Y', '93H', '9BF', '9C2', '93R', '9BM', '988', '8AP', '95P'];

  function chassi(modelYear) {
    const v = Array.from(pick(WMI));
    for (let i = 3; i < 8; i++) v.push(pick(VIN_CHARS));
    v.push('0'); // posição 9: dígito verificador
    // posição 10 = ano do modelo (ciclo de 30 anos: 1980/2010 = A)
    v.push(modelYear ? VIN_YEARS[(((modelYear - 1980) % 30) + 30) % 30] : VIN_YEARS[rnd(17)]);
    v.push(pick(VIN_CHARS));
    for (let i = 11; i < 17; i++) v.push(String(rnd(10)));
    const sum = v.reduce((s, ch, i) => s + (/\d/.test(ch) ? +ch : VIN_MAP[ch]) * VIN_W[i], 0);
    const r = sum % 11;
    v[8] = r === 10 ? 'X' : String(r);
    return v.join('');
  }

  function renavam() {
    const d = digits(10);
    const sum = d.reduce((s, x, i) => s + x * [3, 2, 9, 8, 7, 6, 5, 4, 3, 2][i], 0);
    const dv = (sum * 10) % 11;
    return d.join('') + (dv === 10 ? 0 : dv);
  }

  // ---------- veículos: montadoras, modelos e tipos ----------
  // [modelo, tipo, combustível (opcional; senão vale o padrão do tipo)]
  const VEHICLES = {
    Volkswagen: [['Gol', 'Hatch'], ['Polo', 'Hatch'], ['Virtus', 'Sedã'], ['T-Cross', 'SUV'], ['Nivus', 'SUV'], ['Taos', 'SUV'], ['Jetta', 'Sedã'], ['Saveiro', 'Picape'], ['Amarok', 'Picape', 'Diesel'], ['Delivery', 'Caminhão'], ['Constellation', 'Caminhão']],
    Chevrolet: [['Onix', 'Hatch'], ['Onix Plus', 'Sedã'], ['Cruze', 'Sedã'], ['Tracker', 'SUV'], ['Equinox', 'SUV'], ['Spin', 'Utilitário'], ['Montana', 'Picape'], ['S10', 'Picape', 'Diesel']],
    Fiat: [['Mobi', 'Hatch'], ['Argo', 'Hatch'], ['Cronos', 'Sedã'], ['Pulse', 'SUV'], ['Fastback', 'SUV'], ['Strada', 'Picape'], ['Toro', 'Picape', 'Diesel'], ['Fiorino', 'Utilitário'], ['Ducato', 'Van', 'Diesel']],
    Ford: [['Ka', 'Hatch'], ['Fiesta', 'Hatch'], ['Territory', 'SUV'], ['Ranger', 'Picape', 'Diesel'], ['Maverick', 'Picape', 'Híbrido'], ['Transit', 'Van', 'Diesel'], ['Cargo', 'Caminhão']],
    Toyota: [['Etios', 'Hatch'], ['Yaris', 'Hatch'], ['Corolla', 'Sedã', 'Híbrido'], ['Corolla Cross', 'SUV', 'Híbrido'], ['SW4', 'SUV', 'Diesel'], ['Hilux', 'Picape', 'Diesel']],
    Honda: [['Fit', 'Hatch'], ['City', 'Sedã'], ['Civic', 'Sedã'], ['HR-V', 'SUV'], ['WR-V', 'SUV'], ['CR-V', 'SUV', 'Híbrido'], ['CG 160', 'Moto'], ['Biz', 'Moto'], ['PCX', 'Moto'], ['XRE 300', 'Moto'], ['CB 500F', 'Moto']],
    Hyundai: [['HB20', 'Hatch'], ['HB20S', 'Sedã'], ['Creta', 'SUV'], ['Tucson', 'SUV'], ['HR', 'Utilitário', 'Diesel']],
    Renault: [['Kwid', 'Hatch'], ['Sandero', 'Hatch'], ['Logan', 'Sedã'], ['Duster', 'SUV'], ['Kardian', 'SUV'], ['Oroch', 'Picape'], ['Master', 'Van', 'Diesel']],
    Nissan: [['March', 'Hatch'], ['Versa', 'Sedã'], ['Kicks', 'SUV'], ['Frontier', 'Picape', 'Diesel']],
    Jeep: [['Renegade', 'SUV'], ['Compass', 'SUV'], ['Commander', 'SUV', 'Diesel']],
    Peugeot: [['208', 'Hatch'], ['2008', 'SUV'], ['Partner', 'Utilitário']],
    Citroën: [['C3', 'Hatch'], ['C4 Cactus', 'SUV'], ['Jumpy', 'Van', 'Diesel']],
    Mitsubishi: [['L200 Triton', 'Picape', 'Diesel'], ['Pajero Sport', 'SUV', 'Diesel'], ['ASX', 'SUV']],
    BMW: [['320i', 'Sedã', 'Gasolina'], ['X1', 'SUV', 'Gasolina'], ['X3', 'SUV', 'Gasolina'], ['R 1250 GS', 'Moto'], ['G 310 R', 'Moto']],
    'Mercedes-Benz': [['Classe C', 'Sedã', 'Gasolina'], ['GLA', 'SUV', 'Gasolina'], ['Sprinter', 'Van', 'Diesel'], ['Accelo', 'Caminhão'], ['Actros', 'Caminhão'], ['OF 1721', 'Ônibus']],
    Volvo: [['XC40', 'SUV', 'Híbrido'], ['XC60', 'SUV', 'Híbrido'], ['FH 540', 'Caminhão'], ['B270F', 'Ônibus']],
    Scania: [['R 450', 'Caminhão'], ['G 410', 'Caminhão'], ['P 360', 'Caminhão'], ['K 360', 'Ônibus']],
    Iveco: [['Daily', 'Van', 'Diesel'], ['Hi-Way', 'Caminhão'], ['Tector', 'Caminhão']],
    Kia: [['Stonic', 'Hatch'], ['Cerato', 'Sedã'], ['Sportage', 'SUV'], ['Bongo', 'Utilitário', 'Diesel']],
    Audi: [['A3', 'Sedã', 'Gasolina'], ['Q3', 'SUV', 'Gasolina'], ['Q5', 'SUV', 'Gasolina']],
    'Caoa Chery': [['Tiggo 5x', 'SUV'], ['Tiggo 7', 'SUV'], ['Arrizo 6', 'Sedã']],
    BYD: [['Dolphin', 'Hatch', 'Elétrico'], ['Seal', 'Sedã', 'Elétrico'], ['Song Plus', 'SUV', 'Híbrido']],
    Yamaha: [['Factor 150', 'Moto'], ['Fazer 250', 'Moto'], ['Lander 250', 'Moto'], ['MT-03', 'Moto', 'Gasolina'], ['NMAX', 'Moto', 'Gasolina']],
    Kawasaki: [['Ninja 400', 'Moto', 'Gasolina'], ['Z400', 'Moto', 'Gasolina'], ['Versys 650', 'Moto', 'Gasolina']],
    Suzuki: [['V-Strom 650', 'Moto', 'Gasolina'], ['GSX-S750', 'Moto', 'Gasolina']],
    'Harley-Davidson': [['Iron 883', 'Moto', 'Gasolina'], ['Fat Boy', 'Moto', 'Gasolina']],
  };
  const MAKES = Object.keys(VEHICLES);
  const VEHICLE_TYPES = ['Hatch', 'Sedã', 'SUV', 'Picape', 'Utilitário', 'Van', 'Moto', 'Caminhão', 'Ônibus'];
  const COLORS = ['Branco', 'Preto', 'Prata', 'Cinza', 'Vermelho', 'Azul', 'Verde', 'Amarelo', 'Marrom', 'Bege'];
  const DEFAULT_FUEL = { Caminhão: 'Diesel', Ônibus: 'Diesel', Van: 'Diesel', Moto: 'Flex' };

  function newVehicle() {
    const make = pick(MAKES);
    const [model, type, fuel] = pick(VEHICLES[make]);
    let f = fuel || DEFAULT_FUEL[type] || 'Flex';
    if (!fuel && type === 'Moto') f = rnd(3) ? 'Gasolina' : 'Flex';
    return { make, model, type, fuel: f };
  }

  // ano de fabricação e ano do modelo (o modelo é o mesmo ano ou o seguinte, nunca depois do ano que vem)
  function vehicleYears() {
    const now = new Date().getFullYear();
    const made = between(2005, now);
    return { made, model: Math.min(now + 1, made + rnd(2)) };
  }

  // ---------- cartão ----------
  const BRANDS = {
    visa: { label: 'Visa', prefixes: ['4'], len: 16 },
    mastercard: { label: 'Mastercard', prefixes: ['51', '52', '53', '54', '55'], len: 16 },
    elo: { label: 'Elo', prefixes: ['636368', '504175', '438935', '451416', '636297'], len: 16 },
    amex: { label: 'American Express', prefixes: ['34', '37'], len: 15 },
    hipercard: { label: 'Hipercard', prefixes: ['606282'], len: 16 },
    diners: { label: 'Diners Club', prefixes: ['36'], len: 14 },
  };

  function luhnDigit(partial) {
    let sum = 0;
    for (let i = partial.length - 1, j = 0; i >= 0; i--, j++) {
      let n = +partial[i];
      if (j % 2 === 0) {
        n *= 2;
        if (n > 9) n -= 9;
      }
      sum += n;
    }
    return (10 - (sum % 10)) % 10;
  }

  function cardNumber(brand, mask) {
    const key = BRANDS[brand] ? brand : pick(Object.keys(BRANDS));
    const b = BRANDS[key];
    let s = pick(b.prefixes);
    while (s.length < b.len - 1) s += rnd(10);
    s += luhnDigit(s);
    if (!mask) return { number: s, brand: key };
    const groups = key === 'amex' ? [4, 6, 5] : key === 'diners' ? [4, 6, 4] : [4, 4, 4, 4];
    let pos = 0;
    return { number: groups.map((g) => s.slice(pos, (pos += g))).join(' '), brand: key };
  }

  // ---------- pessoas ----------
  const MALE = ['João', 'José', 'Antônio', 'Francisco', 'Carlos', 'Paulo', 'Pedro', 'Lucas', 'Luiz', 'Marcos', 'Luís', 'Gabriel', 'Rafael', 'Daniel', 'Marcelo', 'Bruno', 'Eduardo', 'Felipe', 'Raimundo', 'Rodrigo', 'Manoel', 'Fernando', 'Ricardo', 'Fábio', 'Gustavo', 'Leonardo', 'Thiago', 'André', 'Alexandre', 'Diego', 'Vinícius', 'Henrique', 'Matheus', 'Guilherme', 'Renato', 'Sérgio', 'Roberto', 'Maurício', 'Caio', 'Murilo'];
  const FEMALE = ['Maria', 'Ana', 'Francisca', 'Antônia', 'Adriana', 'Juliana', 'Márcia', 'Fernanda', 'Patrícia', 'Aline', 'Sandra', 'Camila', 'Amanda', 'Bruna', 'Jéssica', 'Letícia', 'Júlia', 'Luciana', 'Vanessa', 'Mariana', 'Gabriela', 'Rita', 'Beatriz', 'Larissa', 'Renata', 'Cristina', 'Carla', 'Simone', 'Débora', 'Priscila', 'Raquel', 'Tatiane', 'Isabela', 'Natália', 'Helena', 'Elaine', 'Viviane', 'Carolina', 'Rosana', 'Lúcia'];
  const SURNAMES = ['Silva', 'Santos', 'Oliveira', 'Souza', 'Rodrigues', 'Ferreira', 'Alves', 'Pereira', 'Lima', 'Gomes', 'Costa', 'Ribeiro', 'Martins', 'Carvalho', 'Almeida', 'Lopes', 'Soares', 'Fernandes', 'Vieira', 'Barbosa', 'Rocha', 'Dias', 'Nascimento', 'Andrade', 'Moreira', 'Nunes', 'Marques', 'Machado', 'Mendes', 'Freitas', 'Cardoso', 'Ramos', 'Gonçalves', 'Santana', 'Teixeira', 'Araújo', 'Pinto', 'Correia', 'Moura', 'Cavalcanti', 'Monteiro', 'Cunha', 'Barros', 'Borges', 'Azevedo', 'Campos', 'Melo', 'Reis', 'Batista', 'Siqueira'];

  function newPerson(gender) {
    const g = gender === 'm' || gender === 'f' ? gender : rnd(2) ? 'm' : 'f';
    const first = pick(g === 'm' ? MALE : FEMALE);
    const s1 = pick(SURNAMES);
    let s2 = pick(SURNAMES);
    while (s2 === s1) s2 = pick(SURNAMES);
    return { first, s1, s2, name: `${first} ${s1} ${s2}` };
  }

  const MAIL_DOMAINS = ['example.com', 'example.org', 'example.net'];
  function emailOf(p) {
    const user = strip(`${p.first}.${p.s1}`).toLowerCase().replace(/[^a-z.]/g, '');
    return `${user}${rnd(3) ? rnd(1000) : ''}@${pick(MAIL_DOMAINS)}`;
  }

  function birthDate() {
    const now = new Date();
    const age = between(18, 80);
    const d = new Date(now.getFullYear() - age, rnd(12), 1);
    d.setDate(between(1, new Date(d.getFullYear(), d.getMonth() + 1, 0).getDate()));
    return `${pad(d.getDate(), 2)}/${pad(d.getMonth() + 1, 2)}/${d.getFullYear()}`;
  }

  // cidade, UF, DDD, prefixo de CEP
  const CITIES = [
    ['São Paulo', 'SP', '11', '01'], ['Campinas', 'SP', '19', '13'], ['Rio de Janeiro', 'RJ', '21', '20'],
    ['Belo Horizonte', 'MG', '31', '30'], ['Curitiba', 'PR', '41', '80'], ['Porto Alegre', 'RS', '51', '90'],
    ['Salvador', 'BA', '71', '40'], ['Fortaleza', 'CE', '85', '60'], ['Recife', 'PE', '81', '50'],
    ['Brasília', 'DF', '61', '70'], ['Manaus', 'AM', '92', '69'], ['Goiânia', 'GO', '62', '74'],
    ['Belém', 'PA', '91', '66'], ['Florianópolis', 'SC', '48', '88'], ['Vitória', 'ES', '27', '29'],
    ['Natal', 'RN', '84', '59'], ['Maceió', 'AL', '82', '57'], ['Campo Grande', 'MS', '67', '79'],
    ['Cuiabá', 'MT', '65', '78'], ['São Luís', 'MA', '98', '65'], ['João Pessoa', 'PB', '83', '58'],
    ['Teresina', 'PI', '86', '64'], ['Aracaju', 'SE', '79', '49'],
  ];
  const STREET_TYPES = ['Rua', 'Avenida', 'Travessa', 'Alameda', 'Praça'];
  const STREET_NAMES = ['das Flores', 'Sete de Setembro', 'XV de Novembro', 'Getúlio Vargas', 'Tiradentes', 'Marechal Deodoro', 'Santos Dumont', 'Dom Pedro II', 'Rio Branco', 'Sete de Abril', 'das Palmeiras', 'Brasil', 'da Liberdade', 'São João', 'Paulista', 'Castro Alves', 'Duque de Caxias', 'Quinze de Novembro', 'Machado de Assis', 'Bela Vista'];
  const DISTRICTS = ['Centro', 'Jardim América', 'Vila Nova', 'Bela Vista', 'Boa Vista', 'São José', 'Santa Maria', 'Jardim das Flores', 'Vila Mariana', 'Industrial', 'Parque Residencial', 'Nova Esperança', 'Liberdade', 'Santo Antônio'];

  function newAddress(city) {
    const c = city || pick(CITIES);
    return {
      cep: c[3] + pad(rnd(1000000), 6),
      street: `${pick(STREET_TYPES)} ${pick(STREET_NAMES)}`,
      number: String(between(1, 3000)),
      district: pick(DISTRICTS),
      city: c[0],
      uf: c[1],
    };
  }
  const maskCep = (s, mask) => (mask ? `${s.slice(0, 5)}-${s.slice(5)}` : s);

  function phone(kind, mask, ddd) {
    const area = ddd || pick(CITIES)[2];
    const mobile = kind !== 'fixo';
    const body = mobile ? '9' + between(6, 9) + pad(rnd(10000000), 7) : String(between(2, 5)) + pad(rnd(10000000), 7);
    if (!mask) return area + body;
    return mobile ? `(${area}) ${body.slice(0, 5)}-${body.slice(5)}` : `(${area}) ${body.slice(0, 4)}-${body.slice(4)}`;
  }

  function uuid() {
    if (typeof crypto !== 'undefined' && crypto.randomUUID) return crypto.randomUUID();
    return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, (ch) => {
      const r = rnd(16);
      return (ch === 'x' ? r : (r & 3) | 8).toString(16);
    });
  }

  // ---------- lorem ipsum ----------
  const LOREM_WORDS = ('lorem ipsum dolor sit amet consectetur adipiscing elit sed do eiusmod tempor incididunt ut labore et dolore magna aliqua enim ad minim veniam quis nostrud exercitation ullamco laboris nisi aliquip ex ea commodo consequat duis aute irure in reprehenderit voluptate velit esse cillum eu fugiat nulla pariatur excepteur sint occaecat cupidatat non proident sunt culpa qui officia deserunt mollit anim id est laborum curabitur pretium tincidunt lacus nulla gravida orci a odio nullam varius turpis et commodo pharetra eros bibendum nibh sapien vestibulum ante primis faucibus luctus ultrices posuere cubilia curae integer vitae justo eget magna fermentum iaculis vel augue maecenas nec dui cras mattis consectetur purus sit amet fermentum').split(' ');
  const LOREM_START = ['lorem', 'ipsum', 'dolor', 'sit', 'amet', 'consectetur', 'adipiscing', 'elit'];
  const capital = (s) => s.charAt(0).toUpperCase() + s.slice(1);
  const randomWords = (n) => Array.from({ length: n }, () => pick(LOREM_WORDS));

  function loremWords(n, start) {
    const w = start ? LOREM_START.slice(0, n) : [];
    return w.concat(randomWords(n - w.length));
  }

  function loremSentence(start) {
    if (start) return 'Lorem ipsum dolor sit amet, consectetur adipiscing elit.';
    const w = randomWords(between(6, 14));
    if (w.length > 8) {
      const i = between(2, w.length - 4);
      w[i] += ',';
    }
    return capital(w.join(' ')) + '.';
  }

  const loremSentences = (n, start) => Array.from({ length: n }, (_, i) => loremSentence(start && i === 0)).join(' ');

  // Texto com exatamente n caracteres (útil para testar limites de campos)
  function loremChars(n, start) {
    let t = '';
    for (let first = true; t.length < n; first = false) t += (t ? ' ' : '') + loremSentence(start && first);
    t = t.slice(0, n);
    return t.endsWith(' ') ? t.slice(0, -1) + 'a' : t;
  }

  // ---------- catálogo ----------
  // Cada gerador devolve um array de textos (uma entrada por coluna).
  const TYPES = {
    cpf: { label: 'CPF', cols: ['CPF'], gen: (o) => [cpf(o.mask)] },
    cnpj: { label: 'CNPJ', cols: ['CNPJ'], gen: (o) => [cnpj(o.mask)] },
    rg: { label: 'RG', cols: ['RG'], gen: (o) => [rg(o.mask)] },
    cnh: { label: 'CNH', cols: ['CNH'], gen: () => [cnh()] },
    pis: { label: 'PIS/PASEP', cols: ['PIS'], gen: (o) => [pis(o.mask)] },
    titulo: { label: 'Título de eleitor', cols: ['Título de eleitor'], gen: (o) => [tituloEleitor(o.mask)] },
    placaMercosul: { label: 'Placa Mercosul', cols: ['Placa'], gen: (o) => [placa('mercosul', o.mask)] },
    placaAntiga: { label: 'Placa antiga', cols: ['Placa'], gen: (o) => [placa('antiga', o.mask)] },
    chassi: { label: 'Chassi', cols: ['Chassi'], gen: () => [chassi()] },
    renavam: { label: 'Renavam', cols: ['Renavam'], gen: () => [renavam()] },
    montadora: { label: 'Montadora', cols: ['Montadora'], gen: () => [pick(MAKES)] },
    tipoVeiculo: { label: 'Tipo de veículo', cols: ['Tipo de veículo'], gen: () => [pick(VEHICLE_TYPES)] },
    modeloVeiculo: { label: 'Modelo', cols: ['Modelo'], gen: () => [newVehicle().model] },
    anoModelo: { label: 'Ano modelo', cols: ['Ano modelo'], gen: () => [String(vehicleYears().model)] },
    veiculo: {
      label: 'Veículo completo',
      cols: ['Montadora', 'Modelo', 'Tipo', 'Ano fab.', 'Ano modelo', 'Cor', 'Combustível', 'Placa', 'Chassi', 'Renavam'],
      gen: (o) => {
        const v = newVehicle();
        const y = vehicleYears();
        return [v.make, v.model, v.type, String(y.made), String(y.model), pick(COLORS), v.fuel, placa('any', o.mask), chassi(y.model), renavam()];
      },
    },
    nome: { label: 'Nome', cols: ['Nome'], gen: (o) => [newPerson(o.gender).name] },
    email: { label: 'E-mail', cols: ['E-mail'], gen: (o) => [emailOf(newPerson(o.gender))] },
    celular: { label: 'Celular', cols: ['Celular'], gen: (o) => [phone('celular', o.mask)] },
    fixo: { label: 'Telefone fixo', cols: ['Telefone'], gen: (o) => [phone('fixo', o.mask)] },
    cep: { label: 'CEP', cols: ['CEP'], gen: (o) => [maskCep(newAddress().cep, o.mask)] },
    endereco: {
      label: 'Endereço',
      cols: ['CEP', 'Logradouro', 'Número', 'Bairro', 'Cidade', 'UF'],
      gen: (o) => {
        const a = newAddress();
        return [maskCep(a.cep, o.mask), a.street, a.number, a.district, a.city, a.uf];
      },
    },
    pessoa: {
      label: 'Pessoa completa',
      cols: ['Nome', 'CPF', 'RG', 'Nascimento', 'E-mail', 'Celular', 'CEP', 'Logradouro', 'Número', 'Bairro', 'Cidade', 'UF'],
      gen: (o) => {
        const p = newPerson(o.gender);
        const city = pick(CITIES);
        const a = newAddress(city);
        return [p.name, cpf(o.mask), rg(o.mask), birthDate(), emailOf(p), phone('celular', o.mask, city[2]), maskCep(a.cep, o.mask), a.street, a.number, a.district, a.city, a.uf];
      },
    },
    nascimento: { label: 'Data de nascimento', cols: ['Nascimento'], gen: () => [birthDate()] },
    cartao: { label: 'Número do cartão', cols: ['Cartão'], gen: (o) => [cardNumber(o.brand, o.mask).number] },
    cartaoCompleto: {
      label: 'Cartão completo',
      cols: ['Bandeira', 'Número', 'Validade', 'CVV'],
      gen: (o) => {
        const c = cardNumber(o.brand, o.mask);
        const year = (new Date().getFullYear() + between(1, 5)) % 100;
        return [BRANDS[c.brand].label, c.number, `${pad(between(1, 12), 2)}/${pad(year, 2)}`, pad(rnd(c.brand === 'amex' ? 10000 : 1000), c.brand === 'amex' ? 4 : 3)];
      },
    },
    uuid: { label: 'UUID', cols: ['UUID'], gen: () => [uuid()] },
    loremTitulo: { label: 'Título Lorem', cols: ['Título'], gen: (o) => [capital(loremWords(between(3, 6), o.start && o.index === 0).join(' '))] },
    loremPalavras: { label: 'Palavras Lorem', cols: ['Lorem ipsum'], gen: (o) => [loremWords(o.size, o.start && o.index === 0).join(' ')], max: 2000 },
    loremFrases: { label: 'Frases Lorem', cols: ['Lorem ipsum'], gen: (o) => [loremSentences(o.size, o.start && o.index === 0)], max: 500 },
    loremParagrafo: { label: 'Parágrafo Lorem', cols: ['Lorem ipsum'], gen: (o) => [loremSentences(between(4, 7), o.start && o.index === 0)] },
    loremCaracteres: { label: 'Texto Lorem', cols: ['Lorem ipsum'], gen: (o) => [loremChars(o.size, o.start && o.index === 0)], max: 32000 },
  };

  function generate(type, opts) {
    const def = TYPES[type];
    if (!def) throw new Error('Gerador desconhecido: ' + type);
    const o = { mask: true, gender: 'any', brand: 'any', size: 5, start: true, index: 0, ...opts };
    if (def.max) o.size = Math.max(1, Math.min(def.max, o.size));
    return def.gen(o);
  }

  return { TYPES, BRANDS, generate };
});
