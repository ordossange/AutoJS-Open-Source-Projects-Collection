<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-probe-debugger-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Depuración de scripts desde VS Code, los IDE de JetBrains y otros clientes DAP, con puntos de interrupción, ejecución paso a paso, pilas de llamadas y variables</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Idiomas (Languages)

******

El README.md actual admite los siguientes idiomas:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-fr.md)
- Español [es] # actual
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ar.md)

******

### Introducción

******

3-Probe Debugger es el complemento de depuración remota de AutoJs6. Ejecuta un servidor Debug Adapter Protocol (DAP) en el dispositivo para que VS Code, los IDE de JetBrains, Neovim y otros editores compatibles con DAP depuren directamente los scripts de AutoJs6 del dispositivo: poner puntos de interrupción, ejecutar paso a paso, inspeccionar pilas de llamadas y variables, y evaluar expresiones en la consola de depuración. Admite scripts de Rhino JavaScript, TypeScript (puntos de interrupción en el código original mediante Source Maps) y Node.js.

El servidor DAP se ejecuta en el proceso propio del complemento y controla la ejecución de los scripts a través del núcleo de depuración del host AutoJs6, así que cualquier cliente DAP puede conectarse sin depender de un editor concreto. A partir de la extensión de VSCode de AutoJs6 1.3.0, basta con pulsar F5 en el ordenador para depurar; los demás clientes llegan al puerto DAP 8347 del dispositivo mediante el reenvío de puertos de ADB. En los scripts de Node.js, el depurador de Node del propio editor se adjunta a través del relé Inspector del complemento (puerto 8348).

> Requiere AutoJs6 6.8.1 (6641) o posterior. Depurar scripts Node.js requiere además el complemento Node.js Runtime 2.2.0 o posterior; depurar en VS Code requiere la extensión AutoJs6 VSCode 1.3.0 o posterior. La guía completa está en la documentación del proyecto: [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts) y [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger).

******

### Funciones Destacadas

******

- Puntos de interrupción: de línea, instrucciones `debugger`, condicionales, por número de visitas, puntos de registro y de excepción (todas / no capturadas); los puntos de interrupción puestos antes de que un script se cargue se ajustan a una línea válida cuando se carga.
- Puntos de interrupción de datos (desde 1.1.0): con el script en pausa, elija una propiedad de un objeto, un elemento de un arreglo o una variable (local, de clausura, global) en la vista de variables; cuando se escribe, el script se pausa en la instrucción siguiente a la escritura e indica el nuevo valor y la línea de la escritura. Las condiciones leen el valor escrito como `$newValue`, el número de visitas cuenta escrituras, hasta 32 por script. Solo escrituras, solo para scripts que se ejecutan en Rhino, y no se conservan al terminar la depuración.
- Control de la ejecución: continuar, pausar, paso a paso por procedimientos / por instrucciones / para salir y reiniciar la sesión; cuando un hilo se detiene, los demás hilos del mismo script también se pausan por defecto, o solo se detiene el hilo afectado.
- Pilas de llamadas y variables: pilas de llamadas de todos los hilos (incluidos los de `threads.start`, los temporizadores y las devoluciones de llamada de la interfaz), árboles de variables de los ámbitos local / clausura / global, objetos Java desplegables y valores de variables editables.
- Evaluación: expresiones de inspección, evaluación al pasar el puntero y una consola de depuración con autocompletado; la salida de consola del script se muestra también en el editor.
- Tres formas de empezar: iniciar un script desde el ordenador y depurarlo, adjuntarse a un script en ejecución o hacer que un script espere a un depurador antes de ejecutarse (la entrada "Ejecutar con depuración" de la aplicación y el módulo de script `debugging`).
- TypeScript y Node.js: los scripts TypeScript (con el complemento TypeScript Engine) tienen puntos de interrupción y paso a paso sobre el código original gracias a los source maps; los scripts Node.js (con el complemento Node.js Runtime 2.2.0 o posterior) pueden iniciarse en modo de depuración y esperar en su primera línea a que se adjunte el depurador de Node del propio editor.
- Scripts secundarios: los scripts iniciados con `engines.execScript` se unen a la misma sesión por defecto; los clientes que admiten sesiones secundarias (como VS Code) también pueden abrir una sesión independiente para cada script secundario.
- Clientes: depuración en un paso con la extensión de VSCode de AutoJs6, que consulta el puerto y configura el reenvío de ADB por sí misma; los IDE de JetBrains pueden adjuntarse con la configuración DAP genérica de LSP4IJ, y Neovim (nvim-dap) y otros clientes genéricos se adjuntan por dirección y puerto.
- En el teléfono: la página de inicio del complemento muestra si el servicio de depuración está en marcha, cómo conectar (direcciones, código QR de la dirección en la red local, el comando adb forward), las sesiones abiertas con sus hilos en pausa y las solicitudes de emparejamiento pendientes; cuando el sistema restringe la actividad en segundo plano del complemento lo indica y explica cómo mantenerlo en marcha. Un script en pausa muestra una notificación con un botón "Continuar"; los ajustes cubren los puertos, el ámbito de escucha, el modo de token, los ordenadores emparejados y la apariencia.
- Conexiones y emparejamiento: depure mediante reenvío ADB, conexión directa en la red local o la conexión de desarrollo de AutoJs6. Cuando un ordenador de la red local se conecta por primera vez, el teléfono pregunta con una notificación (a pantalla completa con la pantalla apagada): "Permitir y recordar / Solo esta vez / Denegar"; un ordenador recordado se reconoce por su clave de emparejamiento, incluso desde otra dirección. Los teléfonos de prueba desatendidos pueden usar el modo de token.

