---
name: test-scripts
description: 開發與撰寫 TestFuncJS 或 DevTestFuncJS 測試腳本時必須遵守的規範，包含截圖等比例縮放防失真與座標逆推的避坑指南。
---

# 測試腳本開發規範 (Test Script Guidelines)

## 1. 獨立運作 (100% Standalone)
所有位於 `TestFuncJS/` 或 `DevTestFuncJS/` 的測試腳本必須設計為 100% 獨立運作，不得引用外部元件或自定義工具類（如 `CommonUtils` 等），以確保腳本能在模擬器上直接、單檔案且無依賴地執行與除錯。

## 2. 設備座標設計基準
遊戲內的絕對點擊座標，一律使用 `900x1600` 作為最終換算與設計的基準空間。

## 3. 截圖找色空間與長寬比防失真 (Aspect Ratio Preservation)
*   **【重大避坑】** 在撰寫多點找色或特徵比對測試時，**絕對禁止**將原始截圖強制拉伸為 `900x1600`！這會導致不同解析度設備的畫面比例失真（例如 X 軸被嚴重拉長），使多點特徵的相對偏移距離 (`[dx, dy]`) 完全對不齊而導致找色失敗。
*   **正確作法**：必須維持截圖的原始長寬比進行等比例縮放，並將「**高度固定為 900**」。
*   **程式碼規範**：
    ```javascript
    let targetHeight = 900;
    let targetWidth = parseInt(targetHeight * (deviceWidth / deviceHeight));
    let resizedImg = images.resize(img, [targetWidth, targetHeight]);
    ```
