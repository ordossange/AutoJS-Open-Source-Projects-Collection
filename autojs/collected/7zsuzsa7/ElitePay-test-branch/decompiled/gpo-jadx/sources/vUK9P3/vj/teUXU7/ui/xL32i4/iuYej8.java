package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebViewClient;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.uGmoy8.jUriV5;
import vUK9P3.vj.teUXU7.uGmoy8.qJEkd6;
import vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1;

/* JADX INFO: loaded from: classes2.dex */
public class iuYej8 extends sz3kN1<zDDvo1> implements View.OnClickListener {
    String amount;
    qJEkd6 dragonpayReference;
    String email;
    String mobileNumber;
    jUriV5 selectedBank;

    private class knLO86 extends WebViewClient {
        int count;
        String lastUrl;
        final /* synthetic */ iuYej8 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private knLO86(vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r2 = 0
                r1.lastUrl = r2
                r2 = 0
                r1.count = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.knLO86.<init>(vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ knLO86(vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r2, vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.AnonymousClass1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.knLO86.<init>(vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8, vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.webkit.WebViewClient
        public void onPageFinished(android.webkit.WebView r4, java.lang.String r5) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                super.onPageFinished(r4, r5)
                java.net.URL r4 = new java.net.URL     // Catch: java.net.MalformedURLException -> L59
                r4.<init>(r5)     // Catch: java.net.MalformedURLException -> L59
                java.lang.String r0 = "api/v1/Dragonpay/FinalTransaction"
                boolean r0 = r5.contains(r0)     // Catch: java.net.MalformedURLException -> L59
                if (r0 == 0) goto L5d
                r4.getQuery()     // Catch: java.net.MalformedURLException -> L59
                android.content.Intent r4 = new android.content.Intent     // Catch: java.net.MalformedURLException -> L59
                vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r0 = r3.this$0     // Catch: java.net.MalformedURLException -> L59
                java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.pGuht4.class
                r4.<init>(r0, r1)     // Catch: java.net.MalformedURLException -> L59
                java.lang.String r0 = "amount"
                vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r1 = r3.this$0     // Catch: java.net.MalformedURLException -> L59
                java.lang.String r1 = r1.amount     // Catch: java.net.MalformedURLException -> L59
                r4.putExtra(r0, r1)     // Catch: java.net.MalformedURLException -> L59
                java.lang.String r0 = "dragonpay_bank"
                com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.net.MalformedURLException -> L59
                r1.<init>()     // Catch: java.net.MalformedURLException -> L59
                vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r2 = r3.this$0     // Catch: java.net.MalformedURLException -> L59
                vUK9P3.vj.teUXU7.uGmoy8.jUriV5 r2 = r2.selectedBank     // Catch: java.net.MalformedURLException -> L59
                java.lang.String r1 = r1.toJson(r2)     // Catch: java.net.MalformedURLException -> L59
                r4.putExtra(r0, r1)     // Catch: java.net.MalformedURLException -> L59
                java.lang.String r0 = "dragonpay_reference"
                com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.net.MalformedURLException -> L59
                r1.<init>()     // Catch: java.net.MalformedURLException -> L59
                vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r2 = r3.this$0     // Catch: java.net.MalformedURLException -> L59
                vUK9P3.vj.teUXU7.uGmoy8.qJEkd6 r2 = r2.dragonpayReference     // Catch: java.net.MalformedURLException -> L59
                java.lang.String r1 = r1.toJson(r2)     // Catch: java.net.MalformedURLException -> L59
                r4.putExtra(r0, r1)     // Catch: java.net.MalformedURLException -> L59
                java.lang.String r0 = "dragonpay_postback_url"
                r4.putExtra(r0, r5)     // Catch: java.net.MalformedURLException -> L59
                vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r5 = r3.this$0     // Catch: java.net.MalformedURLException -> L59
                r5.startActivity(r4)     // Catch: java.net.MalformedURLException -> L59
                return
            L59:
                r4 = move-exception
                r4.printStackTrace()
            L5d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.knLO86.onPageFinished(android.webkit.WebView, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(android.webkit.WebView r2, android.webkit.SslErrorHandler r3, android.net.http.SslError r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r4.getPrimaryError()
                if (r2 == 0) goto L30
                r4 = 1
                if (r2 == r4) goto L29
                r4 = 2
                if (r2 == r4) goto L22
                r4 = 3
                if (r2 == r4) goto L1b
                java.lang.String r2 = "DDeJH"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                goto L36
            L1b:
                java.lang.String r2 = "DDeJK"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                goto L36
            L22:
                java.lang.String r2 = "DDeJJ"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                goto L36
            L29:
                java.lang.String r2 = "DDeJ4"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
                goto L36
            L30:
                java.lang.String r2 = "DDeJw"
                java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            L36:
                java.lang.String r4 = "DDeJ1"
                java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
                java.lang.String r2 = r2.concat(r4)
                androidx.appcompat.app.AlertDialog$Builder r4 = new androidx.appcompat.app.AlertDialog$Builder
                vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r0 = r1.this$0
                android.content.Context r0 = vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.access$100(r0)
                r4.<init>(r0)
                java.lang.String r0 = "DDeJR"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                r4.setTitle(r0)
                r4.setMessage(r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8$knLO86$1 r2 = new vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8$knLO86$1
                r2.<init>(r1, r3)
                java.lang.String r0 = "DDeJW"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                r4.setPositiveButton(r0, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8$knLO86$2 r2 = new vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8$knLO86$2
                r2.<init>(r1, r3)
                java.lang.String r3 = "DDeJU"
                java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
                r4.setNegativeButton(r3, r2)
                androidx.appcompat.app.AlertDialog r2 = r4.create()
                r2.show()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.knLO86.onReceivedSslError(android.webkit.WebView, android.webkit.SslErrorHandler, android.net.http.SslError):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(android.webkit.WebView r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r2 = r1.this$0
                T extends androidx.databinding.ViewDataBinding r2 = r2.mBinding
                vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1) r2
                android.webkit.WebView r2 = r2.webPortal
                r2.loadUrl(r3)
                r1.lastUrl = r3
                r2 = 1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.knLO86.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public iuYej8() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.content.Context access$100(vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r1 = r1.mContext
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8):android.content.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initIntent() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r0 = r0.getMobile()
            r2.mobileNumber = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r0 = r0.getEmail()
            r2.email = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeeL"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.jUriV5> r1 = vUK9P3.vj.teUXU7.uGmoy8.jUriV5.class
            java.lang.Object r0 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.jUriV5 r0 = (vUK9P3.vj.teUXU7.uGmoy8.jUriV5) r0
            r2.selectedBank = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeet"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.amount = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeex"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.qJEkd6> r1 = vUK9P3.vj.teUXU7.uGmoy8.qJEkd6.class
            java.lang.Object r0 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.qJEkd6 r0 = (vUK9P3.vj.teUXU7.uGmoy8.qJEkd6) r0
            r2.dragonpayReference = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.initIntent():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void lNRRb5() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void loadData() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1) r0
            android.webkit.WebView r0 = r0.webPortal
            android.webkit.WebSettings r0 = r0.getSettings()
            r1 = 1
            r0.setJavaScriptEnabled(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1) r0
            android.webkit.WebView r0 = r0.webPortal
            vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8$knLO86 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8$knLO86
            r2 = 0
            r1.<init>(r3, r2)
            r0.setWebViewClient(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.zDDvo1) r0
            android.webkit.WebView r0 = r0.webPortal
            vUK9P3.vj.teUXU7.uGmoy8.qJEkd6 r1 = r3.dragonpayReference
            vUK9P3.vj.teUXU7.uGmoy8.qJEkd6$auuyH7 r1 = r1.getDragonpayResponse()
            java.lang.String r1 = r1.getMessage()
            r0.loadUrl(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.loadData():void");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zWJ8xt1 = jcUT21.wJ8xt1(motionEvent);
        return !zWJ8xt1 ? super.dispatchTouchEvent(motionEvent) : zWJ8xt1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1
    protected int getLayoutId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131492957(0x7f0c005d, float:1.860938E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnClickListener
    public void onClick(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3.getId()
            r0 = 2131296382(0x7f09007e, float:1.821068E38)
            if (r3 == r0) goto L29
            r0 = 2131296456(0x7f0900c8, float:1.821083E38)
            if (r3 == r0) goto L14
            goto L2c
        L14:
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.getApplicationContext()
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05.class
            r3.<init>(r0, r1)
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            android.content.Intent r3 = r3.setFlags(r0)
            r2.startActivity(r3)
            goto L2c
        L29:
            r2.finish()
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle r2) {
        /*
            r1 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.opRe27(r1, r2)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            r1.initIntent()
            super.onCreate(r2)
            r1.loadData()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iuYej8.onCreate(android.os.Bundle):void");
    }

    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        yUUEw2.bOR6l3(this);
        super.onDestroy();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        yUUEw2.sOWpc8(this);
        super.onPause();
    }

    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        yUUEw2.cCriL3(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zDBRgU4 = jcUT21.dBRgU4(motionEvent);
        return !zDBRgU4 ? super.onTouchEvent(motionEvent) : zDBRgU4;
    }
}
