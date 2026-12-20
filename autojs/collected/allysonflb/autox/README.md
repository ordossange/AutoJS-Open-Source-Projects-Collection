# AutoX - Plataforma de Anúncios de Veículos 🚗

Uma plataforma moderna e responsiva para compra e venda de veículos, construída com Next.js 14, TypeScript, Tailwind CSS e Prisma.

## ✨ Características

### Design Moderno e Responsivo
- Interface limpa e profissional inspirada em plataformas líderes (Webmotors, iCarros, OLX Autos)
- Totalmente responsivo: funciona perfeitamente em desktop, tablet e mobile
- Componentes reutilizáveis e bem organizados
- Animações suaves e microinterações

### Funcionalidades Principais
- 🏠 **Homepage**: Hero section atraente com veículos em destaque
- 🔍 **Listagem de Veículos**: Grid com filtros avançados e busca
- 📸 **Upload de Imagens**: Suporte para múltiplas fotos via Cloudinary
- 🖼️ **Galeria de Imagens**: Visualização de fotos com navegação e miniaturas
- 📝 **Formulários**: Criação e edição de anúncios com validação
- 💰 **Detalhes do Veículo**: Página completa com todas as informações

### Tecnologias Utilizadas

**Frontend:**
- Next.js 14 (App Router)
- React 18
- TypeScript
- Tailwind CSS
- Lucide React (ícones)

**Backend:**
- Next.js API Routes
- Prisma ORM
- PostgreSQL (Vercel Postgres)

**Serviços Externos:**
- Cloudinary (armazenamento de imagens - free tier)
- Vercel (deploy e hosting)

## 🚀 Começando

### Pré-requisitos

- Node.js 18+ instalado
- npm ou yarn
- Conta no Vercel (para deploy)
- Conta no Cloudinary (para upload de imagens)

### Instalação Local

1. Clone o repositório:
```bash
git clone https://github.com/allysonflb/autox.git
cd autox
```

2. Instale as dependências:
```bash
npm install
```

3. Configure as variáveis de ambiente:
```bash
cp .env.example .env
```

Preencha o arquivo `.env` com suas credenciais:
- `POSTGRES_PRISMA_URL`: URL do banco de dados PostgreSQL
- `NEXT_PUBLIC_CLOUDINARY_CLOUD_NAME`: Nome da sua cloud no Cloudinary
- `CLOUDINARY_API_KEY`: API Key do Cloudinary
- `CLOUDINARY_API_SECRET`: API Secret do Cloudinary
- `NEXT_PUBLIC_CLOUDINARY_UPLOAD_PRESET`: Upload preset configurado no Cloudinary

4. Execute as migrações do banco de dados:
```bash
npx prisma generate
npx prisma db push
```

5. Inicie o servidor de desenvolvimento:
```bash
npm run dev
```

