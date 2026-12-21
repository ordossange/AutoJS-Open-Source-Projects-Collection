launchPackage("com.kuaishou.nebula");
sleep(random(3000, 4000));

enterTaskCenter(); //进入任务中心
dailySignIn(); //签到
claimDailyLottery(); //抽奖
claimMealSubsidy(); //领饭补
readNovelForRewards(); //看小说
watchLiveStreams(); //看直播
watchDesignatedVideos(); //刷指定视频
watchAdsForRewards(); //看广告
watchAdVideos(); //刷广告视频
openTreasureBoxes(); //开宝箱
browseVideos(); //刷视频

// ==========================================进入任务中心==========================================
function enterTaskCenter() {
  if (className("android.view.View").depth(8).exists()) {
    let taskBtn = className("android.view.View").depth(8).findOne();
    clickBounds(taskBtn, 10);
    console.log(`✅ 进入任务中心`);
  }
  if (id("float_background").exists()) {
    let taskBtn = id("float_background").findOne();
    clickBounds(taskBtn, 10);
    console.log(`✅ 进入任务中心`);
  }
}
// ==========================================签到==========================================
function dailySignIn() {
  sleep(random(5000, 6000));
  if (className("android.widget.Button").text("立即签到").exists()) {
    let signBtn = className("android.widget.Button").text("立即签到").findOne();
    clickBounds(signBtn, 10);
    console.log(`✅ 签到成功`);
  }
  back();
  sleep(random(4000, 5000));
  if (className("android.view.View").depth(8).exists()) {
    let taskBtn = className("android.view.View").depth(8).findOne();
    clickBounds(taskBtn, 10);
    console.log(`✅ 返回任务中心`);
  }
  if (id("float_background").exists()) {
    let taskBtn = id("float_background").findOne();
    clickBounds(taskBtn, 10);
    console.log(`✅ 返回任务中心`);
  }
}
// ==========================================抽奖==========================================
function claimDailyLottery() {
  sleep(random(2000, 3000));
  text("天天抽大奖").findOne().click();
  console.log(`✅ 进入抽奖`);
  sleep(random(4000, 5000));
  if (text("抽奖可抽1次").exists()) {
    let drawBtn = text("抽奖可抽1次").findOne();
    clickBounds(drawBtn, 10);
    console.log("✅ 抽奖成功");
    sleep(random(4000, 5000));
    back();
    console.log("🔙 返回任务中心");
  } else {
    back();
    console.log("🔙 返回任务中心");
  }
}
// ==========================================领饭补==========================================
function claimMealSubsidy() {
  sleep(random(2000, 3000));
  text("到饭点领饭补").findOne().click();
  console.log(`✅ 进入饭补`);
  sleep(random(2000, 3000));
  if (textContains("领取饭补").exists()) {
    click(
      textContains("领取饭补").findOne().bounds().centerX() + random(-30, 30),
      textContains("领取饭补").findOne().bounds().centerY() + random(-30, 30)
    );
  }
  sleep(random(2000, 3000));
  if (textContains("待补签").exists()) {
    let signBtn1 = textContains("待补签").findOne();
    clickBounds(signBtn1, 10);
    // 等待广告页面加载
    sleep(random(2000, 3000));
    // 查找广告倒计时文本
    let countdown = textMatches(/.*\s?\d+\s?[s秒].*/).findOne(5000); // 查找数字倒计时
    if (countdown) {
      let seconds = parseInt(countdown.text());
      console.log("⏳ 广告倒计时:", seconds, "秒");
      // 等待倒计时结束
      while (seconds > 0) {
        sleep(1000);
        seconds--;
        console.log("⏳ 剩余:", seconds, "秒");
      }
      // 倒计时结束后点击关闭或跳过按钮
      let closeBtn2 = id("video_countdown_end_icon").findOne();
      clickBounds(closeBtn2, 10);
      if (closeBtn2) {
        closeBtn2.click();
        console.log("✅ 已关闭广告");
        sleep(random(2000, 3000));
        back();
        console.log("🔙 返回任务中心");
      } else {
        console.log("未找到关闭按钮");
      }
    } else {
      console.log("未找到倒计时元素");
      sleep(random(3000, 4000));
      back();
    }
  } else {
    console.log("无补签");
    sleep(random(4000, 5000));
    back();
    console.log("🔙 返回任务中心");
  }
}
// ==========================================看小说==========================================
function readNovelForRewards() {
  sleep(random(2000, 3000));
  text("看小说领金币").findOne().click();
  console.log(`✅ 进入看小说`);
  sleep(random(5000, 6000));
  if (
    id("task_item_button")
      .className("android.widget.TextView")
      .text("立即领取")
      .exists()
  ) {
    let rewardBtn = id("task_item_button")
      .className("android.widget.TextView")
      .text("立即领取")
      .findOne();
    clickBounds(rewardBtn, 10);
  }
  let bookBtn = id("book_name")
    .className("android.widget.TextView")
    .findOne()
    .parent();
  clickBounds(bookBtn, 10);
  console.log(`📖 开始阅读小说`);
  // 进入小说阅读
  const StartTime = Date.now();
  const TOTAL_MINUTES = 120; // 总阅读时长（120分钟）
  const END_TIME = TOTAL_MINUTES * 60 * 1000; // 转换为毫秒
  // 阅读翻页循环
  while (Date.now() - StartTime < END_TIME) {
    // 随机等待15-20秒
    const waitTime = random(15000, 20000);
    // const remainingMinutes = (END_TIME - (Date.now() - StartTime)) / 60000;
    // console.log(`⏳ 阅读中... 剩余 ${remainingMinutes.toFixed(1)} 分钟`);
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
  // 完成提示
  log(`✅ 已完成 ${TOTAL_MINUTES} 分钟阅读`);
  sleep(random(2000, 3000));
  if (
    id("task_item_button")
      .className("android.widget.TextView")
      .text("立即领取")
      .exists()
  ) {
    let rewardBtn = id("task_item_button")
      .className("android.widget.TextView")
      .text("立即领取")
      .findOne();
    clickBounds(rewardBtn, 10);
  }
  sleep(random(2000, 3000));
  back();
  console.log("🔙 返回任务中心");
}
// ==========================================看直播==========================================
function watchLiveStreams() {
  sleep(random(2000, 3000));
  // 初始化默认值
  let second1 = 5; // 默认观看50次
  // 尝试获取直播次数
  let count1 = textMatches(/看\d+次直播领金币/).findOne(5000);
  if (count1) {
    let match = count1.text().match(/\d+/);
    if (match) {
      second1 = parseInt(match[0]); // 更新为实际获取的次数
      console.log("✅ 直播:", second1, "次");
    } else {
      console.log("⚠️ 未找到直播次数信息", count1.text());
    }
  }
  textContains("直播领金币").findOne().click();
  console.log(`✅ 进入直播中心`);
  sleep(random(5000, 6000));
  for (let i = 1; i <= second1; i++) {
    console.log(`开始第 ${i}/${second1}`);
    // 进入直播
    let video1Btn = className("android.widget.FrameLayout").findOne();
    clickBounds(video1Btn, 10);
    // 查找广告倒计时文本
    let countdown = textMatches(/00:\d{2}/).findOne(8000);
    if (countdown) {
      let timeText = countdown.text().replace(":", "");
      let watchTime = parseInt(timeText.substring(2)); // 提取最后两位作为秒数
      console.log("⏳ 等待直播:", watchTime, "秒");
      if (text("关闭").exists()) {
        console.log("关闭出现");
        sleep(random(9000, 10000));
        back();
        console.log("🔙 执行返回直播操作");
      }
      if (className("android.widget.TextView").text("立即关注").exists()) {
        console.log("关注出现");
        let careBtn = className("android.widget.TextView")
          .text("立即关注")
          .findOne();
        clickBounds(careBtn, 10);
        console.log("点击关注");
      }
      // 等待倒计时结束
      sleep(watchTime * 1000);
      console.log("等待结束");
      sleep(random(2000, 3000));
      // 关闭直播
      let closeBtn3 = id("live_audience_clearable_close_container").findOne();
      clickBounds(closeBtn3, 10);
      if (className("android.widget.TextView").text("退出直播间").exists()) {
        //退出直播间
        let exitBtn1 = className("android.widget.TextView")
          .text("退出直播间")
          .findOne()
          .parent();
        clickBounds(exitBtn1, 10);
      }
      if (className("android.widget.TextView").text("退出").exists()) {
        //退出直播间
        let exitBtn2 = className("android.widget.TextView")
          .text("退出")
          .findOne()
          .parent();
        clickBounds(exitBtn2, 10);
      }
      if (id("again_dialog_abandon_text").exists()) {
        //放弃奖励
        let abandonBtn = id("again_dialog_abandon_text").findOne();
        clickBounds(abandonBtn, 10);
      }
      console.log("🔙 执行返回操作");
      sleep(random(1000, 2000)); // 返回后短暂等待
    } else {
      console.log("未找到倒计时元素");
      sleep(random(4000, 5000));
      let closeBtn3 = id("live_audience_clearable_close_container").findOne();
      clickBounds(closeBtn3, 10);
      if (text("放弃奖励").exists()) {
        //放弃奖励
        let abandonBtn1 = text("放弃奖励").findOne();
        clickBounds(abandonBtn1, 10);
      }
      if (className("android.widget.TextView").text("退出直播间").exists()) {
        //退出直播间
        let exitBtn1 = className("android.widget.TextView")
          .text("退出直播间")
          .findOne()
          .parent();
        clickBounds(exitBtn1, 10);
      }
      if (className("android.widget.TextView").text("退出").exists()) {
        //退出直播间
        let exitBtn2 = className("android.widget.TextView")
          .text("退出")
          .findOne()
          .parent();
        clickBounds(exitBtn2, 10);
      }
    }

    sleep(random(4000, 5000));
    // 4. 上滑刷新（带随机参数）
    try {
      const startX = random(400, 600);
      const startY = random(1900, 2000);
      const endY = random(300, 400);
      const duration = random(700, 800);

      swipe(startX, startY, startX, endY, duration);
      console.log(`🔄 上滑刷新 [${startY}→${endY}] ${duration}ms`);
      sleep(random(2000, 3000)); // 滑动后等待界面稳定
    } catch (e) {
      console.log("❌ 滑动操作出错:", e);
    }
    console.log(`📊 进度: ${i}/${second1} 次完成`);
  }
  // 5. 进度显示
  console.log("🎉 所有循环执行完成！");
  try {
    // 最终返回
    let close1Btn = id("left_btn").findOne();
    clickBounds(close1Btn, 10);
    sleep(random(1000, 2000)); // 返回后短暂等待
    if (text("仍要退出").exists()) {
      text("仍要退出").findOne().click();
    }
    console.log("🔙 返回任务中心");
  } catch (e) {
    console.log("❌ 最终返回失败:", e);
  }
}
// ==========================================刷指定视频==========================================
function watchDesignatedVideos() {
  sleep(random(2000, 3000));
  text("看指定视频赚金币").findOne().click();
  console.log(`✅ 进入指定视频`);
  let stTime = Date.now();
  let Duration = 20 * 60 * 1000; // 20分钟（30000毫秒）
  while (true) {
    // 执行滑动操作
    swipe(
      random(400, 600),
      random(1400, 1600),
      random(400, 600),
      random(400, 600),
      random(400, 600)
    );
    // 随机等待 7~10 秒
    sleep(random(10000, 20000));
    // 检查是否超过30秒
    if (Date.now() - stTime >= Duration) {
      console.log("✅ 已观看 20 分钟，自动结束");
      // 查找返回按钮并点击
      let backBtn = id("left_btn").findOne(2000); // 最多等待2秒
      if (backBtn) {
        clickBounds(backBtn, 10);
        console.log("🔙 返回任务中心");
      } else {
        console.log("未找到返回按钮，直接退出");
      }
      break; // 退出循环
    }
  }
}
// ==========================================看广告==========================================
function watchAdsForRewards() {
  sleep(random(2000, 3000));
  // 初始化默认值
  let totalAds = 10; // 默认观看50次
  // 尝试获取广告次数
  let count = textMatches(/单日最高赚[\d,]+金币[，,]?\s*0\/\d+/).findOne(5000); // 更宽松的正则匹配
  if (count) {
    try {
      // 更精确地提取总数（最后一个数字）
      let matches = count.text().match(/0\/(\d+)/);
      if (matches && matches[1]) {
        totalAds = parseInt(matches[1]);
        console.log("✅ 成功提取: 今日可看", totalAds, "次广告");
      } else {
        console.log("⚠️ 格式不匹配:", count.text());
      }
    } catch (e) {
      console.log("❌ 提取异常:", e);
    }
  } else {
    console.log("⏳ 未找到广告次数控件");
  }
  // 点击广告入口
  text("看广告得金币").findOne().click();
  console.log(`✅ 进入看广告`);
  // 观看广告
  let currentAd = 1; // 当前广告序号
  while (true) {
    console.log(`开始第 ${currentAd}/${totalAds} 个广告`);
    // 等待广告页面加载
    sleep(random(2000, 3000));
    // 查找广告倒计时文本
    let countdown = textMatches(/.*\s?\d+\s?[s秒].*/).findOne(5000);
    if (countdown) {
      let second = parseInt(countdown.text());
      console.log("⏳ 广告倒计时:", second, "秒");

      // 等待倒计时结束
      while (second > 0) {
        sleep(1000);
        second--;
        console.log("⏳ 剩余:", second, "秒");
      }
      // 关闭广告
      let closeBtn4 = id("video_countdown_end_icon").findOne();
      clickBounds(closeBtn4, 10);
    } else {
      console.log("未找到倒计时元素");
      sleep(random(4000, 5000));
      break;
    }
    // 退出直播间
    sleep(random(3000, 4000));
    if (className("android.widget.TextView").text("退出直播间").exists()) {
      let exitBtn = className("android.widget.TextView")
        .text("退出直播间")
        .findOne()
        .parent();
      clickBounds(exitBtn, 10);
    }
    if (text("领取奖励").exists()) {
      let receiveBtn = text("领取奖励").findOne();
      clickBounds(receiveBtn, 10);
    }

    // 检查是否继续
    let targetText = className("android.widget.TextView").text("看广告得金币");
    if (targetText.exists()) {
      console.log("找到'看广告得金币'文本");
      let adReward = targetText.findOne();
      let parentContainer = adReward.parent().parent();
      if (parentContainer) {
        console.log("进入广告");
        if (currentAd !== totalAds) {
          parentContainer.click();
          currentAd++;
        } else {
          console.log("🔙 返回任务中心");
          break;
        }
      }
    }
  }
  console.log("🎉 广告观看完成");
}
// ==========================================刷广告视频==========================================
function watchAdVideos() {
  sleep(random(2000, 3000));
  text("刷广告视频赚金币").findOne().click();
  console.log(`✅ 进入广告视频`);
  let startTime = Date.now();
  let duraTion = 20 * 60 * 1000; // 50分钟（30000毫秒）
  while (true) {
    // 执行滑动操作
    swipe(
      random(400, 600),
      random(1400, 1600),
      random(400, 600),
      random(400, 600),
      random(400, 600)
    );
    // 随机等待 7~10 秒
    sleep(random(7000, 15000));
    // 检查是否超过30秒
    if (Date.now() - startTime >= duraTion) {
      console.log("✅ 已观看 20 分钟，自动结束");
      // 查找返回按钮并点击
      let backBtn = id("left_btn").findOne(2000);
      if (backBtn) {
        clickBounds(backBtn, 10);
        console.log("🔙 返回任务中心");
      } else {
        console.log("未找到返回按钮，直接退出");
      }
      break; // 退出循环
    }
  }
}
// ==========================================开宝箱==========================================
function openTreasureBoxes() {
  sleep(random(2000, 3000));
  // 点击右下角宝箱
  let boxBtn = className("android.widget.Image").text("box-D-pAu66q").findOne();
  clickBounds(boxBtn, 10);
  console.log(`✅ 进入宝箱`);
  sleep(random(3000, 4000));
  if (text("去看广告得最高1600金币").exists()) {
    let watchBtn = text("去看广告得最高1600金币").findOne();
    clickBounds(watchBtn, 10);
    while (true) {
      // 等待广告页面加载
      sleep(random(2000, 3000));
      // 查找广告倒计时文本
      let countdown = textMatches(/.*\s?\d+\s?[s秒].*/).findOne(5000); // 查找数字倒计时
      if (countdown) {
        let seconds = parseInt(countdown.text());
        console.log("⏳ 广告倒计时:", seconds, "秒");
        // 等待倒计时结束
        while (seconds > 0) {
          sleep(1000);
          seconds--;
          console.log("⏳ 剩余:", seconds, "秒");
        }
        // 倒计时结束后点击关闭或跳过按钮
        let closeBtn5 = id("video_countdown_end_icon").findOne();
        clickBounds(closeBtn5, 10);
        if (text("领取奖励").exists()) {
          let receiveBtn = text("领取奖励").findOne();
          clickBounds(receiveBtn, 10);
        } else {
          // 检查是否继续
          let watchBtn = text("去看广告得最高1600金币");
          if (watchBtn.exists()) {
            clickBounds(watchBtn, 10);
          } else {
            back();
            console.log("🔙 返回首页");
            break;
          }
        }
      } else {
        console.log("⚠️ 未找到倒计时元素,等待30s");
        sleep(random(30000, 32000));
        let closeBtn5 = id("live_audience_clearable_close_container").findOne();
        clickBounds(closeBtn5, 10);
        sleep(random(2000, 3000));
        if (className("android.widget.TextView").text("退出直播间").exists()) {
          let exitBtn = className("android.widget.TextView")
            .text("退出直播间")
            .findOne()
            .parent();
          clickBounds(exitBtn, 10);
        }
        if (text("领取奖励").exists()) {
          let receiveBtn = text("领取奖励").findOne();
          clickBounds(receiveBtn, 10);
        } else {
          // 检查是否继续
          let watchBtn = text("去看广告得最高1600金币");
          if (watchBtn.exists()) {
            clickBounds(watchBtn, 10);
          } else {
            back();
            console.log("🔙 返回首页");
            break;
          }
        }
      }
    }
  } else {
    back();
    console.log("🔙 返回首页");
  }
}
// ==========================================刷视频==========================================
function browseVideos() {
  console.log("开始刷视频");
  while (true) {
    swipe(
      random(400, 600),
      random(1400, 1600),
      random(400, 600),
      random(400, 600),
      random(400, 600)
    );
    sleep(random(7000, 10000));
  }
}
// ==========================================随机点击函数==========================================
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
