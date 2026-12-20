Pinyin4j プラグインは AutoJs6 のスクリプトに文字単位の漢字ローマ字化を提供します. スクリプトはグローバルモジュール `pinyin4j` を通じて, 中国語を書式を調整できるピンイン文字列に変換し, 各文字の漢語ピンイン, ウェード式などの体系でのすべての読みを調べ, 数字声調を声調記号に変換できます.

### はじめに

1. AutoJs6 のプラグインセンターで本プラグインが有効になっていることを確認します.
2. スクリプトで `console.log(pinyin4j.of("拼音"))` を実行し, `pinyin` と出力されればプラグインを使用できます. その他の書き方は以下を参照してください.

### スクリプトでの使い方

`pinyin4j.of` はピンイン文字列を返し, 既定では小文字で声調なしです. `pinyin4j.as` は数字声調を声調記号に変換します:

```js
console.log(pinyin4j.of("汉语拼音"));                             // "hanyupinyin"
console.log(pinyin4j.of("汉语拼音", " "));                        // "han yu pin yin"
console.log(pinyin4j.of("汉语拼音", { tone: "MARK", sep: " " })); // "hàn yǔ pīn yīn"
console.log(pinyin4j.as("han4 yu3 pin1 yin1"));                   // "hàn yǔ pīn yīn"
```

`pinyin4j.readings` は各文字のすべての読みを返し, `system` オプションでローマ字表記体系を切り替えられます:

```js
console.log(JSON.stringify(pinyin4j.readings("重A")));                          // [["zhong4","chong2"],["A"]]
console.log(JSON.stringify(pinyin4j.readings("间", { system: "WADE_GILES" }))); // [["chien1","chien4"]]
```

AutoJs6 6.8.1 以降では, 元の Pinyin4j ライブラリの Java クラスをスクリプトから直接使用することもできます:

```js
let PinyinHelper = net.sourceforge.pinyin4j.PinyinHelper;
console.log(PinyinHelper.toHanyuPinyinStringArray("汉".charCodeAt(0))[0]); // han4
```

- `of` の `tone` オプションは声調の形式を決めます: `WITHOUT_TONE` (既定), `WITH_TONE_NUMBER`, `WITH_TONE_MARK` のいずれかで, `NO`, `NUMBER`, `MARK` と省略して書くこともできます.
- `case` オプションは大文字と小文字, `v` オプションは ü の書き方, `sep` オプションは音節の区切り文字を決めます. 第 2 引数に文字列を渡すと区切り文字として扱われます.
- `readings` の `system` オプションには `HANYU` (既定), `TONGYONG`, `WADE_GILES`, `YALE` などを指定できます.
- Node.js では `require('autojs6:pinyin4j')` で読み込み, Bun では `host.pinyin4j` を使います. メソッドは同じで, いずれも Promise を返します.

### 動作要件

- Android 7.0 以降, AutoJs6 6.8.0 以降.
- `net.sourceforge.pinyin4j` の Java クラスを直接使用するには AutoJs6 6.8.1 以降が必要です.
- 変換は端末上でオフラインで行われ, ネットワークや追加の権限は不要です.

### よくある質問

**`pinyin4j` の呼び出しで例外が発生する理由**

AutoJs6 が使用可能な Pinyin4j プラグインを見つけられないと, 呼び出しは例外を投げます. 多くの場合, 本プラグインがプラグインセンターでオフになっているか, バージョンが AutoJs6 と互換性がありません. プラグインセンターで本プラグインを有効にするか更新してから, スクリプトを再実行してください.

**Pinyin プラグインとの違い**

両者は独立しており, 同時にインストールできます. 本プラグインは `pinyin4j` モジュールを提供し, ピンイン文字列を返し, 複数のローマ字表記体系に対応します. Pinyin プラグインは `pinyin` モジュールを提供し, 文字ごとの読みの候補を返し, 単語分割, 姓氏モード, 地名モードに対応します.

すべてのメソッドとオプションは [AutoJs6 ドキュメント > Pinyin4j](https://supermonster003.github.io/AutoJs6-Documentation/#/pinyin4j) を, その他の情報は [プロジェクトホームページ](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j) を参照してください.
