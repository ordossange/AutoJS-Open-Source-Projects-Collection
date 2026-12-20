import { describe, expect, it, vi } from 'vitest';
import { render, screen } from '@testing-library/react';

import Auto from '../models/Auto.js';
import Motocicleta from '../models/Motocicleta.js';
import VehiculoTabla from './VehiculoTabla.jsx';

// Replica EXACTA del helper formatearMoneda del componente: así el aserto es
// determinista (Number(valor).toFixed(2)) y no depende del locale.
function formatearMoneda(valor) {
  return Number(valor).toFixed(2);
}

describe('VehiculoTabla — listado unificado con el impuesto del servidor', () => {
  it('muestra una fila por vehículo con su impuesto anual ya calculado por la API', () => {
    const auto = new Auto({
      id: 1,
      marca: 'Toyota',
      modelo: 'Corolla',
      anio: 2022,
      precioBase: 42000,
      impuestoAnual: 2940,
      numeroPuertas: 4,
      tipoCombustible: 'GASOLINA',
    });
    const moto = new Motocicleta({
      id: 2,
      marca: 'Honda',
      modelo: 'CG 150',
      anio: 2021,
      precioBase: 8900,
      impuestoAnual: 267,
      cilindrada: 150,
      tipoFreno: 'DISCO',
    });

    render(<VehiculoTabla vehiculos={[auto, moto]} onEditar={vi.fn()} onEliminar={vi.fn()} />);

    // Encabezados y filas (Auto + Moto).
    expect(screen.getByRole('columnheader', { name: 'Impuesto Anual' })).toBeInTheDocument();
    expect(screen.getByRole('cell', { name: 'Toyota' })).toBeInTheDocument();
    expect(screen.getByRole('cell', { name: 'Honda' })).toBeInTheDocument();
    expect(screen.getByRole('cell', { name: 'Corolla' })).toBeInTheDocument();
    expect(screen.getByRole('cell', { name: 'CG 150' })).toBeInTheDocument();

    // La cifra mostrada es la del servidor (impuestoAnual), con 2 decimales.
    expect(screen.getByText(formatearMoneda(auto.impuestoAnual))).toBeInTheDocument();
    expect(screen.getByText(formatearMoneda(moto.impuestoAnual))).toBeInTheDocument();
    expect(screen.getByText('2940.00')).toBeInTheDocument();
    expect(screen.getByText('267.00')).toBeInTheDocument();
  });

  it('muestra el estado vacío cuando no hay vehículos', () => {
    render(<VehiculoTabla vehiculos={[]} onEditar={vi.fn()} onEliminar={vi.fn()} />);
    expect(screen.getByText('No hay vehículos registrados.')).toBeInTheDocument();
  });
});
