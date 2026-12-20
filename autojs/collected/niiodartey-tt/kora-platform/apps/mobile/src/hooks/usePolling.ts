import { useEffect, useRef, useState } from 'react';

interface PollingOptions {
  interval?: number; // milliseconds
  maxAttempts?: number;
  onSuccess?: () => void;
  onError?: (error: any) => void;
  onTimeout?: () => void;
}

export const usePolling = (
  pollFunction: () => Promise<any>,
  shouldPoll: boolean,
  options: PollingOptions = {}
) => {
  const { interval = 3000, maxAttempts = 40, onSuccess, onError, onTimeout } = options;

  const [attempts, setAttempts] = useState(0);
  const [isPolling, setIsPolling] = useState(false);
  const intervalRef = useRef<NodeJS.Timeout | null>(null);

  useEffect(() => {
    if (!shouldPoll) {
      stopPolling();
      return;
    }

    setIsPolling(true);
    setAttempts(0);

    const poll = async () => {
      try {
        const result = await pollFunction();
        
        // Check if polling should continue
        if (result.status === 'COMPLETED') {
          stopPolling();
          onSuccess?.();
        } else if (result.status === 'FAILED') {
          stopPolling();
          onError?.(new Error('Operation failed'));
        } else {
          // Increment attempt count
          setAttempts((prev) => {
            const newAttempts = prev + 1;
            if (newAttempts >= maxAttempts) {
              stopPolling();
              onTimeout?.();
            }
            return newAttempts;
          });
        }
      } catch (error) {
        stopPolling();
        onError?.(error);
      }
    };

    // Initial poll
    poll();

    // Set up interval
    intervalRef.current = setInterval(poll, interval);

    return () => {
      stopPolling();
    };
  }, [shouldPoll]);

  const stopPolling = () => {
    if (intervalRef.current) {
      clearInterval(intervalRef.current);
      intervalRef.current = null;
    }
    setIsPolling(false);
  };

  return { isPolling, attempts, stopPolling };
};
