// apps/admin-dashboard/src/app/(dashboard)/escrows/page.tsx
// COMPLETE VISUAL REDESIGN: Premium escrows management page — international SaaS standard
// Uniform with users page, modern filters, hover actions, better table, status badges

'use client';

import { useEffect, useState } from 'react';
import { useRouter } from 'next/navigation';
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
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from '@/components/ui/dialog';
import { escrowsService, Escrow } from '@/services/escrows.service';
import { formatCurrency, formatDate } from '@/lib/utils';
import { 
  Search, 
  Eye, 
  ChevronLeft, 
  ChevronRight,
  ShieldCheck,
  Clock,
  Truck,
  Package,
  CheckCircle,
  AlertCircle,
  XCircle,
  MoreVertical,
} from 'lucide-react';
import { toast } from 'sonner';

export default function EscrowsPage() {
  const router = useRouter();
  const [escrows, setEscrows] = useState<Escrow[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [search, setSearch] = useState('');
  const [statusFilter, setStatusFilter] = useState<string>('all');
  const [page, setPage] = useState(1);
  const [totalPages, setTotalPages] = useState(1);
  const [total, setTotal] = useState(0);

  const [actionDialog, setActionDialog] = useState<{
    open: boolean;
    escrowId: string | null;
    type: 'release' | 'refund';
    reason: string;
  }>({ open: false, escrowId: null, type: 'release', reason: '' });

  const loadEscrows = async () => {
    setIsLoading(true);
    try {
      const response = await escrowsService.getEscrows({
        page,
        search: search || undefined,
        status: statusFilter === 'all' ? undefined : statusFilter,
      });
      setEscrows(response.data);
      setTotal(response.total);
      setTotalPages(response.totalPages);
    } catch (error) {
      console.error('Failed to load escrows:', error);
      toast.error('Failed to load escrows');
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    loadEscrows();
  }, [page, search, statusFilter]);

  const handleSearch = (value: string) => {
    setSearch(value);
    setPage(1);
  };

  const handleStatusChange = (value: string) => {
    setStatusFilter(value);
    setPage(1);
  };

  const openActionDialog = (escrowId: string, type: 'release' | 'refund') => {
    setActionDialog({ open: true, escrowId, type, reason: '' });
  };

  const closeActionDialog = () => {
    setActionDialog({ ...actionDialog, open: false });
  };

  const handleAction = async () => {
    if (!actionDialog.escrowId) return;

    try {
      if (actionDialog.type === 'release') {
        await escrowsService.releaseFunds(actionDialog.escrowId, actionDialog.reason);
        toast.success('Funds released to seller');
      } else {
        await escrowsService.refundBuyer(actionDialog.escrowId, actionDialog.reason);
        toast.success('Funds refunded to buyer');
      }
      loadEscrows();
      closeActionDialog();
    } catch (error) {
      toast.error('Action failed');
    }
  };

  const getStatusConfig = (status: string) => {
    switch (status.toUpperCase()) {
      case 'PENDING': return { Icon: Clock, color: 'text-amber-600', bg: 'bg-amber-50' };
      case 'FUNDED': return { Icon: ShieldCheck, color: 'text-blue-600', bg: 'bg-blue-50' };
      case 'GOODS_SHIPPED': return { Icon: Truck, color: 'text-indigo-600', bg: 'bg-indigo-50' };
      case 'GOODS_DELIVERED': return { Icon: Package, color: 'text-purple-600', bg: 'bg-purple-50' };
      case 'COMPLETED': return { Icon: CheckCircle, color: 'text-green-600', bg: 'bg-green-50' };
      case 'DISPUTED': return { Icon: AlertCircle, color: 'text-red-600', bg: 'bg-red-50' };
      case 'CANCELLED': return { Icon: XCircle, color: 'text-gray-600', bg: 'bg-gray-50' };
      default: return { Icon: Clock, color: 'text-gray-600', bg: 'bg-gray-50' };
    }
  };

  return (
    <div className="space-y-6">
      {/* Header */}
      <div>
        <h1 className="text-3xl font-bold text-gray-900">Escrows Management</h1>
        <p className="text-gray-500 mt-1">Monitor and manage all active escrow transactions</p>
      </div>

      <Card>
        <CardHeader>
          <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
            <CardTitle className="text-xl">All Escrows</CardTitle>
            
            <div className="flex flex-col sm:flex-row gap-3">
              <div className="relative">
                <Search className="absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-gray-400" />
                <Input
                  placeholder="Search by ID, item, or user..."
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
                  <SelectItem value="PENDING">Pending</SelectItem>
                  <SelectItem value="FUNDED">Funded</SelectItem>
                  <SelectItem value="GOODS_SHIPPED">Shipped</SelectItem>
                  <SelectItem value="GOODS_DELIVERED">Delivered</SelectItem>
                  <SelectItem value="COMPLETED">Completed</SelectItem>
                  <SelectItem value="DISPUTED">Disputed</SelectItem>
                  <SelectItem value="CANCELLED">Cancelled</SelectItem>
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
                  <TableHead>Escrow ID</TableHead>
                  <TableHead>Item</TableHead>
                  <TableHead>Parties</TableHead>
                  <TableHead>Amount</TableHead>
                  <TableHead>Status</TableHead>
                  <TableHead>Created</TableHead>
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
                ) : escrows.length === 0 ? (
                  <TableRow>
                    <TableCell colSpan={7} className="text-center py-12 text-gray-500">
                      No escrows found
                    </TableCell>
                  </TableRow>
                ) : (
                  escrows.map((escrow) => {
                    const statusConfig = getStatusConfig(escrow.status);
                    const StatusIcon = statusConfig.Icon;

                    return (
                      <TableRow key={escrow.id} className="hover:bg-gray-50 transition-colors">
                        <TableCell className="font-mono text-sm">
                          {escrow.id.slice(0, 12)}...
                        </TableCell>
                        <TableCell>
                          <p className="font-medium">{escrow.itemDescription}</p>
                        </TableCell>
                        <TableCell>
                          <div className="text-sm">
                            <p className="font-medium">Buyer: {escrow.buyer.firstName} {escrow.buyer.lastName}</p>
                            <p className="text-gray-500">Seller: {escrow.seller.firstName} {escrow.seller.lastName}</p>
                          </div>
                        </TableCell>
                        <TableCell className="font-semibold">
                          {formatCurrency(escrow.amount)}
                        </TableCell>
                        <TableCell>
                          <Badge variant="outline" className={`${statusConfig.bg} ${statusConfig.color} border-current`}>
                            <StatusIcon className="w-3 h-3 mr-1" />
                            {escrow.status.replace('_', ' ')}
                          </Badge>
                        </TableCell>
                        <TableCell className="text-sm text-gray-600">
                          {formatDate(escrow.createdAt)}
                        </TableCell>
                        <TableCell className="text-right">
                          <div className="flex items-center justify-end gap-2">
                            <Button
                              variant="ghost"
                              size="sm"
                              onClick={() => router.push(`/escrows/${escrow.id}`)}
                            >
                              <Eye className="w-4 h-4 mr-1" />
                              View
                            </Button>
                            {escrow.status === 'GOODS_DELIVERED' && (
                              <Button
                                variant="outline"
                                size="sm"
                                onClick={() => openActionDialog(escrow.id, 'release')}
                              >
                                <CheckCircle className="w-4 h-4 mr-1" />
                                Release
                              </Button>
                            )}
                            {['FUNDED', 'GOODS_SHIPPED', 'GOODS_DELIVERED'].includes(escrow.status) && (
                              <Button
                                variant="outline"
                                size="sm"
                                onClick={() => openActionDialog(escrow.id, 'refund')}
                                className="text-red-600 hover:text-red-700 hover:bg-red-50"
                              >
                                <XCircle className="w-4 h-4 mr-1" />
                                Refund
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
                Showing {(page - 1) * 20 + 1} to {Math.min(page * 20, total)} of {total} escrows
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

      {/* Action Confirmation Dialog */}
      <Dialog open={actionDialog.open} onOpenChange={closeActionDialog}>
        <DialogContent>
          <DialogHeader>
            <DialogTitle>
              {actionDialog.type === 'release' ? 'Release Funds to Seller' : 'Refund Funds to Buyer'}
            </DialogTitle>
            <DialogDescription>
              {actionDialog.type === 'release'
                ? 'This will mark the escrow as completed and release funds to the seller. This action cannot be undone.'
                : 'This will cancel the escrow and refund funds to the buyer. This action cannot be undone.'}
            </DialogDescription>
          </DialogHeader>
          <div className="space-y-4 py-4">
            <div>
              <label className="text-sm font-medium block mb-2">Reason (Optional)</label>
              <Input
                placeholder="Enter reason for admin action..."
                value={actionDialog.reason}
                onChange={(e) =>
                  setActionDialog({ ...actionDialog, reason: e.target.value })
                }
              />
            </div>
          </div>
          <DialogFooter>
            <Button variant="outline" onClick={closeActionDialog}>
              Cancel
            </Button>
            <Button 
              variant={actionDialog.type === 'refund' ? 'destructive' : 'default'}
              onClick={handleAction}
            >
              Confirm {actionDialog.type === 'release' ? 'Release' : 'Refund'}
            </Button>
          </DialogFooter>
        </DialogContent>
      </Dialog>
    </div>
  );
}