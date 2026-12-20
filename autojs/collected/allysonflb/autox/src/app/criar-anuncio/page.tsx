'use client';

import { useState } from 'react';
import { useRouter } from 'next/navigation';
import { Card, CardBody } from '@/components/ui/Card';
import Input from '@/components/ui/Input';
import TextArea from '@/components/ui/TextArea';
import Button from '@/components/ui/Button';
import ImageUpload from '@/components/ui/ImageUpload';
import { ArrowLeft, Save, Loader2, CheckCircle, XCircle } from 'lucide-react';

export default function CriarAnuncio() {
  const router = useRouter();
  const [loading, setLoading] = useState(false);
  const [images, setImages] = useState<string[]>([]);
  const [notification, setNotification] = useState<{
    type: 'success' | 'error';
    message: string;
  } | null>(null);
  const [formData, setFormData] = useState({
    titulo: '',
    descricao: '',
    marca: '',
    modelo: '',
    ano: '',
    valor: '',
  });
  const [errors, setErrors] = useState<Record<string, string>>({});

  const showNotification = (type: 'success' | 'error', message: string) => {
    setNotification({ type, message });
    setTimeout(() => setNotification(null), 5000);
  };

  const handleChange = (
    e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement>
  ) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
    // Clear error when user starts typing
    if (errors[name]) {
      setErrors((prev) => ({ ...prev, [name]: '' }));
    }
  };

  const validateForm = () => {
    const newErrors: Record<string, string> = {};

    if (!formData.titulo.trim()) newErrors.titulo = 'Título é obrigatório';
    if (!formData.descricao.trim()) newErrors.descricao = 'Descrição é obrigatória';
    if (!formData.marca.trim()) newErrors.marca = 'Marca é obrigatória';
    if (!formData.modelo.trim()) newErrors.modelo = 'Modelo é obrigatório';
    if (!formData.ano.trim()) newErrors.ano = 'Ano é obrigatório';
    if (!formData.valor.trim()) newErrors.valor = 'Valor é obrigatório';

    const anoNum = parseInt(formData.ano);
    if (isNaN(anoNum) || anoNum < 1900 || anoNum > new Date().getFullYear() + 1) {
      newErrors.ano = 'Ano inválido';
    }

    const valorNum = parseFloat(formData.valor);
    if (isNaN(valorNum) || valorNum <= 0) {
      newErrors.valor = 'Valor inválido';
    }

    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!validateForm()) {
      showNotification('error', 'Por favor, corrija os erros no formulário');
      return;
    }

    try {
      setLoading(true);

      const response = await fetch('/api/add-post', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          ...formData,
          fotos: images,
        }),
      });

      if (!response.ok) {
        throw new Error('Falha ao criar anúncio');
      }

      showNotification('success', 'Anúncio criado com sucesso! Redirecionando...');
      setTimeout(() => {
        router.push('/anuncios');
      }, 1500);
    } catch (error) {
      console.error('Error creating anuncio:', error);
      showNotification('error', 'Erro ao criar anúncio. Tente novamente.');
    } finally {
      setLoading(false);
    }
  };

  const marcas = [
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
    'Outra',
  ];

  const currentYear = new Date().getFullYear();

  return (
    <div className="min-h-screen bg-gray-50 py-8">
      <div className="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Notification */}
        {notification && (
          <div
            className={`mb-6 p-4 rounded-lg flex items-center gap-3 animate-slide-up ${
              notification.type === 'success'
                ? 'bg-green-50 border border-green-200 text-green-800'
                : 'bg-red-50 border border-red-200 text-red-800'
            }`}
          >
            {notification.type === 'success' ? (
              <CheckCircle className="h-5 w-5 flex-shrink-0" />
            ) : (
              <XCircle className="h-5 w-5 flex-shrink-0" />
            )}
            <p className="font-medium">{notification.message}</p>
          </div>
        )}

        {/* Header */}
        <div className="mb-8">
          <Button
            onClick={() => router.back()}
            variant="secondary"
            className="mb-4"
          >
            <ArrowLeft className="mr-2 h-4 w-4" />
            Voltar
          </Button>
          <h1 className="text-3xl md:text-4xl font-bold text-gray-900">
            Criar Novo Anúncio
          </h1>
          <p className="text-gray-600 mt-2">
            Preencha as informações do veículo e adicione fotos para criar seu anúncio
          </p>
        </div>

        {/* Form */}
        <form onSubmit={handleSubmit}>
          <Card>
            <CardBody className="space-y-6">
              {/* Basic Information */}
              <div>
                <h2 className="text-xl font-semibold text-gray-900 mb-4">
                  Informações Básicas
                </h2>
                <div className="space-y-4">
                  <Input
                    label="Título do Anúncio"
                    name="titulo"
                    value={formData.titulo}
                    onChange={handleChange}
                    placeholder="Ex: Honda Civic 2020 Automático"
                    required
                    error={errors.titulo}
                    helperText="Use um título claro e descritivo"
                  />

                  <TextArea
                    label="Descrição"
                    name="descricao"
                    value={formData.descricao}
                    onChange={handleChange}
                    placeholder="Descreva as características, estado de conservação, opcionais, etc."
                    required
                    error={errors.descricao}
                    rows={6}
                    helperText="Quanto mais detalhes, melhor!"
                  />
                </div>
              </div>

              {/* Vehicle Details */}
              <div>
                <h2 className="text-xl font-semibold text-gray-900 mb-4">
                  Detalhes do Veículo
                </h2>
                <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                  <div>
                    <label className="block text-sm font-medium text-gray-700 mb-1">
                      Marca <span className="text-red-500">*</span>
                    </label>
                    <select
                      name="marca"
                      value={formData.marca}
                      onChange={handleChange}
                      required
                      className={`w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent transition-all ${
                        errors.marca ? 'border-red-500' : 'border-gray-300'
                      }`}
                    >
                      <option value="">Selecione a marca</option>
                      {marcas.map((marca) => (
                        <option key={marca} value={marca}>
                          {marca}
                        </option>
                      ))}
                    </select>
                    {errors.marca && (
                      <p className="mt-1 text-sm text-red-500">{errors.marca}</p>
                    )}
                  </div>

                  <Input
                    label="Modelo"
                    name="modelo"
                    value={formData.modelo}
                    onChange={handleChange}
                    placeholder="Ex: Civic"
                    required
                    error={errors.modelo}
                  />

                  <Input
                    label="Ano"
                    name="ano"
                    type="number"
                    value={formData.ano}
                    onChange={handleChange}
                    placeholder={`Ex: ${currentYear}`}
                    required
                    error={errors.ano}
                    min="1900"
                    max={currentYear + 1}
                  />

                  <Input
                    label="Valor (R$)"
                    name="valor"
                    type="number"
                    value={formData.valor}
                    onChange={handleChange}
                    placeholder="Ex: 75000"
                    required
                    error={errors.valor}
                    min="0"
                    step="100"
                  />
                </div>
              </div>

              {/* Images */}
              <div>
                <h2 className="text-xl font-semibold text-gray-900 mb-4">
                  Fotos do Veículo
                </h2>
                <ImageUpload
                  onImagesChange={setImages}
                  maxImages={10}
                  existingImages={images}
                />
              </div>

              {/* Submit Button */}
              <div className="pt-6 border-t border-gray-200">
                <Button
                  type="submit"
                  variant="primary"
                  size="lg"
                  fullWidth
                  disabled={loading}
                >
                  {loading ? (
                    <>
                      <Loader2 className="mr-2 h-5 w-5 animate-spin" />
                      Criando anúncio...
                    </>
                  ) : (
                    <>
                      <Save className="mr-2 h-5 w-5" />
                      Criar Anúncio
                    </>
                  )}
                </Button>
              </div>
            </CardBody>
          </Card>
        </form>
      </div>
    </div>
  );
}