/**
 * 飞书API服务模块 - 最小版本
 * 使用更简单的HTTP请求方式
 */

var logger = require('../utils/logger');

// 从 secrets.js 加载凭据；secrets.js 已被 .gitignore 忽略
var feishuConfig;
try {
    var secrets = require('../config/secrets');
    if (!secrets || !secrets.feishu) {
        throw new Error('secrets.feishu missing');
    }
    feishuConfig = secrets.feishu;
} catch (e) {
    logger.error('加载 src/config/secrets.js 失败: ' + e.message + '。请按 secrets.example.js 创建该文件。');
    feishuConfig = {
        appId: '',
        appSecret: '',
        appToken: '',
        tableId: '',
        baseUrl: 'https://open.feishu.cn',
        notifyChatId: ''
    };
}

function FeishuService() {
    this.appId = feishuConfig.appId;
    this.appSecret = feishuConfig.appSecret;
    this.appToken = feishuConfig.appToken;
    this.tableId = feishuConfig.tableId;
    this.baseUrl = feishuConfig.baseUrl;
    this.notifyChatId = feishuConfig.notifyChatId;
    this._accessToken = null;
    this._tokenExpiresAt = 0;

    logger.debug('App Token: ' + this.appToken);
    logger.debug('Table ID: ' + this.tableId);
}

function sendGroupTextRequest(service, chatId, text) {
    var token = service.getAccessToken();
    var url = service.baseUrl + '/open-apis/im/v1/messages?receive_id_type=chat_id';
    var body = {
        receive_id: chatId,
        msg_type: "text",
        content: JSON.stringify({ text: text })
    };

    var response = http.postJson(url, body, {
        headers: {
            'Authorization': 'Bearer ' + token
        }
    });

    var code = response.statusCode;
    var respText = response.body.string();
    if (code !== 200) {
        throw new Error('HTTP状态码: ' + code + ', body: ' + respText);
    }

    var data = service.parseJson(respText);
    if (!data || data.code !== 0) {
        throw new Error('发送群消息失败: ' + (data ? data.msg : '未知错误'));
    }

    logger.debug('群消息发送成功: ' + chatId);
    return data.data || null;
}

function getChatMemberOpenIds(service, chatId) {
    var token = service.getAccessToken();
    var memberIds = [];
    var pageToken = '';

    while (true) {
        var url = service.baseUrl + '/open-apis/im/v1/chats/' + chatId + '/members?member_id_type=open_id&page_size=100';
        if (pageToken) {
            url += '&page_token=' + encodeURIComponent(pageToken);
        }

        var response = http.get(url, {
            headers: {
                'Authorization': 'Bearer ' + token
            }
        });

        if (response.statusCode !== 200) {
            throw new Error('获取群成员失败，HTTP状态码: ' + response.statusCode);
        }

        var responseText = response.body.string();
        var data = service.parseJson(responseText);
        if (!data || data.code !== 0) {
            throw new Error('获取群成员失败: ' + (data ? data.msg : '未知错误'));
        }

        var items = data.data && data.data.items ? data.data.items : [];
        for (var i = 0; i < items.length; i++) {
            if (items[i] && items[i].member_id) {
                memberIds.push(items[i].member_id);
            }
        }

        if (!data.data || !data.data.has_more || !data.data.page_token) {
            break;
        }
        pageToken = data.data.page_token;
    }

    return memberIds;
}

function sendUrgentAppRequest(service, messageId, userIdList) {
    var token = service.getAccessToken();
    var url = service.baseUrl + '/open-apis/im/v1/messages/' + messageId + '/urgent_app?user_id_type=open_id';
    var requestBody = {
        user_id_list: userIdList
    };

    var response = http.request(url, {
        method: 'PATCH',
        headers: {
            'Authorization': 'Bearer ' + token,
            'Content-Type': 'application/json; charset=utf-8'
        },
        body: JSON.stringify(requestBody)
    });

    if (response.statusCode !== 200) {
        throw new Error('发送应用内加急失败，HTTP状态码: ' + response.statusCode);
    }

    var responseText = response.body.string();
    var data = service.parseJson(responseText);
    if (!data || data.code !== 0) {
        throw new Error('发送应用内加急失败: ' + (data ? data.msg : '未知错误'));
    }

    logger.debug('应用内加急发送成功: ' + messageId + ', 人数: ' + userIdList.length);
    return true;
}

