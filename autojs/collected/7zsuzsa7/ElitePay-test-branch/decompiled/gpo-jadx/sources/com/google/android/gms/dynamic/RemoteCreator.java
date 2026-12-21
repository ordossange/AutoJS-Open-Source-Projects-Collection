package com.google.android.gms.dynamic;

import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RemoteCreator<T> {
    private final String zza;
    private Object zzb;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
    public static class RemoteCreatorException extends Exception {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public RemoteCreatorException(java.lang.String r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamic.RemoteCreator.RemoteCreatorException.<init>(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public RemoteCreatorException(java.lang.String r2, java.lang.Throwable r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamic.RemoteCreator.RemoteCreatorException.<init>(java.lang.String, java.lang.Throwable):void");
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
    protected RemoteCreator(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.zza = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamic.RemoteCreator.<init>(java.lang.String):void");
    }

    protected abstract T getRemoteCreator(IBinder iBinder);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected final T getRemoteCreatorInstance(android.content.Context r3) throws com.google.android.gms.dynamic.RemoteCreator.RemoteCreatorException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r0 = r2.zzb
            if (r0 != 0) goto L4c
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)
            android.content.Context r3 = com.google.android.gms.common.GooglePlayServicesUtilLight.getRemoteContext(r3)
            if (r3 == 0) goto L44
            java.lang.ClassLoader r3 = r3.getClassLoader()
            java.lang.String r0 = r2.zza     // Catch: java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L32 java.lang.ClassNotFoundException -> L3b
            java.lang.Class r3 = ucu082.hLCCf3.fsTFw1.loadClass(r3, r0)     // Catch: java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L32 java.lang.ClassNotFoundException -> L3b
            java.lang.Object r3 = r3.newInstance()     // Catch: java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L32 java.lang.ClassNotFoundException -> L3b
            android.os.IBinder r3 = (android.os.IBinder) r3     // Catch: java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L32 java.lang.ClassNotFoundException -> L3b
            java.lang.Object r3 = r2.getRemoteCreator(r3)     // Catch: java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L32 java.lang.ClassNotFoundException -> L3b
            r2.zzb = r3     // Catch: java.lang.IllegalAccessException -> L29 java.lang.InstantiationException -> L32 java.lang.ClassNotFoundException -> L3b
            goto L4c
        L29:
            r3 = move-exception
            com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException r0 = new com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException
            java.lang.String r1 = "Could not access creator."
            r0.<init>(r1, r3)
            throw r0
        L32:
            r3 = move-exception
            com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException r0 = new com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException
            java.lang.String r1 = "Could not instantiate creator."
            r0.<init>(r1, r3)
            throw r0
        L3b:
            r3 = move-exception
            com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException r0 = new com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException
            java.lang.String r1 = "Could not load creator class."
            r0.<init>(r1, r3)
            throw r0
        L44:
            com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException r3 = new com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException
            java.lang.String r0 = "Could not get remote context."
            r3.<init>(r0)
            throw r3
        L4c:
            java.lang.Object r3 = r2.zzb
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamic.RemoteCreator.getRemoteCreatorInstance(android.content.Context):java.lang.Object");
    }
}
