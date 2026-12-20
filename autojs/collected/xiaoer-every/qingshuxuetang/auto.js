// ==UserScript==
// @name         青书学堂测试辅助控制台
// @namespace    https://degree.qingshuxuetang.com/
// @version      2026-05-04
// @description  课件学习、讨论补分、作业辅助三模块测试脚本
// @author       OpenAI Codex
// @match        https://degree.qingshuxuetang.com/jxust/Student/*
// @noframes
// @grant        GM_getValue
// @grant        GM_setValue
// @grant        GM_addStyle
// @run-at       document-idle
// ==/UserScript==

function handleStudyVideoCompletion(deps) {
    if (!deps || typeof deps.tryNextCourseware !== 'function') {
        throw new TypeError('handleStudyVideoCompletion requires tryNextCourseware');
    }
    if (deps.tryNextCourseware()) {
        if (typeof deps.onNextCourseware === 'function') {
            deps.onNextCourseware();
        }
        return 'next_courseware';
    }
    if (typeof deps.markRecheckScore === 'function') {
        deps.markRecheckScore();
    }
    if (typeof deps.navigateToScore === 'function') {
        deps.navigateToScore();
    }
    return 'recheck_score';
}

function isStudyVideoComplete(video) {
    if (!video) {
        return false;
    }
    if (video.ended) {
        return true;
    }
    const duration = Number(video.duration);
    const currentTime = Number(video.currentTime);
    if (!Number.isFinite(duration) || !Number.isFinite(currentTime) || duration <= 1) {
        return false;
    }
    return currentTime >= duration - 0.5;
}

function extractCoursewareNodeId(rawValue) {
    const raw = String(rawValue || '');
    const match = raw.match(/CoursewareNodesManager\.onMenuClick\(['"]([^'"]+)['"]\)/);
    return match ? match[1] : '';
}

function chooseStudyVideo(videos) {
    const list = Array.from(videos || []);
    const vjsVideo = list.find((video) => String(video.className || '').includes('vjs-tech')) || null;
    const playable = list.filter((video) => {
        const duration = Number(video.duration);
        return Boolean(video.currentSrc || video.src) || Number.isFinite(duration) && duration > 1 || video.readyState > 0;
    });
    return playable.find((video) => video === vjsVideo) ||
        playable[0] ||
        vjsVideo ||
        null;
}

