import Vehiculo from './Vehiculo.js';

/**
 * Motocicleta — subclase concreta (HERENCIA del modelo POO del frontend).
 *
 * "Motocicleta es un Vehiculo": hereda los datos comunes y añade los
 * atributos específicos (cilindrada y tipo de freno), encapsulados y
 * validados en los setters.
 */
export default class Motocicleta extends Vehiculo {
  /**
   * @param {object} datos  { id, marca, modelo, anio, precioBase, impuestoAnual,
   *                         cilindrada, tipoFreno } (camelCase).
   */
  constructor(datos) {
    super(datos); // la clase base inicializa los atributos comunes
    this._cilindrada = 0;
    this._tipoFreno = null;
    if (datos) {
      this.cilindrada = datos.cilindrada;
      this.tipoFreno = datos.tipoFreno;
    }
  }

  /** Discriminador polimórfico: "Moto" en el JSON de la API. */
  get tipoVehiculo() {
    return 'Moto';
  }

  get cilindrada() {
    return this._cilindrada;
  }

  set cilindrada(valor) {
    const cc = Number(valor);
    if (Number.isNaN(cc) || cc <= 0) {
      throw new Error('La cilindrada debe ser mayor que 0');
    }
    this._cilindrada = cc;
  }

  get tipoFreno() {
    return this._tipoFreno;
  }

  set tipoFreno(valor) {
    if (!['DISCO', 'TAMBOR', 'ABS'].includes(valor)) {
      throw new Error('El tipo de freno no es válido');
    }
    this._tipoFreno = valor;
  }
}
