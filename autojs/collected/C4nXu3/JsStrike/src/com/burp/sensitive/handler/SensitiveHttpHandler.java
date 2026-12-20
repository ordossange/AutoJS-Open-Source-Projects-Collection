package com.burp.sensitive.handler;

import burp.api.montoya.http.handler.HttpHandler;
import burp.api.montoya.http.handler.HttpRequestToBeSent;
import burp.api.montoya.http.handler.HttpResponseReceived;
import burp.api.montoya.http.handler.RequestToBeSentAction;
import burp.api.montoya.http.handler.ResponseReceivedAction;

/**
 * HTTP 实时回调:所有经过 Burp 的请求/响应,只入队扫描(微秒级返回,不阻塞)。
 */
public class SensitiveHttpHandler implements HttpHandler {
    private final ScanCoordinator coordinator;

    public SensitiveHttpHandler(ScanCoordinator coordinator) {
        this.coordinator = coordinator;
    }

    @Override
    public RequestToBeSentAction handleHttpRequestToBeSent(HttpRequestToBeSent request) {
        coordinator.onRequest(request);
        return RequestToBeSentAction.continueWith(request);
    }

    @Override
    public ResponseReceivedAction handleHttpResponseReceived(HttpResponseReceived response) {
        coordinator.onResponse(response);
        return ResponseReceivedAction.continueWith(response);
    }
}
