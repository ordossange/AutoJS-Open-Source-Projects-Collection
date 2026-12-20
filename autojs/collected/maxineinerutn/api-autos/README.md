# API Autos

API REST desarrollada con **Node.js, Express y Mongoose**, conectada a una base de datos **MongoDB Atlas**.

La API permite realizar operaciones CRUD sobre una colección de autos:

* Obtener todos los autos.
* Obtener un auto por su `id`.
* Agregar un auto.
* Modificar un auto.
* Eliminar un auto.

El campo utilizado para identificar los autos en la API es `id`. El campo `_id` es generado automáticamente por MongoDB/Mongoose y no se utiliza para las operaciones CRUD.

---

## Tecnologías

* Node.js
* Express
* Mongoose
* MongoDB Atlas
* dotenv
* Nodemon
* Postman
* Git / GitHub
* Render

---

## Estructura del proyecto

```text
api-autos/
│
├── bd/
│   └── conexion.js
│
├── controlador/
│   └── controlador_auto.js
│
├── modelos/
│   └── modelo_auto.js
│
├── rutas/
│   └── rutas_auto.js
│
├── .env
├── .gitignore
├── app.js
├── package.json
├── package-lock.json
└── README.md
```

### Descripción de las carpetas

#### `bd`

Contiene la configuración para conectarse a MongoDB mediante Mongoose.

#### `modelos`

Contiene el esquema y modelo de Mongoose utilizado para representar un auto.

#### `controlador`

Contiene la lógica de las operaciones CRUD.

#### `rutas`

Define los endpoints disponibles en la API.

---

# Modelo Auto

Cada documento de la colección `autos` tiene la siguiente estructura:

```json
{
    "_id": "ObjectId generado por MongoDB",
    "id": 1,
    "marca": "Hyundai",
    "precio": 49900,
    "color": "#430839"
}
```

Los campos son:

| Campo    | Tipo     | Descripción                                        |
| -------- | -------- | -------------------------------------------------- |
| `_id`    | ObjectId | Identificador generado automáticamente por MongoDB |
| `id`     | Number   | Identificador utilizado por nuestra API            |
| `marca`  | String   | Marca del automóvil                                |
| `precio` | Number   | Precio del automóvil                               |
| `color`  | String   | Color en formato hexadecimal                       |

El campo `id` es único y si no es proporcionado, la API asigna el valor del último más uno.

---

# Instalación

## 1. Clonar el repositorio

```bash
git clone https://github.com/USUARIO/api-autos.git
```

Ingresar al proyecto:

```bash
cd api-autos
```

## 2. Instalar dependencias

```bash
npm install
```

---

# Configuración de MongoDB Atlas

La aplicación utiliza una variable de entorno denominada:

```text
MONGO_URI
```

Crear un archivo `.env` en la raíz del proyecto:

```text
MONGO_URI=mongodb+srv://USUARIO:CONTRASEÑA@cluster.mongodb.net/autos
PORT=3000
```

Reemplazar:

* `USUARIO` por el usuario de MongoDB.
* `CONTRASEÑA` por la contraseña correspondiente.
* La dirección del cluster por la proporcionada por MongoDB Atlas.

> El archivo `.env` no debe subirse a GitHub.

---

# Archivo `.gitignore`

El proyecto debe contener:

```text
node_modules/
.env
```

Esto evita publicar las dependencias y las credenciales de MongoDB.

---

# Ejecución local

Para ejecutar normalmente:

```bash
npm start
```

Para ejecutar durante el desarrollo:

```bash
npm run dev
```

La aplicación quedará disponible en:

```text
http://localhost:3000
```

---

# Endpoint principal

```http
GET /
```

Respuesta:

```json
{
    "mensaje": "API de autos funcionando correctamente"
}
```

---

# API REST

La ruta base es:

```text
/autos
```

## Obtener todos los autos

```http
GET /autos
```

Ejemplo:

```text
GET http://localhost:3000/autos
```

Respuesta:

```json
[
    {
        "_id": "66aa...",
        "id": 1,
        "marca": "Hyundai",
        "precio": 49900,
        "color": "#430839"
    },
    {
        "_id": "66bb...",
        "id": 2,
        "marca": "Toyota",
        "precio": 65000,
        "color": "#FFFFFF"
    }
]
```

---

## Obtener un auto

```http
GET /autos/:id
```

Ejemplo:

```text
GET http://localhost:3000/autos/1
```

El `1` corresponde al campo:

```json
"id": 1
```

No corresponde al `_id` de MongoDB.

Respuesta:

```json
{
    "_id": "66aa...",
    "id": 1,
    "marca": "Hyundai",
    "precio": 49900,
    "color": "#430839"
}
```

---

# Agregar un auto

```http
POST /autos
```

Ejemplo:

```text
POST http://localhost:3000/autos
```

En Postman seleccionar:

```text
Body
→ raw
→ JSON
```

Enviar:

```json
{
    "id": 5,
    "marca": "Honda",
    "precio": 68000,
    "color": "#FF0000"
}
```

Respuesta:

