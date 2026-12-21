const utilsConfig = {
  swipeOffset: random(-50, 50), // 滑动偏移量
  swipeDuration: random(400, 600), // 滑动持续时间
};

/**
 * 申请截图权限
 * @returns {boolean} 是否成功获取截图权限
 */
function requestCapturePermission() {
  // 启动权限监听线程
  threads.start(function () {
    const timeout = 15000;
    const startTime = new Date().getTime();
    while (new Date().getTime() - startTime < timeout) {
      var Template = ["允许", "立即", "开始"];
      for (let i = 0; i < Template.length; i++) {
        let allowBtn = textContains(Template[i]).clickable().findOne(500);
        if (allowBtn) {
          sleep(1000);
          console.log("找到权限弹窗，点击允许");
          allowBtn.click();
          return true;
        }
      }
    }
    console.log("未找到权限弹窗或超时");
    return false;
  });

  // 检查或请求截图权限
  if ($images.getScreenCaptureOptions()) {
    console.log("截图权限已获取");
    return true;
  } else {
    if (!requestScreenCapture()) {
      console.log("请求截图权限失败");
      return false;
    }
    return true;
  }
}

/**
 *
 * @param {string} colors1 主颜色
 * @param {Array} colorsgroup 相对主颜色的颜色组
 * @param {number} XTOP 区域上坐标X
 * @param {number} YTOP  区域上坐标Y
 * @param {number} XBOTTOM 区域下坐标X
 * @param {number} YBOTTOM  区域下坐标Y
 * @param {number} SIM 相似度0.1-1.0
 * @returns 主颜色的坐标点|null
 */
function findcoloscustom(
  colors1,
  colorsgroup,
  XTOP,
  YTOP,
  XBOTTOM,
  YBOTTOM,
  SIM
) {
  var imgcolor = images.captureScreen();
  var maincolors = colors1;
  var assistantcolors = colorsgroup;
  var settings = {
    region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
    threshold: 255 - SIM * 255,
  };
  var p = images.findMultiColors(
    imgcolor,
    maincolors,
    assistantcolors,
    settings
  );
  return p;
}
/**
 *
 * @param {string} pic 要查找的图片
 * @param {Number} XTOP 区域上坐标X
 * @param {Number} YTOP 区域上坐标Y
 * @param {Number} XBOTTOM 区域下坐标X
 * @param {Number} YBOTTOM 区域下坐标Y
 * @param {Number} SIM 相似度0.1-1.0
 * @returns 找到图片的坐标X,Y
 */
function findpic(pic, XTOP, YTOP, XBOTTOM, YBOTTOM, SIM) {
  var hellokitty = $images.read(pic);
  if (hellokitty) {
    var objectFeatures = $images.detectAndComputeFeatures(hellokitty);
    var capture = captureScreen();
    var sceneFeatures = $images.detectAndComputeFeatures(capture, {
      region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
    });
    var drawMatches = { threshold: SIM };
    var result = $images.matchFeatures(
      sceneFeatures,
      objectFeatures,
      drawMatches
    );
    if (result) {
      sceneFeatures.recycle();
      objectFeatures.recycle();
      hellokitty.recycle();
      return { x: ~~result.centerX, y: ~~result.centerY };
    } else {
      hellokitty.recycle();
      objectFeatures.recycle();
      hellokitty.recycle();
      return null;
    }
  } else {
    hellokitty.recycle();
    console.log("图片不存在");
    return null;
  }
}
/**
 *
 * @param {number} XTOP 区域上坐标X
 * @param {number} YTOP 区域上坐标Y
 * @param {number} XBOTTOM 区域下坐标X
 * @param {number} YBOTTOM 区域下坐标Y
 * @returns 当前屏幕包含的所有文字
 */
