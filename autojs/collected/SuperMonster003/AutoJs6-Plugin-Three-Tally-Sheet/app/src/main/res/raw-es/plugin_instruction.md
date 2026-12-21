3-Tally Sheet es el plugin de hojas de cálculo de AutoJs6: los scripts pueden leer y escribir archivos XLSX / XLSM, XLS, CSV / TSV y ODS, con estilos, fórmulas, gráficos y libros cifrados, y también generar informes a partir de plantillas o dibujar hojas de cálculo como imágenes. También es una herramienta de hojas de cálculo que funciona sin AutoJs6, con un visor, un editor y herramientas como la conversión de formato.

### Primeros pasos

1. Abra 3-Tally Sheet desde el lanzador y, en la tarjeta "Acceso a archivos" de la página de inicio, toque "Conceder acceso" para que el plugin pueda leer y escribir los archivos que elija.
2. Toque "Abrir una hoja de cálculo", elija un archivo, explórelo y modifíquelo en el visor y toque "Guardar"; para solo consultarlo, marque "Modo de solo lectura" en el menú de arriba a la derecha.
3. Active este plugin en el "Centro de plugins" de AutoJs6.
4. Llame al módulo `xlsx` en los scripts para leer y escribir hojas de cálculo; vea los ejemplos más abajo.

### Funciones principales

- **Visor**: muestra estilos, formato condicional, hipervínculos, comentarios, imágenes y gráficos, con la fila de encabezado y la primera columna inmovilizadas; cambia de hoja, ordena, ofrece "Buscar" y abre libros cifrados y archivos ODS; mantenga pulsada una imagen para "Guardar imagen", "Exportar como imagen" en el menú lateral de arriba a la izquierda guarda o comparte como imagen el rango usado o la selección, y "Modo de solo lectura" en el menú de arriba a la derecha deja la hoja solo para consulta sin impedir seleccionar rangos y copiar.
- **Editor**: los archivos se abren listos para editar valores y fórmulas, filas, columnas y hojas, estilos, el ancho de las columnas y el alto de las filas; copia y pega celdas con sus estilos (las fórmulas se ajustan a la nueva posición), ofrece "Insertar gráfico" tras seleccionar un rango, con "Deshacer" y "Rehacer"; si hay cambios sin guardar, al volver o salir se pregunta antes si guardarlos.
- **ODS**: abre y guarda los archivos ODS que usan LibreOffice y otros programas; el contenido que ODS no puede almacenar (por ejemplo, hipervínculos y validación de datos) se enumera antes de sobrescribir el archivo por primera vez, y el botón predeterminado es "Guardar como".
- **Caja de herramientas**: "Convertir formato", "Combinar archivos", "Dividir un archivo", "Cambiar la codificación del csv", "Quitar filas duplicadas", "Rellenar una plantilla" y "Convertir a imagen" se ejecutan en segundo plano con su progreso en una notificación, y "Tareas" en la página de inicio las lista; "Código del script" en las páginas de confirmación y de resultado ofrece la llamada `xlsx` equivalente, que se puede copiar o abrir con "Nuevo script en AutoJs6".
- **Cifrado**: el visor y la caja de herramientas abren XLSX y XLS protegidos con contraseña; al escribir un resultado, la caja de herramientas puede mantener la contraseña original, poner una nueva o no usar ninguna.
- **CSV**: detecta la codificación (incluidas GBK y UTF-16) y el delimitador, y si no puede usa "Codificación de lectura predeterminada"; escribe por defecto UTF-8 con BOM, para que Excel no muestre caracteres ilegibles.
- **Entradas del gestor de archivos**: el gestor de archivos de AutoJs6 abre las hojas de cálculo con este plugin directamente y ejecuta la conversión de formato (incluidos "Convertir a ods" y "Convertir a imagen"), la combinación, la división y el cambio de codificación csv sobre los archivos seleccionados.
- **Ajustes**: la "Carpeta de salida" de la caja de herramientas (Documents/3-Tally Sheet por defecto), las codificaciones csv predeterminadas de lectura y escritura, "Marca de orden de bytes (BOM)" y "Buscar actualizaciones".
- **Apariencia**: "Idioma", "Modo nocturno" y "Color del tema" siguen a AutoJs6 de forma predeterminada y pueden ajustarse por separado; también se puede cambiar el "Icono del lanzador".

