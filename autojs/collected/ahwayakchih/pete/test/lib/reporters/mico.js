const runExamples = require('../../../examples/index.js');
const micoReporter = require('../../../lib/reporters/mico.js');
const path = require('node:path');
const test = require('node:test');
const run = require('../../../test.js');
const fs = require('node:fs');

const QUARTER_SECOND = 250;

async function generateMiCo (sourceFilePath, destinationFilePath) {
	const { promise, resolve, reject } = Promise.withResolvers();
	run(sourceFilePath, {
		limitRealTime: QUARTER_SECOND,
		exitOnError  : false,
		reporters    : [micoReporter({out: destinationFilePath, callback: resolve})]
	});
	return promise;
}

test('reporters:mico', async t => {
	const sourceFilePath = path.join(module.path, 'data', 'examples.json');
	const sourceData = fs.readFileSync(sourceFilePath, 'utf8');
	t.assert.ok(sourceData, `Source data at '${sourceFilePath}' should not be empty`);

	const destinationFilePath = './reports/test-mico-result.json';

	await generateMiCo(sourceFilePath, destinationFilePath);
	const actualData = fs.readFileSync(destinationFilePath, 'utf8');

	const expectedFilePath = path.join(module.path, 'data', 'examples-mico.txt');
	const expectedData = fs.readFileSync(expectedFilePath, 'utf8');
	t.assert.ok(expectedData, `Expected data at '${expectedFilePath}' should not be empty`);

	t.assert.strictEqual(actualData, expectedData, 'MiCo output should be the same');
});