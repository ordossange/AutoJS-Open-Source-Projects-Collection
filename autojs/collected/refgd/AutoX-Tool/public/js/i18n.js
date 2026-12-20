// js/i18n.js
const STORAGE_KEY = "rl_lang";

const dict = {
  zh: {
    "meta.title": "远程日志",

    "app.title": "远程日志 / Remote Log",

    "status.error": "错误",
    "status.disconnected": "未连接",
    "status.connected": "已连接",
    "status.connecting": "连接中…",

    "input.deviceId.title": "输入设备ID或从列表选择",
    "input.deviceId.label": "设备ID",
    "input.deviceId.placeholder": "例如: 537c96816ac7e1de",

    "btn.refreshLogs": "刷新日志",
    "btn.clearLogs": "清空日志",
    "btn.refreshScreenshot": "刷新截图",
    "btn.viewDeviceList": "查看列表",
    "btn.viewScreenshotList": "查看截图列表",
    "btn.lang": "EN",

    "tip.connecting": "连接服务器中…（如果卡住，检查 WebSocket 地址 /gs 是否可访问）",

    "tab.logs": "日志",
    "tab.screenshot": "截图",
    "tab.nodes": "节点",
    "tab.test": "测试",
    "tab.other": "其它",
    "tab.tools": "工具",
    "tab.hint": "提示：截图页右键有菜单，节点页点击框/树可联动",

    "log.autoRefresh": "自动更新日志",
    "log.autoRefreshHint": "每秒刷新一次（仅在需要倒计时更新时会自动拉取 getLog）",
    "log.shortcutPrefix": "快捷键：",
    "log.shortcutSuffix": "在日志中搜索",
    "log.placeholder": "日志",

    "shot.toolTitle": "截图工具",
    "shot.refreshRemote": "刷新远程截图",
    "shot.loadLocal": "加载本地图片",
    "shot.mainColor": "主色",
    "shot.area": "区域",
    "shot.areaPlaceholder": "x1,y1,x2,y2",
    "shot.extractPoints": "提取",
    "shot.genSearchPoints": "生成搜索点",
    "shot.ocr": "OCR",
    "shot.mode": "模式",
    "shot.mode.colorMatch": "比色",
    "shot.mode.colorMatch2": "比色2",
    "shot.mode.findColor": "找色",
    "shot.generate": "生成",
    "shot.genAndTest": "生成&测试",
    "shot.test": "测试",
    "shot.codePlaceholder": "生成的代码会在这里",
    "shot.downloadImage": "下载图片",
    "shot.previewTitle": "预览",
    "shot.previewHint": "点击“刷新远程截图”或“加载本地图片”后显示在此处",
    "shot.pointsTitle": "点列表",
    "shot.refreshColors": "刷新颜色",
    "shot.table.coord": "坐标",
    "shot.table.color": "颜色",
    "shot.table.action": "操作",
    "shot.pointsHint": "点击坐标/颜色可复制；右键截图打开菜单",

    "nodes.leftTitle": "截图 + 覆盖层",
    "nodes.attrTitle": "属性",
    "nodes.treeTitle": "树",
    "nodes.refreshRemote": "刷新远程节点",
    "nodes.loadLocal": "加载本地节点",

    "test.title": "执行测试代码",
    "test.run": "执行",
    "test.hint": "结果会显示在下方",

    "other.title": "其它",
    "other.placeholder": "其它",

    "tools.title": "工具",
    "tools.previewTitle": "预览",
    "tools.hashPlaceholder": "输入HASH…",
    "tools.hashToImage": "HASH转图",

    "menu.copyCoord": "复制坐标",
    "menu.copyColor": "复制颜色",
    "menu.insertFirst": "添加到第一个",
    "menu.insertLast": "添加到最后",

    "common.copy": "复制",
    "common.import": "导入",
    "common.clear": "清空",
    "common.download": "下载",
  },

  en: {
    "meta.title": "Remote Log",

    "app.title": "Remote Log",

    "status.error": "Error",
    "status.disconnected": "Disconnected",
    "status.connected": "Connected",
    "status.connecting": "Connecting…",

    "input.deviceId.title": "Enter device ID or choose from list",
    "input.deviceId.label": "Device ID",
    "input.deviceId.placeholder": "e.g. 537c96816ac7e1de",

    "btn.refreshLogs": "Refresh Logs",
    "btn.clearLogs": "Clear Logs",
    "btn.refreshScreenshot": "Refresh Screenshot",
    "btn.viewDeviceList": "View Devices",
    "btn.viewScreenshotList": "View Screenshot List",
    "btn.lang": "中文",

    "tip.connecting": "Connecting to server… (If stuck, check whether WebSocket endpoint /gs is reachable)",

    "tab.logs": "Logs",
    "tab.screenshot": "Screenshot",
    "tab.nodes": "Nodes",
    "tab.test": "Test",
    "tab.other": "Other",
    "tab.tools": "Tools",
    "tab.hint": "Tip: Right-click screenshot for menu; click node boxes/tree to sync",

    "log.autoRefresh": "Auto-refresh logs",
    "log.autoRefreshHint": "Refresh once per second (only triggers getLog when countdown is active)",
    "log.shortcutPrefix": "Shortcut:",
    "log.shortcutSuffix": "search within logs",
    "log.placeholder": "Logs",

    "shot.toolTitle": "Screenshot Tool",
    "shot.refreshRemote": "Refresh Remote Screenshot",
    "shot.loadLocal": "Load Local Image",
    "shot.mainColor": "Main Color",
    "shot.area": "Area",
    "shot.areaPlaceholder": "x1,y1,x2,y2",
    "shot.extractPoints": "Extract",
    "shot.genSearchPoints": "Generate Search Points",
    "shot.ocr": "OCR",
    "shot.mode": "Mode",
    "shot.mode.colorMatch": "Color Match",
    "shot.mode.colorMatch2": "Color Match 2",
    "shot.mode.findColor": "Find Color",
    "shot.generate": "Generate",
    "shot.genAndTest": "Generate & Test",
    "shot.test": "Test",
    "shot.codePlaceholder": "Generated code will appear here",
    "shot.downloadImage": "Download Image",
    "shot.previewTitle": "Preview",
    "shot.previewHint": "Click “Refresh Remote Screenshot” or “Load Local Image” to display here",
    "shot.pointsTitle": "Point List",
    "shot.refreshColors": "Refresh Colors",
    "shot.table.coord": "Coordinates",
    "shot.table.color": "Color",
    "shot.table.action": "Action",
    "shot.pointsHint": "Click coordinates/color to copy; right-click screenshot for menu",

    "nodes.leftTitle": "Screenshot + Overlay",
    "nodes.attrTitle": "Properties",
    "nodes.treeTitle": "Tree",
    "nodes.refreshRemote": "Refresh Remote Nodes",
    "nodes.loadLocal": "Load Local Nodes",

    "test.title": "Run Test Code",
    "test.run": "Run",
    "test.hint": "Result will be shown below",

    "other.title": "Other",
    "other.placeholder": "Other",

    "tools.title": "Tools",
    "tools.previewTitle": "Preview",
    "tools.hashPlaceholder": "Enter HASH…",
    "tools.hashToImage": "Hash to Image",

    "menu.copyCoord": "Copy Coordinates",
    "menu.copyColor": "Copy Color",
    "menu.insertFirst": "Insert at First",
    "menu.insertLast": "Insert at Last",

    "common.copy": "Copy",
    "common.import": "Import",
    "common.clear": "Clear",
    "common.download": "Download",
  },
};

