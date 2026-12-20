// apps/admin-dashboard/src/app/(dashboard)/disputes/[id]/page.tsx
// COMPLETE VISUAL REDESIGN: Premium dispute detail page — international SaaS standard
// Uniform with user/escrow detail pages, gradient header, tabs with icons, evidence grid

'use client';

import { useEffect, useState } from 'react';
import { useParams, useRouter } from 'next/navigation';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { Avatar, AvatarFallback } from '@/components/ui/avatar';
import { Textarea } from '@/components/ui/textarea';
import { Label } from '@/components/ui/label';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import { Separator } from '@/components/ui/separator';
import { disputesService } from '@/services/disputes.service';
import { formatCurrency, formatDate, formatRelativeTime } from '@/lib/utils';
import {
  ArrowLeft,
  AlertCircle,
  ShieldCheck,
  FileText,
  Image as ImageIcon,
  Clock,
  User,
  CheckCircle,
  MessageSquare,
  Wallet,
  Calendar,
  Gavel,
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
  OPEN: { gradient: ['#FDE68A', '#FBBF24'], badge: 'secondary', Icon: Clock, label: 'Open Dispute' },
  IN_REVIEW: { gradient: ['#6366F1', '#4F46E5'], badge: 'default', Icon: AlertCircle, label: 'In Review' },
  RESOLVED: { gradient: ['#86EFAC', '#4ADE80'], badge: 'default', Icon: CheckCircle, label: 'Resolved' },
};

