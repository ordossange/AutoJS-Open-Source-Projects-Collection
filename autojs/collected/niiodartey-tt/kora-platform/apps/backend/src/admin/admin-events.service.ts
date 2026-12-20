// apps/backend/src/admin/admin-events.service.ts
import { Injectable, OnModuleInit } from '@nestjs/common';
import { AdminGateway } from './admin.gateway';

@Injectable()
export class AdminEventsService implements OnModuleInit {
  private gateway: AdminGateway;

  onModuleInit() {
    // Gateway will be injected after module initialization
  }

  setGateway(gateway: AdminGateway) {
    this.gateway = gateway;
  }

  // Escrow events
  notifyNewEscrow(escrow: any) {
    if (!this.gateway) return;
    this.gateway.emitNewEscrow({
      id: escrow.id,
      reference: escrow.reference,
      amount: escrow.amount.toString(),
      currency: escrow.currency,
      status: escrow.status,
      buyerId: escrow.buyerId,
      sellerId: escrow.sellerId,
      itemDescription: escrow.itemDescription,
      createdAt: escrow.createdAt,
    });
  }

  notifyEscrowStatusChange(escrow: any, oldStatus: string, newStatus: string) {
    if (!this.gateway) return;
    this.gateway.emitEscrowStatusChange({
      id: escrow.id,
      reference: escrow.reference,
      oldStatus,
      newStatus,
      amount: escrow.amount.toString(),
      updatedAt: new Date(),
    });
  }

  // Dispute events
  notifyNewDispute(dispute: any) {
    if (!this.gateway) return;
    this.gateway.emitNewDispute({
      id: dispute.id,
      reference: dispute.reference,
      escrowId: dispute.escrowId,
      reason: dispute.reason,
      status: dispute.status,
      initiatedBy: dispute.initiatedBy,
      createdAt: dispute.createdAt,
    });
  }

  notifyDisputeResolved(dispute: any, resolution: string) {
    if (!this.gateway) return;
    this.gateway.emitDisputeResolved({
      id: dispute.id,
      reference: dispute.reference,
      escrowId: dispute.escrowId,
      resolution,
      status: dispute.status,
      resolvedAt: dispute.resolvedAt,
    });
  }

  // Transaction events
  notifyNewTransaction(transaction: any) {
    if (!this.gateway) return;
    this.gateway.emitNewTransaction({
      id: transaction.id,
      reference: transaction.reference,
      type: transaction.type,
      amount: transaction.amount.toString(),
      status: transaction.status,
      userId: transaction.userId,
      createdAt: transaction.createdAt,
    });
  }

  notifyTransactionStatusChange(transaction: any, oldStatus: string, newStatus: string) {
    if (!this.gateway) return;
    this.gateway.emitTransactionStatusChange({
      id: transaction.id,
      reference: transaction.reference,
      oldStatus,
      newStatus,
      amount: transaction.amount.toString(),
      updatedAt: new Date(),
    });
  }

  // User events
  notifyNewUser(user: any) {
    if (!this.gateway) return;
    this.gateway.emitNewUser({
      id: user.id,
      firstName: user.firstName,
      lastName: user.lastName,
      email: user.email,
      phone: user.phone,
      createdAt: user.createdAt,
    });
  }

  // Withdrawal events
  notifyWithdrawalRequest(withdrawal: any) {
    if (!this.gateway) return;
    this.gateway.emitWithdrawalRequest({
      id: withdrawal.id,
      reference: withdrawal.reference,
      amount: withdrawal.amount.toString(),
      status: withdrawal.status,
      userId: withdrawal.userId,
      createdAt: withdrawal.createdAt,
    });
  }

  // System events
  notifySystemAlert(level: 'info' | 'warning' | 'error' | 'critical', message: string, details?: any) {
    if (!this.gateway) return;
    this.gateway.emitSystemAlert({ level, message, details });
  }

  notifySystemError(error: { service: string; message: string; stack?: string }) {
    if (!this.gateway) return;
    this.gateway.emitSystemError(error);
  }

  // Generic broadcast
  broadcast(event: string, data: any) {
    if (!this.gateway) return;
    this.gateway.broadcastToAdmins(event, data);
  }

  // Get connected admins count
  getConnectedAdminsCount(): number {
    if (!this.gateway) return 0;
    return this.gateway.getConnectedAdminsCount();
  }
}