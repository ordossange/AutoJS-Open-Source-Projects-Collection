// FIX: fixed content-panel layout; resultWin/textWin use code-calculated positions only.
// 使用者設定、英雄偏好與手動分路/Ban 狀態。
function createDefaultProfile() {
    return {
        version: 1,
        settings: {
            rankingMode: "data",
            side: "blue",
            myFloor: 1,
            recommendSort: { ally: "total", enemy: "total" },
            resultCompact: false,
            resultLimit: 5
        },
        players: [
            { id: "me", name: "我", enabled: true, heroes: {} }
        ],
        manualBans: [],
        slotRoles: {
            ally: [null, null, null, null, null],
            enemy: [null, null, null, null, null]
        },
        slotRoleHeroIds: {
            ally: [null, null, null, null, null],
            enemy: [null, null, null, null, null]
        }
    };
}

function ensureDataDir() {
    if (!files.exists(DATA_DIR)) files.createWithDirs(DATA_DIR + "/.keep");
}

function loadJsonFile(path, fallback) {
    try {
        if (!files.exists(path)) return fallback;
        return parseJsonText(readTextFile(path));
    } catch (e) {
        return fallback;
    }
}

function saveProfile() {
    ensureDataDir();
    files.write(PROFILE_FILE, JSON.stringify(profile, null, 2));
}

function ensureProfileShape() {
    if (!profile || profile.version !== 1) profile = createDefaultProfile();
    if (!profile.settings) profile.settings = createDefaultProfile().settings;
    if (["blue", "red"].indexOf(profile.settings.side) < 0) profile.settings.side = "blue";
    profile.settings.myFloor = Math.floor(toNumber(profile.settings.myFloor, 1));
    if (profile.settings.myFloor < 1 || profile.settings.myFloor > 5) profile.settings.myFloor = 1;
    if (!profile.settings.recommendSort) profile.settings.recommendSort = { ally: "total", enemy: "total" };
    if (typeof profile.settings.resultCompact !== "boolean") profile.settings.resultCompact = false;
    if (profile.settings.resultLimit !== 3 && profile.settings.resultLimit !== 5 && profile.settings.resultLimit !== "all") profile.settings.resultLimit = 5;
    if (!profile.players || !profile.players.length) profile.players = createDefaultProfile().players;
    if (!profile.players[0].heroes) profile.players[0].heroes = {};
    if (!Array.isArray(profile.manualBans)) profile.manualBans = [];
    if (!profile.slotRoles) profile.slotRoles = createDefaultProfile().slotRoles;
    if (!profile.slotRoleHeroIds) profile.slotRoleHeroIds = createDefaultProfile().slotRoleHeroIds;
    ensureSlotRoleSide("ally");
    ensureSlotRoleSide("enemy");
    ensureSlotRoleHeroIdSide("ally");
    ensureSlotRoleHeroIdSide("enemy");
}

function loadProfile() {
    if (files.exists(PROFILE_FILE)) {
        profile = loadJsonFile(PROFILE_FILE, createDefaultProfile());
    } else if (files.exists(PROFILE_IMPORT_FILE)) {
        profile = loadJsonFile(PROFILE_IMPORT_FILE, createDefaultProfile());
    } else {
        profile = createDefaultProfile();
    }
    ensureProfileShape();
    saveProfile();
}

function meProfile() {
    ensureProfileShape();
    return profile.players[0];
}

function defaultHeroPrefs() {
    return { playable: false, favorite: false, mastery: 3, roles: {} };
}

function copyOwnProperties(target, source) {
    source = source || {};
    Object.keys(source).forEach(function(key) {
        target[key] = source[key];
    });
    return target;
}

function heroPrefs(heroId) {
    var id = String(heroId);
    var raw = meProfile().heroes[id] || {};
    var base = defaultHeroPrefs();
    var roles = {};
    copyOwnProperties(roles, base.roles); copyOwnProperties(roles, raw.roles || {});
    return {
        playable: Boolean(raw.playable),
        favorite: Boolean(raw.favorite),
        mastery: toNumber(raw.mastery, base.mastery),
        roles: roles
    };
}

function setHeroPrefs(heroId, prefs) {
    var id = String(heroId);
    var current = heroPrefs(heroId);
    var nextRoles = {};
    copyOwnProperties(nextRoles, current.roles); copyOwnProperties(nextRoles, prefs.roles || {});
    meProfile().heroes[id] = {
        playable: prefs.playable !== undefined ? Boolean(prefs.playable) : current.playable,
        favorite: prefs.favorite !== undefined ? Boolean(prefs.favorite) : current.favorite,
        mastery: prefs.mastery !== undefined ? toNumber(prefs.mastery, current.mastery) : current.mastery,
        roles: nextRoles
    };
    saveProfile();
}