### Uso en scripts

En los scripts Rhino de AutoJs6, lea y escriba hojas de cálculo con el módulo global `xlsx` (alias `$xlsx`). El ejemplo siguiente escribe report.xlsx, con fórmulas y una fila de encabezado inmovilizada, en el directorio de trabajo del script, y luego lo vuelve a leer usando el encabezado como claves:

```js
xlsx.write('./report.xlsx', [
    ['Item', 'Qty', 'Price', 'Total'],
    ['Pen', 3, 1.5, { f: 'B2*C2' }],
    ['Book', 2, 12, { f: 'B3*C3' }],
], { header: true, columnWidths: 'auto', freeze: { rows: 1 } });
let items = xlsx.read('./report.xlsx', { header: true });
toastLog(items[1].Item + ': ' + items[1].Total);
```

El ejemplo siguiente abre report.xlsx en el visor; cuando el usuario toca una fila, muestra los valores de esa fila y cierra el visor. AutoJs6 debe estar en primer plano para abrir el visor:

```js
let session = xlsx.view('./report.xlsx', { selectable: true });
session.on('select', (e) => {
    toastLog(e.values.join(', '));
    session.close({ finish: true });
});
```

- Los métodos abreviados como `read` y `write` abren y cierran el archivo en cada llamada; para varias operaciones sobre un mismo archivo, abra el libro con `xlsx.open` y llame a `close()` al terminar.
- Los métodos síncronos bloquean el hilo actual; en las devoluciones de llamada de la interfaz de los scripts ui use el método `Async` correspondiente, que devuelve una Promise, informa del progreso con `onProgress` y puede cancelarse.
- En Node.js, cárguelo con `require('autojs6:xlsx')`; en Bun, use `host.xlsx`. Los métodos son los mismos y todos devuelven Promise.
- El uso completo y los códigos de error están en [Documentación de AutoJs6 > Xlsx](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx).

### Requisitos

- Android 7.0 o posterior. El visor, el editor y la caja de herramientas no necesitan AutoJs6.
- El módulo `xlsx` y las entradas del gestor de archivos necesitan AutoJs6 6.8.1 o posterior, con este plugin activado en el "Centro de plugins".
- Las aplicaciones empaquetadas por AutoJs6 también pueden usar el módulo `xlsx`: deben empaquetarse con AutoJs6 6.8.1 o posterior, y este plugin debe estar instalado en el dispositivo que las ejecuta.
- Los scripts de Node.js requieren Node.js Runtime 2.2.0 o posterior y deben declarar `files` y las demás capacidades necesarias en `node.permissions` de `project.json`.
- Los scripts de Bun requieren Bun Runtime 0.23.0 o posterior (Android 13 y posterior), con `xlsx.control` activado en sus ajustes.
- El permiso "Acceso a todos los archivos" solo se usa para abrir y guardar archivos en las pantallas del plugin, y los archivos de los scripts no lo necesitan; el permiso de notificaciones (Android 13 y posterior) muestra el progreso de las tareas de la caja de herramientas.

### Preguntas frecuentes

**Cómo se abren las hojas de cálculo grandes**

Los libros de hasta 1 millón de celdas se cargan completos; los mayores se leen automáticamente en flujo, con un uso de memoria que no depende del tamaño, y el visor muestra entonces los valores sin estilos. Los scripts procesan las hojas grandes por lotes con `sheet.eachRow` y las escriben fila a fila con `xlsx.createWriter`.

**Por qué el resultado de una herramienta del gestor de archivos aparece como "Copia"**

Sin el permiso "Acceso a todos los archivos", el plugin no puede abrir directamente el archivo de resultado y abre una copia. La copia se puede modificar enseguida, pero los cambios solo se conservan con "Guardar como" en un archivo nuevo; cuando se concede el permiso en el plugin, los resultados se abren directamente.

**Cómo se tratan las macros (VBA)**

El plugin no ejecuta ni edita macros. Los archivos XLSM se pueden leer y conservan sus macros intactas al guardarse.

La compatibilidad, los permisos y la seguridad se describen en la [página del proyecto](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet).