function findWords(XTOP, YTOP, XBOTTOM, YBOTTOM) {
  let ocr = $ocr.create({ models: "default" });
  let capture = captureScreen();
  let result = ocr.detect(capture, {
    region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
  });
  let content = "";
  result.forEach((item) => {
    content += item.text + "\n";
  });
  if (content) {
    ocr.release();
    return content;
  } else {
    ocr.release();
    return null;
  }
}
/**
 *
 * @param {string} Word 要查找的文字
 * @param {number} XTOP 区域上坐标X
 * @param {number} YTOP 区域上坐标Y
 * @param {number} XBOTTOM 区域下坐标X
 * @param {number} YBOTTOM 区域下坐标Y
 * @returns 要查找的文字所在的中心点坐标
 */
function findWordsappoint(Word, XTOP, YTOP, XBOTTOM, YBOTTOM) {
  let ocr = $ocr.create({ models: "default" });
  let capture = captureScreen();
  let result = ocr.detect(capture, {
    region: [XTOP, YTOP, XBOTTOM - XTOP, YBOTTOM - YTOP],
  });
  let autojs = result.find((item) => item.text.includes(Word));
  if (autojs) {
    ocr.release();
    return { x: ~~autojs.bounds.centerX(), y: ~~autojs.bounds.centerY() };
  } else {
    ocr.release();
    return null;
  }
}

/**
 * 截图保存到pictures文件夹
 */
function cap() {
  var now = new Date();
  var fileName =
    java.text.SimpleDateFormat("yyyyMMdd-HHmmss").format(now) + ".png";
  images.captureScreen(`/sdcard/Pictures/${fileName}.png`);
  images.stopScreenCapture();
}
// // 使用示例：
// if (!requestCapturePermission()) {
//   console.log("截图权限获取失败");
//   exit();
// } else {
//   sleep(3000);

//   let a = findcoloscustom(
//     "#dddddd",
//     [
//       [22, 2, "#dddddd"],
//       [5, 8, "#dddddd"],
//       [20, 5, "#dddddd"],
//       [2, 23, "#dddddd"],
//       [23, 24, "#dddddd"],
//     ],
//     0,
//     0,
//     device.width,
//     device.height,
//     1.0
//   );
//   if (a) {
//     console.log("找到主颜色");
//     console.log(a);
//   } else {
//     console.log("未找到主颜色");
//   }
// }

// 随机延迟函数
function randomSleep(min, max) {
  let delay = Math.floor(Math.random() * (max - min + 1)) + min;
  log("随机延迟 " + delay + " 毫秒");
  sleep(delay);
}

// 随机点击函数
function randomClick(bounds, range) {
  // 如果没有提供range参数，使用默认值5
  range = range || 20;

  // 在指定范围内随机生成x和y坐标
  let x = bounds.centerX() + random(-range, range);
  let y = bounds.centerY() + random(-range, range);

  log("实际坐标: (" + bounds.centerX() + ", " + bounds.centerY() + ")");
  log("随机点击坐标: (" + x + ", " + y + ")");
  click(x, y);
  randomSleep(500, 1500);
}

/**
 * 贝塞尔曲线
 * @param {坐标点} ScreenPoint
 * @param {偏移量} Offset
 */
function bezier_curves(ScreenPoint, Offset) {
  cx = 3.0 * (ScreenPoint[1].x - ScreenPoint[0].x);
  bx = 3.0 * (ScreenPoint[2].x - ScreenPoint[1].x) - cx;
  ax = ScreenPoint[3].x - ScreenPoint[0].x - cx - bx;
  cy = 3.0 * (ScreenPoint[1].y - ScreenPoint[0].y);
  by = 3.0 * (ScreenPoint[2].y - ScreenPoint[1].y) - cy;
  ay = ScreenPoint[3].y - ScreenPoint[0].y - cy - by;
  tSquared = Offset * Offset;
  tCubed = tSquared * Offset;
  result = {
    x: 0,
    y: 0,
  };
  result.x = ax * tCubed + bx * tSquared + cx * Offset + ScreenPoint[0].x;
  result.y = ay * tCubed + by * tSquared + cy * Offset + ScreenPoint[0].y;
  return result;
}

