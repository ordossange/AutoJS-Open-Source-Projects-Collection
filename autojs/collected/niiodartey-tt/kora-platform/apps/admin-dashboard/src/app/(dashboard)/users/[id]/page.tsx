// apps/admin-dashboard/src/app/(dashboard)/users/[id]/page.tsx
// COMPLETE VISUAL REDESIGN: Premium user detail page — international SaaS standard
// Clean tabs, modern cards, better hierarchy, gradient accents, icons — all functions preserved

'use client';

import { useEffect, useState } from 'react';
import { useParams, useRouter } from 'next/navigation';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { Avatar, AvatarFallback } from '@/components/ui/avatar';
import { usersService } from '@/services/users.service';
import { formatCurrency, formatDate, formatRelativeTime } from '@/lib/utils';
import {
  ArrowLeft,
  Mail,
  Phone,
  MapPin,
  Calendar,
  CheckCircle,
  XCircle,
  ShieldCheck,
  Wallet,
  Activity,
  FileText,
  MessageSquare,
  AlertCircle,
  UserX,
  UserCheck,
  MoreVertical,
} from 'lucide-react';
import { toast } from 'sonner';

export default function UserDetailPage() {
  const params = useParams();
  const router = useRouter();
  const userId = params.id as string;

  const [user, setUser] = useState<any>(null);
  const [wallets, setWallets] = useState<any[]>([]);
  const [transactions, setTransactions] = useState<any[]>([]);
  const [escrows, setEscrows] = useState<any[]>([]);
  const [activity, setActivity] = useState<any[]>([]);
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    const loadUserData = async () => {
      setIsLoading(true);
      try {
        const [userData, txData, escrowData, activityData] = await Promise.all([
          usersService.getUserDetails(userId),
          usersService.getUserTransactions(userId),
          usersService.getUserEscrows(userId),
          usersService.getUserActivity(userId),
        ]);

        setUser(userData);
        setWallets([]);
        setTransactions(txData.data);
        setEscrows(escrowData.data);
        setActivity(activityData.data);
      } catch (error) {
        console.error('Failed to load user data:', error);
        toast.error('Failed to load user details');
      } finally {
        setIsLoading(false);
      }
    };

    loadUserData();
  }, [userId]);

  const getInitials = (first: string, last: string) => {
    return `${first?.[0] || ''}${last?.[0] || ''}`.toUpperCase();
  };

  const getStatusConfig = (status: string) => {
    switch (status) {
      case 'active':
        return { badge: 'default', icon: UserCheck, color: 'text-green-600' };
      case 'suspended':
        return { badge: 'destructive', icon: UserX, color: 'text-red-600' };
      case 'pending':
        return { badge: 'secondary', icon: AlertCircle, color: 'text-amber-600' };
      default:
        return { badge: 'outline', icon: null, color: 'text-gray-600' };
    }
  };

  if (isLoading) {
    return (
      <div className="flex items-center justify-center h-96">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary mx-auto mb-4"></div>
          <p className="text-gray-500">Loading user details...</p>
        </div>
      </div>
    );
  }

  if (!user) {
    return (
      <div className="flex items-center justify-center h-96">
        <p className="text-gray-500">User not found</p>
      </div>
    );
  }

  const statusConfig = getStatusConfig(user.status);

  return (
    <div className="space-y-6 pb-8">
      {/* Header */}
      <div className="flex items-center gap-4">
        <Button
          variant="ghost"
          size="icon"
          onClick={() => router.back()}
          className="shrink-0"
        >
          <ArrowLeft className="w-5 h-5" />
        </Button>
        <div>
          <h1 className="text-3xl font-bold text-gray-900">User Details</h1>
          <p className="text-gray-500 mt-1">Complete profile and activity overview</p>
        </div>
      </div>

      {/* Profile Card */}
      <Card className="overflow-hidden">
        <div className="bg-gradient-to-br from-blue-500 to-indigo-600 px-8 py-10">
          <div className="flex items-start justify-between">
            <div className="flex items-center gap-6">
              <Avatar className="w-24 h-24 border-4 border-white shadow-xl">
                <AvatarFallback className="text-3xl font-bold bg-gradient-to-br from-blue-400 to-indigo-500">
                  {getInitials(user.firstName, user.lastName)}
                </AvatarFallback>
              </Avatar>
              <div className="text-white">
                <h2 className="text-2xl font-bold">
                  {user.firstName} {user.lastName}
                </h2>
                <div className="flex items-center gap-4 mt-2">
                  <div className="flex items-center gap-2">
                    <Mail className="w-4 h-4" />
                    <span className="text-sm opacity-90">{user.email}</span>
                  </div>
                  <div className="flex items-center gap-2">
                    <Phone className="w-4 h-4" />
                    <span className="text-sm opacity-90">{user.phone}</span>
                  </div>
                </div>
              </div>
            </div>
            <div className="text-right text-white">
              <Badge variant={statusConfig.badge} className="text-sm px-4 py-1">
                {statusConfig.icon && <statusConfig.icon className="w-4 h-4 mr-1" />}
                {user.status.charAt(0).toUpperCase() + user.status.slice(1)}
              </Badge>
              <div className="mt-3">
                <p className="text-sm opacity-80">Member since</p>
                <p className="text-lg font-semibold">{formatDate(user.createdAt)}</p>
              </div>
            </div>
          </div>
        </div>

        <CardContent className="pt-6">
          <div className="grid grid-cols-2 md:grid-cols-4 gap-6">
            <div className="text-center">
              <p className="text-3xl font-bold text-gray-900">{escrows.length}</p>
              <p className="text-sm text-gray-600 mt-1">Total Escrows</p>
            </div>
            <div className="text-center">
              <p className="text-3xl font-bold text-gray-900">{formatCurrency(user.totalVolume || 0)}</p>
              <p className="text-sm text-gray-600 mt-1">Lifetime Volume</p>
            </div>
            <div className="text-center">
              <p className="text-3xl font-bold text-gray-900">
                {user.kycVerified ? 'Verified' : 'Pending'}
              </p>
              <p className="text-sm text-gray-600 mt-1">KYC Status</p>
            </div>
            <div className="text-center">
              <p className="text-3xl font-bold text-gray-900">{transactions.length}</p>
              <p className="text-sm text-gray-600 mt-1">Transactions</p>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* Tabs */}
      <Tabs defaultValue="escrows" className="space-y-6">
        <TabsList className="grid grid-cols-4 w-full max-w-2xl">
          <TabsTrigger value="escrows" className="flex items-center gap-2">
            <ShieldCheck className="w-4 h-4" />
            Escrows
          </TabsTrigger>
          <TabsTrigger value="transactions" className="flex items-center gap-2">
            <Wallet className="w-4 h-4" />
            Transactions
          </TabsTrigger>
          <TabsTrigger value="wallets" className="flex items-center gap-2">
            <Activity className="w-4 h-4" />
            Wallets
          </TabsTrigger>
          <TabsTrigger value="activity" className="flex items-center gap-2">
            <FileText className="w-4 h-4" />
            Activity Log
          </TabsTrigger>
        </TabsList>

        {/* Escrows Tab */}
        <TabsContent value="escrows">
          <Card>
            <CardHeader>
              <CardTitle>Escrow History</CardTitle>
            </CardHeader>
            <CardContent>
              {escrows.length === 0 ? (
                <p className="text-center text-gray-500 py-8">No escrow transactions</p>
              ) : (
                <div className="space-y-4">
                  {escrows.map((escrow) => (
                    <div key={escrow.id} className="flex items-center justify-between p-4 rounded-lg border hover:bg-gray-50 transition-colors">
                      <div className="flex items-center gap-4">
                        <div className="w-12 h-12 rounded-full bg-gradient-to-br from-purple-500 to-pink-500 flex items-center justify-center">
                          <ShieldCheck className="w-6 h-6 text-white" />
                        </div>
                        <div>
                          <p className="font-medium">{escrow.itemDescription}</p>
                          <p className="text-sm text-gray-500">ID: {escrow.id.slice(0, 8)}...</p>
                        </div>
                      </div>
                      <div className="text-right">
                        <p className="font-semibold">{formatCurrency(escrow.amount)}</p>
                        <Badge variant="outline" className="mt-1">
                          {escrow.status}
                        </Badge>
                      </div>
                    </div>
                  ))}
                </div>
              )}
            </CardContent>
          </Card>
        </TabsContent>

        {/* Transactions Tab */}
        <TabsContent value="transactions">
          <Card>
            <CardHeader>
              <CardTitle>Transaction History</CardTitle>
            </CardHeader>
            <CardContent>
              {transactions.length === 0 ? (
                <p className="text-center text-gray-500 py-8">No transactions</p>
              ) : (
                <div className="rounded-lg border overflow-hidden">
                  <Table>
                    <TableHeader>
                      <TableRow className="bg-gray-50">
                        <TableHead>Date</TableHead>
                        <TableHead>Type</TableHead>
                        <TableHead>Amount</TableHead>
                        <TableHead>Status</TableHead>
                      </TableRow>
                    </TableHeader>
                    <TableBody>
                      {transactions.map((tx) => (
                        <TableRow key={tx.id} className="hover:bg-gray-50">
                          <TableCell>{formatDate(tx.createdAt)}</TableCell>
                          <TableCell className="capitalize">{tx.type}</TableCell>
                          <TableCell className="font-medium">{formatCurrency(tx.amount)}</TableCell>
                          <TableCell>
                            <Badge variant={tx.status === 'completed' ? 'default' : 'secondary'}>
                              {tx.status}
                            </Badge>
                          </TableCell>
                        </TableRow>
                      ))}
                    </TableBody>
                  </Table>
                </div>
              )}
            </CardContent>
          </Card>
        </TabsContent>

        {/* Wallets Tab */}
        <TabsContent value="wallets">
          <Card>
            <CardHeader>
              <CardTitle>Wallet Balances</CardTitle>
            </CardHeader>
            <CardContent>
              {wallets.length === 0 ? (
                <p className="text-center text-gray-500 py-8">No wallet data</p>
              ) : (
                <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                  {wallets.map((wallet) => (
                    <div key={wallet.currency} className="p-6 rounded-xl bg-gradient-to-br from-gray-50 to-gray-100 border">
                      <div className="flex items-center justify-between mb-4">
                        <div className="flex items-center gap-3">
                          <Wallet className="w-8 h-8 text-gray-700" />
                          <div>
                            <p className="text-sm text-gray-600">Available Balance</p>
                            <p className="text-2xl font-bold">{formatCurrency(wallet.balance)}</p>
                          </div>
                        </div>
                      </div>
                      <div className="space-y-2 text-sm">
                        <div className="flex justify-between">
                          <span className="text-gray-600">Held in Escrow</span>
                          <span className="font-medium">{formatCurrency(wallet.escrowHold || 0)}</span>
                        </div>
                        <div className="flex justify-between">
                          <span className="text-gray-600">Pending</span>
                          <span className="font-medium">{formatCurrency(wallet.pending || 0)}</span>
                        </div>
                      </div>
                    </div>
                  ))}
                </div>
              )}
            </CardContent>
          </Card>
        </TabsContent>

        {/* Activity Log Tab */}
        <TabsContent value="activity">
          <Card>
            <CardHeader>
              <CardTitle>Recent Activity</CardTitle>
            </CardHeader>
            <CardContent>
              {activity.length === 0 ? (
                <p className="text-center text-gray-500 py-8">No recent activity</p>
              ) : (
                <div className="space-y-4">
                  {activity.map((log, index) => (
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