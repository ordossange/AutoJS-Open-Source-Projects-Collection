// FILE: apps/admin-dashboard/src/providers/NotificationProvider.tsx
'use client';

import { useEffect } from 'react';
import { useAdminSocket } from '@/hooks/useAdminSocket';
import { toast } from 'sonner';
import { formatCurrency } from '@/lib/utils';
import { 
  Shield, 
  Scale, 
  DollarSign, 
  AlertTriangle, 
  UserPlus,
  TrendingUp 
} from 'lucide-react';

const EVENT_CONFIG = {
  'escrow:created': {
    title: 'New Escrow Created',
    icon: Shield,
    color: 'text-blue-600',
  },
  'escrow:status_changed': {
    title: 'Escrow Status Changed',
    icon: Shield,
    color: 'text-blue-600',
  },
  'dispute:created': {
    title: 'New Dispute Opened',
    icon: Scale,
    color: 'text-red-600',
  },
  'dispute:resolved': {
    title: 'Dispute Resolved',
    icon: Scale,
    color: 'text-green-600',
  },
  'transaction:created': {
    title: 'New Transaction',
    icon: DollarSign,
    color: 'text-green-600',
  },
  'transaction:status_changed': {
    title: 'Transaction Updated',
    icon: DollarSign,
    color: 'text-yellow-600',
  },
  'user:registered': {
    title: 'New User Registered',
    icon: UserPlus,
    color: 'text-purple-600',
  },
  'withdrawal:requested': {
    title: 'Withdrawal Requested',
    icon: TrendingUp,
    color: 'text-orange-600',
  },
  'system:alert': {
    title: 'System Alert',
    icon: AlertTriangle,
    color: 'text-yellow-600',
  },
  'system:error': {
    title: 'System Error',
    icon: AlertTriangle,
    color: 'text-red-600',
  },
};

export function NotificationProvider({ children }: { children: React.ReactNode }) {
  const { isConnected, events } = useAdminSocket();

  useEffect(() => {
    if (isConnected) {
      toast.success('Real-time updates connected', {
        duration: 2000,
      });
    }
  }, [isConnected]);

  useEffect(() => {
    if (events.length === 0) return;

    const latestEvent = events[0];
    const config = EVENT_CONFIG[latestEvent.type as keyof typeof EVENT_CONFIG];

    if (!config) return;

    const Icon = config.icon;
    const message = formatEventMessage(latestEvent);

    // Show toast notification
    toast(config.title, {
      description: message,
      icon: <Icon className={`w-5 h-5 ${config.color}`} />,
      duration: 5000,
    });

    // Play notification sound (optional)
    // playNotificationSound();
  }, [events]);

  return <>{children}</>;
}

function formatEventMessage(event: any): string {
  switch (event.type) {
    case 'escrow:created':
      return `${event.data.reference} - ${formatCurrency(event.data.amount)}`;

    case 'escrow:status_changed':
      return `${event.data.reference}: ${event.data.oldStatus} → ${event.data.newStatus}`;

    case 'dispute:created':
      return `${event.data.reference} - ${event.data.reason}`;

    case 'dispute:resolved':
      return `${event.data.reference} - Resolution: ${event.data.resolution}`;

    case 'transaction:created':
      return `${event.data.type} - ${formatCurrency(event.data.amount)}`;

    case 'transaction:status_changed':
      return `${event.data.reference}: ${event.data.oldStatus} → ${event.data.newStatus}`;

    case 'user:registered':
      return `${event.data.firstName} ${event.data.lastName} (${event.data.email})`;

    case 'withdrawal:requested':
      return `${event.data.reference} - ${formatCurrency(event.data.amount)}`;
    
    case 'system:alert':
      return event.data.message;
    
    case 'system:error':
      return `${event.data.service}: ${event.data.message}`;
    
    default:
      return 'New event received';
  }
}

// Optional: Add notification sound
function playNotificationSound() {
  if (typeof Audio !== 'undefined') {
    const audio = new Audio('/notification.mp3');
    audio.volume = 0.3;
    audio.play().catch(() => {
      // Ignore errors (e.g., user hasn't interacted with page yet)
    });
  }
}