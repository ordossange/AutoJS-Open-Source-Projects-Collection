'use client'

import { useState } from 'react'
import { useRouter } from 'next/navigation'
import { useAuth } from '@/context/AuthContext'
import type { LoginFormProps, UseLoginControllerReturn } from '../types'

export function useLoginController({ onSuccess }: LoginFormProps): UseLoginControllerReturn {
  const router = useRouter()
  const { login } = useAuth()
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [isLoading, setIsLoading] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setIsLoading(true)
    setError(null)

    try {
      // Simple auth simulation - replace with actual API call
      if (username === 'admin' && password === 'admin') {
        login({
          id: '1',
          username,
          name: 'Admin User',
          role: 'admin',
        })
        onSuccess?.('Login successful! Welcome!')
        router.push('/dashboard')
      } else {
        throw new Error('Invalid username or password')
      }
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Login failed')
    } finally {
      setIsLoading(false)
    }
  }

  return {
    form: {
      username,
      password,
      setUsername,
      setPassword,
    },
    handleSubmit,
    isLoading,
    error,
  }
}
