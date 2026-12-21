// FIX-2: assign roles only from heroes.json laneText/roles share data; no ROLE_ORDER fallback.
// Recommendation engine: deterministic data-driven team search.
var TEAM_COMBO_LIMIT = 4; // DATA_DRIVEN: 數據驅動重構 - TOP 顯示前四組陣容。
var GLOBAL_SEARCH_POOL_LIMIT = 6; // 性能保護：TOP 全局搜索只取每路自然排序前 6 名。
var DATA_CONFIDENCE_GAMES = 1000; // DATA_DRIVEN: 數據驅動重構 - 沿用既有 confidence 樣本基準。

function supportsRole(hero, role) {
    return roleShare(hero, role) >= MIN_DRAFT_ROLE_SHARE;
}

function laneLabelRole(label) {
    label = String(label || "").replace(/\s+/g, "");
    var map = {
        "对抗路": "top",
        "對抗路": "top",
        "边路": "top",
        "邊路": "top",
        "打野": "jungle",
        "中路": "mid",
        "发育路": "marksman",
        "發育路": "marksman",
        "射手": "marksman",
        "游走": "support",
        "遊走": "support",
        "辅助": "support",
        "輔助": "support"
    };
    return map[label] || null;
}

function laneTextRoleShares(hero) {
    var text = hero && hero.laneText ? String(hero.laneText) : "";
    if (!text) return null;
    var out = {};
    var found = false;
    var parts = text.split("/");
    for (var i = 0; i < parts.length; i++) {
        var m = String(parts[i]).match(/^\s*([^()（）]+?)\s*[（(]\s*([0-9]+(?:\.[0-9]+)?)\s*%\s*[）)]/);
        if (!m) continue;
        var role = laneLabelRole(m[1]);
        var share = toNumber(m[2], 0);
        if (role && ROLE_ORDER.indexOf(role) >= 0 && share > 0) {
            out[role] = share;
            found = true;
        }
    }
    return found ? out : null;
}

function rolesArrayRoleShares(hero) {
    var out = {};
    var roles = hero && hero.roles ? hero.roles : [];
    var found = false;
    for (var i = 0; i < roles.length; i++) {
        var role = roles[i].key;
        var share = toNumber(roles[i].share, 0);
        if (ROLE_ORDER.indexOf(role) >= 0 && share > 0) {
            out[role] = share;
            found = true;
        }
    }
    return found ? out : null;
}

function heroRoleShareMap(hero) {
    return laneTextRoleShares(hero) || rolesArrayRoleShares(hero) || {};
}

function roleShare(hero, role) {
    var shares = heroRoleShareMap(hero);
    return toNumber(shares[role], 0);
}

function primaryRole(hero) {
    var shares = heroRoleShareMap(hero);
    var bestRole = null;
    var bestShare = 0;
    for (var i = 0; i < ROLE_ORDER.length; i++) {
        var role = ROLE_ORDER[i];
        var share = toNumber(shares[role], 0);
        if (share > bestShare) {
            bestShare = share;
            bestRole = role;
        }
    }
    return bestRole;
}

function heroRoleKeys(hero) {
    var out = [];
    var shares = heroRoleShareMap(hero);
    for (var i = 0; i < ROLE_ORDER.length; i++) {
        if (toNumber(shares[ROLE_ORDER[i]], 0) >= MIN_DRAFT_ROLE_SHARE) out.push(ROLE_ORDER[i]);
    }
    return out;
}

function meaningfulRoleMatch(hero, role) {
    return primaryRole(hero) === role || supportsRole(hero, role);
}

function normalizedFloor() {
    var floor = Math.floor(toNumber(profile.settings.myFloor, 1));
    return floor >= 1 && floor <= 5 ? floor : 1;
}

function oppositeSide(side) {
    return side === "red" ? "blue" : "red";
}

function sampleGamesFromShare(share) {
    return Math.max(0, toNumber(share, 0)) * DATA_CONFIDENCE_GAMES;
}

function tierScore(hero) {
    if (typeof hero.tierScore === "number") return clamp(hero.tierScore, 0, 10);
    if (hero.tier && typeof hero.tier.score === "number") return clamp(hero.tier.score, 0, 10);
    return 0;
}

