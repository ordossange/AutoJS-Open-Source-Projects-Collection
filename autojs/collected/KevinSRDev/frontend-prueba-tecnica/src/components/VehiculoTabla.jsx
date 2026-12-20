/**
 * formatearMoneda — ÚNICO helper de formato monetario de la aplicación.
 *
 * Formato DETERMINISTA (para que la fase 04 pueda asertar el mismo string):
 * produce "1234.50" -> sin separadores de miles, sin símbolo de moneda,
 * siempre con 2 decimales. NO se usa toLocaleString para evitar que el
 * resultado dependa del locale del navegador.
 *
 * @param {number|string} valor
 * @returns {string}  Ejemplo: 1234.5 -> "1234.50"
 */
function formatearMoneda(valor) {
  return Number(valor).toFixed(2);
}

/**
 * VehiculoTabla — listado general unificado de vehículos.
 *
 * Recibe INSTANCIAS del modelo (Auto/Motocicleta creadas con la fábrica) y
 * usa sus getters polimórficos (tipoVehiculo, marca, modelo, anio,
 * precioBase, impuestoAnual) sin saber de qué subtipo es cada fila: así se
 * aplica POLIMORFISMO también en la presentación.
 *
 * La columna "Impuesto Anual" muestra el valor ya calculado por el servidor
 * (getter impuestoAnual de la instancia = campo impuestoAnual del JSON).
 */
export default function VehiculoTabla({ vehiculos, onEditar, onEliminar }) {
  if (vehiculos.length === 0) {
    return <p className="estado-vacio">No hay vehículos registrados.</p>;
  }

  // Confirmación simple previa al borrado (sin librerías de UI).
  function confirmarEliminar(vehiculo) {
    const confirmado = window.confirm(
      `¿Seguro que deseas eliminar el vehículo ${vehiculo.tipoVehiculo} ` +
        `${vehiculo.marca} ${vehiculo.modelo}?`,
    );
    if (confirmado) {
      onEliminar(vehiculo);
    }
  }

  return (
    <table className="tabla-vehiculos">
      <thead>
        <tr>
          <th>ID</th>
          <th>Tipo</th>
          <th>Marca</th>
          <th>Modelo</th>
          <th>Año</th>
          <th>Precio Base</th>
          <th>Impuesto Anual</th>
          <th>Acciones</th>
        </tr>
      </thead>
      <tbody>
        {vehiculos.map((vehiculo) => (
          <tr key={vehiculo.id}>
            <td>{vehiculo.id}</td>
            <td>{vehiculo.tipoVehiculo}</td>
            <td>{vehiculo.marca}</td>
            <td>{vehiculo.modelo}</td>
            <td>{vehiculo.anio}</td>
            <td className="celda-numero">{formatearMoneda(vehiculo.precioBase)}</td>
            <td className="celda-numero">{formatearMoneda(vehiculo.impuestoAnual)}</td>
            <td>
              <button
                type="button"
                className="boton boton-editar"
                onClick={() => onEditar(vehiculo)}
              >
                Editar
              </button>
              <button
                type="button"
                className="boton boton-eliminar"
                onClick={() => confirmarEliminar(vehiculo)}
              >
                Eliminar
              </button>
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}
