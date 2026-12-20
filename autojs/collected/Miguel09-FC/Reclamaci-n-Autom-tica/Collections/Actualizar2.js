function procesarDatos() {
    var ss = SpreadsheetApp.getActiveSpreadsheet();
    var hojaDestino = ss.getSheetByName("Overdue by debtor");
  
    // 🆕 Borrar datos en la celda L4
    hojaDestino.getRange("L4").clearContent();
    
    // Eliminar el filtro en la fila 3 si existe (MOVIDO AL INICIO)
    var filtroExistente = hojaDestino.getFilter();
    if (filtroExistente && filtroExistente.getRange().getRow() === 3) {
      filtroExistente.remove();
    }
  
    // 🔹 Antes de empezar: poner "Actualizando..." en A1
    hojaDestino.getRange("A1").setValue("Actualizando...");
  
    // 1️⃣ ACTUALIZAR LISTA DESDE TABLA DINÁMICA
    var hojaOrigen = ss.getSheetByName("Pivot Overdue AUTO");
    var rangoTablaDinamica = hojaOrigen.getRange("A2:A");
    var datosTabla = rangoTablaDinamica.getValues().filter(String);
  
    var ultimaFila = hojaDestino.getLastRow();
    var datosActuales = hojaDestino.getRange("D4:D" + ultimaFila).getValues().flat();
  
    var nuevosDatos = datosTabla.filter(row => !datosActuales.includes(row[0]));
    var datosEliminados = datosActuales.filter(row => !datosTabla.flat().includes(row));
  
    // Agregar nuevos datos
    if (nuevosDatos.length > 0) {
      hojaDestino.getRange(ultimaFila + 1, 4, nuevosDatos.length, 1).setValues(nuevosDatos);
    }
  
    // Eliminar datos que ya no están en la tabla dinámica
    if (datosEliminados.length > 0) {
      for (var i = ultimaFila; i >= 1; i--) {
        var valorCelda = hojaDestino.getRange(i, 4).getValue();
        if (datosEliminados.includes(valorCelda)) {
          hojaDestino.deleteRow(i);
        }
      }
    }
  
    // 2️⃣ COPIAR FÓRMULAS Y APLICAR FILTRO Y ORDENAMIENTO
    var ultimaFilaD = hojaDestino.getLastRow(); // Obtener la última fila después de actualizar los datos
    if (ultimaFilaD > 3) { // Asegurarse de que haya datos
      var rangoOrigen = hojaDestino.getRange("E4:AD4");
      var rangoDestino = hojaDestino.getRange(5, 5, ultimaFilaD - 4, 26);
      rangoOrigen.copyTo(rangoDestino, SpreadsheetApp.CopyPasteType.PASTE_FORMULA, false);
  
      // Aplicar filtro y ordenamiento
      var rangoFiltro = hojaDestino.getRange("A3:BF" + ultimaFilaD);
      var filtroExistente = hojaDestino.getFilter();
      if (filtroExistente && filtroExistente.getRange().getSheet() === hojaDestino && filtroExistente.getRange().getRow() === 3 && filtroExistente.getRange().getColumn() === 1 && filtroExistente.getRange().getLastColumn() === 43) {
        // El filtro ya existe en el rango correcto
        filtroExistente.sort(11, false);
      } else {
        // No existe o está en un rango diferente, creamos uno nuevo
        if (filtroExistente) {
          filtroExistente.remove(); // Removemos el filtro existente si lo hay.
        }
        var filtroNuevo = rangoFiltro.createFilter();
        filtroNuevo.sort(11, false);
      }
    }
  
    // 3️⃣ ELIMINAR FILAS DONDE K ≤ 0
    var columna = 11; // K es la columna número 11
    var filaInicio = 4;
    var datos = hojaDestino.getRange(filaInicio, columna, ultimaFilaD - filaInicio + 1).getValues();
  
    for (var k = ultimaFilaD; k >= filaInicio; k--) {
      if (datos[k - filaInicio][0] <= 0) {
        hojaDestino.deleteRow(k);
      }
    }
  
    // 🔹 Al finalizar: poner la fecha actual en A1
    var fechaHoy = Utilities.formatDate(new Date(), Session.getScriptTimeZone(), "dd/MM/yyyy");
    hojaDestino.getRange("A1").setValue(fechaHoy);
  }