function tierLabel(hero) {
    if (hero.tierLabel) return hero.tierLabel;
    if (hero.tier && hero.tier.label) return hero.tier.label;
    var score = tierScore(hero);
    if (score >= 8) return "T0";
    if (score >= 7) return "T0.5";
    if (score >= 6) return "T1";
    if (score >= 4) return "T2";
    if (score >= 2) return "T3";
    return "T4";
}

function baseStrength(hero, actualSide, myFloor) {
    var cacheKey = String(hero.id);
    if (baseStrengthCache[cacheKey]) return baseStrengthCache[cacheKey];
    var games = sampleGamesFromShare(hero.pickRate);
    var winRate = toNumber(hero.winRate, 50);
    baseStrengthCache[cacheKey] = {
        total: (winRate - 50) * confidence(games),
        winRate: winRate,
        actualWinRate: winRate,
        pickRate: toNumber(hero.pickRate, 0),
        sideRate: null,
        stage: "",
        orderWinRate: null,
        orderShare: null,
        confidence: confidence(games),
        games: games
    }; // DATA_DRIVEN: 數據驅動重構 - 基礎分只使用英雄全局勝率，樓層不參與計算。
    return baseStrengthCache[cacheKey];
}

function hasMatrixValue(matrix, sourceId, targetId) {
    return matrix[matrixKey(sourceId, targetId)] !== undefined;
}

function roleWeightedAverage(matrix, gamesMatrix, sourceRole, targetId, sourceId, targetRole) {
    var sum = 0;
    var games = 0;
    for (var i = 0; i < heroes.length; i++) {
        var h = heroes[i];
        if (sourceRole && roleShare(h, sourceRole) >= 10 && hasMatrixValue(matrix, h.id, targetId)) {
            var g1 = Math.max(1, getMatrixGames(gamesMatrix, h.id, targetId));
            sum += getMatrixValue(matrix, h.id, targetId) * g1;
            games += g1;
        }
        if (targetRole && roleShare(h, targetRole) >= 10 && hasMatrixValue(matrix, sourceId, h.id)) {
            var g2 = Math.max(1, getMatrixGames(gamesMatrix, sourceId, h.id));
            sum += getMatrixValue(matrix, sourceId, h.id) * g2;
            games += g2;
        }
    }
    return games > 0 ? sum / games : null;
}

function matrixAdvantageWithFallback(matrix, gamesMatrix, sourceId, targetId) {
    if (hasMatrixValue(matrix, sourceId, targetId)) return getMatrixValue(matrix, sourceId, targetId);
    var source = heroById[sourceId];
    var target = heroById[targetId];
    if (!source || !target) return 0;
    var sourceRole = primaryRole(source);
    var targetRole = primaryRole(target);
    var sameRole = roleWeightedAverage(matrix, gamesMatrix, sourceRole, targetId, sourceId, targetRole);
    if (sameRole !== null) return sameRole;
    var baseline = matrix === counterMatrix ? counterRoleBaseline : partnerRoleBaseline;
    var baselineValue = baseline[matrixKey(sourceRole, targetRole)];
    return baselineValue !== undefined ? baselineValue : 0;
}

function counterAdvantage(candidateId, enemyId) {
    var key = matrixKey(candidateId, enemyId);
    if (counterAdvantageCache[key] !== undefined) return counterAdvantageCache[key];
    counterAdvantageCache[key] = matrixAdvantageWithFallback(counterMatrix, counterGamesMatrix, candidateId, enemyId);
    return counterAdvantageCache[key];
}

function counterAdvantageForFloor(candidateId, enemyId, myFloor) {
    return counterAdvantage(candidateId, enemyId);
}

