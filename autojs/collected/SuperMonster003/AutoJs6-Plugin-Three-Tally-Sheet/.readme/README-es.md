<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-tally-sheet-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Lectura, escritura, conversión y edición de hojas de cálculo XLSX / XLS / CSV / ODS, con gráficos, relleno de plantillas y conversión de hojas en imágenes, visor integrado y entradas en el gestor de archivos</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Idiomas (Languages)

******

El README.md actual admite los siguientes idiomas:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-fr.md)
- Español [es] # actual
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ar.md)

******

### Introducción

******

3-Tally Sheet es el complemento de hojas de cálculo de AutoJs6 y también una herramienta de hojas de cálculo que funciona sin AutoJs6. Lee y escribe archivos XLSX / XLSM, XLS, CSV / TSV y ODS, con estilos, fórmulas, celdas combinadas, formato condicional, validación de datos, imágenes, gráficos y libros cifrados, y además convierte, combina, divide y elimina duplicados entre estos formatos, rellena plantillas con datos para generar informes o dibuja hojas de cálculo como imágenes; el visor y el editor integrados abren directamente las hojas de cálculo del dispositivo.

Las hojas de cálculo se procesan dentro del complemento con Apache POI 5.5.1, y los archivos ODS se leen y escriben con SODS 1.10.1, lo que mantiene ligero el host AutoJs6. Los scripts de AutoJs6 leen y escriben hojas de cálculo mediante el módulo global `xlsx`; los datos viajan en bloques de filas y los archivos grandes pueden leerse y escribirse como flujos. El visor se abre desde el gestor de archivos de AutoJs6, desde "Abrir con" en otras aplicaciones o desde la pantalla de inicio del complemento.

> El módulo `xlsx` de los scripts de AutoJs6 y las entradas del gestor de archivos requieren AutoJs6 6.8.1 (compilación interna 6642) o posterior; las versiones anteriores de AutoJs6 muestran el complemento como incompatible en el centro de complementos. El visor, el editor y la caja de herramientas no dependen de AutoJs6 y funcionan por sí solos.

******

### Funciones Destacadas

******

- Lectura: XLSX / XLSM, XLS, CSV / TSV y ODS; devuelve matrices de filas o filas de objetos con la primera fila como claves, conserva el tipo de números, textos, booleanos, fechas y celdas vacías, y también puede devolver fórmulas, estilos y el texto mostrado según el formato numérico.
- Escritura y estilos: fuentes, rellenos, bordes, alineación y ajuste de texto, formatos de número y fecha, anchos de columna y altos de fila, celdas combinadas, paneles inmovilizados, filtros automáticos, hipervínculos, comentarios e imágenes.
- Fórmulas: los resultados de las fórmulas escritas se calculan al guardar, y el libro completo puede recalcularse; la lectura devuelve por defecto los resultados calculados de las fórmulas.
- Formato condicional y validación de datos: valor de celda, expresión, N superiores, valores duplicados, escalas de color, barras de datos y conjuntos de iconos (estos tres últimos no se admiten en archivos XLS); listas desplegables, reglas de número, fecha, longitud de texto y fórmula personalizada.
- Hojas grandes: con más de 1 millón de celdas se puede pasar a la lectura en flujo (devoluciones de llamada por lotes) y a la escritura en flujo (sin límite de filas).
- CSV: detecta automáticamente la codificación (incluidas GBK / GB18030 y UTF-16) y el delimitador, y usa la codificación de lectura predeterminada de la pantalla de ajustes (GB18030 de fábrica) cuando no puede determinarla, por ejemplo en un archivo muy corto; escribe por defecto UTF-8 con BOM, de modo que Excel abre el archivo sin caracteres ilegibles.
- Cifrado: abre y escribe libros XLSX (Agile AES-256) y XLS (RC4) protegidos con contraseña, y puede poner o quitar la contraseña de un archivo existente.
- ODS (desde la 1.1.0): lee y escribe los archivos ODS que usan LibreOffice y otros paquetes ofimáticos, incluidos los archivos cifrados y sus gráficos, y pasa automáticamente a la lectura en flujo con los archivos más grandes; las funciones de ODS y de XLSX no se corresponden por completo, y el contenido que se pierde al escribir se enumera en advertencias `ODS_LOSSY` (véase "Formatos Admitidos" más abajo).
- Gráficos (desde la 1.1.0): de columnas, de barras, de líneas, circulares, de anillo, de áreas, de dispersión, radiales y de burbujas, y los de columnas y de barras pueden ser apilados o apilados al 100%; los scripts pueden añadir, leer, modificar y eliminar los gráficos de archivos XLSX / XLSM y ODS, y el escritor en flujo también puede añadir gráficos.
- Relleno de plantillas (desde la 1.1.0): en una plantilla XLSX / XLSM, XLS u ODS se marcan los lugares que hay que rellenar con marcadores encerrados entre `{{` y `}}`, y basta con pasar los datos para generar un informe; admite la copia de filas por cada elemento de una matriz (las fórmulas del bloque se amplían con ellas), bucles anidados, la copia horizontal de grupos de columnas para formar tablas cruzadas, la conservación de contenido según una condición, una hoja por elemento y marcadores de imagen.
- Conversión de hojas en imágenes (desde la 1.1.0): dibuja como imágenes PNG, JPG o WebP las hojas o los rangos de un archivo, las matrices de filas de un script o un libro abierto pero aún no guardado, con los estilos, las celdas combinadas, las imágenes y los gráficos dibujados tal como los muestra el visor; cuando la hoja es demasiado grande, se divide automáticamente en páginas y se generan varias imágenes.
- Visor y editor: muestra estilos, formato condicional, hipervínculos, comentarios, imágenes y gráficos, con fila de encabezado y primera columna inmovilizadas, desplazamiento en ambos sentidos, cambio entre hojas, ordenación y búsqueda, y exporta como imagen el rango usado o la selección (desde la 1.1.0); edición de valores, fórmulas, filas y columnas, hojas, estilos, ancho de columna y alto de fila, copiar y pegar celdas con sus estilos (las fórmulas se ajustan a la nueva posición), inserción de gráficos sobre una selección y edición o eliminación de gráficos (desde la 1.1.0), con deshacer y rehacer; los archivos se abren listos para editar, "Modo de solo lectura" en el menú de arriba a la derecha cambia a solo consulta, y el menú lateral de arriba a la izquierda permite guardar como, abrir otra hoja de cálculo o un archivo reciente (desde la 1.1.0).
- Caja de herramientas y entradas del gestor de archivos: siete herramientas para conversión de formato, combinación de archivos u hojas, división de hojas, recodificación de CSV, eliminación de duplicados, relleno de plantillas y conversión en imágenes (las dos últimas desde la 1.1.0); las tareas largas se ejecutan en segundo plano y muestran el progreso en una notificación, y los asistentes pueden mostrar el código de script equivalente (desde la 1.1.0). El gestor de archivos de AutoJs6 abre directamente las hojas de cálculo con el complemento y ofrece las herramientas de conversión (desde la 1.1.0 también a ODS y a imagen), combinación, división y recodificación de CSV; sin acceso a todos los archivos, sus resultados se abren como copia.
- Ajustes: carpeta de salida de la caja de herramientas, codificaciones predeterminadas para leer y escribir CSV y BOM, icono del lanzador, idioma y tema de la interfaz, y búsqueda de actualizaciones.

