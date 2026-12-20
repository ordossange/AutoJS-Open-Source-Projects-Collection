'use client'

import { useUserListController } from './hooks/useUserListController'
import { UserCard } from '../components/UserCard'
import { UserListHeader } from '../components/UserListHeader'
import type { UserListContainerProps } from './types'

export function UserListContainer({}: UserListContainerProps) {
  const { users, isLoading, searchQuery, setSearchQuery } = useUserListController()

  return (
    <div className="space-y-6">
      <UserListHeader
        searchQuery={searchQuery}
        onSearchChange={setSearchQuery}
      />

      <div className="bg-white rounded-lg shadow overflow-hidden">
        {isLoading ? (
          <div className="p-6">
            <div className="animate-pulse space-y-4">
              {[1, 2, 3].map((i) => (
                <div key={i} className="h-16 bg-gray-200 rounded" />
              ))}
            </div>
          </div>
        ) : users.length === 0 ? (
          <div className="p-6 text-center text-gray-500">
            No users found
          </div>
        ) : (
          <div className="divide-y divide-gray-200">
            {users.map((user) => (
              <UserCard key={user.id} user={user} />
            ))}
          </div>
        )}
      </div>
    </div>
  )
}