/**
 * 曲线滑动
 * @param {*} qx
 * @param {*} qy
 * @param {*} zx
 * @param {*} zy
 * @param {*} time
 */
function sml_move(qx, qy, zx, zy, time) {
  var xxy = [time];
  var point = [];
  var dx0 = {
    x: qx,
    y: qy,
  };
  var dx1 = {
    x: random(qx - 100, qx + 100),
    y: random(qy, qy + 50),
  };
  var dx2 = {
    x: random(zx - 100, zx + 100),
    y: random(zy, zy + 50),
  };
  var dx3 = {
    x: zx,
    y: zy,
  };
  for (var i = 0; i < 4; i++) {
    eval("point.push(dx" + i + ")");
  }
  for (let i = 0; i < 1; i += 0.08) {
    let newPoint = bezier_curves(point, i);
    xxyy = [parseInt(newPoint.x), parseInt(newPoint.y)];
    xxy.push(xxyy);
  }
  gesture.apply(null, xxy);
}
// 随机滑动函数
function randomSwipe(startX, startY, endX, endY, duration, range) {
  // 如果没有提供range参数，使用默认值10
  if (range === undefined) {
    range = 10;
  }

  // 在起点和终点周围随机选择一个点
  var randomStartX = startX + Math.floor(Math.random() * range * 2) - range;
  var randomStartY = startY + Math.floor(Math.random() * range * 2) - range;
  var randomEndX = endX + Math.floor(Math.random() * range * 2) - range;
  var randomEndY = endY + Math.floor(Math.random() * range * 2) - range;

  // 随机调整滑动时间
  var randomDuration = duration + Math.floor(Math.random() * 200) - 100;

  log(
    "随机滑动: 从(" +
      randomStartX +
      ", " +
      randomStartY +
      ")到(" +
      randomEndX +
      ", " +
      randomEndY +
      "), 持续时间: " +
      randomDuration +
      "ms"
  );
  swipe(randomStartX, randomStartY, randomEndX, randomEndY, randomDuration);
  randomSleep(1000, 2000);
}

