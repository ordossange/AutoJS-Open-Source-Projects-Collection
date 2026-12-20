// apps/admin-dashboard/src/app/(dashboard)/overview/page.tsx
// COMPLETE VISUAL REDESIGN: Modern, international-standard admin dashboard overview
// Clean cards, subtle gradients, better hierarchy, premium feel — all functions preserved

'use client';

import { useEffect, useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import { Button } from '@/components/ui/button';
import { dashboardService, DashboardMetrics, SystemHealth, ActivityFeedItem } from '@/services/dashboard.service';
import { useAdminSocket } from '@/hooks/useAdminSocket';
import { formatCurrency, formatRelativeTime } from '@/lib/utils';
import { 
  Users, 
  UserCheck, 
  UserPlus, 
  Shield, 
  Banknote, 
  TrendingUp, 
  AlertTriangle, 
  Activity, 
  Circle, 
  RefreshCw,
  ArrowUpRight,
  ArrowDownRight,
} from 'lucide-react';

export default function OverviewPage() {
  const [metrics, setMetrics] = useState<DashboardMetrics | null>(null);
  const [health, setHealth] = useState<SystemHealth | null>(null);
  const [activity, setActivity] = useState<ActivityFeedItem[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [isRefreshing, setIsRefreshing] = useState(false);

  const { isConnected, events } = useAdminSocket();

  const loadData = async (refresh = false) => {
    if (refresh) setIsRefreshing(true);
    else setIsLoading(true);

    try {
      const [metricsData, healthData, activityData] = await Promise.all([
        dashboardService.getMetrics(),
        dashboardService.getSystemHealth(),
        dashboardService.getActivityFeed(),
      ]);

      setMetrics(metricsData);
      setHealth(healthData);
      setActivity(activityData);
    } catch (error) {
      console.error('Failed to load dashboard data:', error);
    } finally {
      setIsLoading(false);
      setIsRefreshing(false);
    }
  };

  useEffect(() => {
    loadData();
  }, []);

  // WebSocket events are handled in the useAdminSocket hook
  // Real-time updates would be implemented here if needed

  const getHealthColor = (status: string) => {
    switch (status) {
      case 'healthy': return 'text-green-600 bg-green-50';
      case 'warning': return 'text-amber-600 bg-amber-50';
      case 'critical': return 'text-red-600 bg-red-50';
      default: return 'text-gray-600 bg-gray-50';
    }
  };

  const statCards = [
    {
      title: 'Total Users',
      value: metrics?.totalUsers ?? 0,
      change: metrics?.totalUsersChange ?? 0,
      icon: Users,
      color: 'from-blue-500 to-blue-600',
    },
    {
      title: 'Active Users',
      value: metrics?.activeUsersNow ?? 0,
      change: 0, // No change data available
      icon: UserCheck,
      color: 'from-emerald-500 to-emerald-600',
    },
    {
      title: 'Active Today',
      value: metrics?.activeUsersToday ?? 0,
      change: 0, // No change data available
      icon: UserPlus,
      color: 'from-indigo-500 to-indigo-600',
    },
    {
      title: 'Active Escrows',
      value: metrics?.activeEscrows ?? 0,
      change: metrics?.activeEscrowsChange ?? 0,
      icon: Shield,
      color: 'from-purple-500 to-purple-600',
    },
    {
      title: 'Pending Disputes',
      value: metrics?.pendingDisputes ?? 0,
      change: metrics?.pendingDisputesChange ?? 0,
      icon: AlertTriangle,
      color: 'from-amber-500 to-amber-600',
    },
    {
      title: 'Monthly Growth',
      value: metrics?.monthlyGrowth ?? 0,
      change: 0,
      icon: TrendingUp,
      format: 'percentage',
      color: 'from-pink-500 to-pink-600',
    },
  ];

  if (isLoading) {
    return (
      <div className="flex items-center justify-center h-96">
        <RefreshCw className="w-8 h-8 text-primary animate-spin" />
      </div>
    );
  }

  return (
    <div className="space-y-6">
      {/* Header */}
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold text-gray-900">Dashboard Overview</h1>
          <p className="text-gray-500 mt-1">Real-time system metrics and activity</p>
        </div>
        <Button
          onClick={() => loadData(true)}
          disabled={isRefreshing}
          variant="outline"
          size="sm"
        >
          <RefreshCw className={`w-4 h-4 mr-2 ${isRefreshing ? 'animate-spin' : ''}`} />
          Refresh
        </Button>
      </div>

      {/* Stats Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {statCards.map((stat) => (
          <Card key={stat.title} className="overflow-hidden hover:shadow-lg transition-shadow">
            <CardHeader className="pb-4">
              <div className="flex items-center justify-between">
                <CardTitle className="text-sm font-medium text-gray-600">
                  {stat.title}
                </CardTitle>
                <div className={`p-2 rounded-lg bg-gradient-to-br ${stat.color}`}>
                  <stat.icon className="w-5 h-5 text-white" />
                </div>
              </div>
            </CardHeader>
            <CardContent>
              <div className="text-3xl font-bold text-gray-900">
                {stat.format === 'currency'
                  ? formatCurrency(stat.value)
                  : stat.format === 'percentage'
                  ? `${stat.value}%`
                  : stat.value.toLocaleString()
                }
              </div>
              <div className="flex items-center mt-2">
                {stat.change > 0 ? (
                  <ArrowUpRight className="w-4 h-4 text-green-600 mr-1" />
                ) : stat.change < 0 ? (
                  <ArrowDownRight className="w-4 h-4 text-red-600 mr-1" />
                ) : null}
                <span className={`text-sm font-medium ${
                  stat.change > 0 ? 'text-green-600' : stat.change < 0 ? 'text-red-600' : 'text-gray-500'
                }`}>
                  {Math.abs(stat.change)}%
                </span>
                <span className="text-sm text-gray-500 ml-2">vs last period</span>
              </div>
            </CardContent>
          </Card>
        ))}
      </div>

      {/* System Health + Activity */}
      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        {/* System Health */}
        <Card className="lg:col-span-1">
          <CardHeader>
            <CardTitle className="flex items-center gap-2">
              <Activity className="w-5 h-5" />
              System Health
            </CardTitle>
          </CardHeader>
          <CardContent className="space-y-4">
            {health && (
              <>
                <div className="flex items-center justify-between">
                  <span className="text-sm text-gray-600">API Status</span>
                  <Badge variant={health.status === 'healthy' ? 'default' : 'destructive'}>
                    {health.status === 'healthy' ? 'Online' : health.status === 'degraded' ? 'Degraded' : 'Offline'}
                  </Badge>
                </div>
                <div className="flex items-center justify-between">
                  <span className="text-sm text-gray-600">Database</span>
                  <Badge variant={health.apiLatency < 500 ? 'default' : 'destructive'}>
                    {health.apiLatency < 500 ? 'Connected' : 'Error'}
                  </Badge>
                </div>
                <div className="flex items-center justify-between">
                  <span className="text-sm text-gray-600">Socket Connection</span>
                  <div className="flex items-center gap-2">
                    <Circle 
                      className={`w-3 h-3 ${isConnected ? 'text-green-500 fill-green-500' : 'text-gray-400'}`} 
                    />
                    <span className="text-sm">{isConnected ? 'Connected' : 'Disconnected'}</span>
                  </div>
                </div>
                {health.uptime && (
                  <div className="pt-4 border-t">
                    <span className="text-sm text-gray-600">Uptime</span>
                    <p className="text-2xl font-bold text-gray-900 mt-1">
                      {health.uptime.toFixed(2)}%
                    </p>
                  </div>
                )}
              </>
            )}
          </CardContent>
        </Card>

        {/* Recent Activity */}
        <Card className="lg:col-span-2">
          <CardHeader>
            <CardTitle className="flex items-center justify-between">
              <div className="flex items-center gap-2">
                <Activity className="w-5 h-5" />
                Recent Activity
              </div>
              {activity.length > 0 && (
                <Badge variant="secondary">{activity.length} new</Badge>
              )}
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="space-y-4 max-h-96 overflow-y-auto">
              {activity.length === 0 ? (
                <div className="text-center py-8 text-gray-500">
                  <Activity className="w-12 h-12 mx-auto mb-4 text-gray-300" />
                  <p>No recent activity</p>
                </div>
              ) : (
                activity.slice(0, 10).map((item, index) => (
                  <div 
                    key={item.id} 
                    className={`flex gap-4 pb-4 border-b last:border-0 ${
                      index < 3 ? 'animate-in fade-in slide-in-from-bottom-4 duration-500' : ''
                    }`}
                  >
                    <div className={`w-10 h-10 rounded-full flex items-center justify-center flex-shrink-0 ${
                      index < 3 ? 'bg-primary/10' : 'bg-gray-100'
                    }`}>
                      <AlertTriangle className={`w-5 h-5 ${index < 3 ? 'text-primary' : 'text-gray-400'}`} />
                    </div>
                    <div className="flex-1 min-w-0">
                      <p className="text-sm font-medium text-gray-900">{item.title}</p>
                      <p className="text-sm text-gray-600 mt-1 line-clamp-2">{item.description}</p>
                      <p className="text-xs text-gray-400 mt-2">{formatRelativeTime(item.timestamp)}</p>
                    </div>
                  </div>
                ))
              )}
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  );
}