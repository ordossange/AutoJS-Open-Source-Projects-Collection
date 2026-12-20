const path = require('node:path');
const test = require('../test');

/**
 * @private
 */
const HALF_SECOND = 500;

/**
 * @private
 */
module.exports = runAllExamples;

/**
 * @private
 * @param {object} options used for each of the example tests
 */
function runAllExamples (options) {
	test(path.join(__dirname, 'example1.js'), options);
	test(path.join(__dirname, 'example2.js'), options);
	test(path.join(__dirname, 'example3.js'), options);
	test(path.join(__dirname, 'example4.js'), options);
	test(path.join(__dirname, 'example5.js'), options);
}

if (require.main === module) {
	runAllExamples({
		limitRealTime: HALF_SECOND,
		exitOnError  : false,
		reporters    : ['tap?out=./reports/examples.txt']
	});
}
