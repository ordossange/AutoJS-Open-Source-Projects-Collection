package com.bumptech.glide.repackaged.com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
public final class Predicates {
    private static final Joiner COMMA_JOINER;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> com.bumptech.glide.repackaged.com.google.common.base.Predicate<T> notNull() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate r0 = com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.NOT_NULL
            com.bumptech.glide.repackaged.com.google.common.base.Predicate r0 = r0.withNarrowedType()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.base.Predicates.notNull():com.bumptech.glide.repackaged.com.google.common.base.Predicate");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static abstract class ObjectPredicate implements Predicate<Object> {
        private static final /* synthetic */ ObjectPredicate[] $VALUES;
        public static final ObjectPredicate ALWAYS_FALSE;
        public static final ObjectPredicate ALWAYS_TRUE;
        public static final ObjectPredicate IS_NULL;
        public static final ObjectPredicate NOT_NULL;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        <T> com.bumptech.glide.repackaged.com.google.common.base.Predicate<T> withNarrowedType() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.withNarrowedType():com.bumptech.glide.repackaged.com.google.common.base.Predicate");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private ObjectPredicate(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ ObjectPredicate(java.lang.String r2, int r3, com.bumptech.glide.repackaged.com.google.common.base.Predicates.AnonymousClass1 r4) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.<init>(java.lang.String, int, com.bumptech.glide.repackaged.com.google.common.base.Predicates$1):void");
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
                com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate$1 r0 = new com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate$1
                java.lang.String r1 = "ALWAYS_TRUE"
                r2 = 0
                r0.<init>(r1, r2)
                com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.ALWAYS_TRUE = r0
                com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate$2 r1 = new com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate$2
                java.lang.String r3 = "ALWAYS_FALSE"
                r4 = 1
                r1.<init>(r3, r4)
                com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.ALWAYS_FALSE = r1
                com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate$3 r3 = new com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate$3
                java.lang.String r5 = "IS_NULL"
                r6 = 2
                r3.<init>(r5, r6)
                com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.IS_NULL = r3
                com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate$4 r5 = new com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate$4
                java.lang.String r7 = "NOT_NULL"
                r8 = 3
                r5.<init>(r7, r8)
                com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.NOT_NULL = r5
                r7 = 4
                com.bumptech.glide.repackaged.com.google.common.base.Predicates$ObjectPredicate[] r7 = new com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate[r7]
                r7[r2] = r0
                r7[r4] = r1
                r7[r6] = r3
                r7[r8] = r5
                com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.$VALUES = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.base.Predicates.ObjectPredicate.<clinit>():void");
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
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 44
            com.bumptech.glide.repackaged.com.google.common.base.Joiner r0 = com.bumptech.glide.repackaged.com.google.common.base.Joiner.on(r0)
            com.bumptech.glide.repackaged.com.google.common.base.Predicates.COMMA_JOINER = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.base.Predicates.<clinit>():void");
    }
}
