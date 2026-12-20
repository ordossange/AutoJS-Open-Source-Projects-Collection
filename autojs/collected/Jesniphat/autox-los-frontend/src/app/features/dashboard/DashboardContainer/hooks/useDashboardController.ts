'use client'

import { useAuth } from '@/context/AuthContext'
import type { UseDashboardControllerReturn, DashboardStat } from '../types'

export function useDashboardController(): UseDashboardControllerReturn {
  const { user } = useAuth()

  // Mock stats - in real app, this would come from an API
  const stats: DashboardStat[] = [
    {
      title: 'Total Applications',
      value: '1,234',
      icon: '📋',
      trend: { value: '+12%', direction: 'up' },
    },
    {
      title: 'Pending Review',
      value: '56',
      icon: '⏳',
      trend: { value: '-5%', direction: 'down' },
    },
    {
      title: 'Approved Today',
      value: '23',
      icon: '✅',
      trend: { value: '+8%', direction: 'up' },
    },
    {
      title: 'Active Users',
      value: '89',
      icon: '👥',
      trend: { value: '+3%', direction: 'up' },
    },
  ]

  return {
    user,
    stats,
    isLoading: false,
  }
}
