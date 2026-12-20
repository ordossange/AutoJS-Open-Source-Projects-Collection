function uniqueToken() {
  return `${Date.now()}${Math.floor(Math.random() * 1000)}`;
}

function alphaString(length, char = 'A') {
  return char.repeat(length);
}

function uniqueAlphaToken(length = 8) {
  const letters = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ';
  let value = Date.now() + Math.floor(Math.random() * 1000);
  let token = '';

  while (token.length < length) {
    token += letters[value % letters.length];
    value = Math.floor(value / letters.length);
  }

  return token;
}

function resolveDynamicValue(value) {
  if (value === undefined || value === null) return value;

  const normalized = String(value).trim();

  if (normalized.toLowerCase() === 'blank') return '';
  if (normalized === '{alpha51}') return alphaString(51);
  if (normalized === '{alpha101}') return alphaString(101);

  return normalized
    .replace('{unique}', uniqueToken())
    .replace('{alphaUnique}', uniqueAlphaToken());
}

function resolveDynamicData(data) {
  return Object.fromEntries(
    Object.entries(data).map(([key, value]) => [key, resolveDynamicValue(value)])
  );
}

module.exports = {
  alphaString,
  resolveDynamicData,
  resolveDynamicValue,
  uniqueAlphaToken,
  uniqueToken,
};
