/**
 * ============================================================================
 * MOTOR AUTOMATIZADO DE TESORERÍA & RECLAMACIONES (Dunning Process) v9.1
 * Arquitectura: Apps Script (JS) | Patrón: MVC & Strict State Machine
 * Novedades v9.1: Filtro Blacklist por columna BL ("Black List" / "Disponible")
 * ============================================================================
 */

function onOpen() {
  const ui = SpreadsheetApp.getUi();
  ui.createMenu('🤖 Motor Tesorería')
      .addItem('🚀 Ejecutar Reclamaciones', 'ejecutarMotorReclamaciones')
      .addSeparator()
      .addItem('⚙️ Ver Logs (Próximamente)', 'dummyFunction')
      .addToUi();
}

// ----------------------------------------------------------------------------
// 1. MÓDULO RENDERIZADOR: Generación de Tabla HTML (CON SUMATORIO)
// ----------------------------------------------------------------------------
function generarTablaHTML(facturas) {
  let html = "<table style='border-collapse: collapse; width: 100%; font-family: Arial, sans-serif; font-size: 14px;'>";
  html += "<tr style='background-color: #4285f4; color: white;'>";
  html += "<th style='border: 1px solid #ddd; padding: 10px; text-align: left;'>Factura</th>";
  html += "<th style='border: 1px solid #ddd; padding: 10px; text-align: right;'>Importe</th>";
  html += "<th style='border: 1px solid #ddd; padding: 10px; text-align: center;'>Divisa</th>";
  html += "<th style='border: 1px solid #ddd; padding: 10px; text-align: center;'>Vencimiento</th>";
  html += "</tr>";

  let totalSuma = 0;
  let divisaUnica = "";

  facturas.forEach(f => {
    let importeNum = parseFloat(f.importe) || 0;
    totalSuma += importeNum;
    divisaUnica = f.divisa;

    let importeFormateado = importeNum.toLocaleString('es-ES', {minimumFractionDigits: 2});
    let fechaVencimiento = f.vencimiento;

    html += "<tr>";
    html += `<td style='border: 1px solid #ddd; padding: 8px;'>${f.factura}</td>`;
    html += `<td style='border: 1px solid #ddd; padding: 8px; text-align: right;'>${importeFormateado}</td>`;
    html += `<td style='border: 1px solid #ddd; padding: 8px; text-align: center;'>${f.divisa}</td>`;
    html += `<td style='border: 1px solid #ddd; padding: 8px; text-align: center;'>${fechaVencimiento}</td>`;
    html += "</tr>";
  });

  let totalFormateado = totalSuma.toLocaleString('es-ES', {minimumFractionDigits: 2});
  html += "<tr style='background-color: #f2f2f2; font-weight: bold;'>";
  html += "<td style='border: 1px solid #ddd; padding: 10px; text-align: right;'>TOTAL DEUDA VENCIDA:</td>";
  html += `<td style='border: 1px solid #ddd; padding: 10px; text-align: right;'>${totalFormateado}</td>`;
  html += `<td style='border: 1px solid #ddd; padding: 10px; text-align: center;'>${divisaUnica}</td>`;
  html += "<td style='border: 1px solid #ddd; padding: 10px;'></td>";
  html += "</tr>";

  html += "</table>";
  return html;
}

