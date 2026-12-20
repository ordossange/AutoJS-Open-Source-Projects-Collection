function actualizarLista() {
  var hojaOrigen = SpreadsheetApp.getActiveSpreadsheet().getSheetByName("Pivot Overdue"); // Cambia por la hoja con la tabla dinámica
  var hojaDestino = SpreadsheetApp.getActiveSpreadsheet().getSheetByName("Overdue by debtor"); // Cambia por la hoja de la lista

  var rangoTablaDinamica = hojaOrigen.getRange("A3:A"); // Ajusta al rango donde está la tabla dinámica
  var datosTabla = rangoTablaDinamica.getValues().filter(String); // Obtiene solo valores no vacíos

  var ultimaFila = hojaDestino.getLastRow();
  var datosActuales = hojaDestino.getRange("D4:D" + ultimaFila).getValues().flat(); // Obtiene los valores actuales

  var nuevosDatos = datosTabla.filter(row => !datosActuales.includes(row[0])); // Filtra los datos nuevos
  var datosEliminados = datosActuales.filter(row => !datosTabla.flat().includes(row)); // Filtra los datos que ya no existen

  // Agregar nuevos datos al final de la lista en la columna D
  if (nuevosDatos.length > 0) {
    hojaDestino.getRange(ultimaFila + 1, 4, nuevosDatos.length, 1).setValues(nuevosDatos); // 4 = Columna D
  }

  // Eliminar datos que ya no están en la tabla dinámica
  if (datosEliminados.length > 0) {
    for (var i = ultimaFila; i >= 1; i--) {
      var valorCelda = hojaDestino.getRange(i, 4).getValue(); // 4 = Columna D
      if (datosEliminados.includes(valorCelda)) {
        hojaDestino.deleteRow(i); // Borra la fila si el dato ya no está en la tabla dinámica
      }
    }
  }
}