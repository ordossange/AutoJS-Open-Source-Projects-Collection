Pinyin4j 外掛為 AutoJs6 指令碼提供逐字的漢字羅馬化. 指令碼透過全域模組 `pinyin4j` 把中文轉換為格式可調的拼音字串, 查詢每個字在漢語拼音, 威妥瑪等系統中的全部讀音, 並把數字聲調轉換為聲調符號.

### 開始使用

1. 確認 AutoJs6 外掛中心裡本外掛已啟用.
2. 在指令碼中執行 `console.log(pinyin4j.of("拼音"))`, 輸出 `pinyin` 即表示外掛已可使用. 更多寫法見下文.

### 在指令碼中使用

`pinyin4j.of` 回傳拼音字串, 預設為小寫且不帶聲調; `pinyin4j.as` 把數字聲調轉換為聲調符號:

```js
console.log(pinyin4j.of("汉语拼音"));                             // "hanyupinyin"
console.log(pinyin4j.of("汉语拼音", " "));                        // "han yu pin yin"
console.log(pinyin4j.of("汉语拼音", { tone: "MARK", sep: " " })); // "hàn yǔ pīn yīn"
console.log(pinyin4j.as("han4 yu3 pin1 yin1"));                   // "hàn yǔ pīn yīn"
```

`pinyin4j.readings` 回傳每個字的全部讀音, `system` 選項可切換羅馬化系統:

```js
console.log(JSON.stringify(pinyin4j.readings("重A")));                          // [["zhong4","chong2"],["A"]]
console.log(JSON.stringify(pinyin4j.readings("间", { system: "WADE_GILES" }))); // [["chien1","chien4"]]
```

在 AutoJs6 6.8.1 或更高版本中, 指令碼還可以直接使用原函式庫 Pinyin4j 的 Java 類別:

```js
let PinyinHelper = net.sourceforge.pinyin4j.PinyinHelper;
console.log(PinyinHelper.toHanyuPinyinStringArray("汉".charCodeAt(0))[0]); // han4
```

- `of` 的 `tone` 選項決定聲調格式: `WITHOUT_TONE` (預設), `WITH_TONE_NUMBER` 或 `WITH_TONE_MARK`, 也可以簡寫為 `NO`, `NUMBER`, `MARK`.
- `case` 選項決定大小寫, `v` 選項決定 ü 的寫法, `sep` 選項是拼音之間的分隔符號; 第二個參數直接傳字串時視為分隔符號.
- `readings` 的 `system` 選項可選 `HANYU` (預設), `TONGYONG`, `WADE_GILES`, `YALE` 等.
- Node.js 中使用 `require('autojs6:pinyin4j')` 載入, Bun 中透過 `host.pinyin4j` 使用, 方法相同, 均回傳 Promise.

### 執行需求

- Android 7.0 或更高版本, AutoJs6 6.8.0 或更高版本.
- 直接使用 `net.sourceforge.pinyin4j` 中的 Java 類別需要 AutoJs6 6.8.1 或更高版本.
- 轉換在本機離線完成, 不需要網路與額外權限.

### 常見問題

**呼叫 `pinyin4j` 時拋出例外的原因**

AutoJs6 找不到可用的 Pinyin4j 外掛時呼叫會拋出例外, 通常是本外掛在外掛中心被關閉, 或版本與 AutoJs6 不相容. 在外掛中心啟用或更新本外掛後重新執行指令碼即可.

**與 Pinyin 外掛的差異**

兩者相互獨立, 可以同時安裝. 本外掛提供 `pinyin4j` 模組, 回傳拼音字串並支援多種羅馬化系統; Pinyin 外掛提供 `pinyin` 模組, 回傳逐字的候選讀音, 支援分詞與姓氏, 地名模式.

完整的方法與選項見 [AutoJs6 文件 > Pinyin4j](https://supermonster003.github.io/AutoJs6-Documentation/#/pinyin4j), 其他資訊見 [專案主頁](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j).
