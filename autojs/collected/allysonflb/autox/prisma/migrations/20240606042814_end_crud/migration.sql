-- CreateTable
CREATE TABLE "anuncios" (
    "pk_anunid" SERIAL NOT NULL,
    "titulo" VARCHAR(255) NOT NULL,
    "descricao" TEXT NOT NULL,
    "marca" VARCHAR(50) NOT NULL,
    "modelo" VARCHAR(50) NOT NULL,
    "ano" VARCHAR(50) NOT NULL,
    "valor" DECIMAL(10,2) NOT NULL,
    "fk_userid" INTEGER,

    CONSTRAINT "anuncios_pkey" PRIMARY KEY ("pk_anunid")
);

-- CreateTable
CREATE TABLE "fotos" (
    "pk_fotoid" SERIAL NOT NULL,
    "url" TEXT NOT NULL,
    "fk_anunid" INTEGER,

    CONSTRAINT "fotos_pkey" PRIMARY KEY ("pk_fotoid")
);

-- CreateTable
CREATE TABLE "usuarios" (
    "pk_userid" SERIAL NOT NULL,
    "usuario" VARCHAR(255) NOT NULL,
    "nome" VARCHAR(255) NOT NULL,
    "email" VARCHAR(255) NOT NULL,
    "senha" VARCHAR(255) NOT NULL,

    CONSTRAINT "usuarios_pkey" PRIMARY KEY ("pk_userid")
);

-- CreateIndex
CREATE UNIQUE INDEX "usuarios_usuario_key" ON "usuarios"("usuario");

-- CreateIndex
CREATE UNIQUE INDEX "usuarios_email_key" ON "usuarios"("email");

-- AddForeignKey
ALTER TABLE "anuncios" ADD CONSTRAINT "anuncios_fk_userid_fkey" FOREIGN KEY ("fk_userid") REFERENCES "usuarios"("pk_userid") ON DELETE CASCADE ON UPDATE NO ACTION;

-- AddForeignKey
ALTER TABLE "fotos" ADD CONSTRAINT "fotos_fk_anunid_fkey" FOREIGN KEY ("fk_anunid") REFERENCES "anuncios"("pk_anunid") ON DELETE CASCADE ON UPDATE NO ACTION;
