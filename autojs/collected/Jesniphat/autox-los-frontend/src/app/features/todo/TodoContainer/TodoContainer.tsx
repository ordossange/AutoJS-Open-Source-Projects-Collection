'use client'

import { useTodoController } from './hooks/useTodoController'
import { TodoCard } from '../components/TodoCard'
import { TodoHeader } from '../components/TodoHeader'
import type { TodoContainerProps } from './types'

export function TodoContainer({}: TodoContainerProps) {
  const { todo, isLoading, error, refetch } = useTodoController()

  return (
    <div className="space-y-6">
      <TodoHeader onRefresh={refetch} isLoading={isLoading} />

      {isLoading && !todo ? (
        <div className="bg-white rounded-lg shadow-md p-6">
          <div className="animate-pulse space-y-4">
            <div className="h-4 bg-gray-200 rounded w-1/4" />
            <div className="h-6 bg-gray-200 rounded w-3/4" />
            <div className="h-4 bg-gray-200 rounded w-1/2" />
          </div>
        </div>
      ) : error ? (
        <div className="bg-red-50 border border-red-200 rounded-lg p-6">
          <div className="flex items-center gap-3">
            <svg
              className="w-6 h-6 text-red-500"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                strokeLinecap="round"
                strokeLinejoin="round"
                strokeWidth={2}
                d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"
              />
            </svg>
            <div>
              <h3 className="text-red-800 font-medium">Error loading todo</h3>
              <p className="text-red-600 text-sm">{error}</p>
            </div>
          </div>
        </div>
      ) : todo ? (
        <TodoCard
          id={todo.id}
          userId={todo.userId}
          title={todo.title}
          completed={todo.completed}
        />
      ) : null}
    </div>
  )
}