// 查找并点击文本
function clickText(textStr) {
  if (!textExists(textStr, 3000)) {
    log("未找到文本: " + textStr);
    return false;
  }
  log("尝试查找并点击文本: " + textStr);
  // 方法1: 使用findOne
  var target = text(textStr).findOne(3000);
  if (target) {
    log("找到文本: " + textStr + ", 尝试点击");
    var bounds = target.bounds();
    if (bounds) {
      // 检查坐标是否有效
      if (
        bounds.centerX() < 0 ||
        bounds.centerY() < 0 ||
        bounds.centerY() > device.height ||
        bounds.centerX() > device.width
      ) {
        log("文本坐标无效，尝试滑动屏幕使元素可见");
        // 尝试滑动屏幕使元素可见

        var screenHeight = device.height;
        var screenWidth = device.width;

        // 如果元素在屏幕上方不可见，向下滑动
        while (bounds.centerY() < 0) {
          log("元素在屏幕上方不可见，向下滑动");
          sml_move(
            screenWidth / 2 + utilsConfig.swipeOffset,
            screenHeight * 0.3 + utilsConfig.swipeOffset,
            screenWidth / 2 + utilsConfig.swipeOffset,
            screenHeight * 0.7 + utilsConfig.swipeOffset,
            utilsConfig.swipeDuration
          );
          sleep(1000);
          // 重新查找元素
          target = text(textStr).findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerY() >= 0) {
              break;
            }
          }
        }
        // 元素在屏幕下侧不可见，向上滑动
        while (bounds.centerY() > screenHeight) {
          log("元素在屏幕下侧不可见，向上滑动");
          sml_move(
            screenWidth / 2 + utilsConfig.swipeOffset,
            screenHeight * 0.7 + utilsConfig.swipeOffset,
            screenWidth / 2 + utilsConfig.swipeOffset,
            screenHeight * 0.3 + utilsConfig.swipeOffset,
            utilsConfig.swipeDuration
          );
          sleep(1000);
          // 重新查找元素
          target = text(textStr).findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerY() <= screenHeight) {
              break;
            }
          }
        }
        // 如果元素在屏幕左侧不可见，向右滑动
        while (bounds.centerX() < 0) {
          log("元素在屏幕左侧不可见，向右滑动");
          sml_move(
            screenWidth * 0.3 + utilsConfig.swipeOffset,
            bounds.centerY() + utilsConfig.swipeOffset,
            screenWidth * 0.7 + utilsConfig.swipeOffset,
            bounds.centerY() + utilsConfig.swipeOffset,
            utilsConfig.swipeDuration
          );
          sleep(1000);
          // 重新查找元素
          target = text(textStr).findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerX() >= 0) {
              break;
            }
          }
        }
        // 如果元素在屏幕右侧不可见，向左滑动
        while (bounds.centerX() > screenWidth) {
          log("元素在屏幕左侧不可见，向右滑动");
          randomSwipe(
            screenWidth * 0.7 + utilsConfig.swipeOffset,
            bounds.centerY() + utilsConfig.swipeOffset,
            screenWidth * 0.3 + utilsConfig.swipeOffset,
            bounds.centerY() + utilsConfig.swipeOffset,
            utilsConfig.swipeDuration
          );
          sleep(1000);
          // 重新查找元素
          target = text(textStr).findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerX() <= screenWidth) {
              break;
            }
          }
        }

        if (
          bounds &&
          bounds.centerX() >= 0 &&
          bounds.centerY() >= 0 &&
          bounds.centerX() <= screenWidth &&
          bounds.centerY() <= screenHeight
        ) {
          log("滑动后元素可见，尝试点击");
          randomClick(bounds);
          log("点击完成: " + textStr);
          randomSleep(800, 1500);
          return true;
        }

        log("滑动后元素仍不可见，尝试其他方法");
      } else {
        randomClick(bounds);
        log("点击完成: " + textStr);
        randomSleep(800, 1500);
        return true;
      }
    }
  }
}
// 查找并点击对象
function clickObj(obj) {
  log("尝试查找并点击对象");
  var target = obj.findOne(3000);
  if (!target) {
    log("未找到对象");
    return false;
  }
  if (target) {
    log("找到对象，尝试点击");
    var bounds = target.bounds();
    if (bounds) {
      // 检查坐标是否有效
      if (
        bounds.centerX() < 0 ||
        bounds.centerY() < 0 ||
        bounds.centerY() > device.height ||
        bounds.centerX() > device.width
      ) {
        log("文本坐标无效，尝试滑动屏幕使元素可见");
        // 尝试滑动屏幕使元素可见

        var screenHeight = device.height;
        var screenWidth = device.width;

        // 如果元素在屏幕上方不可见，向下滑动
        while (bounds.centerY() < 0) {
          log("元素在屏幕上方不可见，向下滑动");
          sml_move(
            screenWidth / 2 + utilsConfig.swipeOffset,
            screenHeight * 0.3 + utilsConfig.swipeOffset,
            screenWidth / 2 + utilsConfig.swipeOffset,
            screenHeight * 0.7 + utilsConfig.swipeOffset,
            utilsConfig.swipeDuration
          );
          sleep(1000);
          // 重新查找元素
          target = obj.findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerY() >= 0) {
              break;
            }
          }
        }
        // 元素在屏幕下侧不可见，向上滑动
        while (bounds.centerY() > screenHeight) {
          log("元素在屏幕下侧不可见，向上滑动");
          sml_move(
            screenWidth / 2 + utilsConfig.swipeOffset,
            screenHeight * 0.7 + utilsConfig.swipeOffset,
            screenWidth / 2 + utilsConfig.swipeOffset,
            screenHeight * 0.3 + utilsConfig.swipeOffset,
            utilsConfig.swipeDuration
          );
          sleep(1000);
          // 重新查找元素
          target = obj.findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerY() <= screenHeight) {
              break;
            }
          }
        }
        // 如果元素在屏幕左侧不可见，向右滑动
        while (bounds.centerX() < 0) {
          log("元素在屏幕左侧不可见，向右滑动");
          sml_move(
            screenWidth * 0.3 + utilsConfig.swipeOffset,
            bounds.centerY() + utilsConfig.swipeOffset,
            screenWidth * 0.7 + utilsConfig.swipeOffset,
            bounds.centerY() + utilsConfig.swipeOffset,
            utilsConfig.swipeDuration
          );
          sleep(1000);
          // 重新查找元素
          target = obj.findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerX() >= 0) {
              break;
            }
          }
        }
        // 如果元素在屏幕右侧不可见，向左滑动
        while (bounds.centerX() > screenWidth) {
          log("元素在屏幕左侧不可见，向右滑动");
          randomSwipe(
            screenWidth * 0.7 + utilsConfig.swipeOffset,
            bounds.centerY() + utilsConfig.swipeOffset,
            screenWidth * 0.3 + utilsConfig.swipeOffset,
            bounds.centerY() + utilsConfig.swipeOffset,
            utilsConfig.swipeDuration
          );
          sleep(1000);
          // 重新查找元素
          target = obj.findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerX() <= screenWidth) {
              break;
            }
          }
        }

        if (
          bounds &&
          bounds.centerX() >= 0 &&
          bounds.centerY() >= 0 &&
          bounds.centerX() <= screenWidth &&
          bounds.centerY() <= screenHeight
        ) {
          log("滑动后元素可见，尝试点击");
          randomClick(bounds);
          log("点击完成");
          randomSleep(800, 1500);
          return true;
        }

        log("滑动后元素仍不可见，尝试其他方法");
      } else {
        randomClick(bounds);
        log("点击完成");
        randomSleep(800, 1500);
        return true;
      }
    }
  }
}
// 查找并点击描述
function clickDesc(descStr) {
  log("尝试查找并点击描述: " + descStr);

  // 方法1: 使用findOne
  var target = desc(descStr).findOne(3000);
  if (target) {
    log("找到描述: " + descStr + ", 尝试点击");
    var bounds = target.bounds();
    if (bounds) {
      // 检查坐标是否有效
      if (bounds.centerX() < 0 || bounds.centerY() < 0) {
        log("描述坐标无效，尝试滑动屏幕使元素可见");
        // 尝试滑动屏幕使元素可见
        var screenHeight = device.height;
        var screenWidth = device.width;

        // 如果元素在屏幕上方不可见，向下滑动
        if (bounds.centerY() < 0) {
          log("元素在屏幕上方不可见，向下滑动");
          randomSwipe(
            screenWidth / 2,
            screenHeight * 0.3,
            screenWidth / 2,
            screenHeight * 0.7,
            500
          );
          sleep(1000);
          // 重新查找元素
          target = desc(descStr).findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerY() >= 0) {
              log("滑动后元素可见，尝试点击");
              randomClick(bounds);
              log("点击完成: " + descStr);
              randomSleep(800, 1500);
              return true;
            }
          }
        }

        // 如果元素在屏幕左侧不可见，向右滑动
        if (bounds.centerX() < 0) {
          log("元素在屏幕左侧不可见，向右滑动");
          randomSwipe(
            screenWidth * 0.3,
            screenHeight / 2,
            screenWidth * 0.7,
            screenHeight / 2,
            500
          );
          sleep(1000);
          // 重新查找元素
          target = desc(descStr).findOne(3000);
          if (target) {
            bounds = target.bounds();
            if (bounds && bounds.centerX() >= 0) {
              log("滑动后元素可见，尝试点击");
              randomClick(bounds);
              log("点击完成: " + descStr);
              randomSleep(800, 1500);
              return true;
            }
          }
        }

        log("滑动后元素仍不可见，尝试其他方法");
      } else {
        randomClick(bounds);
        log("点击完成: " + descStr);
        randomSleep(800, 1500);
        return true;
      }
    }
  }

  // 方法2: 使用find
  var targets = desc(descStr).find();
  if (targets.length > 0) {
    log("找到多个描述: " + descStr + ", 尝试点击第一个");
    var bounds = targets[0].bounds();
    if (bounds) {
      // 检查坐标是否有效
      if (bounds.centerX() < 0 || bounds.centerY() < 0) {
        log("描述坐标无效，尝试滑动屏幕使元素可见");
        // 尝试滑动屏幕使元素可见
        var screenHeight = device.height;
        var screenWidth = device.width;

        // 如果元素在屏幕上方不可见，向下滑动
        if (bounds.centerY() < 0) {
          log("元素在屏幕上方不可见，向下滑动");
          randomSwipe(
            screenWidth / 2,
            screenHeight * 0.3,
            screenWidth / 2,
            screenHeight * 0.7,
            500
          );
          sleep(1000);
          // 重新查找元素
          targets = desc(descStr).find();
          if (targets.length > 0) {
            bounds = targets[0].bounds();
            if (bounds && bounds.centerY() >= 0) {
              log("滑动后元素可见，尝试点击");
              randomClick(bounds);
              log("点击完成: " + descStr);
              randomSleep(800, 1500);
              return true;
            }
          }
        }

        // 如果元素在屏幕左侧不可见，向右滑动
        if (bounds.left < 0) {
          log("元素在屏幕左侧不可见，向右滑动");
          randomSwipe(
            screenWidth * 0.3,
            screenHeight / 2,
            screenWidth * 0.7,
            screenHeight / 2,
            500
          );
          sleep(1000);
          // 重新查找元素
          targets = desc(descStr).find();
          if (targets.length > 0) {
            bounds = targets[0].bounds();
            if (bounds && bounds.left >= 0) {
              log("滑动后元素可见，尝试点击");
              randomClick(bounds);
              log("点击完成: " + descStr);
              randomSleep(800, 1500);
              return true;
            }
          }
        }

        log("滑动后元素仍不可见，尝试其他方法");
      } else {
        randomClick(bounds);
        log("点击完成: " + descStr);
        randomSleep(800, 1500);
        return true;
      }
    }
  }

  // 方法3: 使用bounds点击
  var bounds = desc(descStr).bounds();
  if (bounds) {
    // 检查坐标是否有效
    if (bounds.left < 0 || bounds.top < 0) {
      log("描述坐标无效，尝试滑动屏幕使元素可见");
      // 尝试滑动屏幕使元素可见
      var screenHeight = device.height;
      var screenWidth = device.width;

      // 如果元素在屏幕上方不可见，向下滑动
      if (bounds.top < 0) {
        log("元素在屏幕上方不可见，向下滑动");
        randomSwipe(
          screenWidth / 2,
          screenHeight * 0.3,
          screenWidth / 2,
          screenHeight * 0.7,
          500
        );
        sleep(1000);
        // 重新查找元素
        bounds = desc(descStr).bounds();
        if (bounds && bounds.top >= 0) {
          log("滑动后元素可见，尝试点击");
          randomClick(bounds);
          log("点击完成: " + descStr);
          randomSleep(800, 1500);
          return true;
        }
      }

      // 如果元素在屏幕左侧不可见，向右滑动
      if (bounds.left < 0) {
        log("元素在屏幕左侧不可见，向右滑动");
        randomSwipe(
          screenWidth * 0.3,
          screenHeight / 2,
          screenWidth * 0.7,
          screenHeight / 2,
          500
        );
        sleep(1000);
        // 重新查找元素
        bounds = desc(descStr).bounds();
        if (bounds && bounds.left >= 0) {
          log("滑动后元素可见，尝试点击");
          randomClick(bounds);
          log("点击完成: " + descStr);
          randomSleep(800, 1500);
          return true;
        }
      }

      log("滑动后元素仍不可见，尝试其他方法");
    } else {
      log("找到描述边界: " + descStr + ", 尝试点击中心位置");
      randomClick(bounds);
      log("点击完成: " + descStr);
      randomSleep(800, 1500);
      return true;
    }
  }

  log("未找到描述: " + descStr);
  return false;
}

