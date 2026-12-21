package kotlin.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: UProgressionUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u001a*\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\u000f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0005\u001a*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lkotlin/UInt;", "a", "b", "c", "differenceModulo-WZ9TVnA", "(III)I", "differenceModulo", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "start", "end", "", "step", "getProgressionLastElement-Nkh28Cs", "getProgressionLastElement", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class UProgressionUtilKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    private static final int m1337differenceModuloWZ9TVnA(int r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = java.lang.Integer.remainderUnsigned(r1, r3)
            int r2 = java.lang.Integer.remainderUnsigned(r2, r3)
            int r0 = java.lang.Integer.compareUnsigned(r1, r2)
            int r1 = r1 - r2
            int r1 = kotlin.UInt.m215constructorimpl(r1)
            if (r0 < 0) goto L19
            goto L1e
        L19:
            int r1 = r1 + r3
            int r1 = kotlin.UInt.m215constructorimpl(r1)
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.internal.UProgressionUtilKt.m1337differenceModuloWZ9TVnA(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: differenceModulo-sambcqE, reason: not valid java name */
    private static final long m1338differenceModulosambcqE(long r1, long r3, long r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r1 = java.lang.Long.remainderUnsigned(r1, r5)
            long r3 = java.lang.Long.remainderUnsigned(r3, r5)
            int r0 = java.lang.Long.compareUnsigned(r1, r3)
            long r1 = r1 - r3
            long r1 = kotlin.ULong.m294constructorimpl(r1)
            if (r0 < 0) goto L19
            goto L1e
        L19:
            long r1 = r1 + r5
            long r1 = kotlin.ULong.m294constructorimpl(r1)
        L1e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.internal.UProgressionUtilKt.m1338differenceModulosambcqE(long, long, long):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m1340getProgressionLastElementNkh28Cs(int r1, int r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 <= 0) goto L1c
            int r0 = java.lang.Integer.compareUnsigned(r1, r2)
            if (r0 < 0) goto Le
            goto L33
        Le:
            int r3 = kotlin.UInt.m215constructorimpl(r3)
            int r1 = m1337differenceModuloWZ9TVnA(r2, r1, r3)
            int r2 = r2 - r1
            int r2 = kotlin.UInt.m215constructorimpl(r2)
            goto L33
        L1c:
            if (r3 >= 0) goto L34
            int r0 = java.lang.Integer.compareUnsigned(r1, r2)
            if (r0 > 0) goto L25
            goto L33
        L25:
            int r3 = -r3
            int r3 = kotlin.UInt.m215constructorimpl(r3)
            int r1 = m1337differenceModuloWZ9TVnA(r1, r2, r3)
            int r2 = r2 + r1
            int r2 = kotlin.UInt.m215constructorimpl(r2)
        L33:
            return r2
        L34:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Step is zero."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.internal.UProgressionUtilKt.m1340getProgressionLastElementNkh28Cs(int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m1339getProgressionLastElement7ftBX0g(long r7, long r9, long r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 <= 0) goto L22
            int r0 = java.lang.Long.compareUnsigned(r7, r9)
            if (r0 < 0) goto L12
            goto L3b
        L12:
            long r5 = kotlin.ULong.m294constructorimpl(r11)
            r1 = r9
            r3 = r7
            long r7 = m1338differenceModulosambcqE(r1, r3, r5)
            long r9 = r9 - r7
            long r9 = kotlin.ULong.m294constructorimpl(r9)
            goto L3b
        L22:
            if (r0 >= 0) goto L3c
            int r0 = java.lang.Long.compareUnsigned(r7, r9)
            if (r0 > 0) goto L2b
            goto L3b
        L2b:
            long r11 = -r11
            long r4 = kotlin.ULong.m294constructorimpl(r11)
            r0 = r7
            r2 = r9
            long r7 = m1338differenceModulosambcqE(r0, r2, r4)
            long r9 = r9 + r7
            long r9 = kotlin.ULong.m294constructorimpl(r9)
        L3b:
            return r9
        L3c:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Step is zero."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.internal.UProgressionUtilKt.m1339getProgressionLastElement7ftBX0g(long, long, long):long");
    }
}
