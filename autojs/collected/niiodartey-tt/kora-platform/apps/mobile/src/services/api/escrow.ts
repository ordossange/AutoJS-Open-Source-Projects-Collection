import { apiClient } from './client';

export interface CreateEscrowDto {
  sellerPhone: string;
  amount: string;
  itemDescription: string;
  requireDelivery: boolean;
  itemCategory?: string;
  deliveryMethod?: string;
}

export interface PartnerLookupResponse {
  id: string;
  firstName: string;
  lastName: string;
  phone: string;
  isKoraUser: boolean;
}

export interface EscrowResponse {
  id: string;
  reference: string;
  status: 'PENDING' | 'FUNDED' | 'GOODS_SHIPPED' | 'GOODS_DELIVERED' | 'COMPLETED' | 'DISPUTED' | 'CANCELLED';
  itemDescription: string;
  amount: string;
  fee: string;
  totalAmount: string;
  buyerId: string;
  buyerPhone: string;
  buyer: {
    id: string;
    firstName: string;
    lastName: string;
    email: string;
    phone: string;
  };
  sellerId?: string;
  sellerPhone: string;
  seller?: {
    id: string;
    firstName: string;
    lastName: string;
    email: string;
    phone: string;
  };
  requireDelivery: boolean;
  itemCategory?: string;
  chatId?: string | null;
  createdAt: string;
  updatedAt: string;
  fundedAt?: string;
  shippedAt?: string;
  deliveredAt?: string;
  completedAt?: string;
  
  // CRITICAL FIX: Timer fields
  expiresAt?: string;        // When PENDING escrow expires (5 min in dev)
  shipmentDeadline?: string; // When FUNDED escrow expires (10 min in dev)
  autoRefunded?: boolean;    // Was auto-refunded
}

export interface EscrowListResponse {
  data: EscrowResponse[];
  total: number;
  page: number;
  limit: number;
}

export interface FundEscrowDto {
  escrowId: string;
  provider: 'MTN_MOMO' | 'VODAFONE_CASH' | 'AIRTEL_MONEY';
  phoneNumber: string;
}

export interface FundEscrowDirectDto {
  escrowId: string;
  provider: 'MTN_MOMO' | 'VODAFONE_CASH' | 'AIRTEL_MONEY';
  phoneNumber: string;
}

export interface FundEscrowResponse {
  paymentReference: string;
  message: string;
}

export interface DisputeEscrowDto {
  reason: string;
  details: string;
  attachments?: string[];
}

export class EscrowApiService {
  // ✅ FIXED: Preserves error response data for better debugging
  async createEscrow(data: CreateEscrowDto): Promise<EscrowResponse> {
    try {
      console.log('📤 Sending createEscrow request:', JSON.stringify(data, null, 2));
      const response = await apiClient.post<EscrowResponse>('/escrow', data);
      console.log('📥 Received createEscrow response:', JSON.stringify(response.data, null, 2));
      return response.data;
    } catch (error: any) {
      // Log the full error for debugging
      console.error('❌ createEscrow API error:', {
        message: error.message,
        status: error.response?.status,
        statusText: error.response?.statusText,
        data: error.response?.data,
      });

      if (error.response) {
        // Create error with meaningful message but preserve response
        const errorMessage = 
          error.response?.data?.message || 
          error.response?.data?.error ||
          error.response?.data?.errors?.[0]?.message ||
          `Failed to create escrow (${error.response.status})`;
        
        const apiError = new Error(errorMessage);
        // Attach the full response so caller can access it
        (apiError as any).response = error.response;
        throw apiError;
      }
      
      // For network errors
      throw error;
    }
  }

  async lookupPartner(phone: string): Promise<PartnerLookupResponse | null> {
    try {
      const encodedPhone = encodeURIComponent(phone);
      const response = await apiClient.get<PartnerLookupResponse>(
        `/escrow/partner/lookup?phone=${encodedPhone}`
      );
      return response.data;
    } catch (error: any) {
      if (error.response?.status === 404) {
        return null;
      }
      const message = error.response?.data?.message || 'Failed to lookup partner';
      throw new Error(message);
    }
  }

  async fundEscrow(data: FundEscrowDto): Promise<FundEscrowResponse> {
    try {
      const response = await apiClient.post<FundEscrowResponse>(
        '/escrow/fund-direct',
        data
      );
      return response.data;
    } catch (error: any) {
      const message =
        error.response?.data?.message || 'Failed to initiate funding';
      throw new Error(message);
    }
  }

