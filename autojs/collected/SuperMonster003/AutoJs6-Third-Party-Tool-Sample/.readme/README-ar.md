<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>مثال على إضافة من طرف ثالث تضيف أدواتها الخاصة إلى سكربتات AutoJs6 وإلى MCP, بلغتي Kotlin و Java</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### اللغات

******

ملف README هذا متاح باللغات التالية:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md)
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md)
- [English](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-en.md)
- [Français](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-fr.md)
- [Español](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-es.md)
- [Русский](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ru.md)
- [العربية](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ar.md) [الحالية]
- [日本語](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ja.md)
- [한국어](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ko.md)

******

### مقدمة

******

منذ عقد أدوات الإضافات v1, يمكن لتطبيق Android إضافة أدوات إلى [AutoJs6](https://github.com/SuperMonster003/AutoJs6) دون أي تغيير في AutoJs6: تصف الإضافة كل أداة (الاسم, الوصف, المعاملات, الخطورة) في فهرس, ويعرض AutoJs6 الأدوات ويتحقق من كل استدعاء ثم يمرره. تستدعي السكربتات الأدوات عبر `plugins.tools`, وعملاء الذكاء الاصطناعي عبر [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server). هذا المستودع مثال كامل وعامل لمثل هذه الإضافة, ودليل لكتابة إضافتك الخاصة.

يحتوي على وحدتين بالأدوات الثلاث نفسها: `ktsample` مكتوبة بلغة Kotlin و `javasample` بلغة Java. كلتاهما مبنية على `PluginToolProviderService`, الصنف الأساسي الاختياري في مكتبة العقد, ولا تستخدمان إلا مكتبات عامة من Maven Central و Google.

ملفات APK موقعة بمفتاح خاص بها, وليس بشهادة إضافات AutoJs6 الرسمية. لذلك يعاملها AutoJs6 مثل أي إضافة من طرف ثالث: تظهر في مركز الإضافات, وتبقى غير مستخدمة حتى تفوضها هناك, وتبقى أدواتها معطلة في MCP حتى تفعلها. يوضح المثال هذا المسار بالكامل.

******

### المتطلبات

******

- AutoJs6 6.8.0 أو أحدث (عقد أدوات الإضافات v1, واكتشاف مركز الإضافات للإضافات التي توفر أدوات فقط)
- Android 7.0 (API 24) أو أحدث
- للبناء: JDK 17 أو أحدث, Android Gradle Plugin 9.x, compileSdk 36 أو أحدث; Kotlin 2.1 أو أحدث لشيفرة Kotlin

******

### الأدوات

******

| الأداة | الخطورة | ما تفعله |
|---|---|---|
| `hash` | `readonly` | تحسب ملخصات MD5 و SHA-1 و SHA-256 لملف (معامل ملف, يقرأ عبر واصفه دون نسخه) |
| `thumbnail` | `write` | تصغر ملف صورة أو الشاشة الحالية وتكتبها كملف PNG (معامل صورة ومخرج ملف) |
| `split` | `write` | تقسم ملفا نصيا إلى أجزاء من N سطر داخل مجلد وتتخطى الأجزاء الموجودة مسبقا (مخرج مجلد) |

يسمي AutoJs6 الأداة `<short name>_<tool>`: توفر وحدة Kotlin الأدوات `ktsample_hash` و `ktsample_thumbnail` و `ktsample_split`, وتوفر وحدة Java الأدوات نفسها تحت `javasample_`. يراها عملاء MCP بالأسماء `mcp__autojs6__ktsample_hash` وهكذا.

******

### البدء السريع

******

- ثبت `ktsample` أو `javasample` (أو كليهما) من [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage), أو ابن ملفات APK بنفسك (انظر أدناه).
- افتح AutoJs6 > مركز الإضافات, وفعل الإضافة وفوضها. لا يرتبط AutoJs6 بإضافة من طرف ثالث قبل ذلك.
- استدع الأدوات من سكربت, أو من عميل ذكاء اصطناعي عبر MCP Server.

في سكربت (المسارات نسبية إلى مجلد عمل السكربت):

```js
// أدوات وحدة Kotlin
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// أداة للقراءة فقط: النتيجة هي كائن JSON الذي تعيده الأداة
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// معامل صورة ('screen' أو مسار) ومخرج ملف يكتب إلى مسار تختاره
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// مخرج مجلد: توضع الأجزاء في مجلد; تبقى الأجزاء الموجودة ما لم تمرر overwrite: true
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// لماذا تغيب أداة ما? قائمة المزودين تخبرك (معطلة, غير مفوضة, فهرس مرفوض...)
console.log(plugins.tools.providers());
```

في MCP Server, تكون أدوات إضافات الطرف الثالث معطلة حتى تفعلها في إعداداته, لأن أوصافها تصل إلى نموذج الذكاء الاصطناعي كما كتبها المؤلف. تتبع أدوات `readonly` مفتاح تبديل الإضافة; أما أدوات `write` فتقع خلف مفتاح تبديل ثان معطل افتراضيا.

******

### كتابة إضافة أدوات خاصة بك

******

تتبع الخطوات أدناه وحدة Kotlin; وتفعل وحدة Java الشيء نفسه بلغة Java. القواعد الكاملة موجودة في [مستند البروتوكول](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md).

#### 1. أضف مكتبة العقد

تحتوي المكتبة على عقد Binder والثوابت و `PluginToolProviderService`. وتجلب معها `autojs6-common-plugin-api` (من أجل `PluginInfo`) ومكتبة Kotlin القياسية, وتتطلب `minSdk` 24 و `compileSdk` 36 أو أحدث.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

يمكنك أيضا نشر المكتبات من مصادر AutoJs6 إلى مستودع محلي وتوجيه خاصية Gradle `autojs6.pluginApiRepo` إليه (انظر [نشر مكتبات العقد](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md)); هذا المستودع يقرأ تلك الخاصية بالفعل في `settings.gradle.kts`.

#### 2. صدر خدمة المزود

خدمة واحدة مصدرة للإجراء `org.autojs.plugin.TOOL_PROVIDER`, محمية بالإذن `org.autojs.permission.PLUGIN` حتى لا يتمكن من الارتباط بها إلا AutoJs6. لا حاجة إلى أي شيء آخر: يعرض AutoJs6 في مركز الإضافات الإضافة التي توفر أدوات فقط, مع الاسم والإصدار من `createPluginInfo` والوصف من مورد السلسلة النصية `plugin_description` إن وجد.

```xml
<service
    android:name=".SampleToolProviderService"
    android:exported="true"
    android:permission="org.autojs.permission.PLUGIN">
    <intent-filter>
        <action android:name="org.autojs.plugin.TOOL_PROVIDER" />
    </intent-filter>
</service>
```

اختياري لكنه موصى به: بعض الأنظمة, مثل ColorOS, ترفض الارتباط بتطبيق لم يشغل قط. أضف نشاطا (Activity) غير مرئي للإجراء `org.autojs.plugin.action.WAKE` (انظر `WakeActivity` وملف البيان في هذا المستودع), وسيشغله AutoJs6 مرة واحدة لإيقاظ الإضافة.

#### 3. صف الأدوات في فهرس

الفهرس مستند JSON; يحفظه هذا المثال في `src/main/assets/catalog.json`. مقتطف:

```json
{
  "shortName": "ktsample",
  "tools": [
    {
      "name": "hash",
      "title": "Hash a file (Kotlin sample)",
      "description": "Computes the MD5, SHA-1 and SHA-256 digests of a file and its size in bytes.",
      "inputSchema": {
        "type": "object",
        "properties": {
          "file": {"type": "string", "x-autojs6-type": "file", "description": "The file to hash."},
          "algorithms": {"type": "array", "items": {"type": "string", "enum": ["md5", "sha1", "sha256"]}, "minItems": 1, "maxItems": 3}
        },
        "required": ["file"],
        "additionalProperties": false
      },
      "risk": "readonly",
      "timeoutMs": 120000
    }
  ]
}
```

- `shortName`: من 2 إلى 16 حرفا صغيرا ورقما يبدأ بحرف, وفريد بين جميع الإضافات. عندما تطالب إضافتان من مستوى الثقة نفسه بالاسم نفسه, ترفض كلتاهما, لذا اختر اسما خاصا بك.
- `name`: كلمات بأحرف صغيرة مربوطة بالرمز `_`; وطول `<shortName>_<name>` لا يتجاوز 50 حرفا. تكتب `description` بالإنجليزية وتصل إلى نموذج الذكاء الاصطناعي كما هي.
- `inputSchema`: كائن JSON Schema مغلق (`additionalProperties: false`) ضمن مجموعة فرعية صغيرة: `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. الكلمات المفتاحية غير المعروفة تجعل الأداة غير صالحة. يتحقق AutoJs6 من كل استدعاء وفق المخطط ويملأ القيم الافتراضية قبل تشغيل شيفرتك.
- `x-autojs6-type` على سلسلة نصية في المستوى الأعلى يحولها إلى `image` (`'screen'` أو مسار) أو `file` أو `directory`: يتحقق AutoJs6 من المسار ويفتح الملف ويسلمك واصفا بدلا من السلسلة النصية.
- `outputSchema` (اختياري) يصف كائن النتيجة; و `risk` قيمته `readonly` أو `write` أو `destructive` أو `network`; و `timeoutMs` (الافتراضي 30000, والحد الأقصى 300000) و `maxConcurrency` (الافتراضي 1, والحد الأقصى 4) اختياريان.
- `outputs` يعلن المخرجات الثنائية: `{name, mimeType}` لملف, و `{name, kind: 'directory'}` لمجلد. يختار المستدعي مكان كتابتها.

#### 4. نفذ المزود

أنشئ صنفا فرعيا من `PluginToolProviderService`: فهو يجيب على استدعاءات Binder من AutoJs6, ويتحقق من إصدار العقد, ويرفض الأدوات غير الموجودة في الفهرس, ويشغل كل استدعاء على خيط عامل, ويمرر الإلغاء, ويفرض الحدود, ويغلق كل واصف, ويبلغ عن كل استدعاء مرة واحدة بالضبط. تكتب أنت ثلاث دوال:

```kotlin
class SampleToolProviderService : PluginToolProviderService() {

    private val catalog by lazy { assets.open("catalog.json").use { it.readBytes().decodeToString() } }

    override fun createPluginInfo() = PluginInfo().apply {
        name = "Tool Sample (Kotlin)"
        author = "Your Name"
        versionName = BuildConfig.VERSION_NAME
        versionCode = BuildConfig.VERSION_CODE.toLong()
    }

    override fun createCatalogJson(): String = catalog

    override fun onCall(call: PluginToolCall): PluginToolResult = when (call.tool) {
        "hash" -> HashTool.run(call)
        else -> throw PluginToolException(PluginToolErrorCodes.UNKNOWN_TOOL, "no tool ${call.tool}")
    }
}
```

في Java يرث الصنف نفسه `PluginToolProviderService` ويعيد تعريف الدوال الثلاث نفسها; ولكل أداة مساعدة في مكتبة العقد صيغة ثابتة أو صيغة getter من أجل Java (انظر الوحدة `javasample`).

```java
public class SampleToolProviderService extends PluginToolProviderService {

    @Override
    protected PluginToolResult onCall(PluginToolCall call) throws Exception {
        PluginToolInput input = call.requireInput("file");
        // ... read input.openStream(), check call.throwIfCancelled() now and then ...
        return new PluginToolResult(new JSONObject().put("bytes", 42)).withText("42 bytes");
    }

    // createPluginInfo() and createCatalogJson() as in Kotlin
}
```

#### 5. المدخلات والمخرجات والإلغاء

- `call.arguments` هو كائن JSON للوسائط العادية. معاملات الصور والملفات والمجلدات ليست فيه: اقرأها باستخدام `call.requireInput(name)` / `call.input(name)` (ملف واحد) أو `call.inputsOf(name)` (ملفات مجلد), ثم `openStream()` أو `readBytes(maxBytes)`.
- أعد `PluginToolResult(json)`, واختياريا `.withText(summary)` و `.withOutput(name, mimeType, file | bytes | descriptor)` لمخرجات الملفات. استعلم أولا عبر `call.wantsOutput(name)` لتتخطى عملا لم يطلبه أحد.
- لمخرج المجلد, يوفر `call.directoryOutput(name)` الدالتين `createDirectory(path)` و `openFile(path)`. تعيد `openFile` القيمة null عندما يكون الملف موجودا ولم يسمح المستدعي بالكتابة فوقه: تخطه وتابع (`existing` يسرد هذه المسارات). لا ينقل AutoJs6 الملفات إلى مكانها إلا عند نجاح الاستدعاء.
- يتحقق العمل الطويل من `call.isCancelled` أو يستدعي `call.throwIfCancelled()` بين حين وآخر. كما يقاطع الإلغاء الخيط العامل, ويمكن باستخدام `call.onCancel { ... }` إيقاف العمل الحاجب.

#### 6. الأخطاء

- أطلق `PluginToolException(code, message)` مع رمز من `PluginToolErrorCodes`, مثل `NOT_READY` ما دام نموذج ما مفقودا أو `INPUT_UNREADABLE` لصورة تالفة. تكتب الرسالة بالإنجليزية وتصل إلى المستدعي.
- يبلغ عن `IllegalArgumentException` (مثل الناتج عن `require` في Kotlin) على أنه `INVALID_ARGUMENTS`, وعن أي استثناء آخر على أنه `FAILED`, وعن كل شيء بعد الإلغاء على أنه `CANCELLED`.

#### 7. الثقة ومفاتيح التبديل

- الإضافات الموقعة من مؤلف AutoJs6 هي OFFICIAL; أما إضافات المؤلفين الآخرين فتصبح USER_GRANTED بمجرد أن يفوضها المستخدم في مركز الإضافات.
- يمكن للسكربتات استدعاء كل أدوات إضافة مفعلة ومفوضة.
- يبقي MCP Server أدوات إضافات USER_GRANTED معطلة حتى يفعلها المستخدم; وتحتاج الأدوات ذات الخطورة `write` أو `destructive` أو `network` إلى مفتاح تبديل ثان. صرح بالخطورة الحقيقية: فهي تحدد أي مفتاح تبديل يحمي الأداة.

#### 8. الحدود

- الفهرس: 256 KiB كحد أقصى من UTF-8 و 64 أداة
- الوسائط: 64 KiB; JSON النتيجة والنص معا: 512 KiB بترميز UTF-8 و192 Ki وحدة UTF-16
- مدخلات الصور ومخرجات الملفات: 8 MiB لكل منها; مدخلات الملفات: 512 MiB لكل منها; حتى 16 ملفا لكل معامل مجلد
- مخرجات المجلدات: حتى 100000 ملف, ومسارات حتى 4096 بايت (255 لكل مقطع)
- الوقت: `timeoutMs` الخاص بالأداة, 300000 مللي ثانية كحد أقصى

#### 9. الاختبار

- اجعل منطق كل أداة خاليا من أصناف Android حيثما أمكن واختبره على JVM (انظر `ToolLogicTest` في كلتا الوحدتين).
- على الهاتف, يعرض `plugins.tools.providers()` حالة كل مزود والأسباب التي جعلت AutoJs6 يرفض فهرسا أو أداة; ويعرض `plugins.tools.list()` ما هو متاح.

******

### بناء هذا المستودع

******

يستخدم الأمر الثاني مكتبات العقد من مستودع محلي بدلا من Maven Central:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

بدون `sign.properties` تبقى ملفات APK الخاصة بالإصدار release غير موقعة. انسخ `sign.properties.example` إلى `sign.properties` (يتجاهله git), ووجهه إلى مخزن المفاتيح الخاص بك خارج المستودع, واملأ كلمات المرور.

******

### سجل التغييرات

******

##### v1.0.0 (2026-10-16)

* `ميزة جديدة` Tool Sample (Kotlin) و Tool Sample (Java), إضافتان تجريبيتان تضيفان الأدوات `hash` (بصمات الملفات) و `thumbnail` (صور مصغرة للصور أو للشاشة) و `split` (تقسيم الملفات النصية) إلى سكربتات AutoJs6 و MCP
* `ميزة جديدة` دليل بعشر لغات لكتابة إضافة أدوات خاصة بك: الاعتمادية, ملف البيان, فهرس الأدوات, المزود, المدخلات والمخرجات, الأخطاء, الثقة والحدود

******

### روابط

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [بروتوكول أدوات الإضافات v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (بالإنجليزية)
- [نشر مكتبات العقد على Maven Central](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (بالإنجليزية)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### الترخيص

******

المثال منشور بموجب [ترخيص MIT](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE): انسخ أي جزء منه إلى إضافتك الخاصة.
