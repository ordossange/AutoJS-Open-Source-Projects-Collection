'use strict';

/**
 * 回归测试 · 部署流水线的接线。
 *
 * 这些约束全在 workflow 和 shell 脚本里 —— 改坏了不会有任何代码测试变红,
 * 直到某次真的部署(或真的回滚)时才发现。所以在这里锁住:
 *
 *   1) 生产只部署主机 A,且 workflow 里不许再出现备机的 host secret(T28)
 *   2) deploy_primary 依赖 verify 和 migrate:测试没过、迁移没跑完,不许碰服务器
 *   3) 迁移是独立的单写手 job,排在任何进程重启之前
 *   4) 依赖变动检测存在,且 node_modules 缺失时也会 npm ci
 *   5) 健康检查不许被 `|| true` 吞掉,并且要校验 role
 *   6) report 直接断言(commit / 角色 / jobs_ok / 心跳可读),不是打印出来等人看
 *   7) ecosystem 的角色不能写死,读不到角色时必须落在 standby 这一侧
 *
 * T28 之前这里断言的是"必须打两台、B 先于 A"。备机退出生产之后那些断言全部换成单台 ——
 * 但**没有**放松:每一条都改成了单机上等价的那个判据,而不是删掉。
 *
 * 不需要数据库。对照组:去掉 deploy_primary 的 needs → 用例 2 变红;
 * 把 `secrets.DEPLOY_HOST_STANDBY` 加回 workflow → 用例 1 变红。
 */

const test = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');

const ROOT = path.join(__dirname, '..', '..');
const wf = fs.readFileSync(path.join(ROOT, '.github', 'workflows', 'deploy-paygpo.yml'), 'utf8');
const sh = fs.readFileSync(path.join(ROOT, 'scripts', 'deploy-remote.sh'), 'utf8');

test('生产只部署主机 A:备机的 host secret 不许再出现在 workflow 里', () => {
  // 2026-09-06 起备机 B 退出生产。留着那道"备机地址没配就中止"的守卫的话,
  // B 一退订每次部署都会停在第一步 —— 而修这件事本身又需要一次部署。
  // 断言整份 workflow 里连字面量都不出现:以后有人"顺手加回来"会在这里变红,而不是在某次凌晨部署时。
  assert.ok(!wf.includes('DEPLOY_HOST_STANDBY'),
    'the standby host secret must not come back — a machine that no longer exists must not be able to block a deploy');
  assert.ok(!/^\s{2}deploy_standby:/m.test(wf), 'the standby deploy job must be gone');
  assert.match(wf, /^\s{2}deploy_primary:/m);
  assert.match(wf, /host: \$\{\{ secrets\.DEPLOY_HOST \}\}/);
  assert.match(wf, /DEPLOY_ROLE=primary/);
  // 脚本侧的 standby 分支**要留着**(T29 的测试机要用,且它由 DEPLOY_ROLE 驱动、不传就是 primary),
  // 所以这里只约束 workflow,不约束 scripts/deploy-remote.sh。
  assert.match(sh, /DEPLOY_ROLE:-primary/, 'the host script must still default to primary when no role is passed');
});

test('测试没过、迁移没跑完就不许碰服务器:deploy_primary 依赖 verify 和 migrate', () => {
  const primary = wf.slice(wf.indexOf('  deploy_primary:'));
  const needsLine = primary.split('\n').find((l) => l.trim().startsWith('needs:'));
  assert.ok(needsLine, 'deploy_primary must declare needs');
  assert.match(needsLine, /verify/, 'a red test suite must stop the deploy before it reaches the host');
  assert.match(needsLine, /migrate/,
    'restarting before the migration ran means new code querying columns that do not exist yet');
});

