import { describe, expect, it, vi } from 'vitest';
import { fireEvent, render, screen } from '@testing-library/react';

import VehiculoForm from './VehiculoForm.jsx';

function renderizarFormulario() {
  const alGuardar = vi.fn();
  const alCancelar = vi.fn();
  render(<VehiculoForm alGuardar={alGuardar} alCancelar={alCancelar} />);
  return { alGuardar, alCancelar };
}

describe('VehiculoForm — formulario dinámico según el tipo de vehículo', () => {
  it('renderiza los campos base (tipo, marca, modelo, año y precio base)', () => {
    renderizarFormulario();
    expect(screen.getByLabelText('Tipo de Vehículo')).toBeInTheDocument();
    expect(screen.getByLabelText('Marca')).toBeInTheDocument();
    expect(screen.getByLabelText('Modelo')).toBeInTheDocument();
    expect(screen.getByLabelText('Año')).toBeInTheDocument();
    expect(screen.getByLabelText('Precio Base')).toBeInTheDocument();
  });

  it('por defecto (Auto) muestra puertas/combustible y NO cilindrada/freno', () => {
    renderizarFormulario();
    expect(screen.getByLabelText('Número de Puertas')).toBeInTheDocument();
    expect(screen.getByLabelText('Tipo de Combustible')).toBeInTheDocument();
    expect(screen.queryByLabelText('Cilindrada (cc)')).not.toBeInTheDocument();
    expect(screen.queryByLabelText('Tipo de Freno')).not.toBeInTheDocument();
  });

  it('al cambiar el tipo a Moto aparecen cilindrada/tipoFreno y desaparecen puertas/combustible', () => {
    renderizarFormulario();
    const select = screen.getByLabelText('Tipo de Vehículo');
    fireEvent.change(select, { target: { value: 'Moto' } });

    expect(screen.getByLabelText('Cilindrada (cc)')).toBeInTheDocument();
    expect(screen.getByLabelText('Tipo de Freno')).toBeInTheDocument();
    expect(screen.queryByLabelText('Número de Puertas')).not.toBeInTheDocument();
    expect(screen.queryByLabelText('Tipo de Combustible')).not.toBeInTheDocument();
  });

  it('al cambiar de Moto de vuelta a Auto reaparecen puertas/combustible y se ocultan los de Moto', () => {
    renderizarFormulario();
    const select = screen.getByLabelText('Tipo de Vehículo');
    fireEvent.change(select, { target: { value: 'Moto' } });
    fireEvent.change(select, { target: { value: 'Auto' } });

    expect(screen.getByLabelText('Número de Puertas')).toBeInTheDocument();
    expect(screen.getByLabelText('Tipo de Combustible')).toBeInTheDocument();
    expect(screen.queryByLabelText('Cilindrada (cc)')).not.toBeInTheDocument();
    expect(screen.queryByLabelText('Tipo de Freno')).not.toBeInTheDocument();
  });

  it('al guardar con precio base 0 el modelo de dominio rechaza y no se llama al guardar', () => {
    const { alGuardar } = renderizarFormulario();
    fireEvent.change(screen.getByLabelText('Marca'), { target: { value: 'Chevrolet' } });
    fireEvent.change(screen.getByLabelText('Modelo'), { target: { value: 'Aveo' } });
    fireEvent.change(screen.getByLabelText('Año'), { target: { value: '2022' } });
    fireEvent.change(screen.getByLabelText('Precio Base'), { target: { value: '0' } });
    // jsdom no ejecuta el envío del formulario con un click al botón submit;
    // se dispara el evento submit del form (= lo que hace el navegador).
    fireEvent.submit(screen.getByRole('button', { name: 'Guardar' }).form);

    expect(screen.getByText('El precio base debe ser mayor que 0')).toBeInTheDocument();
    expect(alGuardar).not.toHaveBeenCalled();
  });
});