#### Formatos Admitidos

La compatibilidad con cada formato es la siguiente. El relleno de plantillas acepta plantillas XLSX / XLSM, XLS y ODS, y el formato de salida depende de la extensión del archivo de salida; la conversión en imágenes acepta todos los formatos de la tabla siguiente:

| Formato | Lectura y escritura en scripts | Visualización y edición | Gráficos | Notas |
| --- | --- | --- | --- | --- |
| XLSX / XLSM | Sí | Sí | Sí | Las macros de XLSM se conservan sin cambios y nunca se ejecutan |
| XLS | Sí | Sí | No | Sin escalas de color, barras de datos ni conjuntos de iconos; el cifrado es RC4 |
| CSV / TSV | Sí | Sí | No | Solo valores, sin estilos ni fórmulas; la codificación y el delimitador se detectan automáticamente |
| ODS | Sí (desde la 1.1.0) | Sí (desde la 1.1.0) | Sí (desde la 1.1.0) | La lectura y la escritura pueden perder contenido, véase la nota siguiente; el escritor en flujo no admite ODS |

Los archivos ODS se procesan dentro del complemento mediante una conversión, y sus funciones no se corresponden una a una con las de XLSX. Se pueden conservar los valores, las fórmulas, los estilos habituales (fuente, color, bordes, alineación y ajuste de texto), las celdas combinadas, el ancho de columna y el alto de fila, los paneles inmovilizados, los comentarios, las imágenes y los gráficos; los formatos de número personalizados, los hipervínculos, la validación de datos, los filtros automáticos, los rangos con nombre, la protección de hojas, el formato de partes del texto de una celda, parte del formato condicional y algunos detalles de los gráficos pueden perderse al leer o escribir ODS. Cuando un script escribe o guarda un ODS, el contenido perdido se enumera por tipo en `warnings` del resultado como `ODS_LOSSY`; antes de que el editor sobrescriba un archivo ODS por primera vez, enumera el contenido que se perderá, y el botón predeterminado es "Guardar como". Los ODS cifrados se pueden leer (los tres métodos de cifrado de las distintas versiones de LibreOffice) y escribir (LibreOffice puede abrirlos; Excel no puede abrir ningún ODS protegido con contraseña); los ODS que superan el límite de carga completa (la mitad del límite de XLSX en el mismo dispositivo) pasan automáticamente a la lectura en flujo.

******

### Uso

******