Acesse [http://localhost:3000](http://localhost:3000) no navegador.

## 📁 Estrutura do Projeto

```
autox/
├── prisma/
│   └── schema.prisma          # Schema do banco de dados
├── public/                    # Arquivos estáticos
├── src/
│   ├── app/
│   │   ├── api/              # API Routes
│   │   │   ├── anuncios/     # Listar anúncios
│   │   │   ├── add-post/     # Criar anúncio
│   │   │   └── post/[id]/    # CRUD de anúncio
│   │   ├── anuncios/         # Páginas de anúncios
│   │   │   ├── [id]/         # Detalhes do veículo
│   │   │   └── page.tsx      # Listagem
│   │   ├── criar-anuncio/    # Formulário de criação
│   │   ├── components/       # Componentes legados
│   │   ├── layout.tsx        # Layout raiz
│   │   └── page.tsx          # Homepage
│   ├── components/
│   │   ├── layout/           # Componentes de layout
│   │   │   ├── Navbar.tsx
│   │   │   └── Footer.tsx
│   │   ├── ui/               # Componentes de UI
│   │   │   ├── Button.tsx
│   │   │   ├── Card.tsx
│   │   │   ├── Input.tsx
│   │   │   ├── TextArea.tsx
│   │   │   └── ImageUpload.tsx
│   │   └── vehicle/          # Componentes específicos
│   │       ├── VehicleCard.tsx
│   │       └── VehicleFilters.tsx
│   └── lib/
│       ├── prisma.js         # Cliente Prisma
│       └── cloudinary.ts     # Configuração Cloudinary
├── .env.example              # Exemplo de variáveis de ambiente
├── package.json
└── README.md
```

## 🗄️ Schema do Banco de Dados

### Tabelas

**anuncios** (Anúncios de veículos)
- pk_anunid (PK)
- titulo
- descricao
- marca
- modelo
- ano
- valor
- fk_userid (FK -> usuarios)

**fotos** (Fotos dos veículos)
- pk_fotoid (PK)
- url
- fk_anunid (FK -> anuncios)

**usuarios** (Usuários do sistema)
- pk_userid (PK)
- nome
- email
- senha

## 🎨 Componentes de UI

### Componentes Base
- **Button**: Botão com variantes (primary, secondary, danger, outline)
- **Card**: Container com header, body e footer
- **Input**: Campo de entrada com validação
- **TextArea**: Área de texto com validação
- **ImageUpload**: Upload múltiplo de imagens para Cloudinary

### Componentes de Veículos
- **VehicleCard**: Card de veículo para listagem
- **VehicleFilters**: Filtros e busca de veículos

### Componentes de Layout
- **Navbar**: Navegação responsiva com menu mobile
- **Footer**: Rodapé com links e informações

## 🔧 Configuração do Cloudinary

1. Crie uma conta gratuita em [cloudinary.com](https://cloudinary.com)
2. Acesse o Dashboard e copie o **Cloud Name**
3. Vá em Settings > Security > API Keys e copie **API Key** e **API Secret**
4. Crie um Upload Preset:
   - Settings > Upload > Upload presets
   - Click "Add upload preset"
   - Nome: `autox_preset` (ou outro de sua preferência)
   - Signing Mode: **Unsigned**
5. Adicione as credenciais no arquivo `.env`

## 🚢 Deploy

### Vercel (Recomendado)

1. Faça push do código para o GitHub
2. Importe o projeto no [Vercel](https://vercel.com)
3. Configure as variáveis de ambiente no painel da Vercel
4. Deploy automático a cada push na branch main

### Variáveis de Ambiente no Vercel
Adicione todas as variáveis do `.env.example` nas configurações do projeto:
- Settings > Environment Variables

## 📱 Design Responsivo

O projeto foi desenvolvido com mobile-first approach:
- **Mobile**: < 768px - Interface otimizada para toque
- **Tablet**: 768px - 1024px - Layout adaptado
- **Desktop**: > 1024px - Experiência completa

## 🎯 Roadmap

### Implementado ✅
- [x] Design moderno e responsivo
- [x] Upload de múltiplas imagens
- [x] Filtros e busca de veículos
- [x] CRUD completo de anúncios
- [x] Galeria de imagens com navegação

### Próximos Passos 🚀
- [ ] Autenticação de usuários (Auth.js)
- [ ] Dashboard do usuário
- [ ] Sistema de favoritos
- [ ] Chat entre comprador e vendedor
- [ ] Sistema de avaliações
- [ ] Notificações por email
- [ ] SEO otimizado
- [ ] Progressive Web App (PWA)

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para abrir issues e pull requests.

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.

## 👥 Autor

Desenvolvido por [Allyson](https://github.com/allysonflb)

## 🙏 Agradecimentos

- Next.js Team pela excelente framework
- Vercel pelo hosting gratuito
- Cloudinary pelo armazenamento de imagens

---

**AutoX** - Sua plataforma de confiança para compra e venda de veículos 🚗✨
