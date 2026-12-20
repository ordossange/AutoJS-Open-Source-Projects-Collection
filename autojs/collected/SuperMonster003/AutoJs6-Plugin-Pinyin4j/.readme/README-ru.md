<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-pinyin4j-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Плагин Pinyin4j для преобразования китайского текста в пиньинь Hanyu</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Pinyin4j?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Pinyin4j?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Pinyin4j?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Языки (Languages)

******

Текущий README.md поддерживает следующие языки:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/.readme/README-ko.md)
- Русский [ru] # текущий
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/.readme/README-ar.md)

******

### Введение

******

Плагин Pinyin4j добавляет в AutoJs6 легковесную посимвольную романизацию. Скрипты могут формировать строку Hanyu Pinyin, получать все словарные чтения как матрицу по кодовым точкам Unicode в системах Hanyu, Tongyong, Wade-Giles, MPS2, Yale или Gwoyeu Romatzyh и превращать цифровые тоны в тоновые знаки.

Плагин представляет собой отдельно устанавливаемый APK, работающий в собственном процессе; AutoJs6 обнаруживает его автоматически через механизм плагинов и общается с ним по AIDL. Преобразование выполняет классическая Java библиотека [pinyin4j](https://github.com/belerweb/pinyin4j) (`com.belerweb:pinyin4j:2.5.1`); измеренный release занимает лишь 376 KiB, а преобразование целиком происходит локально на устройстве без доступа к сети. Начиная с AutoJs6 v6.8.0 модуль `pinyin4j` хоста реализуется этим плагином.

Этот плагин и [Pinyin](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin) являются родственными плагинами: этот плагин при крошечном размере дает простую и надежную посимвольную транскрипцию, а плагин Pinyin содержит полные словари и сегментацию Jieba, поддерживая разрешение неоднозначных чтений и режим фамилий для сценариев, где важна точность чтения. Оба можно установить одновременно; подробности в разделе `Сравнение Родственных Плагинов` ниже.

******

### Основные Возможности

******

- Работает из коробки: после установки AutoJs6 обнаруживает плагин автоматически, перезапуск хоста не нужен; скрипты сразу используют глобальный объект `pinyin4j`.
- Предельная легковесность: измеренный release занимает лишь 376 KiB, реализация на чистой JVM без каких-либо нативных библиотек, совместим со всеми архитектурами CPU.
- Три формата тонов: без тонов, цифровые тоны (`han4`) и тоновые знаки (`hàn`), на выбор.
- Гибкий вывод: настраиваемый регистр букв, три способа записи `ü` (`lv` / `lu:` / `lü`) и произвольный разделитель слогов.
- Тоновая утилита: `pinyin4j.as(text)` за один шаг превращает текст с цифровыми тонами в форму с тоновыми знаками.
- Все чтения и шесть систем: `pinyin4j.readings(text, options)` возвращает упорядоченную строку кандидатов для каждой кодовой точки Unicode и поддерживает Hanyu, Tongyong, Wade-Giles, MPS2, Yale и Gwoyeu Romatzyh.
- Нестрогие значения: параметры не зависят от регистра и принимают несколько кратких псевдонимов (например `tone: "MARK"`); недопустимые значения дают локализованные сообщения об ошибках.
- Полностью офлайн: преобразование опирается на встроенные данные и выполняется локально на устройстве, без каких-либо сетевых запросов.
- Многоязычность: метаданные плагина, инструкции, README и журнал изменений доступны на 10 языках.

******

### Использование

******

1. Обновите AutoJs6 до внутренней сборки 3923 (6.7.1 Alpha4) или выше; начиная с v6.8.0 возможности пиньиня полностью переданы плагинам, поэтому рекомендуется последняя версия.
2. Скачайте APK плагина со страницы [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/releases) и установите его на устройство с AutoJs6, либо установите его онлайн прямо из центра плагинов AutoJs6.
3. Откройте центр плагинов AutoJs6, убедитесь, что плагин `Pinyin4j` распознан, выдайте разрешение и включите его.
4. Вызывайте глобальный объект `pinyin4j` прямо в скриптах, следуя примерам из раздела `Быстрый Старт` ниже; также можно сначала выполнить скрипт из раздела `Быстрая Самопроверка`, чтобы убедиться, что плагин активен.

> Плагин поставляется единственным универсальным пакетом (чистая JVM, без вариантов под архитектуры CPU) и поддерживает устройства с Android 7.0 (API 24) и выше. У плагина нет собственного интерфейса, он не создает значок на рабочем столе; AutoJs6 обнаруживает его и управляет им централизованно.

******

### Быстрый Старт

******

Базовое преобразование: по умолчанию выводится пиньинь строчными буквами без тонов; вторым аргументом можно сразу передать разделитель:

```javascript
console.log(pinyin4j.of("汉语拼音"));                             // "hanyupinyin"
console.log(pinyin4j.of("汉语拼音", " "));                        // "han yu pin yin"
console.log(pinyin4j.of("汉语拼音", { tone: "MARK", sep: " " })); // "hàn yǔ pīn yīn"
```

Цифровые тоны и способы записи `ü`:

```javascript
console.log(pinyin4j.of("旅游", { tone: "NUMBER" }));             // "lv3you2"
console.log(pinyin4j.of("旅游", { tone: "NUMBER", v: "U:" }));    // "lu:3you2"
console.log(pinyin4j.of("旅游", { tone: "MARK" }));               // "lǚyóu"
```

Тоновая утилита: превращение текста с цифровыми тонами в тоновые знаки:

```javascript
console.log(pinyin4j.as("han4 yu3 pin1 yin1"));                   // "hàn yǔ pīn yīn"
```

Все варианты чтения и другие системы романизации:

```javascript
console.log(pinyin4j.readings("重A𠀀"));
// [["zhong4", "chong2"], ["A"], ["𠀀"]]

console.log(pinyin4j.readings("间", { system: "WADE_GILES" }));
// [["chien1", "chien4"]]
```

******

### Параметры

******

`pinyin4j.of(text, options)` поддерживает следующие параметры (в скобках указаны краткие имена ключей):

| Параметр | По умолчанию | Описание |
|---|---|---|
| `caseType` (`case`) | `LOWERCASE` | Регистр вывода: `LOWERCASE` строчные, `UPPERCASE` прописные |
| `toneType` (`tone`) | `WITHOUT_TONE` | Формат тонов: `WITHOUT_TONE` без тонов, `WITH_TONE_NUMBER` цифровые тоны, `WITH_TONE_MARK` тоновые знаки |
| `vCharType` (`v`, `vChar`) | `WITH_V` | Способ записи `ü`: `WITH_V` (`lv`), `WITH_U_AND_COLON` (`lu:`), `WITH_U_UNICODE` (`lü`); в формате тоновых знаков по умолчанию переключается на `WITH_U_UNICODE` |
| `separator` (`sep`) | `""` | Разделитель между слогами, любая строка; завершающий разделитель в конце вывода удаляется |

Значения не зависят от регистра и принимают краткие псевдонимы, например `tone: "MARK"` / `"NUMBER"` / `"NO"`, `case: "UP"` / `"LOW"`, `v: "V"` / `"U:"` / `"U"`. Передача недопустимого значения вызывает исключение с локализованным сообщением.

******

### API Скриптов

******

Глобальный объект `pinyin4j` предоставляет следующие методы (прямой вызов `pinyin4j(text, options)` эквивалентен `pinyin4j.of`):

```text
pinyin4j(text, options?)      -> string
pinyin4j.of(text, options?)   -> string
pinyin4j.of(text, separator)  -> string
pinyin4j.as(text)             -> string
pinyin4j.readings(text, options?) -> string[][]
```

- `of` обходит кодовые точки Unicode и напрямую запрашивает закрепленный словарь pinyin4j 2.5.1: преобразуются все 20 378 символов BMP с записями (включая `〇`), а точки без записей и из дополнительных плоскостей сохраняются целиком. По-прежнему выбирается только первое чтение без контекстного разрешения неоднозначности.
- `readings` возвращает упорядоченный `string[][]` с одной строкой на кодовую точку Unicode. Для Hanyu по умолчанию используются строчные буквы и цифровые тоны с прежними параметрами case/tone/v; `romanization` (или `system`) выбирает Hanyu, Tongyong, Wade-Giles, MPS2, Yale или Gwoyeu Romatzyh. Другие системы отклоняют параметры форматирования только для Hanyu, а разделитель к матрицам не применяется.
- AutoJs6 согласует `pinyin4j.readings.version = 1`: старые плагины безопасно дают одно чтение Hanyu в строке, а другие системы требуют новый плагин. Node.js асинхронно вызывает тот же provider через `autojs6:bridge.callAutoJs` с явной capability `pinyin4j`.
- Вторым аргументом `of` может быть как объект параметров, так и просто строка, используемая как разделитель.
- `as` преобразует только полные распознанные слоги с цифрой тона от `0` до `4`, сохраняет регистр и принимает `v`, `u:` или `ü`; неверные слоги, цифра `5` и фрагменты рядом с буквами или цифрами остаются без изменений. Этот метод соответствует `asTone` в AIDL интерфейсе плагина.
- Значения параметров не зависят от регистра и принимают несколько кратких форм (см. `Параметры` выше); недопустимые значения вызывают исключение с локализованным сообщением.
- Все методы возвращают результат синхронно; первое преобразование лениво загружает словарь pinyin4j и поэтому медленнее установившихся вызовов, что отражено в тесте производительности.

******

### Быстрая Самопроверка

******

После установки и включения плагина выполните этот однострочный скрипт:

```javascript
console.log(pinyin4j.of("拼音"));
```

Если выводится `pinyin`, плагин работает нормально.

******

### Частые Вопросы

******

#### Как убедиться, что плагин работает?

Откройте центр плагинов AutoJs6; если плагин `Pinyin4j` виден и включен, хост его распознал. Затем запустите скрипт из раздела `Быстрая Самопроверка` выше; вывод `pinyin` означает, что все работает.

#### Скрипт сообщает об отсутствии плагина или что `pinyin4j` недоступен?

Убедитесь, что внутренняя сборка AutoJs6 не ниже 3923, а плагин установлен, авторизован и включен в центре плагинов. Начиная с AutoJs6 v6.8.0 хост больше не содержит библиотеку pinyin4j; эту возможность целиком обеспечивает данный плагин.

#### Почему в списке приложений и на рабочем столе нет значка плагина?

Так и задумано. У плагина нет собственного интерфейса, и он не создает значок запуска; после установки AutoJs6 обнаруживает и вызывает его в фоне, а все взаимодействие происходит внутри AutoJs6.

#### Чтение иероглифа с несколькими чтениями не соответствует ожиданиям (например "重庆" не читается как chongqing)?

`pinyin4j.of` по-прежнему берет первое словарное чтение каждого символа. `pinyin4j.readings` возвращает все словарные варианты, но не выбирает между ними по контексту фразы. Для контекстного разрешения, словарей фраз или фамилий используйте родственный плагин [Pinyin](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin).

#### Почему `pinyin4j.asTone(text)` из документации или старых скриптов не работает?

На стороне хоста метод называется `pinyin4j.as(text)`; `asTone` является именем метода в AIDL интерфейсе плагина, и ведут они себя одинаково. В скриптах используйте `pinyin4j.as(text)`.

#### Обращается ли плагин к сети или запрашивает чувствительные разрешения?

Нет. Данные для преобразования встроены в установочный пакет, а преобразование происходит локально на устройстве; манифест плагина объявляет только разрешение плагина для связи с AutoJs6, не запрашивая сети, хранилища и других чувствительных системных разрешений.

#### Как выбрать между этим плагином и родственным плагином Pinyin?

Выбирайте этот плагин, когда достаточно легковесной посимвольной транскрипции или полного списка вариантов и важен размер установочного пакета; выбирайте [Pinyin](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin), когда нужны контекстное разрешение неоднозначных чтений, сегментация, словари фраз или чтения фамилий. Они не конфликтуют и могут быть установлены вместе; подробности в разделе `Сравнение Родственных Плагинов` ниже.

******

### Разрешения И Безопасность

******

Плагин спроектирован так, чтобы поверхность данных и разрешений была минимальной:

- Минимальные разрешения: манифест объявляет только разрешение плагина AutoJs6 (`org.autojs.permission.PLUGIN`), без запросов сети, хранилища, камеры и других чувствительных системных разрешений.
- Локальное преобразование: преобразуемый текст передается только внутри устройства через Binder; данные преобразования полностью встроены, все происходит офлайн, и данные не покидают устройство.
- Подпись и авторизация: AutoJs6 проверяет подпись плагина, а плагин должен быть авторизован и включен в центре плагинов, прежде чем скрипты смогут его вызывать; сервис и точка пробуждения защищены разрешением плагина, поэтому сторонние приложения не могут вызывать их напрямую.
- Открытость и проверяемость: код плагина и конвейер генерации документации полностью открыты, а преобразование выполняет широко используемая библиотека с открытым исходным кодом pinyin4j.

Устанавливайте плагин только с официальной страницы [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/releases) или из центра плагинов AutoJs6; пакет неизвестного происхождения может быть подменен, даже если имя и номер версии выглядят одинаково.

******

### Сравнение Родственных Плагинов

******

AutoJs6 предлагает два официальных плагина пиньиня с разными акцентами; их можно установить одновременно:

| Критерий | [Pinyin4j](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j) | [Pinyin](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin) |
|---|---|---|
| Базовая реализация | Классическая Java библиотека `pinyin4j` | Встроенные словари + сегментация Jieba |
| Глобальный объект | `pinyin4j` | `pinyin` |
| Несколько чтений | Все варианты через `readings`, без контекстного разрешения | Поддерживается, может вернуть все варианты |
| Сегментация и словосочетания | Не поддерживается, посимвольное преобразование | Поддерживается (словарь словосочетаний + Jieba) |
| Режим фамилий | Не поддерживается | Поддерживается |
| Форма вывода | Форматированная строка или матрица по Unicode | Двумерный массив вариантов (комбинируется через `compact()`) или компактная строка |
| Стили и форматы | 6 систем; Hanyu: 3 тона + регистр + формы `ü` | 6 стилей пиньиня |
| Размер пакета | 376 KiB ([измерение release](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/docs/performance/apk-size-baseline-2026-09-01.md)) | 5.95 MiB ([измеренный full release](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin/blob/master/docs/size/packaging-strategy-2026-09-01.md), встроенные словари) |
| Профиль производительности | Легкий посимвольный путь; [измерения JVM/Android](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/docs/performance/conversion-baseline-2026-09-01.md) | [Измерение сегментатора](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin/blob/master/docs/benchmarks/segmenter-reuse-2026-09-01.md); более тяжелые словарь, сегментация и многозначные чтения, зависящие от режима |
| Подходит для | Приоритет размера и простоты: быстрая посимвольная транскрипция | Приоритет точности: неоднозначные чтения, словосочетания, имена |

Два плагина не зависят друг от друга и не конфликтуют; после установки обоих скрипты могут по необходимости вызывать `pinyin4j` и `pinyin` по отдельности. Подробности о плагине Pinyin смотрите в [AutoJs6-Plugin-Pinyin](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin).

******

### Интерфейс Плагина

******

Следующая информация предназначена разработчикам хоста AutoJs6 и плагинов; хост использует эти идентификаторы для обнаружения плагина и согласования возможностей:

```text
application id: io.github.supermonster003.autojs6.plugin.pinyin4j
plugin id: pinyin4j
engine: pinyin4j
variant: default
discovery action: org.autojs.plugin.PINYIN4J
discovery category: pinyin4j
wake action: org.autojs.plugin.action.WAKE
binder interface: IPinyin4jPlugin
binder methods: getInfo / of / asTone / readings
minimum host build: 3923
native library: none (pure JVM, all ABIs)
library: com.belerweb:pinyin4j:2.5.1
```

`Pinyin4jPluginService` отвечает на `org.autojs.plugin.PINYIN4J` (category `pinyin4j`) и предоставляет 4 метода через `IPinyin4jPlugin`. `readings` добавлен в конец для сохранения порядка transaction, возвращает строго ограниченную JSON-матрицу и объявлен целочисленной capability `pinyin4j.readings.version = 1`; старые хосты продолжают использовать `of` и `asTone`. Ошибочные параметры вызывают `IllegalArgumentException`. Сервис и `WakeActivity` защищены `org.autojs.permission.PLUGIN`.

******

### Дорожная Карта

******

ROADMAP.md хранит проверяемые свидетельства по вехам. M3 завершен в v1.3.0: границы Unicode и тонов, матрицы всех чтений, шесть систем, добавочное согласование AIDL, маршруты Rhino/Node.js и Hanyu fallback для старых плагинов реализованы и проверены. Базовые данные M4 по рискам, скорости, размеру и выбору остаются готовыми.

- [Открыть ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/ROADMAP.md)

******

### История Выпусков

******

#### v1.4.2

_2026/12/05_

- `Улучшение` Инструкция в центре плагинов переписана и разделена на четыре части: начало работы, использование в скриптах, требования и частые вопросы
- `Улучшение` Ссылки на autojs6.com заменены адресами на GitHub (срок регистрации домена истекает в марте 2027 года)

#### v1.4.1

_2026/11/18_

- `Улучшение` У значка плагина убран цветной фон, прежнее изображение "拼" сохранено, а его цвет теперь зависит от светлой или тёмной темы

#### v1.4.0

_2026/11/03_

- `Функция` Скрипты снова могут напрямую использовать Java-классы пакета net.sourceforge.pinyin4j (например, net.sourceforge.pinyin4j.PinyinHelper) так же, как до AutoJs6 6.8.0 (требуется AutoJs6 6.8.1 или новее)

##### Больше истории выпусков

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/app/src/main/assets/doc/CHANGELOG-ru.md)

