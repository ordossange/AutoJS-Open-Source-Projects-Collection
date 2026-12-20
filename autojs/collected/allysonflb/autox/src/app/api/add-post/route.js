export const fetchCache = 'force-no-store';
import prisma from "../../../../lib/prisma";
import { NextResponse } from 'next/server';


/* Função Create */
export async function POST(request){
    const res = await request.json();
    const {titulo, descricao, marca, modelo, ano, valor, fotos} = res;
    console.log({res})

        const usuario = await prisma.usuarios.findFirst({
          where: {
            pk_userid: 2,
          },
        })

     const result = await prisma.anuncios.create({
        data: {
            titulo,
            descricao,
            marca,
            modelo,
            ano,
            valor,
            /* Esse é um usuario temporario criado toda vez que um anuncio é criado */
            /* Com a implementação do Auth.js esse campo será substituido */
            fk_userid: usuario.pk_userid,
            fotos: {
              create: fotos?.map((url) => ({ url })) || [],
            },
            },
        include: {
          fotos: true,
        },
        })

    return NextResponse.json({result})
}