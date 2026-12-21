package com.bumptech.glide.load.resource.transcode;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TranscoderRegistry {
    private final List<Entry<?, ?>> transcoders;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public TranscoderRegistry() {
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
            r1.transcoders = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.transcode.TranscoderRegistry.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized <Z, R> void register(java.lang.Class<Z> r3, java.lang.Class<R> r4, com.bumptech.glide.load.resource.transcode.ResourceTranscoder<Z, R> r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            java.util.List<com.bumptech.glide.load.resource.transcode.TranscoderRegistry$Entry<?, ?>> r0 = r2.transcoders     // Catch: java.lang.Throwable -> L12
            com.bumptech.glide.load.resource.transcode.TranscoderRegistry$Entry r1 = new com.bumptech.glide.load.resource.transcode.TranscoderRegistry$Entry     // Catch: java.lang.Throwable -> L12
            r1.<init>(r3, r4, r5)     // Catch: java.lang.Throwable -> L12
            r0.add(r1)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)
            return
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.transcode.TranscoderRegistry.register(java.lang.Class, java.lang.Class, com.bumptech.glide.load.resource.transcode.ResourceTranscoder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized <Z, R> com.bumptech.glide.load.resource.transcode.ResourceTranscoder<Z, R> get(java.lang.Class<Z> r4, java.lang.Class<R> r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            boolean r0 = r5.isAssignableFrom(r4)     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L12
            com.bumptech.glide.load.resource.transcode.ResourceTranscoder r4 = com.bumptech.glide.load.resource.transcode.UnitTranscoder.get()     // Catch: java.lang.Throwable -> L51
            monitor-exit(r3)
            return r4
        L12:
            java.util.List<com.bumptech.glide.load.resource.transcode.TranscoderRegistry$Entry<?, ?>> r0 = r3.transcoders     // Catch: java.lang.Throwable -> L51
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L51
        L18:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L51
            com.bumptech.glide.load.resource.transcode.TranscoderRegistry$Entry r1 = (com.bumptech.glide.load.resource.transcode.TranscoderRegistry.Entry) r1     // Catch: java.lang.Throwable -> L51
            boolean r2 = r1.handles(r4, r5)     // Catch: java.lang.Throwable -> L51
            if (r2 == 0) goto L18
            com.bumptech.glide.load.resource.transcode.ResourceTranscoder<Z, R> r4 = r1.transcoder     // Catch: java.lang.Throwable -> L51
            monitor-exit(r3)
            return r4
        L2e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L51
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            r1.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = "No transcoder registered to transcode from "
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Throwable -> L51
            java.lang.StringBuilder r4 = r1.append(r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = " to "
            java.lang.StringBuilder r4 = r4.append(r1)     // Catch: java.lang.Throwable -> L51
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L51
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L51
            throw r0     // Catch: java.lang.Throwable -> L51
        L51:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.transcode.TranscoderRegistry.get(java.lang.Class, java.lang.Class):com.bumptech.glide.load.resource.transcode.ResourceTranscoder");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public synchronized <Z, R> java.util.List<java.lang.Class<R>> getTranscodeClasses(java.lang.Class<Z> r4, java.lang.Class<R> r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L34
            r0.<init>()     // Catch: java.lang.Throwable -> L34
            boolean r1 = r5.isAssignableFrom(r4)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L16
            r0.add(r5)     // Catch: java.lang.Throwable -> L34
            monitor-exit(r3)
            return r0
        L16:
            java.util.List<com.bumptech.glide.load.resource.transcode.TranscoderRegistry$Entry<?, ?>> r1 = r3.transcoders     // Catch: java.lang.Throwable -> L34
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L34
        L1c:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L32
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L34
            com.bumptech.glide.load.resource.transcode.TranscoderRegistry$Entry r2 = (com.bumptech.glide.load.resource.transcode.TranscoderRegistry.Entry) r2     // Catch: java.lang.Throwable -> L34
            boolean r2 = r2.handles(r4, r5)     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L1c
            r0.add(r5)     // Catch: java.lang.Throwable -> L34
            goto L1c
        L32:
            monitor-exit(r3)
            return r0
        L34:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L34
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.transcode.TranscoderRegistry.getTranscodeClasses(java.lang.Class, java.lang.Class):java.util.List");
    }

    private static final class Entry<Z, R> {
        private final Class<Z> fromClass;
        private final Class<R> toClass;
        final ResourceTranscoder<Z, R> transcoder;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Entry(java.lang.Class<Z> r2, java.lang.Class<R> r3, com.bumptech.glide.load.resource.transcode.ResourceTranscoder<Z, R> r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.fromClass = r2
                r1.toClass = r3
                r1.transcoder = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.transcode.TranscoderRegistry.Entry.<init>(java.lang.Class, java.lang.Class, com.bumptech.glide.load.resource.transcode.ResourceTranscoder):void");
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
                java.lang.Class<Z> r0 = r1.fromClass
                boolean r2 = r0.isAssignableFrom(r2)
                if (r2 == 0) goto L17
                java.lang.Class<R> r2 = r1.toClass
                boolean r2 = r3.isAssignableFrom(r2)
                if (r2 == 0) goto L17
                r2 = 1
                goto L18
            L17:
                r2 = 0
            L18:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.transcode.TranscoderRegistry.Entry.handles(java.lang.Class, java.lang.Class):boolean");
        }
    }
}
