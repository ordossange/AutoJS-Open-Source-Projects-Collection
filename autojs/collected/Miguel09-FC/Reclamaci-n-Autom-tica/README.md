# Motor de Tesorería y Reclamaciones (Collections)

Automatización de cuentas por cobrar sobre **Google Sheets + Apps Script**, orientada a gestionar el ciclo de reclamación de facturas vencidas (*dunning process*).

## Qué resuelve

El proyecto centraliza el seguimiento de deuda vencida y automatiza el envío escalonado de correos de reclamación, reduciendo trabajo manual en tesorería y evitando omisiones en clientes con facturas pendientes.

## Arquitectura

| Módulo | Archivo | Función |
|--------|---------|---------|
| Motor de reclamaciones | `correos.js` | Lee facturas pendientes, agrupa por cliente y grupo de escalado, envía emails HTML y actualiza el estado |
| Sync diario | `Reclamacion_auto.js` | Incorpora nuevas facturas desde la hoja de origen al seguimiento, evitando duplicados |
| Actualización de deudores | `Actualizar.js` / `Actualizar2.js` | Sincroniza la lista de deudores desde tablas dinámicas, copia fórmulas y aplica filtros |
| Utilidades | `Quitar0.js` / `macros.js` | Limpieza de filas sin saldo y macros de filtrado/arrastre de fórmulas |

## Flujo principal

```
Datos ERP / Pivot → Overdue by debtor → SEGUIMIENTO → Motor de reclamaciones → Gmail
```

1. Las tablas dinámicas alimentan la hoja de deudores vencidos.
2. El seguimiento consolida facturas con su grupo de escalado, idioma, contactos y estado.
3. El motor detecta filas con acción **Pendiente**, genera el email con tabla de deuda y lo envía.
4. Tras el envío, actualiza el estado (`R1`, `R2`, `AM`, `MANAGER`) y la fecha de reclamación.

## Escalado de reclamaciones

| Grupo | Estado resultante | Destinatarios |
|-------|-------------------|---------------|
| 1 | R1 | Contacto del cliente |
| 2 | R2 | Contacto del cliente |
| 3 | AM | Cliente + Account Manager en copia |
| 4 | MANAGER | Cliente + AM y Manager en copia |

Las plantillas de email se cargan desde la hoja **Templates** (por grupo e idioma). Los contactos se resuelven desde la hoja **Lista contactos** o la columna correspondiente en seguimiento.

## Reglas de negocio destacadas

- Solo se procesan filas con acción exactamente igual a `Pendiente`.
- Clientes en **Blacklist** o con acción de **factoring** quedan excluidos del envío.
- Los emails incluyen tabla HTML con facturas, importes, divisa, vencimiento y total de deuda.
- Soporte multiidioma mediante normalización de códigos de idioma en plantillas.

## Stack

- Google Apps Script (JavaScript)
- Google Sheets (hojas: SEGUIMIENTO, Templates, Lista contactos, Overdue by debtor, etc.)
- Gmail API (`GmailApp.sendEmail`)

## Notas para portfolio

Los nombres de sociedades, firmas corporativas y datos de contacto han sido anonimizados. En un despliegue real, estos valores se configuran en las hojas de cálculo y en la firma HTML del motor de correos.
