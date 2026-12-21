package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.signin.SignInOptions;
import java.util.ArrayList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zabe extends GoogleApiClient implements zabz {
    final Queue<BaseImplementation.ApiMethodImpl<?, ?>> zaa;
    zabx zab;
    final Map<Api.AnyClientKey<?>, Api.Client> zac;
    Set<Scope> zad;
    final ClientSettings zae;
    final Map<Api<?>, Boolean> zaf;
    final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> zag;
    Set<zada> zah;
    final zadc zai;
    private final Lock zaj;
    private final com.google.android.gms.common.internal.zak zak;
    private zaca zal;
    private final int zam;
    private final Context zan;
    private final Looper zao;
    private volatile boolean zap;
    private long zaq;
    private long zar;
    private final zabc zas;
    private final GoogleApiAvailability zat;
    private final ListenerHolders zau;
    private final ArrayList<zat> zav;
    private Integer zaw;
    private final com.google.android.gms.common.internal.zaj zax;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zabe(android.content.Context r7, java.util.concurrent.locks.Lock r8, android.os.Looper r9, com.google.android.gms.common.internal.ClientSettings r10, com.google.android.gms.common.GoogleApiAvailability r11, com.google.android.gms.common.api.Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, com.google.android.gms.signin.SignInOptions> r12, java.util.Map<com.google.android.gms.common.api.Api<?>, java.lang.Boolean> r13, java.util.List<com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks> r14, java.util.List<com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener> r15, java.util.Map<com.google.android.gms.common.api.Api.AnyClientKey<?>, com.google.android.gms.common.api.Api.Client> r16, int r17, int r18, java.util.ArrayList<com.google.android.gms.common.api.internal.zat> r19) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r6
            r1 = r9
            r2 = r17
            r6.<init>()
            r3 = 0
            r0.zal = r3
            java.util.LinkedList r4 = new java.util.LinkedList
            r4.<init>()
            r0.zaa = r4
            r4 = 1
            boolean r5 = com.google.android.gms.common.util.ClientLibraryUtils.isPackageSide()
            if (r4 == r5) goto L21
            r4 = 120000(0x1d4c0, double:5.9288E-319)
            goto L23
        L21:
            r4 = 10000(0x2710, double:4.9407E-320)
        L23:
            r0.zaq = r4
            r4 = 5000(0x1388, double:2.4703E-320)
            r0.zar = r4
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            r0.zad = r4
            com.google.android.gms.common.api.internal.ListenerHolders r4 = new com.google.android.gms.common.api.internal.ListenerHolders
            r4.<init>()
            r0.zau = r4
            r0.zaw = r3
            r0.zah = r3
            com.google.android.gms.common.api.internal.zaay r3 = new com.google.android.gms.common.api.internal.zaay
            r3.<init>(r6)
            r0.zax = r3
            r4 = r7
            r0.zan = r4
            r4 = r8
            r0.zaj = r4
            com.google.android.gms.common.internal.zak r4 = new com.google.android.gms.common.internal.zak
            r4.<init>(r9, r3)
            r0.zak = r4
            r0.zao = r1
            com.google.android.gms.common.api.internal.zabc r3 = new com.google.android.gms.common.api.internal.zabc
            r3.<init>(r6, r9)
            r0.zas = r3
            r1 = r11
            r0.zat = r1
            r0.zam = r2
            if (r2 < 0) goto L65
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            r0.zaw = r1
        L65:
            r1 = r13
            r0.zaf = r1
            r1 = r16
            r0.zac = r1
            r1 = r19
            r0.zav = r1
            com.google.android.gms.common.api.internal.zadc r1 = new com.google.android.gms.common.api.internal.zadc
            r1.<init>()
            r0.zai = r1
            java.util.Iterator r1 = r14.iterator()
        L7b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8d
            java.lang.Object r2 = r1.next()
            com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks r2 = (com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks) r2
            com.google.android.gms.common.internal.zak r3 = r0.zak
            r3.zaf(r2)
            goto L7b
        L8d:
            java.util.Iterator r1 = r15.iterator()
        L91:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La3
            java.lang.Object r2 = r1.next()
            com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener r2 = (com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener) r2
            com.google.android.gms.common.internal.zak r3 = r0.zak
            r3.zag(r2)
            goto L91
        La3:
            r2 = r10
            r0.zae = r2
            r1 = r12
            r0.zag = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.<init>(android.content.Context, java.util.concurrent.locks.Lock, android.os.Looper, com.google.android.gms.common.internal.ClientSettings, com.google.android.gms.common.GoogleApiAvailability, com.google.android.gms.common.api.Api$AbstractClientBuilder, java.util.Map, java.util.List, java.util.List, java.util.Map, int, int, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int zad(java.lang.Iterable<com.google.android.gms.common.api.Api.Client> r4, boolean r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
            r1 = r0
        Lb:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L22
            java.lang.Object r2 = r4.next()
            com.google.android.gms.common.api.Api$Client r2 = (com.google.android.gms.common.api.Api.Client) r2
            boolean r3 = r2.requiresSignIn()
            r0 = r0 | r3
            boolean r2 = r2.providesSignIn()
            r1 = r1 | r2
            goto Lb
        L22:
            if (r0 == 0) goto L2c
            if (r1 == 0) goto L2a
            if (r5 == 0) goto L2a
            r4 = 2
            return r4
        L2a:
            r4 = 1
            return r4
        L2c:
            r4 = 3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zad(java.lang.Iterable, boolean):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ android.content.Context zae(com.google.android.gms.common.api.internal.zabe r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r1 = r1.zan
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zae(com.google.android.gms.common.api.internal.zabe):android.content.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String zag(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r1 == r0) goto L17
            r0 = 2
            if (r1 == r0) goto L14
            r0 = 3
            if (r1 == r0) goto L11
            java.lang.String r1 = "UNKNOWN"
            return r1
        L11:
            java.lang.String r1 = "SIGN_IN_MODE_NONE"
            return r1
        L14:
            java.lang.String r1 = "SIGN_IN_MODE_OPTIONAL"
            return r1
        L17:
            java.lang.String r1 = "SIGN_IN_MODE_REQUIRED"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zag(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ void zah(com.google.android.gms.common.api.internal.zabe r1, com.google.android.gms.common.api.GoogleApiClient r2, com.google.android.gms.common.api.internal.StatusPendingResult r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 1
            r1.zam(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zah(com.google.android.gms.common.api.internal.zabe, com.google.android.gms.common.api.GoogleApiClient, com.google.android.gms.common.api.internal.StatusPendingResult, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ void zai(com.google.android.gms.common.api.internal.zabe r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.Lock r0 = r1.zaj
            r0.lock()
            boolean r0 = r1.zap     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L11
            r1.zan()     // Catch: java.lang.Throwable -> L17
        L11:
            java.util.concurrent.locks.Lock r1 = r1.zaj
            r1.unlock()
            return
        L17:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r1.zaj
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zai(com.google.android.gms.common.api.internal.zabe):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ void zaj(com.google.android.gms.common.api.internal.zabe r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.Lock r0 = r1.zaj
            r0.lock()
            boolean r0 = r1.zak()     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L13
            r1.zan()     // Catch: java.lang.Throwable -> L19
        L13:
            java.util.concurrent.locks.Lock r1 = r1.zaj
            r1.unlock()
            return
        L19:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r1.zaj
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zaj(com.google.android.gms.common.api.internal.zabe):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zal(int r13) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zal(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zam(com.google.android.gms.common.api.GoogleApiClient r3, com.google.android.gms.common.api.internal.StatusPendingResult r4, boolean r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.service.zae r0 = com.google.android.gms.common.internal.service.Common.zaa
            com.google.android.gms.common.api.PendingResult r0 = r0.zaa(r3)
            com.google.android.gms.common.api.internal.zabb r1 = new com.google.android.gms.common.api.internal.zabb
            r1.<init>(r2, r4, r5, r3)
            r0.setResultCallback(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zam(com.google.android.gms.common.api.GoogleApiClient, com.google.android.gms.common.api.internal.StatusPendingResult, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zan() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zak r0 = r1.zak
            r0.zab()
            com.google.android.gms.common.api.internal.zaca r0 = r1.zal
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            com.google.android.gms.common.api.internal.zaca r0 = (com.google.android.gms.common.api.internal.zaca) r0
            r0.zaq()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zan():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final com.google.android.gms.common.ConnectionResult blockingConnect() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L13
            r0 = r2
            goto L14
        L13:
            r0 = r3
        L14:
            java.lang.String r1 = "blockingConnect must not be called on the UI thread"
            com.google.android.gms.common.internal.Preconditions.checkState(r0, r1)
            java.util.concurrent.locks.Lock r0 = r4.zaj
            r0.lock()
            int r0 = r4.zam     // Catch: java.lang.Throwable -> L78
            if (r0 < 0) goto L2e
            java.lang.Integer r0 = r4.zaw     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L27
            goto L28
        L27:
            r2 = r3
        L28:
            java.lang.String r0 = "Sign-in mode should have been set explicitly by auto-manage."
            com.google.android.gms.common.internal.Preconditions.checkState(r2, r0)     // Catch: java.lang.Throwable -> L78
            goto L4a
        L2e:
            java.lang.Integer r0 = r4.zaw     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto L43
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r0 = r4.zac     // Catch: java.lang.Throwable -> L78
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L78
            int r0 = zad(r0, r3)     // Catch: java.lang.Throwable -> L78
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L78
            r4.zaw = r0     // Catch: java.lang.Throwable -> L78
            goto L4a
        L43:
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L78
            r1 = 2
            if (r0 == r1) goto L70
        L4a:
            java.lang.Integer r0 = r4.zaw     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L78
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L78
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L78
            r4.zal(r0)     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.internal.zak r0 = r4.zak     // Catch: java.lang.Throwable -> L78
            r0.zab()     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.api.internal.zaca r0 = r4.zal     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.api.internal.zaca r0 = (com.google.android.gms.common.api.internal.zaca) r0     // Catch: java.lang.Throwable -> L78
            com.google.android.gms.common.ConnectionResult r0 = r0.zab()     // Catch: java.lang.Throwable -> L78
            java.util.concurrent.locks.Lock r1 = r4.zaj
            r1.unlock()
            return r0
        L70:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = "Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L78
            throw r0     // Catch: java.lang.Throwable -> L78
        L78:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r4.zaj
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.blockingConnect():com.google.android.gms.common.ConnectionResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final com.google.android.gms.common.api.PendingResult<com.google.android.gms.common.api.Status> clearDefaultAccountAndReconnect() {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r6.isConnected()
            java.lang.String r1 = "GoogleApiClient is not connected yet."
            com.google.android.gms.common.internal.Preconditions.checkState(r0, r1)
            java.lang.Integer r0 = r6.zaw
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1d
            int r0 = r0.intValue()
            r3 = 2
            if (r0 == r3) goto L1c
            goto L1d
        L1c:
            r2 = r1
        L1d:
            java.lang.String r0 = "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API"
            com.google.android.gms.common.internal.Preconditions.checkState(r2, r0)
            com.google.android.gms.common.api.internal.StatusPendingResult r0 = new com.google.android.gms.common.api.internal.StatusPendingResult
            r0.<init>(r6)
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r2 = r6.zac
            com.google.android.gms.common.api.Api$ClientKey<com.google.android.gms.common.internal.service.zah> r3 = com.google.android.gms.common.internal.service.Common.CLIENT_KEY
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L35
            r6.zam(r6, r0, r1)
            goto L65
        L35:
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
            com.google.android.gms.common.api.internal.zaaz r2 = new com.google.android.gms.common.api.internal.zaaz
            r2.<init>(r6, r1, r0)
            com.google.android.gms.common.api.internal.zaba r3 = new com.google.android.gms.common.api.internal.zaba
            r3.<init>(r6, r0)
            com.google.android.gms.common.api.GoogleApiClient$Builder r4 = new com.google.android.gms.common.api.GoogleApiClient$Builder
            android.content.Context r5 = r6.zan
            r4.<init>(r5)
            com.google.android.gms.common.api.Api<com.google.android.gms.common.api.Api$ApiOptions$NoOptions> r5 = com.google.android.gms.common.internal.service.Common.API
            r4.addApi(r5)
            r4.addConnectionCallbacks(r2)
            r4.addOnConnectionFailedListener(r3)
            com.google.android.gms.common.api.internal.zabc r2 = r6.zas
            r4.setHandler(r2)
            com.google.android.gms.common.api.GoogleApiClient r2 = r4.build()
            r1.set(r2)
            r2.connect()
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.clearDefaultAccountAndReconnect():com.google.android.gms.common.api.PendingResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void connect() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.Lock r0 = r5.zaj
            r0.lock()
            int r0 = r5.zam     // Catch: java.lang.Throwable -> L8c
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 < 0) goto L1e
            java.lang.Integer r0 = r5.zaw     // Catch: java.lang.Throwable -> L8c
            if (r0 == 0) goto L17
            r0 = r3
            goto L18
        L17:
            r0 = r2
        L18:
            java.lang.String r4 = "Sign-in mode should have been set explicitly by auto-manage."
            com.google.android.gms.common.internal.Preconditions.checkState(r0, r4)     // Catch: java.lang.Throwable -> L8c
            goto L39
        L1e:
            java.lang.Integer r0 = r5.zaw     // Catch: java.lang.Throwable -> L8c
            if (r0 != 0) goto L33
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r0 = r5.zac     // Catch: java.lang.Throwable -> L8c
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L8c
            int r0 = zad(r0, r2)     // Catch: java.lang.Throwable -> L8c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L8c
            r5.zaw = r0     // Catch: java.lang.Throwable -> L8c
            goto L39
        L33:
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L8c
            if (r0 == r1) goto L84
        L39:
            java.lang.Integer r0 = r5.zaw     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L8c
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L8c
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L8c
            java.util.concurrent.locks.Lock r4 = r5.zaj     // Catch: java.lang.Throwable -> L8c
            r4.lock()     // Catch: java.lang.Throwable -> L8c
            r4 = 3
            if (r0 == r4) goto L54
            if (r0 == r3) goto L54
            if (r0 != r1) goto L52
            goto L55
        L52:
            r1 = r0
            goto L56
        L54:
            r1 = r0
        L55:
            r2 = r3
        L56:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7d
            r3 = 33
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = "Illegal sign-in mode: "
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            r0.append(r1)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L7d
            com.google.android.gms.common.internal.Preconditions.checkArgument(r2, r0)     // Catch: java.lang.Throwable -> L7d
            r5.zal(r1)     // Catch: java.lang.Throwable -> L7d
            r5.zan()     // Catch: java.lang.Throwable -> L7d
            java.util.concurrent.locks.Lock r0 = r5.zaj     // Catch: java.lang.Throwable -> L8c
            r0.unlock()     // Catch: java.lang.Throwable -> L8c
            java.util.concurrent.locks.Lock r0 = r5.zaj
            r0.unlock()
            return
        L7d:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r5.zaj     // Catch: java.lang.Throwable -> L8c
            r1.unlock()     // Catch: java.lang.Throwable -> L8c
            throw r0     // Catch: java.lang.Throwable -> L8c
        L84:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L8c
            java.lang.String r1 = "Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L8c
            throw r0     // Catch: java.lang.Throwable -> L8c
        L8c:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r5.zaj
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.connect():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void disconnect() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.Lock r0 = r3.zaj
            r0.lock()
            com.google.android.gms.common.api.internal.zadc r0 = r3.zai     // Catch: java.lang.Throwable -> L4f
            r0.zab()     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.common.api.internal.zaca r0 = r3.zal     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L16
            r0.zar()     // Catch: java.lang.Throwable -> L4f
        L16:
            com.google.android.gms.common.api.internal.ListenerHolders r0 = r3.zau     // Catch: java.lang.Throwable -> L4f
            r0.zab()     // Catch: java.lang.Throwable -> L4f
            java.util.Queue<com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl<?, ?>> r0 = r3.zaa     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L4f
        L21:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L35
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl r1 = (com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl) r1     // Catch: java.lang.Throwable -> L4f
            r2 = 0
            r1.zan(r2)     // Catch: java.lang.Throwable -> L4f
            r1.cancel()     // Catch: java.lang.Throwable -> L4f
            goto L21
        L35:
            java.util.Queue<com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl<?, ?>> r0 = r3.zaa     // Catch: java.lang.Throwable -> L4f
            r0.clear()     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.common.api.internal.zaca r0 = r3.zal     // Catch: java.lang.Throwable -> L4f
            if (r0 != 0) goto L44
            java.util.concurrent.locks.Lock r0 = r3.zaj
        L40:
            r0.unlock()
            return
        L44:
            r3.zak()     // Catch: java.lang.Throwable -> L4f
            com.google.android.gms.common.internal.zak r0 = r3.zak     // Catch: java.lang.Throwable -> L4f
            r0.zaa()     // Catch: java.lang.Throwable -> L4f
            java.util.concurrent.locks.Lock r0 = r3.zaj
            goto L40
        L4f:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r3.zaj
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.disconnect():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void dump(java.lang.String r3, java.io.FileDescriptor r4, java.io.PrintWriter r5, java.lang.String[] r6) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.PrintWriter r0 = r5.append(r3)
            java.lang.String r1 = "mContext="
            java.io.PrintWriter r0 = r0.append(r1)
            android.content.Context r1 = r2.zan
            r0.println(r1)
            java.io.PrintWriter r0 = r5.append(r3)
            java.lang.String r1 = "mResuming="
            java.io.PrintWriter r0 = r0.append(r1)
            boolean r1 = r2.zap
            r0.print(r1)
            java.lang.String r0 = " mWorkQueue.size()="
            java.io.PrintWriter r0 = r5.append(r0)
            java.util.Queue<com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl<?, ?>> r1 = r2.zaa
            int r1 = r1.size()
            r0.print(r1)
            com.google.android.gms.common.api.internal.zadc r0 = r2.zai
            java.lang.String r1 = " mUnconsumedApiCalls.size()="
            java.io.PrintWriter r1 = r5.append(r1)
            java.util.Set<com.google.android.gms.common.api.internal.BasePendingResult<?>> r0 = r0.zab
            int r0 = r0.size()
            r1.println(r0)
            com.google.android.gms.common.api.internal.zaca r0 = r2.zal
            if (r0 == 0) goto L4a
            r0.zas(r3, r4, r5, r6)
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <A extends com.google.android.gms.common.api.Api.AnyClient, R extends com.google.android.gms.common.api.Result, T extends com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.Api r0 = r5.getApi()
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r1 = r4.zac
            com.google.android.gms.common.api.Api$AnyClientKey r2 = r5.getClientKey()
            boolean r1 = r1.containsKey(r2)
            if (r0 == 0) goto L1a
            java.lang.String r0 = r0.zad()
            goto L1c
        L1a:
            java.lang.String r0 = "the API"
        L1c:
            java.lang.String r2 = java.lang.String.valueOf(r0)
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 65
            r3.<init>(r2)
            java.lang.String r2 = "GoogleApiClient is not configured to use "
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = " required for this call."
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.google.android.gms.common.internal.Preconditions.checkArgument(r1, r0)
            java.util.concurrent.locks.Lock r0 = r4.zaj
            r0.lock()
            com.google.android.gms.common.api.internal.zaca r0 = r4.zal     // Catch: java.lang.Throwable -> L5a
            if (r0 != 0) goto L53
            java.util.Queue<com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl<?, ?>> r0 = r4.zaa     // Catch: java.lang.Throwable -> L5a
            r0.add(r5)     // Catch: java.lang.Throwable -> L5a
            java.util.concurrent.locks.Lock r0 = r4.zaj
        L4f:
            r0.unlock()
            return r5
        L53:
            com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl r5 = r0.zae(r5)     // Catch: java.lang.Throwable -> L5a
            java.util.concurrent.locks.Lock r0 = r4.zaj
            goto L4f
        L5a:
            r5 = move-exception
            java.util.concurrent.locks.Lock r0 = r4.zaj
            r0.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.enqueue(com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl):com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <A extends com.google.android.gms.common.api.Api.AnyClient, T extends com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl<? extends com.google.android.gms.common.api.Result, A>> T execute(T r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.Api r0 = r5.getApi()
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r1 = r4.zac
            com.google.android.gms.common.api.Api$AnyClientKey r2 = r5.getClientKey()
            boolean r1 = r1.containsKey(r2)
            if (r0 == 0) goto L1a
            java.lang.String r0 = r0.zad()
            goto L1c
        L1a:
            java.lang.String r0 = "the API"
        L1c:
            java.lang.String r2 = java.lang.String.valueOf(r0)
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 65
            r3.<init>(r2)
            java.lang.String r2 = "GoogleApiClient is not configured to use "
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = " required for this call."
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.google.android.gms.common.internal.Preconditions.checkArgument(r1, r0)
            java.util.concurrent.locks.Lock r0 = r4.zaj
            r0.lock()
            com.google.android.gms.common.api.internal.zaca r0 = r4.zal     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L79
            boolean r1 = r4.zap     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L72
            java.util.Queue<com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl<?, ?>> r0 = r4.zaa     // Catch: java.lang.Throwable -> L81
            r0.add(r5)     // Catch: java.lang.Throwable -> L81
        L51:
            java.util.Queue<com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl<?, ?>> r0 = r4.zaa     // Catch: java.lang.Throwable -> L81
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L81
            if (r0 != 0) goto L6c
            java.util.Queue<com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl<?, ?>> r0 = r4.zaa     // Catch: java.lang.Throwable -> L81
            java.lang.Object r0 = r0.remove()     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl r0 = (com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl) r0     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.common.api.internal.zadc r1 = r4.zai     // Catch: java.lang.Throwable -> L81
            r1.zaa(r0)     // Catch: java.lang.Throwable -> L81
            com.google.android.gms.common.api.Status r1 = com.google.android.gms.common.api.Status.RESULT_INTERNAL_ERROR     // Catch: java.lang.Throwable -> L81
            r0.setFailedResult(r1)     // Catch: java.lang.Throwable -> L81
            goto L51
        L6c:
            java.util.concurrent.locks.Lock r0 = r4.zaj
        L6e:
            r0.unlock()
            return r5
        L72:
            com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl r5 = r0.zaf(r5)     // Catch: java.lang.Throwable -> L81
            java.util.concurrent.locks.Lock r0 = r4.zaj
            goto L6e
        L79:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "GoogleApiClient is not connected yet."
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L81
            throw r5     // Catch: java.lang.Throwable -> L81
        L81:
            r5 = move-exception
            java.util.concurrent.locks.Lock r0 = r4.zaj
            r0.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.execute(com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl):com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <C extends com.google.android.gms.common.api.Api.Client> C getClient(com.google.android.gms.common.api.Api.AnyClientKey<C> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r0 = r1.zac
            java.lang.Object r2 = r0.get(r2)
            com.google.android.gms.common.api.Api$Client r2 = (com.google.android.gms.common.api.Api.Client) r2
            java.lang.String r0 = "Appropriate Api was not requested."
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.getClient(com.google.android.gms.common.api.Api$AnyClientKey):com.google.android.gms.common.api.Api$Client");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final com.google.android.gms.common.ConnectionResult getConnectionResult(com.google.android.gms.common.api.Api<?> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "GoogleApiClientImpl"
            java.util.concurrent.locks.Lock r1 = r3.zaj
            r1.lock()
            boolean r1 = r3.isConnected()     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L1f
            boolean r1 = r3.zap     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L17
            goto L1f
        L17:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = "Cannot invoke getConnectionResult unless GoogleApiClient is connected"
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L87
            throw r4     // Catch: java.lang.Throwable -> L87
        L1f:
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r1 = r3.zac     // Catch: java.lang.Throwable -> L87
            com.google.android.gms.common.api.Api$AnyClientKey r2 = r4.zab()     // Catch: java.lang.Throwable -> L87
            boolean r1 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L73
            com.google.android.gms.common.api.internal.zaca r1 = r3.zal     // Catch: java.lang.Throwable -> L87
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch: java.lang.Throwable -> L87
            com.google.android.gms.common.api.internal.zaca r1 = (com.google.android.gms.common.api.internal.zaca) r1     // Catch: java.lang.Throwable -> L87
            com.google.android.gms.common.ConnectionResult r1 = r1.zad(r4)     // Catch: java.lang.Throwable -> L87
            if (r1 != 0) goto L6d
            boolean r1 = r3.zap     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L45
            com.google.android.gms.common.ConnectionResult r4 = com.google.android.gms.common.ConnectionResult.RESULT_SUCCESS     // Catch: java.lang.Throwable -> L87
            java.util.concurrent.locks.Lock r0 = r3.zaj
        L41:
            r0.unlock()
            return r4
        L45:
            java.lang.String r1 = r3.zaf()     // Catch: java.lang.Throwable -> L87
            android.util.Log.w(r0, r1)     // Catch: java.lang.Throwable -> L87
            java.lang.String r4 = r4.zad()     // Catch: java.lang.Throwable -> L87
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = " requested in getConnectionResult is not connected but is not present in the failed  connections map"
            java.lang.String r4 = r4.concat(r1)     // Catch: java.lang.Throwable -> L87
            java.lang.Exception r1 = new java.lang.Exception     // Catch: java.lang.Throwable -> L87
            r1.<init>()     // Catch: java.lang.Throwable -> L87
            android.util.Log.wtf(r0, r4, r1)     // Catch: java.lang.Throwable -> L87
            com.google.android.gms.common.ConnectionResult r4 = new com.google.android.gms.common.ConnectionResult     // Catch: java.lang.Throwable -> L87
            r0 = 8
            r1 = 0
            r4.<init>(r0, r1)     // Catch: java.lang.Throwable -> L87
            java.util.concurrent.locks.Lock r0 = r3.zaj
            goto L41
        L6d:
            java.util.concurrent.locks.Lock r4 = r3.zaj
            r4.unlock()
            return r1
        L73:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L87
            java.lang.String r4 = r4.zad()     // Catch: java.lang.Throwable -> L87
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = " was never registered with GoogleApiClient"
            java.lang.String r4 = r4.concat(r1)     // Catch: java.lang.Throwable -> L87
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L87
            throw r0     // Catch: java.lang.Throwable -> L87
        L87:
            r4 = move-exception
            java.util.concurrent.locks.Lock r0 = r3.zaj
            r0.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.getConnectionResult(com.google.android.gms.common.api.Api):com.google.android.gms.common.ConnectionResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final android.content.Context getContext() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r1.zan
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.getContext():android.content.Context");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final android.os.Looper getLooper() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Looper r0 = r1.zao
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.getLooper():android.os.Looper");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean hasApi(com.google.android.gms.common.api.Api<?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r0 = r1.zac
            com.google.android.gms.common.api.Api$AnyClientKey r2 = r2.zab()
            boolean r2 = r0.containsKey(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.hasApi(com.google.android.gms.common.api.Api):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean hasConnectedApi(com.google.android.gms.common.api.Api<?> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isConnected()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r0 = r2.zac
            com.google.android.gms.common.api.Api$AnyClientKey r3 = r3.zab()
            java.lang.Object r3 = r0.get(r3)
            com.google.android.gms.common.api.Api$Client r3 = (com.google.android.gms.common.api.Api.Client) r3
            if (r3 == 0) goto L23
            boolean r3 = r3.isConnected()
            if (r3 == 0) goto L23
            r3 = 1
            return r3
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.hasConnectedApi(com.google.android.gms.common.api.Api):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnected() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zaca r0 = r1.zal
            if (r0 == 0) goto L11
            boolean r0 = r0.zaw()
            if (r0 == 0) goto L11
            r0 = 1
            return r0
        L11:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.isConnected():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnecting() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zaca r0 = r1.zal
            if (r0 == 0) goto L11
            boolean r0 = r0.zax()
            if (r0 == 0) goto L11
            r0 = 1
            return r0
        L11:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.isConnecting():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnectionCallbacksRegistered(com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zak r0 = r1.zak
            boolean r2 = r0.zaj(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.isConnectionCallbacksRegistered(com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnectionFailedListenerRegistered(com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zak r0 = r1.zak
            boolean r2 = r0.zak(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.isConnectionFailedListenerRegistered(com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean maybeSignIn(com.google.android.gms.common.api.internal.SignInConnectionListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zaca r0 = r1.zal
            if (r0 == 0) goto L11
            boolean r2 = r0.zay(r2)
            if (r2 == 0) goto L11
            r2 = 1
            return r2
        L11:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.maybeSignIn(com.google.android.gms.common.api.internal.SignInConnectionListener):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void maybeSignOut() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.zaca r0 = r1.zal
            if (r0 == 0) goto Lc
            r0.zau()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.maybeSignOut():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void reconnect() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.disconnect()
            r1.connect()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.reconnect():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void registerConnectionCallbacks(com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zak r0 = r1.zak
            r0.zaf(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.registerConnectionCallbacks(com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void registerConnectionFailedListener(com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zak r0 = r1.zak
            r0.zag(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.registerConnectionFailedListener(com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <L> com.google.android.gms.common.api.internal.ListenerHolder<L> registerListener(L r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.Lock r0 = r3.zaj
            r0.lock()
            com.google.android.gms.common.api.internal.ListenerHolders r0 = r3.zau     // Catch: java.lang.Throwable -> L1a
            android.os.Looper r1 = r3.zao     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = "NO_TYPE"
            com.google.android.gms.common.api.internal.ListenerHolder r4 = r0.zaa(r4, r1, r2)     // Catch: java.lang.Throwable -> L1a
            java.util.concurrent.locks.Lock r0 = r3.zaj
            r0.unlock()
            return r4
        L1a:
            r4 = move-exception
            java.util.concurrent.locks.Lock r0 = r3.zaj
            r0.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.registerListener(java.lang.Object):com.google.android.gms.common.api.internal.ListenerHolder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void stopAutoManage(androidx.fragment.app.FragmentActivity r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.api.internal.LifecycleActivity r0 = new com.google.android.gms.common.api.internal.LifecycleActivity
            r0.<init>(r2)
            int r2 = r1.zam
            if (r2 < 0) goto L18
            com.google.android.gms.common.api.internal.zak r2 = com.google.android.gms.common.api.internal.zak.zaa(r0)
            int r0 = r1.zam
            r2.zae(r0)
            return
        L18:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Called stopAutoManage but automatic lifecycle management is not enabled."
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.stopAutoManage(androidx.fragment.app.FragmentActivity):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void unregisterConnectionCallbacks(com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zak r0 = r1.zak
            r0.zah(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.unregisterConnectionCallbacks(com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void unregisterConnectionFailedListener(com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.internal.zak r0 = r1.zak
            r0.zai(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.unregisterConnectionFailedListener(com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zaa(com.google.android.gms.common.ConnectionResult r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.common.GoogleApiAvailability r0 = r3.zat
            android.content.Context r1 = r3.zan
            int r2 = r4.getErrorCode()
            boolean r0 = r0.isPlayServicesPossiblyUpdating(r1, r2)
            if (r0 != 0) goto L16
            r3.zak()
        L16:
            boolean r0 = r3.zap
            if (r0 != 0) goto L24
            com.google.android.gms.common.internal.zak r0 = r3.zak
            r0.zac(r4)
            com.google.android.gms.common.internal.zak r4 = r3.zak
            r4.zaa()
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zaa(com.google.android.gms.common.ConnectionResult):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zab(android.os.Bundle r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Queue<com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl<?, ?>> r0 = r1.zaa
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L19
            java.util.Queue<com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl<?, ?>> r0 = r1.zaa
            java.lang.Object r0 = r0.remove()
            com.google.android.gms.common.api.internal.BaseImplementation$ApiMethodImpl r0 = (com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl) r0
            r1.execute(r0)
            goto L5
        L19:
            com.google.android.gms.common.internal.zak r0 = r1.zak
            r0.zad(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zab(android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final java.lang.String zaf() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            java.io.PrintWriter r1 = new java.io.PrintWriter
            r1.<init>(r0)
            java.lang.String r2 = ""
            r3 = 0
            r4.dump(r2, r3, r1, r3)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zaf():java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zak() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.zap
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            r2.zap = r1
            com.google.android.gms.common.api.internal.zabc r0 = r2.zas
            r1 = 2
            r0.removeMessages(r1)
            com.google.android.gms.common.api.internal.zabc r0 = r2.zas
            r1 = 1
            r0.removeMessages(r1)
            com.google.android.gms.common.api.internal.zabx r0 = r2.zab
            if (r0 == 0) goto L23
            r0.zab()
            r0 = 0
            r2.zab = r0
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zak():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void zao(com.google.android.gms.common.api.internal.zada r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.Lock r0 = r1.zaj
            r0.lock()
            java.util.Set<com.google.android.gms.common.api.internal.zada> r0 = r1.zah     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L15
            java.util.HashSet r0 = new java.util.HashSet     // Catch: java.lang.Throwable -> L20
            r0.<init>()     // Catch: java.lang.Throwable -> L20
            r1.zah = r0     // Catch: java.lang.Throwable -> L20
        L15:
            java.util.Set<com.google.android.gms.common.api.internal.zada> r0 = r1.zah     // Catch: java.lang.Throwable -> L20
            r0.add(r2)     // Catch: java.lang.Throwable -> L20
            java.util.concurrent.locks.Lock r2 = r1.zaj
            r2.unlock()
            return
        L20:
            r2 = move-exception
            java.util.concurrent.locks.Lock r0 = r1.zaj
            r0.unlock()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zao(com.google.android.gms.common.api.internal.zada):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void zap(com.google.android.gms.common.api.internal.zada r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.Lock r0 = r2.zaj
            r0.lock()
            java.util.Set<com.google.android.gms.common.api.internal.zada> r0 = r2.zah     // Catch: java.lang.Throwable -> L5a
            java.lang.String r1 = "GoogleApiClientImpl"
            if (r0 != 0) goto L1b
            java.lang.Exception r3 = new java.lang.Exception     // Catch: java.lang.Throwable -> L5a
            r3.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r0 = "Attempted to remove pending transform when no transforms are registered."
            android.util.Log.wtf(r1, r0, r3)     // Catch: java.lang.Throwable -> L5a
            goto L4d
        L1b:
            boolean r3 = r0.remove(r3)     // Catch: java.lang.Throwable -> L5a
            if (r3 != 0) goto L2c
            java.lang.Exception r3 = new java.lang.Exception     // Catch: java.lang.Throwable -> L5a
            r3.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r0 = "Failed to remove pending transform - this may lead to memory leaks!"
            android.util.Log.wtf(r1, r0, r3)     // Catch: java.lang.Throwable -> L5a
            goto L4d
        L2c:
            java.util.concurrent.locks.Lock r3 = r2.zaj     // Catch: java.lang.Throwable -> L5a
            r3.lock()     // Catch: java.lang.Throwable -> L5a
            java.util.Set<com.google.android.gms.common.api.internal.zada> r3 = r2.zah     // Catch: java.lang.Throwable -> L53
            if (r3 != 0) goto L3b
            java.util.concurrent.locks.Lock r3 = r2.zaj     // Catch: java.lang.Throwable -> L5a
            r3.unlock()     // Catch: java.lang.Throwable -> L5a
            goto L46
        L3b:
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L53
            java.util.concurrent.locks.Lock r0 = r2.zaj     // Catch: java.lang.Throwable -> L5a
            r0.unlock()     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L4d
        L46:
            com.google.android.gms.common.api.internal.zaca r3 = r2.zal     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L4d
            r3.zat()     // Catch: java.lang.Throwable -> L5a
        L4d:
            java.util.concurrent.locks.Lock r3 = r2.zaj
            r3.unlock()
            return
        L53:
            r3 = move-exception
            java.util.concurrent.locks.Lock r0 = r2.zaj     // Catch: java.lang.Throwable -> L5a
            r0.unlock()     // Catch: java.lang.Throwable -> L5a
            throw r3     // Catch: java.lang.Throwable -> L5a
        L5a:
            r3 = move-exception
            java.util.concurrent.locks.Lock r0 = r2.zaj
            r0.unlock()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zap(com.google.android.gms.common.api.internal.zada):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zac(int r6, boolean r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            r1 = 1
            if (r6 != r1) goto L46
            if (r7 != 0) goto L45
            boolean r6 = r5.zap
            if (r6 == 0) goto L10
            goto L45
        L10:
            r5.zap = r1
            com.google.android.gms.common.api.internal.zabx r6 = r5.zab
            if (r6 != 0) goto L2f
            boolean r6 = com.google.android.gms.common.util.ClientLibraryUtils.isPackageSide()
            if (r6 != 0) goto L2f
            com.google.android.gms.common.GoogleApiAvailability r6 = r5.zat     // Catch: java.lang.SecurityException -> L2f
            android.content.Context r7 = r5.zan     // Catch: java.lang.SecurityException -> L2f
            android.content.Context r7 = r7.getApplicationContext()     // Catch: java.lang.SecurityException -> L2f
            com.google.android.gms.common.api.internal.zabd r2 = new com.google.android.gms.common.api.internal.zabd     // Catch: java.lang.SecurityException -> L2f
            r2.<init>(r5)     // Catch: java.lang.SecurityException -> L2f
            com.google.android.gms.common.api.internal.zabx r6 = r6.zac(r7, r2)     // Catch: java.lang.SecurityException -> L2f
            r5.zab = r6     // Catch: java.lang.SecurityException -> L2f
        L2f:
            com.google.android.gms.common.api.internal.zabc r6 = r5.zas
            android.os.Message r7 = r6.obtainMessage(r1)
            long r2 = r5.zaq
            r6.sendMessageDelayed(r7, r2)
            com.google.android.gms.common.api.internal.zabc r6 = r5.zas
            android.os.Message r7 = r6.obtainMessage(r0)
            long r2 = r5.zar
            r6.sendMessageDelayed(r7, r2)
        L45:
            r6 = r1
        L46:
            com.google.android.gms.common.api.internal.zadc r7 = r5.zai
            java.util.Set<com.google.android.gms.common.api.internal.BasePendingResult<?>> r7 = r7.zab
            r1 = 0
            com.google.android.gms.common.api.internal.BasePendingResult[] r2 = new com.google.android.gms.common.api.internal.BasePendingResult[r1]
            java.lang.Object[] r7 = r7.toArray(r2)
            com.google.android.gms.common.api.internal.BasePendingResult[] r7 = (com.google.android.gms.common.api.internal.BasePendingResult[]) r7
            int r2 = r7.length
        L54:
            if (r1 >= r2) goto L60
            r3 = r7[r1]
            com.google.android.gms.common.api.Status r4 = com.google.android.gms.common.api.internal.zadc.zaa
            r3.forceFailureUnlessReady(r4)
            int r1 = r1 + 1
            goto L54
        L60:
            com.google.android.gms.common.internal.zak r7 = r5.zak
            r7.zae(r6)
            com.google.android.gms.common.internal.zak r7 = r5.zak
            r7.zaa()
            if (r6 != r0) goto L6f
            r5.zan()
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.zac(int, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final com.google.android.gms.common.ConnectionResult blockingConnect(long r4, java.util.concurrent.TimeUnit r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r2 = 0
            if (r0 == r1) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = r2
        L13:
            java.lang.String r1 = "blockingConnect must not be called on the UI thread"
            com.google.android.gms.common.internal.Preconditions.checkState(r0, r1)
            java.lang.String r0 = "TimeUnit must not be null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r6, r0)
            java.util.concurrent.locks.Lock r0 = r3.zaj
            r0.lock()
            java.lang.Integer r0 = r3.zaw     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L37
            java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.api.Api$Client> r0 = r3.zac     // Catch: java.lang.Throwable -> L6c
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L6c
            int r0 = zad(r0, r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L6c
            r3.zaw = r0     // Catch: java.lang.Throwable -> L6c
            goto L3e
        L37:
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L6c
            r1 = 2
            if (r0 == r1) goto L64
        L3e:
            java.lang.Integer r0 = r3.zaw     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L6c
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L6c
            r3.zal(r0)     // Catch: java.lang.Throwable -> L6c
            com.google.android.gms.common.internal.zak r0 = r3.zak     // Catch: java.lang.Throwable -> L6c
            r0.zab()     // Catch: java.lang.Throwable -> L6c
            com.google.android.gms.common.api.internal.zaca r0 = r3.zal     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L6c
            com.google.android.gms.common.api.internal.zaca r0 = (com.google.android.gms.common.api.internal.zaca) r0     // Catch: java.lang.Throwable -> L6c
            com.google.android.gms.common.ConnectionResult r4 = r0.zac(r4, r6)     // Catch: java.lang.Throwable -> L6c
            java.util.concurrent.locks.Lock r5 = r3.zaj
            r5.unlock()
            return r4
        L64:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6c
            java.lang.String r5 = "Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead."
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L6c
            throw r4     // Catch: java.lang.Throwable -> L6c
        L6c:
            r4 = move-exception
            java.util.concurrent.locks.Lock r5 = r3.zaj
            r5.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.blockingConnect(long, java.util.concurrent.TimeUnit):com.google.android.gms.common.ConnectionResult");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void connect(int r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.locks.Lock r0 = r3.zaj
            r0.lock()
            r0 = 3
            r1 = 1
            if (r4 == r0) goto L16
            if (r4 == r1) goto L16
            r0 = 2
            if (r4 != r0) goto L15
            r4 = r0
            goto L16
        L15:
            r1 = 0
        L16:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L38
            r2 = 33
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "Illegal sign-in mode: "
            r0.append(r2)     // Catch: java.lang.Throwable -> L38
            r0.append(r4)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L38
            com.google.android.gms.common.internal.Preconditions.checkArgument(r1, r0)     // Catch: java.lang.Throwable -> L38
            r3.zal(r4)     // Catch: java.lang.Throwable -> L38
            r3.zan()     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.locks.Lock r4 = r3.zaj
            r4.unlock()
            return
        L38:
            r4 = move-exception
            java.util.concurrent.locks.Lock r0 = r3.zaj
            r0.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.zabe.connect(int):void");
    }
}
