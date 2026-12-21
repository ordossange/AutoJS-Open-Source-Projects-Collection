package com.bumptech.glide.repackaged.com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractIterator<T> extends UnmodifiableIterator<T> {
    private T next;
    private State state;

    protected abstract T computeNext();

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected AbstractIterator() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r0 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.NOT_READY
            r1.state = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.<init>():void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class State {
        private static final /* synthetic */ State[] $VALUES;
        public static final State DONE;
        public static final State FAILED;
        public static final State NOT_READY;
        public static final State READY;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private State(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State[] r0 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.$VALUES
                java.lang.Object r0 = r0.clone()
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State[] r0 = (com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.values():com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State[]");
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
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r0 = new com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State
                java.lang.String r1 = "READY"
                r2 = 0
                r0.<init>(r1, r2)
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.READY = r0
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r1 = new com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State
                java.lang.String r2 = "NOT_READY"
                r3 = 1
                r1.<init>(r2, r3)
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.NOT_READY = r1
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r2 = new com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State
                java.lang.String r3 = "DONE"
                r4 = 2
                r2.<init>(r3, r4)
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.DONE = r2
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r3 = new com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State
                java.lang.String r4 = "FAILED"
                r5 = 3
                r3.<init>(r4, r5)
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.FAILED = r3
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State[] r0 = new com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State[]{r0, r1, r2, r3}
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.<clinit>():void");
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
    protected final T endOfData() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r0 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.DONE
            r1.state = r0
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.endOfData():java.lang.Object");
    }

    /* JADX INFO: renamed from: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$common$collect$AbstractIterator$State;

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
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State[] r0 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.AnonymousClass1.$SwitchMap$com$google$common$collect$AbstractIterator$State = r0
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r1 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.DONE     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.AnonymousClass1.$SwitchMap$com$google$common$collect$AbstractIterator$State     // Catch: java.lang.NoSuchFieldError -> L22
                com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r1 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.READY     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.AnonymousClass1.<clinit>():void");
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
    @Override // java.util.Iterator
    public final boolean hasNext() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r0 = r4.state
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r1 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.FAILED
            r2 = 0
            r3 = 1
            if (r0 == r1) goto Lf
            r0 = r3
            goto L10
        Lf:
            r0 = r2
        L10:
            com.bumptech.glide.repackaged.com.google.common.base.Preconditions.checkState(r0)
            int[] r0 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.AnonymousClass1.$SwitchMap$com$google$common$collect$AbstractIterator$State
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r1 = r4.state
            int r1 = r1.ordinal()
            r0 = r0[r1]
            if (r0 == r3) goto L28
            r1 = 2
            if (r0 == r1) goto L27
            boolean r0 = r4.tryToComputeNext()
            return r0
        L27:
            return r3
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.hasNext():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean tryToComputeNext() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r0 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.FAILED
            r2.state = r0
            java.lang.Object r0 = r2.computeNext()
            r2.next = r0
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r0 = r2.state
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r1 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.DONE
            if (r0 == r1) goto L1b
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r0 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.READY
            r2.state = r0
            r0 = 1
            return r0
        L1b:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.tryToComputeNext():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // java.util.Iterator
    public final T next() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L15
            com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator$State r0 = com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.State.NOT_READY
            r2.state = r0
            T r0 = r2.next
            r1 = 0
            r2.next = r1
            return r0
        L15:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.repackaged.com.google.common.collect.AbstractIterator.next():java.lang.Object");
    }
}
