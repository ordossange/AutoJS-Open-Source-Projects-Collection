const createReport = require('../createReport.js');
const gc = require('../gc.js');

/**
 * @private
 * @module pete/lib/runs/_collector
 */
module.exports = createCollector;

/**
 * Create runner that will call target function until one of following happens:
 * - real time (in nanoseconds) passed is equal or more than `options.limitRealTime` value
 * - sum of nanoseconds it took to run target function is equal or more than `options.limitCPUTime` value
 * - number of times target function was called is equal or more than `options.limitSamples` value
 * After that, it will report results and close reporter.
 *
 * Target function has to accept a single argument: callback function.
 * It should call it, after it's done doing whatever it needs to.
 * If something's wrong, it should pass Error to callback function as its first argument.
 *
 * At least a single run will be called. Run that exceeds any of the limits is not taken into account.
 * So if runner stops after just a single run, and that run exceeds the limits, no reasult is accounted for.
 *
 * @private
 * @alias module:pete/lib/runs/_collector
 * @param {module:pete/lib/runner~run} fn
 * @param {object}                     options
 * @param {object}                     [options.limitRealTime]
 * @param {object}                     [options.limitCPUTime]
 * @param {object}                     [options.limitSamples]
 * @param {object}                     state
 * @return {module:pete/lib/runner~run}
 */
function createCollector (fn, options, state) {
	var report;
	var warmup = new WarmupState();

	/**
	 * @private
	 * @param {Error} [err]
	 */
	function runDone (err) {
		const now = process.hrtime.bigint();

		if (!report) {
			console.error(new Error('`reportSample` called after Runner was finished'));
			return;
		}

		/*
		 * `Sync` updates `finished` to omit time needed to call this `runDone` function.
		 * Rest types of run does not do that, in which case `finished` will be older than `current`.
		 */
		if (state.finished < state.current) {
			state.finished = now;
		}

		// We start counting time from the start of first run.
		if (!state.started) {
			state.started = state.current;
		}

		state.totalCPUTime += state.finished - state.current;
		state.samplesCount++;

		if (err) {
			state.error = err;
		}
		else if (state.samplesCount >= options.limitSamples) {
			// Finish
		}
		else if (state.totalCPUTime >= options.limitCPUTime) {
			// Finish
		}
		else if (state.finished - state.started >= options.limitRealTime) {
			// Finish
		}
		else {
			state.hdr.record(Math.max(1, Number(state.finished - state.current)));
			process.nextTick(run);
			// Continue
			return;
		}

		/*
		 * No need to update it every time, so we update it after we know there's no
		 * another loop in current phase (warmup or regular).
		 */
		state.totalRealTime = state.finished - state.started;

		if (!warmup.done) {
			report(err, createReport(options, state));
			warmup.stop(options, state);
			process.nextTick(run);
			// Continue
			return;
		}

		report(err, createReport(options, state));
		report();
		report = null;
	}

	/**
	 * @private
	 */
	function run () {
		fn(runDone);
	}

	/**
	 * @private
	 * @param {module:pete/lib/getReporters~report} r
	 */
	return function collect (r) {
		if (report) {
			report(new Error('Previous report is not finished yet.'), createReport(options, state));
			report();
			return;
		}

		report = r;

		if (!warmup.done) {
			warmup.start(options, state);
		}

		run();
	};
}

/**
 * @private
 */
function WarmupState () {
	this.done = false;
	this.mode = '';
	this.limit = 0;
	this.runType = '';
}

WarmupState.prototype.start = function start (options, state) {
	this.done = false;
	this.limit = options.limitSamples;
	this.mode = state.mode;
	this.runType = state.runType;

	if (!options.warmupSamples) {
		this.done = true;
		return;
	}

	options.limitSamples = options.warmupSamples || 0;
	state.mode = 'warmup';
};

WarmupState.prototype.stop = function stop (options, state) {
	this.done = true;
	options.limitSamples = this.limit;
	state.reset();
	state.mode = this.mode;
	state.runType = this.runType;
	gc(true);
};
