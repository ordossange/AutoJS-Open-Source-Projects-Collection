'use client'

import { useState, useMemo } from 'react'
import type { UseUserListControllerReturn, UserData } from '../types'

// Mock data - replace with API call
const mockUsers: UserData[] = [
  {
    id: '1',
    name: 'John Doe',
    email: 'john.doe@example.com',
    role: 'Admin',
    status: 'active',
    createdAt: '2025-01-15',
  },
  {
    id: '2',
    name: 'Jane Smith',
    email: 'jane.smith@example.com',
    role: 'User',
    status: 'active',
    createdAt: '2025-01-20',
  },
  {
    id: '3',
    name: 'Bob Johnson',
    email: 'bob.johnson@example.com',
    role: 'User',
    status: 'inactive',
    createdAt: '2025-02-01',
  },
  {
    id: '4',
    name: 'Alice Williams',
    email: 'alice.williams@example.com',
    role: 'Manager',
    status: 'active',
    createdAt: '2025-02-05',
  },
]

export function useUserListController(): UseUserListControllerReturn {
  const [searchQuery, setSearchQuery] = useState('')

  const users = useMemo(() => {
    if (!searchQuery) return mockUsers
    const query = searchQuery.toLowerCase()
    return mockUsers.filter(
      (user) =>
        user.name.toLowerCase().includes(query) ||
        user.email.toLowerCase().includes(query) ||
        user.role.toLowerCase().includes(query)
    )
  }, [searchQuery])

  return {
    users,
    isLoading: false,
    searchQuery,
    setSearchQuery,
  }
}
