<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>مكون Paddle OCR PP-OCRv3 Paddle Lite للتعرف على النصوص في AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### اللغات

******

يدعم README.md الحالي اللغات التالية:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ru.md)
- العربية [ar] # الحالي

******

### مقدمة

******

يضيف مكون AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) التعرف الضوئي على الحروف بالاعتماد على PaddleOCR PP-OCRv3 و Paddle Lite, مع دعم لقطات الشاشة, وملفات الصور المحلية, وإدخال الصور الخام. هذا المكون هو Paddle OCR (PP-OCRv3) 1.0.6 بعد تغيير اسمه, وأصبح إصدار ONNX Runtime يستخدم الاسم الأصلي واسم الحزمة ومعرف المكون.

> **يوصى باستخدام إصدار ONNX Runtime**: يدعم [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) أربع واجهات ABI (arm64-v8a و armeabi-v7a و x86_64 و x86). يدعم إصدار Paddle Lite هذا فقط arm64-v8a و armeabi-v7a, وسيتلقى إصلاحات الأخطاء فقط.

******

### الميزات

******

- يوفر خدمة المكون `paddle-ocr-pp-ocrv3-paddle-lite`, مع معرف المكون `paddle-ocr-pp-ocrv3-paddle-lite` والمتغير `v3-paddle-lite`.
- يمكن تثبيته مع إصدار ONNX Runtime, ويمكن اختيار هذا المكون باستخدام `ocr.paddle(image, { variant: "v3-paddle-lite" })`.
- يدعم `ocr.paddle.recognizeText(image)` و `ocr.paddle.detect(image)` في AutoJs6.
- يدعم لقطات الشاشة, وملفات الصور المحلية, وإدخال صور ARGB_8888 الخام.
- تدعم معلومات المكون, والتعليمات, و README, و CHANGELOG الاسبانية/الفرنسية/الروسية/العربية/اليابانية/الكورية/الانجليزية/الصينية المبسطة/الصينية التقليدية في هونغ كونغ/الصينية التقليدية في تايوان.
- يعتمد على PaddleOCR PP-OCRv3, و Paddle Lite, و OpenCV 4.8.0.
- تقبل الصور حتى 16777216 بكسل, ويقتصر حجم مخزن الصورة الخام على 64 MiB
- يقتصر حجم الصورة المشفرة على 64 MiB مع دعم واصفات الملفات والأنابيب

******

### الاستخدام

******

التعرف على المحتوى النصي في لقطة شاشة:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

التعرف على المحتوى النصي في ملف صورة محلي, باستخدام `test.png` كمثال:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

تتوفر ايضا صيغ مختصرة:

```js
ocr.paddle.recognizeText();
ocr.paddle("test.png");
```

******

### طرق API

******

تشمل واجهات OCR الشائعة:

```text
ocr.paddle.recognizeText(image)
ocr.paddle.detect(image)
ocr.paddle(image)
ocr.paddle.recognizeText()
ocr.paddle()
```

يتعرف `ocr.paddle()` افتراضيا على لقطة الشاشة الحالية, ويتعرف `ocr.paddle(path)` على ملف صورة محلي.

******

### سجل الاصدارات

******

# v1.1.1

###### 2026/12/04

* `تحسين` إعادة كتابة تعليمات الاستخدام في مركز الإضافات في ثلاثة أقسام: البدء, والاستخدام في السكربتات, والمتطلبات
* `تحسين` استبدال الروابط التي تشير إلى autojs6.com بعناوينها على GitHub (ينتهي النطاق في مارس 2027)

# v1.1.0

###### 2026/10/30

* `ملاحظة` تمت إعادة تسمية المكون إلى Paddle OCR (PP-OCRv3 Paddle Lite), مع اسم الحزمة `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite` ومعرف المكون `paddle-ocr-pp-ocrv3-paddle-lite` والمتغير `v3-paddle-lite`; يعمل التعرف كما في 1.0.6
* `ملاحظة` أصبح الاسم الأصلي Paddle OCR (PP-OCRv3) واسم الحزمة الأصلي لإصدار ONNX Runtime (بدءا من 2.0.0), الذي يدعم أربع واجهات ABI ويوصى به; سيتم لاحقا تحديث الإصدار 1.0.6 المثبت إلى إصدار ONNX Runtime, لذا ثبت هذا المكون بشكل منفصل لمواصلة استخدام Paddle Lite
* `ملاحظة` يمكن تثبيت الاثنين معا, ويمكن للنصوص البرمجية اختيار هذا المكون باستخدام `ocr.paddle(img, { variant: "v3-paddle-lite" })`; سجلات 1.0.6 وما قبلها تخص المكون قبل إعادة التسمية
* `اصلاح` تعطل عملية الإضافة عند التعرف على صورة كبيرة بعد صور صغيرة, ثم فشل كل عمليات التعرف اللاحقة; يعمل التعرف الآن بالكامل على خيط ثابت واحد

# v1.0.6

###### 2026/10/10

* `ملاحظة` تحتاج التطبيقات المحزّمة التي تستخدم هذا الإصدار إلى AutoJs6 6.8.0 أو أحدث كمضيف; لا يمكن للمضيفات الأقدم تحزيمه إلا مع OpenCV
* `اصلاح` كانت الأخطاء الأصلية أثناء تحميل النموذج أو الاستدلال تنهي عملية المكون الإضافي, وأصبحت تُعاد الآن إلى المضيف كأخطاء
* `تحسين` لم تعد libNative.so تصدّر رموز OpenCV ولم يعد ملف APK يتضمن libopencv_java4.so فأصبح أصغر حجمًا, ويمكن للتطبيقات المحزّمة استخدامه مع إصدار آخر من OpenCV
* `اعتماد` إزالة OpenCV Android AAR 4.8.0 والإبقاء فقط على OpenCV Android SDK 4.8.0 المربوط بشكل ثابت مع التحقق من SHA-256 عند التنزيل

##### لمزيد من سجل الاصدارات, راجع

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-ar.md)

******

### البناء

******

```powershell
.\gradlew.bat :app:assembleDebug
```

بناء Release:

```powershell
.\gradlew.bat :app:assembleRelease
```

تأتي معلمات البناء من `version.properties`, مع حد SDK ادنى حالي 24 و SDK هدف 37.

******

### هيكل الموارد

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

يوفر `strings.xml` اوصاف المكون المترجمة; ويوفر `plugin_instruction.md` تعليمات المكون التي يعرضها المضيف. يتم توليد README و CHANGELOG بواسطة `.python/generate_markdown.py` من ملفات JSON المصدرية.

******

### المؤلف

******

تم تطوير إصدار Paddle Lite بواسطة [TonyJiangWJ](https://github.com/TonyJiangWJ), ويظهر الاسم نفسه في حقل المطور ضمن معلومات المكون.

******

### روابط

******

- وثائق AutoJs6 OCR: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- مشروع PaddleOCR الرسمي: https://github.com/PaddlePaddle/PaddleOCR
- مشروع Paddle Lite الرسمي: https://github.com/PaddlePaddle/Paddle-Lite
- موقع OpenCV الرسمي: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
