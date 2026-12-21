package androidx.legacy.content;

import android.content.BroadcastReceiver;
import android.os.PowerManager;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class WakefulBroadcastReceiver extends BroadcastReceiver {
    private static final String EXTRA_WAKE_LOCK_ID = "androidx.contentpager.content.wakelockid";
    private static int mNextId;
    private static final SparseArray<PowerManager.WakeLock> sActiveWakeLocks;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public WakefulBroadcastReceiver() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.legacy.content.WakefulBroadcastReceiver.<init>():void");
    }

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
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            androidx.legacy.content.WakefulBroadcastReceiver.sActiveWakeLocks = r0
            r0 = 1
            androidx.legacy.content.WakefulBroadcastReceiver.mNextId = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.legacy.content.WakefulBroadcastReceiver.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.content.ComponentName startWakefulService(android.content.Context r5, android.content.Intent r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "androidx.core:wake:"
            android.util.SparseArray<android.os.PowerManager$WakeLock> r1 = androidx.legacy.content.WakefulBroadcastReceiver.sActiveWakeLocks
            monitor-enter(r1)
            int r2 = androidx.legacy.content.WakefulBroadcastReceiver.mNextId     // Catch: java.lang.Throwable -> L4f
            int r3 = r2 + 1
            androidx.legacy.content.WakefulBroadcastReceiver.mNextId = r3     // Catch: java.lang.Throwable -> L4f
            r4 = 1
            if (r3 > 0) goto L15
            androidx.legacy.content.WakefulBroadcastReceiver.mNextId = r4     // Catch: java.lang.Throwable -> L4f
        L15:
            java.lang.String r3 = "androidx.contentpager.content.wakelockid"
            r6.putExtra(r3, r2)     // Catch: java.lang.Throwable -> L4f
            android.content.ComponentName r6 = r5.startService(r6)     // Catch: java.lang.Throwable -> L4f
            if (r6 != 0) goto L23
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
            r5 = 0
            return r5
        L23:
            java.lang.String r3 = "power"
            java.lang.Object r5 = r5.getSystemService(r3)     // Catch: java.lang.Throwable -> L4f
            android.os.PowerManager r5 = (android.os.PowerManager) r5     // Catch: java.lang.Throwable -> L4f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r0 = r6.flattenToShortString()     // Catch: java.lang.Throwable -> L4f
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L4f
            android.os.PowerManager$WakeLock r5 = r5.newWakeLock(r4, r0)     // Catch: java.lang.Throwable -> L4f
            r0 = 0
            r5.setReferenceCounted(r0)     // Catch: java.lang.Throwable -> L4f
            r3 = 60000(0xea60, double:2.9644E-319)
            r5.acquire(r3)     // Catch: java.lang.Throwable -> L4f
            r1.put(r2, r5)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
            return r6
        L4f:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.legacy.content.WakefulBroadcastReceiver.startWakefulService(android.content.Context, android.content.Intent):android.content.ComponentName");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean completeWakefulIntent(android.content.Intent r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "No active wake lock id #"
            java.lang.String r1 = "androidx.contentpager.content.wakelockid"
            r2 = 0
            int r5 = r5.getIntExtra(r1, r2)
            if (r5 != 0) goto L11
            return r2
        L11:
            android.util.SparseArray<android.os.PowerManager$WakeLock> r1 = androidx.legacy.content.WakefulBroadcastReceiver.sActiveWakeLocks
            monitor-enter(r1)
            java.lang.Object r2 = r1.get(r5)     // Catch: java.lang.Throwable -> L39
            android.os.PowerManager$WakeLock r2 = (android.os.PowerManager.WakeLock) r2     // Catch: java.lang.Throwable -> L39
            r3 = 1
            if (r2 == 0) goto L25
            r2.release()     // Catch: java.lang.Throwable -> L39
            r1.remove(r5)     // Catch: java.lang.Throwable -> L39
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L39
            return r3
        L25:
            java.lang.String r2 = "WakefulBroadcastReceiv."
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L39
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L39
            java.lang.StringBuilder r5 = r4.append(r5)     // Catch: java.lang.Throwable -> L39
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L39
            android.util.Log.w(r2, r5)     // Catch: java.lang.Throwable -> L39
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L39
            return r3
        L39:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L39
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.legacy.content.WakefulBroadcastReceiver.completeWakefulIntent(android.content.Intent):boolean");
    }
}
