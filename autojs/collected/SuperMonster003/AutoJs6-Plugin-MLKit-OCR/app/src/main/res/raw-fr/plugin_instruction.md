ML Kit OCR (Chinese) utilise Google ML Kit pour reconnaître le texte chinois et le texte en alphabet latin, comme l'anglais, à l'écran ou dans des images pour les scripts AutoJs6, entièrement hors ligne sur l'appareil. Il peut renvoyer le texte seul, ou aussi la confiance et la position de chaque ligne de texte.

### Prise en main

1. Vérifiez que ce plugin est activé dans le centre des plugins d'AutoJs6.
2. Appelez `ocr.mlkit()` dans un script pour reconnaître l'écran actuel, ou `ocr.mlkit("chemin/vers/image")` pour reconnaître un fichier image; voir les exemples ci-dessous.

### Utilisation dans les scripts

Reconnaître le texte de l'écran actuel et renvoyer un tableau de chaînes (la première exécution demande l'autorisation de capture d'écran):

```js
let texts = ocr.mlkit();
console.log(texts);
```

Reconnaître le texte d'un fichier image:

```js
let texts = ocr.mlkit("./test.png");
console.log(texts);
```

Utilisez `detect` lorsque la confiance et la position sont aussi nécessaires; chaque résultat contient le texte, sa confiance et son rectangle englobant:

```js
let results = ocr.mlkit.detect("./test.png");
results
    .filter((o) => o.confidence >= 0.8)
    .forEach((o) => console.log(o.text, o.bounds));
```

- Lorsque `ocr()` est appelé directement, AutoJs6 choisit un plugin OCR activé dans l'ordre ML Kit, Paddle, Rapid, si bien que ce plugin est utilisé en premier; appelez `ocr.mlkit()` pour toujours utiliser ce plugin.

### Prérequis

- Android 7.0 ou version ultérieure et AutoJs6 6.8.0 ou version ultérieure.
- La reconnaissance de l'écran nécessite d'autoriser AutoJs6 à capturer l'écran.

Pour d'autres usages, comme les zones de reconnaissance et le filtrage des résultats, consultez le chapitre [Optical Character Recognition (OCR)](https://supermonster003.github.io/AutoJs6-Documentation/#/ocr) de la documentation AutoJs6.
