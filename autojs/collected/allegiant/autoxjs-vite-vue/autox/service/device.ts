export default {
  GetDeviceWidth(params: string) {
    console.log("getDeviceWidth", params);
    return device.width.toString();
  },
  GetDeviceHeight(params: string) {
    console.log("getDeviceHeight", params);
    return device.height.toString();
  },
  GetDeviceBrand(params: string) {
    console.log("getDeviceBrand", params);
    return device.brand;
  },
  GetDeviceModel(params: string) {
    console.log("getDeviceModel", params);
    return device.model;
  },
  GetDeviceProduct(params: string) {
    console.log("getDeviceProduct", params);
    return device.product;
  },
  GetDeviceBattery(params: string) {
    console.log("getDeviceBattery", params);
    let battery = device.getBattery().toFixed(0);
    return battery;
  },
  DeviceVibrate(params: string) {
    console.log("DeviceVibrate", params);
    device.vibrate(1000);
    return "autox.js say: ok";
  },
};
