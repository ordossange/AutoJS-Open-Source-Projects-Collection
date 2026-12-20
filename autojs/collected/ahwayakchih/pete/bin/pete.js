#!/usr/bin/env node

const mri = require('mri');
const test = require('../test.js');
const RunOptions = require('../lib/RunOptions.js');

/**
 * @private
 * @see {@link https://nodejs.org/api/process.html#process_process_argv}
 */
const files = mri(process.argv.slice(2))._; // eslint-disable-line no-magic-numbers
const hasFiles = files && files.length > 0;

if (process.stdin.isTTY && !hasFiles) {
	/* eslint-disable prefer-named-capture-group */
	const config = new RunOptions();
	const blocks = {};
	console.log(config
		.helpText()
		// Remove example blocks first, so we don't mess them up
		.replace(/```([a-z]+)\n+([\w\W]+?)\n+```/g, (_, type, txt) => {
			blocks[type] = blocks[type] || [];
			blocks[type].push(txt);
			return `[!block:${type}:${blocks[type].length - 1}]`;
		})
		// Drop "-" from list of args
		.replace(/\n-\s/g, () => '\n   ')
		// Embolden Markdown stuff
		.replace(/\*\*([^*]+?)\*\*/g, (_, bold) => `\u001b[7;1m${bold}\u001b[0m`)
		// Italicize Markdown stuff
		.replace(/[^\\]\*([^*]+?)\*/g, (_, italic) => `\u001b[1m${italic}\u001b[0m`)
		// Drop escapes of Markdown stuff
		.replace(/[\\]([*]+)/g, (_, stars) => `${stars}`)
		// Bring back text outputs
		.replace(/\[!block:([a-z]+):(\d+)\]/g, (_, type, index) => {
			if (type === 'sh') {
				// Stylize shell commands
				return `\u001b[1m${blocks[type][index]}\u001b[0m`;
			}

			return `${blocks[type][index]}`;
		}));
	/* eslint-enable prefer-named-capture-group */
	process.exit(); // eslint-disable-line no-process-exit
}

files.forEach(name => test(name));
