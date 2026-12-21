---
name: publish-ror
description: 用於協助發布 ROR_JS 新版本，包含擷取日誌、生成 version.json、精簡更新紀錄並自動同步更新到 ROR_PX 官網前端的任務。
---

# 發布 ROR_JS 新版本指南

當使用者要求「發布新版本」或「同步到 GIT 與官網」時，請嚴格按照以下步驟執行：

## 1. 取得當前版本資訊與日期校正
- 讀取 `App/project.json` 取得 `versionName` (例如 `0.4.001`)。
- **檢查並校正日期**：檢查 `App/PatchNote.md` 與 `DEVELOPER_NOTES.md` 中最新版本標記的日期。若該日期與今天的實際系統日期不同，請先主動將這兩個檔案中的日期更新為今天日期，確保全域時間一致。
- 讀取 `App/PatchNote.md`，取得該版本底下的所有更新條目。

## 2. 更新 `version.json`
- 遍歷 `App/` 底下所有的檔案清單，但**排除** `Config/` 目錄。
- 提取 `PatchNote.md` 中該版本的完整更新內容作為 `changelog`。
- **請確保 JSON 內容中必須包含 `"version": "[當前版本號]"` 屬性**。
- **MD5增量更新支援 (非常重要)**：在 JSON 根節點必須新增一個 `"hashes": {}` 物件，為 `files` 陣列中的每一支檔案計算其 MD5 雜湊值（32位小寫），以鍵值對方式寫入。**注意：純文字檔案 (.js, .md, .json) 在計算 MD5 之前，必須先將所有的換行字元 (`\r\n`) 強制替換為 `\n` (LF)**，否則會與 GitHub Raw 伺服器下載的檔案 Hash 不符，導致無限重複更新。
- 將上述資訊打包寫入 `App/version.json` 中。

## 3. 更新官網 (`ROR_PX` 專案的 `Download.vue`)
- `Download.vue` 位於：`D:\Google 雲端硬碟\ROR\ROR_PX\src\views\Download.vue`
- **資料歸納與精簡化 (非常重要)**：由於原版的 `PatchNote.md` 通常會列出數十項改動，如果直接塞進網頁會破壞排版。請將這十多項改動**歸納並精簡為 4 大重點項目**，但**絕對不能遺漏任何項目**。請使用概括或「套在一起說」的方式（例如：「解決切換帳號、開啟世界地圖及按鈕異動等判定失效問題」），確保原日誌中的每個改動都在這四大重點中被提及。
- 每一項重點必須具備一個代表性的 Emoji Icon（如 ✨、🛒、🌕、🛠️），並搭配適當的顏色（如 `text-yellow-400`, `text-blue-400`, `text-red-400`, `text-gray-400`）。
- 使用 `replace_file_content` 修改 `Download.vue` 的 `patches` 陣列，在最頂部插入新的版本卡片資料（設定 `isLatest: true`，並將舊的移除 `isLatest` 屬性）。
- 同步更新 HTML 卡片區域的「最新版本」與「發布日期」文字。

## 4. 同步至 Github
- 專案 `ROR_PX` (`D:\Google 雲端硬碟\ROR\ROR_PX`)：執行 `git add .`, `git commit -m "Release v[版本號]"`, `git push origin main`。
- 專案 `ROR_JS` (`d:\Google 雲端硬碟\AutoJS\ROR_JS\ROR_JS`)：執行 `git add -A`, `git commit -m "Update: [時間戳記]"`, `git push origin main -f`。

## 注意事項
- 請**不要**直接呼叫 `Sync_to_GitHub.ps1`，因為該腳本的 Regex 解析無法正確處理雙字節 Emoji 且沒有自動精簡日誌的功能。請直接使用您的檔案讀寫與命令工具來手動完成以上 4 個步驟。