******

### Uso

******

1. Descargue el APK desde [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases) e instálelo. Un único paquete sirve para todas las ABI.
2. Actualice AutoJs6 a la compilación interna 6641 (6.8.1) o posterior, active el complemento en el centro de complementos (está desactivado por defecto) y luego active el servicio de depuración en el cajón de AutoJs6.
3. En el ordenador, conéctese al dispositivo con la extensión de VSCode de AutoJs6 y pulse F5 para depurar el script actual; con otro cliente DAP, ejecute primero `adb forward tcp:8347 tcp:8347` y luego adjunte el cliente a `127.0.0.1:8347`.

> El complemento es compatible con dispositivos con Android 7.0 (API 24) o posterior. Su única biblioteca nativa procede de Jetpack Compose y está alineada a páginas de memoria de 16 KB, por lo que un único paquete sirve para todas las ABI. Las aplicaciones empaquetadas por AutoJs6 no se pueden depurar.

******

### Conexión De Un Cliente De Depuración

******

En VS Code (con la extensión AutoJs6 VSCode 1.3.0 o posterior) el tipo de depurador es `autojs6`; sin launch.json, F5 depura directamente el archivo actual:

```jsonc
// .vscode/launch.json (AutoJs6 VSCode extension 1.3.0 or later)
{
    "version": "0.2.0",
    "configurations": [
        { "type": "autojs6", "request": "launch", "name": "Debug current script", "program": "${file}", "stopOnEntry": false },
        { "type": "autojs6", "request": "attach", "name": "Attach to a running script", "waitForTarget": true }
    ]
}
```

Los clientes DAP genéricos reenvían primero el puerto con ADB y luego se adjuntan a la dirección local, por ejemplo Neovim (nvim-dap):

```lua
-- adb forward tcp:8347 tcp:8347
local dap = require("dap")
dap.adapters.autojs6 = { type = "server", host = "127.0.0.1", port = 8347 }
dap.configurations.javascript = {
    { type = "autojs6", request = "attach", name = "AutoJs6: attach", waitForTarget = true },
}
```

