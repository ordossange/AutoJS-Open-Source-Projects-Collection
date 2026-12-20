function eliminarFilasConCeroOMenor() {
    var hoja = SpreadsheetApp.getActiveSpreadsheet().getSheetByName("Overdue by debtor"); // Reemplaza con el nombre de tu hoja
    var columna = 11; // K es la columna número 11
    var filaInicio = 4; // Empezamos desde la fila 4 (D4)
  
    var ultimaFila = hoja.getLastRow(); // Encuentra la última fila con datos
    var datos = hoja.getRange(filaInicio, columna, ultimaFila - filaInicio + 1).getValues(); // Obtiene los valores de la columna K desde la fila 4
  
    for (var i = ultimaFila; i >= filaInicio; i--) { // Recorre desde la última fila hacia arriba
      if (datos[i - filaInicio][0] <= 0) { // Si el valor en K es 0 o menor
        hoja.deleteRow(i); // Elimina la fila
      }
    }
  }
  