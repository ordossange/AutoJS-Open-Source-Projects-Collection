const test = require('../test');
const skip = require('../skip');
const todo = require('../todo');

const MUL = 100000;

test(sync1, {reporters: ['tap?out=./reports/example1.txt']}, onReport);
test(async1);
test(generator1);
skip('sync1skipped', sync1, {reporters: ['tap?out=./reports/example1.txt']});
todo(callback1ToDo);
todo(callback2ToDoException);
test(callback3, {reporters: ['json?out=./reports/example1.json']});

/* eslint-disable jsdoc/require-jsdoc */
function sync1 () {
	return Math.random() * MUL;
}

/* eslint-disable require-await */
async function async1 () {
	return Math.random() * MUL;
}
/* eslint-enable require-await */

function * generator1 () {
	while (true) {
		yield Math.random() * MUL;
	}
}

function callback1ToDo (done) {
	done(new Error('Intentional Test Error'));
}

function callback2ToDoException (done) { // eslint-disable-line no-unused-vars
	throw new Error('Intentional Test Exception');
}

function callback3 (done) {
	done(null, Math.random() * MUL);
}

function onReport (reports) {
	console.log(`Callback reporter called with ${reports.length} reports:`, reports);
}