- `launch` ejecuta un script en el dispositivo en modo de depuración, con los atributos habituales `program`, `stopOnEntry` y `localRoot` / `remoteRoot`; `attach` se adjunta a un script en ejecución, elige el destino con `targetId` / `targetName`, y `waitForTarget` espera al siguiente script que se inicie.
- `justMyCode` (por defecto `true`) evita entrar en los módulos integrados de AutoJs6 al ir paso a paso; `stopAllThreads` (por defecto `true`) decide si todos los hilos se pausan al alcanzar un punto de interrupción; `uiThreadPauseTimeoutMs` (por defecto `60000`, `0` para no reanudar automáticamente) limita cuánto tiempo permanece pausado el hilo de la interfaz.
- Los clientes DAP genéricos indican la dirección con `host` y `port`, lo que omite la configuración automática de la extensión de VSCode; el puerto DAP 8347 solo escucha por defecto en la dirección de bucle invertido del dispositivo, así que primero hay que reenviarlo con ADB.
- Los scripts de Node.js los depura el depurador de Node del propio editor (js-debug en VS Code, WebStorm) a través del puerto de relé Inspector 8348; los clientes DAP genéricos necesitan su propia configuración para ello.

******

### Preguntas Frecuentes

******

#### Es obligatorio usar VS Code?

No. El complemento implementa el Debug Adapter Protocol estándar, así que VS Code, los IDE de JetBrains (mediante LSP4IJ), Neovim (nvim-dap) y otros clientes DAP pueden conectarse; la extensión de VSCode añade la depuración en un paso y el reenvío automático de puertos.

#### Se pueden depurar las aplicaciones empaquetadas por AutoJs6?

No. Las aplicaciones empaquetadas no incluyen la entrada externa del núcleo de depuración, así que nada puede adjuntarse a ellas.

#### El servicio de depuración ralentiza los scripts?

Mientras el servicio de depuración está activado, los scripts Rhino recién iniciados llevan ganchos de depuración: el cálculo JavaScript puro es entre un 25% y un 57% más lento, mientras que los scripts que llaman a las API de automatización apenas se ven afectados (mediciones en la documentación del proyecto: [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)). Al desactivar el servicio de depuración, los scripts recién iniciados no tienen coste adicional.

#### Pausar en el hilo de la interfaz hará que la aplicación deje de responder?

Se permite pausar en las devoluciones de llamada de la interfaz; tanto el ordenador como una notificación del teléfono indican que el hilo principal está pausado, y la ejecución se reanuda automáticamente tras 60 segundos por defecto, algo que el atributo de inicio `uiThreadPauseTimeoutMs` permite cambiar o desactivar.

#### Qué variables no admiten un punto de interrupción de datos, y cuándo deja de funcionar?

Las propiedades getter / setter (ponga en su lugar un punto de interrupción en el setter), las propiedades integradas implementadas en Java (como `length` de un arreglo), las constantes y propiedades de solo lectura, y los objetos Java, los arreglos tipados, las entradas de Map / Set y los proxies no se pueden vigilar; VS Code no ofrece "Break on Value Change" para ellos. Un punto de interrupción de datos deja de funcionar cuando la función de su variable local retorna (salvo que esa función defina funciones anidadas), su propiedad se elimina o se convierte en getter / setter, su arreglo se acorta o su objeto se recolecta; VS Code no lo atenúa, la explicación aparece al pasar el puntero por su fila en la vista de puntos de interrupción. Detalles en la documentación del proyecto: [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点).

#### No aparece ninguna pregunta de emparejamiento en el teléfono?

La pregunta aparece como notificación y, con la pantalla apagada, la enciende y se muestra a pantalla completa. Sin el permiso de notificaciones (desde Android 13 hay que permitir que el complemento envíe notificaciones), o si el sistema no muestra la notificación emergente (MIUI / HyperOS desactivan las notificaciones flotantes de las apps nuevas), abra la página de inicio del complemento para responder. Sin respuesta en 90 s se deniega, y una dirección que falla 3 veces seguidas se rechaza durante un tiempo.

