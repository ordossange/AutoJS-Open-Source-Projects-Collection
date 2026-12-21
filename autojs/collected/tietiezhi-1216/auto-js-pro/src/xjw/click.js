const width = device.width;
const height = device.height;

function main() {
  log(files.exists("/sdcard/embedded.apk"));
  runtime.loadDex("/sdcard/embedded.apk");

  const env = com.Ble.Env;
  const device = com.Ble.Device;
  const mouse = com.Ble.Mouse;
  const Keyboard = com.Ble.Keyboard;

  env.INSTANCE.init(context);

  device.INSTANCE.connect();

  device.INSTANCE.state();

  while (true) {
    console.log("1", width / 2, height / 3);
    mouse.INSTANCE.swipe(width / 2, height / 2, width / 2, height / 2 - 400);
    sleep(3000);
    console.log("2");
  }
}

main();
