'use client';

import { ArrowLeft } from 'lucide-react';
import Link from 'next/link';
import { useRouter } from 'next/navigation';

import ShopForm from '@/components/shop/ShopForm';

export default function AddShopPage() {
  const router = useRouter();

  return (
    <div className="px-4 py-5 sm:px-6">
      <Link
        href="/shops"
        className="inline-flex min-h-11 items-center gap-2 rounded-control text-sm font-semibold text-muted hover:text-foreground focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus"
      >
        <ArrowLeft aria-hidden="true" className="h-4 w-4" />
        返回店铺
      </Link>
      <header className="border-b border-border pb-4 pt-2">
        <h1 className="text-xl font-bold">添加店铺</h1>
      </header>
      <div className="py-5">
        <ShopForm
          onSaved={(shop) => router.replace(`/shops/detail?id=${encodeURIComponent(shop.id)}`)}
        />
      </div>
    </div>
  );
}
