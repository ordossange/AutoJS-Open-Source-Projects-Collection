import { NextResponse } from "next/server";
import prisma from "../../../../../lib/prisma";

/* Função DELETE */
export async function DELETE(request, {params}){
    const id = params.id;

    const anuncios = await prisma.anuncios.delete({
        where: {pk_anunid: parseInt(id)}
    });
    
    return NextResponse.json(anuncios);
}

/* Função UPDATE */
export async function PUT(request, { params }) {
  const id = params.id;
  const body = await request.json();

  const { titulo, descricao, marca, modelo, ano, valor } = body;

  const anuncios = await prisma.anuncios.update({
    where: {pk_anunid: parseInt(id)},
    data: {
      titulo,
      descricao,
      marca,
      modelo,
      ano,
      valor,
    },
  });

  return NextResponse.json(anuncios);
}


export async function GET(request, { params }) {
  const id = params.id;

  try {
    const anuncio = await prisma.anuncios.findUnique({
      where: { pk_anunid: parseInt(id) },
      include: {
        fotos: true,
        usuarios: {
          select: {
            nome: true,
            email: true,
          },
        },
      },
    });

    if (!anuncio) {
      return NextResponse.json({ error: 'Anúncio não encontrado' }, { status: 404 });
    }

    return NextResponse.json(anuncio);
  } catch (error) {
    return NextResponse.json({ error: 'Erro ao buscar anúncio' }, { status: 500 });
  }
}