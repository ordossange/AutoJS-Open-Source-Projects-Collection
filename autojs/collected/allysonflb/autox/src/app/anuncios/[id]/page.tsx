'use client';

import { useState, useEffect } from 'react';
import { useParams, useRouter } from 'next/navigation';
import { Card, CardBody } from '@/components/ui/Card';
import Button from '@/components/ui/Button';
import { 
  Calendar, 
  Gauge, 
  DollarSign, 
  User, 
  ArrowLeft, 
  Pencil, 
  Trash2,
  Loader2,
  ChevronLeft,
  ChevronRight
} from 'lucide-react';

interface Anuncio {
  pk_anunid: number;
  titulo: string;
  descricao: string;
  marca: string;
  modelo: string;
  ano: string;
  valor: string;
  usuarios?: {
    nome: string;
    email: string;
  };
  fotos?: Array<{ pk_fotoid: number; url: string }>;
}

export default function VehicleDetails() {
  const params = useParams();
  const router = useRouter();
  const id = params.id;

  const [anuncio, setAnuncio] = useState<Anuncio | null>(null);
  const [loading, setLoading] = useState(true);
  const [currentImageIndex, setCurrentImageIndex] = useState(0);
  const [deleting, setDeleting] = useState(false);

  useEffect(() => {
    if (id) {
      fetchAnuncio();
    }
  }, [id]);

  const fetchAnuncio = async () => {
    try {
      setLoading(true);
      const response = await fetch(`/api/post/${id}`);
      if (!response.ok) throw new Error('Failed to fetch');
      const data = await response.json();
      setAnuncio(data);
    } catch (error) {
      console.error('Error fetching anuncio:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async () => {
    if (!confirm('Tem certeza que deseja excluir este anúncio?')) return;

    try {
      setDeleting(true);
      const response = await fetch(`/api/post/${id}`, {
        method: 'DELETE',
      });

      if (response.ok) {
        alert('Anúncio excluído com sucesso!');
        router.push('/anuncios');
      } else {
        alert('Erro ao excluir anúncio');
      }
    } catch (error) {
      console.error('Error deleting anuncio:', error);
      alert('Erro ao excluir anúncio');
    } finally {
      setDeleting(false);
    }
  };

  const nextImage = () => {
    if (anuncio?.fotos && currentImageIndex < anuncio.fotos.length - 1) {
      setCurrentImageIndex(currentImageIndex + 1);
    }
  };

  const prevImage = () => {
    if (currentImageIndex > 0) {
      setCurrentImageIndex(currentImageIndex - 1);
    }
  };

  const formatPrice = (price: string) => {
    const numPrice = parseFloat(price);
    return numPrice.toLocaleString('pt-BR', {
      style: 'currency',
      currency: 'BRL',
    });
  };

  if (loading) {
    return (
      <div className="min-h-screen bg-gray-50 py-8 flex justify-center items-center">
        <Loader2 className="h-12 w-12 text-blue-600 animate-spin" />
      </div>
    );
  }

  if (!anuncio) {
    return (
      <div className="min-h-screen bg-gray-50 py-8">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <Card>
            <CardBody className="text-center py-12">
              <h2 className="text-2xl font-bold text-gray-900 mb-4">Anúncio não encontrado</h2>
              <Button href="/anuncios" variant="primary">
                Voltar para Anúncios
              </Button>
            </CardBody>
          </Card>
        </div>
      </div>
    );
  }

  const currentImage = anuncio.fotos?.[currentImageIndex]?.url;
  const hasMultipleImages = (anuncio.fotos?.length || 0) > 1;

  return (
    <div className="min-h-screen bg-gray-50 py-8">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Back Button */}
        <Button
          onClick={() => router.back()}
          variant="secondary"
          className="mb-6"
        >
          <ArrowLeft className="mr-2 h-4 w-4" />
          Voltar
        </Button>

        <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
          {/* Left Column - Images */}
          <div className="lg:col-span-2">
            <Card>
              <CardBody className="p-0">
                {/* Main Image */}
                <div className="relative aspect-video bg-gray-200 overflow-hidden rounded-t-lg">
                  {currentImage ? (
                    <>
                      <img
                        src={currentImage}
                        alt={anuncio.titulo}
                        className="w-full h-full object-cover"
                      />
                      {hasMultipleImages && (
                        <>
                          <button
                            onClick={prevImage}
                            disabled={currentImageIndex === 0}
                            className="absolute left-4 top-1/2 -translate-y-1/2 bg-black/50 text-white p-2 rounded-full hover:bg-black/70 disabled:opacity-30 disabled:cursor-not-allowed transition-all"
                          >
                            <ChevronLeft className="h-6 w-6" />
                          </button>
                          <button
                            onClick={nextImage}
                            disabled={currentImageIndex === (anuncio.fotos?.length || 1) - 1}
                            className="absolute right-4 top-1/2 -translate-y-1/2 bg-black/50 text-white p-2 rounded-full hover:bg-black/70 disabled:opacity-30 disabled:cursor-not-allowed transition-all"
                          >
                            <ChevronRight className="h-6 w-6" />
                          </button>
                          <div className="absolute bottom-4 left-1/2 -translate-x-1/2 bg-black/50 text-white px-3 py-1 rounded-full text-sm">
                            {currentImageIndex + 1} / {anuncio.fotos?.length}
                          </div>
                        </>
                      )}
                    </>
                  ) : (
                    <div className="w-full h-full flex items-center justify-center bg-gradient-to-br from-gray-200 to-gray-300">
                      <div className="text-center">
                        <Gauge className="h-20 w-20 text-gray-400 mx-auto mb-2" />
                        <p className="text-gray-500">Sem imagem disponível</p>
                      </div>
                    </div>
                  )}
                </div>

                {/* Thumbnail Gallery */}
                {hasMultipleImages && (
                  <div className="p-4 grid grid-cols-4 sm:grid-cols-6 md:grid-cols-8 gap-2">
                    {anuncio.fotos?.map((foto, index) => (
                      <button
                        key={foto.pk_fotoid}
                        onClick={() => setCurrentImageIndex(index)}
                        className={`aspect-square rounded-lg overflow-hidden border-2 transition-all ${
                          currentImageIndex === index
                            ? 'border-blue-600 ring-2 ring-blue-200'
                            : 'border-gray-200 hover:border-gray-400'
                        }`}
                      >
                        <img
                          src={foto.url}
                          alt={`${anuncio.titulo} - Foto ${index + 1}`}
                          className="w-full h-full object-cover"
                        />
                      </button>
                    ))}
                  </div>
                )}
              </CardBody>
            </Card>

            {/* Description Card */}
            <Card className="mt-6">
              <CardBody>
                <h2 className="text-2xl font-bold text-gray-900 mb-4">Descrição</h2>
                <p className="text-gray-700 leading-relaxed whitespace-pre-wrap">
                  {anuncio.descricao}
                </p>
              </CardBody>
            </Card>
          </div>

          {/* Right Column - Details */}
          <div className="lg:col-span-1">
            <Card className="sticky top-20">
              <CardBody>
                <h1 className="text-2xl font-bold text-gray-900 mb-4">
                  {anuncio.titulo}
                </h1>

                {/* Price */}
                <div className="mb-6 p-4 bg-blue-50 rounded-lg">
                  <div className="text-sm text-blue-600 mb-1">Preço</div>
                  <div className="flex items-center text-3xl font-bold text-blue-600">
                    <DollarSign className="h-6 w-6" />
                    {formatPrice(anuncio.valor)}
                  </div>
                </div>

                {/* Details */}
                <div className="space-y-4 mb-6">
                  <div className="flex items-center text-gray-700">
                    <Gauge className="h-5 w-5 mr-3 text-gray-400" />
                    <div>
                      <div className="text-sm text-gray-500">Marca/Modelo</div>
                      <div className="font-medium">{anuncio.marca} {anuncio.modelo}</div>
                    </div>
                  </div>
                  <div className="flex items-center text-gray-700">
                    <Calendar className="h-5 w-5 mr-3 text-gray-400" />
                    <div>
                      <div className="text-sm text-gray-500">Ano</div>
                      <div className="font-medium">{anuncio.ano}</div>
                    </div>
                  </div>
                  {anuncio.usuarios && (
                    <div className="flex items-center text-gray-700">
                      <User className="h-5 w-5 mr-3 text-gray-400" />
                      <div>
                        <div className="text-sm text-gray-500">Anunciante</div>
                        <div className="font-medium">{anuncio.usuarios.nome}</div>
                      </div>
                    </div>
                  )}
                </div>

                {/* Actions */}
                <div className="space-y-3 pt-6 border-t border-gray-200">
                  <Button
                    onClick={handleDelete}
                    variant="danger"
                    fullWidth
                    disabled={deleting}
                  >
                    {deleting ? (
                      <Loader2 className="mr-2 h-4 w-4 animate-spin" />
                    ) : (
                      <Trash2 className="mr-2 h-4 w-4" />
                    )}
                    {deleting ? 'Excluindo...' : 'Excluir Anúncio'}
                  </Button>
                </div>
              </CardBody>
            </Card>
          </div>
        </div>
      </div>
    </div>
  );
}
