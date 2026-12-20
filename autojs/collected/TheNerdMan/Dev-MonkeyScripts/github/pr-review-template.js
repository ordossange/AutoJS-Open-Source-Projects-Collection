// ==UserScript==
// @name         GitHub PR Review Template Button
// @namespace    https://github.com/
// @version      1.2.2
// @match        https://github.com/*/pull/*
// @grant        none
// @author       TheNerdMan
// @description  Adds a button to quickly paste a PR review template into the comment box, with customizable content stored in localStorage. This script is designed to help reviewers quickly structure their feedback with a single click, while still allowing for customization of the template content.
// @downloadURL  https://raw.githubusercontent.com/TheNerdMan/Dev-MonkeyScripts/refs/heads/main/github/pr-review-template.js
// @supportURL   https://github.com/TheNerdMan/Dev-MonkeyScripts/issues
// @homepageURL  https://github.com/TheNerdMan/Dev-MonkeyScripts
// ==/UserScript==

(() => {
  const STORAGE_KEY = "github_pr_template";

  const DEFAULT_TEMPLATE = `## PR Review ✅ / ❌

Something something yay

---
Bugs found:
<details>
<summary>🐛 A bug that has images or videos</summary>
</details>

- 🐛
---
Suggestions:
- 💡
---
Questions:
- ❓
---
Nitpicks:
- ☝️🤓
`;

  function getTemplate() {
    return localStorage.getItem(STORAGE_KEY) || DEFAULT_TEMPLATE;
  }

  function setTemplate(template) {
    localStorage.setItem(STORAGE_KEY, template);
  }

  const REVIEW_BOX_SELECTOR =
    '[class*="ReviewMenuContent-module__CommentBoxContainer__"]';
  const EDITOR_HEADER_SELECTOR = '[class*="MarkdownEditor-module__header__"]';
  const BUTTON_CLASS = "pr-template-split-button";

  function findReviewBox() {
    return document.querySelector(REVIEW_BOX_SELECTOR);
  }

  function findCommentBox() {
    const reviewBox = findReviewBox();

    if (!reviewBox) return null;

    return reviewBox.querySelector("textarea");
  }

  function setCommentBoxValue(textarea, value) {
    const setter = Object.getOwnPropertyDescriptor(
      HTMLTextAreaElement.prototype,
      "value",
    ).set;

    setter.call(textarea, value);

    textarea.dispatchEvent(new Event("input", { bubbles: true }));
    textarea.dispatchEvent(new Event("change", { bubbles: true }));
  }

  function showToast(message) {
    const toast = document.createElement("div");
    toast.textContent = message;
    Object.assign(toast.style, {
      position: "fixed",
      top: "20px",
      right: "20px",
      backgroundColor: "#2ea44f",
      color: "white",
      padding: "10px 15px",
      borderRadius: "5px",
      boxShadow: "0 2px 8px rgba(0,0,0,0.2)",
      zIndex: 9999,
      fontFamily: "sans-serif",
      fontSize: "14px",
    });
    document.body.appendChild(toast);
    setTimeout(() => toast.remove(), 2000);
  }

  function insertTemplate() {
    const commentBox = findCommentBox();

    if (!commentBox) {
      showToast("❌ Comment box not found");
      return;
    }

    setCommentBoxValue(commentBox, getTemplate());
    showToast("✅ Template pasted");
  }

  function openSettingsModal() {
    if (document.getElementById("pr-template-modal")) return; // already open

    const modal = document.createElement("div");
    modal.id = "pr-template-modal";
    Object.assign(modal.style, {
      position: "fixed",
      top: 0,
      left: 0,
      width: "100%",
      height: "100%",
      backgroundColor: "rgba(0,0,0,0.5)",
      display: "flex",
      alignItems: "center",
      justifyContent: "center",
      zIndex: 9999,
    });

    const box = document.createElement("div");
    Object.assign(box.style, {
      backgroundColor: "#fff",
      padding: "20px",
      borderRadius: "8px",
      width: "500px",
      maxWidth: "90%",
      boxShadow: "0 4px 12px rgba(0,0,0,0.3)",
      display: "flex",
      flexDirection: "column",
    });

    const textarea = document.createElement("textarea");
    textarea.value = getTemplate();
    Object.assign(textarea.style, {
      width: "100%",
      height: "250px",
      marginBottom: "12px",
      fontFamily: "monospace",
      fontSize: "14px",
    });

    const btnContainer = document.createElement("div");
    btnContainer.style.display = "flex";
    btnContainer.style.justifyContent = "flex-end";
    btnContainer.style.gap = "8px";

    const saveBtn = document.createElement("button");
    saveBtn.textContent = "Save";
    Object.assign(saveBtn.style, {
      padding: "6px 12px",
      backgroundColor: "#2ea44f",
      color: "white",
      border: "none",
      borderRadius: "6px",
      cursor: "pointer",
    });
    saveBtn.addEventListener("click", () => {
      setTemplate(textarea.value);
      document.body.removeChild(modal);
      showToast("⚙️ Template updated");
    });

    const cancelBtn = document.createElement("button");
    cancelBtn.textContent = "Cancel";
    Object.assign(cancelBtn.style, {
      padding: "6px 12px",
      backgroundColor: "#d73a49",
      color: "white",
      border: "none",
      borderRadius: "6px",
      cursor: "pointer",
    });
    cancelBtn.addEventListener("click", () => {
      document.body.removeChild(modal);
    });

    btnContainer.appendChild(cancelBtn);
    btnContainer.appendChild(saveBtn);
    box.appendChild(textarea);
    box.appendChild(btnContainer);
    modal.appendChild(box);
    document.body.appendChild(modal);
  }

  function createSplitButton() {
    const reviewBox = findReviewBox();

    if (!reviewBox) return;

    const container = reviewBox.querySelector(EDITOR_HEADER_SELECTOR);

    if (!container) return;

    // GitHub re-renders this menu often. Never add a second copy to the same
    // header, otherwise each DOM mutation compounds the amount of work.
    if (container.querySelector(`.${BUTTON_CLASS}`)) return;

    const wrapper = document.createElement("div");
    wrapper.className = `${BUTTON_CLASS} d-flex`;
    wrapper.style.display = "inline-flex";
    wrapper.style.borderRadius = "6px";
    wrapper.style.overflow = "hidden";
    wrapper.style.fontSize = "14px";

    function styleButton(btn, minWidth) {
      btn.className =
        "prc-Button-ButtonBase-9n-Xk prc-Button-IconButton-fyge7 btn-sm";
      Object.assign(btn.style, {
        padding: "3px 0px", // GitHub-style small padding
        border: "none",
        cursor: "pointer",
        fontWeight: "bold",
        minWidth: minWidth, // optional, works for the settings ⚙ icon
        textAlign: "center",
      });
    }

    const pasteBtn = document.createElement("button");
    pasteBtn.textContent = "Paste Template";
    styleButton(pasteBtn, "6rem");
    pasteBtn.addEventListener("click", insertTemplate);

    const settingsBtn = document.createElement("button");
    settingsBtn.textContent = "⚙";
    styleButton(settingsBtn, "3rem");
    settingsBtn.addEventListener("click", openSettingsModal);

    wrapper.appendChild(pasteBtn);
    wrapper.appendChild(settingsBtn);
    container.appendChild(wrapper);
  }

  function containsReviewMenu(node) {
    if (!(node instanceof Element)) return false;

    return (
      node.matches(REVIEW_BOX_SELECTOR) ||
      node.querySelector(REVIEW_BOX_SELECTOR) !== null
    );
  }

  let scheduled = false;
  function scheduleButtonCreation() {
    if (scheduled) return;

    scheduled = true;
    requestAnimationFrame(() => {
      scheduled = false;
      createSplitButton();
    });
  }

  // GitHub renders the review menu lazily. Watch only for newly-added review
  // menus, and batch the resulting check into one animation frame.
  const observer = new MutationObserver((records) => {
    if (records.some((record) => [...record.addedNodes].some(containsReviewMenu))) {
      scheduleButtonCreation();
    }
  });

  observer.observe(document.documentElement, { childList: true, subtree: true });
  scheduleButtonCreation();
})();
