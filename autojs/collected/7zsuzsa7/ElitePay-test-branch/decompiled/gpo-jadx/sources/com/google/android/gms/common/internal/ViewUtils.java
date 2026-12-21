package com.google.android.gms.common.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public class ViewUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ViewUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.ViewUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String getXmlAttributeString(java.lang.String r2, java.lang.String r3, android.content.Context r4, android.util.AttributeSet r5, boolean r6, boolean r7, java.lang.String r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto L9
            r2 = 0
            goto Ld
        L9:
            java.lang.String r2 = r5.getAttributeValue(r2, r3)
        Ld:
            if (r2 == 0) goto L86
            java.lang.String r5 = "@string/"
            boolean r5 = r2.startsWith(r5)
            if (r5 == 0) goto L86
            if (r6 == 0) goto L86
            r5 = 8
            java.lang.String r5 = r2.substring(r5)
            java.lang.String r6 = r4.getPackageName()
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.res.Resources r4 = r4.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L45
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: android.content.res.Resources.NotFoundException -> L45
            r1.<init>()     // Catch: android.content.res.Resources.NotFoundException -> L45
            r1.append(r6)     // Catch: android.content.res.Resources.NotFoundException -> L45
            java.lang.String r6 = ":string/"
            r1.append(r6)     // Catch: android.content.res.Resources.NotFoundException -> L45
            r1.append(r5)     // Catch: android.content.res.Resources.NotFoundException -> L45
            java.lang.String r5 = r1.toString()     // Catch: android.content.res.Resources.NotFoundException -> L45
            r6 = 1
            r4.getValue(r5, r0, r6)     // Catch: android.content.res.Resources.NotFoundException -> L45
            goto L5e
        L45:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Could not find resource for "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r5 = ": "
            r4.append(r5)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            android.util.Log.w(r8, r4)
        L5e:
            java.lang.CharSequence r4 = r0.string
            if (r4 == 0) goto L69
            java.lang.CharSequence r2 = r0.string
            java.lang.String r2 = r2.toString()
            goto L86
        L69:
            java.lang.String r4 = r0.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Resource "
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r6 = " was not a string: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            android.util.Log.w(r8, r4)
        L86:
            if (r7 == 0) goto La0
            if (r2 != 0) goto La0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Required XML attribute \""
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = "\" missing"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            android.util.Log.w(r8, r3)
        La0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.ViewUtils.getXmlAttributeString(java.lang.String, java.lang.String, android.content.Context, android.util.AttributeSet, boolean, boolean, java.lang.String):java.lang.String");
    }
}
