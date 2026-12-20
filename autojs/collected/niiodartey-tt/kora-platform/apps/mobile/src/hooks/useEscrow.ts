import { useEscrowStore } from '@store/escrowStore';

export const useEscrow = () => {
  const {
    escrows,
    summary,
    selectedEscrow,
    isLoading,
    fetchEscrows,
    fetchSummary,
    createEscrow,
    fundEscrow,
    releaseEscrow,
  } = useEscrowStore();

  return {
    escrows,
    summary,
    selectedEscrow,
    isLoading,
    fetchEscrows,
    fetchSummary,
    createEscrow,
    fundEscrow,
    releaseEscrow,
  };
};