  async fundEscrowDirect(data: FundEscrowDirectDto): Promise<FundEscrowResponse> {
    try {
      const response = await apiClient.post<FundEscrowResponse>(
        '/escrow/fund-direct',
        data
      );
      return response.data;
    } catch (error: any) {
      const message =
        error.response?.data?.message || 'Failed to initiate funding';
      throw new Error(message);
    }
  }

  async getEscrows(
    page: number = 1,
    limit: number = 10
  ): Promise<EscrowListResponse> {
    try {
      const response = await apiClient.get<EscrowListResponse>(
        `/escrow?page=${page}&limit=${limit}`
      );
      return response.data;
    } catch (error: any) {
      const message =
        error.response?.data?.message || 'Failed to fetch escrows';
      throw new Error(message);
    }
  }

  async getEscrow(escrowId: string): Promise<EscrowResponse> {
    try {
      const timestamp = Date.now();
      const response = await apiClient.get<EscrowResponse>(
        `/escrow/${escrowId}?_t=${timestamp}`
      );
      return response.data;
    } catch (error: any) {
      const message = error.response?.data?.message || 'Failed to fetch escrow';
      throw new Error(message);
    }
  }

  async markAsShipped(escrowId: string): Promise<{ status: string; message: string }> {
    try {
      const response = await apiClient.post(`/escrow/${escrowId}/ship`);
      return response.data;
    } catch (error: any) {
      if (error.response?.status === 404) {
        try {
          const response = await apiClient.post(`/escrow/ship`, { escrowId });
          return response.data;
        } catch (altError: any) {
          const message = altError.response?.data?.message || 'Failed to mark as shipped';
          throw new Error(message);
        }
      }
      const message = error.response?.data?.message || 'Failed to mark as shipped';
      throw new Error(message);
    }
  }

  async markAsDelivered(escrowId: string): Promise<{ status: string; message: string }> {
    try {
      const response = await apiClient.post(`/escrow/${escrowId}/deliver`);
      return response.data;
    } catch (error: any) {
      if (error.response?.status === 404) {
        try {
          const response = await apiClient.post(`/escrow/deliver`, { escrowId });
          return response.data;
        } catch (altError: any) {
          const message = altError.response?.data?.message || 'Failed to mark as delivered';
          throw new Error(message);
        }
      }
      const message = error.response?.data?.message || 'Failed to mark as delivered';
      throw new Error(message);
    }
  }

  async releaseEscrow(data: {
    escrowId: string;
    pin: string;
  }): Promise<{ status: string; message: string }> {
    try {
      const response = await apiClient.post('/escrow/release', data);
      return response.data;
    } catch (error: any) {
      const message = error.response?.data?.message || 'Failed to release escrow';
      throw new Error(message);
    }
  }

  async refundEscrow(
    escrowId: string,
    pin: string
  ): Promise<{ status: string; message: string }> {
    try {
      const response = await apiClient.post(`/escrow/${escrowId}/refund`, {
        pin,
      });
      return response.data;
    } catch (error: any) {
      const message = error.response?.data?.message || 'Failed to refund escrow';
      throw new Error(message);
    }
  }

  async createDispute(
    data: DisputeEscrowDto
  ): Promise<{ status: string; message: string }> {
    try {
      const response = await apiClient.post('/escrow/dispute', data);
      return response.data;
    } catch (error: any) {
      const message = error.response?.data?.message || 'Failed to create dispute';
      throw new Error(message);
    }
  }

  async cancelEscrow(
    escrowId: string
  ): Promise<{ status: string; message: string }> {
    try {
      const response = await apiClient.post(`/escrow/${escrowId}/cancel`);
      return response.data;
    } catch (error: any) {
      const message = error.response?.data?.message || 'Failed to cancel escrow';
      throw new Error(message);
    }
  }

  async acceptPaymentRequest(
    escrowId: string,
    pin: string
  ): Promise<{ status: string; message: string }> {
    try {
      const response = await apiClient.post(
        `/escrow/payment-request/${escrowId}/accept`,
        { pin }
      );
      return response.data;
    } catch (error: any) {
      const message =
        error.response?.data?.message || 'Failed to accept payment request';
      throw new Error(message);
    }
  }

  async declinePaymentRequest(
    escrowId: string,
    reason?: string
  ): Promise<{ status: string; message: string }> {
    try {
      const response = await apiClient.post(
        `/escrow/payment-request/${escrowId}/decline`,
        { reason }
      );
      return response.data;
    } catch (error: any) {
      const message =
        error.response?.data?.message || 'Failed to decline payment request';
      throw new Error(message);
    }
  }
}

const escrowApiService = new EscrowApiService();
export default escrowApiService;