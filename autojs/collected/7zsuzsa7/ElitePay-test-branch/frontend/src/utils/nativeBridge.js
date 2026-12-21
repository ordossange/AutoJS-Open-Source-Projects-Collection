export const isNativeApp = () => {
  return typeof window !== 'undefined' && 
         window.navigator && 
         window.navigator.userAgent && 
         window.navigator.userAgent.indexOf("ElitepayApp") > -1;
};

export const callNative = (action, params = {}) => {
  return new Promise((resolve) => {
    if (!isNativeApp()) {
      resolve({ success: false, error: 'not_in_app' });
      return;
    }
    window.ElitePay.call(action, params, (res) => {
      resolve(res);
    });
  });
};
