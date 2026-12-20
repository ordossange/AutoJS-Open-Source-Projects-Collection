import Auto from './Auto.js';
import Motocicleta from './Motocicleta.js';

/**
 * FÁBRICA (polimorfismo de creación): devuelve la instancia de la subclase
 * concreta según el discriminador `tipoVehiculo` que trae la API.
 *
 * Es el ÚNICO punto del frontend que sabe traducir "cadena JSON -> clase":
 * "Auto" -> new Auto(datos) y "Moto" -> new Motocicleta(datos).
 * Así el resto de la aplicación trabaja con POLIMORFISMO: recibe siempre
 * objetos `Vehiculo` (base) y llama a los mismos getters sin saber el tipo.
 *
 * Si la API devolviera un tipo nuevo e inesperado, falla ruidosamente: es
 * un error de contrato que debe verse, no ocultarse.
 *
 * @param {object} datos  Objeto CamelCase proveniente de GET /api/vehiculos.
 * @returns {Vehiculo}  Instancia de Auto o de Motocicleta.
 */
export function crearVehiculo(datos) {
  switch (datos.tipoVehiculo) {
    case 'Auto':
      return new Auto(datos);
    case 'Moto':
      return new Motocicleta(datos);
    default:
      throw new Error(`Tipo de vehículo desconocido: ${datos.tipoVehiculo}`);
  }
}