function partnerAdvantage(candidateId, allyId) {
    var key = matrixKey(candidateId, allyId);
    if (partnerAdvantageCache[key] !== undefined) return partnerAdvantageCache[key];
    if (hasMatrixValue(partnerMatrix, candidateId, allyId) && hasMatrixValue(partnerMatrix, allyId, candidateId)) {
        partnerAdvantageCache[key] = (getMatrixValue(partnerMatrix, candidateId, allyId) + getMatrixValue(partnerMatrix, allyId, candidateId)) / 2;
    } else if (hasMatrixValue(partnerMatrix, candidateId, allyId)) {
        partnerAdvantageCache[key] = getMatrixValue(partnerMatrix, candidateId, allyId);
    } else if (hasMatrixValue(partnerMatrix, allyId, candidateId)) {
        partnerAdvantageCache[key] = getMatrixValue(partnerMatrix, allyId, candidateId);
    } else {
        partnerAdvantageCache[key] = matrixAdvantageWithFallback(partnerMatrix, partnerGamesMatrix, candidateId, allyId);
    }
    return partnerAdvantageCache[key];
}

function riskPenalty(hero, desiredRole) {
    return 1 - confidence(sampleGamesFromShare(hero.pickRate));
}

function isDataMode() {
    return profile.settings.rankingMode === "data";
}

function isPracticalMode() {
    return profile.settings.rankingMode === "practical";
}

function practicalHeroMap() {
    var map = {};
    try {
        var prefs = meProfile().heroes || {};
        Object.keys(prefs).forEach(function(id) {
            var item = prefs[id] || {};
            if (item.playable === true) {
                map[parseInt(id)] = { mastery: Math.max(0, toNumber(item.mastery, 0)), roles: item.roles || {} };
            }
        });
    } catch (e) {}
    return map; // 實戰模式只採用 profile 中 playable:true 的英雄。
}

function hasAnyProfileRole(rolePrefs) {
    rolePrefs = rolePrefs || {};
    for (var i = 0; i < ROLE_ORDER.length; i++) {
        if (rolePrefs[ROLE_ORDER[i]] === true) return true;
    }
    return false;
}

function playableMatchesRole(hero, pref, role) {
    if (!pref) return false;
    if (hasAnyProfileRole(pref.roles)) return pref.roles[role] === true;
    return supportsRole(hero, role);
}

function allSelectedIds(recognition) {
    var bans = profile.manualBans || [];
    return ((recognition && recognition.allyIds) || []).concat((recognition && recognition.enemyIds) || []).concat(bans);
}

function recognizedHeroCount(recognition) {
    recognition = recognition || {};
    return ((recognition.allyIds || []).length + (recognition.enemyIds || []).length);
}

function hasRecognizedHeroes(recognition) {
    return recognizedHeroCount(recognition) > 0;
}

function sortedIds(ids) {
    ids = (ids || []).slice();
    ids.sort(function(a, b) { return a - b; });
    return ids.join(",");
}

function recognitionHash(recognition) {
    recognition = recognition || {};
    return [
        sortedIds(recognition.allyIds),
        sortedIds(recognition.enemyIds),
        sortedIds(profile.manualBans || []),
        profile.settings.side,
        normalizedFloor(),
        profile.settings.rankingMode,
        JSON.stringify(profile.slotRoles || {})
    ].join("|"); // DATA_DRIVEN: 數據驅動重構 - 同陣容排序後產生穩定 key。
}

function resetRecommendationCache() {
    recommendationCache = {};
    globalTeamCache = {};
    baseStrengthCache = {};
    counterAdvantageCache = {};
    partnerAdvantageCache = {};
}

function recommendationCacheKey(recognition) {
    return recognitionHash(recognition);
}

function selectedIdMap(recognition, extraEntries) {
    var ids = allSelectedIds(recognition);
    var map = {};
    var i;
    for (i = 0; i < ids.length; i++) map[ids[i]] = true;
    extraEntries = extraEntries || [];
    for (i = 0; i < extraEntries.length; i++) map[extraEntries[i].heroId] = true;
    return map;
}

function eligibleForRecommendation(hero, context, recognition) {
    if (allSelectedIds(recognition).indexOf(hero.id) >= 0) return false;
    if (context.role !== "any" && roleShare(hero, context.role) < 30) return false;
    return true;
}