test('每一个碰服务器的 job 都要先确认目标机器是生产机,且在动任何东西之前', () => {
  // 挡的是"目标机器不是我以为的那台":DEPLOY_HOST 改错、复制粘贴串行、以后换机器忘了改。
  // migrate 是**写库**的,打错机器就是在别人的库上跑 DDL —— 所以它也要查,而且要排在 cd 之前。
  // 只断言"有这道检查"是不够的:排在 git reset --hard 后面的护栏已经晚了。
  for (const job of ['migrate', 'deploy_primary']) {
    const start = wf.indexOf(`  ${job}:`);
    assert.ok(start > 0, `${job} must exist`);
    const script = wf.slice(wf.indexOf('script: |', start));
    const guardAt = script.indexOf('/etc/paygpo-environment');
    assert.ok(guardAt > 0 && guardAt < 1200, `${job} must check the environment tag`);
    assert.match(script.slice(guardAt, guardAt + 400), /!= "production"/,
      `${job} must refuse anything that is not the production machine`);
    assert.match(script.slice(guardAt - 200, guardAt + 200), /\|\| echo missing/,
      'an unreadable tag must abort too — an unknown machine is not a machine to deploy to');
    const firstMutation = script.search(/\n\s+(cd \/root\/paygpo|git (fetch|reset)|npm ci|pm2 )/);
    assert.ok(firstMutation > 0 && guardAt < firstMutation,
      `${job}: the environment guard must run before the first cd/git/npm/pm2`);
  }
});

test('迁移是单写手,且排在起进程之前', () => {
  assert.match(sh, /if \[ "\$ROLE" = "primary" \]/, 'migrations must be role-gated');
  const migrateAt = sh.indexOf('npm run migrate');
  const restartAt = sh.indexOf('==> Restart backend');
  assert.ok(migrateAt > 0 && restartAt > 0);
  assert.ok(migrateAt < restartAt, 'migrations must run before any process restart');
  assert.ok(!/npm run migrate.*\|\|\s*true/.test(sh), 'a failing migration must abort the deploy');
});

test('依赖变动检测:变了 / 没装过 / 强制 都会 npm ci', () => {
  assert.match(sh, /git diff --quiet "\$PREV" "\$NOW" -- backend\/package\.json backend\/package-lock\.json/,
    'deps must be compared between the previous and the new commit');
  assert.match(sh, /-d backend\/node_modules/, 'a missing node_modules must also trigger npm ci');
  assert.match(sh, /FORCE_NPM_CI/);
  assert.match(sh, /npm ci/);
});

test('健康检查不被吞掉,并校验 role', () => {
  assert.match(sh, /api\/health/);
  assert.ok(!/curl[^\n]*api\/health[^\n]*\|\|\s*true/.test(sh), 'health check must be able to fail the deploy');
  assert.match(sh, /"role":/, 'health must be checked for the expected role, not just for HTTP 200');
  assert.match(sh, /exit 1/);
  assert.match(sh, /^set -Eeuo pipefail$/m);
});

test('report 不只是打印:HEAD、角色、作业都要断言', () => {
  // 单机之后这一步比两台时更重要:没有第二台可以互相对照,A 自己报的就是全部证据。
  // 两台时代那三条(HEAD 一致 / B 是 standby / B 不跑作业)在单机上没有对应物,
  // 但"HEAD 就是本次部署的 commit""角色是 primary|api""作业真的起来了"三条一条不少。
  const report = wf.slice(wf.indexOf('  report:'));
  assert.match(report, /"\$A_SHA" != "\$EXPECTED_SHA"/, 'the host must be on the commit this run deployed');
  assert.match(report, /'"role":"\(primary\|api\)"'/, 'the public-facing process must report primary/api');
  assert.match(report, /'"jobs_ok":true'/,
    'on a single host the worker is the only dispatcher — jobs_ok must be asserted, not just printed');
  assert.match(report, /exit 1/, 'a mismatch must fail the job, not just print');
  assert.ok(!report.includes('HOST_B'), 'there is no second host any more');
});

