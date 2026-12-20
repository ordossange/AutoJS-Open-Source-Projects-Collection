const gc = require('../../lib/gc.js');
const test = require('node:test');
const v8 = require('node:v8');
const fs = require('node:fs');
const {Session} = require('node:inspector');

test('gc', async t => {
	if (typeof global.Bun !== 'undefined') {
		t.skip('Skipping rest of gc testing with Bun - it does not seem to trigger GC events, even with `--expose-gc` option enabled.');
		return;
	}

	t.assert.strictEqual(typeof gc, 'function', 'Should export a function');

	if (typeof global.gc === 'function') {
		t.assert.strictEqual(global.gc, gc, 'Should export `global.gc` if it was exposed already');
	}
	else {
		t.skip('Should export `global.gc` if it was exposed already');
	}

	var createTest = traces();

	/**
	 * Every V8.GCScavenger run used to give an event of same name.
	 * But it was changed some time ago, and at least in Chrome 114 there's none. Maybe it's optimized and does not do a full run if there's not enough data?
	 * There are two `MinorGC` events, one with `ph` set to "B" and the other set to "E".
	 * Same for V8.GCComactor and `MajorGC` events.
	 * So, instead of checking for `V8.GCScavenger` and `V8.GCComactor` events, we now check for `MinorGC` and `MajorGC` events (each showing up twice per run).
	 */
	await t.test('... without a call', createTest(() => {}, {
		'MajorGC': 0, 
		'MinorGC': 0
	}, '--trace_gc', '--notrace_gc'));

	await t.test('... called without params', createTest(gc, {
		'MajorGC': 2,
		'MinorGC': 0
	}, '--trace_gc', '--notrace_gc'));

	await t.test('... called with `true`', createTest(() => gc(true), {
		'MajorGC': 0,
		'MinorGC': 2
	}, '--trace_gc', '--notrace_gc'));

	await t.test('... called both ways', createTest(() => {gc(),gc(true)}, {
		'MajorGC': 2,
		'MinorGC': 2
	}, '--trace_gc', '--notrace_gc'));
});

function traces () {
	const traceConfig = { includedCategories: ['v8'] };

	function createTest (fn, expected, flagsBefore, flagsAfter) {
		return async function testTraceEvents (t) {		
			if (flagsBefore) {
				v8.setFlagsFromString(flagsBefore);
			}
			const tracedEvents = await run(fn);

			if (flagsAfter) {
				v8.setFlagsFromString(flagsAfter);
			}

			for (var name in expected) {
				t.assert.strictEqual(tracedEvents[name] || 0, expected[name], `Should trigger ${name} event exactly ${expected[name]} time(s)`);
			}
		}
	}

	async function run (fn) {
		const { promise, resolve, reject } = Promise.withResolvers();
		const rawTraceData = [];
		const session = new Session();

		function post(message, data) {
			return new Promise((resolve, reject) => {
				session.post(message, data, (err, result) => {
					if (err)
						reject(new Error(JSON.stringify(err)));
					else
						resolve(result);
				});
			});
		}

		session.connect();
		session.on('NodeTracing.dataCollected', chunk => {
			rawTraceData.push(chunk);
		});
		session.on('NodeTracing.tracingComplete', () => {
			const result = {};

			for (const chunk of rawTraceData) {
				(chunk?.params?.value || []).reduce((r, event) => {
					r[event.name] = (r[event.name] || 0) + 1;
					return r;
				}, result);
			}

			resolve(result);
		});

		await post('NodeTracing.start', { traceConfig });
		fn();
		await post('NodeTracing.stop');

		session.disconnect();

		return promise;
	}

	return createTest;
}
