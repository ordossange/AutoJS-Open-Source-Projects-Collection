import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import {
  ROLE_PUSH_SOURCES,
  canChat,
  isAdmin,
  loadUsers,
  migrateScopedUsers,
  pushRecipients,
  registerScannerUser,
  removeUser,
  roleOf,
  saveUsers,
  upsertUser,
  usersFile,
  type WeixinUser,
} from "../src/gateway/weixin/permissions";
import {
  loadAccounts,
  pruneAccountsOfUser,
  removeAccount,
  saveAccount,
  weixinAccountFile,
  weixinAccountStateDir,
} from "../src/gateway/weixin/paths";
import { appendPaperTrade, formatPaperTrade, readPaperTrades } from "../src/btc/trade-notify";

describe("微信多用户权限", () => {
  let home: string;
  const originGateway = process.env.XZH_GATEWAY_HOME;
  const originBtc = process.env.XZH_BTC_HOME;

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-wx-perm-"));
    process.env.XZH_GATEWAY_HOME = home;
    process.env.XZH_BTC_HOME = path.join(home, "btc");
  });

  afterEach(() => {
    if (originGateway === undefined) delete process.env.XZH_GATEWAY_HOME;
    else process.env.XZH_GATEWAY_HOME = originGateway;
    if (originBtc === undefined) delete process.env.XZH_BTC_HOME;
    else process.env.XZH_BTC_HOME = originBtc;
    fs.rmSync(home, { recursive: true, force: true });
  });

  const user = (wxid: string, role: WeixinUser["role"], accountId?: string): WeixinUser => ({
    wxid,
    role,
    accountId,
    addedAt: new Date().toISOString(),
  });

  it("角色查询：账号专属优先于通配", () => {
    saveUsers(
      [
        user("wxid_admin", "admin"),
        user("wxid_client", "crm"),
        user("wxid_client", "a", "bot1@im.bot"),
      ],
      home,
    );

    expect(roleOf("wxid_admin", home)).toBe("admin");
    expect(roleOf("wxid_client", home)).toBe("crm");
    // 指定 bot 账号时，专属配置覆盖通配
    expect(roleOf("wxid_client", home, "bot1@im.bot")).toBe("a");
    expect(roleOf("wxid_client", home, "bot2@im.bot")).toBe("crm");
    expect(roleOf("wxid_nobody", home)).toBeNull();
  });

  it("只有 admin / crm 能对话，客户角色是纯推送", () => {
    expect(canChat("admin")).toBe(true);
    expect(canChat("crm")).toBe(true);
    expect(canChat("a")).toBe(false);
    expect(canChat("btc")).toBe(false);
    expect(canChat(null)).toBe(false);
    expect(isAdmin("admin")).toBe(true);
    expect(isAdmin("crm")).toBe(false);
  });

  it("推送分发：A股成交给管理员+A股客户，BTC 同理，巡检只给管理员", () => {
    const users = [
      user("wxid_admin", "admin"),
      user("wxid_chat", "crm"),
      user("wxid_a", "a"),
      user("wxid_btc", "btc"),
    ];
    const wxids = (source: "a" | "btc" | "inspect"): string[] =>
      pushRecipients(source, users).map((target) => target.wxid).sort();

    expect(wxids("a")).toEqual(["wxid_a", "wxid_admin"]);
    expect(wxids("btc")).toEqual(["wxid_admin", "wxid_btc"]);
    // 巡检 / 通知不外发给客户
    expect(wxids("inspect")).toEqual(["wxid_admin"]);
  });

  it("名单为空时回落到登录账号本人（升级后不会一条推送都发不出）", () => {
    expect(pushRecipients("a", [], ["wxid_me"]).map((t) => t.wxid)).toEqual(["wxid_me"]);
    expect(pushRecipients("inspect", [], ["wxid_me"]).map((t) => t.wxid)).toEqual(["wxid_me"]);
  });

  it("用户文件 0600 落盘，upsert / remove 幂等", () => {
    upsertUser({ wxid: "wxid_a", role: "crm", name: "小王" }, home);
    const file = usersFile(home);
    expect(fs.statSync(file).mode & 0o777).toBe(0o600);
    expect(loadUsers(home)).toHaveLength(1);

    // 同 wxid + 同范围 = 更新而不是追加
    upsertUser({ wxid: "wxid_a", role: "a", name: "小王" }, home);
    const users = loadUsers(home);
    expect(users).toHaveLength(1);
    expect(users[0].role).toBe("a");

    expect(removeUser("wxid_a", undefined, home)).toBe(true);
    expect(removeUser("wxid_a", undefined, home)).toBe(false);
    expect(loadUsers(home)).toEqual([]);
  });

  it("多账号：主账号镜像 account.json，追加的账号各自独立", () => {
    saveAccount(
      {
        accountId: "bot1@im.bot",
        token: "t1",
        baseUrl: "https://ilinkai.weixin.qq.com",
        userId: "wxid_me",
        label: "主号",
        savedAt: new Date().toISOString(),
      },
      home,
    );
    saveAccount(
      {
        accountId: "bot2@im.bot",
        token: "t2",
        baseUrl: "https://ilinkai.weixin.qq.com",
        savedAt: new Date().toISOString(),
      },
      home,
    );

    const accounts = loadAccounts(home);
    expect(accounts.map((item) => item.accountId)).toEqual(["bot1@im.bot", "bot2@im.bot"]);
    // 主账号仍然写在历史路径（老命令 / doctor / 测试都读它）
    expect(JSON.parse(fs.readFileSync(weixinAccountFile(home), "utf8")).accountId).toBe(
      "bot1@im.bot",
    );

    // 删掉主账号：镜像文件跟着走，剩下的账号保留
    expect(removeAccount("bot1@im.bot", home)).toBe(true);
    expect(loadAccounts(home).map((item) => item.accountId)).toEqual(["bot2@im.bot"]);
    // 镜像跟着换人而不是消失：删掉主账号后 loadAccount 仍要能拿到剩下的那个
    expect(JSON.parse(fs.readFileSync(weixinAccountFile(home), "utf8")).accountId).toBe(
      "bot2@im.bot",
    );
    expect(fs.existsSync(weixinAccountStateDir("bot1@im.bot", home))).toBe(false);
  });

  it("推送收件人带账号：同一人多个账号只出一条，生效范围会透传", () => {
    const users = [
      user("wxid_boss", "admin"),
      user("wxid_boss", "admin", "bot2@im.bot"),
      user("wxid_client", "a", "bot1@im.bot"),
    ];
    const targets = pushRecipients("a", users);

    // 同一个人只发一份（去重后仍是一条）
    expect(targets.filter((target) => target.wxid === "wxid_boss")).toHaveLength(1);
    // 有「生效范围」的条目优先，直接锁定投递账号，不用挨个试错
    expect(targets.find((target) => target.wxid === "wxid_boss")?.accountId).toBe(
      "bot2@im.bot",
    );
    expect(targets.find((target) => target.wxid === "wxid_client")?.accountId).toBe(
      "bot1@im.bot",
    );
    // 没写范围的人不锁账号，交给频道按「谁认识他」判断
    const wildcard = pushRecipients("inspect", [user("wxid_root", "admin")]);
    expect(wildcard).toEqual([{ wxid: "wxid_root", accountId: undefined }]);
  });

  it("同一微信换绑：旧账号连同游标一起解绑，新账号成为主账号", () => {
    // 这个人之前绑过一个 bot
    saveAccount(
      {
        accountId: "bot_old@im.bot",
        token: "t-old",
        baseUrl: "https://ilinkai.weixin.qq.com",
        userId: "wxid_same",
        label: "旧号",
        savedAt: new Date().toISOString(),
      },
      home,
    );
    // 另一个人的号不能被误删
    saveAccount(
      {
        accountId: "bot_other@im.bot",
        token: "t-other",
        baseUrl: "https://ilinkai.weixin.qq.com",
        userId: "wxid_other",
        savedAt: new Date().toISOString(),
      },
      home,
    );

    const fresh = {
      accountId: "bot_new@im.bot",
      token: "t-new",
      baseUrl: "https://ilinkai.weixin.qq.com",
      userId: "wxid_same",
      savedAt: new Date().toISOString(),
    };

    // 登录流程的顺序：先剪旧号，再保存新号 → 新号直接成为主账号
    const removed = pruneAccountsOfUser("wxid_same", fresh.accountId, home);
    expect(removed.map((account) => account.accountId)).toEqual(["bot_old@im.bot"]);
    saveAccount(fresh, home);

    const accounts = loadAccounts(home).map((account) => account.accountId);
    expect(accounts.sort()).toEqual(["bot_new@im.bot", "bot_other@im.bot"]);
    // 主账号镜像必须还在（否则 doctor 会误报「微信未登录」），指向剩下那个主账号
    expect(JSON.parse(fs.readFileSync(weixinAccountFile(home), "utf8")).accountId).toBe(
      "bot_other@im.bot",
    );
    expect(fs.existsSync(weixinAccountStateDir("bot_old@im.bot", home))).toBe(false);
  });

  it("换绑后「仅旧账号生效」的权限迁到新账号", () => {
    saveUsers(
      [
        user("wxid_boss", "admin"),
        user("wxid_client", "a", "bot_old@im.bot"),
      ],
      home,
    );

    const moved = migrateScopedUsers("bot_old@im.bot", "bot_new@im.bot", home);
    expect(moved).toBe(1);
    expect(loadUsers(home).find((item) => item.wxid === "wxid_client")?.accountId).toBe(
      "bot_new@im.bot",
    );
    // 通配条目不受影响
    expect(loadUsers(home).find((item) => item.wxid === "wxid_boss")?.accountId).toBeUndefined();
    // 空参数不该动任何东西
    expect(migrateScopedUsers("", "bot_new@im.bot", home)).toBe(0);
  });

  it("旧角色 chat 读取时迁移为 crm，并改写文件", () => {
    const file = usersFile(home);
    fs.mkdirSync(path.dirname(file), { recursive: true });
    fs.writeFileSync(
      file,
      JSON.stringify({
        version: 1,
        users: [{ wxid: "wxid_legacy", role: "chat", addedAt: new Date().toISOString() }],
      }),
      "utf8",
    );

    const users = loadUsers(home);
    expect(users).toHaveLength(1);
    expect(users[0].role).toBe("crm");
    // 落盘内容也换成新名字：`xzh wechat` 里再看到的必须是「客户管理」
    const saved = JSON.parse(fs.readFileSync(file, "utf8")) as {
      users: Array<{ role: string }>;
    };
    expect(saved.users[0].role).toBe("crm");
  });

  it("推送订阅由类型表驱动：新增类型只需声明来源", () => {
    // 每种类型「表里声明了什么就收什么」，不需要再改分发逻辑
    for (const role of ["admin", "crm", "a", "btc"] as const) {
      const gains = pushRecipients("a", [user("wxid_x", role)]).map((target) => target.wxid);
      expect(gains.includes("wxid_x")).toBe(ROLE_PUSH_SOURCES[role].includes("a"));
    }

    // 管理员收全部三类
    const admin = [user("wxid_admin", "admin")];
    for (const source of ["a", "btc", "inspect"] as const) {
      expect(pushRecipients(source, admin).map((target) => target.wxid)).toEqual(["wxid_admin"]);
    }
    // 纯推送客户收不到巡检
    const client = [user("wxid_admin", "admin"), user("wxid_client", "a")];
    expect(pushRecipients("inspect", client).map((target) => target.wxid)).toEqual([
      "wxid_admin",
    ]);
  });

  it("扫描新账号：先选的角色直接落到扫码人，已有权限不被覆盖", () => {
    // 全新的人 → 按本次选择的角色写入
    const created = registerScannerUser({ wxid: "wxid_new", role: "btc", name: "客户B" }, home);
    expect(created.outcome).toBe("created");
    expect(roleOf("wxid_new", home)).toBe("btc");
    expect(loadUsers(home)[0].name).toBe("客户B");

    // 已有全局权限 → 保持不变（给账号选角色不该改掉这个人的既有权限）
    saveUsers([user("wxid_boss", "admin")], home);
    const existing = registerScannerUser({ wxid: "wxid_boss", role: "crm" }, home);
    expect(existing.outcome).toBe("existing");
    expect(existing.current).toBe("admin");
    expect(roleOf("wxid_boss", home)).toBe("admin");

    // 服务端没返回 wxid → 只能事后再手动加
    expect(registerScannerUser({ wxid: undefined, role: "a" }, home).outcome).toBe("no-wxid");
    expect(registerScannerUser({ wxid: "   ", role: "a" }, home).outcome).toBe("no-wxid");
  });

  it("模拟盘成交账本可增量读，文案带方向与盈亏", () => {
    appendPaperTrade(
      { kind: "open", symbol: "BTCUSDT", side: "long", qty: 0.01, price: 68000 },
      process.env.XZH_BTC_HOME,
    );
    appendPaperTrade(
      {
        kind: "close",
        symbol: "BTCUSDT",
        side: "long",
        qty: 0.01,
        price: 69000,
        pnl: 10,
      },
      process.env.XZH_BTC_HOME,
    );

    const notes = readPaperTrades(process.env.XZH_BTC_HOME);
    expect(notes).toHaveLength(2);
    expect(formatPaperTrade(notes[0])).toContain("模拟盘 开多 BTCUSDT");
    expect(formatPaperTrade(notes[1])).toContain("盈亏 +10");
  });
});
