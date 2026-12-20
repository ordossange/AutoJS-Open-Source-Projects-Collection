import { useEffect, useState } from 'react';

import { crearVehiculo } from '../models/modelos.js';

/**
 * Traducción valor-API -> etiqueta-UI (valores ASCII sin tilde según el
 * contrato de datos; la UI muestra etiquetas con tilde).
 */
const CONVERSION_COMBUSTIBLE = [
  { valor: 'GASOLINA', etiqueta: 'Gasolina' },
  { valor: 'DIESEL', etiqueta: 'Diésel' },
  { valor: 'ELECTRICO', etiqueta: 'Eléctrico' },
];

const CONVERSION_FRENO = [
  { valor: 'DISCO', etiqueta: 'Disco' },
  { valor: 'TAMBOR', etiqueta: 'Tambor' },
  { valor: 'ABS', etiqueta: 'ABS' },
];

/**
 * VehiculoForm — FORMULARIO DINÁMICO (requisito del ejercicio).
 *
 * Al seleccionar el "Tipo de Vehículo" (Auto / Moto), el formulario cambia:
 * muestra numeroPuertas + tipoCombustible o cilindrada + tipoFreno
 * (montaje/desmontaje condicional de secciones).
 *
 * En edición queda deshabilitado el selector de tipo: el backend no permite
 * cambiar el tipo de un vehículo (regla de negocio de la fase 02).
 *
 * El submit valida los datos creando la instancia del dominio (los setters
 * del modelo lanzan Error si algo es inválido) y entrega a alGuardar un
 * objeto de datos SIN id ni impuestoAnual (el servidor los gestiona).
 */
