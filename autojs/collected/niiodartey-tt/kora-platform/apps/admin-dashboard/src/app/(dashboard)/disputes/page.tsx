// apps/admin-dashboard/src/app/(dashboard)/disputes/page.tsx
// COMPLETE VISUAL REDESIGN: Premium disputes management page — international SaaS standard
// Uniform with users/escrows pages, modern filters, hover actions, better table, resolution dialog

'use client';

import { useEffect, useState } from 'react';
import { useRouter } from 'next/navigation';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Input } from '@/components/ui/input';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Label } from '@/components/ui/label';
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
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from '@/components/ui/dialog';
import { disputesService, Dispute } from '@/services/disputes.service';
import { formatCurrency, formatDate } from '@/lib/utils';
import { 
  Search, 
  Eye, 
  Gavel, 
  ChevronLeft, 
  ChevronRight,
  AlertCircle,
  Clock,
  CheckCircle,
  User,
  Shield,
  MoreVertical,
} from 'lucide-react';
import { toast } from 'sonner';

export default function DisputesPage() {
  const router = useRouter();
  const [disputes, setDisputes] = useState<Dispute[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [search, setSearch] = useState('');
  const [statusFilter, setStatusFilter] = useState<string>('all');
  const [page, setPage] = useState(1);
  const [totalPages, setTotalPages] = useState(1);
  const [total, setTotal] = useState(0);

  const [resolutionDialog, setResolutionDialog] = useState<{
    open: boolean;
    disputeId: string | null;
    outcome: 'buyer' | 'seller' | 'split';
    buyerAmount: string;
    sellerAmount: string;
    notes: string;
  }>({
    open: false,
    disputeId: null,
    outcome: 'buyer',
    buyerAmount: '',
    sellerAmount: '',
    notes: '',
  });

  const loadDisputes = async () => {
    setIsLoading(true);
    try {
      const response = await disputesService.getDisputes({
        page,
        search: search || undefined,
        status: statusFilter === 'all' ? undefined : statusFilter,
      });
      setDisputes(response.data);
      setTotal(response.total);
      setTotalPages(response.totalPages);
    } catch (error) {
      console.error('Failed to load disputes:', error);
      toast.error('Failed to load disputes');
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    loadDisputes();
  }, [page, search, statusFilter]);

  const handleSearch = (value: string) => {
    setSearch(value);
    setPage(1);
  };

  const handleStatusChange = (value: string) => {
    setStatusFilter(value);
    setPage(1);
  };

  const openResolutionDialog = (disputeId: string) => {
    const dispute = disputes.find(d => d.id === disputeId);
    if (!dispute) return;

    setResolutionDialog({
      open: true,
      disputeId,
      outcome: 'buyer',
      buyerAmount: dispute.amount.toString(),
      sellerAmount: '0',
      notes: '',
    });
  };

  const closeResolutionDialog = () => {
    setResolutionDialog({ ...resolutionDialog, open: false });
  };

  const handleOutcomeChange = (value: 'buyer' | 'seller' | 'split') => {
    const dispute = disputes.find(d => d.id === resolutionDialog.disputeId);
    if (!dispute) return;

    const amount = dispute.amount;
    let buyerAmount = '0';
    let sellerAmount = '0';

    if (value === 'buyer') {
      buyerAmount = amount.toString();
    } else if (value === 'seller') {
      sellerAmount = amount.toString();
    }

    setResolutionDialog({
      ...resolutionDialog,
      outcome: value,
      buyerAmount,
      sellerAmount,
    });
  };

  const handleResolve = async () => {
    if (!resolutionDialog.disputeId) return;

    try {
      await disputesService.resolveDispute(
        resolutionDialog.disputeId,
        {
          outcome: resolutionDialog.outcome,
          buyerAmount: parseFloat(resolutionDialog.buyerAmount) || 0,
          sellerAmount: parseFloat(resolutionDialog.sellerAmount) || 0,
          notes: resolutionDialog.notes,
        }
      );
      toast.success('Dispute resolved successfully');
      loadDisputes();
      closeResolutionDialog();
    } catch (error) {
      toast.error('Failed to resolve dispute');
    }
  };

  const getStatusConfig = (status: string) => {
    switch (status.toLowerCase()) {
      case 'open': return { Icon: Clock, color: 'text-amber-600', bg: 'bg-amber-50' };
      case 'in_review': return { Icon: AlertCircle, color: 'text-blue-600', bg: 'bg-blue-50' };
      case 'resolved': return { Icon: CheckCircle, color: 'text-green-600', bg: 'bg-green-50' };
      default: return { Icon: Clock, color: 'text-gray-600', bg: 'bg-gray-50' };
    }
  };

  return (
    <div className="space-y-6">
      {/* Header */}
      <div>
        <h1 className="text-3xl font-bold text-gray-900">Disputes Management</h1>
        <p className="text-gray-500 mt-1">Review and resolve active disputes</p>
      </div>

      <Card>
        <CardHeader>
          <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
            <CardTitle className="text-xl">Active Disputes</CardTitle>
            
            <div className="flex flex-col sm:flex-row gap-3">
              <div className="relative">
                <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-gray-400" />
                <Input
                  placeholder="Search by ID, escrow, or user..."
                  value={search}
                  onChange={(e) => handleSearch(e.target.value)}
                  className="pl-10 w-full sm:w-72"
                />
              </div>
              
              <Select value={statusFilter} onValueChange={handleStatusChange}>
                <SelectTrigger className="w-full sm:w-48">
                  <SelectValue placeholder="All statuses" />
                </SelectTrigger>
                <SelectContent>
                  <SelectItem value="all">All Statuses</SelectItem>
                  <SelectItem value="open">Open</SelectItem>
                  <SelectItem value="in_review">In Review</SelectItem>
                  <SelectItem value="resolved">Resolved</SelectItem>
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
                  <TableHead>Dispute ID</TableHead>
                  <TableHead>Escrow</TableHead>
                  <TableHead>Parties</TableHead>
                  <TableHead>Amount</TableHead>
                  <TableHead>Status</TableHead>
                  <TableHead>Raised</TableHead>
                  <TableHead className="text-right">Actions</TableHead>
                </TableRow>
              </TableHeader>
              <TableBody>
                {isLoading ? (
                  <TableRow>
                    <TableCell colSpan={7} className="text-center py-12">
                      <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary mx-auto"></div>
                    </TableCell>
                  </TableRow>
                ) : disputes.length === 0 ? (
                  <TableRow>
                    <TableCell colSpan={7} className="text-center py-12 text-gray-500">
                      No disputes found
                    </TableCell>
                  </TableRow>
                ) : (
                  disputes.map((dispute) => {
                    const statusConfig = getStatusConfig(dispute.status);
                    const StatusIcon = statusConfig.Icon;

                    return (
                      <TableRow key={dispute.id} className="hover:bg-gray-50 transition-colors">
                        <TableCell className="font-mono text-sm">
                          {dispute.id.slice(0, 12)}...
                        </TableCell>
                        <TableCell>
                          <p className="font-medium">{dispute.escrow.itemDescription}</p>
                          <p className="text-xs text-gray-500">ID: {dispute.escrowId.slice(0, 8)}...</p>
                        </TableCell>
                        <TableCell>
                          <div className="text-sm">
                            <div className="flex items-center gap-2">
                              <User className="w-4 h-4 text-gray-500" />
                              <span className="font-medium">{dispute.raisedBy.firstName} {dispute.raisedBy.lastName}</span>
                            </div>
                            <p className="text-gray-500 text-xs mt-1">vs {dispute.otherParty.firstName} {dispute.otherParty.lastName}</p>
                          </div>
                        </TableCell>
                        <TableCell className="font-semibold">
                          {formatCurrency(dispute.amount)}
                        </TableCell>
                        <TableCell>
                          <Badge variant="outline" className={`${statusConfig.bg} ${statusConfig.color} border-current`}>
                            <StatusIcon className="w-3 h-3 mr-1" />
                            {dispute.status.replace('_', ' ')}
                          </Badge>
                        </TableCell>
                        <TableCell className="text-sm text-gray-600">
                          {formatDate(dispute.createdAt)}
                        </TableCell>
                        <TableCell className="text-right">
                          <div className="flex items-center justify-end gap-2">
                            <Button
                              variant="ghost"
                              size="sm"
                              onClick={() => router.push(`/disputes/${dispute.id}`)}
                            >
                              <Eye className="w-4 h-4 mr-1" />
                              View
                            </Button>
                            {dispute.status === 'open' && (
                              <Button
                                variant="outline"
                                size="sm"
                                onClick={() => openResolutionDialog(dispute.id)}
                              >
                                <Gavel className="w-4 h-4 mr-1" />
                                Resolve
                              </Button>
                            )}
                          </div>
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
                Showing {(page - 1) * 20 + 1} to {Math.min(page * 20, total)} of {total} disputes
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

      {/* Resolution Dialog */}
      <Dialog open={resolutionDialog.open} onOpenChange={closeResolutionDialog}>
        <DialogContent className="max-w-lg">
          <DialogHeader>
            <DialogTitle>Resolve Dispute</DialogTitle>
            <DialogDescription>
              Decide the outcome and distribute funds accordingly. This action is final.
            </DialogDescription>
          </DialogHeader>

          <div className="space-y-6 py-4">
            {/* Outcome Selection */}
            <div>
              <Label>Resolution Outcome</Label>
              <Select 
                value={resolutionDialog.outcome} 
                onValueChange={handleOutcomeChange}
              >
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

            {/* Split Amounts */}
            {resolutionDialog.outcome === 'split' && (
              <div className="grid grid-cols-2 gap-4">
                <div>
                  <Label>Buyer Amount (GH₵)</Label>
                  <Input
                    type="number"
                    step="0.01"
                    value={resolutionDialog.buyerAmount}
                    onChange={(e) =>
                      setResolutionDialog({
                        ...resolutionDialog,
                        buyerAmount: e.target.value,
                      })
                    }
                  />
                </div>
                <div>
                  <Label>Seller Amount (GH₵)</Label>
                  <Input
                    type="number"
                    step="0.01"
                    value={resolutionDialog.sellerAmount}
                    onChange={(e) =>
                      setResolutionDialog({
                        ...resolutionDialog,
                        sellerAmount: e.target.value,
                      })
                    }
                  />
                </div>
              </div>
            )}

            {/* Notes */}
            <div>
              <Label>Resolution Notes</Label>
              <Input
                placeholder="Add notes about this resolution..."
                value={resolutionDialog.notes}
                onChange={(e) =>
                  setResolutionDialog({ ...resolutionDialog, notes: e.target.value })
                }
              />
            </div>
          </div>

          <DialogFooter>
            <Button variant="outline" onClick={closeResolutionDialog}>
              Cancel
            </Button>
            <Button onClick={handleResolve}>
              Confirm Resolution
            </Button>
          </DialogFooter>
        </DialogContent>
      </Dialog>
    </div>
  );
}