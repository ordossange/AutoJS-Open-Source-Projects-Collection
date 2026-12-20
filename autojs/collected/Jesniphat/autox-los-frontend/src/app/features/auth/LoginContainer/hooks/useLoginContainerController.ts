'use client'

import { useEffect, useCallback } from 'react'
import { useRouter } from 'next/navigation'
import { useAuth } from '@/context/AuthContext'
import type { LoginContainerProps, UseLoginContainerControllerReturn } from '../types'

export function useLoginContainerController({
  redirectTo = '/dashboard'
}: LoginContainerProps): UseLoginContainerControllerReturn {
  const { isAuthenticated, isLoading } = useAuth()
  const router = useRouter()

  useEffect(() => {
    if (!isLoading && isAuthenticated) {
      router.push(redirectTo)
    }
  }, [isAuthenticated, isLoading, router, redirectTo])

  const shouldRender = !isLoading && !isAuthenticated

  // Callback function ที่จะถูกเรียกหลัง login สำเร็จ
  const handleLoginSuccess = useCallback((message: string) => {
    // ตัวอย่าง: showToast, analytics tracking, etc.
    console.log(message)
  }, [])

  return {
    isLoading,
    shouldRender,
    handleLoginSuccess,
  }
}
