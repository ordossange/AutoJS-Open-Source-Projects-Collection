const runExamples = require('../../../examples/index.js');
const jsonReporter = require('../../../lib/reporters/json.js');
const path = require('node:path');
const test = require('node:test');
const run = require('../../../test.js');
const fs = require('node:fs');

const QUARTER_SECOND = 250;

async function generateResults (filePath) {
	const { promise, resolve, reject } = Promise.withResolvers();
	runExamples({
		limitRealTime: QUARTER_SECOND,
		exitOnError  : false,
		reporters    : [jsonReporter({out: filePath, callback: resolve})]
	});
	return promise;
}

async function generateEcho (sourceFilePath, destinationFilePath) {
	const { promise, resolve, reject } = Promise.withResolvers();
	run(sourceFilePath, {
		limitRealTime: QUARTER_SECOND,
		exitOnError  : false,
		reporters    : [jsonReporter({out: destinationFilePath, callback: resolve})]
	});
	return promise;
}

test('runs:echo', async t => {
	const sourceFilePath = './reports/test-echo-source.json';
	const destinationFilePath = './reports/test-echo-result.json';

	await generateResults(sourceFilePath);
	const expectedData = fs.readFileSync(sourceFilePath, 'utf8');

	await generateEcho(sourceFilePath, destinationFilePath);
	const actualData = fs.readFileSync(destinationFilePath, 'utf8');

	t.assert.ok(expectedData, 'Data should not be empty');
	t.assert.ok(actualData, 'Echoed data should not be empty');
	t.assert.strictEqual(actualData, expectedData, 'Echoed data should be the same');
});