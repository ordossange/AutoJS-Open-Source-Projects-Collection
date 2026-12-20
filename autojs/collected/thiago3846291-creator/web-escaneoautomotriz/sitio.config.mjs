// ============================================================
//  DATOS DEL NEGOCIO: el único archivo que hay que editar.
//  Después de cambiar algo: `node build.mjs` (o volvé a publicar
//  en Netlify / Vercel / Cloudflare, que lo corren solos).
//
//  Regla: si un dato está vacío, el bloque se muestra sin él.
//  No inventes reseñas, precios ni cifras.
// ============================================================

export default {
  nombre: 'Servicio Escaneo Automotriz MM',
  nombreCorto: 'Escaneo Automotriz MM',

  // Dirección pública del sitio, sin barra final (para Open Graph y Schema.org).
  // Ej.: 'https://escaneomm.netlify.app'
  url: '',

  // [WHATSAPP] Solo números, con código de país y sin el 15.
  // Ej. para (362) 15 412-3456  →  '5493624123456'
  // Mientras esté vacío, los botones llevan al Instagram.
  whatsapp: '',
  mensajeWhatsapp: 'Hola, quiero sacar un turno para escanear mi auto.',
  mensajeWhatsappCompra: 'Hola, quiero revisar un auto antes de comprarlo.',

  instagram: 'servicioescaneoautomotrizmm',

  // [DIRECCION] Ej.: 'Av. Ejemplo 1234'. Vacío = no se muestra.
  direccion: '',
  localidad: 'Resistencia',
  provincia: 'Chaco',
  codigoPostal: '',

  // [HORARIOS] Una línea por bloque. "schema" usa el formato de Schema.org:
  // Mo Tu We Th Fr Sa Su + horario de 24 h.
  // Ej.: { dias: 'Lunes a viernes', horas: '8 a 12 y 16 a 20', schema: ['Mo-Fr 08:00-12:00', 'Mo-Fr 16:00-20:00'] }
  horarios: [],

  // [PRECIO] Texto libre. Ej.: '$25.000'. Vacío = "Consultanos el precio".
  precio: '',

  // [MARCAS] Las que más atiende, para la franja de marcas. Ej.: ['Ford', 'Chevrolet', 'Fiat']
  marcas: [],

  // [RESEÑAS_REALES] Solo reseñas reales, con permiso del cliente.
  // Ej.: { texto: 'Me dijeron exactamente qué tenía el auto.', autor: 'Carlos, Barranqueras' }
  resenas: [],

  zonas: ['Fontana', 'Resistencia', 'Barranqueras', 'Puerto Tirol', 'Vilelas', 'Corrientes'],

  mediosPago: ['Tarjetas', 'Otros medios de pago (consultanos cuál te queda mejor)'],

  // Cómo llegar desde la Terminal de Ómnibus de Resistencia, paso a paso.
  // Ej.: ['Salí por Av. Malvinas Argentinas hacia el centro.', 'Doblá a la derecha en ...']
  comoLlegar: [],

  // Medición. Completá uno (o ninguno):
  analytics: {
    plausible: '', // dominio registrado en Plausible, ej.: 'escaneomm.com.ar'
    ga4: '',       // ID de GA4, ej.: 'G-XXXXXXXXXX'
  },
};
