// apps/admin-dashboard/src/app/(dashboard)/escrows/[id]/page.tsx - FIXED
'use client';

import { useEffect, useState } from 'react';
import { useParams, useRouter } from 'next/navigation';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { Avatar, AvatarFallback } from '@/components/ui/avatar';
import { Separator } from '@/components/ui/separator';
import { escrowsService } from '@/services/escrows.service';
import { formatCurrency, formatDate, formatRelativeTime } from '@/lib/utils';
import {
  ArrowLeft,
  ShieldCheck,
  Clock,
  Truck,
  Package,
  CheckCircle,
  AlertCircle,
  XCircle,
  User,
  MessageSquare,
  Wallet,
  Calendar,
  Hash,
  FileText,
  Activity,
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
  PENDING: { gradient: ['#FDE68A', '#FBBF24'], badge: 'secondary', Icon: Clock, label: 'Pending Funding' },
  FUNDED: { gradient: ['#1E40AF', '#1E3A8A'], badge: 'default', Icon: ShieldCheck, label: 'Funds Secured' },
  GOODS_SHIPPED: { gradient: ['#6366F1', '#4F46E5'], badge: 'default', Icon: Truck, label: 'In Transit' },
  GOODS_DELIVERED: { gradient: ['#9333EA', '#7C3AED'], badge: 'default', Icon: Package, label: 'Delivered' },
  COMPLETED: { gradient: ['#86EFAC', '#4ADE80'], badge: 'default', Icon: CheckCircle, label: 'Completed' },
  DISPUTED: { gradient: ['#FCA5A5', '#EF4444'], badge: 'destructive', Icon: AlertCircle, label: 'Disputed' },
  CANCELLED: { gradient: ['#D1D5DB', '#9CA3AF'], badge: 'outline', Icon: XCircle, label: 'Cancelled' },
};

