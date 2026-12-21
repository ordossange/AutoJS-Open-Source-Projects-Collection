const main = () => {
    // launchPackage("com.kmxs.reader");
    // sleep(random(15000, 20000));
    // if (id("imageView_close").exists()) {
    //   //弹窗
    //   let closeBtn = id("imageView_close").findOne();
    //   clickBounds(closeBtn, 10);
    // }
    // if (text("我知道了").exists()) {
    //   //青少年模式
    //   let knowBtn = text("我知道了").findOne();
    //   clickBounds(knowBtn, 10);
    // }
    // let benefitBtn1 = text("福利").findOne();
    // clickBounds(benefitBtn1, 10);
    // sleep(random(5000, 7000));
    // watchAdAndHandle();
    if (!requestScreenCapture()) {
      console.log("请求截图权限失败");
      exit();
    }
    // claimNewUserRewards(); //新人登录礼
    // claimWakeUpReward(); //起床赚金币
    claimMealSubsidy(); //领饭补
    // lucky7Draw(); //幸运7抽奖
    // luckyWheelDraw(); //转盘抽奖
    // earnCoinsByShopping(); //逛商城
    watchAdsForRewards(); //看广告
    watchAdsForGold(); //逛街赚金币
    openTreasureBoxes(); //开宝箱
    readNovelForRewards(); //阅读小说
    listenToAudiobooks(); //听书
  };
  
  // ==========================================新人登录礼==========================================
  const claimNewUserRewards = () => {
    sleep(random(2000, 3000));
    clickText("登录礼");
    sleep(random(2000, 3000));
    let tomorrowBtn = className("android.view.View")
      .textContains("明日再来")
      .findOne();
    clickBounds(tomorrowBtn, 10);
  };
  // ==========================================起床赚金币==========================================
  function claimWakeUpReward() {
    clickText("起床赚金币");
    sleep(random(2000, 3000));
    if (textContains("领取起床").exists()) {
      textContains("领取起床").findOne().click();
      sleep(random(2000, 3000));
      watchAdAndHandle();
      sleep(random(2000, 3000));
    }
    sleep(random(2000, 3000));
    if (id("tb_left_button_wrapper").exists()) {
      let closeBtn = id("tb_left_button_wrapper").findOne();
      clickBounds(closeBtn, 10);
    }
  }
  // ==========================================领饭补==========================================
  function claimMealSubsidy() {
    sleep(random(2000, 3000));
    clickText("吃饭补贴");
    sleep(random(2000, 3000));
    if (text("可领取").exists()) {
      text("可领取").findOne().click();
      sleep(random(2000, 3000));
      watchAdAndHandle();
    }
    sleep(random(2000, 3000));
    while (true) {
      if (text("看视频补领").exists()) {
        text("看视频补领").findOne().click();
        watchAd();
      } else {
        break;
      }
    }
    sleep(random(3000, 4000));
    back();
    let benefitBtn4 = text("福利").findOne();
    clickBounds(benefitBtn4, 10);
    console.log("🔙 返回福利中心");
  }
  // ==========================================幸运7抽奖==========================================
  function lucky7Draw() {
    sleep(random(2000, 3000));
    clickText("幸运7抽奖");
    sleep(random(2000, 3000));
    if (!requestCapturePermission()) {
      console.log("获取权限失败");
      exit();
    } else {
      let a = findcoloscustom(
        "#fe9684",
        [
          [126, 69, "#f92e16"],
          [26, 139, "#b50502"],
          [-71, 88, "#fadecf"],
          [-132, 52, "#fa3c23"],
          [-102, 24, "#fc715b"],
          [-83, -3, "#fe9b88"],
        ],
        0,
        0,
        device.width,
        device.height,
        1
      );
      if (!a) {
        log("没找到");
      } else {
        console.log(a);
        click(a.x, a.y);
      }
    }
    sleep(random(6000, 7000));
    let okBtn = textContains("开心收下").findOne();
    clickBounds(okBtn, 10);
    for (let i = 1; i <= 4; i++) {
      sleep(random(2000, 3000));
      if (!requestCapturePermission()) {
        console.log("获取权限失败");
        exit();
      } else {
        let a = findcoloscustom(
          "#fe9684",
          [
            [126, 69, "#f92e16"],
            [26, 139, "#b50502"],
            [-71, 88, "#fadecf"],
            [-132, 52, "#fa3c23"],
            [-102, 24, "#fc715b"],
            [-83, -3, "#fe9b88"],
          ],
          0,
          0,
          device.width,
          device.height,
          1
        );
        if (!a) {
          log("没找到");
        } else {
          console.log(a);
          click(a.x, a.y);
        }
      }
      watchAd();
      sleep(random(6000, 7000));
      if (textContains("开心收下").exists()) {
        let okBtn = textContains("开心收下").findOne();
        clickBounds(okBtn, 10);
      }
    }
    sleep(random(2000, 3000));
    let closeBtn = id("tb_left_button_wrapper").findOne();
    clickBounds(closeBtn, 10);
    console.log("🔙 返回福利中心");
  }
  // ==========================================转盘抽奖==========================================
  function luckyWheelDraw() {
    sleep(random(2000, 3000));
    clickText("幸运大转盘");
    if (!requestCapturePermission()) {
      console.log("获取权限失败");
      exit();
    } else {
      let a = findcoloscustom(
        "#f15c00",
        [
          [-33, -73, "#f36c00"],
          [-85, -104, "#f16000"],
          [-87, -49, "#ffffff"],
          [-156, 70, "#ea4100"],
          [-67, 126, "#fbbb2d"],
          [3, -16, "#f16000"],
        ],
        0,
        0,
        device.width,
        device.height,
        1
      );
      if (!a) {
        log("没找到");
      } else {
        click(a.x, a.y);
        console.log("已点击坐标：" + a.x + "," + a.y);
      }
    }
    sleep(random(9000, 10000));
    let OkBtn = text("好的").findOne();
    clickBounds(OkBtn, 10);
    for (let i = 1; i <= 4; i++) {
      sleep(random(2000, 3000));
      if (!requestCapturePermission()) {
        console.log("获取权限失败");
        exit();
      } else {
        let a = findcoloscustom(
          "#f16100",
          [
            [14, 33, "#f46d00"],
            [27, 64, "#ffffff"],
            [74, 150, "#ef5100"],
            [2, 188, "#ee4900"],
            [90, 181, "#e54002"],
          ],
          0,
          0,
          device.width,
          device.height,
          1
        );
        if (!a) {
          log("没找到");
        } else {
          // console.log(a);
          click(a.x, a.y);
          console.log("已点击坐标：" + a.x + "," + a.y);
        }
      }
      console.log(`开始第 ${i} 个广告`);
      watchAd();
      sleep(random(9000, 10000));
      let okBtn = text("好的").findOne();
      clickBounds(okBtn, 10);
    }
    back();
    console.log("🔙 返回福利中心");
  }
  // ==========================================逛商城==========================================
  function earnCoinsByShopping() {
    sleep(random(2000, 3000));
    clickText("逛商城赚金币");
    sleep(random(3000, 4000));
    let signBtn = text("签到").findOne();
    clickBounds(signBtn, 10);
    console.log(`✅ 签到成功`);
    for (let i = 1; i <= 10; i++) {
      //浏览10次
      console.log(`第${i}次浏览`);
      for (let i = 1; i <= 10; i++) {
        sleep(random(5000, 8000));
        swipe(
          random(400, 600),
          random(1400, 1600),
          random(400, 600),
          random(400, 600),
          random(400, 600)
        );
      }
      let receiveBtn = text("可领取").findOne();
      clickBounds(receiveBtn, 10);
      console.log(`✅ 第${i}次浏览结束`);
      let closeBtn = id("iv_close").findOne();
      clickBounds(closeBtn, 10);
    }
    console.log(`✅ 浏览完成`);
    let benefitBtn3 = text("福利中心").findOne();
    clickBounds(benefitBtn3, 10);
    console.log("🔙 返回福利中心");
  }
  // ==========================================看广告==========================================
  function watchAdsForRewards() {
    sleep(random(2000, 3000));
    // 初始化默认值
    let totalAd = 10; // 默认观看10次
    // 尝试获取广告次数
    let count = textMatches(/观看小视频获得丰厚奖励.*\d+\/\d+次/).findOne(5000); // 更宽松的正则匹配
    if (count) {
      // 更精确地提取总数（最后一个数字）
      let matches = count.text().match(/(\d+)\/(\d+)次/);
      if (matches && matches[2]) {
        totalAd = parseInt(matches[2]);
        console.log("✅ 成功提取: 今日可看", totalAd, "次广告");
      }
    } else {
      console.log("⏳ 未找到广告次数控件");
    }
  
    for (let i = 1; i <= totalAd; i++) {
      sleep(random(3000, 4000));
      clickText("看小视频赚金币");
      console.log(`开始第 ${i}/${totalAd} 个广告`);
      watchAd();
      sleep(random(3000, 4000));
      if (text("领金币").exists()) {
        text("领金币").findOne().click();
      }
      sleep(random(4000, 5000));
      watchAdAndHandle();
    }
    console.log("🎉 广告观看完成");
  }
  // ==========================================逛街赚金币==========================================
  function watchAdsForGold() {
    sleep(random(2000, 3000));
    // 初始化默认值
    let totalAds = 20; // 默认观看20次
    // 尝试获取广告次数
    let counts = textMatches(/.*赚大量金币.*\d+\/\d+次/).findOne(5000); // 更宽松的正则匹配
    if (counts) {
      // 更精确地提取总数（最后一个数字）
      let matches = counts.text().match(/(\d+)\/(\d+)次/);
      if (matches && matches[2]) {
        totalAds = parseInt(matches[2]);
        console.log("✅ 成功提取: 今日可看", totalAds, "次广告");
      }
    } else {
      console.log("⏳ 未找到广告次数控件");
    }
    for (let i = 1; i <= totalAds; i++) {
      clickText("逛街赚金币");
      console.log(`开始第 ${i}/${totalAds} 个广告`);
      watchAd();
      sleep(random(3000, 4000));
      if (text("领金币").exists()) {
        text("领金币").findOne().click();
        console.log(`领金币`);
      }
      sleep(random(3000, 4000));
      console.log(`进入广告`);
      watchAdAndHandle();
    }
    console.log("🎉 广告观看完成");
  }
  // ==========================================开宝箱==========================================
  function openTreasureBoxes() {
    sleep(random(2000, 3000));
    for (let i = 1; i <= 8; i++) {
      if (text("开宝箱得金币").exists()) {
        let boxBtn = text("开宝箱得金币").findOne();
        clickBounds(boxBtn, 10);
        console.log("开宝箱");
        sleep(random(3000, 4000));
        while (true) {
          // 记录是否找到任意广告按钮
          let adFound = false;
  
          if (textContains("看小视频再领").exists()) {
            let watchAdBtn = textContains("看小视频再领").findOne();
            clickBounds(watchAdBtn, 10);
            watchAd();
            adFound = true;
          }
          if (textContains("看小视频最高再领").exists()) {
            let watchAdBtn = textContains("看小视频最高再领").findOne();
            clickBounds(watchAdBtn, 10);
            watchAd();
            adFound = true;
          }
          if (textContains("看视频最高再领").exists()) {
            let watchAdBtn = textContains("看视频最高再领").findOne();
            clickBounds(watchAdBtn, 10);
            watchAd();
            adFound = true;
          }
          if (textContains("看小视频最多再领").exists()) {
            let watchAdBtn = textContains("看小视频最多再领").findOne();
            clickBounds(watchAdBtn, 10);
            watchAd();
            adFound = true;
          }
          // 如果没有找到任何广告按钮，退出循环
          if (!adFound) {
            console.log("未找到任何广告按钮，退出循环");
            break;
          }
          sleep(random(2000, 3000));
        }
      }
    }
  }
  // ==========================================阅读小说==========================================
  function readNovelForRewards() {
    sleep(random(2000, 3000));
    clickText("阅读赚金币");
    sleep(random(2000, 3000));
    let novelBtn = id("base_cover_img").findOne();
    clickBounds(novelBtn, 10);
    console.log(`📖 开始阅读小说`);
    // 进入小说阅读
    const StartTime = Date.now();
    const TOTAL_MINUTES = 5; // 总阅读时长（180分钟）
    const END_TIME = TOTAL_MINUTES * 60 * 1000; // 转换为毫秒
    // 阅读翻页循环
    while (Date.now() - StartTime < END_TIME) {
      // 随机等待15-20秒
      const waitTime = random(15000, 20000);
      sleep(waitTime);
  
      // 模拟翻页（从右向左滑动）
      swipe(
        device.width - 100, // 起始X（右侧）
        device.height / 2, // 垂直居中
        100, // 结束X（左侧）
        device.height / 2, // 垂直居中
        random(300, 500) // 滑动时间300-500ms
      );
      console.log(
        `📄 翻页完成 | 已阅读 ${((Date.now() - StartTime) / 60000).toFixed(
          1
        )} 分钟`
      );
  
      // 每10分钟随机变化操作（防检测）
      if (Date.now() % (10 * 60 * 1000) < 1000) {
        // 随机点击页面中部
        click(
          random(device.width * 0.3, device.width * 0.7),
          random(device.height * 0.4, device.height * 0.6)
        );
        console.log("🖱️ 随机点击页面保持活跃");
      }
    }
    // 120分钟到后执行返回
    console.log("⏰ 阅读时间到");
    back();
    log(`✅ 已完成 ${TOTAL_MINUTES} 分钟阅读`);
    if (textContains("加入书架").exists()) {
      let bookshelfBtn = textContains("加入书架").findOne();
      clickBounds(bookshelfBtn, 10);
    }
    sleep(random(2000, 3000));
    let benefitBtn2 = text("福利").findOne();
    clickBounds(benefitBtn2, 10);
    console.log("🔙 返回福利中心");
    //看广告
    sleep(random(3000, 4000));
    watchAdAndHandle();
    sleep(random(2000, 3000));
    while (true) {
      if (text("领金币").exists()) {
        text("领金币").findOne().click();
        sleep(random(2000, 3000));
        watchAdAndHandle();
      } else {
        break;
      }
    }
  }
  // ==========================================听书==========================================
  function listenToAudiobooks() {
    sleep(random(2000, 3000));
    clickText("听书赚金币");
    sleep(random(2000, 3000));
    let bookBtn = id("base_cover_img").findOne();
    clickBounds(bookBtn, 10);
    console.log(`📖 开始听书`);
    const totalTime = 5; //  设置总阅读时间（180分钟）
    let remainingMinutes = totalTime;
    // 开始倒计时
    console.log(`⏳ 开始${totalTime}分钟听书任务`);
    for (let i = remainingMinutes; i > 0; i--) {
      // watchAdAndHandle();
      sleep(60000); // 等待1分钟（60000毫秒）
      remainingMinutes--;
      console.log(`🕒 剩余时间: ${remainingMinutes}分钟`);
    }
    console.log("⏰ 听书时间到");
    back();
    console.log(`✅ 已完成 ${totalTime} 分钟听书`);
    if (text("加入书架").exists()) {
      let bookshelfBtn = text("加入书架").findOne();
      clickBounds(bookshelfBtn, 10);
    }
    sleep(random(2000, 3000));
    let benefitBtn = text("福利").findOne();
    clickBounds(benefitBtn, 10);
    console.log("🔙 返回福利中心");
    sleep(random(2000, 3000));
    watchAdAndHandle();
    sleep(random(2000, 3000));
    while (true) {
      if (text("领金币").exists()) {
        text("领金币").findOne().click();
        sleep(random(2000, 3000));
        watchAdAndHandle();
      } else {
        break;
      }
    }
  }
  // ==========================================随机点击偏移函数==========================================
  function clickBounds(obj, offset) {
    offset = offset || 10;
    if (!obj) {
      console.warn("控件不存在");
      return;
    }
    var rect = obj.bounds();
    // console.log(rect);
    click(
      rect.centerX() + random(-offset, offset),
      rect.centerY() + random(-offset, offset)
    );
    sleep(1000);
  }
  
  // ==========================================广告函数==========================================
  function watchAdAndHandle() {
    if (textContains("看小视频再领").exists()) {
      let watchAdBtn = textContains("看小视频再领").findOne();
      clickBounds(watchAdBtn, 10);
      watchAd();
      back();
      if (text("福利").exists()) {
        let benefitBtn2 = text("福利").findOne();
        clickBounds(benefitBtn2, 10);
      }
    }
    if (textContains("看小视频最高再领").exists()) {
      let watchAdBtn = textContains("看小视频最高再领").findOne();
      clickBounds(watchAdBtn, 10);
      watchAd();
      back();
      if (text("福利").exists()) {
        let benefitBtn2 = text("福利").findOne();
        clickBounds(benefitBtn2, 10);
      }
    }
    if (textContains("看视频最高再领").exists()) {
      let watchAdBtn = textContains("看视频最高再领").findOne();
      clickBounds(watchAdBtn, 10);
      watchAd();
      back();
      if (text("福利").exists()) {
        let benefitBtn2 = text("福利").findOne();
        clickBounds(benefitBtn2, 10);
      }
    }
    if (textContains("看小视频最多再领").exists()) {
      let watchAdBtn = textContains("看小视频最多再领").findOne();
      clickBounds(watchAdBtn, 10);
      watchAd();
      back();
      if (text("福利").exists()) {
        let benefitBtn2 = text("福利").findOne();
        clickBounds(benefitBtn2, 10);
      }
    }
  }
  function watchAd() {
    sleep(random(6000, 7000));
    // 查找广告倒计时文本
    let countdown = textMatches(/.*\s?\d+\s?[s秒].*/).findOne(5000);
    if (countdown) {
      let waitTime = parseInt(countdown.text().match(/\d+/)[0]);
      console.log("⏳ 广告倒计时:", waitTime, "秒");
      // 等待倒计时结束
      while (waitTime > 0) {
        if (textContains("放弃福利").exists()) {
          let giveupBtn = textContains("放弃福利").findOne();
          clickBounds(giveupBtn, 10);
        }
        if (textContains("继续观看").exists()) {
          let continueBtn = textContains("继续观看").findOne();
          clickBounds(continueBtn, 10);
        }
        sleep(1000);
        waitTime--;
        console.log("⏳ 剩余:", waitTime, "秒");
      }
      console.log("广告结束");
      sleep(random(15000, 18000));
      // 关闭广告
      cap();
      detectAndClickMinAreaViewRightTop();
      sleep(random(3000, 4000));
      if (id("icon1").exists()) {
        let closeBtn = id("icon1").findOne();
        clickBounds(closeBtn, 10);
      }
      sleep(random(1000, 2000));
      detectAndClickMinAreaViewRightTop();
      if (id("iv_close").exists()) {
        let closeBtn = id("iv_close").findOne();
        clickBounds(closeBtn, 10);
      }
      if (id("iv_back").exists()) {
        let closeBtn = id("iv_back").findOne();
        clickBounds(closeBtn, 10);
      }
      if (textContains("关闭").exists()) {
        let closeBtn = textContains("关闭").findOne();
        clickBounds(closeBtn, 10);
      }
      if (id("small_close").exists()) {
        let closeBtn = id("small_close").findOne();
        clickBounds(closeBtn, 10);
      }
      if (id("anythink_myoffer_btn_close_id").exists()) {
        let closeBtn = id("anythink_myoffer_btn_close_id").findOne();
        clickBounds(closeBtn, 10);
      }
      if (id("qm_ad_reward_video_endcard_close").exists()) {
        //关闭
        let closeBtn = id("qm_ad_reward_video_endcard_close").findOne();
        clickBounds(closeBtn, 10);
      }
      if (textContains("放弃").exists()) {
        let giveupBtn = textContains("放弃").findOne();
        clickBounds(giveupBtn, 10);
      }
      if (textContains("跳过").exists()) {
        let skipBtn = textContains("跳过").findOne();
        clickBounds(skipBtn, 10);
      }
      if (text("立即退出").exists()) {
        let exitBtn = text("立即退出").findOne();
        clickBounds(exitBtn, 10);
      }
      if (text("关闭").exists()) {
        let closeBtn = text("关闭").findOne();
        clickBounds(closeBtn, 10);
      }
    } else {
      console.log("未找到倒计时元素,等待30s");
      const totalWaitTime = random(25, 30);
      let remainingTime = totalWaitTime;
      while (remainingTime > 0) {
        if (textContains("放弃福利").exists()) {
          let giveupBtn = textContains("放弃福利").findOne();
          clickBounds(giveupBtn, 10);
        }
        if (textContains("继续观看").exists()) {
          let continueBtn = textContains("继续观看").findOne();
          clickBounds(continueBtn, 10);
        }
        sleep(1000);
        remainingTime--;
        console.log("⏳ 剩余:", remainingTime, "秒");
      }
      cap();
      detectAndClickMinAreaViewRightTop();
      sleep(random(2000, 3000));
      detectAndClickMinAreaViewRightTop();
      sleep(random(4000, 5000));
      if (text("立即退出").exists()) {
        let exitBtn = text("立即退出").findOne();
        clickBounds(exitBtn, 10);
      }
      if (textContains("放弃").exists()) {
        let giveupBtn = textContains("放弃").findOne();
        clickBounds(giveupBtn, 10);
      }
    }
  }
  // ==========================================截图==========================================
  function cap() {
    var now = new Date();
    var fileName =
      java.text.SimpleDateFormat("yyyyMMdd-HHmmss").format(now) + ".png";
    images.captureScreen(`/sdcard/Pictures/${fileName}.png`);
    images.stopScreenCapture();
  }
  // ==========================================关闭函数==========================================
  /**
   * 检测右上角可见控件并点击最小面积控件
   */
  function detectAndClickMinAreaViewRightTop() {
    console.log("======== 开始检测右上角可视控件 ========"); // 获取右上角区域的可见控件
  
    let visibleViewsRightTop = classNameMatches(/.*/)
      .visibleToUser(true)
      .filter((view) => {
        let bounds = view.bounds();
        return (
          bounds.width() > 0 &&
          bounds.height() > 0 &&
          bounds.left >= device.width * 0.85 && // 右15%区域
          bounds.right <= device.width &&
          bounds.top >= 0 &&
          bounds.bottom <= device.height * 0.15 // 顶部15%区域
        );
      })
      .find();
  
    if (visibleViewsRightTop.length === 0) {
      console.log("未找到任何右上角可见控件");
      return false;
    } // 找到最小面积控件
  
    let minAreaViewRightTop = visibleViewsRightTop.reduce((minView, view) => {
      let bounds = view.bounds();
      let area = bounds.width() * bounds.height();
      return area < (minView.area || Infinity) ? { view, area } : minView;
    }, {}).view; // 输出并点击最小控件
  
    if (minAreaViewRightTop) {
      let bounds = minAreaViewRightTop.bounds();
      let centerX = bounds.left + bounds.width() / 2;
      let centerY = bounds.top + bounds.height() / 2;
      console.log("======== 最小右上角可见控件信息 ========");
      console.log(`- 控件类型: ${minAreaViewRightTop.className()}`);
      console.log(
        `- 坐标范围: [${bounds.left},${bounds.top}]→[${bounds.right},${bounds.bottom}]`
      );
      console.log(`- 面积: ${bounds.width() * bounds.height()}`);
      console.log(`- 中心点: [${centerX},${centerY}]`);
      click(centerX, centerY);
      return true;
    } else {
      console.log("未找到有效右上角可见控件");
      return false;
    }
  }
  
  // ==========================================查找文本函数==========================================
  // 随机点击函数
  function randomClick(x, y, range) {
    // 如果没有提供range参数，使用默认值10
    if (range === undefined) {
      range = 10;
    }
  
    // 在指定坐标周围随机选择一个点，并确保在屏幕范围内
    var randomX = x + Math.floor(Math.random() * range);
    var randomY = y + Math.floor(Math.random() * range);
  
    log("实际点击坐标: (" + x + ", " + y + ")");
    log("随机点击坐标: (" + randomX + ", " + randomY + ")");
    click(randomX, randomY);
    randomSleep(500, 1500);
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
    if (!textContains(textStr).exists()) {
      log("未找到文本: " + textStr);
      return false;
    }
    log("尝试查找并点击文本: " + textStr);
  
    // 修改点1：使用find()获取所有匹配项，而不是findOne
    var targets = textContains(textStr).find();
    if (targets.empty()) {
      log("未找到任何匹配文本: " + textStr);
      return false;
    }
  
    // 修改点2：默认选择第二个匹配项（索引为1）
    var targetIndex = 1; // 0是第一个，1是第二个
    if (targets.size() <= targetIndex) {
      log("只有" + targets.size() + "个匹配项，使用最后一个");
      targetIndex = targets.size() - 1;
    }
  
    var target = targets.get(targetIndex);
    log("找到第" + (targetIndex + 1) + "个文本: " + textStr + ", 尝试点击");
  
    var bounds = target.bounds();
    if (bounds) {
      // 检查坐标是否有效
      if (
        bounds.centerX() < 0 ||
        bounds.centerY() < device.height * 0.3 ||
        bounds.centerY() > device.height * 0.7
      ) {
        log("文本坐标无效，尝试滑动屏幕使元素可见");
        // 尝试滑动屏幕使元素可见
  
        var screenHeight = device.height;
        var screenWidth = device.width;
  
        // 如果元素在屏幕上方不可见，向下滑动
        while (bounds.centerY() < device.height * 0.3) {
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
          targets = textContains(textStr).find();
          if (!targets.empty() && targets.size() > targetIndex) {
            target = targets.get(targetIndex);
            bounds = target.bounds();
            if (bounds && bounds.centerY() >= 0) {
              log("滑动后元素可见，尝试点击");
              randomClick(bounds.centerX(), bounds.centerY());
              log("点击完成: " + textStr);
              randomSleep(800, 1500);
              return true;
            }
          }
        }
  
        // 如果元素在屏幕左侧不可见，向右滑动
        while (bounds.centerX() < 0) {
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
          targets = textContains(textStr).find();
          if (!targets.empty() && targets.size() > targetIndex) {
            target = targets.get(targetIndex);
            bounds = target.bounds();
            if (bounds && bounds.centerX() >= 0) {
              log("滑动后元素可见，尝试点击");
              randomClick(bounds.centerX(), bounds.centerY());
              log("点击完成: " + textStr);
              randomSleep(800, 1500);
              return true;
            }
          }
        }
  
        while (bounds.centerY() > screenHeight * 0.8) {
          log("元素在屏幕下侧不可见，向上滑动");
          randomSwipe(
            screenWidth / 2,
            screenHeight * 0.7,
            screenWidth / 2,
            screenHeight * 0.3,
            500
          );
          sleep(1000);
          // 重新查找元素
          targets = textContains(textStr).find();
          if (!targets.empty() && targets.size() > targetIndex) {
            target = targets.get(targetIndex);
            bounds = target.bounds();
            if (bounds && bounds.centerY() <= device.height * 0.7) {
              log("滑动后元素可见，尝试点击");
              randomClick(bounds.centerX(), bounds.centerY());
              log("点击完成: " + textStr);
              randomSleep(800, 1500);
              return true;
            }
          }
        }
  
        log("滑动后元素仍不可见，尝试其他方法");
      } else {
        randomClick(bounds.centerX(), bounds.centerY());
        log("点击完成: " + textStr);
        randomSleep(800, 1500);
        return true;
      }
    }
    return false;
  }
  // 随机延迟函数
  function randomSleep(min, max) {
    let delay = Math.floor(Math.random() * (max - min + 1)) + min;
    log("随机延迟 " + delay + " 毫秒");
    sleep(delay);
  }
  
  // 查找文本是否存在
  function textExists(textStr) {
    return textContains(textStr).exists();
  }
  
  // ==========================================多点找颜色==========================================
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
        var Template = ["允许", "开始"];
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
  
  main();
  