interface TodoHeaderProps {
  onRefresh: () => void
  isLoading: boolean
}

export function TodoHeader({ onRefresh, isLoading }: TodoHeaderProps) {
  return (
    <div className="flex items-center justify-between">
      <div>
        <h1 className="text-2xl font-bold text-gray-900">Todo Detail</h1>
        <p className="text-gray-600 mt-1">
          Fetched from JSONPlaceholder API
        </p>
      </div>
      <button
        onClick={onRefresh}
        disabled={isLoading}
        className="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed flex items-center gap-2"
      >
        <svg
          className={`w-4 h-4 ${isLoading ? 'animate-spin' : ''}`}
          fill="none"
          stroke="currentColor"
          viewBox="0 0 24 24"
        >
          <path
            strokeLinecap="round"
            strokeLinejoin="round"
            strokeWidth={2}
            d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15"
          />
        </svg>
        {isLoading ? 'Loading...' : 'Refresh'}
      </button>
    </div>
  )
}
