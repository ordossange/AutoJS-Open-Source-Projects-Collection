package androidx.constraintlayout.core.motion;

/* JADX INFO: loaded from: classes.dex */
public class CustomAttribute {
    private static final String TAG = "TransitionLayout";
    boolean mBooleanValue;
    private int mColorValue;
    private float mFloatValue;
    private int mIntegerValue;
    private boolean mMethod;
    String mName;
    private String mStringValue;
    private AttributeType mType;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int clamp(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1 >> 31
            int r0 = ~r0
            r1 = r1 & r0
            int r1 = r1 + (-255)
            int r0 = r1 >> 31
            r1 = r1 & r0
            int r1 = r1 + 255
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.clamp(int):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int hsvToRgb(float r5, float r6, float r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1086324736(0x40c00000, float:6.0)
            float r5 = r5 * r0
            int r0 = (int) r5
            float r1 = (float) r0
            float r5 = r5 - r1
            r1 = 1132396544(0x437f0000, float:255.0)
            float r7 = r7 * r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r2 = r1 - r6
            float r2 = r2 * r7
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r3
            int r2 = (int) r2
            float r4 = r5 * r6
            float r4 = r1 - r4
            float r4 = r4 * r7
            float r4 = r4 + r3
            int r4 = (int) r4
            float r5 = r1 - r5
            float r5 = r5 * r6
            float r1 = r1 - r5
            float r1 = r1 * r7
            float r1 = r1 + r3
            int r5 = (int) r1
            float r7 = r7 + r3
            int r6 = (int) r7
            r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            if (r0 == 0) goto L65
            r1 = 1
            if (r0 == r1) goto L5d
            r1 = 2
            if (r0 == r1) goto L54
            r1 = 3
            if (r0 == r1) goto L4c
            r1 = 4
            if (r0 == r1) goto L44
            r5 = 5
            if (r0 == r5) goto L3c
            r5 = 0
            return r5
        L3c:
            int r5 = r6 << 16
            int r6 = r2 << 8
            int r5 = r5 + r6
            int r5 = r5 + r4
            r5 = r5 | r7
            return r5
        L44:
            int r5 = r5 << 16
            int r0 = r2 << 8
            int r5 = r5 + r0
            int r5 = r5 + r6
            r5 = r5 | r7
            return r5
        L4c:
            int r5 = r2 << 16
            int r0 = r4 << 8
            int r5 = r5 + r0
            int r5 = r5 + r6
            r5 = r5 | r7
            return r5
        L54:
            int r0 = r2 << 16
            int r6 = r6 << 8
            int r0 = r0 + r6
            int r0 = r0 + r5
            r5 = r0 | r7
            return r5
        L5d:
            int r5 = r4 << 16
            int r6 = r6 << 8
            int r5 = r5 + r6
            int r5 = r5 + r2
            r5 = r5 | r7
            return r5
        L65:
            int r6 = r6 << 16
            int r5 = r5 << 8
            int r6 = r6 + r5
            int r6 = r6 + r2
            r5 = r6 | r7
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.hsvToRgb(float, float, float):int");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class AttributeType {
        private static final /* synthetic */ AttributeType[] $VALUES;
        public static final AttributeType BOOLEAN_TYPE;
        public static final AttributeType COLOR_DRAWABLE_TYPE;
        public static final AttributeType COLOR_TYPE;
        public static final AttributeType DIMENSION_TYPE;
        public static final AttributeType FLOAT_TYPE;
        public static final AttributeType INT_TYPE;
        public static final AttributeType REFERENCE_TYPE;
        public static final AttributeType STRING_TYPE;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private AttributeType(java.lang.String r2, int r3) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.constraintlayout.core.motion.CustomAttribute.AttributeType valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<androidx.constraintlayout.core.motion.CustomAttribute$AttributeType> r0 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = (androidx.constraintlayout.core.motion.CustomAttribute.AttributeType) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.valueOf(java.lang.String):androidx.constraintlayout.core.motion.CustomAttribute$AttributeType");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static androidx.constraintlayout.core.motion.CustomAttribute.AttributeType[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType[] r0 = (androidx.constraintlayout.core.motion.CustomAttribute.AttributeType[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.values():androidx.constraintlayout.core.motion.CustomAttribute$AttributeType[]");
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
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r0 = new androidx.constraintlayout.core.motion.CustomAttribute$AttributeType
                java.lang.String r1 = "INT_TYPE"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.INT_TYPE = r0
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = new androidx.constraintlayout.core.motion.CustomAttribute$AttributeType
                java.lang.String r2 = "FLOAT_TYPE"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.FLOAT_TYPE = r1
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r2 = new androidx.constraintlayout.core.motion.CustomAttribute$AttributeType
                java.lang.String r3 = "COLOR_TYPE"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.COLOR_TYPE = r2
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r3 = new androidx.constraintlayout.core.motion.CustomAttribute$AttributeType
                java.lang.String r4 = "COLOR_DRAWABLE_TYPE"
                r5 = 3
                r3.<init>(r4, r5)
                androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.COLOR_DRAWABLE_TYPE = r3
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r4 = new androidx.constraintlayout.core.motion.CustomAttribute$AttributeType
                java.lang.String r5 = "STRING_TYPE"
                r6 = 4
                r4.<init>(r5, r6)
                androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.STRING_TYPE = r4
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r5 = new androidx.constraintlayout.core.motion.CustomAttribute$AttributeType
                java.lang.String r6 = "BOOLEAN_TYPE"
                r7 = 5
                r5.<init>(r6, r7)
                androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.BOOLEAN_TYPE = r5
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r6 = new androidx.constraintlayout.core.motion.CustomAttribute$AttributeType
                java.lang.String r7 = "DIMENSION_TYPE"
                r8 = 6
                r6.<init>(r7, r8)
                androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.DIMENSION_TYPE = r6
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r7 = new androidx.constraintlayout.core.motion.CustomAttribute$AttributeType
                java.lang.String r8 = "REFERENCE_TYPE"
                r9 = 7
                r7.<init>(r8, r9)
                androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.REFERENCE_TYPE = r7
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType[] r0 = new androidx.constraintlayout.core.motion.CustomAttribute.AttributeType[]{r0, r1, r2, r3, r4, r5, r6, r7}
                androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.<clinit>():void");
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
    public androidx.constraintlayout.core.motion.CustomAttribute.AttributeType getType() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r0 = r1.mType
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.getType():androidx.constraintlayout.core.motion.CustomAttribute$AttributeType");
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.CustomAttribute$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;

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
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType = r0
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.REFERENCE_TYPE     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType     // Catch: java.lang.NoSuchFieldError -> L22
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.BOOLEAN_TYPE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType     // Catch: java.lang.NoSuchFieldError -> L2d
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.STRING_TYPE     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType     // Catch: java.lang.NoSuchFieldError -> L38
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.COLOR_TYPE     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType     // Catch: java.lang.NoSuchFieldError -> L43
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.COLOR_DRAWABLE_TYPE     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType     // Catch: java.lang.NoSuchFieldError -> L4e
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.INT_TYPE     // Catch: java.lang.NoSuchFieldError -> L4e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType     // Catch: java.lang.NoSuchFieldError -> L59
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.FLOAT_TYPE     // Catch: java.lang.NoSuchFieldError -> L59
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType     // Catch: java.lang.NoSuchFieldError -> L65
                androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = androidx.constraintlayout.core.motion.CustomAttribute.AttributeType.DIMENSION_TYPE     // Catch: java.lang.NoSuchFieldError -> L65
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L65
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L65
            L65:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.<clinit>():void");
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
    public boolean isContinuous() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = r3.mType
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L19
            r2 = 2
            if (r0 == r2) goto L19
            r2 = 3
            if (r0 == r2) goto L19
            return r1
        L19:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.isContinuous():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setFloatValue(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mFloatValue = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.setFloatValue(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setColorValue(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mColorValue = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.setColorValue(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIntValue(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIntegerValue = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.setIntValue(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setStringValue(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mStringValue = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.setStringValue(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int numberOfInterpolatedValues() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = r3.mType
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 4
            if (r0 == r1) goto L17
            r2 = 5
            if (r0 == r2) goto L17
            r0 = 1
            return r0
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.numberOfInterpolatedValues():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getValueToInterpolate() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = r2.mType
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 2: goto L2f;
                case 3: goto L27;
                case 4: goto L1f;
                case 5: goto L1f;
                case 6: goto L1b;
                case 7: goto L18;
                case 8: goto L15;
                default: goto L12;
            }
        L12:
            r0 = 2143289344(0x7fc00000, float:NaN)
            return r0
        L15:
            float r0 = r2.mFloatValue
            return r0
        L18:
            float r0 = r2.mFloatValue
            return r0
        L1b:
            int r0 = r2.mIntegerValue
            float r0 = (float) r0
            return r0
        L1f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Color does not have a single color to interpolate"
            r0.<init>(r1)
            throw r0
        L27:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Cannot interpolate String"
            r0.<init>(r1)
            throw r0
        L2f:
            boolean r0 = r2.mBooleanValue
            if (r0 == 0) goto L36
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L37
        L36:
            r0 = 0
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.getValueToInterpolate():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void getValuesToInterpolate(float[] r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = r10.mType
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 0
            switch(r0) {
                case 2: goto L69;
                case 3: goto L61;
                case 4: goto L24;
                case 5: goto L24;
                case 6: goto L1e;
                case 7: goto L19;
                case 8: goto L14;
                default: goto L13;
            }
        L13:
            goto L73
        L14:
            float r0 = r10.mFloatValue
            r11[r1] = r0
            goto L73
        L19:
            float r0 = r10.mFloatValue
            r11[r1] = r0
            goto L73
        L1e:
            int r0 = r10.mIntegerValue
            float r0 = (float) r0
            r11[r1] = r0
            goto L73
        L24:
            int r0 = r10.mColorValue
            int r2 = r0 >> 24
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r3 = r0 >> 16
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r4 = r0 >> 8
            r4 = r4 & 255(0xff, float:3.57E-43)
            r0 = r0 & 255(0xff, float:3.57E-43)
            float r3 = (float) r3
            r5 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 / r5
            double r6 = (double) r3
            r8 = 4612136378390124954(0x400199999999999a, double:2.2)
            double r6 = java.lang.Math.pow(r6, r8)
            float r3 = (float) r6
            float r4 = (float) r4
            float r4 = r4 / r5
            double r6 = (double) r4
            double r6 = java.lang.Math.pow(r6, r8)
            float r4 = (float) r6
            float r0 = (float) r0
            float r0 = r0 / r5
            double r6 = (double) r0
            double r6 = java.lang.Math.pow(r6, r8)
            float r0 = (float) r6
            r11[r1] = r3
            r1 = 1
            r11[r1] = r4
            r1 = 2
            r11[r1] = r0
            float r0 = (float) r2
            float r0 = r0 / r5
            r1 = 3
            r11[r1] = r0
            goto L73
        L61:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            java.lang.String r0 = "Color does not have a single color to interpolate"
            r11.<init>(r0)
            throw r11
        L69:
            boolean r0 = r10.mBooleanValue
            if (r0 == 0) goto L70
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L71
        L70:
            r0 = 0
        L71:
            r11[r1] = r0
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.getValuesToInterpolate(float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setValue(float[] r8) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = r7.mType
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 0
            switch(r0) {
                case 1: goto L57;
                case 2: goto L49;
                case 3: goto L41;
                case 4: goto L1f;
                case 5: goto L1f;
                case 6: goto L57;
                case 7: goto L1a;
                case 8: goto L15;
                default: goto L14;
            }
        L14:
            goto L5c
        L15:
            r8 = r8[r2]
            r7.mFloatValue = r8
            goto L5c
        L1a:
            r8 = r8[r2]
            r7.mFloatValue = r8
            goto L5c
        L1f:
            r0 = r8[r2]
            r1 = r8[r1]
            r2 = 2
            r2 = r8[r2]
            int r0 = hsvToRgb(r0, r1, r2)
            r7.mColorValue = r0
            r1 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = r0 & r1
            r1 = 3
            r8 = r8[r1]
            r1 = 1132396544(0x437f0000, float:255.0)
            float r8 = r8 * r1
            int r8 = (int) r8
            int r8 = clamp(r8)
            int r8 = r8 << 24
            r8 = r8 | r0
            r7.mColorValue = r8
            goto L5c
        L41:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.String r0 = "Color does not have a single color to interpolate"
            r8.<init>(r0)
            throw r8
        L49:
            r8 = r8[r2]
            double r3 = (double) r8
            r5 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 <= 0) goto L53
            goto L54
        L53:
            r1 = r2
        L54:
            r7.mBooleanValue = r1
            goto L5c
        L57:
            r8 = r8[r2]
            int r8 = (int) r8
            r7.mIntegerValue = r8
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.setValue(float[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean diff(androidx.constraintlayout.core.motion.CustomAttribute r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r4 == 0) goto L51
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = r3.mType
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r2 = r4.mType
            if (r1 == r2) goto Lf
            goto L51
        Lf:
            int[] r1 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r2 = r3.mType
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            switch(r1) {
                case 1: goto L4a;
                case 2: goto L42;
                case 3: goto L3a;
                case 4: goto L32;
                case 5: goto L32;
                case 6: goto L4a;
                case 7: goto L28;
                case 8: goto L1e;
                default: goto L1d;
            }
        L1d:
            return r0
        L1e:
            float r1 = r3.mFloatValue
            float r4 = r4.mFloatValue
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 != 0) goto L27
            r0 = r2
        L27:
            return r0
        L28:
            float r1 = r3.mFloatValue
            float r4 = r4.mFloatValue
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 != 0) goto L31
            r0 = r2
        L31:
            return r0
        L32:
            int r1 = r3.mColorValue
            int r4 = r4.mColorValue
            if (r1 != r4) goto L39
            r0 = r2
        L39:
            return r0
        L3a:
            int r1 = r3.mIntegerValue
            int r4 = r4.mIntegerValue
            if (r1 != r4) goto L41
            r0 = r2
        L41:
            return r0
        L42:
            boolean r1 = r3.mBooleanValue
            boolean r4 = r4.mBooleanValue
            if (r1 != r4) goto L49
            r0 = r2
        L49:
            return r0
        L4a:
            int r1 = r3.mIntegerValue
            int r4 = r4.mIntegerValue
            if (r1 != r4) goto L51
            r0 = r2
        L51:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.diff(androidx.constraintlayout.core.motion.CustomAttribute):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CustomAttribute(java.lang.String r2, androidx.constraintlayout.core.motion.CustomAttribute.AttributeType r3) {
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
            r1.mMethod = r0
            r1.mName = r2
            r1.mType = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.<init>(java.lang.String, androidx.constraintlayout.core.motion.CustomAttribute$AttributeType):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CustomAttribute(java.lang.String r2, androidx.constraintlayout.core.motion.CustomAttribute.AttributeType r3, java.lang.Object r4, boolean r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mName = r2
            r1.mType = r3
            r1.mMethod = r5
            r1.setValue(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.<init>(java.lang.String, androidx.constraintlayout.core.motion.CustomAttribute$AttributeType, java.lang.Object, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public CustomAttribute(androidx.constraintlayout.core.motion.CustomAttribute r2, java.lang.Object r3) {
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
            r1.mMethod = r0
            java.lang.String r0 = r2.mName
            r1.mName = r0
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r2 = r2.mType
            r1.mType = r2
            r1.setValue(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.<init>(androidx.constraintlayout.core.motion.CustomAttribute, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setValue(java.lang.Object r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = androidx.constraintlayout.core.motion.CustomAttribute.AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType
            androidx.constraintlayout.core.motion.CustomAttribute$AttributeType r1 = r2.mType
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L3c;
                case 2: goto L33;
                case 3: goto L2e;
                case 4: goto L25;
                case 5: goto L25;
                case 6: goto L3c;
                case 7: goto L1c;
                case 8: goto L13;
                default: goto L12;
            }
        L12:
            goto L44
        L13:
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            r2.mFloatValue = r3
            goto L44
        L1c:
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            r2.mFloatValue = r3
            goto L44
        L25:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2.mColorValue = r3
            goto L44
        L2e:
            java.lang.String r3 = (java.lang.String) r3
            r2.mStringValue = r3
            goto L44
        L33:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r2.mBooleanValue = r3
            goto L44
        L3c:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2.mIntegerValue = r3
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.CustomAttribute.setValue(java.lang.Object):void");
    }
}
