const fnParser = require('../../lib/fn-params.js');
const test = require('node:test');

test('fnParser', t => {
	t.assert.strictEqual(typeof fnParser, 'function', 'Should export function');

	cases.forEach(fn => {
		t.assert.strictEqual(fnParser(fn).join(','), fn({one: {two: {two1: 21, two2: 22}}, two: 2}, [0, {}]), fn.toString());
	});
});

const cases = [
	() => '',
	one => 'one',
	(one, ...rest) => 'one,rest',
	(one = 1, ...rest) => 'one,rest',
	(one, two) => 'one,two',
	(one = 1, two) => 'one,two',
	(one = 1, two, ...rest) => 'one,two,rest',
	(one, two = 2) => 'one,two',
	(one = 1, two = 2) => 'one,two',
	({one: aliased}) => 'aliased',
	({one: aliased} = {one: 1}) => 'aliased',
	({one: {two: aliased}} = {one: {two: 1}}) => 'aliased',
	(one, [three]) => 'one,three',
	(one, [three, four] = []) => 'one,three,four',
	(one, [three, four=()=>4] = []) => 'one,three,four',
	// And something from nightmares for the end ;)
	({one, two: {two1, two2: tutu}, tri: foo} = {one: 1, two: dummy()}, [three, {four}] = [], five = 5, six, ...rest) => 'one,two1,tutu,foo,three,four,five,six,rest'
];
