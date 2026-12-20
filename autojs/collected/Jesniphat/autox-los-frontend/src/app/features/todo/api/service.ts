import apiClient from '@/services/axios'
import type { TodoApiResponse } from './types'

export const todoService = {
  getTodo: async (id: number): Promise<TodoApiResponse> => {
    const response = await apiClient.get<TodoApiResponse>(`/todos/${id}`)
    return response.data
  },
}
