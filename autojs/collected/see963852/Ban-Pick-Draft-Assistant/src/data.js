// Hero data loading, template loading and screenshot recognition.
function confidence(games) {
    var value = Math.max(0, toNumber(games, 0));
    return Math.sqrt(value / (value + 1000));
}

function addMatrixValue(matrix, sourceId, targetId, value) {
    var key = matrixKey(sourceId, targetId);
    matrix[key] = (matrix[key] || 0) + value;
}

function addMatrixGames(matrix, sourceId, targetId, games) {
    var key = matrixKey(sourceId, targetId);
    matrix[key] = (matrix[key] || 0) + Math.max(0, toNumber(games, 0));
}

function getMatrixValue(matrix, sourceId, targetId) {
    return matrix[matrixKey(sourceId, targetId)] || 0;
}

function getMatrixGames(matrix, sourceId, targetId) {
    return matrix[matrixKey(sourceId, targetId)] || 0;
}

function dataPrimaryRole(hero) {
    if (!hero) return "unknown";
    if (hero.primaryRole) return hero.primaryRole;
    var roles = hero.roles || [];
    return roles.length ? roles[0].key : "unknown";
}

function addRoleBaselineValue(bucket, sourceId, targetId, value, games) {
    var source = heroById[sourceId];
    var target = heroById[targetId];
    if (!source || !target) return;
    var key = matrixKey(dataPrimaryRole(source), dataPrimaryRole(target));
    var weight = Math.max(1, toNumber(games, 0));
    if (!bucket[key]) bucket[key] = { sum: 0, games: 0 };
    bucket[key].sum += value * weight;
    bucket[key].games += weight;
}

function finalizeRoleBaseline(bucket) {
    var out = {};
    Object.keys(bucket).forEach(function(key) {
        var row = bucket[key];
        if (row.games > 0) out[key] = row.sum / row.games;
    });
    return out;
}

function loadHeroData() {
    if (!files.exists(HERO_DATA_FILE)) {
        throw new Error("找不到英雄資料：" + HERO_DATA_FILE);
    }
    dataPayload = parseJsonText(readTextFile(HERO_DATA_FILE));
    heroes = dataPayload.heroes || [];
    heroById = {};
    heroByName = {};
    counterMatrix = {};
    counterGamesMatrix = {};
    counterRoleBaseline = {};
    partnerMatrix = {};
    partnerGamesMatrix = {};
    partnerRoleBaseline = {};
    sideWinRate = {};
    orderWinRate = {};

    heroes.forEach(function(hero) {
        heroById[hero.id] = hero;
        heroByName[lookupKey(hero.name)] = hero;
        if (hero.name) heroByName[String(hero.name).trim().toLowerCase()] = hero;
    });

    Object.keys(NAMEALIASES).forEach(function(alias) {
        var canonical = NAMEALIASES[alias];
        var hero = heroByName[lookupKey(canonical)];
        if (hero) heroByName[lookupKey(alias)] = hero;
    });

    var counterRoleBucket = {};
    var partnerRoleBucket = {};

    (dataPayload.counters || []).forEach(function(row) {
        var adjusted = Math.abs(toNumber(row.delta, 0)) * confidence(row.games);
        var value = row.type === "counter" ? adjusted : -adjusted;
        addMatrixValue(counterMatrix, row.sourceId, row.targetId, value);
        addMatrixGames(counterGamesMatrix, row.sourceId, row.targetId, row.games); // DATA_DRIVEN: 數據驅動重構 - keep matchup sample size for fallback.
        addRoleBaselineValue(counterRoleBucket, row.sourceId, row.targetId, value, row.games);
    });

    (dataPayload.partners || []).forEach(function(row) {
        var adjusted = Math.abs(toNumber(row.delta, 0)) * confidence(row.games);
        var value = row.type === "best" ? adjusted : -adjusted;
        addMatrixValue(partnerMatrix, row.sourceId, row.targetId, value);
        addMatrixGames(partnerGamesMatrix, row.sourceId, row.targetId, row.games); // DATA_DRIVEN: 數據驅動重構 - keep synergy sample size for fallback.
        addRoleBaselineValue(partnerRoleBucket, row.sourceId, row.targetId, value, row.games);
    });

    counterRoleBaseline = finalizeRoleBaseline(counterRoleBucket);
    partnerRoleBaseline = finalizeRoleBaseline(partnerRoleBucket);

    (dataPayload.sideStats || []).forEach(function(row) {
        if (row.side && typeof row.winRate === "number") {
            sideWinRate[matrixKey(row.heroId, row.side)] = row.winRate;
        }
    });

    (dataPayload.orderStats || []).forEach(function(row) {
        if (row.side && row.pickStage && typeof row.positionWinRate === "number") {
            orderWinRate[orderKey(row.heroId, row.side, row.pickStage)] = {
                winRate: row.positionWinRate,
                pickShare: toNumber(row.pickShare, 0)
            };
        }
    });

    dataReady = heroes.length > 0;
    resetRecommendationCache(); // DATA_DRIVEN: 數據驅動重構 - hero data reload invalidates scoring memoization.
}
function releaseTemplates() {
    templates.forEach(function(item) {
        try {
            if (item.img) item.img.recycle();
        } catch (e) {}
    });
    templates = [];
}

