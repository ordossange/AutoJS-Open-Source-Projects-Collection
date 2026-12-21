package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzik;
import com.google.android.gms.internal.measurement.zzil;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzil<MessageType extends zzil<MessageType, BuilderType>, BuilderType extends zzik<MessageType, BuilderType>> implements zzlj {
    protected int zzb;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public zzil() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r0 = 0
            r1.zzb = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzil.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected static void zzbw(java.lang.Iterable r5, java.util.List r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.android.gms.internal.measurement.zzkk.zze(r5)
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.zzkr
            java.lang.String r1 = " is null."
            java.lang.String r2 = "Element at index "
            if (r0 == 0) goto L63
            com.google.android.gms.internal.measurement.zzkr r5 = (com.google.android.gms.internal.measurement.zzkr) r5
            java.util.List r5 = r5.zzh()
            r0 = r6
            com.google.android.gms.internal.measurement.zzkr r0 = (com.google.android.gms.internal.measurement.zzkr) r0
            int r6 = r6.size()
            java.util.Iterator r5 = r5.iterator()
        L21:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto Lbf
            java.lang.Object r3 = r5.next()
            if (r3 != 0) goto L53
            int r5 = r0.size()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            int r5 = r5 - r6
            r3.append(r5)
            r3.append(r1)
            java.lang.String r5 = r3.toString()
            int r1 = r0.size()
        L45:
            int r1 = r1 + (-1)
            if (r1 < r6) goto L4d
            r0.remove(r1)
            goto L45
        L4d:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            r6.<init>(r5)
            throw r6
        L53:
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.zzjb
            if (r4 == 0) goto L5d
            com.google.android.gms.internal.measurement.zzjb r3 = (com.google.android.gms.internal.measurement.zzjb) r3
            r0.zzi(r3)
            goto L21
        L5d:
            java.lang.String r3 = (java.lang.String) r3
            r0.add(r3)
            goto L21
        L63:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.zzlq
            if (r0 != 0) goto Lc0
            boolean r0 = r6 instanceof java.util.ArrayList
            if (r0 == 0) goto L81
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L81
            r0 = r6
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r3 = r6.size()
            r4 = r5
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            int r3 = r3 + r4
            r0.ensureCapacity(r3)
        L81:
            int r0 = r6.size()
            java.util.Iterator r5 = r5.iterator()
        L89:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto Lbf
            java.lang.Object r3 = r5.next()
            if (r3 != 0) goto Lbb
            int r5 = r6.size()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            int r5 = r5 - r0
            r3.append(r5)
            r3.append(r1)
            java.lang.String r5 = r3.toString()
            int r1 = r6.size()
        Lad:
            int r1 = r1 + (-1)
            if (r1 < r0) goto Lb5
            r6.remove(r1)
            goto Lad
        Lb5:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            r6.<init>(r5)
            throw r6
        Lbb:
            r6.add(r3)
            goto L89
        Lbf:
            return
        Lc0:
            java.util.Collection r5 = (java.util.Collection) r5
            r6.addAll(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzil.zzbw(java.lang.Iterable, java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int zzbu() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzil.zzbu():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.google.android.gms.internal.measurement.zzlj
    public final com.google.android.gms.internal.measurement.zzjb zzbv() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.zzbz()     // Catch: java.io.IOException -> L1d
            com.google.android.gms.internal.measurement.zzjb r1 = com.google.android.gms.internal.measurement.zzjb.zzb     // Catch: java.io.IOException -> L1d
            byte[] r0 = new byte[r0]     // Catch: java.io.IOException -> L1d
            com.google.android.gms.internal.measurement.zzjj r1 = com.google.android.gms.internal.measurement.zzjj.zzC(r0)     // Catch: java.io.IOException -> L1d
            r5.zzbN(r1)     // Catch: java.io.IOException -> L1d
            r1.zzD()     // Catch: java.io.IOException -> L1d
            com.google.android.gms.internal.measurement.zziy r1 = new com.google.android.gms.internal.measurement.zziy     // Catch: java.io.IOException -> L1d
            r1.<init>(r0)     // Catch: java.io.IOException -> L1d
            return r1
        L1d:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.Class r2 = r5.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Serializing "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = " to a ByteString threw an IOException (should never happen)."
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzil.zzbv():com.google.android.gms.internal.measurement.zzjb");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void zzbx(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzil.zzbx(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final byte[] zzby() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.zzbz()     // Catch: java.io.IOException -> L16
            byte[] r0 = new byte[r0]     // Catch: java.io.IOException -> L16
            com.google.android.gms.internal.measurement.zzjj r1 = com.google.android.gms.internal.measurement.zzjj.zzC(r0)     // Catch: java.io.IOException -> L16
            r5.zzbN(r1)     // Catch: java.io.IOException -> L16
            r1.zzD()     // Catch: java.io.IOException -> L16
            return r0
        L16:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.Class r2 = r5.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Serializing "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = " to a byte array threw an IOException (should never happen)."
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzil.zzby():byte[]");
    }
}
