package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastJsonResponse;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Stack;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class FastParser<T extends FastJsonResponse> {
    private static final char[] zaa;
    private static final char[] zab;
    private static final char[] zac;
    private static final char[] zad;
    private static final char[] zae;
    private static final char[] zaf;
    private static final zai<Integer> zag;
    private static final zai<Long> zah;
    private static final zai<Float> zai;
    private static final zai<Double> zaj;
    private static final zai<Boolean> zak;
    private static final zai<String> zal;
    private static final zai<BigInteger> zam;
    private static final zai<BigDecimal> zan;
    private final char[] zao;
    private final char[] zap;
    private final char[] zaq;
    private final StringBuilder zar;
    private final StringBuilder zas;
    private final Stack<Integer> zat;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class ParseException extends Exception {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ParseException(java.lang.String r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.ParseException.<init>(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ParseException(java.lang.String r2, java.lang.Throwable r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r2 = "Error instantiating inner object"
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.ParseException.<init>(java.lang.String, java.lang.Throwable):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ParseException(java.lang.Throwable r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.ParseException.<init>(java.lang.Throwable):void");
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
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 3
            char[] r1 = new char[r0]
            r1 = {x006e: FILL_ARRAY_DATA , data: [117, 108, 108} // fill-array
            com.google.android.gms.common.server.response.FastParser.zaa = r1
            char[] r0 = new char[r0]
            r0 = {x0076: FILL_ARRAY_DATA , data: [114, 117, 101} // fill-array
            com.google.android.gms.common.server.response.FastParser.zab = r0
            r0 = 4
            char[] r1 = new char[r0]
            r1 = {x007e: FILL_ARRAY_DATA , data: [114, 117, 101, 34} // fill-array
            com.google.android.gms.common.server.response.FastParser.zac = r1
            char[] r0 = new char[r0]
            r0 = {x0086: FILL_ARRAY_DATA , data: [97, 108, 115, 101} // fill-array
            com.google.android.gms.common.server.response.FastParser.zad = r0
            r0 = 5
            char[] r0 = new char[r0]
            r0 = {x008e: FILL_ARRAY_DATA , data: [97, 108, 115, 101, 34} // fill-array
            com.google.android.gms.common.server.response.FastParser.zae = r0
            r0 = 1
            char[] r0 = new char[r0]
            r1 = 10
            r2 = 0
            r0[r2] = r1
            com.google.android.gms.common.server.response.FastParser.zaf = r0
            com.google.android.gms.common.server.response.zaa r0 = new com.google.android.gms.common.server.response.zaa
            r0.<init>()
            com.google.android.gms.common.server.response.FastParser.zag = r0
            com.google.android.gms.common.server.response.zab r0 = new com.google.android.gms.common.server.response.zab
            r0.<init>()
            com.google.android.gms.common.server.response.FastParser.zah = r0
            com.google.android.gms.common.server.response.zac r0 = new com.google.android.gms.common.server.response.zac
            r0.<init>()
            com.google.android.gms.common.server.response.FastParser.zai = r0
            com.google.android.gms.common.server.response.zad r0 = new com.google.android.gms.common.server.response.zad
            r0.<init>()
            com.google.android.gms.common.server.response.FastParser.zaj = r0
            com.google.android.gms.common.server.response.zae r0 = new com.google.android.gms.common.server.response.zae
            r0.<init>()
            com.google.android.gms.common.server.response.FastParser.zak = r0
            com.google.android.gms.common.server.response.zaf r0 = new com.google.android.gms.common.server.response.zaf
            r0.<init>()
            com.google.android.gms.common.server.response.FastParser.zal = r0
            com.google.android.gms.common.server.response.zag r0 = new com.google.android.gms.common.server.response.zag
            r0.<init>()
            com.google.android.gms.common.server.response.FastParser.zam = r0
            com.google.android.gms.common.server.response.zah r0 = new com.google.android.gms.common.server.response.zah
            r0.<init>()
            com.google.android.gms.common.server.response.FastParser.zan = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FastParser() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.<init>()
            r0 = 1
            char[] r0 = new char[r0]
            r3.zao = r0
            r0 = 32
            char[] r1 = new char[r0]
            r3.zap = r1
            r1 = 1024(0x400, float:1.435E-42)
            char[] r2 = new char[r1]
            r3.zaq = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r3.zar = r2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r3.zas = r0
            java.util.Stack r0 = new java.util.Stack
            r0.<init>()
            r3.zat = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.lang.String zaA(java.io.BufferedReader r8, char[] r9, java.lang.StringBuilder r10, char[] r11) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r10.setLength(r0)
            int r1 = r9.length
            r8.mark(r1)
            r1 = r0
            r2 = r1
        Lf:
            int r3 = r8.read(r9)
            r4 = -1
            if (r3 == r4) goto L6d
            r4 = r0
        L17:
            if (r4 >= r3) goto L65
            char r5 = r9[r4]
            boolean r6 = java.lang.Character.isISOControl(r5)
            if (r6 == 0) goto L36
            if (r11 == 0) goto L2e
            r6 = r0
        L24:
            if (r6 > 0) goto L2e
            char r7 = r11[r6]
            if (r7 != r5) goto L2b
            goto L36
        L2b:
            int r6 = r6 + 1
            goto L24
        L2e:
            com.google.android.gms.common.server.response.FastParser$ParseException r8 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r9 = "Unexpected control character while reading string"
            r8.<init>(r9)
            throw r8
        L36:
            r6 = 34
            r7 = 1
            if (r5 != r6) goto L58
            if (r2 != 0) goto L61
            r10.append(r9, r0, r4)
            r8.reset()
            int r4 = r4 + r7
            long r2 = (long) r4
            r8.skip(r2)
            if (r1 == 0) goto L53
            java.lang.String r8 = r10.toString()
            java.lang.String r8 = com.google.android.gms.common.util.JsonUtils.unescapeString(r8)
            return r8
        L53:
            java.lang.String r8 = r10.toString()
            return r8
        L58:
            r6 = 92
            if (r5 != r6) goto L61
            r1 = r2 ^ 1
            r2 = r1
            r1 = r7
            goto L62
        L61:
            r2 = r0
        L62:
            int r4 = r4 + 1
            goto L17
        L65:
            r10.append(r9, r0, r3)
            int r3 = r9.length
            r8.mark(r3)
            goto Lf
        L6d:
            com.google.android.gms.common.server.response.FastParser$ParseException r8 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r9 = "Unexpected EOF while parsing string"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zaA(java.io.BufferedReader, char[], java.lang.StringBuilder, char[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ double zaa(com.google.android.gms.common.server.response.FastParser r1, java.io.BufferedReader r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r1 = r1.zaj(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zaa(com.google.android.gms.common.server.response.FastParser, java.io.BufferedReader):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ float zab(com.google.android.gms.common.server.response.FastParser r1, java.io.BufferedReader r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = r1.zak(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zab(com.google.android.gms.common.server.response.FastParser, java.io.BufferedReader):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ int zac(com.google.android.gms.common.server.response.FastParser r1, java.io.BufferedReader r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.zal(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zac(com.google.android.gms.common.server.response.FastParser, java.io.BufferedReader):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ long zad(com.google.android.gms.common.server.response.FastParser r1, java.io.BufferedReader r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r1 = r1.zan(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zad(com.google.android.gms.common.server.response.FastParser, java.io.BufferedReader):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ java.lang.String zae(com.google.android.gms.common.server.response.FastParser r1, java.io.BufferedReader r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = r1.zao(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zae(com.google.android.gms.common.server.response.FastParser, java.io.BufferedReader):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ java.math.BigDecimal zaf(com.google.android.gms.common.server.response.FastParser r1, java.io.BufferedReader r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.math.BigDecimal r1 = r1.zas(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zaf(com.google.android.gms.common.server.response.FastParser, java.io.BufferedReader):java.math.BigDecimal");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ java.math.BigInteger zag(com.google.android.gms.common.server.response.FastParser r1, java.io.BufferedReader r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.math.BigInteger r1 = r1.zat(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zag(com.google.android.gms.common.server.response.FastParser, java.io.BufferedReader):java.math.BigInteger");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* bridge */ /* synthetic */ boolean zah(com.google.android.gms.common.server.response.FastParser r1, java.io.BufferedReader r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3 = 0
            boolean r1 = r1.zay(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zah(com.google.android.gms.common.server.response.FastParser, java.io.BufferedReader, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final char zai(java.io.BufferedReader r4) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r3.zao
            int r0 = r4.read(r0)
            r1 = 0
            r2 = -1
            if (r0 == r2) goto L27
        Lf:
            char[] r0 = r3.zao
            char r0 = r0[r1]
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 == 0) goto L22
            char[] r0 = r3.zao
            int r0 = r4.read(r0)
            if (r0 != r2) goto Lf
            return r1
        L22:
            char[] r4 = r3.zao
            char r4 = r4[r1]
            return r4
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zai(java.io.BufferedReader):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final double zaj(java.io.BufferedReader r4) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r3.zaq
            int r4 = r3.zam(r4, r0)
            if (r4 != 0) goto L10
            r0 = 0
            return r0
        L10:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r3.zaq
            r2 = 0
            r0.<init>(r1, r2, r4)
            double r0 = java.lang.Double.parseDouble(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zaj(java.io.BufferedReader):double");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final float zak(java.io.BufferedReader r4) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r3.zaq
            int r4 = r3.zam(r4, r0)
            if (r4 != 0) goto Lf
            r4 = 0
            return r4
        Lf:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r3.zaq
            r2 = 0
            r0.<init>(r1, r2, r4)
            float r4 = java.lang.Float.parseFloat(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zak(java.io.BufferedReader):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int zal(java.io.BufferedReader r12) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r11.zaq
            int r12 = r11.zam(r12, r0)
            r0 = 0
            if (r12 != 0) goto Lf
            return r0
        Lf:
            char[] r1 = r11.zaq
            if (r12 <= 0) goto L7c
            char r2 = r1[r0]
            r3 = 45
            if (r2 != r3) goto L1c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L1f
        L1c:
            r4 = -2147483647(0xffffffff80000001, float:-1.4E-45)
        L1f:
            r5 = 1
            if (r2 != r3) goto L24
            r2 = r5
            goto L25
        L24:
            r2 = r0
        L25:
            java.lang.String r3 = "Unexpected non-digit character"
            r6 = 10
            if (r2 >= r12) goto L3d
            int r0 = r2 + 1
            char r7 = r1[r2]
            int r7 = java.lang.Character.digit(r7, r6)
            if (r7 < 0) goto L37
            int r7 = -r7
            goto L3f
        L37:
            com.google.android.gms.common.server.response.FastParser$ParseException r12 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r12.<init>(r3)
            throw r12
        L3d:
            r7 = r0
            r0 = r2
        L3f:
            if (r0 >= r12) goto L6d
            int r8 = r0 + 1
            char r0 = r1[r0]
            int r0 = java.lang.Character.digit(r0, r6)
            if (r0 < 0) goto L67
            r9 = -214748364(0xfffffffff3333334, float:-1.4197688E31)
            java.lang.String r10 = "Number too large"
            if (r7 < r9) goto L61
            int r7 = r7 * 10
            int r9 = r4 + r0
            if (r7 < r9) goto L5b
            int r7 = r7 - r0
            r0 = r8
            goto L3f
        L5b:
            com.google.android.gms.common.server.response.FastParser$ParseException r12 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r12.<init>(r10)
            throw r12
        L61:
            com.google.android.gms.common.server.response.FastParser$ParseException r12 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r12.<init>(r10)
            throw r12
        L67:
            com.google.android.gms.common.server.response.FastParser$ParseException r12 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r12.<init>(r3)
            throw r12
        L6d:
            if (r2 == 0) goto L7a
            if (r0 <= r5) goto L72
            goto L7b
        L72:
            com.google.android.gms.common.server.response.FastParser$ParseException r12 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r0 = "No digits to parse"
            r12.<init>(r0)
            throw r12
        L7a:
            int r7 = -r7
        L7b:
            return r7
        L7c:
            com.google.android.gms.common.server.response.FastParser$ParseException r12 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r0 = "No number to parse"
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zal(java.io.BufferedReader):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final int zam(java.io.BufferedReader r11, char[] r12) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char r0 = r10.zai(r11)
            java.lang.String r1 = "Unexpected EOF"
            if (r0 == 0) goto La2
            r2 = 44
            if (r0 == r2) goto L9a
            r3 = 110(0x6e, float:1.54E-43)
            r4 = 0
            if (r0 != r3) goto L1c
            char[] r12 = com.google.android.gms.common.server.response.FastParser.zaa
            r10.zax(r11, r12)
            return r4
        L1c:
            r3 = 1024(0x400, float:1.435E-42)
            r11.mark(r3)
            r5 = 34
            r6 = -1
            r7 = 1
            if (r0 != r5) goto L5b
            r0 = r4
            r2 = r0
        L29:
            if (r0 >= r3) goto L8a
            int r8 = r11.read(r12, r0, r7)
            if (r8 == r6) goto L8a
            char r8 = r12[r0]
            boolean r9 = java.lang.Character.isISOControl(r8)
            if (r9 != 0) goto L53
            if (r8 != r5) goto L48
            if (r2 == 0) goto L3e
            goto L4f
        L3e:
            r11.reset()
            int r12 = r0 + 1
            long r1 = (long) r12
            r11.skip(r1)
            return r0
        L48:
            r9 = 92
            if (r8 != r9) goto L4f
            r2 = r2 ^ 1
            goto L50
        L4f:
            r2 = r4
        L50:
            int r0 = r0 + 1
            goto L29
        L53:
            com.google.android.gms.common.server.response.FastParser$ParseException r11 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r12 = "Unexpected control character while reading string"
            r11.<init>(r12)
            throw r11
        L5b:
            r12[r4] = r0
            r0 = r7
        L5e:
            if (r0 >= r3) goto L8a
            int r5 = r11.read(r12, r0, r7)
            if (r5 == r6) goto L8a
            char r5 = r12[r0]
            r8 = 125(0x7d, float:1.75E-43)
            if (r5 == r8) goto L7e
            if (r5 == r2) goto L7e
            boolean r5 = java.lang.Character.isWhitespace(r5)
            if (r5 != 0) goto L7e
            char r5 = r12[r0]
            r8 = 93
            if (r5 != r8) goto L7b
            goto L7e
        L7b:
            int r0 = r0 + 1
            goto L5e
        L7e:
            r11.reset()
            int r1 = r0 + (-1)
            long r1 = (long) r1
            r11.skip(r1)
            r12[r0] = r4
            return r0
        L8a:
            if (r0 != r3) goto L94
            com.google.android.gms.common.server.response.FastParser$ParseException r11 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r12 = "Absurdly long value"
            r11.<init>(r12)
            throw r11
        L94:
            com.google.android.gms.common.server.response.FastParser$ParseException r11 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r11.<init>(r1)
            throw r11
        L9a:
            com.google.android.gms.common.server.response.FastParser$ParseException r11 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r12 = "Missing value"
            r11.<init>(r12)
            throw r11
        La2:
            com.google.android.gms.common.server.response.FastParser$ParseException r11 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r11.<init>(r1)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zam(java.io.BufferedReader, char[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final long zan(java.io.BufferedReader r18) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r17 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r17
            char[] r1 = r0.zaq
            r2 = r18
            int r1 = r0.zam(r2, r1)
            r2 = 0
            if (r1 != 0) goto L14
            return r2
        L14:
            char[] r4 = r0.zaq
            if (r1 <= 0) goto L91
            r5 = 0
            char r6 = r4[r5]
            r7 = 45
            if (r6 != r7) goto L22
            r8 = -9223372036854775808
            goto L27
        L22:
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L27:
            r10 = 1
            if (r6 != r7) goto L2b
            r5 = r10
        L2b:
            java.lang.String r6 = "Unexpected non-digit character"
            r7 = 10
            if (r5 >= r1) goto L44
            int r2 = r5 + 1
            char r3 = r4[r5]
            int r3 = java.lang.Character.digit(r3, r7)
            if (r3 < 0) goto L3e
            int r3 = -r3
            long r11 = (long) r3
            goto L46
        L3e:
            com.google.android.gms.common.server.response.FastParser$ParseException r1 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r1.<init>(r6)
            throw r1
        L44:
            r11 = r2
            r2 = r5
        L46:
            if (r2 >= r1) goto L82
            int r3 = r2 + 1
            char r2 = r4[r2]
            int r2 = java.lang.Character.digit(r2, r7)
            if (r2 < 0) goto L7c
            r13 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r13 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            java.lang.String r14 = "Number too large"
            if (r13 < 0) goto L76
            r15 = 10
            long r11 = r11 * r15
            r18 = r1
            long r0 = (long) r2
            long r15 = r8 + r0
            int r2 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r2 < 0) goto L70
            long r11 = r11 - r0
            r0 = r17
            r1 = r18
            r2 = r3
            goto L46
        L70:
            com.google.android.gms.common.server.response.FastParser$ParseException r0 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r0.<init>(r14)
            throw r0
        L76:
            com.google.android.gms.common.server.response.FastParser$ParseException r0 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r0.<init>(r14)
            throw r0
        L7c:
            com.google.android.gms.common.server.response.FastParser$ParseException r0 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r0.<init>(r6)
            throw r0
        L82:
            if (r5 == 0) goto L8f
            if (r2 <= r10) goto L87
            goto L90
        L87:
            com.google.android.gms.common.server.response.FastParser$ParseException r0 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r1 = "No digits to parse"
            r0.<init>(r1)
            throw r0
        L8f:
            long r11 = -r11
        L90:
            return r11
        L91:
            com.google.android.gms.common.server.response.FastParser$ParseException r0 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r1 = "No number to parse"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zan(java.io.BufferedReader):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.lang.String zao(java.io.BufferedReader r4) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r3.zap
            java.lang.StringBuilder r1 = r3.zar
            r2 = 0
            java.lang.String r4 = r3.zap(r4, r0, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zao(java.io.BufferedReader):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.lang.String zap(java.io.BufferedReader r3, char[] r4, java.lang.StringBuilder r5, char[] r6) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char r0 = r2.zai(r3)
            r1 = 34
            if (r0 == r1) goto L20
            r4 = 110(0x6e, float:1.54E-43)
            if (r0 != r4) goto L18
            char[] r4 = com.google.android.gms.common.server.response.FastParser.zaa
            r2.zax(r3, r4)
            r3 = 0
            return r3
        L18:
            com.google.android.gms.common.server.response.FastParser$ParseException r3 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r4 = "Expected string"
            r3.<init>(r4)
            throw r3
        L20:
            java.lang.String r3 = zaA(r3, r4, r5, r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zap(java.io.BufferedReader, char[], java.lang.StringBuilder, char[]):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.lang.String zaq(java.io.BufferedReader r5) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Stack<java.lang.Integer> r0 = r4.zat
            r1 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0.push(r2)
            char r0 = r4.zai(r5)
            r2 = 34
            r3 = 0
            if (r0 == r2) goto L49
            r5 = 93
            if (r0 == r5) goto L3d
            r5 = 125(0x7d, float:1.75E-43)
            if (r0 != r5) goto L24
            r4.zaw(r1)
            return r3
        L24:
            com.google.android.gms.common.server.response.FastParser$ParseException r5 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 19
            r1.<init>(r2)
            java.lang.String r2 = "Unexpected token: "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r5.<init>(r0)
            throw r5
        L3d:
            r4.zaw(r1)
            r5 = 1
            r4.zaw(r5)
            r5 = 5
            r4.zaw(r5)
            return r3
        L49:
            java.util.Stack<java.lang.Integer> r0 = r4.zat
            r1 = 3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0.push(r2)
            char[] r0 = r4.zap
            java.lang.StringBuilder r2 = r4.zar
            java.lang.String r0 = zaA(r5, r0, r2, r3)
            r4.zaw(r1)
            char r5 = r4.zai(r5)
            r1 = 58
            if (r5 != r1) goto L67
            return r0
        L67:
            com.google.android.gms.common.server.response.FastParser$ParseException r5 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r0 = "Expected key/value separator"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zaq(java.io.BufferedReader):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.lang.String zar(java.io.BufferedReader r18) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zar(java.io.BufferedReader):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.math.BigDecimal zas(java.io.BufferedReader r5) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r4.zaq
            int r5 = r4.zam(r5, r0)
            if (r5 != 0) goto Lf
            r5 = 0
            return r5
        Lf:
            java.math.BigDecimal r0 = new java.math.BigDecimal
            java.lang.String r1 = new java.lang.String
            char[] r2 = r4.zaq
            r3 = 0
            r1.<init>(r2, r3, r5)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zas(java.io.BufferedReader):java.math.BigDecimal");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final java.math.BigInteger zat(java.io.BufferedReader r5) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char[] r0 = r4.zaq
            int r5 = r4.zam(r5, r0)
            if (r5 != 0) goto Lf
            r5 = 0
            return r5
        Lf:
            java.math.BigInteger r0 = new java.math.BigInteger
            java.lang.String r1 = new java.lang.String
            char[] r2 = r4.zaq
            r3 = 0
            r1.<init>(r2, r3, r5)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zat(java.io.BufferedReader):java.math.BigInteger");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final <O> java.util.ArrayList<O> zau(java.io.BufferedReader r5, com.google.android.gms.common.server.response.zai<O> r6) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char r0 = r4.zai(r5)
            r1 = 110(0x6e, float:1.54E-43)
            if (r0 != r1) goto L14
            char[] r6 = com.google.android.gms.common.server.response.FastParser.zaa
            r4.zax(r5, r6)
            r5 = 0
            return r5
        L14:
            r1 = 91
            if (r0 != r1) goto L51
            java.util.Stack<java.lang.Integer> r0 = r4.zat
            r1 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r0.push(r2)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L27:
            r2 = 1024(0x400, float:1.435E-42)
            r5.mark(r2)
            char r2 = r4.zai(r5)
            if (r2 == 0) goto L49
            r3 = 44
            if (r2 == r3) goto L27
            r3 = 93
            if (r2 == r3) goto L45
            r5.reset()
            java.lang.Object r2 = r6.zaa(r4, r5)
            r0.add(r2)
            goto L27
        L45:
            r4.zaw(r1)
            return r0
        L49:
            com.google.android.gms.common.server.response.FastParser$ParseException r5 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r6 = "Unexpected EOF"
            r5.<init>(r6)
            throw r5
        L51:
            com.google.android.gms.common.server.response.FastParser$ParseException r5 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r6 = "Expected start of array"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zau(java.io.BufferedReader, com.google.android.gms.common.server.response.zai):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final <T extends com.google.android.gms.common.server.response.FastJsonResponse> java.util.ArrayList<T> zav(java.io.BufferedReader r11, com.google.android.gms.common.server.response.FastJsonResponse.Field<?, ?> r12) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Error instantiating inner object"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            char r2 = r10.zai(r11)
            r3 = 93
            r4 = 5
            if (r2 == r3) goto La1
            r5 = 110(0x6e, float:1.54E-43)
            if (r2 == r5) goto L97
            java.lang.String r5 = "Unexpected token: "
            r6 = 19
            r7 = 123(0x7b, float:1.72E-43)
            if (r2 != r7) goto L82
            java.util.Stack<java.lang.Integer> r2 = r10.zat
            r8 = 1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r2.push(r9)
        L2b:
            com.google.android.gms.common.server.response.FastJsonResponse r2 = r12.zad()     // Catch: java.lang.IllegalAccessException -> L74 java.lang.InstantiationException -> L7b
            boolean r9 = r10.zaz(r11, r2)     // Catch: java.lang.IllegalAccessException -> L74 java.lang.InstantiationException -> L7b
            if (r9 == 0) goto L73
            r1.add(r2)     // Catch: java.lang.IllegalAccessException -> L74 java.lang.InstantiationException -> L7b
            char r2 = r10.zai(r11)
            r9 = 44
            if (r2 == r9) goto L5b
            if (r2 != r3) goto L46
            r10.zaw(r4)
            return r1
        L46:
            com.google.android.gms.common.server.response.FastParser$ParseException r11 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r6)
            r12.append(r5)
            r12.append(r2)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L5b:
            char r2 = r10.zai(r11)
            if (r2 != r7) goto L6b
            java.util.Stack<java.lang.Integer> r2 = r10.zat
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r2.push(r9)
            goto L2b
        L6b:
            com.google.android.gms.common.server.response.FastParser$ParseException r11 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r12 = "Expected start of next object in array"
            r11.<init>(r12)
            throw r11
        L73:
            return r1
        L74:
            r11 = move-exception
            com.google.android.gms.common.server.response.FastParser$ParseException r12 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r12.<init>(r0, r11)
            throw r12
        L7b:
            r11 = move-exception
            com.google.android.gms.common.server.response.FastParser$ParseException r12 = new com.google.android.gms.common.server.response.FastParser$ParseException
            r12.<init>(r0, r11)
            throw r12
        L82:
            com.google.android.gms.common.server.response.FastParser$ParseException r11 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r6)
            r12.append(r5)
            r12.append(r2)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L97:
            char[] r12 = com.google.android.gms.common.server.response.FastParser.zaa
            r10.zax(r11, r12)
            r10.zaw(r4)
            r11 = 0
            return r11
        La1:
            r10.zaw(r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zav(java.io.BufferedReader, com.google.android.gms.common.server.response.FastJsonResponse$Field):java.util.ArrayList");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zaw(int r6) throws com.google.android.gms.common.server.response.FastParser.ParseException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Stack<java.lang.Integer> r0 = r5.zat
            boolean r0 = r0.isEmpty()
            java.lang.String r1 = "Expected state "
            r2 = 46
            if (r0 != 0) goto L3d
            java.util.Stack<java.lang.Integer> r0 = r5.zat
            java.lang.Object r0 = r0.pop()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 != r6) goto L20
            return
        L20:
            com.google.android.gms.common.server.response.FastParser$ParseException r3 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r2)
            r4.append(r1)
            r4.append(r6)
            java.lang.String r6 = " but had "
            r4.append(r6)
            r4.append(r0)
            java.lang.String r6 = r4.toString()
            r3.<init>(r6)
            throw r3
        L3d:
            com.google.android.gms.common.server.response.FastParser$ParseException r0 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r1)
            r3.append(r6)
            java.lang.String r6 = " but had empty stack"
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zaw(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final void zax(java.io.BufferedReader r7, char[] r8) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int r2 = r8.length
            if (r1 >= r2) goto L36
            char[] r3 = r6.zap
            int r2 = r2 - r1
            int r2 = r7.read(r3, r0, r2)
            r3 = -1
            if (r2 == r3) goto L2e
            r3 = r0
        L15:
            if (r3 >= r2) goto L2c
            int r4 = r3 + r1
            char r4 = r8[r4]
            char[] r5 = r6.zap
            char r5 = r5[r3]
            if (r4 != r5) goto L24
            int r3 = r3 + 1
            goto L15
        L24:
            com.google.android.gms.common.server.response.FastParser$ParseException r7 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r8 = "Unexpected character"
            r7.<init>(r8)
            throw r7
        L2c:
            int r1 = r1 + r2
            goto L7
        L2e:
            com.google.android.gms.common.server.response.FastParser$ParseException r7 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r8 = "Unexpected EOF"
            r7.<init>(r8)
            throw r7
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zax(java.io.BufferedReader, char[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final boolean zay(java.io.BufferedReader r5, boolean r6) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            char r0 = r4.zai(r5)
            r1 = 34
            r2 = 1
            if (r0 == r1) goto L50
            r1 = 102(0x66, float:1.43E-43)
            r3 = 0
            if (r0 == r1) goto L45
            r1 = 110(0x6e, float:1.54E-43)
            if (r0 == r1) goto L3f
            r1 = 116(0x74, float:1.63E-43)
            if (r0 != r1) goto L26
            if (r6 == 0) goto L20
            char[] r6 = com.google.android.gms.common.server.response.FastParser.zac
            goto L22
        L20:
            char[] r6 = com.google.android.gms.common.server.response.FastParser.zab
        L22:
            r4.zax(r5, r6)
            return r2
        L26:
            com.google.android.gms.common.server.response.FastParser$ParseException r5 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r1 = 19
            r6.<init>(r1)
            java.lang.String r1 = "Unexpected token: "
            r6.append(r1)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L3f:
            char[] r6 = com.google.android.gms.common.server.response.FastParser.zaa
            r4.zax(r5, r6)
            return r3
        L45:
            if (r6 == 0) goto L4a
            char[] r6 = com.google.android.gms.common.server.response.FastParser.zae
            goto L4c
        L4a:
            char[] r6 = com.google.android.gms.common.server.response.FastParser.zad
        L4c:
            r4.zax(r5, r6)
            return r3
        L50:
            if (r6 != 0) goto L57
            boolean r5 = r4.zay(r5, r2)
            return r5
        L57:
            com.google.android.gms.common.server.response.FastParser$ParseException r5 = new com.google.android.gms.common.server.response.FastParser$ParseException
            java.lang.String r6 = "No boolean value found in string"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zay(java.io.BufferedReader, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final boolean zaz(java.io.BufferedReader r17, com.google.android.gms.common.server.response.FastJsonResponse r18) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.zaz(java.io.BufferedReader, com.google.android.gms.common.server.response.FastJsonResponse):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void parse(java.io.InputStream r7, T r8) throws com.google.android.gms.common.server.response.FastParser.ParseException {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Failed to close reader while parsing."
            java.lang.String r1 = "FastParser"
            java.io.BufferedReader r2 = new java.io.BufferedReader
            java.io.InputStreamReader r3 = new java.io.InputStreamReader
            r3.<init>(r7)
            r7 = 1024(0x400, float:1.435E-42)
            r2.<init>(r3, r7)
            java.util.Stack<java.lang.Integer> r7 = r6.zat     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r3 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r7.push(r4)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            char r7 = r6.zai(r2)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            if (r7 == 0) goto L98
            r4 = 91
            r5 = 1
            if (r7 == r4) goto L54
            r4 = 123(0x7b, float:1.72E-43)
            if (r7 != r4) goto L3b
            java.util.Stack<java.lang.Integer> r7 = r6.zat     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r7.push(r4)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r6.zaz(r2, r8)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            goto L85
        L3b:
            com.google.android.gms.common.server.response.FastParser$ParseException r8 = new com.google.android.gms.common.server.response.FastParser$ParseException     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r4 = 19
            r3.<init>(r4)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.lang.String r4 = "Unexpected token: "
            r3.append(r4)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r3.append(r7)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.lang.String r7 = r3.toString()     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r8.<init>(r7)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            throw r8     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
        L54:
            java.util.Stack<java.lang.Integer> r7 = r6.zat     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r4 = 5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r7.push(r4)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.util.Map r7 = r8.getFieldMappings()     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            int r4 = r7.size()     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            if (r4 != r5) goto L90
            java.util.Set r7 = r7.entrySet()     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.lang.Object r7 = r7.next()     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            com.google.android.gms.common.server.response.FastJsonResponse$Field r7 = (com.google.android.gms.common.server.response.FastJsonResponse.Field) r7     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.util.ArrayList r4 = r6.zav(r2, r7)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.lang.String r5 = r7.zae     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r8.addConcreteTypeArrayInternal(r7, r5, r4)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
        L85:
            r6.zaw(r3)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            r2.close()     // Catch: java.io.IOException -> L8c
            return
        L8c:
            android.util.Log.w(r1, r0)
            return
        L90:
            com.google.android.gms.common.server.response.FastParser$ParseException r7 = new com.google.android.gms.common.server.response.FastParser$ParseException     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.lang.String r8 = "Object array response class must have a single Field"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            throw r7     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
        L98:
            com.google.android.gms.common.server.response.FastParser$ParseException r7 = new com.google.android.gms.common.server.response.FastParser$ParseException     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            java.lang.String r8 = "No data to parse"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
            throw r7     // Catch: java.lang.Throwable -> La0 java.io.IOException -> La2
        La0:
            r7 = move-exception
            goto La9
        La2:
            r7 = move-exception
            com.google.android.gms.common.server.response.FastParser$ParseException r8 = new com.google.android.gms.common.server.response.FastParser$ParseException     // Catch: java.lang.Throwable -> La0
            r8.<init>(r7)     // Catch: java.lang.Throwable -> La0
            throw r8     // Catch: java.lang.Throwable -> La0
        La9:
            r2.close()     // Catch: java.io.IOException -> Lad
            goto Lb0
        Lad:
            android.util.Log.w(r1, r0)
        Lb0:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.parse(java.io.InputStream, com.google.android.gms.common.server.response.FastJsonResponse):void");
    }
}
