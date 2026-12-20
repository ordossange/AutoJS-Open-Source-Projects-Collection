// apps/admin-dashboard/src/hooks/useAdminSocket.ts
import { useEffect, useRef, useState } from 'react';
import { io, Socket } from 'socket.io-client';
import { useAuthStore } from '@/store/auth.store';

const SOCKET_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:3000';

export interface AdminEvent {
  type: string;
  data: any;
  timestamp: string;
}

export function useAdminSocket() {
  const [isConnected, setIsConnected] = useState(false);
  const [events, setEvents] = useState<AdminEvent[]>([]);
  const socketRef = useRef<Socket | null>(null);
  const { user } = useAuthStore();

  useEffect(() => {
    if (!user) return;

    const token = localStorage.getItem('admin_access_token');
    if (!token) return;

    // Prevent duplicate connections
    if (socketRef.current?.connected) return;

    const socket = io(`${SOCKET_URL}/admin`, {
      auth: { token },
      transports: ['websocket', 'polling'],
      reconnection: true,
      reconnectionAttempts: 3,
      reconnectionDelay: 2000,
      timeout: 10000,
    });

    socketRef.current = socket;

    socket.on('connect', () => {
      setIsConnected(true);
      socket.emit('admin:subscribe', { userId: user.id });
    });

    socket.on('disconnect', () => setIsConnected(false));
    socket.on('connect_error', () => setIsConnected(false));

    return () => {
      if (socket.connected) {
        socket.disconnect();
      }
    };
  }, [user?.id]);

  return {
    isConnected,
    events,
    clearEvents: () => setEvents([]),
    socket: socketRef.current,
  };
}