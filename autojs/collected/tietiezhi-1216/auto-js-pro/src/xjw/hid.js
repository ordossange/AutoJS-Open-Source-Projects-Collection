"nodejs";
const $java = $autojs.java;
async function main() {
  await $java.loadDex("/sdcard/embedded.apk");
  const env = com.Ble.Env;
  const device = com.Ble.Device;
  const mouse = com.Ble.Mouse;
  const Keyboard = com.Ble.Keyboard;
  //设备相关方法
  env.INSTANCE.init(context); //初始化
  device.INSTANCE.connect(); //连接当前设备的蓝牙
  device.INSTANCE.state(); //板子状态
  //鼠标相关方法
  mouse.INSTANCE.click(100, 200); //点击
  mouse.INSTANCE.down(100, 200); //按下
  mouse.INSTANCE.move(100, 200); //滑动
  mouse.INSTANCE.up(); //抬起
  mouse.INSTANCE.swipe(100, 200, 300, 400); //滑动
  mouse.INSTANCE.swipe1(100, 200, 300, 400, 10, 1000); //滑动1
  mouse.INSTANCE.press(); //长按
  mouse.INSTANCE.release(); //释放
  //键盘相关方法
  Keyboard.INSTANCE.home(); //主页键
  Keyboard.INSTANCE.back(); //返回键
  Keyboard.INSTANCE.recent(); //后台键
  Keyboard.INSTANCE.enter(); //回车键
  Keyboard.INSTANCE.paste(); //粘贴键
  Keyboard.INSTANCE.copy(); //拷贝键
}
main();
