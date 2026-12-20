# Servicio Escaneo Automotriz MM: sitio web

Sitio 100 % estático. Su único objetivo es que la persona toque **"Escribinos por WhatsApp"**.

## 1. Completar los datos (un solo archivo)

Editá **`sitio.config.mjs`**: WhatsApp, dirección, horarios, precio, marcas, reseñas reales, cómo llegar, URL y analytics.
Si un dato está vacío, el bloque se muestra sin él. **Mientras no haya WhatsApp, los botones llevan al Instagram** y dicen "Escribinos por Instagram".

## 2. Compilar y probar

Hace falta [Node.js](https://nodejs.org) 18 o más nuevo. No hay dependencias que instalar.

```bash
node build.mjs            # genera dist/ y avisa qué datos faltan
node tools/servir.mjs     # http://localhost:8080
```

## 3. Publicar

| Servicio | Configuración |
|---|---|
| Netlify | Ya está en `netlify.toml`. Conectá el repo o arrastrá la carpeta `dist/`. |
| Vercel | Ya está en `vercel.json`. |
| Cloudflare Pages | Comando de build: `node build.mjs`. Carpeta de salida: `dist`. |

## Estructura

```
sitio.config.mjs      datos del negocio (lo único que se edita seguido)
build.mjs             build sin dependencias → dist/
src/pagina.mjs        HTML de todas las secciones
src/css/estilos.css   estilos (se insertan en línea en el HTML)
src/js/main.js        JS inicial (~1 KB comprimido): clics de WhatsApp, mapa diferido, carga del hero
src/js/hero3d.js      módulo del hero: decide solo entre 3D y secuencia de imágenes
src/js/escena-auto.js escena Three.js (auto, puerta, OBD, escáner)
src/js/linea-tiempo.js etapas y estados compartidos (3D, cuadros y textos)
src/frames/           72 cuadros WebP de 720 px (~810 KB en total)
src/img/              póster (WebP 720/1200) e imagen Open Graph
tools/render.mjs      regenera cuadros, póster y og.jpg desde la escena 3D
```

## Cómo funciona el hero

- **Sin JavaScript o con "reducir movimiento":** póster + 3 imágenes fijas (auto, puerta abierta, escáner conectado). Se ve todo el contenido y el botón de WhatsApp.
- **Computadora (≥ 1024 px):** Three.js en tiempo real, pin de 300vh. Mide FPS los primeros 2 s: si da menos de 40, baja la resolución; si sigue bajo, pasa a la secuencia de imágenes.
- **Celular:** secuencia de imágenes en `<canvas>`, pin de 150vh. Usa 3D solo si `deviceMemory ≥ 6` y la conexión es 4G rápida.
- Three.js, GSAP y los cuadros se cargan **recién con el primer scroll o toque**. Hasta ese momento se ve el póster, que es idéntico al primer cuadro.
- El render es a demanda: solo hay bucle continuo mientras late el puerto OBD. Se pausa fuera de pantalla o con la pestaña oculta.

Si cambiás la escena (`escena-auto.js`), regenerá las imágenes con `node tools/render.mjs`. Usa Chrome sin ventana y tarda unos minutos.

## Medición

Cada clic en WhatsApp dispara el evento `WhatsApp` (Plausible, con la propiedad `ubicacion`) o `click_whatsapp` (GA4). Activalo completando `analytics` en la config.

## El auto 3D y Blender

El auto actual es **un sedán genérico construido por código** (sin GLB). Tiene emblemas MM en la parrilla, la cola, el volante y las llantas, sin marcas de terceros ni patentes. Pesa ~0 KB extra además de Three.js.
Para reemplazarlo por un modelo más realista:

1. **Base:** cargá en Tripo, Meshy o Rodin las vistas de frente, atrás y los dos costados de la hoja de referencia 1. Otra opción es un sedán con licencia comercial de Sketchfab o CGTrader. Escalalo a metros (largo ≈ 4,5 m).
2. **Limpieza:** borrá emblemas y textos de marca; poné el logo MM como textura plana o dejalos lisos.
3. **Puerta del conductor** (lado izquierdo, `-Z` si el frente mira a `+X`): separala (`P › Selection`), llamala `Puerta_Conductor` y llevá su origen exactamente a la bisagra (`Shift+S › Cursor to Selected` sobre la arista de la bisagra, y después `Set Origin › Origin to 3D Cursor`).
4. **Interior simple:** tablero, volante, butaca y un objeto `Puerto_OBD` debajo del volante. Sumá un escáner de mano (`Escaner`) con una pantalla (`Escaner_Pantalla`, UV a toda la textura) y el logo MM.
5. **Triángulos:** usá Decimate hasta ~100–150 k (compu) y ~30–50 k (celu).
6. **Hornear:** oclusión ambiental (Cycles › Bake › Ambient Occlusion, 2048 o 1024 px) y la sombra de contacto en un plano bajo el auto.
7. **Exportar** como glTF binario con Draco o Meshopt. Las texturas van en KTX2 con `gltf-transform etc1s`. Archivos: `auto-desktop.glb` (< 3 MB) y `auto-mobile.glb` (< 1,2 MB).
8. **Conectar:** en `escena-auto.js`, cargá el GLB con `GLTFLoader` en lugar del bloque "carrocería…interior" y asigná `puerta = gltf.scene.getObjectByName('Puerta_Conductor')` (y lo mismo con `Puerto_OBD` y `Escaner`). La línea de tiempo, la cámara y el HUD no cambian. Después corré `node tools/render.mjs`.

## Pendientes antes de publicar

- Completar en `sitio.config.mjs`: WhatsApp, dirección, horarios, precio, marcas, cómo llegar y URL.
- Confirmar con el dueño los textos de la sección "¿Comprás un auto en Chaco o Corrientes…?" (el proceso a distancia).
- Medir Lighthouse en una PC normal (ver nota en la entrega).
