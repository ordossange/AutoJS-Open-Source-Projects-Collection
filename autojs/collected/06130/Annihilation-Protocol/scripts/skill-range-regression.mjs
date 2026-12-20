#!/usr/bin/env node
// 技能范围回归：专用服 + AutoJS 已启动时运行。
// 用法：node scripts/skill-range-regression.mjs
// 验证 operator_guard（SINGLE）在基础范围外、debug_range_up +1 后命中冻结前的近距离敌人。
// 注意：本脚本会改 run-server 的 annihilation_protocol:battle 关卡状态；只用于测试世界。

const endpoint = process.env.AUTOJS_URL || "http://127.0.0.1:25585/mcp";
const dimension = "annihilation_protocol:battle";
let sequence = 0;

async function callTool(name, args) {
  const response = await fetch(endpoint, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      jsonrpc: "2.0",
      id: ++sequence,
      method: "tools/call",
      params: { name, arguments: args }
    })
  });
  const json = await response.json();
  if (json.error) {
    throw new Error("MCP error: " + JSON.stringify(json.error));
  }
  if (!json.result || json.result.isError) {
    throw new Error("AutoJS error: " + JSON.stringify(json.result));
  }
  return json.result;
}

async function evalServer(code) {
  const result = await callTool("eval_js", { side: "server", code, timeout_ms: 15000 });
  const text = result.content && result.content[0] && result.content[0].text;
  if (!text) {
    throw new Error("AutoJS returned no text: " + JSON.stringify(result));
  }
  let payload;
  try {
    payload = JSON.parse(text);
  } catch (error) {
    throw new Error("AutoJS returned non-JSON: " + text);
  }
  if (!payload.ok) {
    throw new Error("AutoJS evaluation failed: " + payload.error);
  }
  return payload.value;
}

function sleep(ms) {
  return new Promise(resolve => setTimeout(resolve, ms));
}

async function waitFor(label, predicate, timeoutMs = 10000) {
  const deadline = Date.now() + timeoutMs;
  let last = null;
  while (Date.now() < deadline) {
    last = await current();
    if (predicate(last)) {
      return last;
    }
    await sleep(100);
  }
  throw new Error(label + " timed out; last state: " + JSON.stringify(last));
}

const COMMON = [
  "var srv=AutoJS.server();",
  "var battle=null;",
  "var it=srv.getAllLevels().iterator();",
  "while(it.hasNext()){var l=it.next(); if(String(l.dimension)==='" + dimension + "') battle=l;}",
  "var SM=Java.loadClass('org.lingZero.runtime.SessionManager');",
  "var s=SM.ensureSession(battle);",
  "var reg=Java.loadClass('org.lingZero.runtime.LevelRegistry').of(srv);",
  "var rec=reg.byDimension(battle.dimension);"
].join("\n");

const CURRENT = COMMON + [
  "var enemies=[]; var ei=s.loadedEnemies().iterator();",
  "while(ei.hasNext()){var e=ei.next(); enemies.push({hp:e.getHealth(), x:e.blockPosition().getX(), y:e.blockPosition().getY(), z:e.blockPosition().getZ()});}",
  "var operators=[]; var oi=s.loadedOperators().iterator();",
  "while(oi.hasNext()){var o=oi.next(); operators.push({defId:String(o.getDefId()), mods:o.activeAttackModifiers().size()});}",
  "var skills=[]; var si=s.skillStates().iterator();",
  "while(si.hasNext()){var k=si.next(); skills.push({id:String(k.skillId()), active:k.activeUntilTick(), cooldown:k.cooldownUntilTick()});}",
  "JSON.stringify({state:String(rec.state()), enemies:enemies, operators:operators, skills:skills, ticks:s.levelTicks()});"
].join("\n");

async function current() {
  return JSON.parse(await evalServer(CURRENT));
}

const SETUP = COMMON + [
  "battle.setChunkForced(0,0,true); battle.setChunkForced(1,0,true); battle.getChunk(0,0);",
  "var src=new JavaAdapter(Java.loadClass('net.minecraft.commands.CommandSource'), {",
  "  sendSystemMessage:function(x){}, acceptsSuccess:function(){return true;}, acceptsFailure:function(){return true;}, shouldInformAdmins:function(){return false;}",
  "});",
  "var cmd=function(c){ srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSource(src), c); };",
  "cmd('execute in " + dimension + " run ap reset');",
  "cmd('execute in " + dimension + " run ap config setspawn 0 1 0');",
  "cmd('execute in " + dimension + " run ap config setgate 100 1 0');",
  "cmd('execute in " + dimension + " run ap region fill 0 1 0 100 1 10');",
  "for(var x=0;x<=100;x++){cmd('execute in " + dimension + " run ap path add '+x+' 1 0');}",
  "cmd('execute in " + dimension + " run setblock 0 1 1 annihilation_protocol:deploy_tile');",
  "cmd('execute in " + dimension + " run ap start 1 1');",
  "'setup';"
].join("\n");

