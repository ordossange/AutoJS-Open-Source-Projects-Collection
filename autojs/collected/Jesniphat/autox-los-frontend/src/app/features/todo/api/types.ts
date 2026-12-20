// API Response types
export interface TodoApiResponse {
  userId: number
  id: number
  title: string
  completed: boolean
}

// API Request types (if needed in the future)
export interface GetTodoParams {
  id: number
}
