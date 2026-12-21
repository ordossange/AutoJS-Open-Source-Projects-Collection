package org.apache.commons.lang3.time;

import java.text.Format;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
abstract class FormatCache<F extends Format> {
    static final int NONE = -1;
    private static final ConcurrentMap<MultipartKey, String> cDateTimeInstanceCache;
    private final ConcurrentMap<MultipartKey, F> cInstanceCache;

    protected abstract F createInstance(String str, TimeZone timeZone, Locale locale);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    FormatCache() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r1 = 7
            r0.<init>(r1)
            r2.cInstanceCache = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.<init>():void");
    }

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
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r1 = 7
            r0.<init>(r1)
            org.apache.commons.lang3.time.FormatCache.cDateTimeInstanceCache = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public F getInstance() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.TimeZone r0 = java.util.TimeZone.getDefault()
            java.util.Locale r1 = java.util.Locale.getDefault()
            r2 = 3
            java.text.Format r0 = r3.getDateTimeInstance(r2, r2, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.getInstance():java.text.Format");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public F getInstance(java.lang.String r3, java.util.TimeZone r4, java.util.Locale r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "pattern must not be null"
            org.apache.commons.lang3.Validate.notNull(r3, r1, r0)
            if (r4 != 0) goto L13
            java.util.TimeZone r4 = java.util.TimeZone.getDefault()
        L13:
            if (r5 != 0) goto L19
            java.util.Locale r5 = java.util.Locale.getDefault()
        L19:
            org.apache.commons.lang3.time.FormatCache$MultipartKey r0 = new org.apache.commons.lang3.time.FormatCache$MultipartKey
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r4, r5}
            r0.<init>(r1)
            java.util.concurrent.ConcurrentMap<org.apache.commons.lang3.time.FormatCache$MultipartKey, F extends java.text.Format> r1 = r2.cInstanceCache
            java.lang.Object r1 = r1.get(r0)
            java.text.Format r1 = (java.text.Format) r1
            if (r1 != 0) goto L3b
            java.text.Format r1 = r2.createInstance(r3, r4, r5)
            java.util.concurrent.ConcurrentMap<org.apache.commons.lang3.time.FormatCache$MultipartKey, F extends java.text.Format> r3 = r2.cInstanceCache
            java.lang.Object r3 = r3.putIfAbsent(r0, r1)
            java.text.Format r3 = (java.text.Format) r3
            if (r3 == 0) goto L3b
            r1 = r3
        L3b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.getInstance(java.lang.String, java.util.TimeZone, java.util.Locale):java.text.Format");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private F getDateTimeInstance(java.lang.Integer r2, java.lang.Integer r3, java.util.TimeZone r4, java.util.Locale r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto Lb
            java.util.Locale r5 = java.util.Locale.getDefault()
        Lb:
            java.lang.String r2 = getPatternForStyle(r2, r3, r5)
            java.text.Format r2 = r1.getInstance(r2, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.getDateTimeInstance(java.lang.Integer, java.lang.Integer, java.util.TimeZone, java.util.Locale):java.text.Format");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    F getDateTimeInstance(int r2, int r3, java.util.TimeZone r4, java.util.Locale r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.text.Format r2 = r1.getDateTimeInstance(r2, r3, r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.getDateTimeInstance(int, int, java.util.TimeZone, java.util.Locale):java.text.Format");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    F getDateInstance(int r2, java.util.TimeZone r3, java.util.Locale r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 0
            java.text.Format r2 = r1.getDateTimeInstance(r2, r0, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.getDateInstance(int, java.util.TimeZone, java.util.Locale):java.text.Format");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    F getTimeInstance(int r2, java.util.TimeZone r3, java.util.Locale r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.text.Format r2 = r1.getDateTimeInstance(r0, r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.getTimeInstance(int, java.util.TimeZone, java.util.Locale):java.text.Format");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.String getPatternForStyle(java.lang.Integer r3, java.lang.Integer r4, java.util.Locale r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.time.FormatCache$MultipartKey r0 = new org.apache.commons.lang3.time.FormatCache$MultipartKey
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r4, r5}
            r0.<init>(r1)
            java.util.concurrent.ConcurrentMap<org.apache.commons.lang3.time.FormatCache$MultipartKey, java.lang.String> r1 = org.apache.commons.lang3.time.FormatCache.cDateTimeInstanceCache
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L61
            if (r3 != 0) goto L23
            int r3 = r4.intValue()     // Catch: java.lang.ClassCastException -> L4c
            java.text.DateFormat r3 = java.text.DateFormat.getTimeInstance(r3, r5)     // Catch: java.lang.ClassCastException -> L4c
            goto L3a
        L23:
            if (r4 != 0) goto L2e
            int r3 = r3.intValue()     // Catch: java.lang.ClassCastException -> L4c
            java.text.DateFormat r3 = java.text.DateFormat.getDateInstance(r3, r5)     // Catch: java.lang.ClassCastException -> L4c
            goto L3a
        L2e:
            int r3 = r3.intValue()     // Catch: java.lang.ClassCastException -> L4c
            int r4 = r4.intValue()     // Catch: java.lang.ClassCastException -> L4c
            java.text.DateFormat r3 = java.text.DateFormat.getDateTimeInstance(r3, r4, r5)     // Catch: java.lang.ClassCastException -> L4c
        L3a:
            java.text.SimpleDateFormat r3 = (java.text.SimpleDateFormat) r3     // Catch: java.lang.ClassCastException -> L4c
            java.lang.String r3 = r3.toPattern()     // Catch: java.lang.ClassCastException -> L4c
            java.lang.Object r4 = r1.putIfAbsent(r0, r3)     // Catch: java.lang.ClassCastException -> L4c
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.ClassCastException -> L4c
            if (r4 == 0) goto L4a
            r2 = r4
            goto L61
        L4a:
            r2 = r3
            goto L61
        L4c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "No date time pattern for locale: "
            r4.<init>(r0)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L61:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.getPatternForStyle(java.lang.Integer, java.lang.Integer, java.util.Locale):java.lang.String");
    }

    private static class MultipartKey {
        private int hashCode;
        private final Object[] keys;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        MultipartKey(java.lang.Object... r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.keys = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.MultipartKey.<init>(java.lang.Object[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean equals(java.lang.Object r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object[] r0 = r1.keys
                org.apache.commons.lang3.time.FormatCache$MultipartKey r2 = (org.apache.commons.lang3.time.FormatCache.MultipartKey) r2
                java.lang.Object[] r2 = r2.keys
                boolean r2 = java.util.Arrays.equals(r0, r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.MultipartKey.equals(java.lang.Object):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int hashCode() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.hashCode
                if (r0 != 0) goto L20
                java.lang.Object[] r0 = r5.keys
                int r1 = r0.length
                r2 = 0
                r3 = r2
            Le:
                if (r2 >= r1) goto L1e
                r4 = r0[r2]
                if (r4 == 0) goto L1b
                int r3 = r3 * 7
                int r4 = r4.hashCode()
                int r3 = r3 + r4
            L1b:
                int r2 = r2 + 1
                goto Le
            L1e:
                r5.hashCode = r3
            L20:
                int r0 = r5.hashCode
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.FormatCache.MultipartKey.hashCode():int");
        }
    }
}