function slotEntries(ids, teamKind) {
    var entries = [];
    ids = ids || [];
    for (var i = 0; i < ids.length; i++) {
        var hero = heroById[ids[i]];
        if (!hero) continue;
        var manualRole = slotRoleFor(teamKind, i, ids[i]);
        var naturalRole = primaryRole(hero);
        if (manualRole && roleShare(hero, manualRole) <= 0) manualRole = null;
        entries.push({ index: i, heroId: ids[i], hero: hero, role: manualRole, assignedRole: manualRole || naturalRole, originalRole: manualRole || naturalRole, fixed: !!manualRole });
    }
    return entries;
}

function cloneTeamEntries(entries) {
    var out = [];
    entries = entries || [];
    for (var i = 0; i < entries.length; i++) {
        out.push({ index: entries[i].index, heroId: entries[i].heroId, hero: entries[i].hero, role: entries[i].role, assignedRole: entries[i].assignedRole, originalRole: entries[i].originalRole, fixed: entries[i].fixed === true });
    }
    return out;
}

function bestAvailableRole(hero, preferredRole, available) {
    if (preferredRole && available[preferredRole] && roleShare(hero, preferredRole) > 0) return preferredRole;
    var shares = heroRoleShareMap(hero);
    var bestRole = null;
    var bestShare = 0;
    for (var i = 0; i < ROLE_ORDER.length; i++) {
        var role = ROLE_ORDER[i];
        if (!available[role]) continue;
        var share = toNumber(shares[role], 0);
        if (share > bestShare) {
            bestShare = share;
            bestRole = role;
        }
    }
    return bestRole;
}

function assignFlexibleRoles(entries) {
    entries = cloneTeamEntries(entries);
    var available = {};
    var i;
    for (i = 0; i < ROLE_ORDER.length; i++) available[ROLE_ORDER[i]] = true;
    for (i = 0; i < entries.length; i++) {
        if (!entries[i].fixed) continue;
        var fixedRole = bestAvailableRole(entries[i].hero, entries[i].assignedRole || entries[i].role, available);
        entries[i].assignedRole = fixedRole;
        if (fixedRole && available[fixedRole]) delete available[fixedRole];
    }
    entries.sort(function(a, b) {
        if (a.fixed && !b.fixed) return -1;
        if (!a.fixed && b.fixed) return 1;
        return roleShare(b.hero, primaryRole(b.hero)) - roleShare(a.hero, primaryRole(a.hero));
    });
    for (i = 0; i < entries.length; i++) {
        if (entries[i].fixed) continue;
        var bestRole = bestAvailableRole(entries[i].hero, primaryRole(entries[i].hero), available);
        entries[i].assignedRole = bestRole;
        if (bestRole && available[bestRole]) delete available[bestRole];
    }
    entries.sort(function(a, b) {
        var ar = ROLE_ORDER.indexOf(a.assignedRole);
        var br = ROLE_ORDER.indexOf(b.assignedRole);
        if (ar < 0) ar = ROLE_ORDER.length;
        if (br < 0) br = ROLE_ORDER.length;
        return ar - br;
    });
    return entries;
}

function missingRolesForTeam(entries) {
    var assigned = assignFlexibleRoles(entries || []);
    var used = {};
    var out = [];
    for (var i = 0; i < assigned.length; i++) if (assigned[i].assignedRole) used[assigned[i].assignedRole] = true;
    for (i = 0; i < ROLE_ORDER.length; i++) {
        if (!used[ROLE_ORDER[i]]) out.push(ROLE_ORDER[i]);
    }
    return out; // DATA_DRIVEN: 數據驅動重構 - 確定性搜索只補齊尚未佔用的標準分路。
}

function inferAssignments(ids, teamKind, recognition) {
    var entries = assignFlexibleRoles(slotEntries(ids, teamKind));
    var usedRoles = {};
    for (var i = 0; i < entries.length; i++) if (entries[i].assignedRole) usedRoles[entries[i].assignedRole] = true;
    return { entries: entries, usedRoles: usedRoles };
}

function occupiedEnemyRole(hero, slotIndex) {
    var manualRole = slotRoleFor("enemy", slotIndex, hero && hero.id);
    if (manualRole && roleShare(hero, manualRole) >= 30) return manualRole;
    return primaryRole(hero);
}

