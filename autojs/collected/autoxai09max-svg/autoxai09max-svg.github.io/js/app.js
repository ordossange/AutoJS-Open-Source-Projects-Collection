(() => {
  "use strict";

  const STORAGE_KEY = "cybervault_downloads_v1";
  const config = window.SITE_CONFIG || {};
  const categories = window.CATEGORIES || [];
  const basePrograms = window.PROGRAMS || [];

  const state = {
    search: "",
    category: "all",
    os: "all",
    sort: "popular",
    localDownloads: loadDownloadCounts()
  };

  // DOM References
  const el = {
    siteName: document.getElementById("siteName"),
    siteTagline: document.getElementById("siteTagline"),
    footerSiteName: document.getElementById("footerSiteName"),
    heroBadgeText: document.getElementById("heroBadgeText"),
    heroDesc: document.getElementById("heroDesc"),
    communityLink: document.getElementById("communityLink"),
    copyrightText: document.getElementById("copyrightText"),
    heroSearch: document.getElementById("heroSearch"),
    osFilter: document.getElementById("osFilter"),
    sortSelect: document.getElementById("sortSelect"),
    categoryBar: document.getElementById("categoryBar"),
    resultMeta: document.getElementById("resultMeta"),
    programGrid: document.getElementById("programGrid"),
    emptyState: document.getElementById("emptyState"),
    resetFilterBtn: document.getElementById("resetFilterBtn"),
    spotlightContainer: document.getElementById("spotlightContainer"),
    statProgramCount: document.getElementById("statProgramCount"),
    statDownloadCount: document.getElementById("statDownloadCount"),
    modal: document.getElementById("programModal"),
    modalBody: document.getElementById("modalBody"),
    modalCloseBtn: document.getElementById("modalCloseBtn"),
    toastContainer: document.getElementById("toastContainer")
  };

  function loadDownloadCounts() {
    try {
      const raw = localStorage.getItem(STORAGE_KEY);
      return raw ? JSON.parse(raw) : {};
    } catch {
      return {};
    }
  }

  function saveDownloadCounts() {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(state.localDownloads));
    } catch {
      // Ignore storage quota / private mode errors
    }
  }

  function getDownloadCount(program) {
    return (program.downloads || 0) + (state.localDownloads[program.id] || 0);
  }

  function formatNumber(num) {
    return new Intl.NumberFormat("th-TH").format(num);
  }

  function formatSize(mb) {
    if (mb >= 1024) return `${(mb / 1024).toFixed(2)} GB`;
    return `${mb} MB`;
  }

  function escapeHtml(value) {
    return String(value ?? "")
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;")
      .replace(/'/g, "&#39;");
  }

  function safeUrl(url) {
    if (!url || typeof url !== "string") return "#";
    const trimmed = url.trim();
    if (/^(https?:\/\/|\/|\.\/)/i.test(trimmed)) return trimmed;
    return "#";
  }

  function applySiteConfig() {
    if (config.siteName) {
      document.title = `${config.siteName} — ศูนย์ดาวน์โหลดโปรแกรมสายเกมมิ่ง`;
      el.siteName.textContent = config.siteName;
      el.footerSiteName.textContent = config.siteName;
    }
    if (config.siteTagline) el.siteTagline.textContent = config.siteTagline;
    if (config.heroBadge) el.heroBadgeText.textContent = config.heroBadge;
    if (config.heroDesc) el.heroDesc.textContent = config.heroDesc;
    if (config.communityUrl) el.communityLink.href = safeUrl(config.communityUrl);
    if (config.copyright) el.copyrightText.textContent = config.copyright;
  }

  function updateStats() {
    const totalDownloads = basePrograms.reduce((sum, p) => sum + getDownloadCount(p), 0);
    el.statProgramCount.textContent = formatNumber(basePrograms.length);
    el.statDownloadCount.textContent = formatNumber(totalDownloads);
  }

  function renderSpotlight() {
    const featured = basePrograms.find((p) => p.featured) || basePrograms[0];
    if (!featured) return;

    el.spotlightContainer.innerHTML = `
      <span class="spotlight-label">★ FEATURED PICK</span>
      <div class="spotlight-head">
        <div class="app-icon" style="background: ${escapeHtml(featured.accent)}">
          ${escapeHtml(featured.shortCode)}
        </div>
        <div>
          <h3 class="spotlight-title">${escapeHtml(featured.name)}</h3>
          <span class="app-ver">${escapeHtml(featured.version)} • ${escapeHtml(featured.categoryLabel)}</span>
        </div>
      </div>
      <p class="card-desc">${escapeHtml(featured.shortDesc)}</p>
      <div class="spotlight-meta">
        <span>ขนาด ${escapeHtml(formatSize(featured.sizeMB))}</span>
        <span>${escapeHtml(featured.os.join(" / "))}</span>
        <span>โหลดแล้ว ${escapeHtml(formatNumber(getDownloadCount(featured)))}</span>
      </div>
      <div class="spotlight-actions">
        <button type="button" class="btn btn-ghost" data-action="detail" data-id="${escapeHtml(featured.id)}">
          รายละเอียด
        </button>
        <a href="${escapeHtml(safeUrl(featured.downloadUrl))}" target="_blank" rel="noopener noreferrer"
           class="btn btn-cyber" data-action="download" data-id="${escapeHtml(featured.id)}">
          ดาวน์โหลดเลย
        </a>
      </div>
    `;
  }

  function renderCategories() {
    const counts = { all: basePrograms.length };
    basePrograms.forEach((p) => {
      counts[p.category] = (counts[p.category] || 0) + 1;
    });

    el.categoryBar.innerHTML = categories
      .map((cat) => {
        const activeClass = state.category === cat.id ? "active" : "";
        return `
          <button
            type="button"
            role="tab"
            aria-selected="${state.category === cat.id}"
            class="cat-chip ${activeClass}"
            data-category="${escapeHtml(cat.id)}"
          >
            <span>${escapeHtml(cat.label)}</span>
            <span class="cat-count">${counts[cat.id] || 0}</span>
          </button>
        `;
      })
      .join("");
  }

  function getFilteredPrograms() {
    const q = state.search.trim().toLowerCase();

    const filtered = basePrograms.filter((p) => {
      if (state.category !== "all" && p.category !== state.category) return false;
      if (state.os !== "all" && !p.os.includes(state.os)) return false;

      if (q) {
        const haystack = [
          p.name,
          p.shortCode,
          p.shortDesc,
          p.categoryLabel,
          p.version,
          ...(p.os || []),
          ...(p.highlights || [])
        ]
          .join(" ")
          .toLowerCase();
        return haystack.includes(q);
      }
      return true;
    });

    filtered.sort((a, b) => {
      switch (state.sort) {
        case "newest":
          return new Date(b.updatedAt) - new Date(a.updatedAt);
        case "size-asc":
          return a.sizeMB - b.sizeMB;
        case "name-asc":
          return a.name.localeCompare(b.name);
        case "popular":
        default:
          return getDownloadCount(b) - getDownloadCount(a);
      }
    });

    return filtered;
  }

  function renderBadge(badge) {
    if (!badge) return "";
    const cls = badge.toUpperCase() === "HOT" ? "badge-hot" : "badge-new";
    return `<span class="badge-tag ${cls}">${escapeHtml(badge)}</span>`;
  }

  function renderGrid() {
    const list = getFilteredPrograms();
    el.resultMeta.textContent = `แสดง ${list.length} จาก ${basePrograms.length} โปรแกรม`;

    if (list.length === 0) {
      el.programGrid.innerHTML = "";
      el.emptyState.classList.remove("hidden");
      return;
    }

    el.emptyState.classList.add("hidden");
    el.programGrid.innerHTML = list
      .map((p) => {
        const dlCount = formatNumber(getDownloadCount(p));
        return `
          <article class="program-card">
            <div class="card-top">
              <div class="app-identity">
                <div class="app-icon" style="background: ${escapeHtml(p.accent)}">
                  ${escapeHtml(p.shortCode)}
                </div>
                <div>
                  <h3 class="app-title">${escapeHtml(p.name)}</h3>
                  <span class="app-ver">${escapeHtml(p.version)}</span>
                </div>
              </div>
              <div class="card-badges">
                ${renderBadge(p.badge)}
                ${p.verified ? '<span class="badge-tag badge-verified">✓ SAFE</span>' : ""}
              </div>
            </div>

            <p class="card-desc">${escapeHtml(p.shortDesc)}</p>

            <div class="card-specs">
              <span class="spec-pill">${escapeHtml(p.categoryLabel)}</span>
              <span class="spec-pill">${escapeHtml(formatSize(p.sizeMB))}</span>
              <span class="spec-pill">${escapeHtml(p.os.join(" / "))}</span>
            </div>

            <div class="card-footer">
              <span class="dl-counter">ดาวน์โหลด <strong>${dlCount}</strong></span>
              <div class="card-actions">
                <button type="button" class="btn btn-sm btn-ghost" data-action="detail" data-id="${escapeHtml(p.id)}">
                  รายละเอียด
                </button>
                <a href="${escapeHtml(safeUrl(p.downloadUrl))}" target="_blank" rel="noopener noreferrer"
                   class="btn btn-sm btn-cyber" data-action="download" data-id="${escapeHtml(p.id)}">
                  ดาวน์โหลด
                </a>
              </div>
            </div>
          </article>
        `;
      })
      .join("");
  }

  function openDetailModal(programId) {
    const p = basePrograms.find((item) => item.id === programId);
    if (!p) return;

    const mirrorsHtml = (p.mirrors || [])
      .map(
        (m) => `
          <a href="${escapeHtml(safeUrl(m.url))}" target="_blank" rel="noopener noreferrer"
             class="btn btn-sm btn-ghost" data-action="download" data-id="${escapeHtml(p.id)}">
            ${escapeHtml(m.label)} ↗
          </a>
        `
      )
      .join("");

    const highlightsHtml = (p.highlights || [])
      .map((item) => `<li>${escapeHtml(item)}</li>`)
      .join("");

    el.modalBody.innerHTML = `
      <div class="modal-head">
        <div class="app-icon" style="background: ${escapeHtml(p.accent)}">
          ${escapeHtml(p.shortCode)}
        </div>
        <div>
          <h3 id="modalTitle" class="spotlight-title">${escapeHtml(p.name)}</h3>
          <span class="app-ver">
            ${escapeHtml(p.version)} • อัปเดต ${escapeHtml(p.updatedAt)} • ${escapeHtml(formatSize(p.sizeMB))}
          </span>
        </div>
      </div>

      <p class="card-desc">${escapeHtml(p.shortDesc)}</p>

      <div class="card-specs">
        <span class="spec-pill">หมวดหมู่: ${escapeHtml(p.categoryLabel)}</span>
        <span class="spec-pill">ระบบ: ${escapeHtml(p.os.join(", "))}</span>
        <span class="spec-pill">ยอดโหลด: ${escapeHtml(formatNumber(getDownloadCount(p)))}</span>
      </div>

      <div class="modal-section">
        <h4>จุดเด่นของโปรแกรม</h4>
        <ul class="highlights-list">${highlightsHtml}</ul>
      </div>

      <div class="modal-section">
        <h4>ความต้องการของระบบ</h4>
        <p class="card-desc" style="margin-bottom:0">${escapeHtml(p.requirements || "ไม่ระบุ")}</p>
      </div>

      <div class="modal-section">
        <h4>SHA-256 Checksum (ตรวจสอบความถูกต้องไฟล์)</h4>
        <div class="hash-box">
          <span class="hash-value">${escapeHtml(p.sha256 || "ตรวจสอบจากหน้าดาวน์โหลดทางการ (ใส่ค่า Hash เองได้ที่ data/programs.js)")}</span>
          ${
            p.sha256
              ? `<button type="button" class="btn btn-sm btn-ghost" id="copyHashBtn" data-hash="${escapeHtml(p.sha256)}">คัดลอก</button>`
              : ""
          }
        </div>
      </div>

      <div class="modal-section">
        <h4>ลิงก์ดาวน์โหลด</h4>
        <div class="spotlight-actions">
          <a href="${escapeHtml(safeUrl(p.downloadUrl))}" target="_blank" rel="noopener noreferrer"
             class="btn btn-cyber" data-action="download" data-id="${escapeHtml(p.id)}">
            ดาวน์โหลดไฟล์หลัก (${escapeHtml(formatSize(p.sizeMB))})
          </a>
        </div>
        ${mirrorsHtml ? `<div class="mirror-list">${mirrorsHtml}</div>` : ""}
      </div>
    `;

    el.modal.classList.remove("hidden");
    document.body.style.overflow = "hidden";
  }

  function closeModal() {
    el.modal.classList.add("hidden");
    document.body.style.overflow = "";
  }

  function showToast(message) {
    const toast = document.createElement("div");
    toast.className = "toast";
    toast.textContent = message;
    el.toastContainer.appendChild(toast);
    setTimeout(() => {
      toast.remove();
    }, 3200);
  }

  function handleDownloadClick(programId) {
    const p = basePrograms.find((item) => item.id === programId);
    if (!p) return;
    state.localDownloads[p.id] = (state.localDownloads[p.id] || 0) + 1;
    saveDownloadCounts();
    updateStats();
    renderSpotlight();
    renderGrid();
    showToast(`กำลังเปิดหน้าดาวน์โหลด ${p.name} (${p.version})`);
  }

  async function copyHash(hash) {
    if (!hash) return;
    try {
      await navigator.clipboard.writeText(hash);
      showToast("คัดลอกค่า SHA-256 เรียบร้อยแล้ว");
    } catch {
      showToast("คัดลอกไม่สำเร็จ กรุณาคลุมดำเพื่อคัดลอกเอง");
    }
  }

  function bindEvents() {
    el.heroSearch.addEventListener("input", (e) => {
      state.search = e.target.value;
      renderGrid();
    });

    el.osFilter.addEventListener("change", (e) => {
      state.os = e.target.value;
      renderGrid();
    });

    el.sortSelect.addEventListener("change", (e) => {
      state.sort = e.target.value;
      renderGrid();
    });

    el.categoryBar.addEventListener("click", (e) => {
      const btn = e.target.closest("[data-category]");
      if (!btn) return;
      state.category = btn.dataset.category;
      renderCategories();
      renderGrid();
    });

    el.resetFilterBtn.addEventListener("click", () => {
      state.search = "";
      state.category = "all";
      state.os = "all";
      state.sort = "popular";
      el.heroSearch.value = "";
      el.osFilter.value = "all";
      el.sortSelect.value = "popular";
      renderCategories();
      renderGrid();
    });

    // Global delegated clicks for detail & download buttons
    document.addEventListener("click", (e) => {
      const detailBtn = e.target.closest('[data-action="detail"]');
      if (detailBtn) {
        openDetailModal(detailBtn.dataset.id);
        return;
      }

      const dlLink = e.target.closest('[data-action="download"]');
      if (dlLink) {
        handleDownloadClick(dlLink.dataset.id);
        return;
      }

      const copyBtn = e.target.closest("#copyHashBtn");
      if (copyBtn) {
        copyHash(copyBtn.dataset.hash);
      }
    });

    el.modalCloseBtn.addEventListener("click", closeModal);
    el.modal.addEventListener("click", (e) => {
      if (e.target === el.modal) closeModal();
    });

    document.addEventListener("keydown", (e) => {
      if (e.key === "Escape" && !el.modal.classList.contains("hidden")) {
        closeModal();
      } else if (
        e.key === "/" &&
        document.activeElement !== el.heroSearch &&
        !/INPUT|TEXTAREA|SELECT/.test(document.activeElement?.tagName || "")
      ) {
        e.preventDefault();
        el.heroSearch.focus();
        el.heroSearch.scrollIntoView({ behavior: "smooth", block: "center" });
      }
    });
  }

  // Init
  applySiteConfig();
  updateStats();
  renderSpotlight();
  renderCategories();
  renderGrid();
  bindEvents();
})();
