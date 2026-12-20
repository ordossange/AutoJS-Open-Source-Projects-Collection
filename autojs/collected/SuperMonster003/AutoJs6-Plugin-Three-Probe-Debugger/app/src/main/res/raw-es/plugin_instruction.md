3-Probe Debugger permite depurar desde un ordenador los scripts de AutoJs6 de tu teléfono. Cuando VS Code, un IDE de JetBrains, Neovim u otro editor compatible con DAP (Debug Adapter Protocol) se conecta al complemento, puedes poner puntos de interrupción, ejecutar paso a paso y consultar pilas de llamadas y variables. Admite scripts de JavaScript y, con los complementos correspondientes, también scripts de TypeScript y Node.js.

### Primeros pasos

1. Activa 3-Probe Debugger en el "Centro de plugins" de AutoJs6.
2. Activa "Servicio de depuración" en el cajón de la pantalla principal de AutoJs6. De forma predeterminada también se activa cuando AutoJs6 se conecta a un ordenador mediante una conexión de desarrollo.
3. En VS Code, conéctate al teléfono con la extensión de VSCode de AutoJs6 y pulsa F5 en un script para empezar a depurar.
4. En otros editores, abre este complemento y conéctate a la dirección y el puerto indicados en la sección "Conectar un ordenador" de su página principal.

### Funciones principales

- **Puntos de interrupción**: de línea, condicionales, puntos de registro, de excepción, etc., además de la instrucción `debugger`; con el script en pausa, los puntos de interrupción de datos en variables o propiedades de objetos lo detienen cuando se escribe un valor.
- **Paso a paso y variables**: paso a paso por procedimientos, por instrucciones y para salir; consulta la pila de llamadas y las variables de cada hilo, cambia valores y evalúa expresiones en la consola de depuración.
- **Formas de iniciar**: iniciar un script desde el ordenador, adjuntarse a un script en ejecución o elegir "Ejecutar con depuración" en el editor o el gestor de archivos de AutoJs6 para que el script espere primero a un depurador.
- **TypeScript y Node.js**: en los scripts de TypeScript, los puntos de interrupción y el paso a paso siguen el código fuente `.ts`; los scripts de Node.js se inician en modo de depuración y, en VS Code, su depurador de JavaScript integrado toma el control.
- **Conexiones**: por cable USB (`adb forward`), mediante una conexión de desarrollo de AutoJs6 o en la misma red local; para la red local, primero cambia "Escucha en" a "Red local (todas las interfaces)" en "Ajustes".
- **Emparejamiento de ordenadores**: la primera vez que se conecta un ordenador de la red local, el teléfono pregunta si se permite; los ordenadores permitidos con "Permitir y recordar" se gestionan en "Ordenadores emparejados" y se pueden revocar en cualquier momento.
- **Página principal del complemento**: muestra el estado del servicio de depuración, la dirección de conexión y el código QR, y las sesiones de depuración en curso; mientras un script está en pausa, su notificación incluye el botón "Continuar".
- **Colaboración con scripts**: un script puede usar el módulo `debugging` para saber si se está depurando o esperar a que se adjunte un depurador; consulta [debugging](https://supermonster003.github.io/AutoJs6-Documentation/#/debugging) en la documentación de AutoJs6.

### Requisitos

- Android 7.0 o posterior y AutoJs6 6.8.1 o posterior.
- Depurar en VS Code requiere la extensión de VSCode de AutoJs6 1.3.0 o posterior.
- Depurar scripts de TypeScript requiere el complemento TypeScript Engine (se recomienda 0.7.0 o posterior: con 0.6.x la primera compilación tras iniciarse el complemento puede fallar con `Compiler process supervisor registration is not ready`, y basta con volver a ejecutar el script); depurar scripts de Node.js requiere el complemento Node.js Runtime 2.2.0 o posterior.
- El permiso de notificaciones se usa para mostrar las solicitudes de conexión de los ordenadores y las notificaciones de scripts en pausa.
- Sigue la sección "Mantenerlo en marcha" de la página principal del complemento para ajustar la batería y el inicio automático, de modo que el sistema no detenga el servicio de depuración en segundo plano.

### Preguntas frecuentes

**Depuración con editores distintos de VS Code**

Los IDE de JetBrains (mediante el complemento LSP4IJ), Neovim (nvim-dap) y otros editores se conectan por TCP a la dirección y el puerto que muestra la página principal del complemento. La extensión de VS Code añade la depuración en un solo paso y el reenvío automático de puertos.

**Motivos por los que el depurador no puede adjuntarse a un script**

Solo se pueden adjuntar los scripts iniciados después de activar "Servicio de depuración"; vuelve a ejecutar los que ya estaban en marcha. Los scripts de Node.js solo pueden iniciarse en modo de depuración, y las aplicaciones empaquetadas por AutoJs6 no se pueden depurar.

**Casos en que no aparece la solicitud de conexión en el teléfono**

La solicitud aparece como notificación y necesita el permiso de notificaciones. Si el sistema no muestra la notificación (por ejemplo, MIUI y HyperOS no muestran por defecto las notificaciones flotantes de las aplicaciones nuevas), abre la página principal del complemento para responder. Si no respondes en 90 segundos, se considera denegada.

**Motivos por los que los scripts se ralentizan con el servicio de depuración activo**

Mientras el servicio de depuración está activo, los scripts de JavaScript que se inician se pueden depurar y los cálculos puros se ralentizan; los scripts que llaman a las API de automatización apenas se ven afectados. Desactiva "Servicio de depuración" cuando no depures, y los scripts iniciados después no tendrán coste adicional.

Las configuraciones de depuración, las formas de conexión y los puntos de interrupción de datos se detallan en la documentación de AutoJs6: [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger) y [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts).
