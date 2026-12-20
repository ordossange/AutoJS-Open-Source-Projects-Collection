// WooTalk 核心掛機邏輯 (請上傳至您的 GitHub: liyang1105/autojs6/refs/heads/main/wootalk.js)
// 邏輯：自動點擊開始聊天 -> 填入「你好」並傳送 -> 監控畫面 -> 偵測到對方離開則點離開並重試

auto.waitFor();

var WEBHOOK_URL =
  "https://n8n.liyang.dev/webhook/efabc5f9-b930-4750-9375-f25195077175";
var TEST_MESSAGE = "你好";

function postToN8n(eventType, data) {
  try {
    http.postJson(WEBHOOK_URL, {
      protocol: "wootalk-autojs-v1",
      device: "ldplayer-emulator-01",
      event: { type: eventType },
      data: data,
      timestamp: new Date().toISOString(),
    });
  } catch (e) {
    console.error("n8n post error: " + e);
  }
}

function mainLoop() {
  toast("WooTalk 遠端掛機腳本運行中...");

  while (true) {
    // 1. 首頁偵測：「開始聊天」
    var startBtn = text("開始聊天").findOne(1000);
    if (startBtn) {
      toast("發現開始聊天按鈕，正在點擊...");
      startBtn.click();
      postToN8n("home_start_chat", { status: "clicked_start" });
      sleep(3000);
      continue;
    }

    // 2. 聊天室偵測：尋找輸入框與傳送按鈕
    var inputField = className("android.widget.EditText").findOne(1000);
    var sendBtn = text("傳送").findOne(1000);

    if (inputField && sendBtn) {
      toast("已進入聊天室，發送問候語...");

      // 點擊輸入框並輸入測試訊息
      inputField.click();
      sleep(500);
      inputField.setText(TEST_MESSAGE);
      sleep(500);
      sendBtn.click();

      postToN8n("message_sent", { text: TEST_MESSAGE });

      // 進入監控循環：等待對方離開或連線中斷
      while (true) {
        if (
          textContains("對方已離開").exists() ||
          textContains("聊天已結束").exists() ||
          textContains("連線已中斷").exists()
        ) {
          toast("偵測到對方已離開，準備退出...");
          postToN8n("peer_left", {});

          var leaveBtn = text("離開").findOne(2000);
          if (leaveBtn) {
            leaveBtn.click();
            sleep(2000);
          }
          break;
        }

        // 定期同步對話狀態給 n8n
        var messages = textContains("陌生人：").find();
        if (messages && messages.length > 0) {
          var lastMsg = messages[messages.length - 1].text();
          postToN8n("chat_poll", { last_message: lastMsg });
        }

        sleep(3000);
      }
    }

    // 3. 異常狀況處理：若頁面停留在其他狀態，稍微等待
    sleep(2000);
  }
}

mainLoop();
