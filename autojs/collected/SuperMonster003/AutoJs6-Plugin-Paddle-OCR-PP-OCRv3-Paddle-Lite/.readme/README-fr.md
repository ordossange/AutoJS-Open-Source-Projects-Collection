<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Plugin Paddle OCR PP-OCRv3 Paddle Lite de reconnaissance de texte pour AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Langues

******

Le README.md actuel prend en charge les langues suivantes:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-en.md)
- Français [fr] # actuel
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ar.md)

******

### Introduction

******

Le plugin AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) ajoute une reconnaissance optique de caractères basée sur PaddleOCR PP-OCRv3 et Paddle Lite, avec prise en charge des captures d'écran, des fichiers image locaux et des entrées image brutes. Il s'agit de Paddle OCR (PP-OCRv3) 1.0.6 sous un nouveau nom. L'édition ONNX Runtime reprend désormais le nom, le nom de paquet et l'ID de plugin d'origine.

> **L'édition ONNX Runtime est recommandée**: [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) prend en charge quatre ABI (arm64-v8a, armeabi-v7a, x86_64 et x86). Cette édition Paddle Lite ne prend en charge que arm64-v8a et armeabi-v7a et ne recevra plus que des corrections de bogues.

******

### Fonctions

******

- Fournit le service de plugin `paddle-ocr-pp-ocrv3-paddle-lite`, avec l'ID de plugin `paddle-ocr-pp-ocrv3-paddle-lite` et la variante `v3-paddle-lite`.
- Peut être installé avec l'édition ONNX Runtime, et `ocr.paddle(image, { variant: "v3-paddle-lite" })` permet alors de choisir ce plugin.
- Prend en charge `ocr.paddle.recognizeText(image)` et `ocr.paddle.detect(image)` dans AutoJs6.
- Prend en charge les captures d'ecran, les fichiers image locaux et les entrees image brutes ARGB_8888.
- Les informations du plugin, les instructions, le README et le CHANGELOG prennent en charge espagnol/francais/russe/arabe/japonais/coreen/anglais/chinois simplifie/chinois traditionnel de Hong Kong/chinois traditionnel de Taiwan.
- Base sur PaddleOCR PP-OCRv3, Paddle Lite et OpenCV 4.8.0.
- Les images peuvent contenir jusqu'à 16777216 pixels; les tampons bruts sont limités à 64 MiB
- Les images encodées sont limitées à 64 MiB avec prise en charge des fichiers et des tubes

******

### Utilisation

******

Reconnaitre le contenu texte d'une capture d'ecran:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

Reconnaitre le contenu texte d'un fichier image local, avec `test.png` comme exemple:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

Des formes abregees sont egalement disponibles:

```js
ocr.paddle.recognizeText();
ocr.paddle("test.png");
```

******

### Methodes API

******

Les API OCR courantes incluent:

```text
ocr.paddle.recognizeText(image)
ocr.paddle.detect(image)
ocr.paddle(image)
ocr.paddle.recognizeText()
ocr.paddle()
```

`ocr.paddle()` reconnait la capture d'ecran actuelle par defaut, et `ocr.paddle(path)` reconnait un fichier image local.

******

### Historique des versions

******

# v1.1.1

###### 2026/12/04

* `Amelioration` Réécriture des instructions affichées dans le Centre des plugins en trois parties: prise en main, utilisation dans les scripts et prérequis
* `Amelioration` Remplacement des liens vers autojs6.com par leurs adresses GitHub (ce domaine expire en mars 2027)

# v1.1.0

###### 2026/10/30

* `Note` Le plugin s'appelle désormais Paddle OCR (PP-OCRv3 Paddle Lite), avec le nom de paquet `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, l'ID de plugin `paddle-ocr-pp-ocrv3-paddle-lite` et la variante `v3-paddle-lite` ; la reconnaissance fonctionne comme dans la version 1.0.6
* `Note` Le nom d'origine Paddle OCR (PP-OCRv3) et l'ancien nom de paquet appartiennent désormais à l'édition ONNX Runtime (à partir de 2.0.0), qui prend en charge quatre ABI et est recommandée ; une version 1.0.6 installée passera ensuite à l'édition ONNX Runtime, installez donc ce plugin séparément pour continuer à utiliser Paddle Lite
* `Note` Les deux peuvent être installés en même temps, et les scripts peuvent choisir ce plugin avec `ocr.paddle(img, { variant: "v3-paddle-lite" })` ; les entrées 1.0.6 et antérieures concernent le plugin avant le changement de nom
* `Correction` Le processus du plugin plantait lorsqu'une grande image suivait de petites images, et toutes les reconnaissances suivantes échouaient; toute la reconnaissance s'exécute désormais sur un seul thread fixe

# v1.0.6

###### 2026/10/10

* `Note` Les applications empaquetées qui utilisent cette version nécessitent AutoJs6 6.8.0 ou une version ultérieure comme hôte ; les hôtes plus anciens ne peuvent l'empaqueter qu'avec OpenCV
* `Correction` Les erreurs natives lors du chargement du modèle ou de l'inférence arrêtaient le processus du plugin ; elles sont désormais renvoyées à l'hôte comme erreurs
* `Amelioration` libNative.so n'exporte plus les symboles OpenCV et l'APK n'inclut plus libopencv_java4.so ; il est plus léger et les applications empaquetées peuvent l'utiliser avec une autre version d'OpenCV
* `Dependance` Suppression de l'AAR OpenCV pour Android 4.8.0 ; seul le SDK Android OpenCV 4.8.0 lié statiquement subsiste, vérifié par SHA-256 au téléchargement

##### Pour plus d'historique des versions, voir

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-fr.md)

******

### Compilation

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Compilation Release:

```powershell
.\gradlew.bat :app:assembleRelease
```

Les parametres de compilation viennent de `version.properties`, avec le SDK minimum actuel 24 et le SDK cible 37.

******

### Structure des ressources

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` fournit les descriptions localisees du plugin; `plugin_instruction.md` fournit les instructions du plugin affichees par l'hote. README et CHANGELOG sont generes par `.python/generate_markdown.py` depuis les fichiers source JSON.

******

### Auteur

******

L'édition Paddle Lite est développée par [TonyJiangWJ](https://github.com/TonyJiangWJ), nom qui figure aussi dans le champ développeur des informations du plugin.

******

### Liens

******

- Documentation OCR AutoJs6: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- Projet officiel PaddleOCR: https://github.com/PaddlePaddle/PaddleOCR
- Projet officiel Paddle Lite: https://github.com/PaddlePaddle/Paddle-Lite
- Site officiel OpenCV: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
