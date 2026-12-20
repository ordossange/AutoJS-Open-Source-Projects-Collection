function actualizarSeguimientoDiario() {
    const ss = SpreadsheetApp.getActiveSpreadsheet();
    const hojaOrigen = ss.getSheetByName("Reclamacion Automatica");
    const hojaDestino = ss.getSheetByName("SEGUIMIENTO");
    
    const ultimaFilaOrigen = hojaOrigen.getLastRow();
    if (ultimaFilaOrigen < 2) return; 
    const datosOrigen = hojaOrigen.getRange(2, 1, ultimaFilaOrigen - 1, hojaOrigen.getLastColumn()).getValues();
    
    let datosDestino = [];
    const ultimaFilaDestinoPrevia = hojaDestino.getLastRow();
    
    if (ultimaFilaDestinoPrevia > 1) {
      datosDestino = hojaDestino.getRange(2, 1, ultimaFilaDestinoPrevia - 1, hojaDestino.getLastColumn()).getValues();
    }
  
    // Set de llaves únicas (D|E|G)
    const llavesExistentes = new Set(datosDestino.map(fila => {
      return `${String(fila[4]).trim()}|${String(fila[7]).trim()}|${String(fila[6]).trim()}`;
    }));
  
    const nuevosDatos = [];
  
    datosOrigen.forEach(fila => {
      const colD = String(fila[3]).trim(); // Origen D
      const colE = fila[4];               // Origen E (Fecha)
      const colG = fila[6];               // Origen G (Número)
      
      if (!colD && !colE && !colG) return;
  
      const llaveUnica = `${colD}|${String(colE).trim()}|${String(colG).trim()}`;
  
      if (!llavesExistentes.has(llaveUnica)) {
        let nuevaFila = new Array(8).fill(""); 
        nuevaFila[4] = colD; // Destino E
        nuevaFila[7] = colE; // Destino H (Fecha)
        nuevaFila[6] = colG; // Destino G (Número)
        
        nuevosDatos.push(nuevaFila);
        llavesExistentes.add(llaveUnica); 
      }
    });
  
    if (nuevosDatos.length > 0) {
      const filaDondeEmpiezanNuevos = ultimaFilaDestinoPrevia + 1;
      const cantidadNuevos = nuevosDatos.length;
      
      // Pegar los datos
      hojaDestino.getRange(filaDondeEmpiezanNuevos, 1, cantidadNuevos, 8).setValues(nuevosDatos);
      
      // --- FORMATO DE FECHA EN COLUMNA H (Columna 8) ---
      hojaDestino.getRange(filaDondeEmpiezanNuevos, 8, cantidadNuevos, 1).setNumberFormat("dd/mm/yyyy");
  
      // --- FORMATO DE NÚMERO EN COLUMNA G (Columna 7) ---
      // #.##0,00 -> Punto para miles, coma para decimales (2 decimales)
      hojaDestino.getRange(filaDondeEmpiezanNuevos, 7, cantidadNuevos, 1).setNumberFormat("#,##0.00");
      /* Nota: En Apps Script, el separador en el CÓDIGO siempre se define con punto para decimales 
         y coma para miles ("#,##0.00"), pero Google Sheets lo traducirá automáticamente 
         según la configuración regional de tu hoja (España, México, etc.) a "1.234,56".
      */
  
      // --- CHECK DE SEGURIDAD PARA COLUMNA E ---
      const ultimaFilaFinal = hojaDestino.getLastRow();
      const valoresColE = hojaDestino.getRange(1, 5, ultimaFilaFinal, 1).getValues();
      
      let valoresOriginalesE = new Set();
      for (let i = 0; i < ultimaFilaDestinoPrevia; i++) {
        let val = String(valoresColE[i][0]).trim();
        if (val !== "") valoresOriginalesE.add(val);
      }
  
      let filasBorradas = 0;
      for (let j = ultimaFilaFinal; j >= filaDondeEmpiezanNuevos; j--) {
        let valorNuevoE = String(valoresColE[j-1][0]).trim();
        if (valoresOriginalesE.has(valorNuevoE)) {
          hojaDestino.deleteRow(j);
          filasBorradas++;
        }
      }
  
      Logger.log(`Añadidos: ${cantidadNuevos}. Formatos aplicados. Borrados en E: ${filasBorradas}`);
    }
  }