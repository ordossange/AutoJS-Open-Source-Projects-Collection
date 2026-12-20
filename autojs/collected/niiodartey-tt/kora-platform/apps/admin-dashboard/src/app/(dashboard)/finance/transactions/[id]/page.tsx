// apps/admin-dashboard/src/app/(dashboard)/finance/transactions/[id]/page.tsx
// COMPLETE VISUAL REDESIGN: Premium transaction detail page — international SaaS standard
// Uniform with user/escrow/dispute details, gradient header, tabs with icons, clean layout

'use client';

import { useEffect, useState } from 'react';
import { useParams, useRouter } from 'next/navigation';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { Avatar, AvatarFallback } from '@/components/ui/avatar';
import { Separator } from '@/components/ui/separator';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { financeService } from '@/services/finance.service';
import { formatCurrency, formatDate, formatRelativeTime } from '@/lib/utils';
import {
  ArrowLeft,
  DollarSign,
  ArrowUpRight,
  ArrowDownRight,
  Clock,
  User,
  FileText,
  CheckCircle,
  XCircle,
  Wallet,
  CreditCard,
  Activity,
  Hash,
  Calendar,
} from 'lucide-react';
import { toast } from 'sonner';

const STATUS_CONFIG: Record<
  string,
  {
    gradient: string[];
    badge: 'default' | 'secondary' | 'destructive' | 'outline';
    Icon: any;
    label: string;
  }
> = {
  COMPLETED: { gradient: ['#86EFAC', '#4ADE80'], badge: 'default', Icon: CheckCircle, label: 'Completed' },
  PENDING: { gradient: ['#FDE68A', '#FBBF24'], badge: 'secondary', Icon: Clock, label: 'Pending' },
  FAILED: { gradient: ['#FCA5A5', '#EF4444'], badge: 'destructive', Icon: XCircle, label: 'Failed' },
  REFUNDED: { gradient: ['#E5E7EB', '#9CA3AF'], badge: 'outline', Icon: ArrowDownRight, label: 'Refunded' },
};

