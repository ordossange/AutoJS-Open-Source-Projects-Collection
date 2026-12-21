package com.google.android.gms.common.util;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzc {
    private static final Pattern zza;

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
            java.lang.String r0 = "\\\\u[0-9a-fA-F]{4}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.gms.common.util.zzc.zza = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.zzc.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String zza(java.lang.String r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L74
            java.util.regex.Pattern r0 = com.google.android.gms.common.util.zzc.zza
            java.util.regex.Matcher r0 = r0.matcher(r7)
            r1 = 0
            r2 = 0
        L13:
            boolean r3 = r0.find()
            if (r3 == 0) goto L60
            if (r2 != 0) goto L20
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
        L20:
            int r3 = r0.start()
            r4 = r3
        L25:
            r5 = 92
            if (r4 < 0) goto L32
            char r6 = r7.charAt(r4)
            if (r6 != r5) goto L32
            int r4 = r4 + (-1)
            goto L25
        L32:
            int r3 = r3 - r4
            r4 = 2
            int r3 = r3 % r4
            if (r3 == 0) goto L13
            java.lang.String r3 = r0.group()
            java.lang.String r3 = r3.substring(r4)
            r4 = 16
            int r3 = java.lang.Integer.parseInt(r3, r4)
            int r4 = r0.start()
            r2.append(r7, r1, r4)
            if (r3 != r5) goto L54
            java.lang.String r1 = "\\\\"
            r2.append(r1)
            goto L5b
        L54:
            char[] r1 = java.lang.Character.toChars(r3)
            r2.append(r1)
        L5b:
            int r1 = r0.end()
            goto L13
        L60:
            if (r2 != 0) goto L63
            return r7
        L63:
            int r3 = r0.regionEnd()
            if (r1 >= r3) goto L70
            int r0 = r0.regionEnd()
            r2.append(r7, r1, r0)
        L70:
            java.lang.String r7 = r2.toString()
        L74:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.zzc.zza(java.lang.String):java.lang.String");
    }
}