export default function DisputeDetailPage() {
  const params = useParams();
  const router = useRouter();
  const disputeId = params.id as string;

  const [dispute, setDispute] = useState<any>(null);
  const [messages, setMessages] = useState<any[]>([]);
  const [evidence, setEvidence] = useState<any[]>([]);
  const [activity, setActivity] = useState<any[]>([]);
  const [isLoading, setIsLoading] = useState(true);

  const [resolution, setResolution] = useState({
    outcome: 'buyer',
    buyerAmount: '',
    sellerAmount: '',
    notes: '',
  });
  const [resolving, setResolving] = useState(false);

  useEffect(() => {
    const loadDisputeData = async () => {
      setIsLoading(true);
      try {
        const [disputeData, messagesData, evidenceData, activityData] = await Promise.all([
          disputesService.getDisputeById(disputeId),
          disputesService.getDisputeMessages(disputeId),
          disputesService.getDisputeEvidence(disputeId),
          disputesService.getDisputeActivity(disputeId),
        ]);

        setDispute(disputeData);
        setMessages(messagesData);
        setEvidence(evidenceData);
        setActivity(activityData);
      } catch (error) {
        console.error('Failed to load dispute data:', error);
        toast.error('Failed to load dispute details');
      } finally {
        setIsLoading(false);
      }
    };

    loadDisputeData();
  }, [disputeId]);

  const handleOutcomeChange = (value: string) => {
    const amount = dispute?.escrow?.amount || 0;
    let buyerAmount = '0';
    let sellerAmount = '0';

    if (value === 'buyer') buyerAmount = amount.toString();
    if (value === 'seller') sellerAmount = amount.toString();

    setResolution({
      ...resolution,
      outcome: value as any,
      buyerAmount,
      sellerAmount,
    });
  };

  const handleResolveDispute = async () => {
    setResolving(true);
    try {
      await disputesService.resolveDispute(disputeId, {
        outcome: resolution.outcome,
        buyerAmount: parseFloat(resolution.buyerAmount) || 0,
        sellerAmount: parseFloat(resolution.sellerAmount) || 0,
        notes: resolution.notes,
      });
      toast.success('Dispute resolved successfully');
      router.push('/disputes');
    } catch (error) {
      toast.error('Failed to resolve dispute');
    } finally {
      setResolving(false);
    }
  };

  const getInitials = (first: string, last: string) => {
    return `${first?.[0] || ''}${last?.[0] || ''}`.toUpperCase();
  };

  if (isLoading) {
    return (
      <div className="flex items-center justify-center h-96">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary mx-auto mb-4"></div>
          <p className="text-gray-500">Loading dispute details...</p>
        </div>
      </div>
    );
  }

  if (!dispute) {
    return (
      <div className="flex items-center justify-center h-96">
        <p className="text-gray-500">Dispute not found</p>
      </div>
    );
  }

  const config = STATUS_CONFIG[dispute.status] || STATUS_CONFIG.OPEN;
  const StatusIcon = config.Icon;

  return (
    <div className="space-y-6 pb-8">
      {/* Header */}
      <div className="flex items-center gap-4">
        <Button variant="ghost" size="icon" onClick={() => router.back()}>
          <ArrowLeft className="w-5 h-5" />
        </Button>
        <div>
          <h1 className="text-3xl font-bold text-gray-900">Dispute Details</h1>
          <p className="text-gray-500 mt-1">ID: {dispute.id}</p>
        </div>
      </div>

      {/* Status Header Card */}
      <Card className="overflow-hidden">
        <div className={`bg-gradient-to-br ${config.gradient.join(' ')} px-8 py-10`}>
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-6">
              <div className="w-20 h-20 rounded-full bg-white/20 backdrop-blur flex items-center justify-center">
                <StatusIcon className="w-10 h-10 text-white" />
              </div>
              <div className="text-white">
                <h2 className="text-2xl font-bold">{config.label}</h2>
                <p className="text-white/90 mt-2 text-lg">{dispute.reason}</p>
              </div>
            </div>
            <div className="text-right text-white">
              <p className="text-4xl font-bold">{formatCurrency(dispute.amount)}</p>
              <Badge variant={config.badge} className="mt-3 text-sm px-4 py-1">
                <StatusIcon className="w-4 h-4 mr-2" />
                {dispute.status.replace('_', ' ')}
              </Badge>
            </div>
          </div>
        </div>

        <CardContent className="pt-6">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            <div>
              <p className="text-sm text-gray-600">Raised On</p>
              <p className="font-semibold">{formatDate(dispute.createdAt)}</p>
            </div>
            <div>
              <p className="text-sm text-gray-600">Raised By</p>
              <p className="font-semibold">{dispute.raisedBy.firstName} {dispute.raisedBy.lastName}</p>
            </div>
            <div>
              <p className="text-sm text-gray-600">Escrow ID</p>
              <p className="font-mono">{dispute.escrowId.slice(0, 12)}...</p>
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
              Complainant
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="flex items-center gap-4">
              <Avatar className="w-16 h-16">
                <AvatarFallback className="text-lg">
                  {getInitials(dispute.raisedBy.firstName, dispute.raisedBy.lastName)}
                </AvatarFallback>
              </Avatar>
              <div>
                <p className="font-semibold text-lg">
                  {dispute.raisedBy.firstName} {dispute.raisedBy.lastName}
                </p>
                <p className="text-sm text-gray-600">{dispute.raisedBy.phone}</p>
                <p className="text-sm text-gray-500">{dispute.raisedBy.email}</p>
              </div>
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2">
              <User className="w-5 h-5" />
              Respondent
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="flex items-center gap-4">
              <Avatar className="w-16 h-16">
                <AvatarFallback className="text-lg">
                  {getInitials(dispute.respondent.firstName, dispute.respondent.lastName)}
                </AvatarFallback>
              </Avatar>
              <div>
                <p className="font-semibold text-lg">
                  {dispute.respondent.firstName} {dispute.respondent.lastName}
                </p>
                <p className="text-sm text-gray-600">{dispute.respondent.phone}</p>
                <p className="text-sm text-gray-500">{dispute.respondent.email}</p>
              </div>
            </div>
          </CardContent>
        </Card>
      </div>

      {/* Tabs */}
      <Tabs defaultValue="evidence" className="space-y-6">
        <TabsList className="grid grid-cols-4 w-full max-w-2xl">
          <TabsTrigger value="evidence" className="flex items-center gap-2">
            <ImageIcon className="w-4 h-4" />
            Evidence
          </TabsTrigger>
          <TabsTrigger value="messages" className="flex items-center gap-2">
            <MessageSquare className="w-4 h-4" />
            Messages
          </TabsTrigger>
          <TabsTrigger value="escrow" className="flex items-center gap-2">
            <ShieldCheck className="w-4 h-4" />
            Escrow
          </TabsTrigger>
          <TabsTrigger value="activity" className="flex items-center gap-2">
            <Activity className="w-4 h-4" />
            Activity Log
          </TabsTrigger>
        </TabsList>

        {/* Evidence Tab */}
        <TabsContent value="evidence">
          <Card>
            <CardHeader>
              <CardTitle>Submitted Evidence</CardTitle>
            </CardHeader>
            <CardContent>
              {evidence.length === 0 ? (
                <p className="text-center text-gray-500 py-8">No evidence submitted</p>
              ) : (
                <div className="grid grid-cols-2 md:grid-cols-3 gap-4">
                  {evidence.map((item: any) => (
                    <div key={item.id} className="group relative">
                      {item.type === 'image' ? (
                        <div className="aspect-square rounded-lg overflow-hidden bg-gray-100 border-2 border-dashed">
                          <div className="w-full h-full flex items-center justify-center">
                            <ImageIcon className="w-12 h-12 text-gray-400" />
                          </div>
                          <div className="absolute inset-0 bg-black/50 opacity-0 group-hover:opacity-100 transition-opacity flex items-center justify-center">
                            <p className="text-white text-sm">View Image</p>
                          </div>
                        </div>
                      ) : (
                        <div className="aspect-square rounded-lg bg-gradient-to-br from-gray-100 to-gray-200 border flex flex-col items-center justify-center p-4">
                          <FileText className="w-12 h-12 text-gray-600 mb-2" />
                          <p className="text-xs text-gray-600 text-center line-clamp-2">{item.filename}</p>
                        </div>
                      )}
                      <p className="text-xs text-gray-500 mt-2 text-center">
                        {item.uploadedBy} · {formatRelativeTime(item.timestamp)}
                      </p>
                    </div>
                  ))}
                </div>
              )}
            </CardContent>
          </Card>
        </TabsContent>

        {/* Messages Tab */}
        <TabsContent value="messages">
          <Card>
            <CardHeader>
              <CardTitle>Dispute Messages</CardTitle>
            </CardHeader>
            <CardContent>
              {messages.length === 0 ? (
                <p className="text-center text-gray-500 py-8">No messages yet</p>
              ) : (
                <div className="space-y-4">
                  {messages.map((msg: any) => (
                    <div key={msg.id} className={`flex ${msg.isAdmin ? 'justify-end' : 'justify-start'}`}>
                      <div className={`max-w-md px-4 py-3 rounded-2xl ${
                        msg.isAdmin ? 'bg-primary text-white' : 'bg-gray-100'
                      }`}>
                        <p className="text-sm">{msg.content}</p>
                        <p className={`text-xs mt-2 ${msg.isAdmin ? 'text-white/70' : 'text-gray-500'}`}>
                          {msg.sender} · {formatRelativeTime(msg.timestamp)}
                        </p>
                      </div>
                    </div>
                  ))}
                </div>
              )}
            </CardContent>
          </Card>
        </TabsContent>

        {/* Escrow Tab */}
        <TabsContent value="escrow">
          <Card>
            <CardHeader>
              <CardTitle>Related Escrow</CardTitle>
            </CardHeader>
            <CardContent>
              <div className="space-y-6">
                <div>
                  <p className="text-sm text-gray-600">Item Description</p>
                  <p className="font-medium">{dispute.escrow.itemDescription}</p>
                </div>
                <Separator />
                <div className="grid grid-cols-2 gap-4">
                  <div>
                    <p className="text-sm text-gray-600">Amount</p>
                    <p className="text-xl font-bold">{formatCurrency(dispute.escrow.amount)}</p>
                  </div>
                  <div>
                    <p className="text-sm text-gray-600">Status</p>
                    <Badge variant="outline">{dispute.escrow.status.replace('_', ' ')}</Badge>
                  </div>
                </div>
                <Button
                  variant="outline"
                  className="w-full"
                  onClick={() => router.push(`/escrows/${dispute.escrow.id}`)}
                >
                  View Full Escrow Details
                </Button>
              </div>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Activity Log Tab */}
        <TabsContent value="activity">
          <Card>
            <CardHeader>
              <CardTitle>Admin Activity</CardTitle>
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
                        <Gavel className={`w-5 h-5 ${index < 3 ? 'text-primary' : 'text-gray-400'}`} />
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

      {/* Resolution Panel - Only for open disputes */}
      {dispute.status === 'OPEN' && (
        <Card>
          <CardHeader>
            <CardTitle className="flex items-center gap-2">
              <Gavel className="w-5 h-5" />
              Resolve Dispute
            </CardTitle>
          </CardHeader>
          <CardContent className="space-y-6">
            <div>
              <Label>Resolution Outcome</Label>
              <Select value={resolution.outcome} onValueChange={handleOutcomeChange}>
                <SelectTrigger>
                  <SelectValue />
                </SelectTrigger>
                <SelectContent>
                  <SelectItem value="buyer">Full Refund to Buyer</SelectItem>
                  <SelectItem value="seller">Full Release to Seller</SelectItem>
                  <SelectItem value="split">Split Funds</SelectItem>
                </SelectContent>
              </Select>
            </div>

            {resolution.outcome === 'split' && (
              <div className="grid grid-cols-2 gap-4">
                <div>
                  <Label>Buyer Amount (GH₵)</Label>
                  <Input
                    type="number"
                    step="0.01"
                    value={resolution.buyerAmount}
                    onChange={(e) => setResolution({ ...resolution, buyerAmount: e.target.value })}
                  />
                </div>
                <div>
                  <Label>Seller Amount (GH₵)</Label>
                  <Input
                    type="number"
                    step="0.01"
                    value={resolution.sellerAmount}
                    onChange={(e) => setResolution({ ...resolution, sellerAmount: e.target.value })}
                  />
                </div>
              </div>
            )}

            <div>
              <Label>Resolution Notes</Label>
              <Textarea
                placeholder="Explain your decision..."
                rows={4}
                value={resolution.notes}
                onChange={(e) => setResolution({ ...resolution, notes: e.target.value })}
              />
            </div>

            <Button
              onClick={handleResolveDispute}
              disabled={resolving}
              className="w-full"
              size="lg"
            >
              {resolving ? 'Resolving...' : 'Resolve Dispute'}
            </Button>
          </CardContent>
        </Card>
      )}
    </div>
  );
}