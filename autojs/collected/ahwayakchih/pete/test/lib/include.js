const include = require('../../lib/include.js');
const test = require('node:test');

test('include', t => {
	t.assert.strictEqual(typeof include, 'function', 'Should export function');

	t.assert.strictEqual(typeof include('../../lib/include.js'), 'function', 'Should work on existing path');
	t.assert.strictEqual(include('./non-existing-path'), null, 'Should return null on non-existing path');

	const temp = {};
	t.assert.strictEqual(include(temp), temp, 'Should return whatever was passed for `id` if it was not a string');
});
