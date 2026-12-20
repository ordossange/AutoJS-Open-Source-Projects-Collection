export interface DeliveryRequest {
  id: string;
  escrowId: string;
  riderId?: string;
  pickupAddress: string;
  pickupGPS: { latitude: number; longitude: number };
  deliveryAddress: string;
  deliveryGPS: { latitude: number; longitude: number };
  distance: number;
  fee: string;
  status: 'PENDING' | 'RIDER_ASSIGNED' | 'PICKED_UP' | 'IN_TRANSIT' | 'DELIVERED';
  createdAt: string;
  assignedAt?: string;
  deliveredAt?: string;
}

export interface Rider {
  id: string;
  name: string;
  phone: string;
  vehicleNumber: string;
  rating: number;
  completedDeliveries: number;
}