function emptyEnemyRoles(recognition) {
    var ids = (recognition && recognition.enemyIds) || [];
    var used = {};
    var out = [];
    for (var i = 0; i < ids.length && i < 5; i++) {
        var hero = heroById[ids[i]];
        var role = hero ? occupiedEnemyRole(hero, i) : null;
        if (role) used[role] = true;
    }
    for (i = 0; i < ROLE_ORDER.length; i++) if (!used[ROLE_ORDER[i]]) out.push(ROLE_ORDER[i]);
    return out;
}

function predictEnemyForSlot(emptyRole, recognition) {
    if (emptyEnemyRoles(recognition).indexOf(emptyRole) < 0) return [];
    var used = selectedIdMap(recognition, []);
    var rows = [];
    var total = 0;
    for (var i = 0; i < heroes.length; i++) {
        var hero = heroes[i];
        if (used[hero.id]) continue;
        var share = roleShare(hero, emptyRole);
        if (share < 30) continue;
        var raw = Math.max(0, toNumber(hero.pickRate, 0)) * share / 100;
        if (raw <= 0) continue;
        rows.push({ heroId: hero.id, role: emptyRole, raw: raw });
    }
    rows.sort(function(a, b) { return b.raw - a.raw; });
    rows = rows.slice(0, 3);
    for (i = 0; i < rows.length; i++) total += rows[i].raw;
    if (total <= 0) return [];
    for (i = 0; i < rows.length; i++) { rows[i].probability = rows[i].raw / total; delete rows[i].raw; }
    return rows;
}

function contextFor(teamKind, role, recognition) {
    var isAlly = teamKind === "ally";
    var ownIds = isAlly ? recognition.allyIds : recognition.enemyIds;
    var assignment = inferAssignments(ownIds, teamKind, recognition);
    return { teamKind: teamKind, teamEntries: assignment.entries, opponentIds: isAlly ? recognition.enemyIds : recognition.allyIds, actualSide: isAlly ? profile.settings.side : oppositeSide(profile.settings.side), role: role || "any", recognition: recognition };
}

function scoreHeroForSide(hero, context) {
    context = context || {};
    var desiredRole = context.role || "any";
    var base = baseStrength(hero, profile.settings.side, 1);
    var counterScore = 0;
    var partnerScore = 0;
    var counterDetails = [];
    var partnerDetails = [];
    var opponentIds = context.opponentIds || [];
    var teamEntries = context.teamEntries || [];
    var i;
    for (i = 0; i < opponentIds.length; i++) {
        var c = counterAdvantage(hero.id, opponentIds[i]);
        counterScore += c;
        if (Math.abs(c) >= 0.35) counterDetails.push({ heroId: opponentIds[i], value: c });
    }
    for (i = 0; i < teamEntries.length; i++) {
        if (teamEntries[i].heroId === hero.id) continue;
        var p = partnerAdvantage(hero.id, teamEntries[i].heroId);
        partnerScore += p;
        if (Math.abs(p) >= 0.35) partnerDetails.push({ heroId: teamEntries[i].heroId, value: p });
    }
    var risk = riskPenalty(hero, desiredRole);
    var total = base.total + counterScore + partnerScore - risk;
    return { total: total, baseScore: base.total, counterScore: counterScore, partnerScore: partnerScore, riskPenalty: risk, winRate: base.winRate, pickRate: base.pickRate, counterDetails: counterDetails, partnerDetails: partnerDetails, tierLabel: tierLabel(hero), tierScore: tierScore(hero) };
}

function entryRole(entry) { return entry.assignedRole || entry.role || primaryRole(entry.hero); }
function rawAllyEntries(allyIds) { return slotEntries(allyIds || [], "ally"); }

function rawEnemyEntries(enemyIds) {
    var out = [];
    enemyIds = enemyIds || [];
    for (var i = 0; i < enemyIds.length; i++) {
        var hero = heroById[enemyIds[i]];
        if (!hero) continue;
        var role = occupiedEnemyRole(hero, i);
        out.push({ index: i, heroId: hero.id, hero: hero, role: role, assignedRole: role, originalRole: role, fixed: true });
    }
    return out;
}

