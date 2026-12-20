<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>Пример стороннего плагина, который добавляет собственные инструменты в скрипты AutoJs6 и в MCP, на Kotlin и на Java</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Языки

******

Этот README доступен на следующих языках:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md)
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md)
- [English](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-en.md)
- [Français](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-fr.md)
- [Español](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-es.md)
- [Русский](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ru.md) [текущий]
- [العربية](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ar.md)
- [日本語](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ja.md)
- [한국어](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ko.md)

******

### Введение

******

Начиная с контракта инструментов плагинов v1, Android-приложение может добавлять инструменты в [AutoJs6](https://github.com/SuperMonster003/AutoJs6) без каких-либо изменений в AutoJs6: плагин описывает каждый инструмент (имя, описание, параметры, риск) в каталоге, а AutoJs6 выводит список инструментов, проверяет каждый вызов и передаёт его дальше. Скрипты вызывают инструменты через `plugins.tools`, ИИ-клиенты - через [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server). Этот репозиторий - полный рабочий пример такого плагина и руководство по написанию собственного.

Он содержит два модуля с одними и теми же тремя инструментами: `ktsample` написан на Kotlin, а `javasample` - на Java. Оба построены на `PluginToolProviderService`, необязательном базовом классе библиотеки контракта, и используют только публичные библиотеки из Maven Central и Google.

APK подписаны собственным ключом, а не сертификатом официальных плагинов AutoJs6. Поэтому AutoJs6 обращается с ними как с любым сторонним плагином: они появляются в Центре плагинов, не используются, пока вы не авторизуете их там, а их инструменты остаются выключенными в MCP, пока вы их не включите. Пример демонстрирует весь этот путь.

******

### Требования

******

- AutoJs6 6.8.0 или новее (контракт инструментов плагинов v1 и обнаружение в Центре плагинов тех плагинов, которые предоставляют только инструменты)
- Android 7.0 (API 24) или новее
- Для сборки: JDK 17 или новее, Android Gradle Plugin 9.x, compileSdk 36 или выше; Kotlin 2.1 или новее для кода на Kotlin

******

### Инструменты

******

| Инструмент | Риск | Что делает |
|---|---|---|
| `hash` | `readonly` | Вычисляет дайджесты MD5, SHA-1 и SHA-256 файла (файловый параметр, читается через дескриптор без копирования) |
| `thumbnail` | `write` | Уменьшает файл изображения или текущий экран и записывает результат в PNG-файл (параметр-изображение и вывод в файл) |
| `split` | `write` | Разбивает текстовый файл на части по N строк в директории и пропускает уже существующие части (вывод в директорию) |

AutoJs6 называет инструмент `<short name>_<tool>`: модуль Kotlin предоставляет `ktsample_hash`, `ktsample_thumbnail` и `ktsample_split`, модуль Java - те же инструменты с префиксом `javasample_`. MCP-клиенты видят их как `mcp__autojs6__ktsample_hash` и так далее.

******

### Быстрый старт

******

- Установите `ktsample` или `javasample` (или оба) из [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage) либо соберите APK самостоятельно (см. ниже).
- Откройте AutoJs6 > Центр плагинов, включите плагин и авторизуйте его. До этого AutoJs6 не привязывается к стороннему плагину.
- Вызывайте инструменты из скрипта или из ИИ-клиента через MCP Server.

В скрипте (пути указываются относительно рабочей директории скрипта):

```js
// Инструменты модуля Kotlin
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// Инструмент только для чтения: результат - JSON-объект, возвращённый инструментом
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// Параметр-изображение ('screen' или путь) и вывод в файл по выбранному вами пути
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// Вывод в директорию: части записываются в директорию; существующие части сохраняются, если не передать overwrite: true
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// Почему инструмент отсутствует? Список провайдеров покажет причину (выключен, не авторизован, каталог отклонён...)
console.log(plugins.tools.providers());
```

В MCP Server инструменты сторонних плагинов выключены, пока вы не включите их в его настройках, потому что их описания попадают к ИИ-модели в том виде, в каком их написал автор. Инструменты `readonly` следуют переключателю плагина; инструменты `write` находятся за вторым переключателем, который по умолчанию выключен.

******

### Создание собственного плагина инструментов

******

Шаги ниже следуют модулю Kotlin; модуль Java делает то же самое на Java. Полные правила приведены в [документе протокола](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md).

#### 1. Добавьте библиотеку контракта

Библиотека содержит Binder-контракт, константы и `PluginToolProviderService`. Она подтягивает `autojs6-common-plugin-api` (для `PluginInfo`) и стандартную библиотеку Kotlin и требует `minSdk` 24 и `compileSdk` 36 или выше.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

Библиотеки можно также опубликовать из исходников AutoJs6 в локальный репозиторий и указать на него в Gradle-свойстве `autojs6.pluginApiRepo` (см. [Публикация библиотек контракта](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md)); этот репозиторий уже читает это свойство в `settings.gradle.kts`.

#### 2. Экспортируйте сервис-провайдер

Один экспортируемый сервис для действия `org.autojs.plugin.TOOL_PROVIDER`, защищённый разрешением `org.autojs.permission.PLUGIN`, чтобы только AutoJs6 мог к нему привязаться. Больше ничего не нужно: AutoJs6 показывает в Центре плагинов плагин, который предоставляет только инструменты, с именем и версией из `createPluginInfo` и описанием из строкового ресурса `plugin_description`, если он есть.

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

Необязательно, но рекомендуется: некоторые системы, например ColorOS, отказываются привязываться к приложению, которое ни разу не запускалось. Добавьте невидимую Activity для действия `org.autojs.plugin.action.WAKE` (см. `WakeActivity` и манифест этого репозитория), и AutoJs6 запустит её один раз, чтобы пробудить плагин.

#### 3. Опишите инструменты в каталоге

Каталог - это JSON-документ; в этом примере он хранится в `src/main/assets/catalog.json`. Фрагмент:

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

- `shortName`: от 2 до 16 строчных букв и цифр, начинается с буквы, уникально среди всех плагинов. Если два плагина одного уровня доверия заявляют одно и то же имя, отклоняются оба, поэтому выберите собственное имя.
- `name`: слова в нижнем регистре, соединённые `_`; `<shortName>_<name>` - не более 50 символов. `description` пишется на английском и попадает к ИИ-модели в исходном виде.
- `inputSchema`: закрытый объект JSON Schema (`additionalProperties: false`) в рамках небольшого подмножества: `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. Неизвестные ключевые слова делают инструмент недействительным. AutoJs6 проверяет каждый вызов по схеме и подставляет значения по умолчанию до запуска вашего кода.
- `x-autojs6-type` у строки верхнего уровня превращает её в `image` (`'screen'` или путь), `file` или `directory`: AutoJs6 проверяет путь, открывает файл и передаёт вам дескриптор вместо строки.
- `outputSchema` (необязательно) описывает объект результата; `risk` - это `readonly`, `write`, `destructive` или `network`; `timeoutMs` (по умолчанию 30000, не более 300000) и `maxConcurrency` (по умолчанию 1, не более 4) необязательны.
- `outputs` объявляет двоичные выходы: `{name, mimeType}` для файла, `{name, kind: 'directory'}` для директории. Куда они попадут, выбирает вызывающая сторона.

#### 4. Реализуйте провайдер

Унаследуйтесь от `PluginToolProviderService`: он отвечает на Binder-вызовы AutoJs6, проверяет версию контракта, отклоняет инструменты, которых нет в каталоге, выполняет каждый вызов в рабочем потоке, передаёт отмену, соблюдает лимиты, закрывает каждый дескриптор и сообщает о каждом вызове ровно один раз. Вы пишете три метода:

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

В Java тот же класс расширяет `PluginToolProviderService` и переопределяет те же три метода; у каждого вспомогательного средства библиотеки контракта есть статическая форма или форма геттера для Java (см. модуль `javasample`).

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

#### 5. Входные данные, выходные данные и отмена

- `call.arguments` - JSON-объект обычных аргументов. Параметров-изображений, файлов и директорий в нём нет: читайте их через `call.requireInput(name)` / `call.input(name)` (один файл) или `call.inputsOf(name)` (файлы директории), затем `openStream()` или `readBytes(maxBytes)`.
- Возвращайте `PluginToolResult(json)`, при необходимости с `.withText(summary)` и `.withOutput(name, mimeType, file | bytes | descriptor)` для вывода в файл. Сначала спросите `call.wantsOutput(name)`, чтобы пропустить работу, которую никто не запрашивал.
- Для вывода в директорию `call.directoryOutput(name)` предоставляет `createDirectory(path)` и `openFile(path)`. `openFile` возвращает null, если файл существует и вызывающая сторона не разрешила перезапись: пропустите его и продолжайте (`existing` перечисляет такие пути). AutoJs6 перемещает файлы на место только при успешном вызове.
- Длительная работа время от времени проверяет `call.isCancelled` или вызывает `call.throwIfCancelled()`. Отмена также прерывает рабочий поток, а `call.onCancel { ... }` может остановить блокирующую работу.

#### 6. Ошибки

- Бросайте `PluginToolException(code, message)` с кодом из `PluginToolErrorCodes`, например `NOT_READY`, пока отсутствует модель, или `INPUT_UNREADABLE` для повреждённого изображения. Сообщение пишется на английском и доходит до вызывающей стороны.
- `IllegalArgumentException` (например, из `require` в Kotlin) сообщается как `INVALID_ARGUMENTS`, любое другое исключение - как `FAILED`, а всё, что произошло после отмены, - как `CANCELLED`.

#### 7. Доверие и переключатели

- Плагины, подписанные автором AutoJs6, имеют уровень OFFICIAL; плагины других авторов получают уровень USER_GRANTED после того, как пользователь авторизует их в Центре плагинов.
- Скрипты могут вызывать все инструменты включённого и авторизованного плагина.
- MCP Server держит инструменты плагинов USER_GRANTED выключенными, пока пользователь их не включит; инструментам с риском `write`, `destructive` или `network` нужен второй переключатель. Указывайте честный уровень риска: от него зависит, какой переключатель защищает инструмент.

#### 8. Лимиты

- Каталог: не более 256 KiB в UTF-8 и 64 инструментов
- Аргументы: 64 KiB; JSON результата и текст вместе: 512 KiB в UTF-8 и 192 Ki единиц UTF-16
- Входные изображения и выходные файлы: по 8 MiB; входные файлы: по 512 MiB; до 16 файлов на параметр-директорию
- Вывод в директорию: до 100000 файлов, пути до 4096 байт (255 на сегмент)
- Время: `timeoutMs` инструмента, не более 300000 мс

#### 9. Тестирование

- По возможности держите логику каждого инструмента независимой от классов Android и тестируйте её на JVM (см. `ToolLogicTest` в обоих модулях).
- На телефоне `plugins.tools.providers()` показывает состояние каждого провайдера и причины, по которым AutoJs6 отклонил каталог или инструмент; `plugins.tools.list()` показывает, что доступно.

******

### Сборка этого репозитория

******

Вторая команда использует библиотеки контракта из локального репозитория вместо Maven Central:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

Без `sign.properties` release-APK остаются неподписанными. Скопируйте `sign.properties.example` в `sign.properties` (игнорируется git), укажите в нём собственный keystore вне репозитория и заполните пароли.

******

### История изменений

******

##### v1.0.0 (2026-10-16)

* `новая функция` Tool Sample (Kotlin) и Tool Sample (Java), два примера плагинов, которые добавляют в скрипты AutoJs6 и MCP инструменты `hash` (хеши файлов), `thumbnail` (миниатюры изображений или экрана) и `split` (разбиение текстовых файлов на части)
* `новая функция` Руководство на десяти языках по созданию собственного плагина с инструментами: зависимость, манифест, каталог инструментов, провайдер, входы и выходы, ошибки, доверие и ограничения

******

### Ссылки

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [Протокол инструментов плагинов v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (на английском)
- [Публикация библиотек контракта в Maven Central](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (на английском)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### Лицензия

******

Пример распространяется под [лицензией MIT](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE): копируйте любую его часть в свой плагин.