1. Descargue el APK desde [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases) e instálelo. Hay un único paquete para todas las ABI.
2. Al abrir el complemento desde el lanzador, conceda el acceso a todos los archivos cuando se solicite, para que el visor y la caja de herramientas puedan leer y escribir los archivos que elija; los scripts no necesitan este permiso para procesar archivos.
3. Para usarlo en scripts de AutoJs6 o en el gestor de archivos, actualice AutoJs6 a 6.8.1 (compilación interna 6642) o posterior y compruebe que el complemento está activado en el centro de complementos.

> El complemento es compatible con dispositivos con Android 7.0 (API 24) o posterior. Su única biblioteca nativa procede de Jetpack Compose y está alineada a páginas de memoria de 16 KB, por lo que un único paquete sirve para todas las ABI.

******

### Compatibilidad

******

- Android 7.0 (API 24) o posterior, un único paquete para todas las ABI (unos 6.9 MiB; unos 6.2 MiB en la 1.0.0, y el aumento procede sobre todo del motor ODS y de las funciones de gráficos, relleno de plantillas y conversión en imágenes); el visor, el editor y la caja de herramientas no dependen de AutoJs6.
- Scripts de AutoJs6 y gestor de archivos: requieren AutoJs6 6.8.1 (compilación interna 6642) o posterior.
- Los métodos de script añadidos en la 1.1.0 (archivos ODS, `xlsx.fill`, `renderImage` y los métodos de gráficos) requieren la misma versión de AutoJs6 indicada arriba; cuando una versión nueva de AutoJs6 se usa con la versión 1.0.0 de este complemento, estos métodos informan de `UNSUPPORTED` y piden actualizar el complemento.
- Aplicaciones empaquetadas por AutoJs6: deben empaquetarse con AutoJs6 6.8.1 (compilación interna 6642) o posterior, y este complemento debe estar instalado en el dispositivo que las ejecuta. El empaquetado añade automáticamente el permiso `org.autojs.plugin.xlsx.permission.RUNTIME`: siempre a los proyectos Rhino, y también a los proyectos Node.js (que declaran `files` o no restringen las capacidades) y a los proyectos Bun (que declaran `xlsx.control`); no hace falta añadirlo a mano en `project.json`.
- Node.js: requiere el complemento Node.js Runtime 2.2.0 o posterior, cargado con `require('autojs6:xlsx')`; el proyecto declara `files` en `node.permissions` de `project.json`, además de `files.write` para escribir archivos y `ui` para abrir el visor.
- Bun: requiere el complemento Bun Runtime 0.23.0 o posterior (Android 13 o posterior), usado mediante `host.xlsx`; active `xlsx.control` en la pantalla de ajustes de Bun Runtime.
- Dispositivos probados: emulador de Android 7.0 (API 24), Sony G8441 (Android 9), Sony XQ-AT72 (Android 12), Sony XQ-DQ72 y emulador de Android 13, Xiaomi Pad 23046RP50C (HyperOS, Android 15), OnePlus OPD2413 (ColorOS 15, Android 15).

******

### API De Script

******

Los scripts usan estas funciones mediante el módulo global `xlsx` (también disponible como `$xlsx`) (referencia completa: [módulo xlsx](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx) en la documentación de AutoJs6):

```javascript
let rows = xlsx.read("./orders.xlsx", { sheet: "Sheet1" });
let items = xlsx.read("./orders.xlsx", { header: true, range: "A1:F200" });
console.log(rows.length, items[0].name, items[0].date instanceof Date);

xlsx.write("./report.xlsx", [
    ["Item", "Qty", "Price", "Total"],
    ["Pen", 3, 1.5, { f: "B2*C2" }],
    ["Book", 2, 12, { f: "B3*C3" }],
], { header: true, styles: { header: { font: { bold: true }, fill: "#DDEBF7" } }, columnWidths: "auto", freeze: { rows: 1 } });

let wb = xlsx.open("./report.xlsx");
wb.sheet(1).addConditionalFormat("D2:D3", { type: "cellIs", operator: "gt", value: 10, style: { font: { color: "#C00000" } } });
wb.save();
wb.close();

let big = xlsx.open("./big.xlsx", { mode: "stream" });
big.sheet(1).eachRow((batch, startRow) => console.log(startRow, batch.length), { batch: 1000 });
big.close();

xlsx.convert("./orders.xlsx", "./orders.csv", { encoding: "GBK" });
xlsx.view("./report.xlsx", { title: "Report" }).on("select", (e) => console.log(e.row, e.values));

let charts = xlsx.open("./report.xlsx");
charts.sheet(1).addChart({ type: "column", title: "Total", categories: "A2:A3", series: [{ name: "D1", values: "D2:D3" }], anchor: "F2:M18" });
charts.save();
charts.close();
xlsx.convert("./report.xlsx", "./report.ods");
xlsx.renderImage("./report.xlsx", "./report.png", { range: "A1:D3", scale: 2 });
xlsx.fill("./invoice-template.xlsx", "./invoice.xlsx", { no: "A-1", items: [{ name: "Pen", qty: 3 }, { name: "Book", qty: 2 }] });
```

