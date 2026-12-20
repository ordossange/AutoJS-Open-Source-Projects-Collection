// FILE: apps/admin-dashboard/src/components/RealtimeFeed.tsx
'use client';

import { useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import { Button } from '@/components/ui/button';
import { ScrollArea } from '@/components/ui/scroll-area';
import { useAdminSocket } from '@/hooks/useAdminSocket';
import { formatDate, formatCurrency } from '@/lib/utils';
import { 
  Activity,
  Shield,
  Scale,
  DollarSign,
  UserPlus,
  TrendingUp,
  AlertTriangle,
  X,
  Circle
} from 'lucide-react';

const EVENT_ICONS: Record<string, any> = {
  'escrow:created': Shield,
  'escrow:status_changed': Shield,
  'dispute:created': Scale,
  'dispute:resolved': Scale,
  'transaction:created': DollarSign,
  'transaction:status_changed': DollarSign,
  'user:registered': UserPlus,
  'withdrawal:requested': TrendingUp,
  'system:alert': AlertTriangle,
  'system:error': AlertTriangle,
};

const EVENT_COLORS: Record<string, string> = {
  'escrow:created': 'text-blue-600',
  'escrow:status_changed': 'text-blue-500',
  'dispute:created': 'text-red-600',
  'dispute:resolved': 'text-green-600',
  'transaction:created': 'text-green-600',
  'transaction:status_changed': 'text-yellow-600',
  'user:registered': 'text-purple-600',
  'withdrawal:requested': 'text-orange-600',
  'system:alert': 'text-yellow-600',
  'system:error': 'text-red-600',
};

export function RealtimeFeed() {
  const { isConnected, events, clearEvents } = useAdminSocket();
  const [isMinimized, setIsMinimized] = useState(false);

  if (isMinimized) {
    return (
      <div className="fixed bottom-4 right-4 z-50">
        <Button
          onClick={() => setIsMinimized(false)}
          className="rounded-full shadow-lg"
          size="lg"
        >
          <Activity className="w-5 h-5 mr-2" />
          Live Feed ({events.length})
        </Button>
      </div>
    );
  }

  return (
    <div className="fixed bottom-4 right-4 z-50 w-96">
      <Card className="shadow-2xl">
        <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-3">
          <div className="flex items-center gap-2">
            <Activity className="w-5 h-5" />
            <CardTitle className="text-base">Real-time Activity</CardTitle>
            <div className="flex items-center gap-1">
              <Circle
                className={`w-2 h-2 ${
                  isConnected ? 'fill-green-500 text-green-500' : 'fill-gray-400 text-gray-400'
                } animate-pulse`}
              />
              <span className="text-xs text-gray-500">
                {isConnected ? 'Connected' : 'Disconnected'}
              </span>
            </div>
          </div>
          <div className="flex items-center gap-2">
            {events.length > 0 && (
              <Button
                variant="ghost"
                size="sm"
                onClick={clearEvents}
                className="h-7 text-xs"
              >
                Clear
              </Button>
            )}
            <Button
              variant="ghost"
              size="sm"
              onClick={() => setIsMinimized(true)}
              className="h-7 w-7 p-0"
            >
              <X className="w-4 h-4" />
            </Button>
          </div>
        </CardHeader>
        <CardContent className="p-0">
          <ScrollArea className="h-[400px]">
            <div className="p-4 space-y-3">
              {events.length === 0 ? (
                <div className="text-center py-8 text-gray-500">
                  <Activity className="w-12 h-12 mx-auto mb-4 text-gray-400" />
                  <p className="text-sm">No recent activity</p>
                  <p className="text-xs mt-1">Events will appear here in real-time</p>
                </div>
              ) : (
                events.map((event, index) => {
                  const Icon = EVENT_ICONS[event.type] || Activity;
                  const color = EVENT_COLORS[event.type] || 'text-gray-600';

                  return (
                    <div
                      key={`${event.timestamp}-${index}`}
                      className="flex items-start gap-3 p-3 bg-gray-50 rounded-lg hover:bg-gray-100 transition-colors"
                    >
                      <Icon className={`w-5 h-5 mt-0.5 ${color}`} />
                      <div className="flex-1 min-w-0">
                        <div className="flex items-center justify-between gap-2 mb-1">
                          <Badge variant="outline" className="text-xs">
                            {event.type.split(':')[0]}
                          </Badge>
                          <span className="text-xs text-gray-500">
                            {formatDate(event.timestamp)}
                          </span>
                        </div>
                        <p className="text-sm font-medium text-gray-900">
                          {getEventTitle(event)}
                        </p>
                        <p className="text-xs text-gray-600 mt-1">
                          {getEventDescription(event)}
                        </p>
                      </div>
                    </div>
                  );
                })
              )}
            </div>
          </ScrollArea>
        </CardContent>
      </Card>
    </div>
  );
}

function getEventTitle(event: any): string {
  switch (event.type) {
    case 'escrow:created':
      return 'New Escrow Created';
    case 'escrow:status_changed':
      return 'Escrow Status Changed';
    case 'dispute:created':
      return 'New Dispute Opened';
    case 'dispute:resolved':
      return 'Dispute Resolved';
    case 'transaction:created':
      return 'New Transaction';
    case 'transaction:status_changed':
      return 'Transaction Updated';
    case 'user:registered':
      return 'New User Registered';
    case 'withdrawal:requested':
      return 'Withdrawal Requested';
    case 'system:alert':
      return 'System Alert';
    case 'system:error':
      return 'System Error';
    default:
      return event.type;
  }
}

function getEventDescription(event: any): string {
  switch (event.type) {
    case 'escrow:created':
      return `${event.data.reference} - ${formatCurrency(event.data.amount)}`;
    case 'escrow:status_changed':
      return `${event.data.reference}: ${event.data.oldStatus} → ${event.data.newStatus}`;
    case 'dispute:created':
      return `${event.data.reference} - ${event.data.reason}`;
    case 'dispute:resolved':
      return `${event.data.reference} - ${event.data.resolution}`;
    case 'transaction:created':
      return `${event.data.type} - ${formatCurrency(event.data.amount)}`;
    case 'user:registered':
      return `${event.data.firstName} ${event.data.lastName}`;
    case 'withdrawal:requested':
      return `${event.data.reference} - ${formatCurrency(event.data.amount)}`;
    case 'system:alert':
      return event.data.message;
    case 'system:error':
      return event.data.message;
    default:
      return '';
  }
}