package com.burp.sensitive.handler;

import burp.api.montoya.http.handler.HttpRequestToBeSent;
import burp.api.montoya.http.handler.HttpResponseReceived;
import com.autojs.strike.engine.ContentScanner;
import com.autojs.strike.engine.FindingDedup;
import com.autojs.strike.engine.UrlScanner;
import com.autojs.strike.model.Finding;
import com.burp.sensitive.ui.ResultsPanel;
import com.burp.sensitive.util.MontoyaUtil;

import javax.swing.SwingUtilities;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 扫描编排器:
 *  - Burp 回调线程只 submit(入队),不阻塞流量
 *  - 后台 daemon 线程消费队列执行 CPU 密集规则扫描
 *  - FindingDedup 在线程侧去重;结果批量 invokeLater 切 EDT
 */
public class ScanCoordinator {
    private static final int SCAN_QUEUE_CAPACITY = 2048;
    private static final int MAX_SCAN_LENGTH = 2 * 1024 * 1024;
    private static final int SCAN_HEAD = 512 * 1024;
    private static final int SCAN_TAIL = 256 * 1024;

    private final FindingDedup dedup = new FindingDedup();
    private final ResultsPanel resultsPanel;
    private final BlockingQueue<Runnable> scanQueue = new LinkedBlockingQueue<>(SCAN_QUEUE_CAPACITY);
    private final Thread[] workers;
    private volatile boolean running = true;

    private static final Pattern TOKEN_FIELD = Pattern.compile("(?i)(\"?access_token\"?|token|SCToken|authorization)");
    private static final Pattern PASSWORD_FIELD = Pattern.compile("(?i)\"password\"\\s*:\\s*\"([^\"]{4,30})\"");
    private static final Pattern MASKED_NAME = Pattern.compile("[一-龥]\\*{1,3}");
    private static final Pattern REAL_NAME = Pattern.compile("(?i)\"?(real[_]?name|real_name|realName)\"?\\s*[:=]\\s*\"?([一-龥]{2,4})\"?");
    private static final Pattern ANON_TRUE = Pattern.compile("(?i)\"anonymous\"\\s*:\\s*true");
    private static final Pattern REAL_USER_ID = Pattern.compile("(?i)(real_user_id|creatorId|userId)");

    public ScanCoordinator(ResultsPanel resultsPanel) {
        this.resultsPanel = resultsPanel;
        int n = Math.max(1, Math.min(2, Runtime.getRuntime().availableProcessors() - 1));
        this.workers = new Thread[n];
        for (int i = 0; i < n; i++) {
            Thread t = new Thread(this::scanLoop, "sensitive-scan-" + i);
            t.setDaemon(true);
            t.start();
            workers[i] = t;
        }
    }

    private void scanLoop() {
        while (running) {
            try {
                Runnable task = scanQueue.take();
                try {
                    task.run();
                } catch (Exception ignored) {
                }
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    // ===== Burp 回调入口(只入队) =====
    public void onRequest(HttpRequestToBeSent req) {
        submit(() -> scanRequest(req));
    }

    public void onResponse(HttpResponseReceived resp) {
        submit(() -> scanResponse(resp));
    }

    // ===== 请求扫描 =====
    private void scanRequest(HttpRequestToBeSent req) {
        String url = req.url();
        publishAll(UrlScanner.scanUrl(url));
        publishAll(ContentScanner.scanText(url, MontoyaUtil.headersToText(req.headers()), "req-header"));
        String bodyText = MontoyaUtil.bodyToString(req.body(), req.headerValue("Content-Encoding"));
        if (!bodyText.isEmpty()) {
            publishAll(ContentScanner.scanText(url, bodyText, "req-body"));
        }
    }

    // ===== 响应扫描 =====
    private void scanResponse(HttpResponseReceived resp) {
        String url = resp.initiatingRequest().url();
        publishAll(ContentScanner.scanText(url, MontoyaUtil.headersToText(resp.headers()), "resp-header"));
        if (resp.body() == null || resp.body().length() == 0) return;

        String text = MontoyaUtil.bodyToString(resp.body(), resp.headerValue("Content-Encoding"));
        if (text.isEmpty()) return;

        if (MontoyaUtil.isJsContent(resp.headerValue("Content-Type"))) {
            publishAll(ContentScanner.scanText(url, text, "js"));
            publishAll(ContentScanner.scanJsComments(url, text));
        } else if (text.length() > MAX_SCAN_LENGTH) {
            int head = Math.min(text.length(), SCAN_HEAD);
            int tailStart = Math.max(head, text.length() - SCAN_TAIL);
            String sample = text.substring(0, head) + "\n" + text.substring(tailStart);
            publishAll(ContentScanner.scanText(url, sample, "resp-body"));
        } else {
            publishAll(ContentScanner.scanText(url, text, "resp-body"));
        }
        scanScenarios(url, resp.statusCode(), text);
    }

    // ===== 入队(队列满丢最旧) =====
    private void submit(Runnable task) {
        if (!running) return;
        if (!scanQueue.offer(task)) {
            scanQueue.poll();
            scanQueue.offer(task);
        }
    }

    public void shutdown() {
        running = false;
        for (Thread t : workers) {
            t.interrupt();
        }
    }

    // ===== 去重 + 发布(线程侧) =====
    private void publishAll(List<Finding> findings) {
        if (findings.isEmpty()) return;
        List<Finding> fresh = new ArrayList<>(findings.size());
        for (Finding f : findings) {
            if (dedup.putIfAbsent(f)) fresh.add(f);
        }
        if (fresh.isEmpty()) return;
        List<Finding> snapshot = new ArrayList<>(fresh);
        SwingUtilities.invokeLater(() -> resultsPanel.onFindings(snapshot));
    }

    private void publish(Finding f) {
        if (dedup.putIfAbsent(f)) {
            SwingUtilities.invokeLater(() -> resultsPanel.onFindings(List.of(f)));
        }
    }

    // ===== 场景标记(平移自 ExtractionEngine) =====
    private void scanScenarios(String url, short status, String text) {
        boolean nonOk = status >= 400 || status < 200;
        if (nonOk && TOKEN_FIELD.matcher(text).find()) {
            publish(new Finding("返回包泄露凭据", "risk",
                    "状态码" + status + "但响应含token/authorization", url, "resp-body", "high"));
        }
        Matcher pm = PASSWORD_FIELD.matcher(text);
        if (pm.find() && looksLikePlainPassword(pm.group(1))) {
            publish(new Finding("明文密码泄露", "high",
                    "password=" + pm.group(1), url, "resp-body", "high"));
        }
        if (MASKED_NAME.matcher(text).find()) {
            Matcher rm = REAL_NAME.matcher(text);
            if (rm.find() && rm.group(2) != null) {
                publish(new Finding("前端脱敏绕过", "medium",
                        "realName=" + rm.group(2), url, "resp-body", "medium"));
            }
        }
        if (ANON_TRUE.matcher(text).find() && REAL_USER_ID.matcher(text).find()) {
            publish(new Finding("匿名保护失效", "medium",
                    "anonymous=true 且含真实用户标识", url, "resp-body", "medium"));
        }
    }

    private boolean looksLikePlainPassword(String s) {
        boolean u = false, l = false, d = false, sp = false;
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) u = true;
            else if (Character.isLowerCase(c)) l = true;
            else if (Character.isDigit(c)) d = true;
            else sp = true;
        }
        return u && l && (d || sp);
    }

    public void clear() {
        dedup.clear();
        SwingUtilities.invokeLater(resultsPanel::clearTable);
    }

    public int findingCount() {
        return dedup.size();
    }
}
