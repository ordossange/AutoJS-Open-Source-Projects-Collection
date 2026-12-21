package kotlin.contracts;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: ContractBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlin/contracts/InvocationKind;", "", "<init>", "(Ljava/lang/String;I)V", "AT_MOST_ONCE", "AT_LEAST_ONCE", "EXACTLY_ONCE", "UNKNOWN", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InvocationKind {
    private static final /* synthetic */ InvocationKind[] $VALUES;
    public static final InvocationKind AT_LEAST_ONCE;
    public static final InvocationKind AT_MOST_ONCE;
    public static final InvocationKind EXACTLY_ONCE;
    public static final InvocationKind UNKNOWN;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final /* synthetic */ kotlin.contracts.InvocationKind[] $values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.contracts.InvocationKind r0 = kotlin.contracts.InvocationKind.AT_MOST_ONCE
            kotlin.contracts.InvocationKind r1 = kotlin.contracts.InvocationKind.AT_LEAST_ONCE
            kotlin.contracts.InvocationKind r2 = kotlin.contracts.InvocationKind.EXACTLY_ONCE
            kotlin.contracts.InvocationKind r3 = kotlin.contracts.InvocationKind.UNKNOWN
            kotlin.contracts.InvocationKind[] r0 = new kotlin.contracts.InvocationKind[]{r0, r1, r2, r3}
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.contracts.InvocationKind.$values():kotlin.contracts.InvocationKind[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static kotlin.contracts.InvocationKind valueOf(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<kotlin.contracts.InvocationKind> r0 = kotlin.contracts.InvocationKind.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            kotlin.contracts.InvocationKind r1 = (kotlin.contracts.InvocationKind) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.contracts.InvocationKind.valueOf(java.lang.String):kotlin.contracts.InvocationKind");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static kotlin.contracts.InvocationKind[] values() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.contracts.InvocationKind[] r0 = kotlin.contracts.InvocationKind.$VALUES
            java.lang.Object r0 = r0.clone()
            kotlin.contracts.InvocationKind[] r0 = (kotlin.contracts.InvocationKind[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.contracts.InvocationKind.values():kotlin.contracts.InvocationKind[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private InvocationKind(java.lang.String r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.contracts.InvocationKind.<init>(java.lang.String, int):void");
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
            kotlin.contracts.InvocationKind r0 = new kotlin.contracts.InvocationKind
            java.lang.String r1 = "AT_MOST_ONCE"
            r2 = 0
            r0.<init>(r1, r2)
            kotlin.contracts.InvocationKind.AT_MOST_ONCE = r0
            kotlin.contracts.InvocationKind r0 = new kotlin.contracts.InvocationKind
            java.lang.String r1 = "AT_LEAST_ONCE"
            r2 = 1
            r0.<init>(r1, r2)
            kotlin.contracts.InvocationKind.AT_LEAST_ONCE = r0
            kotlin.contracts.InvocationKind r0 = new kotlin.contracts.InvocationKind
            java.lang.String r1 = "EXACTLY_ONCE"
            r2 = 2
            r0.<init>(r1, r2)
            kotlin.contracts.InvocationKind.EXACTLY_ONCE = r0
            kotlin.contracts.InvocationKind r0 = new kotlin.contracts.InvocationKind
            java.lang.String r1 = "UNKNOWN"
            r2 = 3
            r0.<init>(r1, r2)
            kotlin.contracts.InvocationKind.UNKNOWN = r0
            kotlin.contracts.InvocationKind[] r0 = $values()
            kotlin.contracts.InvocationKind.$VALUES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.contracts.InvocationKind.<clinit>():void");
    }
}
