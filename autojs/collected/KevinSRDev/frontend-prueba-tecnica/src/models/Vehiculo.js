/**
 * Vehiculo — clase BASE del modelo de dominio (frontend).
 *
 * ▸ ABSTRACCIÓN: representa el concepto genérico "vehículo" (marca, modelo,
 *   año, precio base e impuesto anual) tal como lo devuelve la API, sin
 *   importar si el objeto concreto es un Auto o una Motocicleta.
 *
 * ▸ ENCAPSULAMIENTO: los atributos son "privados por convención" (prefijo _)
 *   y solo se accede a ellos por getters/setters, que VALIDAN antes de
 *   aceptar un valor (precio base > 0, marca/modelo no vacíos, año válido).
 *   El estado interno nunca puede quedar inconsistente desde afuera.
 *
 * ▸ HERENCIA: Auto y Motocicleta extienden esta clase y añaden sus
 *   atributos específicos.
 *
 * NOTA sobre el impuesto: el impuesto anual NO se recalcula aquí. Llega ya
 * calculado por el servidor (campo `impuestoAnual`, 2 decimales); este
 * objeto del frontend solo lo conserva y lo muestra. El backend es la única
 * fuente de verdad del cálculo (polimorfismo: Auto 5%+2% / Moto 3% o 6%).
 */
export default class Vehiculo {
  /**
   * @param {object} datos  Datos camelCase tal cual vienen de la API:
   *                        { id, marca, modelo, anio, precioBase, impuestoAnual }
   */
  constructor({
    id = null,
    marca = '',
    modelo = '',
    anio = 1900,
    precioBase = 0,
    impuestoAnual = 0,
  } = {}) {
    this._id = id;
    this._marca = '';
    this._modelo = '';
    this._anio = anio;
    this._precioBase = 0;
    this._impuestoAnual = 0;
    // Los setters validan; si los datos vienen de la API son válidos.
    this.marca = marca;
    this.modelo = modelo;
    this.anio = anio;
    this.precioBase = precioBase;
    this.impuestoAnual = impuestoAnual;
  }

  get id() {
    return this._id;
  }

  set id(valor) {
    this._id = valor;
  }

  get marca() {
    return this._marca;
  }

  set marca(valor) {
    if (valor === null || valor === undefined || String(valor).trim() === '') {
      throw new Error('La marca no puede estar vacía');
    }
    this._marca = String(valor);
  }

  get modelo() {
    return this._modelo;
  }

  set modelo(valor) {
    if (valor === null || valor === undefined || String(valor).trim() === '') {
      throw new Error('El modelo no puede estar vacío');
    }
    this._modelo = String(valor);
  }

  get anio() {
    return this._anio;
  }

  set anio(valor) {
    const anio = Number(valor);
    if (Number.isNaN(anio) || anio < 1950 || anio > 2030) {
      throw new Error('El año debe estar entre 1950 y 2030');
    }
    this._anio = anio;
  }

  get precioBase() {
    return this._precioBase;
  }

  set precioBase(valor) {
    const precio = Number(valor);
    if (Number.isNaN(precio) || precio <= 0) {
      throw new Error('El precio base debe ser mayor que 0');
    }
    this._precioBase = precio;
  }

  get impuestoAnual() {
    return this._impuestoAnual;
  }

  set impuestoAnual(valor) {
    this._impuestoAnual = Number(valor);
  }
}
