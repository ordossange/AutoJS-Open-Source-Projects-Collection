// apps/admin-dashboard/src/app/(dashboard)/analytics/page.tsx
// COMPLETE VISUAL REDESIGN: Premium analytics dashboard — international SaaS standard
// Modern cards, interactive charts, top performers, clean tables — uniform with finance/overview

'use client';

import { useEffect, useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import {
  LineChart,
  Line,
  BarChart,
  Bar,
  PieChart,
  Pie,
  Cell,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  Legend,
  ResponsiveContainer,
} from 'recharts';
import { analyticsService, AnalyticsOverview, ChartData, TopUser } from '@/services/analytics.service';
import { formatCurrency } from '@/lib/utils';
import {
  TrendingUp,
  TrendingDown,
  Banknote,
  Users,
  Shield,
  Scale,
  Download,
  Calendar,
  ArrowUpRight,
  ArrowDownRight,
  Wallet,
  CreditCard,
  Activity,
} from 'lucide-react';

const COLORS = ['#3b82f6', '#10b981', '#f59e0b', '#ef4444', '#8b5cf6', '#ec4899'];

export default function AnalyticsPage() {
  const [overview, setOverview] = useState<AnalyticsOverview | null>(null);
  const [volumeChart, setVolumeChart] = useState<ChartData[]>([]);
  const [growthChart, setGrowthChart] = useState<ChartData[]>([]);
  const [topUsers, setTopUsers] = useState<TopUser[]>([]);
  const [paymentMethods, setPaymentMethods] = useState<any[]>([]);
  const [period, setPeriod] = useState<'7d' | '30d' | '90d'>('30d');
  const [isLoading, setIsLoading] = useState(true);

  const loadData = async () => {
    setIsLoading(true);
    try {
      const days = period === '7d' ? 7 : period === '30d' ? 30 : 90;
      const [overviewData, volumeData, growthData, usersData, methodsData] = await Promise.all([
        analyticsService.getOverview(),
        analyticsService.getTransactionVolumeChart(days),
        analyticsService.getUserGrowthChart(days),
        analyticsService.getTopUsers(),
        analyticsService.getPaymentMethods(),
      ]);
      setOverview(overviewData);
      setVolumeChart(volumeData);
      setGrowthChart(growthData);
      setTopUsers(usersData);
      setPaymentMethods(methodsData);
    } catch (error) {
      console.error('Failed to load analytics:', error);
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    loadData();
  }, [period]);

  const metricCards = [
    {
      title: 'Total Volume',
      value: parseFloat(overview?.transactions.totalVolume || '0'),
      change: 0, // No change data available
      icon: Banknote,
      color: 'from-blue-500 to-blue-600',
    },
    {
      title: 'Active Users',
      value: overview?.users.active || 0,
      change: 0, // No change data available
      icon: Users,
      color: 'from-emerald-500 to-emerald-600',
    },
    {
      title: 'Escrow Count',
      value: overview?.escrows.total || 0,
      change: 0, // No change data available
      icon: Shield,
      color: 'from-purple-500 to-purple-600',
    },
    {
      title: 'Dispute Rate',
      value: parseFloat(overview?.disputes.disputeRate || '0'),
      change: 0, // No change data available
      icon: Scale,
      color: 'from-amber-500 to-amber-600',
      format: 'percent',
    },
  ];

  if (isLoading) {
    return (
      <div className="flex items-center justify-center h-96">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary mx-auto mb-4"></div>
          <p className="text-gray-500">Loading analytics...</p>
        </div>
      </div>
    );
  }

  return (
    <div className="space-y-6">
      {/* Header */}
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold text-gray-900">Analytics Dashboard</h1>
          <p className="text-gray-500 mt-1">Platform performance and user behavior insights</p>
        </div>
        <div className="flex items-center gap-3">
          <Select value={period} onValueChange={(v) => setPeriod(v as any)}>
            <SelectTrigger className="w-40">
              <SelectValue />
            </SelectTrigger>
            <SelectContent>
              <SelectItem value="7d">Last 7 days</SelectItem>
              <SelectItem value="30d">Last 30 days</SelectItem>
              <SelectItem value="90d">Last 90 days</SelectItem>
            </SelectContent>
          </Select>
          <Button variant="outline" size="sm">
            <Download className="w-4 h-4 mr-2" />
            Export
          </Button>
        </div>
      </div>

      {/* Key Metrics */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        {metricCards.map((metric) => (
          <Card key={metric.title} className="overflow-hidden hover:shadow-lg transition-shadow">
            <CardHeader className="pb-4">
              <div className="flex items-center justify-between">
                <CardTitle className="text-sm font-medium text-gray-600">
                  {metric.title}
                </CardTitle>
                <div className={`p-3 rounded-lg bg-gradient-to-br ${metric.color}`}>
                  <metric.icon className="w-6 h-6 text-white" />
                </div>
              </div>
            </CardHeader>
            <CardContent>
              <div className="text-3xl font-bold text-gray-900">
                {metric.format === 'percent' 
                  ? `${metric.value.toFixed(2)}%`
                  : formatCurrency(metric.value)
                }
              </div>
              <div className="flex items-center mt-3">
                {metric.change > 0 ? (
                  <ArrowUpRight className="w-4 h-4 text-green-600 mr-1" />
                ) : metric.change < 0 ? (
                  <ArrowDownRight className="w-4 h-4 text-red-600 mr-1" />
                ) : null}
                <span className={`text-sm font-medium ${
                  metric.change > 0 ? 'text-green-600' : metric.change < 0 ? 'text-red-600' : 'text-gray-500'
                }`}>
                  {Math.abs(metric.change)}%
                </span>
                <span className="text-sm text-gray-500 ml-2">vs previous period</span>
              </div>
            </CardContent>
          </Card>
        ))}
      </div>

      {/* Charts Row */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        {/* Volume Chart */}
        <Card>
          <CardHeader>
            <CardTitle className="flex items-center justify-between">
              Transaction Volume
              <Wallet className="w-5 h-5 text-gray-500" />
            </CardTitle>
          </CardHeader>
          <CardContent>
            <ResponsiveContainer width="100%" height={350}>
              <LineChart data={volumeChart}>
                <CartesianGrid strokeDasharray="3 3" stroke="#e5e7eb" />
                <XAxis dataKey="date" stroke="#6b7280" fontSize={12} />
                <YAxis stroke="#6b7280" fontSize={12} tickFormatter={(v) => formatCurrency(v || 0)} />
                <Tooltip formatter={(v: number) => formatCurrency(v || 0)} />
                <Legend />
                <Line type="monotone" dataKey="totalVolume" stroke="#3b82f6" strokeWidth={3} dot={{ r: 5 }} name="Volume" />
              </LineChart>
            </ResponsiveContainer>
          </CardContent>
        </Card>

        {/* Growth Chart */}
        <Card>
          <CardHeader>
            <CardTitle className="flex items-center justify-between">
              User Growth
              <Activity className="w-5 h-5 text-gray-500" />
            </CardTitle>
          </CardHeader>
          <CardContent>
            <ResponsiveContainer width="100%" height={350}>
              <BarChart data={growthChart}>
                <CartesianGrid strokeDasharray="3 3" stroke="#e5e7eb" />
                <XAxis dataKey="date" stroke="#6b7280" fontSize={12} />
                <YAxis stroke="#6b7280" fontSize={12} />
                <Tooltip />
                <Legend />
                <Bar dataKey="users" fill="#10b981" name="New Users" />
                <Bar dataKey="active" fill="#3b82f6" name="Active Users" />
              </BarChart>
            </ResponsiveContainer>
          </CardContent>
        </Card>
      </div>

      {/* Bottom Row */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        {/* Top Users */}
        <Card>
          <CardHeader>
            <CardTitle>Top Users by Volume</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="space-y-4">
              {topUsers.map((user, index) => (
                <div key={user.userId} className="flex items-center justify-between p-4 rounded-lg bg-gray-50 hover:bg-gray-100 transition-colors">
                  <div className="flex items-center gap-4">
                    <div className="flex items-center justify-center w-10 h-10 rounded-full bg-gradient-to-br from-indigo-500 to-purple-600 text-white font-bold">
                      {index + 1}
                    </div>
                    <div>
                      <p className="font-medium">{user.user?.firstName} {user.user?.lastName}</p>
                      <p className="text-sm text-gray-500">{user.user?.email}</p>
                    </div>
                  </div>
                  <div className="text-right">
                    <p className="font-semibold">{formatCurrency(user.totalVolume || 0)}</p>
                    <p className="text-sm text-gray-500">{user.transactionCount} transactions</p>
                  </div>
                </div>
              ))}
            </div>
          </CardContent>
        </Card>

        {/* Payment Methods */}
        <Card>
          <CardHeader>
            <CardTitle>Payment Methods Distribution</CardTitle>
          </CardHeader>
          <CardContent>
            <ResponsiveContainer width="100%" height={300}>
              <PieChart>
                <Pie
                  data={paymentMethods}
                  cx="50%"
                  cy="50%"
                  labelLine={false}
                  label={({ method, percent }) => `${method} ${((percent || 0) * 100).toFixed(0)}%`}
                  outerRadius={100}
                  fill="#8884d8"
                  dataKey="volume"
                >
                  {paymentMethods.map((entry, index) => (
                    <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
                  ))}
                </Pie>
                <Tooltip formatter={(v: number) => formatCurrency(v || 0)} />
              </PieChart>
            </ResponsiveContainer>
          </CardContent>
        </Card>
      </div>
    </div>
  );
}