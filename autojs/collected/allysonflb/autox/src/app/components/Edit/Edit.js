'use client'
export const fetchCache = 'force-no-store';

import { useState, useEffect } from 'react';
import { useRouter } from 'next/navigation';
import "./Edit.css";

export default function EditAnuncio({anunciosId}) {
  const [titulo, setTitulo] = useState('');
  const [descricao, setDescricao] = useState('');
  const [marca, setMarca] = useState('');
  const [modelo, setModelo] = useState('');
  const [ano, setAno] = useState('');
  const [valor, setValor] = useState('');
  const router = useRouter();

  useEffect(() => {
    // Função para buscar os dados do anúncio
    async function fetchAnuncio() {
      try {
        const response = await fetch(`/api/post/${anunciosId}`);
        if (!response.ok) {
          throw new Error('Erro ao buscar dados do anúncio');
        }
        const anuncio = await response.json();
        setTitulo(anuncio.titulo);
        setDescricao(anuncio.descricao);
        setMarca(anuncio.marca);
        setModelo(anuncio.modelo);
        setAno(anuncio.ano);
        setValor(anuncio.valor);
      } catch (error) {
        console.error('Erro ao buscar dados do anúncio:', error);
      }
    }
    
    if (anunciosId) {
      fetchAnuncio();
    }
  }, [anunciosId]);

  const handleTitleChange = (event) => {
    setTitulo(event.target.value);
  };
  const handleDescriptionChange = (event) => {
    setDescricao(event.target.value);
  };
  const handleBrandChange = (event) => {
    setMarca(event.target.value);
  };
  const handleModelChange = (event) => {
    setModelo(event.target.value);
  };
  const handleYearChange = (event) => {
    setAno(event.target.value);
  };
  const handleValueChange = (event) => {
    setValor(event.target.value);
  };

  async function handleSubmit(event) {
    event.preventDefault();

    try {
      const response = await fetch(`/api/post/${anunciosId}`, {
        method: 'PUT',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ titulo, descricao, marca, modelo, ano, valor }),
      });

      if (response.ok) {
        alert('Anúncio atualizado com sucesso!');
        router.push('/anuncios');
        router.refresh();
      } else {
        alert('Erro ao atualizar anúncio');
      }
    } catch (error) {
      console.error('Erro ao atualizar anúncio:', error);
      alert('Erro ao atualizar anúncio');
    }
  }

  return (
    <main>
      <div className="container">   
        <form onSubmit={handleSubmit} className="space-y-5">
          <h1>Atualize o seu anúncio</h1>
          <input
            type="text"
            id="titulo"
            name="titulo"
            value={titulo}
            placeholder="Título do anúncio"
            onChange={handleTitleChange}
            required
          />

          <input
            type="text"
            id="descricao"
            name="descricao"
            value={descricao}
            placeholder="Descrição do anúncio"
            onChange={handleDescriptionChange}
            required
          />

          <input
            type="text"
            id="marca"
            name="marca"
            value={marca}
            placeholder="Marca do Carro"
            onChange={handleBrandChange}
            required
          />

          <input
            type="text"
            id="modelo"
            name="modelo"
            value={modelo}
            placeholder="Modelo do Carro"
            onChange={handleModelChange}
            required
          />

          <input
            type="text"
            id="ano"
            name="ano"
            value={ano}
            placeholder="Ano do Carro"
            onChange={handleYearChange}
            required
          />

          <input
            type="number"
            id="valor"
            name="valor"
            value={valor}
            placeholder="$$$"
            onChange={handleValueChange}
            required
          />
            <button
              type="submit"
              onClick={handleSubmit}
              className="hover:bg-gray-500 p-3 rounded-md"
            >
              Atualizar
            </button>
        </form>
      </div>
    </main>
  );
}