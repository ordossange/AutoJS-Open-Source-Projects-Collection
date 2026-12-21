package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhg {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.Object zza(android.os.Bundle r1, java.lang.String r2, java.lang.Class r3, java.lang.Object r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto Lc
            return r4
        Lc:
            java.lang.Class r4 = r1.getClass()
            boolean r4 = r3.isAssignableFrom(r4)
            if (r4 == 0) goto L17
            return r1
        L17:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getCanonicalName()
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r3, r1}
            java.lang.String r2 = "Invalid conditional user property field type. '%s' expected [%s] but was [%s]"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            r4.<init>(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhg.zza(android.os.Bundle, java.lang.String, java.lang.Class, java.lang.Object):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void zzb(android.os.Bundle r4, java.lang.Object r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r5 instanceof java.lang.Double
            java.lang.String r1 = "value"
            if (r0 == 0) goto L15
            java.lang.Double r5 = (java.lang.Double) r5
            double r2 = r5.doubleValue()
            r4.putDouble(r1, r2)
            return
        L15:
            boolean r0 = r5 instanceof java.lang.Long
            if (r0 == 0) goto L23
            java.lang.Long r5 = (java.lang.Long) r5
            long r2 = r5.longValue()
            r4.putLong(r1, r2)
            return
        L23:
            java.lang.String r5 = r5.toString()
            r4.putString(r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhg.zzb(android.os.Bundle, java.lang.Object):void");
    }
}