const POSITION_DEPLOY = COMMON + [
  "var src=new JavaAdapter(Java.loadClass('net.minecraft.commands.CommandSource'), {",
  "  sendSystemMessage:function(x){}, acceptsSuccess:function(){return true;}, acceptsFailure:function(){return true;}, shouldInformAdmins:function(){return false;}",
  "});",
  "var cmd=function(c){ srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSource(src), c); };",
  "cmd('execute in " + dimension + " run ap pause');",
  "var es=s.loadedEnemies(); if(es.size()>0){es.get(0).setPos(1.5,1.0,0.5);}",
  "cmd('execute in " + dimension + " run setblock 0 1 1 annihilation_protocol:deploy_tile');",
  "cmd('execute in " + dimension + " run ap deploy debug operator_guard 0 1 1');",
  "cmd('execute in " + dimension + " run ap resume');",
  "'positioned';"
].join("\n");

const REPOSITION = COMMON + [
  "var src=new JavaAdapter(Java.loadClass('net.minecraft.commands.CommandSource'), {",
  "  sendSystemMessage:function(x){}, acceptsSuccess:function(){return true;}, acceptsFailure:function(){return true;}, shouldInformAdmins:function(){return false;}",
  "});",
  "var cmd=function(c){ srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSource(src), c); };",
  "cmd('execute in " + dimension + " run ap pause');",
  "var es=s.loadedEnemies(); if(es.size()>0){es.get(0).setPos(1.5,1.0,0.5);}",
  "cmd('execute in " + dimension + " run ap resume');",
  "'repositioned';"
].join("\n");

const REPOSITION_CAST = REPOSITION.replace(
  "cmd('execute in " + dimension + " run ap resume');",
  "cmd('execute in " + dimension + " run ap resume');\ncmd('execute in " + dimension + " run ap debug skill cast operator_guard debug_range_up');"
);

function assert(condition, message) {
  if (!condition) {
    throw new Error(message);
  }
}

async function main() {
  console.log("skill-range-regression: " + endpoint);
  await evalServer(SETUP);
  await waitFor("level running + enemy spawned", state =>
    state.state === "RUNNING" && state.enemies.length === 1);
  await evalServer(POSITION_DEPLOY);
  const loaded = await waitFor("operator loaded", state => state.operators.length === 1);

  // 基础 SINGLE 打不到 (1,0,-1)；这段时间敌人即使移动也还在基础范围外。
  await evalServer(REPOSITION);
  await sleep(300);
  const before = await current();
  assert(before.enemies.length === 1, "expected one enemy before skill");
  assert(before.enemies[0].hp === 800, "base SINGLE must not hit enemy at offset (1,0,-1)");

  await evalServer(REPOSITION_CAST);
  const after = await waitFor("skill hit", state =>
    state.enemies.length === 1 && state.enemies[0].hp < 800, 3000);
  assert(after.operators.length === 1 && after.operators[0].mods >= 1,
    "debug_range_up should attach at least one AttackModifier");
  assert(after.skills.some(skill => skill.id === "debug_range_up" && skill.active > after.ticks),
    "debug_range_up should be active after cast");

  console.log(JSON.stringify({
    result: "PASS",
    beforeHp: before.enemies[0].hp,
    afterHp: after.enemies[0].hp,
    operatorMods: after.operators[0].mods,
    skillActiveUntil: after.skills.find(skill => skill.id === "debug_range_up").active,
    levelTicks: after.ticks
  }, null, 2));
  await evalServer(COMMON + "var src=new JavaAdapter(Java.loadClass('net.minecraft.commands.CommandSource'), {sendSystemMessage:function(x){}, acceptsSuccess:function(){return true;}, acceptsFailure:function(){return true;}, shouldInformAdmins:function(){return false;}}); srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack().withSource(src), 'execute in " + dimension + " run ap reset'); 'reset';");
}

main().catch(error => {
  console.error("skill-range-regression: FAIL");
  console.error(error.stack || error.message);
  process.exitCode = 1;
});