- La capa de conveniencia (`read`, `write`, `append`, `convert`, `merge`, `split`, `dedupe`, `recalc`, `encrypt`, `decrypt`, etc.) abre y cierra el archivo en cada llamada; la capa de objetos `xlsx.open`, `xlsx.create` y `xlsx.createWriter` devuelve libros o escritores en flujo reutilizables, con un máximo de 16 abiertos a la vez por script.
- Cada método tiene una forma bloqueante y una forma `xxxAsync` que devuelve una Promise; la forma Async acepta `onProgress` y puede cancelarse con `cancel()`, y el host cierra todos los libros que abrió un script cuando este se detiene.
- Las rutas se resuelven respecto al directorio de trabajo del script y AutoJs6 las abre antes de entregarlas al complemento, así que los scripts no necesitan el permiso de almacenamiento del complemento; las operaciones de herramientas sin ruta de salida escriben en `/sdcard/Documents/3-Tally Sheet/`.
- `xlsx.view(pathOrRows, options)` abre el visor y devuelve un objeto de sesión que notifica la selección de filas y el cierre, y cuyo `update(rows)` actualiza el contenido.
- Novedades de la 1.1.0: `xlsx.fill(template, output, data, options)` genera un archivo a partir de una plantilla; `xlsx.renderImage(source, output, options)` y `sheet.renderImage(output, options)` dibujan hojas de cálculo como imágenes y devuelven un objeto `Image` si no se indica una ruta de salida; `sheet.addChart`, `sheet.charts`, `sheet.updateChart`, `sheet.removeChart` y `writer.addChart` gestionan los gráficos. Al escribir ODS, el contenido perdido se enumera en `warnings` del resultado como `ODS_LOSSY`.
- Los fallos lanzan `XlsxError`, cuyo `code` es un código de error estable, por ejemplo `PASSWORD_REQUIRED`, `WRONG_PASSWORD` o `LIMIT_EXCEEDED`.

******

### Preguntas Frecuentes

******

#### Puedo usarlo sin AutoJs6?

Sí. El visor, el editor y la caja de herramientas funcionan por sí solos. AutoJs6 solo hace falta cuando los scripts leen o escriben hojas de cálculo.

#### Qué tamaño de hoja de cálculo se puede abrir?

La carga completa (visor, editor y capa de conveniencia) está limitada a 1 millón de celdas e informa de `LIMIT_EXCEEDED` por encima de ese valor; la lectura y escritura en flujo no tienen este límite, así que use `xlsx.open(path, { mode: "stream" })` y `xlsx.createWriter` para archivos mayores.

#### Se ejecutan las macros (VBA)?

No. Los archivos XLSM pueden leerse, y al guardarlos se conservan sus macros sin cambios, pero el complemento no ejecuta ni edita macros.

#### Los archivos ODS pierden contenido?

Puede ocurrir. Las funciones de ODS y de XLSX no se corresponden por completo, y los formatos de número personalizados, los hipervínculos, la validación de datos y otros contenidos se pierden al guardar en ODS; la lista completa está en "Formatos Admitidos". Antes de sobrescribir un archivo ODS por primera vez, el editor enumera estos contenidos; si necesita conservarlos, guarde el archivo como XLSX.

#### Qué hacer si la conversión en imagen informa de `LIMIT_EXCEEDED`?

Una imagen tiene como máximo 16 millones de píxeles y como máximo 16384 píxeles por lado. Puede reducir `scale`, dibujar solo el área necesaria con `range` o indicar `pages` para dividir automáticamente en páginas (como máximo 200 páginas); el mensaje de error indica el mayor `scale` que cabe.

#### Por qué el resultado de una herramienta del gestor de archivos se abre como "Copia"?

Sin acceso a todos los archivos, el complemento no puede abrir directamente el archivo de resultado del gestor de archivos, así que hace una copia y la abre. La copia se abre lista para editar como cualquier otro archivo, pero sus cambios solo pueden guardarse en un archivo nuevo con "Guardar como" en el menú lateral, y el resultado original nunca se reescribe. Después de conceder el acceso a todos los archivos en el complemento, los resultados se abren directamente y "Guardar" escribe en el propio archivo de resultado.

******

### Permisos Y Seguridad

******

El complemento reduce al máximo sus permisos:

- Entradas protegidas: el servicio de capacidad, el servicio de entrada del gestor de archivos y la entrada de activación exigen el permiso de complemento de AutoJs6 (`org.autojs.permission.PLUGIN`), así que otras aplicaciones no pueden llamarlos directamente.
- Almacenamiento: AutoJs6 abre los archivos que procesan los scripts y los entrega al complemento como descriptores de archivo; el acceso a todos los archivos solo se usa para los archivos que abre o guarda en las pantallas del complemento.
- Macros y contenido externo: las macros VBA nunca se ejecutan, y los vínculos externos y los datos externos nunca se actualizan; al abrir un archivo se comprueban las proporciones de compresión y el tamaño de las entradas para que las bombas de compresión no agoten la memoria.
- Red: solo se usa para buscar actualizaciones; las funciones añadidas en la 1.1.0 se ejecutan por completo en el dispositivo.

