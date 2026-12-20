export interface LoginFormProps {
  onSuccess?: (message: string) => void
}

export interface LoginCredentials {
  username: string
  password: string
}

export interface UseLoginControllerReturn {
  form: {
    username: string
    password: string
    setUsername: (value: string) => void
    setPassword: (value: string) => void
  }
  handleSubmit: (e: React.FormEvent) => void
  isLoading: boolean
  error: string | null
}
