"use strict";

auto.waitFor();
console.show();
log("step03: start select first two photos");

const candidates = className("android.widget.ImageView").clickable(true).find();
const grid = [];
for (let i = 0; i < candidates.size(); i++) {
  const n = candidates.get(i);
  const b = n.bounds();
  const c = { x: b.centerX(), y: b.centerY(), y1: b.top, y2: b.bottom };
  // 过滤掉顶部关闭按钮等非网格节点
  if (c.y1 >= 300 && c.y2 <= 1800) {
    grid.push({ node: n, x: c.x, y: c.y, y1: c.y1 });
  }
}

grid.sort((a, b) => (a.y1 - b.y1) || (a.x - b.x));
if (grid.length < 2) {
  log("step03: not enough grid items, count=" + grid.length);
  exit();
}

click(grid[0].x, grid[0].y);
sleep(600);
click(grid[1].x, grid[1].y);
log("step03: tapped first two photos");
sleep(1200);

let nextBtn = textMatches(/下一步|完成|继续/).clickable(true).findOne(3000);
if (!nextBtn) {
  nextBtn = className("android.widget.TextView").textMatches(/下一步|完成|继续/).findOne(2000);
}
if (nextBtn) {
  nextBtn.click();
  log("step03: tapped next button");
} else {
  log("step03: next button not found, keep current page");
}
sleep(3000);
log("step03: done");
