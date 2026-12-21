package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private DuplicateTaskCompletionException(java.lang.String r2, java.lang.Throwable r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tasks.DuplicateTaskCompletionException.<init>(java.lang.String, java.lang.Throwable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.IllegalStateException of(com.google.android.gms.tasks.Task<?> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r4.isComplete()
            if (r0 != 0) goto L13
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "DuplicateTaskCompletionException can only be created from completed Task."
            r4.<init>(r0)
            return r4
        L13:
            java.lang.Exception r0 = r4.getException()
            if (r0 == 0) goto L1c
            java.lang.String r4 = "failure"
            goto L47
        L1c:
            boolean r1 = r4.isSuccessful()
            if (r1 == 0) goto L3c
            java.lang.Object r4 = r4.getResult()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r1 = java.lang.String.valueOf(r4)
            r1.length()
            java.lang.String r1 = "result "
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r4 = r1.concat(r4)
            goto L47
        L3c:
            boolean r4 = r4.isCanceled()
            if (r4 == 0) goto L45
            java.lang.String r4 = "cancellation"
            goto L47
        L45:
            java.lang.String r4 = "unknown issue"
        L47:
            com.google.android.gms.tasks.DuplicateTaskCompletionException r1 = new com.google.android.gms.tasks.DuplicateTaskCompletionException
            int r2 = r4.length()
            java.lang.String r3 = "Complete with: "
            if (r2 == 0) goto L56
            java.lang.String r4 = r3.concat(r4)
            goto L5b
        L56:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r3)
        L5b:
            r1.<init>(r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tasks.DuplicateTaskCompletionException.of(com.google.android.gms.tasks.Task):java.lang.IllegalStateException");
    }
}