/**
 * 获取访问令牌
 */
FeishuService.prototype.getAccessToken = function() {
    var self = this;
    var currentTime = Math.floor(Date.now() / 1000);

    // 检查令牌是否仍然有效
    if (self._accessToken && currentTime < self._tokenExpiresAt) {
        return self._accessToken;
    }

    try {
        var url = self.baseUrl + "/open-apis/auth/v3/tenant_access_token/internal";
        var response = http.postJson(url, {
            app_id: self.appId,
            app_secret: self.appSecret
        });

        var responseCode = response.statusCode;
        var responseBody = response.body.string();

        if (responseCode === 200) {
            var data = JSON.parse(responseBody);
            if (data.code === 0) {
                self._accessToken = data.tenant_access_token;
                self._tokenExpiresAt = currentTime + data.expire - 300; // 提前5分钟刷新
                logger.debug('访问令牌已刷新，下次刷新: +' + (data.expire - 300) + 's');
                return self._accessToken;
            } else {
                throw new Error("获取令牌失败: " + data.msg);
            }
        } else {
            throw new Error("HTTP错误: " + responseCode);
        }
    } catch (error) {
        logger.error("获取访问令牌失败: " + error.message);
        throw error;
    }
};

/**
 * 简单的JSON解析
 * @param {string} jsonString JSON字符串
 * @returns {Object} 解析后的对象
 */
FeishuService.prototype.parseJson = function(jsonString) {
    try {
        return JSON.parse(jsonString);
    } catch (error) {
        logger.error('JSON解析失败: ' + error.message);
        logger.error('原始数据: ' + jsonString);
        return null;
    }
};

/**
 * 获取多维表格记录
 * @param {Object} options 查询选项
 * @returns {Array} 记录列表
 */
FeishuService.prototype.getRecords = function(options) {
    options = options || {};
    var pageSize = options.pageSize || 10;
    var filter = options.filter || '';

    try {
        var token = this.getAccessToken();
        var url = this.baseUrl + '/open-apis/bitable/v1/apps/' + this.appToken + '/tables/' + this.tableId + '/records/search';

        // 构建请求体
        var requestBody = {
            "page_size": pageSize
        };

        // 添加筛选条件
        if (filter && filter !== '') {
            requestBody.filter = filter;
        }

        logger.debug('查询参数: ' + JSON.stringify(requestBody));

        var response = http.postJson(url, requestBody, {
            headers: {
                'Authorization': 'Bearer ' + token
            }
        });

        if (response.statusCode !== 200) {
            throw new Error('获取表格记录失败，HTTP状态码: ' + response.statusCode);
        }

        var responseText = response.body.string();
        var data = this.parseJson(responseText);

        if (!data || data.code !== 0) {
            throw new Error('获取表格记录失败: ' + (data ? data.msg : '未知错误'));
        }

        return data.data && data.data.items ? data.data.items : [];

    } catch (error) {
        logger.error('获取表格记录失败: ' + error.message);
        throw error;
    }
};


/**
 * 获取当前账号的待发布任务
 */
