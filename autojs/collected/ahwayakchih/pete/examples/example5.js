/*
 * This example shows that regular, simple, "raw" scripts can also be benchmarked,
 * it's just that, unless they post messages to controlling `fork` runner,
 * they will be timed for the whole process (including starting a fork-ed run).
 */

const MUL = 100000;

for (var i = 3000000; i > 0; i--) {
	syncRaw();
}

/* eslint-disable jsdoc/require-jsdoc */
function syncRaw () {
	return Math.random() * MUL;
}
