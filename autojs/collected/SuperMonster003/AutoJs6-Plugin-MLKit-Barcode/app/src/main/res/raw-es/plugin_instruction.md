ML Kit Barcode usa Google ML Kit para reconocer códigos QR y códigos de barras en la pantalla o en imágenes para los scripts de AutoJs6, completamente sin conexión en el dispositivo. Los módulos `barcode` y `qrcode` de AutoJs6 dependen de este plugin para el reconocimiento.

### Primeros pasos

1. Compruebe que este plugin está activado en el centro de plugins de AutoJs6.
2. Llame a `qrcode()` en un script para reconocer los códigos QR de la pantalla actual, o a `barcode("ruta/a/la/imagen")` para reconocer los códigos de barras de una imagen; vea los ejemplos más abajo.

### Uso en scripts

Reconocer un código QR de la pantalla actual y devolver el texto del primer resultado, o `null` si no hay ninguno (la primera ejecución solicita el permiso de captura de pantalla):

```js
let text = qrcode();
console.log(text);
```

Reconocer un código de barras (incluidos los códigos QR) en un archivo de imagen y devolver el texto del primer resultado:

```js
let text = barcode("./barcode.png");
console.log(text);
```

Use `detectAll` cuando se necesiten el formato, la posición y otros datos; `format` limita el reconocimiento a los formatos indicados:

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

- `qrcode` solo reconoce códigos QR; `barcode` reconoce todos los formatos compatibles, como QR Code, Data Matrix, PDF417 y EAN-13.
- Pase `true` como último argumento para devolver todos los resultados, por ejemplo `barcode("./codes.png", true)` devuelve un array de cadenas; una llamada devuelve como máximo 128 resultados.
- Los resultados de `detect` y `detectAll` también ofrecen contenido estructurado como URL, Wi-Fi y contactos, por ejemplo `getUrl()` y `getWifi()`.

### Requisitos

- Android 7.0 o posterior y AutoJs6 6.8.0 o posterior.
- Para reconocer la pantalla hay que permitir que AutoJs6 capture la pantalla.

Para más usos, consulte los capítulos [Barcode](https://supermonster003.github.io/AutoJs6-Documentation/#/barcode) y [QR Code](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) de la documentación de AutoJs6.
