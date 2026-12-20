export interface UserListContainerProps {}

export interface UserData {
  id: string
  name: string
  email: string
  role: string
  status: 'active' | 'inactive'
  createdAt: string
}

export interface UseUserListControllerReturn {
  users: UserData[]
  isLoading: boolean
  searchQuery: string
  setSearchQuery: (query: string) => void
}