function loadTemplatesFromDir(dir) {
    releaseTemplates();
    templateUnmatchedCount = 0;
    if (!files.exists(dir)) throw new Error("找不到模板資料夾：" + dir);
    if (!files.isDir(dir)) throw new Error("模板路徑不是資料夾：" + dir);

    var names = files.listDir(dir, function(name) {
        var lower = String(name).toLowerCase();
        var ok = hasFileExtension(lower, [".png", ".jpg", ".jpeg", ".webp"]);
        return ok && files.isFile(files.join(dir, name));
    });
    if (!names || names.length === 0) throw new Error("模板資料夾沒有圖片");

    names.forEach(function(name) {
        var path = files.join(dir, name);
        var img = images.read(path);
        if (!img) return;
        var rawName = files.getNameWithoutExtension(path);
        var heroName = normalizeHeroName(rawName);
        var hero = heroByName[lookupKey(heroName)] || null;
        if (!hero) templateUnmatchedCount++;
        templates.push({
            name: name,
            rawName: rawName,
            heroName: hero ? hero.name : heroName,
            heroId: hero ? hero.id : null,
            path: path,
            img: img
        });
    });
    if (templates.length === 0) throw new Error("模板圖片讀取失敗");
}

function ensureTemplatesLoaded() {
    if (!templates || templates.length === 0) loadTemplatesFromDir(TEMPLATE_DIR);
}

function uniqueByHero(list) {
    var map = {};
    list.forEach(function(item) {
        var key = item.heroId ? "id:" + item.heroId : "name:" + item.heroName;
        if (!map[key] || toNumber(item.similarity, 0) > toNumber(map[key].similarity, 0)) map[key] = item;
    });
    var out = [];
    Object.keys(map).forEach(function(key) {
        out.push(map[key]);
    });
    return out;
}

function scanRegion(screen, region, side) {
    var hits = [];
    templates.forEach(function(tpl) {
        var result = images.matchTemplate(screen, tpl.img, {
            region: region,
            threshold: THRESHOLD,
            max: MAX_RESULTS_PER_TEMPLATE
        });
        if (result && result.matches && result.matches.length > 0) {
            result.matches.forEach(function(m) {
                hits.push({
                    side: side,
                    heroName: tpl.heroName,
                    heroId: tpl.heroId,
                    similarity: m.similarity,
                    x: parseInt(m.point.x),
                    y: parseInt(m.point.y)
                });
            });
        }
    });
    hits = uniqueByHero(hits);
    hits.sort(function(a, b) { return a.y - b.y; });
    return hits;
}

function namesFromHits(hits) {
    return hits.map(function(hit) { return hit.heroName; });
}

function idsFromHits(hits) {
    return hits.filter(function(hit) { return hit.heroId; }).map(function(hit) { return hit.heroId; });
}

function buildVerticalNames(names) {
    if (!names || names.length === 0) return "未識別";
    return names.join("\n");
}

function recognizeLineups() {
    ensureTemplatesLoaded();
    var screen = captureScreen();
    if (!screen) throw new Error("截圖失敗");

    try {
        var allyHits = scanRegion(screen, REGION_ALLY, "ally");
        var enemyHits = scanRegion(screen, REGION_ENEMY, "enemy");
        var unmatched = allyHits.concat(enemyHits).filter(function(hit) { return !hit.heroId; }).map(function(hit) { return hit.heroName; });
        return {
            allyHits: allyHits,
            enemyHits: enemyHits,
            allyIds: idsFromHits(allyHits),
            enemyIds: idsFromHits(enemyHits),
            allyNames: namesFromHits(allyHits),
            enemyNames: namesFromHits(enemyHits),
            allyText: buildVerticalNames(namesFromHits(allyHits)),
            enemyText: buildVerticalNames(namesFromHits(enemyHits)),
            unmatched: unmatched
        };
    } finally {
        try {
            if (screen) screen.recycle();
        } catch (e) {}
    }
}

