package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceDecoder;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ResourceDecoderRegistry {
    private final List<String> bucketPriorityList;
    private final Map<String, List<Entry<?, ?>>> decoders;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ResourceDecoderRegistry() {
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
            r1.bucketPriorityList = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.decoders = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ResourceDecoderRegistry.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized void setBucketPriorityList(java.util.List<java.lang.String> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L35
            java.util.List<java.lang.String> r1 = r3.bucketPriorityList     // Catch: java.lang.Throwable -> L35
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L35
            java.util.List<java.lang.String> r1 = r3.bucketPriorityList     // Catch: java.lang.Throwable -> L35
            r1.clear()     // Catch: java.lang.Throwable -> L35
            java.util.List<java.lang.String> r1 = r3.bucketPriorityList     // Catch: java.lang.Throwable -> L35
            r1.addAll(r4)     // Catch: java.lang.Throwable -> L35
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L35
        L1b:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L33
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L35
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L35
            boolean r2 = r4.contains(r1)     // Catch: java.lang.Throwable -> L35
            if (r2 != 0) goto L1b
            java.util.List<java.lang.String> r2 = r3.bucketPriorityList     // Catch: java.lang.Throwable -> L35
            r2.add(r1)     // Catch: java.lang.Throwable -> L35
            goto L1b
        L33:
            monitor-exit(r3)
            return
        L35:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ResourceDecoderRegistry.setBucketPriorityList(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized <T, R> java.util.List<com.bumptech.glide.load.ResourceDecoder<T, R>> getDecoders(java.lang.Class<T> r6, java.lang.Class<R> r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L46
            r0.<init>()     // Catch: java.lang.Throwable -> L46
            java.util.List<java.lang.String> r1 = r5.bucketPriorityList     // Catch: java.lang.Throwable -> L46
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L46
        L11:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L44
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L46
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.provider.ResourceDecoderRegistry$Entry<?, ?>>> r3 = r5.decoders     // Catch: java.lang.Throwable -> L46
            java.lang.Object r2 = r3.get(r2)     // Catch: java.lang.Throwable -> L46
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L46
            if (r2 != 0) goto L28
            goto L11
        L28:
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L46
        L2c:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r3 == 0) goto L11
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L46
            com.bumptech.glide.provider.ResourceDecoderRegistry$Entry r3 = (com.bumptech.glide.provider.ResourceDecoderRegistry.Entry) r3     // Catch: java.lang.Throwable -> L46
            boolean r4 = r3.handles(r6, r7)     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L2c
            com.bumptech.glide.load.ResourceDecoder<T, R> r3 = r3.decoder     // Catch: java.lang.Throwable -> L46
            r0.add(r3)     // Catch: java.lang.Throwable -> L46
            goto L2c
        L44:
            monitor-exit(r5)
            return r0
        L46:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L46
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ResourceDecoderRegistry.getDecoders(java.lang.Class, java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized <T, R> java.util.List<java.lang.Class<R>> getResourceClasses(java.lang.Class<T> r6, java.lang.Class<R> r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r5)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4e
            r0.<init>()     // Catch: java.lang.Throwable -> L4e
            java.util.List<java.lang.String> r1 = r5.bucketPriorityList     // Catch: java.lang.Throwable -> L4e
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L4e
        L11:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L4c
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L4e
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.provider.ResourceDecoderRegistry$Entry<?, ?>>> r3 = r5.decoders     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r2 = r3.get(r2)     // Catch: java.lang.Throwable -> L4e
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L4e
            if (r2 != 0) goto L28
            goto L11
        L28:
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L4e
        L2c:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L4e
            if (r3 == 0) goto L11
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L4e
            com.bumptech.glide.provider.ResourceDecoderRegistry$Entry r3 = (com.bumptech.glide.provider.ResourceDecoderRegistry.Entry) r3     // Catch: java.lang.Throwable -> L4e
            boolean r4 = r3.handles(r6, r7)     // Catch: java.lang.Throwable -> L4e
            if (r4 == 0) goto L2c
            java.lang.Class<R> r4 = r3.resourceClass     // Catch: java.lang.Throwable -> L4e
            boolean r4 = r0.contains(r4)     // Catch: java.lang.Throwable -> L4e
            if (r4 != 0) goto L2c
            java.lang.Class<R> r3 = r3.resourceClass     // Catch: java.lang.Throwable -> L4e
            r0.add(r3)     // Catch: java.lang.Throwable -> L4e
            goto L2c
        L4c:
            monitor-exit(r5)
            return r0
        L4e:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4e
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ResourceDecoderRegistry.getResourceClasses(java.lang.Class, java.lang.Class):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized <T, R> void append(java.lang.String r2, com.bumptech.glide.load.ResourceDecoder<T, R> r3, java.lang.Class<T> r4, java.lang.Class<R> r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.util.List r2 = r1.getOrAddEntryList(r2)     // Catch: java.lang.Throwable -> L14
            com.bumptech.glide.provider.ResourceDecoderRegistry$Entry r0 = new com.bumptech.glide.provider.ResourceDecoderRegistry$Entry     // Catch: java.lang.Throwable -> L14
            r0.<init>(r4, r5, r3)     // Catch: java.lang.Throwable -> L14
            r2.add(r0)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
            return
        L14:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ResourceDecoderRegistry.append(java.lang.String, com.bumptech.glide.load.ResourceDecoder, java.lang.Class, java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized <T, R> void prepend(java.lang.String r2, com.bumptech.glide.load.ResourceDecoder<T, R> r3, java.lang.Class<T> r4, java.lang.Class<R> r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            java.util.List r2 = r1.getOrAddEntryList(r2)     // Catch: java.lang.Throwable -> L15
            com.bumptech.glide.provider.ResourceDecoderRegistry$Entry r0 = new com.bumptech.glide.provider.ResourceDecoderRegistry$Entry     // Catch: java.lang.Throwable -> L15
            r0.<init>(r4, r5, r3)     // Catch: java.lang.Throwable -> L15
            r3 = 0
            r2.add(r3, r0)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r1)
            return
        L15:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ResourceDecoderRegistry.prepend(java.lang.String, com.bumptech.glide.load.ResourceDecoder, java.lang.Class, java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private synchronized java.util.List<com.bumptech.glide.provider.ResourceDecoderRegistry.Entry<?, ?>> getOrAddEntryList(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            java.util.List<java.lang.String> r0 = r2.bucketPriorityList     // Catch: java.lang.Throwable -> L29
            boolean r0 = r0.contains(r3)     // Catch: java.lang.Throwable -> L29
            if (r0 != 0) goto L13
            java.util.List<java.lang.String> r0 = r2.bucketPriorityList     // Catch: java.lang.Throwable -> L29
            r0.add(r3)     // Catch: java.lang.Throwable -> L29
        L13:
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.provider.ResourceDecoderRegistry$Entry<?, ?>>> r0 = r2.decoders     // Catch: java.lang.Throwable -> L29
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L29
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L29
            if (r0 != 0) goto L27
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L29
            r0.<init>()     // Catch: java.lang.Throwable -> L29
            java.util.Map<java.lang.String, java.util.List<com.bumptech.glide.provider.ResourceDecoderRegistry$Entry<?, ?>>> r1 = r2.decoders     // Catch: java.lang.Throwable -> L29
            r1.put(r3, r0)     // Catch: java.lang.Throwable -> L29
        L27:
            monitor-exit(r2)
            return r0
        L29:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ResourceDecoderRegistry.getOrAddEntryList(java.lang.String):java.util.List");
    }

    private static class Entry<T, R> {
        private final Class<T> dataClass;
        final ResourceDecoder<T, R> decoder;
        final Class<R> resourceClass;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Entry(java.lang.Class<T> r2, java.lang.Class<R> r3, com.bumptech.glide.load.ResourceDecoder<T, R> r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.dataClass = r2
                r1.resourceClass = r3
                r1.decoder = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ResourceDecoderRegistry.Entry.<init>(java.lang.Class, java.lang.Class, com.bumptech.glide.load.ResourceDecoder):void");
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
                java.lang.Class<T> r0 = r1.dataClass
                boolean r2 = r0.isAssignableFrom(r2)
                if (r2 == 0) goto L17
                java.lang.Class<R> r2 = r1.resourceClass
                boolean r2 = r3.isAssignableFrom(r2)
                if (r2 == 0) goto L17
                r2 = 1
                goto L18
            L17:
                r2 = 0
            L18:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.provider.ResourceDecoderRegistry.Entry.handles(java.lang.Class, java.lang.Class):boolean");
        }
    }
}
