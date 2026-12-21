<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Complemento Paddle OCR PP-OCRv3 Paddle Lite de reconocimiento de texto para AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Idiomas

******

El README.md actual admite los siguientes idiomas:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-fr.md)
- Español [es] # actual
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ar.md)

******

### Introduccion

******

El complemento AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) agrega reconocimiento óptico de caracteres basado en PaddleOCR PP-OCRv3 y Paddle Lite, con soporte para capturas de pantalla, archivos de imagen locales y entrada de imagen sin procesar. Es Paddle OCR (PP-OCRv3) 1.0.6 con un nuevo nombre. La edición ONNX Runtime usa ahora el nombre, el nombre de paquete y el ID de complemento originales.

> **Se recomienda la edición ONNX Runtime**: [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) admite cuatro ABI (arm64-v8a, armeabi-v7a, x86_64 y x86). Esta edición Paddle Lite solo admite arm64-v8a y armeabi-v7a y solo recibirá correcciones de errores.

******

### Funciones

******

- Proporciona el servicio de complemento `paddle-ocr-pp-ocrv3-paddle-lite`, con ID de complemento `paddle-ocr-pp-ocrv3-paddle-lite` y variante `v3-paddle-lite`.
- Se puede instalar junto con la edición ONNX Runtime, y `ocr.paddle(image, { variant: "v3-paddle-lite" })` selecciona este complemento.
- Admite `ocr.paddle.recognizeText(image)` y `ocr.paddle.detect(image)` en AutoJs6.
- Admite capturas de pantalla, archivos de imagen locales y entrada de imagen ARGB_8888 sin procesar.
- La informacion del complemento, las instrucciones, README y CHANGELOG admiten espanol/frances/ruso/arabe/japones/coreano/ingles/chino simplificado/chino tradicional de Hong Kong/chino tradicional de Taiwan.
- Basado en PaddleOCR PP-OCRv3, Paddle Lite y OpenCV 4.8.0.
- Las imágenes admiten hasta 16777216 píxeles; los búferes de imagen sin procesar se limitan a 64 MiB
- La imagen codificada admite hasta 64 MiB mediante descriptores de archivo y tuberías

******

### Uso

******

Reconocer el contenido de texto en una captura de pantalla:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

Reconocer el contenido de texto en un archivo de imagen local, usando `test.png` como ejemplo:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

Tambien hay formas abreviadas disponibles:

```js
ocr.paddle.recognizeText();
ocr.paddle("test.png");
```

******

### Metodos API

******

Las API OCR comunes incluyen:

```text
ocr.paddle.recognizeText(image)
ocr.paddle.detect(image)
ocr.paddle(image)
ocr.paddle.recognizeText()
ocr.paddle()
```

`ocr.paddle()` reconoce la captura de pantalla actual de forma predeterminada, y `ocr.paddle(path)` reconoce un archivo de imagen local.

******

### Historial de versiones

******

# v1.1.1

###### 2026/12/04

* `Mejora` Se reescribieron las instrucciones del Centro de plugins en tres partes: primeros pasos, uso en scripts y requisitos
* `Mejora` Se reemplazaron los enlaces a autojs6.com por sus direcciones en GitHub (el dominio caduca en marzo de 2027)

# v1.1.0

###### 2026/10/30

* `Nota` El complemento pasa a llamarse Paddle OCR (PP-OCRv3 Paddle Lite), con el nombre de paquete `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, el ID de complemento `paddle-ocr-pp-ocrv3-paddle-lite` y la variante `v3-paddle-lite`; el reconocimiento funciona igual que en 1.0.6
* `Nota` El nombre original Paddle OCR (PP-OCRv3) y el nombre de paquete original pasan a la edición ONNX Runtime (desde 2.0.0), que admite cuatro ABI y es la recomendada; una versión 1.0.6 instalada se actualizará más adelante a la edición ONNX Runtime, así que instale este complemento por separado para seguir usando Paddle Lite
* `Nota` Ambos se pueden instalar a la vez, y los scripts pueden seleccionar este complemento con `ocr.paddle(img, { variant: "v3-paddle-lite" })`; las entradas de 1.0.6 y anteriores corresponden al complemento antes del cambio de nombre
* `Correccion` El proceso del complemento fallaba cuando una imagen grande seguía a varias pequeñas, y todos los reconocimientos posteriores fallaban; ahora todo el reconocimiento se ejecuta en un único hilo fijo

# v1.0.6

###### 2026/10/10

* `Nota` Las aplicaciones empaquetadas que usan esta versión necesitan AutoJs6 6.8.0 o posterior como host; los hosts anteriores solo pueden empaquetarla junto con OpenCV
* `Correccion` Los fallos nativos durante la carga del modelo o la inferencia cerraban el proceso del plugin; ahora se devuelven al host como errores
* `Mejora` libNative.so ya no exporta símbolos de OpenCV y el APK ya no incluye libopencv_java4.so, por lo que es más pequeño y las aplicaciones empaquetadas pueden usarlo junto con otra versión de OpenCV
* `Dependencia` Eliminado el AAR de OpenCV para Android 4.8.0; solo queda el SDK de OpenCV para Android 4.8.0 enlazado estáticamente y verificado con SHA-256 al descargarse

##### Para mas historial de versiones, consulta

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-es.md)

******

### Compilacion

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Compilacion Release:

```powershell
.\gradlew.bat :app:assembleRelease
```

Los parametros de compilacion vienen de `version.properties`, con SDK minimo actual 24 y SDK objetivo 37.

******

### Estructura de recursos

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` proporciona descripciones localizadas del complemento; `plugin_instruction.md` proporciona instrucciones del complemento mostradas por el host. README y CHANGELOG son generados por `.python/generate_markdown.py` desde archivos fuente JSON.

******

### Autor

******

La edición Paddle Lite está desarrollada por [TonyJiangWJ](https://github.com/TonyJiangWJ), nombre que también figura en el campo de desarrollador de la información del complemento.

******

### Enlaces

******

- Documentacion OCR de AutoJs6: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- Proyecto oficial PaddleOCR: https://github.com/PaddlePaddle/PaddleOCR
- Proyecto oficial Paddle Lite: https://github.com/PaddlePaddle/Paddle-Lite
- Sitio oficial OpenCV: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
