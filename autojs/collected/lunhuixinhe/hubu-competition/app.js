(() => {
  "use strict";

  /* =========================================================
     Tiny helpers
     ========================================================= */

  const $ = (selector, root = document) => root.querySelector(selector);
  const $$ = (selector, root = document) => Array.from(root.querySelectorAll(selector));
  const reduceMotion = window.matchMedia("(prefers-reduced-motion: reduce)");
  const PREF_KEY = "competition-club:preferences";
  const FOLLOW_KEY = "competition-club:follows";
  const PROFILE_KEY = "competition-club:profile";
  const SETTINGS_KEY = "competition-club:settings";
  const VIEW_TITLES = {
    home: "首页",
    messages: "消息",
    discover: "发现",
    catalog: "竞赛目录",
    profile: "我的",
    about: "关于平台",
  };

  const state = {
    activeView: "home",
    feedFilter: "recommend",
    messageFilter: "all",
    currentIntelId: null,
    currentIntelData: null,
    followedEvents: new Set(),
    postCount: 4,
    myPostCount: 0,
  };

  function readStore(key, fallback) {
    try {
      const raw = window.localStorage.getItem(key);
      return raw ? JSON.parse(raw) : fallback;
    } catch {
      return fallback;
    }
  }

  function writeStore(key, value) {
    try {
      window.localStorage.setItem(key, JSON.stringify(value));
    } catch {
      // A private browser window may refuse storage; the page still works.
    }
  }

  function escapeHtml(value) {
    return String(value).replace(/[&<>"']/g, (character) => {
      const map = {
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;",
      };
      return map[character];
    });
  }

  let toastTimer = 0;
  const toast = $("#toast");

  function showToast(message) {
    if (!toast) return;
    window.clearTimeout(toastTimer);
    toast.textContent = message;
    toast.classList.add("is-visible");
    toastTimer = window.setTimeout(() => {
      toast.classList.remove("is-visible");
    }, 2600);
  }

  /* =========================================================
     Views / bottom navigation
     ========================================================= */

  const tabButtons = $$(".tab-btn");
  const viewPanels = $$(".view");

  function setView(name, { updateHash = true, scrollTop = true } = {}) {
    if (!VIEW_TITLES[name]) return;

    state.activeView = name;

    tabButtons.forEach((button) => {
      const active = button.dataset.tab === name;
      button.classList.toggle("is-active", active);
      if (active) {
        button.setAttribute("aria-current", "page");
      } else {
        button.removeAttribute("aria-current");
      }
    });

    viewPanels.forEach((panel) => {
      const active = panel.dataset.viewPanel === name;
      panel.hidden = !active;
      panel.classList.toggle("is-active", active);
    });

    const activePanel = viewPanels.find((panel) => panel.dataset.viewPanel === name);
    if (activePanel && scrollTop && name !== "home") {
      activePanel.scrollTop = 0;
    }

    if (updateHash) {
      const nextHash = `#${name}`;
      if (window.location.hash !== nextHash) {
        window.history.replaceState(null, "", nextHash);
      }
    }

    document.title = `${VIEW_TITLES[name]} · 湖北大学竞赛交流平台`;

    if (window.matchMedia("(max-width: 820px)").matches) {
      window.scrollTo({ top: 0, behavior: "auto" });
    }
  }

  tabButtons.forEach((button) => {
    button.addEventListener("click", () => setView(button.dataset.tab));
  });

  $(".tabbar")?.addEventListener("keydown", (event) => {
    if (!["ArrowLeft", "ArrowRight", "Home", "End"].includes(event.key)) return;
    const currentIndex = tabButtons.indexOf(document.activeElement);
    if (currentIndex < 0) return;

    event.preventDefault();
    let nextIndex = currentIndex;

    if (event.key === "ArrowLeft") {
      nextIndex = (currentIndex - 1 + tabButtons.length) % tabButtons.length;
    } else if (event.key === "ArrowRight") {
      nextIndex = (currentIndex + 1) % tabButtons.length;
    } else if (event.key === "Home") {
      nextIndex = 0;
    } else if (event.key === "End") {
      nextIndex = tabButtons.length - 1;
    }

    tabButtons[nextIndex].focus();
    tabButtons[nextIndex].click();
  });

  const initialView = window.location.hash.replace("#", "");
  setView(VIEW_TITLES[initialView] ? initialView : "home", {
    updateHash: false,
    scrollTop: false,
  });

  /* =========================================================
     Preferences / profile summary
     ========================================================= */

  const preferenceForm = $("#preferenceForm");
  const gradeInput = $("#gradeInput");
  const targetInput = $("#targetInput");
  const personalization = $("#feedPersonalization");
  const prefGradeLabel = $("#prefGradeLabel");
  const prefTargetLabel = $("#prefTargetLabel");
  const clearPreferencesButton = $("#clearPreferences");
  const feedScroll = $("#feedScroll");
  const feedCount = $("#feedCount");

  function loadPreferences() {
    const saved = readStore(PREF_KEY, { grade: "", target: "" });
    gradeInput.value = typeof saved.grade === "string" ? saved.grade : "";
    targetInput.value = typeof saved.target === "string" ? saved.target : "";
  }

  function savePreferences() {
    writeStore(PREF_KEY, {
      grade: gradeInput.value.trim(),
      target: targetInput.value.trim(),
    });
  }

  function updateClearButtons() {
    $$("[data-clear]").forEach((button) => {
      const input = document.getElementById(button.dataset.clear);
      button.hidden = !input || !input.value;
    });
  }

  function updatePreferenceLabels() {
    const grade = gradeInput.value.trim();
    const target = targetInput.value.trim();

    if (prefGradeLabel) prefGradeLabel.textContent = grade || "你的年级";
    if (prefTargetLabel) prefTargetLabel.textContent = target || "你的目标";
  }

  function updateProfileSummary() {
    const grade = gradeInput.value.trim();
    const target = targetInput.value.trim();

    $$("[data-profile-grade]").forEach((element) => {
      element.textContent = grade || "未填写年级";
    });

    $$("[data-profile-target]").forEach((element) => {
      element.textContent = target || "还没设置目标";
    });

  }

  /* ---- 我的：基础资料 / 设置 / 能力档案（competition-club:profile / :settings） ---- */
  const DEFAULT_PROFILE = { nickname: "", avatarEmoji: "", college: "", major: "", bio: "", contact: "", prefs: [], skillTest: null };
  const DEFAULT_SETTINGS = { notify: true, privacy: true };

  function readProfile() {
    return { ...DEFAULT_PROFILE, ...readStore(PROFILE_KEY, {}) };
  }

  function profileIdentityLine(profile) {
    return [profile.college, profile.major].filter(Boolean).join(" · ");
  }

  function renderProfileCard() {
    const profile = readProfile();
    const nameEl = $("#profileName");
    if (nameEl) nameEl.textContent = profile.nickname || "竞赛探索者";
    $$("[data-profile-major]").forEach((element) => {
      element.textContent = profileIdentityLine(profile) || "学院·专业待补充";
    });
    const bioEl = $("#profileBioText");
    if (bioEl) bioEl.textContent = profile.bio || "还没有个性签名，点「编辑资料」写一句吧。";
    const emojiEl = $("#profileAvatarEmoji");
    const avatarImg = $("#profileAvatar .avatar-icon");
    if (emojiEl && avatarImg) {
      const useEmoji = Boolean(profile.avatarEmoji);
      emojiEl.textContent = useEmoji ? profile.avatarEmoji : "🌸";
      emojiEl.hidden = !useEmoji;
      avatarImg.hidden = useEmoji;
    }
  }

  function updateProfileCompletion() {
    const profile = readProfile();
    const filled = [profile.nickname, profile.college, profile.major, profile.bio, profile.contact].filter(Boolean).length;
    const completion = 20 + filled * 16;
    const completionBar = $("#profileCompletionBar");
    const completionText = $("#profileCompletionText");
    if (completionBar) completionBar.style.width = completion + "%";
    if (completionText) completionText.textContent = completion + "%";
  }

  function maskContact(contact) {
    return contact.length <= 2 ? contact + "****" : contact.slice(0, 2) + "****";
  }

  function renderSettings() {
    const settings = { ...DEFAULT_SETTINGS, ...readStore(SETTINGS_KEY, {}) };
    const notifyToggle = $("#notifyToggle");
    const privacyToggle = $("#privacyToggle");
    if (notifyToggle) notifyToggle.checked = Boolean(settings.notify);
    if (privacyToggle) privacyToggle.checked = Boolean(settings.privacy);
    const bindValue = $("#bindWechatValue");
    if (bindValue) {
      const contact = readProfile().contact;
      bindValue.textContent = contact
        ? "已绑定 " + maskContact(contact) + " · 撮合成功后互加好友"
        : "未绑定 · 撮合成功后用于互加好友";
    }
  }

  function syncMyPostCount() {
    const counter = $("#myPostsCount");
    if (counter) counter.textContent = String(state.myPostCount);
  }

  function prefillMarketForms() {
    const profile = readProfile();
    if (!profile.nickname && !profile.college && !profile.contact) return;
    const nickname = $("#personNickname");
    if (nickname && !nickname.value) nickname.value = profile.nickname;
    const college = $("#personCollege");
    if (college && !college.value) college.value = profile.college;
    const contact = $("#personContact");
    if (contact && !contact.value) contact.value = profile.contact;
    const leader = $("#teamLeader");
    if (leader && !leader.value) leader.value = profile.nickname;
    const teamContact = $("#teamContact");
    if (teamContact && !teamContact.value) teamContact.value = profile.contact;
  }

  function hasPreferences() {
    return Boolean(gradeInput.value.trim() || targetInput.value.trim());
  }

  function revealPersonalization() {
    if (!personalization) return;
    updatePreferenceLabels();
    personalization.hidden = false;
  }

  function syncPreferenceState() {
    updateClearButtons();
    updatePreferenceLabels();
    updateProfileSummary();
  }

  function scrollToFeed() {
    if (window.matchMedia("(max-width: 820px)").matches) {
      const feedSection = $(".feed-section");
      if (!feedSection) return;
      const top = feedSection.getBoundingClientRect().top + window.scrollY - 12;
      window.scrollTo({
        top,
        behavior: reduceMotion.matches ? "auto" : "smooth",
      });
    } else {
      feedScroll?.scrollTo({
        top: 0,
        behavior: reduceMotion.matches ? "auto" : "smooth",
      });
    }
  }

  loadPreferences();
  syncPreferenceState();

  if (hasPreferences()) {
    revealPersonalization();
  }

  [gradeInput, targetInput].forEach((input) => {
    input.addEventListener("input", () => {
      updateClearButtons();
      updatePreferenceLabels();
      updateProfileSummary();
      savePreferences();
    });
  });

  $$("[data-clear]").forEach((button) => {
    button.addEventListener("click", () => {
      const input = document.getElementById(button.dataset.clear);
      if (!input) return;
      input.value = "";
      input.dispatchEvent(new Event("input", { bubbles: true }));
      input.focus();
    });
  });

  preferenceForm?.addEventListener("submit", (event) => {
    event.preventDefault();
    savePreferences();
    syncPreferenceState();

    if (hasPreferences()) {
      revealPersonalization();
      const grade = gradeInput.value.trim();
      const target = targetInput.value.trim();
      const parts = [];
      if (grade) parts.push(`年级「${grade}」`);
      if (target) parts.push(`目标「${target}」`);
      showToast(`已根据${parts.join("、")}更新推荐`);
    } else {
      if (personalization) personalization.hidden = true;
      showToast("可以先填写年级和目标，推荐会更准确");
    }

    scrollToFeed();
  });

  clearPreferencesButton?.addEventListener("click", () => {
    gradeInput.value = "";
    targetInput.value = "";
    savePreferences();
    syncPreferenceState();
    if (personalization) personalization.hidden = true;
    showToast("已清除个性化推荐");
  });

  /* =========================================================
     模块1：情报滚动条（顶部红色高亮 · 倒计时赛事）
     数据：data/competitions.js（湖北大学本科生赛道学科竞赛目录，A2/B1/B2）
     说明：倒计时节点为演示用示例时间，正式安排以本科生院与学院通知为准。
     ========================================================= */

  const COMPETITIONS = Array.isArray(window.COMPETITIONS) ? window.COMPETITIONS : [];

  function getCompetitionByNo(no) {
    if (no === undefined || no === null || no === "") return null;
    return COMPETITIONS.find((item) => Number(item.no) === Number(no)) || null;
  }

  function iconSvg(iconId) {
    const svg = document.createElementNS("http://www.w3.org/2000/svg", "svg");
    svg.setAttribute("class", "icon");
    svg.setAttribute("aria-hidden", "true");
    const use = document.createElementNS("http://www.w3.org/2000/svg", "use");
    use.setAttribute("href", `#${iconId}`);
    svg.append(use);
    return svg;
  }

  const DAY_MS = 86400000;
  const pad2 = (value) => String(value).padStart(2, "0");

  function countdownParts(target, now = Date.now()) {
    const diff = Math.max(0, target.getTime() - now);
    return {
      diff,
      days: Math.floor(diff / DAY_MS),
      hours: Math.floor((diff % DAY_MS) / 3600000),
      minutes: Math.floor((diff % 3600000) / 60000),
      seconds: Math.floor((diff % 60000) / 1000),
    };
  }

  function formatCountdownShort(target, now = Date.now(), verb = "距截止") {
    if (target.getTime() <= now) return "已截止";
    const { days, hours, minutes, seconds } = countdownParts(target, now);
    if (days >= 15) return `${verb} ${days} 天`;
    if (days >= 1) return `${verb} ${days}天${pad2(hours)}时`;
    return `${verb} ${pad2(hours)}:${pad2(minutes)}:${pad2(seconds)}`;
  }

  function formatCountdownLong(target, now = Date.now(), verb = "距报名截止") {
    if (target.getTime() <= now) return "本轮报名已截止，可持续关注下一届";
    const { days, hours, minutes, seconds } = countdownParts(target, now);
    return `${verb} ${days} 天 ${pad2(hours)}:${pad2(minutes)}:${pad2(seconds)}`;
  }

  function formatDeadlineDate(target) {
    return `${target.getFullYear()}.${pad2(target.getMonth() + 1)}.${pad2(target.getDate())} ${pad2(target.getHours())}:${pad2(target.getMinutes())}`;
  }

  /* —— 赛事档案弹窗（情报卡片与顶部滚动条共用入口） —— */

  function openIntelData(data) {
    const dialog = $("#intelDialog");
    if (!dialog) return;

    state.currentIntelId = data.intelId || null;
    state.currentIntelData = data;

    /* m12: 档案内容增强 —— 目录兜底补全、级别标签、简介自动生成、收录编号 */
    const catalogComp = data.no ? getCompetitionByNo(Number(data.no)) : null;
    const levelLabel = (lv) => (lv && lv !== "—" ? lv + " 类竞赛" : "—");
    const clean = (v) => (v && v !== "待更新" && v !== "—" ? v : "");
    $("#intelDialogTitle").textContent = data.title || "赛事名称";
    $("#intelDialogStatus").textContent = data.status || "待更新";
    $("#intelDialogDesc").textContent =
      data.desc ||
      (catalogComp
        ? "「" + catalogComp.name + "」已列入湖北大学本科生学科竞赛目录（" + levelLabel(catalogComp.level) + "），主办单位：" + catalogComp.organizer + "，校内赛道由" + catalogComp.school + "对接。日程与报名安排以官方通知为准。"
        : "赛事详情整理中。可点击「关注赛事」，有更新会同步到消息中心。");
    $("#intelDialogDate").textContent = clean(data.date) || (catalogComp ? "以官方通知为准" : "整理中");
    $("#intelDialogForm").textContent = clean(data.form) || (catalogComp ? "以竞赛通知为准" : "整理中");
    $("#intelDialogGrade").textContent = clean(data.grade) || (catalogComp ? "以竞赛通知为准" : "整理中");
    $("#intelDialogLevel").textContent = levelLabel(
      clean(data.level) || (catalogComp ? catalogComp.level : "")
    );
    $("#intelDialogOrganizer").textContent = clean(data.organizer) || (catalogComp ? catalogComp.organizer : "—");
    $("#intelDialogSchool").textContent = clean(data.school) || (catalogComp ? catalogComp.school : "—");
    const intelDialogNo = $("#intelDialogNo");
    if (intelDialogNo) intelDialogNo.textContent = data.no ? "目录编号 " + data.no : "—";

    const countdownRow = $("#intelDialogCountdown");
    const countdownText = $("#intelDialogCountdownText");
    if (countdownRow && countdownText) {
      const target = data.deadline ? new Date(data.deadline) : null;
      if (target && !Number.isNaN(target.getTime())) {
        countdownText.dataset.countdownTarget = data.deadline;
        countdownText.dataset.countdownStyle = "long";
        countdownText.dataset.countdownVerb = data.deadlineVerb || "距报名截止";
        countdownText.textContent = formatCountdownLong(target, Date.now(), data.deadlineVerb || "距报名截止");
        countdownRow.hidden = false;
      } else {
        delete countdownText.dataset.countdownTarget;
        countdownRow.hidden = true;
      }
    }

    const intelDialogSource = $("#intelDialogSource");
    const intelDialogLink = $("#intelDialogLink");
    if (intelDialogSource && intelDialogLink) {
      if (data.url) {
        intelDialogLink.href = data.url;
        intelDialogLink.hidden = false;
        intelDialogSource.hidden = false;
      } else if (data.officialUrl) {
        /* 没有通知原文但有赛事官网链接时，同样显示来源行 */
        intelDialogLink.hidden = true;
        intelDialogSource.hidden = false;
      } else {
        intelDialogSource.hidden = true;
      }
    }

    const intelDialogOfficial = $("#intelDialogOfficial");
    if (intelDialogOfficial) {
      if (data.officialUrl) {
        intelDialogOfficial.href = data.officialUrl;
        intelDialogOfficial.hidden = false;
      } else {
        intelDialogOfficial.hidden = true;
      }
    }

    /* 抓不到或信息缺失 → 导航兜底：指引去赛事官网 / 湖大竞赛通知栏目查文件 */
    const navHint = $("#intelDialogNavHint");
    const navOfficial = $("#intelDialogNavOfficial");
    const navSep = $("#intelDialogNavSep");
    if (navHint) {
      const missingSchedule = !data.deadline && (!data.date || data.date === "待更新");
      navHint.hidden = !missingSchedule;
      if (missingSchedule) {
        const hasOfficial = Boolean(data.officialUrl);
        if (navOfficial) {
          navOfficial.hidden = !hasOfficial;
          if (hasOfficial) navOfficial.href = data.officialUrl;
        }
        if (navSep) navSep.hidden = !hasOfficial;
      } else if (navOfficial && navSep) {
        /* 提示行隐藏时复位链接状态，避免残留上一张卡的内容 */
        navOfficial.hidden = true;
        navSep.hidden = true;
      }
    } /* m10-nav-fallback */

    updateFollowButton();

    if (!dialog.open) {
      dialog.showModal();
      syncModalState();
    }
  }

  /* —— 顶部情报滚动条 —— */

  const intelBar = $("#intelBar");
  const intelBarClock = $("#intelBarClock");
  const intelBarGroupA = $("#intelBarGroupA");
  const intelBarGroupB = $("#intelBarGroupB");
  const intelBarToggle = $("#intelBarToggle");
  const HOT_INTEL_LIST = Array.isArray(window.HOT_INTEL) ? window.HOT_INTEL : [];

  function buildHotItem(item, forClone) {
    const comp = getCompetitionByNo(item.no);
    const name = item.label || (comp ? comp.name : "赛事");
    const parsed = item.deadline ? new Date(item.deadline) : null;
    const validTarget = parsed && !Number.isNaN(parsed.getTime()) ? parsed : null;
    const verb = item.verb || "距截止";

    const button = document.createElement("button");
    button.type = "button";
    button.className = "intel-bar__item";
    if (forClone) button.tabIndex = -1;

    const phase = document.createElement("span");
    phase.className = "intel-bar__phase";
    phase.textContent = item.phase || "情报";

    const label = document.createElement("span");
    label.className = "intel-bar__name";
    label.textContent = name;

    button.append(phase, label);

    if (validTarget) {
      const count = document.createElement("span");
      count.className = "intel-bar__count";
      count.dataset.countdownTarget = item.deadline;
      count.dataset.countdownStyle = "short";
      count.dataset.countdownVerb = verb;
      count.textContent = formatCountdownShort(validTarget, Date.now(), verb);
      button.append(count);
    }

    button.addEventListener("click", () => {
      const deadlineLabel = item.deadlineLabel || "截止";
      openIntelData({
        no: item.no ?? null,
        intelId: `hot-${item.no ?? "info"}`,
        title: comp ? comp.name : name,
        status: item.phase || "情报",
        desc: [
          item.note || "关注后，赛事更新会出现在消息中心。",
          comp ? `主办单位：${comp.organizer}。` : "",
          "竞赛目录来源：湖北大学本科生赛道（组别）学科竞赛目录。",
        ]
          .filter(Boolean)
          .join(" "),
        date: validTarget ? `${formatDeadlineDate(validTarget)} ${deadlineLabel}（示例时间）` : "以官方通知为准",
        form: item.form || "以竞赛通知为准",
        grade: item.grade || "以竞赛通知为准",
        level: comp ? comp.level : "—",
        organizer: comp ? comp.organizer : "—",
        school: comp ? comp.school : "—",
        deadline: item.deadline,
        deadlineVerb: verb === "距截止" ? "距报名截止" : verb,
      });
    });

    return button;
  }

  function renderIntelBar() {
    if (!intelBarGroupA || !intelBarGroupB) return;
    intelBarGroupA.replaceChildren();
    intelBarGroupB.replaceChildren();
    HOT_INTEL_LIST.forEach((item) => {
      intelBarGroupA.append(buildHotItem(item, false));
      intelBarGroupB.append(buildHotItem(item, true));
    });
  }

  /* —— 官方情报自动合并：读取 tools/update-intel.mjs 生成的 data/intel-auto.js —— */
  const officialNotices = $("#officialNotices");
  const officialNoticeList = $("#officialNoticeList");
  const intelSyncBadge = $("#intelSyncBadge");
  const intelSyncTime = $("#intelSyncTime");

  function applyAutoIntel() {
    const auto = window.INTEL_AUTO;
    /* m10-nav-fallback：官方通知为空但官网赛程/导航可用时也要走合并，二者全空才早退 */
    const hasNoticeItems = Array.isArray(auto && auto.items) && auto.items.length > 0;
    const hasOfficialData = Array.isArray(auto && auto.official) && auto.official.length > 0;
    if (!auto || (!hasNoticeItems && !hasOfficialData)) return;

    let touched = false;
    auto.items.forEach((item) => {
      if (!item || !item.no || !item.deadline) return;
      const ts = new Date(item.deadline).getTime();
      if (Number.isNaN(ts) || ts <= Date.now()) return;
      const label = item.label || (item.title || "").slice(0, 12);
      const note = `官方通知：${item.title}`;
      const existing = HOT_INTEL_LIST.find((hot) => hot.no === item.no);
      if (existing) {
        existing.deadline = item.deadline;
        existing.phase = "报名中";
        existing.label = label;
        existing.note = note;
      } else {
        HOT_INTEL_LIST.push({
          no: item.no,
          phase: "报名中",
          deadline: item.deadline,
          label,
          note,
        });
      }
      touched = true;
    });

    /* —— 竞赛官网信息：赛程与官网链接（data/intel-auto.js 的 official 数组） —— */
    const OFFICIALS = Array.isArray(auto.official) ? auto.official : [];
    /* 内置官网导航兜底：抓不到或信息缺失时也有官方入口（仅收录实测可达的官方站点） */
    const CURATED_OFFICIALS = {
      9: "https://icpc.global/",
      12: "https://dasai.lanqiao.cn/",
      14: "https://jsjds.blcu.edu.cn/",
      41: "https://comap.org/contests/mcm-icm",
      42: "https://www.mcm.edu.cn/",
      44: "https://ucc.fltrp.com/",
      74: "https://www.jienengjianpai.cn/",
      105: "https://www.cms.org.cn/"
    };
    const officialUrlFor = (no) => {
      const hit = OFFICIALS.find((entry) => entry && entry.no === no);
      if (hit && hit.url) return hit.url;
      /* 官网抓取缺失 → 回退内置导航表 */
      return CURATED_OFFICIALS[no] || null;
    };

    /* —— 首页「赛事档案」卡片：官方通知自动补充与更新 ——
       官方通知命中目录编号 → 已精选的就地更新状态与截止时间；未精选的追加「官方同步」卡（上限4张） */
    const FEATURED = Array.isArray(window.FEATURED_INTEL) ? window.FEATURED_INTEL : null;
    if (FEATURED) {
      const AUTO_CARD_MAX = 4;
      auto.items.forEach((item) => {
        if (!item || !item.no || !item.deadline) return;
        const ts = new Date(item.deadline).getTime();
        if (Number.isNaN(ts) || ts <= Date.now()) return;
        const dateObj = new Date(item.deadline);
        const dateText = pad2(dateObj.getMonth() + 1) + "." + pad2(dateObj.getDate()) + " 截止";
        const note = "湖北大学本科生院：" + item.title;
        const existing = FEATURED.find((card) => card.no === item.no);
        if (existing) {
          existing.status = "报名中";
          existing.tag = "官方同步";
          existing.deadline = item.deadline;
          existing.dateText = dateText;
          existing.url = item.url;
          touched = true;
        } else if (
          FEATURED.filter((card) => card.auto).length < AUTO_CARD_MAX &&
          !FEATURED.some((card) => card.intelId === "auto-" + item.no)
        ) {
          FEATURED.push({
            intelId: "auto-" + item.no,
            no: item.no,
            auto: true,
            status: "报名中",
            tag: "官方同步",
            deadline: item.deadline,
            dateText,
            form: "详见官方通知",
            formShort: "见官方通知",
            grade: "以官方通知为准",
            desc: note,
            url: item.url,
            officialUrl: officialUrlFor(item.no),
          });
          touched = true;
        }
      });
    }

    /* —— 官网赛程合并进精选档案卡：未来报名截止 → 完整更新；未来赛程 → 只更新时间显示 —— */
    OFFICIALS.forEach((official) => {
      if (!official || !official.no) return;
      const card = FEATURED ? FEATURED.find((entry) => entry.no === official.no) : null;
      if (!card) return;
      if (official.url) card.officialUrl = official.url;
      const deadline = official.signupDeadline ? new Date(official.signupDeadline) : null;
      if (deadline && !Number.isNaN(deadline.getTime()) && deadline.getTime() > Date.now()) {
        card.status = "报名中";
        card.tag = "官方同步";
        card.deadline = official.signupDeadline;
        card.dateText = pad2(deadline.getMonth() + 1) + "." + pad2(deadline.getDate()) + " 截止";
        touched = true;
      } else if (official.contestDisplay && official.contestFuture) {
        card.dateText = official.contestDisplay;
        touched = true;
      }
    });
    /* m10-nav-fallback：官网抓取缺失的精选卡 → 内置导航表兜底，保证档案弹窗始终有官方入口 */
    if (FEATURED) {
      Object.keys(CURATED_OFFICIALS).forEach((key) => {
        const card = FEATURED.find((entry) => entry.no === Number(key));
        if (card && !card.officialUrl) card.officialUrl = CURATED_OFFICIALS[key];
      });
    }

    if (officialNoticeList) {
      officialNoticeList.replaceChildren();
      auto.items.slice(0, 6).forEach((item) => {
        if (!item) return;
        const row = document.createElement("a");
        row.className = "official-notice";
        row.href = item.url || "#";
        row.target = "_blank";
        row.rel = "noopener";
        const title = document.createElement("span");
        title.className = "official-notice__title";
        title.textContent = item.title || "未命名通知";
        const date = document.createElement("time");
        date.className = "official-notice__date";
        date.textContent = item.publishDate || "";
        row.append(title, date);
        officialNoticeList.append(row);
      });
      if (officialNotices) officialNotices.hidden = false;
    }

    if (intelSyncBadge && auto.fetchedAt) {
      const d = new Date(auto.fetchedAt);
      if (!Number.isNaN(d.getTime()) && intelSyncTime) {
        intelSyncTime.textContent = `${pad2(d.getMonth() + 1)}-${pad2(d.getDate())} ${pad2(d.getHours())}:${pad2(d.getMinutes())}`;
      }
      intelSyncBadge.hidden = false;
    }

    if (touched) {
      renderIntelBar();
      tickCountdowns();
    }
  }

  renderIntelBar();
  applyAutoIntel();

  intelBarToggle?.addEventListener("click", () => {
    if (!intelBar) return;
    const paused = intelBar.classList.toggle("is-paused");
    intelBarToggle.setAttribute("aria-pressed", String(paused));
    intelBarToggle.setAttribute("aria-label", paused ? "继续情报滚动" : "暂停情报滚动");
  });

  /* —— 全局倒计时：情报条时钟 / 卡片倒计时 / 弹窗倒计时统一驱动 —— */

  function updateBarClock(now) {
    if (!intelBarClock) return;
    const targets = HOT_INTEL_LIST
      .map((item) => (item.deadline ? new Date(item.deadline) : null))
      .filter((target) => target && !Number.isNaN(target.getTime()) && target.getTime() > now)
      .sort((a, b) => a.getTime() - b.getTime());

    if (!targets.length) {
      intelBarClock.textContent = "新赛季筹备中";
      return;
    }

    const { days, hours, minutes, seconds } = countdownParts(targets[0], now);
    intelBarClock.textContent = `距最近节点 ${days}天 ${pad2(hours)}:${pad2(minutes)}:${pad2(seconds)}`;
  }

  function tickCountdowns() {
    const now = Date.now();
    $$("[data-countdown-target]").forEach((element) => {
      const target = new Date(element.dataset.countdownTarget);
      if (Number.isNaN(target.getTime())) return;

      const style = element.dataset.countdownStyle;
      const verb = element.dataset.countdownVerb || (style === "long" ? "距报名截止" : "距截止");
      element.textContent =
        style === "long" ? formatCountdownLong(target, now, verb) : formatCountdownShort(target, now, verb);

      const remaining = target.getTime() - now;
      const urgent = remaining > 0 && remaining <= 3 * DAY_MS;
      element.closest(".intel-bar__item")?.classList.toggle("is-urgent", urgent);
      element.closest(".intel-countdown")?.classList.toggle("is-urgent", urgent);
      element.closest(".follow-row")?.classList.toggle("is-urgent", urgent);
    });
    updateBarClock(now);
  }

  tickCountdowns();
  window.setInterval(tickCountdowns, 1000);

  /* =========================================================
     模块2：AI 时间轴与情报解析（本地规则引擎，无需联网）
     - 年级 + 目标 → 分年级备赛路线图（依据保研竞赛政策汇编）
     - 粘贴乱码群通知 → 提取结构化赛事信息，可一键加入情报条
     ========================================================= */

  const timelineDialog = $("#timelineDialog");
  const timelineBtn = $("#timelineBtn");
  const roadmapList = $("#roadmap");
  const recBlock = $("#recBlock");
  const recChips = $("#recChips");
  const timelineLead = $("#timelineDialogLead");
  const parseInput = $("#parseInput");
  const parseBtn = $("#parseBtn");
  const parseExampleBtn = $("#parseExampleBtn");
  const parseClearBtn = $("#parseClearBtn");
  const parseResults = $("#parseResults");
  const parseEmpty = $("#parseEmpty");

  /* —— 年级解析：把自由文本归一到大一~大四 / 研究生 —— */

  function parseGradeInfo(text) {
    const value = String(text || "").trim();
    if (/研|硕|博/.test(value)) return { index: 5, label: "研究生" };
    const cn = value.match(/大([一二三四])/);
    if (cn) return { index: "一二三四".indexOf(cn[1]) + 1, label: "大" + cn[1] };
    const num = value.match(/(?:^|\D)([1-4])(?:\s*年级|\s*级|$)/);
    if (num) return { index: Number(num[1]), label: "大" + "一二三四"[Number(num[1]) - 1] };
    return { index: 1, label: "大一", defaulted: true };
  }

  /* —— 分年级任务清单（依据：保研竞赛政策信息汇编 6.3） —— */

  const STAGE_LIBRARY = {
    1: {
      period: "大一",
      title: "把绩点地基打牢",
      tasks: [
        "先把必修课、数学、英语学好——前 50% 的推免资格线从大一开始累积。",
        "参加 1—2 项校赛 / 院赛，感受比赛流程，不急着「拿大奖」。",
        "了解本学院推免方案，弄清竞赛在素质成绩中的位置与上限。",
      ],
      tags: ["绩点", "校赛", "读政策"],
    },
    2: {
      period: "大二",
      title: "进团队、拿第一个省级奖",
      tasks: [
        "组队参加 A1 / A2 类赛事，争取核心角色；保留分工记录、日志与指导老师证明。",
        "申报大学生创新创业训练计划，争取国家级 / 省级立项。",
        "开始接触专业相关竞赛（数模、统计、密码、师范技能、ACM 等）。",
      ],
      tags: ["组队", "大创", "首奖"],
    },
    3: {
      period: "大三",
      title: "冲刺高质量成果",
      tasks: [
        "上学期：主攻 1 项 A1 团队赛 + 1 项专业竞赛，同步准备论文 / 专利。",
        "下学期：稳住 GPA，确保专业排名前 50%；完成大创结题，确定 2 项代表成果。",
        "暑假：按本学院细则算分、核对竞赛类别；整理证书、官方通知与贡献证明，准备答辩。",
      ],
      tags: ["A1 主攻", "结题", "算分核对"],
    },
    4: {
      period: "大四上",
      title: "提交与复试",
      tasks: [
        "9 月初按学院通知提交推免材料，不要卡截止（多数学院 9 月 5 日截止，逾期不补）。",
        "关注学院公示与递补名单；准备接收单位复试（专业课、英语、科研经历）。",
        "若同时准备出国 / 就业，先看清《承诺书》条款，避免违约。",
      ],
      tags: ["交材料", "公示", "复试"],
    },
  };

  const GRAD_STAGES = [
    {
      period: "研究生 · 本学期",
      title: "以赛促研",
      tasks: [
        "优先选择与本方向相关的 A2 / B 类赛事，把课题成果转化为参赛作品。",
        "关注研究生可报名的专项赛与校企命题赛道。",
        "和导师确认成果署名与时间投入，避免与科研进度冲突。",
      ],
      tags: ["专业赛", "成果转化"],
    },
    {
      period: "研究生 · 下一学期",
      title: "冲刺与沉淀",
      tasks: [
        "总结 1—2 项代表成果，整理证书与证明材料。",
        "把参赛经历沉淀进简历与学术履历。",
      ],
      tags: ["成果", "履历"],
    },
  ];

  function buildStages(gradeInfo) {
    if (gradeInfo.index === 5) {
      return GRAD_STAGES.map((stage) => ({ ...stage, now: false }));
    }
    const stages = [];
    for (let i = gradeInfo.index; i <= 4; i += 1) {
      stages.push({ ...STAGE_LIBRARY[i], now: i === gradeInfo.index });
    }
    return stages;
  }

  /* —— 目标 → 竞赛目录推荐 —— */

  const TARGET_CATEGORIES = [
    { keys: ["数学建模", "数模", "建模"], pattern: /数学建模|统计建模|华中杯/ },
    { keys: ["编程", "程序", "代码", "算法", "刷题", "acm", "icpc", "蓝桥", "软件"], pattern: /程序设计|蓝桥|软件|计算机|大数据|天梯|系统能力/ },
    { keys: ["英语", "演讲", "翻译", "外语", "口语"], pattern: /英语|演讲|翻译|外语|跨文化/ },
    { keys: ["数学", "统计", "数据分析"], pattern: /数学|统计|市场调查/ },
    { keys: ["设计", "艺术", "美术", "创意"], pattern: /设计|艺术|美术|数字媒体|广告/ },
    { keys: ["机器人", "智能", "人工智能", "自动化"], pattern: /机器人|人工智能|智能|自动化/ },
    { keys: ["创业", "创新", "互联网", "商业", "金融"], pattern: /创新|创业|商业|电子商务|金融|市场/ },
    { keys: ["电子", "嵌入", "集成电路", "通信", "硬件"], pattern: /电子|嵌入|集成电路|通信|光电|物联网/ },
    { keys: ["化学", "化工", "材料", "环境"], pattern: /化学|化工|材料|金相|环境/ },
    { keys: ["师范", "教师", "教学", "授课"], pattern: /师范|教学技能|教育|心理/ },
    { keys: ["安全", "密码", "网络", "黑客"], pattern: /安全|密码|网络/ },
    { keys: ["物理", "力学", "结构"], pattern: /物理|力学|结构|量子/ },
    { keys: ["生命", "生物", "医学"], pattern: /生命|生物|医学|遗传/ },
  ];

  function recommendCompetitions(target, limit = 5) {
    const text = String(target || "").trim();
    if (!text) return [];

    const lower = text.toLowerCase();

    /* 直接名字命中优先（如目标「数学建模」→ 数模/美赛/华中杯排前），再补同类目推荐 */
    const direct = new Map();
    const tokens = text.split(/[\s,，、/／·;；]+/).filter((token) => token.length >= 2);
    COMPETITIONS.forEach((comp) => {
      if (tokens.some((token) => comp.name.includes(token))) direct.set(comp.no, comp);
    });

    const categoryHits = new Map();
    TARGET_CATEGORIES.forEach((category) => {
      if (!category.keys.some((key) => lower.includes(key))) return;
      COMPETITIONS.forEach((comp) => {
        if (!direct.has(comp.no) && !categoryHits.has(comp.no) && category.pattern.test(comp.name)) {
          categoryHits.set(comp.no, comp);
        }
      });
    });

    const byRank = (a, b) => (a.level === b.level ? a.no - b.no : a.level < b.level ? -1 : 1);
    return Array.from(direct.values())
      .sort(byRank)
      .concat(Array.from(categoryHits.values()).sort(byRank))
      .slice(0, limit);
  }

  /* —— 时间轴渲染 —— */

  function renderRoadmap(stages) {
    if (!roadmapList) return;
    roadmapList.replaceChildren();

    stages.forEach((stage, stageIndex) => {
      const li = document.createElement("li");
      li.className = "roadmap-stage" + (stage.now ? " is-now" : "");
      li.style.setProperty("--i", String(stageIndex));
      li.dataset.stageIndex = String(stageIndex);

      const marker = document.createElement("div");
      marker.className = "stage-marker";
      const dot = document.createElement("span");
      dot.textContent = String(stageIndex + 1);
      marker.append(dot);

      const card = document.createElement("div");
      card.className = "stage-card";

      const head = document.createElement("div");
      head.className = "stage-head";
      const period = document.createElement("span");
      period.className = "stage-period";
      period.textContent = stage.now ? `现在 · ${stage.period}` : stage.period;
      const tag = document.createElement("span");
      tag.className = "stage-tag";
      tag.textContent = stage.now ? "进行中" : "待启程";
      head.append(period, tag);

      const title = document.createElement("h3");
      title.textContent = stage.title;

      const tasks = document.createElement("ul");
      tasks.className = "stage-tasks";
      stage.tasks.forEach((task) => {
        const item = document.createElement("li");
        item.className = "stage-task";
        item.tabIndex = 0;
        item.setAttribute("role", "checkbox");
        item.setAttribute("aria-checked", "false");
        item.dataset.taskKey = `${stage.title}|${String(task).slice(0, 20)}`;
        item.textContent = task;
        tasks.append(item);
      });

      card.append(head, title, tasks);

      if (Array.isArray(stage.tags) && stage.tags.length) {
        const tags = document.createElement("div");
        tags.className = "stage-tags";
        stage.tags.forEach((name) => {
          const chip = document.createElement("span");
          chip.textContent = "#" + name;
          tags.append(chip);
        });
        card.append(tags);
      }

      li.append(marker, card);
      roadmapList.append(li);
    });
  }


  /* —— 步骤导航 + 横向胶片流（时间轴 2.0） —— */

  const timelineStepper = $("#timelineStepper");

  function stageShortLabel(stage) {
    return String(stage.period || "").split(" · ").pop().trim() || "阶段";
  }

  function markActiveStage(index) {
    if (!timelineStepper) return;
    $$(".stepper-node", timelineStepper).forEach((node) => {
      node.classList.toggle("is-active", Number(node.dataset.gotoStage) === index);
    });
  }

  function scrollToStage(index, smooth = true) {
    if (!roadmapList) return;
    const stage = roadmapList.querySelector('[data-stage-index="' + index + '"]');
    if (!stage) return;
    const max = Math.max(0, roadmapList.scrollWidth - roadmapList.clientWidth);
    const left = Math.max(
      0,
      Math.min(max, stage.offsetLeft - (roadmapList.clientWidth - stage.offsetWidth) / 2),
    );
    try {
      roadmapList.scrollTo({
        left,
        behavior: smooth && !reduceMotion.matches ? "smooth" : "auto",
      });
    } catch {
      roadmapList.scrollLeft = left;
    }
    markActiveStage(index);
  }

  function renderTimelineStepper(stages) {
    if (!timelineStepper) return;
    timelineStepper.replaceChildren();
    stages.forEach((stage, index) => {
      const node = document.createElement("button");
      node.type = "button";
      node.className =
        "stepper-node" + (stage.now ? " is-now" : "") + (index === 0 ? " is-active" : "");
      node.dataset.gotoStage = String(index);
      node.setAttribute("aria-label", "跳到第 " + (index + 1) + " 站：" + stageShortLabel(stage));

      const dot = document.createElement("span");
      dot.className = "stepper-dot";
      const label = document.createElement("span");
      label.className = "stepper-label";
      label.textContent = stageShortLabel(stage);
      node.append(dot, label);

      if (stage.now) {
        const badge = document.createElement("span");
        badge.className = "stepper-badge";
        badge.textContent = "你在这里";
        node.append(badge);
      }

      node.addEventListener("click", () => scrollToStage(index));
      timelineStepper.append(node);
    });
    timelineStepper.hidden = stages.length === 0;
  }

  function syncActiveFromScroll() {
    if (!roadmapList || !roadmapList.firstElementChild) return;
    const center = roadmapList.scrollLeft + roadmapList.clientWidth / 2;
    let bestIndex = 0;
    let bestDistance = Number.POSITIVE_INFINITY;
    $$("[data-stage-index]", roadmapList).forEach((stage) => {
      const distance = Math.abs(stage.offsetLeft + stage.offsetWidth / 2 - center);
      if (distance < bestDistance) {
        bestDistance = distance;
        bestIndex = Number(stage.dataset.stageIndex);
      }
    });
    markActiveStage(bestIndex);
  }

  if (roadmapList) {
    roadmapList.tabIndex = 0;

    /* 滚轮 → 横滑：带惯性，滚到头把滚动还给弹窗/页面 */
    let roadWheelTarget = 0;
    let roadWheelRaf = 0;
    let roadWheelIdle = 0;

    const roadMaxScroll = () =>
      Math.max(0, roadmapList.scrollWidth - roadmapList.clientWidth);

    const settleRoadWheel = () => {
      roadmapList.classList.remove("is-wheeling");
    };

    const glideRoadWheel = () => {
      roadWheelRaf = 0;
      const distance = roadWheelTarget - roadmapList.scrollLeft;
      if (Math.abs(distance) < 0.6) {
        roadmapList.scrollLeft = roadWheelTarget;
        window.clearTimeout(roadWheelIdle);
        roadWheelIdle = window.setTimeout(settleRoadWheel, 120);
        return;
      }
      roadmapList.scrollLeft += distance * 0.22;
      roadWheelRaf = window.requestAnimationFrame(glideRoadWheel);
    };

    roadmapList.addEventListener(
      "wheel",
      (event) => {
        if (event.ctrlKey || event.metaKey) return;
        const max = roadMaxScroll();
        if (max <= 2) return;
        const delta =
          Math.abs(event.deltaY) >= Math.abs(event.deltaX)
            ? event.deltaY
            : event.deltaX;
        if (!delta) return;
        const atStart = roadmapList.scrollLeft <= 0 && delta < 0;
        const atEnd = roadmapList.scrollLeft >= max - 1 && delta > 0;
        if (atStart || atEnd) return;

        event.preventDefault();
        roadmapList.classList.add("is-wheeling");
        const base = roadWheelRaf ? roadWheelTarget : roadmapList.scrollLeft;
        const amp = event.deltaMode === 1 ? 26 : 1.15;
        roadWheelTarget = Math.min(max, Math.max(0, base + delta * amp));
        window.cancelAnimationFrame(roadWheelRaf);
        roadWheelRaf = window.requestAnimationFrame(glideRoadWheel);
        window.clearTimeout(roadWheelIdle);
        roadWheelIdle = window.setTimeout(settleRoadWheel, 180);
      },
      { passive: false },
    );

    /* 鼠标拖动横滑（触摸交给原生滚动） */
    let roadDragX = null;
    let roadDragScroll = 0;
    let roadDragMoved = false;

    roadmapList.addEventListener("pointerdown", (event) => {
      if (event.pointerType === "mouse" && event.button !== 0) return;
      roadDragX = event.clientX;
      roadDragScroll = roadmapList.scrollLeft;
      roadDragMoved = false;
    });

    roadmapList.addEventListener("pointermove", (event) => {
      if (roadDragX === null) return;
      const distance = event.clientX - roadDragX;
      if (!roadDragMoved && Math.abs(distance) < 6) return;
      roadDragMoved = true;
      roadmapList.classList.add("is-dragging");
      roadmapList.scrollLeft = roadDragScroll - distance;
    });

    const endRoadDrag = () => {
      roadDragX = null;
      roadmapList.classList.remove("is-dragging");
      window.setTimeout(() => {
        roadDragMoved = false;
      }, 0);
    };

    roadmapList.addEventListener("pointerup", endRoadDrag);
    roadmapList.addEventListener("pointercancel", endRoadDrag);
    roadmapList.addEventListener("pointerleave", endRoadDrag);

    /* 拖完的那次 click 吞掉，避免误触发任务打卡 */
    roadmapList.addEventListener(
      "click",
      (event) => {
        if (roadDragMoved) {
          event.stopPropagation();
          event.preventDefault();
        }
      },
      true,
    );

    /* ←/→ 在阶段之间跳转 */
    roadmapList.addEventListener("keydown", (event) => {
      if (event.key !== "ArrowRight" && event.key !== "ArrowLeft") return;
      const nodes = timelineStepper ? $$(".stepper-node", timelineStepper) : [];
      if (!nodes.length) return;
      event.preventDefault();
      const current = nodes.findIndex((node) => node.classList.contains("is-active"));
      const step = event.key === "ArrowRight" ? 1 : -1;
      scrollToStage(
        Math.max(0, Math.min(nodes.length - 1, (current < 0 ? 0 : current) + step)),
      );
    });

    /* 滚动时步骤条跟着亮 */
    let roadSyncRaf = 0;
    roadmapList.addEventListener(
      "scroll",
      () => {
        if (roadSyncRaf) return;
        roadSyncRaf = window.requestAnimationFrame(() => {
          roadSyncRaf = 0;
          syncActiveFromScroll();
        });
      },
      { passive: true },
    );
  }

  function renderRecommendations(comps) {
    if (!recBlock || !recChips) return;
    if (!comps.length) {
      recBlock.hidden = true;
      return;
    }

    recChips.replaceChildren();
    comps.forEach((comp) => {
      const chip = document.createElement("button");
      chip.type = "button";
      chip.className = "rec-chip";

      const level = document.createElement("span");
      level.className = `rec-level rec-level--${String(comp.level).toLowerCase()}`;
      level.textContent = comp.level;

      const name = document.createElement("span");
      name.className = "rec-name";
      name.textContent = comp.name;

      const school = document.createElement("span");
      school.className = "rec-school";
      school.textContent = String(comp.school).split("、")[0].slice(0, 12);

      chip.append(level, name, school);
      chip.addEventListener("click", () => {
        openIntelData({
          no: comp.no,
          intelId: `comp-${comp.no}`,
          title: comp.name,
          status: "目录内赛事",
          desc: `按你的目标从学校竞赛目录匹配。主办单位：${comp.organizer}。`,
          date: "以官方通知为准",
          form: "以竞赛通知为准",
          grade: "以竞赛通知为准",
          level: comp.level,
          organizer: comp.organizer,
          school: comp.school,
        });
      });
      recChips.append(chip);
    });

    recBlock.hidden = false;
  }

  function openTimelineDialog() {
    if (!timelineDialog) return;

    const gradeText = gradeInput ? gradeInput.value.trim() : "";
    const targetText = targetInput ? targetInput.value.trim() : "";
    const gradeInfo = parseGradeInfo(gradeText);
    const comps = recommendCompetitions(targetText, 5);

    const leadParts = [];
    leadParts.push(gradeText ? `年级「${gradeText}」` : "未填年级（默认按大一演示）");
    if (targetText) leadParts.push(`目标「${targetText}」`);
    leadParts.push("由本地规则引擎生成，示例内容以学院文件为准。");
    if (timelineLead) timelineLead.textContent = leadParts.join(" · ");

    const stages = buildStages(gradeInfo);
    if (comps.length && stages.length) {
      const focus = comps.slice(0, 2).map((comp) => String(comp.name).split("（")[0]).join("、");
      stages[0] = {
        ...stages[0],
        tasks: [`结合你的目标，优先关注：${focus}（${comps[0].level} 等，已按竞赛目录匹配）。`].concat(stages[0].tasks),
      };
    }

    renderRoadmap(stages);
    syncTimelineTasks();
    renderRecommendations(comps);
    renderTimelineStepper(stages);

    if (!timelineDialog.open) {
      timelineDialog.showModal();
    }

    /* 打开后把当前阶段平滑滑到中间（相机带你到「你在这里」） */
    const nowStageIndex = stages.findIndex((stage) => stage.now);
    window.requestAnimationFrame(() => {
      scrollToStage(nowStageIndex >= 0 ? nowStageIndex : 0);
    });
  }

  timelineBtn?.addEventListener("click", openTimelineDialog);
  /* —— 时间轴打卡：localStorage 记状态，进度条实时刷新 —— */

  const TASK_STORE_KEY = "dsh:timeline:tasks:v1";
  const timelineProgress = $("#timelineProgress");
  const timelineProgressFill = $("#timelineProgressFill");
  const timelineProgressCount = $("#timelineProgressCount");
  const timelineProgressBar = $(".timeline-progress__bar", timelineDialog || document);

  function readTaskStore() {
    try {
      const parsed = JSON.parse(window.localStorage.getItem(TASK_STORE_KEY) || "{}");
      return parsed && typeof parsed === "object" ? parsed : {};
    } catch {
      return {};
    }
  }

  function writeTaskStore(store) {
    try {
      window.localStorage.setItem(TASK_STORE_KEY, JSON.stringify(store));
    } catch {
      /* 隐私模式或存储被禁用时静默降级 */
    }
  }

  function refreshTimelineProgress() {
    if (!roadmapList) return;
    const tasks = $$(".stage-tasks li", roadmapList);
    const total = tasks.length;
    const done = tasks.filter((task) => task.classList.contains("is-done")).length;

    if (timelineProgress) timelineProgress.hidden = total === 0;
    if (timelineProgressCount) {
      timelineProgressCount.textContent = `${done} / ${total}`;
    }
    if (timelineProgressFill) {
      timelineProgressFill.style.width = total ? `${(done / total) * 100}%` : "0%";
    }
    if (timelineProgressBar) {
      timelineProgressBar.setAttribute("aria-valuemax", String(total));
      timelineProgressBar.setAttribute("aria-valuenow", String(done));
    }
  }

  function syncTimelineTasks() {
    if (!roadmapList) return;
    const store = readTaskStore();
    $$(".stage-tasks li", roadmapList).forEach((task) => {
      const done = Boolean(store[task.dataset.taskKey]);
      task.classList.toggle("is-done", done);
      task.setAttribute("aria-checked", done ? "true" : "false");
    });
    refreshTimelineProgress();
  }

  function toggleTimelineTask(task) {
    if (!task || !task.dataset.taskKey) return;
    const store = readTaskStore();
    const next = !store[task.dataset.taskKey];
    if (next) store[task.dataset.taskKey] = 1;
    else delete store[task.dataset.taskKey];
    writeTaskStore(store);
    task.classList.toggle("is-done", next);
    task.setAttribute("aria-checked", next ? "true" : "false");
    refreshTimelineProgress();
  }

  roadmapList?.addEventListener("click", (event) => {
    const task = event.target.closest(".stage-tasks li");
    if (task) toggleTimelineTask(task);
  });

  roadmapList?.addEventListener("keydown", (event) => {
    if (event.key !== "Enter" && event.key !== " ") return;
    const task = event.target.closest(".stage-tasks li");
    if (!task) return;
    event.preventDefault();
    toggleTimelineTask(task);
  });

  /* —— 乱码群通知解析 —— */

  const PARSE_EXAMPLE = [
    "【重要通知】📢 第十四届“华中杯”大学生数学建模挑战赛校内选拔开始啦！！",
    "各位同学注意⚠️ 报名截止 11月3日18:00，三人组队，逾期不再受理！",
    "比赛时间：11月26日—29日（72小时），有意向的加QQ群：318204652，或联系学习委员📝",
    "另外提醒：蓝桥杯报名也快截止了，12月15日截止，没报的同学抓紧！线上报名，个人或团队都可以😄",
  ].join("\n");

  /* 竞赛别名表：no 与 data/competitions.js 目录逐一核对过 */
  const COMPETITION_ALIASES = [
    { no: 130, keys: ["华中杯", "数学建模挑战赛"] },
    { no: 42, keys: ["全国大学生数学建模竞赛", "数学建模竞赛", "数模"] },
    { no: 41, keys: ["美国国际大学生数学建模", "美赛", "MCM", "ICM"] },
    { no: 12, keys: ["蓝桥"] },
    { no: 9, keys: ["ICPC", "ACM", "程序设计竞赛"] },
    { no: 10, keys: ["百度之星"] },
    { no: 11, keys: ["中国软件杯", "软件杯"] },
    { no: 14, keys: ["计算机设计大赛", "计算机设计竞赛"] },
    { no: 15, keys: ["系统能力大赛"] },
    { no: 44, keys: ["外研社", "国才杯", "外语能力大赛"] },
    { no: 45, keys: ["外教社", "跨文化能力大赛"] },
    { no: 46, keys: ["21世纪杯", "英语演讲"] },
    { no: 105, keys: ["全国大学生数学竞赛", "数学竞赛"] },
    { no: 40, keys: ["市场调查", "市调"] },
    { no: 106, keys: ["全国大学生英语竞赛", "英语竞赛"] },
    { no: 107, keys: ["CATTI"] },
    { no: 24, keys: ["电子设计竞赛"] },
    { no: 65, keys: ["Robomaster", "RoboMaster", "全国大学生机器人大赛"] },
    { no: 73, keys: ["RoboCup", "中国机器人大赛"] },
    { no: 66, keys: ["工程实践与创新能力大赛", "工程训练综合能力"] },
    { no: 39, keys: ["教学技能竞赛", "师范专业大学生教学技能"] },
    { no: 103, keys: ["田家炳杯"] },
    { no: 37, keys: ["生命科学竞赛"] },
    { no: 74, keys: ["节能减排"] },
    { no: 53, keys: ["广告艺术大赛", "大广赛"] },
    { no: 29, keys: ["电子商务"] },
    { no: 20, keys: ["睿抗", "RAICOM"] },
    { no: 21, keys: ["大唐杯"] },
    { no: 68, keys: ["机械创新设计"] },
    { no: 72, keys: ["智能汽车"] },
    { no: 34, keys: ["企业竞争模拟"] },
    { no: 33, keys: ["工行杯"] },
    { no: 23, keys: ["华为"] },
  ];

  function splitSegments(text) {
    return String(text || "")
      .split(/(?:另外|此外|同时|温馨提示|提醒一下|①|②|③|④|⑤)/)
      .map((part) => part.trim())
      .filter(Boolean);
  }

  /* 别名 + 全名双重匹配；按「最长别名优先、区间不重叠」去重，
     避免同一段文字里的「华中杯……数学建模挑战赛」被拆成两个赛事 */
  function findCatalogCompetitions(segment) {
    const candidates = [];

    COMPETITION_ALIASES.forEach((alias) => {
      alias.keys.forEach((key) => {
        let idx = segment.indexOf(key);
        while (idx !== -1) {
          candidates.push({ no: alias.no, key, start: idx, end: idx + key.length });
          idx = segment.indexOf(key, idx + 1);
        }
      });
    });

    COMPETITIONS.forEach((comp) => {
      if (String(comp.name).length < 6) return;
      let idx = segment.indexOf(comp.name);
      while (idx !== -1) {
        candidates.push({ no: comp.no, key: comp.name, start: idx, end: idx + comp.name.length });
        idx = segment.indexOf(comp.name, idx + 1);
      }
    });

    candidates.sort((a, b) => b.key.length - a.key.length);

    const chosen = [];
    const taken = [];
    candidates.forEach((cand) => {
      if (taken.some((range) => cand.start < range[1] && cand.end > range[0])) return;
      if (chosen.some((item) => item.no === cand.no)) return;
      chosen.push(cand);
      taken.push([cand.start, cand.end]);
    });

    return chosen.map((cand) => getCompetitionByNo(cand.no)).filter(Boolean);
  }

  function extractDateTimes(segment) {
    const now = new Date();
    const found = [];

    const patterns = [
      { re: /(\d{4})\s*[-/.年]\s*(\d{1,2})\s*[-/.月]\s*(\d{1,2})\s*[日号]?/g, withYear: true },
      { re: /(\d{1,2})\s*月\s*(\d{1,2})\s*[日号]/g, withYear: false },
      { re: /(?:^|\D)(\d{1,2})[.．](\d{1,2})(?=\D|$)/g, withYear: false, dotted: true },
    ];

    patterns.forEach(({ re, withYear, dotted }) => {
      let match;
      while ((match = re.exec(segment)) !== null) {
        const year = withYear ? Number(match[1]) : null;
        const month = withYear ? Number(match[2]) : Number(match[1]);
        const day = withYear ? Number(match[3]) : Number(match[2]);
        if (month < 1 || month > 12 || day < 1 || day > 31) continue;

        const matchEnd = match.index + match[0].length;
        const beforeAll = segment.slice(Math.max(0, match.index - 25), match.index);
        const afterAll = segment.slice(matchEnd, matchEnd + 12);
        /* 只取同一物理行内的上下文，避免上一行结尾的「逾期」等词污染下一行日期的分类 */
        const before = beforeAll.slice(beforeAll.lastIndexOf("\n") + 1);
        const after = afterAll.split("\n")[0];
        const prevLine = beforeAll.includes("\n") ? beforeAll.slice(0, beforeAll.lastIndexOf("\n")).split("\n").pop() : "";

        const timeMatch = after.match(/(\d{1,2})[::时](\d{2})/);
        const deadlineWords = /截止|之前|逾期|结束|不要错过|抓紧|报名/;
        let kind = "info";
        if (deadlineWords.test(before) || /截止/.test(after.slice(0, 4))) {
          kind = "deadline";
        } else if (/比赛|初赛|复赛|决赛|开赛|培训|讲座|分享|提交|选拔|考试/.test(before)) {
          kind = "event";
        } else if (deadlineWords.test(prevLine)) {
          kind = "deadline"; /* 关键词在紧邻上一行，如「报名截止：」换行后跟日期 */
        }

        const useHour = timeMatch ? Number(timeMatch[1]) : kind === "deadline" ? 23 : 9;
        const useMinute = timeMatch ? Number(timeMatch[2]) : kind === "deadline" ? 59 : 0;

        let finalYear = year || now.getFullYear();
        let date = new Date(finalYear, month - 1, day, useHour, useMinute);
        if (!year && date.getTime() < now.getTime() - 3 * DAY_MS) {
          finalYear += 1;
          date = new Date(finalYear, month - 1, day, useHour, useMinute);
        }

        if (dotted && kind === "info" && !/月|日|号/.test(before + after)) continue;

        found.push({
          kind,
          start: match.index,
          iso: `${date.getFullYear()}-${pad2(date.getMonth() + 1)}-${pad2(date.getDate())}T${pad2(date.getHours())}:${pad2(date.getMinutes())}:00+08:00`,
          text: `${date.getFullYear()}.${pad2(date.getMonth() + 1)}.${pad2(date.getDate())}` + (timeMatch ? ` ${pad2(date.getHours())}:${pad2(date.getMinutes())}` : ""),
        });
      }
    });

    found.sort((a, b) => a.start - b.start);

    const merged = [];
    found.forEach((item) => {
      const last = merged[merged.length - 1];
      if (last && item.start - last.start <= 8) return; /* 同一日期的两种写法，保留先出现的 */
      merged.push(item);
    });
    return merged;
  }

  function detectForm(segment) {
    const parts = [];
    const team = segment.match(/([三四五两]|3|4|5|2)\s*人\s*组队/);
    if (team) parts.push(team[0].replace(/\s+/g, ""));
    else if (/组队/.test(segment)) parts.push("组队");
    if (/个人/.test(segment) && !parts.some((part) => part.includes("组队"))) parts.push("个人");
    if (/线上/.test(segment)) parts.push("线上");
    if (/团队/.test(segment) && !parts.length) parts.push("团队");
    return parts.length ? parts.join(" · ") : "文中未提及";
  }

  function detectContact(segment) {
    const digits = segment.match(/\d{6,12}/);
    if (digits && /群|QQ|qq|企鹅/.test(segment)) return "QQ群 " + digits[0];
    const wechat = segment.match(/微信[号:：]?\s*([A-Za-z0-9_-]{4,20})/);
    if (wechat) return "微信 " + wechat[1];
    return "文中未提及";
  }

  function guessCompetitionName(segment) {
    const match = segment.match(/([\u4e00-\u9fa5A-Za-z0-9·]{2,16}(?:大赛|竞赛|挑战赛|选拔赛|系列赛))/);
    return match ? match[1] : null;
  }

  function parseNotice(text) {
    const events = [];
    splitSegments(text).forEach((segment) => {
      const comps = findCatalogCompetitions(segment);
      const dates = extractDateTimes(segment);
      const deadline = dates.find((item) => item.kind === "deadline") || null;
      const eventDate = dates.find((item) => item.kind === "event") || null;
      const form = detectForm(segment);
      const contact = detectContact(segment);

      if (!comps.length && !deadline && !eventDate) return;

      if (comps.length) {
        comps.forEach((comp) => {
          events.push({ comp, segment, deadline, eventDate, form, contact });
        });
      } else {
        events.push({ comp: null, guess: guessCompetitionName(segment), segment, deadline, eventDate, form, contact });
      }
    });
    return events;
  }

  function addToIntelBar(event) {
    if (!event.deadline) {
      showToast("未识别到报名截止时间，暂不能加入情报条");
      return;
    }

    const shortName = event.comp
      ? String(event.comp.name).split("（")[0].slice(0, 18)
      : (event.guess || "群通知赛事").slice(0, 18);
    const existing = event.comp
      ? HOT_INTEL_LIST.find((item) => Number(item.no) === Number(event.comp.no))
      : null;

    if (existing) {
      existing.deadline = event.deadline.iso;
      existing.label = shortName;
      existing.phase = "报名中";
      showToast("已更新情报条中该项赛事的倒计时");
    } else {
      HOT_INTEL_LIST.push({
        no: event.comp ? event.comp.no : null,
        phase: "报名中",
        deadline: event.deadline.iso,
        label: shortName,
        note: "来自群通知解析。",
      });
      showToast("已加入顶部情报条，倒计时开始");
    }

    renderIntelBar();
    tickCountdowns();
  }

  function renderParseResults(events) {
    if (!parseResults) return;
    parseResults.replaceChildren();

    if (!events.length) {
      parseResults.hidden = true;
      if (parseEmpty) {
        parseEmpty.hidden = false;
        parseEmpty.textContent = "没有解析出赛事信息。试试包含「XX大赛 / 报名截止 X月X日」的文本，或点击「填入示例」。";
      }
      return;
    }

    events.forEach((event) => {
      const card = document.createElement("article");
      card.className = "parsed-card";

      const head = document.createElement("header");
      head.className = "parsed-head";

      const level = document.createElement("span");
      level.className = "parsed-level" + (event.comp ? "" : " parsed-level--unknown");
      level.textContent = event.comp ? event.comp.level : "目录外";
      head.append(level);

      const name = document.createElement("h4");
      name.textContent = event.comp ? event.comp.name : (event.guess || "未识别赛事");
      head.append(name);

      if (event.comp) {
        const school = document.createElement("span");
        school.className = "parsed-school";
        school.textContent = String(event.comp.school).split("、")[0];
        head.append(school);
      }
      card.append(head);

      const grid = document.createElement("dl");
      grid.className = "parsed-grid";

      const row = (label, ...values) => {
        const wrap = document.createElement("div");
        const dt = document.createElement("dt");
        dt.textContent = label;
        const dd = document.createElement("dd");
        values.forEach((value) => {
          if (typeof value === "string") dd.append(document.createTextNode(value));
          else if (value) dd.append(value);
        });
        wrap.append(dt, dd);
        grid.append(wrap);
      };

      if (event.deadline) {
        const chip = document.createElement("span");
        chip.className = "parsed-countdown";
        chip.dataset.countdownTarget = event.deadline.iso;
        chip.dataset.countdownStyle = "short";
        chip.textContent = formatCountdownShort(new Date(event.deadline.iso), Date.now());
        row("报名截止", event.deadline.text + " ", chip);
      } else {
        row("报名截止", "文中未提及");
      }

      if (event.eventDate) row("比赛时间", event.eventDate.text);
      row("参赛形式", event.form);
      row("联系方式", event.contact);

      const excerpt = document.createElement("span");
      excerpt.className = "parsed-excerpt";
      excerpt.textContent = event.segment.length > 64 ? event.segment.slice(0, 64) + "…" : event.segment;
      row("原文摘录", excerpt);

      card.append(grid);

      const actions = document.createElement("div");
      actions.className = "parsed-actions";

      const addBtn = document.createElement("button");
      addBtn.type = "button";
      addBtn.className = "primary-button";
      addBtn.textContent = "加入情报条";
      addBtn.addEventListener("click", () => addToIntelBar(event));
      actions.append(addBtn);

      if (event.comp) {
        const archiveBtn = document.createElement("button");
        archiveBtn.type = "button";
        archiveBtn.className = "ghost-button";
        archiveBtn.textContent = "查看赛事档案";
        archiveBtn.addEventListener("click", () => {
          openIntelData({
            no: event.comp.no,
            intelId: `comp-${event.comp.no}`,
            title: event.comp.name,
            status: event.deadline ? "报名中" : "情报待确认",
            desc: `来自群通知解析。主办单位：${event.comp.organizer}。`,
            date: event.deadline ? `${event.deadline.text} 报名截止（群通知）` : "以官方通知为准",
            form: event.form,
            grade: "以竞赛通知为准",
            level: event.comp.level,
            organizer: event.comp.organizer,
            school: event.comp.school,
            deadline: event.deadline ? event.deadline.iso : "",
          });
        });
        actions.append(archiveBtn);
      }

      card.append(actions);
      parseResults.append(card);
    });

    if (parseEmpty) parseEmpty.hidden = true;
    parseResults.hidden = false;
    tickCountdowns();
  }

  parseBtn?.addEventListener("click", () => {
    if (!parseInput || !parseBtn) return;
    const text = parseInput.value.trim();
    if (!text) {
      parseInput.focus();
      showToast("先粘贴一段群通知，或点击「填入示例」");
      return;
    }

    const originalHtml = parseBtn.innerHTML;
    parseBtn.disabled = true;
    parseBtn.textContent = "AI 解析中…";
    window.setTimeout(() => {
      const events = parseNotice(text);
      renderParseResults(events);
      parseBtn.disabled = false;
      parseBtn.innerHTML = originalHtml;
      showToast(events.length ? `解析完成：识别出 ${events.length} 项赛事信息` : "没有识别到赛事信息，换个文本试试");
    }, reduceMotion.matches ? 120 : 620);
  });

  parseExampleBtn?.addEventListener("click", () => {
    if (!parseInput) return;
    parseInput.value = PARSE_EXAMPLE;
    parseInput.focus();
    showToast("已填入示例通知，点击「开始解析」");
  });

  parseClearBtn?.addEventListener("click", () => {
    if (!parseInput) return;
    parseInput.value = "";
    if (parseResults) {
      parseResults.hidden = true;
      parseResults.replaceChildren();
    }
    if (parseEmpty) {
      parseEmpty.hidden = false;
      parseEmpty.textContent = "还没有解析结果。粘贴一段群通知，或点击「填入示例」试试。";
    }
    parseInput.focus();
  });

  parseInput?.addEventListener("keydown", (event) => {
    if ((event.ctrlKey || event.metaKey) && event.key === "Enter") parseBtn?.click();
  });

  /* =========================================================
     Intel carousel
     ========================================================= */

  const intelTrack = $("#intelTrack");
  const intelPrev = $("#intelPrev");
  const intelNext = $("#intelNext");
  const intelProgress = $("#intelProgress");

  if (intelTrack) {
    let pointerDown = false;
    let startX = 0;
    let startScroll = 0;
    let dragMoved = false;

    /* 赛事卡片由数据渲染：data/competitions.js 的 FEATURED_INTEL + 竞赛目录 */
    function buildIntelCard(featured, index) {
      const comp = getCompetitionByNo(featured.no);
      const article = document.createElement("article");
      article.className = "intel-card";
      article.tabIndex = 0;
      article.setAttribute("role", "button");
      article.dataset.index = String(index + 1).padStart(2, "0");
      article.dataset.intelId = featured.intelId || `comp-${featured.no}`;
      article.dataset.title = comp ? comp.name : featured.title || "赛事名称";
      article.dataset.status = featured.status || "待更新";
      article.dataset.date = featured.dateText || "待更新";
      article.dataset.form = featured.form || "待更新";
      article.dataset.grade = featured.grade || "待更新";
      if (featured.no != null) article.dataset.no = String(featured.no);
      article.dataset.desc = featured.desc || "";
      article.dataset.level = comp ? comp.level : featured.level || "—";
      article.dataset.organizer = comp ? comp.organizer : "—";
      article.dataset.school = comp ? comp.school : "—";
      if (featured.deadline) article.dataset.deadline = featured.deadline;
      if (featured.url) article.dataset.url = featured.url;
      if (featured.officialUrl) article.dataset.officialUrl = featured.officialUrl;
      if (featured.auto) article.classList.add("intel-card--auto");

      const top = document.createElement("div");
      top.className = "intel-top";

      const tag = document.createElement("span");
      tag.className = "intel-tag";
      tag.textContent = `${article.dataset.level} · ${featured.tag || "赛事情报"}`;

      const statusKind =
        featured.status === "即将开始"
          ? "intel-status--soon"
          : featured.status === "报名中"
            ? ""
            : "intel-status--muted";
      const status = document.createElement("span");
      status.className = statusKind ? `intel-status ${statusKind}` : "intel-status";
      const dot = document.createElement("i");
      dot.setAttribute("aria-hidden", "true");
      status.append(dot, document.createTextNode(featured.status || "待更新"));

      top.append(tag, status);

      const heading = document.createElement("h3");
      heading.textContent = article.dataset.title;

      const desc = document.createElement("p");
      desc.textContent = featured.desc || "";

      const meta = document.createElement("div");
      meta.className = "intel-meta";

      const dateSpan = document.createElement("span");
      dateSpan.append(iconSvg("i-calendar"), document.createTextNode(featured.dateText || "待更新"));

      const formSpan = document.createElement("span");
      formSpan.append(iconSvg("i-users"), document.createTextNode(featured.formShort || featured.form || "待更新"));

      meta.append(dateSpan, formSpan);

      if (featured.deadline) {
        const target = new Date(featured.deadline);
        if (!Number.isNaN(target.getTime())) {
          const chip = document.createElement("span");
          chip.className = "intel-countdown";
          const chipText = document.createElement("span");
          chipText.dataset.countdownTarget = featured.deadline;
          chipText.dataset.countdownStyle = "short";
          chipText.textContent = formatCountdownShort(target);
          chip.append(iconSvg("i-clock"), chipText);
          meta.append(chip);
        }
      }

      const foot = document.createElement("div");
      foot.className = "intel-foot";
      const footLabel = document.createElement("span");
      footLabel.textContent = "查看赛事档案";
      foot.append(footLabel, iconSvg("i-arrow-up-right"));

      article.append(top, heading, desc, meta, foot);
      return article;
    }

    (Array.isArray(window.FEATURED_INTEL) ? window.FEATURED_INTEL : []).forEach((featured, index) => {
      intelTrack.append(buildIntelCard(featured, index));
    });

    // 卡片渲染完成后立即刷新一次倒计时（含紧急标记），避免等待下一个整秒 tick
    tickCountdowns();    const intelCards = $$(".intel-card", intelTrack);

    const stepSize = () => {
      const firstCard = intelCards[0];
      if (!firstCard) return 320;
      const styles = window.getComputedStyle(intelTrack);
      const gap = Number.parseFloat(styles.columnGap || styles.gap) || 0;
      return firstCard.getBoundingClientRect().width + gap;
    };

    const updateIntelUi = () => {
      const maxScroll = Math.max(0, intelTrack.scrollWidth - intelTrack.clientWidth);
      const ratio = maxScroll > 0 ? intelTrack.scrollLeft / maxScroll : 0;
      const visibleRatio =
        intelTrack.scrollWidth > 0
          ? Math.min(1, intelTrack.clientWidth / intelTrack.scrollWidth)
          : 1;
      const thumbWidth = Math.max(18, visibleRatio * 100);
      const width = thumbWidth + (100 - thumbWidth) * ratio;

      if (intelProgress) intelProgress.style.width = `${width}%`;
      if (intelPrev) intelPrev.disabled = intelTrack.scrollLeft <= 2;
      if (intelNext) intelNext.disabled = maxScroll <= 2 || intelTrack.scrollLeft >= maxScroll - 2;
    };

    intelTrack.addEventListener("scroll", updateIntelUi, { passive: true });
    window.addEventListener("resize", updateIntelUi);

    intelPrev?.addEventListener("click", () => {
      intelTrack.scrollBy({
        left: -stepSize(),
        behavior: reduceMotion.matches ? "auto" : "smooth",
      });
    });

    intelNext?.addEventListener("click", () => {
      intelTrack.scrollBy({
        left: stepSize(),
        behavior: reduceMotion.matches ? "auto" : "smooth",
      });
    });

    intelTrack.addEventListener("pointerdown", (event) => {
      if (event.pointerType !== "mouse" || event.button !== 0) return;
      pointerDown = true;
      dragMoved = false;
      startX = event.clientX;
      startScroll = intelTrack.scrollLeft;
      intelTrack.setPointerCapture(event.pointerId);
    });

    intelTrack.addEventListener("pointermove", (event) => {
      if (!pointerDown) return;
      const distance = event.clientX - startX;
      if (Math.abs(distance) > 3) {
        dragMoved = true;
        intelTrack.classList.add("is-dragging");
      }
      if (dragMoved) {
        event.preventDefault();
        intelTrack.scrollLeft = startScroll - distance;
      }
    });

    const endDrag = (event) => {
      if (!pointerDown) return;
      pointerDown = false;
      intelTrack.classList.remove("is-dragging");
      if (event.pointerId !== undefined && intelTrack.hasPointerCapture(event.pointerId)) {
        intelTrack.releasePointerCapture(event.pointerId);
      }
      window.setTimeout(() => {
        dragMoved = false;
      }, 40);
    };

    intelTrack.addEventListener("pointerup", endDrag);
    intelTrack.addEventListener("pointercancel", endDrag);
    /* —— 横向滚轮 / 触控板横扫 / Shift+滚轮 → 翻卡片（竖直滚动留给页面）；带惯性、松手吸附 —— */
    let wheelTarget = 0;
    let wheelRaf = 0;
    let wheelIdle = 0;

    const maxScrollLeft = () =>
      Math.max(0, intelTrack.scrollWidth - intelTrack.clientWidth);

    const snapToNearestCard = () => {
      const step = stepSize();
      if (!step) return;
      const index = Math.round(intelTrack.scrollLeft / step);
      const left = Math.min(
        maxScrollLeft(),
        Math.max(0, index * step),
      );
      intelTrack.scrollTo({
        left,
        behavior: reduceMotion.matches ? "auto" : "smooth",
      });
    };

    const settleWheel = () => {
      intelTrack.classList.remove("is-wheeling");
      snapToNearestCard();
    };

    const glideWheel = () => {
      wheelRaf = 0;
      const distance = wheelTarget - intelTrack.scrollLeft;
      if (Math.abs(distance) < 0.6) {
        intelTrack.scrollLeft = wheelTarget;
        window.clearTimeout(wheelIdle);
        wheelIdle = window.setTimeout(settleWheel, 120);
        return;
      }
      intelTrack.scrollLeft += distance * 0.22;
      wheelRaf = window.requestAnimationFrame(glideWheel);
    };

    intelTrack.addEventListener(
      "wheel",
      (event) => {
        if (event.ctrlKey || event.metaKey) return;
        const max = maxScrollLeft();
        if (max <= 2) return;
        /* 纯竖直滚轮 → 交给页面上下滚；只有横向意图（触控板横扫 / Shift+滚轮）才翻卡片 */
        if (Math.abs(event.deltaX) <= Math.abs(event.deltaY)) return;
        const delta = event.deltaX;
        if (!delta) return;
        const atStart = intelTrack.scrollLeft <= 0 && delta < 0;
        const atEnd = intelTrack.scrollLeft >= max - 1 && delta > 0;
        if (atStart || atEnd) return;

        event.preventDefault();
        intelTrack.classList.add("is-wheeling");
        const base = wheelRaf ? wheelTarget : intelTrack.scrollLeft;
        const amp = event.deltaMode === 1 ? 26 : 1.15;
        wheelTarget = Math.min(max, Math.max(0, base + delta * amp));
        window.cancelAnimationFrame(wheelRaf);
        wheelRaf = window.requestAnimationFrame(glideWheel);
        window.clearTimeout(wheelIdle);
        wheelIdle = window.setTimeout(settleWheel, 180);
      },
      { passive: false },
    );

    intelTrack.addEventListener("keydown", (event) => {
      if (event.key === "ArrowRight") {
        event.preventDefault();
        intelNext?.click();
      } else if (event.key === "ArrowLeft") {
        event.preventDefault();
        intelPrev?.click();
      }
    });

    intelTrack.addEventListener(
      "click",
      (event) => {
        if (!dragMoved) return;
        event.preventDefault();
        event.stopPropagation();
        dragMoved = false;
      },
      true,
    );

    const openIntel = (card) => {
      openIntelData({ ...card.dataset });
    };

    intelCards.forEach((card) => {
      card.addEventListener("click", () => openIntel(card));
      card.addEventListener("keydown", (event) => {
        if (event.key === "Enter" || event.key === " ") {
          event.preventDefault();
          openIntel(card);
        }
      });
    });

    updateIntelUi();
    window.requestAnimationFrame(updateIntelUi);

    if ("ResizeObserver" in window) {
      const observer = new ResizeObserver(updateIntelUi);
      observer.observe(intelTrack);
    }

    // The message-page reminder should open the matching event file.
    $("#reminderGo")?.addEventListener("click", () => {
      setView("home");
      const lanqiaoCard = $('[data-intel-id="lanqiao"]', intelTrack);
      if (lanqiaoCard) {
        window.setTimeout(() => lanqiaoCard.click(), 80);
      }
    });
  }

  /* =========================================================
     Follow events
     ========================================================= */

  const followEventButton = $("#followEventBtn");

  const storedFollows = readStore(FOLLOW_KEY, []);
  if (Array.isArray(storedFollows)) {
    storedFollows.forEach((id) => {
      if (typeof id === "string") state.followedEvents.add(id);
    });
  }

  function updateFollowButton() {
    if (!followEventButton) return;
    const isFollowing = Boolean(
      state.currentIntelId && state.followedEvents.has(state.currentIntelId),
    );
    followEventButton.classList.toggle("is-following", isFollowing);
    followEventButton.textContent = isFollowing ? "已关注赛事" : "关注赛事";
    followEventButton.setAttribute("aria-pressed", String(isFollowing));
  }

  followEventButton?.addEventListener("click", () => {
    const id = state.currentIntelId;
    if (!id) return;

    if (state.followedEvents.has(id)) {
      state.followedEvents.delete(id);
      showToast("已取消关注");
    } else {
      state.followedEvents.add(id);
      showToast("已关注，赛事更新会出现在消息中");
    }

    writeStore(FOLLOW_KEY, [...state.followedEvents]);
    updateFollowButton();
    renderMyFollows();
  });

  /* =========================================================
     m13: 竞赛目录页（150 项认定赛事 · 搜索 / 级别 / 学院筛选）
     ========================================================= */

  const CATALOG_LIST = Array.isArray(window.COMPETITIONS) ? window.COMPETITIONS.slice() : [];

  /* 内置官网导航（与 applyAutoIntel 的 CURATED_OFFICIALS 同源，供目录页兜底） */
  const CATALOG_OFFICIAL_LINKS = {
    9: "https://icpc.global/",
    12: "https://dasai.lanqiao.cn/",
    14: "https://jsjds.blcu.edu.cn/",
    41: "https://www.comap.org/contests/mcm-icm",
    42: "https://www.mcm.edu.cn/",
    44: "https://ucc.fltrp.com/",
    74: "https://www.jienengjianpai.cn/",
    105: "https://cms.org.cn/",
  };

  const catalogSearchInput = $("#catalogSearch");
  const catalogSchoolSelect = $("#catalogSchool");
  const catalogLevelFilters = $("#catalogLevelFilters");
  const catalogListEl = $("#catalogList");
  const catalogCountEl = $("#catalogCount");

  const catalogFilterState = { keyword: "", level: "", school: "" };

  function catalogUniqueLevels() {
    const levels = Array.from(new Set(CATALOG_LIST.map((item) => item.level).filter(Boolean)));
    levels.sort((a, b) => a.localeCompare(b));
    return levels;
  }

  function catalogUniqueSchools() {
    const schools = Array.from(new Set(CATALOG_LIST.map((item) => item.school).filter(Boolean)));
    schools.sort((a, b) => a.localeCompare(b, "zh-Hans-CN"));
    return schools;
  }

  function initCatalogFilters() {
    if (!catalogLevelFilters) return;

    ["", ...catalogUniqueLevels()].forEach((level) => {
      const chip = document.createElement("button");
      chip.type = "button";
      chip.className = "filter-chip" + (level === "" ? " is-active" : "");
      chip.dataset.level = level;
      chip.textContent = level === "" ? "全部" : level;
      chip.addEventListener("click", () => {
        catalogFilterState.level = level;
        catalogLevelFilters.querySelectorAll(".filter-chip").forEach((el) => {
          el.classList.toggle("is-active", el === chip);
        });
        renderCatalogList();
      });
      catalogLevelFilters.append(chip);
    });

    if (catalogSchoolSelect) {
      const allOption = document.createElement("option");
      allOption.value = "";
      allOption.textContent = "全部学院";
      catalogSchoolSelect.append(allOption);
      catalogUniqueSchools().forEach((school) => {
        const option = document.createElement("option");
        option.value = school;
        option.textContent = school;
        catalogSchoolSelect.append(option);
      });
      catalogSchoolSelect.addEventListener("change", () => {
        catalogFilterState.school = catalogSchoolSelect.value;
        renderCatalogList();
      });
    }

    catalogSearchInput?.addEventListener("input", () => {
      catalogFilterState.keyword = catalogSearchInput.value.trim().toLowerCase();
      renderCatalogList();
    });
  }

  function catalogMatches(item) {
    const { keyword, level, school } = catalogFilterState;
    if (level && item.level !== level) return false;
    if (school && item.school !== school) return false;
    if (keyword) {
      const haystack = `${item.name} ${item.organizer} ${item.school}`.toLowerCase();
      if (!haystack.includes(keyword)) return false;
    }
    return true;
  }

  /* 目录条目 → 赛事档案数据（精选卡 / 情报条有日程则带上，否则目录兜底） */
  function resolveCatalogIntel(no) {
    const comp = getCompetitionByNo(no);
    if (!comp) return null;
    const featuredList = Array.isArray(window.FEATURED_INTEL) ? window.FEATURED_INTEL : [];
    const featured = featuredList.find((item) => item.no === no);
    const hot = HOT_INTEL_LIST.find((item) => item.no === no);
    const hotDate =
      hot && hot.deadline ? `${formatDeadlineDate(new Date(hot.deadline))} 截止` : "";
    return {
      no,
      intelId: `comp-${no}`,
      title: comp.name,
      status: (featured && featured.status) || (hot && hot.phase) || "目录收录",
      desc: (featured && featured.desc) || "",
      date: (featured && featured.dateText) || hotDate,
      form: (featured && featured.form) || (hot && hot.form) || "",
      grade: (featured && featured.grade) || "",
      level: comp.level,
      organizer: comp.organizer,
      school: comp.school,
      deadline: (featured && featured.deadline) || (hot && hot.deadline) || null,
      url: (featured && featured.url) || "",
      officialUrl: (featured && featured.officialUrl) || CATALOG_OFFICIAL_LINKS[no] || null,
    };
  }

  function renderCatalogList() {
    if (!catalogListEl) return;
    const matched = CATALOG_LIST.filter(catalogMatches);

    if (catalogCountEl) {
      catalogCountEl.textContent =
        matched.length === CATALOG_LIST.length
          ? `共 ${matched.length} 项认定赛事`
          : `筛选出 ${matched.length} / ${CATALOG_LIST.length} 项`;
    }

    catalogListEl.replaceChildren();

    if (matched.length === 0) {
      const empty = document.createElement("p");
      empty.className = "catalog-empty";
      empty.textContent = "没有匹配的竞赛，换个关键词或放宽筛选试试。";
      catalogListEl.append(empty);
      return;
    }

    matched.forEach((comp) => {
      const row = document.createElement("button");
      row.type = "button";
      row.className = "catalog-item";
      row.dataset.no = String(comp.no);

      const level = document.createElement("span");
      level.className = "catalog-item__level";
      level.dataset.level = comp.level || "";
      level.textContent = comp.level || "—";

      const name = document.createElement("span");
      name.className = "catalog-item__name";
      name.textContent = comp.name;

      const school = document.createElement("span");
      school.className = "catalog-item__school";
      school.textContent = String(comp.school).split("、")[0];

      const arrow = document.createElement("span");
      arrow.className = "catalog-item__arrow";
      arrow.setAttribute("aria-hidden", "true");
      arrow.textContent = "→";

      row.append(level, name, school, arrow);
      row.addEventListener("click", () => {
        const data = resolveCatalogIntel(comp.no);
        if (data) openIntelData(data);
      });
      catalogListEl.append(row);
    });
  }

  initCatalogFilters();
  renderCatalogList();

  /* =========================================================
     m13: 我的关注（个人中心 · 关注赛事聚合 + 倒计时排序）
     ========================================================= */

  const myFollowsList = $("#myFollowsList");
  const myFollowsCountEl = $("#myFollowsCount");
  const myFollowsEmpty = $("#myFollowsEmpty");
  const profileFollowCount = $("#profileFollowCount");

  /* 关注 id 的来源：精选卡（语义 slug）、情报条 hot-N、推荐/时间线/目录 comp-N、官方同步 auto-N */
  function resolveFollowedIntel(id) {
    if (typeof id !== "string" || !id) return null;
    const featuredList = Array.isArray(window.FEATURED_INTEL) ? window.FEATURED_INTEL : [];
    const featured = featuredList.find((item) => item.intelId === id);
    if (featured) {
      const comp = getCompetitionByNo(featured.no);
      return {
        id,
        no: featured.no ?? null,
        name: comp ? comp.name : featured.title || id,
        status: featured.status || "赛事情报",
        deadline: featured.deadline || null,
      };
    }
    const match = /^(?:hot|comp|auto)-(\d+)$/.exec(id);
    if (match) {
      const no = Number(match[1]);
      const comp = getCompetitionByNo(no);
      if (!comp) return null;
      const hot = HOT_INTEL_LIST.find((item) => item.no === no);
      return {
        id,
        no,
        name: comp.name,
        status: (hot && hot.phase) || "目录收录",
        deadline: (hot && hot.deadline) || null,
      };
    }
    return null;
  }

  function renderMyFollows() {
    if (!myFollowsList) return;

    const rows = Array.from(state.followedEvents)
      .map(resolveFollowedIntel)
      .filter(Boolean)
      .map((item) => {
        const parsed = item.deadline ? new Date(item.deadline) : null;
        const target = parsed && !Number.isNaN(parsed.getTime()) ? parsed : null;
        return { ...item, target };
      })
      .sort((a, b) => {
        if (a.target && b.target) return a.target.getTime() - b.target.getTime();
        if (a.target) return -1;
        if (b.target) return 1;
        return a.name.localeCompare(b.name, "zh-Hans-CN");
      });

    if (myFollowsCountEl) myFollowsCountEl.textContent = String(rows.length);
    if (profileFollowCount) profileFollowCount.textContent = String(rows.length);
    if (myFollowsEmpty) myFollowsEmpty.hidden = rows.length > 0;

    myFollowsList.replaceChildren();

    rows.forEach((item) => {
      const row = document.createElement("div");
      row.className = "follow-row";
      row.dataset.intelId = item.id;
      row.setAttribute("role", "button");
      row.tabIndex = 0;

      const icon = document.createElement("span");
      icon.className = "follow-row__icon";
      icon.setAttribute("aria-hidden", "true");
      icon.innerHTML = '<svg class="icon"><use href="#i-bookmark"></use></svg>';

      const copy = document.createElement("div");
      copy.className = "follow-row__copy";
      const name = document.createElement("p");
      name.textContent = item.name;
      const status = document.createElement("span");
      status.textContent = item.status;
      copy.append(name, status);

      row.append(icon, copy);

      if (item.target) {
        const count = document.createElement("span");
        count.className = "follow-row__count";
        count.dataset.countdownTarget = item.deadline;
        count.dataset.countdownStyle = "short";
        count.dataset.countdownVerb = "距截止";
        count.textContent = formatCountdownShort(item.target, Date.now(), "距截止");
        row.append(count);
      } else {
        const none = document.createElement("span");
        none.className = "follow-row__count follow-row__count--none";
        none.textContent = "日程待定";
        row.append(none);
      }

      const openFollowed = () => {
        const data =
          (item.no != null && resolveCatalogIntel(item.no)) ||
          { intelId: item.id, title: item.name, status: item.status };
        openIntelData(data);
      };
      row.addEventListener("click", openFollowed);
      row.addEventListener("keydown", (event) => {
        if (event.key === "Enter" || event.key === " ") {
          event.preventDefault();
          openFollowed();
        }
      });

      myFollowsList.append(row);
    });
  }

  $("#myFollowsGoCatalog")?.addEventListener("click", () => {
    setView("catalog");
  });

  renderMyFollows();

  /* =========================================================
     m13: 加入日历（.ics 导出 · 报名截止前 3 天与 12 小时提醒）
     ========================================================= */

  const calendarButton = $("#intelDialogCalendarBtn");

  function escapeIcsText(value) {
    return String(value)
      .replace(/\\/g, "\\\\")
      .replace(/;/g, "\\;")
      .replace(/,/g, "\\,")
      .replace(/\r?\n/g, "\\n");
  }

  function icsLocalDateTime(date) {
    return (
      String(date.getFullYear()).padStart(4, "0") +
      pad2(date.getMonth() + 1) +
      pad2(date.getDate()) +
      "T" +
      pad2(date.getHours()) +
      pad2(date.getMinutes()) +
      pad2(date.getSeconds())
    );
  }

  function icsUtcDateTime(date) {
    return date.toISOString().replace(/[-:]/g, "").replace(/\.\d{3}/, "");
  }

  function buildIntelIcs(data) {
    const target = data.deadline ? new Date(data.deadline) : null;
    if (!target || Number.isNaN(target.getTime())) {
      showToast("该赛事暂无报名截止时间，暂不能加入日历");
      return;
    }

    const end = new Date(target.getTime() + 30 * 60 * 1000);
    const uid = `${data.intelId || "event"}-${target.getTime()}@hubu-competition-club`;
    const summary = `${data.title || "赛事"} · 报名截止`;
    const detail = [
      `竞赛级别：${data.level || "—"}`,
      `主办单位：${data.organizer || "—"}`,
      `承办学院：${data.school || "—"}`,
      data.no ? `目录编号：${data.no}` : "",
      "来自湖北大学竞赛交流平台（演示数据，正式时间以官方通知为准）",
    ]
      .filter(Boolean)
      .join("\n");

    const lines = [
      "BEGIN:VCALENDAR",
      "VERSION:2.0",
      "PRODID:-//HUBU Competition Club//Intel Calendar//ZH",
      "CALSCALE:GREGORIAN",
      "BEGIN:VEVENT",
      `UID:${uid}`,
      `DTSTAMP:${icsUtcDateTime(new Date())}`,
      `DTSTART:${icsLocalDateTime(target)}`,
      `DTEND:${icsLocalDateTime(end)}`,
      `SUMMARY:${escapeIcsText(summary)}`,
      `DESCRIPTION:${escapeIcsText(detail)}`,
      "BEGIN:VALARM",
      "TRIGGER:-P3D",
      "ACTION:DISPLAY",
      `DESCRIPTION:${escapeIcsText(summary + "（3 天后截止）")}`,
      "END:VALARM",
      "BEGIN:VALARM",
      "TRIGGER:-PT12H",
      "ACTION:DISPLAY",
      `DESCRIPTION:${escapeIcsText(summary + "（12 小时后截止）")}`,
      "END:VALARM",
      "END:VEVENT",
      "END:VCALENDAR",
    ];

    try {
      const blob = new Blob([lines.join("\r\n") + "\r\n"], { type: "text/calendar;charset=utf-8" });
      const url = URL.createObjectURL(blob);
      const link = document.createElement("a");
      link.href = url;
      link.download = `${(data.title || "赛事").slice(0, 24)}-报名截止.ics`;
      document.body.appendChild(link);
      link.click();
      link.remove();
      window.setTimeout(() => URL.revokeObjectURL(url), 2000);
      showToast("日历文件已生成，打开即可添加截止提醒");
    } catch {
      showToast("当前浏览器不支持下载日历文件");
    }
  }

  calendarButton?.addEventListener("click", () => {
    if (state.currentIntelData) buildIntelIcs(state.currentIntelData);
  });
  /* =========================================================
     m14: 账号密码系统（登录封面联动 · 当前账号卡 + 退出登录）
     ========================================================= */

  const AUTH_STORE_KEY = "competition-club:auth";
  const AUTH_SESSION_KEY = "competition-club:session";

  function readAuthJson(key) {
    try {
      return JSON.parse(localStorage.getItem(key) || "null");
    } catch {
      return null;
    }
  }

  function authMaskStudent(studentId) {
    if (!studentId) return "—";
    if (studentId.length < 8) return studentId;
    return `${studentId.slice(0, 4)}****${studentId.slice(-3)}`;
  }

  function authCurrentAccount() {
    const session = readAuthJson(AUTH_SESSION_KEY);
    if (!session || !session.username) return null;
    const store = readAuthJson(AUTH_STORE_KEY);
    const accounts = store && Array.isArray(store.accounts) ? store.accounts : [];
    return accounts.find((account) => account.username === session.username) || null;
  }

  function renderAuthAccount() {
    const nameEl = $("#authAccountName");
    if (!nameEl) return;
    const account = authCurrentAccount();
    nameEl.textContent = account
      ? `${account.username} · 学号 ${authMaskStudent(account.studentId)}`
      : "游客 · 未登录";
    const logoutRow = $("#authLogoutRow");
    if (logoutRow) logoutRow.hidden = !account;
  }

  function resetAuthCover() {
    const overlay = document.getElementById("authOverlay");
    if (!overlay) return;
    overlay.classList.remove("is-hidden");
    const form = document.getElementById("authForm");
    if (form) form.reset();
    document.getElementById("authModeLogin")?.click();
    const errorEl = document.getElementById("authError");
    if (errorEl) errorEl.hidden = true;
  }

  $("#authLogoutRow")?.addEventListener("click", () => {
    try {
      localStorage.removeItem(AUTH_SESSION_KEY);
    } catch {
      /* 存储异常时也允许退出 */
    }
    resetAuthCover();
    renderAuthAccount();
    showToast("已退出登录，欢迎下次再来");
  });

  bindKeyboardClick($("#authLogoutRow"));

  document.addEventListener("auth:login", renderAuthAccount);

  renderAuthAccount();
  /* =========================================================
     m15: 开始页（CodeNow 式分流入口 + 推荐路径 + 高频术语）
     ========================================================= */

  function gotoViewSection(viewName, sectionId) {
    setView(viewName);
    const section = document.getElementById(sectionId);
    if (section) {
      window.requestAnimationFrame(() => section.scrollIntoView({ behavior: "smooth", block: "start" }));
    }
  }

  document.querySelectorAll(".entry-card").forEach((card) => {
    const link = card.querySelector(".entry-link");
    if (!link) return;
    link.addEventListener("click", () => {
      const kind = card.dataset.entry;
      if (kind === "catalog") {
        setView("catalog");
      } else if (kind === "timeline") {
        document.getElementById("timelineBtn")?.click();
      } else if (kind === "market") {
        gotoViewSection("discover", "marketSection");
      } else if (kind === "risk") {
        gotoViewSection("discover", "riskSection");
      }
    });
  });

  $("#pathTimelineBtn")?.addEventListener("click", () => {
    document.getElementById("timelineBtn")?.click();
  });
  /* =========================================================
     m16: 关于平台（CodeNow 式 About 子页）
     ========================================================= */

  $("#aboutBackBtn")?.addEventListener("click", () => {
    setView("profile");
  });

  $("#aboutStartBtn")?.addEventListener("click", () => {
    setView("home");
  });

  $("#aboutFeedbackBtn")?.addEventListener("click", () => {
    document.getElementById("feedbackFab")?.click();
  });

  document.querySelectorAll("[data-about-goto]").forEach((button) => {
    button.addEventListener("click", () => {
      const kind = button.dataset.aboutGoto;
      if (kind === "catalog") {
        setView("catalog");
      } else if (kind === "timeline") {
        document.getElementById("timelineBtn")?.click();
      } else if (kind === "market") {
        gotoViewSection("discover", "marketSection");
      } else if (kind === "risk") {
        gotoViewSection("discover", "riskSection");
      }
    });
  });

  const aboutRow = $("#aboutRow");
  aboutRow?.addEventListener("click", () => {
    setView("about");
  });
  bindKeyboardClick(aboutRow);
  /* =========================================================
     Ticker
     ========================================================= */

  const ticker = $("#ticker");
  const tickerToggle = $("#tickerToggle");

  tickerToggle?.addEventListener("click", () => {
    if (!ticker) return;
    const paused = ticker.classList.toggle("is-paused");
    tickerToggle.setAttribute("aria-pressed", String(paused));
    tickerToggle.setAttribute("aria-label", paused ? "继续播报" : "暂停播报");
  });

  /* =========================================================
     Feed filters and posts
     ========================================================= */

  const feedList = $("#feedList");
  const filterButtons = $$("[data-filter]");
  const recommendOrder = feedList ? $$(".post-card", feedList) : [];

  function setFeedFilter(filter, { scroll = true } = {}) {
    state.feedFilter = filter;

    filterButtons.forEach((button) => {
      const active = button.dataset.filter === filter;
      button.classList.toggle("is-active", active);
      button.setAttribute("aria-selected", String(active));
    });

    renderFeed();

    if (scroll) {
      feedScroll?.scrollTo({
        top: 0,
        behavior: reduceMotion.matches ? "auto" : "smooth",
      });
    }
  }

  function renderFeed() {
    if (!feedList) return;

    const allPosts = $$(".post-card", feedList);
    allPosts.forEach((post) => {
      post.hidden = true;
    });

    let visiblePosts;

    if (state.feedFilter === "team") {
      visiblePosts = recommendOrder.filter((post) => post.dataset.category === "team");
    } else if (state.feedFilter === "latest") {
      visiblePosts = [...allPosts].sort(
        (a, b) => Number(b.dataset.order || 0) - Number(a.dataset.order || 0),
      );
    } else {
      visiblePosts = [...recommendOrder];
    }

    visiblePosts.forEach((post) => {
      post.hidden = false;
      feedList.append(post);
    });

    if (feedCount) {
      feedCount.textContent = `${visiblePosts.length} 条新鲜讨论`;
    }
  }

  filterButtons.forEach((button) => {
    button.addEventListener("click", () => setFeedFilter(button.dataset.filter));
  });

  renderFeed();

  feedList?.addEventListener("click", (event) => {
    const action = event.target.closest("button");
    const card = event.target.closest(".post-card");
    if (!action || !card) return;

    if (action.classList.contains("like-btn")) {
      const count = action.querySelector(".like-count");
      const current = Number(count?.textContent || 0);
      const liked = action.classList.toggle("is-liked");
      action.setAttribute("aria-pressed", String(liked));
      if (count) count.textContent = String(Math.max(0, current + (liked ? 1 : -1)));
      return;
    }

    if (action.classList.contains("bookmark-btn")) {
      const saved = action.classList.toggle("is-saved");
      action.setAttribute("aria-pressed", String(saved));
      showToast(saved ? "已收藏这条讨论" : "已取消收藏");
      return;
    }

    if (action.classList.contains("comment-toggle")) {
      const comments = card.querySelector(".post-comments");
      if (!comments) return;
      const willOpen = comments.hidden;
      comments.hidden = !willOpen;
      action.setAttribute("aria-expanded", String(willOpen));
      if (willOpen) {
        const input = comments.querySelector("input");
        window.setTimeout(() => input?.focus({ preventScroll: true }), 80);
      }
      return;
    }

    if (action.classList.contains("share-btn")) {
      sharePost(card);
    }
  });

  feedList?.addEventListener("submit", (event) => {
    const form = event.target.closest(".comment-form");
    if (!form) return;
    event.preventDefault();

    const input = form.querySelector("input");
    const text = input?.value.trim();
    if (!text) {
      input?.focus();
      return;
    }

    const card = form.closest(".post-card");
    const comments = form.closest(".post-comments");
    const empty = comments?.querySelector(".comment-empty");
    if (empty) empty.remove();

    const item = document.createElement("div");
    item.className = "comment-item";

    const avatar = document.createElement("span");
    avatar.className = "comment-avatar";
    avatar.textContent = "我";

    const paragraph = document.createElement("p");
    const name = document.createElement("strong");
    name.textContent = "我";
    const message = document.createElement("span");
    message.textContent = text;
    paragraph.append(name, message);
    item.append(avatar, paragraph);

    form.before(item);
    input.value = "";

    const commentCount = card?.querySelector(".comment-count");
    if (commentCount) {
      commentCount.textContent = String(Number(commentCount.textContent || 0) + 1);
    }

    showToast("评论已发送");
  });

  async function sharePost(card) {
    const author = card.querySelector(".author-line strong")?.textContent?.trim() || "同学";
    const copy = card.querySelector(".post-text")?.textContent?.trim() || "";
    const shareText = `${author}在竞赛交流平台分享：${copy}`;
    const shareData = {
      title: "竞赛交流平台",
      text: shareText,
      url: window.location.href,
    };

    if (navigator.share) {
      try {
        await navigator.share(shareData);
        return;
      } catch (error) {
        if (error?.name === "AbortError") return;
      }
    }

    try {
      if (navigator.clipboard?.writeText && window.isSecureContext) {
        await navigator.clipboard.writeText(`${shareText} ${window.location.href}`);
        showToast("帖子内容与链接已复制");
        return;
      }
      throw new Error("clipboard unavailable");
    } catch {
      const helper = document.createElement("textarea");
      helper.value = `${shareText} ${window.location.href}`;
      helper.setAttribute("readonly", "");
      helper.style.position = "fixed";
      helper.style.opacity = "0";
      document.body.append(helper);
      helper.select();
      let copied = false;
      try {
        copied = document.execCommand("copy");
      } catch {
        copied = false;
      }
      helper.remove();
      showToast(copied ? "帖子内容与链接已复制" : "当前浏览器暂不支持一键分享");
    }
  }

  /* =========================================================
     Compose a post
     ========================================================= */

  const composeDialog = $("#composeDialog");
  const composeForm = $("#composeForm");
  const composeButton = $("#composeBtn");
  const postContent = $("#postContent");
  const postCharCount = $("#postCharCount");

  const POST_TYPES = {
    team: {
      label: "找队友",
      badge: "招募中",
      tag: "#组队招募",
      avatarClass: "avatar--rose",
      icon: "home.png",
    },
    experience: {
      label: "经验分享",
      badge: "经验帖",
      tag: "#经验分享",
      avatarClass: "avatar--mint",
      icon: "message.png",
    },
    question: {
      label: "提问",
      badge: "",
      tag: "#求助",
      avatarClass: "avatar--blue",
      icon: "profile.png",
    },
  };

  function resetComposeForm() {
    composeForm?.reset();
    if (postContent) postContent.value = "";
    if (postCharCount) postCharCount.textContent = "0";
  }

  composeButton?.addEventListener("click", () => {
    resetComposeForm();
    if (composeDialog && !composeDialog.open) {
      composeDialog.showModal();
      syncModalState();
      window.setTimeout(() => postContent?.focus(), 90);
    }
  });

  postContent?.addEventListener("input", () => {
    if (postCharCount) postCharCount.textContent = String(postContent.value.length);
  });

  composeForm?.addEventListener("submit", (event) => {
    event.preventDefault();
    const content = postContent?.value.trim() || "";

    if (!content) {
      postContent?.setCustomValidity("写点内容再发布吧");
      postContent?.reportValidity();
      return;
    }

    postContent?.setCustomValidity("");
    const data = new FormData(composeForm);
    const category = POST_TYPES[data.get("postCategory")] ? data.get("postCategory") : "team";

    addPost(category, content);
    composeDialog?.close();
    resetComposeForm();
    setFeedFilter("recommend", { scroll: false });
    scrollToFeed();
    showToast("发布成功，已经出现在交流广场");
  });

  function addPost(category, content) {
    if (!feedList) return;

    const config = POST_TYPES[category] || POST_TYPES.team;
    const grade = gradeInput.value.trim();
    const target = targetInput.value.trim();
    const metaParts = ["我", grade || "在校生"];
    if (target) metaParts.push(`目标：${target}`);
    metaParts.push("刚刚");

    const article = document.createElement("article");
    article.className = "post-card is-new";
    article.dataset.category = category;
    article.dataset.order = String(Date.now());

    article.innerHTML = `
      <header class="post-head">
        <div class="post-avatar ${config.avatarClass}" aria-hidden="true">
          <img class="avatar-icon" src="assets/icons/${config.icon}" alt="" />
        </div>
        <div class="post-author">
          <div class="author-line">
            <strong>我</strong>
            ${config.badge ? `<span class="author-badge">${config.badge}</span>` : ""}
          </div>
          <p>${escapeHtml(metaParts.join(" · "))}</p>
        </div>
        <span class="post-category">${config.label}</span>
      </header>
      <p class="post-text"></p>
      <div class="post-tags"><span>${config.tag}</span></div>
      <div class="post-actions">
        <button class="post-action like-btn" type="button" aria-pressed="false" aria-label="点赞">
          <svg class="icon" aria-hidden="true"><use href="#i-heart"></use></svg>
          <span class="like-count">0</span>
        </button>
        <button class="post-action comment-toggle" type="button" aria-expanded="false" aria-label="查看评论">
          <svg class="icon" aria-hidden="true"><use href="#i-comment"></use></svg>
          <span class="comment-count">0</span>
        </button>
        <button class="post-action bookmark-btn" type="button" aria-pressed="false" aria-label="收藏帖子">
          <svg class="icon" aria-hidden="true"><use href="#i-bookmark"></use></svg>
        </button>
        <button class="post-action share-btn" type="button" aria-label="分享帖子">
          <svg class="icon" aria-hidden="true"><use href="#i-share"></use></svg>
        </button>
      </div>
      <div class="post-comments" hidden>
        <p class="comment-empty">还没有评论，来聊聊你的看法。</p>
        <form class="comment-form">
          <input type="text" name="comment" maxlength="120" placeholder="友善交流，写下你的想法…" aria-label="写评论" />
          <button type="submit">发送</button>
        </form>
      </div>
    `;

    const text = article.querySelector(".post-text");
    if (text) {
      text.textContent = content;
      text.style.whiteSpace = "pre-wrap";
    }

    feedList.prepend(article);
    recommendOrder.unshift(article);

    state.postCount += 1;
    state.myPostCount += 1;
    $$("[data-profile-posts]").forEach((element) => {
      element.textContent = String(state.postCount);
    });
    syncMyPostCount();
  }

  /* =========================================================
     Messages
     ========================================================= */

  const messageItems = $$(".message-item");
  const unreadCount = $("#unreadCount");
  const messageList = $("#messageList");
  const messageEmpty = document.createElement("p");
  messageEmpty.className = "empty-state";
  messageEmpty.textContent = "这里暂时没有未读消息，去广场看看新的组队邀请吧。";
  messageEmpty.hidden = true;
  messageList?.after(messageEmpty);

  function updateUnreadCount() {
    const count = messageItems.filter((item) => item.classList.contains("is-unread")).length;
    if (unreadCount) unreadCount.textContent = String(count);
    const readAll = $("#readAllBtn");
    if (readAll) readAll.disabled = count === 0;
    return count;
  }

  function applyMessageFilter() {
    let visible = 0;

    messageItems.forEach((item) => {
      const unread = item.classList.contains("is-unread");
      const shouldShow = state.messageFilter === "all" || unread;
      item.hidden = !shouldShow;
      if (shouldShow) visible += 1;
    });

    messageEmpty.hidden = visible !== 0;
  }

  function markMessageRead(item) {
    if (!item.classList.contains("is-unread")) {
      showToast("这条消息已经读过了");
      return;
    }
    item.classList.remove("is-unread");
    item.querySelector(".unread-dot")?.remove();
    updateUnreadCount();
    applyMessageFilter();
    showToast("已标记为已读");
  }

  messageItems.forEach((item) => {
    item.addEventListener("click", () => markMessageRead(item));
  });

  $$("[data-message-filter]").forEach((button) => {
    button.addEventListener("click", () => {
      state.messageFilter = button.dataset.messageFilter;
      $$("[data-message-filter]").forEach((tab) => {
        const active = tab === button;
        tab.classList.toggle("is-active", active);
        tab.setAttribute("aria-selected", String(active));
      });
      applyMessageFilter();
    });
  });

  $("#readAllBtn")?.addEventListener("click", () => {
    if (updateUnreadCount() === 0) {
      showToast("所有消息都读完啦");
      return;
    }
    messageItems.forEach((item) => {
      item.classList.remove("is-unread");
      item.querySelector(".unread-dot")?.remove();
    });
    updateUnreadCount();
    applyMessageFilter();
    showToast("全部消息已标记为已读");
  });

  updateUnreadCount();

  /* =========================================================
     首页整页滚动 · 桌面端滚轮上下滚 + 鼠标按住拖动
     ========================================================= */
  (function setupHomeDrag() {
    const homePanel = $(".view--home");
    if (!homePanel) return;
    const DRAG_SKIP =
      "a, button, input, textarea, select, label, .intel-track, .roadmap, dialog, .official-notice";
    let homeDragY = 0;
    let homeDragTop = 0;
    let homeDragMoved = false;
    let homeDragging = false;

    const swallowClick = (event) => {
      event.stopPropagation();
      event.preventDefault();
      window.setTimeout(() => {
        homePanel.removeEventListener("click", swallowClick, true);
      }, 0);
    };

    homePanel.addEventListener(
      "pointerdown",
      (event) => {
        if (event.button !== 0) return;
        const target = event.target;
        if (target && target.closest && target.closest(DRAG_SKIP)) return;
        homeDragY = event.clientY;
        homeDragTop = homePanel.scrollTop;
        homeDragMoved = false;
        homeDragging = true;
      },
      { passive: true },
    );

    window.addEventListener(
      "pointermove",
      (event) => {
        if (!homeDragging) return;
        const dy = event.clientY - homeDragY;
        if (!homeDragMoved && Math.abs(dy) < 6) return;
        homeDragMoved = true;
        homePanel.classList.add("is-dragging");
        homePanel.scrollTop = homeDragTop - dy;
      },
      { passive: true },
    );

    const endHomeDrag = () => {
      if (!homeDragging) return;
      homeDragging = false;
      if (homeDragMoved) {
        homePanel.classList.remove("is-dragging");
        homePanel.addEventListener("click", swallowClick, true);
      }
    };
    window.addEventListener("pointerup", endHomeDrag, { passive: true });
    window.addEventListener("pointercancel", endHomeDrag, { passive: true });
  })();

  /* =========================================================
     Modules 3-5 · 双向撮合市场 / 风控与契约 / 意见反馈
     ========================================================= */

  const MARKET_KEY = "competition-club:market";
  const FEEDBACK_KEY = "competition-club:feedback";
  const FEEDBACK_TYPES = ["Bug 报告", "功能建议", "体验问题", "其他"];

  const applicationBlock = $("#applicationBlock");
  const matchBlock = $("#matchBlock");
  const personCardList = $("#personCardList");
  const teamCardList = $("#teamCardList");
  const applicationList = $("#applicationList");
  const matchList = $("#matchList");
  const creditList = $("#creditList");
  const reviewQueue = $("#reviewQueue");
  const queueCount = $("#queueCount");
  const publishPersonBtn = $("#publishPersonBtn");
  const publishTeamBtn = $("#publishTeamBtn");
  const publishPersonDialog = $("#publishPersonDialog");
  const publishTeamDialog = $("#publishTeamDialog");
  const personForm = $("#personForm");
  const teamForm = $("#teamForm");
  const verifyDialog = $("#verifyDialog");
  const verifyLead = $("#verifyLead");
  const verifyQuestions = $("#verifyQuestions");
  const verifyForm = $("#verifyForm");
  const verifySubmitBtn = $("#verifySubmitBtn");
  const contractDialog = $("#contractDialog");
  const contractBody = $("#contractBody");
  const signContractBtn = $("#signContractBtn");
  const reportDialog = $("#reportDialog");
  const reportLead = $("#reportLead");
  const reportEvidence = $("#reportEvidence");
  const reportSubmitBtn = $("#reportSubmitBtn");
  const feedbackFab = $("#feedbackFab");
  const feedbackDialog = $("#feedbackDialog");
  const feedbackText = $("#feedbackText");
  const feedbackContact = $("#feedbackContact");
  const feedbackSubmitBtn = $("#feedbackSubmitBtn");
  const feedbackCount = $("#feedbackCount");
  const feedbackRecent = $("#feedbackRecent");

  const uid = (prefix) => `${prefix}-${Date.now().toString(36)}${Math.random().toString(36).slice(2, 6)}`;

  /* ---- 种子数据（演示用 Mock） ---- */
  const SEED_MARKET = {
    persons: [
      { id: "p1", nickname: "沈亦然", grade: "大二", college: "数学与统计学学院", skills: "Python · SPSS · 论文排版", target: "全国大学生数学建模竞赛", intro: "修完概率统计，想找一支认真打国赛的队伍，可承担建模与排版。", contact: "wechat-syr0412", credit: 100, redMarked: false, mine: false,
      abilities: { modeling: false, coding: true, paper: true, speech: false, coord: false },
      prefs: ["线下组队", "能熬夜冲奖", "冲国奖"], reviews: { count: 3, avg: 4.7 } },
      { id: "p2", nickname: "陆晚晴", grade: "大三", college: "计算机学院", skills: "C++ · 图论 · DP", target: "ICPC 国际大学生程序设计竞赛", intro: "校赛银奖，稳定输出型选手，周均可投入 20 小时。", contact: "wq-lu1024", credit: 100, redMarked: false, mine: false,
      abilities: { modeling: false, coding: true, paper: false, speech: false, coord: true },
      prefs: ["线上协作", "能熬夜冲奖", "冲国奖"], reviews: { count: 5, avg: 4.8 } },
      { id: "p3", nickname: "程一诺", grade: "大一", college: "外国语学院", skills: "英语演讲 · PPT · 主持", target: "“外研社·国才杯”外语能力大赛", intro: "新生演讲比赛一等奖，想冲一次国才杯，求带。", contact: "cheng-yinuo", credit: 100, redMarked: false, mine: false,
      abilities: { modeling: false, coding: false, paper: false, speech: true, coord: true },
      prefs: ["线下组队", "求稳完赛", "愿写论文"], reviews: { count: 1, avg: 5 } },
    ],
    teams: [
      { id: "t1", teamName: "π 队", comp: "全国大学生数学建模竞赛", leader: "林知远", needRole: "建模手 / 论文排版", size: "2 / 3", intro: "两个老搭档，就差一个能写会算的你，国赛冲省一。", contact: "wechat-linzy", mine: false },
      { id: "t2", teamName: "ByteRun", comp: "ICPC 国际大学生程序设计竞赛", leader: "周予安", needRole: "DP / 图论选手", size: "2 / 3", intro: "每周两次 virtual contest，赛后复盘补题，欢迎同频的人。", contact: "byte-run-zhou", mine: false },
    ],
    applications: [
      { id: "a1", kind: "apply", fromId: "p2", toId: "t2", message: "看过你们的复盘记录，我的图论还算稳，希望能一起打。", status: "pending", createdAt: "2026-10-31T20:00:00+08:00" },
    ],
    matches: [
      { id: "m1", personId: "p1", teamId: "t1", status: "matched", verified: "none", contract: null, createdAt: "2026-10-30T20:00:00+08:00" },
    ],
    reports: [],
    evaluations: [],
  };

  let market = readStore(MARKET_KEY, null);
  if (!market || !Array.isArray(market.persons) || !Array.isArray(market.teams)) {
    market = JSON.parse(JSON.stringify(SEED_MARKET));
    writeStore(MARKET_KEY, market);
  }
  if (!Array.isArray(market.evaluations)) market.evaluations = [];
  const saveMarket = () => writeStore(MARKET_KEY, market);

  /* ---- 渲染 ---- */
  function personMatch(personId) {
    return market.matches.find((match) => match.personId === personId) || null;
  }

  function personPendingReport(personId) {
    return market.reports.find((report) => report.personId === personId && report.verdict === "pending") || null;
  }

  const CREDIT_TRUST_LINE = 90;

  function renderPersonCards() {
    if (!personCardList) return;
    personCardList.replaceChildren();
    /* 模块17：高信用（≥90）优先上推荐位，红标置底，同级按信用降序 */
    const creditRank = (person) => (person.redMarked ? 2 : person.credit >= CREDIT_TRUST_LINE ? 0 : 1);
    const sortedPersons = [...market.persons].sort((a, b) => creditRank(a) - creditRank(b) || b.credit - a.credit);
    sortedPersons.forEach((person) => {
      const match = personMatch(person.id);
      const activeReport = market.reports.some((report) => report.personId === person.id && report.verdict === "active");
      const myProfile = readProfile();
      const mySkill = myProfile.skillTest && myProfile.skillTest.dims ? myProfile.skillTest.dims : null;
      const abilityLine = person.abilities
        ? "🧭 能力画像：" + SKILL_DIMS.map((dim) => dim.label + (person.abilities[dim.key] ? "●" : "○")).join(" ")
        : "";
      const complementTags = [];
      if (mySkill && person.abilities) {
        SKILL_DIMS.forEach((dim) => {
          if (!mySkill[dim.key] && person.abilities[dim.key]) complementTags.push(dim.label);
        });
      }
      const myPrefs = Array.isArray(myProfile.prefs) ? myProfile.prefs : [];
      const personPrefs = Array.isArray(person.prefs) ? person.prefs : [];
      const prefOverlap = personPrefs.filter((pref) => myPrefs.includes(pref)).length;
      const card = document.createElement("article");
      card.className = "member-card" + (person.redMarked ? " is-red" : "");
      card.dataset.personId = person.id;
      card.innerHTML = `
        <div class="member-head">
          <span class="member-avatar" aria-hidden="true">${escapeHtml(person.nickname.slice(0, 1))}</span>
          <div class="member-id">
            <strong class="member-name">${escapeHtml(person.nickname)}${person.mine ? '<em class="mine-tag">我</em>' : ""}</strong>
            <p class="member-meta">${escapeHtml(person.grade || "年级未填")} · ${escapeHtml(person.college || "学院未填")}</p>
          </div>
          <span class="member-credit${person.credit >= CREDIT_TRUST_LINE && !person.redMarked ? " is-high" : ""}">${person.redMarked ? "⚠ " : person.credit >= CREDIT_TRUST_LINE ? "★ " : ""}信用 ${person.credit}${person.credit >= CREDIT_TRUST_LINE && !person.redMarked ? " · 优选" : ""}</span>
        </div>
        <p class="member-target">🎯 目标：${escapeHtml(person.target || "待定")}</p>
        <p class="member-skills">${escapeHtml(person.skills || "")}</p>
        ${person.abilities ? `<p class="member-ability">${abilityLine}</p>` : ""}
        ${complementTags.length ? `<em class="member-complement">🧩 互补 · TA 擅长你待补强：${complementTags.join("、")}</em>` : ""}
        ${personPrefs.length ? `<span class="member-prefs">${personPrefs.map((pref) => `<i class="pref-chip">${escapeHtml(pref)}</i>`).join("")}</span>` : ""}
        ${prefOverlap ? `<p class="pref-match">偏好吻合 ${prefOverlap} 项</p>` : ""}
        ${person.reviews ? `<p class="member-reviews">💬 赛后互评 ${person.reviews.avg.toFixed(1)}★ · ${person.reviews.count} 条</p>` : ""}
        ${person.intro ? `<p class="member-intro">${escapeHtml(person.intro)}</p>` : ""}
        <div class="member-foot">
          <span class="member-contact${match ? " is-unlocked" : ""}">${match ? `微信已解锁：${escapeHtml(person.contact)}` : "微信：达成意向后解锁"}</span>
          ${match ? '<em class="joined-tag">已组队</em>' : `<button class="ghost-button member-action" type="button" data-offer="${person.id}">向 TA 发 Offer</button>`}
          ${activeReport ? `<button class="ghost-button appeal-btn" type="button" data-appeal="${person.id}">我要申诉</button>` : ""}
        </div>`;
      personCardList.append(card);
    });
    if (!market.persons.length) {
      personCardList.innerHTML = '<p class="market-empty">还没有同学发布卡片，点右上角「发布求职卡片」试试。</p>';
    }
  }

  function renderTeamCards() {
    if (!teamCardList) return;
    teamCardList.replaceChildren();
    market.teams.forEach((team) => {
      const match = market.matches.find((item) => item.teamId === team.id);
      const card = document.createElement("article");
      card.className = "member-card member-card--team";
      card.dataset.teamId = team.id;
      card.innerHTML = `
        <div class="member-head">
          <span class="member-avatar member-avatar--team" aria-hidden="true">${escapeHtml(team.teamName.slice(0, 1))}</span>
          <div class="member-id">
            <strong class="member-name">${escapeHtml(team.teamName)}${team.mine ? '<em class="mine-tag">我的队</em>' : ""}</strong>
            <p class="member-meta">队长 ${escapeHtml(team.leader || "匿名")} · ${escapeHtml(team.comp || "赛事待定")}</p>
          </div>
          <span class="member-credit">规模 ${escapeHtml(team.size || "—")}</span>
        </div>
        <p class="member-target">🚩 还缺：${escapeHtml(team.needRole || "不限")}</p>
        ${team.intro ? `<p class="member-intro">${escapeHtml(team.intro)}</p>` : ""}
        <div class="member-foot">
          <span class="member-contact">微信：达成意向后解锁</span>
          ${match ? '<em class="joined-tag">已组队</em>' : `<button class="primary-button member-action" type="button" data-apply="${team.id}">申请入队</button>`}
        </div>`;
      teamCardList.append(card);
    });
    if (!market.teams.length) {
      teamCardList.innerHTML = '<p class="market-empty">还没有队伍招人，点右上角「发布招人启事」试试。</p>';
    }
  }

  function renderApplications() {
    if (!applicationList || !applicationBlock) return;
    applicationList.replaceChildren();
    const pending = market.applications.filter((item) => item.status === "pending");
    applicationBlock.hidden = pending.length === 0;
    pending.forEach((item) => {
      const isApply = item.kind === "apply";
      const fromPerson = market.persons.find((person) => person.id === item.fromId);
      const fromTeam = market.teams.find((team) => team.id === item.fromId);
      const toPerson = market.persons.find((person) => person.id === item.toId);
      const toTeam = market.teams.find((team) => team.id === item.toId);
      const title = isApply
        ? `${fromPerson ? fromPerson.nickname : "某同学"} 申请加入 ${toTeam ? toTeam.teamName : "某队伍"}`
        : `${fromTeam ? fromTeam.teamName : "某队伍"} 向 ${toPerson ? toPerson.nickname : "某同学"} 发出 Offer`;
      const row = document.createElement("div");
      row.className = "deal-row";
      row.dataset.appId = item.id;
      row.innerHTML = `
        <span class="deal-icon" aria-hidden="true">${isApply ? "📝" : "📨"}</span>
        <div class="deal-copy">
          <strong>${escapeHtml(title)}</strong>
          <p>${escapeHtml(item.message || "")} · ${escapeHtml(String(item.createdAt || "").slice(0, 10))}</p>
        </div>
        <div class="deal-actions">
          <button class="primary-button deal-btn" type="button" data-accept="${item.id}">达成意向</button>
          <button class="ghost-button deal-btn" type="button" data-decline="${item.id}">婉拒</button>
        </div>`;
      applicationList.append(row);
    });
  }

  function renderMatches() {
    if (!matchList || !matchBlock) return;
    matchList.replaceChildren();
    matchBlock.hidden = market.matches.length === 0;
    market.matches.forEach((match) => {
      const team = market.teams.find((item) => item.id === match.teamId);
      const person = market.persons.find((item) => item.id === match.personId);
      if (!team || !person) return;
      const contracted = match.status === "contracted";
      const reviewed = (market.evaluations || []).some((entry) => entry.matchId === match.id);
      const highCredit = person.credit >= CREDIT_TRUST_LINE && !person.redMarked;
      const canTrust = highCredit && match.verified === "none" && !contracted;
      const statusClass = contracted ? " is-contracted" : match.verified === "pass" || match.verified === "trusted" ? " is-verified" : match.verified === "fail" ? " is-failed" : "";
      const statusText = contracted ? "契约已签 · 组队成功" : match.verified === "trusted" ? "高信用 · 免验真" : match.verified === "pass" ? "验真通过 · 待签约" : match.verified === "fail" ? "验真未通过" : canTrust ? "高信用 · 免验真通道" : "待验真";
      const row = document.createElement("div");
      row.className = "deal-row deal-row--match" + (person.redMarked ? " is-red" : "");
      row.dataset.matchId = match.id;
      row.innerHTML = `
        <span class="deal-icon" aria-hidden="true">🤝</span>
        <div class="deal-copy">
          <strong>${escapeHtml(team.teamName)} × ${escapeHtml(person.nickname)} · ${escapeHtml(team.comp)}</strong>
          <p>已达成意向 · 微信已解锁：<b>${escapeHtml(person.contact)}</b> · 请线下自行考核${person.redMarked ? " · ⚠ 该成员已被红标" : ""}</p>
        </div>
        <div class="deal-actions">
          <span class="match-status${statusClass}">${statusText}</span>
          ${contracted
            ? `<button class="ghost-button deal-btn" type="button" data-contract="${match.id}">查看契约</button><button class="ghost-button deal-btn" type="button" data-peer-review="${match.id}"${reviewed ? " disabled" : ""}>${reviewed ? "已互评 ✓" : "赛后互评"}</button>`
            : canTrust
              ? `<button class="primary-button deal-btn" type="button" data-trust="${match.id}">高信用 · 免验真签约</button><button class="ghost-button deal-btn" type="button" data-verify="${match.id}">仍要验真</button>`
              : `<button class="primary-button deal-btn" type="button" data-verify="${match.id}">发起验真</button>`}
          <button class="ghost-button danger-ghost deal-btn" type="button" data-report="${match.id}">举报造假</button>
        </div>`;
      matchList.append(row);
    });
  }

  function renderCreditBoard() {
    if (!creditList) return;
    creditList.replaceChildren();
    market.persons.forEach((person) => {
      const pending = personPendingReport(person.id);
      const li = document.createElement("li");
      li.className = "credit-row" + (person.redMarked ? " is-red" : "");
      li.textContent = `${person.nickname} · 信用 ${person.credit}${person.reviews ? ` · 互评 ${person.reviews.avg.toFixed(1)}★` : ""} · ${person.redMarked ? "⚠ 红标生效" : pending ? "被举报 · 人工审核中" : "正常"}`;
      creditList.append(li);
    });
  }

  function renderReviewQueue() {
    if (!reviewQueue) return;
    reviewQueue.replaceChildren();
    const pending = market.reports.filter((report) => report.verdict === "pending");
    if (queueCount) queueCount.textContent = String(pending.length);
    if (!pending.length) {
      reviewQueue.innerHTML = '<p class="market-empty">队列空空如也 —— 暂无存疑举报。</p>';
      return;
    }
    pending.forEach((report) => {
      const person = market.persons.find((item) => item.id === report.personId);
      const row = document.createElement("div");
      row.className = "deal-row deal-row--review";
      row.dataset.reportId = report.id;
      row.innerHTML = `
        <span class="deal-icon" aria-hidden="true">⚖️</span>
        <div class="deal-copy">
          <strong>对 ${escapeHtml(person ? person.nickname : "某成员")} 的举报
            <span class="screen-badge screen-badge--doubt">AI 初筛：${escapeHtml(report.screening)}</span>
            ${report.appeal ? '<span class="screen-badge screen-badge--appeal">申诉复核</span>' : ""}
          </strong>
          <p>证据摘录：${escapeHtml(report.evidence.slice(0, 60))}${report.evidence.length > 60 ? "…" : ""}</p>
        </div>
        <div class="deal-actions">
          <button class="primary-button deal-btn" type="button" data-review-pass="${report.id}">审核通过</button>
          <button class="ghost-button deal-btn" type="button" data-review-reject="${report.id}">驳回</button>
        </div>`;
      reviewQueue.append(row);
    });
  }

  function syncMyMarketCounts() {
    const resumeCount = $("#myResumeCount");
    if (resumeCount) resumeCount.textContent = String(market.persons.filter((person) => person.mine).length);
    const teamCount = $("#myTeamsCount");
    if (teamCount) teamCount.textContent = String(market.teams.filter((team) => team.mine).length);
  }

  function renderMarket() {
    renderPersonCards();
    renderTeamCards();
    renderApplications();
    renderMatches();
    renderCreditBoard();
    renderReviewQueue();
    syncMyMarketCounts();
  }

  /* ---- 撮合流程 ---- */
  function openDialogSafe(dialog) {
    if (dialog && typeof dialog.showModal === "function") dialog.showModal();
  }

  function startOffer(personId) {
    const myTeams = market.teams.filter((team) => team.mine);
    if (!myTeams.length) {
      showToast("先发布你的「招人启事」，才能向别人发 Offer");
      openDialogSafe(publishTeamDialog);
      return;
    }
    const person = market.persons.find((item) => item.id === personId);
    market.applications.push({
      id: uid("a"),
      kind: "offer",
      fromId: myTeams[0].id,
      toId: personId,
      message: `${myTeams[0].teamName} 看了你的卡片，诚挚邀请你加入！`,
      status: "pending",
      createdAt: new Date().toISOString(),
    });
    saveMarket();
    renderMarket();
    showToast(`已向 ${person ? person.nickname : "对方"} 发出入队 Offer，等待确认`);
  }

  function startApply(teamId) {
    const myPersons = market.persons.filter((person) => person.mine);
    if (!myPersons.length) {
      showToast("先发布你的「求职卡片」，才能申请入队");
      openDialogSafe(publishPersonDialog);
      return;
    }
    const team = market.teams.find((item) => item.id === teamId);
    market.applications.push({
      id: uid("a"),
      kind: "apply",
      fromId: myPersons[0].id,
      toId: teamId,
      message: `${myPersons[0].nickname} 想加入你们，请多多关照！`,
      status: "pending",
      createdAt: new Date().toISOString(),
    });
    saveMarket();
    renderMarket();
    showToast(`已向 ${team ? team.teamName : "队伍"} 提交入队申请，等待确认`);
  }

  function acceptApplication(appId) {
    const item = market.applications.find((entry) => entry.id === appId);
    if (!item || item.status !== "pending") return;
    let personId;
    let teamId;
    if (item.kind === "apply") {
      personId = item.fromId;
      teamId = item.toId;
    } else {
      personId = item.toId;
      teamId = item.fromId;
    }
    if (market.matches.some((match) => match.personId === personId && match.teamId === teamId)) {
      item.status = "accepted";
      saveMarket();
      renderMarket();
      showToast("你们已经组过队啦");
      return;
    }
    market.matches.push({
      id: uid("m"),
      personId,
      teamId,
      status: "matched",
      verified: "none",
      contract: null,
      createdAt: new Date().toISOString(),
    });
    item.status = "accepted";
    saveMarket();
    renderMarket();
    showToast("已达成意向：微信已解锁，请线下自行考核");
  }

  function declineApplication(appId) {
    const item = market.applications.find((entry) => entry.id === appId);
    if (!item) return;
    item.status = "declined";
    saveMarket();
    renderMarket();
    showToast("已婉拒该意向");
  }

  publishPersonBtn?.addEventListener("click", () => {
    personForm?.reset();
    prefillMarketForms();
    openDialogSafe(publishPersonDialog);
  });

  publishTeamBtn?.addEventListener("click", () => {
    teamForm?.reset();
    prefillMarketForms();
    openDialogSafe(publishTeamDialog);
  });

  personForm?.addEventListener("submit", (event) => {
    event.preventDefault();
    const nickname = $("#personNickname")?.value.trim() || "";
    const skills = $("#personSkills")?.value.trim() || "";
    const contact = $("#personContact")?.value.trim() || "";
    if (!nickname || !skills || !contact) {
      showToast("昵称、技能标签和微信号是必填项");
      return;
    }
    market.persons.push({
      id: uid("p"),
      nickname,
      mine: true,
      grade: $("#personGrade")?.value || "大一",
      college: $("#personCollege")?.value.trim() || "未填写学院",
      skills,
      target: $("#personTarget")?.value.trim() || "待定",
      intro: $("#personIntro")?.value.trim() || "",
      contact,
      credit: 100,
      redMarked: false,
    });
    saveMarket();
    renderMarket();
    publishPersonDialog?.close();
    showToast("求职卡片已发布，坐等队伍来捞你");
  });

  teamForm?.addEventListener("submit", (event) => {
    event.preventDefault();
    const teamName = $("#teamName")?.value.trim() || "";
    const leader = $("#teamLeader")?.value.trim() || "";
    const contact = $("#teamContact")?.value.trim() || "";
    if (!teamName || !leader || !contact) {
      showToast("队名、队长署名和微信号是必填项");
      return;
    }
    market.teams.push({
      id: uid("t"),
      teamName,
      mine: true,
      leader,
      comp: $("#teamComp")?.value.trim() || "待定赛事",
      needRole: $("#teamRole")?.value.trim() || "不限",
      size: $("#teamSize")?.value || "2 / 3",
      intro: $("#teamIntro")?.value.trim() || "",
      contact,
    });
    saveMarket();
    renderMarket();
    publishTeamDialog?.close();
    showToast("招人启事已发布，等同学来申请");
  });

  /* ---- 模块4：验真 / 契约 / 举报 ---- */
  const VERIFY_BANK = {
    modeling: [
      { q: "简述层次分析法（AHP）的基本步骤。", keys: ["判断矩阵", "层次", "权重", "一致性"] },
      { q: "灵敏度分析在建模中的作用是什么？", keys: ["参数", "扰动", "稳健", "稳定", "变化"] },
      { q: "一篇合格的建模论文摘要应包含哪些要素？", keys: ["问题", "方法", "模型", "结果"] },
    ],
    algorithm: [
      { q: "动态规划解题时，状态设计的一般思路是什么？", keys: ["状态", "转移", "子问题", "阶段"] },
      { q: "Dijkstra 算法适用什么场景？核心操作是什么？", keys: ["最短路", "松弛", "非负", "贪心", "边"] },
      { q: "如何估算一份代码是否会超时？", keys: ["复杂度", "数量级", "时间", "规模"] },
    ],
    speech: [
      { q: "即兴演讲可以套用什么结构？", keys: ["观点", "例子", "结构", "结尾", "开头"] },
      { q: "上台前如何缓解紧张？", keys: ["练习", "呼吸", "准备", "模拟"] },
      { q: "一个好的演讲开头有哪些方式？", keys: ["故事", "提问", "数据", "悬念"] },
    ],
    generic: [
      { q: "接到任务后，你会如何规划备赛时间？", keys: ["计划", "时间", "阶段", "分工"] },
      { q: "你打算如何与队友协作交付？", keys: ["沟通", "分工", "文档", "例会"] },
      { q: "最终成果打算以什么形式呈现？", keys: ["报告", "论文", "作品", "演示"] },
    ],
  };

  function pickBank(compName) {
    if (/建模|数学模型/.test(compName)) return VERIFY_BANK.modeling;
    if (/程序设计|算法|ICPC|蓝桥|代码|软件|计算机/.test(compName)) return VERIFY_BANK.algorithm;
    if (/演讲|英语|外语|口译|翻译/.test(compName)) return VERIFY_BANK.speech;
    return VERIFY_BANK.generic;
  }

  let verifyingMatchId = null;
  let verifyBank = [];

  function openVerify(matchId) {
    const match = market.matches.find((item) => item.id === matchId);
    if (!match) return;
    const team = market.teams.find((item) => item.id === match.teamId);
    const person = market.persons.find((item) => item.id === match.personId);
    verifyingMatchId = matchId;
    verifyBank = pickBank(team ? team.comp : "");
    if (verifyLead) {
      verifyLead.textContent = `被验真对象：${person ? person.nickname : "队员"} · ${team ? team.comp : ""}（AI 判卷：3 题中命中关键词 ≥2 题即通过）`;
    }
    if (verifyQuestions) {
      verifyQuestions.replaceChildren();
      verifyBank.forEach((item, index) => {
        const wrapper = document.createElement("div");
        wrapper.className = "verify-item";
        wrapper.innerHTML = `<label for="verifyQ${index + 1}"><b>Q${index + 1}</b> ${escapeHtml(item.q)}</label><textarea id="verifyQ${index + 1}" rows="3" maxlength="300" placeholder="写下你的回答……"></textarea>`;
        verifyQuestions.append(wrapper);
      });
    }
    openDialogSafe(verifyDialog);
  }

  verifyForm?.addEventListener("submit", (event) => {
    event.preventDefault();
    const match = market.matches.find((item) => item.id === verifyingMatchId);
    if (!match) return;
    const answers = verifyBank.map((item, index) => $(`#verifyQ${index + 1}`)?.value.trim() || "");
    const score = answers.filter((answer, index) => answer.length > 0 && verifyBank[index].keys.some((key) => answer.includes(key))).length;
    if (verifySubmitBtn) {
      verifySubmitBtn.disabled = true;
      verifySubmitBtn.textContent = "AI 判卷中…";
    }
    window.setTimeout(() => {
      if (verifySubmitBtn) {
        verifySubmitBtn.disabled = false;
        verifySubmitBtn.textContent = "交卷";
      }
      if (score >= 2) {
        match.verified = "pass";
        saveMarket();
        renderMarket();
        verifyDialog?.close();
        showToast(`验真通过（3 题中对 ${score} 题）—— AI 正在生成《赛博契约》`);
        window.setTimeout(() => openContract(match.id), reduceMotion.matches ? 60 : 260);
      } else {
        match.verified = "fail";
        saveMarket();
        renderMarket();
        verifyDialog?.close();
        showToast(`验真未通过（3 题中仅对 ${score} 题）—— 如发现能力或履历造假，可在组队卡发起「举报造假」`);
      }
    }, reduceMotion.matches ? 120 : 700);
  });

  /* ---- m18: 能力自测 / 组队偏好 / 赛后互评 ---- */
  const SKILL_DIMS = [
    { key: "modeling", label: "建模" },
    { key: "coding", label: "编程" },
    { key: "paper", label: "论文" },
    { key: "speech", label: "演讲" },
    { key: "coord", label: "协调" },
  ];
  const PEER_NEGATIVE_TAGS = ["拖延", "失联"];
  const skillTestDialog = $("#skillTestDialog");
  const peerReviewDialog = $("#peerReviewDialog");

  function renderSkillTestState() {
    const stateEl = $("#skillTestState");
    if (!stateEl) return;
    const profile = readProfile();
    if (!profile.skillTest || !profile.skillTest.dims) {
      stateEl.textContent = "未测评";
      return;
    }
    const strong = SKILL_DIMS.filter((dim) => profile.skillTest.dims[dim.key]).map((dim) => dim.label);
    stateEl.textContent = strong.length ? "已测评 · 擅长 " + strong.join("、") : "已测评 · 五维待补强";
  }

  const skillTestForm = $("#skillTestForm");
  skillTestForm?.addEventListener("submit", (event) => {
    event.preventDefault();
    const answers = SKILL_DIMS.map((dim, index) => skillTestForm.querySelector('input[name="skq' + (index + 1) + '"]:checked'));
    const missing = answers.filter((input) => !input).length;
    if (missing > 0) {
      showToast("还有 " + missing + " 题没答，答完再交卷");
      return;
    }
    const dims = {};
    SKILL_DIMS.forEach((dim, index) => { dims[dim.key] = answers[index].value === "1"; });
    const profile = readProfile();
    profile.skillTest = { dims, at: new Date().toISOString() };
    writeStore(PROFILE_KEY, profile);
    skillTestDialog?.close();
    renderSkillTestState();
    renderMarket();
    const strong = SKILL_DIMS.filter((dim) => dims[dim.key]).map((dim) => dim.label);
    showToast("能力画像已生成：擅长 " + (strong.length ? strong.join("、") : "（继续加油）") + "，市场已为你标记互补队友");
  });

  function openSkillTest() {
    renderSkillTestState();
    openDialogSafe(skillTestDialog);
  }

  const skillTestBtn = $("#skillTestBtn");
  skillTestBtn?.addEventListener("click", openSkillTest);
  bindKeyboardClick(skillTestBtn);

  let peerReviewMatchId = null;
  let peerReviewStarsValue = 0;
  const peerReviewStarsEl = $("#peerReviewStars");
  const peerReviewTarget = $("#peerReviewTarget");

  function paintPeerReviewStars() {
    if (!peerReviewStarsEl) return;
    Array.from(peerReviewStarsEl.querySelectorAll(".star-btn")).forEach((btn) => {
      const on = Number(btn.dataset.star) <= peerReviewStarsValue;
      btn.classList.toggle("is-on", on);
      btn.textContent = on ? "★" : "☆";
    });
  }

  function openPeerReview(matchId) {
    const match = market.matches.find((item) => item.id === matchId);
    if (!match || match.status !== "contracted") return;
    const team = market.teams.find((item) => item.id === match.teamId);
    const person = market.persons.find((item) => item.id === match.personId);
    peerReviewMatchId = matchId;
    peerReviewStarsValue = 0;
    paintPeerReviewStars();
    if (peerReviewTarget) {
      peerReviewTarget.textContent = "评价对象：" + (person ? person.nickname : "队友") + " · " + (team ? team.comp : "未知赛事") + " · 匿名互评计入对方主页";
    }
    peerReviewDialog?.querySelectorAll("#peerReviewTags .chip-btn").forEach((btn) => btn.classList.remove("is-on"));
    const noteInput = $("#peerReviewNote");
    if (noteInput) noteInput.value = "";
    openDialogSafe(peerReviewDialog);
  }

  peerReviewStarsEl?.addEventListener("click", (event) => {
    const btn = event.target.closest(".star-btn");
    if (!btn) return;
    peerReviewStarsValue = Number(btn.dataset.star);
    paintPeerReviewStars();
  });

  $("#peerReviewTags")?.addEventListener("click", (event) => {
    const btn = event.target.closest(".chip-btn");
    if (!btn) return;
    btn.classList.toggle("is-on");
  });

  $("#profilePrefsGroup")?.addEventListener("click", (event) => {
    const btn = event.target.closest(".chip-btn");
    if (!btn) return;
    btn.classList.toggle("is-on");
  });

  const peerReviewForm = $("#peerReviewForm");
  peerReviewForm?.addEventListener("submit", (event) => {
    event.preventDefault();
    const match = market.matches.find((item) => item.id === peerReviewMatchId);
    if (!match || match.status !== "contracted") return;
    if (!peerReviewStarsValue) {
      showToast("先点星打分，再提交互评");
      return;
    }
    const tags = Array.from(peerReviewDialog.querySelectorAll("#peerReviewTags .chip-btn.is-on")).map((btn) => btn.dataset.tag);
    const note = ($("#peerReviewNote")?.value || "").trim();
    market.evaluations = market.evaluations || [];
    market.evaluations.push({ matchId: match.id, personId: match.personId, stars: peerReviewStarsValue, tags, note, at: new Date().toISOString() });
    const person = market.persons.find((item) => item.id === match.personId);
    if (person) {
      const reviews = person.reviews || { count: 0, avg: 0 };
      reviews.avg = Number(((reviews.avg * reviews.count + peerReviewStarsValue) / (reviews.count + 1)).toFixed(1));
      reviews.count += 1;
      person.reviews = reviews;
    }
    const negative = tags.some((tag) => PEER_NEGATIVE_TAGS.includes(tag));
    if (peerReviewStarsValue >= 4 && !negative && person) {
      if (person.credit < 100) {
        person.credit = Math.min(100, person.credit + 2);
        showToast("互评已记录 · 信用 +2（连续好评会持续累积）");
      } else {
        showToast("满分好评已记录 · 对方信用已满分");
      }
    } else if (peerReviewStarsValue >= 4 && !negative) {
      showToast("好评已记录");
    } else {
      showToast("匿名存档；若确有造假请走「举报造假」提交证据");
    }
    saveMarket();
    renderMarket();
    peerReviewDialog?.close();
  });

  renderSkillTestState();

  function buildContract(match) {
    const team = market.teams.find((item) => item.id === match.teamId);
    const person = market.persons.find((item) => item.id === match.personId);
    return {
      no: `HT-2026-${Math.floor(1000 + Math.random() * 9000)}`,
      teamName: team ? team.teamName : "—",
      leader: team ? team.leader : "—",
      member: person ? person.nickname : "—",
      comp: team ? team.comp : "—",
      role: team ? team.needRole : "—",
      signedAt: new Date().toISOString(),
    };
  }

  function openContract(matchId) {
    const match = market.matches.find((item) => item.id === matchId);
    if (!match) return;
    if (!match.contract) match.contract = buildContract(match);
    const info = match.contract;
    if (contractBody) {
      contractBody.innerHTML = `
        <h3>《赛博契约》</h3>
        <p class="contract-no">契约编号：${escapeHtml(info.no)}</p>
        <dl class="contract-meta">
          <div><dt>甲方（队伍 / 队长）</dt><dd>${escapeHtml(info.teamName)} · ${escapeHtml(info.leader)}</dd></div>
          <div><dt>乙方（队员）</dt><dd>${escapeHtml(info.member)}</dd></div>
          <div><dt>目标赛事</dt><dd>${escapeHtml(info.comp)}</dd></div>
          <div><dt>认领职责</dt><dd>${escapeHtml(info.role)}</dd></div>
          <div><dt>生成时间</dt><dd>${escapeHtml(info.signedAt.slice(0, 16).replace("T", " "))}</dd></div>
        </dl>
        <ol class="contract-terms">
          <li><b>诚信条款</b>：双方确认彼此提供的年级、技能与履历信息真实有效；如有造假，守约方有权立即终止合作并向平台举报。</li>
          <li><b>分工承诺</b>：乙方认领上述职责并按队长排期交付；甲方承诺贡献与署名如实分配。</li>
          <li><b>线下考核</b>：双方同意通过线下测试 / 面谈完成相互考核，考核记录作为争议时的仲裁依据。</li>
          <li><b>保密条款</b>：队内方案、数据与代码不得外传，赛事结束后按约定处置。</li>
          <li><b>违约责任</b>：任何一方被查实造假的，平台将扣除其 30 分信用分并在全站打红标，情节严重者列入信用公示。</li>
        </ol>
        <p class="contract-note">本契约由 AI 依据平台《风控与信用规则》生成，签署即视为双方接受上述全部条款。</p>
        ${match.status === "contracted" ? `
        <div class="contract-share" id="contractShareBlock">
          <p class="share-hint">🏆 组队已生效 —— 生成带编号的分享卡，让承诺可传播、可验证：</p>
          <div class="share-actions">
            <button class="primary-button" type="button" data-share-card="${match.id}">生成分享卡 PNG</button>
            <button class="ghost-button" type="button" data-verify-link="${match.id}">复制验证链接</button>
          </div>
          <p class="share-tip">验证链接形如 <code>#contract/${escapeHtml(info.no)}</code>，在任何设备打开即见「验证有效」页。</p>
        </div>` : ""}`;
    }
    if (signContractBtn) {
      const contracted = match.status === "contracted";
      signContractBtn.disabled = contracted;
      signContractBtn.textContent = contracted ? "已签署 ✓" : "签署契约 · 组队成功";
      signContractBtn.dataset.matchId = match.id;
    }
    openDialogSafe(contractDialog);
  }

  signContractBtn?.addEventListener("click", () => {
    const match = market.matches.find((item) => item.id === signContractBtn.dataset.matchId);
    if (!match || match.status === "contracted") return;
    match.status = "contracted";
    saveMarket();
    renderMarket();
    openContract(match.id);
    showToast("《赛博契约》已签署 · 组队成功！点击「生成分享卡」传播你们的组队承诺");
  });

  /* ---- 模块17：契约分享卡（canvas → PNG） ---- */
  function drawContractShareCard(match) {
    const info = match.contract;
    const canvas = document.createElement("canvas");
    canvas.width = 720;
    canvas.height = 1010;
    const ctx = canvas.getContext("2d");
    if (!ctx) return null;

    ctx.fillStyle = "#f6f2ea";
    ctx.fillRect(0, 0, 720, 1010);
    ctx.strokeStyle = "#2b2620";
    ctx.lineWidth = 4;
    ctx.strokeRect(18, 18, 684, 974);
    ctx.lineWidth = 1.5;
    ctx.strokeRect(30, 30, 660, 950);

    ctx.textAlign = "center";
    ctx.fillStyle = "#cf3040";
    ctx.font = "700 20px Arial";
    ctx.fillText("HUBU COMPETITION CLUB · CYBER CONTRACT", 360, 98);

    ctx.fillStyle = "#2b2620";
    ctx.font = "700 54px 'Microsoft YaHei', sans-serif";
    ctx.fillText("《赛博契约》", 360, 174);

    ctx.save();
    ctx.translate(598, 148);
    ctx.rotate((6 * Math.PI) / 180);
    ctx.fillStyle = "#cf3040";
    ctx.fillRect(-46, -46, 92, 92);
    ctx.fillStyle = "#ffffff";
    ctx.font = "700 26px Arial";
    ctx.fillText("HUBU", 0, 10);
    ctx.restore();

    ctx.fillStyle = "#cf3040";
    ctx.font = "700 40px 'Courier New', monospace";
    ctx.fillText(String(info.no), 360, 252);

    ctx.strokeStyle = "#8a8274";
    ctx.lineWidth = 2;
    ctx.setLineDash([10, 8]);
    ctx.beginPath();
    ctx.moveTo(80, 292);
    ctx.lineTo(640, 292);
    ctx.stroke();
    ctx.setLineDash([]);

    const rows = [
      ["甲方（队伍 / 队长）", String(info.teamName) + " · " + String(info.leader)],
      ["乙方（队员）", String(info.member)],
      ["目标赛事", String(info.comp)],
      ["认领职责", String(info.role)],
      ["签署时间", String(info.signedAt).slice(0, 16).replace("T", " ")],
    ];
    ctx.textAlign = "left";
    let y = 352;
    rows.forEach((entry) => {
      ctx.fillStyle = "#8a8274";
      ctx.font = "22px 'Microsoft YaHei', sans-serif";
      ctx.fillText(entry[0], 80, y);
      ctx.fillStyle = "#2b2620";
      ctx.font = "700 27px 'Microsoft YaHei', sans-serif";
      ctx.fillText(entry[1].slice(0, 21), 80, y + 38);
      y += 94;
    });

    ctx.strokeStyle = "#8a8274";
    ctx.setLineDash([10, 8]);
    ctx.beginPath();
    ctx.moveTo(80, y - 6);
    ctx.lineTo(640, y - 6);
    ctx.stroke();
    ctx.setLineDash([]);

    ctx.textAlign = "center";
    ctx.fillStyle = "#2b2620";
    ctx.font = "24px 'Microsoft YaHei', sans-serif";
    ctx.fillText("双方承诺信息真实有效 · 被查实造假", 360, y + 44);
    ctx.fillText("即扣 30 分信用分并全站红标", 360, y + 80);

    ctx.fillStyle = "#cf3040";
    ctx.font = "700 28px 'Microsoft YaHei', sans-serif";
    ctx.fillText("打开验证链接 / 输入编号即可验真", 360, 918);
    ctx.fillStyle = "#8a8274";
    ctx.font = "18px Arial";
    ctx.fillText("湖北大学竞赛交流平台 · HACKATHON 2026", 360, 952);
    return canvas;
  }

  contractBody?.addEventListener("click", (event) => {
    const button = event.target.closest("button");
    if (!button) return;
    if (button.dataset.shareCard) {
      const match = market.matches.find((item) => item.id === button.dataset.shareCard);
      if (!match || !match.contract) return;
      try {
        const canvas = drawContractShareCard(match);
        if (!canvas) throw new Error("canvas unavailable");
        const dataUrl = canvas.toDataURL("image/png");
        const link = document.createElement("a");
        link.href = dataUrl;
        link.download = "赛博契约-" + match.contract.no + ".png";
        document.body.append(link);
        link.click();
        link.remove();
        showToast("分享卡已生成：赛博契约-" + match.contract.no + ".png");
      } catch (error) {
        showToast("当前环境不支持画布导出，请用 Chrome / Edge 打开平台再试");
      }
      return;
    }
    if (button.dataset.verifyLink) {
      const match = market.matches.find((item) => item.id === button.dataset.verifyLink);
      if (!match || !match.contract) return;
      const url = window.location.href.split("#")[0] + "#contract/" + encodeURIComponent(match.contract.no);
      if (navigator.clipboard && navigator.clipboard.writeText) {
        navigator.clipboard.writeText(url).then(
          () => showToast("验证链接已复制：#contract/" + match.contract.no),
          () => showToast("验证链接：" + url)
        );
      } else {
        showToast("验证链接：" + url);
      }
      return;
    }
  });

  let reportingMatchId = null;

  function openReport(matchId) {
    const match = market.matches.find((item) => item.id === matchId);
    if (!match) return;
    const team = market.teams.find((item) => item.id === match.teamId);
    const person = market.persons.find((item) => item.id === match.personId);
    reportingMatchId = matchId;
    if (reportLead) {
      reportLead.textContent = `被举报人：${person ? person.nickname : "—"}（${team ? team.teamName : "—"} · ${team ? team.comp : "—"}）`;
    }
    if (reportEvidence) reportEvidence.value = "";
    openDialogSafe(reportDialog);
  }

  function applyPenalty(report) {
    const person = market.persons.find((item) => item.id === report.personId);
    if (!person) return;
    person.credit = Math.max(0, person.credit - 30);
    person.redMarked = true;
    report.appliedPenalty = true;
  }

  reportSubmitBtn?.addEventListener("click", () => {
    const match = market.matches.find((item) => item.id === reportingMatchId);
    if (!match) return;
    const evidence = reportEvidence ? reportEvidence.value.trim() : "";
    if (evidence.length < 20) {
      showToast("证据太简短：请粘贴至少 20 字的测试聊天记录或证据文本");
      return;
    }
    const signals = [
      /截图|聊天记录|对话|记录/.test(evidence),
      /题目|问题|考了|问了|测试|验真|问答|考核/.test(evidence),
      /\d{4}\s*年|\d{1,2}\s*月|\d{1,2}\s*日|\d{1,2}[:：]\d{2}/.test(evidence),
      /他说|她说|对方|我方|“|”|"|'/.test(evidence),
      /不会|答不上|答不出|编造|造假|抄袭|冒充|雷同|完全不懂|说不清/.test(evidence),
    ].filter(Boolean).length;
    reportDialog?.close();
    const report = {
      id: uid("r"),
      matchId: match.id,
      personId: match.personId,
      evidence,
      verdict: "",
      screening: "",
      appeal: false,
      appliedPenalty: false,
      createdAt: new Date().toISOString(),
    };
    if (signals >= 4) {
      report.verdict = "active";
      report.screening = "充分";
      market.reports.push(report);
      applyPenalty(report);
      saveMarket();
      renderMarket();
      showToast(`AI 初筛：证据充分（${signals}/5 信号）· 举报已生效，扣除 30 分信用分并全站打红标`);
    } else if (signals >= 2) {
      report.verdict = "pending";
      report.screening = "存疑";
      market.reports.push(report);
      saveMarket();
      renderMarket();
      showToast(`AI 初筛：证据存疑（${signals}/5 信号）· 已转入人工审核队列（Pending）`);
    } else {
      showToast(`AI 初筛：证据不足（${signals}/5 信号）· 举报未予受理，请补充更具体的证据`);
    }
  });

  /* ---- 事件委托：市场 / 风控 / 反馈类型 ---- */
  document.body.addEventListener("click", (event) => {
    const button = event.target.closest("button");
    if (!button) return;

    if (button.dataset.peerReview) {
      openPeerReview(button.dataset.peerReview);
      return;
    }
    if (button.dataset.offer) {
      startOffer(button.dataset.offer);
      return;
    }
    if (button.dataset.apply) {
      startApply(button.dataset.apply);
      return;
    }
    if (button.dataset.accept) {
      acceptApplication(button.dataset.accept);
      return;
    }
    if (button.dataset.decline) {
      declineApplication(button.dataset.decline);
      return;
    }
    if (button.dataset.verify) {
      openVerify(button.dataset.verify);
      return;
    }
    if (button.dataset.contract) {
      openContract(button.dataset.contract);
      return;
    }
    if (button.dataset.trust) {
      const match = market.matches.find((item) => item.id === button.dataset.trust);
      if (!match) return;
      const person = market.persons.find((item) => item.id === match.personId);
      match.verified = "trusted";
      saveMarket();
      renderMarket();
      showToast("高信用成员（信用 " + (person ? person.credit : "—") + "）· 免验真通道已开启，直接进入签约");
      openContract(match.id);
      return;
    }
    if (button.dataset.report) {
      openReport(button.dataset.report);
      return;
    }
    if (button.dataset.appeal) {
      const report = market.reports.find((item) => item.personId === button.dataset.appeal && item.verdict === "active");
      if (!report) return;
      report.verdict = "pending";
      report.appeal = true;
      saveMarket();
      renderMarket();
      showToast("申诉已提交 · case 已转入人工审核队列复核");
      return;
    }
    if (button.dataset.reviewPass) {
      const report = market.reports.find((item) => item.id === button.dataset.reviewPass);
      if (!report || report.verdict !== "pending") return;
      report.verdict = "active";
      applyPenalty(report);
      saveMarket();
      renderMarket();
      showToast("人工审核通过：已扣除被举报人 30 分信用分，全站打红标");
      return;
    }
    if (button.dataset.reviewReject) {
      const report = market.reports.find((item) => item.id === button.dataset.reviewReject);
      if (!report || report.verdict !== "pending") return;
      report.verdict = "dismissed";
      if (report.appliedPenalty) {
        const person = market.persons.find((item) => item.id === report.personId);
        if (person) {
          person.credit = Math.min(100, person.credit + 30);
          person.redMarked = market.reports.some((item) => item.id !== report.id && item.personId === person.id && item.verdict === "active");
        }
      }
      saveMarket();
      renderMarket();
      showToast("已驳回该举报：被举报人信用恢复正常");
      return;
    }
    if (button.dataset.fbType) {
      $$("[data-fb-type]").forEach((pill) => pill.classList.toggle("is-active", pill === button));
      feedbackType = button.dataset.fbType;
      return;
    }
  });

  /* ---- 模块5：意见反馈箱 ---- */
  let feedbackItems = readStore(FEEDBACK_KEY, []);
  let feedbackType = FEEDBACK_TYPES[0];

  function renderFeedbackPanel() {
    if (feedbackCount) {
      feedbackCount.textContent = `已收录 ${feedbackItems.length} 条反馈（本地 Mock 数据）`;
    }
    if (!feedbackRecent) return;
    feedbackRecent.replaceChildren();
    if (!feedbackItems.length) {
      feedbackRecent.innerHTML = '<p class="market-empty">还没有反馈记录，第一条等你来写。</p>';
      return;
    }
    feedbackItems.slice(-5).reverse().forEach((item) => {
      const row = document.createElement("p");
      row.className = "feedback-row";
      row.textContent = `【${item.type}】${item.text.slice(0, 40)}${item.text.length > 40 ? "…" : ""} · ${String(item.createdAt).slice(0, 10)}`;
      feedbackRecent.append(row);
    });
  }

  feedbackFab?.addEventListener("click", () => {
    renderFeedbackPanel();
    openDialogSafe(feedbackDialog);
  });

  feedbackSubmitBtn?.addEventListener("click", () => {
    const text = feedbackText ? feedbackText.value.trim() : "";
    if (!text) {
      showToast("写点什么再提交吧");
      feedbackText?.focus();
      return;
    }
    const id = `FB-${String(feedbackItems.length + 1).padStart(3, "0")}`;
    feedbackItems.push({
      id,
      type: feedbackType,
      text,
      contact: feedbackContact ? feedbackContact.value.trim() : "",
      createdAt: new Date().toISOString(),
    });
    writeStore(FEEDBACK_KEY, feedbackItems);
    if (feedbackText) feedbackText.value = "";
    if (feedbackContact) feedbackContact.value = "";
    renderFeedbackPanel();
    showToast(`感谢反馈！已写入本地 Mock 数据（#${id}）`);
  });

  /* ---- 初始化 ---- */
  const compOptions = $("#compOptions");
  if (compOptions && typeof COMPETITIONS !== "undefined") {
    COMPETITIONS.forEach((comp) => {
      const option = document.createElement("option");
      option.value = comp.name;
      compOptions.append(option);
    });
  }
  /* ---- 模块17：契约验证页（#contract/编号） ---- */
  const contractVerifyDialog = $("#contractVerifyDialog");
  const contractVerifyBody = $("#contractVerifyBody");

  function openContractVerifyRoute() {
    const matched = /^#contract\/(.+)$/.exec(window.location.hash);
    if (!matched) return false;
    const no = decodeURIComponent(matched[1]).trim();
    const record = market.matches.find((item) => item.contract && item.contract.no === no);
    if (!contractVerifyBody) return false;
    if (record) {
      const info = record.contract;
      const signed = record.status === "contracted";
      contractVerifyBody.innerHTML = `
        <div class="verify-card is-valid">
          <p class="verify-badge">✓ 验证有效</p>
          <p class="verify-no">契约编号：${escapeHtml(info.no)}</p>
          <dl class="contract-meta">
            <div><dt>甲方（队伍 / 队长）</dt><dd>${escapeHtml(info.teamName)} · ${escapeHtml(info.leader)}</dd></div>
            <div><dt>乙方（队员）</dt><dd>${escapeHtml(info.member)}</dd></div>
            <div><dt>目标赛事</dt><dd>${escapeHtml(info.comp)}</dd></div>
            <div><dt>认领职责</dt><dd>${escapeHtml(info.role)}</dd></div>
            <div><dt>生成时间</dt><dd>${escapeHtml(info.signedAt.slice(0, 16).replace("T", " "))}</dd></div>
          </dl>
          <p class="verify-status">${signed ? "✓ 契约已签署 · 组队生效" : "⏳ 契约处于草案状态 · 尚未签署"}</p>
        </div>
        <p class="verify-note">该编号对应本机平台内的真实契约记录；演示版数据存于 localStorage，不联网。</p>`;
    } else {
      contractVerifyBody.innerHTML = `
        <div class="verify-card is-invalid">
          <p class="verify-badge">✕ 查无此契约</p>
          <p class="verify-no">契约编号：${escapeHtml(no)}</p>
          <p>本机数据中不存在该编号的契约。可能是编号抄错，或该契约生成于别人的设备（演示版数据不联网）。</p>
        </div>`;
    }
    openDialogSafe(contractVerifyDialog);
    return true;
  }

  window.addEventListener("hashchange", openContractVerifyRoute);
  openContractVerifyRoute();

  renderMarket();
  renderFeedbackPanel();

  /* =========================================================
     Discover search + topics
     ========================================================= */

  const discoverSearch = $("#discoverSearch");
  const topicCards = $$(".topic-card");
  const hotItems = $$(".hot-item");
  const hotList = $("#hotList");
  const discoverEmpty = $("#discoverEmpty");
  const rankingSection = $(".ranking-section");

  function filterDiscover() {
    const query = discoverSearch?.value.trim().toLowerCase() || "";
    let visibleTopics = 0;
    let visibleHot = 0;

    topicCards.forEach((card) => {
      const match = !query || card.textContent.toLowerCase().includes(query);
      card.hidden = !match;
      if (match) visibleTopics += 1;
    });

    hotItems.forEach((item) => {
      const match = !query || item.textContent.toLowerCase().includes(query);
      item.hidden = !match;
      if (match) visibleHot += 1;
    });

    if (discoverEmpty) {
      discoverEmpty.hidden = !(query && visibleTopics === 0 && visibleHot === 0);
    }
    if (rankingSection) {
      rankingSection.hidden = Boolean(query) && visibleHot === 0;
    }
    if (hotList) {
      hotList.hidden = visibleHot === 0;
    }
  }

  discoverSearch?.addEventListener("input", filterDiscover);

  topicCards.forEach((card) => {
    card.addEventListener("click", () => {
      const topic = card.dataset.topic || "";
      if (!topic) return;

      targetInput.value = topic;
      targetInput.dispatchEvent(new Event("input", { bubbles: true }));
      savePreferences();
      revealPersonalization();
      setView("home");
      scrollToFeed();
      showToast(`已把「${topic}」设为你的方向，去交流广场看看`);
    });
  });

  /* =========================================================
     Profile shortcuts
     ========================================================= */

  const profileEditDialog = $("#profileEditDialog");
  const profileForm = $("#profileForm");

  function openProfileEditor() {
    const profile = readProfile();
    if (profileForm) {
      const nickname = $("#profileNickname");
      const avatarSelect = $("#profileAvatarSelect");
      const college = $("#profileCollege");
      const major = $("#profileMajor");
      const bio = $("#profileBio");
      const contact = $("#profileContact");
      if (nickname) nickname.value = profile.nickname;
      if (avatarSelect) avatarSelect.value = profile.avatarEmoji || "🌸";
      if (college) college.value = profile.college;
      if (major) major.value = profile.major;
      if (bio) bio.value = profile.bio;
      if (contact) contact.value = profile.contact;
      $$("#profilePrefsGroup .chip-btn").forEach((btn) => {
        btn.classList.toggle("is-on", (profile.prefs || []).includes(btn.dataset.pref));
      });
    }
    openDialogSafe(profileEditDialog);
  }

  profileForm?.addEventListener("submit", (event) => {
    event.preventDefault();
    const val = (selector) => ($(selector)?.value ?? "").trim();
    const previous = readProfile();
    const next = {
      ...previous,
      nickname: val("#profileNickname"),
      avatarEmoji: $("#profileAvatarSelect")?.value || "🌸",
      college: val("#profileCollege"),
      major: val("#profileMajor"),
      bio: val("#profileBio"),
      contact: val("#profileContact"),
      prefs: $$("#profilePrefsGroup .chip-btn.is-on").map((btn) => btn.dataset.pref),
    };
    writeStore(PROFILE_KEY, next);
    renderProfileCard();
    updateProfileCompletion();
    renderSettings();
    renderMarket();
    profileEditDialog?.close();
    showToast("资料已保存，学院专业已同步到个人中心");
  });

  $("#editProfileBtn")?.addEventListener("click", openProfileEditor);
  $("#completeProfileBtn")?.addEventListener("click", openProfileEditor);

  $("#notifyToggle")?.addEventListener("change", (event) => {
    writeStore(SETTINGS_KEY, { ...DEFAULT_SETTINGS, ...readStore(SETTINGS_KEY, {}), notify: event.target.checked });
    showToast(event.target.checked ? "已开启赛事情报提醒" : "已关闭赛事情报提醒");
  });

  $("#privacyToggle")?.addEventListener("change", (event) => {
    writeStore(SETTINGS_KEY, { ...DEFAULT_SETTINGS, ...readStore(SETTINGS_KEY, {}), privacy: event.target.checked });
    showToast(event.target.checked ? "已开启隐私保护" : "已关闭隐私保护（演示）");
  });

  $("#bindWechatRow")?.addEventListener("click", () => {
    const contact = readProfile().contact;
    if (contact) {
      showToast("微信已绑定：" + maskContact(contact) + "（演示数据）");
    } else {
      openProfileEditor();
      showToast("先在基础资料里填上微信号，就完成绑定啦");
    }
  });

  $("#passwordRow")?.addEventListener("click", () => {
    showToast("演示版暂不支持修改密码，正式版开放");
  });

  $("#myPostsBtn")?.addEventListener("click", () => {
    setView("home");
    window.setTimeout(() => {
      const feedSection = $(".feed-section");
      if (feedSection && feedSection.scrollIntoView) {
        feedSection.scrollIntoView({ behavior: reduceMotion.matches ? "auto" : "smooth", block: "start" });
      }
    }, 80);
    showToast("这是你发布的帖子");
  });

  function gotoMarketSection(label) {
    setView("discover");
    window.setTimeout(() => {
      const marketSection = $("#marketSection");
      if (marketSection && marketSection.scrollIntoView) {
        marketSection.scrollIntoView({ behavior: reduceMotion.matches ? "auto" : "smooth", block: "start" });
      }
    }, 80);
    showToast(label);
  }

  $("#myResumeBtn")?.addEventListener("click", () => gotoMarketSection("你的简历卡片就在「双向撮合市场」"));
  $("#myTeamsBtn")?.addEventListener("click", () => gotoMarketSection("你发布的队伍都在「双向撮合市场」"));

  function bindKeyboardClick(element) {
    if (!element) return;
    element.addEventListener("keydown", (event) => {
      if (event.key !== "Enter" && event.key !== " ") return;
      event.preventDefault();
      element.click();
    });
  }

  bindKeyboardClick($("#myPostsBtn"));
  bindKeyboardClick($("#myResumeBtn"));
  bindKeyboardClick($("#myTeamsBtn"));
  bindKeyboardClick($("#bindWechatRow"));
  bindKeyboardClick($("#passwordRow"));

  renderProfileCard();
  updateProfileCompletion();
  renderSettings();
  syncMyPostCount();

  /* =========================================================
     Modals
     ========================================================= */

  function syncModalState() {
    const anyOpen = Boolean(document.querySelector("dialog[open]"));
    document.body.classList.toggle("modal-open", anyOpen);
  }

  $$("dialog").forEach((dialog) => {
    dialog.addEventListener("close", syncModalState);
    dialog.addEventListener("click", (event) => {
      if (event.target === dialog) dialog.close();
    });
  });

  $$("[data-close-dialog]").forEach((button) => {
    button.addEventListener("click", () => {
      button.closest("dialog")?.close();
    });
  });

  // The native dialog handles Escape itself; keep the document state in sync.
  syncModalState();
})();
