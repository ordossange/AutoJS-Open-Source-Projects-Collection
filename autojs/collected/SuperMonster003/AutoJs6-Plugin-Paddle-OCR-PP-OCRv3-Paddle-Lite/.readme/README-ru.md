<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Плагин распознавания текста Paddle OCR PP-OCRv3 Paddle Lite для AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Языки

******

Текущий README.md поддерживает следующие языки:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ko.md)
- Русский [ru] # текущий
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ar.md)

******

### Введение

******

Плагин AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) добавляет оптическое распознавание символов на базе PaddleOCR PP-OCRv3 и Paddle Lite, с поддержкой снимков экрана, локальных файлов изображений и необработанного ввода изображений. Это переименованный Paddle OCR (PP-OCRv3) 1.0.6. Исходное название, имя пакета и ID плагина теперь использует версия ONNX Runtime.

> **Рекомендуется версия ONNX Runtime**: [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) поддерживает четыре ABI (arm64-v8a, armeabi-v7a, x86_64 и x86). Эта версия Paddle Lite поддерживает только arm64-v8a и armeabi-v7a и будет получать только исправления ошибок.

******

### Функции

******

- Предоставляет сервис плагина `paddle-ocr-pp-ocrv3-paddle-lite`, с ID плагина `paddle-ocr-pp-ocrv3-paddle-lite` и вариантом `v3-paddle-lite`.
- Может быть установлен вместе с версией ONNX Runtime, а `ocr.paddle(image, { variant: "v3-paddle-lite" })` выбирает этот плагин.
- Поддерживает `ocr.paddle.recognizeText(image)` и `ocr.paddle.detect(image)` в AutoJs6.
- Поддерживает снимки экрана, локальные файлы изображений и необработанный ввод ARGB_8888.
- Информация о плагине, инструкции, README и CHANGELOG поддерживают испанский/французский/русский/арабский/японский/корейский/английский/упрощенный китайский/традиционный китайский Гонконга/традиционный китайский Тайваня.
- Основан на PaddleOCR PP-OCRv3, Paddle Lite и OpenCV 4.8.0.
- Изображения могут содержать до 16777216 пикселей; размер буферов необработанных изображений ограничен 64 MiB
- Размер закодированного изображения ограничен 64 MiB с поддержкой файловых дескрипторов и каналов

******

### Примеры

******

Распознать текстовое содержимое на снимке экрана:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

Распознать текстовое содержимое в локальном файле изображения, используя `test.png` как пример:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

Также доступны краткие формы:

```js
ocr.paddle.recognizeText();
ocr.paddle("test.png");
```

******

### Методы API

******

Распространенные OCR API включают:

```text
ocr.paddle.recognizeText(image)
ocr.paddle.detect(image)
ocr.paddle(image)
ocr.paddle.recognizeText()
ocr.paddle()
```

`ocr.paddle()` по умолчанию распознает текущий снимок экрана, а `ocr.paddle(path)` распознает локальный файл изображения.

******

### История выпусков

******

# v1.1.1

###### 2026/12/04

* `Улучшено` Инструкция в центре плагинов переписана и разделена на три части: начало работы, использование в скриптах и требования
* `Улучшено` Ссылки на autojs6.com заменены адресами на GitHub (срок регистрации домена истекает в марте 2027 года)

# v1.1.0

###### 2026/10/30

* `Заметка` Плагин переименован в Paddle OCR (PP-OCRv3 Paddle Lite): имя пакета `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, ID плагина `paddle-ocr-pp-ocrv3-paddle-lite`, вариант `v3-paddle-lite`; распознавание работает так же, как в 1.0.6
* `Заметка` Исходное название Paddle OCR (PP-OCRv3) и исходное имя пакета теперь принадлежат версии ONNX Runtime (начиная с 2.0.0), которая поддерживает четыре ABI и рекомендуется; установленная версия 1.0.6 позже обновится до версии ONNX Runtime, поэтому для работы с Paddle Lite установите этот плагин отдельно
* `Заметка` Оба плагина можно установить одновременно, а в скриптах этот плагин выбирается через `ocr.paddle(img, { variant: "v3-paddle-lite" })`; записи 1.0.6 и более ранние относятся к плагину до переименования
* `Исправлено` Процесс плагина аварийно завершался, когда после маленьких изображений распознавалось большое, и все последующие распознавания не выполнялись; теперь всё распознавание идёт в одном постоянном потоке

# v1.0.6

###### 2026/10/10

* `Заметка` Для упакованных приложений с этой версией нужен хост AutoJs6 6.8.0 или новее; старые хосты могут упаковать плагин только вместе с OpenCV
* `Исправлено` Нативные ошибки при загрузке модели или распознавании аварийно завершали процесс плагина; теперь они передаются хосту как ошибки
* `Улучшено` libNative.so больше не экспортирует символы OpenCV, а APK больше не содержит libopencv_java4.so и стал меньше; упакованные приложения могут использовать плагин вместе с другой версией OpenCV
* `Зависимость` Удалён OpenCV Android AAR 4.8.0; остаётся только статически связанный OpenCV Android SDK 4.8.0 с проверкой SHA-256 при загрузке

##### Дополнительную историю выпусков см.

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-ru.md)

******

### Сборка

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Сборка Release:

```powershell
.\gradlew.bat :app:assembleRelease
```

Параметры сборки берутся из `version.properties`, текущий min SDK 24 и target SDK 37.

******

### Структура ресурсов

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` предоставляет локализованные описания плагина; `plugin_instruction.md` предоставляет инструкции плагина, отображаемые хостом. README и CHANGELOG генерируются `.python/generate_markdown.py` из исходных файлов JSON.

******

### Автор

******

Версию Paddle Lite разрабатывает [TonyJiangWJ](https://github.com/TonyJiangWJ), и в сведениях о плагине разработчиком значится TonyJiangWJ.

******

### Ссылки

******

- Документация AutoJs6 OCR: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- Официальный проект PaddleOCR: https://github.com/PaddlePaddle/PaddleOCR
- Официальный проект Paddle Lite: https://github.com/PaddlePaddle/Paddle-Lite
- Официальный сайт OpenCV: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
