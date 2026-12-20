'use client'

import { useState, useEffect, useCallback } from 'react'
import { todoService } from '../../api/service'
import type { TodoApiResponse } from '../../api/types'
import type { UseTodoControllerReturn } from '../types'

export function useTodoController(): UseTodoControllerReturn {
  const [todo, setTodo] = useState<TodoApiResponse | null>(null)
  const [isLoading, setIsLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)

  const fetchTodo = useCallback(async () => {
    setIsLoading(true)
    setError(null)

    try {
      const data = await todoService.getTodo(1)
      setTodo(data)
    } catch (err) {
      setError(err instanceof Error ? err.message : 'An error occurred while fetching todo')
    } finally {
      setIsLoading(false)
    }
  }, [])

  useEffect(() => {
    fetchTodo()
  }, [fetchTodo])

  return {
    todo,
    isLoading,
    error,
    refetch: fetchTodo,
  }
}