function ensureSlotRoleSide(teamKind) {
    if (!profile.slotRoles) profile.slotRoles = {};
    if (!Array.isArray(profile.slotRoles[teamKind])) profile.slotRoles[teamKind] = [];
    for (var i = 0; i < 5; i++) {
        var role = profile.slotRoles[teamKind][i];
        profile.slotRoles[teamKind][i] = ROLE_ORDER.indexOf(role) >= 0 ? role : null;
    }
    profile.slotRoles[teamKind] = profile.slotRoles[teamKind].slice(0, 5);
}

function ensureSlotRoleHeroIdSide(teamKind) {
    if (!profile.slotRoleHeroIds) profile.slotRoleHeroIds = {};
    if (!Array.isArray(profile.slotRoleHeroIds[teamKind])) profile.slotRoleHeroIds[teamKind] = [];
    for (var i = 0; i < 5; i++) {
        var id = profile.slotRoleHeroIds[teamKind][i];
        profile.slotRoleHeroIds[teamKind][i] = id === undefined || id === null || id === "" ? null : String(id);
    }
    profile.slotRoleHeroIds[teamKind] = profile.slotRoleHeroIds[teamKind].slice(0, 5);
}

function slotRoleFor(teamKind, index, heroId) {
    ensureSlotRoleSide(teamKind);
    ensureSlotRoleHeroIdSide(teamKind);
    var role = profile.slotRoles[teamKind][index];
    if (ROLE_ORDER.indexOf(role) < 0) return null;
    if (heroId !== undefined && heroId !== null) {
        var boundHeroId = profile.slotRoleHeroIds[teamKind][index];
        if (!boundHeroId || String(boundHeroId) !== String(heroId)) return null;
        if (heroById[heroId] && roleShare(heroById[heroId], role) <= 0) return null;
    }
    return ROLE_ORDER.indexOf(role) >= 0 ? role : null;
}

function setSlotRole(teamKind, index, role, heroId) {
    ensureSlotRoleSide(teamKind);
    ensureSlotRoleHeroIdSide(teamKind);
    if (ROLE_ORDER.indexOf(role) >= 0 && (!heroId || !heroById[heroId] || roleShare(heroById[heroId], role) > 0)) {
        profile.slotRoles[teamKind][index] = role;
        profile.slotRoleHeroIds[teamKind][index] = heroId === undefined || heroId === null ? null : String(heroId);
    } else {
        profile.slotRoles[teamKind][index] = null;
        profile.slotRoleHeroIds[teamKind][index] = null;
    }
    saveProfile();
}

function sanitizeSlotRolesForLineup(teamKind, ids) {
    ensureSlotRoleSide(teamKind);
    ensureSlotRoleHeroIdSide(teamKind);
    ids = ids || [];
    var changed = false;
    for (var i = 0; i < 5; i++) {
        var role = profile.slotRoles[teamKind][i];
        var boundHeroId = profile.slotRoleHeroIds[teamKind][i];
        var currentHeroId = ids[i] === undefined || ids[i] === null ? null : String(ids[i]);
        if (role && (!currentHeroId || !boundHeroId || String(boundHeroId) !== currentHeroId)) {
            profile.slotRoles[teamKind][i] = null;
            profile.slotRoleHeroIds[teamKind][i] = null;
            changed = true;
        } else if (!role && boundHeroId && (!currentHeroId || String(boundHeroId) !== currentHeroId)) {
            profile.slotRoleHeroIds[teamKind][i] = null;
            changed = true;
        }
    }
    return changed;
}

function cleanSlotRolesForRecognition(recognition) {
    recognition = recognition || {};
    var allyKey = (recognition.allyIds || []).join(",");
    var enemyKey = (recognition.enemyIds || []).join(",");
    var changed = false;
    if (lastSlotRoleLineupIds.ally !== allyKey) changed = sanitizeSlotRolesForLineup("ally", recognition.allyIds) || changed;
    if (lastSlotRoleLineupIds.enemy !== enemyKey) changed = sanitizeSlotRolesForLineup("enemy", recognition.enemyIds) || changed;
    lastSlotRoleLineupIds = { ally: allyKey, enemy: enemyKey };
    if (changed) {
        resetRecommendationCache();
        saveProfile();
    }
    return changed;
}
