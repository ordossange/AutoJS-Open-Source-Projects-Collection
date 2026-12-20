ML Kit OCR (Chinese) usa Google ML Kit para reconocer texto en chino y en alfabeto latino, como el inglés, en la pantalla o en imágenes para los scripts de AutoJs6, completamente sin conexión en el dispositivo. Puede devolver solo el texto o también la confianza y la posición de cada línea de texto.

### Primeros pasos

1. Compruebe que este plugin está activado en el centro de plugins de AutoJs6.
2. Llame a `ocr.mlkit()` en un script para reconocer la pantalla actual, o a `ocr.mlkit("ruta/a/la/imagen")` para reconocer un archivo de imagen; vea los ejemplos más abajo.

### Uso en scripts

Reconocer el texto de la pantalla actual y devolver un array de cadenas (la primera ejecución solicita el permiso de captura de pantalla):

```js
let texts = ocr.mlkit();
console.log(texts);
```

Reconocer el texto de un archivo de imagen:

```js
let texts = ocr.mlkit("./test.png");
console.log(texts);
```

Use `detect` cuando también se necesiten la confianza y la posición; cada resultado contiene el texto, su confianza y su rectángulo delimitador:

```js
let results = ocr.mlkit.detect("./test.png");
results
    .filter((o) => o.confidence >= 0.8)
    .forEach((o) => console.log(o.text, o.bounds));
```

- Cuando se llama directamente a `ocr()`, AutoJs6 elige un plugin de OCR activado en el orden ML Kit, Paddle, Rapid, por lo que este plugin se usa primero; llame a `ocr.mlkit()` para usar siempre este plugin.

### Requisitos

- Android 7.0 o posterior y AutoJs6 6.8.0 o posterior.
- Para reconocer la pantalla hay que permitir que AutoJs6 capture la pantalla.

Para más usos, como las regiones de reconocimiento y el filtrado de resultados, consulte el capítulo [Optical Character Recognition (OCR)](https://supermonster003.github.io/AutoJs6-Documentation/#/ocr) de la documentación de AutoJs6.
