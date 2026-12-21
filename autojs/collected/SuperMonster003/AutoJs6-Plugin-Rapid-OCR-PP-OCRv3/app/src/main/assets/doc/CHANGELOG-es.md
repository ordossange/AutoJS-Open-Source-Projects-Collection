******

### Historial de versiones

******

# v1.0.7

###### 2026/12/04

* `Mejora` Se reescribieron las instrucciones del Centro de plugins en tres partes: primeros pasos, uso en scripts y requisitos
* `Mejora` Se reemplazaron los enlaces a autojs6.com por sus direcciones en GitHub (el dominio caduca en marzo de 2027)

# v1.0.6

###### 2026/10/10

* `Corrección` Los assets del APK incluían un archivo marcador de despliegue de modelos vacío
* `Corrección` Los fallos nativos durante la carga del modelo o la inferencia cerraban el proceso del plugin; ahora se devuelven al host como errores
* `Mejora` Los iconos del centro de plugins usan los tamaños, posiciones, imágenes claras y oscuras y fondos circulares ajustados en Icon Studio, conservando fuentes y parámetros reproducibles
* `Mejora` Los iconos de información de la aplicación de Android comparten las imágenes y los fondos claros y oscuros de Icon Studio, conservando las imágenes transparentes del centro de plugins y las opciones del lanzador
* `Mejora` El manifiesto del paquete declara las ABI compatibles (`org.autojs.plugin.contract.SUPPORTED_ABIS`) para el host de AutoJs6 y el índice oficial de complementos, mediante los plugins de compilación compartidos 1.9.0
* `Mejora` OpenCV se enlaza de forma estática y privada y solo se exportan los métodos JNI; el APK ya no incluye libopencv_java4.so, es más pequeño y las aplicaciones empaquetadas pueden usarlo junto con otra versión de OpenCV
* `Dependencia` Reemplazado el runtime compartido de OpenCV 4.8.0 por las bibliotecas estáticas de OpenCV Android SDK 4.8.0

# v1.0.5

###### 2026/09/19

* `Corrección` Advertencias de lectura de SDK XML v4 con AGP 9.1 y comprobaciones de alineación nativa de APK activadas por error al ensamblar pruebas unitarias JVM, mediante los plugins de compilación compartidos 1.8.3
* `Mejora` compileSdk y targetSdk suben a 37 (Android 17); el comportamiento del plugin no depende del nuevo objetivo

# v1.0.4

###### 2026/09/13

* `Corrección` Acumulación de referencias locales JNI al convertir muchos bloques de texto, que podía desbordar la tabla de referencias en Android 7.x _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `Corrección` Búferes nativos y referencias JNI temporales retenidos al convertir cadenas durante la inicialización, y manejo incorrecto de cadenas vacías _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `Corrección` La versión y las ABI del centro de complementos coinciden con el APK instalado
* `Corrección` La imagen codificada admite hasta 64 MiB mediante descriptores de archivo y tuberías
* `Corrección` Las fechas de versión mantienen un formato uniforme en inglés
* `Mejora` Validación de las versiones, firmas y variantes completas de los APK antes de crear los archivos de descarga
* `Mejora` Las imágenes admiten hasta 16777216 píxeles; los búferes de imagen sin procesar se limitan a 64 MiB
* `Mejora` Ampliar el empaquetado de ABI nativas y los metadatos del complemento a arm64-v8a, armeabi-v7a, x86 y x86_64, con APK universales e individuales coherentes

# v1.0.3

###### 2026/09/12

* `Corrección` Texto reconocido incorrecto tras recrear el servicio o inicializar el motor repetidamente debido a la adición repetida del diccionario OCR
* `Corrección` Sesiones ONNX anteriores retenidas durante la reinicialización y condiciones de carrera entre la inicialización y el reconocimiento en el mismo proceso

# v1.0.2

###### 2026/09/12

* `Corrección` Corregida la ausencia de `libc++_shared.so` en las bibliotecas nativas empaquetadas: CMake usa ahora explícitamente la STL `c++_shared`, AGP incluye la libc++ del NDK r28.2 para las 4 ABI y el motor OCR vuelve a cargarse en dispositivos con páginas de 16 KB
* `Corrección` El comando `clean` fallaba cuando no se inicializaba la opción de limpieza de las dependencias nativas de Rapid OCR
* `Mejora` Sincronizada la biblioteca nativa OpenCV 4.8.0 con la reconstrucción NDK r28c (Clang 19.0.1) (donante: AutoJs6-Plugin-OpenCV); `libopencv_java4.so` de las 4 ABI mantiene la alineación `PT_LOAD` de 16 KB e incluye un manifiesto de provenance

# v1.0.1

###### 2026/09/11

* `Corrección` Un cierre inesperado al usar Paddle OCR y Rapid OCR consecutivamente en la misma aplicación empaquetada
* `Mejora` Biblioteca nativa RapidOcr recompilada con NDK r28.2 y opciones de enlace explícitas para páginas de 16 KB; las bibliotecas de 64 bits de RapidOcr y ONNX Runtime usan alineación `PT_LOAD` de 16 KB
* `Mejora` Verificación de compilación de la alineación de páginas de 16 KB en bibliotecas nativas de 64 bits, con controles del contrato manifest e informes JSON
* `Dependencia` Actualizacion de ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) version 1.14.0 -> 1.21.1
* `Dependencia` Actualización de versión de OpenCV de 4.5.3 a 4.8.0

# v1.0.0

###### 2026/09/01

* `Nuevo` Servicio de complemento Rapid OCR (PP-OCRv3 Mobile), con ID de complemento `rapid-ocr-pp-ocrv3`, motor `rapid-ocr` y variante `pp-ocrv3`
* `Nuevo` Soporte para descubrir e invocar el complemento mediante la acción AIDL OCR compartida `org.autojs.plugin.PADDLE_OCR`
* `Nuevo` Soporte para reconocimiento de texto `ocr.rapid.recognizeText(image)` y detección de texto `ocr.rapid.detect(image)` en capturas de pantalla, archivos de imagen locales y entrada de imagen ARGB_8888 sin procesar
* `Nuevo` Los resultados de detección incluyen texto reconocido, puntuaciones de confianza y cuadros delimitadores
* `Nuevo` Incluye modelos ONNX de CPU PP-OCRv3 Mobile de RapidOcrOnnx 1.2.2, ejecutados con ONNX Runtime 1.14.0 y OpenCV Mobile 4.5.3
* `Nuevo` Recursos multilingües para información del complemento, instrucciones, README y CHANGELOG: español/francés/ruso/árabe/japonés/coreano/inglés/chino simplificado/chino tradicional de Hong Kong/chino tradicional de Taiwán
* `Mejora` Soporte para compilaciones APK por ABI, incluidos `arm64-v8a`/`armeabi-v7a`/`x86_64` y un paquete `universal`
* `Mejora` Informe de las variantes ABI compatibles en la información de ejecución del complemento
* `Mejora` Los nombres de archivo APK de publicación incluyen nombre del proyecto, número de versión y variante ABI
* `Mejora` Tarea adicional que copia los APK de publicación en un directorio separado y agrega un resumen CRC32 a cada nombre de archivo
* `Mejora` Unificar el diseño del README y la gestión de versiones de la plataforma Gradle
