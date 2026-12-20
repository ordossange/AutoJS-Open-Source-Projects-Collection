import { useCallback, useEffect, useState } from 'react';

import VehiculoForm from './components/VehiculoForm.jsx';
import VehiculoTabla from './components/VehiculoTabla.jsx';
import { crearVehiculo } from './models/modelos.js';

// Única constante de URL de la API (backend de la fase 02, puerto 8080).
const API_URL = 'http://localhost:8080/api/vehiculos';

/**
 * App — composición de la vista (sin capas formales, según el ejercicio).
 *
 * El estado de la aplicación vive aquí:
 *  - vehiculos: ARRAY DE INSTANCIAS del modelo (Auto/Motocicleta)> se crean
 *    con la fábrica crearVehiculo a partir del JSON de la API.
 *  - vehiculoEditando: null (alta) o la instancia que se edita;
 *  - cargando / mensajeError: estados de la interfaz;
 *  - claveFormulario: remonta el formulario para limpiarlo.
 *
 * Todo el CRUD usa fetch directo contra la API (GET/POST/PUT/DELETE) y,
 * tras cada mutación, recarga la lista (lee siempre el estado real en BD).
 */
export default function App() {
  const [vehiculos, setVehiculos] = useState([]);
  const [vehiculoEditando, setVehiculoEditando] = useState(null);
  const [cargando, setCargando] = useState(true);
  const [mensajeError, setMensajeError] = useState('');
  const [claveFormulario, setClaveFormulario] = useState(0);

  const cargarVehiculos = useCallback(async () => {
    setCargando(true);
    setMensajeError('');
    try {
      const respuesta = await fetch(API_URL);
      if (!respuesta.ok) {
        throw new Error(`HTTP ${respuesta.status}`);
      }
      const datos = await respuesta.json();
      // Polimorfismo: cada elemento JSON se convierte en su clase concreta.
      setVehiculos(datos.map(crearVehiculo));
    } catch (error) {
      setMensajeError(`No se pudo cargar la lista de vehículos: ${error.message}`);
      console.error(error);
    } finally {
      setCargando(false);
    }
  }, []);

  // Carga inicial al montar el componente.
  useEffect(() => {
    cargarVehiculos();
  }, [cargarVehiculos]);

  /** Limpia el formulario y vuelve a leer la lista tras una mutación. */
  async function recargarDespuesDeMutacion() {
    setVehiculoEditando(null);
    setClaveFormulario((clave) => clave + 1);
    await cargarVehiculos();
  }

  /** Alta (POST) o edición (PUT) según haya o no vehículo en edición. */
  async function manejarGuardar(datos) {
    try {
      const esEdicion = vehiculoEditando !== null;
      const respuesta = await fetch(esEdicion ? `${API_URL}/${vehiculoEditando.id}` : API_URL, {
        method: esEdicion ? 'PUT' : 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(datos),
      });
      if (!respuesta.ok) {
        // La API responde { "error": "mensaje" } (400/404); se lo mostramos al usuario.
        const cuerpo = await respuesta.json().catch(() => null);
        throw new Error(cuerpo?.error ?? `HTTP ${respuesta.status}`);
      }
      await recargarDespuesDeMutacion();
    } catch (error) {
      setMensajeError(`No se pudo guardar el vehículo: ${error.message}`);
      console.error(error);
    }
  }

  function manejarEditar(vehiculo) {
    setVehiculoEditando(vehiculo); // precarga el formulario en modo edición
    setClaveFormulario((clave) => clave + 1);
    setMensajeError('');
  }

  function manejarCancelar() {
    setVehiculoEditando(null);
    setClaveFormulario((clave) => clave + 1);
  }

  async function manejarEliminar(vehiculo) {
    try {
      const respuesta = await fetch(`${API_URL}/${vehiculo.id}`, { method: 'DELETE' });
      if (!respuesta.ok) {
        const cuerpo = await respuesta.json().catch(() => null);
        throw new Error(cuerpo?.error ?? `HTTP ${respuesta.status}`);
      }
      await recargarDespuesDeMutacion();
    } catch (error) {
      setMensajeError(`No se pudo eliminar el vehículo: ${error.message}`);
      console.error(error);
    }
  }

  return (
    <div className="contenedor">
      <header className="encabezado">
        <h1>Sistema de Gestión de Vehículos</h1>
        <p>Administración del inventario de autos y motocicletas</p>
      </header>

      {cargando && <p className="estado-carga">Cargando vehículos...</p>}
      {mensajeError && <p className="mensaje-error mensaje-error-principal">{mensajeError}</p>}

      <VehiculoForm
        key={claveFormulario}
        vehiculoEditando={vehiculoEditando}
        alGuardar={manejarGuardar}
        alCancelar={manejarCancelar}
      />

      <h2 className="titulo-lista">Vehículos registrados ({vehiculos.length})</h2>
      <VehiculoTabla vehiculos={vehiculos} onEditar={manejarEditar} onEliminar={manejarEliminar} />
    </div>
  );
}
