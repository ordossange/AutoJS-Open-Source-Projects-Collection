export const fetchCache = 'force-no-store';

import "./Feed.css";
import prisma from "../../../../lib/prisma";
import Delete from "../Delete/Delete";
import Link from "next/link";
import { Pencil } from "lucide-react";


/* Função READ */
export async function getAnuncios() {
  try {
    const anuncios = await prisma.anuncios.findMany ({
      include: {
        usuarios: {
          select: {
            nome: true,
          },
        },
        fotos: {
          take: 1,
          orderBy: {
            pk_fotoid: 'asc',
          },
        },
      },
      orderBy: {
        pk_anunid: 'desc',
      },
    });
    return anuncios;
  } catch (error) {
    console.error("Erro ao buscar anúncios:", error);
    throw error;
  }
}

export default function Feed({pk_anunid, titulo, descricao, marca, modelo, ano, valor, usuariosNome}){
  return (
    <main>
      <div className="box">
        <h3>Autor: {usuariosNome}</h3>
        <h2>Titulo: {titulo}</h2>
        <p>Descrição: {descricao}</p>
        <p>Marca: {marca}</p>
        <p>Modelo: {modelo}</p>
        <p>Ano: {ano}</p>
        <p>Valor: R${valor}</p>
        <div className="buttons">
          <Delete anunciosId={pk_anunid} />
          <Link
          href={`/anuncios/${pk_anunid}`}
          className="bg-yellow-600 hover:bg-yellow-700 text-white py-3 px-3 rounded-lg mt-2 ml-4"
          >
          <Pencil />
          </Link>
        </div>
      </div>
    </main>
  )
}