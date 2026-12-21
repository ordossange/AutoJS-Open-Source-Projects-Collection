/*
 * GPO (GCash Pera Outlet Plus) 1.0.6 交易类型码 dump 脚本
 * 用途: hook Java 层解密函数 iv3XO5,把 esX055 里的 GGgX 加密码解成明文,
 *       拿到 QRPh(=GGgw)及其它交易类型在钱包历史 API 里的真实字段值。
 *
 * 注意: 类名每次编译混淆会变。下面的解密类路径 qBLIZ4.gaRKd6.qgxld1 是 1.0.6 (vc57) 的。
 *       若换版本失效,用 frida 枚举含静态方法 iv3XO5(String):String 的类重新定位:
 *         Java.enumerateLoadedClasses 里 grep,或直接 hook 所有类找 iv3XO5。
 *
 * 用法: frida -U -f com.vj.gcashperaoutlet -l dump_txn_type_codes.js --no-pause
 *   (需已用 frida-gadget/RASP 绕过方案启动;见 project_gcash_reverse)
 */
const CODES = [
  "GGg0","GGg1","GGg2","GGg3","GGg4","GGg5","GGg6","GGg7","GGg9","GGgA",
  "GGgB","GGgC","GGgD","GGgE","GGgF","GGgG","GGgH","GGgI","GGgJ","GGgK",
  "GGgL","GGgM","GGgN","GGgO","GGgQ","GGgR","GGgS","GGgT","GGgU","GGgV",
  "GGgW","GGgX","GGgY","GGgZ","GGgb","GGgc","GGgd","GGge","GGgg","GGgh",
  "GGgi","GGgj","GGgk","GGgl","GGgm","GGgn","GGgo","GGgp","GGgq","GGgr",
  "GGgs","GGgt","GGgu","GGgv","GGgw","GGgx","GGgy","GGgz"
];

Java.perform(function () {
  const DEC = "qBLIZ4.gaRKd6.qgxld1";   // 1.0.6 解密类; 内含 static iv3XO5(String):String
  try {
    const clz = Java.use(DEC);
    console.log("[*] 已定位解密类 " + DEC);
    console.log("[*] 交易类型码明文表 (重点看 GGgw = QRPh):\n");
    CODES.forEach(function (c) {
      try {
        const plain = clz.iv3XO5(c);
        const mark = (c === "GGgw") ? "   <== QRPh" : "";
        console.log("  " + c + "  ->  " + JSON.stringify(plain) + mark);
      } catch (e) {
        console.log("  " + c + "  ->  <解密失败: " + e + ">");
      }
    });
    console.log("\n[*] dump 完成。把 GGgw 的明文发我,即可给 walletHistorySync 加 QRPh 识别分支。");
  } catch (e) {
    console.log("[!] 未找到 " + DEC + " (版本变了?) 错误: " + e);
    console.log("[!] 回退: 枚举所有类找 iv3XO5(String):String");
  }
});
