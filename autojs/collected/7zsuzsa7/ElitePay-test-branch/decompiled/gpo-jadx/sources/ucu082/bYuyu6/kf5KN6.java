package ucu082.bYuyu6;

import android.content.Context;
import java.util.Set;
import mx_com.mixpanel.android.mpmetrics.MixpanelAPI;

/* JADX INFO: loaded from: classes3.dex */
public class kf5KN6 {
    private static Context context;
    private static final Set<jhWjo8> eventTrackingModifierSet;
    private static MixpanelAPI mixpanelAPIInstance;
    private static String serverAppToken;
    private static String serverFusedAppToken;
    private static String serverName;
    private static String trackingIdentity;
    private static String trackingToken;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            ucu082.bYuyu6.kf5KN6.trackingIdentity = r0
            ucu082.bYuyu6.kf5KN6.trackingToken = r0
            ucu082.bYuyu6.kf5KN6.serverAppToken = r0
            ucu082.bYuyu6.kf5KN6.serverName = r0
            ucu082.bYuyu6.kf5KN6.serverFusedAppToken = r0
            ucu082.bYuyu6.kf5KN6.mixpanelAPIInstance = r0
            ucu082.bYuyu6.kf5KN6.context = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            ucu082.bYuyu6.kf5KN6.eventTrackingModifierSet = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public kf5KN6() {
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
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.String cP2Ug0() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DnJ7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.cP2Ug0():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void fEWiR3(ucu082.bYuyu6.jhWjo8 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L8
            return
        L8:
            java.util.Set<ucu082.bYuyu6.jhWjo8> r0 = ucu082.bYuyu6.kf5KN6.eventTrackingModifierSet
            monitor-enter(r0)
            java.util.Set<ucu082.bYuyu6.jhWjo8> r1 = ucu082.bYuyu6.kf5KN6.eventTrackingModifierSet     // Catch: java.lang.Throwable -> L12
            r1.add(r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.fEWiR3(ucu082.bYuyu6.jhWjo8):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void flush() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            mx_com.mixpanel.android.mpmetrics.MixpanelAPI r0 = ucu082.bYuyu6.kf5KN6.mixpanelAPIInstance
            if (r0 != 0) goto La
            return
        La:
            mx_com.mixpanel.android.mpmetrics.MixpanelAPI r0 = ucu082.bYuyu6.kf5KN6.mixpanelAPIInstance
            r0.flush()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.flush():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void identify(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            mx_com.mixpanel.android.mpmetrics.MixpanelAPI r0 = ucu082.bYuyu6.kf5KN6.mixpanelAPIInstance
            if (r0 != 0) goto La
            return
        La:
            mx_com.mixpanel.android.mpmetrics.MixpanelAPI r0 = ucu082.bYuyu6.kf5KN6.mixpanelAPIInstance
            r0.identify(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.identify(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void init(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            ucu082.bYuyu6.kf5KN6.trackingIdentity = r1
            ucu082.bYuyu6.kf5KN6.trackingToken = r2
            ucu082.bYuyu6.kf5KN6.serverAppToken = r3
            ucu082.bYuyu6.kf5KN6.serverName = r4
            ucu082.bYuyu6.kf5KN6.serverFusedAppToken = r5
            android.content.Context r1 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            ucu082.bYuyu6.kf5KN6.context = r1
            javax.net.ssl.SSLSocketFactory r1 = ucu082.jFUJo4.sM8wp0.oVnAu3()
            if (r1 != 0) goto L25
            java.lang.String r1 = "DnJ8"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            ucu082.bbvhp7.zQOAa7.uJvvk4.aNpOl9(r1)
            return
        L25:
            android.content.Context r3 = ucu082.bYuyu6.kf5KN6.context
            mx_com.mixpanel.android.mpmetrics.MPConfig r3 = mx_com.mixpanel.android.mpmetrics.MPConfig.getInstance(r3)
            r3.setSSLSocketFactory(r1)
            java.lang.String r1 = cP2Ug0()
            java.lang.String r4 = "DnJe"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r1 = ucu082.bbvhp7.zQOAa7.o30I09.getString(r1, r4)
            boolean r4 = ucu082.bbvhp7.zQOAa7.uaaz46.isNullOrEmpty(r1)
            if (r4 != 0) goto L45
            r3.setServerURL(r1)
        L45:
            android.content.Context r1 = ucu082.bYuyu6.kf5KN6.context
            r3 = 0
            mx_com.mixpanel.android.mpmetrics.MixpanelAPI r1 = mx_com.mixpanel.android.mpmetrics.MixpanelAPI.getInstance(r1, r2, r3)
            ucu082.bYuyu6.kf5KN6.mixpanelAPIInstance = r1
            android.content.Context r1 = ucu082.bYuyu6.kf5KN6.context
            ucu082.gfVIM4.ayVf83.register(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.init(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void k3cP51(java.lang.String r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> Le
            r0.<init>(r2)     // Catch: org.json.JSONException -> Le
            rk6vc2(r1, r0)     // Catch: org.json.JSONException -> Le
            goto Lf
        Le:
            r1 = move-exception
        Lf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.k3cP51(java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void rk6vc2(java.lang.String r3, org.json.JSONObject r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = ucu082.bYuyu6.kf5KN6.trackingIdentity
            if (r0 == 0) goto L9c
            java.lang.String r0 = ucu082.bYuyu6.kf5KN6.trackingToken
            if (r0 != 0) goto Lf
            goto L9c
        Lf:
            java.lang.String r0 = ucu082.bYuyu6.kf5KN6.trackingIdentity     // Catch: java.lang.Exception -> L96
            identify(r0)     // Catch: java.lang.Exception -> L96
            if (r4 != 0) goto L1b
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L96
            r4.<init>()     // Catch: java.lang.Exception -> L96
        L1b:
            java.lang.String r0 = "deviceID"
            java.lang.String r0 = r4.optString(r0)     // Catch: java.lang.Exception -> L96
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Exception -> L96
            if (r1 != 0) goto L2f
            java.lang.String r1 = "no data"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto L38
        L2f:
            java.lang.String r0 = ucu082.bbvhp7.zQOAa7.aRZ8t5.zDmyZ5()     // Catch: java.lang.Exception -> L96
            java.lang.String r1 = "deviceID"
            r4.put(r1, r0)     // Catch: java.lang.Exception -> L96
        L38:
            java.lang.String r0 = "Application"
            android.content.Context r1 = ucu082.bYuyu6.kf5KN6.context     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            android.content.Context r1 = r1.getApplicationContext()     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            java.lang.String r1 = r1.getPackageName()     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            java.lang.String r0 = "Identity"
            java.lang.String r1 = ucu082.bYuyu6.kf5KN6.trackingIdentity     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            java.lang.String r0 = "Appdome fusion app token"
            java.lang.String r1 = ucu082.bYuyu6.kf5KN6.serverAppToken     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            java.lang.String r0 = "Appdome fusion server name"
            java.lang.String r1 = ucu082.bYuyu6.kf5KN6.serverName     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            java.lang.String r0 = "Appdome fusion fused app token"
            java.lang.String r1 = ucu082.bYuyu6.kf5KN6.serverFusedAppToken     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            java.lang.String r0 = "isRunningInForeground"
            java.lang.Boolean r1 = ubBoj1()     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            java.lang.String r1 = r1.toString()     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            java.util.Set<ucu082.bYuyu6.jhWjo8> r0 = ucu082.bYuyu6.kf5KN6.eventTrackingModifierSet     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            monitor-enter(r0)     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
            java.util.Set<ucu082.bYuyu6.jhWjo8> r1 = ucu082.bYuyu6.kf5KN6.eventTrackingModifierSet     // Catch: java.lang.Throwable -> L8b
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L8b
        L79:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L89
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L8b
            ucu082.bYuyu6.jhWjo8 r2 = (ucu082.bYuyu6.jhWjo8) r2     // Catch: java.lang.Throwable -> L8b
            r2.updateEventDetails(r4)     // Catch: java.lang.Throwable -> L8b
            goto L79
        L89:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8b
            goto L8f
        L8b:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8b
            throw r1     // Catch: org.json.JSONException -> L8e java.lang.Exception -> L96
        L8e:
            r0 = move-exception
        L8f:
            track(r3, r4)     // Catch: java.lang.Exception -> L96
            flush()     // Catch: java.lang.Exception -> L96
            goto L9b
        L96:
            r3 = move-exception
            r4 = 0
            ucu082.bbvhp7.zQOAa7.eA3r66.eq9dz1(r3, r4)
        L9b:
            return
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.rk6vc2(java.lang.String, org.json.JSONObject):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void track(java.lang.String r1, org.json.JSONObject r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            mx_com.mixpanel.android.mpmetrics.MixpanelAPI r0 = ucu082.bYuyu6.kf5KN6.mixpanelAPIInstance
            if (r0 != 0) goto La
            return
        La:
            mx_com.mixpanel.android.mpmetrics.MixpanelAPI r0 = ucu082.bYuyu6.kf5KN6.mixpanelAPIInstance
            r0.track(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.track(java.lang.String, org.json.JSONObject):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Boolean ubBoj1() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = ucu082.bbvhp7.ptVfJ6.eFVkT6.get()
            java.lang.String r1 = "DnJm"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.Object r1 = r0.getSystemService(r1)
            android.app.KeyguardManager r1 = (android.app.KeyguardManager) r1
            boolean r1 = r1.isKeyguardLocked()
            r2 = 0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
            if (r1 == 0) goto L21
            return r3
        L21:
            int r1 = android.os.Process.myPid()
            java.lang.String r4 = "DnJI"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.Object r0 = r0.getSystemService(r4)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            java.util.List r0 = r0.getRunningAppProcesses()
            if (r0 == 0) goto L59
            java.util.Iterator r0 = r0.iterator()
        L3b:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L58
            java.lang.Object r4 = r0.next()
            android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4
            int r5 = r4.pid
            if (r5 != r1) goto L57
            int r0 = r4.importance
            r1 = 100
            if (r0 != r1) goto L52
            r2 = 1
        L52:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L57:
            goto L3b
        L58:
            return r3
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ucu082.bYuyu6.kf5KN6.ubBoj1():java.lang.Boolean");
    }
}