******

### Сборка

******

Этот раздел предназначен разработчикам, желающим собрать плагин из исходников.

Собрать debug APK:

```powershell
.\gradlew.bat :app:assembleDebug
```

Собрать release APK (единственный универсальный пакет; после настройки подписи в неотслеживаемом `sign.properties` подписывается автоматически):

```powershell
.\gradlew.bat :app:assembleRelease
```

Для создания проверенного архива выпуска запустите `py .python/prepare_release.py`. Скрипт проверяет сгенерированную документацию, собирает и проверяет подписанный universal APK, сверяет метаданные версии, вычисляет CRC32 и SHA-256, затем атомарно записывает APK, `SHA256SUMS.txt` и английский `RELEASE_NOTES.md` в `app/releases/v<версия>`.

Параметры сборки собраны в `version.properties`: минимальный SDK 24 (Android 7.0), целевой SDK 37, текущая версия 1.4.2.

******

### Локализация И Генерация Документации

******

```text
.readme/common.json
.readme/lang_*.json
.readme/template_readme.md
.readme/template_plugin_instruction.md
.changelog/lang_*.json
.changelog/template_changelog.md
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG-*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` содержит локализованное описание плагина и сообщения об ошибках, а `plugin_instruction.md` содержит инструкции, отображаемые в центре плагинов хоста. README, журнал изменений и инструкции генерируются из JSON источников: отредактируйте источники в `.readme/` и `.changelog/`, затем выполните `py .python/generate_markdown.py`, чтобы пересоздать все артефакты; сгенерированные артефакты никогда не правятся вручную. Команда `py .python/generate_markdown.py --check` проверяет синхронность источников и артефактов.

******

### Лицензия

******

Код проекта распространяется под лицензией [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/LICENSE). Преобразование в пиньинь выполняет библиотека [pinyin4j](https://github.com/belerweb/pinyin4j) (`com.belerweb:pinyin4j:2.5.1`).

******

### Ссылки

******

- Документация AutoJs6 Pinyin4j: https://supermonster003.github.io/AutoJs6-Documentation/#/pinyin4j
- Проект AutoJs6: https://github.com/SuperMonster003/AutoJs6
- Родственный плагин Pinyin: https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin
- Проект pinyin4j: https://github.com/belerweb/pinyin4j
- Координаты Maven pinyin4j: https://mvnrepository.com/artifact/com.belerweb/pinyin4j


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j/blob/master/docs/16kb.md)
