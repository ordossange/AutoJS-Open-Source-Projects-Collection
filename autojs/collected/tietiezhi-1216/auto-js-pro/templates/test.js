// @configuration_start
[
    {
        "label": "测试 input",
        "placeholder": "测试 input",
        "type": "input",
        "key": "input",
        "default": "input"
    },
    {
        "label": "测试 number",
        "placeholder": "测试 number",
        "type": "number",
        "key": "number",
        "default": 1
    },
    {
        "label": "测试 radio",
        "placeholder": "测试 radio",
        "type": "radio",
        "key": "radio",
        "default": 1,
        "options": [
            {
                "label": "测试 1",
                "value": 1
            },
            {
                "label": "测试 2",
                "value": 2
            }
        ]
    },
    {
        "label": "测试 checkbox",
        "placeholder": "测试 checkbox",
        "type": "checkbox",
        "key": "checkbox",
        "default": [1],
        "options": [
            {
                "label": "测试 1",
                "value": 1
            },
            {
                "label": "测试 2",
                "value": 2
            }
        ]
    },
    {
        "label": "测试 switch",
        "placeholder": "测试 switch",
        "type": "switch",
        "key": "switch",
        "default": false
    },
    {
        "label": "测试 textarea",
        "placeholder": "测试 textarea",
        "type": "textarea",
        "key": "textarea",
        "default": "测试测试测试测试测试测试测试测试测试"
    }
]
// @configuration_end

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
  console.show();
  console.log("开始执行脚本");
  console.log("脚本名称：" + SCRIPT_NAME);
  console.log(JSON.stringify(storage.get("config")));
};

main();
