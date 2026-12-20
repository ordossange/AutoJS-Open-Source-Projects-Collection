import React from 'react';
import Link from 'next/link';
import { Card, CardBody } from '../ui/Card';
import { Calendar, Gauge, DollarSign } from 'lucide-react';

interface VehicleCardProps {
  id: number;
  titulo: string;
  marca: string;
  modelo: string;
  ano: string;
  valor: string | number;
  imageUrl?: string;
  authorName?: string;
}

const VehicleCard: React.FC<VehicleCardProps> = ({
  id,
  titulo,
  marca,
  modelo,
  ano,
  valor,
  imageUrl,
  authorName,
}) => {
  const formatPrice = (price: string | number) => {
    const numPrice = typeof price === 'string' ? parseFloat(price) : price;
    return numPrice.toLocaleString('pt-BR', {
      style: 'currency',
      currency: 'BRL',
    });
  };

  return (
    <Link href={`/anuncios/${id}`}>
      <Card hover className="cursor-pointer h-full">
        {/* Image */}
        <div className="relative h-48 bg-gray-200 overflow-hidden">
          {imageUrl ? (
            <img
              src={imageUrl}
              alt={titulo}
              className="w-full h-full object-cover transition-transform duration-300 hover:scale-110"
            />
          ) : (
            <div className="w-full h-full flex items-center justify-center bg-gradient-to-br from-gray-200 to-gray-300">
              <div className="text-center">
                <Gauge className="h-16 w-16 text-gray-400 mx-auto mb-2" />
                <p className="text-gray-500 text-sm">Sem imagem</p>
              </div>
            </div>
          )}
        </div>

        {/* Content */}
        <CardBody className="space-y-3">
          {/* Title */}
          <h3 className="text-lg font-semibold text-gray-900 line-clamp-2 min-h-[3.5rem]">
            {titulo}
          </h3>

          {/* Details */}
          <div className="space-y-2">
            <div className="flex items-center text-gray-600 text-sm">
              <Gauge className="h-4 w-4 mr-2" />
              <span>{marca} {modelo}</span>
            </div>
            <div className="flex items-center text-gray-600 text-sm">
              <Calendar className="h-4 w-4 mr-2" />
              <span>{ano}</span>
            </div>
          </div>

          {/* Price */}
          <div className="pt-3 border-t border-gray-200">
            <div className="flex items-center justify-between">
              <div className="flex items-center text-blue-600 font-bold text-xl">
                <DollarSign className="h-5 w-5" />
                <span>{formatPrice(valor)}</span>
              </div>
            </div>
          </div>

          {/* Author */}
          {authorName && (
            <div className="text-xs text-gray-500 pt-2 border-t border-gray-100">
              Anunciante: {authorName}
            </div>
          )}
        </CardBody>
      </Card>
    </Link>
  );
};

export default VehicleCard;