******

### Motor Y Dependencias

******

El motor de hojas de cálculo es Apache POI 5.5.1 (con XMLBeans, Apache Commons y aalto-xml), y los archivos ODS se leen y escriben con SODS 1.10.1; todo va empaquetado en el APK del complemento:

- Reubicación: Android no incluye `javax.xml.stream` (StAX), así que la compilación reubica con Shadow la API StAX de la que depende POI a `io.github.supermonster003.shaded.javax.xml.stream`, implementada por aalto-xml; el artefacto `libs/poi-shaded-5.5.1.jar` puede recompilarse desde el módulo `poi-shaded` y compararse byte a byte. Las referencias StAX de SODS se reescriben al mismo nombre de paquete, y el artefacto `libs/sods-shaded-1.10.1.jar` se recompila desde el módulo `sods-shaded` y se compara.
- Bibliotecas nativas: POI, SODS y sus dependencias son Java puro, sin bibliotecas nativas; la única biblioteca nativa del APK procede de Jetpack Compose.
- Cifrado ODS: lee los tres cifrados que escribe LibreOffice (AES-256-CBC o Blowfish con PBKDF2, y AES-256-GCM del paquete completo con Argon2id) y escribe con AES-256-CBC y PBKDF2; si al dispositivo le falta algún algoritmo, informa de `UNSUPPORTED` e indica el nombre del algoritmo.
- Tamaño del paquete: R8 conserva solo las clases de POI y los esquemas OOXML que usan las hojas de cálculo, y POI añade unos 2.7 MB al APK release (las mediciones figuran en el apéndice F de la hoja de ruta).
- Registros y archivos temporales: solo los mensajes de POI de nivel warn o superior pasan al registro de Android; los archivos temporales de la escritura en flujo se guardan en el directorio de caché del complemento y se eliminan al terminar la escritura.

******

### Interfaz Del Plugin

******

La siguiente información está dirigida a los desarrolladores del host AutoJs6 y de plugins; el host usa estos identificadores para descubrir el plugin y negociar capacidades:

