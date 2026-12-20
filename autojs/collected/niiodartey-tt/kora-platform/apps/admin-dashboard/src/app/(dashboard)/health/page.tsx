// apps/admin-dashboard/src/app/(dashboard)/health/page.tsx
// COMPLETE VISUAL REDESIGN: Premium system health page — international SaaS standard
// Uniform with other dashboard pages, modern cards, status indicators, error table

'use client';

import { useEffect, useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import { Button } from '@/components/ui/button';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { healthService, SystemHealth, SystemError } from '@/services/health.service';
import { formatDate, formatRelativeTime } from '@/lib/utils';
import {
  Activity,
  Database,
  Server,
  AlertTriangle,
  CheckCircle,
  XCircle,
  RefreshCw,
  Clock,
  Zap,
  Shield,
  Cpu,
  HardDrive,
} from 'lucide-react';
import { toast } from 'sonner';

export default function HealthPage() {
  const [health, setHealth] = useState<SystemHealth | null>(null);
  const [errors, setErrors] = useState<SystemError[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [autoRefresh, setAutoRefresh] = useState(true);

  const loadData = async () => {
    setIsLoading(true);
    try {
      const [healthData, errorsData] = await Promise.all([
        healthService.getSystemHealth(),
        healthService.getRecentErrors(),
      ]);
      setHealth(healthData);
      setErrors(errorsData);
    } catch (error) {
      console.error('Failed to load health data:', error);
      toast.error('Failed to load system health');
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    loadData();

    if (autoRefresh) {
      const interval = setInterval(loadData, 30000); // Every 30s
      return () => clearInterval(interval);
    }
  }, [autoRefresh]);

  const getStatusConfig = (status: boolean) => ({
    badge: status ? 'default' : 'destructive',
    icon: status ? CheckCircle : XCircle,
    color: status ? 'text-green-600' : 'text-red-600',
    bg: status ? 'bg-green-50' : 'bg-red-50',
  });

  const services = [
    { name: 'API Server', key: 'api', icon: Server },
    { name: 'Database', key: 'database', icon: Database },
    { name: 'Cache', key: 'cache', icon: Cpu },
    { name: 'Queue', key: 'queue', icon: Activity },
    { name: 'Storage', key: 'storage', icon: HardDrive },
    { name: 'Socket Server', key: 'socket', icon: Zap },
  ];

  if (isLoading) {
    return (
      <div className="flex items-center justify-center h-96">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary mx-auto mb-4"></div>
          <p className="text-gray-500">Loading system health...</p>
        </div>
      </div>
    );
  }

  return (
    <div className="space-y-6">
      {/* Header */}
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold text-gray-900">System Health</h1>
          <p className="text-gray-500 mt-1">Real-time monitoring of platform services</p>
        </div>
        <div className="flex items-center gap-3">
          <Button
            variant={autoRefresh ? 'default' : 'outline'}
            size="sm"
            onClick={() => setAutoRefresh(!autoRefresh)}
          >
            <RefreshCw className={`w-4 h-4 mr-2 ${autoRefresh ? 'animate-spin' : ''}`} />
            Auto Refresh
          </Button>
          <Button variant="outline" size="sm" onClick={loadData}>
            <RefreshCw className="w-4 h-4 mr-2" />
            Refresh Now
          </Button>
        </div>
      </div>

      {/* Overall Status */}
      <Card className="overflow-hidden">
        <CardHeader className="bg-gradient-to-br from-gray-50 to-gray-100">
          <CardTitle className="flex items-center justify-between">
            <div className="flex items-center gap-3">
              <Shield className="w-6 h-6" />
              Platform Status
            </div>
            <Badge variant={health?.overall ? 'default' : 'destructive'} className="text-lg px-6 py-2">
              {health?.overall ? 'OPERATIONAL' : 'DEGRADED'}
            </Badge>
          </CardTitle>
        </CardHeader>
        <CardContent className="pt-6">
          <div className="grid grid-cols-2 md:grid-cols-4 gap-6">
            <div className="text-center">
              <p className="text-4xl font-bold text-gray-900">{health?.uptime ? parseFloat(health.uptime.toString()).toFixed(2) : '0'}%</p>
              <p className="text-sm text-gray-600 mt-2">Uptime (30d)</p>
            </div>
            <div className="text-center">
              <p className="text-4xl font-bold text-gray-900">{health?.responseTime || 0}ms</p>
              <p className="text-sm text-gray-600 mt-2">Avg Response Time</p>
            </div>
            <div className="text-center">
              <p className="text-4xl font-bold text-gray-900">{health?.activeConnections || 0}</p>
              <p className="text-sm text-gray-600 mt-2">Active Connections</p>
            </div>
            <div className="text-center">
              <p className="text-4xl font-bold text-gray-900">{health?.errorRate?.toFixed(2) || '0'}%</p>
              <p className="text-sm text-gray-600 mt-2">Error Rate</p>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* Services Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {services.map((service) => {
          const status = health?.services?.[service.key as keyof typeof health.services] ?? false;
          const config = getStatusConfig(status);
          const Icon = service.icon;

          return (
            <Card key={service.key} className="hover:shadow-md transition-shadow">
              <CardHeader className="pb-4">
                <div className="flex items-center justify-between">
                  <div className="flex items-center gap-3">
                    <div className={`p-3 rounded-lg ${config.bg}`}>
                      <Icon className={`w-6 h-6 ${config.color}`} />
                    </div>
                    <CardTitle className="text-lg">{service.name}</CardTitle>
                  </div>
                  <Badge variant={config.badge}>
                    <config.icon className="w-4 h-4 mr-1" />
                    {status ? 'Healthy' : 'Down'}
                  </Badge>
                </div>
              </CardHeader>
              <CardContent>
                <div className="space-y-2 text-sm">
                  <div className="flex justify-between">
                    <span className="text-gray-600">Latency</span>
                    <span className="font-medium">{health?.latency?.[service.key] || 0}ms</span>
                  </div>
                  <div className="flex justify-between">
                    <span className="text-gray-600">Last Check</span>
                    <span className="font-medium">{formatRelativeTime(health?.lastCheck || '')}</span>
                  </div>
                </div>
              </CardContent>
            </Card>
          );
        })}
      </div>

      {/* Recent Errors */}
      <Card>
        <CardHeader>
          <CardTitle className="flex items-center gap-2">
            <AlertTriangle className="w-5 h-5" />
            Recent Errors & Warnings
          </CardTitle>
        </CardHeader>
        <CardContent>
          {errors.length === 0 ? (
            <div className="text-center py-12 text-gray-500">
              <CheckCircle className="w-16 h-16 mx-auto mb-4 text-green-200" />
              <p>No recent errors detected</p>
            </div>
          ) : (
            <div className="rounded-lg border overflow-hidden">
              <Table>
                <TableHeader>
                  <TableRow className="bg-gray-50">
                    <TableHead>Time</TableHead>
                    <TableHead>Severity</TableHead>
                    <TableHead>Service</TableHead>
                    <TableHead>Message</TableHead>
                  </TableRow>
                </TableHeader>
                <TableBody>
                  {errors.map((error) => (
                    <TableRow key={error.id} className="hover:bg-gray-50">
                      <TableCell className="text-sm">
                        {formatDate(error.createdAt)}
                      </TableCell>
                      <TableCell>
                        <Badge
                          variant={error.level === 'FATAL' ? 'destructive' : 'secondary'}
                        >
                          {error.level}
                        </Badge>
                      </TableCell>
                      <TableCell className="text-sm font-medium">
                        {error.service}
                      </TableCell>
                      <TableCell className="text-sm max-w-md">
                        {error.message}
                      </TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </div>
          )}
        </CardContent>
      </Card>
    </div>
  );
}