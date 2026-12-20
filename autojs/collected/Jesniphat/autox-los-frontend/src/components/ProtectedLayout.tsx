'use client'

import { AuthGuard } from './AuthGuard'
import { Sidebar } from './Sidebar'

interface ProtectedLayoutProps {
  children: React.ReactNode
}

export function ProtectedLayout({ children }: ProtectedLayoutProps) {
  return (
    <AuthGuard>
      <div className="flex min-h-screen bg-gray-100">
        <Sidebar />
        <main className="flex-1 p-8">
          {children}
        </main>
      </div>
    </AuthGuard>
  )
}
