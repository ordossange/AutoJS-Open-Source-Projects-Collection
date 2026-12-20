# Perceive → Click 降级模式

当 AutoJS selector（text / textContains / className）找不到目标元素时：
不盲目滑动、不换方法。用 perceive XML 精确定位。

## 流程

```
① task.py perceive {device} → 返回 local_dir
② 读取 local_dir/cache_dir/layout.xml
③ 解析XML，找到目标元素的bounds
④ 计算center坐标：(l+r)/2, (t+b)/2
⑤ 提交click脚本：click(cx, cy)
```

## 示例

```bash
# 1. perceive
python3 task.py perceive 58
# → {"local_dir": "data/perceive/58/2026-06-26_00-54-47/cache_dir"}

# 2. 从XML找元素坐标
python3 -c "
import xml.etree.ElementTree as ET, re
root = ET.parse('data/perceive/58/2026-06-26_00-54-47/cache_dir/layout.xml').getroot()
for n in root.iter():
    if n.get('text') == '目标文字':
        b = n.get('bounds')
        nums = re.findall(r'\d+', b)
        cx = (int(nums[0]) + int(nums[2])) // 2
        cy = (int(nums[1]) + int(nums[3])) // 2
        print(f'click({cx},{cy})')
"

# 3. 在AutoJS脚本中click
click(cx, cy);
```

## 适用场景

| 场景 | 原因 |
|------|------|
| 元素是ImageView而非TextView | `text()` 找不到 |
| 元素在ScrollView内但可见 | `findOne()` 能抓到 |
| 弹窗/浮层内容 | className可能不在标准路径 |

## 注意

坐标click不能写进fun.probe。probe只能用selector。
坐标click只用于降级确认"这个元素是否存在、在哪里"。