// ----------------------------------------------------------------------------
// 2. CONTROLADOR PRINCIPAL: Lógica de Negocio y Enrutamiento
// ----------------------------------------------------------------------------
function ejecutarMotorReclamaciones() {
  const ss = SpreadsheetApp.getActiveSpreadsheet();

  Logger.log("[INFO] Iniciando caché de plantillas y base de contactos...");

  const hojaTemplates = ss.getSheetByName("Templates");
  const datosTemplates = hojaTemplates.getDataRange().getValues();
  let diccPlantillas = {};

  for (let col = 1; col < datosTemplates[0].length; col++) {
    let numGrupo = datosTemplates[0][col];
    let idiomaStr = datosTemplates[1][col];
    if (numGrupo && idiomaStr) {
      let idiomaNorm = idiomaStr.toString().trim().toUpperCase().normalize("NFD").replace(/[\u0300-\u036f]/g, "");
      let key = `${numGrupo}_${idiomaNorm}`;
      diccPlantillas[key] = { asunto: datosTemplates[2][col], cuerpo: datosTemplates[3][col] };
    }
  }

  const hojaContactos = ss.getSheetByName("Lista contactos");
  const datosContactos = hojaContactos.getDataRange().getValues();
  let diccContactos = {};
  for (let i = 1; i < datosContactos.length; i++) {
    let nombreCliente = datosContactos[i][0];
    if (nombreCliente) {
      diccContactos[nombreCliente] = { mail1: datosContactos[i][1], mail2: datosContactos[i][2] || "" };
    }
  }

  Logger.log("[INFO] Leyendo log de facturas...");
  const hojaSeguimiento = ss.getSheetByName("SEGUIMIENTO");
  const rangoDatos = hojaSeguimiento.getDataRange();

  // DOBLE LECTURA (Cálculos vs Texto visual)
  const datos = rangoDatos.getValues();
  const textosExactos = rangoDatos.getDisplayValues();

  const cabeceras = datos[0].map(c => c.toString().trim());
  const idxFactura          = cabeceras.indexOf("FACTURA");
  const idxCliente          = cabeceras.indexOf("CLIENTE");
  const idxImporte          = cabeceras.indexOf("IMPORTE");
  const idxVencimiento      = cabeceras.indexOf("VENCIMIENTO");
  const idxDivisa           = cabeceras.indexOf("DIVISA");
  const idxGrupo            = cabeceras.indexOf("GRUPO");
  const idxStatus           = cabeceras.indexOf("STATUS");
  const idxAccion           = cabeceras.indexOf("ACCION");
  const idxIdioma           = cabeceras.indexOf("IDIOMA");
  const idxAccountManager   = cabeceras.indexOf("ACCOUNT MANAGER");
  const idxManager          = cabeceras.indexOf("MANAGER");
  const idxListaContactos   = cabeceras.findIndex(c => c && c.toString().toUpperCase().includes("LISTA CONTACTOS"));
  const idxAsunto           = cabeceras.indexOf("Asunto");
  const idxFechaRec         = cabeceras.findIndex(c => c && c.toString().includes("Fecha de r"));
  const idxBL               = cabeceras.indexOf("BL"); // ✅ NUEVO: Índice columna Blacklist

  let clientesAnalizados = {};

  // --------------------------------------------------------------------------
  // PRIMER BARRIDO: Extraer datos, bloquear Factoring y Blacklist
  // --------------------------------------------------------------------------
  for (let i = 1; i < datos.length; i++) {
    let fila = datos[i];
    let filaTextoVisual = textosExactos[i];
    if (!fila[idxFactura]) continue;

    let cliente = fila[idxCliente];
    let accionStr = (idxAccion > -1 && fila[idxAccion]) ? fila[idxAccion].toString().toLowerCase() : "";

    if (!clientesAnalizados[cliente]) {
      clientesAnalizados[cliente] = {
        facturasBruto: [],
        bloqueadoPorFactoring: false,
        bloqueadoPorBlacklist: false  // ✅ NUEVO: Flag de blacklist
      };
    }

    clientesAnalizados[cliente].facturasBruto.push({ datos: fila, textoExacto: filaTextoVisual, filaExcel: i + 1 });

    // ✅ NUEVO: Bloqueo por Blacklist (lee el resultado de la fórmula =IF(XLOOKUP(...)))
    let blStr = (idxBL > -1 && fila[idxBL]) ? fila[idxBL].toString().trim() : "";
    if (blStr === "Black List") {
      clientesAnalizados[cliente].bloqueadoPorBlacklist = true;
    }

    // Bloqueo por Factoring (ya existente)
    if (accionStr.includes("factoring")) {
      clientesAnalizados[cliente].bloqueadoPorFactoring = true;
    }
  }

  let lotesDeEnvio = {};

  // --------------------------------------------------------------------------
  // SEGUNDO BARRIDO: Máquina de estados (Filtro "Pendiente")
  // --------------------------------------------------------------------------
  for (let cliente in clientesAnalizados) {
    let analisis = clientesAnalizados[cliente];

    // Saltos silenciosos / con log según el motivo de bloqueo
    if (analisis.bloqueadoPorFactoring) continue;

    // ✅ NUEVO: Salto con log para clientes en Blacklist
    if (analisis.bloqueadoPorBlacklist) {
      Logger.log(`[BLACKLIST] Cliente bloqueado: ${cliente}. Omitiendo lote.`);
      continue;
    }

    analisis.facturasBruto.forEach(f => {
      let fila = f.datos;
      let textoFila = f.textoExacto;

      let grupo = fila[idxGrupo];

      let estadoObjetivo = "";
      if (grupo == 1)      estadoObjetivo = "R1";
      else if (grupo == 2) estadoObjetivo = "R2";
      else if (grupo == 3) estadoObjetivo = "AM";
      else if (grupo == 4) estadoObjetivo = "MANAGER";
      else                 estadoObjetivo = grupo;

      // CONDICIÓN DE DISPARO: Estrictamente "Pendiente" en columna ACCION
      let accionCelda = (idxAccion > -1 && fila[idxAccion]) ? fila[idxAccion].toString().toLowerCase().trim() : "";
      let requiereAccion = (accionCelda === "pendiente");

      if (requiereAccion) {
        let idiomaStr = (idxIdioma > -1 && fila[idxIdioma]) ? fila[idxIdioma] : "";
        let idiomaNorm = idiomaStr.toString().trim().toUpperCase().normalize("NFD").replace(/[\u0300-\u036f]/g, "");

        let llaveLote = cliente + "_G" + grupo;

        if (!lotesDeEnvio[llaveLote]) {
          lotesDeEnvio[llaveLote] = {
            nombreClienteOriginal: cliente,
            grupo: grupo,
            estadoObjetivo: estadoObjetivo,
            idiomaNorm: idiomaNorm,
            emailPrincipalColumna: (idxListaContactos > -1 && fila[idxListaContactos]) ? fila[idxListaContactos].toString().trim() : "",
            accountManager: (idxAccountManager > -1 && fila[idxAccountManager]) ? fila[idxAccountManager].toString().trim() : "",
            manager: (idxManager > -1 && fila[idxManager]) ? fila[idxManager].toString().trim() : "",
            facturas: [],
            filasAActualizar: []
          };
        }

        lotesDeEnvio[llaveLote].facturas.push({
          factura: fila[idxFactura],
          importe: fila[idxImporte],
          divisa: (idxDivisa > -1) ? fila[idxDivisa] : "",
          vencimiento: textoFila[idxVencimiento]
        });
        lotesDeEnvio[llaveLote].filasAActualizar.push(f.filaExcel);
      }
    });
  }

  // Firma genérica (sustituir logo, datos de contacto y aviso legal según la sociedad emisora)
  let firmaUsuarioHTML = `
    <br><br>
    <table cellpadding="0" cellspacing="0" border="0" width="600" style="max-width:600px;font-family:'arial','helvetica',sans-serif">
      <tbody><tr><td>
        <p style="margin:0 0 5px 0;font-size:14px;font-weight:bold;color:#000000">Cuentas por Cobrar</p>
        <p style="margin:0 0 12px 0;font-size:14px;color:#706f6f">Sociedad 1</p>
        <p style="margin:0;font-size:10px;color:#706f6f;line-height:14px">
          Este mensaje contiene información confidencial dirigida exclusivamente al destinatario.
          Queda prohibida su divulgación sin autorización previa de Sociedad 1.
        </p>
      </td></tr></tbody>
    </table>
  `;

  // --------------------------------------------------------------------------
  // FASE C: ENRUTAMIENTO, ENVÍO Y ACTUALIZACIÓN
  // --------------------------------------------------------------------------
  Logger.log("[INFO] Iniciando envío de paquetes...");
  let hoy = new Date().toLocaleDateString('es-ES');

  for (let llaveLote in lotesDeEnvio) {
    let dataLote = lotesDeEnvio[llaveLote];
    let nombreClienteReal = dataLote.nombreClienteOriginal;

    let keyPlantilla = `${dataLote.grupo}_${dataLote.idiomaNorm}`;
    let plantilla = diccPlantillas[keyPlantilla];

    if (!plantilla) {
      Logger.log(`[ALERTA] No se encontró plantilla para la Llave ${keyPlantilla}. Lote: ${llaveLote}`);
      continue;
    }

    let emailTo = dataLote.emailPrincipalColumna;
    if (!emailTo) {
      let infoContacto = diccContactos[nombreClienteReal];
      if (infoContacto && infoContacto.mail1) {
        emailTo = infoContacto.mail1;
      }
    }

    if (!emailTo) {
      Logger.log(`[FIREWALL DROP] No hay correo para: ${nombreClienteReal}. Omitiendo envío del Lote ${llaveLote}.`);
      continue;
    }

    let emailCC = "";
    if (dataLote.grupo == 3 && dataLote.accountManager) {
      emailCC = dataLote.accountManager;
    } else if (dataLote.grupo == 4) {
      let listadoCopias = [];
      if (dataLote.accountManager) listadoCopias.push(dataLote.accountManager);
      if (dataLote.manager) listadoCopias.push(dataLote.manager);
      emailCC = listadoCopias.join(",");
    }

    let asuntoFinal = plantilla.asunto.replace(/\(Nombre empresa\)|\(Company name\)/gi, nombreClienteReal);
    let tablaDinamica = generarTablaHTML(dataLote.facturas);

    let cuerpoFinal = plantilla.cuerpo
                        .replace(/\(Nombre empresa\)|\(Company name\)/gi, nombreClienteReal)
                        .replace(/\n/g, "<br>")
                        .replace(/\(TABLA_AQU[IÍ]\)|\(TABLE_HERE\)/gi, tablaDinamica)
                        + firmaUsuarioHTML;

    try {
      GmailApp.sendEmail(emailTo, asuntoFinal, "", { cc: emailCC, htmlBody: cuerpoFinal });

      dataLote.filasAActualizar.forEach(numFila => {
        hojaSeguimiento.getRange(numFila, idxStatus + 1).setValue(dataLote.estadoObjetivo);
        if (idxFechaRec > -1) hojaSeguimiento.getRange(numFila, idxFechaRec + 1).setValue(hoy);
        if (idxAsunto > -1)   hojaSeguimiento.getRange(numFila, idxAsunto + 1).setValue(asuntoFinal);
      });

    } catch (e) {
      Logger.log(`[CRITICAL ERROR] Fallo al enviar lote a ${nombreClienteReal}: ${e.toString()}`);
    }
  }

  Logger.log("[INFO] Proceso de automatización finalizado correctamente.");
}