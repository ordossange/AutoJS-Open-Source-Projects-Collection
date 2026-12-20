export const fetchCache = 'force-no-store';
import prisma from "../../../../lib/prisma";
import { NextResponse } from 'next/server';

export async function GET() {
  try {
    const anuncios = await prisma.anuncios.findMany({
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
    
    return NextResponse.json(anuncios);
  } catch (error) {
    console.error("Erro ao buscar anúncios:", error);
    return NextResponse.json({ error: "Erro ao buscar anúncios" }, { status: 500 });
  }
}
