package androidx.core.content;

import kotlin.Metadata;

/* JADX INFO: compiled from: ContentValues.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "Lkotlin/Pair;", "", "", "pairs", "Landroid/content/ContentValues;", "contentValuesOf", "([Lkotlin/Pair;)Landroid/content/ContentValues;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContentValuesKt {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final android.content.ContentValues contentValuesOf(kotlin.Pair<java.lang.String, ? extends java.lang.Object>... r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.ContentValues r0 = new android.content.ContentValues
            int r1 = r6.length
            r0.<init>(r1)
            int r1 = r6.length
            r2 = 0
        Ld:
            if (r2 >= r1) goto Laa
            r3 = r6[r2]
            java.lang.Object r4 = r3.component1()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.component2()
            if (r3 != 0) goto L21
            r0.putNull(r4)
            goto L7a
        L21:
            boolean r5 = r3 instanceof java.lang.String
            if (r5 == 0) goto L2b
            java.lang.String r3 = (java.lang.String) r3
            r0.put(r4, r3)
            goto L7a
        L2b:
            boolean r5 = r3 instanceof java.lang.Integer
            if (r5 == 0) goto L35
            java.lang.Integer r3 = (java.lang.Integer) r3
            r0.put(r4, r3)
            goto L7a
        L35:
            boolean r5 = r3 instanceof java.lang.Long
            if (r5 == 0) goto L3f
            java.lang.Long r3 = (java.lang.Long) r3
            r0.put(r4, r3)
            goto L7a
        L3f:
            boolean r5 = r3 instanceof java.lang.Boolean
            if (r5 == 0) goto L49
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r0.put(r4, r3)
            goto L7a
        L49:
            boolean r5 = r3 instanceof java.lang.Float
            if (r5 == 0) goto L53
            java.lang.Float r3 = (java.lang.Float) r3
            r0.put(r4, r3)
            goto L7a
        L53:
            boolean r5 = r3 instanceof java.lang.Double
            if (r5 == 0) goto L5d
            java.lang.Double r3 = (java.lang.Double) r3
            r0.put(r4, r3)
            goto L7a
        L5d:
            boolean r5 = r3 instanceof byte[]
            if (r5 == 0) goto L67
            byte[] r3 = (byte[]) r3
            r0.put(r4, r3)
            goto L7a
        L67:
            boolean r5 = r3 instanceof java.lang.Byte
            if (r5 == 0) goto L71
            java.lang.Byte r3 = (java.lang.Byte) r3
            r0.put(r4, r3)
            goto L7a
        L71:
            boolean r5 = r3 instanceof java.lang.Short
            if (r5 == 0) goto L7d
            java.lang.Short r3 = (java.lang.Short) r3
            r0.put(r4, r3)
        L7a:
            int r2 = r2 + 1
            goto Ld
        L7d:
            java.lang.Class r6 = r3.getClass()
            java.lang.String r6 = r6.getCanonicalName()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal value type "
            r1.<init>(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r1 = " for key \""
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.StringBuilder r6 = r6.append(r4)
            r1 = 34
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
        Laa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.ContentValuesKt.contentValuesOf(kotlin.Pair[]):android.content.ContentValues");
    }
}
