<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>Un plugin de terceros de ejemplo que añade sus propias herramientas a los scripts de AutoJs6 y a MCP, en Kotlin y en Java</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Idiomas

******

Este README está disponible en los siguientes idiomas:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md)
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md)
- [English](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-en.md)
- [Français](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-fr.md)
- [Español](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-es.md) [actual]
- [Русский](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ru.md)
- [العربية](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ar.md)
- [日本語](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ja.md)
- [한국어](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ko.md)

******

### Introducción

******

Desde el contrato de herramientas de plugin v1, una aplicación Android puede añadir herramientas a [AutoJs6](https://github.com/SuperMonster003/AutoJs6) sin ningún cambio en AutoJs6: el plugin describe cada herramienta (nombre, descripción, parámetros, riesgo) en un catálogo, y AutoJs6 lista las herramientas, comprueba cada llamada y la reenvía. Los scripts llaman a las herramientas a través de `plugins.tools`, y los clientes de IA a través de [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server). Este repositorio es un ejemplo completo y funcional de un plugin así y la guía para escribir el tuyo.

Contiene dos módulos con las mismas tres herramientas: `ktsample` está escrito en Kotlin y `javasample` en Java. Ambos se basan en `PluginToolProviderService`, la clase base opcional de la biblioteca del contrato, y solo usan bibliotecas públicas de Maven Central y Google.

Los APK están firmados con una clave propia, no con el certificado de los plugins oficiales de AutoJs6. Por eso AutoJs6 los trata como a cualquier plugin de terceros: aparecen en el Centro de plugins, no se usan hasta que los autorices allí, y sus herramientas permanecen desactivadas en MCP hasta que las actives. El ejemplo muestra todo este recorrido.

******

### Requisitos

******

- AutoJs6 6.8.0 o posterior (contrato de herramientas de plugin v1, y detección en el Centro de plugins de los plugins que solo proporcionan herramientas)
- Android 7.0 (API 24) o posterior
- Para compilar: JDK 17 o posterior, Android Gradle Plugin 9.x, compileSdk 36 o posterior; Kotlin 2.1 o posterior para el código Kotlin

******

### Herramientas

******

| Herramienta | Riesgo | Qué hace |
|---|---|---|
| `hash` | `readonly` | Calcula los resúmenes MD5, SHA-1 y SHA-256 de un archivo (un parámetro de archivo, leído a través de su descriptor sin copiarlo) |
| `thumbnail` | `write` | Reduce un archivo de imagen o la pantalla actual y lo escribe como archivo PNG (un parámetro de imagen y una salida de archivo) |
| `split` | `write` | Divide un archivo de texto en partes de N líneas dentro de un directorio y omite las partes que ya existen (una salida de directorio) |

AutoJs6 nombra cada herramienta `<short name>_<tool>`: el módulo Kotlin proporciona `ktsample_hash`, `ktsample_thumbnail` y `ktsample_split`, y el módulo Java las mismas herramientas con `javasample_`. Los clientes MCP las ven como `mcp__autojs6__ktsample_hash`, etc.

******

### Inicio rápido

******

- Instala `ktsample` o `javasample` (o ambos) desde [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage), o compila los APK tú mismo (ver más abajo).
- Abre AutoJs6 > Centro de plugins, activa el plugin y autorízalo. AutoJs6 no se vincula a un plugin de terceros antes de eso.
- Llama a las herramientas desde un script, o desde un cliente de IA a través de MCP Server.

En un script (las rutas son relativas al directorio de trabajo del script):

```js
// Las herramientas del módulo Kotlin
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// Una herramienta de solo lectura: el resultado es el objeto JSON que devuelve la herramienta
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// Un parámetro de imagen ('screen' o una ruta) y una salida de archivo escrita en la ruta que elijas
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// Una salida de directorio: las partes van a un directorio; las partes existentes se conservan salvo que pases overwrite: true
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// Por qué falta una herramienta? La lista de proveedores lo indica (desactivado, no autorizado, catálogo rechazado...)
console.log(plugins.tools.providers());
```

En MCP Server, las herramientas de plugins de terceros están desactivadas hasta que las actives en su configuración, porque sus descripciones llegan al modelo de IA tal como las escribió el autor. Las herramientas `readonly` siguen el interruptor del plugin; las herramientas `write` están detrás de un segundo interruptor, desactivado por defecto.

******

### Escribir tu propio plugin de herramientas

******

Los pasos siguientes se basan en el módulo Kotlin; el módulo Java hace lo mismo en Java. Las reglas completas están en el [documento del protocolo](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md).

#### 1. Añadir la biblioteca del contrato

La biblioteca contiene el contrato Binder, las constantes y `PluginToolProviderService`. Trae consigo `autojs6-common-plugin-api` (para `PluginInfo`) y la biblioteca estándar de Kotlin, y requiere `minSdk` 24 y `compileSdk` 36 o posterior.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

También puedes publicar las bibliotecas desde el código fuente de AutoJs6 en un repositorio local y apuntar la propiedad de Gradle `autojs6.pluginApiRepo` a él (ver [Publicación de las bibliotecas del contrato](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md)); este repositorio ya lee esa propiedad en `settings.gradle.kts`.

#### 2. Exportar el servicio proveedor

Un único servicio exportado para la acción `org.autojs.plugin.TOOL_PROVIDER`, protegido por el permiso `org.autojs.permission.PLUGIN` para que solo AutoJs6 pueda vincularse a él. No se necesita nada más: AutoJs6 muestra en su Centro de plugins un plugin que solo proporciona herramientas, con el nombre y la versión de `createPluginInfo` y la descripción del recurso de cadena `plugin_description` si existe.

```xml
<service
    android:name=".SampleToolProviderService"
    android:exported="true"
    android:permission="org.autojs.permission.PLUGIN">
    <intent-filter>
        <action android:name="org.autojs.plugin.TOOL_PROVIDER" />
    </intent-filter>
</service>
```

Opcional pero recomendado: algunos sistemas, como ColorOS, se niegan a vincularse a una aplicación que nunca se ha ejecutado. Añade una actividad invisible para la acción `org.autojs.plugin.action.WAKE` (ver `WakeActivity` y el manifiesto de este repositorio), y AutoJs6 la inicia una vez para despertar el plugin.

#### 3. Describir las herramientas en un catálogo

El catálogo es un documento JSON; este ejemplo lo guarda en `src/main/assets/catalog.json`. Extracto:

```json
{
  "shortName": "ktsample",
  "tools": [
    {
      "name": "hash",
      "title": "Hash a file (Kotlin sample)",
      "description": "Computes the MD5, SHA-1 and SHA-256 digests of a file and its size in bytes.",
      "inputSchema": {
        "type": "object",
        "properties": {
          "file": {"type": "string", "x-autojs6-type": "file", "description": "The file to hash."},
          "algorithms": {"type": "array", "items": {"type": "string", "enum": ["md5", "sha1", "sha256"]}, "minItems": 1, "maxItems": 3}
        },
        "required": ["file"],
        "additionalProperties": false
      },
      "risk": "readonly",
      "timeoutMs": 120000
    }
  ]
}
```

- `shortName`: de 2 a 16 letras minúsculas y dígitos que empiece por una letra, único entre todos los plugins. Cuando dos plugins del mismo nivel de confianza reclaman el mismo nombre, se rechazan ambos, así que elige un nombre propio.
- `name`: palabras en minúscula unidas por `_`; `<shortName>_<name>` tiene como máximo 50 caracteres. `description` está en inglés y llega al modelo de IA tal como está escrita.
- `inputSchema`: un objeto JSON Schema cerrado (`additionalProperties: false`) dentro de un pequeño subconjunto: `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. Las palabras clave desconocidas invalidan la herramienta. AutoJs6 comprueba cada llamada contra el esquema y rellena los valores por defecto antes de que se ejecute tu código.
- `x-autojs6-type` en una cadena de nivel superior la convierte en `image` (`'screen'` o una ruta), `file` o `directory`: AutoJs6 comprueba la ruta, abre el archivo y te entrega un descriptor en lugar de la cadena.
- `outputSchema` (opcional) describe el objeto de resultado; `risk` es `readonly`, `write`, `destructive` o `network`; `timeoutMs` (por defecto 30000, como máximo 300000) y `maxConcurrency` (por defecto 1, como máximo 4) son opcionales.
- `outputs` declara las salidas binarias: `{name, mimeType}` para un archivo, `{name, kind: 'directory'}` para un directorio. El llamador elige adónde van.

#### 4. Implementar el proveedor

Crea una subclase de `PluginToolProviderService`: responde a las llamadas Binder de AutoJs6, comprueba la versión del contrato, rechaza las herramientas que no están en el catálogo, ejecuta cada llamada en un hilo de trabajo, reenvía la cancelación, aplica los límites, cierra cada descriptor e informa de cada llamada exactamente una vez. Tú escribes tres métodos:

```kotlin
class SampleToolProviderService : PluginToolProviderService() {

    private val catalog by lazy { assets.open("catalog.json").use { it.readBytes().decodeToString() } }

    override fun createPluginInfo() = PluginInfo().apply {
        name = "Tool Sample (Kotlin)"
        author = "Your Name"
        versionName = BuildConfig.VERSION_NAME
        versionCode = BuildConfig.VERSION_CODE.toLong()
    }

    override fun createCatalogJson(): String = catalog

    override fun onCall(call: PluginToolCall): PluginToolResult = when (call.tool) {
        "hash" -> HashTool.run(call)
        else -> throw PluginToolException(PluginToolErrorCodes.UNKNOWN_TOOL, "no tool ${call.tool}")
    }
}
```

En Java, la misma clase extiende `PluginToolProviderService` y sobrescribe los mismos tres métodos; cada utilidad de la biblioteca del contrato tiene una forma estática o de getter para Java (ver el módulo `javasample`).

```java
public class SampleToolProviderService extends PluginToolProviderService {

    @Override
    protected PluginToolResult onCall(PluginToolCall call) throws Exception {
        PluginToolInput input = call.requireInput("file");
        // ... read input.openStream(), check call.throwIfCancelled() now and then ...
        return new PluginToolResult(new JSONObject().put("bytes", 42)).withText("42 bytes");
    }

    // createPluginInfo() and createCatalogJson() as in Kotlin
}
```

#### 5. Entradas, salidas y cancelación

- `call.arguments` es el objeto JSON de los argumentos ordinarios. Los parámetros de imagen, archivo y directorio no están en él: léelos con `call.requireInput(name)` / `call.input(name)` (un archivo) o `call.inputsOf(name)` (los archivos de un directorio), y luego `openStream()` o `readBytes(maxBytes)`.
- Devuelve `PluginToolResult(json)`, opcionalmente con `.withText(summary)` y `.withOutput(name, mimeType, file | bytes | descriptor)` para las salidas de archivo. Consulta primero `call.wantsOutput(name)` para omitir trabajo que nadie pidió.
- Para una salida de directorio, `call.directoryOutput(name)` ofrece `createDirectory(path)` y `openFile(path)`. `openFile` devuelve null cuando el archivo existe y el llamador no permitió sobrescribir: omítelo y continúa (`existing` lista esas rutas). AutoJs6 mueve los archivos a su destino solo cuando la llamada tiene éxito.
- Un trabajo largo comprueba `call.isCancelled` o llama a `call.throwIfCancelled()` de vez en cuando. La cancelación también interrumpe el hilo de trabajo, y `call.onCancel { ... }` puede detener un trabajo bloqueante.

#### 6. Errores

- Lanza `PluginToolException(code, message)` con un código de `PluginToolErrorCodes`, por ejemplo `NOT_READY` mientras falta un modelo o `INPUT_UNREADABLE` para una imagen dañada. El mensaje está en inglés y llega al llamador.
- Una `IllegalArgumentException` (como la que lanza `require` de Kotlin) se informa como `INVALID_ARGUMENTS`, cualquier otra excepción como `FAILED`, y todo lo que ocurra tras una cancelación como `CANCELLED`.

#### 7. Confianza e interruptores

- Los plugins firmados por el autor de AutoJs6 son OFFICIAL; los plugins de otros autores pasan a ser USER_GRANTED cuando el usuario los autoriza en el Centro de plugins.
- Los scripts pueden llamar a todas las herramientas de un plugin activado y autorizado.
- MCP Server mantiene desactivadas las herramientas de los plugins USER_GRANTED hasta que el usuario las activa; las herramientas con riesgo `write`, `destructive` o `network` necesitan un segundo interruptor. Declara el riesgo real: decide qué interruptor protege la herramienta.

#### 8. Límites

- Catálogo: como máximo 256 KiB de UTF-8 y 64 herramientas
- Argumentos: 64 KiB; JSON del resultado y texto juntos: 512 KiB en UTF-8 y 192 Ki unidades UTF-16
- Entradas de imagen y salidas de archivo: 8 MiB cada una; entradas de archivo: 512 MiB cada una; hasta 16 archivos por parámetro de directorio
- Salidas de directorio: hasta 100000 archivos, rutas de hasta 4096 bytes (255 por segmento)
- Tiempo: el `timeoutMs` de la herramienta, como máximo 300000 ms

#### 9. Pruebas

- Mantén la lógica de cada herramienta libre de clases de Android siempre que puedas y pruébala en la JVM (ver `ToolLogicTest` en ambos módulos).
- En el teléfono, `plugins.tools.providers()` muestra el estado de cada proveedor y los motivos por los que AutoJs6 rechazó un catálogo o una herramienta; `plugins.tools.list()` muestra lo que está disponible.

******

### Compilar este repositorio

******

El segundo comando usa las bibliotecas del contrato desde un repositorio local en lugar de Maven Central:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

Sin `sign.properties`, los APK release quedan sin firmar. Copia `sign.properties.example` a `sign.properties` (ignorado por git), apúntalo a tu propio keystore fuera del repositorio y rellena las contraseñas.

******

### Historial de cambios

******

##### v1.0.0 (2026-10-16)

* `nueva función` Tool Sample (Kotlin) y Tool Sample (Java), dos plugins de ejemplo que añaden las herramientas `hash` (resúmenes de archivos), `thumbnail` (miniaturas de imágenes o de la pantalla) y `split` (división de archivos de texto) a los scripts de AutoJs6 y a MCP
* `nueva función` Guía en diez idiomas para escribir su propio plugin de herramientas: dependencia, manifiesto, catálogo de herramientas, proveedor, entradas y salidas, errores, confianza y límites

******

### Enlaces

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [Protocolo de herramientas de plugin v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (en inglés)
- [Publicación de las bibliotecas del contrato en Maven Central](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (en inglés)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### Licencia

******

El ejemplo se publica bajo la [Licencia MIT](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE): copia cualquier parte de él en tu propio plugin.
