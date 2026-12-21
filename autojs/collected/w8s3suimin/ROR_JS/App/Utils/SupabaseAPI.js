// Utils/SupabaseAPI.js

// Supabase 專案設定
const SUPABASE_URL = "https://jzsxttkfknlkbxbtgodv.supabase.co";
const ANON_KEY = "sb_publishable_3QV5ty00INz6eUN3e1t82g_2rd2D2Ux"; 

var SupabaseAPI = {
    /**
     * 取得或生成設備 UUID
     */
    getDeviceId: function() {
        var storage = storages.create("ROR_JS_Storage");
        var devId = storage.get("Device_UUID", "");
        if (!devId) {
            devId = java.util.UUID.randomUUID().toString();
            storage.put("Device_UUID", devId);
        }
        return devId;
    },

    /**
     * 具備重試機制與超時設定的 HTTP POST
     */
    _postWithRetry: function(url, payload, maxRetries) {
        var retries = maxRetries || 3;
        for (var i = 0; i < retries; i++) {
            try {
                let response = http.postJson(url, payload, {
                    headers: {
                        "apikey": ANON_KEY,
                        "Authorization": "Bearer " + ANON_KEY,
                        "Content-Type": "application/json"
                    },
                    timeout: 15000 // 15秒超時
                });

                if (response.statusCode >= 200 && response.statusCode < 300) {
                    let result = response.body.json();
                    return { success: true, data: result };
                } else {
                    console.error("Supabase 請求失敗 (狀態碼: " + response.statusCode + ")，準備重試 " + (i + 1) + "/" + retries + "...");
                    if (i < retries - 1) sleep(2000);
                }
            } catch (e) {
                console.error("Supabase 請求發生例外錯誤: " + e + "，準備重試 " + (i + 1) + "/" + retries + "...");
                if (i < retries - 1) sleep(2000);
            }
        }
        return { success: false, data: null };
    },

    /**
     * 更新角色狀態 (包含派遣數量與活力值)
     * 
     * @param {string} authCode     使用者在管理平台獲得的「授權碼」
     * @param {string} gameAccount  遊戲帳號 (例如: "ROR_01")
     * @param {string} serverName   伺服器名稱 (例如: "金玉滿堂")
     * @param {number} charSlot     角色序 (例如: 1)
     * @param {number} dispatchCur  當前派遣數量
     * @param {number} dispatchMax  派遣數量上限
     * @param {number} vitality     當前活力值
     */
    updateCharacterStatus: function(authCode, gameAccount, serverName, charSlot, dispatchCur, dispatchMax, vitality) {
        if (!authCode) {
            console.error("未設定授權碼，跳過資料上傳。");
            return false;
        }

        const url = SUPABASE_URL + "/rest/v1/rpc/update_character_status_by_auth";
        
        // 組合要傳送的資料 Payload
        const payload = {
            p_auth_code: authCode,
            p_game_account: gameAccount,
            p_server_name: serverName,
            p_char_slot: charSlot,
            p_dispatch_current: dispatchCur,
            p_dispatch_max: dispatchMax,
            p_vitality: vitality
        };

        // 發送 HTTP POST 請求，加入重試機制
        let reqResult = this._postWithRetry(url, payload, 3);
        if (reqResult.success && reqResult.data) {
            let result = reqResult.data;
            if (result.success) {
                console.log("Supabase 更新成功！角色 ID: " + result.character_id);
                return true;
            } else {
                console.error("Supabase 更新失敗: " + result.message);
                return false;
            }
        } else {
            console.error("Supabase 請求最終失敗，已達最大重試次數");
            return false;
        }
    },

    /**
     * 更新角色水晶數量
     * 
     * @param {string} authCode     使用者在管理平台獲得的「授權碼」
     * @param {string} gameAccount  遊戲帳號 (例如: "ROR_01")
     * @param {string} serverName   伺服器名稱 (例如: "金玉滿堂")
     * @param {number} charSlot     角色序 (例如: 1)
     * @param {number} crystal      水晶數量
     */
    updateCharacterCrystal: function(authCode, gameAccount, serverName, charSlot, crystal) {
        if (!authCode) {
            console.error("未設定授權碼，跳過水晶資料上傳。");
            return false;
        }

        const url = SUPABASE_URL + "/rest/v1/rpc/update_character_crystal_by_auth";
        
        const payload = {
            p_auth_code: authCode,
            p_game_account: gameAccount,
            p_server_name: serverName,
            p_char_slot: charSlot,
            p_crystal: crystal
        };

        // 發送 HTTP POST 請求，加入重試機制
        let reqResult = this._postWithRetry(url, payload, 3);
        if (reqResult.success && reqResult.data) {
            let result = reqResult.data;
            if (result.success) {
                console.log("Supabase 水晶更新成功！角色 ID: " + result.character_id);
                return true;
            } else {
                console.error("Supabase 水晶更新失敗: " + result.message);
                return false;
            }
        } else {
            console.error("Supabase 水晶更新請求最終失敗，已達最大重試次數");
            return false;
        }
    },

    /**
     * 更新角色基本資訊 (名稱、職業、等級)，不影響活力值與派遣數
     * 
     * @param {string} authCode     使用者在管理平台獲得的「授權碼」
     * @param {string} gameAccount  遊戲帳號 (例如: "ROR_01")
     * @param {string} serverName   伺服器名稱 (例如: "金玉滿堂")
     * @param {number} charSlot     角色序 (例如: 1)
     * @param {string} [charName]   (可選) 角色名稱
     * @param {string} [profession] (可選) 角色職業
     * @param {number} [level]      (可選) 角色等級
     */
    updateCharacterInfo: function(authCode, gameAccount, serverName, charSlot, charName, profession, level) {
        if (!authCode) {
            console.error("未設定授權碼，跳過基本資訊上傳。");
            return false;
        }

        const url = SUPABASE_URL + "/rest/v1/rpc/update_character_info_by_auth";
        
        const payload = {
            p_auth_code: authCode,
            p_game_account: gameAccount,
            p_server_name: serverName,
            p_char_slot: charSlot
        };

        if (charName !== undefined && charName !== null) payload.p_character_name = charName;
        if (profession !== undefined && profession !== null) payload.p_profession = profession;
        if (level !== undefined && level !== null) {
            // 確保等級傳入的是純數字型態，避免 AutoJS 傳入字串（如 "45" 或 "Lv.45"）導致資料庫型別錯誤
            let numLevel = parseInt(String(level).replace(/\D/g, ''), 10);
            payload.p_level = !isNaN(numLevel) ? numLevel : level;
        }

        // 發送 HTTP POST 請求，加入重試機制
        let reqResult = this._postWithRetry(url, payload, 3);
        if (reqResult.success && reqResult.data) {
            let result = reqResult.data;
            if (result.success) {
                console.log("Supabase 基本資訊更新成功！角色 ID: " + result.character_id);
                return true;
            } else {
                console.error("Supabase 基本資訊更新失敗: " + result.message);
                return false;
            }
        } else {
            console.error("Supabase 基本資訊更新請求最終失敗，已達最大重試次數");
            return false;
        }
    },

    /**
     * 驗證授權碼並註冊設備
     * 
     * @param {string} authCode 
     * @param {string} deviceId 
     * @returns {object} {success: boolean, message: string}
     */
    verifyAuthCode: function(authCode, deviceId) {
        if (!authCode) return { success: false, message: "授權碼為空" };
        const url = SUPABASE_URL + "/rest/v1/rpc/verify_and_register_device";
        const payload = { p_auth_code: authCode, p_device_id: deviceId };
        let reqResult = this._postWithRetry(url, payload, 3);
        if (reqResult.success && reqResult.data) {
            return reqResult.data;
        }
        return { success: false, message: "網路連線異常，無法驗證授權碼" };
    },

    /**
     * 發送 Heartbeat，附帶斷線終止腳本邏輯與當前任務進度同步
     * 
     * @param {string} authCode 
     * @param {string} deviceId 
     * @param {string} gameAccount 
     * @param {string} serverName 
     * @param {number} charSlot 
     * @param {string} currentTask 
     * @param {boolean} isPaused 
     * @returns {string|boolean} true表示成功, "force_logout"表示強制登出, "network_error"表示網路異常
     */
    sendHeartbeat: function(authCode, deviceId, gameAccount, serverName, charSlot, currentTask, isPaused) {
        if (!authCode || !deviceId) return false;
        const url = SUPABASE_URL + "/rest/v1/rpc/heartbeat_device";
        const payload = { 
            p_auth_code: authCode, 
            p_device_id: deviceId,
            p_game_account: gameAccount || null,
            p_server_name: serverName || null,
            p_char_slot: charSlot || null,
            p_current_task: currentTask || null,
            p_is_paused: isPaused === true
        };
        
        // 這裡底層使用 _postWithRetry，已包含 3 次重試機制
        let reqResult = this._postWithRetry(url, payload, 3);
        if (reqResult.success && reqResult.data) {
            let result = reqResult.data;
            if (result.force_logout) {
                console.error("⚠️ 伺服器回傳強制登出：" + result.message);
                return "force_logout";
            }
            return true;
        }
        console.error("⚠️ 網路連線連續異常，Heartbeat 發送失敗");
        return "network_error";
    },

    /**
     * 更新紅月任務完成次數
     * 
     * @param {string} authCode     使用者在管理平台獲得的「授權碼」
     * @param {string} gameAccount  遊戲帳號
     * @param {string} serverName   伺服器名稱
     * @param {number} charSlot     角色序
     * @param {number} completedCount 完成次數
     */
    updateBloodMoonCount: function(authCode, gameAccount, serverName, charSlot, completedCount) {
        if (!authCode) {
            console.error("未設定授權碼，跳過紅月次數上傳。");
            return false;
        }

        const url = SUPABASE_URL + "/rest/v1/rpc/update_blood_moon_count_by_auth";
        
        const payload = {
            p_auth_code: authCode,
            p_game_account: gameAccount,
            p_server_name: serverName,
            p_char_slot: charSlot,
            p_completed_count: completedCount
        };

        let reqResult = this._postWithRetry(url, payload, 3);
        if (reqResult.success && reqResult.data) {
            let result = reqResult.data;
            if (result.success) {
                console.log("Supabase 紅月次數更新成功！新次數: " + result.new_count);
                return true;
            } else {
                console.error("Supabase 紅月次數更新失敗: " + result.message);
                return false;
            }
        } else {
            console.error("Supabase 紅月次數更新請求最終失敗，已達最大重試次數");
            return false;
        }
    },

    /**
     * 設定設備離線
     * 
     * @param {string} deviceId 
     */
    setOffline: function(deviceId) {
        if (!deviceId) return;
        const url = SUPABASE_URL + "/rest/v1/rpc/set_device_offline";
        const payload = { p_device_id: deviceId };
        // 離線通報只嘗試一次，失敗就算了，5分鐘後伺服器也會自動踢除
        try {
            http.postJson(url, payload, {
                headers: {
                    "apikey": ANON_KEY,
                    "Authorization": "Bearer " + ANON_KEY,
                    "Content-Type": "application/json"
                },
                timeout: 5000
            });
            console.log("已發送離線通報");
        } catch(e) {
            console.error("發送離線通報失敗: " + e);
        }
    }
};

module.exports = SupabaseAPI;
