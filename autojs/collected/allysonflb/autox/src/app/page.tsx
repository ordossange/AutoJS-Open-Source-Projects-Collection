export const fetchCache = 'force-no-store';

import { getAnuncios } from "./components/Feed/Feed";
import VehicleCard from "@/components/vehicle/VehicleCard";
import Button from "@/components/ui/Button";
import { Car, Search, Plus, TrendingUp } from "lucide-react";
import Link from "next/link";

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

export default async function Home() {
  const anuncios: Anuncio[] = await getAnuncios();
  const featuredAnuncios = anuncios.slice(0, 6); // Show only 6 on homepage

  return (
    <div className="min-h-screen">
      {/* Hero Section */}
      <section className="relative bg-gradient-to-br from-blue-600 to-blue-800 text-white py-20 lg:py-32">
        <div className="absolute inset-0 bg-black opacity-10"></div>
        <div className="relative max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center">
            <h1 className="text-4xl md:text-5xl lg:text-6xl font-bold mb-6">
              Encontre o Carro dos Seus Sonhos
            </h1>
            <p className="text-xl md:text-2xl mb-8 text-blue-100 max-w-3xl mx-auto">
              A maior plataforma de compra e venda de veículos. Milhares de ofertas esperando por você!
            </p>
            <div className="flex flex-col sm:flex-row gap-4 justify-center">
              <Button href="/anuncios" variant="primary" size="lg" className="!bg-white !text-blue-600 hover:!bg-blue-50 hover:!text-blue-700 shadow-2xl hover:shadow-3xl font-semibold">
                <Search className="mr-2 h-5 w-5" />
                Ver Todos os Anúncios
              </Button>
              <Button href="/criar-anuncio" variant="outline" size="lg" className="!border-4 !border-white !text-white !bg-blue-600/20 hover:!bg-blue-600 hover:!text-white shadow-2xl hover:shadow-3xl font-semibold backdrop-blur-sm">
                <Plus className="mr-2 h-5 w-5" />
                Anunciar Meu Veículo
              </Button>
            </div>
          </div>
        </div>
      </section>

      {/* Stats Section */}
      <section className="py-12 bg-white border-b border-gray-200">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-8 text-center">
            <div>
              <Car className="h-12 w-12 text-blue-600 mx-auto mb-3" />
              <h3 className="text-3xl font-bold text-gray-900">{anuncios.length}+</h3>
              <p className="text-gray-600">Veículos Disponíveis</p>
            </div>
            <div>
              <TrendingUp className="h-12 w-12 text-blue-600 mx-auto mb-3" />
              <h3 className="text-3xl font-bold text-gray-900">1000+</h3>
              <p className="text-gray-600">Vendas Realizadas</p>
            </div>
            <div>
              <Search className="h-12 w-12 text-blue-600 mx-auto mb-3" />
              <h3 className="text-3xl font-bold text-gray-900">100%</h3>
              <p className="text-gray-600">Satisfação Garantida</p>
            </div>
          </div>
        </div>
      </section>

      {/* Featured Vehicles */}
      <section className="py-16">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex justify-between items-center mb-8">
            <div>
              <h2 className="text-3xl font-bold text-gray-900 mb-2">Anúncios em Destaque</h2>
              <p className="text-gray-600">Confira os últimos veículos adicionados</p>
            </div>
            <Link href="/anuncios" className="hidden md:block text-blue-600 hover:text-blue-700 font-medium">
              Ver todos →
            </Link>
          </div>

          {featuredAnuncios.length > 0 ? (
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
              {featuredAnuncios.map((anuncio) => (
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
          ) : (
            <div className="text-center py-12 bg-gray-50 rounded-lg">
              <Car className="h-16 w-16 text-gray-400 mx-auto mb-4" />
              <p className="text-gray-600 text-lg">Nenhum anúncio disponível no momento</p>
            </div>
          )}

          <div className="mt-8 text-center md:hidden">
            <Button href="/anuncios" variant="outline" fullWidth>
              Ver Todos os Anúncios
            </Button>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="py-16 bg-gradient-to-r from-blue-600 to-blue-700 text-white">
        <div className="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 text-center">
          <h2 className="text-3xl md:text-4xl font-bold mb-4">Pronto para Vender Seu Carro?</h2>
          <p className="text-xl mb-8 text-blue-100">
            Anuncie gratuitamente e alcance milhares de compradores interessados
          </p>
          <Button href="/criar-anuncio" variant="primary" size="lg" className="!bg-white !text-blue-600 hover:!bg-blue-50 hover:!text-blue-700 shadow-xl font-semibold">
            <Plus className="mr-2 h-5 w-5" />
            Criar Anúncio Grátis
          </Button>
        </div>
      </section>
    </div>
  );
}