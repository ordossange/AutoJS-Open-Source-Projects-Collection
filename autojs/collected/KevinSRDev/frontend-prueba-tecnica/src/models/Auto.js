import Vehiculo from './Vehiculo.js';

/**
 * Auto — subclase concreta (HERENCIA del modelo POO del frontend).
 *
 * "Auto es un Vehiculo": hereda los datos comunes y añade los atributos
 * específicos de un automóvil (número de puertas y tipo de combustible),
 * también encapsulados (prefijo _) y validados en los setters.
 */
export default class Auto extends Vehiculo {
  /**
   * @param {object} datos  { id, marca, modelo, anio, precioBase, impuestoAnual,
   *                         numeroPuertas, tipoCombustible } (camelCase).
   */
  constructor(datos) {
    super(datos); // la clase base inicializa los atributos comunes
    this._numeroPuertas = 0;
    this._tipoCombustible = null;
    if (datos) {
      this.numeroPuertas = datos.numeroPuertas;
      this.tipoCombustible = datos.tipoCombustible;
    }
  }

  /**
   * Discriminador POLIMÓRFICO: cada subclase responde con su propio tipo.
   * Coincide con el valor que viaja en el JSON de la API ("Auto"/"Moto").
   */
  get tipoVehiculo() {
    return 'Auto';
  }

  get numeroPuertas() {
    return this._numeroPuertas;
  }

  set numeroPuertas(valor) {
    const puertas = Number(valor);
    if (Number.isNaN(puertas) || puertas < 1 || puertas > 6) {
      throw new Error('El número de puertas debe estar entre 1 y 6');
    }
    this._numeroPuertas = puertas;
  }

  get tipoCombustible() {
    return this._tipoCombustible;
  }

  set tipoCombustible(valor) {
    if (!['GASOLINA', 'DIESEL', 'ELECTRICO'].includes(valor)) {
      throw new Error('El tipo de combustible no es válido');
    }
    this._tipoCombustible = valor;
  }
}
