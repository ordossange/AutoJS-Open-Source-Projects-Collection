/* 必须：初始化创建存储系统 */
const storage = storages.create("earnbot");

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "微信自动化脚本"; // 脚本名称
const APP_LABEL = "微信"; // 执行的app名称
const APP_PACKAGE_NAME = "com.tencent.mm"; // 执行的app包名

/* 必须：当脚本执行完成后，或者是脚本遇到不得不退出的报错的时候，必须调用 finish 函数来退出函数 */
const finish = () => {
  const finished = storage.get("finished", []);
  finished.push(`${APP_LABEL}<${APP_PACKAGE_NAME}>`);
  storage.put("finished", finished);
};

/**
 * 示例脚本，当count等于10的时候，退出脚本
 * @author 铁铁汁
 * @date 2025年4月28日 10点20分
 */
const main = () => {
  let count = 0;
  while (true) {
    count++;
    console.log(count);
    sleep(1000);
    if (count === 10) {
      finish();
      break;
    }
  }
};

main();
