package com.google.android.gms.ads.identifier;

import android.content.Context;
import com.google.android.gms.common.BlockingServiceConnection;
import com.google.android.gms.internal.ads_identifier.zzf;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public class AdvertisingIdClient {
    BlockingServiceConnection zza;
    zzf zzb;
    boolean zzc;
    final Object zzd;
    zzb zze;
    final long zzf;
    private final Context zzg;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
    public static final class Info {
        private final String zza;
        private final boolean zzb;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @java.lang.Deprecated
        public Info(java.lang.String r2, boolean r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.zza = r2
                r1.zzb = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.Info.<init>(java.lang.String, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String getId() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.zza
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.Info.getId():java.lang.String");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isLimitAdTrackingEnabled() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.zzb
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.Info.isLimitAdTrackingEnabled():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.String toString() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r4.zza
                boolean r1 = r4.zzb
                java.lang.String r2 = java.lang.String.valueOf(r0)
                int r2 = r2.length()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                int r2 = r2 + 7
                r3.<init>(r2)
                java.lang.String r2 = "{"
                r3.append(r2)
                r3.append(r0)
                java.lang.String r0 = "}"
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = r3.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.Info.toString():java.lang.String");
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
    public AdvertisingIdClient(android.content.Context r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 0
            r5 = 0
            r2 = 30000(0x7530, double:1.4822E-319)
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.android.gms.ads.identifier.AdvertisingIdClient.Info getAdvertisingIdInfo(android.content.Context r9) throws java.io.IOException, java.lang.IllegalStateException, com.google.android.gms.common.GooglePlayServicesNotAvailableException, com.google.android.gms.common.GooglePlayServicesRepairableException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.ads.identifier.AdvertisingIdClient r8 = new com.google.android.gms.ads.identifier.AdvertisingIdClient
            r4 = 1
            r5 = 0
            r2 = -1
            r0 = r8
            r1 = r9
            r0.<init>(r1, r2, r4, r5)
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L31
            r9 = 0
            r8.zzb(r9)     // Catch: java.lang.Throwable -> L31
            r9 = -1
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r9 = r8.zzd(r9)     // Catch: java.lang.Throwable -> L31
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L31
            long r4 = r2 - r0
            java.lang.String r6 = ""
            r7 = 0
            r2 = 1
            r3 = 0
            r0 = r8
            r1 = r9
            r0.zzc(r1, r2, r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L31
            r8.zza()
            return r9
        L31:
            r9 = move-exception
            java.lang.String r6 = ""
            r1 = 0
            r2 = 1
            r3 = 0
            r4 = -1
            r0 = r8
            r7 = r9
            r0.zzc(r1, r2, r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L3f
            throw r9     // Catch: java.lang.Throwable -> L3f
        L3f:
            r9 = move-exception
            r8.zza()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(android.content.Context):com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean getIsAdIdFakeForDebugLogging(android.content.Context r7) throws java.io.IOException, com.google.android.gms.common.GooglePlayServicesNotAvailableException, com.google.android.gms.common.GooglePlayServicesRepairableException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.ads.identifier.AdvertisingIdClient r6 = new com.google.android.gms.ads.identifier.AdvertisingIdClient
            r4 = 0
            r5 = 0
            r2 = -1
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r4, r5)
            r7 = 0
            r6.zzb(r7)     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = "Calling this from your main thread can lead to deadlock"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r0)     // Catch: java.lang.Throwable -> L79
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L79
            boolean r0 = r6.zzc     // Catch: java.lang.Throwable -> L76
            if (r0 != 0) goto L4e
            java.lang.Object r0 = r6.zzd     // Catch: java.lang.Throwable -> L76
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.ads.identifier.zzb r1 = r6.zze     // Catch: java.lang.Throwable -> L4b
            if (r1 == 0) goto L43
            boolean r1 = r1.zzb     // Catch: java.lang.Throwable -> L4b
            if (r1 == 0) goto L43
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4b
            r6.zzb(r7)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L76
            boolean r7 = r6.zzc     // Catch: java.lang.Throwable -> L76
            if (r7 == 0) goto L32
            goto L4e
        L32:
            java.io.IOException r7 = new java.io.IOException     // Catch: java.lang.Throwable -> L76
            java.lang.String r0 = "AdvertisingIdClient cannot reconnect."
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L76
            throw r7     // Catch: java.lang.Throwable -> L76
        L3a:
            r7 = move-exception
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L76
            java.lang.String r1 = "AdvertisingIdClient cannot reconnect."
            r0.<init>(r1, r7)     // Catch: java.lang.Throwable -> L76
            throw r0     // Catch: java.lang.Throwable -> L76
        L43:
            java.io.IOException r7 = new java.io.IOException     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "AdvertisingIdClient is not connected."
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L4b
            throw r7     // Catch: java.lang.Throwable -> L4b
        L4b:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4b
            throw r7     // Catch: java.lang.Throwable -> L76
        L4e:
            com.google.android.gms.common.BlockingServiceConnection r7 = r6.zza     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7)     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.ads_identifier.zzf r7 = r6.zzb     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7)     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.ads_identifier.zzf r7 = r6.zzb     // Catch: android.os.RemoteException -> L66 java.lang.Throwable -> L76
            boolean r7 = r7.zzd()     // Catch: android.os.RemoteException -> L66 java.lang.Throwable -> L76
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L76
            r6.zze()     // Catch: java.lang.Throwable -> L79
            r6.zza()
            return r7
        L66:
            r7 = move-exception
            java.lang.String r0 = "AdvertisingIdClient"
            java.lang.String r1 = "GMS remote exception "
            android.util.Log.i(r0, r1, r7)     // Catch: java.lang.Throwable -> L76
            java.io.IOException r7 = new java.io.IOException     // Catch: java.lang.Throwable -> L76
            java.lang.String r0 = "Remote exception"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L76
            throw r7     // Catch: java.lang.Throwable -> L76
        L76:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L76
            throw r7     // Catch: java.lang.Throwable -> L79
        L79:
            r7 = move-exception
            r6.zza()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.getIsAdIdFakeForDebugLogging(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setShouldSkipGmsCoreVersionCheck(boolean r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final com.google.android.gms.ads.identifier.AdvertisingIdClient.Info zzd(int r4) throws java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r4 = "Calling this from your main thread can lead to deadlock"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r4)
            monitor-enter(r3)
            boolean r4 = r3.zzc     // Catch: java.lang.Throwable -> L71
            if (r4 != 0) goto L40
            java.lang.Object r4 = r3.zzd     // Catch: java.lang.Throwable -> L71
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.ads.identifier.zzb r0 = r3.zze     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L35
            boolean r0 = r0.zzb     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L35
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3d
            r4 = 0
            r3.zzb(r4)     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L71
            boolean r4 = r3.zzc     // Catch: java.lang.Throwable -> L71
            if (r4 == 0) goto L24
            goto L40
        L24:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "AdvertisingIdClient cannot reconnect."
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L71
            throw r4     // Catch: java.lang.Throwable -> L71
        L2c:
            r4 = move-exception
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = "AdvertisingIdClient cannot reconnect."
            r0.<init>(r1, r4)     // Catch: java.lang.Throwable -> L71
            throw r0     // Catch: java.lang.Throwable -> L71
        L35:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L3d
            java.lang.String r1 = "AdvertisingIdClient is not connected."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3d
            throw r0     // Catch: java.lang.Throwable -> L3d
        L3d:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3d
            throw r0     // Catch: java.lang.Throwable -> L71
        L40:
            com.google.android.gms.common.BlockingServiceConnection r4 = r3.zza     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.internal.ads_identifier.zzf r4 = r3.zzb     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r4 = new com.google.android.gms.ads.identifier.AdvertisingIdClient$Info     // Catch: android.os.RemoteException -> L61 java.lang.Throwable -> L71
            com.google.android.gms.internal.ads_identifier.zzf r0 = r3.zzb     // Catch: android.os.RemoteException -> L61 java.lang.Throwable -> L71
            java.lang.String r0 = r0.zzc()     // Catch: android.os.RemoteException -> L61 java.lang.Throwable -> L71
            com.google.android.gms.internal.ads_identifier.zzf r1 = r3.zzb     // Catch: android.os.RemoteException -> L61 java.lang.Throwable -> L71
            r2 = 1
            boolean r1 = r1.zze(r2)     // Catch: android.os.RemoteException -> L61 java.lang.Throwable -> L71
            r4.<init>(r0, r1)     // Catch: android.os.RemoteException -> L61 java.lang.Throwable -> L71
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L71
            r3.zze()
            return r4
        L61:
            r4 = move-exception
            java.lang.String r0 = "AdvertisingIdClient"
            java.lang.String r1 = "GMS remote exception "
            android.util.Log.i(r0, r1, r4)     // Catch: java.lang.Throwable -> L71
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "Remote exception"
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L71
            throw r4     // Catch: java.lang.Throwable -> L71
        L71:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L71
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.zzd(int):com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zze() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r5.zzd
            monitor-enter(r0)
            com.google.android.gms.ads.identifier.zzb r1 = r5.zze     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L16
            java.util.concurrent.CountDownLatch r1 = r1.zza     // Catch: java.lang.Throwable -> L27
            r1.countDown()     // Catch: java.lang.Throwable -> L27
            com.google.android.gms.ads.identifier.zzb r1 = r5.zze     // Catch: java.lang.InterruptedException -> L16 java.lang.Throwable -> L27
            r1.join()     // Catch: java.lang.InterruptedException -> L16 java.lang.Throwable -> L27
        L16:
            long r1 = r5.zzf     // Catch: java.lang.Throwable -> L27
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L25
            com.google.android.gms.ads.identifier.zzb r3 = new com.google.android.gms.ads.identifier.zzb     // Catch: java.lang.Throwable -> L27
            r3.<init>(r5, r1)     // Catch: java.lang.Throwable -> L27
            r5.zze = r3     // Catch: java.lang.Throwable -> L27
        L25:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            return
        L27:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.zze():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final void finalize() throws java.lang.Throwable {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zza()
            super.finalize()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.finalize():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public com.google.android.gms.ads.identifier.AdvertisingIdClient.Info getInfo() throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -1
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r0 = r1.zzd(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.getInfo():com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void start() throws java.io.IOException, java.lang.IllegalStateException, com.google.android.gms.common.GooglePlayServicesNotAvailableException, com.google.android.gms.common.GooglePlayServicesRepairableException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.zzb(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.start():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final void zza() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Calling this from your main thread can lead to deadlock"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r0)
            monitor-enter(r3)
            android.content.Context r0 = r3.zzg     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L36
            com.google.android.gms.common.BlockingServiceConnection r0 = r3.zza     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L14
            goto L36
        L14:
            boolean r0 = r3.zzc     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L2c
            com.google.android.gms.common.stats.ConnectionTracker r0 = com.google.android.gms.common.stats.ConnectionTracker.getInstance()     // Catch: java.lang.Throwable -> L24
            android.content.Context r1 = r3.zzg     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.common.BlockingServiceConnection r2 = r3.zza     // Catch: java.lang.Throwable -> L24
            r0.unbindService(r1, r2)     // Catch: java.lang.Throwable -> L24
            goto L2c
        L24:
            r0 = move-exception
            java.lang.String r1 = "AdvertisingIdClient"
            java.lang.String r2 = "AdvertisingIdClient unbindService failed."
            android.util.Log.i(r1, r2, r0)     // Catch: java.lang.Throwable -> L38
        L2c:
            r0 = 0
            r3.zzc = r0     // Catch: java.lang.Throwable -> L38
            r0 = 0
            r3.zzb = r0     // Catch: java.lang.Throwable -> L38
            r3.zza = r0     // Catch: java.lang.Throwable -> L38
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            return
        L36:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            return
        L38:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.zza():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final void zzb(boolean r6) throws java.io.IOException, java.lang.IllegalStateException, com.google.android.gms.common.GooglePlayServicesNotAvailableException, com.google.android.gms.common.GooglePlayServicesRepairableException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Calling this from your main thread can lead to deadlock"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r0)
            monitor-enter(r5)
            boolean r0 = r5.zzc     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L12
            r5.zza()     // Catch: java.lang.Throwable -> L92
        L12:
            android.content.Context r0 = r5.zzg     // Catch: java.lang.Throwable -> L92
            android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L8a java.lang.Throwable -> L92
            java.lang.String r2 = "com.android.vending"
            r3 = 0
            r1.getPackageInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L8a java.lang.Throwable -> L92
            com.google.android.gms.common.GoogleApiAvailabilityLight r1 = com.google.android.gms.common.GoogleApiAvailabilityLight.getInstance()     // Catch: java.lang.Throwable -> L92
            r2 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r1 = r1.isGooglePlayServicesAvailable(r0, r2)     // Catch: java.lang.Throwable -> L92
            if (r1 == 0) goto L37
            r2 = 2
            if (r1 != r2) goto L2f
            goto L37
        L2f:
            java.io.IOException r6 = new java.io.IOException     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "Google Play services not available"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L92
            throw r6     // Catch: java.lang.Throwable -> L92
        L37:
            com.google.android.gms.common.BlockingServiceConnection r1 = new com.google.android.gms.common.BlockingServiceConnection     // Catch: java.lang.Throwable -> L92
            r1.<init>()     // Catch: java.lang.Throwable -> L92
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L92
            java.lang.String r3 = "com.google.android.gms.ads.identifier.service.START"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L92
            java.lang.String r3 = "com.google.android.gms"
            r2.setPackage(r3)     // Catch: java.lang.Throwable -> L92
            com.google.android.gms.common.stats.ConnectionTracker r3 = com.google.android.gms.common.stats.ConnectionTracker.getInstance()     // Catch: java.lang.Throwable -> L83
            r4 = 1
            boolean r0 = r3.bindService(r0, r2, r1, r4)     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L7b
            r5.zza = r1     // Catch: java.lang.Throwable -> L92
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L6c java.lang.InterruptedException -> L73
            r2 = 10000(0x2710, double:4.9407E-320)
            android.os.IBinder r0 = r1.getServiceWithTimeout(r2, r0)     // Catch: java.lang.Throwable -> L6c java.lang.InterruptedException -> L73
            com.google.android.gms.internal.ads_identifier.zzf r0 = com.google.android.gms.internal.ads_identifier.zze.zza(r0)     // Catch: java.lang.Throwable -> L6c java.lang.InterruptedException -> L73
            r5.zzb = r0     // Catch: java.lang.Throwable -> L92
            r5.zzc = r4     // Catch: java.lang.Throwable -> L92
            if (r6 == 0) goto L6a
            r5.zze()     // Catch: java.lang.Throwable -> L92
        L6a:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L92
            return
        L6c:
            r6 = move-exception
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L92
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L92
            throw r0     // Catch: java.lang.Throwable -> L92
        L73:
            java.io.IOException r6 = new java.io.IOException     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "Interrupted exception"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L92
            throw r6     // Catch: java.lang.Throwable -> L92
        L7b:
            java.io.IOException r6 = new java.io.IOException     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "Connection failure"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L92
            throw r6     // Catch: java.lang.Throwable -> L92
        L83:
            r6 = move-exception
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L92
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L92
            throw r0     // Catch: java.lang.Throwable -> L92
        L8a:
            com.google.android.gms.common.GooglePlayServicesNotAvailableException r6 = new com.google.android.gms.common.GooglePlayServicesNotAvailableException     // Catch: java.lang.Throwable -> L92
            r0 = 9
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L92
            throw r6     // Catch: java.lang.Throwable -> L92
        L92:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L92
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.zzb(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    final boolean zzc(com.google.android.gms.ads.identifier.AdvertisingIdClient.Info r3, boolean r4, float r5, long r6, java.lang.String r8, java.lang.Throwable r9) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r4 = java.lang.Math.random()
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L66
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r5 = "app_context"
            java.lang.String r8 = "1"
            r4.put(r5, r8)
            r5 = 1
            if (r3 == 0) goto L3e
            boolean r0 = r3.isLimitAdTrackingEnabled()
            if (r5 == r0) goto L26
            java.lang.String r8 = "0"
        L26:
            java.lang.String r0 = "limit_ad_tracking"
            r4.put(r0, r8)
            java.lang.String r3 = r3.getId()
            if (r3 == 0) goto L3e
            int r3 = r3.length()
            java.lang.String r3 = java.lang.Integer.toString(r3)
            java.lang.String r8 = "ad_id_size"
            r4.put(r8, r3)
        L3e:
            if (r9 == 0) goto L4d
            java.lang.Class r3 = r9.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.String r8 = "error"
            r4.put(r8, r3)
        L4d:
            java.lang.String r3 = "tag"
            java.lang.String r8 = "AdvertisingIdClient"
            r4.put(r3, r8)
            java.lang.String r3 = "time_spent"
            java.lang.String r6 = java.lang.Long.toString(r6)
            r4.put(r3, r6)
            com.google.android.gms.ads.identifier.zza r3 = new com.google.android.gms.ads.identifier.zza
            r3.<init>(r2, r4)
            r3.start()
            return r5
        L66:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.zzc(com.google.android.gms.ads.identifier.AdvertisingIdClient$Info, boolean, float, long, java.lang.String, java.lang.Throwable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AdvertisingIdClient(android.content.Context r2, long r3, boolean r5, boolean r6) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.Object r6 = new java.lang.Object
            r6.<init>()
            r1.zzd = r6
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r2)
            if (r5 == 0) goto L1b
            android.content.Context r5 = r2.getApplicationContext()
            if (r5 == 0) goto L1b
            r2 = r5
        L1b:
            r1.zzg = r2
            r2 = 0
            r1.zzc = r2
            r1.zzf = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.AdvertisingIdClient.<init>(android.content.Context, long, boolean, boolean):void");
    }
}
