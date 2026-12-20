const test = require('../test');

const MUL = 100000;

test('sync2forked', () => Math.random() * MUL, {runType: 'fork', reporters: ['tap?out=./reports/example2.txt']});
test('callback2forked', done => done(null, Math.random() * MUL), {runType: 'fork'});
test('async2forked', async () => Math.random() * MUL, {runType: 'fork'}); // eslint-disable-line require-await