#### El servicio de depuración no vuelve después de que el sistema cierra AutoJs6?

Si el teléfono no está bloqueado, AutoJs6 restablece el servicio de depuración pocos segundos después de iniciarse de nuevo. Si AutoJs6 se inicia tras la pantalla de bloqueo o en segundo plano (por ejemplo, por una tarea programada), el servicio vuelve la próxima vez que se abre la pantalla principal de AutoJs6. Para que el sistema lo cierre menos, ajuste la batería y el inicio automático como explica la sección "Mantenerlo en marcha" de la página de inicio del complemento.

#### El depurador de Node.js no llega al retransmisor?

El depurador de Node.js accede por HTTP al puerto de retransmisión 8348. Si el ordenador usa un proxy HTTP (por ejemplo la variable de entorno `HTTP_PROXY`), el proxy puede interceptar la petición a la red local y responder 503; añada la dirección del teléfono a la lista que no pasa por el proxy (por ejemplo `NO_PROXY`). La extensión AutoJs6 VSCode 1.3.0 llega al retransmisor por una tubería local y no se ve afectada.

******

### Permisos Y Seguridad

******

El complemento reduce al máximo sus permisos:

- Entradas protegidas: el servicio de depuración y la entrada de activación están protegidos por el permiso de complementos de AutoJs6 (`org.autojs.permission.PLUGIN`), por lo que otras aplicaciones no pueden llamarlos directamente; el complemento está desactivado por defecto en el centro de complementos.
- Ámbito de escucha: por defecto el puerto DAP solo escucha en la dirección de bucle invertido del dispositivo y se alcanza mediante reenvío ADB; tras activar en el complemento la escucha en la red local, un ordenador nuevo debe confirmarse en el teléfono la primera vez, un ordenador permitido con "Permitir y recordar" se reconoce por su clave de emparejamiento (el teléfono solo guarda un resumen de la clave) y los ordenadores emparejados se pueden revocar en cualquier momento; el retransmisor Node.js solo acepta al propio teléfono y a los ordenadores permitidos.
- Modo de token: el modo "solo token", desactivado por defecto, está pensado para dispositivos de prueba desatendidos; el token es un valor aleatorio de 256 bits comparado en tiempo constante, y los fallos repetidos tienen límite de frecuencia.
- Registros: las expresiones evaluadas, los valores de las variables, el código fuente de los scripts, los tokens y las claves de emparejamiento nunca van al registro normal.

******

### Arquitectura

******

La depuración se reparte entre el host AutoJs6 y este complemento:

- Núcleo de depuración del host: el núcleo de depuración integrado en AutoJs6 desde la 6.8.1 gestiona los puntos de interrupción, las pausas de hilos, las pilas de llamadas y las variables, y entrega un proxy de depuración al complemento mediante el contrato Binder `debug-adapter-api`, protegido por un permiso de firma; el depurador del editor del host y la depuración remota comparten este núcleo.
- Complemento: escucha en el puerto DAP dentro de un servicio en primer plano del proceso independiente `:debug_adapter`, convierte las solicitudes DAP en llamadas al proxy de depuración y se encarga del emparejamiento, la comprobación de tokens y el relé Inspector de Node.js.
- Canales de conexión: además del puerto DAP estándar, los mensajes DAP también pueden viajar dentro de la conexión de desarrollo de AutoJs6 (puertos 6347 / 7347), de modo que la extensión de VSCode puede depurar sin reenvío de puertos.
- Bibliotecas nativas y dependencias: el complemento solo contiene `libandroidx.graphics.path.so`, que procede de Jetpack Compose; la elección de la biblioteca de códec DAP está registrada en el apéndice F de la hoja de ruta.

