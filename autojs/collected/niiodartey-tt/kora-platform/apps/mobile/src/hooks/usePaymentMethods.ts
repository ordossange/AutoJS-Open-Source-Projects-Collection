import { usePaymentMethodsStore } from '@store/paymentMethodsStore';

export const usePaymentMethods = () => {
  const { methods, defaultMethod, isLoading, fetchMethods, linkMethod, removeMethod, setDefault } =
    usePaymentMethodsStore();

  return {
    methods,
    defaultMethod,
    isLoading,
    fetchMethods,
    linkMethod,
    removeMethod,
    setDefault,
  };
};
