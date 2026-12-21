'use strict';
// 诊断:某 GPO 账号(按手机号或账号id)当前实际会用哪个代理、为什么没用你换的新代理。
// 用法(在网关服务器 backend 目录):  node diag_proxy.js <mobile_no 或 id>
// 只读,不改任何数据。会脱敏代理密码。
require('dotenv').config();
const pool = require('./src/config/db');
const resolver = require('./src/utils/proxyResolver');

const mask = (u) => u ? String(u).replace(/\/\/[^@/]*@/, '//***@') : u;

(async () => {
  const arg = process.argv[2];
  if (!arg) { console.log('用法: node diag_proxy.js <mobile_no 或 账号id>'); process.exit(1); }
  const byId = /^\d+$/.test(arg) && arg.length < 8;
  const [[acc]] = await pool.execute(
    `SELECT a.id, a.mobile_no, a.status, a.proxy_id, a.gpo_session_at,
            a.last_used_at, a.updated_at,
            p.id AS p_id, p.host, p.port, p.proxy_type, p.username, p.provider,
            p.status AS p_status, p.last_check_ok, p.last_checked_at, p.updated_at AS p_updated_at
       FROM gpo_protocol_accounts a
       LEFT JOIN ip_proxies p ON p.id=a.proxy_id
      WHERE ${byId ? 'a.id=?' : 'a.mobile_no=?'} LIMIT 1`, [arg]);
  if (!acc) { console.log('找不到账号:', arg); process.exit(1); }

  const dynamic = /-(sessid|session)-/.test(acc.username || '');
  console.log('\n=== 账号 ===');
  console.log(`  id=${acc.id} mobile=${acc.mobile_no} status=${acc.status}`);
  console.log(`  gpo_session_at=${acc.gpo_session_at || 'NULL(离线!)'}  → ${acc.gpo_session_at ? '在线' : '离线 → resolveProxyForMobile 会先自动 failover(可能覆盖你手动绑的代理)'}`);
  console.log(`  account.updated_at=${acc.updated_at}`);

  console.log('\n=== 账号当前绑定的代理(proxy_id=' + acc.proxy_id + ') ===');
  if (!acc.p_id) {
    console.log('  ⚠️ proxy_id 指向的 ip_proxies 行不存在/已删 → 会触发 failover 另选');
  } else {
    console.log(`  ip_proxies#${acc.p_id}  ${acc.proxy_type}://${acc.host}:${acc.port}`);
    console.log(`  username=${acc.username}  ${dynamic ? '(动态:换代理只轮换 sessid、host 不变)' : '(静态)'}`);
    console.log(`  provider=${acc.provider}  proxy.status=${acc.p_status}  last_check_ok=${acc.last_check_ok}  last_checked_at=${acc.last_checked_at}`);
    console.log(`  proxy.updated_at=${acc.p_updated_at}`);
    if (acc.p_status !== 'active') console.log('  ⚠️ 该代理 status != active → resolveProxy 返回 null → 会 failover 另选!');
  }

  console.log('\n=== 实际解析结果(resolveProxyForMobile 真跑一次) ===');
  const resolved = await resolver.resolveProxyForMobile(acc.mobile_no).catch(e => ({ _err: e.message }));
  if (resolved && resolved._err) console.log('  解析出错:', resolved._err);
  else if (!resolved) console.log('  解析为 null(无可用代理)');
  else {
    console.log(`  实际会用: ${mask(resolved.url)}  (host=${resolved.host}:${resolved.port} type=${resolved.type})`);
    if (acc.host && resolved.host !== acc.host)
      console.log(`  ⚠️ 与绑定代理的 host 不同(${acc.host} → ${resolved.host}) = failover/降级 borrow 覆盖了绑定!`);
    else
      console.log('  ✓ 与绑定代理 host 一致');
  }

  // 换代理后是否又被 failover 改回?对比 proxy_id 是否变化
  const [[after]] = await pool.execute(`SELECT proxy_id FROM gpo_protocol_accounts WHERE id=?`, [acc.id]);
  if (after.proxy_id !== acc.proxy_id)
    console.log(`\n⚠️ 解析过程中 account.proxy_id 从 ${acc.proxy_id} 被改为 ${after.proxy_id} = 自动 failover 重绑了代理(你的手动选择被覆盖)`);

  console.log('\n=== 结论提示 ===');
  if (!acc.gpo_session_at) console.log('  · 账号离线 → 每次都会先 failover;若为静态代理会重绑 proxy_id,手动换的代理留不住。先让账号成功登录/在线,或改代码让手动代理优先。');
  if (dynamic) console.log(`  · 动态代理(${acc.provider||'?'}):换代理=同 host 轮换 sessid,host 恒为该网关。若认证失败要改的是该代理商用户名/密码本身,不是换 host。`);
  await pool.end?.().catch(()=>{});
  process.exit(0);
})().catch(e => { console.error(e); process.exit(1); });
