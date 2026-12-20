import { describe, expect, it } from 'vitest';

import Auto from './Auto.js';
import Motocicleta from './Motocicleta.js';
import Vehiculo from './Vehiculo.js';
import { crearVehiculo } from './modelos.js';

const baseAuto = {
  id: 1,
  marca: 'Toyota',
  modelo: 'Corolla',
  anio: 2022,
  precioBase: 42000,
  impuestoAnual: 2940,
  numeroPuertas: 4,
  tipoCombustible: 'GASOLINA',
};

const baseMoto = {
  id: 2,
  marca: 'Honda',
  modelo: 'CG 150',
  anio: 2021,
  precioBase: 8900,
  impuestoAnual: 267,
  cilindrada: 150,
  tipoFreno: 'DISCO',
};

describe('Modelos del dominio — fábrica y herencia (POO en el frontend)', () => {
  it('crearVehiculo({tipoVehiculo: "Auto", ...}) devuelve una instancia de Auto', () => {
    const vehiculo = crearVehiculo({ ...baseAuto, tipoVehiculo: 'Auto' });
    expect(vehiculo).toBeInstanceOf(Auto);
    expect(vehiculo).toBeInstanceOf(Vehiculo);
  });

  it('crearVehiculo({tipoVehiculo: "Moto", ...}) devuelve una instancia de Motocicleta', () => {
    const vehiculo = crearVehiculo({ ...baseMoto, tipoVehiculo: 'Moto' });
    expect(vehiculo).toBeInstanceOf(Motocicleta);
    expect(vehiculo).toBeInstanceOf(Vehiculo);
  });

  it('new Auto(...) es instancia de Vehiculo (herencia)', () => {
    expect(new Auto({ ...baseAuto })).toBeInstanceOf(Vehiculo);
    expect(new Motocicleta({ ...baseMoto })).toBeInstanceOf(Vehiculo);
  });

  it('los getters devuelven el estado encapsulado de cada subclase', () => {
    const auto = new Auto({ ...baseAuto });
    expect(auto.marca).toBe('Toyota');
    expect(auto.modelo).toBe('Corolla');
    expect(auto.anio).toBe(2022);
    expect(auto.precioBase).toBe(42000);
    expect(auto.tipoVehiculo).toBe('Auto');
    expect(auto.numeroPuertas).toBe(4);
    expect(auto.tipoCombustible).toBe('GASOLINA');
    expect(auto.impuestoAnual).toBe(2940);

    const moto = new Motocicleta({ ...baseMoto });
    expect(moto.tipoVehiculo).toBe('Moto');
    expect(moto.cilindrada).toBe(150);
    expect(moto.tipoFreno).toBe('DISCO');
    expect(moto.impuestoAnual).toBe(267);
  });

  it('los setters invalidan la modificación del estado: precioBase <= 0 lanza Error', () => {
    const auto = new Auto({ ...baseAuto });
    expect(() => {
      auto.precioBase = 0;
    }).toThrow('El precio base debe ser mayor que 0');
    expect(() => {
      auto.precioBase = -1;
    }).toThrow();
    // El estado no quedó inconsistente: sigue con el valor original.
    expect(auto.precioBase).toBe(42000);
  });

  it('crearVehiculo con un tipo desconocido lanza Error (contrato de la API)', () => {
    expect(() => crearVehiculo({ tipoVehiculo: 'Barco' })).toThrow('Tipo de vehículo desconocido');
  });
});
