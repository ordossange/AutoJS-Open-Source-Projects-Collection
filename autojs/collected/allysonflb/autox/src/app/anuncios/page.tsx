'use client';

import { useState, useEffect } from 'react';
import VehicleCard from "@/components/vehicle/VehicleCard";
import VehicleFilters, { FilterState } from "@/components/vehicle/VehicleFilters";
import Button from "@/components/ui/Button";
import { Plus, Car, Loader2 } from "lucide-react";

interface Anuncio {
  pk_anunid: number;
  titulo: string;
  descricao: string;
  marca: string;
  modelo: string;
  ano: string;
  valor: string | number;
  usuarios: {
    nome: string;
  };
  fotos?: Array<{ url: string }>;
}

export default function Anuncios() {
  const [anuncios, setAnuncios] = useState<Anuncio[]>([]);
  const [filteredAnuncios, setFilteredAnuncios] = useState<Anuncio[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchAnuncios();
  }, []);

  const fetchAnuncios = async () => {
    try {
      setLoading(true);
      const response = await fetch('/api/anuncios');
      if (!response.ok) throw new Error('Failed to fetch');
      const data = await response.json();
      setAnuncios(data);
      setFilteredAnuncios(data);
    } catch (error) {
      console.error('Error fetching anuncios:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleSearch = (filters: FilterState) => {
    let filtered = [...anuncios];

    // Search term filter
    if (filters.searchTerm) {
      const term = filters.searchTerm.toLowerCase();
      filtered = filtered.filter(
        (a) =>
          a.titulo.toLowerCase().includes(term) ||
          a.marca.toLowerCase().includes(term) ||
          a.modelo.toLowerCase().includes(term) ||
          a.descricao.toLowerCase().includes(term)
      );
    }

    // Brand filter
    if (filters.marca) {
      filtered = filtered.filter((a) => a.marca.toLowerCase() === filters.marca.toLowerCase());
    }

    // Year range filter
    if (filters.anoMin) {
      filtered = filtered.filter((a) => parseInt(a.ano) >= parseInt(filters.anoMin));
    }
    if (filters.anoMax) {
      filtered = filtered.filter((a) => parseInt(a.ano) <= parseInt(filters.anoMax));
    }

    // Price range filter
    if (filters.valorMin) {
      filtered = filtered.filter((a) => {
        const valor = typeof a.valor === 'number' ? a.valor : parseFloat(a.valor);
        return valor >= parseFloat(filters.valorMin);
      });
    }
    if (filters.valorMax) {
      filtered = filtered.filter((a) => {
        const valor = typeof a.valor === 'number' ? a.valor : parseFloat(a.valor);
        return valor <= parseFloat(filters.valorMax);
      });
    }

    setFilteredAnuncios(filtered);
  };

  return (
    <div className="min-h-screen bg-gray-50 py-8">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Header */}
        <div className="mb-8">
          <h1 className="text-3xl md:text-4xl font-bold text-gray-900 mb-4">
            Todos os Anúncios
          </h1>
          <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
            <p className="text-gray-600">
              {filteredAnuncios.length} {filteredAnuncios.length === 1 ? 'veículo encontrado' : 'veículos encontrados'}
            </p>
            <Button href="/criar-anuncio" variant="primary">
              <Plus className="mr-2 h-4 w-4" />
              Anunciar Veículo
            </Button>
          </div>
        </div>

        {/* Filters */}
        <VehicleFilters onSearch={handleSearch} />

        {/* Loading State */}
        {loading && (
          <div className="flex justify-center items-center py-20">
            <Loader2 className="h-12 w-12 text-blue-600 animate-spin" />
          </div>
        )}

        {/* Vehicle Grid */}
        {!loading && filteredAnuncios.length > 0 && (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {filteredAnuncios.map((anuncio) => (
              <VehicleCard
                key={anuncio.pk_anunid}
                id={anuncio.pk_anunid}
                titulo={anuncio.titulo}
                marca={anuncio.marca}
                modelo={anuncio.modelo}
                ano={anuncio.ano}
                valor={anuncio.valor}
                imageUrl={anuncio.fotos?.[0]?.url}
                authorName={anuncio.usuarios?.nome}
              />
            ))}
          </div>
        )}

        {/* Empty State */}
        {!loading && filteredAnuncios.length === 0 && (
          <div className="text-center py-20 bg-white rounded-lg shadow-md">
            <Car className="h-20 w-20 text-gray-400 mx-auto mb-4" />
            <h3 className="text-xl font-semibold text-gray-900 mb-2">
              Nenhum anúncio encontrado
            </h3>
            <p className="text-gray-600 mb-6">
              Tente ajustar seus filtros ou criar um novo anúncio
            </p>
            <Button href="/criar-anuncio" variant="primary">
              <Plus className="mr-2 h-4 w-4" />
              Criar Primeiro Anúncio
            </Button>
          </div>
        )}
      </div>
    </div>
  );
}