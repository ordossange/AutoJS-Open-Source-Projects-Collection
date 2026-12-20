# 底部Tab导航 — 定位方式（按优先级）

## 方式1：className + position（最可靠，不依赖文字）

找特定className + 子元素数量 + 底部y坐标定位Tab栏，不碰任何文字。

```javascript
// 通用：找底部LinearLayout有N个子的
var bars = className("android.widget.LinearLayout").find();
for (var i = 0; i < bars.length; i++) {
    if (bars[i].childCount() == 4 && bars[i].bounds().top > 1400) {
        bars[i].child(1).click(); // 点第2个（福利/赚现金）
        break;
    }
}
```

| 参数 | 说明 |
|------|------|
| `className("LinearLayout")` | Tab容器通常是LinearLayout |
| `childCount == N` | N=Tab数量（高德地图底部恒为4） |
| `bounds().top > 1400` | 只取底部（屏幕高1600） |
| `child(index)` | 0=首页 1=福利/赚现金 2=小说 3=我的 |

优点：Tab文字带角标时也不受影响。页面其他文字也不干扰。

```javascript
// 存入L2 fun的action
var _b=className("android.widget.LinearLayout").find();
for(var _i=0;_i<_b.length;_i++){
    if(_b[_i].childCount()==4&&_b[_i].bounds().top>1400){
        _b[_i].child(1).click();break;
    }
}
```

## 方式2：yanghao.js path模式（备选）

找唯一锚点元素 → 向上path到Tab容器 → 按位置点。

```javascript
var tab = className("android.widget.TextView")
    .textStartsWith("首页").visibleToUser().findOne(10000);
if (!tab) return false;
var tp = tab.parent().parent().parent();
if (tp.childCount() == 1) tp = tp.parent();
tp.child(tabIndex).click();
return true;
```

限制：Tab容器的childCount和path深度因App而异。

## 方式3：取文本 + y坐标过滤（降级）

同一页面可能有顶部和底部两份相同文字，用y坐标区分。

```javascript
var e = textStartsWith("我的").find();
var bottomTab = null;
for (var i = 0; i < e.length; i++) {
    if (e[i].bounds().top > 1400) { bottomTab = e[i]; break; }
}
if (bottomTab) bottomTab.click();
```

## 坑点

### 文本元素clickable=false
底部Tab的文字元素通常`clickable=false`，不能直接`.click()`。
要么点坐标，要么点父容器（className+position方式）。

### Tab文字可变
同一Tab在不同页面可能改变文字：`赚现金` ↔ `福利`

### 同一Tab不同起始页不同终点
"我的"Tab从首页点→收益页，从小说页点→阅读页。

### 底部Tab可能不可见
进入子页后隐藏。点击前用`find()`检查count>=4。
