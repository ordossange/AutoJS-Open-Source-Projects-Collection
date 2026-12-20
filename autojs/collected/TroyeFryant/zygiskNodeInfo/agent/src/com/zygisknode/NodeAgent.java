package com.zygisknode;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 进程内 agent 入口（由 native module.cpp 通过 InMemoryDexClassLoader 加载并调用 start()）。
 *
 * 工作方式：在宿主进程内监听 127.0.0.1:{port}（TCP loopback）。外部客户端每次需要节点时
 * 连一次 -> agent 在主线程遍历一次「当前有窗口焦点」的 View 树 -> 回 JSON -> 关闭连接。
 *
 * 为什么用 TCP loopback 而非 unix domain socket / 共享文件：
 *   - unix domain socket 跨 App 受 SELinux MLS(category) 限制，常被拒；
 *   - 共享文件受 Android「每-App 挂载命名空间」隔离，别的进程默认看不到；
 *   - TCP 环回在普通 App(untrusted_app) 之间标准放行，且无需 root。
 */
public final class NodeAgent {

    private static final String TAG = "ZygiskNodeInfo";

    private static volatile boolean started = false;
    private static volatile String pkg = "";

    /** native 入口：start(port, packageName)。 */
    public static void start(final int port, final String packageName) {
        if (started) return;
        started = true;
        pkg = packageName != null ? packageName : "";
        Thread t = new Thread(new Runnable() {
            @Override public void run() { serverLoop(port); }
        }, "zni-server");
        t.setDaemon(true);
        t.start();
    }

    private static void serverLoop(int port) {
        Log.d(TAG, "server thread running");
        // View 访问需主线程 Handler；postAppSpecialize 阶段主 Looper 可能尚未就绪，等它。
        Looper ml = Looper.getMainLooper();
        int spin = 0;
        while (ml == null && spin++ < 200) {
            try { Thread.sleep(50L); } catch (InterruptedException ie) { return; }
            ml = Looper.getMainLooper();
        }
        if (ml == null) { Log.e(TAG, "main looper never ready"); return; }
        final Handler main = new Handler(ml);

        ServerSocket server = bindWithRetry(port);
        if (server == null) { Log.e(TAG, "bind failed, give up"); return; }
        Log.d(TAG, "listening on 127.0.0.1:" + port + " pkg=" + pkg);

        while (true) {
            Socket c = null;
            try {
                c = server.accept();
                c.setSoTimeout(3000);
                String json = dumpOnMainThread(main);
                if (json == null) json = "{\"ts\":0,\"pkg\":\"" + esc(pkg) + "\",\"nodes\":[]}";
                OutputStream os = c.getOutputStream();
                os.write(json.getBytes(StandardCharsets.UTF_8));
                os.flush();
            } catch (Throwable t) {
                Log.e(TAG, "serve error", t);
            } finally {
                if (c != null) { try { c.close(); } catch (Throwable ignored) {} }
            }
        }
    }

    private static ServerSocket bindWithRetry(int port) {
        for (int i = 0; i < 10; i++) {
            try {
                ServerSocket s = new ServerSocket();
                s.setReuseAddress(true);
                s.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), port));
                return s;
            } catch (Throwable t) {
                Log.e(TAG, "bind attempt " + i + " failed: " + t);
                try { Thread.sleep(1000L); } catch (InterruptedException ie) { return null; }
            }
        }
        return null;
    }

    /** View 访问必须在主线程：post 过去做完再取回；带超时避免死锁。 */
    private static String dumpOnMainThread(Handler main) {
        final AtomicReference<String> box = new AtomicReference<>(null);
        final CountDownLatch latch = new CountDownLatch(1);
        main.post(new Runnable() {
            @Override public void run() {
                try {
                    box.set(ViewDumper.dumpFocusedWindowJson(pkg));
                } catch (Throwable t) {
                    Log.e(TAG, "dump error", t);
                } finally {
                    latch.countDown();
                }
            }
        });
        try {
            if (!latch.await(2, TimeUnit.SECONDS)) return null;
        } catch (InterruptedException e) {
            return null;
        }
        return box.get();
    }

    private static String esc(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private NodeAgent() {}
}
