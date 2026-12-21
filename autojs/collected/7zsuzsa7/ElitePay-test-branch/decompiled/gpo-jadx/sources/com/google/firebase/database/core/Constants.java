package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.ChildKey;

/* JADX INFO: loaded from: classes.dex */
public class Constants {
    public static final ChildKey DOT_INFO;
    public static final ChildKey DOT_INFO_AUTHENTICATED;
    public static final ChildKey DOT_INFO_CONNECTED;
    public static final ChildKey DOT_INFO_SERVERTIME_OFFSET;
    public static final String WIRE_PROTOCOL_VERSION = "5";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Constants() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Constants.<init>():void");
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
            java.lang.String r0 = ".info"
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.fromString(r0)
            com.google.firebase.database.core.Constants.DOT_INFO = r0
            java.lang.String r0 = "serverTimeOffset"
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.fromString(r0)
            com.google.firebase.database.core.Constants.DOT_INFO_SERVERTIME_OFFSET = r0
            java.lang.String r0 = "authenticated"
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.fromString(r0)
            com.google.firebase.database.core.Constants.DOT_INFO_AUTHENTICATED = r0
            java.lang.String r0 = "connected"
            com.google.firebase.database.snapshot.ChildKey r0 = com.google.firebase.database.snapshot.ChildKey.fromString(r0)
            com.google.firebase.database.core.Constants.DOT_INFO_CONNECTED = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.core.Constants.<clinit>():void");
    }
}
