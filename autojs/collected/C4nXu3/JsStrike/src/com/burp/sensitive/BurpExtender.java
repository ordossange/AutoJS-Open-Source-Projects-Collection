package com.burp.sensitive;

import burp.api.montoya.BurpExtension;
import burp.api.montoya.MontoyaApi;
import com.burp.sensitive.handler.ScanCoordinator;
import com.burp.sensitive.handler.SensitiveHttpHandler;
import com.burp.sensitive.ui.ResultsPanel;

/**
 * AutoJSstrike 敏感信息提取 — Burp 插件入口(Montoya API)。
 * 加载后注册 HTTP 实时回调 + 结果 Suite Tab。
 */
public class BurpExtender implements BurpExtension {

    @Override
    public void initialize(MontoyaApi api) {
        api.extension().setName("JsStrike");

        // 1) 结果面板(纯 Swing)
        ResultsPanel resultsPanel = new ResultsPanel();
        // 2) 扫描编排(后台线程)
        ScanCoordinator coordinator = new ScanCoordinator(resultsPanel);
        resultsPanel.setOnClear(coordinator::clear);

        // 3) 注册 HTTP 实时回调(请求到站 / 响应回站)
        api.http().registerHttpHandler(new SensitiveHttpHandler(coordinator));
        // 4) 注册 Suite Tab
        api.userInterface().registerSuiteTab("JsStrike", resultsPanel);
        // 5) 卸载时停掉扫描线程
        api.extension().registerUnloadingHandler(coordinator::shutdown);

        api.logging().logToOutput("JsStrike By NANA https://github.com/C4nXu3 插件加载成功!");
    }
}