FeishuService.prototype.getMyPendingPosts = function(accountName) {
    var self = this;

    try {
        // 同步获取访问令牌
        var accessToken = self.getAccessToken();

        var url = self.baseUrl + "/open-apis/bitable/v1/apps/" + self.appToken + "/tables/" + self.tableId + "/records/search";

        logger.info("获取账号 " + accountName + " 的待发布任务");

        // 构建查询条件：发布账号=account_name, 已完成=已完成, 已发布为空
        var requestBody = {
            field_names: [
                "发布账号",
                "标题",
                "正文",
                "品",
                "话题",
                "视频",
                "图片",
                "封面",
                "末尾词",
                "评论语",
                "发布时间",
                "已完成",
                "已发布"
            ],
            filter: {
                conditions: [
                    {
                        field_name: "发布账号",
                        operator: "is",
                        value: [
                            accountName
                        ]
                    },
                    {
                        field_name: "已完成",
                        operator: "is",
                        value: [
                            "已完成"
                        ]
                    },
                    {
                        field_name: "已发布",
                        operator: "isEmpty",
                        value: []
                    }
                ],
                conjunction: "and"
            }
        };

        logger.debug("请求URL: " + url);
        logger.debug("请求体: " + JSON.stringify(requestBody));

        // 使用Auto.js的postJson方法
        var response = http.postJson(url, requestBody, {
            headers: {
                'Authorization': "Bearer " + accessToken
            }
        });

        var responseCode = response.statusCode;
        var responseBody = response.body.string();

        logger.debug("API响应状态: " + responseCode);
        logger.debug("API响应内容: " + responseBody);

        if (responseCode === 200) {
            var data = JSON.parse(responseBody);
            if (data.code === 0) {
                var records = (data.data && data.data.items) ? data.data.items : [];
                logger.info("找到 " + records.length + " 个待发布任务");

                // 只 format 一次，复用结果
                var formattedRecords = [];
                for (var ri = 0; ri < records.length; ri++) {
                    var formatted = self.formatPostData(records[ri]);
                    if (formatted) {
                        formattedRecords.push(formatted);
                    }
                }

                // 任务详情：每条只输出一行 INFO 摘要，详细字段降为 DEBUG
                for (var fi = 0; fi < formattedRecords.length; fi++) {
                    var fd = formattedRecords[fi];
                    var summary = "任务 " + (fi + 1) + ": " + (fd.title || '(无标题)') +
                        " | 账号: " + fd.account_name +
                        (fd.publish_time ? " | 计划: " + new Date(fd.publish_time).toLocaleString() : '') +
                        " | 媒体: " +
                            (fd.images ? fd.images.length : 0) + "图/" +
                            (fd.covers ? fd.covers.length : 0) + "封面/" +
                            (fd.videos ? fd.videos.length : 0) + "视频";
                    logger.info(summary);

                    if (logger.shouldLog && logger.shouldLog('DEBUG')) {
                        logger.debug("  记录ID: " + fd.record_id);
                        var content = fd.content || '';
                        logger.debug("  正文: " + (content.length > 100 ? content.substring(0, 100) + "..." : content));
                        if (fd.product_name) logger.debug("  品: " + fd.product_name);
                        if (fd.ending_words) logger.debug("  末尾词: " + fd.ending_words);
                        if (fd.topics && fd.topics.length > 0) logger.debug("  话题标签: " + fd.topics.join(', '));
                    }
                }

                return formattedRecords;
            } else {
                throw new Error("获取记录失败: " + data.msg);
            }
        } else {
            throw new Error("HTTP错误: " + responseCode);
        }
    } catch (error) {
        logger.error("获取待发布任务失败: " + error.message);
        throw error;
    }
};

/**
 * 更新笔记发布状态
 * @param {string} recordId 记录ID
 * @param {string} status 新状态
 * @param {string} errorMessage 错误信息（可选）
 * @returns {boolean} 是否更新成功
 */
