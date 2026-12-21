package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes2.dex */
public class Conversion {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean[] FFFF;
    private static final boolean[] FFFT;
    private static final boolean[] FFTF;
    private static final boolean[] FFTT;
    private static final boolean[] FTFF;
    private static final boolean[] FTFT;
    private static final boolean[] FTTF;
    private static final boolean[] FTTT;
    private static final boolean[] TFFF;
    private static final boolean[] TFFT;
    private static final boolean[] TFTF;
    private static final boolean[] TFTT;
    private static final boolean[] TTFF;
    private static final boolean[] TTFT;
    private static final boolean[] TTTF;
    private static final boolean[] TTTT;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public Conversion() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.<init>():void");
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
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int hexDigitToInt(char r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 16
            int r0 = java.lang.Character.digit(r3, r0)
            if (r0 < 0) goto Le
            return r0
        Le:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot interpret '"
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = "' as a hexadecimal digit"
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.hexDigitToInt(char):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int hexDigitMsb0ToInt(char r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            switch(r3) {
                case 48: goto L4f;
                case 49: goto L4c;
                case 50: goto L4a;
                case 51: goto L47;
                case 52: goto L45;
                case 53: goto L42;
                case 54: goto L40;
                case 55: goto L3d;
                case 56: goto L3b;
                case 57: goto L38;
                default: goto L8;
            }
        L8:
            switch(r3) {
                case 65: goto L36;
                case 66: goto L33;
                case 67: goto L31;
                case 68: goto L2e;
                case 69: goto L2c;
                case 70: goto L29;
                default: goto Lb;
            }
        Lb:
            switch(r3) {
                case 97: goto L36;
                case 98: goto L33;
                case 99: goto L31;
                case 100: goto L2e;
                case 101: goto L2c;
                case 102: goto L29;
                default: goto Le;
            }
        Le:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot interpret '"
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = "' as a hexadecimal digit"
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L29:
            r3 = 15
            return r3
        L2c:
            r3 = 7
            return r3
        L2e:
            r3 = 11
            return r3
        L31:
            r3 = 3
            return r3
        L33:
            r3 = 13
            return r3
        L36:
            r3 = 5
            return r3
        L38:
            r3 = 9
            return r3
        L3b:
            r3 = 1
            return r3
        L3d:
            r3 = 14
            return r3
        L40:
            r3 = 6
            return r3
        L42:
            r3 = 10
            return r3
        L45:
            r3 = 2
            return r3
        L47:
            r3 = 12
            return r3
        L4a:
            r3 = 4
            return r3
        L4c:
            r3 = 8
            return r3
        L4f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.hexDigitMsb0ToInt(char):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean[] hexDigitToBinary(char r3) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.hexDigitToBinary(char):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean[] hexDigitMsb0ToBinary(char r3) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.hexDigitMsb0ToBinary(char):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char binaryToHexDigit(boolean[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            char r1 = binaryToHexDigit(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryToHexDigit(boolean[]):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char binaryToHexDigit(boolean[] r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.length
            if (r0 == 0) goto L8b
            int r0 = r2.length
            int r1 = r3 + 3
            if (r0 <= r1) goto L4b
            boolean r0 = r2[r1]
            if (r0 == 0) goto L4b
            int r0 = r3 + 2
            boolean r0 = r2[r0]
            if (r0 == 0) goto L31
            int r0 = r3 + 1
            boolean r0 = r2[r0]
            if (r0 == 0) goto L27
            boolean r2 = r2[r3]
            if (r2 == 0) goto L24
            r2 = 102(0x66, float:1.43E-43)
            goto L26
        L24:
            r2 = 101(0x65, float:1.42E-43)
        L26:
            return r2
        L27:
            boolean r2 = r2[r3]
            if (r2 == 0) goto L2e
            r2 = 100
            goto L30
        L2e:
            r2 = 99
        L30:
            return r2
        L31:
            int r0 = r3 + 1
            boolean r0 = r2[r0]
            if (r0 == 0) goto L41
            boolean r2 = r2[r3]
            if (r2 == 0) goto L3e
            r2 = 98
            goto L40
        L3e:
            r2 = 97
        L40:
            return r2
        L41:
            boolean r2 = r2[r3]
            if (r2 == 0) goto L48
            r2 = 57
            goto L4a
        L48:
            r2 = 56
        L4a:
            return r2
        L4b:
            int r0 = r2.length
            int r1 = r3 + 2
            if (r0 <= r1) goto L6e
            boolean r0 = r2[r1]
            if (r0 == 0) goto L6e
            int r0 = r3 + 1
            boolean r0 = r2[r0]
            if (r0 == 0) goto L64
            boolean r2 = r2[r3]
            if (r2 == 0) goto L61
            r2 = 55
            goto L63
        L61:
            r2 = 54
        L63:
            return r2
        L64:
            boolean r2 = r2[r3]
            if (r2 == 0) goto L6b
            r2 = 53
            goto L6d
        L6b:
            r2 = 52
        L6d:
            return r2
        L6e:
            int r0 = r2.length
            int r1 = r3 + 1
            if (r0 <= r1) goto L81
            boolean r0 = r2[r1]
            if (r0 == 0) goto L81
            boolean r2 = r2[r3]
            if (r2 == 0) goto L7e
            r2 = 51
            goto L80
        L7e:
            r2 = 50
        L80:
            return r2
        L81:
            boolean r2 = r2[r3]
            if (r2 == 0) goto L88
            r2 = 49
            goto L8a
        L88:
            r2 = 48
        L8a:
            return r2
        L8b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Cannot convert an empty array."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryToHexDigit(boolean[], int):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char binaryToHexDigitMsb0_4bits(boolean[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            char r1 = binaryToHexDigitMsb0_4bits(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(boolean[]):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char binaryToHexDigitMsb0_4bits(boolean[] r3, int r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.length
            r1 = 8
            if (r0 > r1) goto La9
            int r0 = r3.length
            int r0 = r0 - r4
            r1 = 4
            if (r0 < r1) goto L89
            int r0 = r4 + 3
            boolean r0 = r3[r0]
            if (r0 == 0) goto L4f
            int r0 = r4 + 2
            boolean r0 = r3[r0]
            if (r0 == 0) goto L35
            int r0 = r4 + 1
            boolean r0 = r3[r0]
            if (r0 == 0) goto L2b
            boolean r3 = r3[r4]
            if (r3 == 0) goto L28
            r3 = 102(0x66, float:1.43E-43)
            goto L2a
        L28:
            r3 = 55
        L2a:
            return r3
        L2b:
            boolean r3 = r3[r4]
            if (r3 == 0) goto L32
            r3 = 98
            goto L34
        L32:
            r3 = 51
        L34:
            return r3
        L35:
            int r0 = r4 + 1
            boolean r0 = r3[r0]
            if (r0 == 0) goto L45
            boolean r3 = r3[r4]
            if (r3 == 0) goto L42
            r3 = 100
            goto L44
        L42:
            r3 = 53
        L44:
            return r3
        L45:
            boolean r3 = r3[r4]
            if (r3 == 0) goto L4c
            r3 = 57
            goto L4e
        L4c:
            r3 = 49
        L4e:
            return r3
        L4f:
            int r0 = r4 + 2
            boolean r0 = r3[r0]
            if (r0 == 0) goto L6f
            int r0 = r4 + 1
            boolean r0 = r3[r0]
            if (r0 == 0) goto L65
            boolean r3 = r3[r4]
            if (r3 == 0) goto L62
            r3 = 101(0x65, float:1.42E-43)
            goto L64
        L62:
            r3 = 54
        L64:
            return r3
        L65:
            boolean r3 = r3[r4]
            if (r3 == 0) goto L6c
            r3 = 97
            goto L6e
        L6c:
            r3 = 50
        L6e:
            return r3
        L6f:
            int r0 = r4 + 1
            boolean r0 = r3[r0]
            if (r0 == 0) goto L7f
            boolean r3 = r3[r4]
            if (r3 == 0) goto L7c
            r3 = 99
            goto L7e
        L7c:
            r3 = 52
        L7e:
            return r3
        L7f:
            boolean r3 = r3[r4]
            if (r3 == 0) goto L86
            r3 = 56
            goto L88
        L86:
            r3 = 48
        L88:
            return r3
        L89:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "src.length-srcPos<4: src.length="
            r1.<init>(r2)
            int r3 = r3.length
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = ", srcPos="
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        La9:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "src.length>8: src.length="
            r0.<init>(r1)
            int r3 = r3.length
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryToHexDigitMsb0_4bits(boolean[], int):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char binaryBeMsb0ToHexDigit(boolean[] r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            char r1 = binaryBeMsb0ToHexDigit(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(boolean[]):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char binaryBeMsb0ToHexDigit(boolean[] r4, int r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            if (r0 == 0) goto L89
            int r0 = r4.length
            r1 = 1
            int r0 = r0 - r1
            int r0 = r0 - r5
            int r0 = r0 + r1
            r5 = 4
            int r2 = java.lang.Math.min(r5, r0)
            boolean[] r5 = new boolean[r5]
            int r0 = r0 - r2
            int r3 = 4 - r2
            java.lang.System.arraycopy(r4, r0, r5, r3, r2)
            r4 = 0
            boolean r4 = r5[r4]
            r0 = 2
            r2 = 3
            if (r4 == 0) goto L55
            boolean r4 = r5[r1]
            if (r4 == 0) goto L3d
            boolean r4 = r5[r0]
            if (r4 == 0) goto L33
            boolean r4 = r5[r2]
            if (r4 == 0) goto L30
            r4 = 102(0x66, float:1.43E-43)
            goto L32
        L30:
            r4 = 101(0x65, float:1.42E-43)
        L32:
            return r4
        L33:
            boolean r4 = r5[r2]
            if (r4 == 0) goto L3a
            r4 = 100
            goto L3c
        L3a:
            r4 = 99
        L3c:
            return r4
        L3d:
            boolean r4 = r5[r0]
            if (r4 == 0) goto L4b
            boolean r4 = r5[r2]
            if (r4 == 0) goto L48
            r4 = 98
            goto L4a
        L48:
            r4 = 97
        L4a:
            return r4
        L4b:
            boolean r4 = r5[r2]
            if (r4 == 0) goto L52
            r4 = 57
            goto L54
        L52:
            r4 = 56
        L54:
            return r4
        L55:
            boolean r4 = r5[r1]
            if (r4 == 0) goto L71
            boolean r4 = r5[r0]
            if (r4 == 0) goto L67
            boolean r4 = r5[r2]
            if (r4 == 0) goto L64
            r4 = 55
            goto L66
        L64:
            r4 = 54
        L66:
            return r4
        L67:
            boolean r4 = r5[r2]
            if (r4 == 0) goto L6e
            r4 = 53
            goto L70
        L6e:
            r4 = 52
        L70:
            return r4
        L71:
            boolean r4 = r5[r0]
            if (r4 == 0) goto L7f
            boolean r4 = r5[r2]
            if (r4 == 0) goto L7c
            r4 = 51
            goto L7e
        L7c:
            r4 = 50
        L7e:
            return r4
        L7f:
            boolean r4 = r5[r2]
            if (r4 == 0) goto L86
            r4 = 49
            goto L88
        L86:
            r4 = 48
        L88:
            return r4
        L89:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Cannot convert an empty array."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryBeMsb0ToHexDigit(boolean[], int):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char intToHexDigit(int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 16
            char r0 = java.lang.Character.forDigit(r3, r0)
            if (r0 == 0) goto Le
            return r0
        Le:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "nibble value not between 0 and 15: "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.intToHexDigit(int):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static char intToHexDigitMsb0(int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            switch(r3) {
                case 0: goto L4a;
                case 1: goto L47;
                case 2: goto L44;
                case 3: goto L41;
                case 4: goto L3e;
                case 5: goto L3b;
                case 6: goto L38;
                case 7: goto L35;
                case 8: goto L32;
                case 9: goto L2f;
                case 10: goto L2c;
                case 11: goto L29;
                case 12: goto L26;
                case 13: goto L23;
                case 14: goto L20;
                case 15: goto L1d;
                default: goto L8;
            }
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "nibble value not between 0 and 15: "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L1d:
            r3 = 102(0x66, float:1.43E-43)
            return r3
        L20:
            r3 = 55
            return r3
        L23:
            r3 = 98
            return r3
        L26:
            r3 = 51
            return r3
        L29:
            r3 = 100
            return r3
        L2c:
            r3 = 53
            return r3
        L2f:
            r3 = 57
            return r3
        L32:
            r3 = 49
            return r3
        L35:
            r3 = 101(0x65, float:1.42E-43)
            return r3
        L38:
            r3 = 54
            return r3
        L3b:
            r3 = 97
            return r3
        L3e:
            r3 = 50
            return r3
        L41:
            r3 = 99
            return r3
        L44:
            r3 = 52
            return r3
        L47:
            r3 = 56
            return r3
        L4a:
            r3 = 48
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.intToHexDigitMsb0(int):char");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long intArrayToLong(int[] r6, int r7, long r8, int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            if (r0 != 0) goto La
            if (r7 == 0) goto Lc
        La:
            if (r11 != 0) goto Ld
        Lc:
            return r8
        Ld:
            int r0 = r11 + (-1)
            int r0 = r0 * 32
            int r0 = r0 + r10
            r1 = 64
            if (r0 >= r1) goto L30
            r0 = 0
        L17:
            if (r0 >= r11) goto L2f
            int r1 = r0 * 32
            int r1 = r1 + r10
            int r2 = r0 + r7
            r2 = r6[r2]
            long r2 = (long) r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r2 = r2 << r1
            long r4 = r4 << r1
            long r4 = ~r4
            long r8 = r8 & r4
            long r8 = r8 | r2
            int r0 = r0 + 1
            goto L17
        L2f:
            return r8
        L30:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "(nInts-1)*32+dstPos is greater or equal to than 64"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.intArrayToLong(int[], int, long, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long shortArrayToLong(short[] r6, int r7, long r8, int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            if (r0 != 0) goto La
            if (r7 == 0) goto Lc
        La:
            if (r11 != 0) goto Ld
        Lc:
            return r8
        Ld:
            int r0 = r11 + (-1)
            int r0 = r0 * 16
            int r0 = r0 + r10
            r1 = 64
            if (r0 >= r1) goto L2e
            r0 = 0
        L17:
            if (r0 >= r11) goto L2d
            int r1 = r0 * 16
            int r1 = r1 + r10
            int r2 = r0 + r7
            short r2 = r6[r2]
            long r2 = (long) r2
            r4 = 65535(0xffff, double:3.23786E-319)
            long r2 = r2 & r4
            long r2 = r2 << r1
            long r4 = r4 << r1
            long r4 = ~r4
            long r8 = r8 & r4
            long r8 = r8 | r2
            int r0 = r0 + 1
            goto L17
        L2d:
            return r8
        L2e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "(nShorts-1)*16+dstPos is greater or equal to than 64"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.shortArrayToLong(short[], int, long, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int shortArrayToInt(short[] r4, int r5, int r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            if (r0 != 0) goto La
            if (r5 == 0) goto Lc
        La:
            if (r8 != 0) goto Ld
        Lc:
            return r6
        Ld:
            int r0 = r8 + (-1)
            int r0 = r0 * 16
            int r0 = r0 + r7
            r1 = 32
            if (r0 >= r1) goto L2e
            r0 = 0
        L17:
            if (r0 >= r8) goto L2d
            int r1 = r0 * 16
            int r1 = r1 + r7
            int r2 = r0 + r5
            short r2 = r4[r2]
            r3 = 65535(0xffff, float:9.1834E-41)
            r2 = r2 & r3
            int r2 = r2 << r1
            int r1 = r3 << r1
            int r1 = ~r1
            r6 = r6 & r1
            r6 = r6 | r2
            int r0 = r0 + 1
            goto L17
        L2d:
            return r6
        L2e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nShorts-1)*16+dstPos is greater or equal to than 32"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.shortArrayToInt(short[], int, int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long byteArrayToLong(byte[] r6, int r7, long r8, int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.length
            if (r0 != 0) goto La
            if (r7 == 0) goto Lc
        La:
            if (r11 != 0) goto Ld
        Lc:
            return r8
        Ld:
            int r0 = r11 + (-1)
            int r0 = r0 * 8
            int r0 = r0 + r10
            r1 = 64
            if (r0 >= r1) goto L2d
            r0 = 0
        L17:
            if (r0 >= r11) goto L2c
            int r1 = r0 * 8
            int r1 = r1 + r10
            int r2 = r0 + r7
            r2 = r6[r2]
            long r2 = (long) r2
            r4 = 255(0xff, double:1.26E-321)
            long r2 = r2 & r4
            long r2 = r2 << r1
            long r4 = r4 << r1
            long r4 = ~r4
            long r8 = r8 & r4
            long r8 = r8 | r2
            int r0 = r0 + 1
            goto L17
        L2c:
            return r8
        L2d:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "(nBytes-1)*8+dstPos is greater or equal to than 64"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.byteArrayToLong(byte[], int, long, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int byteArrayToInt(byte[] r4, int r5, int r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            if (r0 != 0) goto La
            if (r5 == 0) goto Lc
        La:
            if (r8 != 0) goto Ld
        Lc:
            return r6
        Ld:
            int r0 = r8 + (-1)
            int r0 = r0 * 8
            int r0 = r0 + r7
            r1 = 32
            if (r0 >= r1) goto L2d
            r0 = 0
        L17:
            if (r0 >= r8) goto L2c
            int r1 = r0 * 8
            int r1 = r1 + r7
            int r2 = r0 + r5
            r2 = r4[r2]
            r3 = 255(0xff, float:3.57E-43)
            r2 = r2 & r3
            int r2 = r2 << r1
            int r1 = r3 << r1
            int r1 = ~r1
            r6 = r6 & r1
            r6 = r6 | r2
            int r0 = r0 + 1
            goto L17
        L2c:
            return r6
        L2d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nBytes-1)*8+dstPos is greater or equal to than 32"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.byteArrayToInt(byte[], int, int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static short byteArrayToShort(byte[] r4, int r5, short r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            if (r0 != 0) goto La
            if (r5 == 0) goto Lc
        La:
            if (r8 != 0) goto Ld
        Lc:
            return r6
        Ld:
            int r0 = r8 + (-1)
            int r0 = r0 * 8
            int r0 = r0 + r7
            r1 = 16
            if (r0 >= r1) goto L2e
            r0 = 0
        L17:
            if (r0 >= r8) goto L2d
            int r1 = r0 * 8
            int r1 = r1 + r7
            int r2 = r0 + r5
            r2 = r4[r2]
            r3 = 255(0xff, float:3.57E-43)
            r2 = r2 & r3
            int r2 = r2 << r1
            int r1 = r3 << r1
            int r1 = ~r1
            r6 = r6 & r1
            r6 = r6 | r2
            short r6 = (short) r6
            int r0 = r0 + 1
            goto L17
        L2d:
            return r6
        L2e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nBytes-1)*8+dstPos is greater or equal to than 16"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.byteArrayToShort(byte[], int, short, int, int):short");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long hexToLong(java.lang.String r6, int r7, long r8, int r10, int r11) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r11 != 0) goto L8
            return r8
        L8:
            int r0 = r11 + (-1)
            int r0 = r0 * 4
            int r0 = r0 + r10
            r1 = 64
            if (r0 >= r1) goto L2e
            r0 = 0
        L12:
            if (r0 >= r11) goto L2d
            int r1 = r0 * 4
            int r1 = r1 + r10
            int r2 = r0 + r7
            char r2 = r6.charAt(r2)
            int r2 = hexDigitToInt(r2)
            long r2 = (long) r2
            r4 = 15
            long r2 = r2 & r4
            long r2 = r2 << r1
            long r4 = r4 << r1
            long r4 = ~r4
            long r8 = r8 & r4
            long r8 = r8 | r2
            int r0 = r0 + 1
            goto L12
        L2d:
            return r8
        L2e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "(nHexs-1)*4+dstPos is greater or equal to than 64"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.hexToLong(java.lang.String, int, long, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int hexToInt(java.lang.String r4, int r5, int r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 != 0) goto L8
            return r6
        L8:
            int r0 = r8 + (-1)
            int r0 = r0 * 4
            int r0 = r0 + r7
            r1 = 32
            if (r0 >= r1) goto L2e
            r0 = 0
        L12:
            if (r0 >= r8) goto L2d
            int r1 = r0 * 4
            int r1 = r1 + r7
            int r2 = r0 + r5
            char r2 = r4.charAt(r2)
            int r2 = hexDigitToInt(r2)
            r3 = 15
            r2 = r2 & r3
            int r2 = r2 << r1
            int r1 = r3 << r1
            int r1 = ~r1
            r6 = r6 & r1
            r6 = r6 | r2
            int r0 = r0 + 1
            goto L12
        L2d:
            return r6
        L2e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nHexs-1)*4+dstPos is greater or equal to than 32"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.hexToInt(java.lang.String, int, int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static short hexToShort(java.lang.String r4, int r5, short r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 != 0) goto L8
            return r6
        L8:
            int r0 = r8 + (-1)
            int r0 = r0 * 4
            int r0 = r0 + r7
            r1 = 16
            if (r0 >= r1) goto L2f
            r0 = 0
        L12:
            if (r0 >= r8) goto L2e
            int r1 = r0 * 4
            int r1 = r1 + r7
            int r2 = r0 + r5
            char r2 = r4.charAt(r2)
            int r2 = hexDigitToInt(r2)
            r3 = 15
            r2 = r2 & r3
            int r2 = r2 << r1
            int r1 = r3 << r1
            int r1 = ~r1
            r6 = r6 & r1
            r6 = r6 | r2
            short r6 = (short) r6
            int r0 = r0 + 1
            goto L12
        L2e:
            return r6
        L2f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nHexs-1)*4+dstPos is greater or equal to than 16"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.hexToShort(java.lang.String, int, short, int, int):short");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte hexToByte(java.lang.String r4, int r5, byte r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 != 0) goto L8
            return r6
        L8:
            int r0 = r8 + (-1)
            int r0 = r0 * 4
            int r0 = r0 + r7
            r1 = 8
            if (r0 >= r1) goto L2f
            r0 = 0
        L12:
            if (r0 >= r8) goto L2e
            int r1 = r0 * 4
            int r1 = r1 + r7
            int r2 = r0 + r5
            char r2 = r4.charAt(r2)
            int r2 = hexDigitToInt(r2)
            r3 = 15
            r2 = r2 & r3
            int r2 = r2 << r1
            int r1 = r3 << r1
            int r1 = ~r1
            r6 = r6 & r1
            r6 = r6 | r2
            byte r6 = (byte) r6
            int r0 = r0 + 1
            goto L12
        L2e:
            return r6
        L2f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nHexs-1)*4+dstPos is greater or equal to than 8"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.hexToByte(java.lang.String, int, byte, int, int):byte");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static long binaryToLong(boolean[] r7, int r8, long r9, int r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r7.length
            if (r0 != 0) goto La
            if (r8 == 0) goto Lc
        La:
            if (r12 != 0) goto Ld
        Lc:
            return r9
        Ld:
            int r0 = r12 + (-1)
            int r0 = r0 + r11
            r1 = 64
            if (r0 >= r1) goto L2f
            r0 = 0
        L15:
            if (r0 >= r12) goto L2e
            int r1 = r0 + r11
            int r2 = r0 + r8
            boolean r2 = r7[r2]
            r3 = 1
            if (r2 == 0) goto L23
            r5 = r3
            goto L25
        L23:
            r5 = 0
        L25:
            long r5 = r5 << r1
            long r1 = r3 << r1
            long r1 = ~r1
            long r9 = r9 & r1
            long r9 = r9 | r5
            int r0 = r0 + 1
            goto L15
        L2e:
            return r9
        L2f:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "nBools-1+dstPos is greater or equal to than 64"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryToLong(boolean[], int, long, int, int):long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int binaryToInt(boolean[] r4, int r5, int r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            if (r0 != 0) goto La
            if (r5 == 0) goto Lc
        La:
            if (r8 != 0) goto Ld
        Lc:
            return r6
        Ld:
            int r0 = r8 + (-1)
            int r0 = r0 + r7
            r1 = 32
            if (r0 >= r1) goto L28
            r0 = 0
        L15:
            if (r0 >= r8) goto L27
            int r1 = r0 + r7
            int r2 = r0 + r5
            boolean r2 = r4[r2]
            int r2 = r2 << r1
            r3 = 1
            int r1 = r3 << r1
            int r1 = ~r1
            r6 = r6 & r1
            r6 = r6 | r2
            int r0 = r0 + 1
            goto L15
        L27:
            return r6
        L28:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "nBools-1+dstPos is greater or equal to than 32"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryToInt(boolean[], int, int, int, int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static short binaryToShort(boolean[] r4, int r5, short r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            if (r0 != 0) goto La
            if (r5 == 0) goto Lc
        La:
            if (r8 != 0) goto Ld
        Lc:
            return r6
        Ld:
            int r0 = r8 + (-1)
            int r0 = r0 + r7
            r1 = 16
            if (r0 >= r1) goto L29
            r0 = 0
        L15:
            if (r0 >= r8) goto L28
            int r1 = r0 + r7
            int r2 = r0 + r5
            boolean r2 = r4[r2]
            int r2 = r2 << r1
            r3 = 1
            int r1 = r3 << r1
            int r1 = ~r1
            r6 = r6 & r1
            r6 = r6 | r2
            short r6 = (short) r6
            int r0 = r0 + 1
            goto L15
        L28:
            return r6
        L29:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "nBools-1+dstPos is greater or equal to than 16"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryToShort(boolean[], int, short, int, int):short");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte binaryToByte(boolean[] r4, int r5, byte r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            if (r0 != 0) goto La
            if (r5 == 0) goto Lc
        La:
            if (r8 != 0) goto Ld
        Lc:
            return r6
        Ld:
            int r0 = r8 + (-1)
            int r0 = r0 + r7
            r1 = 8
            if (r0 >= r1) goto L29
            r0 = 0
        L15:
            if (r0 >= r8) goto L28
            int r1 = r0 + r7
            int r2 = r0 + r5
            boolean r2 = r4[r2]
            int r2 = r2 << r1
            r3 = 1
            int r1 = r3 << r1
            int r1 = ~r1
            r6 = r6 & r1
            r6 = r6 | r2
            byte r6 = (byte) r6
            int r0 = r0 + 1
            goto L15
        L28:
            return r6
        L29:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "nBools-1+dstPos is greater or equal to than 8"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.binaryToByte(boolean[], int, byte, int, int):byte");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int[] longToIntArray(long r5, int r7, int[] r8, int r9, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r10 != 0) goto L8
            return r8
        L8:
            int r0 = r10 + (-1)
            int r0 = r0 * 32
            int r0 = r0 + r7
            r1 = 64
            if (r0 >= r1) goto L22
            r0 = 0
        L12:
            if (r0 >= r10) goto L21
            int r1 = r0 * 32
            int r1 = r1 + r7
            int r2 = r9 + r0
            long r3 = r5 >> r1
            int r1 = (int) r3
            r8[r2] = r1
            int r0 = r0 + 1
            goto L12
        L21:
            return r8
        L22:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "(nInts-1)*32+srcPos is greater or equal to than 64"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.longToIntArray(long, int, int[], int, int):int[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static short[] longToShortArray(long r7, int r9, short[] r10, int r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r12 != 0) goto L8
            return r10
        L8:
            int r0 = r12 + (-1)
            int r0 = r0 * 16
            int r0 = r0 + r9
            r1 = 64
            if (r0 >= r1) goto L27
            r0 = 0
        L12:
            if (r0 >= r12) goto L26
            int r1 = r0 * 16
            int r1 = r1 + r9
            int r2 = r11 + r0
            r3 = 65535(0xffff, double:3.23786E-319)
            long r5 = r7 >> r1
            long r3 = r3 & r5
            int r1 = (int) r3
            short r1 = (short) r1
            r10[r2] = r1
            int r0 = r0 + 1
            goto L12
        L26:
            return r10
        L27:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "(nShorts-1)*16+srcPos is greater or equal to than 64"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.longToShortArray(long, int, short[], int, int):short[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static short[] intToShortArray(int r4, int r5, short[] r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 != 0) goto L8
            return r6
        L8:
            int r0 = r8 + (-1)
            int r0 = r0 * 16
            int r0 = r0 + r5
            r1 = 32
            if (r0 >= r1) goto L26
            r0 = 0
        L12:
            if (r0 >= r8) goto L25
            int r1 = r0 * 16
            int r1 = r1 + r5
            int r2 = r7 + r0
            r3 = 65535(0xffff, float:9.1834E-41)
            int r1 = r4 >> r1
            r1 = r1 & r3
            short r1 = (short) r1
            r6[r2] = r1
            int r0 = r0 + 1
            goto L12
        L25:
            return r6
        L26:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nShorts-1)*16+srcPos is greater or equal to than 32"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.intToShortArray(int, int, short[], int, int):short[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] longToByteArray(long r7, int r9, byte[] r10, int r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r12 != 0) goto L8
            return r10
        L8:
            int r0 = r12 + (-1)
            int r0 = r0 * 8
            int r0 = r0 + r9
            r1 = 64
            if (r0 >= r1) goto L26
            r0 = 0
        L12:
            if (r0 >= r12) goto L25
            int r1 = r0 * 8
            int r1 = r1 + r9
            int r2 = r11 + r0
            r3 = 255(0xff, double:1.26E-321)
            long r5 = r7 >> r1
            long r3 = r3 & r5
            int r1 = (int) r3
            byte r1 = (byte) r1
            r10[r2] = r1
            int r0 = r0 + 1
            goto L12
        L25:
            return r10
        L26:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "(nBytes-1)*8+srcPos is greater or equal to than 64"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.longToByteArray(long, int, byte[], int, int):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] intToByteArray(int r3, int r4, byte[] r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 != 0) goto L8
            return r5
        L8:
            int r0 = r7 + (-1)
            int r0 = r0 * 8
            int r0 = r0 + r4
            r1 = 32
            if (r0 >= r1) goto L24
            r0 = 0
        L12:
            if (r0 >= r7) goto L23
            int r1 = r0 * 8
            int r1 = r1 + r4
            int r2 = r6 + r0
            int r1 = r3 >> r1
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r5[r2] = r1
            int r0 = r0 + 1
            goto L12
        L23:
            return r5
        L24:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "(nBytes-1)*8+srcPos is greater or equal to than 32"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.intToByteArray(int, int, byte[], int, int):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] shortToByteArray(short r3, int r4, byte[] r5, int r6, int r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r7 != 0) goto L8
            return r5
        L8:
            int r0 = r7 + (-1)
            int r0 = r0 * 8
            int r0 = r0 + r4
            r1 = 16
            if (r0 >= r1) goto L24
            r0 = 0
        L12:
            if (r0 >= r7) goto L23
            int r1 = r0 * 8
            int r1 = r1 + r4
            int r2 = r6 + r0
            int r1 = r3 >> r1
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = (byte) r1
            r5[r2] = r1
            int r0 = r0 + 1
            goto L12
        L23:
            return r5
        L24:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "(nBytes-1)*8+srcPos is greater or equal to than 16"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.shortToByteArray(short, int, byte[], int, int):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String longToHex(long r7, int r9, java.lang.String r10, int r11, int r12) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r12 != 0) goto L8
            return r10
        L8:
            int r0 = r12 + (-1)
            int r0 = r0 * 4
            int r0 = r0 + r9
            r1 = 64
            if (r0 >= r1) goto L44
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r10)
            int r10 = r0.length()
            r1 = 0
        L1b:
            if (r1 >= r12) goto L3f
            int r2 = r1 * 4
            int r2 = r2 + r9
            r3 = 15
            long r5 = r7 >> r2
            long r2 = r5 & r3
            int r2 = (int) r2
            int r3 = r11 + r1
            if (r3 != r10) goto L35
            int r10 = r10 + 1
            char r2 = intToHexDigit(r2)
            r0.append(r2)
            goto L3c
        L35:
            char r2 = intToHexDigit(r2)
            r0.setCharAt(r3, r2)
        L3c:
            int r1 = r1 + 1
            goto L1b
        L3f:
            java.lang.String r7 = r0.toString()
            return r7
        L44:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "(nHexs-1)*4+srcPos is greater or equal to than 64"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.longToHex(long, int, java.lang.String, int, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String intToHex(int r4, int r5, java.lang.String r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 != 0) goto L8
            return r6
        L8:
            int r0 = r8 + (-1)
            int r0 = r0 * 4
            int r0 = r0 + r5
            r1 = 32
            if (r0 >= r1) goto L41
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            int r6 = r0.length()
            r1 = 0
        L1b:
            if (r1 >= r8) goto L3c
            int r2 = r1 * 4
            int r2 = r2 + r5
            int r2 = r4 >> r2
            r2 = r2 & 15
            int r3 = r7 + r1
            if (r3 != r6) goto L32
            int r6 = r6 + 1
            char r2 = intToHexDigit(r2)
            r0.append(r2)
            goto L39
        L32:
            char r2 = intToHexDigit(r2)
            r0.setCharAt(r3, r2)
        L39:
            int r1 = r1 + 1
            goto L1b
        L3c:
            java.lang.String r4 = r0.toString()
            return r4
        L41:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nHexs-1)*4+srcPos is greater or equal to than 32"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.intToHex(int, int, java.lang.String, int, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String shortToHex(short r4, int r5, java.lang.String r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 != 0) goto L8
            return r6
        L8:
            int r0 = r8 + (-1)
            int r0 = r0 * 4
            int r0 = r0 + r5
            r1 = 16
            if (r0 >= r1) goto L41
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            int r6 = r0.length()
            r1 = 0
        L1b:
            if (r1 >= r8) goto L3c
            int r2 = r1 * 4
            int r2 = r2 + r5
            int r2 = r4 >> r2
            r2 = r2 & 15
            int r3 = r7 + r1
            if (r3 != r6) goto L32
            int r6 = r6 + 1
            char r2 = intToHexDigit(r2)
            r0.append(r2)
            goto L39
        L32:
            char r2 = intToHexDigit(r2)
            r0.setCharAt(r3, r2)
        L39:
            int r1 = r1 + 1
            goto L1b
        L3c:
            java.lang.String r4 = r0.toString()
            return r4
        L41:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nHexs-1)*4+srcPos is greater or equal to than 16"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.shortToHex(short, int, java.lang.String, int, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String byteToHex(byte r4, int r5, java.lang.String r6, int r7, int r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r8 != 0) goto L8
            return r6
        L8:
            int r0 = r8 + (-1)
            int r0 = r0 * 4
            int r0 = r0 + r5
            r1 = 8
            if (r0 >= r1) goto L41
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            int r6 = r0.length()
            r1 = 0
        L1b:
            if (r1 >= r8) goto L3c
            int r2 = r1 * 4
            int r2 = r2 + r5
            int r2 = r4 >> r2
            r2 = r2 & 15
            int r3 = r7 + r1
            if (r3 != r6) goto L32
            int r6 = r6 + 1
            char r2 = intToHexDigit(r2)
            r0.append(r2)
            goto L39
        L32:
            char r2 = intToHexDigit(r2)
            r0.setCharAt(r3, r2)
        L39:
            int r1 = r1 + 1
            goto L1b
        L3c:
            java.lang.String r4 = r0.toString()
            return r4
        L41:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "(nHexs-1)*4+srcPos is greater or equal to than 8"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.byteToHex(byte, int, java.lang.String, int, int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean[] longToBinary(long r8, int r10, boolean[] r11, int r12, int r13) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r13 != 0) goto L8
            return r11
        L8:
            int r0 = r13 + (-1)
            int r0 = r0 + r10
            r1 = 64
            if (r0 >= r1) goto L2b
            r0 = 0
            r1 = r0
        L11:
            if (r1 >= r13) goto L2a
            int r2 = r1 + r10
            int r3 = r12 + r1
            r4 = 1
            long r6 = r8 >> r2
            long r4 = r4 & r6
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L24
            r2 = 1
            goto L25
        L24:
            r2 = r0
        L25:
            r11[r3] = r2
            int r1 = r1 + 1
            goto L11
        L2a:
            return r11
        L2b:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "nBools-1+srcPos is greater or equal to than 64"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.longToBinary(long, int, boolean[], int, int):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean[] intToBinary(int r5, int r6, boolean[] r7, int r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r9 != 0) goto L8
            return r7
        L8:
            int r0 = r9 + (-1)
            int r0 = r0 + r6
            r1 = 32
            if (r0 >= r1) goto L25
            r0 = 0
            r1 = r0
        L11:
            if (r1 >= r9) goto L24
            int r2 = r1 + r6
            int r3 = r8 + r1
            int r2 = r5 >> r2
            r4 = 1
            r2 = r2 & r4
            if (r2 == 0) goto L1e
            goto L1f
        L1e:
            r4 = r0
        L1f:
            r7[r3] = r4
            int r1 = r1 + 1
            goto L11
        L24:
            return r7
        L25:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "nBools-1+srcPos is greater or equal to than 32"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.intToBinary(int, int, boolean[], int, int):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean[] shortToBinary(short r5, int r6, boolean[] r7, int r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r9 != 0) goto L8
            return r7
        L8:
            int r0 = r9 + (-1)
            int r0 = r0 + r6
            r1 = 16
            if (r0 >= r1) goto L25
            r0 = 0
            r1 = r0
        L11:
            if (r1 >= r9) goto L24
            int r2 = r1 + r6
            int r3 = r8 + r1
            int r2 = r5 >> r2
            r4 = 1
            r2 = r2 & r4
            if (r2 == 0) goto L1e
            goto L1f
        L1e:
            r4 = r0
        L1f:
            r7[r3] = r4
            int r1 = r1 + 1
            goto L11
        L24:
            return r7
        L25:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "nBools-1+srcPos is greater or equal to than 16"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.shortToBinary(short, int, boolean[], int, int):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean[] byteToBinary(byte r5, int r6, boolean[] r7, int r8, int r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r9 != 0) goto L8
            return r7
        L8:
            int r0 = r9 + (-1)
            int r0 = r0 + r6
            r1 = 8
            if (r0 >= r1) goto L25
            r0 = 0
            r1 = r0
        L11:
            if (r1 >= r9) goto L24
            int r2 = r1 + r6
            int r3 = r8 + r1
            int r2 = r5 >> r2
            r4 = 1
            r2 = r2 & r4
            if (r2 == 0) goto L1e
            goto L1f
        L1e:
            r4 = r0
        L1f:
            r7[r3] = r4
            int r1 = r1 + 1
            goto L11
        L24:
            return r7
        L25:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "nBools-1+srcPos is greater or equal to than 8"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.byteToBinary(byte, int, boolean[], int, int):boolean[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static byte[] uuidToByteArray(java.util.UUID r7, byte[] r8, int r9, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r10 != 0) goto L8
            return r8
        L8:
            r0 = 16
            if (r10 > r0) goto L2c
            long r0 = r7.getMostSignificantBits()
            r2 = 0
            r6 = 8
            int r5 = java.lang.Math.min(r10, r6)
            r3 = r8
            r4 = r9
            longToByteArray(r0, r2, r3, r4, r5)
            if (r10 < r6) goto L2b
            long r0 = r7.getLeastSignificantBits()
            int r4 = r9 + 8
            int r5 = r10 + (-8)
            r2 = 0
            r3 = r8
            longToByteArray(r0, r2, r3, r4, r5)
        L2b:
            return r8
        L2c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "nBytes is greater than 16"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.uuidToByteArray(java.util.UUID, byte[], int, int):byte[]");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.util.UUID byteArrayToUuid(byte[] r9, int r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r9.length
            int r0 = r0 - r10
            r1 = 16
            if (r0 < r1) goto L28
            java.util.UUID r0 = new java.util.UUID
            r5 = 0
            r6 = 8
            r3 = 0
            r1 = r9
            r2 = r10
            long r1 = byteArrayToLong(r1, r2, r3, r5, r6)
            int r4 = r10 + 8
            r7 = 0
            r8 = 8
            r5 = 0
            r3 = r9
            long r9 = byteArrayToLong(r3, r4, r5, r7, r8)
            r0.<init>(r1, r9)
            return r0
        L28:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Need at least 16 bytes for UUID"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.Conversion.byteArrayToUuid(byte[], int):java.util.UUID");
    }
}