export default function EscrowDetailPage() {
  const params = useParams();
  const router = useRouter();
  const escrowId = params.id as string;

  const [escrow, setEscrow] = useState<any>(null);
  const [timeline, setTimeline] = useState<any[]>([]);
  const [messages, setMessages] = useState<any[]>([]);
  const [activity, setActivity] = useState<any[]>([]);
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    const loadEscrowData = async () => {
      setIsLoading(true);
      try {
        const [escrowData, timelineData, messagesData] = await Promise.all([
          escrowsService.getEscrowDetails(escrowId),
          escrowsService.getEscrowTimeline(escrowId),
          escrowsService.getEscrowMessages(escrowId),
        ]);

        console.log('📦 Messages from backend:', messagesData);

        setEscrow(escrowData);
        setTimeline(timelineData);
        setMessages(messagesData);
        setActivity([]);
      } catch (error) {
        console.error('Failed to load escrow data:', error);
        toast.error('Failed to load escrow details');
      } finally {
        setIsLoading(false);
      }
    };

    loadEscrowData();
  }, [escrowId]);

  const getInitials = (first: string, last: string) => {
    return `${first?.[0] || ''}${last?.[0] || ''}`.toUpperCase();
  };

  if (isLoading) {
    return (
      <div className="flex items-center justify-center h-96">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary mx-auto mb-4"></div>
          <p className="text-gray-500">Loading escrow details...</p>
        </div>
      </div>
    );
  }

  if (!escrow) {
    return (
      <div className="flex items-center justify-center h-96">
        <p className="text-gray-500">Escrow not found</p>
      </div>
    );
  }

  const config = STATUS_CONFIG[escrow.status] || STATUS_CONFIG.PENDING;
  const StatusIcon = config.Icon;

  return (
    <div className="space-y-6 pb-8">
      {/* Header */}
      <div className="flex items-center gap-4">
        <Button variant="ghost" size="icon" onClick={() => router.back()}>
          <ArrowLeft className="w-5 h-5" />
        </Button>
        <div>
          <h1 className="text-3xl font-bold text-gray-900">Escrow Details</h1>
          <p className="text-gray-500 mt-1">ID: {escrow.id}</p>
        </div>
      </div>

      {/* Status Header Card */}
      <Card className="overflow-hidden">
        <div className={`bg-gradient-to-br ${config.gradient.join(' ')} px-8 py-10`}>
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-6">
              <div className="w-20 h-20 rounded-full bg-white/20 backdrop-blur flex items-center justify-center">
                <StatusIcon className="w-10 h-10 text-gray-900" />
              </div>
              <div className="text-gray-900">
                <h2 className="text-2xl font-bold">{config.label}</h2>
                <p className="text-gray-700 mt-2 text-lg">{escrow.itemDescription || `Escrow #${escrow.id}`}</p>
              </div>
            </div>
            <div className="text-right text-gray-900">
              <p className="text-4xl font-bold">{formatCurrency(escrow.amount)}</p>
              <Badge variant={config.badge} className="mt-3 text-sm px-4 py-1">
                <StatusIcon className="w-4 h-4 mr-2" />
                {escrow.status.replace('_', ' ')}
              </Badge>
            </div>
          </div>
        </div>

        <CardContent className="pt-6">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            <div>
              <p className="text-sm text-gray-600">Created</p>
              <p className="font-semibold">{formatDate(escrow.createdAt)}</p>
            </div>
            <div>
              <p className="text-sm text-gray-600">Platform Fee</p>
              <p className="font-semibold">{formatCurrency(escrow.platformFee || 0)}</p>
            </div>
            <div>
              <p className="text-sm text-gray-600">Delivery Required</p>
              <p className="font-semibold">{escrow.requireDelivery ? 'Yes' : 'No'}</p>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* Parties Card */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2">
              <User className="w-5 h-5" />
              Buyer
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="flex items-center gap-4">
              <Avatar className="w-16 h-16">
                <AvatarFallback className="text-lg">
                  {getInitials(escrow.buyer.firstName, escrow.buyer.lastName)}
                </AvatarFallback>
              </Avatar>
              <div>
                <p className="font-semibold text-lg">
                  {escrow.buyer.firstName} {escrow.buyer.lastName}
                </p>
                <p className="text-sm text-gray-600">{escrow.buyer.phone}</p>
                <p className="text-sm text-gray-500">{escrow.buyer.email}</p>
              </div>
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2">
              <User className="w-5 h-5" />
              Seller
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="flex items-center gap-4">
              <Avatar className="w-16 h-16">
                <AvatarFallback className="text-lg">
                  {getInitials(escrow.seller.firstName, escrow.seller.lastName)}
                </AvatarFallback>
              </Avatar>
              <div>
                <p className="font-semibold text-lg">
                  {escrow.seller.firstName} {escrow.seller.lastName}
                </p>
                <p className="text-sm text-gray-600">{escrow.seller.phone}</p>
                <p className="text-sm text-gray-500">{escrow.seller.email}</p>
              </div>
            </div>
          </CardContent>
        </Card>
      </div>

      {/* Tabs */}
      <Tabs defaultValue="timeline" className="space-y-6">
        <TabsList className="grid grid-cols-4 w-full max-w-2xl">
          <TabsTrigger value="timeline" className="flex items-center gap-2">
            <Activity className="w-4 h-4" />
            Timeline
          </TabsTrigger>
          <TabsTrigger value="messages" className="flex items-center gap-2">
            <MessageSquare className="w-4 h-4" />
            Messages
          </TabsTrigger>
          <TabsTrigger value="payments" className="flex items-center gap-2">
            <Wallet className="w-4 h-4" />
            Payments
          </TabsTrigger>
          <TabsTrigger value="activity" className="flex items-center gap-2">
            <FileText className="w-4 h-4" />
            Activity Log
          </TabsTrigger>
        </TabsList>

        {/* Timeline Tab */}
        <TabsContent value="timeline">
          <Card>
            <CardHeader>
              <CardTitle>Transaction Timeline</CardTitle>
            </CardHeader>
            <CardContent>
              <div className="space-y-6">
                {timeline.map((event: any, index: number) => (
                  <div key={event.id} className="flex gap-4">
                    <div className="flex flex-col items-center">
                      <div className={`w-10 h-10 rounded-full flex items-center justify-center ${
                        event.completed ? 'bg-green-100' : 'bg-gray-100'
                      }`}>
                        {event.completed ? (
                          <CheckCircle className="w-5 h-5 text-green-600" />
                        ) : (
                          <Clock className="w-5 h-5 text-gray-500" />
                        )}
                      </div>
                      {index < timeline.length - 1 && (
                        <div className={`w-0.5 h-20 ${event.completed ? 'bg-green-200' : 'bg-gray-200'}`} />
                      )}
                    </div>
                    <div className="flex-1 pb-8">
                      <p className="font-medium">{event.title}</p>
                      <p className="text-sm text-gray-600 mt-1">{event.description}</p>
                      <p className="text-xs text-gray-400 mt-2">{formatDate(event.timestamp)}</p>
                    </div>
                  </div>
                ))}
              </div>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Messages Tab - ✅ FIXED */}
        <TabsContent value="messages">
          <Card>
            <CardHeader>
              <CardTitle>Chat Messages</CardTitle>
            </CardHeader>
            <CardContent>
              {messages.length === 0 ? (
                <p className="text-center text-gray-500 py-8">No messages yet</p>
              ) : (
                <div className="space-y-4">
                  {messages.map((msg: any) => {
                    // ✅ FIXED: Backend returns { message, sentAt, sender }
                    const content = msg.message || msg.content || '';
                    const timestamp = msg.sentAt || msg.createdAt || msg.timestamp;
                    const senderName = msg.sender 
                      ? `${msg.sender.firstName} ${msg.sender.lastName}` 
                      : 'System';
                    
                    return (
                      <div key={msg.id} className="flex flex-col gap-1">
                        <div className="flex items-center gap-2">
                          <p className="text-xs font-medium text-gray-700">{senderName}</p>
                          <p className="text-xs text-gray-400">
                            {timestamp ? formatRelativeTime(timestamp) : ''}
                          </p>
                        </div>
                        <div className="bg-gray-100 px-4 py-2 rounded-lg max-w-md">
                          <p className="text-sm">{content}</p>
                        </div>
                      </div>
                    );
                  })}
                </div>
              )}
            </CardContent>
          </Card>
        </TabsContent>

        {/* Payments Tab */}
        <TabsContent value="payments">
          <Card>
            <CardHeader>
              <CardTitle>Payment Details</CardTitle>
            </CardHeader>
            <CardContent className="space-y-6">
              <div className="grid grid-cols-2 gap-4">
                <div>
                  <p className="text-sm text-gray-600">Provider</p>
                  <p className="font-medium capitalize">{escrow.paymentProvider || 'N/A'}</p>
                </div>
                <div>
                  <p className="text-sm text-gray-600">Reference</p>
                  <p className="font-mono text-sm">{escrow.paymentReference || 'N/A'}</p>
                </div>
              </div>
              <Separator />
              <div>
                <p className="text-sm text-gray-600 mb-2">Description</p>
                <p>{escrow.description || 'No description provided'}</p>
              </div>
              {escrow.metadata && Object.keys(escrow.metadata).length > 0 && (
                <>
                  <Separator />
                  <div>
                    <p className="text-sm text-gray-600 mb-2">Metadata</p>
                    <pre className="text-xs bg-gray-50 p-4 rounded-lg overflow-x-auto">
                      {JSON.stringify(escrow.metadata, null, 2)}
                    </pre>
                  </div>
                </>
              )}
            </CardContent>
          </Card>
        </TabsContent>

        {/* Activity Log Tab */}
        <TabsContent value="activity">
          <Card>
            <CardHeader>
              <CardTitle>Admin Activity Log</CardTitle>
            </CardHeader>
            <CardContent>
              {activity.length === 0 ? (
                <p className="text-center text-gray-500 py-8">No admin activity</p>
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