```text
application id: io.github.supermonster003.autojs6.plugin.three.tally.sheet
plugin id: three-tally-sheet
engine: xlsx
variant: default
info service: org.autojs.plugin.INFO (category three-tally-sheet)
capability service: org.autojs.plugin.XLSX (category xlsx)
viewer activity: org.autojs.plugin.XLSX_VIEWER_OPEN, android.intent.action.VIEW (csv, tsv, xls, xlsx, xlsm, ods)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6642
spreadsheet engine: Apache POI 5.5.1, javax.xml.stream relocated to io.github.supermonster003.shaded.javax.xml.stream
ods engine: SODS 1.10.1, its StAX references relocated to the same package
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### Hoja De Ruta

******

Los planes, las decisiones de diseño y el progreso se registran como lista de verificación en ROADMAP.md. Los elementos sin marcar no se implementaron.

- [Ver ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/ROADMAP.md)

******

### Historial De Versiones

******

#### v1.1.2

_2026/12/05_

- `Corrección` Cuando el complemento sigue a AutoJs6 y el modo nocturno de AutoJs6 está configurado para seguir al sistema, el primer arranque en frío después de que el sistema cambiara entre claro y oscuro todavía mostraba la pantalla de inicio con el modo anterior y luego saltaba a la apariencia correcta. Ahora la pantalla de inicio cambia con el sistema (Android 12 y posteriores)
- `Mejora` Se reemplazaron los enlaces a autojs6.com por sus direcciones en GitHub (el dominio caduca en marzo de 2027)

#### v1.1.1

_2026/12/01_

- `Corrección` Cuando la apariencia del complemento no coincidía con la del sistema (por ejemplo, un sistema claro con el complemento siguiendo un AutoJs6 oscuro), la pantalla de inicio de un arranque en frío se mostraba primero con el modo del sistema y luego saltaba a la apariencia del complemento. Ahora el complemento comunica su apariencia al sistema, así que en Android 12 y posteriores, desde el segundo inicio después de instalarlo, la pantalla de inicio la usa desde el principio (en Android 11 y anteriores la pantalla de inicio sigue al sistema)

#### v1.1.0

_2026/11/22_

- `Aviso` Las funciones de script añadidas en la 1.1.0 (archivos ods, relleno de plantillas, conversión de hojas en imágenes y gráficos) requieren AutoJs6 6.8.1 (compilación interna 6642) o posterior; cuando una versión nueva de AutoJs6 se usa con la versión 1.0.0 de este complemento, estos métodos informan de UNSUPPORTED y piden actualizar el complemento
- `Aviso` Las funciones de ods y de xlsx no se corresponden por completo: los formatos de número personalizados, los hipervínculos, la validación de datos y otros contenidos se pierden al guardar en ods (lista completa en la sección "Formatos Admitidos" del README); antes de sobrescribir un archivo ods por primera vez, el editor enumera estos contenidos; si necesita conservarlos, guarde el archivo como xlsx
- `Aviso` Uso de las nuevas funciones en scripts: [módulo xlsx de la documentación de AutoJs6](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)
- `Función` Archivos ods (el formato que usan LibreOffice y otros paquetes ofimáticos): los scripts, el visor y el editor pueden abrirlos y guardarlos, incluidos los archivos cifrados (los métodos de cifrado de todas las versiones de LibreOffice) y sus gráficos; los ods más grandes se leen automáticamente en streaming y el visor los muestra por páginas; xlsx, xls, csv y otros formatos se pueden convertir a ods y viceversa
- `Función` Gráficos: los scripts pueden añadir, leer, modificar y eliminar los gráficos de archivos xlsx, xlsm y ods, de 8 tipos (columnas y barras, líneas, circulares, anillo, áreas, dispersión, radiales y burbujas; los de columnas y de barras pueden ser apilados o apilados al 100%), y las series pueden hacer referencia a otras hojas; el escritor en streaming también puede añadir gráficos; al convertir entre xlsx y ods, los gráficos se convierten junto con el resto
- `Función` El visor muestra las imágenes y los gráficos de las hojas (los gráficos se dibujan a partir de los datos del archivo, los gráficos 3D se dibujan en 2D y los tipos no admitidos se dibujan como un recuadro provisional); mantenga pulsada una imagen para "Guardar imagen"
- `Función` Editor: tras seleccionar un rango, "Insertar gráfico" (8 tipos, con vista previa en el cuadro de diálogo), y tras seleccionar un gráfico, editarlo o eliminarlo, todo con deshacer y rehacer; los archivos xls y csv no admiten gráficos
- `Función` Relleno de plantillas (xlsx.fill): en una plantilla xlsx, xlsm, xls u ods se marcan los lugares que hay que rellenar con marcadores encerrados entre `{{` y `}}`, y basta con pasar los datos para generar un informe; admite la copia de filas por cada elemento de una matriz (las fórmulas del bloque se amplían con ellas), bucles anidados, la copia horizontal de grupos de columnas para formar tablas cruzadas, la conservación o eliminación de contenido según una condición, la generación de una hoja por elemento y los marcadores de imagen; un valor que falta puede dejarse vacío, conservar su marcador o provocar un error
- `Función` Conversión de hojas en imágenes (xlsx.renderImage y sheet.renderImage): dibuja como imágenes png, jpg o webp las hojas de un archivo (con un rango opcional), las matrices de filas de un script o un libro abierto pero aún no guardado, con los estilos, las celdas combinadas, las imágenes y los gráficos dibujados tal como los muestra el visor; cuando la hoja es demasiado grande, puede dividirse automáticamente en páginas por número de filas o por altura y generar varias imágenes; si no se indica una ruta de salida, devuelve un objeto Image que puede pasarse al módulo images
- `Función` Los scripts de Node.js (Node.js Runtime 2.2.0 o posterior) y de Bun (Bun Runtime 0.23.0 o posterior) también pueden usar estos nuevos métodos, que devuelven siempre una Promise
- `Función` Nueva opción "Exportar como imagen" en el menú lateral del visor: dibuja como imagen el rango usado o la selección de la hoja actual, con elección de escala, encabezados de filas y columnas y formato, y la guarda en Documents/3-Tally Sheet/ o la comparte; si se supera el límite de tamaño de imagen, se puede dividir en páginas
- `Función` Dos nuevos asistentes en la caja de herramientas, "Rellenar una plantilla" y "Convertir a imagen": el primero elige una plantilla y un archivo de datos JSON para generar un informe, y permite elegir cómo tratar los valores que faltan; el segundo dibuja una hoja o un rango de ella como imágenes png, jpg o webp, con división en páginas opcional y vista previa en la página de resultado
- `Función` Las herramientas de hojas de cálculo del gestor de archivos de AutoJs6 añaden "Convertir a ods" y "Convertir a imagen" (dibuja el rango usado a escala 2 y, si no cabe en una sola imagen, lo divide en páginas por filas); las herramientas existentes de conversión, combinación y división también aceptan archivos ods, y los asistentes de la caja de herramientas también pueden generar ods
- `Función` Los siete asistentes de la caja de herramientas, "Exportar como imagen" del visor y el cuadro de diálogo "Insertar gráfico" del editor ofrecen "Código del script": la llamada xlsx equivalente, que se puede copiar o abrir con "Nuevo script en AutoJs6"
- `Función` El visor abre las hojas de cálculo listas para editar, sin tocar antes "Editar"; el menú de arriba a la derecha añade "Modo de solo lectura", que bloquea el contenido pero sigue permitiendo seleccionar rangos, copiar, buscar, inmovilizar paneles y exportar como imagen, y conserva los cambios sin guardar; los archivos que no se pueden editar (de más de 20 MiB o 1.000.000 de celdas, tablas mostradas por scripts, etc.) se abren en solo lectura indicando el motivo, y un csv también se carga completo y queda listo para editar mientras la memoria lo permita, mostrando el progreso mientras se carga uno grande, que se puede cancelar con Atrás, y más allá se abre en solo lectura indicando el motivo; con acceso a todos los archivos, una hoja de cálculo abierta desde la aplicación "Archivos" del sistema también se puede guardar directamente, no solo con Guardar como
- `Función` Un menú lateral arriba a la izquierda del visor: Guardar como, Exportar como imagen, Abrir una hoja de cálculo, archivos recientes (los 5 últimos a la vista, más la lista completa donde se puede quitar cada uno o borrarlos todos), Inicio, Ajustes y Salir; los archivos abiertos en el visor también se guardan en los recientes, y al cambiar de archivo se pregunta antes si hay cambios sin guardar
- `Corrección` Las fórmulas de formato condicional y validación de datos de los archivos xls estaban desplazadas: las reglas escritas por este plugin se aplicaban a otras celdas en Excel (por ejemplo, MOD(B2,2)=0 definida en B2:B11 pasaba a ser MOD(C3,2)=0 en Excel), y al leer un xls guardado por Excel las fórmulas con referencias relativas se convertían en texto ilegible; ahora las fórmulas se escriben y se leen como en Excel. Un xls escrito por la versión 1.0.0 se lee con las fórmulas que Excel aplica realmente; vuelva a definir esas reglas si es necesario
- `Corrección` Tras insertar o eliminar columnas en un archivo xls y después escribir celdas, las celdas desplazadas podían perderse al guardar (por ejemplo, rellenar una columna recién insertada podía sobrescribir las celdas desplazadas a la derecha), y una celda desplazada cuyo tipo cambiaba (por ejemplo, de número a texto) se leía con su valor anterior; afectaba tanto a la inserción / eliminación de columnas de los scripts como al editor del visor
- `Corrección` Las funciones añadidas a partir de Excel 2007, como IFERROR, SUMIFS, COUNTIFS, IFS y CONCAT, mostraban #NAME? en Excel y #ADDIN? en LibreOffice al usarse en archivos xls; ahora se escriben como lo hace Excel, y los xls existentes (incluidos los escritos por la versión 1.0.0) se corrigen al volver a guardarlos. En los archivos xlsx, funciones más recientes como STDEV.S, IFS y CONCAT carecían del prefijo que exige Excel, por lo que Excel pedía reparar el archivo; también se ha corregido. En las fórmulas leídas, estos nombres de función llevan el prefijo _xlfn., igual que en los archivos guardados por Excel
- `Corrección` Cuando clearRules borraba la parte superior izquierda del área de un formato condicional o de una validación de datos en un archivo xlsx, la regla del área restante comprobaba otras celdas (por ejemplo, tras borrar A1:A3 de A1>0 definida en A1:A10, A4 comprobaba A1); el visor también evaluaba algunas áreas de un formato condicional xlsx aplicado a varias áreas respecto a celdas equivocadas
- `Corrección` Las fórmulas de formato condicional y validación de datos de los archivos xls todavía se desplazaban en varios casos: la validación de datos copiada al guardar en otro formato, convertir, combinar o dividir archivos; la validación de datos con la que el editor del visor comprueba la entrada (lo mismo para una validación xlsx aplicada a varias áreas); y, tras insertar o eliminar filas o columnas, las referencias a rangos y a otras hojas en el formato condicional (que se desplazaban o pasaban a ser #REF!). Todo esto ya está corregido
- `Corrección` En los archivos xls guardados por Excel, el color de relleno del formato condicional no se podía leer ni se mostraba en el visor (Excel registra el color de relleno de forma distinta a este plugin)
- `Corrección` Tras insertar o eliminar filas o columnas, la validación de datos de los archivos xls se quedaba en sus celdas originales en lugar de desplazarse; en los archivos xlsx, las fórmulas de la validación de datos no se desplazaban, y el formato condicional de otras hojas que apuntaba a la hoja no se actualizaba. Ahora, en ambos formatos, el formato condicional y la validación de datos desplazan sus rangos y fórmulas como lo hace Excel
- `Corrección` Al insertar columnas en la hoja de una regla de formato condicional o de validación de datos, las referencias relativas a otras hojas dentro de la regla ahora se desplazan a la derecha junto con la regla, igual que en Excel (por ejemplo, D6>Other!B6 en D6:D8 pasa a ser E6>Other!C6 en E6:E8); al insertar o eliminar filas, o al eliminar columnas, estas referencias siguen apuntando a las mismas celdas
- `Corrección` Las funciones añadidas a partir de Excel 2007, como IFERROR, SUMIFS y STDEV.S, no podían calcularse en Excel cuando se usaban en el formato condicional, la validación de datos o los nombres definidos de archivos xls, por lo que esas reglas no tenían efecto; ahora se escriben como lo hace Excel, y los xls existentes se corrigen al volver a guardarlos. En el formato condicional y la validación de datos de los archivos xlsx, funciones más recientes como STDEV.S carecían del prefijo que exige Excel, por lo que Excel pedía reparar el archivo; ahora se añade el prefijo
- `Corrección` El texto de los archivos xlsx escritos por createWriter (y de los archivos generados por algunos otros programas) no se podía cambiar: tras xlsx.open, set y guardar, se leía el texto anterior, el relleno de plantillas no sustituía los marcadores que contenía, y al guardar los cambios hechos en el editor del visor también se conservaba el texto anterior; ahora se puede cambiar con normalidad
- `Corrección` Excel guarda aparte, en una parte de extensión de los archivos xlsx, el formato condicional y la validación de datos cuyas fórmulas apuntan a otras hojas, y el plugin no veía esas reglas: getRules no las devolvía, el visor no mostraba sus formatos, el editor no comprobaba la entrada con ellas ni ofrecía sus listas desplegables, no se desplazaban al insertar o eliminar filas o columnas, clearRules no podía borrarlas, convertir, combinar y dividir archivos no las copiaba, y al guardar como ods no se contaban entre el contenido que se pierde. Ahora se tratan como las demás reglas y se siguen guardando como lo hace Excel
- `Corrección` Los archivos ods sin parte de estilos (como los ods mínimos escritos a mano o por algunas herramientas) se leían con 0 hojas y se trataban como vacíos; ahora se leen con normalidad. Los ods guardados por LibreOffice y Excel no se veían afectados
- `Corrección` Tras cambiar el nombre de una hoja o eliminarla, el formato condicional y la validación de datos de otras hojas que apuntaban a ella no se actualizaban: tras cambiar el nombre seguían usando el nombre antiguo y tras eliminarla seguían apuntando a una hoja que ya no existe; al cambiar el nombre tampoco se actualizaban los gráficos de otras hojas ni los nombres válidos solo dentro de otra hoja, y si el nombre nuevo contiene caracteres como espacios, las referencias de los gráficos de la propia hoja se escribían mal. Como en Excel, ahora al cambiar el nombre se escribe el nombre nuevo (entre comillas simples si hace falta) y al eliminar la hoja las referencias pasan a #REF! (también en los gráficos); los scripts, el editor y el relleno de plantillas funcionan así
- `Corrección` Cuando el idioma, el modo nocturno o el color del tema de AutoJs6 diferían de los ajustes del sistema, las pantallas del complemento se recargaban una vez justo después de abrirse (un breve parpadeo; un visor abierto con xlsx.view en un script se declaraba no visible en ese momento, por lo que reemplazarlo enseguida con otra llamada a xlsx.view fallaba); ahora se abren directamente con la apariencia de AutoJs6 leída por última vez
- `Mejora` La página Historial de versiones ahora se expande y contrae por versión: una versión contraída muestra su fecha y el número de entradas por categoría, una expandida nombra cada categoría una sola vez; todas las versiones se pueden expandir o contraer a la vez y la más reciente se abre expandida; la página lleva el nombre del complemento como subtítulo
- `Mejora` Los enlaces de la página Historial de versiones ahora se muestran como texto de enlace que se abre en el navegador al tocarlo, en lugar de su marcado original
- `Mejora` Al elegir la codificación GB18030 en la conversión de formato o la recodificación de csv de la caja de herramientas, o en el gestor de archivos, se avisa una vez de que las versiones recientes de Excel muestran caracteres ilegibles al abrir un csv sin BOM, y de cómo abrirlo correctamente en Excel
- `Mejora` El mensaje "Guardado con avisos" del editor y los avisos de la página de resultados de la caja de herramientas, de "Exportar como imagen" en el visor y de la página de herramientas del gestor de archivos se muestran ahora en el idioma de la interfaz en lugar del inglés original; los scripts siguen recibiendo los warnings en inglés
- `Dependencia` Se añade SODS 1.10.1 (motor ods; la API StAX que necesita se reubica y se comparte con Apache POI)

##### Para más historial de versiones

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/assets/doc/CHANGELOG-es.md)

******

### Compilación

******

Esta sección está dirigida a desarrolladores que quieran compilar el plugin desde el código fuente.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\verify_poi_shaded.py
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_fixtures.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### Licencia

******

El código del proyecto se distribuye bajo la [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE). Los componentes y datos de terceros se enumeran en los avisos de terceros.

- [Avisos de terceros (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/THIRD_PARTY_NOTICES.md)

******

### Enlaces

******

- Proyecto AutoJs6: https://github.com/SuperMonster003/AutoJs6
