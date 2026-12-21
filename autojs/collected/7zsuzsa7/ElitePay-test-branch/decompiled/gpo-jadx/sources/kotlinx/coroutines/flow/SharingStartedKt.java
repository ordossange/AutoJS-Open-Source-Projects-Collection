package kotlinx.coroutines.flow;

import kotlin.Metadata;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/flow/SharingStarted$Companion;", "Lkotlin/time/Duration;", "stopTimeout", "replayExpiration", "Lkotlinx/coroutines/flow/SharingStarted;", "WhileSubscribed-5qebJ5I", "(Lkotlinx/coroutines/flow/SharingStarted$Companion;JJ)Lkotlinx/coroutines/flow/SharingStarted;", "WhileSubscribed", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class SharingStartedKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: WhileSubscribed-5qebJ5I$default, reason: not valid java name */
    public static /* synthetic */ kotlinx.coroutines.flow.SharingStarted m1659WhileSubscribed5qebJ5I$default(kotlinx.coroutines.flow.SharingStarted.Companion r1, long r2, long r4, int r6, java.lang.Object r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7 = r6 & 1
            if (r7 == 0) goto Lf
            kotlin.time.Duration$Companion r2 = kotlin.time.Duration.INSTANCE
            long r2 = r2.m1548getZEROUwyO8pc()
        Lf:
            r6 = r6 & 2
            if (r6 == 0) goto L19
            kotlin.time.Duration$Companion r4 = kotlin.time.Duration.INSTANCE
            long r4 = r4.m1546getINFINITEUwyO8pc()
        L19:
            kotlinx.coroutines.flow.SharingStarted r1 = m1658WhileSubscribed5qebJ5I(r1, r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharingStartedKt.m1659WhileSubscribed5qebJ5I$default(kotlinx.coroutines.flow.SharingStarted$Companion, long, long, int, java.lang.Object):kotlinx.coroutines.flow.SharingStarted");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: WhileSubscribed-5qebJ5I, reason: not valid java name */
    public static final kotlinx.coroutines.flow.SharingStarted m1658WhileSubscribed5qebJ5I(kotlinx.coroutines.flow.SharingStarted.Companion r1, long r2, long r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlinx.coroutines.flow.StartedWhileSubscribed r1 = new kotlinx.coroutines.flow.StartedWhileSubscribed
            long r2 = kotlin.time.Duration.m1464getInWholeMillisecondsimpl(r2)
            long r4 = kotlin.time.Duration.m1464getInWholeMillisecondsimpl(r4)
            r1.<init>(r2, r4)
            kotlinx.coroutines.flow.SharingStarted r1 = (kotlinx.coroutines.flow.SharingStarted) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharingStartedKt.m1658WhileSubscribed5qebJ5I(kotlinx.coroutines.flow.SharingStarted$Companion, long, long):kotlinx.coroutines.flow.SharingStarted");
    }
}
