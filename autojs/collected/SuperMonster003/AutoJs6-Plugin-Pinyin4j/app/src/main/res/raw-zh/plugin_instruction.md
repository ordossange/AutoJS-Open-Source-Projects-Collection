Pinyin4j 插件为 AutoJs6 脚本提供逐字的汉字罗马化. 脚本通过全局模块 `pinyin4j` 把中文转换为格式可调的拼音字符串, 查询每个字在汉语拼音, 威妥玛等体系中的全部读音, 并把数字声调转换为声调符号.

### 开始使用

1. 确认 AutoJs6 插件中心里本插件已启用.
2. 在脚本中运行 `console.log(pinyin4j.of("拼音"))`, 输出 `pinyin` 即表示插件已可使用. 更多写法见下文.

### 在脚本中使用

`pinyin4j.of` 返回拼音字符串, 默认为小写且不带声调; `pinyin4j.as` 把数字声调转换为声调符号:

```js
console.log(pinyin4j.of("汉语拼音"));                             // "hanyupinyin"
console.log(pinyin4j.of("汉语拼音", " "));                        // "han yu pin yin"
console.log(pinyin4j.of("汉语拼音", { tone: "MARK", sep: " " })); // "hàn yǔ pīn yīn"
console.log(pinyin4j.as("han4 yu3 pin1 yin1"));                   // "hàn yǔ pīn yīn"
```

`pinyin4j.readings` 返回每个字的全部读音, `system` 选项可切换罗马化体系:

```js
console.log(JSON.stringify(pinyin4j.readings("重A")));                          // [["zhong4","chong2"],["A"]]
console.log(JSON.stringify(pinyin4j.readings("间", { system: "WADE_GILES" }))); // [["chien1","chien4"]]
```

在 AutoJs6 6.8.1 或更高版本中, 脚本还可以直接使用原库 Pinyin4j 的 Java 类:

```js
let PinyinHelper = net.sourceforge.pinyin4j.PinyinHelper;
console.log(PinyinHelper.toHanyuPinyinStringArray("汉".charCodeAt(0))[0]); // han4
```

- `of` 的 `tone` 选项决定声调格式: `WITHOUT_TONE` (默认), `WITH_TONE_NUMBER` 或 `WITH_TONE_MARK`, 也可以简写为 `NO`, `NUMBER`, `MARK`.
- `case` 选项决定大小写, `v` 选项决定 ü 的写法, `sep` 选项是拼音之间的分隔符; 第二个参数直接传字符串时视为分隔符.
- `readings` 的 `system` 选项可选 `HANYU` (默认), `TONGYONG`, `WADE_GILES`, `YALE` 等.
- Node.js 中使用 `require('autojs6:pinyin4j')` 加载, Bun 中通过 `host.pinyin4j` 使用, 方法相同, 均返回 Promise.

### 运行要求

- Android 7.0 或更高版本, AutoJs6 6.8.0 或更高版本.
- 直接使用 `net.sourceforge.pinyin4j` 中的 Java 类需要 AutoJs6 6.8.1 或更高版本.
- 转换在本机离线完成, 不需要网络与额外权限.

### 常见问题

**调用 `pinyin4j` 时抛出异常的原因**

AutoJs6 找不到可用的 Pinyin4j 插件时调用会抛出异常, 通常是本插件在插件中心被关闭, 或版本与 AutoJs6 不兼容. 在插件中心启用或更新本插件后重新运行脚本即可.

**与 Pinyin 插件的区别**

两者相互独立, 可以同时安装. 本插件提供 `pinyin4j` 模块, 返回拼音字符串并支持多种罗马化体系; Pinyin 插件提供 `pinyin` 模块, 返回逐字的候选读音, 支持分词与姓氏, 地名模式.

完整的方法与选项见 [AutoJs6 文档 > Pinyin4j](https://supermonster003.github.io/AutoJs6-Documentation/#/pinyin4j), 其他信息见 [项目主页](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j).
