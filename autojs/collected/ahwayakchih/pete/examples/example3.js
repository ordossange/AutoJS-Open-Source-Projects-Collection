const test = require('../test');

const MUL = 100000;

test('sync3', () => Math.random() * MUL, {reporters: ['tap?out=./reports/example3.txt']});
test('sync3error', function throwerror () {	throw new Error('Intentional Test Error'); }, {reporters: ['tap?out=./reports/example3.txt']}); // eslint-disable-line brace-style, max-statements-per-line
// Following tests will be ignored if `exitOnError` will be left to default or set to `true`
test('callback3', done => done(null, Math.random() * MUL));
test('async3', async () => Math.random() * MUL); // eslint-disable-line require-await
