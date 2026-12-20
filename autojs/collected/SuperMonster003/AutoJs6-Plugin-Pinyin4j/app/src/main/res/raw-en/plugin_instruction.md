The Pinyin4j plugin gives AutoJs6 scripts per-character romanization of Chinese. Through the global module `pinyin4j`, scripts convert Chinese text into Pinyin strings in an adjustable format, look up every reading of each character in Hanyu Pinyin, Wade-Giles and other systems, and turn tone numbers into tone marks.

### Getting started

1. Make sure this plugin is enabled in the AutoJs6 Plugin Center.
2. Run `console.log(pinyin4j.of("拼音"))` in a script. An output of `pinyin` means the plugin is ready to use. More examples follow below.

### Using it in scripts

`pinyin4j.of` returns a Pinyin string, lowercase and without tones by default; `pinyin4j.as` turns tone numbers into tone marks:

```js
console.log(pinyin4j.of("汉语拼音"));                             // "hanyupinyin"
console.log(pinyin4j.of("汉语拼音", " "));                        // "han yu pin yin"
console.log(pinyin4j.of("汉语拼音", { tone: "MARK", sep: " " })); // "hàn yǔ pīn yīn"
console.log(pinyin4j.as("han4 yu3 pin1 yin1"));                   // "hàn yǔ pīn yīn"
```

`pinyin4j.readings` returns every reading of each character, and the `system` option switches the romanization system:

```js
console.log(JSON.stringify(pinyin4j.readings("重A")));                          // [["zhong4","chong2"],["A"]]
console.log(JSON.stringify(pinyin4j.readings("间", { system: "WADE_GILES" }))); // [["chien1","chien4"]]
```

With AutoJs6 6.8.1 or later, scripts can also use the Java classes of the original Pinyin4j library directly:

```js
let PinyinHelper = net.sourceforge.pinyin4j.PinyinHelper;
console.log(PinyinHelper.toHanyuPinyinStringArray("汉".charCodeAt(0))[0]); // han4
```

- The `tone` option of `of` sets the tone format: `WITHOUT_TONE` (default), `WITH_TONE_NUMBER` or `WITH_TONE_MARK`, also written as `NO`, `NUMBER` and `MARK`.
- The `case` option sets the letter case, `v` sets how ü is written and `sep` is the separator between syllables; a string passed as the second argument is used as the separator.
- The `system` option of `readings` accepts `HANYU` (default), `TONGYONG`, `WADE_GILES`, `YALE` and more.
- In Node.js, load it with `require('autojs6:pinyin4j')`; in Bun, use `host.pinyin4j`. The methods are the same and all return a Promise.

### Requirements

- Android 7.0 or later, AutoJs6 6.8.0 or later.
- Using the Java classes in `net.sourceforge.pinyin4j` directly requires AutoJs6 6.8.1 or later.
- Conversion runs offline on the device and needs no network access or extra permissions.

### FAQ

**Why calls to `pinyin4j` throw an exception**

A call throws when AutoJs6 cannot find a usable Pinyin4j plugin, usually because this plugin is turned off in the Plugin Center or its version is not compatible with AutoJs6. Enable or update this plugin in the Plugin Center and run the script again.

**Differences from the Pinyin plugin**

The two plugins are independent and can be installed together. This plugin provides the `pinyin4j` module, returns Pinyin strings and supports several romanization systems; the Pinyin plugin provides the `pinyin` module, returns candidate readings per character and supports word segmentation and surname and place-name modes.

See [AutoJs6 documentation > Pinyin4j](https://supermonster003.github.io/AutoJs6-Documentation/#/pinyin4j) for all methods and options, and the [project homepage](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j) for other information.
