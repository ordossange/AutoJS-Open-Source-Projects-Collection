package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MultiModelLoaderFactory {
    private static final Factory DEFAULT_FACTORY;
    private static final ModelLoader<Object, Object> EMPTY_MODEL_LOADER;
    private final Set<Entry<?, ?>> alreadyUsedEntries;
    private final List<Entry<?, ?>> entries;
    private final Factory factory;
    private final Pools.Pool<List<Throwable>> throwableListPool;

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
            com.bumptech.glide.load.model.MultiModelLoaderFactory$Factory r0 = new com.bumptech.glide.load.model.MultiModelLoaderFactory$Factory
            r0.<init>()
            com.bumptech.glide.load.model.MultiModelLoaderFactory.DEFAULT_FACTORY = r0
            com.bumptech.glide.load.model.MultiModelLoaderFactory$EmptyModelLoader r0 = new com.bumptech.glide.load.model.MultiModelLoaderFactory$EmptyModelLoader
            r0.<init>()
            com.bumptech.glide.load.model.MultiModelLoaderFactory.EMPTY_MODEL_LOADER = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MultiModelLoaderFactory(androidx.core.util.Pools.Pool<java.util.List<java.lang.Throwable>> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.model.MultiModelLoaderFactory$Factory r0 = com.bumptech.glide.load.model.MultiModelLoaderFactory.DEFAULT_FACTORY
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.<init>(androidx.core.util.Pools$Pool):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    MultiModelLoaderFactory(androidx.core.util.Pools.Pool<java.util.List<java.lang.Throwable>> r2, com.bumptech.glide.load.model.MultiModelLoaderFactory.Factory r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.entries = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.alreadyUsedEntries = r0
            r1.throwableListPool = r2
            r1.factory = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.<init>(androidx.core.util.Pools$Pool, com.bumptech.glide.load.model.MultiModelLoaderFactory$Factory):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized <Model, Data> void append(java.lang.Class<Model> r2, java.lang.Class<Data> r3, com.bumptech.glide.load.model.ModelLoaderFactory<? extends Model, ? extends Data> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r0 = 1
            r1.add(r2, r3, r4, r0)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)
            return
        Lc:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.append(java.lang.Class, java.lang.Class, com.bumptech.glide.load.model.ModelLoaderFactory):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized <Model, Data> void prepend(java.lang.Class<Model> r2, java.lang.Class<Data> r3, com.bumptech.glide.load.model.ModelLoaderFactory<? extends Model, ? extends Data> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            r0 = 0
            r1.add(r2, r3, r4, r0)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)
            return
        Lc:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.prepend(java.lang.Class, java.lang.Class, com.bumptech.glide.load.model.ModelLoaderFactory):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private <Model, Data> void add(java.lang.Class<Model> r2, java.lang.Class<Data> r3, com.bumptech.glide.load.model.ModelLoaderFactory<? extends Model, ? extends Data> r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry r0 = new com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry
            r0.<init>(r2, r3, r4)
            java.util.List<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r2 = r1.entries
            if (r5 == 0) goto L13
            int r3 = r2.size()
            goto L14
        L13:
            r3 = 0
        L14:
            r2.add(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.add(java.lang.Class, java.lang.Class, com.bumptech.glide.load.model.ModelLoaderFactory, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized <Model, Data> java.util.List<com.bumptech.glide.load.model.ModelLoaderFactory<? extends Model, ? extends Data>> replace(java.lang.Class<Model> r2, java.lang.Class<Data> r3, com.bumptech.glide.load.model.ModelLoaderFactory<? extends Model, ? extends Data> r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.util.List r0 = r1.remove(r2, r3)     // Catch: java.lang.Throwable -> Lf
            r1.append(r2, r3, r4)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)
            return r0
        Lf:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.replace(java.lang.Class, java.lang.Class, com.bumptech.glide.load.model.ModelLoaderFactory):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized <Model, Data> java.util.List<com.bumptech.glide.load.model.ModelLoaderFactory<? extends Model, ? extends Data>> remove(java.lang.Class<Model> r5, java.lang.Class<Data> r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L30
            r0.<init>()     // Catch: java.lang.Throwable -> L30
            java.util.List<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r1 = r4.entries     // Catch: java.lang.Throwable -> L30
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L30
        L11:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L30
            com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry r2 = (com.bumptech.glide.load.model.MultiModelLoaderFactory.Entry) r2     // Catch: java.lang.Throwable -> L30
            boolean r3 = r2.handles(r5, r6)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L11
            r1.remove()     // Catch: java.lang.Throwable -> L30
            com.bumptech.glide.load.model.ModelLoaderFactory r2 = r4.getFactory(r2)     // Catch: java.lang.Throwable -> L30
            r0.add(r2)     // Catch: java.lang.Throwable -> L30
            goto L11
        L2e:
            monitor-exit(r4)
            return r0
        L30:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L30
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.remove(java.lang.Class, java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized <Model> java.util.List<com.bumptech.glide.load.model.ModelLoader<Model, ?>> build(java.lang.Class<Model> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L40
            r0.<init>()     // Catch: java.lang.Throwable -> L40
            java.util.List<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r1 = r4.entries     // Catch: java.lang.Throwable -> L40
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L40
        L11:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L40
            com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry r2 = (com.bumptech.glide.load.model.MultiModelLoaderFactory.Entry) r2     // Catch: java.lang.Throwable -> L40
            java.util.Set<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r3 = r4.alreadyUsedEntries     // Catch: java.lang.Throwable -> L40
            boolean r3 = r3.contains(r2)     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto L26
            goto L11
        L26:
            boolean r3 = r2.handles(r5)     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto L11
            java.util.Set<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r3 = r4.alreadyUsedEntries     // Catch: java.lang.Throwable -> L40
            r3.add(r2)     // Catch: java.lang.Throwable -> L40
            com.bumptech.glide.load.model.ModelLoader r3 = r4.build(r2)     // Catch: java.lang.Throwable -> L40
            r0.add(r3)     // Catch: java.lang.Throwable -> L40
            java.util.Set<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r3 = r4.alreadyUsedEntries     // Catch: java.lang.Throwable -> L40
            r3.remove(r2)     // Catch: java.lang.Throwable -> L40
            goto L11
        L3e:
            monitor-exit(r4)
            return r0
        L40:
            r5 = move-exception
            java.util.Set<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r0 = r4.alreadyUsedEntries     // Catch: java.lang.Throwable -> L47
            r0.clear()     // Catch: java.lang.Throwable -> L47
            throw r5     // Catch: java.lang.Throwable -> L47
        L47:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.build(java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    synchronized java.util.List<java.lang.Class<?>> getDataClasses(java.lang.Class<?> r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r4)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L33
            r0.<init>()     // Catch: java.lang.Throwable -> L33
            java.util.List<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r1 = r4.entries     // Catch: java.lang.Throwable -> L33
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L33
        L11:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L33
            if (r2 == 0) goto L31
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L33
            com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry r2 = (com.bumptech.glide.load.model.MultiModelLoaderFactory.Entry) r2     // Catch: java.lang.Throwable -> L33
            java.lang.Class<Data> r3 = r2.dataClass     // Catch: java.lang.Throwable -> L33
            boolean r3 = r0.contains(r3)     // Catch: java.lang.Throwable -> L33
            if (r3 != 0) goto L11
            boolean r3 = r2.handles(r5)     // Catch: java.lang.Throwable -> L33
            if (r3 == 0) goto L11
            java.lang.Class<Data> r2 = r2.dataClass     // Catch: java.lang.Throwable -> L33
            r0.add(r2)     // Catch: java.lang.Throwable -> L33
            goto L11
        L31:
            monitor-exit(r4)
            return r0
        L33:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L33
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.getDataClasses(java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized <Model, Data> com.bumptech.glide.load.model.ModelLoader<Model, Data> build(java.lang.Class<Model> r8, java.lang.Class<Data> r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r7)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6e
            r0.<init>()     // Catch: java.lang.Throwable -> L6e
            java.util.List<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r1 = r7.entries     // Catch: java.lang.Throwable -> L6e
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L6e
            r2 = 0
            r3 = r2
        L13:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L6e
            r5 = 1
            if (r4 == 0) goto L42
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L6e
            com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry r4 = (com.bumptech.glide.load.model.MultiModelLoaderFactory.Entry) r4     // Catch: java.lang.Throwable -> L6e
            java.util.Set<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r6 = r7.alreadyUsedEntries     // Catch: java.lang.Throwable -> L6e
            boolean r6 = r6.contains(r4)     // Catch: java.lang.Throwable -> L6e
            if (r6 == 0) goto L2a
            r3 = r5
            goto L13
        L2a:
            boolean r5 = r4.handles(r8, r9)     // Catch: java.lang.Throwable -> L6e
            if (r5 == 0) goto L13
            java.util.Set<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r5 = r7.alreadyUsedEntries     // Catch: java.lang.Throwable -> L6e
            r5.add(r4)     // Catch: java.lang.Throwable -> L6e
            com.bumptech.glide.load.model.ModelLoader r5 = r7.build(r4)     // Catch: java.lang.Throwable -> L6e
            r0.add(r5)     // Catch: java.lang.Throwable -> L6e
            java.util.Set<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r5 = r7.alreadyUsedEntries     // Catch: java.lang.Throwable -> L6e
            r5.remove(r4)     // Catch: java.lang.Throwable -> L6e
            goto L13
        L42:
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L6e
            if (r1 <= r5) goto L52
            com.bumptech.glide.load.model.MultiModelLoaderFactory$Factory r8 = r7.factory     // Catch: java.lang.Throwable -> L6e
            androidx.core.util.Pools$Pool<java.util.List<java.lang.Throwable>> r9 = r7.throwableListPool     // Catch: java.lang.Throwable -> L6e
            com.bumptech.glide.load.model.MultiModelLoader r8 = r8.build(r0, r9)     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r7)
            return r8
        L52:
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L6e
            if (r1 != r5) goto L60
            java.lang.Object r8 = r0.get(r2)     // Catch: java.lang.Throwable -> L6e
            com.bumptech.glide.load.model.ModelLoader r8 = (com.bumptech.glide.load.model.ModelLoader) r8     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r7)
            return r8
        L60:
            if (r3 == 0) goto L68
            com.bumptech.glide.load.model.ModelLoader r8 = emptyModelLoader()     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r7)
            return r8
        L68:
            com.bumptech.glide.Registry$NoModelLoaderAvailableException r0 = new com.bumptech.glide.Registry$NoModelLoaderAvailableException     // Catch: java.lang.Throwable -> L6e
            r0.<init>(r8, r9)     // Catch: java.lang.Throwable -> L6e
            throw r0     // Catch: java.lang.Throwable -> L6e
        L6e:
            r8 = move-exception
            java.util.Set<com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry<?, ?>> r9 = r7.alreadyUsedEntries     // Catch: java.lang.Throwable -> L75
            r9.clear()     // Catch: java.lang.Throwable -> L75
            throw r8     // Catch: java.lang.Throwable -> L75
        L75:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L75
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.build(java.lang.Class, java.lang.Class):com.bumptech.glide.load.model.ModelLoader");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private <Model, Data> com.bumptech.glide.load.model.ModelLoaderFactory<Model, Data> getFactory(com.bumptech.glide.load.model.MultiModelLoaderFactory.Entry<?, ?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.model.ModelLoaderFactory<? extends Model, ? extends Data> r2 = r2.factory
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.getFactory(com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry):com.bumptech.glide.load.model.ModelLoaderFactory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private <Model, Data> com.bumptech.glide.load.model.ModelLoader<Model, Data> build(com.bumptech.glide.load.model.MultiModelLoaderFactory.Entry<?, ?> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.model.ModelLoaderFactory<? extends Model, ? extends Data> r2 = r2.factory
            com.bumptech.glide.load.model.ModelLoader r2 = r2.build(r1)
            java.lang.Object r2 = com.bumptech.glide.util.Preconditions.checkNotNull(r2)
            com.bumptech.glide.load.model.ModelLoader r2 = (com.bumptech.glide.load.model.ModelLoader) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.build(com.bumptech.glide.load.model.MultiModelLoaderFactory$Entry):com.bumptech.glide.load.model.ModelLoader");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static <Model, Data> com.bumptech.glide.load.model.ModelLoader<Model, Data> emptyModelLoader() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.bumptech.glide.load.model.ModelLoader<java.lang.Object, java.lang.Object> r0 = com.bumptech.glide.load.model.MultiModelLoaderFactory.EMPTY_MODEL_LOADER
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.emptyModelLoader():com.bumptech.glide.load.model.ModelLoader");
    }

    private static class Entry<Model, Data> {
        final Class<Data> dataClass;
        final ModelLoaderFactory<? extends Model, ? extends Data> factory;
        private final Class<Model> modelClass;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Entry(java.lang.Class<Model> r2, java.lang.Class<Data> r3, com.bumptech.glide.load.model.ModelLoaderFactory<? extends Model, ? extends Data> r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.modelClass = r2
                r1.dataClass = r3
                r1.factory = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.Entry.<init>(java.lang.Class, java.lang.Class, com.bumptech.glide.load.model.ModelLoaderFactory):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean handles(java.lang.Class<?> r2, java.lang.Class<?> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r2 = r1.handles(r2)
                if (r2 == 0) goto L15
                java.lang.Class<Data> r2 = r1.dataClass
                boolean r2 = r2.isAssignableFrom(r3)
                if (r2 == 0) goto L15
                r2 = 1
                goto L16
            L15:
                r2 = 0
            L16:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.Entry.handles(java.lang.Class, java.lang.Class):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean handles(java.lang.Class<?> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<Model> r0 = r1.modelClass
                boolean r2 = r0.isAssignableFrom(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.Entry.handles(java.lang.Class):boolean");
        }
    }

    static class Factory {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Factory() {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.Factory.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public <Model, Data> com.bumptech.glide.load.model.MultiModelLoader<Model, Data> build(java.util.List<com.bumptech.glide.load.model.ModelLoader<Model, Data>> r2, androidx.core.util.Pools.Pool<java.util.List<java.lang.Throwable>> r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.bumptech.glide.load.model.MultiModelLoader r0 = new com.bumptech.glide.load.model.MultiModelLoader
                r0.<init>(r2, r3)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.Factory.build(java.util.List, androidx.core.util.Pools$Pool):com.bumptech.glide.load.model.MultiModelLoader");
        }
    }

    private static class EmptyModelLoader implements ModelLoader<Object, Object> {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.load.model.ModelLoader
        public com.bumptech.glide.load.model.ModelLoader.LoadData<java.lang.Object> buildLoadData(java.lang.Object r2, int r3, int r4, com.bumptech.glide.load.Options r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.EmptyModelLoader.buildLoadData(java.lang.Object, int, int, com.bumptech.glide.load.Options):com.bumptech.glide.load.model.ModelLoader$LoadData");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.bumptech.glide.load.model.ModelLoader
        public boolean handles(java.lang.Object r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.EmptyModelLoader.handles(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        EmptyModelLoader() {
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
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.model.MultiModelLoaderFactory.EmptyModelLoader.<init>():void");
        }
    }
}
