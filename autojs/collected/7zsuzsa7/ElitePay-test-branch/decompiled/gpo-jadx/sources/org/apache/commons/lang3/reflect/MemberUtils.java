package org.apache.commons.lang3.reflect;

/* JADX INFO: loaded from: classes2.dex */
abstract class MemberUtils {
    private static final int ACCESS_TEST = 7;
    private static final Class<?>[] ORDERED_PRIMITIVE_TYPES;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isPackageAccess(int r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1 = r1 & 7
            if (r1 != 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.isPackageAccess(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    MemberUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.<init>():void");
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
            r0 = 7
            java.lang.Class[] r0 = new java.lang.Class[r0]
            r1 = 0
            java.lang.Class r2 = java.lang.Byte.TYPE
            r0[r1] = r2
            r1 = 1
            java.lang.Class r2 = java.lang.Short.TYPE
            r0[r1] = r2
            r1 = 2
            java.lang.Class r2 = java.lang.Character.TYPE
            r0[r1] = r2
            r1 = 3
            java.lang.Class r2 = java.lang.Integer.TYPE
            r0[r1] = r2
            r1 = 4
            java.lang.Class r2 = java.lang.Long.TYPE
            r0[r1] = r2
            r1 = 5
            java.lang.Class r2 = java.lang.Float.TYPE
            r0[r1] = r2
            r1 = 6
            java.lang.Class r2 = java.lang.Double.TYPE
            r0[r1] = r2
            org.apache.commons.lang3.reflect.MemberUtils.ORDERED_PRIMITIVE_TYPES = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean setAccessibleWorkaround(java.lang.reflect.AccessibleObject r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r3 == 0) goto L35
            boolean r1 = r3.isAccessible()
            if (r1 == 0) goto Lf
            goto L35
        Lf:
            r1 = r3
            java.lang.reflect.Member r1 = (java.lang.reflect.Member) r1
            boolean r2 = r3.isAccessible()
            if (r2 != 0) goto L35
            int r2 = r1.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isPublic(r2)
            if (r2 == 0) goto L35
            java.lang.Class r1 = r1.getDeclaringClass()
            int r1 = r1.getModifiers()
            boolean r1 = isPackageAccess(r1)
            if (r1 == 0) goto L35
            r1 = 1
            r3.setAccessible(r1)     // Catch: java.lang.SecurityException -> L35
            return r1
        L35:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.setAccessibleWorkaround(java.lang.reflect.AccessibleObject):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isAccessible(java.lang.reflect.Member r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r1 == 0) goto L19
            int r0 = r1.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r0)
            if (r0 == 0) goto L19
            boolean r1 = r1.isSynthetic()
            if (r1 != 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.isAccessible(java.lang.reflect.Member):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int compareConstructorFit(java.lang.reflect.Constructor<?> r1, java.lang.reflect.Constructor<?> r2, java.lang.Class<?>[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.reflect.MemberUtils$Executable r1 = org.apache.commons.lang3.reflect.MemberUtils.Executable.access$000(r1)
            org.apache.commons.lang3.reflect.MemberUtils$Executable r2 = org.apache.commons.lang3.reflect.MemberUtils.Executable.access$000(r2)
            int r1 = compareParameterTypes(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.compareConstructorFit(java.lang.reflect.Constructor, java.lang.reflect.Constructor, java.lang.Class[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static int compareMethodFit(java.lang.reflect.Method r1, java.lang.reflect.Method r2, java.lang.Class<?>[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.reflect.MemberUtils$Executable r1 = org.apache.commons.lang3.reflect.MemberUtils.Executable.access$100(r1)
            org.apache.commons.lang3.reflect.MemberUtils$Executable r2 = org.apache.commons.lang3.reflect.MemberUtils.Executable.access$100(r2)
            int r1 = compareParameterTypes(r1, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.compareMethodFit(java.lang.reflect.Method, java.lang.reflect.Method, java.lang.Class[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int compareParameterTypes(org.apache.commons.lang3.reflect.MemberUtils.Executable r1, org.apache.commons.lang3.reflect.MemberUtils.Executable r2, java.lang.Class<?>[] r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r1 = getTotalTransformationCost(r3, r1)
            float r2 = getTotalTransformationCost(r3, r2)
            int r1 = java.lang.Float.compare(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.compareParameterTypes(org.apache.commons.lang3.reflect.MemberUtils$Executable, org.apache.commons.lang3.reflect.MemberUtils$Executable, java.lang.Class[]):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float getTotalTransformationCost(java.lang.Class<?>[] r9, org.apache.commons.lang3.reflect.MemberUtils.Executable r10) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class[] r0 = r10.getParameterTypes()
            boolean r10 = r10.isVarArgs()
            r1 = 1
            int r2 = r0.length
            if (r10 == 0) goto L12
            int r2 = r2 - r1
        L12:
            long r2 = (long) r2
            int r4 = r9.length
            long r4 = (long) r4
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L1d
            r9 = 2139095039(0x7f7fffff, float:3.4028235E38)
            return r9
        L1d:
            r4 = 0
            r5 = 0
            r6 = r4
        L20:
            long r7 = (long) r6
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 >= 0) goto L31
            r7 = r9[r6]
            r8 = r0[r6]
            float r7 = getObjectTransformationCost(r7, r8)
            float r5 = r5 + r7
            int r6 = r6 + 1
            goto L20
        L31:
            if (r10 == 0) goto L84
            int r10 = r9.length
            int r2 = r0.length
            if (r10 >= r2) goto L39
            r10 = r1
            goto L3a
        L39:
            r10 = r4
        L3a:
            int r2 = r9.length
            int r3 = r0.length
            if (r2 != r3) goto L4f
            int r2 = r9.length
            int r2 = r2 - r1
            r2 = r9[r2]
            if (r2 == 0) goto L4f
            int r2 = r9.length
            int r2 = r2 - r1
            r2 = r9[r2]
            boolean r2 = r2.isArray()
            if (r2 == 0) goto L4f
            r4 = r1
        L4f:
            int r2 = r0.length
            int r2 = r2 - r1
            r2 = r0[r2]
            java.lang.Class r2 = r2.getComponentType()
            r3 = 981668463(0x3a83126f, float:0.001)
            if (r10 == 0) goto L65
            java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
            float r9 = getObjectTransformationCost(r2, r9)
        L62:
            float r9 = r9 + r3
            float r5 = r5 + r9
            goto L84
        L65:
            if (r4 == 0) goto L74
            int r10 = r9.length
            int r10 = r10 - r1
            r9 = r9[r10]
            java.lang.Class r9 = r9.getComponentType()
            float r9 = getObjectTransformationCost(r9, r2)
            goto L62
        L74:
            int r10 = r0.length
            int r10 = r10 - r1
        L76:
            int r0 = r9.length
            if (r10 >= r0) goto L84
            r0 = r9[r10]
            float r0 = getObjectTransformationCost(r0, r2)
            float r0 = r0 + r3
            float r5 = r5 + r0
            int r10 = r10 + 1
            goto L76
        L84:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.getTotalTransformationCost(java.lang.Class[], org.apache.commons.lang3.reflect.MemberUtils$Executable):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float getObjectTransformationCost(java.lang.Class<?> r2, java.lang.Class<?> r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.isPrimitive()
            if (r0 == 0) goto L10
            float r2 = getPrimitivePromotionCost(r2, r3)
            return r2
        L10:
            r0 = 0
        L11:
            if (r2 == 0) goto L31
            boolean r1 = r3.equals(r2)
            if (r1 != 0) goto L31
            boolean r1 = r3.isInterface()
            if (r1 == 0) goto L29
            boolean r1 = org.apache.commons.lang3.ClassUtils.isAssignable(r2, r3)
            if (r1 == 0) goto L29
            r3 = 1048576000(0x3e800000, float:0.25)
            float r0 = r0 + r3
            goto L31
        L29:
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 + r1
            java.lang.Class r2 = r2.getSuperclass()
            goto L11
        L31:
            if (r2 != 0) goto L36
            r2 = 1069547520(0x3fc00000, float:1.5)
            float r0 = r0 + r2
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.getObjectTransformationCost(java.lang.Class, java.lang.Class):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static float getPrimitivePromotionCost(java.lang.Class<?> r5, java.lang.Class<?> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r5 != 0) goto La
            r5 = 1069547520(0x3fc00000, float:1.5)
            return r5
        La:
            boolean r0 = r5.isPrimitive()
            r1 = 1036831949(0x3dcccccd, float:0.1)
            if (r0 != 0) goto L19
            java.lang.Class r5 = org.apache.commons.lang3.ClassUtils.wrapperToPrimitive(r5)
            r0 = r1
            goto L1a
        L19:
            r0 = 0
        L1a:
            r2 = 0
        L1b:
            if (r5 == r6) goto L33
            java.lang.Class<?>[] r3 = org.apache.commons.lang3.reflect.MemberUtils.ORDERED_PRIMITIVE_TYPES
            int r4 = r3.length
            if (r2 >= r4) goto L33
            r4 = r3[r2]
            if (r5 != r4) goto L30
            float r0 = r0 + r1
            int r4 = r3.length
            int r4 = r4 + (-1)
            if (r2 >= r4) goto L30
            int r5 = r2 + 1
            r5 = r3[r5]
        L30:
            int r2 = r2 + 1
            goto L1b
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.getPrimitivePromotionCost(java.lang.Class, java.lang.Class):float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isMatchingMethod(java.lang.reflect.Method r1, java.lang.Class<?>[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.reflect.MemberUtils$Executable r1 = org.apache.commons.lang3.reflect.MemberUtils.Executable.access$100(r1)
            boolean r1 = isMatchingExecutable(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.isMatchingMethod(java.lang.reflect.Method, java.lang.Class[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean isMatchingConstructor(java.lang.reflect.Constructor<?> r1, java.lang.Class<?>[] r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.reflect.MemberUtils$Executable r1 = org.apache.commons.lang3.reflect.MemberUtils.Executable.access$000(r1)
            boolean r1 = isMatchingExecutable(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.isMatchingConstructor(java.lang.reflect.Constructor, java.lang.Class[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isMatchingExecutable(org.apache.commons.lang3.reflect.MemberUtils.Executable r5, java.lang.Class<?>[] r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class[] r0 = r5.getParameterTypes()
            r1 = 1
            boolean r2 = org.apache.commons.lang3.ClassUtils.isAssignable(r6, r0, r1)
            if (r2 == 0) goto L11
            return r1
        L11:
            boolean r5 = r5.isVarArgs()
            r2 = 0
            if (r5 == 0) goto L46
            r5 = r2
        L19:
            int r3 = r0.length
            int r3 = r3 - r1
            if (r5 >= r3) goto L2e
            int r3 = r6.length
            if (r5 >= r3) goto L2e
            r3 = r6[r5]
            r4 = r0[r5]
            boolean r3 = org.apache.commons.lang3.ClassUtils.isAssignable(r3, r4, r1)
            if (r3 != 0) goto L2b
            return r2
        L2b:
            int r5 = r5 + 1
            goto L19
        L2e:
            int r3 = r0.length
            int r3 = r3 - r1
            r0 = r0[r3]
            java.lang.Class r0 = r0.getComponentType()
        L36:
            int r3 = r6.length
            if (r5 >= r3) goto L45
            r3 = r6[r5]
            boolean r3 = org.apache.commons.lang3.ClassUtils.isAssignable(r3, r0, r1)
            if (r3 != 0) goto L42
            return r2
        L42:
            int r5 = r5 + 1
            goto L36
        L45:
            return r1
        L46:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.isMatchingExecutable(org.apache.commons.lang3.reflect.MemberUtils$Executable, java.lang.Class[]):boolean");
    }

    private static final class Executable {
        private final boolean isVarArgs;
        private final Class<?>[] parameterTypes;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ org.apache.commons.lang3.reflect.MemberUtils.Executable access$000(java.lang.reflect.Constructor r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.apache.commons.lang3.reflect.MemberUtils$Executable r1 = of(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.Executable.access$000(java.lang.reflect.Constructor):org.apache.commons.lang3.reflect.MemberUtils$Executable");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ org.apache.commons.lang3.reflect.MemberUtils.Executable access$100(java.lang.reflect.Method r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.apache.commons.lang3.reflect.MemberUtils$Executable r1 = of(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.Executable.access$100(java.lang.reflect.Method):org.apache.commons.lang3.reflect.MemberUtils$Executable");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static org.apache.commons.lang3.reflect.MemberUtils.Executable of(java.lang.reflect.Method r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.apache.commons.lang3.reflect.MemberUtils$Executable r0 = new org.apache.commons.lang3.reflect.MemberUtils$Executable
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.Executable.of(java.lang.reflect.Method):org.apache.commons.lang3.reflect.MemberUtils$Executable");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static org.apache.commons.lang3.reflect.MemberUtils.Executable of(java.lang.reflect.Constructor<?> r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                org.apache.commons.lang3.reflect.MemberUtils$Executable r0 = new org.apache.commons.lang3.reflect.MemberUtils$Executable
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.Executable.of(java.lang.reflect.Constructor):org.apache.commons.lang3.reflect.MemberUtils$Executable");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Executable(java.lang.reflect.Method r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.Class[] r0 = r2.getParameterTypes()
                r1.parameterTypes = r0
                boolean r2 = r2.isVarArgs()
                r1.isVarArgs = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.Executable.<init>(java.lang.reflect.Method):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Executable(java.lang.reflect.Constructor<?> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.Class[] r0 = r2.getParameterTypes()
                r1.parameterTypes = r0
                boolean r2 = r2.isVarArgs()
                r1.isVarArgs = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.Executable.<init>(java.lang.reflect.Constructor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public java.lang.Class<?>[] getParameterTypes() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<?>[] r0 = r1.parameterTypes
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.Executable.getParameterTypes():java.lang.Class[]");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean isVarArgs() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.isVarArgs
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.reflect.MemberUtils.Executable.isVarArgs():boolean");
        }
    }
}