function usedIdMapFromEntries(entries, recognition) {
    var used = selectedIdMap(recognition, []);
    for (var i = 0; i < (entries || []).length; i++) used[entries[i].heroId] = true;
    return used;
}

function candidateBaseScore(hero, role, recognition, teammateEntries) {
    var context = { role: role, actualSide: profile.settings.side, opponentIds: (recognition && recognition.enemyIds) || [], teamEntries: teammateEntries || [], recognition: recognition };
    return scoreHeroForSide(hero, context).total;
}

function candidatePoolForRole(role, recognition, usedIds, side, floor) {
    var practical = isPracticalMode();
    var playable = practicalHeroMap();
    var preferred = [];
    var fallback = [];
    for (var i = 0; i < heroes.length; i++) {
        var hero = heroes[i];
        if (usedIds && usedIds[hero.id]) continue;
        var pref = playable[hero.id];
        if (practical) {
            if (pref && !playableMatchesRole(hero, pref, role)) continue;
            if (!pref && roleShare(hero, role) < 30) continue;
        } else if (roleShare(hero, role) < 30) {
            continue;
        }
        var base = baseStrength(hero, side, 1).total;
        var counter = 0;
        var enemyIds = (recognition && recognition.enemyIds) || [];
        for (var e = 0; e < enemyIds.length; e++) counter += counterAdvantage(hero.id, enemyIds[e]);
        var score = base + counter;
        var item = { hero: hero, heroId: hero.id, role: role, baseScore: base, weight: score, mastery: pref ? pref.mastery : 0 };
        if (practical && pref) preferred.push(item);
        fallback.push(item);
    }
    preferred.sort(function(a, b) { return (b.mastery - a.mastery) || (b.weight - a.weight); });
    fallback.sort(function(a, b) { return b.weight - a.weight; });
    if (!practical) return fallback;
    var out = preferred.slice();
    for (i = 0; i < fallback.length && out.length < 3; i++) {
        var exists = false;
        for (var j = 0; j < out.length; j++) if (out[j].heroId === fallback[i].heroId) exists = true;
        if (!exists) out.push(fallback[i]);
    }
    return out; // 實戰模式保留所有 playable:true，少於三個才用全池按自然分補位。
}

function searchPoolForRole(role, recognition, usedIds, side, floor) {
    return candidatePoolForRole(role, recognition, usedIds, side, floor).slice(0, GLOBAL_SEARCH_POOL_LIMIT);
}

function comboKey(entries) {
    var ids = [];
    for (var i = 0; i < entries.length; i++) ids.push(entries[i].heroId);
    ids.sort(function(a, b) { return a - b; });
    return ids.join(",");
}

function globalTeamScore(teamEntries, enemyEntries, recognition, floor) {
    var entries = assignFlexibleRoles(teamEntries);
    var total = 0;
    var baseTotal = 0;
    var partnerTotal = 0;
    var counterTotal = 0;
    var i;
    var j;
    for (i = 0; i < entries.length; i++) {
        var base = baseStrength(entries[i].hero, profile.settings.side, 1).total;
        baseTotal += base;
        total += base;
        for (j = 0; j < enemyEntries.length; j++) {
            var c = counterAdvantage(entries[i].heroId, enemyEntries[j].heroId);
            counterTotal += c;
            total += c;
        }
    }
    for (i = 0; i < entries.length; i++) {
        for (j = i + 1; j < entries.length; j++) {
            var p = partnerAdvantage(entries[i].heroId, entries[j].heroId);
            partnerTotal += p;
            total += p;
        }
    }
    return { total: total, entries: entries, baseTotal: baseTotal, partnerTotal: partnerTotal, counterTotal: counterTotal };
}

function enumerateCombos(roleIndex, roles, pools, current, used, enemyEntries, recognition, out) {
    if (roleIndex >= roles.length) {
        var score = globalTeamScore(current, enemyEntries, recognition, 1);
        out.push({ entries: score.entries, score: score.total, scoreObj: score });
        return;
    }
    var role = roles[roleIndex];
    var pool = pools[role] || [];
    for (var i = 0; i < pool.length; i++) {
        if (used[pool[i].heroId]) continue;
        used[pool[i].heroId] = true;
        current.push({ index: current.length, heroId: pool[i].heroId, hero: pool[i].hero, role: role, assignedRole: role, originalRole: role, fixed: false });
        enumerateCombos(roleIndex + 1, roles, pools, current, used, enemyEntries, recognition, out);
        current.pop();
        delete used[pool[i].heroId];
    }
}

