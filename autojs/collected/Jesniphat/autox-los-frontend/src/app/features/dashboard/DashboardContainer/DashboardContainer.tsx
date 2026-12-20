'use client'

import { useDashboardController } from './hooks/useDashboardController'
import { DashboardHeader } from '../components/DashboardHeader'
import { StatsCard } from '../components/StatsCard'
import type { DashboardContainerProps } from './types'

export function DashboardContainer({}: DashboardContainerProps) {
  const { user, stats, isLoading } = useDashboardController()

  return (
    <div className="space-y-6">
      <DashboardHeader userName={user?.name || 'User'} />

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        {isLoading ? (
          <>
            {[1, 2, 3, 4].map((i) => (
              <div key={i} className="animate-pulse bg-gray-200 rounded-lg h-32" />
            ))}
          </>
        ) : (
          stats.map((stat) => (
            <StatsCard
              key={stat.title}
              title={stat.title}
              value={stat.value}
              icon={stat.icon}
              trend={stat.trend}
            />
          ))
        )}
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        <div className="bg-white rounded-lg shadow p-6">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Recent Activity</h3>
          <div className="space-y-4">
            <p className="text-gray-500">No recent activity</p>
          </div>
        </div>

        <div className="bg-white rounded-lg shadow p-6">
          <h3 className="text-lg font-semibold text-gray-900 mb-4">Quick Actions</h3>
          <div className="grid grid-cols-2 gap-4">
            <button className="p-4 border border-gray-200 rounded-lg hover:bg-gray-50 text-left">
              <span className="text-2xl mb-2 block">📝</span>
              <span className="text-sm font-medium">New Application</span>
            </button>
            <button className="p-4 border border-gray-200 rounded-lg hover:bg-gray-50 text-left">
              <span className="text-2xl mb-2 block">👥</span>
              <span className="text-sm font-medium">Manage Users</span>
            </button>
            <button className="p-4 border border-gray-200 rounded-lg hover:bg-gray-50 text-left">
              <span className="text-2xl mb-2 block">📊</span>
              <span className="text-sm font-medium">View Reports</span>
            </button>
            <button className="p-4 border border-gray-200 rounded-lg hover:bg-gray-50 text-left">
              <span className="text-2xl mb-2 block">⚙️</span>
              <span className="text-sm font-medium">Settings</span>
            </button>
          </div>
        </div>
      </div>
    </div>
  )
}
