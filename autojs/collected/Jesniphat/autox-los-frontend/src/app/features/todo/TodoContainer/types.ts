import type { TodoApiResponse } from '../api/types'

export interface TodoContainerProps {}

export interface UseTodoControllerReturn {
  todo: TodoApiResponse | null
  isLoading: boolean
  error: string | null
  refetch: () => void
}
