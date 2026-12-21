package androidx.emoji2.viewsintegration;

import android.text.Editable;

/* JADX INFO: loaded from: classes.dex */
final class EmojiEditableFactory extends Editable.Factory {
    private static final Object INSTANCE_LOCK;
    private static volatile Editable.Factory sInstance;
    private static Class<?> sWatcherClass;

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
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.emoji2.viewsintegration.EmojiEditableFactory.INSTANCE_LOCK = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.viewsintegration.EmojiEditableFactory.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private EmojiEditableFactory() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            java.lang.String r0 = "android.text.DynamicLayout$ChangeWatcher"
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L19
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L19
            r2 = 0
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0, r2, r1)     // Catch: java.lang.Throwable -> L19
            androidx.emoji2.viewsintegration.EmojiEditableFactory.sWatcherClass = r0     // Catch: java.lang.Throwable -> L19
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.viewsintegration.EmojiEditableFactory.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.text.Editable.Factory getInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.text.Editable$Factory r0 = androidx.emoji2.viewsintegration.EmojiEditableFactory.sInstance
            if (r0 != 0) goto L1c
            java.lang.Object r0 = androidx.emoji2.viewsintegration.EmojiEditableFactory.INSTANCE_LOCK
            monitor-enter(r0)
            android.text.Editable$Factory r1 = androidx.emoji2.viewsintegration.EmojiEditableFactory.sInstance     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L17
            androidx.emoji2.viewsintegration.EmojiEditableFactory r1 = new androidx.emoji2.viewsintegration.EmojiEditableFactory     // Catch: java.lang.Throwable -> L19
            r1.<init>()     // Catch: java.lang.Throwable -> L19
            androidx.emoji2.viewsintegration.EmojiEditableFactory.sInstance = r1     // Catch: java.lang.Throwable -> L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            goto L1c
        L19:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r1
        L1c:
            android.text.Editable$Factory r0 = androidx.emoji2.viewsintegration.EmojiEditableFactory.sInstance
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.viewsintegration.EmojiEditableFactory.getInstance():android.text.Editable$Factory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.text.Editable.Factory
    public android.text.Editable newEditable(java.lang.CharSequence r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<?> r0 = androidx.emoji2.viewsintegration.EmojiEditableFactory.sWatcherClass
            if (r0 == 0) goto Le
            androidx.emoji2.text.SpannableBuilder r2 = androidx.emoji2.text.SpannableBuilder.create(r0, r2)
            return r2
        Le:
            android.text.Editable r2 = super.newEditable(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.viewsintegration.EmojiEditableFactory.newEditable(java.lang.CharSequence):android.text.Editable");
    }
}