function normalizeLang(lang) {
  if (!lang) return "en";
  const l = String(lang).toLowerCase();
  if (l.startsWith("zh")) return "zh";
  return "en";
}

export function getLang() {
  const saved = localStorage.getItem(STORAGE_KEY);
  if (saved) return normalizeLang(saved);
  return normalizeLang(navigator.language);
}

export function t(key, lang = getLang()) {
  const l = normalizeLang(lang);
  return dict[l]?.[key] ?? dict.en?.[key] ?? key;
}

export function applyI18n(lang = getLang(), root = document) {
  const l = normalizeLang(lang);

  // html lang
  root.documentElement.setAttribute("lang", l === "zh" ? "zh-CN" : "en");

  // title
  const titleText = t("meta.title", l);
  root.title = titleText;

  // text
  root.querySelectorAll("[data-i18n]").forEach((el) => {
    const key = el.getAttribute("data-i18n");
    el.textContent = t(key, l);
  });

  // placeholder
  root.querySelectorAll("[data-i18n-placeholder]").forEach((el) => {
    const key = el.getAttribute("data-i18n-placeholder");
    el.setAttribute("placeholder", t(key, l));
  });

  // title attr
  root.querySelectorAll("[data-i18n-title]").forEach((el) => {
    const key = el.getAttribute("data-i18n-title");
    el.setAttribute("title", t(key, l));
  });

  // language button label (optional convenience)
  const btn = root.querySelector("#btnLang");
  if (btn) btn.textContent = dict[l]["btn.lang"];
}

export function setLang(lang) {
  const l = normalizeLang(lang);
  localStorage.setItem(STORAGE_KEY, l);
  applyI18n(l);
  return l;
}
