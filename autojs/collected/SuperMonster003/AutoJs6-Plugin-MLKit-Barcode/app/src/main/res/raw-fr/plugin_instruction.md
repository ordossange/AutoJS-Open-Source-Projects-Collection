ML Kit Barcode utilise Google ML Kit pour reconnaître les codes QR et les codes-barres à l'écran ou dans des images pour les scripts AutoJs6, entièrement hors ligne sur l'appareil. Les modules `barcode` et `qrcode` d'AutoJs6 s'appuient tous deux sur ce plugin pour la reconnaissance.

### Prise en main

1. Vérifiez que ce plugin est activé dans le centre des plugins d'AutoJs6.
2. Appelez `qrcode()` dans un script pour reconnaître les codes QR de l'écran actuel, ou `barcode("chemin/vers/image")` pour reconnaître les codes-barres d'une image; voir les exemples ci-dessous.

### Utilisation dans les scripts

Reconnaître un code QR de l'écran actuel et renvoyer le texte du premier résultat, ou `null` s'il n'y en a aucun (la première exécution demande l'autorisation de capture d'écran):

```js
let text = qrcode();
console.log(text);
```

Reconnaître un code-barres (codes QR compris) dans un fichier image et renvoyer le texte du premier résultat:

```js
let text = barcode("./barcode.png");
console.log(text);
```

Utilisez `detectAll` lorsque le format, la position et d'autres détails sont nécessaires; `format` limite la reconnaissance aux formats indiqués:

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

- `qrcode` ne reconnaît que les codes QR; `barcode` reconnaît tous les formats pris en charge, comme QR Code, Data Matrix, PDF417 et EAN-13.
- Passez `true` comme dernier argument pour renvoyer tous les résultats, par exemple `barcode("./codes.png", true)` renvoie un tableau de chaînes; un appel renvoie au plus 128 résultats.
- Les résultats de `detect` et `detectAll` donnent aussi accès à un contenu structuré comme les URL, le Wi-Fi et les contacts, par exemple `getUrl()` et `getWifi()`.

### Prérequis

- Android 7.0 ou version ultérieure et AutoJs6 6.8.0 ou version ultérieure.
- La reconnaissance de l'écran nécessite d'autoriser AutoJs6 à capturer l'écran.

Pour d'autres usages, consultez les chapitres [Barcode](https://supermonster003.github.io/AutoJs6-Documentation/#/barcode) et [QR Code](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) de la documentation AutoJs6.