******

### Interfaz Del Plugin

******

La siguiente información está dirigida a los desarrolladores del host AutoJs6 y de plugins; el host usa estos identificadores para descubrir el plugin y negociar capacidades:

```text
application id: io.github.supermonster003.autojs6.plugin.three.probe.debugger
plugin id: three-probe-debugger
engine: debug-adapter
variant: default
info service: org.autojs.plugin.INFO (category three-probe-debugger)
capability service: org.autojs.plugin.DEBUG_ADAPTER (category debug-adapter), process :debug_adapter
capability contract: debug-adapter-api, contract version 1 (host docs/dev/debug-adapter-protocol-v1.md)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6641
default ports: DAP 8347, Node.js Inspector relay 8348 (loopback only by default)
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### Hoja De Ruta

******

Los planes, las decisiones de diseño y el progreso se registran como lista de verificación en ROADMAP.md. Los elementos sin marcar no se implementaron.

- [Ver ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/ROADMAP.md)

******

### Historial De Versiones

******

#### v1.1.0

_2026/12/05_

- `Función` Puntos de interrupción de datos (pausar cuando cambia un valor), para pausar el script después de que se escriba una propiedad de un objeto, un elemento de un arreglo o una variable, con condiciones y números de visitas, no para scripts de Node.js (entrada: menú contextual de la vista de variables del editor, como "Break on Value Change" en VS Code) (consulte Documentación del proyecto > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
- `Corrección` Problema por el que, con la apariencia siguiendo a AutoJs6 y un idioma o modo nocturno del sistema distintos de los de AutoJs6, las pantallas se mostraban a veces un instante con el idioma y el modo nocturno del sistema (por ejemplo, un destello negro) al abrir una pantalla del complemento o volver a ella, o tras cambiar la apariencia en los ajustes; tras confirmar un cambio de apariencia en los ajustes, el cuadro de diálogo de selección ahora se cierra antes de que se actualice la pantalla en lugar de quedarse unos dos segundos sobre la pantalla actualizada
- `Corrección` Problema por el que, en editores basados en LSP4J que abren una sesión por cada script hijo (como un IDE de JetBrains con el complemento LSP4IJ), la sesión de un script hijo podía no iniciarse con errores como "uiThreadPauseTimeoutMs must be an integer" (estos editores devuelven los argumentos enteros como decimales del tipo 60000.0, que ahora se aceptan como enteros)
- `Corrección` Problema por el que, tras un paso o una continuación en el editor, el script ya se había detenido de nuevo pero el editor (como un IDE de JetBrains) a veces lo seguía mostrando en ejecución, de modo que no se podían ver las variables ni seguir paso a paso
- `Corrección` Problema por el que, cuando un depurador empezaba a depurar un script de Node.js mediante el puerto de retransmisión en la misma conexión en la que había leído la lista de scripts (como un depurador escrito con una biblioteca de red que reutiliza las conexiones, por ejemplo Java HttpClient u OkHttp), el editor no indicaba que el depurador se había conectado y, al terminar el script, la sesión seguía hasta que el depurador se desconectaba por su cuenta
- `Corrección` Cuando la apariencia del complemento no coincidía con la del sistema (por ejemplo, un sistema claro con el complemento siguiendo un AutoJs6 oscuro), la pantalla de inicio de un arranque en frío se mostraba primero con el modo del sistema y luego saltaba a la apariencia del complemento. Ahora el complemento comunica su apariencia al sistema, así que en Android 12 y posteriores, desde el segundo inicio después de instalarlo, la pantalla de inicio la usa desde el principio (en Android 11 y anteriores la pantalla de inicio sigue al sistema). Cuando el modo nocturno de AutoJs6 está configurado para seguir al sistema, la pantalla de inicio también cambia con el sistema cuando este pasa entre claro y oscuro, en lugar de conservar el modo anterior al cambio
- `Mejora` La página Historial de versiones ahora se expande y contrae por versión: una versión contraída muestra su fecha y el número de entradas por categoría, una expandida nombra cada categoría una sola vez; todas las versiones se pueden expandir o contraer a la vez y la más reciente se abre expandida; la página lleva el nombre del complemento como subtítulo
- `Mejora` Los enlaces de la página Historial de versiones ahora se muestran como texto de enlace que se abre en el navegador al tocarlo, en lugar de su marcado original
- `Mejora` El editor puede fijar cuánto tiempo espera un script de Node.js al depurador (argumento de inicio waitForFrontendTimeoutMs, 10 minutos como máximo, siguen siendo 30 segundos si no se indica); por ejemplo, un IDE de JetBrains sin depurador de JavaScript deja ahora dos minutos para conectarse desde Chrome (requiere AutoJs6 6.8.1 o posterior con este argumento, de lo contrario siguen siendo 30 segundos)

#### v1.0.0

_2026/12/05_

- `Aviso` Requiere AutoJs6 6.8.1 (6641) o posterior
- `Aviso` El complemento está desactivado por defecto en el centro de complementos: después de activarlo, abra "Servicio de depuración" en el cajón de inicio de AutoJs6 para que los editores de un ordenador puedan conectarse; depurar en VS Code requiere la extensión AutoJs6 VSCode 1.3.0 o posterior
- `Función` Servicio de adaptador de depuración (DAP), para depurar los scripts de AutoJs6 del dispositivo desde VS Code, los IDE de JetBrains, Neovim y otros editores (consulte Documentación del proyecto > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
- `Función` Puntos de interrupción (condicionales, por número de visitas, puntos de registro y de excepciones), paso a paso, pausa, pila de llamadas, ver y cambiar variables, inspecciones, evaluación al pasar el puntero y consola de depuración con autocompletado
- `Función` Tres formas de empezar: iniciar un script desde el ordenador y depurarlo, adjuntarse a un script en ejecución, o adjuntarse a un script que espera un depurador mediante "Ejecutar con depuración" o debugging.waitForAttach
- `Función` Los scripts TypeScript tienen puntos de interrupción y paso a paso sobre el código .ts gracias a los mapas de origen (requiere el complemento TypeScript Engine; usar el módulo debugging en un script requiere su versión 0.7.1 o posterior)
- `Función` Depuración de scripts Node.js: mediante un puerto de retransmisión (8348 por defecto) el complemento conecta el depurador Node.js del propio editor con un script iniciado en modo de depuración, y el script espera al depurador en su primera línea (requiere el complemento Node.js Runtime 2.2.0 o posterior)
- `Función` Depuración de scripts hijos: los scripts hijos iniciados con engines.execScript y métodos similares se unen por defecto a la misma sesión; los editores que admiten sesiones hijas (como VS Code) también pueden abrir una sesión por cada script hijo
- `Función` Los archivos del ordenador se corresponden con los scripts del teléfono mediante localRoot/remoteRoot de la configuración de depuración, de modo que los puntos de interrupción, la pila de llamadas y las ubicaciones de salida apuntan a los archivos del ordenador; los módulos integrados sin archivo local se ven en solo lectura en el editor
- `Función` Tres formas de conectar: el puerto de bucle invertido del teléfono mediante adb forward (8347 por defecto), conexión directa en la red local, o la conexión de desarrollo de AutoJs6 (con la extensión de VS Code ya conectada al teléfono no hace falta reenviar puertos ni confirmar de nuevo)
- `Función` Emparejamiento en la red local: cuando un ordenador se conecta por primera vez, el teléfono pregunta "Permitir y recordar", "Solo esta vez" o "Denegar" (sin respuesta en 90 s se deniega); tras "Permitir y recordar", el ordenador se conecta con una clave de emparejamiento y no se le vuelve a preguntar, ni siquiera desde otra dirección
- `Función` La pregunta de emparejamiento aparece como notificación y, con la pantalla apagada, la enciende y se muestra a pantalla completa (un teléfono bloqueado debe desbloquearse antes de permitir); si no aparece ninguna notificación, también se puede responder en la página de inicio del complemento
- `Función` Al cambiar el ámbito de escucha a la red local se comprueba si las notificaciones están activadas y, si no, se ofrece permitirlas o abrir los ajustes de notificaciones
- `Función` Modo de token para teléfonos de prueba desatendidos: el teléfono ya no pregunta y solo las configuraciones de depuración con el token correcto pueden depurar; una dirección que falla 3 veces seguidas se rechaza durante un tiempo (de 30 s hasta 15 min)
- `Función` Por defecto se escucha solo en la dirección de bucle invertido del teléfono (127.0.0.1); el retransmisor Node.js solo acepta al propio teléfono y a los ordenadores permitidos; los registros del complemento nunca contienen tokens, claves de emparejamiento ni expresiones evaluadas
- `Función` La página de inicio del complemento muestra si el servicio de depuración está en marcha (y qué hacer si no), cómo conectar (dirección de bucle invertido, dirección en la red local y su código QR, el comando adb forward, notas para cada editor) y las sesiones abiertas con sus hilos en pausa
- `Función` Página "Ordenadores emparejados" (se pueden revocar) y página de ajustes (puertos, ámbito de escucha, modo de token, apariencia), además del historial de versiones y la comprobación de actualizaciones; el botón "Ajustes" del servicio de depuración en el cajón de AutoJs6 abre directamente estos ajustes
- `Función` Mientras un script está en pausa se muestra una notificación "Script en pausa en archivo:línea" con un botón "Continuar"; mientras el hilo de la interfaz está en pausa, muestra la cuenta atrás hasta la continuación automática
- `Función` Cuando el sistema restringe la actividad en segundo plano del complemento (como hace HyperOS por defecto con las apps recién instaladas), la página de inicio muestra un aviso con un acceso a "Info. de la app", y su sección "Mantenerlo en marcha" explica los ajustes de batería y de inicio automático de HyperOS, ColorOS y otros sistemas
- `Función` Estilos de icono del lanzador: icono adaptable (automático/claro/oscuro) e icono con fondo transparente (entrada: Ajustes > Icono del lanzador)
- `Función` Interfaz, instrucciones del centro de complementos y registro de cambios en 10 idiomas
- `Función` Un solo APK para todas las ABI, compatible con dispositivos con páginas de memoria de 16 KB
- `Dependencia` Se añade Jetpack Compose BOM 2026.09.00 (pantallas del complemento)
- `Dependencia` Se añade Activity Compose 1.13.0
- `Dependencia` Se añade AndroidX Core KTX 1.18.0
- `Dependencia` Se añade Kotlin Serialization JSON 1.11.0 (códec de mensajes DAP)
- `Dependencia` Se añade Navigation Compose 2.10.2 (navegación entre las pantallas del complemento)
- `Dependencia` Se añade MaterialKolor Material Color Utilities 4.1.1 (color del tema)
- `Dependencia` Se añade ZXing Core 3.5.4 (código QR de la dirección de red local)

##### Para más historial de versiones

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/assets/doc/CHANGELOG-es.md)

******

### Compilación

******

Esta sección está dirigida a desarrolladores que quieran compilar el plugin desde el código fuente.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### Licencia

******

El código del proyecto se distribuye bajo la [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE). Los componentes y datos de terceros se enumeran en los avisos de terceros.

- [Avisos de terceros (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/THIRD_PARTY_NOTICES.md)

******

### Enlaces

******

- Proyecto AutoJs6: https://github.com/SuperMonster003/AutoJs6
- Extensión de VSCode de AutoJs6: https://github.com/SuperMonster003/AutoJs6-VSCode-Extension
