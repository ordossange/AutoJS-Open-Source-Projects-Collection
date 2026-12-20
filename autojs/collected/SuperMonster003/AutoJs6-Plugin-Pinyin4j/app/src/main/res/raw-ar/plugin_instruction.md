يوفر مكون Pinyin4j الإضافي لسكربتات AutoJs6 كتابة الأحرف الصينية بالحروف اللاتينية حرفا بحرف. عبر الوحدة العامة `pinyin4j` تحول السكربتات النص الصيني إلى سلاسل بينيين بتنسيق قابل للضبط, وتستعلم عن كل قراءات كل حرف في نظام Hanyu Pinyin ونظام Wade-Giles وغيرهما, وتحول أرقام النغمات إلى علامات نغمة.

### البدء

1. تأكد من تفعيل هذا المكون في مركز الإضافات في AutoJs6.
2. شغّل `console.log(pinyin4j.of("拼音"))` في سكربت. ظهور `pinyin` في الإخراج يعني أن المكون جاهز للاستخدام. توجد أمثلة أخرى أدناه.

### الاستخدام في السكربتات

تعيد `pinyin4j.of` سلسلة بينيين, بأحرف صغيرة ودون نغمات افتراضيا, وتحول `pinyin4j.as` أرقام النغمات إلى علامات نغمة:

```js
console.log(pinyin4j.of("汉语拼音"));                             // "hanyupinyin"
console.log(pinyin4j.of("汉语拼音", " "));                        // "han yu pin yin"
console.log(pinyin4j.of("汉语拼音", { tone: "MARK", sep: " " })); // "hàn yǔ pīn yīn"
console.log(pinyin4j.as("han4 yu3 pin1 yin1"));                   // "hàn yǔ pīn yīn"
```

تعيد `pinyin4j.readings` كل قراءات كل حرف, ويبدل الخيار `system` نظام الكتابة بالحروف اللاتينية:

```js
console.log(JSON.stringify(pinyin4j.readings("重A")));                          // [["zhong4","chong2"],["A"]]
console.log(JSON.stringify(pinyin4j.readings("间", { system: "WADE_GILES" }))); // [["chien1","chien4"]]
```

في AutoJs6 6.8.1 أو أحدث يمكن للسكربتات أيضا استخدام أصناف Java في مكتبة Pinyin4j الأصلية مباشرة:

```js
let PinyinHelper = net.sourceforge.pinyin4j.PinyinHelper;
console.log(PinyinHelper.toHanyuPinyinStringArray("汉".charCodeAt(0))[0]); // han4
```

- يحدد الخيار `tone` في `of` تنسيق النغمة: `WITHOUT_TONE` (الافتراضي) أو `WITH_TONE_NUMBER` أو `WITH_TONE_MARK`, ويمكن اختصارها إلى `NO` و `NUMBER` و `MARK`.
- يحدد الخيار `case` حالة الأحرف, و `v` طريقة كتابة ü, و `sep` الفاصل بين المقاطع; وتعد السلسلة الممررة وسيطا ثانيا فاصلا.
- يقبل الخيار `system` في `readings` القيم `HANYU` (الافتراضي) و `TONGYONG` و `WADE_GILES` و `YALE` وغيرها.
- في Node.js حمّل الوحدة عبر `require('autojs6:pinyin4j')`, وفي Bun استخدم `host.pinyin4j`. الدوال نفسها وكلها تعيد Promise.

### المتطلبات

- Android 7.0 أو أحدث, و AutoJs6 6.8.0 أو أحدث.
- يتطلب استخدام أصناف Java في `net.sourceforge.pinyin4j` مباشرة AutoJs6 6.8.1 أو أحدث.
- يجري التحويل على الجهاز دون اتصال, ولا يحتاج إلى شبكة أو أذونات إضافية.

### الأسئلة الشائعة

**سبب رمي استثناء عند استدعاء `pinyin4j`**

يرمي الاستدعاء استثناء عندما لا يجد AutoJs6 مكون Pinyin4j صالحا للاستخدام, وغالبا يكون هذا المكون معطلا في مركز الإضافات أو يكون إصداره غير متوافق مع AutoJs6. فعّل هذا المكون أو حدّثه في مركز الإضافات ثم أعد تشغيل السكربت.

**الفرق بين هذا المكون ومكون Pinyin**

المكونان مستقلان ويمكن تثبيتهما معا. يوفر هذا المكون الوحدة `pinyin4j` ويعيد سلاسل البينيين ويدعم عدة أنظمة للكتابة بالحروف اللاتينية, بينما يوفر مكون Pinyin الوحدة `pinyin` ويعيد القراءات المرشحة لكل حرف ويدعم تقسيم الكلمات ووضعي الألقاب وأسماء الأماكن.

راجع [وثائق AutoJs6 > Pinyin4j](https://supermonster003.github.io/AutoJs6-Documentation/#/pinyin4j) لجميع الدوال والخيارات, و [صفحة المشروع](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j) لمعلومات أخرى.
