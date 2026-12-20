El plugin Pinyin4j ofrece a los scripts de AutoJs6 la romanización del chino carácter por carácter. Mediante el módulo global `pinyin4j`, los scripts convierten texto chino en cadenas de pinyin con formato ajustable, consultan todas las lecturas de cada carácter en Hanyu Pinyin, Wade-Giles y otros sistemas, y convierten los tonos numéricos en marcas de tono.

### Primeros pasos

1. Compruebe que este plugin está activado en el Centro de plugins de AutoJs6.
2. Ejecute `console.log(pinyin4j.of("拼音"))` en un script. Una salida `pinyin` indica que el plugin está listo. Más ejemplos a continuación.

### Uso en scripts

`pinyin4j.of` devuelve una cadena de pinyin, en minúsculas y sin tonos de forma predeterminada; `pinyin4j.as` convierte los tonos numéricos en marcas de tono:

```js
console.log(pinyin4j.of("汉语拼音"));                             // "hanyupinyin"
console.log(pinyin4j.of("汉语拼音", " "));                        // "han yu pin yin"
console.log(pinyin4j.of("汉语拼音", { tone: "MARK", sep: " " })); // "hàn yǔ pīn yīn"
console.log(pinyin4j.as("han4 yu3 pin1 yin1"));                   // "hàn yǔ pīn yīn"
```

`pinyin4j.readings` devuelve todas las lecturas de cada carácter, y la opción `system` cambia el sistema de romanización:

```js
console.log(JSON.stringify(pinyin4j.readings("重A")));                          // [["zhong4","chong2"],["A"]]
console.log(JSON.stringify(pinyin4j.readings("间", { system: "WADE_GILES" }))); // [["chien1","chien4"]]
```

Con AutoJs6 6.8.1 o posterior, los scripts también pueden usar directamente las clases Java de la biblioteca Pinyin4j original:

```js
let PinyinHelper = net.sourceforge.pinyin4j.PinyinHelper;
console.log(PinyinHelper.toHanyuPinyinStringArray("汉".charCodeAt(0))[0]); // han4
```

- La opción `tone` de `of` define el formato del tono: `WITHOUT_TONE` (predeterminado), `WITH_TONE_NUMBER` o `WITH_TONE_MARK`, también abreviados como `NO`, `NUMBER` y `MARK`.
- La opción `case` define las mayúsculas, `v` la escritura de ü y `sep` el separador entre sílabas; una cadena pasada como segundo argumento se usa como separador.
- La opción `system` de `readings` acepta `HANYU` (predeterminado), `TONGYONG`, `WADE_GILES`, `YALE`, entre otros.
- En Node.js, cárguelo con `require('autojs6:pinyin4j')`; en Bun, use `host.pinyin4j`. Los métodos son los mismos y todos devuelven una Promise.

### Requisitos

- Android 7.0 o posterior, AutoJs6 6.8.0 o posterior.
- Usar directamente las clases Java de `net.sourceforge.pinyin4j` requiere AutoJs6 6.8.1 o posterior.
- La conversión se realiza sin conexión en el dispositivo y no requiere red ni permisos adicionales.

### Preguntas frecuentes

**Motivos por los que una llamada a `pinyin4j` lanza una excepción**

Una llamada lanza una excepción cuando AutoJs6 no encuentra ningún plugin Pinyin4j utilizable, normalmente porque este plugin está desactivado en el Centro de plugins o su versión no es compatible con AutoJs6. Active o actualice este plugin en el Centro de plugins y vuelva a ejecutar el script.

**Diferencias con el plugin Pinyin**

Los dos plugins son independientes y pueden instalarse a la vez. Este plugin ofrece el módulo `pinyin4j`, devuelve cadenas de pinyin y admite varios sistemas de romanización; el plugin Pinyin ofrece el módulo `pinyin`, devuelve las lecturas candidatas de cada carácter y admite la segmentación y los modos de apellidos y topónimos.

Consulte [Documentación de AutoJs6 > Pinyin4j](https://supermonster003.github.io/AutoJs6-Documentation/#/pinyin4j) para todos los métodos y opciones, y la [página del proyecto](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j) para más información.