FeishuService.prototype.updatePostStatus = function(recordId, status, errorMessage) {
    errorMessage = errorMessage || '';

    try {
        var token = this.getAccessToken();
        // 使用单个记录更新的PUT请求
        var url = this.baseUrl + '/open-apis/bitable/v1/apps/' + this.appToken + '/tables/' + this.tableId + '/records/' + recordId;

        var fields = {
            "已发布": status
        };

        if (errorMessage) {
            fields["错误信息"] = errorMessage;
        }

        // 如果状态是"已发布"，添加发布时间戳（毫秒级）
        if (status === "已发布") {
            fields["发布时间"] = Date.now();
        }

        var requestBody = {
            "fields": fields
        };

        logger.debug('请求URL: ' + url);
        logger.debug('请求体: ' + JSON.stringify(requestBody));

        // 使用PUT请求更新单个记录
        var response = http.request(url, {
            method: 'PUT',
            headers: {
                'Authorization': 'Bearer ' + token,
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(requestBody)
        });

        var responseCode = response.statusCode;
        var responseBody = response.body.string();

        logger.debug('状态更新响应: ' + responseCode + ' / ' + responseBody);

        if (responseCode !== 200) {
            throw new Error('更新状态失败，HTTP状态码: ' + responseCode);
        }

        var data = this.parseJson(responseBody);

        if (!data || data.code !== 0) {
            throw new Error('更新状态失败: ' + (data ? data.msg : '未知错误'));
        }

        logger.info('更新记录状态: ' + recordId + ' -> ' + status);
        return true;

    } catch (error) {
        logger.error('更新记录状态失败: ' + error.message);
        throw error;
    }
};

/**
 * 下载文件（通用方法，支持图片和视频）
 * @param {string} fileToken 文件令牌
 * @returns {ArrayBuffer} 文件数据
 */
FeishuService.prototype.downloadFile = function(fileToken) {
    try {
        var token = this.getAccessToken();
        var url = this.baseUrl + '/open-apis/drive/v1/medias/' + fileToken + '/download';

        logger.debug('下载文件: ' + fileToken);
        logger.debug('下载URL: ' + url);

        var response = http.get(url, {
            headers: {
                'Authorization': 'Bearer ' + token
            }
        });

        if (response.statusCode !== 200) {
            throw new Error('下载文件失败，HTTP状态码: ' + response.statusCode);
        }
        
        var file_bytes = response.body.bytes()
        var fileSize = file_bytes.length;
        logger.debug('文件下载成功，大小: ' + Math.round(fileSize / 1024) + 'KB');
        return file_bytes;

    } catch (error) {
        logger.error('下载文件失败: ' + error.message);
        throw error;
    }
};

/**
 * 下载图片文件（保持向后兼容）
 * @param {string} fileToken 文件令牌
 * @returns {ArrayBuffer} 图片数据
 */
FeishuService.prototype.downloadImage = function(fileToken) {
    return this.downloadFile(fileToken);
};

/**
 * 获取字段值
 * @param {Object} fields 字段对象
 * @param {string} fieldName 字段名
 * @returns {any} 字段值
 */
/**
 * 提取文本值 - 根据飞书API返回的数据结构解析文本
 * @param {Object} fieldValue 字段值
 * @returns {string} 提取的文本
 */
FeishuService.prototype.extractTextValue = function(fieldValue) {
    if (!fieldValue) {
        return null;
    }

    // 处理数组类型的文本数据
    if (Array.isArray(fieldValue)) {
        var textParts = [];
        for (var i = 0; i < fieldValue.length; i++) {
            var item = fieldValue[i];
            if (item && item.text) {
                textParts.push(item.text);
            } else if (item && typeof item === 'string') {
                textParts.push(item);
            }
        }
        return textParts.length > 0 ? textParts.join('') : null;
    }

    // 处理特殊字段类型（如"已完成"字段）
    if (fieldValue.type === 1 && fieldValue.value && Array.isArray(fieldValue.value)) {
        var textParts = [];
        for (var i = 0; i < fieldValue.value.length; i++) {
            var item = fieldValue.value[i];
            if (item && item.text) {
                textParts.push(item.text);
            }
        }
        return textParts.length > 0 ? textParts.join('') : null;
    }

    // 处理简单字符串
    if (typeof fieldValue === 'string') {
        return fieldValue;
    }

    // 处理数值类型
    if (typeof fieldValue === 'number') {
        return fieldValue.toString();
    }

    return null;
};

/**
 * 提取文件信息 - 解析视频、图片等文件字段
 * @param {Object} fieldValue 字段值
 * @returns {Array} 文件信息数组
 */
FeishuService.prototype.extractFileValue = function(fieldValue) {
    if (!fieldValue || !Array.isArray(fieldValue)) {
        return [];
    }

    var files = [];
    for (var i = 0; i < fieldValue.length; i++) {
        var file = fieldValue[i];
        if (file && file.file_token) {
            files.push({
                file_token: file.file_token,
                name: file.name || 'unknown',
                size: file.size || 0,
                type: file.type || 'unknown',
                url: file.url || '',
                tmp_url: file.tmp_url || ''
            });
        }
    }
    return files;
};

/**
 * 提取话题标签
 * @param {Object} fieldValue 字段值
 * @returns {Array} 话题标签数组
 */
FeishuService.prototype.extractTopics = function(fieldValue) {
    var text = this.extractTextValue(fieldValue);
    if (!text) {
        return [];
    }

    // 按空格分割话题标签
    var topics = text.split(/\s+/).filter(function(topic) {
        return topic.trim().length > 0;
    });

    return topics;
};

/**
 * 获取字段值 - 兼容多种数据类型
 * @param {Object} fields 字段对象
 * @param {string} fieldName 字段名
 * @returns {any} 字段值
 */
FeishuService.prototype.getFieldValue = function(fields, fieldName) {
    if (!fields || !fields[fieldName]) {
        return null;
    }

    var fieldValue = fields[fieldName];

    // 直接使用文本提取方法
    return this.extractTextValue(fieldValue);
};

/**
 * 格式化帖子数据 - 将飞书API返回的数据转换为系统标准格式
 * @param {Object} record 飞书记录
 * @returns {Object} 格式化后的帖子数据
 */
FeishuService.prototype.formatPostData = function(record) {
    if (!record || !record.fields) {
        return null;
    }

    var fields = record.fields;

    return {
        record_id: record.record_id,
        title: this.extractTextValue(fields.标题) || '',
        content: this.extractTextValue(fields.正文) || '',
        account_name: this.extractTextValue(fields.发布账号) || '',
        status: this.extractTextValue(fields.已发布) || '待发布',
        publish_time: fields.发布时间 || null,
        topics: this.extractTopics(fields.话题),
        product_name: this.extractTextValue(fields.品) || '',
        comment_text: this.extractTextValue(fields.评论语) || '',
        ending_words: this.extractTextValue(fields.末尾词) || '',
        completed: this.extractTextValue(fields.已完成) || '',
        images: this.extractFileValue(fields.图片),
        videos: this.extractFileValue(fields.视频),
        covers: this.extractFileValue(fields.封面),
        created_time: record.created_time,
        updated_time: record.last_modified_time
    };
};

/**
 * 发送系统通知
 * @param {string} title 通知标题
 * @param {string} content 通知内容
 */
FeishuService.prototype.sendNotification = function(title, content) {
    try {
        var text = (title ? title + "\n" : "") + (content || '');
        return this.sendGroupText(this.notifyChatId, text);
    } catch (error) {
        logger.error('发送通知失败: ' + error.message);
    }
};

/**
 * 发送群文本消息
 * @param {string} chatId 群ID
 * @param {string} text 文本内容
 */
FeishuService.prototype.sendGroupText = function(chatId, text) {
    try {
        return !!sendGroupTextRequest(this, chatId, text);
    } catch (error) {
        logger.error('发送群消息失败: ' + error.message);
        return false;
    }
};

/**
 * 发送群文本消息并对该消息做应用内加急
 * @param {string} chatId 群ID
 * @param {string} text 文本内容
 * @returns {boolean} 是否全部发送成功
 */
FeishuService.prototype.sendUrgentGroupText = function(chatId, text) {
    try {
        var message = sendGroupTextRequest(this, chatId, text);
        if (!message || !message.message_id) {
            throw new Error('群消息发送成功但未返回 message_id');
        }

        var memberIds = getChatMemberOpenIds(this, chatId);
        if (memberIds.length === 0) {
            throw new Error('未找到可加急的群成员');
        }

        for (var i = 0; i < memberIds.length; i += 200) {
            sendUrgentAppRequest(this, message.message_id, memberIds.slice(i, i + 200));
        }

        return true;
    } catch (error) {
        logger.error('发送群加急消息失败: ' + error.message);
        return false;
    }
};

module.exports = FeishuService;
module.exports._test = {
    sendGroupTextRequest: sendGroupTextRequest,
    getChatMemberOpenIds: getChatMemberOpenIds,
    sendUrgentAppRequest: sendUrgentAppRequest
};
