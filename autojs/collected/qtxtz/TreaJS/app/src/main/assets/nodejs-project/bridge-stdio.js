/**
 * TreaJs Bridge (stdio) - 通过标准输入/输出与 Android 端通信
 *
 * 协议: 每行一个 JSON 消息，以换行符分隔。
 * - stdin  → 读取来自 Android 的消息
 * - stdout → 发送消息到 Android
 *
 * 原生 C++ 侧 node_bridge.cpp 通过管道写入本进程的 stdin，
 * 并从 stdout 读取消息回调到 Kotlin。
 */
'use strict';

const readline = require('readline');
const fs = require('fs');

const listeners = new Map();
let nextId = 0;

let writeLock = false;
const writeQueue = [];

function flushWriteQueue() {
    while (writeQueue.length > 0) {
        const msg = writeQueue.shift();
        try {
            fs.writeSync(process.stdout.fd, msg + '\n');
        } catch (_) {}
    }
    writeLock = false;
}

function safeWrite(msg) {
    if (writeLock) {
        writeQueue.push(msg);
    } else {
        writeLock = true;
        try {
            fs.writeSync(process.stdout.fd, msg + '\n');
        } catch (_) {}
        writeLock = false;
        if (writeQueue.length > 0) {
            flushWriteQueue();
        }
    }
}

/**
 * channel 对象 - 兼容 rn-bridge 接口
 */
const channel = {
    /**
     * 注册消息监听器
     * @param {string} event - 事件名 (只支持 'message')
     * @param {function} listener - 回调函数
     */
    on(event, listener) {
        if (event !== 'message') return;
        const id = nextId++;
        listeners.set(id, listener);
        return () => listeners.delete(id);
    },

    /**
     * 移除所有监听器
     */
    removeAllListeners() {
        listeners.clear();
    },

    /**
     * 发送消息到 Android 端
     * @param {string} msg - JSON 字符串
     */
    send(msg) {
        safeWrite(msg);
    }
};

// 使用 readline 按行读取 stdin
const rl = readline.createInterface({
    input: process.stdin,
    output: null,
    terminal: false
});

rl.on('line', (line) => {
    if (!line || line.trim().length === 0) return;
    // 通知所有监听器
    for (const [, listener] of listeners) {
        try {
            listener(line);
        } catch (e) {
            // 静默处理监听器异常，避免影响其他监听器
        }
    }
});

rl.on('close', () => {
    listeners.clear();
});

// 保持进程存活（等待 stdin 流）
process.stdin.resume();

module.exports = { channel };
