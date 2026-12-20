// apps/admin-dashboard/src/app/(dashboard)/logs/page.tsx
// COMPLETE VISUAL REDESIGN: Premium audit logs page — international SaaS standard
// Uniform with health/disputes, modern filters, hover rows, detail dialog

'use client';

import { useEffect, useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Input } from '@/components/ui/input';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogHeader,
  DialogTitle,
} from '@/components/ui/dialog';
import { auditService, AuditLog, ActivityStats } from '@/services/audit.service';
import { formatDate, formatRelativeTime } from '@/lib/utils';
import { 
  Search, 
  Eye, 
  ChevronLeft, 
  ChevronRight,
  FileText,
  Activity,
  AlertTriangle,
  User,
  Shield,
  Settings,
  MoreVertical,
} from 'lucide-react';
import { toast } from 'sonner';

export default function LogsPage() {
  const [logs, setLogs] = useState<AuditLog[]>([]);
  const [stats, setStats] = useState<ActivityStats | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [search, setSearch] = useState('');
  const [levelFilter, setLevelFilter] = useState<string>('all');
  const [actorFilter, setActorFilter] = useState<string>('all');
  const [page, setPage] = useState(1);
  const [totalPages, setTotalPages] = useState(1);
  const [total, setTotal] = useState(0);

  const [selectedLog, setSelectedLog] = useState<AuditLog | null>(null);

  const loadData = async () => {
    setIsLoading(true);
    try {
      const [logsData, statsData] = await Promise.all([
        auditService.getAuditLogs({
          page,
          search: search || undefined,
          action: levelFilter === 'all' ? undefined : levelFilter,
          entity: actorFilter === 'all' ? undefined : actorFilter,
        }),
        auditService.getActivityStats(),
      ]);
      setLogs(logsData.data);
      setTotal(logsData.total);
      setTotalPages(logsData.totalPages);
      setStats(statsData);
    } catch (error) {
      console.error('Failed to load logs:', error);
      toast.error('Failed to load audit logs');
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    loadData();
  }, [page, search, levelFilter, actorFilter]);

  const handleSearch = (value: string) => {
    setSearch(value);
    setPage(1);
  };

  const getLevelConfig = (level: string) => {
    switch (level.toUpperCase()) {
      case 'INFO': return { Icon: Activity, color: 'text-blue-600', bg: 'bg-blue-50' };
      case 'WARN': return { Icon: AlertTriangle, color: 'text-amber-600', bg: 'bg-amber-50' };
      case 'ERROR': return { Icon: AlertTriangle, color: 'text-red-600', bg: 'bg-red-50' };
      case 'CRITICAL': return { Icon: AlertTriangle, color: 'text-red-700', bg: 'bg-red-50' };
      default: return { Icon: FileText, color: 'text-gray-600', bg: 'bg-gray-50' };
    }
  };

  const getActorIcon = (actorType: string) => {
    switch (actorType) {
      case 'USER': return User;
      case 'ADMIN': return Shield;
      case 'SYSTEM': return Settings;
      default: return Activity;
    }
  };

  return (
    <div className="space-y-6">
      {/* Header */}
      <div>
        <h1 className="text-3xl font-bold text-gray-900">Audit Logs</h1>
        <p className="text-gray-500 mt-1">Complete record of all system and admin actions</p>
      </div>

      {/* Stats Cards */}
      {stats && (
        <div className="grid grid-cols-1 md:grid-cols-4 gap-6">
          <Card>
            <CardHeader className="pb-4">
              <CardTitle className="text-sm font-medium text-gray-600">Total Events</CardTitle>
            </CardHeader>
            <CardContent>
              <p className="text-3xl font-bold text-gray-900">{stats.totalLogs?.toLocaleString() || '0'}</p>
              <p className="text-sm text-gray-500 mt-1">All time</p>
            </CardContent>
          </Card>
          <Card>
            <CardHeader className="pb-4">
              <CardTitle className="text-sm font-medium text-gray-600">Today</CardTitle>
            </CardHeader>
            <CardContent>
              <p className="text-3xl font-bold text-gray-900">{stats.today}</p>
              <p className="text-sm text-gray-500 mt-1">+{stats.todayGrowth}% from yesterday</p>
            </CardContent>
          </Card>
          <Card>
            <CardHeader className="pb-4">
              <CardTitle className="text-sm font-medium text-gray-600">Errors (24h)</CardTitle>
            </CardHeader>
            <CardContent>
              <p className="text-3xl font-bold text-red-600">{stats.errors}</p>
              <p className="text-sm text-gray-500 mt-1">Critical issues</p>
            </CardContent>
          </Card>
          <Card>
            <CardHeader className="pb-4">
              <CardTitle className="text-sm font-medium text-gray-600">Admin Actions</CardTitle>
            </CardHeader>
            <CardContent>
              <p className="text-3xl font-bold text-gray-900">{stats.adminActions}</p>
              <p className="text-sm text-gray-500 mt-1">This week</p>
            </CardContent>
          </Card>
        </div>
      )}

      <Card>
        <CardHeader>
          <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
            <CardTitle className="text-xl">Activity Log</CardTitle>
            
            <div className="flex flex-col sm:flex-row gap-3">
              <div className="relative">
                <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-gray-400" />
                <Input
                  placeholder="Search logs..."
                  value={search}
                  onChange={(e) => handleSearch(e.target.value)}
                  className="pl-10 w-full sm:w-72"
                />
              </div>
              
              <Select value={levelFilter} onValueChange={setLevelFilter}>
                <SelectTrigger className="w-full sm:w-48">
                  <SelectValue placeholder="All levels" />
                </SelectTrigger>
                <SelectContent>
                  <SelectItem value="all">All Levels</SelectItem>
                  <SelectItem value="INFO">Info</SelectItem>
                  <SelectItem value="WARN">Warning</SelectItem>
                  <SelectItem value="ERROR">Error</SelectItem>
                  <SelectItem value="CRITICAL">Critical</SelectItem>
                </SelectContent>
              </Select>

              <Select value={actorFilter} onValueChange={setActorFilter}>
                <SelectTrigger className="w-full sm:w-48">
                  <SelectValue placeholder="All actors" />
                </SelectTrigger>
                <SelectContent>
                  <SelectItem value="all">All Actors</SelectItem>
                  <SelectItem value="USER">Users</SelectItem>
                  <SelectItem value="ADMIN">Admins</SelectItem>
                  <SelectItem value="SYSTEM">System</SelectItem>
                </SelectContent>
              </Select>
            </div>
          </div>
        </CardHeader>

        <CardContent>
          <div className="rounded-lg border overflow-hidden">
            <Table>
              <TableHeader>
                <TableRow className="bg-gray-50">
                  <TableHead>Time</TableHead>
                  <TableHead>Actor</TableHead>
                  <TableHead>Level</TableHead>
                  <TableHead>Action</TableHead>
                  <TableHead>Target</TableHead>
                  <TableHead className="text-right">Details</TableHead>
                </TableRow>
              </TableHeader>
              <TableBody>
                {isLoading ? (
                  <TableRow>
                    <TableCell colSpan={6} className="text-center py-12">
                      <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary mx-auto"></div>
                    </TableCell>
                  </TableRow>
                ) : logs.length === 0 ? (
                  <TableRow>
                    <TableCell colSpan={6} className="text-center py-12 text-gray-500">
                      No logs found
                    </TableCell>
                  </TableRow>
                ) : (
                  logs.map((log) => {
                    const levelConfig = getLevelConfig(log.action);
                    const LevelIcon = levelConfig.Icon;
                    const ActorIcon = getActorIcon(log.actorType);

                    return (
                      <TableRow key={log.id} className="hover:bg-gray-50 transition-colors">
                        <TableCell className="text-sm">
                          {formatDate(log.timestamp)}
                        </TableCell>
                        <TableCell>
                          <div className="flex items-center gap-2">
                            <ActorIcon className="w-4 h-4 text-gray-500" />
                            <span className="font-medium">{log.actorName || log.actorId}</span>
                          </div>
                        </TableCell>
                        <TableCell>
                          <Badge variant="outline" className={`${levelConfig.bg} ${levelConfig.color} border-current`}>
                            <LevelIcon className="w-3 h-3 mr-1" />
                            {log.level}
                          </Badge>
                        </TableCell>
                        <TableCell className="font-medium">
                          {log.action}
                        </TableCell>
                        <TableCell className="text-sm">
                          {log.targetType} {log.targetId}
                        </TableCell>
                        <TableCell className="text-right">
                          <Button
                            variant="ghost"
                            size="sm"
                            onClick={() => setSelectedLog(log)}
                          >
                            <Eye className="w-4 h-4 mr-1" />
                            View
                          </Button>
                        </TableCell>
                      </TableRow>
                    );
                  })
                )}
              </TableBody>
            </Table>
          </div>

          {/* Pagination */}
          {!isLoading && totalPages > 1 && (
            <div className="flex items-center justify-between mt-6">
              <div className="text-sm text-gray-600">
                Showing {(page - 1) * 20 + 1} to {Math.min(page * 20, total)} of {total} logs
              </div>
              <div className="flex items-center gap-2">
                <Button
                  variant="outline"
                  size="sm"
                  onClick={() => setPage(page - 1)}
                  disabled={page === 1}
                >
                  <ChevronLeft className="w-4 h-4 mr-1" />
                  Previous
                </Button>
                
                <div className="flex items-center gap-1">
                  {Array.from({ length: Math.min(5, totalPages) }, (_, i) => {
                    const pageNum = i + 1;
                    return (
                      <Button
                        key={pageNum}
                        variant={page === pageNum ? 'default' : 'outline'}
                        size="sm"
                        onClick={() => setPage(pageNum)}
                        className="w-10"
                      >
                        {pageNum}
                      </Button>
                    );
                  })}
                  {totalPages > 5 && (
                    <>
                      <span className="px-2 text-sm text-gray-500">...</span>
                      <Button
                        variant={page === totalPages ? 'default' : 'outline'}
                        size="sm"
                        onClick={() => setPage(totalPages)}
                        className="w-10"
                      >
                        {totalPages}
                      </Button>
                    </>
                  )}
                </div>

                <Button
                  variant="outline"
                  size="sm"
                  onClick={() => setPage(page + 1)}
                  disabled={page === totalPages}
                >
                  Next
                  <ChevronRight className="w-4 h-4 ml-1" />
                </Button>
              </div>
            </div>
          )}
        </CardContent>
      </Card>

      {/* Log Detail Dialog */}
      <Dialog open={!!selectedLog} onOpenChange={() => setSelectedLog(null)}>
        <DialogContent className="max-w-4xl max-h-[90vh] overflow-y-auto">
          <DialogHeader>
            <DialogTitle>Audit Log Details</DialogTitle>
          </DialogHeader>

          {selectedLog && (
            <div className="space-y-6 py-4">
              {/* Header Info */}
              <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
                <div>
                  <p className="text-sm text-gray-600">Timestamp</p>
                  <p className="font-medium">{formatDate(selectedLog.timestamp)}</p>
                </div>
                <div>
                  <p className="text-sm text-gray-600">Level</p>
                  <Badge variant="outline" className={getLevelConfig(selectedLog.level).bg}>
                    {selectedLog.level}
                  </Badge>
                </div>
                <div>
                  <p className="text-sm text-gray-600">Actor</p>
                  <p className="font-medium">{selectedLog.actorName || selectedLog.actorId}</p>
                </div>
                <div>
                  <p className="text-sm text-gray-600">IP Address</p>
                  <p className="font-mono text-sm">{selectedLog.ipAddress || 'N/A'}</p>
                </div>
              </div>

              {/* Action & Target */}
              <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                <div>
                  <p className="text-sm text-gray-600 mb-2">Action</p>
                  <p className="font-medium text-lg">{selectedLog.action}</p>
                </div>
                <div>
                  <p className="text-sm text-gray-600 mb-2">Target</p>
                  <p className="font-medium">{selectedLog.targetType} {selectedLog.targetId}</p>
                </div>
              </div>

              {/* Before/After */}
              {(selectedLog.before || selectedLog.after) && (
                <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                  {selectedLog.before && (
                    <div>
                      <p className="text-sm font-medium text-gray-600 mb-2">Before</p>
                      <pre className="text-xs bg-gray-50 p-4 rounded-lg border overflow-auto max-h-64">
                        {JSON.stringify(selectedLog.before, null, 2)}
                      </pre>
                    </div>
                  )}
                  {selectedLog.after && (
                    <div>
                      <p className="text-sm font-medium text-gray-600 mb-2">After</p>
                      <pre className="text-xs bg-gray-50 p-4 rounded-lg border overflow-auto max-h-64">
                        {JSON.stringify(selectedLog.after, null, 2)}
                      </pre>
                    </div>
                  )}
                </div>
              )}

              {/* Metadata */}
              {selectedLog.metadata && Object.keys(selectedLog.metadata).length > 0 && (
                <div>
                  <p className="text-sm font-medium text-gray-600 mb-2">Metadata</p>
                  <pre className="text-xs bg-gray-50 p-4 rounded-lg border overflow-auto max-h-64">
                    {JSON.stringify(selectedLog.metadata, null, 2)}
                  </pre>
                </div>
              )}
            </div>
          )}
        </DialogContent>
      </Dialog>
    </div>
  );
}