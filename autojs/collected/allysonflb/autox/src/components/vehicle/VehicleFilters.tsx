'use client';

import React, { useState } from 'react';
import { Search, SlidersHorizontal } from 'lucide-react';
import Input from '../ui/Input';
import Button from '../ui/Button';

interface VehicleFiltersProps {
  onSearch: (filters: FilterState) => void;
}

export interface FilterState {
  searchTerm: string;
  marca: string;
  anoMin: string;
  anoMax: string;
  valorMin: string;
  valorMax: string;
}

const VehicleFilters: React.FC<VehicleFiltersProps> = ({ onSearch }) => {
  const [showFilters, setShowFilters] = useState(false);
  const [filters, setFilters] = useState<FilterState>({
    searchTerm: '',
    marca: '',
    anoMin: '',
    anoMax: '',
    valorMin: '',
    valorMax: '',
  });

  const handleFilterChange = (key: keyof FilterState, value: string) => {
    setFilters(prev => ({ ...prev, [key]: value }));
  };

  const handleSearch = () => {
    onSearch(filters);
  };

  const handleReset = () => {
    const resetFilters: FilterState = {
      searchTerm: '',
      marca: '',
      anoMin: '',
      anoMax: '',
      valorMin: '',
      valorMax: '',
    };
    setFilters(resetFilters);
    onSearch(resetFilters);
  };

  const marcas = [
    'Todas',
    'Chevrolet',
    'Fiat',
    'Ford',
    'Honda',
    'Hyundai',
    'Jeep',
    'Nissan',
    'Renault',
    'Toyota',
    'Volkswagen',
  ];

  return (
    <div className="bg-white rounded-lg shadow-md p-6 mb-8">
      {/* Search Bar */}
      <div className="flex gap-3">
        <div className="flex-1">
          <Input
            type="text"
            placeholder="Buscar por título, marca, modelo..."
            value={filters.searchTerm}
            onChange={(e) => handleFilterChange('searchTerm', e.target.value)}
            className="w-full"
          />
        </div>
        <Button onClick={handleSearch} variant="primary">
          <Search className="h-5 w-5 mr-2" />
          Buscar
        </Button>
        <Button
          onClick={() => setShowFilters(!showFilters)}
          variant="outline"
        >
          <SlidersHorizontal className="h-5 w-5 mr-2" />
          Filtros
        </Button>
      </div>

      {/* Advanced Filters */}
      {showFilters && (
        <div className="mt-6 pt-6 border-t border-gray-200">
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
            {/* Marca */}
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Marca
              </label>
              <select
                value={filters.marca}
                onChange={(e) => handleFilterChange('marca', e.target.value)}
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
              >
                {marcas.map((marca) => (
                  <option key={marca} value={marca === 'Todas' ? '' : marca}>
                    {marca}
                  </option>
                ))}
              </select>
            </div>

            {/* Ano Mínimo */}
            <div>
              <Input
                type="number"
                label="Ano Mínimo"
                placeholder="Ex: 2015"
                value={filters.anoMin}
                onChange={(e) => handleFilterChange('anoMin', e.target.value)}
                min="1900"
                max={new Date().getFullYear() + 1}
              />
            </div>

            {/* Ano Máximo */}
            <div>
              <Input
                type="number"
                label="Ano Máximo"
                placeholder="Ex: 2024"
                value={filters.anoMax}
                onChange={(e) => handleFilterChange('anoMax', e.target.value)}
                min="1900"
                max={new Date().getFullYear() + 1}
              />
            </div>

            {/* Valor Mínimo */}
            <div>
              <Input
                type="number"
                label="Valor Mínimo (R$)"
                placeholder="Ex: 20000"
                value={filters.valorMin}
                onChange={(e) => handleFilterChange('valorMin', e.target.value)}
                min="0"
                step="1000"
              />
            </div>

            {/* Valor Máximo */}
            <div>
              <Input
                type="number"
                label="Valor Máximo (R$)"
                placeholder="Ex: 100000"
                value={filters.valorMax}
                onChange={(e) => handleFilterChange('valorMax', e.target.value)}
                min="0"
                step="1000"
              />
            </div>
          </div>

          {/* Filter Actions */}
          <div className="mt-6 flex gap-3 justify-end">
            <Button onClick={handleReset} variant="secondary">
              Limpar Filtros
            </Button>
            <Button onClick={handleSearch} variant="primary">
              Aplicar Filtros
            </Button>
          </div>
        </div>
      )}
    </div>
  );
};

export default VehicleFilters;
