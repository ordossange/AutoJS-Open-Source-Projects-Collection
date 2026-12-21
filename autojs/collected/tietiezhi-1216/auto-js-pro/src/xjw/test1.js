// @configuration_start
[]
// @configuration_end

console.show(); // 打开悬浮窗控制台
log("===== 脚本一开始执行 =====");

sleep(10000);

let testString = "这是一个测试脚本";
let testNumber = 42;
let testArray = [1, 2, 3, "四"];
let testObject = {
  name: "AutoJS",
  version: "Pro",
  time: new Date().toLocaleString(),
};

log("🔵 字符串输出: " + testString);
log("🔢 数字输出: " + testNumber);
log("📦 数组输出: " + testArray.join(", "));
log("📄 对象输出: " + JSON.stringify(testObject, null, 2));
log("🕒 当前时间: " + new Date().toLocaleString());

console.warn("⚠️ 这是一个警告级别日志");
console.error("❌ 这是一个错误级别日志");

log("📌 使用 device API:");
log("设备品牌: " + device.brand);
log("设备型号: " + device.model);
log("系统版本: " + device.release);

log("===== 脚本一执行完毕 =====");