function globalTeamCacheKey(fixedAllyIds, enemyIds, recognition, floor) {
    return [sortedIds(fixedAllyIds), sortedIds(enemyIds), profile.settings.side, normalizedFloor(), profile.settings.rankingMode, sortedIds(profile.manualBans || []), JSON.stringify(profile.slotRoles || {})].join("|");
}

function globalOptimalTeam(fixedAllyIds, enemyIds, recognition, myFloor) {
    var cacheKey = globalTeamCacheKey(fixedAllyIds, enemyIds, recognition, myFloor);
    if (globalTeamCache[cacheKey]) return globalTeamCache[cacheKey];
    var fixedEntries = assignFlexibleRoles(rawAllyEntries(fixedAllyIds));
    var enemyEntries = rawEnemyEntries(enemyIds);
    var used = usedIdMapFromEntries(fixedEntries, recognition);
    var rolesNeeded = missingRolesForTeam(fixedEntries);
    var pools = {};
    for (var i = 0; i < ROLE_ORDER.length; i++) pools[ROLE_ORDER[i]] = searchPoolForRole(ROLE_ORDER[i], recognition, used, profile.settings.side, 1);
    var combos = [];
    enumerateCombos(0, rolesNeeded, pools, cloneTeamEntries(fixedEntries), used, enemyEntries, recognition || {}, combos);
    combos.sort(function(a, b) { return b.score - a.score; });
    combos = combos.slice(0, TEAM_COMBO_LIMIT);
    var best = combos.length ? combos[0] : { entries: assignFlexibleRoles(fixedEntries), scoreObj: globalTeamScore(fixedEntries, enemyEntries, recognition || {}, 1), score: 0 };
    var result = { entries: best.scoreObj.entries, enemyEntries: enemyEntries, score: best.scoreObj, teamCombos: combos };
    globalTeamCache[cacheKey] = result;
    return result; // DATA_DRIVEN: 數據驅動重構 - 確定性 3^5 組合搜索，無隨機性。
}

function scoreForGlobalEntry(entry, teamScore, enemyEntries, recognition, floor) {
    var contextTeam = [];
    for (var i = 0; i < teamScore.entries.length; i++) if (teamScore.entries[i].heroId !== entry.heroId) contextTeam.push(teamScore.entries[i]);
    var score = scoreHeroForSide(entry.hero, { role: entry.assignedRole, actualSide: profile.settings.side, opponentIds: (recognition && recognition.enemyIds) || [], teamEntries: contextTeam, recognition: recognition });
    score.globalScore = teamScore.total;
    return score;
}

function independentAlternativesForRole(role, optimalEntry, optimal, recognition) {
    var out = [];
    var preferred = [];
    var fallback = [];
    var playable = practicalHeroMap();
    var used = selectedIdMap(recognition, optimal.entries || []);
    if (optimalEntry) delete used[optimalEntry.heroId];
    var teammates = [];
    for (var i = 0; i < optimal.entries.length; i++) if (!optimalEntry || optimal.entries[i].heroId !== optimalEntry.heroId) teammates.push(optimal.entries[i]);
    for (i = 0; i < heroes.length; i++) {
        var hero = heroes[i];
        if (used[hero.id]) continue;
        var pref = playable[hero.id];
        if (isPracticalMode()) {
            if (pref && !playableMatchesRole(hero, pref, role)) continue;
            if (!pref && roleShare(hero, role) < 30) continue;
        } else if (roleShare(hero, role) < 30) {
            continue;
        }
        var score = scoreHeroForSide(hero, { role: role, actualSide: profile.settings.side, opponentIds: (recognition && recognition.enemyIds) || [], teamEntries: teammates, recognition: recognition });
        var item = { hero: hero, role: role, score: score, mastery: pref ? pref.mastery : 0 };
        if (isPracticalMode() && pref) preferred.push(item);
        fallback.push(item);
    }
    fallback.sort(function(a, b) { return b.score.total - a.score.total; });
    if (!isPracticalMode()) return fallback;
    preferred.sort(function(a, b) { return (b.mastery - a.mastery) || (b.score.total - a.score.total); });
    out = preferred.slice();
    for (i = 0; i < fallback.length && out.length < 3; i++) {
        var exists = false;
        for (var j = 0; j < out.length; j++) if (out[j].hero.id === fallback[i].hero.id) exists = true;
        if (!exists) out.push(fallback[i]);
    }
    return out;
}

