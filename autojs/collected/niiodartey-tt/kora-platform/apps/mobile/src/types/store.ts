export interface AuthState {
  user: User | null;
  tokens: AuthTokens | null;
  isAuthenticated: boolean;
  isLoading: boolean;
  login: (phone: string, pin: string) => Promise<void>;
  logout: () => Promise<void>;
  refreshToken: () => Promise<void>;
  setUser: (user: User) => void;
}

export interface EscrowState {
  escrows: Escrow[];
  summary: EscrowSummary | null;
  selectedEscrow: Escrow | null;
  isLoading: boolean;
  fetchEscrows: () => Promise<void>;
  fetchSummary: () => Promise<void>;
  createEscrow: (data: CreateEscrowDto) => Promise<Escrow>;
  fundEscrow: (escrowId: string, provider: PaymentProvider, phone: string, pin: string) => Promise<void>;
  releaseEscrow: (escrowId: string, pin: string) => Promise<void>;
}

export interface UIState {
  isOnline: boolean;
  activeModal: string | null;
  toastMessage: string | null;
  isLoading: boolean;
  setOnline: (status: boolean) => void;
  showToast: (message: string, type: 'success' | 'error' | 'info') => void;
  hideToast: () => void;
  showModal: (modalId: string) => void;
  hideModal: () => void;
}