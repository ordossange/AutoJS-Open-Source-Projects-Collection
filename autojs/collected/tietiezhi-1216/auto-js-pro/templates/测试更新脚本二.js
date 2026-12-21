/* 以下是一个配置项目的完整示例，需要包含上下配置@configuration_start 以及 @configuration_end 注释
 * 包含的区域内容会被系统自动识别并替换
 * 注意：
 * 1. 配置项必须是一个数组
 * 2. 配置项的 key 必须是唯一的
 * 3. 配置项的 key、label、type 必须是字符串
 * 4. 配置项的 default 必须是一个合法的默认值
 * 5. 配置项的 placeholder 必须是一个字符串
 * 6. 配置项的 type 必须是一个合法的类型
 * 7. 配置项的 type 为 number 时，default 必须是一个数字
 * 8. 配置项的 type 为 input 时，default 必须是一个字符串
 * 9. 配置项的 type 为 switch 时，default 必须是一个布尔值
 */

// @configuration_start
[
    {
        "label": "姓名",
        "type": "input",
        "key": "name",
        "placeholder": "请输入姓名",
        "default": "李四"
    },
    {
        "label": "年龄",
        "type": "number",
        "key": "age",
        "placeholder": "请输入年龄",
        "default": 100
    },
    {
        "label": "地区",
        "type": "checkbox",
        "key": "area",
        "default": [
            "beijing"
        ],
        "options": [
            {
                "value": "beijing",
                "label": "北京"
            },
            {
                "value": "shanghai",
                "label": "上海"
            },
            {
                "value": "guanzhou",
                "label": "广州"
            }
        ]
    },
    {
        "label": "性别",
        "type": "radio",
        "key": "sex",
        "default": "1",
        "options": [
            {
                "value": "1",
                "label": "男"
            },
            {
                "value": "2",
                "label": "女"
            }
        ]
    },
    {
        "label": "是否 18 岁以上",
        "type": "switch",
        "key": "agree",
        "default": false
    },
    {
        "label": "背景",
        "type": "textarea",
        "key": "content",
        "default": "我是一个程序员",
        "placeholder": "请输入简历内容"
    }
]
// @configuration_end