function recommendationsForRole(teamKind, role, recognition) {
    if (teamKind !== "ally") return [];
    var optimal = globalOptimalTeam((recognition && recognition.allyIds) || [], (recognition && recognition.enemyIds) || [], recognition || {}, 1);
    var entries = optimal.entries || [];
    var primary = null;
    for (var i = 0; i < entries.length; i++) if (entries[i].assignedRole === role) primary = entries[i];
    var out = [];
    if (primary) out.push({ hero: primary.hero, role: role, score: scoreForGlobalEntry(primary, optimal.score, optimal.enemyEntries, recognition || {}, 1) });
    var alternatives = independentAlternativesForRole(role, primary, optimal, recognition || {});
    for (i = 0; i < alternatives.length && out.length < 12; i++) {
        if (primary && alternatives[i].hero.id === primary.heroId) continue;
        out.push(alternatives[i]);
    }
    return out;
}

function recommendationRolesForTeam(teamKind, recognition) { return ROLE_ORDER.slice(); }

function teamHeroScoresForCombo(combo, recognition) {
    var entries = combo.entries || [];
    var out = [];
    for (var i = 0; i < entries.length; i++) {
        var teammates = [];
        for (var j = 0; j < entries.length; j++) {
            if (entries[j].heroId !== entries[i].heroId) teammates.push(entries[j]);
        }
        var score = scoreHeroForSide(entries[i].hero, {
            role: entries[i].assignedRole,
            actualSide: profile.settings.side,
            opponentIds: (recognition && recognition.enemyIds) || [],
            teamEntries: teammates,
            recognition: recognition || {}
        });
        out.push({
            index: entries[i].index,
            heroId: entries[i].heroId,
            hero: entries[i].hero,
            role: entries[i].role,
            assignedRole: entries[i].assignedRole,
            originalRole: entries[i].originalRole,
            fixed: entries[i].fixed === true,
            score: score
        });
    }
    return out;
}

function comboEntryFromResult(combo, index, recognition) {
    var teamHeroes = teamHeroScoresForCombo(combo, recognition || {});
    return { heroes: teamHeroes, hero: teamHeroes[0] ? teamHeroes[0].hero : { id: -index, name: "陣容" }, role: "team", score: { total: combo.score, isTeamCombo: true, tierLabel: "", teamHeroes: teamHeroes } };
}

function buildRecommendation(recognition) {
    if (!hasRecognizedHeroes(recognition)) {
        return { allyByRole: ROLE_ORDER.map(function(role) { return { role: role, entries: [] }; }), allyTop: [], globalOptimal: null, empty: true };
    }
    var cacheKey = recommendationCacheKey(recognition);
    if (recommendationCache[cacheKey]) return recommendationCache[cacheKey];
    var optimal = globalOptimalTeam((recognition && recognition.allyIds) || [], (recognition && recognition.enemyIds) || [], recognition || {}, 1);
    var roles = recommendationRolesForTeam("ally", recognition);
    var allyByRole = [];
    for (var i = 0; i < roles.length; i++) allyByRole.push({ role: roles[i], entries: recommendationsForRole("ally", roles[i], recognition || {}) });
    var allyTop = [];
    var combos = optimal.teamCombos || [];
    for (i = 0; i < combos.length && i < TEAM_COMBO_LIMIT; i++) allyTop.push(comboEntryFromResult(combos[i], i, recognition || {}));
    var result = { allyByRole: allyByRole, allyTop: allyTop, globalOptimal: optimal };
    recommendationCache[cacheKey] = result;
    return result;
}
