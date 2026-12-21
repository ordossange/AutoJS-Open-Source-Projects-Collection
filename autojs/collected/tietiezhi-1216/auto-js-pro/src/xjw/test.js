// function main() {
//   runtime.loadDex("/sdcard/embedded.apk");
//   const env = com.Ble.Env;
//   const device = com.Ble.Device;
//   const mouse = com.Ble.Mouse;
//   const Keyboard = com.Ble.Keyboard;
//   //设备相关方法
//   env.INSTANCE.init(context); //初始化
//   device.INSTANCE.connect(); //连接当前设备的蓝牙
//   console.log(device.INSTANCE.state());

//   console.log(mouse.INSTANCE);

//   //   //鼠标相关方法
//   //   mouse.INSTANCE.click(100, 200); //点击
//   //   mouse.INSTANCE.down(100, 200); //按下
//   //   mouse.INSTANCE.move(100, 200); //滑动
//   //   mouse.INSTANCE.up(); //抬起
//   //   mouse.INSTANCE.swipe(100, 200, 300, 400); //滑动
//   //   mouse.INSTANCE.swipe1(100, 200, 300, 400, 10, 1000); //滑动1
//   //   mouse.INSTANCE.press(100, 100, 100); //长按
//   //   mouse.INSTANCE.release(); //释放
//   //   //键盘相关方法
//   //   Keyboard.INSTANCE.home(); //主页键
//   //   Keyboard.INSTANCE.back(); //返回键
//   //   Keyboard.INSTANCE.recent(); //后台键
//   //   Keyboard.INSTANCE.enter(); //回车键
//   //   Keyboard.INSTANCE.paste(); //粘贴键
//   //   Keyboard.INSTANCE.copy(); //拷贝键
// Keyboard.INSTANCE.write("helloworld");
// Keyboard.INSTANCE.print("helloworld"); // 这两个方法都是输入内容，建议不要使用空格
//Keyboard.INSTANCE.press("a");
// }
// main();

function printMethods(obj) {
  // 获取对象的类
  const objClass = obj.getClass();

  // 获取类的所有方法
  const methods = objClass.getDeclaredMethods();

  // 打印每个方法的名称
  methods.forEach((method) => {
    console.log(method.getName());
  });
}

function main() {
  runtime.loadDex("/sdcard/embedded.apk");

  const env = com.Ble.Env;
  const device = com.Ble.Device;
  const mouse = com.Ble.Mouse;
  const Keyboard = com.Ble.Keyboard;

  //设备相关方法
  env.INSTANCE.init(context); //初始化
  device.INSTANCE.connect(); //连接当前设备的蓝牙
  device.INSTANCE.state();

  console.log(device.INSTANCE.getMac());

  // 打印 mouse.INSTANCE 中的方法名称
  console.log("************mouse.INSTANCE************");
  printMethods(mouse.INSTANCE);
  console.log("************Keyboard.INSTANCE************");
  printMethods(Keyboard.INSTANCE);
  console.log("************device.INSTANCE************");
  printMethods(device.INSTANCE);
  console.log("************env.INSTANCE************");
  printMethods(env.INSTANCE);
  if (device.INSTANCE.state()) {
    console.log(1);

    Keyboard.INSTANCE.press("a");
  }
  sleep(1000);
}

main();
