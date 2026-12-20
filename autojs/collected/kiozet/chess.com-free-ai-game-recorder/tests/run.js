// Runs every test script in this folder; exits non-zero if any fails.
const { spawnSync } = require('child_process');
const path = require('path');
const files = ['test_pgn.js', 'test_analysis.js', 'test_replay.js', 'test_moverefs.js', 'test_openai.js', 'test_engine.js', 'test_stage2.js', 'test_tactics.js', 'check_i18n.js'];
let failed = 0;
for (const f of files) {
  console.log(`\n=== ${f} ===`);
  const r = spawnSync(process.execPath, [path.join(__dirname, f)], { stdio: 'inherit' });
  if (r.status !== 0) { failed++; console.log(`FAILED: ${f}`); }
}
console.log(failed ? `\n${failed} test file(s) failed` : '\nAll tests passed');
process.exit(failed ? 1 : 0);
