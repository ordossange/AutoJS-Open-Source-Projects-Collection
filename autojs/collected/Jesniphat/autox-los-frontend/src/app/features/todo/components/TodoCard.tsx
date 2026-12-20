interface TodoCardProps {
  id: number
  userId: number
  title: string
  completed: boolean
}

export function TodoCard({ id, userId, title, completed }: TodoCardProps) {
  return (
    <div className="bg-white rounded-lg shadow-md p-6 space-y-4">
      <div className="flex items-center justify-between">
        <span className="text-sm font-medium text-gray-500">Todo #{id}</span>
        <span
          className={`px-3 py-1 rounded-full text-sm font-medium ${
            completed
              ? 'bg-green-100 text-green-800'
              : 'bg-yellow-100 text-yellow-800'
          }`}
        >
          {completed ? 'Completed' : 'Pending'}
        </span>
      </div>

      <h2 className="text-xl font-semibold text-gray-900">{title}</h2>

      <div className="flex items-center text-sm text-gray-500">
        <svg
          className="w-4 h-4 mr-2"
          fill="none"
          stroke="currentColor"
          viewBox="0 0 24 24"
        >
          <path
            strokeLinecap="round"
            strokeLinejoin="round"
            strokeWidth={2}
            d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"
          />
        </svg>
        User ID: {userId}
      </div>
    </div>
  )
}
