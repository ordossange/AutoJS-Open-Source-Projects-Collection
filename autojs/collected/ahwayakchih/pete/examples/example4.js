const test = require('../test');

const HALF_SECOND = 500;

test('slow callback', done => setTimeout(done, HALF_SECOND));