(function () {
    'use strict';

    if (window.top !== window.self) {
        return;
    }
    if (document.documentElement?.dataset.qsxtAutoAssistantBooted === '1') {
        return;
    }
    if (document.documentElement) {
        document.documentElement.dataset.qsxtAutoAssistantBooted = '1';
    }

    const APP_ID = 'qsxt-auto-assistant';
    const STORAGE_KEY = `${APP_ID}:state`;
    const MAX_LOGS = 160;
    const SCORE_LIMITS = {
        study: 40,
        discussion: 10,
    };
    const STUDY_POINTS_PER_BLOCK = 2;
    const STUDY_MINUTES_PER_BLOCK = 5;
    const STUDY_BUFFER_SECONDS = 45;
    const HEARTBEAT_INTERVAL = 5000;
    const FETCH_RETRY_DELAYS = [1500, 4000, 8000];
    const MODULE_RETRY_PLAN = [
        { delay: 1500, mode: 'rerun' },
        { delay: 5000, mode: 'rerun' },
        { delay: 1500, mode: 'reload' },
        { delay: 1500, mode: 'reenter' },
    ];
    const RETRYABLE_HTTP_STATUSES = new Set([408, 429, 500, 502, 503, 504]);

    const gm = {
        get(key, fallback) {
            if (typeof GM_getValue === 'function') {
                return GM_getValue(key, fallback);
            }
            try {
                const raw = localStorage.getItem(key);
                return raw == null ? fallback : JSON.parse(raw);
            } catch (error) {
                return fallback;
            }
        },
        set(key, value) {
            if (typeof GM_setValue === 'function') {
                GM_setValue(key, value);
                return;
            }
            localStorage.setItem(key, JSON.stringify(value));
        },
        style(css) {
            if (typeof GM_addStyle === 'function') {
                GM_addStyle(css);
                return;
            }
            const inject = () => {
                const target = document.head || document.documentElement || document.body;
                if (!target) {
                    return false;
                }
                const style = document.createElement('style');
                style.textContent = css;
                target.appendChild(style);
                return true;
            };
            if (!inject()) {
                document.addEventListener('DOMContentLoaded', inject, { once: true });
            }
        },
    };

    const DEFAULT_STATE = {
        ui: {
            collapsed: false,
            activeTab: 'study',
        },
        runtime: {
            activeModule: null,
        },
        courses: [],
        logs: [],
        study: {
            active: false,
            paused: false,
            phase: 'idle',
            retryKey: '',
            retryCount: 0,
            selectedCourseIndex: -1,
            courseIndex: 0,
            currentCourse: null,
            targetSeconds: 0,
            playedSeconds: 0,
            lastHeartbeatAt: 0,
        },
        discussion: {
            active: false,
            paused: false,
            phase: 'idle',
            retryKey: '',
            retryCount: 0,
            courseIndex: 0,
            currentCourse: null,
            targetPosts: 0,
            postedCount: 0,
            batchSeed: '',
        },
        homework: {
            active: false,
            paused: false,
            phase: 'idle',
            retryKey: '',
            retryCount: 0,
            selectedCourseIndex: -1,
            currentCourse: null,
            quizId: '',
            isRetest: false,
            waitingManualSubmit: false,
        },
    };

    const runtime = {
        timers: {
            study: null,
            homework: null,
            retry: null,
        },
        studyVideo: {
            element: null,
            endedHandler: null,
            completionPending: false,
        },
        discussionBusy: false,
        panel: null,
    };

    const state = loadState();

    init();

    function init() {
        installStyles();
        renderPanel();
        bindPanelEvents();
        bindWindowGuards();
        hydrateCoursesFromCurrentPage();
        refreshPanel();
        setTimeout(() => {
            runActiveModule().catch((error) => {
                logMessage('system', `自动恢复失败：${error.message}`, 'error');
            });
        }, 800);
        window.QSXT_AUTO_ASSISTANT = {
            state,
            startStudyModule,
            startDiscussionModule,
            startHomeworkModule,
            stopModule,
            pauseModule,
            resumeModule,
            clearState,
            ensureCourseCache,
        };
    }

    function bindWindowGuards() {
        window.addEventListener('beforeunload', (event) => {
            if (!state.homework.waitingManualSubmit || activeModule() !== 'homework') {
                return;
            }
            if (!readHomeworkAnswerProgress()?.answered) {
                return;
            }
            event.preventDefault();
            event.returnValue = '';
        });
    }

    function deepClone(value) {
        return JSON.parse(JSON.stringify(value));
    }

    function deepMerge(target, source) {
        const output = Array.isArray(target) ? target.slice() : { ...target };
        if (!source || typeof source !== 'object') {
            return output;
        }
        Object.keys(source).forEach((key) => {
            const sourceValue = source[key];
            const targetValue = output[key];
            if (Array.isArray(sourceValue)) {
                output[key] = sourceValue.slice();
            } else if (sourceValue && typeof sourceValue === 'object') {
                output[key] = deepMerge(targetValue && typeof targetValue === 'object' ? targetValue : {}, sourceValue);
            } else {
                output[key] = sourceValue;
            }
        });
        return output;
    }

    function loadState() {
        try {
            const raw = gm.get(STORAGE_KEY, '');
            if (!raw) {
                return deepClone(DEFAULT_STATE);
            }
            const parsed = typeof raw === 'string' ? JSON.parse(raw) : raw;
            return deepMerge(deepClone(DEFAULT_STATE), parsed);
        } catch (error) {
            console.warn('[QSXT]', 'loadState failed', error);
            return deepClone(DEFAULT_STATE);
        }
    }

    function saveState() {
        state.logs = state.logs.slice(-MAX_LOGS);
        gm.set(STORAGE_KEY, JSON.stringify(state));
        refreshPanel();
    }

    function clearState() {
        stopAllTimers();
        const fresh = deepClone(DEFAULT_STATE);
        Object.keys(state).forEach((key) => delete state[key]);
        Object.assign(state, fresh);
        saveState();
        logMessage('system', '已清空脚本状态。');
    }

    function moduleLabel(module) {
        return {
            study: '课件学习',
            discussion: '讨论补分',
            homework: '作业辅助',
            system: '系统',
        }[module] || module;
    }

    function logMessage(module, message, level = 'info') {
        const entry = {
            time: new Date().toLocaleTimeString('zh-CN', { hour12: false }),
            module,
            level,
            message,
        };
        state.logs.push(entry);
        saveState();
        const prefix = `[${moduleLabel(module)}]`;
        if (level === 'error') {
            console.error(prefix, message);
        } else if (level === 'warn') {
            console.warn(prefix, message);
        } else {
            console.log(prefix, message);
        }
    }

    function wait(ms) {
        return new Promise((resolve) => window.setTimeout(resolve, ms));
    }

    function isRetryableStatus(status) {
        return RETRYABLE_HTTP_STATUSES.has(Number(status));
    }

    function buildHttpError(response) {
        const error = new Error(`请求失败：${response.status}`);
        error.status = response.status;
        return error;
    }

    async function fetchWithRetry(url, options = {}) {
        const {
            retries = FETCH_RETRY_DELAYS.length,
            retryDelays = FETCH_RETRY_DELAYS,
            ...requestOptions
        } = options;
        const method = String(requestOptions.method || 'GET').toUpperCase();
        const canRetry = method === 'GET' || method === 'HEAD';
        let lastError = null;

        for (let attempt = 0; attempt <= retries; attempt += 1) {
            try {
                const response = await fetch(url, {
                    credentials: 'include',
                    ...requestOptions,
                });
                if (response.ok) {
                    return response;
                }
                const error = buildHttpError(response);
                lastError = error;
                if (!canRetry || !isRetryableStatus(response.status) || attempt >= retries) {
                    throw error;
                }
            } catch (error) {
                lastError = error;
                if (!canRetry || !isRetryableStatus(error?.status) || attempt >= retries) {
                    throw error;
                }
            }
            await wait(retryDelays[Math.min(attempt, retryDelays.length - 1)]);
        }

        throw lastError || new Error('请求失败');
    }

    async function poll(fn, options = {}) {
        const timeout = options.timeout || 15000;
        const interval = options.interval || 250;
        const start = Date.now();
        while (Date.now() - start < timeout) {
            const result = await fn();
            if (result) {
                return result;
            }
            await wait(interval);
        }
        return null;
    }

    function parseNumber(text) {
        const match = String(text || '').replace(/,/g, '').match(/-?\d+(?:\.\d+)?/);
        return match ? Number(match[0]) : NaN;
    }

    function shortCourseName(title) {
        return String(title || '').replace(/\s+/g, ' ').replace(/\(.*?\)/g, '').trim();
    }

    function buildBatchSeed() {
        const now = new Date();
        const parts = [
            now.getFullYear(),
            String(now.getMonth() + 1).padStart(2, '0'),
            String(now.getDate()).padStart(2, '0'),
            String(now.getHours()).padStart(2, '0'),
            String(now.getMinutes()).padStart(2, '0'),
        ];
        return parts.join('');
    }

    function pageInfo() {
        const url = new URL(location.href);
        return {
            pathname: url.pathname,
            searchParams: url.searchParams,
            isCourseList: /\/Student\/Course\/CourseList$/i.test(url.pathname),
            isCourseStudy: /\/Student\/Course\/CourseStudy$/i.test(url.pathname),
            isCourseShow: /\/Student\/Course\/CourseShow$/i.test(url.pathname),
            isExercisePaper: /\/Student\/ExercisePaper$/i.test(url.pathname),
            tabType: url.searchParams.get('tabType') || '',
        };
    }

    function getCurrentCourseParams() {
        const info = pageInfo();
        if (!info.isCourseStudy && !info.isCourseShow && !info.isExercisePaper) {
            return null;
        }
        const courseId = Number(info.searchParams.get('courseId'));
        const teachPlanId = Number(info.searchParams.get('teachPlanId'));
        const periodId = Number(info.searchParams.get('periodId'));
        if (!courseId || !teachPlanId || !periodId) {
            return null;
        }
        return {
            courseId,
            teachPlanId,
            periodId,
            title: getVisibleCourseTitle(),
        };
    }

    function getVisibleCourseTitle() {
        const candidates = [
            '.course-name-span',
            '.course-name',
            '.content-area .course-title',
            '.content-area-header h1',
            '.content-area-header h2',
            '.course-basic-info h1',
            '.course-basic-info h2',
            '.course-basic-info .title',
        ];
        for (const selector of candidates) {
            const node = document.querySelector(selector);
            if (node && node.textContent.trim()) {
                return node.textContent.trim();
            }
        }
        const headline = Array.from(document.querySelectorAll('h1, h2, h3, div, span')).find((node) => {
            const text = node.textContent.trim();
            return text.includes('(专升本)') && text.length < 80;
        });
        return headline ? headline.textContent.trim() : '';
    }

    function courseListUrl() {
        return `${location.origin}/jxust/Student/Course/CourseList`;
    }

    function buildCourseStudyUrl(course, tabType = '') {
        const base = `${location.origin}/jxust/Student/Course/CourseStudy?courseId=${course.courseId}&teachPlanId=${course.teachPlanId}&periodId=${course.periodId}`;
        return tabType ? `${base}&tabType=${tabType}` : base;
    }

    function buildExercisePaperUrl(course, quizId, isRetest) {
        const base = `${location.origin}/jxust/Student/ExercisePaper?courseId=${course.courseId}&quizId=${quizId}&teachPlanId=${course.teachPlanId}&periodId=${course.periodId}`;
        return isRetest ? `${base}&isRetest=true` : base;
    }

    function navigateTo(url) {
        if (location.href === url) {
            return false;
        }
        location.href = url;
        return true;
    }

    function reloadCurrentPage() {
        location.reload();
        return true;
    }

    function parseCourseCardsFromDocument(doc) {
        const nodes = Array.from(doc.querySelectorAll('#currentCourseDiv .course-item > div[onclick*="studentStudyDetect("]'));
        return nodes.map((node, index) => {
            const onclick = node.getAttribute('onclick') || '';
            const match = onclick.match(/studentStudyDetect\((\d+),\s*(\d+),\s*(\d+)\)/);
            if (!match) {
                return null;
            }
            const title = node.querySelector('.course-name-span')?.textContent?.trim() || node.querySelector('p')?.textContent?.trim() || `课程${index + 1}`;
            return {
                index,
                courseId: Number(match[1]),
                teachPlanId: Number(match[2]),
                periodId: Number(match[3]),
                title,
            };
        }).filter(Boolean);
    }

    function hydrateCoursesFromCurrentPage() {
        if (!pageInfo().isCourseList) {
            return;
        }
        const courses = parseCourseCardsFromDocument(document);
        if (courses.length) {
            state.courses = courses;
            saveState();
        }
    }

    async function fetchText(url) {
        const response = await fetchWithRetry(url);
        return response.text();
    }

    async function fetchJson(url, options = {}) {
        const response = await fetchWithRetry(url, options);
        return response.json();
    }

    async function ensureCourseCache(force = false) {
        if (!force && state.courses.length) {
            return state.courses;
        }
        if (pageInfo().isCourseList) {
            hydrateCoursesFromCurrentPage();
            return state.courses;
        }
        const html = await fetchText(courseListUrl());
        const doc = new DOMParser().parseFromString(html, 'text/html');
        const courses = parseCourseCardsFromDocument(doc);
        if (courses.length) {
            state.courses = courses;
            saveState();
        }
        return state.courses;
    }

    function activeModule() {
        return state.runtime.activeModule;
    }

    function anyOtherModuleRunning(nextModule) {
        return activeModule() && activeModule() !== nextModule;
    }

    function stopAllTimers() {
        Object.keys(runtime.timers).forEach((key) => {
            if (runtime.timers[key]) {
                window.clearInterval(runtime.timers[key]);
                runtime.timers[key] = null;
            }
        });
    }

    function clearRetryTimer() {
        if (runtime.timers.retry) {
            window.clearTimeout(runtime.timers.retry);
            runtime.timers.retry = null;
        }
    }

    function getModuleRetryStep(attempt) {
        return MODULE_RETRY_PLAN[attempt - 1] || null;
    }

    function getModuleRetryNotice(step, count) {
        if (!step) {
            return '';
        }
        if (step.mode === 'rerun') {
            return `将在 ${(step.delay / 1000).toFixed(1)} 秒后第 ${count} 次重试。`;
        }
        if (step.mode === 'reload') {
            return '连续两次仍未恢复，将刷新当前页面后重试。';
        }
        if (step.mode === 'reenter') {
            return '刷新后仍未恢复，将回课程列表重进当前课程。';
        }
        return '将继续重试。';
    }

    function performModuleRetryStep(step) {
        if (!step) {
            return false;
        }
        if (step.mode === 'reload') {
            return reloadCurrentPage();
        }
        if (step.mode === 'reenter') {
            return navigateTo(courseListUrl());
        }
        return false;
    }

    function resetModuleRetry(module, shouldSave = false) {
        const moduleState = state[module];
        if (!moduleState || (!moduleState.retryKey && !moduleState.retryCount)) {
            return;
        }
        clearRetryTimer();
        moduleState.retryKey = '';
        moduleState.retryCount = 0;
        if (shouldSave) {
            saveState();
        }
    }

    function scheduleModuleRetry(module, retryKey, reason, action) {
        const moduleState = state[module];
        if (!moduleState?.active || moduleState.paused || activeModule() !== module) {
            return false;
        }
        const nextCount = moduleState.retryKey === retryKey ? moduleState.retryCount + 1 : 1;
        const step = getModuleRetryStep(nextCount);
        if (!step) {
            moduleState.retryKey = '';
            moduleState.retryCount = 0;
            saveState();
            logMessage(module, `${reason}，已按“1.5 秒重试 → 5 秒重试 → 刷新当前页 → 回课程列表重进课程”完整尝试，仍未恢复，请稍后手动继续。`, 'error');
            return false;
        }
        moduleState.retryKey = retryKey;
        moduleState.retryCount = nextCount;
        saveState();

        clearRetryTimer();
        logMessage(module, `${reason}，${getModuleRetryNotice(step, nextCount)}`, 'warn');
        runtime.timers.retry = window.setTimeout(() => {
            runtime.timers.retry = null;
            if (!state[module].active || state[module].paused || activeModule() !== module) {
                return;
            }
            Promise.resolve(performModuleRetryStep(step))
                .then((handled) => {
                    // Same-page retries can no-op on navigation; fall back to rerunning the module.
                    if (handled !== true) {
                        return runActiveModule();
                    }
                    return null;
                })
                .catch((error) => {
                    logMessage(module, `重试失败：${error.message}`, 'error');
                });
        }, step.delay);
        return true;
    }

    function stopModule(module, silent = false) {
        if (module === 'study' && runtime.timers.study) {
            window.clearInterval(runtime.timers.study);
            runtime.timers.study = null;
        }
        if (module === 'study') {
            clearStudyVideoBinding();
        }
        if (module === 'homework' && runtime.timers.homework) {
            window.clearInterval(runtime.timers.homework);
            runtime.timers.homework = null;
        }
        clearRetryTimer();
        state[module] = deepClone(DEFAULT_STATE[module]);
        if (state.runtime.activeModule === module) {
            state.runtime.activeModule = null;
        }
        saveState();
        if (!silent) {
            logMessage(module, '已停止模块。', 'warn');
        }
    }

    function pauseModule(module) {
        if (!state[module].active) {
            return;
        }
        state[module].paused = true;
        clearRetryTimer();
        saveState();
        if (module === 'study' && runtime.timers.study) {
            window.clearInterval(runtime.timers.study);
            runtime.timers.study = null;
        }
        if (module === 'study') {
            clearStudyVideoBinding();
        }
        logMessage(module, '已暂停。');
    }

    function resumeModule(module) {
        if (!state[module].active) {
            return;
        }
        if (anyOtherModuleRunning(module)) {
            logMessage(module, `当前 ${moduleLabel(activeModule())} 正在运行，请先停止它。`, 'warn');
            return;
        }
        state.runtime.activeModule = module;
        state[module].paused = false;
        saveState();
        logMessage(module, '继续执行。');
        runActiveModule().catch((error) => {
            logMessage(module, `恢复失败：${error.message}`, 'error');
        });
    }

    function startStudyModule() {
        if (anyOtherModuleRunning('study')) {
            logMessage('study', `当前 ${moduleLabel(activeModule())} 正在运行，请先停止它。`, 'warn');
            return;
        }
        ensureCourseCache(true).then((courses) => {
            const selectedIndex = Number(state.study.selectedCourseIndex);
            const hasSelectedCourse = isValidCourseIndex(selectedIndex, courses);
            const startIndex = hasSelectedCourse ? selectedIndex : 0;
            if (!courses.length) {
                logMessage('study', '未读取到当前课程列表。', 'error');
                return;
            }
            state.runtime.activeModule = 'study';
            state.study = deepMerge(deepClone(DEFAULT_STATE.study), {
                active: true,
                paused: false,
                phase: 'goto_course',
                selectedCourseIndex: hasSelectedCourse ? selectedIndex : -1,
                courseIndex: startIndex,
                currentCourse: courses[startIndex],
            });
            saveState();
            if (hasSelectedCourse) {
                logMessage('study', `已选择课程：${courses[startIndex].title}`);
            } else {
                logMessage('study', `已载入 ${courses.length} 门当前课程，从第 1 门开始。`);
            }
            runActiveModule().catch((error) => {
                logMessage('study', `执行失败：${error.message}`, 'error');
            });
        }).catch((error) => {
            logMessage('study', `读取课程列表失败：${error.message}`, 'error');
        });
    }

    function startDiscussionModule() {
        if (anyOtherModuleRunning('discussion')) {
            logMessage('discussion', `当前 ${moduleLabel(activeModule())} 正在运行，请先停止它。`, 'warn');
            return;
        }
        ensureCourseCache(true).then((courses) => {
            if (!courses.length) {
                logMessage('discussion', '未读取到当前课程列表。', 'error');
                return;
            }
            state.runtime.activeModule = 'discussion';
            state.discussion = deepMerge(deepClone(DEFAULT_STATE.discussion), {
                active: true,
                paused: false,
                phase: 'goto_course',
                courseIndex: 0,
                currentCourse: courses[0],
                batchSeed: buildBatchSeed(),
            });
            saveState();
            logMessage('discussion', `已载入 ${courses.length} 门当前课程，从第 1 门开始。`);
            runActiveModule().catch((error) => {
                logMessage('discussion', `执行失败：${error.message}`, 'error');
            });
        }).catch((error) => {
            logMessage('discussion', `读取课程列表失败：${error.message}`, 'error');
        });
    }

    function startHomeworkModule() {
        if (anyOtherModuleRunning('homework')) {
            logMessage('homework', `当前 ${moduleLabel(activeModule())} 正在运行，请先停止它。`, 'warn');
            return;
        }
        ensureCourseCache(true).then((courses) => {
            const index = Number(state.homework.selectedCourseIndex);
            if (!courses.length) {
                logMessage('homework', '未读取到当前课程列表。', 'error');
                return;
            }
            if (!Number.isInteger(index) || index < 0 || index >= courses.length) {
                logMessage('homework', '请先选择要辅助作业的课程。', 'warn');
                return;
            }
            state.runtime.activeModule = 'homework';
            state.homework = deepMerge(deepClone(DEFAULT_STATE.homework), {
                active: true,
                paused: false,
                phase: 'goto_course',
                selectedCourseIndex: index,
                currentCourse: courses[index],
            });
            saveState();
            logMessage('homework', `已选择课程：${courses[index].title}`);
            runActiveModule().catch((error) => {
                logMessage('homework', `执行失败：${error.message}`, 'error');
            });
        }).catch((error) => {
            logMessage('homework', `读取课程列表失败：${error.message}`, 'error');
        });
    }

    async function runActiveModule() {
        const module = activeModule();
        if (!module) {
            return;
        }
        if (module === 'study') {
            await runStudyModule();
            return;
        }
        if (module === 'discussion') {
            await runDiscussionModule();
            return;
        }
        if (module === 'homework') {
            await runHomeworkModule();
        }
    }

    function getCourseByIndex(index) {
        return state.courses[index] || null;
    }

    function isValidCourseIndex(index, courses = state.courses) {
        return Number.isInteger(index) && index >= 0 && index < courses.length;
    }

    function getStudyLastCourseIndex(courses = state.courses) {
        const selectedIndex = Number(state.study.selectedCourseIndex);
        return isValidCourseIndex(selectedIndex, courses) ? selectedIndex : courses.length - 1;
    }

    function getStudyCompletionMessage(courses = state.courses) {
        return isValidCourseIndex(Number(state.study.selectedCourseIndex), courses)
            ? '课件学习模块已完成所选课程。'
            : '课件学习模块已完成全部当前课程。';
    }

    function clickCourseCard(course) {
        const target = Array.from(document.querySelectorAll('#currentCourseDiv .course-item > div[onclick*="studentStudyDetect("]')).find((node) => {
            const onclick = node.getAttribute('onclick') || '';
            return onclick.includes(`studentStudyDetect(${course.courseId}, ${course.teachPlanId}, ${course.periodId})`) ||
                onclick.includes(`studentStudyDetect(${course.courseId},${course.teachPlanId},${course.periodId})`);
        });
        if (!target) {
            return false;
        }
        target.click();
        return true;
    }

    function advanceCourse(module) {
        state[module].courseIndex += 1;
        state[module].phase = 'goto_course';
        state[module].retryKey = '';
        state[module].retryCount = 0;
        state[module].currentCourse = getCourseByIndex(state[module].courseIndex);
        if (module === 'study') {
            state.study.playedSeconds = 0;
            state.study.targetSeconds = 0;
            state.study.lastHeartbeatAt = 0;
        }
        if (module === 'discussion') {
            state.discussion.targetPosts = 0;
            state.discussion.postedCount = 0;
            state.discussion.batchSeed = buildBatchSeed();
        }
        saveState();
    }

    function finishModule(module, message) {
        const summary = message || '模块执行完毕。';
        stopModule(module, true);
        logMessage(module, summary);
    }

    function readScoreValueByLabel(label) {
        const listItems = Array.from(document.querySelectorAll('li'));
        const candidate = listItems.find((node) => node.textContent.replace(/\s+/g, '').includes(label.replace(/\s+/g, '')));
        if (!candidate) {
            return NaN;
        }
        const texts = Array.from(candidate.querySelectorAll('span, div')).map((node) => node.textContent.trim()).filter(Boolean);
        const reversed = texts.slice().reverse();
        for (const text of reversed) {
            const value = parseNumber(text);
            if (Number.isFinite(value)) {
                return value;
            }
        }
        return parseNumber(candidate.textContent);
    }

    async function runStudyModule() {
        if (!state.study.active || state.study.paused) {
            return;
        }
        try {
            await ensureCourseCache();
        } catch (error) {
            scheduleModuleRetry('study', 'course-cache', `读取课程列表失败：${error.message}`, () => navigateTo(courseListUrl()));
            return;
        }
        const courses = state.courses;
        if (!courses.length) {
            scheduleModuleRetry('study', 'course-cache-empty', '课程缓存为空。', () => navigateTo(courseListUrl()));
            return;
        }
        if (state.study.courseIndex > getStudyLastCourseIndex(courses)) {
            finishModule('study', getStudyCompletionMessage(courses));
            return;
        }
        const course = courses[state.study.courseIndex];
        state.study.currentCourse = course;
        saveState();

        const info = pageInfo();
        if (info.isCourseList) {
            if (clickCourseCard(course)) {
                resetModuleRetry('study', true);
                logMessage('study', `进入课程：${course.title}`);
                return;
            }
            scheduleModuleRetry('study', `course-card-${course.courseId}`, '课程列表未找到目标课程卡片。', () => navigateTo(courseListUrl()));
            return;
        }
        if (info.isCourseShow) {
            const params = getCurrentCourseParams();
            if (!params || params.courseId !== course.courseId) {
                navigateTo(buildCourseStudyUrl(course));
                return;
            }
            startStudyHeartbeat(course);
            return;
        }
        if (info.isCourseStudy) {
            const params = getCurrentCourseParams();
            if (!params || params.courseId !== course.courseId) {
                navigateTo(buildCourseStudyUrl(course));
                return;
            }
            if (info.tabType === 'score') {
                handleStudyScore(course);
                return;
            }
            if (state.study.phase === 'play') {
                const opened = openContinueStudy();
                if (!opened) {
                    scheduleModuleRetry('study', `open-courseware-${course.courseId}`, '未找到“继续学习”或课件节点，准备刷新页面后重试。', () => reloadCurrentPage());
                }
                return;
            }
            navigateTo(buildCourseStudyUrl(course, 'score'));
            return;
        }
        navigateTo(courseListUrl());
    }

    function handleStudyScore(course) {
        const current = readScoreValueByLabel('课件学习');
        if (!Number.isFinite(current)) {
            scheduleModuleRetry('study', `study-score-${course.courseId}`, '读取课件学习分数失败。', () => navigateTo(buildCourseStudyUrl(course, 'score')));
            return;
        }
        resetModuleRetry('study', true);
        if (current >= SCORE_LIMITS.study) {
            const willContinueToNextCourse = state.study.courseIndex < getStudyLastCourseIndex();
            logMessage('study', `${course.title} 课件学习已满分 (${current}/${SCORE_LIMITS.study})，${willContinueToNextCourse ? '切换下一门课程。' : '结束当前选择范围。'}`);
            advanceCourse('study');
            if (state.study.courseIndex > getStudyLastCourseIndex()) {
                finishModule('study', getStudyCompletionMessage());
                return;
            }
            navigateTo(courseListUrl());
            return;
        }
        const missingScore = SCORE_LIMITS.study - current;
        const targetSeconds = Math.ceil((missingScore / STUDY_POINTS_PER_BLOCK) * STUDY_MINUTES_PER_BLOCK * 60 + STUDY_BUFFER_SECONDS);
        state.study.phase = 'play';
        state.study.targetSeconds = targetSeconds;
        state.study.playedSeconds = 0;
        state.study.lastHeartbeatAt = 0;
        saveState();
        logMessage('study', `${course.title} 当前课件分 ${current}/${SCORE_LIMITS.study}，预计补看 ${(targetSeconds / 60).toFixed(1)} 分钟。`);
        navigateTo(buildCourseStudyUrl(course));
    }

    function openContinueStudy() {
        const continueLink = document.querySelector('a[href*="openCourseware("]');
        if (continueLink) {
            continueLink.click();
            return true;
        }
        const lessonLink = document.querySelector('a[href*="CoursewareNodesManager.onMenuClick"]');
        if (lessonLink) {
            lessonLink.click();
            return true;
        }
        return false;
    }

    function getCurrentNodeId() {
        return new URL(location.href).searchParams.get('nodeId') || '';
    }

    function listCoursewareLinks() {
        const selector = 'a[href*="CoursewareNodesManager.onMenuClick"], [onclick*="CoursewareNodesManager.onMenuClick"]';
        return Array.from(document.querySelectorAll(selector)).map((node) => {
            const raw = `${node.getAttribute('href') || ''} ${node.getAttribute('onclick') || ''}`;
            return {
                node,
                nodeId: extractCoursewareNodeId(raw),
                text: node.textContent.trim(),
            };
        }).filter((item) => item.nodeId);
    }

    function clickNextCourseware() {
        const currentNodeId = getCurrentNodeId();
        const links = listCoursewareLinks();
        if (!links.length) {
            return false;
        }
        if (!currentNodeId) {
            links[0].node.click();
            return true;
        }
        const currentIndex = links.findIndex((item) => item.nodeId === currentNodeId);
        const next = currentIndex >= 0 ? links[currentIndex + 1] : links[0];
        if (!next) {
            return false;
        }
        next.node.click();
        return true;
    }

    function clearStudyVideoBinding() {
        if (runtime.studyVideo.element && runtime.studyVideo.endedHandler) {
            runtime.studyVideo.element.removeEventListener('ended', runtime.studyVideo.endedHandler);
        }
        runtime.studyVideo.element = null;
        runtime.studyVideo.endedHandler = null;
        runtime.studyVideo.completionPending = false;
    }

    function markStudyForScoreRecheck() {
        state.study.phase = 'recheck_score';
        state.study.lastHeartbeatAt = 0;
        saveState();
    }

    function completeCurrentStudyCourseware(course) {
        return handleStudyVideoCompletion({
            tryNextCourseware: clickNextCourseware,
            onNextCourseware: () => {
                logMessage('study', '当前视频播放结束，切换下一课件。');
            },
            markRecheckScore: () => {
                markStudyForScoreRecheck();
                logMessage('study', '当前课程视频已播放完毕，返回成绩页复核。');
            },
            navigateToScore: () => {
                navigateTo(buildCourseStudyUrl(course, 'score'));
            },
        });
    }

    function maybeCompleteCurrentStudyCourseware(course) {
        if (runtime.studyVideo.completionPending) {
            return false;
        }
        runtime.studyVideo.completionPending = true;
        completeCurrentStudyCourseware(course);
        return true;
    }

    function bindStudyVideoEndedHandler(video, course) {
        if (!video) {
            clearStudyVideoBinding();
            return;
        }
        if (runtime.studyVideo.element === video) {
            if (!isStudyVideoComplete(video)) {
                runtime.studyVideo.completionPending = false;
            }
            return;
        }
        clearStudyVideoBinding();
        runtime.studyVideo.element = video;
        runtime.studyVideo.endedHandler = () => {
            if (!state.study.active || state.study.paused || activeModule() !== 'study' || !pageInfo().isCourseShow) {
                return;
            }
            maybeCompleteCurrentStudyCourseware(course);
        };
        video.addEventListener('ended', runtime.studyVideo.endedHandler);
    }

    function muteAllVideos() {
        document.querySelectorAll('video').forEach((video) => {
            video.muted = true;
            video.volume = 0;
        });
    }

    function clickPlayOverlayIfNeeded() {
        const buttons = Array.from(document.querySelectorAll('button')).filter((node) => {
            const text = `${node.getAttribute('aria-label') || ''} ${node.textContent || ''}`;
            return /Play Video/i.test(text);
        });
        if (buttons[0]) {
            buttons[0].click();
            return true;
        }
        return false;
    }

    async function ensureVideoIsPlaying() {
        muteAllVideos();
        const video = chooseStudyVideo(document.querySelectorAll('video'));
        if (!video) {
            return null;
        }
        video.muted = true;
        video.volume = 0;
        if (isStudyVideoComplete(video)) {
            return video;
        }
        if (video.paused) {
            clickPlayOverlayIfNeeded();
            try {
                await video.play();
            } catch (error) {
                // Ignore autoplay failures, overlay click may still work.
            }
        }
        return video;
    }

    function startStudyHeartbeat(course) {
        if (runtime.timers.study) {
            return;
        }
        logMessage('study', `开始播放 ${course.title}。`);
        runtime.timers.study = window.setInterval(async () => {
            if (!state.study.active || state.study.paused || activeModule() !== 'study') {
                window.clearInterval(runtime.timers.study);
                runtime.timers.study = null;
                clearStudyVideoBinding();
                return;
            }
            if (!pageInfo().isCourseShow) {
                window.clearInterval(runtime.timers.study);
                runtime.timers.study = null;
                clearStudyVideoBinding();
                return;
            }
            const now = Date.now();
            const video = await ensureVideoIsPlaying();
            if (!video) {
                const moved = clickNextCourseware();
                if (!moved) {
                    logMessage('study', '当前课件页未找到视频，且无法切换下一课件。', 'warn');
                }
                return;
            }
            bindStudyVideoEndedHandler(video, course);
            if (state.study.lastHeartbeatAt && !video.paused && video.readyState >= 2) {
                state.study.playedSeconds += Math.max(0, (now - state.study.lastHeartbeatAt) / 1000);
            }
            state.study.lastHeartbeatAt = now;
            saveState();

            if (isStudyVideoComplete(video)) {
                maybeCompleteCurrentStudyCourseware(course);
            }
            if (state.study.playedSeconds >= state.study.targetSeconds) {
                window.clearInterval(runtime.timers.study);
                runtime.timers.study = null;
                clearStudyVideoBinding();
                markStudyForScoreRecheck();
                logMessage('study', `已达到目标播放时长 ${(state.study.targetSeconds / 60).toFixed(1)} 分钟，返回成绩页复核。`);
                navigateTo(buildCourseStudyUrl(course, 'score'));
            }
        }, HEARTBEAT_INTERVAL);
    }

    async function runDiscussionModule() {
        if (!state.discussion.active || state.discussion.paused) {
            return;
        }
        try {
            await ensureCourseCache();
        } catch (error) {
            scheduleModuleRetry('discussion', 'course-cache', `读取课程列表失败：${error.message}`, () => navigateTo(courseListUrl()));
            return;
        }
        const courses = state.courses;
        if (!courses.length) {
            scheduleModuleRetry('discussion', 'course-cache-empty', '课程缓存为空。', () => navigateTo(courseListUrl()));
            return;
        }
        if (state.discussion.courseIndex >= courses.length) {
            finishModule('discussion', '讨论补分模块已完成全部当前课程。');
            return;
        }
        const course = courses[state.discussion.courseIndex];
        state.discussion.currentCourse = course;
        saveState();

        const info = pageInfo();
        if (info.isCourseList) {
            if (clickCourseCard(course)) {
                resetModuleRetry('discussion', true);
                logMessage('discussion', `进入课程：${course.title}`);
                return;
            }
            scheduleModuleRetry('discussion', `course-card-${course.courseId}`, '课程列表未找到目标课程卡片。', () => navigateTo(courseListUrl()));
            return;
        }
        if (info.isCourseStudy) {
            const params = getCurrentCourseParams();
            if (!params || params.courseId !== course.courseId) {
                navigateTo(buildCourseStudyUrl(course));
                return;
            }
            if (info.tabType === 'score') {
                handleDiscussionScore(course);
                return;
            }
            if (info.tabType === 'talk') {
                await handleDiscussionTalk(course);
                return;
            }
            navigateTo(buildCourseStudyUrl(course, 'score'));
            return;
        }
        navigateTo(courseListUrl());
    }

    function handleDiscussionScore(course) {
        const current = readScoreValueByLabel('课程讨论');
        if (!Number.isFinite(current)) {
            scheduleModuleRetry('discussion', `discussion-score-${course.courseId}`, '读取课程讨论分数失败。', () => navigateTo(buildCourseStudyUrl(course, 'score')));
            return;
        }
        resetModuleRetry('discussion', true);
        if (current >= SCORE_LIMITS.discussion) {
            logMessage('discussion', `${course.title} 课程讨论已满分 (${current}/${SCORE_LIMITS.discussion})，切换下一门。`);
            advanceCourse('discussion');
            if (state.discussion.courseIndex >= state.courses.length) {
                finishModule('discussion', '讨论补分模块已完成全部当前课程。');
                return;
            }
            navigateTo(courseListUrl());
            return;
        }
        state.discussion.phase = 'posting';
        state.discussion.targetPosts = Math.max(0, SCORE_LIMITS.discussion - current);
        state.discussion.postedCount = 0;
        state.discussion.batchSeed = buildBatchSeed();
        saveState();
        logMessage('discussion', `${course.title} 当前讨论分 ${current}/${SCORE_LIMITS.discussion}，需要新建 ${state.discussion.targetPosts} 个讨论。`);
        navigateTo(buildCourseStudyUrl(course, 'talk'));
    }

    function resolveDiscussionContext() {
        const iframe = document.querySelector('#talkContentFrame, iframe#talkContentFrame');
        if (iframe && iframe.contentDocument) {
            return {
                mode: 'iframe',
                doc: iframe.contentDocument,
                win: iframe.contentWindow,
            };
        }
        if (document.querySelector('#newPostBtn')) {
            return {
                mode: 'inline',
                doc: document,
                win: window,
            };
        }
        return null;
    }

    function buildDiscussionDraft(course, sequence) {
        const courseName = shortCourseName(course.title);
        const order = sequence + 1;
        const titles = [
            `${courseName} 学习体会 ${state.discussion.batchSeed}-${order}`,
            `${courseName} 课堂收获 ${state.discussion.batchSeed}-${order}`,
            `${courseName} 知识点整理 ${state.discussion.batchSeed}-${order}`,
            `${courseName} 学习记录 ${state.discussion.batchSeed}-${order}`,
        ];
        const bodies = [
            `这次学习 ${courseName} 时，我对课程中的核心概念有了更清晰的认识，也更能理解知识点之间的联系。`,
            `通过继续学习 ${courseName}，我把课堂内容和实际应用场景联系了起来，感觉理解比之前更扎实。`,
            `${courseName} 这一部分内容让我重新梳理了重点和难点，后续还想继续结合课件再复习一遍。`,
            `今天继续跟进 ${courseName} 的学习进度，对课程中涉及的关键知识点有了更系统的把握。`,
        ];
        return {
            title: titles[sequence % titles.length],
            body: bodies[sequence % bodies.length],
        };
    }

    async function handleDiscussionTalk(course) {
        if (runtime.discussionBusy) {
            return;
        }
        runtime.discussionBusy = true;
        try {
            const context = await poll(() => resolveDiscussionContext(), {
                timeout: 15000,
                interval: 400,
            });
            if (!context) {
                scheduleModuleRetry('discussion', `discussion-context-${course.courseId}`, '未找到讨论区上下文。', () => navigateTo(buildCourseStudyUrl(course, 'talk')));
                return;
            }
            resetModuleRetry('discussion', true);
            logMessage('discussion', `讨论区加载成功，模式：${context.mode}`);
            while (state.discussion.active && !state.discussion.paused && state.discussion.postedCount < state.discussion.targetPosts) {
                const draft = buildDiscussionDraft(course, state.discussion.postedCount);
                await openDiscussionDialog(context);
                await fillDiscussionDialog(context, draft.title, draft.body);
                await submitDiscussionDialog(context, draft.title);
                state.discussion.postedCount += 1;
                saveState();
                logMessage('discussion', `${course.title} 已发布 ${state.discussion.postedCount}/${state.discussion.targetPosts} 条讨论。`);
                await wait(1000);
            }
            state.discussion.phase = 'recheck_score';
            saveState();
            navigateTo(buildCourseStudyUrl(course, 'score'));
        } catch (error) {
            scheduleModuleRetry('discussion', `discussion-post-${course.courseId}`, `发帖失败：${error.message}`, () => navigateTo(buildCourseStudyUrl(course, 'talk')));
        } finally {
            runtime.discussionBusy = false;
        }
    }

    async function openDiscussionDialog(context) {
        const button = context.doc.querySelector('#newPostBtn');
        if (!button) {
            throw new Error('未找到“发起新讨论”按钮');
        }
        button.click();
        const ready = await poll(() => {
            const title = context.doc.querySelector('#postTitle');
            const saveBtn = context.doc.querySelector('#dlg-saveBtn');
            return title && saveBtn ? { title, saveBtn } : null;
        }, {
            timeout: 15000,
            interval: 300,
        });
        if (!ready) {
            throw new Error('发帖对话框未能打开');
        }
    }

    async function fillDiscussionDialog(context, title, body) {
        const titleInput = context.doc.querySelector('#postTitle');
        if (!titleInput) {
            throw new Error('未找到讨论标题输入框');
        }
        titleInput.value = '';
        titleInput.dispatchEvent(new Event('input', { bubbles: true }));
        titleInput.value = title;
        ['input', 'change', 'blur'].forEach((eventName) => {
            titleInput.dispatchEvent(new Event(eventName, { bubbles: true }));
        });

        const editorWindow = context.win;
        const textarea = context.doc.querySelector('#editor1');
        if (textarea) {
            textarea.value = body;
            ['input', 'change', 'blur'].forEach((eventName) => {
                textarea.dispatchEvent(new Event(eventName, { bubbles: true }));
            });
        }
        if (editorWindow && editorWindow.CKEDITOR && editorWindow.CKEDITOR.instances && editorWindow.CKEDITOR.instances.editor1) {
            editorWindow.CKEDITOR.instances.editor1.setData(body);
            editorWindow.CKEDITOR.instances.editor1.updateElement();
        }
        await wait(350);
    }

    async function submitDiscussionDialog(context, title) {
        const saveBtn = context.doc.querySelector('#dlg-saveBtn');
        if (!saveBtn) {
            throw new Error('未找到讨论发布按钮');
        }
        saveBtn.classList.remove('mock-student-disabled');
        saveBtn.click();
        const listed = await poll(() => {
            const bodyText = context.doc.body ? context.doc.body.innerText : '';
            return bodyText.includes(title);
        }, {
            timeout: 20000,
            interval: 500,
        });
        if (!listed) {
            throw new Error(`讨论“${title}”未在列表中回显`);
        }
    }

    async function runHomeworkModule() {
        if (!state.homework.active || state.homework.paused) {
            return;
        }
        try {
            await ensureCourseCache();
        } catch (error) {
            scheduleModuleRetry('homework', 'course-cache', `读取课程列表失败：${error.message}`, () => navigateTo(courseListUrl()));
            return;
        }
        const course = getCourseByIndex(Number(state.homework.selectedCourseIndex));
        if (!course) {
            logMessage('homework', '未找到已选择的课程。', 'error');
            return;
        }
        state.homework.currentCourse = course;
        saveState();

        const info = pageInfo();
        if (info.isCourseList) {
            if (clickCourseCard(course)) {
                resetModuleRetry('homework', true);
                logMessage('homework', `进入课程：${course.title}`);
                return;
            }
            scheduleModuleRetry('homework', `course-card-${course.courseId}`, '课程列表未找到目标课程卡片。', () => navigateTo(courseListUrl()));
            return;
        }
        if (info.isExercisePaper) {
            await handleExercisePaper(course);
            return;
        }
        if (info.isCourseStudy) {
            const params = getCurrentCourseParams();
            if (!params || params.courseId !== course.courseId) {
                navigateTo(buildCourseStudyUrl(course));
                return;
            }
            if (info.tabType === 'homework') {
                await handleHomeworkList(course);
                return;
            }
            navigateTo(buildCourseStudyUrl(course, 'homework'));
            return;
        }
        navigateTo(courseListUrl());
    }

    function extractQuizIdFromHomeworkPage() {
        const retestNode = Array.from(document.querySelectorAll('a, div, button')).find((node) => (node.textContent || '').includes('重新答题'));
        if (retestNode) {
            const onclick = retestNode.getAttribute('onclick') || '';
            const match = onclick.match(/gotoExercisePaper\('([^']+)'\s*,\s*(true|false)\)/i);
            if (match) {
                return {
                    quizId: match[1],
                    isRetest: match[2].toLowerCase() === 'true',
                };
            }
        }
        const startNode = Array.from(document.querySelectorAll('a')).find((node) => /答题/.test(node.textContent || ''));
        if (startNode) {
            const onclick = startNode.getAttribute('onclick') || '';
            const match = onclick.match(/gotoExercisePaper\('([^']+)'\s*,\s*(true|false)\)/i);
            if (match) {
                return {
                    quizId: match[1],
                    isRetest: match[2].toLowerCase() === 'true',
                };
            }
        }
        const answerLink = Array.from(document.querySelectorAll('a[href*="ViewQuiz?quizId="]')).find(Boolean);
        if (answerLink) {
            const match = (answerLink.getAttribute('href') || '').match(/quizId=([^&]+)/);
            if (match) {
                return {
                    quizId: match[1],
                    isRetest: true,
                };
            }
        }
        return null;
    }

    async function handleHomeworkList(course) {
        if (state.homework.waitingManualSubmit) {
            const bodyText = document.body.innerText;
            if (/已批改|已提交/.test(bodyText)) {
                finishModule('homework', `${course.title} 作业页已回到列表，请人工确认结果。`);
                return;
            }
            if (state.homework.quizId) {
                logMessage('homework', '检测到作业尚未提交，正在返回答题页继续保持待交卷状态。', 'warn');
                navigateTo(buildExercisePaperUrl(course, state.homework.quizId, !!state.homework.isRetest));
            }
            return;
        }
        const quizInfo = extractQuizIdFromHomeworkPage();
        if (!quizInfo) {
            scheduleModuleRetry('homework', `homework-list-${course.courseId}`, '未能在作业页找到答题入口或 quizId。', () => navigateTo(buildCourseStudyUrl(course, 'homework')));
            return;
        }
        state.homework.quizId = quizInfo.quizId;
        state.homework.isRetest = !!quizInfo.isRetest;
        state.homework.phase = 'open_exercise';
        resetModuleRetry('homework');
        saveState();
        logMessage('homework', `${course.title} 已识别 quizId：${quizInfo.quizId}`);
        navigateTo(buildExercisePaperUrl(course, quizInfo.quizId, quizInfo.isRetest));
    }

    function isSecurityVerificationVisible() {
        return Array.from(document.querySelectorAll('iframe')).some((iframe) => {
            try {
                const text = iframe.contentDocument?.body?.innerText || '';
                if (!/安全验证|拖动下方滑块/.test(text)) {
                    return false;
                }
                const rect = iframe.getBoundingClientRect();
                const style = window.getComputedStyle(iframe);
                return rect.width > 0 && rect.height > 0 && style.display !== 'none' && style.visibility !== 'hidden';
            } catch (error) {
                return false;
            }
        });
    }

    function flattenQuestions(questions) {
        const result = [];
        questions.forEach((question) => {
            if (Array.isArray(question.subQuestions) && question.subQuestions.length) {
                question.subQuestions.forEach((subQuestion) => {
                    result.push(subQuestion);
                });
                return;
            }
            result.push(question);
        });
        return result;
    }

    function parseSolutionLabels(solution) {
        if (!solution) {
            return [];
        }
        const raw = String(solution).trim().toUpperCase();
        if (!raw) {
            return [];
        }
        if (raw === '正确') {
            return ['A'];
        }
        if (raw === '错误') {
            return ['B'];
        }
        const normalized = raw.replace(/[，、；;|/]/g, ',').replace(/\s+/g, '');
        if (normalized.includes(',')) {
            return normalized.split(',').filter(Boolean);
        }
        const letters = normalized.match(/[A-Z]/g);
        return letters ? letters : [];
    }

    function fillQuestionBySolution(questionId, labels) {
        const container = document.getElementById(questionId);
        if (!container) {
            return false;
        }
        const desired = new Set(labels.map((label) => String(label).toUpperCase()));
        const inputs = Array.from(container.querySelectorAll('input[type="radio"], input[type="checkbox"]'));
        if (!inputs.length) {
            return false;
        }
        inputs.forEach((input) => {
            const value = String(input.value || '').toUpperCase();
            const shouldCheck = desired.has(value);
            if (shouldCheck && !input.checked) {
                input.click();
            }
            if (!shouldCheck && input.checked && input.type === 'checkbox') {
                input.click();
            }
        });
        return inputs.some((input) => desired.has(String(input.value || '').toUpperCase()) && input.checked);
    }

    function readHomeworkAnswerProgress() {
        const bodyText = document.body ? document.body.innerText : '';
        const match = bodyText.match(/已答\s*(\d+)\s*题[\s\S]{0,20}?未答\s*(\d+)\s*题/);
        if (!match) {
            return null;
        }
        return {
            answered: Number(match[1]),
            unanswered: Number(match[2]),
        };
    }

    function hasHomeworkSubmitButton() {
        return Array.from(document.querySelectorAll('button, a, input[type="button"], input[type="submit"]')).some((node) => {
            const text = `${node.textContent || ''} ${node.value || ''}`.trim();
            return text.includes('交卷');
        });
    }

    async function handleExercisePaper(course) {
        const quizId = new URL(location.href).searchParams.get('quizId') || state.homework.quizId;
        if (!quizId) {
            scheduleModuleRetry('homework', `exercise-quiz-${course.courseId}`, '当前答题页缺少 quizId。', () => navigateTo(buildCourseStudyUrl(course, 'homework')));
            return;
        }
        state.homework.quizId = quizId;
        saveState();

        if (state.homework.waitingManualSubmit) {
            const progress = readHomeworkAnswerProgress();
            if (progress && progress.answered > 0 && progress.unanswered === 0 && hasHomeworkSubmitButton()) {
                state.homework.phase = 'waiting_submit';
                saveState();
                return;
            }
            logMessage('homework', '检测到待交卷页答案未完整保留，正在重新填答一次。', 'warn');
            state.homework.waitingManualSubmit = false;
        }
        if (isSecurityVerificationVisible()) {
            state.homework.phase = 'waiting_verify';
            saveState();
            if (!runtime.timers.homework) {
                logMessage('homework', '检测到安全验证，请先手动完成，完成后脚本会自动继续填答。', 'warn');
                runtime.timers.homework = window.setInterval(() => {
                    if (!state.homework.active || state.homework.paused || activeModule() !== 'homework') {
                        window.clearInterval(runtime.timers.homework);
                        runtime.timers.homework = null;
                        return;
                    }
                    if (!isSecurityVerificationVisible()) {
                        window.clearInterval(runtime.timers.homework);
                        runtime.timers.homework = null;
                        handleExercisePaper(course).catch((error) => {
                            logMessage('homework', `验证完成后继续填答失败：${error.message}`, 'error');
                        });
                    }
                }, 2500);
            }
            return;
        }
        state.homework.phase = 'filling';
        saveState();
        try {
            const detail = await fetchJson(`/jxust/Student/DetailData?quizId=${encodeURIComponent(quizId)}`);
            const questions = flattenQuestions(detail?.data?.paperDetail?.questions || []);
            if (!questions.length) {
                scheduleModuleRetry('homework', `exercise-detail-${quizId}`, '作业详情中没有题目数据。', () => navigateTo(buildExercisePaperUrl(course, quizId, !!state.homework.isRetest)));
                return;
            }
            let filled = 0;
            let skipped = 0;
            questions.forEach((question) => {
                const labels = parseSolutionLabels(question.solution);
                if (!labels.length) {
                    skipped += 1;
                    return;
                }
                const ok = fillQuestionBySolution(question.questionId || question.id, labels);
                if (ok) {
                    filled += 1;
                } else {
                    skipped += 1;
                }
            });
            resetModuleRetry('homework');
            state.homework.phase = 'waiting_submit';
            state.homework.waitingManualSubmit = true;
            saveState();
            logMessage('homework', `${course.title} 已自动填答 ${filled} 题，${skipped} 题未处理。请手动点击“交卷”。`);
        } catch (error) {
            scheduleModuleRetry('homework', `exercise-fill-${quizId}`, `自动填答失败：${error.message}`, () => navigateTo(buildExercisePaperUrl(course, quizId, !!state.homework.isRetest)));
        }
    }

    function installStyles() {
        gm.style(`
#${APP_ID}-panel {
    position: fixed;
    top: 88px;
    right: 16px;
    width: 360px;
    max-height: calc(100vh - 110px);
    z-index: 999999;
    color: #14213d;
    background: rgba(255, 255, 255, 0.98);
    border: 1px solid rgba(20, 33, 61, 0.12);
    border-radius: 16px;
    box-shadow: 0 20px 60px rgba(20, 33, 61, 0.18);
    overflow: hidden;
    font-family: "Microsoft YaHei", "PingFang SC", sans-serif;
}
#${APP_ID}-panel * {
    box-sizing: border-box;
}
#${APP_ID}-panel.collapsed .qsxt-body {
    display: none;
}
#${APP_ID}-panel .qsxt-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 14px 16px;
    background: linear-gradient(135deg, #16324f, #216869);
    color: #fff;
}
#${APP_ID}-panel .qsxt-title {
    font-size: 15px;
    font-weight: 700;
}
#${APP_ID}-panel .qsxt-header-actions {
    display: flex;
    gap: 8px;
}
#${APP_ID}-panel button,
#${APP_ID}-panel select {
    font: inherit;
}
#${APP_ID}-panel .qsxt-icon-btn,
#${APP_ID}-panel .qsxt-btn {
    border: none;
    border-radius: 10px;
    cursor: pointer;
}
#${APP_ID}-panel .qsxt-icon-btn {
    width: 32px;
    height: 32px;
    color: #0d1b2a;
    background: #f8fafc;
}
#${APP_ID}-panel .qsxt-body {
    padding: 14px;
    overflow: auto;
    max-height: calc(100vh - 170px);
}
#${APP_ID}-panel .qsxt-tabs {
    display: flex;
    gap: 8px;
    margin-bottom: 12px;
}
#${APP_ID}-panel .qsxt-tab {
    flex: 1;
    padding: 8px 10px;
    border-radius: 999px;
    border: 1px solid #d7e2ea;
    background: #f8fafc;
    color: #284b63;
    cursor: pointer;
    text-align: center;
    font-size: 13px;
    font-weight: 600;
}
#${APP_ID}-panel .qsxt-tab.active {
    color: #fff;
    border-color: #2a9d8f;
    background: linear-gradient(135deg, #2a9d8f, #3a86ff);
}
#${APP_ID}-panel .qsxt-section {
    display: none;
    margin-bottom: 12px;
    padding: 14px;
    border-radius: 14px;
    border: 1px solid #ebf0f5;
    background: #fbfdff;
}
#${APP_ID}-panel .qsxt-section.active {
    display: block;
}
#${APP_ID}-panel .qsxt-section-title {
    margin: 0 0 8px;
    font-size: 15px;
    font-weight: 700;
}
#${APP_ID}-panel .qsxt-meta {
    display: grid;
    grid-template-columns: 88px 1fr;
    gap: 6px 8px;
    margin: 0 0 12px;
    font-size: 12px;
    line-height: 1.5;
}
#${APP_ID}-panel .qsxt-meta dt {
    color: #5c6b73;
}
#${APP_ID}-panel .qsxt-meta dd {
    margin: 0;
    color: #102a43;
    word-break: break-word;
}
#${APP_ID}-panel .qsxt-actions {
    display: flex;
    gap: 8px;
    flex-wrap: wrap;
}
#${APP_ID}-panel .qsxt-btn {
    padding: 8px 12px;
    background: #edf2f7;
    color: #16324f;
}
#${APP_ID}-panel .qsxt-btn.primary {
    background: linear-gradient(135deg, #2a9d8f, #52b788);
    color: #fff;
}
#${APP_ID}-panel .qsxt-btn.warn {
    background: #fef3c7;
    color: #92400e;
}
#${APP_ID}-panel .qsxt-btn.danger {
    background: #fee2e2;
    color: #b91c1c;
}
#${APP_ID}-panel .qsxt-select {
    width: 100%;
    margin-bottom: 10px;
    padding: 8px 10px;
    border-radius: 10px;
    border: 1px solid #d7e2ea;
    background: #fff;
}
#${APP_ID}-panel .qsxt-log-wrap {
    margin-top: 10px;
    border-top: 1px solid #edf2f7;
    padding-top: 10px;
}
#${APP_ID}-panel .qsxt-log-title {
    margin: 0 0 8px;
    font-size: 13px;
    font-weight: 700;
}
#${APP_ID}-panel .qsxt-log-list {
    display: flex;
    flex-direction: column;
    gap: 6px;
    max-height: 220px;
    overflow: auto;
    padding-right: 4px;
}
#${APP_ID}-panel .qsxt-log-item {
    padding: 8px 10px;
    border-radius: 10px;
    background: #f8fafc;
    font-size: 12px;
    line-height: 1.45;
}
#${APP_ID}-panel .qsxt-log-item.warn {
    background: #fff7ed;
}
#${APP_ID}-panel .qsxt-log-item.error {
    background: #fef2f2;
}
#${APP_ID}-panel .qsxt-log-item strong {
    color: #16324f;
}
#${APP_ID}-panel .qsxt-inline {
    display: flex;
    align-items: center;
    justify-content: space-between;
    gap: 10px;
}
        `);
    }

    function renderPanel() {
        const existingPanel = document.getElementById(`${APP_ID}-panel`);
        if (existingPanel) {
            runtime.panel = existingPanel;
            return;
        }
        const panel = document.createElement('aside');
        panel.id = `${APP_ID}-panel`;
        if (state.ui.collapsed) {
            panel.classList.add('collapsed');
        }
        panel.innerHTML = `
            <div class="qsxt-header">
                <div class="qsxt-title">青书学堂测试辅助</div>
                <div class="qsxt-header-actions">
                    <button class="qsxt-icon-btn" data-action="sync-courses" title="同步课程列表">↻</button>
                    <button class="qsxt-icon-btn" data-action="clear-state" title="清空状态">⌫</button>
                    <button class="qsxt-icon-btn" data-action="toggle-panel" title="收起/展开">▾</button>
                </div>
            </div>
            <div class="qsxt-body">
                <div class="qsxt-tabs">
                    <button class="qsxt-tab" data-tab="study">课件学习</button>
                    <button class="qsxt-tab" data-tab="discussion">讨论补分</button>
                    <button class="qsxt-tab" data-tab="homework">作业辅助</button>
                </div>

                <section class="qsxt-section" data-section="study">
                    <h3 class="qsxt-section-title">课件学习模块</h3>
                    <div class="qsxt-inline" style="margin-bottom:8px;">
                        <div style="font-size:12px;color:#5c6b73;">可选择单门课程，默认学习全部当前课程</div>
                        <button class="qsxt-btn" data-action="sync-courses">同步课程</button>
                    </div>
                    <select id="study-course-select" class="qsxt-select"></select>
                    <dl class="qsxt-meta">
                        <dt>状态</dt><dd id="study-status"></dd>
                        <dt>当前课程</dt><dd id="study-course"></dd>
                        <dt>当前步骤</dt><dd id="study-phase"></dd>
                        <dt>目标时长</dt><dd id="study-target"></dd>
                        <dt>已播放</dt><dd id="study-played"></dd>
                    </dl>
                    <div class="qsxt-actions">
                        <button class="qsxt-btn primary" data-action="start-study">开始</button>
                        <button class="qsxt-btn warn" data-action="pause-study">暂停</button>
                        <button class="qsxt-btn" data-action="resume-study">继续</button>
                        <button class="qsxt-btn danger" data-action="stop-study">停止</button>
                    </div>
                </section>

                <section class="qsxt-section" data-section="discussion">
                    <h3 class="qsxt-section-title">讨论模块</h3>
                    <dl class="qsxt-meta">
                        <dt>状态</dt><dd id="discussion-status"></dd>
                        <dt>当前课程</dt><dd id="discussion-course"></dd>
                        <dt>当前步骤</dt><dd id="discussion-phase"></dd>
                        <dt>目标数量</dt><dd id="discussion-target"></dd>
                        <dt>已发布</dt><dd id="discussion-posted"></dd>
                    </dl>
                    <div class="qsxt-actions">
                        <button class="qsxt-btn primary" data-action="start-discussion">开始</button>
                        <button class="qsxt-btn warn" data-action="pause-discussion">暂停</button>
                        <button class="qsxt-btn" data-action="resume-discussion">继续</button>
                        <button class="qsxt-btn danger" data-action="stop-discussion">停止</button>
                    </div>
                </section>

                <section class="qsxt-section" data-section="homework">
                    <h3 class="qsxt-section-title">作业辅助模块</h3>
                    <div class="qsxt-inline" style="margin-bottom:8px;">
                        <div style="font-size:12px;color:#5c6b73;">请选择要辅助的课程</div>
                        <button class="qsxt-btn" data-action="sync-courses">同步课程</button>
                    </div>
                    <select id="homework-course-select" class="qsxt-select"></select>
                    <dl class="qsxt-meta">
                        <dt>状态</dt><dd id="homework-status"></dd>
                        <dt>当前课程</dt><dd id="homework-course"></dd>
                        <dt>当前步骤</dt><dd id="homework-phase"></dd>
                        <dt>quizId</dt><dd id="homework-quiz"></dd>
                    </dl>
                    <div class="qsxt-actions">
                        <button class="qsxt-btn primary" data-action="start-homework">开始</button>
                        <button class="qsxt-btn warn" data-action="pause-homework">暂停</button>
                        <button class="qsxt-btn" data-action="resume-homework">继续</button>
                        <button class="qsxt-btn danger" data-action="stop-homework">停止</button>
                    </div>
                </section>

                <div class="qsxt-log-wrap">
                    <h4 class="qsxt-log-title">运行日志</h4>
                    <div id="qsxt-log-list" class="qsxt-log-list"></div>
                </div>
            </div>
        `;
        document.body.appendChild(panel);
        runtime.panel = panel;
    }

    function bindPanelEvents() {
        runtime.panel.addEventListener('click', (event) => {
            const button = event.target.closest('[data-action], [data-tab]');
            if (!button) {
                return;
            }
            const tab = button.dataset.tab;
            if (tab) {
                state.ui.activeTab = tab;
                saveState();
                return;
            }
            const action = button.dataset.action;
            switch (action) {
                case 'toggle-panel':
                    state.ui.collapsed = !state.ui.collapsed;
                    saveState();
                    break;
                case 'clear-state':
                    clearState();
                    break;
                case 'sync-courses':
                    ensureCourseCache(true).then((courses) => {
                        logMessage('system', `已同步 ${courses.length} 门当前课程。`);
                    }).catch((error) => {
                        logMessage('system', `同步课程失败：${error.message}`, 'error');
                    });
                    break;
                case 'start-study':
                    startStudyModule();
                    break;
                case 'pause-study':
                    pauseModule('study');
                    break;
                case 'resume-study':
                    resumeModule('study');
                    break;
                case 'stop-study':
                    stopModule('study');
                    break;
                case 'start-discussion':
                    startDiscussionModule();
                    break;
                case 'pause-discussion':
                    pauseModule('discussion');
                    break;
                case 'resume-discussion':
                    resumeModule('discussion');
                    break;
                case 'stop-discussion':
                    stopModule('discussion');
                    break;
                case 'start-homework':
                    startHomeworkModule();
                    break;
                case 'pause-homework':
                    pauseModule('homework');
                    break;
                case 'resume-homework':
                    resumeModule('homework');
                    break;
                case 'stop-homework':
                    stopModule('homework');
                    break;
                default:
                    break;
            }
        });
        runtime.panel.querySelector('#study-course-select').addEventListener('change', (event) => {
            state.study.selectedCourseIndex = Number(event.target.value);
            saveState();
        });
        runtime.panel.querySelector('#homework-course-select').addEventListener('change', (event) => {
            state.homework.selectedCourseIndex = Number(event.target.value);
            saveState();
        });
    }

    function formatDuration(seconds) {
        if (!seconds) {
            return '0分';
        }
        const safeSeconds = Math.max(0, Math.floor(seconds));
        const minutes = Math.floor(safeSeconds / 60);
        const restSeconds = safeSeconds % 60;
        return `${minutes}分${restSeconds}秒`;
    }

    function studyStatusText() {
        if (!state.study.active) {
            return '未启动';
        }
        if (state.study.paused) {
            return '已暂停';
        }
        return '运行中';
    }

    function discussionStatusText() {
        if (!state.discussion.active) {
            return '未启动';
        }
        if (state.discussion.paused) {
            return '已暂停';
        }
        return '运行中';
    }

    function homeworkStatusText() {
        if (!state.homework.active) {
            return '未启动';
        }
        if (state.homework.paused) {
            return '已暂停';
        }
        return state.homework.waitingManualSubmit ? '待人工交卷' : '运行中';
    }

    function phaseText(module, phase) {
        const maps = {
            study: {
                idle: '空闲',
                goto_course: '准备进入课程',
                play: '播放课件中',
                recheck_score: '回成绩页复核',
            },
            discussion: {
                idle: '空闲',
                goto_course: '准备进入课程',
                posting: '发布讨论中',
                recheck_score: '回成绩页复核',
            },
            homework: {
                idle: '空闲',
                goto_course: '准备进入课程',
                open_exercise: '进入作答页',
                waiting_verify: '等待安全验证',
                filling: '自动填答中',
                waiting_submit: '等待人工交卷',
            },
        };
        return maps[module]?.[phase] || phase || '空闲';
    }

    function refreshPanel() {
        if (!runtime.panel) {
            return;
        }
        runtime.panel.classList.toggle('collapsed', !!state.ui.collapsed);
        runtime.panel.querySelectorAll('.qsxt-tab').forEach((node) => {
            node.classList.toggle('active', node.dataset.tab === state.ui.activeTab);
        });
        runtime.panel.querySelectorAll('.qsxt-section').forEach((node) => {
            node.classList.toggle('active', node.dataset.section === state.ui.activeTab);
        });

        const studyCourse = state.study.currentCourse ? state.study.currentCourse.title : '—';
        runtime.panel.querySelector('#study-status').textContent = studyStatusText();
        runtime.panel.querySelector('#study-course').textContent = studyCourse;
        runtime.panel.querySelector('#study-phase').textContent = phaseText('study', state.study.phase);
        runtime.panel.querySelector('#study-target').textContent = formatDuration(state.study.targetSeconds);
        runtime.panel.querySelector('#study-played').textContent = formatDuration(state.study.playedSeconds);
        const studySelect = runtime.panel.querySelector('#study-course-select');
        const selectedStudy = Number(state.study.selectedCourseIndex);
        studySelect.innerHTML = '';
        const studyAllOption = document.createElement('option');
        studyAllOption.value = '-1';
        studyAllOption.textContent = state.courses.length ? '全部当前课程' : '请先同步课程';
        studySelect.appendChild(studyAllOption);
        state.courses.forEach((course, index) => {
            const option = document.createElement('option');
            option.value = String(index);
            option.textContent = `${index + 1}. ${course.title}`;
            if (index === selectedStudy) {
                option.selected = true;
            }
            studySelect.appendChild(option);
        });
        if (!state.courses.length || selectedStudy < 0) {
            studySelect.value = '-1';
        }

        const discussionCourse = state.discussion.currentCourse ? state.discussion.currentCourse.title : '—';
        runtime.panel.querySelector('#discussion-status').textContent = discussionStatusText();
        runtime.panel.querySelector('#discussion-course').textContent = discussionCourse;
        runtime.panel.querySelector('#discussion-phase').textContent = phaseText('discussion', state.discussion.phase);
        runtime.panel.querySelector('#discussion-target').textContent = String(state.discussion.targetPosts || 0);
        runtime.panel.querySelector('#discussion-posted').textContent = String(state.discussion.postedCount || 0);

        const homeworkCourse = state.homework.currentCourse ? state.homework.currentCourse.title : '—';
        runtime.panel.querySelector('#homework-status').textContent = homeworkStatusText();
        runtime.panel.querySelector('#homework-course').textContent = homeworkCourse;
        runtime.panel.querySelector('#homework-phase').textContent = phaseText('homework', state.homework.phase);
        runtime.panel.querySelector('#homework-quiz').textContent = state.homework.quizId || '—';

        const select = runtime.panel.querySelector('#homework-course-select');
        const selected = Number(state.homework.selectedCourseIndex);
        select.innerHTML = '';
        const placeholder = document.createElement('option');
        placeholder.value = '-1';
        placeholder.textContent = state.courses.length ? '请选择课程' : '请先同步课程';
        select.appendChild(placeholder);
        state.courses.forEach((course, index) => {
            const option = document.createElement('option');
            option.value = String(index);
            option.textContent = `${index + 1}. ${course.title}`;
            if (index === selected) {
                option.selected = true;
            }
            select.appendChild(option);
        });
        if (!state.courses.length || selected < 0) {
            select.value = '-1';
        }

        const logList = runtime.panel.querySelector('#qsxt-log-list');
        logList.innerHTML = '';
        state.logs.slice().reverse().forEach((entry) => {
            const item = document.createElement('div');
            item.className = `qsxt-log-item ${entry.level || 'info'}`;
            item.innerHTML = `<strong>${entry.time} · ${moduleLabel(entry.module)}</strong><br>${escapeHtml(entry.message)}`;
            logList.appendChild(item);
        });
    }

    function escapeHtml(text) {
        return String(text || '')
            .replace(/&/g, '&amp;')
            .replace(/</g, '&lt;')
            .replace(/>/g, '&gt;')
            .replace(/"/g, '&quot;')
            .replace(/'/g, '&#39;');
    }
})();
