export interface LoginContainerProps {
  redirectTo?: string
}

export interface UseLoginContainerControllerReturn {
  isLoading: boolean
  shouldRender: boolean
  handleLoginSuccess: (message: string) => void
}
