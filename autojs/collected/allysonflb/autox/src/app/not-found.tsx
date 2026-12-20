'use client';

import Link from 'next/link';
import Button from '@/components/ui/Button';
import { Home, Search, ArrowLeft } from 'lucide-react';

export default function NotFound() {
  return (
    <div className="min-h-screen bg-gray-50 flex items-center justify-center px-4">
      <div className="max-w-md w-full text-center">
        {/* 404 Illustration */}
        <div className="mb-8">
          <h1 className="text-9xl font-bold text-gray-200">404</h1>
          <div className="relative -mt-16">
            <div className="inline-block p-4 bg-white rounded-full shadow-lg">
              <Search className="h-12 w-12 text-blue-600" />
            </div>
          </div>
        </div>

        {/* Message */}
        <h2 className="text-3xl font-bold text-gray-900 mb-4">
          Página Não Encontrada
        </h2>
        <p className="text-gray-600 mb-8">
          Desculpe, a página que você está procurando não existe ou foi movida.
        </p>

        {/* Actions */}
        <div className="flex flex-col sm:flex-row gap-4 justify-center">
          <Button href="/" variant="primary" size="lg">
            <Home className="mr-2 h-5 w-5" />
            Ir para Início
          </Button>
          <Button href="/anuncios" variant="outline" size="lg">
            <Search className="mr-2 h-5 w-5" />
            Ver Anúncios
          </Button>
        </div>

        {/* Back Link */}
        <div className="mt-8">
          <button
            onClick={() => window.history.back()}
            className="text-blue-600 hover:text-blue-700 inline-flex items-center text-sm transition-colors"
          >
            <ArrowLeft className="mr-1 h-4 w-4" />
            Voltar para página anterior
          </button>
        </div>
      </div>
    </div>
  );
}
