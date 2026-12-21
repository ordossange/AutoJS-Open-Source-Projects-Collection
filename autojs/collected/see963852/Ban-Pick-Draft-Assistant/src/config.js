// 路徑、辨識區域、排序與 UI 尺寸設定。
var PROJECT_DIR = files.cwd();
var DATA_DIR = PROJECT_DIR;
var TEMPLATE_DIR = files.path("./detect");
var HERO_DATA_FILE = files.path("./heroes.json");
var PROFILE_FILE = files.path("./profile.json");
var PROFILE_IMPORT_FILE = files.path("./我.json");
var UPDATE_CONFIG = {
    REPO_OWNER: "see963852",
    REPO_NAME: "Ban-Pick-Draft-Assistant",
    PUBLIC_KEY_PEM: "-----BEGIN PUBLIC KEY-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAvyE7ODjZX0OBF+oDzdKv\nJTVqRaRakVprX7y7CrHqNfvy1lN8BVETS0i3+wjQJXXx+Fmcq6mD4fJTgqazTd4l\nmw1AXpywFEEzEArdDld9BgUV9c1jnvt1LRSlOF1aXMzz/RfWGhntm2PPm63mk/lp\nLeilFyyenil7YrHRqY15bBBtWv/Kv7B0Q6ju6eGFW33n1YilozF2sGzvz01AcVzx\nmVIO46noNFxt+3dtZ5PeVLEOBH7xHYIg99YFIIu/770it5tMwIpR2z12NgrK/4Df\nb2QdBNZiuT6s7nEpKYcArwHLwKc9YqMKKJM0Y+CN+ZVxJj5dO7MRm2RQ+VmzmqD+\n/QIDAQAB\n-----END PUBLIC KEY-----",
    CHECK_ON_STARTUP: true,
    CHECK_INTERVAL_DAYS: 1,
    TIMEOUT_MS: 15000
}; // FIX: public Release update config; no GitHub token is embedded in the APK.

var REGION_ALLY = [5, 104, 359, 1163];
var REGION_ENEMY = [2619, 145, 351, 1127];
var THRESHOLD = 0.85;
var MAX_RESULTS_PER_TEMPLATE = 1;
var LOOP_INTERVAL = 300; // OPTIMIZED: lower poll target; worker skip/adaptive guards prevent UI blocking.
var PANEL_SAFE_MARGIN = 12;
function dp2px(dp) {
    var density = context.getResources().getDisplayMetrics().density;
    return Math.floor(dp * density + 0.5);
}

var CONTENT_PANEL_X = 384; // FIX: keep content panels between ally/enemy recognition regions.
var CONTENT_PANEL_WIDTH = 2100; // FIX: fixed px width, 384 + 2100 = 2484 < REGION_ENEMY x=2619.
var CONTENT_PANEL_TOP_GAP = 12; // FIX: result/text panels always sit below topBar.
var CONTENT_PANEL_BOTTOM_MARGIN = 12; // FIX: leave a bottom safety margin for scroll height.

var TEXT_WIN_EST_WIDTH = CONTENT_PANEL_WIDTH;
var TEXT_WIN_EST_HEIGHT = dp2px(88);

var TOP_BAR_EST_WIDTH = dp2px(432);
var TOP_BAR_EST_HEIGHT = dp2px(40);

var ROLE_ORDER = ["top", "jungle", "mid", "marksman", "support"];
var ROLE_LABELS = {
    top: "對抗路",
    jungle: "打野",
    mid: "中路",
    marksman: "發育路",
    support: "遊走"
};
var ROLE_CAPS = { top: 1, jungle: 1, mid: 1, marksman: 1, support: 1 };
var MIN_DRAFT_ROLE_SHARE = 10;

var SORT_OPTIONS = [
    { key: "total", label: "總分" },
    { key: "counter", label: "克制分" },
    { key: "partner", label: "搭檔分" },
    { key: "data", label: "數據分" },
    { key: "draft", label: "BP分" },
    { key: "risk", label: "低風險" },
    { key: "winRate", label: "勝率" },
    { key: "mastery", label: "熟練度" }
];