```json
{
    "_id": "66cc...",
    "id": 5,
    "marca": "Honda",
    "precio": 68000,
    "color": "#FF0000"
}
```

Si ya existe un auto con ese `id`, la API devuelve:

```http
400 Bad Request
```

Si no se envía el `id`:

```json
{
    "marca": "Honda",
    "precio": 68000,
    "color": "#FF0000"
}
```

Respuesta: la API devuelve:

```json
{
    "_id": "66cc...",
    "id": 521,
    "marca": "Honda",
    "precio": 68000,
    "color": "#FF0000"
}
```

Nota: el valor del id, será el valor del último id registrado más uno.

---

# Modificar un auto

```http
PUT /autos/:id
POST /autos/modificar/:id
```

Ejemplo:

```text
PUT http://localhost:3000/autos/5
POST http://localhost:3000/autos/modificar/5
```

Body:

```json
{
    "marca": "Honda",
    "precio": 72000,
    "color": "#000000"
}
```

El `id` se obtiene de la URL:

```text
/autos/5
/autos/modificar/5
```

Por lo tanto, el campo `id` no se modifica.

---

# Eliminar un auto

```http
DELETE /autos/:id
POST /autos/eliminar/:id
```

Ejemplo:

```text
DELETE http://localhost:3000/autos/5
POST http://localhost:3000/autos/eliminar/5
```

Respuesta:

```json
{
    "mensaje": "Auto eliminado correctamente",
    "auto": {
        "_id": "66cc...",
        "id": 5,
        "marca": "Honda",
        "precio": 72000,
        "color": "#000000"
    }
}
```

---

# Resumen de endpoints

| Método | Endpoint               | Operación                |
| ------ | ---------------------- | ------------------------ |
| GET    | `/`                    | Comprobar funcionamiento |
| GET    | `/autos`               | Obtener todos            |
| GET    | `/autos/:id`           | Obtener uno              |
| POST   | `/autos`               | Agregar                  |
| PUT    | `/autos/:id`           | Modificar                |
| DELETE | `/autos/:id`           | Eliminar                 |
| POST   | `/autos/modificar/:id` | Modificar (para <form>)  |
| POST   | `/autos/eliminar/:id`  | Eliminar (para <form>)   |

---

# Pruebas con Postman

Se recomienda realizar las pruebas en el siguiente orden:

### 1. Comprobar la API

```http
GET /
```

### 2. Obtener todos

```http
GET /autos
```

### 3. Agregar

```http
POST /autos
```

### 4. Obtener por `id`

```http
GET /autos/1
```

### 5. Modificar

```http
PUT /autos/1
```

### 6. Volver a consultar

```http
GET /autos/1
```

### 7. Eliminar

```http
DELETE /autos/1
```

### 8. Comprobar que fue eliminado

```http
GET /autos/1
```

La API debería responder:

```http
404 Not Found
```

---

# Despliegue en Render

El proyecto puede desplegarse como un **Web Service** en Render utilizando el repositorio de GitHub.

## Build Command

```text
npm install
```

## Start Command

```text
npm start
```

## Environment Variables

En Render configurar:

```text
MONGO_URI = cadena de conexión de MongoDB Atlas
```

No es necesario subir el archivo `.env` al repositorio.

La aplicación utiliza:

```javascript
const PORT = process.env.PORT || 3000;
```

por lo que Render puede asignar automáticamente el puerto correspondiente.

---

# URL después del despliegue

Render asignará una URL similar a:

```text
https://api-autos-xxxx.onrender.com
```

Por ejemplo:

```http
GET https://api-autos-xxxx.onrender.com/autos
```

Y:

```http
GET https://api-autos-xxxx.onrender.com/autos/1
```

---

# Arquitectura

```text
             Cliente
        ┌───────────────┐
        │    Postman    │
        └───────┬───────┘
                │
                ▼
        ┌───────────────┐
        │    Express    │
        │    app.js     │
        └───────┬───────┘
                │
                ▼
        ┌───────────────┐
        │     Rutas     │
        │ rutas_auto.js │
        └───────┬───────┘
                │
                ▼
        ┌────────────────────┐
        │    Controlador     │
        │ controlador_auto.js│
        └─────────┬──────────┘
                  │
                  ▼
        ┌────────────────────┐
        │       Modelo       │
        │   modelo_auto.js   │
        └─────────┬──────────┘
                  │
                  ▼
        ┌────────────────────┐
        │      Mongoose      │
        └─────────┬──────────┘
                  │
                  ▼
        ┌────────────────────┐
        │    MongoDB Atlas   │
        └────────────────────┘
```

---

# Futuro frontend

Una vez desplegada y probada la API, se puede desarrollar un frontend HTML con formularios que consuma esta API.

La URL de producción será utilizada como URL base:

```text
https://api-autos-xxxx.onrender.com
```

El frontend podrá utilizar formularios HTML para realizar las operaciones compatibles directamente con HTTP/HTML y, si se desea mantener un CRUD REST completo con `PUT` y `DELETE`, será necesario incorporar una estrategia adicional.

---

# Autor

Proyecto educativo para prácticas de desarrollo de APIs REST con Node.js, Express, Mongoose y MongoDB.
