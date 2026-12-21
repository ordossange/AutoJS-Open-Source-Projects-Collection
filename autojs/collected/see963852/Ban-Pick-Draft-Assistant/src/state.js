// 集中管理跨模組共享的 runtime 狀態。
var templates = [];
var templateUnmatchedCount = 0;
var isBusy = false;
var isRunning = false;
var workerThread = null;
var dataReady = false;
var dataPayload = null;
var heroes = [];
var heroById = {};
var heroByName = {};
var counterMatrix = {};
var counterGamesMatrix = {}; // DATA_DRIVEN: 數據驅動重構 - sample sizes support data-based fallback.
var counterRoleBaseline = {};
var partnerMatrix = {};
var partnerGamesMatrix = {}; // DATA_DRIVEN: 數據驅動重構 - sample sizes support data-based fallback.
var partnerRoleBaseline = {};
var sideWinRate = {};
var orderWinRate = {};
var profile = createDefaultProfile();
var lastRecognition = null;
var lastRecommendation = null;
var lastRecognitionHash = "";
var recognitionDiagnostic = "";
var recommendationCache = {};
var globalTeamCache = {}; // DATA_DRIVEN: 數據驅動重構 - same draft state returns cached optimal lineup.
var baseStrengthCache = {};
var counterAdvantageCache = {};
var partnerAdvantageCache = {};
var isRecommendationBusy = false;
var pendingRecommendationRefresh = false;
var dynamicLoopInterval = LOOP_INTERVAL;
var activeView = null;
var lineupVisible = false;
var lastSlotRoleLineupIds = { ally: "", enemy: "" };

var UI_COLORS = {
panelBg: "#E60F172A",
panelBgStrong: "#F00B1220",
panelBgSoft: "#DB0F172A",
title: "#F8FAFC",
hero: "#F9FAFB",
positive: "#22C55E",
negative: "#EF4444",
counter: "#F59E0B",
partner: "#2DD4BF",
muted: "#CBD5E1",
faint: "#94A3B8",
white: "#FFFFFF"
};

var RESULT_ROW_COUNT = 30; // OPTIMIZED: enough static rows for all-mode top recommendations inside ScrollView.

var TOP_BAR_VIEW_BUTTONS = [
    { id: "btnTopRole", view: "top" },
    { id: "btnJungle", view: "jungle" },
    { id: "btnMid", view: "mid" },
    { id: "btnMarksman", view: "marksman" },
    { id: "btnSupport", view: "support" },
    { id: "btnTopRank", view: "topRank" }
];

var TOP_BAR_ACTION_BUTTON_IDS = [
    "btnTopRole",
    "btnJungle",
    "btnMid",
    "btnMarksman",
    "btnSupport",
    "btnTopRank",
    "btnLineup",
    "btnSettings",
    "btnClose"
];

var ball = null;
var textWin = null;
var topBarWin = null;
var resultWin = null;