test('迁移排在任何机器重启之前:独立 migrate job,部署 job 依赖它', () => {
  // 原来的顺序是 "B 先拿到新代码 → A 那步才跑迁移":带迁移的 PR 会让 B 起来就是坏的。
  assert.match(wf, /^\s{2}migrate:/m, 'a dedicated migrate job must exist');
  const deploy = wf.slice(wf.indexOf('  deploy_primary:'));
  const needsLine = deploy.split('\n').find((l) => l.trim().startsWith('needs:'));
  assert.match(needsLine, /migrate/, 'the deploy must wait for migrations');
  assert.ok(!/DEPLOY_ROLE=\S*\s+.*npm run migrate/.test(sh), 'the host script must not run migrations itself');
  assert.match(sh, /npm run migrate:check/, 'each host must verify there is nothing pending before restarting');
});

test('观察期:静置 + 连续采样 + 回头比 pm2 重启计数,且没有被 || true 吞掉', () => {
  for (const knob of ['DEPLOY_SETTLE_S', 'DEPLOY_SOAK_S', 'DEPLOY_POLL_S']) {
    assert.ok(sh.includes(knob), `${knob} must be tunable`);
  }
  assert.match(sh, /jobs_ok":true/, 'the soak must check jobs_ok, not just HTTP 200');
  assert.match(sh, /"started":/, 'a standby host must be checked for an empty started list');
  assert.match(sh, /pm2_restart_total/, 'restart count must be compared before/after the soak');
  assert.match(sh, /crash-looping/);
  assert.ok(!/observe [^\n]*\|\|\s*true/.test(sh), 'the observation must be able to fail the deploy');
});

test('观察期失败要回滚,而不是只把 job 标红', () => {
  const tail = sh.slice(sh.indexOf('if ! observe'));
  assert.match(tail, /git reset --hard "\$PREV"/, 'a failed observation must roll the host back');
  assert.match(tail, /npm ci/, 'dependencies must be rolled back too');
  assert.match(tail, /observe "\$ROLE rollback"/, 'the rollback itself must be observed');
  assert.match(tail, /exit 1/, 'the job must still fail so a human hears about it');
});

test('重启计数基线必须取在部署自己那次重启之后', () => {
  // 部署自己那次 restart/reload 也会让 pm2 的 restart_time +1(RestartProcessId 与 Reload 两条路径都自增)。
  // 基线取在重启之前 → after 永远大于 base → 每次部署都被判成崩溃循环、走进回滚分支把刚发的代码撤掉。
  const firstRestart = sh.indexOf('\nrestart_backend\n');
  const baseline = sh.indexOf('BASE_RESTARTS="$(pm2_restart_total)"');
  assert.ok(firstRestart > 0 && baseline > 0, 'both the restart and the baseline must exist');
  assert.ok(baseline > firstRestart,
    'the restart-count baseline must be taken AFTER restart_backend, otherwise every deploy looks like a crash loop');

  // 回滚分支里同样的顺序
  const tail = sh.slice(sh.indexOf('if ! observe'));
  const rbRestart = tail.indexOf('restart_backend');
  const rbBase = tail.indexOf('ROLLBACK_BASE="$(pm2_restart_total)"');
  assert.ok(rbRestart > 0 && rbBase > 0);
  assert.ok(rbBase > rbRestart, 'the rollback baseline must be taken after the rollback restart too');
});

test('主机 A 的回滚基准不能取自它自己被 migrate 改过的工作树', () => {
  // migrate 和 deploy_primary 都跑在 DEPLOY_HOST(A)上:migrate 已经把 A 的工作树 reset 到新 SHA,
  // deploy_primary 再 git rev-parse HEAD 读到的就是新 SHA → PREV==NOW → 观察期失败时永远走不到回滚。
  const migrate = wf.slice(wf.indexOf('  migrate:'), wf.indexOf('  deploy_primary:'));
  assert.match(migrate, /printf '%s\\n' "\$PREV_SHA" > \/root\/paygpo\/\.deploy_prev_sha/,
    'the migrate job must record the pre-migration SHA before it resets the working tree');

  const primary = wf.slice(wf.indexOf('  deploy_primary:'), wf.indexOf('  report:'));
  assert.match(primary, /PREV_SHA="\$\(cat \/root\/paygpo\/\.deploy_prev_sha/,
    'deploy_primary must read that recorded SHA, not its own (already reset) HEAD');
  assert.ok(!/PREV_SHA="\$\(git rev-parse HEAD\)"\s*\n\s*echo "==> primary/.test(primary),
    'deploy_primary must not fall back to the reset HEAD as its rollback target');

  const ignore = fs.readFileSync(path.join(ROOT, '.gitignore'), 'utf8');
  assert.match(ignore, /^\.deploy_prev_sha$/m, 'the marker file must be gitignored or git reset --hard deletes it');
});

test('观察期三个旋钮真的传得到远端', () => {
  // 原来 "${DEPLOY_SETTLE_S:-15}" 写在 script 里,是在远端展开的,而远端没有这个变量 —— 旋钮永远调不动。
  for (const knob of ['DEPLOY_SETTLE_S', 'DEPLOY_SOAK_S', 'DEPLOY_POLL_S']) {
    assert.ok(wf.includes(`${knob}: \${{ vars.${knob} }}`), `${knob} must be provided by the workflow`);
  }
  assert.match(wf, /envs: DEPLOY_SHA,DEPLOY_SETTLE_S,DEPLOY_SOAK_S,DEPLOY_POLL_S/,
    'the knobs must be listed in ssh-action envs, otherwise they never reach the host');
});

test('心跳监控自己坏了也要让部署失败', () => {
  // health 里 workers 走 {error} 分支时 jobs_ok 仍是 true(监控不该自己变成故障源),
  // 代价是"看不见 worker 死"变成"看不见监控死",两者一样绿。
  assert.match(sh, /"workers":\{"error"/, 'the soak must reject a health payload whose worker heartbeat is unreadable');
  const report = wf.slice(wf.indexOf('  report:'));
  assert.match(report, /"workers":\{"error"/, 'the report job must check it too');
});

test('ecosystem 不能把角色写死:备机必须起成 standby,读不到角色也是 standby', () => {
  // 这个坏法不在 Node 代码里:ecosystem 把 ROLE 写死 + deploy-remote.sh 两台跑同一段,
  // B 上就会起 paygpo-worker(jobs=true、migrations=true)—— 两台同时派单、同时发回调、并发跑迁移。
  // 改坏了原本不会有任何测试变红,直到某次部署真的把 B 跑成 worker。
  const ecoPath = path.join(ROOT, 'backend', 'ecosystem.config.js');
  const src = fs.readFileSync(ecoPath, 'utf8');
  assert.ok(!/module\.exports\s*=\s*\{\s*\n\s*apps:\s*\[/.test(src),
    'apps must be chosen by role, not exported as one hardcoded list');

  const load = (role) => {
    const prev = process.env.DEPLOY_ROLE;
    if (role === undefined) delete process.env.DEPLOY_ROLE; else process.env.DEPLOY_ROLE = role;
    delete require.cache[require.resolve(ecoPath)];
    const mod = require(ecoPath);
    if (prev === undefined) delete process.env.DEPLOY_ROLE; else process.env.DEPLOY_ROLE = prev;
    delete require.cache[require.resolve(ecoPath)];
    return mod;
  };

  const primary = load('primary');
  assert.deepEqual(primary.apps.map((a) => `${a.name}:${a.env.ROLE}`), ['paygpo-worker:worker', 'paygpo-api:api']);

  const standby = load('standby');
  assert.deepEqual(standby.apps.map((a) => `${a.name}:${a.env.ROLE}`), ['paygpo-backend:standby'],
    'a standby host must not run a worker process');

  // pm2 resurrect(机器重启自动拉起)不带任何环境变量 —— 这时必须落在安全的那一侧
  const unknown = load(undefined);
  assert.deepEqual(unknown.apps.map((a) => a.env.ROLE), ['standby'],
    'with no role available the machine must come up as standby, never as a worker');
});

test('部署脚本把角色落盘并传给 pm2;删旧应用只在主机做;回滚路径不会因为应用不存在而死', () => {
  assert.match(sh, /printf '%s\\n' "\$ROLE" > \.deploy_role/,
    'the role must be persisted for pm2 resurrect, which carries no environment');
  assert.match(sh, /DEPLOY_ROLE="\$ROLE" pm2 startOrReload/,
    'the role must reach the ecosystem file that pm2 evaluates');
  assert.match(sh, /if \[ "\$ROLE" = "primary" \]; then\s*\n\s*pm2 delete paygpo-backend/,
    'only the primary needs the old single-process app removed; deleting it on standby is a self-inflicted outage');
  assert.match(sh, /pm2 describe paygpo-backend/,
    'the fallback branch must check the app exists — pm2 restart on a missing app returns non-zero and set -e kills the rollback');
});

test('回滚到没有 ecosystem 的版本时,先清掉拆分出来的两个应用再起单进程', () => {
  // 回滚跨过 ecosystem 落地那个 commit 时(也就是首次部署拆分的那一次,恰好最需要回滚能用),
  // paygpo-api 还占着 3900:不先删,新起的 paygpo-backend 会 EADDRINUSE 崩溃重启,
  // 而健康检查打到的是还活着的 paygpo-api(内存里是新代码),看起来还是健康的。
  // 这段逻辑在 shell 里,改坏了 Node 侧不会有任何测试变红,直到某次真的要回滚。
  const fn = sh.slice(sh.indexOf('restart_backend() {'), sh.indexOf('pm2_restart_total() {'));
  const elseAt = fn.indexOf('\n  else');
  assert.ok(elseAt > 0, 'restart_backend must still have the no-ecosystem fallback branch');
  const elseBranch = fn.slice(elseAt);

  const deleteAt = elseBranch.indexOf('pm2 delete paygpo-api paygpo-worker');
  assert.ok(deleteAt > 0, 'the fallback must remove the split apps before starting the single-process one');
  assert.match(elseBranch.slice(deleteAt, deleteAt + 120), /2>\/dev\/null \|\| true/,
    'pm2 delete returns non-zero when the apps are absent, and the script runs under set -e');

  for (const starter of ['pm2 restart paygpo-backend', 'pm2 start src/server.js']) {
    const at = elseBranch.indexOf(starter);
    assert.ok(at > 0, `${starter} must exist in the fallback`);
    assert.ok(deleteAt < at, `port 3900 must be freed before ${starter}`);
  }

  // 反过来:startOrReload 那条分支不许跟着删 —— 那正是 startOrReload 要避免的"删了再建"
  const ecoBranch = fn.slice(0, elseAt);
  assert.ok(!ecoBranch.includes('pm2 delete paygpo-api'),
    'the startOrReload path must not delete the split apps — that is exactly what startOrReload avoids');
});

// ── T30:测试机那份 workflow 的接线 ─────────────────────────────────────────────
// 它是独立的一份文件,和生产那份互不牵连 —— 所以也要独立锁住。这里的每一条都对应
// 一种"改坏了不会有任何测试变红,直到某次真的把测试流程打到生产上"的情况。
const wfTest = fs.readFileSync(path.join(ROOT, '.github', 'workflows', 'deploy-test.yml'), 'utf8');

test('测试部署绝不能被 main 触发', () => {
  // 先把注释剥掉再断言:注释里就写着"绝不能加 main",拿原文匹配会被自己的说明文字骗过去。
  const on = wfTest.slice(wfTest.indexOf('\non:'), wfTest.indexOf('\npermissions:'))
    .split('\n').map((l) => l.replace(/#.*$/, '')).join('\n');
  assert.match(on, /branches: \[test\]/, 'the test deploy is driven by the test branch');
  assert.match(on, /workflow_dispatch:/);
  assert.ok(!/\bmain\b/.test(on),
    'main must never trigger the test deploy — that would wire the test machine onto production commits');
});

test('两个并发组必须分开,且测试的那个可以互相取消', () => {
  // 2026-09-06 撞过一次:PR 验证和生产部署共用一个组,9 个 PR 里 5 个 CI 被取消、2 个从来没跑过。
  assert.match(wfTest, /group: paygpo-test-deploy/);
  assert.match(wfTest, /cancel-in-progress: true/);
  assert.ok(!wfTest.includes('paygpo-production-deploy'),
    'the test workflow must not share the production concurrency group');
  assert.match(wf, /paygpo-production-deploy/, 'production keeps its own group');
});

test('环境标记检查必须排在任何 git / npm / pm2 之前', () => {
  // 光靠"填对 secret"不够:填错一个字符就可能把测试流程打到生产机上,而这种错误只会犯一次。
  // 关键不只是"有这道检查",而是它**在动任何东西之前** —— 检查排在 git reset 后面等于没有。
  const script = wfTest.slice(wfTest.indexOf('          script: |'));
  const guardAt = script.indexOf('/etc/paygpo-environment');
  assert.ok(guardAt > 0, 'the environment tag must be checked');
  assert.match(script.slice(guardAt, guardAt + 400), /!= "test"/, 'anything but "test" must abort');
  assert.match(script.slice(guardAt, guardAt + 400), /exit 1/);
  assert.match(script.slice(guardAt - 200, guardAt + 200), /\|\| echo missing/,
    'an unreadable tag must abort too — an unknown machine is not a machine to deploy to');

  const firstMutation = script.search(/\n\s+(git (fetch|reset)|npm ci|pm2 (delete|startOrReload))/);
  assert.ok(firstMutation > 0, 'the deploy script must actually do something');
  assert.ok(guardAt < firstMutation,
    'the environment guard must run BEFORE the first git/npm/pm2 — a guard after git reset --hard has already lost');
});

test('测试部署不许回落到生产的 host secret', () => {
  // 回落一次就是把 test 分支发到生产上。没配 DEPLOY_HOST_TEST 就该明确失败,不该"退而求其次"。
  // 判据是"有没有**引用**",所以只看 ${{ ... }} 里的表达式,并且先把空格规范化:
  //   - 直接在全文里搜 `secrets.DEPLOY_HOST` 会被注释和 echo 文案骗到(它们正是在说"不要用它");
  //   - 搜 `secrets.DEPLOY_HOST }}` 又对空格敏感,多打一个空格就绕过去了 ——
  //     写这条断言时的对照组真的这么绕过了一次。
  const refs = [...wfTest.matchAll(/\$\{\{([^}]*)\}\}/g)].map((m) => m[1].replace(/\s+/g, ''));
  const leaked = refs.filter((r) => /^secrets\.DEPLOY_(HOST|USER|PORT|SSH_KEY)$/.test(r));
  assert.deepEqual(leaked, [],
    `the test workflow references production deploy secrets: ${leaked.join(', ')} — ` +
    'falling back to them once means shipping the test branch to production');
  assert.match(wfTest, /secrets\.DEPLOY_HOST_TEST/);
  assert.match(wfTest, /-z "\$\{\{ secrets\.DEPLOY_HOST_TEST \}\}"/,
    'an unset test host must abort with a readable message, not a confusing ssh error');
});

test('测试机没有观察期自动回滚(有意如此)', () => {
  // 测试机的目的就是让它坏:坏了要能停在坏状态上看日志,而不是被脚本悄悄换回上一版。
  assert.ok(!wfTest.includes('git reset --hard "$PREV'),
    'the test machine must not roll itself back');
  assert.ok(!wfTest.includes('deploy-remote.sh'),
    'the test deploy must not reuse the production host script — tuning the test flow would then edit the production path');
  assert.match(wfTest, /npm test/, 'but bad code should still be caught before it costs a deploy');
});