export default function VehiculoForm({ vehiculoEditando = null, alGuardar, alCancelar }) {
  const esEdicion = vehiculoEditando !== null;

  // Estado controlado del formulario (un valor por campo).
  const [tipoVehiculo, setTipoVehiculo] = useState('Auto');
  const [marca, setMarca] = useState('');
  const [modelo, setModelo] = useState('');
  const [anio, setAnio] = useState('');
  const [precioBase, setPrecioBase] = useState('');
  const [numeroPuertas, setNumeroPuertas] = useState('');
  const [tipoCombustible, setTipoCombustible] = useState('GASOLINA');
  const [cilindrada, setCilindrada] = useState('');
  const [tipoFreno, setTipoFreno] = useState('DISCO');
  const [errorLocal, setErrorLocal] = useState('');

  // Al entrar en edición (o cambiar el vehículo a editar), precargamos todos
  // los campos desde la instancia del modelo y activamos el tipo correcto.
  useEffect(() => {
    if (vehiculoEditando === null) {
      return; // el formulario de alta se limpia con la clave (key) que maneja App
    }
    setTipoVehiculo(vehiculoEditando.tipoVehiculo); // ejecuta el cambio de tipo
    setMarca(vehiculoEditando.marca);
    setModelo(vehiculoEditando.modelo);
    setAnio(String(vehiculoEditando.anio));
    setPrecioBase(String(vehiculoEditando.precioBase));
    if (vehiculoEditando.tipoVehiculo === 'Auto') {
      setNumeroPuertas(String(vehiculoEditando.numeroPuertas));
      setTipoCombustible(vehiculoEditando.tipoCombustible);
    } else {
      setCilindrada(String(vehiculoEditando.cilindrada));
      setTipoFreno(vehiculoEditando.tipoFreno);
    }
    setErrorLocal('');
  }, [vehiculoEditando]);

  /** Construye el payload (solo datos de dominio, sin id ni impuesto). */
  function construirDatos() {
    const datos = {
      tipoVehiculo,
      marca: marca.trim(),
      modelo: modelo.trim(),
      anio: Number(anio),
      precioBase: Number(precioBase),
    };
    if (tipoVehiculo === 'Auto') {
      datos.numeroPuertas = Number(numeroPuertas);
      datos.tipoCombustible = tipoCombustible;
    } else {
      datos.cilindrada = Number(cilindrada);
      datos.tipoFreno = tipoFreno;
    }
    return datos;
  }

  function manejarEnvio(evento) {
    evento.preventDefault();
    try {
      const datos = construirDatos();
      // Validación de dominio: la fábrica crea la instancia y los setters
      // validan; si algo falla, lanza un Error y lo mostramos localmente.
      crearVehiculo(datos);
      alGuardar(datos);
    } catch (error) {
      setErrorLocal(error.message);
    }
  }

  return (
    <form className="formulario-vehiculo" onSubmit={manejarEnvio}>
      <h2>{esEdicion ? 'Editar vehículo' : 'Nuevo vehículo'}</h2>

      {errorLocal && <p className="mensaje-error">{errorLocal}</p>}

      <div className="fila-formulario">
        <label htmlFor="tipoVehiculo">Tipo de Vehículo</label>
        <select
          id="tipoVehiculo"
          value={tipoVehiculo}
          disabled={esEdicion}
          onChange={(evento) => setTipoVehiculo(evento.target.value)}
          title={esEdicion ? 'El tipo no se puede cambiar al editar' : ''}
        >
          <option value="Auto">Auto</option>
          <option value="Moto">Moto</option>
        </select>
      </div>

      <div className="fila-formulario">
        <label htmlFor="marca">Marca</label>
        <input
          id="marca"
          type="text"
          value={marca}
          onChange={(evento) => setMarca(evento.target.value)}
          required
        />
      </div>

      <div className="fila-formulario">
        <label htmlFor="modelo">Modelo</label>
        <input
          id="modelo"
          type="text"
          value={modelo}
          onChange={(evento) => setModelo(evento.target.value)}
          required
        />
      </div>

      <div className="fila-formulario">
        <label htmlFor="anio">Año</label>
        <input
          id="anio"
          type="number"
          min="1950"
          max="2030"
          value={anio}
          onChange={(evento) => setAnio(evento.target.value)}
          required
        />
      </div>

      <div className="fila-formulario">
        <label htmlFor="precioBase">Precio Base</label>
        <input
          id="precioBase"
          type="number"
          min="0.01"
          step="0.01"
          value={precioBase}
          onChange={(evento) => setPrecioBase(evento.target.value)}
          required
        />
      </div>

      {tipoVehiculo === 'Auto' && (
        <>
          <div className="fila-formulario">
            <label htmlFor="numeroPuertas">Número de Puertas</label>
            <input
              id="numeroPuertas"
              type="number"
              min="1"
              max="6"
              value={numeroPuertas}
              onChange={(evento) => setNumeroPuertas(evento.target.value)}
              required
            />
          </div>
          <div className="fila-formulario">
            <label htmlFor="tipoCombustible">Tipo de Combustible</label>
            <select
              id="tipoCombustible"
              value={tipoCombustible}
              onChange={(evento) => setTipoCombustible(evento.target.value)}
            >
              {CONVERSION_COMBUSTIBLE.map((opcion) => (
                <option key={opcion.valor} value={opcion.valor}>
                  {opcion.etiqueta}
                </option>
              ))}
            </select>
          </div>
        </>
      )}

      {tipoVehiculo === 'Moto' && (
        <>
          <div className="fila-formulario">
            <label htmlFor="cilindrada">Cilindrada (cc)</label>
            <input
              id="cilindrada"
              type="number"
              min="1"
              value={cilindrada}
              onChange={(evento) => setCilindrada(evento.target.value)}
              required
            />
          </div>
          <div className="fila-formulario">
            <label htmlFor="tipoFreno">Tipo de Freno</label>
            <select
              id="tipoFreno"
              value={tipoFreno}
              onChange={(evento) => setTipoFreno(evento.target.value)}
            >
              {CONVERSION_FRENO.map((opcion) => (
                <option key={opcion.valor} value={opcion.valor}>
                  {opcion.etiqueta}
                </option>
              ))}
            </select>
          </div>
        </>
      )}

      <div className="fila-formulario acciones">
        <button type="submit" className="boton boton-primario">
          {esEdicion ? 'Actualizar' : 'Guardar'}
        </button>
        {esEdicion && (
          <button type="button" className="boton boton-secundario" onClick={alCancelar}>
            Cancelar
          </button>
        )}
      </div>
    </form>
  );
}
