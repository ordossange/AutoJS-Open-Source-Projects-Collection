package vUK9P3.x7n5I1.bWqvP0.zQOAa7;

import android.location.Location;

/* JADX INFO: loaded from: classes2.dex */
public class gwRMI7 {
    private static final float MIN_DISTANCE_CHANGE_FOR_UPDATES = 10.0f;
    private static final long MIN_TIME_BW_UPDATES = 10000;

    public interface qn35U2 {
        void onLocationFailed(String str);

        void onLocationReceived(Location location);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public gwRMI7() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.gwRMI7.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void getCurrentLocation(android.content.Context r7, vUK9P3.x7n5I1.bWqvP0.zQOAa7.gwRMI7.qn35U2 r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "nP2"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.Object r0 = r7.getSystemService(r0)
            r1 = r0
            android.location.LocationManager r1 = (android.location.LocationManager) r1
            java.lang.String r0 = "nPT"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            int r0 = androidx.core.app.ActivityCompat.checkSelfPermission(r7, r0)
            if (r0 == 0) goto L34
            java.lang.String r0 = "nPY"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            int r0 = androidx.core.app.ActivityCompat.checkSelfPermission(r7, r0)
            if (r0 == 0) goto L34
            java.lang.String r7 = "nPE"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r8.onLocationFailed(r7)
            return
        L34:
            java.lang.String r0 = "nPA"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r1.isProviderEnabled(r0)
            if (r0 != 0) goto L4a
            java.lang.String r7 = "nP6"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r8.onLocationFailed(r7)
            return
        L4a:
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.gwRMI7$1 r6 = new vUK9P3.x7n5I1.bWqvP0.zQOAa7.gwRMI7$1
            r6.<init>(r7, r8, r1)
            r0 = 1
            java.util.List r0 = r1.getProviders(r0)
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
        L59:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L7b
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            android.location.Location r3 = r1.getLastKnownLocation(r3)
            if (r3 == 0) goto L59
            if (r2 == 0) goto L79
            float r4 = r3.getAccuracy()
            float r5 = r2.getAccuracy()
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L59
        L79:
            r2 = r3
            goto L59
        L7b:
            if (r2 == 0) goto L84
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.iueHu3.wCEGY4(r7, r2)
            r8.onLocationReceived(r2)
            goto L91
        L84:
            r3 = 10000(0x2710, double:4.9407E-320)
            r5 = 1092616192(0x41200000, float:10.0)
            java.lang.String r2 = "nP5"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.requestLocationUpdates(r2, r3, r5, r6)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.x7n5I1.bWqvP0.zQOAa7.gwRMI7.getCurrentLocation(android.content.Context, vUK9P3.x7n5I1.bWqvP0.zQOAa7.gwRMI7$qn35U2):void");
    }
}