// 查找文本是否存在
function textExists(textStr) {
  return text(textStr).exists();
}

// 检查元素是否在屏幕中间区域
function isInMiddleRegion(element, region) {
  if (!element) return false;

  let bounds = element.bounds();
  if (!bounds) return false;

  // 计算元素的中心点
  let centerX = bounds.centerX();
  let centerY = bounds.centerY();

  // 检查中心点是否在中间区域内
  return (
    centerX >= region.left &&
    centerX <= region.right &&
    centerY >= region.top &&
    centerY <= region.bottom
  );
}

// 查找元素在指定层级内的父元素中
function findInParents(element, selector, maxDepth) {
  maxDepth = maxDepth || 5; // 默认最大深度为5

  if (!element) {
    log("起始元素为空");
    return null;
  }

  log("开始查找父元素中的目标，最大深度: " + maxDepth);
  var current = element;
  var depth = 0;

  while (current && depth < maxDepth) {
    log("当前深度: " + depth);
    var parent = current.parent();
    if (!parent) {
      log("没有更多父元素");
      break;
    }

    log("查找父元素中的目标");
    var result = parent.find(selector);
    if (result.length > 0) {
      log("在第 " + depth + " 层父元素中找到目标，数量: " + result.length);

      // 检查结果中是否有负坐标的元素
      var validResults = [];
      for (var i = 0; i < result.length; i++) {
        var item = result[i];
        var bounds = item.bounds();
        if (bounds) {
          // 检查坐标是否有效
          if (bounds.centerX() < 0 || bounds.centerY() < 0) {
            log("元素坐标无效，尝试滑动屏幕使元素可见");
            // 尝试滑动屏幕使元素可见
            var screenHeight = device.height;
            var screenWidth = device.width;

            // 如果元素在屏幕上方不可见，向下滑动
            if (bounds.centerY() < 0) {
              log("元素在屏幕上方不可见，向下滑动");
              randomSwipe(
                screenWidth / 2,
                screenHeight * 0.3,
                screenWidth / 2,
                screenHeight * 0.7,
                500
              );
              sleep(1000);
              // 重新查找元素
              var newResult = parent.find(selector);
              if (newResult.length > 0) {
                var newBounds = newResult[0].bounds();
                if (newBounds && newBounds.centerY() >= 0) {
                  log("滑动后元素可见，添加到有效结果");
                  validResults.push(newResult[0]);
                }
              }
            }

            // 如果元素在屏幕左侧不可见，向右滑动
            if (bounds.centerX() < 0) {
              log("元素在屏幕左侧不可见，向右滑动");
              randomSwipe(
                screenWidth * 0.3,
                screenHeight / 2,
                screenWidth * 0.7,
                screenHeight / 2,
                500
              );
              sleep(1000);
              // 重新查找元素
              var newResult = parent.find(selector);
              if (newResult.length > 0) {
                var newBounds = newResult[0].bounds();
                if (newBounds && newBounds.centerX() >= 0) {
                  log("滑动后元素可见，添加到有效结果");
                  validResults.push(newResult[0]);
                }
              }
            }
          } else {
            // 坐标有效，直接添加到结果
            validResults.push(item);
          }
        }
      }

      // 如果有有效结果，返回
      if (validResults.length > 0) {
        log("找到 " + validResults.length + " 个有效结果");
        return validResults;
      }
    }

    current = parent;
    depth++;
  }

  log("在指定深度内未找到目标");
  return null;
}

module.exports = {
  randomSleep,
  randomClick,
  randomSwipe,
  clickText,
  clickDesc,
  textExists,
  isInMiddleRegion,
  findInParents,
  clickObj,
  findWords,
  findWordsappoint,
  findpic,
  findcoloscustom,
  requestCapturePermission,
  cap,
};
