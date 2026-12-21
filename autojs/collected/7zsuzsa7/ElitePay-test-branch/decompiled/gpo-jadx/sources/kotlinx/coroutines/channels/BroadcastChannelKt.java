package kotlinx.coroutines.channels;

import kotlin.Metadata;

/* JADX INFO: compiled from: BroadcastChannel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"E", "", "capacity", "Lkotlinx/coroutines/channels/BroadcastChannel;", "BroadcastChannel", "(I)Lkotlinx/coroutines/channels/BroadcastChannel;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BroadcastChannelKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final <E> kotlinx.coroutines.channels.BroadcastChannel<E> BroadcastChannel(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = -2
            if (r1 == r0) goto L33
            r0 = -1
            if (r1 == r0) goto L2a
            if (r1 == 0) goto L22
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r0) goto L1a
            kotlinx.coroutines.channels.ArrayBroadcastChannel r0 = new kotlinx.coroutines.channels.ArrayBroadcastChannel
            r0.<init>(r1)
            kotlinx.coroutines.channels.BroadcastChannel r0 = (kotlinx.coroutines.channels.BroadcastChannel) r0
            goto L41
        L1a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unsupported UNLIMITED capacity for BroadcastChannel"
            r1.<init>(r0)
            throw r1
        L22:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unsupported 0 capacity for BroadcastChannel"
            r1.<init>(r0)
            throw r1
        L2a:
            kotlinx.coroutines.channels.ConflatedBroadcastChannel r1 = new kotlinx.coroutines.channels.ConflatedBroadcastChannel
            r1.<init>()
            r0 = r1
            kotlinx.coroutines.channels.BroadcastChannel r0 = (kotlinx.coroutines.channels.BroadcastChannel) r0
            goto L41
        L33:
            kotlinx.coroutines.channels.ArrayBroadcastChannel r1 = new kotlinx.coroutines.channels.ArrayBroadcastChannel
            kotlinx.coroutines.channels.Channel$Factory r0 = kotlinx.coroutines.channels.Channel.INSTANCE
            int r0 = r0.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core()
            r1.<init>(r0)
            r0 = r1
            kotlinx.coroutines.channels.BroadcastChannel r0 = (kotlinx.coroutines.channels.BroadcastChannel) r0
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BroadcastChannelKt.BroadcastChannel(int):kotlinx.coroutines.channels.BroadcastChannel");
    }
}
