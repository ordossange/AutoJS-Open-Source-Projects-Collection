<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>إضافة Rapid OCR PP-OCRv3 Mobile للتعرف على النصوص في AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### اللغات

******

يدعم README.md الحالي اللغات التالية:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ru.md)
- العربية [ar] # الحالي

******

### مقدمة

******

تضيف إضافة Rapid OCR (PP-OCRv3 Mobile) إلى AutoJs6 التعرف الضوئي المحلي على الحروف بواسطة Rapid OCR, مع دعم لقطات الشاشة, وملفات الصور المحلية, وإدخال الصور الخام.

******

### الميزات

******

- يوفر خدمة المكون الإضافي `rapid-ocr-pp-ocrv3`, مع معرف المكون الإضافي `rapid-ocr-pp-ocrv3`.
- يدعم `ocr.rapid.recognizeText(image)` و `ocr.rapid.detect(image)` في AutoJs6.
- يدعم لقطات الشاشة, وملفات الصور المحلية, وإدخال صور ARGB_8888 الخام.
- تتضمن نتائج اكتشاف النص النص المتعرف عليه, ودرجات الثقة, ومربعات الإحاطة.
- تدعم معلومات المكون الإضافي, والتعليمات, و README, و CHANGELOG الإسبانية/الفرنسية/الروسية/العربية/اليابانية/الكورية/الإنجليزية/الصينية المبسطة/الصينية التقليدية في هونغ كونغ/الصينية التقليدية في تايوان.
- يتضمن نماذج PP-OCRv3 Mobile ONNX للمعالج من RapidOcrOnnx 1.2.2, ويشغلها باستخدام ONNX Runtime 1.21.1 و OpenCV 4.8.0.
- تُحاذى المكتبات الأصلية ذات 64 بت (arm64-v8a/x86_64) على صفحات 16 KB وتعمل على الأجهزة ذات صفحات الذاكرة بحجم 16 KB
- تقبل الصور حتى 16777216 بكسل, ويقتصر حجم مخزن الصورة الخام على 64 MiB
- يقتصر حجم الصورة المشفرة على 64 MiB مع دعم واصفات الملفات والأنابيب

******

### الاستخدام

******

التعرف على المحتوى النصي في لقطة شاشة:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

التعرف على المحتوى النصي في ملف صورة محلي, باستخدام `test.png` كمثال:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

تتوفر أيضا صيغ مختصرة:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### طرق API

******

تشمل واجهات OCR الشائعة:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

يتعرف `ocr.rapid()` افتراضيا على لقطة الشاشة الحالية, ويتعرف `ocr.rapid(path)` على ملف صورة محلي.

******

### سجل الإصدارات

******

# v1.0.7

###### 2026/12/04

* `تحسين` إعادة كتابة تعليمات الاستخدام في مركز الإضافات في ثلاثة أقسام: البدء, والاستخدام في السكربتات, والمتطلبات
* `تحسين` استبدال الروابط التي تشير إلى autojs6.com بعناوينها على GitHub (ينتهي النطاق في مارس 2027)

# v1.0.6

###### 2026/10/10

* `إصلاح` احتواء أصول APK على ملف علامة نشر للنماذج بحجم 0 بايت
* `إصلاح` كانت الأخطاء الأصلية أثناء تحميل النموذج أو الاستدلال تنهي عملية المكون الإضافي, وأصبحت تُعاد الآن إلى المضيف كأخطاء
* `تحسين` تستخدم أيقونات مركز الملحقات الأحجام والمواضع والصور الفاتحة والداكنة والخلفيات الدائرية المعدلة في Icon Studio مع الاحتفاظ بالمصادر والمعلمات لإعادة إنتاجها
* `تحسين` تستخدم أيقونات معلومات التطبيق في Android صور Icon Studio وخلفياته الفاتحة والداكنة مع الحفاظ على الصور الشفافة في مركز الملحقات وخيارات المشغل الحالية
* `تحسين` يعلن ملف manifest للحزمة عن واجهات ABI المدعومة (`org.autojs.plugin.contract.SUPPORTED_ABIS`) لمضيف AutoJs6 وفهرس الإضافات الرسمي, باستخدام إضافات البناء المشتركة 1.9.0
* `تحسين` أصبح OpenCV مربوطًا بشكل ثابت وخاص مع تصدير دوال JNI فقط, ولم يعد ملف APK يتضمن libopencv_java4.so فأصبح أصغر حجمًا, ويمكن للتطبيقات المحزّمة استخدامه مع إصدار آخر من OpenCV
* `اعتماد` استبدال بيئة تشغيل OpenCV 4.8.0 المشتركة بالمكتبات الثابتة من OpenCV Android SDK 4.8.0

# v1.0.5

###### 2026/09/19

* `إصلاح` تحذيرات قراءة SDK XML v4 مع AGP 9.1 وتشغيل فحص محاذاة مكتبات APK الأصلية خطأ عند تجميع اختبارات JVM, باستخدام إضافات البناء المشتركة 1.8.3
* `تحسين` رفع compileSdk و targetSdk إلى 37 (Android 17)؛ لا يعتمد سلوك المكون الإضافي على الهدف الجديد

##### لمزيد من سجل الإصدارات, راجع

* [CHANGELOG-ar.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-ar.md)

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

تأتي معلمات البناء من `version.properties`, مع حد SDK أدنى حالي 24 و SDK هدف 37.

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

يوفر `strings.xml` أوصاف المكون الإضافي المترجمة; ويوفر `plugin_instruction.md` تعليمات المكون الإضافي التي يعرضها المضيف. يتم توليد README و CHANGELOG بواسطة `.python/generate_markdown.py` من ملفات JSON المصدرية.

******

### روابط

******

- وثائق AutoJs6 OCR: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- مشروع Rapid OCR الرسمي: https://github.com/RapidAI/RapidOCR
- مشروع RapidOcrOnnx الرسمي: https://github.com/RapidAI/RapidOcrOnnx
- مشروع OpenCV: https://github.com/opencv/opencv


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
