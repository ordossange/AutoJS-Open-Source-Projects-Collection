const createId = require('../../lib/createId.js');
const path = require('node:path');
const test = require('node:test');

test('createId', t => {
	t.assert.strictEqual(typeof createId, 'function', 'Should export function');

	function fnOnLine7Col5 () {
		return createId(fnOnLine7Col5);
	};

	const THIS_FILE = path.join('test', 'lib', 'createId.js');
	const matchStringLength = `${THIS_FILE}:XX:YY`.length;

	// This test is VERY fragile: Id depends on calling line number and column!
	t.assert.strictEqual(createId(createId).slice(-matchStringLength), `${THIS_FILE}:16:23`, 'Should output correct Id when called directly');
	t.assert.strictEqual(fnOnLine7Col5().slice(-matchStringLength), `${THIS_FILE}:17:23`, 'Should output correct Id when called from another function');
});
