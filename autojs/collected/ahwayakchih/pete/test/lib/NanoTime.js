const inspect = require('util').inspect;
const NanoTime = require('../../lib/NanoTime.js');
const test = require('node:test');

test('nanotime', t => {
	t.assert.strictEqual(typeof NanoTime, 'function', 'Should export function');
	t.assert.strictEqual(typeof NanoTime.from, 'function', 'Should have static `from` function');
	t.assert.strictEqual(typeof NanoTime.NANOSECOND, 'bigint', 'Should have static `NANOSECOND` bigint');
	t.assert.strictEqual(typeof NanoTime.MICROSECOND, 'bigint', 'Should have static `MICROSECOND` bigint');
	t.assert.strictEqual(typeof NanoTime.MILLISECOND, 'bigint', 'Should have static `MILLISECOND` bigint');
	t.assert.strictEqual(typeof NanoTime.SECOND, 'bigint', 'Should have static `SECOND` bigint');
});

test('nanotime.from', t => {
	t.assert.ok(NanoTime.from('1s 2ms 3μs 4ns') instanceof NanoTime, 'Should create new NanoTime from String');
	t.assert.ok(NanoTime.from('1m 2s 3ms 4μs 5ns') instanceof NanoTime, 'Should create new NanoTime from String with minutes');
	t.assert.strictEqual(NanoTime.from('1s malformed'), '1s malformed', 'Should return input string if it cannot be parsed');

	var temp;

	t.assert.ok(NanoTime.from(1.002003004) instanceof NanoTime, 'Should create new NanoTime from Number');

	temp = NanoTime.from(1);
	t.assert.ok(temp instanceof NanoTime, 'Should create new NanoTime from incomplete Number (1)');
	t.assert.strictEqual(temp.value, NanoTime.from('1s 0ms 0μs 0ns').value, 'Should return correct value from Number = 1');

	temp = NanoTime.from(1.02);
	t.assert.ok(NanoTime.from(1.02) instanceof NanoTime, 'Should create new NanoTime from incomplete Number (1.02)');
	t.assert.strictEqual(temp.value, NanoTime.from('1s 20ms 0μs 0ns').value, 'Should return correct value from Number = 1.02');

	t.assert.ok(isNaN(NanoTime.from(NaN)), 'Should return NaN, if input value is NaN');

	t.assert.ok(NanoTime.from(1002003004n) instanceof NanoTime, 'Should create new NanoTime from BigInt');

	temp = {};
	t.assert.strictEqual(NanoTime.from(temp), temp, 'Should return input object if it cannot be parsed');
	t.assert.ok(NanoTime.from(temp) === temp, 'Should return the same unknown, input object');

	temp = true;
	t.assert.strictEqual(NanoTime.from(temp), temp, 'Should return input boolean if it cannot be parsed');

	temp = NanoTime.from(1002003004n);
	t.assert.ok(NanoTime.from(temp) instanceof NanoTime, 'Should create new NanoTime from another NanoTime');
	t.assert.ok(NanoTime.from(temp) !== temp, 'Should return different NanoTime, not point to the same NanoTime');

	temp = NanoTime.from({value: 1002003004n});
	t.assert.ok(NanoTime.from(temp) instanceof NanoTime, 'Should create new NanoTime from object with BigInt `value`');
	t.assert.ok(NanoTime.from(temp) !== temp, 'Should return different NanoTime, not point to the same NanoTime');	
});

test('new nanotime', t => {
	const expected = 1002003004n;
	const expectedMinutes = 62003004005n;
	t.assert.strictEqual((new NanoTime('1s 2ms 3μs 4ns')).value, expected, 'Should create new NanoTime from String');
	t.assert.strictEqual((new NanoTime('1m 2s 3ms 4μs 5ns')).value, expectedMinutes, 'Should create new NanoTime from String with minutes');
	t.assert.strictEqual((new NanoTime('1s malformed')).value, 0n, 'Should set value to 0n if value is malformed string');

	t.assert.strictEqual((new NanoTime(1.002003004)).value, expected, 'Should create new NanoTime from Number');
	t.assert.strictEqual((new NanoTime(expected)).value, expected, 'Should create new NanoTime from BigInt');

	t.assert.strictEqual((new NanoTime({})).value, 0n, 'Should set value to 0n if value is unsupported object');
	t.assert.strictEqual((new NanoTime(true)).value, 0n, 'Should set value to 0n if value is boolean');

	var temp = new NanoTime(expected);
	t.assert.ok((new NanoTime(temp)) !== temp, 'Should create new NanoTime from another NanoTime');
	t.assert.strictEqual((new NanoTime(temp)).value, temp.value, 'Should copy value from another NanoTime');
});

test('nanotime.toString', t => {
	var source = 1002003004n;
	var expected = '0m 1s 2ms 3μs 4ns';
	t.assert.strictEqual(NanoTime.from(source).toString(), expected, 'Should output correct string representation when asked to');
	t.assert.strictEqual(`${NanoTime.from(source)}`, expected, 'Should output correct string representation when type coerced');
	t.assert.strictEqual(JSON.stringify(NanoTime.from(source)), `"${expected}"`, 'Should output correct string representation when stringified to JSON');
	t.assert.strictEqual(inspect(NanoTime.from(source)), `'${expected}'`, 'Should output correct string representation when passed to `util.inspect()`');

	source = 62003004005n;
	expected = '1m 2s 3ms 4μs 5ns';
	t.assert.strictEqual(NanoTime.from(source).toString(), expected, 'Should output correct string representation with minutes when asked to');
	t.assert.strictEqual(`${NanoTime.from(source)}`, expected, 'Should output correct string representation with minutes when type coerced');
	t.assert.strictEqual(JSON.stringify(NanoTime.from(source)), `"${expected}"`, 'Should output correct string representation with minutes when stringified to JSON');
	t.assert.strictEqual(inspect(NanoTime.from(source)), `'${expected}'`, 'Should output correct string representation with minutes when passed to `util.inspect()`');
});

test('nanotime.toNumber', t => {
	const source = 1002003004n;
	const expected = 1.002003004;
	t.assert.strictEqual(+NanoTime.from(source), expected, 'Should return correct number representation when type coerced');
	t.assert.strictEqual(NanoTime.from(source).toNumber(), expected, 'Should return correct number representation when asked to');
});