// ==UserScript==
// @name         开放大学自动刷课
// @namespace    https://github.com/auto-course-helper
// @version      1.5.0
// @description  自动完成开放大学课程：智能跳过已完成活动、倍速视频、自动滚动、API一键刷完、一键完成资源、智能延迟、AI自动答题
// @author       Auto Course Helper
// @match        *://lms.ouchn.cn/*
// @grant        GM_setValue
// @grant        GM_getValue
// @grant        GM_deleteValue
// @grant        GM_xmlhttpRequest
// @grant        GM_addStyle
// @grant        GM_registerMenuCommand
// @grant        GM_notification
// @grant        unsafeWindow
// @connect      *
// @run-at       document-start
// @license      MIT
// ==/UserScript==

(function () {
  'use strict';

  // ==================== 可见性劫持 (document-start) ====================
  // 必须在页面脚本加载前执行，所以放在最外层同步执行
  const origHiddenDescriptor = Object.getOwnPropertyDescriptor(Document.prototype, 'hidden');
  const origVisibilityStateDescriptor = Object.getOwnPropertyDescriptor(Document.prototype, 'visibilityState');
  const origHasFocus = document.hasFocus.bind(document);

  let visibilityHijacked = false;

  function hijackVisibility() {
    if (visibilityHijacked) return;
    try {
      Object.defineProperty(document, 'hidden', { get: () => false, configurable: true });
      Object.defineProperty(document, 'visibilityState', { get: () => 'visible', configurable: true });
      document.hasFocus = () => true;
      document.addEventListener('visibilitychange', e => e.stopImmediatePropagation(), true);
      window.addEventListener('visibilitychange', e => e.stopImmediatePropagation(), true);
      // 也劫持 pagehide / blur 相关
      window.addEventListener('pagehide', e => e.stopImmediatePropagation(), true);
      window.addEventListener('blur', e => { if (e.target === window) e.stopImmediatePropagation(); }, true);
      visibilityHijacked = true;
      console.log('[AutoCourse] 可见性劫持已启用');
    } catch (e) {
      console.warn('[AutoCourse] 可见性劫持失败:', e.message);
    }
  }
  hijackVisibility();

  // ==================== 等待 DOM 就绪 ====================
  function onReady(fn) {
    if (document.readyState === 'loading') {
      document.addEventListener('DOMContentLoaded', fn);
    } else {
      fn();
    }
  }

  onReady(function () {
    if (window.__autoCourseInitialized) {
      console.log('[AutoCourse] 已初始化，跳过重复执行');
      return;
    }

    const isInIframe = window.self !== window.top;
    if (isInIframe) {
      console.log('[AutoCourse] 运行在iframe中，仅劫持可见性，不创建面板');
      hijackVisibility();
      return;
    }

    window.__autoCourseInitialized = true;

    hijackVisibility();

    // ==================== 默认设置 ====================
    const DEFAULT_SETTINGS = {
      theme: 'dark',
      playbackRate: 2,
      muted: true,
      scrollStep: 400,
      scrollInterval: 1500,
      delayBetweenActivities: 3000,
      apiMode: false,
      apiDelayMin: 5,
      apiDelayMax: 15,
      skipTypes: ['exam', 'forum', 'homework'],
      autoAnswerChoice: true,
      skipPractical: true
    };

    const DEFAULT_ANSWER_SETTINGS = {
      apiKey: '',
      model: 'deepseek-v4-flash',
      baseUrl: 'https://api.deepseek.com',
      parallelCount: 3,
      reasoningEffort: 'high',
      preset: 'flash-high',
      temperature: 0.3,
      topP: 1,
      maxTokens: 500,
      systemPrompt: ''
    };

    const DEFAULT_SYSTEM_PROMPT = `你是答题助手，必须严格按以下格式回答：

【选择题规则】
- 单选题：只返回一个字母（如：A）
- 多选题：按顺序连续返回字母（如：AB、ACD）
- 判断题：对返回A，错返回B

【填空题规则】
- 只返回答案内容
- 多空用英文逗号分隔

【严格禁止】
- 禁止添加任何解释文字
- 禁止重复题目内容
- 禁止添加引号或标点
- 禁止说"答案是"等前缀

现在请直接回答：`;

    // ==================== 存储层（与自动答题共享 autoAnswer_ 前缀） ====================
    const Storage = {
      _prefix: 'autoCourse_',
      get(key, defaultValue) {
        try {
          const val = GM_getValue(this._prefix + key);
          return val !== undefined ? val : defaultValue;
        } catch (e) {
          try {
            const raw = localStorage.getItem(this._prefix + key);
            return raw !== null ? JSON.parse(raw) : defaultValue;
          } catch { return defaultValue; }
        }
      },
      set(key, value) {
        try { GM_setValue(this._prefix + key, value); } catch (e) {
          try { localStorage.setItem(this._prefix + key, JSON.stringify(value)); } catch { /* ignore */ }
        }
      },
      remove(key) {
        try { GM_deleteValue(this._prefix + key); } catch (e) {
          try { localStorage.removeItem(this._prefix + key); } catch { /* ignore */ }
        }
      },
      // 读取自动答题脚本的 API 设置
      getSharedKey() {
        try {
          const val = GM_getValue('autoAnswer_settings');
          if (val && val.apiKey) return val.apiKey;
        } catch (e) { /* ignore */ }
        try {
          const raw = localStorage.getItem('autoAnswer_settings');
          if (raw) {
            const parsed = JSON.parse(raw);
            if (parsed && parsed.apiKey) return parsed.apiKey;
          }
        } catch (e) { /* ignore */ }
        return null;
      },
      getSharedSettings() {
        try {
          const val = GM_getValue('autoAnswer_settings');
          if (val) return val;
        } catch (e) { /* ignore */ }
        try {
          const raw = localStorage.getItem('autoAnswer_settings');
          if (raw) return JSON.parse(raw);
        } catch (e) { /* ignore */ }
        return null;
      }
    };

    // ==================== 工具函数 ====================
    function sleep(ms) {
      return new Promise(r => setTimeout(r, ms));
    }

    function randomInt(min, max) {
      return Math.floor(Math.random() * (max - min + 1)) + min;
    }

    function clampNumber(value, min, max, fallback = min) {
      const num = Number(value);
      if (!Number.isFinite(num)) return fallback;
      return Math.min(max, Math.max(min, num));
    }

    function formatClockTime(ts = Date.now()) {
      const d = new Date(ts);
      const pad = (n) => String(n).padStart(2, '0');
      return `${pad(d.getHours())}:${pad(d.getMinutes())}:${pad(d.getSeconds())}`;
    }

    function escapeHtml(text) {
      const d = document.createElement('div');
      d.textContent = text;
      return d.innerHTML;
    }

    function showNotification(message, type = 'info') {
      document.querySelectorAll('.ac-toast').forEach(el => el.remove());
      const bgMap = {
        info: 'linear-gradient(135deg, #3b82f6, #2563eb)',
        success: 'linear-gradient(135deg, #34d399, #059669)',
        error: 'linear-gradient(135deg, #ef4444, #dc2626)',
        warning: 'linear-gradient(135deg, #f59e0b, #d97706)'
      };
      const n = document.createElement('div');
      n.className = 'ac-toast';
      n.style.cssText = `position:fixed;top:16px;left:50%;transform:translateX(-50%);z-index:2147483646;max-width:420px;padding:10px 18px;background:${bgMap[type] || bgMap.info};color:#fff;border-radius:8px;box-shadow:0 6px 20px rgba(0,0,0,.25);font:500 13px/1.5 -apple-system,BlinkMacSystemFont,sans-serif;cursor:pointer;animation:ac-slideIn .3s ease-out;white-space:nowrap;`;
      n.textContent = message;
      document.body.appendChild(n);
      n.addEventListener('click', () => n.remove());
      setTimeout(() => { if (n.parentNode) n.remove(); }, 3000);
    }

    // ==================== API 控制器（直接调用后台API标记完成） ====================
    class ApiController {
      constructor(settings) {
        this.settings = settings;
        this.onLog = null;
        this.onSummary = null;
        this.onProgress = null;
        this._queue = [];
        this._activeCount = 0;
      }

      _log(level, message) {
        console.log(`[ApiController] ${message}`);
        if (this.onLog) this.onLog(level, message);
      }

      sleep(ms) {
        return new Promise(r => setTimeout(r, ms));
      }

      /**
       * 带重试的 fetch 封装（简化版）
       */
      async _fetch(url, options = {}) {
        const maxRetries = 3;
        for (let attempt = 0; attempt < maxRetries; attempt++) {
          if (!window._acRunning) throw new Error('API run stopped');

          try {
            const res = await fetch(url, {
              credentials: 'include',
              ...options,
              headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json',
                ...(options.headers || {})
              }
            });

            if (res.status === 429) {
              const s = randomInt(20, 30);
              this._log('warn', `限流(429) 第${attempt + 1}次重试，${s}秒后: ${url.split('/').slice(-1)[0]}`);
              await this.sleep(s * 1000);
              continue;
            }
            if (res.status === 418 || res.status === 401) {
              const s = randomInt(60, 180);
              this._log('warn', `异常(${res.status}) 第${attempt + 1}次重试，${s}秒后: ${url.split('/').slice(-1)[0]}`);
              await this.sleep(s * 1000);
              continue;
            }

            return res;
          } catch (err) {
            this._log('warn', `网络错误 第${attempt + 1}次重试: ${err.message}`);
            await this.sleep(5000);
          }
        }
        throw new Error(`请求失败(已重试${maxRetries}次): ${url}`);
      }

      /**
       * 标记活动已读
       * POST /api/course/activities-read/{activityId}
       */
      async postActivitiesRead(activityId, body = {}) {
        const url = `https://lms.ouchn.cn/api/course/activities-read/${activityId}`;
        const res = await this._fetch(url, {
          method: 'POST',
          body: JSON.stringify(body)
        });
        if (res.status === 201) {
          return res.json();
        } else {
          throw new Error(`标记活动已读失败: ${activityId}, status=${res.status}`);
        }
      }

      /**
       * 获取用户已完成的活动列表
       */
      async getDoneActivities(courseId) {
        const url = `https://lms.ouchn.cn/api/course/${courseId}/activity-reads-for-user`;
        const res = await this._fetch(url, { method: 'GET' });
        if (res.status === 200) {
          const data = await res.json();
          const allReads = data.activity_reads || [];
          const doneIds = allReads
            .filter(item => item.completeness !== 'part')
            .map(item => item.activity_id)
            .filter(Boolean);
          this._log('info', `activity-reads返回${allReads.length}条, 其中非part状态${doneIds.length}条`);
          return doneIds;
        } else {
          throw new Error(`获取已完成活动失败, status=${res.status}`);
        }
      }

      async getCompleteness(courseId) {
        const url = `https://lms.ouchn.cn/api/course/${courseId}/my-completeness`;
        const res = await this._fetch(url, { method: 'GET' });
        if (res.status === 200) {
          return await res.json();
        } else {
          throw new Error(`获取课程进度失败, status=${res.status}`);
        }
      }

      /**
       * 获取 globalData 上下文
       */
      useGlobalData() {
        try {
          return unsafeWindow.globalData;
        } catch (e) {
          throw new Error('无法获取 globalData，请确保在课程页面');
        }
      }

      /**
       * 提交视频观看统计
       * POST /statistics/api/online-videos
       */
      async postOnlineVideos({ module_id, activity_id, upload_id, syllabus_id, duration, courseMeta }) {
        duration = Math.floor(duration);

        let userId = '', orgId = '', orgName = '', orgCode = '', userNo = '', userName = '';
        let courseId = '', courseCode = '', courseName = '';
        let depId = '', depName = '', depCode = '';

        try {
          const gd = this.useGlobalData();
          userId = gd.user.id; orgId = gd.user.orgId; orgName = gd.user.orgName;
          orgCode = gd.user.orgCode; userNo = gd.user.userNo; userName = gd.user.name;
          courseId = gd.course.id; courseCode = gd.course.courseCode; courseName = gd.course.name;
          depId = gd.dept?.id || ''; depName = gd.dept?.name || ''; depCode = gd.dept?.code || '';
        } catch (e) { /* not on course page */ }

        if (courseMeta) {
          if (courseMeta.courseId) courseId = courseMeta.courseId;
          if (courseMeta.userId) userId = courseMeta.userId;
          if (courseMeta.orgId) orgId = courseMeta.orgId;
          if (courseMeta.orgName) orgName = courseMeta.orgName;
          if (courseMeta.orgCode) orgCode = courseMeta.orgCode;
          if (courseMeta.userNo) userNo = courseMeta.userNo;
          if (courseMeta.userName) userName = courseMeta.userName;
          if (courseMeta.courseCode) courseCode = courseMeta.courseCode;
          if (courseMeta.courseName) courseName = courseMeta.courseName;
          if (courseMeta.depId) depId = courseMeta.depId;
          if (courseMeta.depName) depName = courseMeta.depName;
          if (courseMeta.depCode) depCode = courseMeta.depCode;
        }

        const makeBody = (actionType) => {
          const body = {
            user_id: userId,
            org_id: orgId,
            course_id: courseId,
            module_id,
            syllabus_id,
            activity_id,
            upload_id,
            reply_id: null,
            comment_id: null,
            forum_type: '',
            action_type: actionType,
            is_teacher: false,
            is_student: true,
            is_final: null,
            is_formative: null,
            ts: Date.now(),
            user_agent: 'Mozilla/5.0 (Windows NT 10.0; WOW64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/113.0.5666.197 Safari/537.36',
            meeting_type: 'online_video',
            master_course_id: document.querySelector('#masterCourseId')?.value || '',
            org_name: orgName,
            org_code: orgCode,
            user_no: userNo,
            user_name: userName,
            course_code: courseCode,
            course_name: courseName,
            dep_id: depId,
            dep_name: depName,
            dep_code: depCode
          };
          if (actionType === 'play') {
            body.start_at = 0;
            body.end_at = duration;
            body.duration = duration;
          }
          return body;
        };

        for (const actionType of ['view', 'play']) {
          const body = makeBody(actionType);
          const res = await this._fetch('https://lms.ouchn.cn/statistics/api/online-videos', {
            method: 'POST',
            body: JSON.stringify(body)
          });
          if (res.status !== 204 && res.status !== 201) {
            throw new Error(`提交视频统计失败: status=${res.status}`);
          }
        }
      }

      /**
       * 获取所有课程活动
       */
      async getAllActives(courseId) {
        // 先获取模块列表
        const modulesRes = await this._fetch(`https://lms.ouchn.cn/api/courses/${courseId}/modules`, { method: 'GET' });
        if (modulesRes.status !== 200) {
          throw new Error(`获取模块失败, status=${modulesRes.status}`);
        }
        const modulesData = await modulesRes.json();
        const moduleIds = (modulesData.modules || []).map(m => m.id);

        // 获取所有活动
        const params = new URLSearchParams({
          module_ids: `[${moduleIds.join(',')}]`,
          activity_types: 'learning_activities,exams,classrooms,live_records,rollcalls'
        });
        const actRes = await this._fetch(`https://lms.ouchn.cn/api/course/${courseId}/all-activities?${params}`, { method: 'GET' });
        if (actRes.status !== 200) {
          throw new Error(`获取活动列表失败, status=${actRes.status}`);
        }
        const actData = await actRes.json();
        const groupTypeMap = {
          learning_activities: null,
          exams: 'exam',
          classrooms: 'classroom',
          live_records: 'live_record',
          rollcalls: 'rollcall'
        };
        const activities = [];
        const seen = new Set();
        for (const [groupName, fallbackType] of Object.entries(groupTypeMap)) {
          const items = Array.isArray(actData[groupName]) ? actData[groupName] : [];
          for (const item of items) {
            const activityId = item.id;
            if (!activityId || seen.has(activityId)) continue;
            seen.add(activityId);
            activities.push({
              type: item.type || fallbackType || groupName,
              activity_id: activityId,
              typeName: item.completion_criterion || item.title || item.name || groupName,
              uploads: item.uploads || [],
              module_id: item.module_id,
              course_id: item.course_id,
              syllabus_id: item.syllabus_id
            });
          }
        }
        return activities;
      }

      /**
       * 学习视频
       */
      async learnVideo(courseId, activityId, uploads, params) {
        if (uploads.length > 0) {
          for (const upload of uploads) {
            for (const video of upload.videos || []) {
              const duration = video.duration || 0;
              if (duration > 0) {
                await this.postActivitiesRead(activityId, { start: 0, end: duration });
              } else {
                await this.postActivitiesRead(activityId);
              }
              try {
                await this.postOnlineVideos({
                  ...params,
                  duration,
                  upload_id: video.id
                });
              } catch (statsErr) {
                this._log('warn', `视频统计提交失败(不影响完成): ${statsErr.message}`);
              }
              const s = randomInt(5, 8);
              this._log('info', `视频 ${video.id} 完成，等待${s}秒`);
              await this.sleep(s * 1000);
            }
            this._log('info', `音视频学习任务完成: ${upload.id}`);
            await this.sleep(randomInt(5, 8) * 1000);
          }
        } else {
          await this.postActivitiesRead(activityId);
          this._log('info', `视频无uploads数据，仅标记已读: ${activityId}`);
        }
      }

      /**
       * 学习页面/资料
       */
      async learnViewPage(courseId, activityId, uploads) {
        await this.postActivitiesRead(activityId);
        this._log('info', `页面任务完成: ${activityId}`);
        if (uploads && uploads.length > 0) {
          for (const upload of uploads) {
            await this.postActivitiesRead(activityId, { upload_id: upload.id });
          }
          this._log('info', `附件学习任务完成: ${activityId}`);
        }
      }

      /**
       * 论坛发帖回帖
       */
      async learnForum(courseId, activityId) {
        try {
          const actRes = await this._fetch(`https://lms.ouchn.cn/api/activities/${activityId}`, { method: 'GET' });
          if (actRes.status !== 200) {
            throw new Error('获取活动详情失败');
          }
          const actData = await actRes.json();
          const topicCategoryId = actData.topic_category_id;

          const topicBody = {
            category_id: topicCategoryId,
            content: '好好学习，天天向上' + Date.now(),
            title: '好好学习' + Date.now(),
            uploads: []
          };
          const topicRes = await this._fetch('https://lms.ouchn.cn/api/topics', {
            method: 'POST',
            body: JSON.stringify(topicBody)
          });

          if (topicRes.status === 403) {
            this._log('info', `论坛限制发帖，跳过: ${activityId}`);
            return true;
          }
          if (topicRes.status !== 201) {
            throw new Error(`发帖失败, status=${topicRes.status}`);
          }
          const topicData = await topicRes.json();
          const topicId = topicData.id;

          const replyBody = {
            content: '好好学习，天天向上' + Date.now(),
            uploads: []
          };
          const replyRes = await this._fetch(`https://lms.ouchn.cn/api/topics/${topicId}/replies`, {
            method: 'POST',
            body: JSON.stringify(replyBody)
          });
          if (replyRes.status !== 200 && replyRes.status !== 201) {
            throw new Error(`回帖失败: status=${replyRes.status}`);
          }
          this._log('info', `论坛任务完成, topic: ${topicId}`);
          return true;
        } catch (err) {
          if (err.message && err.message.includes('403')) {
            this._log('info', `论坛限制发帖，跳过: ${activityId}`);
            return true;
          }
          this._log('warn', `论坛任务失败: ${err.message}`);
          return false;
        }
      }

      /**
       * 主流程：获取所有活动并逐一完成
       */
      async getCourseList() {
        const allCourses = [];
        let page = 1;
        const pageSize = 20;
        while (true) {
          const conditions = JSON.stringify({ status: ['ongoing'], keyword: '' });
          const url = `https://lms.ouchn.cn/api/my-courses?conditions=${encodeURIComponent(conditions)}&fields=id,name,display_name,completeness,is_closed,is_started,course_type&page=${page}&page_size=${pageSize}`;
          const res = await this._fetch(url, { method: 'GET' });
          if (res.status !== 200) {
            throw new Error(`获取课程列表失败, status=${res.status}`);
          }
          const data = await res.json();
          const courses = data.courses || [];
          allCourses.push(...courses);
          const totalPages = data.pages || 1;
          if (page >= totalPages) break;
          page++;
          await this.sleep(500);
        }
        return allCourses;
      }

      async runAll(courseId) {
        const startedAt = Date.now();
        if (!courseId) {
          try {
            const globalData = this.useGlobalData();
            courseId = globalData.course.id;
          } catch (e) {
            throw new Error('runAll: 未提供courseId且无法从globalData获取');
          }
        }
        this._log('info', `开始API刷课, courseId: ${courseId}`);

        let cachedUserMeta = {};
        try {
          const gd = this.useGlobalData();
          cachedUserMeta = {
            userId: gd.user.id,
            orgId: gd.user.orgId,
            orgName: gd.user.orgName,
            orgCode: gd.user.orgCode,
            userNo: gd.user.userNo,
            userName: gd.user.name,
            courseCode: gd.course?.courseCode,
            courseName: gd.course?.name,
            depId: gd.dept?.id,
            depName: gd.dept?.name,
            depCode: gd.dept?.code
          };
        } catch (e) {
          this._log('warn', '无法获取globalData，视频统计可能不完整');
        }

        const activities = await this.getAllActives(courseId);
        const doneIds = new Set(await this.getDoneActivities(courseId));
        const total = activities.length;
        const initialDone = doneIds.size;
        this._log('info', `总活动: ${total}, 已完成: ${initialDone}, 待完成: ${total - initialDone}`);

        try {
          const completeness = await this.getCompleteness(courseId);
          if (completeness && completeness.completeness !== undefined) {
            this._log('info', `当前课程完成度: ${Math.round((completeness.completeness || 0) * 100)}%`);
          }
        } catch (e) { /* ignore */ }

        let completed = 0;
        let skipped = 0;
        let failed = 0;

        for (let i = 0; i < activities.length; i++) {
          if (!window._acRunning) {
            this._log('info', '用户手动停止');
            return;
          }

          const { type, activity_id, uploads, typeName } = activities[i];

          if (doneIds.has(activity_id)) {
            this._log('info', `[${i + 1}/${total}] ✓ 已完成，跳过: ${typeName || type}`);
            skipped++;
            continue;
          }

          if (this.settings.skipPractical && (type === 'homework' || (typeName && /实训|作业|实操/.test(typeName)))) {
            this._log('info', `[${i + 1}/${total}] ⊘ 跳过实训题: ${typeName || type}`);
            skipped++;
            continue;
          }

          this._log('info', `[${i + 1}/${total}] ▶ 开始: ${typeName || type} (${type})`);

          if (this.onProgress) this.onProgress(i + 1, total, completed, skipped, failed);

          try {
            let taskCompleted = true;

            switch (type) {
              case 'page':
                await this.learnViewPage(courseId, activity_id, []);
                break;
              case 'forum':
                taskCompleted = await this.learnForum(courseId, activity_id);
                break;
              case 'material':
                await this.learnViewPage(courseId, activity_id, uploads);
                break;
              case 'online_video':
                await this.learnVideo(courseId, activity_id, uploads, { ...activities[i], courseMeta: { courseId, ...cachedUserMeta } });
                break;
              case 'exam':
                await this.postActivitiesRead(activity_id);
                this._log('info', `测验任务完成（仅标记已读）: ${activity_id}`);
                break;
              case 'classroom':
              case 'live_record':
              case 'rollcall':
              case 'homework':
                await this.postActivitiesRead(activity_id);
                this._log('info', `${type}任务完成（仅标记已读）: ${activity_id}`);
                break;
              default:
                await this.postActivitiesRead(activity_id);
                this._log('info', `未专门处理的类型: ${type}（已标记已读）`);
                break;
            }

            if (!taskCompleted) {
              throw new Error(`任务失败: ${activity_id} (${typeName})`);
            }

            completed++;
            doneIds.add(activity_id);
            const userDelay = Math.floor((this.settings.delayBetweenActivities || 3000) / 1000);
            const delayMap = { page: [1, 3], material: [1, 3], online_video: [3, 8], forum: [5, 10] };
            const [dMin, dMax] = delayMap[type] || [this.settings.apiDelayMin || 5, this.settings.apiDelayMax || 15];
            const delayS = userDelay > 0 ? randomInt(Math.max(dMin, userDelay), Math.max(dMax, userDelay)) : randomInt(dMin, dMax);
            this._log('info', `学习完成 (${completed}个)，休息${delayS}秒`);
            await this.sleep(delayS * 1000);
          } catch (err) {
            failed++;
            this._log('error', `[${i + 1}/${total}] ${typeName} 失败: ${err.message}`);
          }
        }

        const elapsed = Math.floor((Date.now() - startedAt) / 1000);
        const elapsedStr = elapsed >= 60 ? `${Math.floor(elapsed / 60)}分${elapsed % 60}秒` : `${elapsed}秒`;
        this._log(elapsed > 0 ? 'success' : 'info', `API刷课完成! 总计${total} 完成${completed} 跳过${skipped} 失败${failed} 耗时${elapsedStr}`);

        try {
          const completeness = await this.getCompleteness(courseId);
          if (completeness && completeness.completeness !== undefined) {
            this._log('info', `最终课程完成度: ${Math.round((completeness.completeness || 0) * 100)}%`);
          }
        } catch (e) { /* ignore */ }

        if (this.onSummary) {
          this.onSummary({ total, skipped, completed, failed, elapsed: elapsedStr });
        }
      }

      async getSubmission(examId, submissionId) {
        const url = `https://lms.ouchn.cn/api/exams/${examId}/submissions/${submissionId}`;
        const res = await this._fetch(url, { method: 'GET' });
        if (res.status === 200) {
          return await res.json();
        } else {
          throw new Error(`获取测验提交记录失败, status=${res.status}`);
        }
      }

      parseExamAnswers(data) {
        if (!data || !data.subjects_data) return null;
        const subjects = data.subjects_data.subjects || [];
        const submissionScoreData = data.submission_score_data;
        const submissionData = data.submission_data;
        const result = { title: data.exam_title || '未命名测验', rows: [] };

        subjects.forEach(row => {
          const item = { id: row.id, subject: '', options: [], answers: [], type: row.type };
          try {
            const tmp = document.createElement('div');
            tmp.innerHTML = row.description || '';
            item.subject = (tmp.textContent || tmp.innerText || '').trim();
          } catch (e) {
            item.subject = (row.description || '').trim();
          }
          if (item.subject.length < 2) return;

          (row.options || []).forEach(option => {
            let optText = '';
            try {
              const tmp = document.createElement('div');
              tmp.innerHTML = option.content || '';
              optText = (tmp.textContent || tmp.innerText || '').trim();
            } catch (e) {
              optText = (option.content || '').trim();
            }
            item.options.push(optText);
            if (option.is_answer) {
              item.answers.push(optText);
            } else if (!('is_answer' in option)) {
              if (submissionScoreData && submissionScoreData[item.id] === row.point) {
                if (submissionData && submissionData.subjects) {
                  submissionData.subjects.forEach(el => {
                    if (el.answers) {
                      el.answers.forEach(ans => {
                        let ansText = '';
                        try {
                          const tmp2 = document.createElement('div');
                          tmp2.innerHTML = ans.content || '';
                          ansText = (tmp2.textContent || tmp2.innerText || '').trim();
                        } catch (e) {
                          ansText = (ans.content || '').trim();
                        }
                        if (ansText) item.answers.push(ansText);
                      });
                    } else if (el.answer_option_ids) {
                      el.answer_option_ids.forEach(aid => {
                        if (option.id === aid) item.answers.push(optText);
                      });
                    }
                  });
                }
              }
            }
          });
          if (item.answers.length > 0) result.rows.push(item);
        });
        return result;
      }

    }

    // ==================== 主控制器 ====================
    class AutoCourseManager {
      constructor() {
        this.settings = { ...DEFAULT_SETTINGS };
        this.isRunning = false;

        this._logs = [];
        this._apiSummary = null;
        this._styleInjected = false;
        this._panelCreated = false;
        this._detectedQuestions = [];
        this._answeringRunning = false;
        this._answerFailedCount = 0;
        this._onScorePage = false;
        this._wrongQuestionData = null;
        this._examAutoRunning = false;

        window._acRunning = false;
        window._acSettings = this.settings;

        this._loadSettings();
        this._injectStyles();
        this._createPanel();
        this._registerMenuCommands();
        this._setupKeyboardShortcuts();

        window.addEventListener('hashchange', () => {
          this._checkScorePage();
        });

        setTimeout(() => this._tryResumeExamAuto(), 3000);
      }

      _loadSettings() {
        const saved = Storage.get('settings', {});
        this.settings = { ...DEFAULT_SETTINGS, ...saved };
        window._acSettings = this.settings;
      }

      _saveSettings() {
        Storage.set('settings', this.settings);
        window._acSettings = this.settings;
      }

      _detectPageType() {
        const hash = window.location.hash || '';
        const pathname = window.location.pathname || '';

        if (hash.includes('/submission/')) return 'exam_score';

        if (hash.includes('/take')) return 'exam_take';

        if (/\/exam\/\d+/.test(hash) && !hash.includes('/take')) return 'exam_entry';

        if (/\/exam\/\d+\/subjects/.test(pathname)) return 'exam';

        const examController = document.querySelector('[ng-controller="ExamController"]');
        if (examController) {
          if (document.querySelector('.exam-activity-box') && !document.querySelector('.exam-activity-container')) return 'exam_entry';
          if (document.querySelector('.exam-activity-container')) return 'exam_take';
          return 'exam';
        }

        const homeworkController = document.querySelector('[ng-controller="ViewHomeworkController"]');
        if (homeworkController) return 'homework';
        if (document.querySelector('.homework-box, .homework-bd')) return 'homework';

        if (document.querySelector('li.subject') && !document.querySelector('.exam-activity-box') && !document.querySelector('.exam-activity-container')) return 'unknown_subject';
        return 'unknown';
      }

      // ==================== 核心循环（参考云上全平台.js 的 choice_function） ====================

      _getCurrentActivityId() {
        const hash = window.location.hash;
        const match = hash.match(/#\/(\d+)/);
        if (match) return match[1];
        const path = window.location.pathname;
        const pathMatch = path.match(/\/activities\/(\d+)/);
        if (pathMatch) return pathMatch[1];
        return null;
      }

      _isCurrentActivityDone() {
        const completenessEl = document.querySelector('.completeness');
        if (completenessEl) {
          const cls = completenessEl.className || '';
          if (cls.includes('full')) return true;
          if (cls.includes('part') || cls === 'completeness') return false;
        }
        return null;
      }

      async _runOnce() {
        if (this._doneIds && this._doneIds.size > 0) {
          const currentActId = this._getCurrentActivityId();
          if (currentActId && this._doneIds.has(currentActId)) {
            this._logPanel('info', `当前活动已完成(API)，跳过: ${currentActId}`);
            const nextBtn = document.querySelector('.next-btn');
            if (nextBtn && !nextBtn.disabled) {
              nextBtn.click();
              await sleep(500);
              return 'skipped';
            }
            return 'done';
          }
        }

        const domDone = this._isCurrentActivityDone();
        if (domDone === true) {
          this._logPanel('info', '当前活动已完成(页面)，跳过');
          const nextBtn = document.querySelector('.next-btn');
          if (nextBtn && !nextBtn.disabled) {
            nextBtn.click();
            await sleep(500);
            return 'skipped';
          }
          return 'done';
        }

        let detected = false;
        for (let i = 10; i; i--) {
          await sleep(1000);

          this._handleVerificationPopup();

          if (document.querySelector('.text-too-long')) {
            document.querySelector('.text-too-long').click();
            this._logPanel('info', '检测到PPT展开按钮，已点击');
            detected = true;
            break;
          }
          if (document.querySelector('.join-button')) {
            this._logPanel('info', '检测到直播课堂，跳过');
            detected = true;
            break;
          }
          const video = document.querySelector('video');
          if (video && video.duration) {
            this._logPanel('info', `检测到视频 (${Math.round(video.duration)}秒)，开始播放`);
            video.muted = this.settings.muted !== false;
            video.playbackRate = this.settings.playbackRate || 2;
            try { await video.play(); } catch (e) { /* ignore */ }
            while (!video.ended && this.isRunning) {
              this._handleVerificationPopup();
              const playBtn = document.querySelector('.mvp-fonts-play');
              if (playBtn) playBtn.click();
              if (video.paused && this.isRunning) {
                try { await video.play(); } catch (e) { /* ignore */ }
              }
              await sleep(1000);
            }
            this._logPanel('info', '视频播放完成');
            detected = true;
            break;
          }
          if (document.querySelector('.page-box') || document.querySelector('.article-content')) {
            this._logPanel('info', '检测到文本页面，开始滚动');
            await this._scrollPage();
            detected = true;
            break;
          }
          if (document.querySelector('.exam-activity-box') || document.querySelector('.subject')) {
            const pageType = this._detectPageType();

            if (pageType === 'exam_score') {
              this._logPanel('info', '检测到选择题分数页，跳过');
              detected = true;
              break;
            }

            if (pageType === 'homework' && this.settings.skipPractical) {
              this._logPanel('warn', '检测到实训题(作业)，需要用户手动完成，自动跳过');
              showNotification('实训题需手动完成，已自动跳过', 'warning');
              detected = true;
              break;
            }

            if (pageType === 'exam_entry' && this.settings.autoAnswerChoice) {
              this._logPanel('info', '检测到选择题进入页，尝试进入答题');
              await this._enterExamFromEntry();
              detected = true;
              break;
            }

            if (pageType === 'exam_take' || pageType === 'exam' || pageType === 'unknown_subject') {
              if (this.settings.autoAnswerChoice && (pageType === 'exam_take' || pageType === 'exam')) {
                this._logPanel('info', '检测到选择题答题页，开始自动答题');
                await this._autoAnswerExam();
                detected = true;
                break;
              }
              if (this._detectedQuestions.length > 0) {
                this._logPanel('info', '检测到测验，已有检测题目，尝试答题');
              } else {
                this._logPanel('info', '检测到测验页面');
              }
              detected = true;
              break;
            }

            if (this._detectedQuestions.length > 0) {
              this._logPanel('info', '检测到测验，已有检测题目，尝试答题');
            } else {
              this._logPanel('info', '检测到测验页面');
            }
            detected = true;
            break;
          }
        }

        if (!detected) {
          this._logPanel('warn', '未检测到任何活动内容');
        }

        await sleep(2000);
        const nextBtn = document.querySelector('.next-btn');
        if (nextBtn && !nextBtn.disabled) {
          nextBtn.click();
          this._logPanel('info', '进入下一节');
          await sleep(3000);
          return 'next';
        }
        return 'done';
      }

      _handleVerificationPopup() {
        const ccQuestion = document.querySelector('.ccQuestion');
        if (ccQuestion) {
          const options = ccQuestion.querySelectorAll('li');
          if (options.length > 0) {
            options[0].click();
            this._logPanel('info', '检测到答题验证弹窗，已自动选择第一项');
          }
        }
        const bplayerQuestion = document.querySelector('.bplayer-question-content');
        if (bplayerQuestion) {
          const optionItems = bplayerQuestion.querySelectorAll('.option-item');
          if (optionItems.length > 0) {
            optionItems[0].click();
            this._logPanel('info', '检测到播放器验证弹窗，已自动选择第一项');
          }
        }
      }

      async _startLoop() {
        this.isRunning = true;
        window._acRunning = true;
        this._updatePanel();
        this._logPanel('info', '开始自动刷课');
        showNotification('自动刷课已启动', 'success');

        this._doneIds = null;
        try {
          const apiCtrl = new ApiController(this.settings);
          apiCtrl.onLog = (level, msg) => this._logPanel(level, msg);
          const globalData = apiCtrl.useGlobalData();
          const courseId = globalData.course.id;
          this._doneIds = new Set(await apiCtrl.getDoneActivities(courseId));
          this._logPanel('info', `已完成活动: ${this._doneIds.size}个`);
        } catch (e) {
          this._logPanel('warn', `获取完成状态失败，将不跳过已完成活动: ${e.message}`);
        }

        if (this._doneIds && this._doneIds.size > 0) {
          this._logPanel('info', '正在跳过已完成的活动...');
          let skipCount = 0;
          while (this.isRunning) {
            const pageType = this._detectPageType();
            if (pageType === 'exam_score') {
              this._logPanel('info', '跳过选择题分数页');
              const nextBtn = document.querySelector('.next-btn');
              if (nextBtn && !nextBtn.disabled) {
                nextBtn.click();
                await sleep(500);
                skipCount++;
                continue;
              }
              break;
            }
            if (pageType === 'homework' && this.settings.skipPractical) {
              this._logPanel('info', '跳过实训题(作业)，需要手动完成');
              const nextBtn = document.querySelector('.next-btn');
              if (nextBtn && !nextBtn.disabled) {
                nextBtn.click();
                await sleep(500);
                skipCount++;
                continue;
              }
              break;
            }
            const currentActId = this._getCurrentActivityId();
            const domDone = this._isCurrentActivityDone();
            const isDone = (currentActId && this._doneIds.has(currentActId)) || domDone === true;
            if (!isDone) break;

            skipCount++;
             this._logPanel('info', `跳过已完成活动${currentActId ? ' ' + currentActId : ''} (${skipCount})`);
             const nextBtn = document.querySelector('.next-btn');
             if (nextBtn && !nextBtn.disabled) {
               nextBtn.click();
               await sleep(500);
             } else {
              this._logPanel('info', '没有更多活动可跳过');
              break;
            }
          }
          if (skipCount > 0) {
            this._logPanel('info', `已跳过${skipCount}个已完成活动，从当前未完成活动开始`);
          }
        }

        while (this.isRunning) {
          const result = await this._runOnce();
          if (result === 'done') {
            this._logPanel('success', '所有活动已完成');
            showNotification('所有活动已完成！', 'success');
            break;
          }
          if (result === 'skipped') {
            continue;
          }
          await sleep(this.settings.delayBetweenActivities || 3000);
        }

        this.stop();
      }

      async _startResourceFarming() {
        this.isRunning = true;
        window._acRunning = true;
        this._updatePanel();
        this._logPanel('info', '一键完成资源模式启动...');
        showNotification('一键完成资源模式启动', 'info');

        const apiCtrl = new ApiController(this.settings);
        apiCtrl.onLog = (level, msg) => this._logPanel(level, msg);
        apiCtrl.onProgress = (current, total) => {
          const progressEl = document.getElementById('ac-progress-text');
          if (progressEl) progressEl.textContent = `${current}/${total}`;
        };

        try {
          const globalData = apiCtrl.useGlobalData();
          const courseId = globalData.course.id;

          const activities = await apiCtrl.getAllActives(courseId);
          const doneIds = new Set(await apiCtrl.getDoneActivities(courseId));
          const skipTypes = this.settings.skipTypes || ['exam', 'forum', 'homework'];
          const pending = activities.filter(a => !doneIds.has(a.activity_id) && !skipTypes.includes(a.type));

          if (pending.length === 0) {
            this._logPanel('success', '所有资源已完成，无需处理');
            showNotification('所有资源已完成！', 'success');
            this.stop();
            return;
          }

          this._logPanel('info', `总活动${activities.length} 已完成${doneIds.size} 待处理${pending.length} 跳过${skipTypes.join(',')}`);

          const progressEl = document.getElementById('ac-progress-text');
          if (progressEl) progressEl.textContent = `0/${pending.length}`;

          let completed = 0, failed = 0;
          for (let i = 0; i < pending.length; i++) {
            if (!window._acRunning) {
              this._logPanel('info', '用户手动停止');
              break;
            }

            const act = pending[i];
            const type = act.type;
            const activity_id = act.activity_id;
            const uploads = act.uploads || [];

            this._logPanel('info', `[${i + 1}/${pending.length}] ▶ ${type}: ${act.title || activity_id}`);

            const progressEl2 = document.getElementById('ac-progress-text');
            if (progressEl2) progressEl2.textContent = `${i + 1}/${pending.length}`;

            try {
              switch (type) {
                case 'page':
                  await apiCtrl.learnViewPage(courseId, activity_id, []);
                  break;
                case 'material':
                  await apiCtrl.learnViewPage(courseId, activity_id, uploads);
                  break;
                case 'online_video':
                  await apiCtrl.learnVideo(courseId, activity_id, uploads, act);
                  break;
                case 'classroom':
                case 'live_record':
                case 'rollcall':
                  await apiCtrl.postActivitiesRead(activity_id);
                  break;
                default:
                  await apiCtrl.postActivitiesRead(activity_id);
                  break;
              }
              completed++;
              this._logPanel('info', `✓ 完成: ${act.title || activity_id}`);
            } catch (err) {
              failed++;
              this._logPanel('warn', `✗ 失败: ${act.title || activity_id} - ${err.message}`);
            }

            const delayMap = { page: [1, 3], material: [1, 3], online_video: [3, 8], forum: [5, 10] };
            const [dMin, dMax] = delayMap[type] || [this.settings.apiDelayMin || 5, this.settings.apiDelayMax || 15];
            const delay = randomInt(dMin, dMax);
            this._logPanel('info', `等待 ${delay} 秒...`);
            await sleep(delay * 1000);
          }

          this._logPanel('success', `一键完成资源结束: 完成${completed} 失败${failed}`);
          showNotification(`一键完成资源结束！完成${completed} 失败${failed}`, failed > 0 ? 'warning' : 'success');
        } catch (e) {
          this._logPanel('error', `一键完成资源出错: ${e.message}`);
          showNotification('一键完成资源出错: ' + e.message, 'error');
        }

        this.stop();
      }

      async _scrollPage() {
        const container =
          document.querySelector('.page-box') ||
          document.querySelector('.article-content') ||
          document.querySelector('.activity-content') ||
          document.scrollingElement;
        if (!container) return;
        const settings = this.settings;
        const maxScroll = container.scrollHeight - container.clientHeight;
        let current = container.scrollTop;
        while (current < maxScroll - 10 && this.isRunning) {
          current = Math.min(current + (settings.scrollStep || 400), maxScroll);
          container.scrollTo({ top: current, behavior: 'smooth' });
          await sleep(settings.scrollInterval || 1500);
        }
        container.scrollTo({ top: maxScroll, behavior: 'smooth' });
        await sleep(1000);
      }

      // ==================== 启动 / 停止 ====================

      async start() {
        if (this.isRunning) {
          showNotification('已在运行中', 'warning');
          return;
        }

        if (this.settings.apiMode) {
          this.isRunning = true;
          window._acRunning = true;
          this._updatePanel();
          this._runApiMode();
          return;
        }

        this._startLoop();
      }

      stop() {
        this.isRunning = false;
        window._acRunning = false;
        this._examAutoRunning = false;
        Storage.remove('examAutoProgress');
        showNotification('自动刷课已停止', 'info');
        this._updatePanel();
      }

      async _queryProgress() {
        this._logPanel('info', '正在查询课程进度...');
        const apiCtrl = new ApiController(this.settings);
        apiCtrl.onLog = (level, msg) => this._logPanel(level, msg);
        try {
          const globalData = apiCtrl.useGlobalData();
          const courseId = globalData.course.id;

          const activities = await apiCtrl.getAllActives(courseId);
          const doneIds = await apiCtrl.getDoneActivities(courseId);
          const doneSet = new Set(doneIds);
          const total = activities.length;
          const done = doneSet.size;
          const pct = total > 0 ? Math.round((done / total) * 100) : 0;

          this._logPanel('info', `课程进度: ${done}/${total} (${pct}%)`);

          try {
            const completeness = await apiCtrl.getCompleteness(courseId);
            if (completeness && completeness.completeness !== undefined) {
              this._logPanel('info', `官方完成度: ${Math.round((completeness.completeness || 0) * 100)}%`);
            }
          } catch (e) { /* ignore */ }

          const typeCount = {};
          activities.forEach(a => {
            if (!typeCount[a.type]) typeCount[a.type] = { total: 0, done: 0 };
            typeCount[a.type].total++;
            if (doneSet.has(a.activity_id)) typeCount[a.type].done++;
          });
          for (const [t, c] of Object.entries(typeCount)) {
            this._logPanel('info', `  ${t}: ${c.done}/${c.total}`);
          }

          showNotification(`课程进度: ${pct}% (${done}/${total})`, pct >= 100 ? 'success' : 'info');
        } catch (e) {
          this._logPanel('error', `查询进度失败: ${e.message}`);
          showNotification('查询进度失败: ' + e.message, 'error');
        }
      }

      async _runApiMode() {
        this._logPanel('info', 'API增强模式启动，正在获取课程数据...');
        showNotification('API增强模式启动', 'info');
        const apiCtrl = new ApiController(this.settings);
        apiCtrl.onLog = (level, msg) => this._logPanel(level, msg);
        apiCtrl.onSummary = (stats) => this._setApiSummary(stats);
        apiCtrl.onProgress = (current, total, completed, skipped, failed) => {
          const progressEl = document.getElementById('ac-progress-text');
          if (progressEl) progressEl.textContent = `${current}/${total}`;
        };
        try {
          await apiCtrl.runAll();
          this._logPanel('success', 'API刷课完成！');
          showNotification('API刷课完成！', 'success');
        } catch (e) {
          this._logPanel('error', `API刷课出错: ${e.message}`);
          showNotification('API刷课出错: ' + e.message, 'error');
        }
        this.stop();
      }

      async _startAllCourses() {
        this.isRunning = true;
        window._acRunning = true;
        this._updatePanel();

        const apiCtrl = new ApiController(this.settings);
        apiCtrl.onLog = (level, msg) => this._logPanel(level, msg);

        let courses = [];
        try {
          this._logPanel('info', '正在获取课程列表...');
          courses = await apiCtrl.getCourseList();
          this._logPanel('info', `获取到 ${courses.length} 门课程`);
        } catch (e) {
          this._logPanel('error', `获取课程列表失败: ${e.message}`);
          showNotification('获取课程列表失败', 'error');
          this.stop();
          return;
        }

        const pendingCourses = courses.filter(c => {
          const pct = c.completeness || 0;
          return pct < 100 && !c.is_closed;
        });

        if (pendingCourses.length === 0) {
          this._logPanel('success', '所有课程已完成，无需处理');
          showNotification('所有课程已完成！', 'success');
          this.stop();
          return;
        }

        const savedProgress = Storage.get('allCoursesProgress', null);
        let completedIds = savedProgress?.completedIds || [];
        let failedList = savedProgress?.failedList || [];
        let startIdx = 0;

        if (savedProgress && savedProgress.timestamp) {
          const elapsed = Date.now() - savedProgress.timestamp;
          if (elapsed < 24 * 60 * 60 * 1000) {
            startIdx = pendingCourses.findIndex(c => c.id === savedProgress.currentCourseId);
            if (startIdx === -1) startIdx = completedIds.length;
            else startIdx = completedIds.length;
            this._logPanel('info', `检测到上次进度，从第 ${startIdx + 1} 门课程继续`);
          }
        }

        this._logPanel('info', `待处理课程: ${pendingCourses.length} 门 (已完成: ${completedIds.length})`);

        const progressEl = document.getElementById('ac-progress-text');
        const courseProgressEl = document.getElementById('ac-course-progress-text');

        for (let i = startIdx; i < pendingCourses.length; i++) {
          if (!window._acRunning) {
            Storage.set('allCoursesProgress', {
              completedIds,
              failedList,
              currentCourseId: pendingCourses[i]?.id,
              timestamp: Date.now()
            });
            this._logPanel('warn', '用户手动停止，进度已保存，下次可继续');
            break;
          }

          const course = pendingCourses[i];
          const courseName = course.display_name || course.name || course.id;

          if (courseProgressEl) courseProgressEl.textContent = `${i + 1}/${pendingCourses.length}`;
          if (progressEl) progressEl.textContent = `课程 ${i + 1}/${pendingCourses.length}`;

          this._logPanel('info', `\n━━━ [${i + 1}/${pendingCourses.length}] ${courseName} ━━━`);

          try {
            await apiCtrl.runAll(course.id);
            completedIds.push(course.id);
            this._logPanel('success', `✓ ${courseName} 完成`);
          } catch (e) {
            if (!window._acRunning) break;
            failedList.push({ id: course.id, name: courseName, error: e.message });
            this._logPanel('error', `✗ ${courseName} 失败: ${e.message}`);
          }

          Storage.set('allCoursesProgress', {
            completedIds,
            failedList,
            currentCourseId: course.id,
            timestamp: Date.now()
          });

          if (i < pendingCourses.length - 1 && window._acRunning) {
            const delay = randomInt(15, 30);
            this._logPanel('info', `课程间隔，等待 ${delay} 秒...`);
            await sleep(delay * 1000);
          }
        }

        this._logPanel('info', '\n══════ 一键完成报告 ══════');
        this._logPanel('info', `总课程: ${pendingCourses.length}`);
        this._logPanel('info', `成功: ${completedIds.length}`);
        this._logPanel('info', `失败: ${failedList.length}`);
        for (const f of failedList) {
          this._logPanel('warn', `  ✗ ${f.name}: ${f.error}`);
        }
        this._logPanel('info', '══════════════════════════');

        Storage.set('allCoursesProgress', null);
        showNotification(`一键完成结束！成功${completedIds.length} 失败${failedList.length}`, failedList.length > 0 ? 'warning' : 'success');
        this.stop();
      }

      // ==================== UI 面板 ====================

      _createPanel() {
        if (document.getElementById('ac-panel')) return;

        const panel = document.createElement('div');
        panel.id = 'ac-panel';
        panel.innerHTML = `
          <div class="ac-header" id="ac-header"><span class="ac-title" id="ac-title-text">刷</span></div>
          <div class="ac-tabs" id="ac-tabs">
            <button class="ac-tab active" data-tab="home">首页</button>
            <button class="ac-tab" data-tab="answer">答题</button>
            <button class="ac-tab" data-tab="settings">设置</button>
            <button class="ac-tab" data-tab="logs">日志</button>
          </div>
          <div class="ac-body" id="ac-body">
            <div class="ac-tab-content active" id="ac-tab-home">
              <div class="ac-section">
                <div class="ac-btn-row">
                  <button class="ac-btn ac-btn-start" id="ac-start">开始刷课</button>
                  <button class="ac-btn ac-btn-stop" id="ac-stop" disabled>停止</button>
                </div>
              </div>
              <div class="ac-section">
                <button class="ac-btn ac-btn-all-courses" id="ac-all-courses" style="width:100%;background:linear-gradient(135deg,#7c3aed,#a855f7);color:#fff;font-size:13px;padding:8px 0;border-radius:6px;border:none;cursor:pointer;font-weight:600;">🚀 一键完成所有课程</button>
              </div>
              <div class="ac-section">
                <div class="ac-progress-row">
                  <span class="ac-progress-label">进度</span>
                  <span class="ac-progress-value" id="ac-progress-text">--</span>
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-progress-row">
                  <span class="ac-progress-label">课程</span>
                  <span id="ac-course-progress-text" style="font-size:11px;color:#94a3b8;">--</span>
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-progress-row">
                  <span class="ac-progress-label">页面</span>
                  <span id="ac-page-type" style="font-size:11px;color:#94a3b8;">检测中...</span>
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-setting-row">
                  <label>完成形考选择题<span class="ac-tip" data-tip="开启后，刷课时遇到形考选择题会自动调用AI答题并提交">?</span></label>
                  <label class="ac-switch"><input type="checkbox" id="ac-auto-choice"><span class="ac-slider"></span></label>
                </div>
                <p class="ac-hint">开启后刷课时自动完成形考选择题，需先在答题Tab设置API密钥。</p>
              </div>
              <div class="ac-section">
                <div class="ac-setting-row">
                  <label>跳过实训题<span class="ac-tip" data-tip="开启后，刷课时遇到实训题(作业)自动跳过，不阻塞流程">?</span></label>
                  <label class="ac-switch"><input type="checkbox" id="ac-skip-practical"><span class="ac-slider"></span></label>
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-setting-row">
                  <label>API模式<span class="ac-tip" data-tip="通过后台API直接完成课程，无需等待视频播放。开启后点击开始即可API刷课">?</span></label>
                  <label class="ac-switch"><input type="checkbox" id="ac-api-mode"><span class="ac-slider"></span></label>
                </div>
                <p class="ac-hint">API模式通过后台接口直接完成课程，无需等待视频播放。适合快速完成大量课程。</p>
              </div>
              <div class="ac-section">
                <div class="ac-setting-row">
                  <label>浅色主题</label>
                  <label class="ac-switch"><input type="checkbox" id="ac-theme"><span class="ac-slider"></span></label>
                </div>
              </div>
            </div>
            <div class="ac-tab-content" id="ac-tab-answer">
              <div class="ac-section">
                <div class="ac-section-title">题目检测</div>
                <div class="ac-stats-row">
                  <span class="ac-stat-item"><strong id="ac-qc">0</strong> 检测</span>
                  <span class="ac-stat-item"><strong id="ac-ac">0</strong> 成功</span>
                  <span class="ac-stat-item"><strong id="ac-fc">0</strong> 失败</span>
                </div>
                <div class="ac-btn-row">
                  <button class="ac-btn ac-btn-start" id="ac-answer-start">开始答题</button>
                  <button class="ac-btn ac-btn-stop" id="ac-answer-stop" disabled>停止</button>
                </div>
                <div class="ac-btn-row">
                  <button class="ac-btn ac-btn-secondary" id="ac-answer-redetect">重新检测</button>
                </div>
              </div>
              <div class="ac-section" style="border-top:1px solid rgba(148,163,184,.12);margin-top:4px;padding-top:8px;">
                <div class="ac-section-title">形考选择题</div>
                <div class="ac-btn-row">
                  <button class="ac-btn" id="ac-exam-auto" style="flex:1;background:linear-gradient(135deg,#0891b2,#06b6d4);color:#fff;font-size:12px;padding:7px 0;border-radius:6px;border:none;cursor:pointer;font-weight:600;">📝 一键完成课程形考选择题</button>
                  <button class="ac-btn ac-btn-stop" id="ac-exam-stop" style="display:none;">停止</button>
                </div>
                <p class="ac-hint">自动获取当前课程所有形考选择题，逐个进入并AI答题提交。</p>
                <div class="ac-progress-row" id="ac-exam-progress-row" style="display:none;">
                  <span class="ac-progress-label">形考</span>
                  <span id="ac-exam-progress-text" style="font-size:11px;color:#06b6d4;">--</span>
                </div>
              </div>
              <div class="ac-section" id="ac-score-section" style="display:none;">
                <div class="ac-section-title">得分分析</div>
                <div class="ac-stats-row" id="ac-score-stats">
                  <span class="ac-stat-item"><strong id="ac-sc-correct" style="color:#34d399;">0</strong> 正确</span>
                  <span class="ac-stat-item"><strong id="ac-sc-wrong" style="color:#f87171;">0</strong> 错误</span>
                  <span class="ac-stat-item"><strong id="ac-sc-unanswered" style="color:#fbbf24;">0</strong> 未答</span>
                </div>
                <div class="ac-btn-row">
                  <button class="ac-btn ac-btn-start" id="ac-reattempt-btn">重新答题(只改错题)</button>
                </div>
                <div class="ac-score-preview" id="ac-score-preview"></div>
              </div>
              <div class="ac-section">
                <div class="ac-section-title">AI答题设置</div>
                <div class="ac-setting-row">
                  <label>预设<span class="ac-tip" data-tip="选择DeepSeek预设快速配置，或选自定义手动设置所有参数">?</span></label>
                  <select class="ac-input" id="ac-ans-preset" style="flex:1;">
                    <option value="flash-off">Flash 快速</option>
                    <option value="flash-high" selected>Flash 思考</option>
                    <option value="flash-max">Flash 深度思考</option>
                    <option value="pro-off">Pro 快速</option>
                    <option value="pro-high">Pro 思考</option>
                    <option value="pro-max">Pro 深度思考</option>
                    <option value="custom">自定义</option>
                  </select>
                </div>
                <div class="ac-setting-row">
                  <label>API密钥<span class="ac-tip" data-tip="DeepSeek或其他OpenAI兼容API的密钥，自动保存">?</span></label>
                  <input type="password" class="ac-input" id="ac-ans-apikey" placeholder="sk-..." style="flex:1;">
                </div>
                <div class="ac-setting-row" id="ac-ans-model-row">
                  <label>模型<span class="ac-tip" data-tip="模型名称，如deepseek-v4-flash、deepseek-v4-pro">?</span></label>
                  <input type="text" class="ac-input" id="ac-ans-model" value="deepseek-v4-flash" style="flex:1;">
                </div>
                <div class="ac-setting-row" id="ac-ans-baseurl-row">
                  <label>API地址<span class="ac-tip" data-tip="API服务地址，DeepSeek为https://api.deepseek.com">?</span></label>
                  <input type="text" class="ac-input" id="ac-ans-baseurl" value="https://api.deepseek.com" style="flex:1;">
                </div>
                <div class="ac-setting-row">
                  <label>并发数<span class="ac-tip" data-tip="同时处理的题目数量，越多越快但可能触发限流">?</span></label>
                  <input type="number" class="ac-input ac-inline-input" id="ac-ans-parallel" min="1" max="10" value="3">
                </div>
                <div class="ac-setting-row" id="ac-ans-reasoning-row">
                  <label>思考强度<span class="ac-tip" data-tip="AI思考深度，低/中映射为高，最高映射为max。关闭则不启用思考模式">?</span></label>
                  <select class="ac-input" id="ac-ans-reasoning" style="flex:1;">
                    <option value="off">关闭（快速）</option>
                    <option value="low">低</option>
                    <option value="medium">中</option>
                    <option value="high">高</option>
                    <option value="xhigh">最高</option>
                  </select>
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-section-title">题目预览</div>
                <div class="ac-ans-preview" id="ac-ans-preview">未检测到题目</div>
              </div>
            </div>
            <div class="ac-tab-content" id="ac-tab-settings">
              <div class="ac-section">
                <div class="ac-section-title">播放</div>
                <div class="ac-setting-row" style="flex-direction:column;align-items:stretch;gap:3px;">
                  <div style="display:flex;justify-content:space-between;align-items:center;">
                    <label style="margin-right:0;">播放倍速<span class="ac-tip" data-tip="视频播放速度倍率，范围0.25-16x">?</span></label>
                    <input type="number" id="ac-rate-num" class="ac-input ac-speed-num" min="0.25" max="16" step="0.25" value="2">
                  </div>
                  <input type="range" id="ac-rate-slider" class="ac-speed-slider" min="0.25" max="16" step="0.25" value="2" style="width:100%;">
                </div>
                <div class="ac-setting-row">
                  <label>静音<span class="ac-tip" data-tip="静音可避免视频声音干扰，部分平台检测到静音可能不计时长">?</span></label>
                  <label class="ac-switch"><input type="checkbox" id="ac-muted" checked><span class="ac-slider"></span></label>
                </div>
                <div class="ac-setting-row">
                  <label>活动间延迟(秒)<span class="ac-tip" data-tip="完成一个活动后等待多久再进入下一个，模拟真人操作">?</span></label>
                  <input type="number" class="ac-input ac-inline-input" id="ac-delay" min="1" max="60" value="3">
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-section-title">滚动</div>
                <div class="ac-setting-row">
                  <label>滚动步长(px)<span class="ac-tip" data-tip="每次向下滚动的像素距离">?</span></label>
                  <input type="number" class="ac-input ac-inline-input" id="ac-scroll-step" min="100" max="2000" step="50" value="400">
                </div>
                <div class="ac-setting-row">
                  <label>滚动间隔(ms)<span class="ac-tip" data-tip="两次滚动之间的等待时间">?</span></label>
                  <input type="number" class="ac-input ac-inline-input" id="ac-scroll-interval" min="500" max="5000" step="100" value="1500">
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-section-title">API刷课</div>
                <div class="ac-setting-row">
                  <label>最小延迟(秒)<span class="ac-tip" data-tip="API模式下每个活动之间的最小等待时间">?</span></label>
                  <input type="number" class="ac-input ac-inline-input" id="ac-api-delay-min" min="1" max="120" value="5">
                </div>
                <div class="ac-setting-row">
                  <label>最大延迟(秒)<span class="ac-tip" data-tip="API模式下每个活动之间的最大等待时间，实际延迟在最小和最大之间随机">?</span></label>
                  <input type="number" class="ac-input ac-inline-input" id="ac-api-delay-max" min="2" max="300" value="15">
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-section-title">AI模型参数</div>
                <div class="ac-setting-row" id="ac-ans-temp-row">
                  <label>Temperature<span class="ac-tip" data-tip="控制回答的随机性，0最确定，2最随机。思考模式下不生效">?</span></label>
                  <input type="number" class="ac-input ac-inline-input" id="ac-ans-temperature" min="0" max="2" step="0.1" value="0.3">
                </div>
                <div class="ac-setting-row" id="ac-ans-topp-row">
                  <label>Top P<span class="ac-tip" data-tip="核采样概率阈值，1为不过滤。思考模式下不生效">?</span></label>
                  <input type="number" class="ac-input ac-inline-input" id="ac-ans-topp" min="0" max="1" step="0.1" value="1">
                </div>
                <div class="ac-setting-row" id="ac-ans-maxtokens-row">
                  <label>Max Tokens<span class="ac-tip" data-tip="AI回答的最大token数，思考模式建议2000+">?</span></label>
                  <input type="number" class="ac-input ac-inline-input" id="ac-ans-maxtokens" min="100" max="16000" step="100" value="500">
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-section-title">AI提示词<span class="ac-tip" data-tip="自定义AI答题的引导提示词，留空使用默认提示词。修改后会影响答题准确率">?</span></div>
                <div class="ac-setting-row" style="flex-direction:column;gap:4px;">
                  <textarea class="ac-input" id="ac-ans-system-prompt" rows="5" style="width:100%;resize:vertical;font-size:11px;min-height:60px;"></textarea>
                </div>
              </div>
              <div class="ac-section">
                <div class="ac-section-title">操作</div>
                <div class="ac-btn-row" style="margin-top:4px;">
                  <button class="ac-btn ac-btn-secondary" id="ac-reset-settings" style="flex:1;">恢复初始设置</button>
                </div>
              </div>
            </div>
            <div class="ac-tab-content" id="ac-tab-logs">
              <div class="ac-section" style="margin-bottom:0;">
                <div class="ac-logs" id="ac-logs"></div>
              </div>
            </div>
          </div>
          <div id="ac-confirm-dialog" style="display:none;position:absolute;top:0;left:0;right:0;bottom:0;background:rgba(15,23,42,.95);z-index:10;flex-direction:column;align-items:center;justify-content:center;border-radius:12px;padding:20px;text-align:center;">
            <div style="font-size:16px;font-weight:700;margin-bottom:10px;color:#e2e8f0;">🚀 一键完成所有课程</div>
            <div id="ac-confirm-msg" style="margin-bottom:16px;color:#94a3b8;font-size:12px;line-height:1.6;"></div>
            <div style="display:flex;gap:10px;justify-content:center;">
              <button id="ac-confirm-cancel" style="padding:7px 18px;border-radius:6px;border:1px solid #475569;background:transparent;color:#94a3b8;cursor:pointer;font-size:13px;">取消</button>
              <button id="ac-confirm-ok" style="padding:7px 18px;border-radius:6px;border:none;background:linear-gradient(135deg,#7c3aed,#a855f7);color:#fff;cursor:pointer;font-weight:600;font-size:13px;">确认开始</button>
            </div>
          </div>
        `;
        document.body.appendChild(panel);
        this._fixInputStyles();
        this._bindPanelEvents();
        this._populateSettings();
        this._updatePanel();
      }

      _fixInputStyles() {
        const panel = document.getElementById('ac-panel');
        if (!panel) return;
        panel.querySelectorAll('.ac-input').forEach(input => {
          const s = input.style;
          s.setProperty('height', '24px', 'important');
          s.setProperty('font-size', '12px', 'important');
          s.setProperty('box-sizing', 'border-box', 'important');
          if (input.tagName === 'SELECT' || input.type === 'number') {
            s.setProperty('-webkit-appearance', 'none', 'important');
            s.setProperty('-moz-appearance', 'none', 'important');
            s.setProperty('appearance', 'none', 'important');
          }
          if (input.tagName === 'TEXTAREA') {
            s.setProperty('height', 'auto', 'important');
            s.setProperty('max-height', 'none', 'important');
          }
        });
        panel.querySelectorAll('.ac-setting-row').forEach(row => {
          row.style.setProperty('display', 'flex', 'important');
          if (row.style.alignItems !== 'stretch') {
            row.style.setProperty('align-items', 'center', 'important');
          }
        });
        panel.querySelectorAll('.ac-setting-row > label:first-child').forEach(label => {
          label.style.setProperty('height', '24px', 'important');
          label.style.setProperty('line-height', '24px', 'important');
          label.style.setProperty('display', 'inline-flex', 'important');
          label.style.setProperty('align-items', 'center', 'important');
          label.style.setProperty('gap', '2px', 'important');
        });
        panel.querySelectorAll('.ac-inline-input, .ac-speed-num').forEach(input => {
          input.style.setProperty('flex', 'none', 'important');
          input.style.setProperty('align-self', 'center', 'important');
        });
      }

      _bindPanelEvents() {
        const $ = (id) => document.getElementById(id);

        document.querySelectorAll('.ac-tab').forEach(tab => {
          tab.addEventListener('click', () => {
            const tabName = tab.dataset.tab;
            document.querySelectorAll('.ac-tab').forEach(t => t.classList.remove('active'));
            tab.classList.add('active');
            document.querySelectorAll('.ac-tab-content').forEach(c => c.classList.remove('active'));
            const content = document.getElementById('ac-tab-' + tabName);
            if (content) content.classList.add('active');
          });
        });

        let collapsed = Storage.get('panelCollapsed', false);
        let expandTimer = null;
        const applyCollapse = () => {
          const panel = $('ac-panel');
          const body = $('ac-body');
          const tabsEl = $('ac-tabs');
          if (expandTimer) { clearTimeout(expandTimer); expandTimer = null; }
          if (collapsed) {
            if (body) body.style.display = 'none';
            if (tabsEl) tabsEl.style.display = 'none';
            if (panel) panel.classList.add('ac-collapsed');
          } else {
            if (panel) panel.classList.remove('ac-collapsed');
            expandTimer = setTimeout(() => {
              if (body) body.style.display = '';
              if (tabsEl) tabsEl.style.display = '';
              expandTimer = null;
            }, 260);
          }
          Storage.set('panelCollapsed', collapsed);
        };
        applyCollapse();

        let justDragged = false;
        $('ac-title-text').addEventListener('click', (e) => {
          e.stopPropagation();
          if (justDragged) { justDragged = false; return; }
          collapsed = !collapsed;
          applyCollapse();
        });

        const header = $('ac-header');
        header.addEventListener('click', (e) => {
          if (justDragged) { justDragged = false; return; }
          if (collapsed && !e.target.closest('button, label, input')) {
            e.stopPropagation();
            collapsed = false;
            applyCollapse();
          }
        });
        let hDown = false, hMoved = false, hSx, hSy, hSl, hSt;
        const savePos = () => {
          const panel = $('ac-panel');
          if (panel) Storage.set('panelPos', { left: panel.style.left, top: panel.style.top });
        };
        header.addEventListener('mousedown', (e) => {
          if (e.target.closest('button, label, input')) return;
          hDown = true; hMoved = false;
          const panel = $('ac-panel');
          hSx = e.clientX; hSy = e.clientY;
          hSl = panel.offsetLeft; hSt = panel.offsetTop;
        });
        document.addEventListener('mousemove', (e) => {
          if (!hDown) return;
          const dx = e.clientX - hSx, dy = e.clientY - hSy;
          if (!hMoved && Math.abs(dx) < 4 && Math.abs(dy) < 4) return;
          hMoved = true;
          const panel = $('ac-panel');
          panel.style.left = (hSl + dx) + 'px';
          panel.style.top = (hSt + dy) + 'px';
          panel.style.right = 'auto';
        });
        document.addEventListener('mouseup', () => {
          if (!hDown) return;
          hDown = false;
          if (hMoved) {
            justDragged = true;
            savePos();
          }
        });

        // 按钮
        $('ac-start').addEventListener('click', () => this.start());
        $('ac-stop').addEventListener('click', () => this.stop());

        $('ac-all-courses').addEventListener('click', async () => {
          if (this.isRunning || this._examAutoRunning || this._answeringRunning) {
            showNotification('请先停止当前任务', 'warning');
            return;
          }
          const dialog = document.getElementById('ac-confirm-dialog');
          const msg = document.getElementById('ac-confirm-msg');
          if (!dialog || !msg) return;
          const savedProgress = Storage.get('allCoursesProgress', null);
          const resumeHint = savedProgress ? '<br>⚡ 检测到上次未完成的进度，将自动续传' : '';
          msg.innerHTML = '将自动获取并完成所有进行中的课程内容。<br>形考、终考、实训题将自动跳过。' + resumeHint;
          dialog.style.display = 'flex';
        });

        const confirmCancel = document.getElementById('ac-confirm-cancel');
        if (confirmCancel) confirmCancel.addEventListener('click', () => {
          const dialog = document.getElementById('ac-confirm-dialog');
          if (dialog) dialog.style.display = 'none';
        });

        const confirmOk = document.getElementById('ac-confirm-ok');
        if (confirmOk) confirmOk.addEventListener('click', () => {
          const dialog = document.getElementById('ac-confirm-dialog');
          if (dialog) dialog.style.display = 'none';
          this._startAllCourses();
        });

        const syncRate = (source, value) => {
          const rate = clampNumber(parseFloat(value), 0.25, 16, 2);
          this.settings.playbackRate = rate;
          if ($('ac-rate-slider')) $('ac-rate-slider').value = rate;
          if ($('ac-rate-num')) $('ac-rate-num').value = rate;
          this._saveSettings();
        };
        $('ac-rate-slider').addEventListener('input', (e) => syncRate('slider', e.target.value));
        $('ac-rate-num').addEventListener('change', (e) => syncRate('num', e.target.value));

        $('ac-muted').addEventListener('change', (e) => {
          this.settings.muted = e.target.checked;
          this._saveSettings();
        });

        $('ac-auto-choice').addEventListener('change', (e) => {
          this.settings.autoAnswerChoice = e.target.checked;
          this._saveSettings();
        });

        $('ac-skip-practical').addEventListener('change', (e) => {
          this.settings.skipPractical = e.target.checked;
          this._saveSettings();
        });

        $('ac-theme').addEventListener('change', (e) => {
          this.settings.theme = e.target.checked ? 'light' : 'dark';
          this._saveSettings();
          this._applyTheme(this.settings.theme);
        });

        // 其他设置
        $('ac-delay').addEventListener('change', (e) => {
          this.settings.delayBetweenActivities = parseInt(e.target.value) * 1000;
          this._saveSettings();
        });
        $('ac-scroll-step').addEventListener('change', (e) => {
          this.settings.scrollStep = clampNumber(parseInt(e.target.value), 100, 2000, 400);
          if ($('ac-scroll-step')) $('ac-scroll-step').value = this.settings.scrollStep;
          this._saveSettings();
        });
        $('ac-scroll-interval').addEventListener('change', (e) => {
          this.settings.scrollInterval = clampNumber(parseInt(e.target.value), 500, 5000, 1500);
          if ($('ac-scroll-interval')) $('ac-scroll-interval').value = this.settings.scrollInterval;
          this._saveSettings();
        });

        // API增强模式
        $('ac-api-mode').addEventListener('change', (e) => {
          this.settings.apiMode = e.target.checked;
          this._saveSettings();
        });

        // API延迟范围（互锁）
        $('ac-api-delay-min').addEventListener('change', (e) => {
          this.settings.apiDelayMin = clampNumber(parseInt(e.target.value), 1, 120, 5);
          if (this.settings.apiDelayMin > this.settings.apiDelayMax) {
            this.settings.apiDelayMax = this.settings.apiDelayMin;
            if ($('ac-api-delay-max')) $('ac-api-delay-max').value = this.settings.apiDelayMin;
          }
          this._saveSettings();
        });
        $('ac-api-delay-max').addEventListener('change', (e) => {
          this.settings.apiDelayMax = clampNumber(parseInt(e.target.value), 2, 300, 15);
          if (this.settings.apiDelayMax < this.settings.apiDelayMin) {
            this.settings.apiDelayMin = this.settings.apiDelayMax;
            if ($('ac-api-delay-min')) $('ac-api-delay-min').value = this.settings.apiDelayMax;
          }
          this._saveSettings();
        });

        // 答题功能
        $('ac-answer-start').addEventListener('click', () => this._startAnswering());
        $('ac-answer-stop').addEventListener('click', () => this._stopAnswering());
        $('ac-answer-redetect').addEventListener('click', () => {
          this._detectedQuestions = [];
          this._detectQuestions();
          this._logPanel('info', `重新检测: ${this._detectedQuestions.length} 道题目`);
        });
        $('ac-reattempt-btn').addEventListener('click', () => this._startReattempt());

        $('ac-exam-auto').addEventListener('click', () => this._startExamAuto());
        $('ac-exam-stop').addEventListener('click', () => this._stopExamAuto());
        const answerPresets = {
          'flash-off':  { model: 'deepseek-v4-flash', baseUrl: 'https://api.deepseek.com', reasoningEffort: 'off' },
          'flash-high': { model: 'deepseek-v4-flash', baseUrl: 'https://api.deepseek.com', reasoningEffort: 'high' },
          'flash-max':  { model: 'deepseek-v4-flash', baseUrl: 'https://api.deepseek.com', reasoningEffort: 'xhigh' },
          'pro-off':    { model: 'deepseek-v4-pro',  baseUrl: 'https://api.deepseek.com', reasoningEffort: 'off' },
          'pro-high':   { model: 'deepseek-v4-pro',  baseUrl: 'https://api.deepseek.com', reasoningEffort: 'high' },
          'pro-max':    { model: 'deepseek-v4-pro',  baseUrl: 'https://api.deepseek.com', reasoningEffort: 'xhigh' }
        };
        const presetHiddenRows = ['ac-ans-model-row', 'ac-ans-baseurl-row', 'ac-ans-reasoning-row'];
        const applyPreset = (presetKey) => {
          const preset = answerPresets[presetKey];
          if (!preset) {
            presetHiddenRows.forEach(id => {
              const row = document.getElementById(id);
              if (row) row.style.display = '';
            });
            return;
          }
          if ($('ac-ans-model')) $('ac-ans-model').value = preset.model;
          if ($('ac-ans-baseurl')) $('ac-ans-baseurl').value = preset.baseUrl;
          if ($('ac-ans-reasoning')) $('ac-ans-reasoning').value = preset.reasoningEffort;
          presetHiddenRows.forEach(id => {
            const row = document.getElementById(id);
            if (row) row.style.display = 'none';
          });
          autoSaveAnswerSettings();
        };
        $('ac-ans-preset').addEventListener('change', (e) => {
          applyPreset(e.target.value);
        });

        const autoSaveAnswerSettings = () => {
          const ansSettings = {
            apiKey: $('ac-ans-apikey')?.value || '',
            model: $('ac-ans-model')?.value || 'deepseek-v4-flash',
            baseUrl: $('ac-ans-baseurl')?.value || 'https://api.deepseek.com',
            parallelCount: clampNumber(parseInt($('ac-ans-parallel')?.value || '3'), 1, 10, 3),
            reasoningEffort: $('ac-ans-reasoning')?.value || 'high',
            preset: $('ac-ans-preset')?.value || 'flash-high',
            temperature: parseFloat($('ac-ans-temperature')?.value || '0.3'),
            topP: parseFloat($('ac-ans-topp')?.value || '1'),
            maxTokens: parseInt($('ac-ans-maxtokens')?.value || '500'),
            systemPrompt: $('ac-ans-system-prompt')?.value || ''
          };
          Storage.set('answerSettings', ansSettings);
        };
        let ansSaveTimer = null;
        const debouncedAutoSave = () => {
          if (ansSaveTimer) clearTimeout(ansSaveTimer);
          ansSaveTimer = setTimeout(autoSaveAnswerSettings, 500);
        };
        $('ac-ans-apikey').addEventListener('change', autoSaveAnswerSettings);
        $('ac-ans-apikey').addEventListener('input', debouncedAutoSave);
        $('ac-ans-model').addEventListener('change', autoSaveAnswerSettings);
        $('ac-ans-model').addEventListener('input', debouncedAutoSave);
        $('ac-ans-baseurl').addEventListener('change', autoSaveAnswerSettings);
        $('ac-ans-baseurl').addEventListener('input', debouncedAutoSave);
        $('ac-ans-parallel').addEventListener('change', autoSaveAnswerSettings);
        $('ac-ans-parallel').addEventListener('input', debouncedAutoSave);
        $('ac-ans-reasoning').addEventListener('change', autoSaveAnswerSettings);
        $('ac-ans-temperature').addEventListener('change', autoSaveAnswerSettings);
        $('ac-ans-temperature').addEventListener('input', debouncedAutoSave);
        $('ac-ans-topp').addEventListener('change', autoSaveAnswerSettings);
        $('ac-ans-topp').addEventListener('input', debouncedAutoSave);
        $('ac-ans-maxtokens').addEventListener('change', autoSaveAnswerSettings);
        $('ac-ans-maxtokens').addEventListener('input', debouncedAutoSave);
        $('ac-ans-system-prompt').addEventListener('change', autoSaveAnswerSettings);
        $('ac-ans-system-prompt').addEventListener('input', debouncedAutoSave);
        $('ac-reset-settings').addEventListener('click', () => {
          Storage.set('answerSettings', { ...DEFAULT_ANSWER_SETTINGS });
          Storage.set('autoCourseSettings', { ...DEFAULT_SETTINGS });
          this.settings = { ...DEFAULT_SETTINGS };
          this._populateSettings();
          this._logPanel('info', '已恢复初始设置');
          showNotification('已恢复初始设置', 'success');
        });

        // 恢复面板位置
        const savedPos = Storage.get('panelPos', null);
        if (savedPos && savedPos.left) {
          const panel = $('ac-panel');
          panel.style.left = savedPos.left;
          panel.style.top = savedPos.top;
          panel.style.right = 'auto';
        }

        // tooltip显示/隐藏 - 全局共享tooltip元素
        const globalTip = document.createElement('div');
        globalTip.className = 'ac-global-tip';
        document.body.appendChild(globalTip);
        document.addEventListener('mouseover', (e) => {
          const tip = e.target.closest('.ac-tip');
          if (!tip) return;
          const text = tip.getAttribute('data-tip');
          if (!text) return;
          globalTip.textContent = text;
          globalTip.style.display = 'block';
          const rect = tip.getBoundingClientRect();
          const tipW = 180;
          let left = rect.left + rect.width / 2 - tipW / 2;
          let top = rect.top - 6;
          if (left + tipW > window.innerWidth - 8) left = window.innerWidth - tipW - 8;
          if (left < 8) left = 8;
          let showAbove = true;
          if (top < 40) { top = rect.bottom + 6; showAbove = false; }
          globalTip.style.left = left + 'px';
          globalTip.style.top = top + 'px';
          globalTip.style.transform = showAbove ? 'translateY(-100%)' : '';
        });
        document.addEventListener('mouseout', (e) => {
          const tip = e.target.closest('.ac-tip');
          if (!tip) return;
          const related = e.relatedTarget;
          if (tip.contains(related)) return;
          globalTip.style.display = 'none';
        });
      }

      _populateSettings() {
        const $ = (id) => document.getElementById(id);
        const rate = clampNumber(this.settings.playbackRate, 0.25, 16, 2);
        if ($('ac-rate-slider')) $('ac-rate-slider').value = rate;
        if ($('ac-rate-num')) $('ac-rate-num').value = rate;
        if ($('ac-muted')) $('ac-muted').checked = this.settings.muted;
        if ($('ac-delay')) $('ac-delay').value = (this.settings.delayBetweenActivities || 3000) / 1000;
        if ($('ac-scroll-step')) $('ac-scroll-step').value = this.settings.scrollStep || 400;
        if ($('ac-scroll-interval')) $('ac-scroll-interval').value = this.settings.scrollInterval || 1500;
        if ($('ac-api-mode')) $('ac-api-mode').checked = this.settings.apiMode;
        if ($('ac-auto-choice')) $('ac-auto-choice').checked = this.settings.autoAnswerChoice !== false;
        if ($('ac-skip-practical')) $('ac-skip-practical').checked = this.settings.skipPractical !== false;
        if ($('ac-api-delay-min')) $('ac-api-delay-min').value = this.settings.apiDelayMin || 5;
        if ($('ac-api-delay-max')) $('ac-api-delay-max').value = this.settings.apiDelayMax || 15;
        const isLight = this.settings.theme === 'light';
        this._applyTheme(this.settings.theme || 'dark');
        if ($('ac-theme')) $('ac-theme').checked = isLight;
        const ansSettings = Storage.get('answerSettings', {});
        if ($('ac-ans-apikey')) $('ac-ans-apikey').value = ansSettings.apiKey || '';
        if ($('ac-ans-model')) $('ac-ans-model').value = ansSettings.model || 'deepseek-v4-flash';
        if ($('ac-ans-baseurl')) $('ac-ans-baseurl').value = ansSettings.baseUrl || 'https://api.deepseek.com';
        if ($('ac-ans-parallel')) $('ac-ans-parallel').value = ansSettings.parallelCount || 3;
        if ($('ac-ans-reasoning')) $('ac-ans-reasoning').value = ansSettings.reasoningEffort || 'high';
        if ($('ac-ans-preset')) $('ac-ans-preset').value = ansSettings.preset || 'flash-high';
        if ($('ac-ans-temperature')) $('ac-ans-temperature').value = ansSettings.temperature ?? 0.3;
        if ($('ac-ans-topp')) $('ac-ans-topp').value = ansSettings.topP ?? 1;
        if ($('ac-ans-maxtokens')) $('ac-ans-maxtokens').value = ansSettings.maxTokens ?? 500;
        if ($('ac-ans-system-prompt')) $('ac-ans-system-prompt').value = ansSettings.systemPrompt || DEFAULT_SYSTEM_PROMPT;
        const preset = ansSettings.preset || 'flash-high';
        const isCustom = !['flash-off', 'flash-high', 'flash-max', 'pro-off', 'pro-high', 'pro-max'].includes(preset);
        ['ac-ans-model-row', 'ac-ans-baseurl-row', 'ac-ans-reasoning-row'].forEach(id => {
          const row = document.getElementById(id);
          if (row) row.style.display = isCustom ? '' : 'none';
        });
      }

      _applyTheme(theme) {
        const panel = document.getElementById('ac-panel');
        if (!panel) return;
        if (theme === 'light') {
          panel.classList.add('ac-theme-light');
        } else {
          panel.classList.remove('ac-theme-light');
        }
      }

      _updatePanel() {
        const $ = (id) => document.getElementById(id);
        const startBtn = $('ac-start');
        const stopBtn = $('ac-stop');
        const allCoursesBtn = $('ac-all-courses');
        const progressEl = $('ac-progress-text');
        const ansStartBtn = $('ac-answer-start');
        const ansStopBtn = $('ac-answer-stop');
        const examAutoBtn = $('ac-exam-auto');
        const examStopBtn = $('ac-exam-stop');
        const examProgressText = $('ac-exam-progress-text');

        if (this.isRunning && !this._answeringRunning && !this._examAutoRunning) {
          if (startBtn) startBtn.disabled = true;
          if (stopBtn) stopBtn.disabled = false;
          if (allCoursesBtn) allCoursesBtn.disabled = true;
          if (allCoursesBtn) allCoursesBtn.style.opacity = '0.5';
          if (progressEl) {
            if (this.settings.apiMode) progressEl.textContent = 'API运行中';
            else progressEl.textContent = '运行中';
          }
        } else {
          if (startBtn) startBtn.disabled = false;
          if (stopBtn) stopBtn.disabled = true;
          if (allCoursesBtn) allCoursesBtn.disabled = false;
          if (allCoursesBtn) allCoursesBtn.style.opacity = '1';
          if (progressEl) {
            if (this._apiSummary) {
              progressEl.textContent = `${this._apiSummary.completed + this._apiSummary.skipped}/${this._apiSummary.total}`;
            } else {
              progressEl.textContent = '--';
            }
          }
        }

        if (this._answeringRunning) {
          if (ansStartBtn) ansStartBtn.disabled = true;
          if (ansStopBtn) ansStopBtn.disabled = false;
        } else {
          if (ansStartBtn) ansStartBtn.disabled = false;
          if (ansStopBtn) ansStopBtn.disabled = true;
        }

        if (this._examAutoRunning) {
          if (examAutoBtn) { examAutoBtn.disabled = true; examAutoBtn.style.opacity = '0.5'; }
          if (examStopBtn) { examStopBtn.style.display = ''; }
          if (examProgressText && examProgressText.textContent === '--') {
            examProgressText.textContent = '运行中';
          }
        } else {
          if (examAutoBtn) { examAutoBtn.disabled = false; examAutoBtn.style.opacity = '1'; }
          if (examStopBtn) { examStopBtn.style.display = 'none'; }
        }

        this._checkScorePage();

        const pageTypeEl = $('ac-page-type');
        if (pageTypeEl) {
          const type = this._detectPageType();
          const typeLabels = {
            'exam_entry': '📝 选择题(待进入)',
            'exam_take': '📝 选择题(答题中)',
            'exam_score': '📊 选择题(已提交)',
            'exam': '📝 选择题',
            'homework': '⚠ 实训题(需手动)',
            'unknown_subject': '❓ 题目(未知)',
            'unknown': '📖 普通内容',
          };
          pageTypeEl.textContent = typeLabels[type] || type;
          if (type === 'homework') pageTypeEl.style.color = '#fbbf24';
          else if (type.includes('exam')) pageTypeEl.style.color = '#22d3ee';
          else pageTypeEl.style.color = '#94a3b8';
        }
      }

      // ==================== 错题重答 ====================

      _detectScorePage() {
        const hash = window.location.hash || '';
        if (!hash.includes('/submission/')) return false;
        const errorElements = document.querySelectorAll('.answer-error .tc-tag.error, .answer-error .tc-tag.info');
        return errorElements.length > 0;
      }

      _checkScorePage() {
        const wasOnScorePage = this._onScorePage;
        this._onScorePage = this._detectScorePage();
        const section = document.getElementById('ac-score-section');
        if (!section) return;

        if (this._onScorePage && !wasOnScorePage) {
          section.style.display = '';
          this._extractWrongQuestions();
        } else if (!this._onScorePage && wasOnScorePage) {
          section.style.display = 'none';
          this._wrongQuestionData = null;
        }
      }

      _extractWrongQuestions() {
        const subjects = document.querySelectorAll('li.subject');
        if (!subjects.length) return;

        const questions = [];
        let correctCount = 0, wrongCount = 0, unansweredCount = 0, partialCount = 0;

        subjects.forEach((el, idx) => {
          const ngClassAttr = el.getAttribute('ng-class') || '';
          const classList = el.className || '';

          const hasSubjectOptions = el.querySelector('.subject-options, input[type="radio"], input[type="checkbox"], input[type="text"], textarea');
          const isTextType = !hasSubjectOptions && (ngClassAttr === 'text' || classList.includes('text'));
          if (isTextType) return;

          let questionType = 'unknown';
          if (classList.includes('single_selection') || ngClassAttr.includes('single_selection')) questionType = 'single_selection';
          else if (classList.includes('multiple_selection') || ngClassAttr.includes('multiple_selection')) questionType = 'multiple_selection';
          else if (classList.includes('true_or_false') || ngClassAttr.includes('true_or_false')) questionType = 'true_or_false';
          else if (classList.includes('fill_in_blank') || ngClassAttr.includes('fill_in_blank')) questionType = 'fill_in_blank';
          else if (classList.includes('short_answer') || ngClassAttr.includes('short_answer')) questionType = 'short_answer';

          if (questionType === 'unknown' && el.querySelector('input[type="radio"]')) questionType = 'single_selection';
          if (questionType === 'unknown' && el.querySelector('input[type="checkbox"]')) questionType = 'multiple_selection';
          if (questionType === 'unknown' && el.querySelector('input[type="text"], textarea')) questionType = 'fill_in_blank';

          let answerState = null;
          try {
            const scope = window.angular.element(el).scope();
            if (scope) answerState = scope.answerState;
          } catch (e) {}

          let status = 'correct';
          if (answerState === -1) { status = 'unanswered'; unansweredCount++; }
          else if (answerState === 0) { status = 'wrong'; wrongCount++; }
          else if (answerState === 2) { status = 'partial'; partialCount++; }
          else if (answerState === 1) { correctCount++; return; }
          else {
            const answerError = el.querySelector('.answer-error');
            if (answerError) {
              const errorTag = answerError.querySelector('.tc-tag.error');
              const infoTag = answerError.querySelector('.tc-tag.info');
              if (errorTag) {
                if ((errorTag.textContent || '').includes('未答')) { status = 'unanswered'; unansweredCount++; }
                else { status = 'wrong'; wrongCount++; }
              } else if (infoTag) {
                status = 'partial'; partialCount++;
              } else {
                correctCount++; return;
              }
            } else {
              const aiResult = el.querySelector('.question-bottom .ai-result-txt span');
              if (aiResult && (aiResult.textContent || '').includes('不正确')) { status = 'wrong'; wrongCount++; }
              else { correctCount++; return; }
            }
          }

          let correctAnswer = '';
          try {
            const scope = window.angular.element(el).scope();
            if (scope && scope.subject && scope.subject.correctOptions) {
              const opts = scope.subject.correctOptions;
              if (opts.length > 0) {
                correctAnswer = opts.map(o => (typeof o === 'string' ? o : o.id || o.content || '')).filter(Boolean).join(',').toUpperCase();
              }
            }
          } catch (e) {}
          if (!correctAnswer) {
            const answerOptions = el.querySelector('.answer-options');
            if (answerOptions) {
              const spans = answerOptions.querySelectorAll('span');
              if (spans.length >= 2) correctAnswer = (spans[1].textContent || '').trim().toUpperCase();
            }
          }

          let questionText = '';
          const subjectDesc = el.querySelector('.subject-description');
          if (subjectDesc) questionText = subjectDesc.textContent.trim();
          if (!questionText) {
            const summaryTitle = el.querySelector('.summary-title');
            if (summaryTitle) {
              const clone = summaryTitle.cloneNode(true);
              clone.querySelectorAll('.subject-resort-index, .answer-error').forEach(n => n.remove());
              questionText = clone.textContent.trim();
            }
          }
          questionText = questionText.replace(/^\d+[\.\、\s)]+/, '').trim().substring(0, 80);

          questions.push({
            index: idx,
            type: questionType,
            status: status,
            correctAnswer: correctAnswer,
            questionText: questionText,
            subjectEl: el
          });
        });

        const examId = this._getExamIdFromUrl();
        this._wrongQuestionData = {
          examId,
          timestamp: Date.now(),
          questions,
          summary: { total: subjects.length, correct: correctCount, wrong: wrongCount, unanswered: unansweredCount, partial: partialCount }
        };

        Storage.set('wrongAnswerData', this._wrongQuestionData);
        this._renderScorePreview();
        this._logPanel('info', `得分分析: ${correctCount}正确 ${wrongCount}错误 ${unansweredCount}未答 ${partialCount}部分`);
      }

      _getExamIdFromUrl() {
        const hash = window.location.hash || '';
        const match = hash.match(/\/exam\/(\d+)/);
        if (match) return match[1];
        const path = window.location.pathname;
        const pathMatch = path.match(/\/exam\/(\d+)/);
        if (pathMatch) return pathMatch[1];
        return '';
      }

      _renderScorePreview() {
        const el = document.getElementById('ac-score-preview');
        const correctEl = document.getElementById('ac-sc-correct');
        const wrongEl = document.getElementById('ac-sc-wrong');
        const unansweredEl = document.getElementById('ac-sc-unanswered');

        if (!this._wrongQuestionData) return;
        const { summary, questions } = this._wrongQuestionData;
        if (correctEl) correctEl.textContent = summary.correct;
        if (wrongEl) wrongEl.textContent = summary.wrong;
        if (unansweredEl) unansweredEl.textContent = summary.unanswered;

        if (!el) return;
        if (!questions.length) {
          el.innerHTML = '<div style="padding:2px 0;color:#64748b;">未检测到错题</div>';
          return;
        }

        const wrongQuestions = questions.filter(q => q.status !== 'correct');
        let html = '';
        wrongQuestions.forEach((q, i) => {
          let tagHtml = '';
          if (q.status === 'wrong') tagHtml = '<span class="ac-score-tag ac-score-tag-wrong">错误</span>';
          else if (q.status === 'unanswered') tagHtml = '<span class="ac-score-tag ac-score-tag-unanswered">未答</span>';
          else if (q.status === 'partial') tagHtml = '<span class="ac-score-tag ac-score-tag-partial">部分</span>';

          const typeLabel = { single_selection: '单选', multiple_selection: '多选', true_or_false: '判断', fill_in_blank: '填空', short_answer: '简答' }[q.type] || q.type;
          const ansInfo = q.correctAnswer ? ` → ${q.correctAnswer}` : '';

          html += `<div class="ac-score-item">${tagHtml}<span class="ac-score-text">[${typeLabel}] ${escapeHtml(q.questionText)}${ansInfo}</span></div>`;
        });
        el.innerHTML = html;
      }

      async _gotoExamPage() {
        this._logPanel('info', '正在切换到答题页...');
        const angular = window.angular;
        if (angular && angular.element) {
          try {
            const bodyEl = angular.element(document.body);
            const scope = bodyEl.scope();
            const $injector = bodyEl.injector();
            if ($injector && scope) {
              const $location = $injector.get('$location');
              $location.path('/take');
              scope.$apply();
              this._logPanel('info', '已通过AngularJS路由切换到答题页');
            }
          } catch (e) {
            this._logPanel('warn', 'AngularJS路由切换失败: ' + e.message + '，使用hash切换');
            window.location.hash = '#/take';
          }
        } else {
          window.location.hash = '#/take';
        }

        return new Promise((resolve, reject) => {
          const maxWait = 10000;
          const checkInterval = 300;
          const startTime = Date.now();
          const check = () => {
            if (Date.now() - startTime > maxWait) {
              reject(new Error('答题页加载超时，请手动刷新页面后点击重新答题'));
              return;
            }
            const hash = window.location.hash || '';
            if (hash.includes('#/take')) {
              const editableInputs = document.querySelectorAll('input[type="radio"]:not([disabled]), input[type="checkbox"]:not([disabled])');
              if (editableInputs.length > 0) {
                setTimeout(() => resolve(), 500);
                return;
              }
            }
            setTimeout(check, checkInterval);
          };
          check();
        });
      }

      async _startReattempt() {
        if (!this._wrongQuestionData || !this._wrongQuestionData.questions.length) {
          showNotification('未检测到错题数据', 'warning');
          return;
        }

        const reattemptBtn = document.getElementById('ac-reattempt-btn');
        if (reattemptBtn) reattemptBtn.disabled = true;
        this._logPanel('info', '开始错题重答...');

        try {
          await this._gotoExamPage();
          await this._reanswerWrongQuestions();
        } catch (e) {
          this._logPanel('error', '错题重答失败: ' + e.message);
          showNotification('错题重答失败: ' + e.message, 'error');
        }

        if (reattemptBtn) reattemptBtn.disabled = false;
      }

      async _reanswerWrongQuestions() {
        const wrongData = this._wrongQuestionData;
        if (!wrongData) return;

        const wrongQuestions = wrongData.questions;
        const wrongSet = wrongQuestions.filter(q => q.status !== 'correct');
        if (!wrongSet.length) {
          this._logPanel('info', '没有错题需要重答');
          return;
        }

        const subjects = document.querySelectorAll('li.subject');
        const needAiQuestions = [];

        for (let i = 0; i < subjects.length; i++) {
          const el = subjects[i];
          const ngClassAttr = el.getAttribute('ng-class') || '';
          const classList = el.className || '';
          const hasSubjectOptions = el.querySelector('.subject-options, input[type="radio"], input[type="checkbox"], input[type="text"], textarea');
          const isTextType = !hasSubjectOptions && (ngClassAttr === 'text' || classList.includes('text'));
          if (isTextType) continue;

          let qText = '';
          const subjectDesc = el.querySelector('.subject-description');
          if (subjectDesc) qText = subjectDesc.textContent.trim();
          if (!qText) {
            for (const sel of ['.question-title', '.question-content', 'h3', 'h4']) {
              const titleEl = el.querySelector(sel);
              if (titleEl) { qText = titleEl.textContent.trim(); if (qText.length >= 5) break; }
            }
          }
          qText = qText.replace(/^\d+[\.\、\s)]+/, '').trim().substring(0, 80);

          const matched = wrongSet.find(wq => {
            return wq.questionText === qText ||
                   (wq.questionText.length >= 15 && qText.length >= 15 &&
                    wq.questionText.substring(0, 15) === qText.substring(0, 15));
          });

          if (!matched) continue;

          let qType = '';
          if (classList.includes('single_selection') || ngClassAttr.includes('single_selection')) qType = 'single_selection';
          else if (classList.includes('multiple_selection') || ngClassAttr.includes('multiple_selection')) qType = 'multiple_selection';
          else if (classList.includes('true_or_false') || ngClassAttr.includes('true_or_false')) qType = 'true_or_false';
          else if (classList.includes('fill_in_blank') || ngClassAttr.includes('fill_in_blank')) qType = 'fill_in_blank';
          else if (classList.includes('short_answer') || ngClassAttr.includes('short_answer')) qType = 'short_answer';
          if (!qType && el.querySelector('input[type="radio"]')) qType = 'single_selection';
          if (!qType && el.querySelector('input[type="checkbox"]')) qType = 'multiple_selection';
          if (!qType && el.querySelector('input[type="text"], textarea')) qType = 'fill_in_blank';

          const typeLabel = { single_selection: '单选题', multiple_selection: '多选题', true_or_false: '判断题', fill_in_blank: '填空题', short_answer: '简答题' }[qType] || '未知';

          if (matched.correctAnswer) {
            this._logPanel('info', `#${i + 1} [${typeLabel}] 直接填写正确答案: ${matched.correctAnswer}`);
            this._fillAnswer(el, matched.correctAnswer, typeLabel);
          } else {
            needAiQuestions.push({ el, index: i, typeLabel, qText });
          }
        }

        if (needAiQuestions.length > 0) {
          this._logPanel('info', `有${needAiQuestions.length}道题需AI作答...`);
          for (const item of needAiQuestions) {
            await this._startAnsweringForReattempt(item.el, item.typeLabel);
          }
        }

        await this._autoSubmitExam();
        Storage.delete('wrongAnswerData');
        this._wrongQuestionData = null;
        this._logPanel('success', '错题重答完成');
        showNotification('错题重答完成', 'success');
      }

      async _startAnsweringForReattempt(element, questionType) {
        const ansSettings = Storage.get('answerSettings', {});
        if (!ansSettings.apiKey) {
          this._logPanel('warn', '未设置API密钥，跳过AI答题');
          return;
        }

        const text = this._extractQuestionText(element);
        const result = await this._callAnswerAPI(text, ansSettings);
        if (result && result.success && result.answer) {
          this._fillAnswer(element, result.answer, questionType);
        }
      }

      _extractQuestionText(element) {
        let text = '';
        const subjectDesc = element.querySelector('.subject-description');
        if (subjectDesc) text = subjectDesc.textContent.trim();
        if (!text) {
          for (const sel of ['.question-title', '.question-content', 'h3', 'h4']) {
            const titleEl = element.querySelector(sel);
            if (titleEl) { text = titleEl.textContent.trim(); if (text.length >= 5) break; }
          }
        }
        return text;
      }

      async _autoAnswerExam() {
        this._detectQuestions();
        if (this._detectedQuestions.length === 0) {
          this._logPanel('warn', '未检测到题目元素，可能页面未加载完成');
          return;
        }
        const ansSettings = Storage.get('answerSettings', {});
        if (!ansSettings.apiKey) {
          this._logPanel('warn', '未设置API密钥，无法自动答题，请设置API密钥后手动点击答题');
          showNotification('未设置API密钥，无法自动答题', 'warning');
          return;
        }
        this._logPanel('info', `检测到${this._detectedQuestions.length}道选择题，开始自动答题`);
        await this._startAnswering();
        await sleep(1000);
        await this._autoSubmitExam();
      }

      async _enterExamFromEntry() {
        const takeExamBtn = document.querySelector('a.take-exam, a[ng-click*="openStartExamConfirmationPopup"]');
        if (takeExamBtn && !takeExamBtn.disabled) {
          takeExamBtn.click();
          this._logPanel('info', '已点击"开始答题"入口按钮');
          await sleep(1500);
        }

        const confirmationPopup = document.querySelector('#start-exam-confirmation-popup, .confirmation-popup, .modal-dialog, [ng-controller="ExamController"] .modal, .exam-activity-box .modal');
        const searchRoot = confirmationPopup || document;

        const checkbox = searchRoot.querySelector('input[type="checkbox"][ng-model="ui.confirmationCheck"], input[type="checkbox"][name="confirm"]');
        if (checkbox && !checkbox.checked) {
          checkbox.click();
          await sleep(300);
          if (!checkbox.checked) {
            checkbox.checked = true;
            checkbox.dispatchEvent(new Event('change', { bubbles: true }));
            checkbox.dispatchEvent(new Event('click', { bubbles: true }));
          }
          try {
            const scope = angular.element(checkbox).scope();
            if (scope) {
              const modelAttr = checkbox.getAttribute('ng-model') || 'ui.confirmationCheck';
              const parts = modelAttr.split('.');
              let obj = scope;
              for (let i = 0; i < parts.length - 1; i++) {
                if (obj[parts[i]] === undefined) obj[parts[i]] = {};
                obj = obj[parts[i]];
              }
              obj[parts[parts.length - 1]] = true;
              if (scope.$apply) scope.$apply();
              else if (scope.$digest) scope.$digest();
            }
          } catch (e) { /* ignore */ }
          this._logPanel('info', '已勾选考试确认框');
          await sleep(800);
        }

        const startBtnSelectors = [
          'button[ng-click="takeExam()"]',
          'button.button-green',
          'button.btn-primary',
          'button[ng-click*="takeExam"]'
        ];
        for (const sel of startBtnSelectors) {
          const btn = searchRoot.querySelector(sel);
          if (btn) {
            if (btn.disabled) {
              this._logPanel('warn', '"开始答题"按钮仍为禁用状态，尝试强制启用');
              btn.disabled = false;
              btn.removeAttribute('disabled');
            }
            btn.click();
            this._logPanel('info', '已点击"开始答题"');
            await sleep(3000);
            return true;
          }
        }

        const allButtons = searchRoot.querySelectorAll('button, a.button');
        for (const btn of allButtons) {
          const text = (btn.textContent || '').trim();
          if ((text.includes('开始答题') || text.includes('继续答题'))) {
            if (btn.disabled) {
              btn.disabled = false;
              btn.removeAttribute('disabled');
            }
            btn.click();
            this._logPanel('info', `已点击"${text}"按钮`);
            await sleep(3000);
            return true;
          }
        }
        this._logPanel('warn', '未找到"开始答题"按钮，可能需要手动进入');
        return false;
      }

      async _startExamAuto() {
        const ansSettings = Storage.get('answerSettings', {});
        if (!ansSettings.apiKey) {
          this._logPanel('warn', '请先在下方设置API密钥');
          showNotification('请先设置API密钥', 'warning');
          return;
        }

        let courseId = '';
        try {
          const gd = new ApiController(this.settings).useGlobalData();
          courseId = gd.course.id;
        } catch (e) {
          this._logPanel('error', '请在课程页面使用此功能（需要获取课程ID）');
          return;
        }

        this._examAutoRunning = true;
        window._acRunning = true;
        this._updatePanel();

        const apiCtrl = new ApiController(this.settings);
        apiCtrl.onLog = (level, msg) => this._logPanel(level, msg);

        let exams = [];
        try {
          this._logPanel('info', '正在获取课程活动列表...');
          const activities = await apiCtrl.getAllActives(courseId);
          const doneIds = new Set(await apiCtrl.getDoneActivities(courseId));
          exams = activities.filter(a => a.type === 'exam' && !doneIds.has(a.activity_id));
          this._logPanel('info', `总活动${activities.length}, 已完成${doneIds.size}, 待处理形考${exams.length}`);
        } catch (e) {
          this._logPanel('error', `获取活动列表失败: ${e.message}`);
          this._stopExamAuto();
          return;
        }

        if (exams.length === 0) {
          this._logPanel('success', '没有待完成的形考选择题');
          showNotification('没有待完成的形考', 'success');
          this._stopExamAuto();
          return;
        }

        const progressRow = document.getElementById('ac-exam-progress-row');
        const progressText = document.getElementById('ac-exam-progress-text');
        if (progressRow) progressRow.style.display = 'flex';

        Storage.set('examAutoProgress', {
          courseId,
          exams: exams.map(e => ({ activity_id: e.activity_id, typeName: e.typeName })),
          currentIdx: 0,
          phase: 'answering',
          completed: [],
          failed: [],
          timestamp: Date.now()
        });

        this._navigateToExam(courseId, exams[0].activity_id, 0, exams.length);
      }

      _stopExamAuto() {
        this._examAutoRunning = false;
        if (!this.isRunning) window._acRunning = false;
        Storage.remove('examAutoProgress');
        this._updatePanel();
        this._logPanel('info', '形考自动任务已停止');
        showNotification('形考自动任务已停止', 'info');
      }

      _navigateToExam(courseId, activityId, idx, total) {
        const progressText = document.getElementById('ac-exam-progress-text');
        if (progressText) progressText.textContent = `${idx + 1}/${total}`;

        const progress = Storage.get('examAutoProgress', null);
        if (progress) {
          progress.currentIdx = idx;
          progress.phase = 'answering';
          Storage.set('examAutoProgress', progress);
        }

        this._logPanel('info', `导航到形考 [${idx + 1}/${total}]: ${activityId}`);
        const targetUrl = `https://lms.ouchn.cn/exam/${activityId}/subjects#/take`;
        const currentUrl = window.location.href;
        if (currentUrl.includes(`/exam/${activityId}/subjects`) && (currentUrl.includes('/take') || currentUrl.includes('#/'))) {
          this._logPanel('info', '已在目标形考页面，直接开始答题');
          setTimeout(() => this._resumeExamAuto(), 1000);
          return;
        }
        window.location.href = targetUrl;
      }

      async _resumeExamAuto() {
        const progress = Storage.get('examAutoProgress', null);
        if (!progress || !progress.exams || progress.exams.length === 0) return false;

        const elapsed = Date.now() - (progress.timestamp || 0);
        if (elapsed > 2 * 60 * 60 * 1000) {
          Storage.remove('examAutoProgress');
          return false;
        }

        const { courseId, exams, currentIdx, completed, failed } = progress;
        if (currentIdx >= exams.length) return false;

        const exam = exams[currentIdx];
        const total = exams.length;

        this._examAutoRunning = true;
        window._acRunning = true;
        this._updatePanel();

        const progressRow = document.getElementById('ac-exam-progress-row');
        const progressText = document.getElementById('ac-exam-progress-text');
        if (progressRow) progressRow.style.display = 'flex';
        if (progressText) progressText.textContent = `${currentIdx + 1}/${total}`;

        this._logPanel('info', `恢复形考任务 [${currentIdx + 1}/${total}]`);

        await sleep(3000);
        if (!this._examAutoRunning) return false;

        const pageType = this._detectPageType();
        if (pageType === 'exam_take' || pageType === 'exam') {
          this._logPanel('info', '检测到答题页，开始AI答题...');
          try {
            await this._autoAnswerExam();
            if (!this._examAutoRunning) return false;
            completed.push(exam.activity_id);
            this._logPanel('success', `✓ 形考完成: ${exam.typeName || exam.activity_id}`);
          } catch (e) {
            failed.push({ id: exam.activity_id, name: exam.typeName, error: e.message });
            this._logPanel('error', `✗ 形考失败: ${exam.typeName || exam.activity_id} - ${e.message}`);
          }

          const nextIdx = currentIdx + 1;
          const updatedProgress = Storage.get('examAutoProgress', progress);
          updatedProgress.completed = completed;
          updatedProgress.failed = failed;
          updatedProgress.currentIdx = nextIdx;
          updatedProgress.phase = 'answering';
          updatedProgress.timestamp = Date.now();
          Storage.set('examAutoProgress', updatedProgress);

          if (nextIdx < exams.length) {
            await sleep(randomInt(5, 10) * 1000);
            if (!this._examAutoRunning) return false;
            this._navigateToExam(courseId, exams[nextIdx].activity_id, nextIdx, total);
          } else {
            this._finishExamAuto(updatedProgress);
          }
          return true;
        }

        if (pageType === 'exam_entry') {
          this._logPanel('info', '检测到进入页，尝试进入答题');
          const entered = await this._enterExamFromEntry();
          if (!this._examAutoRunning) return false;
          if (entered) {
            await sleep(3000);
            progress.phase = 'answering';
            progress.timestamp = Date.now();
            Storage.set('examAutoProgress', progress);
            await this._resumeExamAuto();
          } else {
            failed.push({ id: exam.activity_id, name: exam.typeName, error: '进入答题页失败' });
            progress.failed = failed;
            progress.currentIdx = currentIdx + 1;
            progress.timestamp = Date.now();
            Storage.set('examAutoProgress', progress);
            if (progress.currentIdx < exams.length) {
              this._navigateToExam(courseId, exams[progress.currentIdx].activity_id, progress.currentIdx, total);
            } else {
              this._finishExamAuto(progress);
            }
          }
          return true;
        }

        if (pageType === 'exam_score') {
          this._logPanel('info', '检测到分数页(上一题)，导航到当前形考答题页...');
          this._navigateToExam(courseId, exam.activity_id, currentIdx, total);
          return true;
        }

        this._logPanel('warn', `页面类型: ${pageType}，等待页面加载...`);
        for (let retry = 0; retry < 3; retry++) {
          await sleep(3000);
          if (!this._examAutoRunning) return false;
          const retryType = this._detectPageType();
          if (retryType === 'exam_take' || retryType === 'exam' || retryType === 'exam_entry' || retryType === 'exam_score') {
            return await this._resumeExamAuto();
          }
        }
        this._logPanel('warn', `页面类型仍为 ${pageType}，跳过此形考`);
        failed.push({ id: exam.activity_id, name: exam.typeName, error: `非形考页面(${pageType})` });
        progress.failed = failed;
        progress.currentIdx = currentIdx + 1;
        progress.timestamp = Date.now();
        Storage.set('examAutoProgress', progress);
        if (progress.currentIdx < exams.length) {
          this._navigateToExam(courseId, exams[progress.currentIdx].activity_id, progress.currentIdx, total);
        } else {
          this._finishExamAuto(progress);
        }
        return true;
      }

      _finishExamAuto(progress) {
        this._logPanel('info', '\n══════ 形考选择题报告 ══════');
        this._logPanel('info', `总形考: ${progress.exams.length}`);
        this._logPanel('info', `成功: ${progress.completed.length}`);
        this._logPanel('info', `失败: ${progress.failed.length}`);
        for (const f of progress.failed) {
          this._logPanel('warn', `  ✗ ${f.name || f.id}: ${f.error}`);
        }
        this._logPanel('info', '══════════════════════════');

        Storage.remove('examAutoProgress');
        showNotification(`形考完成！成功${progress.completed.length} 失败${progress.failed.length}`, progress.failed.length > 0 ? 'warning' : 'success');
        this._examAutoRunning = false;
        if (!this.isRunning) window._acRunning = false;
        this._updatePanel();
      }

      _tryResumeExamAuto() {
        const progress = Storage.get('examAutoProgress', null);
        if (!progress || !progress.exams || progress.exams.length === 0) return;
        const elapsed = Date.now() - (progress.timestamp || 0);
        if (elapsed > 2 * 60 * 60 * 1000) {
          Storage.remove('examAutoProgress');
          return;
        }
        this._logPanel('info', '检测到未完成的形考任务，3秒后自动恢复...');
        setTimeout(() => this._resumeExamAuto(), 3000);
      }

      async _autoSubmitExam() {
        await this._sleep(500);
        const submitSelectors = [
          'a.button.button-green[ng-click*="calUnsavedSubjects"]',
          'a.full-screen-header-button[ng-click*="calUnsavedSubjects"]',
          'button[ng-click*="submit"]',
          'button.submit-btn',
          '.btn-submit',
          'input[type="submit"]',
          'button[type="submit"]'
        ];
        for (const sel of submitSelectors) {
          try {
            const btn = document.querySelector(sel);
            if (btn && !btn.disabled) {
              this._logPanel('info', '点击交卷...');
              btn.click();
              await this._sleep(1500);
              await this._confirmSubmitExam();
              return;
            }
          } catch (e) { /* try next */ }
        }

        const allClickable = document.querySelectorAll('a.button, button');
        for (const btn of allClickable) {
          const text = (btn.textContent || '').trim();
          if ((text.includes('交卷') || text.includes('提交')) && !btn.disabled) {
            this._logPanel('info', '点击交卷...');
            btn.click();
            await this._sleep(1500);
            await this._confirmSubmitExam();
            return;
          }
        }

        this._logPanel('info', '未找到交卷按钮，请手动提交');
        showNotification('请手动点击交卷按钮', 'warning');
      }

      async _confirmSubmitExam() {
        const confirmSelectors = [
          'button.button-green[ng-click*="submitAnswer"]',
          'button.button.button-green.medium[ng-click*="submitAnswer"]',
          '.popup-footer button.button-green'
        ];
        for (const sel of confirmSelectors) {
          try {
            const btn = document.querySelector(sel);
            if (btn && !btn.disabled) {
              this._logPanel('info', '确认交卷...');
              btn.click();
              return;
            }
          } catch (e) { /* try next */ }
        }

        const popupBtns = document.querySelectorAll('.popup-footer button, .popup-content button');
        for (const btn of popupBtns) {
          const text = (btn.textContent || '').trim();
          if (text.includes('确定') && !btn.disabled) {
            this._logPanel('info', '确认交卷...');
            btn.click();
            return;
          }
        }

        this._logPanel('info', '未找到确认交卷按钮，可能已提交');
      }

      _sleep(ms) {
        return new Promise(resolve => setTimeout(resolve, ms));
      }

      // ==================== 日志系统 ====================
      _logPanel(level, message) {
        const entry = { time: formatClockTime(), level, message };
        this._logs.push(entry);
        if (this._logs.length > 500) this._logs.shift();
        this._renderLogEntry(entry);
      }

      _renderLogEntry(entry) {
        const logsEl = document.getElementById('ac-logs');
        if (!logsEl) return;
        const div = document.createElement('div');
        div.className = 'ac-log-entry';
        const cls = entry.level === 'warn' ? 'ac-log-warn' : entry.level === 'error' ? 'ac-log-error' : entry.level === 'success' ? 'ac-log-success' : 'ac-log-msg';
        div.innerHTML = `<span class="ac-log-time">${entry.time}</span><span class="${cls}">${escapeHtml(entry.message)}</span>`;
        logsEl.appendChild(div);
        logsEl.scrollTop = logsEl.scrollHeight;
      }

      _setApiSummary(stats) {
        this._apiSummary = stats;
        if (stats) {
          const { total, skipped, completed, failed, elapsed } = stats;
          this._logPanel('info', `汇总: 总计${total} 跳过${skipped} 完成${completed} 失败${failed} 耗时${elapsed || '--'}`);
        }
      }

      // ==================== 答题功能 ====================

      _detectQuestions() {
        this._detectedQuestions = [];
        const selectors = [
          'li.subject',
          '.exam-subjects li.subject',
          '.subjects-jit-display > li.subject',
          'ng-form.subject',
          'form.subject',
          '.subject[ng-class]'
        ];
        const seenElements = new Set();
        for (const selector of selectors) {
          try {
            const elements = document.querySelectorAll(selector);
            for (const el of elements) {
              if (seenElements.has(el)) continue;
              seenElements.add(el);
              const q = this._extractQuestion(el);
              if (Array.isArray(q)) {
                q.forEach(item => { if (item) this._detectedQuestions.push(item); });
              } else if (q) {
                this._detectedQuestions.push(q);
              }
            }
          } catch (e) { /* ignore */ }
        }
        this._updateAnswerStats();
        this._renderAnswerPreview();
        return this._detectedQuestions;
      }

      _extractQuestion(element) {
        if (!element) return null;

        const classList = element.className || '';
        const ngClassAttr = element.getAttribute('ng-class') || '';

        if (classList.includes('cloze') || ngClassAttr.includes('cloze')) {
          return this._extractClozeQuestions(element);
        }

        if (classList.includes('analysis') || ngClassAttr.includes('analysis')) {
          return this._extractAnalysisQuestions(element);
        }

        const hasOptions = element.querySelector('ol.subject-options, .subject-options .option, .answerBg, input[type="radio"], input[type="checkbox"]');
        const isTextType = element.querySelector('[ng-if="subject.type == \'text\'"]');

        if (isTextType || (classList.includes('text') && !hasOptions)) return null;
        if (!hasOptions && !element.querySelector('input[type="text"], textarea')) return null;

        let questionType = 'unknown';
        if (classList.includes('single_selection') || ngClassAttr.includes('single_selection')) questionType = '单选题';
        else if (classList.includes('multiple_selection') || ngClassAttr.includes('multiple_selection')) questionType = '多选题';
        else if (classList.includes('true_or_false') || ngClassAttr.includes('true_or_false')) questionType = '判断题';
        else if (classList.includes('fill_in_blank') || ngClassAttr.includes('fill_in_blank')) questionType = '填空题';
        else if (classList.includes('short_answer') || ngClassAttr.includes('short_answer')) questionType = '简答题';

        if (questionType === 'unknown') {
          const innerNgIf = element.querySelector('[ng-if*="subject.type"]');
          if (innerNgIf) {
            const ngIf = innerNgIf.getAttribute('ng-if') || '';
            if (ngIf.includes('true_or_false')) questionType = '判断题';
            else if (ngIf.includes('single_selection')) questionType = '单选题';
            else if (ngIf.includes('multiple_selection')) questionType = '多选题';
            else if (ngIf.includes('fill_in_blank')) questionType = '填空题';
            else if (ngIf.includes('short_answer')) questionType = '简答题';
          }
        }
        if (questionType === 'unknown' && hasOptions) {
          if (element.querySelector('input[type="radio"]') && !element.querySelector('input[type="checkbox"]')) questionType = '单选题';
          else if (element.querySelector('input[type="checkbox"]')) questionType = '多选题';
        }
        if (questionType === 'unknown' && element.querySelector('input[type="text"], textarea')) questionType = '填空题';

        let text = '';
        const subjectDesc = element.querySelector('.subject-description');
        if (subjectDesc) text = subjectDesc.textContent.trim();
        if (!text) {
          const summaryTitle = element.querySelector('.summary-title');
          if (summaryTitle) {
            const clone = summaryTitle.cloneNode(true);
            clone.querySelectorAll('.subject-resort-index, .answer-error').forEach(el => el.remove());
            text = clone.textContent.trim();
          }
        }
        if (!text) {
          for (const sel of ['.question-title', '.question-content', 'h3', 'h4']) {
            const titleEl = element.querySelector(sel);
            if (titleEl) {
              text = titleEl.textContent.trim();
              if (text.length >= 5) break;
            }
          }
        }
        if (!text) {
          const clone = element.cloneNode(true);
          ['.subject-options', '.subject-body', '.option', '.subject-message', '.subject-score', 'button', 'input', 'textarea', '.btn', '.subject-point', '.summary-sub-title'].forEach(sel => {
            clone.querySelectorAll(sel).forEach(el => el.remove());
          });
          text = clone.textContent.trim();
        }

        text = text.replace(/^\d+\.\s*/, '').replace(/\s+/g, ' ').trim();
        if (text.length < 5 || text.length > 2000) return null;

        const options = this._extractOptions(element);
        const typeLC = questionType.toLowerCase();
        if ((typeLC.includes('单选') || typeLC.includes('多选') || typeLC.includes('判断') || typeLC.includes('selection') || typeLC.includes('true_or_false')) && options.length > 0) {
          text = this._buildQuestionWithOptions(text, options, questionType);
        }

        const questionId = element.getAttribute('data') || element.getAttribute('id') || `q-${Date.now()}-${Math.random().toString(36).substring(2, 8)}`;
        return { id: questionId, text, type: questionType, element, options, answered: false, answer: null };
      }

      _extractAnalysisQuestions(element) {
        const passageEl = element.querySelector('.subject-head .subject-description');
        const passageText = passageEl ? passageEl.textContent.trim() : '';

        const subSubjects = element.querySelectorAll('ol.sub-subjects > li.sub-subject-content');
        if (subSubjects.length === 0) {
          return { id: element.getAttribute('id') || `analysis-${Date.now()}`, text: '[阅读理解题] 无法解析子题', type: '阅读理解', element, options: [], answered: false, answer: null };
        }

        const results = [];
        subSubjects.forEach((subEl, idx) => {
          const subDescEl = subEl.querySelector('.subject-head .subject-description');
          const subQuestionText = subDescEl ? subDescEl.textContent.trim() : '';

          const subTypeEl = subEl.querySelector('.summary-sub-title span[ng-bind="subjectTypeMap[subject.type]"]');
          const subTypeText = subTypeEl ? subTypeEl.textContent.trim() : '';
          let questionType = '单选题';
          if (subTypeText.includes('判断')) questionType = '判断题';
          else if (subTypeText.includes('多选')) questionType = '多选题';
          else if (subTypeText.includes('单选')) questionType = '单选题';

          const options = this._extractOptions(subEl);

          let fullText = `[阅读理解] 根据以下文章回答问题（${questionType}，`;
          if (questionType === '判断题') {
            fullText += '请回答A表示对，B表示错）\n';
          } else if (questionType === '多选题') {
            fullText += '请回答所有正确选项字母，如：ABC）\n';
          } else {
            fullText += '只回答一个选项字母，如：A）\n';
          }
          fullText += `【文章内容】\n${passageText}\n\n`;
          fullText += `【问题】${subQuestionText}\n`;
          if (options.length > 0) {
            fullText += '【选项】\n';
            options.forEach(opt => {
              fullText += `${opt.value}. ${opt.text}\n`;
            });
          }

          const questionId = `analysis-${idx}-${Date.now()}`;
          results.push({
            id: questionId,
            text: fullText.trim(),
            type: questionType,
            element: subEl,
            options,
            answered: false,
            answer: null,
            _isAnalysisSub: true,
            _analysisSubIndex: idx
          });
        });

        return results;
      }

      _extractClozeQuestions(element) {
        const categories = [];
        const contents = [];
        const selectElements = [];
        const summaryTitle = element.querySelector('.summary-title, .subject-description');
        if (summaryTitle) {
          const table = summaryTitle.querySelector('table');
          if (table) {
            const rows = table.querySelectorAll('tr');
            let currentCategory = null;
            let contentIdx = 0;
            for (const row of rows) {
              const cells = row.querySelectorAll('td');
              if (cells.length < 2) continue;

              const selectEl = row.querySelector('select.___select-answer');
              const blankEl = row.querySelector('.__blank__');
              const circleNum = blankEl ? blankEl.querySelector('.circle-number') : null;

              const cellTexts = Array.from(cells).map(c => {
                const clone = c.cloneNode(true);
                clone.querySelectorAll('select, .ui-multiselect, .__blank__').forEach(el => el.remove());
                return clone.textContent.trim();
              });

              if (cellTexts[0] === '编号' || (cellTexts[0] === '' && cellTexts.length >= 4 && cellTexts[2] === '编号')) continue;

              if (/^[A-Z]$/.test(cellTexts[0])) {
                currentCategory = { letter: cellTexts[0], name: cellTexts[1] || '' };
                categories.push(currentCategory);

                if (selectEl) {
                  contentIdx++;
                  const contentText = cellTexts.length >= 5 ? cellTexts[4] : (cellTexts[3] || '');
                  contents.push({ num: String(contentIdx), text: contentText });
                  selectElements.push({ selectEl, contentIdx, contentText });
                } else if (cellTexts.length >= 4) {
                  const num = circleNum ? circleNum.textContent.trim() : String(contentIdx + 1);
                  contentIdx++;
                  contents.push({ num, text: cellTexts[3] || '' });
                }
              } else if (selectEl || blankEl) {
                const num = circleNum ? circleNum.textContent.trim() : String(contentIdx + 1);
                contentIdx++;
                const contentText = cellTexts.length >= 5 ? cellTexts[4] : (cellTexts[1] || '');
                contents.push({ num, text: contentText });
                if (selectEl) {
                  selectElements.push({ selectEl, contentIdx, contentText });
                }
              }
            }
          }
        }

        if (categories.length === 0) {
          const allTds = element.querySelectorAll('.subject-head td');
          let lastCatLetter = '';
          for (const td of allTds) {
            const clone = td.cloneNode(true);
            clone.querySelectorAll('select, .ui-multiselect, .__blank__').forEach(el => el.remove());
            const txt = clone.textContent.trim();
            if (/^[A-Z]$/.test(txt)) {
              lastCatLetter = txt;
            } else if (lastCatLetter && txt.length > 1) {
              categories.push({ letter: lastCatLetter, name: txt });
              lastCatLetter = '';
            }
          }
        }

        if (selectElements.length > 0) {
          return this._extractClozeFromSelects(element, categories, contents, selectElements);
        }

        const subSubjects = element.querySelectorAll('ol.cloze-sub-subjects > li.sub-subject-content');
        if (subSubjects.length > 0) {
          return this._extractClozeFromSubSubjects(element, categories, contents, subSubjects);
        }

        return { id: element.getAttribute('id') || `cloze-${Date.now()}`, text: '[完形填空题] 无法解析子题', type: '完形填空', element, options: [], answered: false, answer: null };
      }

      _extractClozeFromSelects(element, categories, contents, selectElements) {
        const categoryStr = categories.map(c => `${c.letter}. ${c.name}`).join('\n');
        const contentStr = contents.map(c => `${c.num}. ${c.text}`).join('\n');

        const results = [];
        selectElements.forEach(({ selectEl, contentIdx, contentText }) => {
          const options = [];
          const optionEls = selectEl.querySelectorAll('option');
          optionEls.forEach(opt => {
            const val = opt.value;
            const txt = opt.textContent.trim();
            if (val && txt && txt !== '请选择') {
              options.push({ value: txt.toUpperCase(), text: txt, element: opt, selectValue: val });
            }
          });

          let fullText = `[匹配题/完形填空] 请根据分类选择正确答案（单选题，只回答一个选项字母，如：A）\n`;
          fullText += `分类：\n${categoryStr}\n`;
          fullText += `内容：\n${contentStr}\n`;
          fullText += `问题：${contentText}属于哪个分类？\n`;
          fullText += `选项：\n`;
          categories.forEach(c => {
            fullText += `${c.letter}. ${c.name}\n`;
          });

          const questionId = `cloze-select-${contentIdx}-${Date.now()}`;
          results.push({
            id: questionId,
            text: fullText.trim(),
            type: '单选题',
            element: selectEl,
            options,
            answered: false,
            answer: null,
            _isClozeSelect: true,
            _clozeContentIdx: contentIdx
          });
        });

        return results;
      }

      _extractClozeFromSubSubjects(element, categories, contents, subSubjects) {
        const categoryStr = categories.map(c => `${c.letter}. ${c.name}`).join('\n');
        const contentStr = contents.map(c => `${c.num}. ${c.text}`).join('\n');

        const results = [];
        subSubjects.forEach((subEl, idx) => {
          const subIndexEl = subEl.querySelector('.subject-resort-index span[ng-bind="getSubjectIndex(subject, $index)"]');
          const subNum = subIndexEl ? subIndexEl.textContent.trim() : String(idx + 1);
          const matchedContent = contents.find(c => c.num === subNum);
          const contentText = matchedContent ? matchedContent.text : `子题${subNum}`;

          let fullText = `[匹配题/完形填空] 请根据分类选择正确答案（单选题，只回答一个选项字母，如：A）\n`;
          fullText += `分类：\n${categoryStr}\n`;
          fullText += `内容：\n${contentStr}\n`;
          fullText += `问题：编号${subNum}的"${contentText}"属于哪个分类？\n`;
          fullText += `选项：\n`;
          categories.forEach(c => {
            fullText += `${c.letter}. ${c.name}\n`;
          });

          const options = [];
          categories.forEach(c => {
            options.push({ value: c.letter, text: c.name, element: null });
          });

          const questionId = `cloze-sub-${subNum}-${Date.now()}`;
          results.push({
            id: questionId,
            text: fullText.trim(),
            type: '单选题',
            element: subEl,
            options,
            answered: false,
            answer: null,
            _clozeSubIndex: idx,
            _isClozeSub: true
          });
        });

        return results;
      }

      _extractOptions(element) {
        const options = [];
        const seen = new Set();

        const ouchnOptions = element.querySelectorAll('.subject-options .option, .subject-options li.option');
        if (ouchnOptions.length > 0) {
          ouchnOptions.forEach((opt, index) => {
            let value = '';
            const optionIndex = opt.querySelector('.option-index, span.option-index');
            if (optionIndex) value = optionIndex.textContent.trim().toUpperCase();
            if (!value) value = String.fromCharCode(65 + index);
            const contentEl = opt.querySelector('.option-content');
            const text = contentEl ? contentEl.textContent.trim() : opt.textContent.trim();
            if (value && !seen.has(value)) {
              seen.add(value);
              options.push({ value, text, element: opt });
            }
          });
          return options;
        }

        const answerBgs = element.querySelectorAll('.answerBg');
        if (answerBgs.length > 0) {
          answerBgs.forEach(bg => {
            const optionSpan = bg.querySelector('.num_option, span[data]');
            const value = (optionSpan?.getAttribute('data') || optionSpan?.textContent || '').trim().toUpperCase();
            const answerP = bg.querySelector('.answer_p');
            const text = (answerP?.textContent || bg.textContent || '').trim();
            if (value && !seen.has(value)) {
              seen.add(value);
              options.push({ value, text, element: bg });
            }
          });
          return options;
        }

        const inputs = element.querySelectorAll('input[type="radio"], input[type="checkbox"]');
        inputs.forEach((input, index) => {
          const value = input.value || String.fromCharCode(65 + index);
          const label = input.closest('label') || input.parentElement;
          const text = label ? label.textContent.trim() : value;
          if (value && !seen.has(value)) {
            seen.add(value);
            options.push({ value, text, element: input });
          }
        });
        return options;
      }

      _buildQuestionWithOptions(questionText, options, questionType) {
        let fullText = questionText + '\n';
        const typeLC = questionType.toLowerCase();
        if (typeLC.includes('单选')) fullText += '（单选题，请只回答一个选项字母，如：A）\n';
        else if (typeLC.includes('多选')) fullText += '（多选题，请回答所有正确选项字母，如：ABC）\n';
        else if (typeLC.includes('判断')) fullText += '（判断题，请回答A表示对，B表示错）\n';
        fullText += '选项：\n';
        options.forEach(opt => {
          const letter = opt.value || '';
          const content = opt.text || '';
          if (letter && content) {
            let c = content.trim();
            if (c.startsWith(letter)) c = c.substring(1).trim();
            if (c.startsWith('.') || c.startsWith('、') || c.startsWith(':')) c = c.substring(1).trim();
            fullText += `${letter}. ${c}\n`;
          }
        });
        return fullText.trim();
      }

      _updateAnswerStats() {
        const $ = (id) => document.getElementById(id);
        const total = this._detectedQuestions.length;
        const answered = this._detectedQuestions.filter(q => q.answered).length;
        const failed = this._answerFailedCount || 0;
        if ($('ac-qc')) $('ac-qc').textContent = total;
        if ($('ac-ac')) $('ac-ac').textContent = answered;
        if ($('ac-fc')) $('ac-fc').textContent = failed;
      }

      _renderAnswerPreview() {
        const el = document.getElementById('ac-ans-preview');
        if (!el) return;
        if (this._detectedQuestions.length === 0) {
          el.innerHTML = '未检测到题目';
          return;
        }
        let html = '';
        this._detectedQuestions.forEach((q, i) => {
          const short = q.text.length > 80 ? q.text.substring(0, 80) + '...' : q.text;
          const typeLabel = q.type !== 'unknown' ? q.type : '未知';
          const ansText = q.answer ? ` → ${escapeHtml(q.answer)}` : '';
          html += `<div class="ac-ans-item"><div class="ac-ans-q">${i + 1}. [${typeLabel}] ${escapeHtml(short)}${ansText}</div></div>`;
        });
        el.innerHTML = html;
      }

      async _startAnswering() {
        if (this._answeringRunning) {
          showNotification('正在答题中', 'warning');
          return;
        }

        if (this._detectedQuestions.length === 0) {
          this._detectQuestions();
        }
        if (this._detectedQuestions.length === 0) {
          showNotification('未检测到题目', 'warning');
          return;
        }

        const $ = (id) => document.getElementById(id);
        const formSettings = {
          apiKey: $('ac-ans-apikey')?.value || '',
          model: $('ac-ans-model')?.value || 'deepseek-v4-flash',
          baseUrl: $('ac-ans-baseurl')?.value || 'https://api.deepseek.com',
          parallelCount: clampNumber(parseInt($('ac-ans-parallel')?.value || '3'), 1, 10, 3),
          reasoningEffort: $('ac-ans-reasoning')?.value || 'high',
          preset: $('ac-ans-preset')?.value || 'flash-high',
          temperature: parseFloat($('ac-ans-temperature')?.value || '0.3'),
          topP: parseFloat($('ac-ans-topp')?.value || '1'),
          maxTokens: parseInt($('ac-ans-maxtokens')?.value || '500'),
          systemPrompt: $('ac-ans-system-prompt')?.value || ''
        };
        if (formSettings.apiKey) Storage.set('answerSettings', formSettings);
        const ansSettings = formSettings.apiKey ? formSettings : Storage.get('answerSettings', {});
        if (!ansSettings.apiKey) {
          showNotification('请先设置API密钥', 'error');
          return;
        }

        this._answeringRunning = true;
        this._answerFailedCount = 0;
        this._updatePanel();
        this._logPanel('info', `开始答题，共 ${this._detectedQuestions.length} 题`);
        showNotification(`开始答题，共 ${this._detectedQuestions.length} 题`, 'info');

        const pending = this._detectedQuestions.filter(q => !q.answered);
        if (pending.length === 0) {
          this._answeringRunning = false;
          this._updatePanel();
          showNotification('所有题目已作答', 'info');
          return;
        }

        const parallelCount = clampNumber(ansSettings.parallelCount || 3, 1, 10, 3);
        let nextIdx = 0;
        const totalPending = pending.length;

        const processNext = async () => {
          while (nextIdx < totalPending && this._answeringRunning) {
            const qIdx = nextIdx++;
            const question = pending[qIdx];
            const qNum = this._detectedQuestions.indexOf(question) + 1;
            this._highlightQuestion(question.element, 'current');
            let success = false;
            for (let retry = 0; retry < 3 && this._answeringRunning; retry++) {
              try {
                const result = await this._callAnswerAPI(question.text, ansSettings);
                if (result && result.success && result.answer) {
                  question.answer = result.answer;
                  const filled = this._fillAnswer(question.element, result.answer, question.type, question);
                  if (filled) {
                    question.answered = true;
                    success = true;
                    this._highlightQuestion(question.element, 'success');
                    this._logPanel('info', `✓ 第${qNum}题 ${question.type} 答案: ${result.answer}`);
                  } else {
                    this._answerFailedCount++;
                    this._highlightQuestion(question.element, 'error');
                    this._logPanel('warn', `✗ 第${qNum}题 填写失败: ${result.answer}`);
                    success = true;
                    break;
                  }
                  break;
                }
              } catch (e) {
                if (retry < 2) {
                  this._logPanel('warn', `第${qNum}题 重试(${retry + 1}/3): ${e.message}`);
                  await sleep(1000);
                } else {
                  this._answerFailedCount++;
                  this._highlightQuestion(question.element, 'error');
                  this._logPanel('error', `✗ 第${qNum}题 API失败: ${e.message}`);
                }
              }
            }
            this._updateAnswerStats();
            this._renderAnswerPreview();
            await sleep(300);
          }
        };

        const workers = [];
        for (let w = 0; w < parallelCount; w++) workers.push(processNext());
        await Promise.all(workers);

        this._answeringRunning = false;
        this._updatePanel();
        const answeredCount = this._detectedQuestions.filter(q => q.answered).length;
        this._logPanel('success', `答题完成！成功${answeredCount} 失败${this._answerFailedCount}`);
        showNotification(`答题完成！成功${answeredCount} 失败${this._answerFailedCount}`, this._answerFailedCount > 0 ? 'warning' : 'success');
      }

      _stopAnswering() {
        this._answeringRunning = false;
        this._clearAllHighlights();
        this._updatePanel();
        this._logPanel('info', '已停止答题');
        showNotification('已停止答题', 'info');
      }

      _callAnswerAPI(questionText, settings) {
        return new Promise((resolve, reject) => {
          const baseUrl = (settings.baseUrl || 'https://api.deepseek.com').replace(/\/+$/, '');
          const isDeepSeek = baseUrl.includes('deepseek');
          const model = settings.model || 'deepseek-v4-flash';
          const reasoningEffort = settings.reasoningEffort || 'high';
          const isReasoning = isDeepSeek && reasoningEffort !== 'off';
          const chatPath = isDeepSeek ? '/chat/completions' : '/v1/chat/completions';
          const url = `${baseUrl}${chatPath}`;
          const systemPrompt = settings.systemPrompt || DEFAULT_SYSTEM_PROMPT;

          const messages = [
            { role: 'system', content: systemPrompt },
            { role: 'user', content: questionText }
          ];
          const body = { model, messages };

          if (isDeepSeek) {
            if (isReasoning) {
              body.thinking = { type: 'enabled' };
              body.reasoning_effort = reasoningEffort;
              body.max_tokens = settings.maxTokens || 2000;
            } else {
              body.thinking = { type: 'disabled' };
              body.temperature = settings.temperature ?? 0.3;
              if (settings.topP != null && settings.topP !== 1) body.top_p = settings.topP;
              body.max_tokens = settings.maxTokens || 500;
            }
          } else {
            body.temperature = settings.temperature ?? 0.3;
            if (settings.topP != null && settings.topP !== 1) body.top_p = settings.topP;
            body.max_tokens = settings.maxTokens || 500;
          }

          GM_xmlhttpRequest({
            method: 'POST',
            url,
            headers: {
              'Content-Type': 'application/json',
              'Authorization': `Bearer ${settings.apiKey}`
            },
            data: JSON.stringify(body),
            timeout: 60000,
            onload(response) {
              try {
                if (response.status < 200 || response.status >= 300) {
                  let errorMessage = `HTTP ${response.status}`;
                  try {
                    const parsed = JSON.parse(response.responseText);
                    errorMessage = parsed.error?.message || errorMessage;
                  } catch (e) { /* ignore */ }
                  reject(new Error(`API错误: ${errorMessage}`));
                  return;
                }
                const data = JSON.parse(response.responseText);
                if (!data.choices || !data.choices.length) {
                  reject(new Error('API响应格式错误'));
                  return;
                }
                const msg = data.choices[0].message || {};
                let answer = msg.content || '';
                if (isReasoning && answer.length > 50) {
                  const letterMatch = answer.match(/([A-Z]+)/);
                  if (letterMatch) answer = letterMatch[1];
                }
                resolve({ success: true, answer, model: data.model });
              } catch (e) {
                reject(new Error(`解析响应失败: ${e.message}`));
              }
            },
            onerror() { reject(new Error('网络请求失败')); },
            ontimeout() { reject(new Error('请求超时（60秒）')); }
          });
        });
      }

      _fillAnswer(element, answer, questionType, question) {
        const normalizedAnswer = answer.toString().trim().toUpperCase();
        const typeLC = (questionType || '').toLowerCase();

        if (question && question._isClozeSelect) {
          return this._fillClozeSelectAnswer(element, normalizedAnswer, question);
        }

        if (typeLC.includes('填空') || typeLC.includes('简答') || typeLC.includes('blank') || typeLC.includes('short')) {
          return this._fillBlankAnswer(element, answer);
        }
        if (typeLC.includes('单选') || typeLC.includes('判断') || typeLC.includes('single') || typeLC.includes('true_or_false')) {
          return this._fillChoiceAnswer(element, normalizedAnswer, false);
        }
        if (typeLC.includes('多选') || typeLC.includes('multiple')) {
          return this._fillChoiceAnswer(element, normalizedAnswer, true);
        }
        if (/^[A-Z]+$/.test(normalizedAnswer)) {
          return this._fillChoiceAnswer(element, normalizedAnswer, normalizedAnswer.length > 1);
        }
        return this._fillBlankAnswer(element, answer);
      }

      _fillClozeSelectAnswer(selectEl, answer, question) {
        const answerLetter = answer.replace(/[^A-Z]/g, '');
        if (!answerLetter) return false;

        const matchedOption = question.options.find(o => o.value === answerLetter);
        if (!matchedOption) return false;

        const selectValue = matchedOption.selectValue;
        if (!selectValue) return false;

        selectEl.value = selectValue;
        selectEl.dispatchEvent(new Event('change', { bubbles: true }));

        const tempId = 'ac-sel-' + Date.now() + '-' + Math.random().toString(36).substring(2, 6);
        selectEl.setAttribute('data-ac-sel', tempId);

        const script = document.createElement('script');
        script.textContent = `(function(){
          try {
            var sel = document.querySelector('[data-ac-sel="${tempId}"]');
            if (sel && typeof angular !== 'undefined') {
              var s = angular.element(sel).scope();
              if (s) {
                var ngModel = sel.getAttribute('ng-model') || '';
                var match = ngModel.match(/sub_subjects\\[(\\d+)\\]\\.answeredOption/);
                if (match && s.subject && s.subject.sub_subjects) {
                  var idx = parseInt(match[1]);
                  s.subject.sub_subjects[idx].answeredOption = ${selectValue};
                }
                if (s.$apply) s.$apply();
                else if (s.$digest) s.$digest();
                if (s.onChangeSubmission && s.subject && s.subject.sub_subjects) {
                  var match2 = ngModel.match(/sub_subjects\\[(\\d+)\\]/);
                  if (match2) s.onChangeSubmission(s.subject.sub_subjects[parseInt(match2[1])]);
                }
              }
            }
          } catch(e) { console.warn('[AutoCourse] Cloze select error:', e); }
          try {
            var s2 = document.querySelector('[data-ac-sel="${tempId}"]');
            if (s2) s2.removeAttribute('data-ac-sel');
          } catch(e) {}
        })();`;
        document.head.appendChild(script);
        script.remove();

        const msButton = document.getElementById(`${selectEl.id}_ms`);
        if (msButton) {
          const spanEl = msButton.querySelector('span:last-child');
          if (spanEl) spanEl.textContent = answerLetter;
        }

        return true;
      }

      _fillChoiceAnswer(element, answer, isMultiple) {
        const answerLetters = answer.replace(/[,、\s]/g, '').split('').filter(c => /[A-Z]/.test(c));
        if (answerLetters.length === 0) {
          if (answer.includes('对') || answer.includes('正确') || answer.includes('TRUE')) answerLetters.push('A');
          else if (answer.includes('错') || answer.includes('错误') || answer.includes('FALSE')) answerLetters.push('B');
        }
        let filled = false;

        const ouchnOptions = element.querySelectorAll('.subject-options .option, .subject-options li.option, .option-item');
        if (ouchnOptions.length > 0) {
          for (let i = 0; i < ouchnOptions.length; i++) {
            const opt = ouchnOptions[i];
            let optionLetter = '';
            const optionIndex = opt.querySelector('.option-index, span.option-index');
            if (optionIndex) optionLetter = optionIndex.textContent.trim().toUpperCase();
            if (!optionLetter) optionLetter = String.fromCharCode(65 + i);

            if (answerLetters.includes(optionLetter)) {
              const input = opt.querySelector('input[type="radio"], input[type="checkbox"]');
              if (input) {
                this._selectOuchnOption(element, opt, input, isMultiple);
              } else {
                const label = opt.querySelector('label');
                if (label) label.click();
                else opt.click();
              }
              filled = true;
              if (!isMultiple) break;
            }
          }
          return filled;
        }

        const answerBgs = element.querySelectorAll('.answerBg');
        if (answerBgs.length > 0) {
          for (const bg of answerBgs) {
            const optionSpan = bg.querySelector('.num_option, span[data]');
            const optionLetter = (optionSpan?.getAttribute('data') || optionSpan?.textContent || '').trim().toUpperCase();
            if (answerLetters.includes(optionLetter)) {
              bg.click();
              filled = true;
              if (!isMultiple) break;
            }
          }
          return filled;
        }

        const radios = element.querySelectorAll('input[type="radio"]');
        if (radios.length > 0 && !isMultiple) {
          for (let i = 0; i < radios.length; i++) {
            const radio = radios[i];
            const indexLetter = String.fromCharCode(65 + i);
            const radioValue = (radio.value || '').toUpperCase();
            if (answerLetters.includes(radioValue) || answerLetters.includes(indexLetter)) {
              radio.click();
              filled = true;
              break;
            }
          }
          return filled;
        }

        const checkboxes = element.querySelectorAll('input[type="checkbox"]');
        if (checkboxes.length > 0) {
          for (let i = 0; i < checkboxes.length; i++) {
            const cb = checkboxes[i];
            const indexLetter = String.fromCharCode(65 + i);
            const cbValue = (cb.value || '').toUpperCase();
            if (answerLetters.includes(cbValue) || answerLetters.includes(indexLetter)) {
              if (!cb.checked) {
                cb.click();
                filled = true;
              }
            }
          }
          return filled;
        }

        return false;
      }

      _selectOuchnOption(subjectElement, optionElement, inputElement, isMultiple) {
        const label = optionElement.querySelector('label');
        const md = new MouseEvent('mousedown', { bubbles: true, cancelable: true });
        const mu = new MouseEvent('mouseup', { bubbles: true, cancelable: true });
        const cl = new MouseEvent('click', { bubbles: true, cancelable: true });

        if (label) {
          label.dispatchEvent(md);
          label.dispatchEvent(mu);
          label.dispatchEvent(cl);
          if (inputElement && !inputElement.checked) {
            inputElement.dispatchEvent(md);
            inputElement.dispatchEvent(mu);
            inputElement.dispatchEvent(cl);
          }
        } else {
          inputElement.dispatchEvent(md);
          inputElement.dispatchEvent(mu);
          inputElement.dispatchEvent(cl);
          if (!inputElement.checked) inputElement.checked = true;
        }
        inputElement.dispatchEvent(new Event('change', { bubbles: true, cancelable: true }));

        const tempInputId = 'ac-inp-' + Date.now() + '-' + Math.random().toString(36).substring(2, 6);
        inputElement.setAttribute('data-ac-inp', tempInputId);

        const script = document.createElement('script');
        script.textContent = `(function(){
          try {
            var inp = document.querySelector('[data-ac-inp="${tempInputId}"]');
            if (inp && typeof angular !== 'undefined') {
              var s = angular.element(inp).scope();
              if (s) {
                if (s.option) s.option.checked = true;
                if (s.subject && !s.option) {
                  var ngVal = inp.getAttribute('ng-value');
                  var val = inp.value || inp.getAttribute('value');
                  if (ngVal && /^\\d+$/.test(ngVal.trim())) {
                    s.subject.answeredOption = parseInt(ngVal.trim());
                  } else if (val && /^\\d+$/.test(val.trim())) {
                    s.subject.answeredOption = parseInt(val.trim());
                  } else {
                    s.subject.answeredOption = val;
                  }
                }
                inp.checked = true;
                if (s.$apply) s.$apply();
                else if (s.$digest) s.$digest();
                if (s.onChangeSubmission && s.subject) {
                  s.onChangeSubmission(s.subject);
                }
              }
            }
          } catch(e) { console.warn('[AutoCourse] Angular scope error:', e); }
          try {
            var i2 = document.querySelector('[data-ac-inp="${tempInputId}"]');
            if (i2) i2.removeAttribute('data-ac-inp');
          } catch(e) {}
        })();`;
        document.head.appendChild(script);
        script.remove();
      }

      _fillBlankAnswer(element, answer) {
        const inputs = element.querySelectorAll('input[type="text"]:not([readonly]), textarea:not([style*="display: none"])');
        if (inputs.length > 0) {
          const answers = inputs.length > 1 ? answer.split(/[，,、\n]/).map(s => s.trim()).filter(Boolean) : [answer];
          for (let i = 0; i < inputs.length; i++) {
            this._setInputValue(inputs[i], i < answers.length ? answers[i] : (answers[answers.length - 1] || ''));
          }
          return true;
        }

        const editables = element.querySelectorAll('[contenteditable="true"]');
        if (editables.length > 0) {
          for (const editable of editables) {
            editable.innerHTML = `<p>${answer}</p>`;
            editable.dispatchEvent(new Event('input', { bubbles: true }));
          }
          return true;
        }

        return false;
      }

      _highlightQuestion(element, type) {
        if (!element) return;
        element.classList.remove('ac-highlight-current', 'ac-highlight-success', 'ac-highlight-error');
        const cls = type === 'success' ? 'ac-highlight-success' : type === 'error' ? 'ac-highlight-error' : 'ac-highlight-current';
        element.classList.add(cls);
        if (type === 'success' || type === 'error') {
          setTimeout(() => {
            element.classList.remove(cls);
          }, 3000);
        }
      }

      _clearAllHighlights() {
        document.querySelectorAll('.ac-highlight-current, .ac-highlight-success, .ac-highlight-error').forEach(el => {
          el.classList.remove('ac-highlight-current', 'ac-highlight-success', 'ac-highlight-error');
        });
      }

      _setInputValue(input, value) {
        try {
          const descriptor = Object.getOwnPropertyDescriptor(
            input.tagName === 'TEXTAREA' ? window.HTMLTextAreaElement.prototype : window.HTMLInputElement.prototype,
            'value'
          );
          if (descriptor && descriptor.set) descriptor.set.call(input, value);
          else input.value = value;
          input.focus({ preventScroll: true });
          ['input', 'change', 'blur', 'keyup'].forEach(t =>
            input.dispatchEvent(new Event(t, { bubbles: true, cancelable: true }))
          );
          input.blur();
          return true;
        } catch (e) {
          return false;
        }
      }

      _registerMenuCommands() {
        try {
          GM_registerMenuCommand('开始刷课', () => this.start());
          GM_registerMenuCommand('停止刷课', () => this.stop());
        } catch (e) { /* ignore */ }
      }

      _setupKeyboardShortcuts() {
        document.addEventListener('keydown', (e) => {
          if (e.ctrlKey && e.shiftKey && e.key === 'Q') { e.preventDefault(); this.start(); }
          else if (e.ctrlKey && e.shiftKey && e.key === 'W') { e.preventDefault(); this.stop(); }
        });
      }

      _injectStyles() {
        if (document.getElementById('ac-style-tag')) return;
        GM_addStyle(`
          @keyframes ac-slideIn { from { transform: translateY(-20px) scale(.97); opacity: 0; } to { transform: translateY(0) scale(1); opacity: 1; } }

          #ac-panel {
            position: fixed; top: 50px; right: 16px; z-index: 2147483647;
            width: 300px; border-radius: 12px; overflow: hidden;
            background: rgba(15,23,42,.92); backdrop-filter: blur(16px);
            -webkit-backdrop-filter: blur(16px);
            border: 1px solid rgba(148,163,184,.12);
            box-shadow: 0 8px 40px rgba(0,0,0,.4);
            font: 400 13px/1.5 -apple-system,BlinkMacSystemFont,sans-serif;
            color: #e2e8f0;
            animation: ac-slideIn .3s ease-out;
            max-height: calc(100vh - 70px);
            display: flex;
            flex-direction: column;
            transition: width .25s ease, border-radius .25s ease, box-shadow .25s ease;
          }

          #ac-panel.ac-collapsed {
            width: 40px;
            border-radius: 50%;
            overflow: hidden;
            box-shadow: 0 4px 20px rgba(0,0,0,.35);
          }
          #ac-panel.ac-collapsed .ac-header {
            padding: 0;
            border-bottom: none;
            justify-content: center;
            height: 40px;
            cursor: pointer;
          }
          #ac-panel.ac-collapsed .ac-title {
            font-size: 18px;
            padding: 0;
            letter-spacing: 0;
          }

          .ac-header {
            display: flex; align-items: center; justify-content: center;
            padding: 6px 12px; cursor: move; user-select: none;
            background: linear-gradient(135deg, rgba(34,211,238,.15), rgba(56,189,248,.1));
            border-bottom: 1px solid rgba(148,163,184,.1);
            flex-shrink: 0;
          }
          .ac-title {
            font-size: 18px; font-weight: 800; letter-spacing: 2px;
            background: linear-gradient(135deg, #22d3ee, #a78bfa);
            -webkit-background-clip: text; -webkit-text-fill-color: transparent;
            cursor: pointer; padding: 2px 8px; border-radius: 4px;
            transition: background .2s;
          }
          .ac-title:hover { filter: brightness(1.2); }
          .ac-header-actions { display: flex; align-items: center; gap: 6px; }

          /* ===== Tab 栏 ===== */
          .ac-tabs {
            display: flex; padding: 0 8px; gap: 0;
            background: rgba(15,23,42,.6);
            border-bottom: 1px solid rgba(148,163,184,.08);
            flex-shrink: 0;
          }
          .ac-tab {
            flex: 1; padding: 5px 0; border: none; background: transparent;
            color: #64748b; font-size: 11px; font-weight: 500; cursor: pointer;
            border-bottom: 2px solid transparent; transition: all .2s;
            font-family: inherit;
          }
          .ac-tab:hover { color: #94a3b8; }
          .ac-tab.active { color: #22d3ee; border-bottom-color: #22d3ee; font-weight: 600; }
          .ac-tab-content { display: none; }
          .ac-tab-content.active { display: block; }

          .ac-body { flex: 1; overflow-y: auto; padding: 10px; min-height: 0; }
          .ac-body::-webkit-scrollbar { width: 3px; }
          .ac-body::-webkit-scrollbar-thumb { background: rgba(148,163,184,.2); border-radius: 3px; }

          .ac-section { margin-bottom: 5px; }
          .ac-section-title {
            font-size: 10px; font-weight: 600; color: #64748b; text-transform: uppercase;
            letter-spacing: .05em; padding-bottom: 2px;
            margin-bottom: 3px;
            border-bottom: 1px solid rgba(148,163,184,.1);
          }

          .ac-btn-row { display: flex; gap: 5px; margin-bottom: 3px; }
          .ac-btn {
            flex: 1; padding: 6px 8px; border: 1px solid transparent; border-radius: 5px;
            font-size: 11px; font-weight: 600; cursor: pointer; transition: all .2s;
          }
          .ac-btn:disabled { opacity: .4; cursor: not-allowed; }
          .ac-btn:active:not(:disabled) { transform: scale(.97); }
          .ac-btn-start {
            background: linear-gradient(135deg, #06b6d4, #0ea5e9); color: #fff;
          }
          .ac-btn-start:hover:not(:disabled) { filter: brightness(1.1); }
          .ac-btn-stop {
            background: rgba(248,113,113,.12); color: #f87171; border-color: rgba(248,113,113,.2);
          }
          .ac-btn-stop:hover:not(:disabled) { background: rgba(248,113,113,.2); }
          .ac-btn-api {
            background: linear-gradient(135deg, #a855f7, #7c3aed); color: #fff;
          }
          .ac-btn-api:hover:not(:disabled) { filter: brightness(1.1); }
          .ac-btn-progress {
            background: rgba(34,211,238,.12); color: #22d3ee; border-color: rgba(34,211,238,.2);
          }
          .ac-btn-progress:hover:not(:disabled) { background: rgba(34,211,238,.2); }
          .ac-btn-resource {
            background: linear-gradient(135deg, #22c55e, #16a34a); color: #fff;
          }
          .ac-btn-resource:hover:not(:disabled) { filter: brightness(1.1); }
          .ac-btn-secondary {
            background: rgba(148,163,184,.1); color: #94a3b8; border-color: rgba(148,163,184,.15);
          }
          .ac-btn-secondary:hover:not(:disabled) { background: rgba(148,163,184,.2); color: #e2e8f0; }
          .ac-progress-row {
            display: flex; align-items: center; justify-content: space-between;
            padding: 6px 0; font-size: 12px;
          }
          .ac-progress-label { color: #64748b; }
          .ac-progress-value { color: #22d3ee; font-weight: 700; font-size: 16px; }
          .ac-hint {
            font-size: 10px; color: #475569; line-height: 1.5; margin-top: 4px;
          }
          .ac-stats-row {
            display: flex; gap: 12px; font-size: 11px; color: #94a3b8; margin-bottom: 6px;
          }
          .ac-stat-item strong { color: #e2e8f0; margin-right: 2px; }
          .ac-ans-preview {
            max-height: 200px; overflow-y: auto; font-size: 10px;
            background: rgba(0,0,0,.25); border-radius: 4px; padding: 6px 8px;
            border: 1px solid rgba(148,163,184,.08); color: #94a3b8;
          }
          .ac-ans-preview::-webkit-scrollbar { width: 3px; }
          .ac-ans-preview::-webkit-scrollbar-thumb { background: rgba(148,163,184,.2); border-radius: 3px; }

          .ac-score-preview {
            max-height: 150px; overflow-y: auto; font-size: 10px; margin-top: 4px;
            background: rgba(0,0,0,.25); border-radius: 4px; padding: 4px 6px;
            border: 1px solid rgba(148,163,184,.08); color: #94a3b8; line-height: 1.4;
          }
          .ac-score-preview::-webkit-scrollbar { width: 3px; }
          .ac-score-preview::-webkit-scrollbar-thumb { background: rgba(148,163,184,.2); border-radius: 3px; }
          .ac-score-item { padding: 2px 0; border-bottom: 1px solid rgba(148,163,184,.05); display: flex; gap: 4px; align-items: flex-start; }
          .ac-score-item:last-child { border-bottom: none; }
          .ac-score-tag { flex-shrink: 0; padding: 0 3px; border-radius: 2px; font-size: 9px; font-weight: 600; }
          .ac-score-tag-wrong { background: #f87171; color: #fff; }
          .ac-score-tag-unanswered { background: #fbbf24; color: #000; }
          .ac-score-tag-partial { background: #f59e0b; color: #fff; }
          .ac-score-text { flex: 1; min-width: 0; }

          .ac-highlight-current {
            outline: 3px solid #fbbf24 !important;
            outline-offset: 2px !important;
            background: rgba(251,191,36,.1) !important;
            transition: all 0.3s ease !important;
          }
          .ac-highlight-success {
            outline: 3px solid #4caf50 !important;
            outline-offset: 2px !important;
            background: rgba(76,175,80,.1) !important;
            transition: all 0.3s ease !important;
          }
          .ac-highlight-error {
            outline: 3px solid #f44336 !important;
            outline-offset: 2px !important;
            background: rgba(244,67,54,.08) !important;
            transition: all 0.3s ease !important;
          }
          .ac-ans-item { padding: 4px 0; border-bottom: 1px solid rgba(148,163,184,.06); }
          .ac-ans-item:last-child { border-bottom: none; }
          .ac-ans-q { color: #e2e8f0; font-size: 11px; }
          .ac-ans-a { color: #34d399; font-size: 11px; margin-top: 2px; }

          .ac-setting-row {
            display: flex; justify-content: space-between; align-items: center;
            padding: 2px 0; font-size: 12px; color: #94a3b8;
          }
          .ac-setting-row > label:first-child {
            flex-shrink: 0; white-space: nowrap; margin-right: 8px;
            display: inline-flex; align-items: center; gap: 2px;
            height: 24px; line-height: 24px;
          }
          .ac-input {
            width: 100%; padding: 1px 4px; border: 1px solid rgba(148,163,184,.15); border-radius: 3px;
            font-size: 12px; height: 24px; background: rgba(15,23,42,.6); color: #e2e8f0;
            box-sizing: border-box; outline: none;
          }
          .ac-input:focus { border-color: rgba(6,182,212,.4); }
          select.ac-input, .ac-input[type="number"], input.ac-input {
            -webkit-appearance: none !important;
            -moz-appearance: none !important;
            appearance: none !important;
            cursor: pointer; height: 24px;
          }
          textarea.ac-input { resize: vertical; font-family: inherit; line-height: 1.3; padding: 2px 3px; height: auto !important; max-height: none !important; }
          .ac-inline-input {
            width: 50px !important; text-align: center; flex: none !important;
            height: 24px;
            -moz-appearance: textfield !important;
            -webkit-appearance: none !important;
            appearance: none !important;
          }
          .ac-inline-input::-webkit-outer-spin-button,
          .ac-inline-input::-webkit-inner-spin-button {
            -webkit-appearance: none !important; margin: 0 !important; display: none !important;
          }
          .ac-tip {
            display: inline-flex; align-items: center; justify-content: center;
            width: 12px; height: 12px; border-radius: 50%; font-size: 8px;
            background: rgba(148,163,184,.2); color: #94a3b8; cursor: help;
            flex-shrink: 0; font-weight: 700;
          }
          .ac-global-tip {
            position: fixed; background: #1e293b; color: #e2e8f0;
            padding: 5px 8px; border-radius: 4px; font-size: 10px; font-weight: 400;
            white-space: normal; width: 180px; z-index: 2147483647; line-height: 1.3;
            border: 1px solid rgba(148,163,184,.15);
            box-shadow: 0 2px 8px rgba(0,0,0,.3);
            pointer-events: none; display: none;
          }

          .ac-speed-group { display: flex; align-items: center; gap: 8px; flex: 1; min-width: 0; }
          .ac-speed-slider { flex: 1; min-width: 60px; height: 4px; accent-color: #22d3ee; cursor: pointer; }
          .ac-speed-num {
            width: 52px !important; text-align: center; font-size: 12px; flex: none !important;
            padding: 1px 4px !important; height: 24px;
            -moz-appearance: textfield !important;
            -webkit-appearance: none !important;
            appearance: none !important;
          }
          .ac-speed-num::-webkit-outer-spin-button,
          .ac-speed-num::-webkit-inner-spin-button {
            -webkit-appearance: none !important; margin: 0 !important; display: none !important;
          }

          .ac-switch { position: relative; display: inline-block; width: 32px; height: 18px; }
          .ac-switch input { opacity: 0; width: 0; height: 0; }
          .ac-slider {
            position: absolute; cursor: pointer; inset: 0;
            background: rgba(100,116,139,.3); border-radius: 18px; transition: .3s;
          }
          .ac-slider::before {
            content: ''; position: absolute; height: 12px; width: 12px; left: 3px; bottom: 3px;
            background: #94a3b8; border-radius: 50%; transition: .3s;
          }
          .ac-switch input:checked + .ac-slider { background: rgba(6,182,212,.25); }
          .ac-switch input:checked + .ac-slider::before {
            transform: translateX(14px); background: #22d3ee;
          }

          .ac-api-desc {
            font-size: 10px; color: #64748b; margin: 0; line-height: 1.5;
          }

          .ac-logs {
            height: 200px; overflow-y: auto; font-size: 10px; font-family: 'SF Mono', 'Cascadia Code', 'Consolas', monospace;
            background: rgba(0,0,0,.25); border-radius: 4px; padding: 4px 6px;
            border: 1px solid rgba(148,163,184,.08);
          }
          .ac-logs::-webkit-scrollbar { width: 3px; }
          .ac-logs::-webkit-scrollbar-thumb { background: rgba(148,163,184,.2); border-radius: 3px; }
          .ac-log-entry { padding: 1px 0; display: flex; gap: 5px; }
          .ac-log-time { color: #64748b; flex-shrink: 0; }
          .ac-log-msg { color: #94a3b8; }
          .ac-log-warn { color: #fbbf24; }
          .ac-log-error { color: #f87171; }
          .ac-log-success { color: #34d399; }
          .ac-log-info { color: #94a3b8; }

          /* ===== 浅色主题 ===== */
          #ac-panel.ac-theme-light {
            background: rgba(255,255,255,.92);
            border-color: rgba(203,213,225,.3);
            box-shadow: 0 8px 40px rgba(0,0,0,.1);
            color: #1e293b;
          }
          #ac-panel.ac-theme-light.ac-collapsed {
            box-shadow: 0 4px 20px rgba(0,0,0,.08);
          }
          .ac-theme-light .ac-header {
            background: linear-gradient(135deg, rgba(6,182,212,.08), rgba(14,165,233,.06));
            border-bottom-color: rgba(203,213,225,.15);
          }
          .ac-theme-light .ac-title { color: #06b6d4; }
          .ac-theme-light .ac-tabs {
            background: rgba(241,245,249,.6);
            border-bottom-color: rgba(203,213,225,.1);
          }
          .ac-theme-light .ac-tab { color: #94a3b8; }
          .ac-theme-light .ac-tab:hover { color: #64748b; }
          .ac-theme-light .ac-tab.active { color: #06b6d4; border-bottom-color: #06b6d4; }
          .ac-theme-light .ac-body::-webkit-scrollbar-thumb { background: rgba(148,163,184,.3); }
          .ac-theme-light .ac-section-title {
            color: #94a3b8;
            border-bottom-color: rgba(203,213,225,.2);
          }
          .ac-theme-light .ac-btn-stop {
            background: rgba(239,68,68,.08); color: #dc2626;
            border-color: rgba(239,68,68,.15);
          }
          .ac-theme-light .ac-btn-stop:hover:not(:disabled) { background: rgba(239,68,68,.15); }
          .ac-theme-light .ac-btn-progress {
            background: rgba(6,182,212,.08); color: #06b6d4; border-color: rgba(6,182,212,.15);
          }
          .ac-theme-light .ac-btn-progress:hover:not(:disabled) { background: rgba(6,182,212,.15); }
          .ac-theme-light .ac-btn-resource {
            background: rgba(22,163,74,.08); color: #16a34a; border-color: rgba(22,163,74,.15);
          }
          .ac-theme-light .ac-btn-resource:hover:not(:disabled) { background: rgba(22,163,74,.15); }
          .ac-theme-light .ac-setting-row { color: #64748b; }
          .ac-theme-light .ac-input {
            background: #fff; color: #1e293b;
            border-color: rgba(203,213,225,.4);
          }
          .ac-theme-light .ac-input:focus { border-color: rgba(6,182,212,.4); }
          .ac-theme-light .ac-slider { background: rgba(203,213,225,.6); }
          .ac-theme-light .ac-slider::before { background: #94a3b8; }
          .ac-theme-light .ac-switch input:checked + .ac-slider { background: rgba(6,182,212,.2); }
          .ac-theme-light .ac-switch input:checked + .ac-slider::before { background: #06b6d4; }
          .ac-theme-light .ac-api-desc { color: #94a3b8; }
          .ac-theme-light .ac-logs {
            background: rgba(0,0,0,.03);
            border-color: rgba(203,213,225,.15);
          }
          .ac-theme-light .ac-logs::-webkit-scrollbar-thumb { background: rgba(148,163,184,.3); }
          .ac-theme-light .ac-log-time { color: #94a3b8; }
          .ac-theme-light .ac-log-msg, .ac-theme-light .ac-log-info { color: #475569; }
          .ac-theme-light .ac-log-warn { color: #b45309; }
          .ac-theme-light .ac-log-error { color: #dc2626; }
          .ac-theme-light .ac-log-success { color: #059669; }
        `);
        const marker = document.createElement('div');
        marker.id = 'ac-style-tag';
        marker.style.display = 'none';
        document.body.appendChild(marker);
      }
    }

    // ==================== 启动 ====================
    const manager = new AutoCourseManager();
    console.log('[AutoCourse] 自动刷课脚本已初始化');
    console.log('[AutoCourse] 快捷键: Ctrl+Shift+Q 开始, Ctrl+Shift+W 停止');
  });

})();
