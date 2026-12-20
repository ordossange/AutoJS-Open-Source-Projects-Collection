# frontend-prueba-tecnica

## Sistema de Gestión de Vehículos — Frontend (React)

Ejercicio práctico de **Programación Orientada a Objetos (POO)** — Frontend de una
aplicación fullstack CRUD para administrar el inventario de vehículos (Autos y
Motocicletas) de una empresa de arrendamiento de transporte.

+ **Objetivo del ejercicio:** ofrecer una interfaz de usuario para el CRUD de
  vehículos con **formulario dinámico** (los campos se adaptan según el tipo
  seleccionado) y un **dashboard unificado** con la columna `impuestoAnual`
  calculada por el servidor.

## Stack

| Capa | Tecnología |
|---|---|
| Framework | **React 19** + **Vite 8** (JavaScript, no TypeScript) |
| Testing | **Vitest** + Testing Library (jsdom) |
| Lint | Oxlint |
| Formato de código | Prettier (`npm run format`) |

## Modelos en el frontend (espejo del backend POO)

En `src/models/` se definen los objetos del dominio replicando la jerarquía POO
de la API:

- `Vehiculo.js` — clase base (abstracción): atributos comunes.
- `Auto.js` y `Motocicleta.js` — subclases con sus atributos específicos
  (herencia).
- `modelos.js` — utilidades de creación/serialización.

## Requisitos previos

- **Node.js 24.x** y npm (`node -v`, `npm -v`)
- **Backend levantado** en `http://localhost:8080` (la URL de API es el único
  punto de integración: `src/App.jsx`)

## Cómo ejecutar

```bash
npm install
npm run dev
```

Abrir en el navegador: **http://localhost:5173**

### Verificación

1. El dashboard lista los vehículos existentes con la columna **Impuesto anual**
   (valor que calcula el backend).
2. El formulario cambia dinámicamente al alternar **Tipo de vehículo**:
   - `Auto` → campos: número de puertas, tipo de combustible.
   - `Moto` → campos: cilindrada, tipo de freno.
3. Se pueden crear, editar y eliminar registros.

## Scripts disponibles

| Comando | Descripción |
|---|---|
| `npm run dev` | Dev server en `http://localhost:5173` |
| `npm run build` | Build de producción |
| `npm test` | Pruebas (Vitest en modo single run) |
| `npm run format` | Formatear con Prettier |
| `npm run lint` | Lint con Oxlint |

## Estructura del proyecto

```
├── src/
│   ├── models/          # 🎓 Objetos del dominio (Vehiculo, Auto, Motocicleta)
│   ├── components/
│   │   ├── VehiculoForm.jsx   # Formulario dinámico (Auto/Moto)
│   │   └── VehiculoTabla.jsx  # Dashboard/listado unificado con impuestoAnual
│   ├── App.jsx          # Página principal (consume la API en :8080)
│   ├── main.jsx         # Punto de entrada React
│   └── test/setup.js    # Configuración de Vitest
```

## Notas

- Convención de datos: JSON en camelCase, espejo del backend
  (`marca`, `modelo`, `anio`, `precioBase`, `tipoVehiculo`, `numeroPuertas`,
  `tipoCombustible`, `cilindrada`, `tipoFreno`, `impuestoAnual`).
- En la UI los valores ASCII se muestran legibles: "Gasolina", "Diésel",
  "Eléctrico", "Disco", "Tambor", "ABS"; el año se muestra como "Año".
