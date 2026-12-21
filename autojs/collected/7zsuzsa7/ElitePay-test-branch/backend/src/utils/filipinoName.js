'use strict';

/**
 * Random common Filipino full names, used to fill a payout/transfer receiver
 * name when none was supplied. The generated name is persisted on the receiver
 * account so the same receiver keeps a stable name across payouts.
 */

const FIRST = [
  'Jose', 'Juan', 'Maria', 'Ana', 'Mark', 'John', 'Michael', 'Angelo',
  'Christian', 'Joshua', 'Daniel', 'Rico', 'Carlo', 'Paolo', 'Andrea',
  'Grace', 'Jenny', 'Rose', 'Cristina', 'Liza', 'Nicole', 'Kim', 'Aiza',
  'Reymar', 'Jericho', 'Marites', 'Divine', 'Joy', 'Ramon', 'Eduardo',
];

const LAST = [
  'Santos', 'Reyes', 'Cruz', 'Bautista', 'Garcia', 'Mendoza', 'Torres',
  'Flores', 'Villanueva', 'Ramos', 'Gonzales', 'Castillo', 'Aquino',
  'Dela Cruz', 'Fernandez', 'Rivera', 'Aguilar', 'Pascual', 'Domingo',
  'Navarro', 'Salazar', 'Mercado', 'Diaz', 'Manalo', 'Tolentino',
];

function pick(arr) {
  return arr[Math.floor(Math.random() * arr.length)];
}

function randomFilipinoName() {
  return `${pick(FIRST)} ${pick(LAST)}`;
}

const EMAIL_DOMAINS = ['yahoo.com', 'gmail.com', 'outlook.com'];
function randomEmail() {
  const local = `${pick(FIRST)}${pick(LAST)}${Math.floor(Math.random() * 900 + 100)}`
    .toLowerCase().replace(/[^a-z0-9]/g, '');
  return `${local}@${pick(EMAIL_DOMAINS)}`;
}

module.exports = { randomFilipinoName, randomEmail };
