package com.google.firebase.platforminfo;

/* JADX INFO: loaded from: classes.dex */
public class LibraryVersionComponent {

    public interface VersionExtractor<T> {
        String extract(T t);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private LibraryVersionComponent() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.LibraryVersionComponent.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.components.Component<?> create(java.lang.String r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.platforminfo.LibraryVersion r1 = com.google.firebase.platforminfo.LibraryVersion.create(r1, r2)
            java.lang.Class<com.google.firebase.platforminfo.LibraryVersion> r2 = com.google.firebase.platforminfo.LibraryVersion.class
            com.google.firebase.components.Component r1 = com.google.firebase.components.Component.intoSet(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.LibraryVersionComponent.create(java.lang.String, java.lang.String):com.google.firebase.components.Component");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.components.Component<?> fromContext(java.lang.String r2, com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor<android.content.Context> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<com.google.firebase.platforminfo.LibraryVersion> r0 = com.google.firebase.platforminfo.LibraryVersion.class
            com.google.firebase.components.Component$Builder r0 = com.google.firebase.components.Component.intoSetBuilder(r0)
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            com.google.firebase.components.Dependency r1 = com.google.firebase.components.Dependency.required(r1)
            com.google.firebase.components.Component$Builder r0 = r0.add(r1)
            com.google.firebase.platforminfo.LibraryVersionComponent$$ExternalSyntheticLambda0 r1 = new com.google.firebase.platforminfo.LibraryVersionComponent$$ExternalSyntheticLambda0
            r1.<init>(r2, r3)
            com.google.firebase.components.Component$Builder r2 = r0.factory(r1)
            com.google.firebase.components.Component r2 = r2.build()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.LibraryVersionComponent.fromContext(java.lang.String, com.google.firebase.platforminfo.LibraryVersionComponent$VersionExtractor):com.google.firebase.components.Component");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.platforminfo.LibraryVersion lambda$fromContext$0(java.lang.String r1, com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor r2, com.google.firebase.components.ComponentContainer r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r3 = r3.get(r0)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r2 = r2.extract(r3)
            com.google.firebase.platforminfo.LibraryVersion r1 = com.google.firebase.platforminfo.LibraryVersion.create(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.platforminfo.LibraryVersionComponent.lambda$fromContext$0(java.lang.String, com.google.firebase.platforminfo.LibraryVersionComponent$VersionExtractor, com.google.firebase.components.ComponentContainer):com.google.firebase.platforminfo.LibraryVersion");
    }
}
