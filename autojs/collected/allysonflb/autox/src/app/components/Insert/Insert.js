'use client'


import "./Insert.css";
import { useState } from "react";
import { useRouter } from "next/navigation";

export default function AddAnuncio(){
  const [titulo, setTitulo] = useState("");
  const [descricao, setDescricao] = useState("");
  const [marca, setMarca] = useState("");
  const [modelo, setModelo] = useState("");
  const [ano, setAno] = useState("");
  const [valor, setValor] = useState("");

  const router = useRouter();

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

  const handleSubmit = async (event) => {
    event.preventDefault();

    if (
      !titulo ||
      !descricao ||
      !marca ||
      !modelo ||
      !ano ||
      !valor
    ) {
      alert("Por favor, preencha todos os campos.");
      return;
    }

    try{
      await fetch("/api/add-post", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          titulo,
          descricao,
          marca,
          modelo,
          ano,
          valor,
        }),
      });
      router.push("/anuncios");
      router.refresh();

    } catch (error) {
      console.error(error);
    }
    
    setTitulo("");
    setDescricao("");
    setMarca("");
    setModelo("");
    setAno("");
    setValor("");
  };
  
  return (
    <main>
      <div className="container">   
        <form onSubmit={handleSubmit} className="space-y-5">
          <h1>Insira seu anúncio</h1>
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
              className="hover:bg-gray-500 p-3 rounded-md"
            >
              Salvar
            </button>
        </form>
      </div>
    </main>
  );
};