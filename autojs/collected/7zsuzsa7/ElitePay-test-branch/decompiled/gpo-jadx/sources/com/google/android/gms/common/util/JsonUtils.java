package com.google.android.gms.common.util;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes.dex */
public final class JsonUtils {
    private static final Pattern zza;
    private static final Pattern zzb;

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
            java.lang.String r0 = "\\\\."
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.gms.common.util.JsonUtils.zza = r0
            java.lang.String r0 = "[\\\\\"/\b\f\n\r\t]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.gms.common.util.JsonUtils.zzb = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.JsonUtils.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private JsonUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.JsonUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean areJsonValuesEquivalent(java.lang.Object r5, java.lang.Object r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r5 != 0) goto Lc
            if (r6 == 0) goto Lb
            goto Lc
        Lb:
            return r0
        Lc:
            r1 = 0
            if (r5 == 0) goto L8a
            if (r6 != 0) goto L13
            goto L8a
        L13:
            boolean r2 = r5 instanceof org.json.JSONObject
            if (r2 == 0) goto L54
            boolean r2 = r6 instanceof org.json.JSONObject
            if (r2 == 0) goto L54
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            int r2 = r5.length()
            int r3 = r6.length()
            if (r2 == r3) goto L2a
            return r1
        L2a:
            java.util.Iterator r2 = r5.keys()
        L2e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L53
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = r6.has(r3)
            if (r4 != 0) goto L41
            return r1
        L41:
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r3)     // Catch: org.json.JSONException -> L52
            java.lang.Object r4 = r5.get(r3)     // Catch: org.json.JSONException -> L52
            java.lang.Object r3 = r6.get(r3)     // Catch: org.json.JSONException -> L52
            boolean r3 = areJsonValuesEquivalent(r4, r3)     // Catch: org.json.JSONException -> L52
            if (r3 != 0) goto L2e
        L52:
            return r1
        L53:
            return r0
        L54:
            boolean r2 = r5 instanceof org.json.JSONArray
            if (r2 == 0) goto L85
            boolean r2 = r6 instanceof org.json.JSONArray
            if (r2 == 0) goto L85
            org.json.JSONArray r5 = (org.json.JSONArray) r5
            org.json.JSONArray r6 = (org.json.JSONArray) r6
            int r2 = r5.length()
            int r3 = r6.length()
            if (r2 != r3) goto L84
            r2 = r1
        L6b:
            int r3 = r5.length()
            if (r2 >= r3) goto L83
            java.lang.Object r3 = r5.get(r2)     // Catch: org.json.JSONException -> L82
            java.lang.Object r4 = r6.get(r2)     // Catch: org.json.JSONException -> L82
            boolean r3 = areJsonValuesEquivalent(r3, r4)     // Catch: org.json.JSONException -> L82
            if (r3 == 0) goto L82
            int r2 = r2 + 1
            goto L6b
        L82:
            return r1
        L83:
            return r0
        L84:
            return r1
        L85:
            boolean r5 = r5.equals(r6)
            return r5
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.JsonUtils.areJsonValuesEquivalent(java.lang.Object, java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String escapeString(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L7a
            java.util.regex.Pattern r0 = com.google.android.gms.common.util.JsonUtils.zzb
            java.util.regex.Matcher r0 = r0.matcher(r4)
            r1 = 0
        L12:
            boolean r2 = r0.find()
            if (r2 == 0) goto L70
            if (r1 != 0) goto L1f
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>()
        L1f:
            java.lang.String r2 = r0.group()
            r3 = 0
            char r2 = r2.charAt(r3)
            r3 = 12
            if (r2 == r3) goto L6a
            r3 = 13
            if (r2 == r3) goto L64
            r3 = 34
            if (r2 == r3) goto L5e
            r3 = 47
            if (r2 == r3) goto L58
            r3 = 92
            if (r2 == r3) goto L52
            switch(r2) {
                case 8: goto L4c;
                case 9: goto L46;
                case 10: goto L40;
                default: goto L3f;
            }
        L3f:
            goto L12
        L40:
            java.lang.String r2 = "\\\\n"
            r0.appendReplacement(r1, r2)
            goto L12
        L46:
            java.lang.String r2 = "\\\\t"
            r0.appendReplacement(r1, r2)
            goto L12
        L4c:
            java.lang.String r2 = "\\\\b"
            r0.appendReplacement(r1, r2)
            goto L12
        L52:
            java.lang.String r2 = "\\\\\\\\"
            r0.appendReplacement(r1, r2)
            goto L12
        L58:
            java.lang.String r2 = "\\\\/"
            r0.appendReplacement(r1, r2)
            goto L12
        L5e:
            java.lang.String r2 = "\\\\\\\""
            r0.appendReplacement(r1, r2)
            goto L12
        L64:
            java.lang.String r2 = "\\\\r"
            r0.appendReplacement(r1, r2)
            goto L12
        L6a:
            java.lang.String r2 = "\\\\f"
            r0.appendReplacement(r1, r2)
            goto L12
        L70:
            if (r1 != 0) goto L73
            return r4
        L73:
            r0.appendTail(r1)
            java.lang.String r4 = r1.toString()
        L7a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.JsonUtils.escapeString(java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String unescapeString(java.lang.String r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L8e
            java.lang.String r4 = com.google.android.gms.common.util.zzc.zza(r4)
            java.util.regex.Pattern r0 = com.google.android.gms.common.util.JsonUtils.zza
            java.util.regex.Matcher r0 = r0.matcher(r4)
            r1 = 0
        L16:
            boolean r2 = r0.find()
            if (r2 == 0) goto L84
            if (r1 != 0) goto L23
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>()
        L23:
            java.lang.String r2 = r0.group()
            r3 = 1
            char r2 = r2.charAt(r3)
            r3 = 34
            if (r2 == r3) goto L7e
            r3 = 47
            if (r2 == r3) goto L78
            r3 = 92
            if (r2 == r3) goto L72
            r3 = 98
            if (r2 == r3) goto L6c
            r3 = 102(0x66, float:1.43E-43)
            if (r2 == r3) goto L66
            r3 = 110(0x6e, float:1.54E-43)
            if (r2 == r3) goto L60
            r3 = 114(0x72, float:1.6E-43)
            if (r2 == r3) goto L5a
            r3 = 116(0x74, float:1.63E-43)
            if (r2 != r3) goto L52
            java.lang.String r2 = "\t"
            r0.appendReplacement(r1, r2)
            goto L16
        L52:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Found an escaped character that should never be."
            r4.<init>(r0)
            throw r4
        L5a:
            java.lang.String r2 = "\r"
            r0.appendReplacement(r1, r2)
            goto L16
        L60:
            java.lang.String r2 = "\n"
            r0.appendReplacement(r1, r2)
            goto L16
        L66:
            java.lang.String r2 = "\f"
            r0.appendReplacement(r1, r2)
            goto L16
        L6c:
            java.lang.String r2 = "\b"
            r0.appendReplacement(r1, r2)
            goto L16
        L72:
            java.lang.String r2 = "\\\\"
            r0.appendReplacement(r1, r2)
            goto L16
        L78:
            java.lang.String r2 = "/"
            r0.appendReplacement(r1, r2)
            goto L16
        L7e:
            java.lang.String r2 = "\""
            r0.appendReplacement(r1, r2)
            goto L16
        L84:
            if (r1 != 0) goto L87
            return r4
        L87:
            r0.appendTail(r1)
            java.lang.String r4 = r1.toString()
        L8e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.util.JsonUtils.unescapeString(java.lang.String):java.lang.String");
    }
}