export default function TransactionDetailPage() {
  const params = useParams();
  const router = useRouter();
  const transactionId = params.id as string;

  const [transaction, setTransaction] = useState<any>(null);
  const [entries, setEntries] = useState<any[]>([]);
  const [activity, setActivity] = useState<any[]>([]);
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    const loadData = async () => {
      setIsLoading(true);
      try {
        const [txData, entriesData, activityData] = await Promise.all([
          financeService.getTransactionById(transactionId),
          financeService.getTransactionEntries(transactionId),
          financeService.getTransactionActivity(transactionId),
        ]);
        setTransaction(txData);
        setEntries(entriesData);
        setActivity(activityData);
      } catch (error) {
        console.error('Failed to load transaction:', error);
        toast.error('Failed to load transaction details');
      } finally {
        setIsLoading(false);
      }
    };

    loadData();
  }, [transactionId]);

  const getInitials = (first: string, last: string) => {
    return `${first?.[0] || ''}${last?.[0] || ''}`.toUpperCase();
  };

  if (isLoading) {
    return (
      <div className="flex items-center justify-center h-96">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary mx-auto mb-4"></div>
          <p className="text-gray-500">Loading transaction details...</p>
        </div>
      </div>
    );
  }

  if (!transaction) {
    return (
      <div className="flex items-center justify-center h-96">
        <p className="text-gray-500">Transaction not found</p>
      </div>
    );
  }

  const config = STATUS_CONFIG[transaction.status] || STATUS_CONFIG.PENDING;
  const StatusIcon = config.Icon;

  const isCredit = transaction.type === 'CREDIT' || transaction.amount > 0;

  return (
    <div className="space-y-6 pb-8">
      {/* Header */}
      <div className="flex items-center gap-4">
        <Button variant="ghost" size="icon" onClick={() => router.back()}>
          <ArrowLeft className="w-5 h-5" />
        </Button>
        <div>
          <h1 className="text-3xl font-bold text-gray-900">Transaction Details</h1>
          <p className="text-gray-500 mt-1">Reference: {transaction.reference}</p>
        </div>
      </div>

      {/* Status Header Card */}
      <Card className="overflow-hidden">
        <div className={`bg-gradient-to-br ${config.gradient.join(' ')} px-8 py-10`}>
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-6">
              <div className="w-20 h-20 rounded-full bg-white/20 backdrop-blur flex items-center justify-center">
                {isCredit ? (
                  <ArrowUpRight className="w-10 h-10 text-white" />
                ) : (
                  <ArrowDownRight className="w-10 h-10 text-white" />
                )}
              </div>
              <div className="text-white">
                <h2 className="text-2xl font-bold">{config.label}</h2>
                <p className="text-white/90 mt-2 text-lg capitalize">{transaction.type.toLowerCase()} Transaction</p>
              </div>
            </div>
            <div className="text-right text-white">
              <div className="flex items-center gap-2 justify-end">
                {isCredit ? (
                  <ArrowUpRight className="w-6 h-6 text-green-300" />
                ) : (
                  <ArrowDownRight className="w-6 h-6 text-red-300" />
                )}
                <p className="text-4xl font-bold">
                  {formatCurrency(Math.abs(transaction.amount))}
                </p>
              </div>
              <Badge variant={config.badge} className="mt-3 text-sm px-4 py-1">
                <StatusIcon className="w-4 h-4 mr-2" />
                {transaction.status}
              </Badge>
            </div>
          </div>
        </div>

        <CardContent className="pt-6">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            <div>
              <p className="text-sm text-gray-600">Date</p>
              <p className="font-semibold">{formatDate(transaction.createdAt)}</p>
            </div>
            <div>
              <p className="text-sm text-gray-600">Provider</p>
              <p className="font-semibold capitalize">{transaction.provider || 'Internal'}</p>
            </div>
            <div>
              <p className="text-sm text-gray-600">Category</p>
              <p className="font-semibold">{transaction.category || 'General'}</p>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* User Card */}
      {transaction.user && (
        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2">
              <User className="w-5 h-5" />
              Associated User
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="flex items-center gap-4">
              <Avatar className="w-16 h-16">
                <AvatarFallback className="text-lg">
                  {getInitials(transaction.user.firstName, transaction.user.lastName)}
                </AvatarFallback>
              </Avatar>
              <div>
                <p className="font-semibold text-lg">
                  {transaction.user.firstName} {transaction.user.lastName}
                </p>
                <p className="text-sm text-gray-600">{transaction.user.phone}</p>
                <p className="text-sm text-gray-500">{transaction.user.email}</p>
              </div>
              <div className="ml-auto">
                <Button variant="outline" onClick={() => router.push(`/users/${transaction.user.id}`)}>
                  View Profile
                </Button>
              </div>
            </div>
          </CardContent>
        </Card>
      )}

      {/* Tabs */}
      <Tabs defaultValue="entries" className="space-y-6">
        <TabsList className="grid grid-cols-3 w-full max-w-2xl">
          <TabsTrigger value="entries" className="flex items-center gap-2">
            <Wallet className="w-4 h-4" />
            Journal Entries
          </TabsTrigger>
          <TabsTrigger value="metadata" className="flex items-center gap-2">
            <FileText className="w-4 h-4" />
            Metadata
          </TabsTrigger>
          <TabsTrigger value="activity" className="flex items-center gap-2">
            <Activity className="w-4 h-4" />
            Activity Log
          </TabsTrigger>
        </TabsList>

        {/* Journal Entries Tab */}
        <TabsContent value="entries">
          <Card>
            <CardHeader>
              <CardTitle>Accounting Entries</CardTitle>
            </CardHeader>
            <CardContent>
              <div className="rounded-lg border overflow-hidden">
                <Table>
                  <TableHeader>
                    <TableRow className="bg-gray-50">
                      <TableHead>Account</TableHead>
                      <TableHead>Type</TableHead>
                      <TableHead className="text-right">Debit</TableHead>
                      <TableHead className="text-right">Credit</TableHead>
                    </TableRow>
                  </TableHeader>
                  <TableBody>
                    {entries.map((entry: any) => (
                      <TableRow key={entry.id}>
                        <TableCell className="font-medium">{entry.account}</TableCell>
                        <TableCell>
                          <Badge variant="outline">{entry.type}</Badge>
                        </TableCell>
                        <TableCell className="text-right font-mono">
                          {entry.debit > 0 ? formatCurrency(entry.debit) : '-'}
                        </TableCell>
                        <TableCell className="text-right font-mono">
                          {entry.credit > 0 ? formatCurrency(entry.credit) : '-'}
                        </TableCell>
                      </TableRow>
                    ))}
                  </TableBody>
                </Table>
              </div>

              <div className="mt-6 p-4 bg-gradient-to-r from-blue-50 to-indigo-50 rounded-lg border">
                <p className="text-sm font-medium text-blue-900 mb-3">
                  Double-Entry Accounting Principle
                </p>
                <p className="text-sm text-blue-800">
                  Every transaction affects at least two accounts with equal debits and credits to maintain the accounting equation: 
                  <strong className="mx-1">Assets = Liabilities + Equity</strong>
                </p>
                <div className="grid grid-cols-2 gap-4 mt-4">
                  <div className="p-3 bg-red-50 border border-red-200 rounded">
                    <p className="text-xs font-medium text-red-800 mb-1">DEBIT (Dr.)</p>
                    <p className="text-xs text-red-700">
                      Increases: Assets, Expenses<br />
                      Decreases: Liabilities, Equity, Revenue
                    </p>
                  </div>
                  <div className="p-3 bg-green-50 border border-green-200 rounded">
                    <p className="text-xs font-medium text-green-800 mb-1">CREDIT (Cr.)</p>
                    <p className="text-xs text-green-700">
                      Increases: Liabilities, Equity, Revenue<br />
                      Decreases: Assets, Expenses
                    </p>
                  </div>
                </div>
              </div>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Metadata Tab */}
        <TabsContent value="metadata">
          <Card>
            <CardHeader>
              <CardTitle>Transaction Metadata</CardTitle>
            </CardHeader>
            <CardContent>
              {transaction.metadata && Object.keys(transaction.metadata).length > 0 ? (
                <pre className="text-xs bg-gray-50 p-4 rounded-lg overflow-x-auto">
                  {JSON.stringify(transaction.metadata, null, 2)}
                </pre>
              ) : (
                <p className="text-center text-gray-500 py-8">No metadata available</p>
              )}
            </CardContent>
          </Card>
        </TabsContent>

        {/* Activity Log Tab */}
        <TabsContent value="activity">
          <Card>
            <CardHeader>
              <CardTitle>Transaction Activity</CardTitle>
            </CardHeader>
            <CardContent>
              {activity.length === 0 ? (
                <p className="text-center text-gray-500 py-8">No activity recorded</p>
              ) : (
                <div className="space-y-4">
                  {activity.map((log: any, index: number) => (
                    <div 
                      key={log.id} 
                      className={`flex gap-4 pb-4 border-b last:border-0 ${
                        index < 3 ? 'animate-in fade-in slide-in-from-bottom-4 duration-500' : ''
                      }`}
                    >
                      <div className={`w-10 h-10 rounded-full flex items-center justify-center flex-shrink-0 ${
                        index < 3 ? 'bg-primary/10' : 'bg-gray-100'
                      }`}>
                        <Activity className={`w-5 h-5 ${index < 3 ? 'text-primary' : 'text-gray-400'}`} />
                      </div>
                      <div className="flex-1">
                        <p className="font-medium text-gray-900">{log.action}</p>
                        <p className="text-sm text-gray-600 mt-1">{log.description}</p>
                        <p className="text-xs text-gray-400 mt-2">
                          {formatRelativeTime(log.timestamp)}
                        </p>
                      </div>
                    </div>
                  ))}
                </div>
              )}
            </CardContent>
          </Card>
        </TabsContent>
      </Tabs>
    </div>
  );
}