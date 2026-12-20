******

### Historial De Versiones

******

# v1.1.0

###### 2026/12/05

* `Función` Puntos de interrupción de datos (pausar cuando cambia un valor), para pausar el script después de que se escriba una propiedad de un objeto, un elemento de un arreglo o una variable, con condiciones y números de visitas, no para scripts de Node.js (entrada: menú contextual de la vista de variables del editor, como "Break on Value Change" en VS Code) (consulte Documentación del proyecto > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
* `Corrección` Problema por el que, con la apariencia siguiendo a AutoJs6 y un idioma o modo nocturno del sistema distintos de los de AutoJs6, las pantallas se mostraban a veces un instante con el idioma y el modo nocturno del sistema (por ejemplo, un destello negro) al abrir una pantalla del complemento o volver a ella, o tras cambiar la apariencia en los ajustes; tras confirmar un cambio de apariencia en los ajustes, el cuadro de diálogo de selección ahora se cierra antes de que se actualice la pantalla en lugar de quedarse unos dos segundos sobre la pantalla actualizada
* `Corrección` Problema por el que, en editores basados en LSP4J que abren una sesión por cada script hijo (como un IDE de JetBrains con el complemento LSP4IJ), la sesión de un script hijo podía no iniciarse con errores como "uiThreadPauseTimeoutMs must be an integer" (estos editores devuelven los argumentos enteros como decimales del tipo 60000.0, que ahora se aceptan como enteros)
* `Corrección` Problema por el que, tras un paso o una continuación en el editor, el script ya se había detenido de nuevo pero el editor (como un IDE de JetBrains) a veces lo seguía mostrando en ejecución, de modo que no se podían ver las variables ni seguir paso a paso
* `Corrección` Problema por el que, cuando un depurador empezaba a depurar un script de Node.js mediante el puerto de retransmisión en la misma conexión en la que había leído la lista de scripts (como un depurador escrito con una biblioteca de red que reutiliza las conexiones, por ejemplo Java HttpClient u OkHttp), el editor no indicaba que el depurador se había conectado y, al terminar el script, la sesión seguía hasta que el depurador se desconectaba por su cuenta
* `Corrección` Cuando la apariencia del complemento no coincidía con la del sistema (por ejemplo, un sistema claro con el complemento siguiendo un AutoJs6 oscuro), la pantalla de inicio de un arranque en frío se mostraba primero con el modo del sistema y luego saltaba a la apariencia del complemento. Ahora el complemento comunica su apariencia al sistema, así que en Android 12 y posteriores, desde el segundo inicio después de instalarlo, la pantalla de inicio la usa desde el principio (en Android 11 y anteriores la pantalla de inicio sigue al sistema). Cuando el modo nocturno de AutoJs6 está configurado para seguir al sistema, la pantalla de inicio también cambia con el sistema cuando este pasa entre claro y oscuro, en lugar de conservar el modo anterior al cambio
* `Mejora` La página Historial de versiones ahora se expande y contrae por versión: una versión contraída muestra su fecha y el número de entradas por categoría, una expandida nombra cada categoría una sola vez; todas las versiones se pueden expandir o contraer a la vez y la más reciente se abre expandida; la página lleva el nombre del complemento como subtítulo
* `Mejora` Los enlaces de la página Historial de versiones ahora se muestran como texto de enlace que se abre en el navegador al tocarlo, en lugar de su marcado original
* `Mejora` El editor puede fijar cuánto tiempo espera un script de Node.js al depurador (argumento de inicio waitForFrontendTimeoutMs, 10 minutos como máximo, siguen siendo 30 segundos si no se indica); por ejemplo, un IDE de JetBrains sin depurador de JavaScript deja ahora dos minutos para conectarse desde Chrome (requiere AutoJs6 6.8.1 o posterior con este argumento, de lo contrario siguen siendo 30 segundos)

# v1.0.0

###### 2026/12/05

* `Aviso` Requiere AutoJs6 6.8.1 (6641) o posterior
* `Aviso` El complemento está desactivado por defecto en el centro de complementos: después de activarlo, abra "Servicio de depuración" en el cajón de inicio de AutoJs6 para que los editores de un ordenador puedan conectarse; depurar en VS Code requiere la extensión AutoJs6 VSCode 1.3.0 o posterior
* `Función` Servicio de adaptador de depuración (DAP), para depurar los scripts de AutoJs6 del dispositivo desde VS Code, los IDE de JetBrains, Neovim y otros editores (consulte Documentación del proyecto > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
* `Función` Puntos de interrupción (condicionales, por número de visitas, puntos de registro y de excepciones), paso a paso, pausa, pila de llamadas, ver y cambiar variables, inspecciones, evaluación al pasar el puntero y consola de depuración con autocompletado
* `Función` Tres formas de empezar: iniciar un script desde el ordenador y depurarlo, adjuntarse a un script en ejecución, o adjuntarse a un script que espera un depurador mediante "Ejecutar con depuración" o debugging.waitForAttach
* `Función` Los scripts TypeScript tienen puntos de interrupción y paso a paso sobre el código .ts gracias a los mapas de origen (requiere el complemento TypeScript Engine; usar el módulo debugging en un script requiere su versión 0.7.1 o posterior)
* `Función` Depuración de scripts Node.js: mediante un puerto de retransmisión (8348 por defecto) el complemento conecta el depurador Node.js del propio editor con un script iniciado en modo de depuración, y el script espera al depurador en su primera línea (requiere el complemento Node.js Runtime 2.2.0 o posterior)
* `Función` Depuración de scripts hijos: los scripts hijos iniciados con engines.execScript y métodos similares se unen por defecto a la misma sesión; los editores que admiten sesiones hijas (como VS Code) también pueden abrir una sesión por cada script hijo
* `Función` Los archivos del ordenador se corresponden con los scripts del teléfono mediante localRoot/remoteRoot de la configuración de depuración, de modo que los puntos de interrupción, la pila de llamadas y las ubicaciones de salida apuntan a los archivos del ordenador; los módulos integrados sin archivo local se ven en solo lectura en el editor
* `Función` Tres formas de conectar: el puerto de bucle invertido del teléfono mediante adb forward (8347 por defecto), conexión directa en la red local, o la conexión de desarrollo de AutoJs6 (con la extensión de VS Code ya conectada al teléfono no hace falta reenviar puertos ni confirmar de nuevo)
* `Función` Emparejamiento en la red local: cuando un ordenador se conecta por primera vez, el teléfono pregunta "Permitir y recordar", "Solo esta vez" o "Denegar" (sin respuesta en 90 s se deniega); tras "Permitir y recordar", el ordenador se conecta con una clave de emparejamiento y no se le vuelve a preguntar, ni siquiera desde otra dirección
* `Función` La pregunta de emparejamiento aparece como notificación y, con la pantalla apagada, la enciende y se muestra a pantalla completa (un teléfono bloqueado debe desbloquearse antes de permitir); si no aparece ninguna notificación, también se puede responder en la página de inicio del complemento
* `Función` Al cambiar el ámbito de escucha a la red local se comprueba si las notificaciones están activadas y, si no, se ofrece permitirlas o abrir los ajustes de notificaciones
* `Función` Modo de token para teléfonos de prueba desatendidos: el teléfono ya no pregunta y solo las configuraciones de depuración con el token correcto pueden depurar; una dirección que falla 3 veces seguidas se rechaza durante un tiempo (de 30 s hasta 15 min)
* `Función` Por defecto se escucha solo en la dirección de bucle invertido del teléfono (127.0.0.1); el retransmisor Node.js solo acepta al propio teléfono y a los ordenadores permitidos; los registros del complemento nunca contienen tokens, claves de emparejamiento ni expresiones evaluadas
* `Función` La página de inicio del complemento muestra si el servicio de depuración está en marcha (y qué hacer si no), cómo conectar (dirección de bucle invertido, dirección en la red local y su código QR, el comando adb forward, notas para cada editor) y las sesiones abiertas con sus hilos en pausa
* `Función` Página "Ordenadores emparejados" (se pueden revocar) y página de ajustes (puertos, ámbito de escucha, modo de token, apariencia), además del historial de versiones y la comprobación de actualizaciones; el botón "Ajustes" del servicio de depuración en el cajón de AutoJs6 abre directamente estos ajustes
* `Función` Mientras un script está en pausa se muestra una notificación "Script en pausa en archivo:línea" con un botón "Continuar"; mientras el hilo de la interfaz está en pausa, muestra la cuenta atrás hasta la continuación automática
* `Función` Cuando el sistema restringe la actividad en segundo plano del complemento (como hace HyperOS por defecto con las apps recién instaladas), la página de inicio muestra un aviso con un acceso a "Info. de la app", y su sección "Mantenerlo en marcha" explica los ajustes de batería y de inicio automático de HyperOS, ColorOS y otros sistemas
* `Función` Estilos de icono del lanzador: icono adaptable (automático/claro/oscuro) e icono con fondo transparente (entrada: Ajustes > Icono del lanzador)
* `Función` Interfaz, instrucciones del centro de complementos y registro de cambios en 10 idiomas
* `Función` Un solo APK para todas las ABI, compatible con dispositivos con páginas de memoria de 16 KB
* `Dependencia` Se añade Jetpack Compose BOM 2026.09.00 (pantallas del complemento)
* `Dependencia` Se añade Activity Compose 1.13.0
* `Dependencia` Se añade AndroidX Core KTX 1.18.0
* `Dependencia` Se añade Kotlin Serialization JSON 1.11.0 (códec de mensajes DAP)
* `Dependencia` Se añade Navigation Compose 2.10.2 (navegación entre las pantallas del complemento)
* `Dependencia` Se añade MaterialKolor Material Color Utilities 4.1.1 (color del tema)
* `Dependencia` Se añade ZXing Core 3.5.4 (código QR de la dirección de red local)
