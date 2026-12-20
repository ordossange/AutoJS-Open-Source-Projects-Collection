import { User } from '@/context/AuthContext'

export interface DashboardContainerProps {
  initialFilters?: {
    dateRange?: DateRange
  }
}

export interface DateRange {
  start: Date
  end: Date
}

export interface DashboardStat {
  title: string
  value: string
  icon: string
  trend?: {
    value: string
    direction: 'up' | 'down'
  }
}

export interface UseDashboardControllerReturn {
  user: User | null
  stats: DashboardStat[]
  isLoading: boolean
}
