'use client'

import { LoginForm } from '../LoginForm/LoginForm'
import { useLoginContainerController } from './hooks/useLoginContainerController'
import type { LoginContainerProps } from './types'

export function LoginContainer({ redirectTo }: LoginContainerProps) {
  const { isLoading, shouldRender, handleLoginSuccess } = useLoginContainerController({ redirectTo })

  if (isLoading) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-gray-100">
        <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-blue-600"></div>
      </div>
    )
  }

  if (!shouldRender) {
    return null
  }

  return (
    <div className="min-h-screen flex items-center justify-center bg-gradient-to-br from-blue-500 to-purple-600">
      <LoginForm onSuccess={handleLoginSuccess} />
    </div>
  )
}
