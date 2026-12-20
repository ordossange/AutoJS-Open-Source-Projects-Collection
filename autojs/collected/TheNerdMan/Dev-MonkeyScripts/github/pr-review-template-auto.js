// ==UserScript==
// @name         GitHub PR Review Template Auto-Inserter
// @namespace    https://github.com/
// @version      1.1.2
// @match        https://github.com/*/pull/*
// @grant        none
// @author       TheNerdMan
// @description  Automatically inserts a PR review template into the comment box if it's empty, with customizable content stored in localStorage. This script is designed to help reviewers quickly structure their feedback without needing to click a button, while still allowing for customization of the template content.
// @downloadURL  https://raw.githubusercontent.com/TheNerdMan/Dev-MonkeyScripts/refs/heads/main/github/pr-review-template-auto.js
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

  function showToast(message) {
    const toast = document.createElement("div");
    toast.textContent = message;
    Object.assign(toast.style, {
      position: "fixed",
      top: "20px",
      right: "20px",
      backgroundColor: "#28a745",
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

  const REVIEW_BOX_SELECTOR =
    '[class*="ReviewMenuContent-module__CommentBoxContainer__"]';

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

  function tryInsertTemplate() {
    const commentBox = findCommentBox();

    if (!commentBox) return false;

    const currentValue =
      commentBox instanceof HTMLTextAreaElement
        ? commentBox.value
        : commentBox.textContent;

    if (currentValue.trim() === "") {
      setCommentBoxValue(commentBox, getTemplate());
      showToast("✅ PR review template inserted");
    }

    return true;
  }

  // Try immediately. If the review box already exists, no observer is needed.
  if (tryInsertTemplate()) return;

  function containsPotentialCommentBox(node) {
    if (!(node instanceof Element)) return false;

    return node.matches("textarea") || node.querySelector("textarea") !== null;
  }

  let scheduled = false;
  function scheduleInsert() {
    if (scheduled) return;

    scheduled = true;
    requestAnimationFrame(() => {
      scheduled = false;
      if (tryInsertTemplate()) observer.disconnect();
    });
  }

  // Ignore unrelated page mutations. The observer is disconnected immediately
  // after the review textarea is found.
  const observer = new MutationObserver((records) => {
    if (records.some((record) => [...record.addedNodes].some(containsPotentialCommentBox))) {
      scheduleInsert();
    }
  });

  observer.observe(document.documentElement, { childList: true, subtree: true });
})();
