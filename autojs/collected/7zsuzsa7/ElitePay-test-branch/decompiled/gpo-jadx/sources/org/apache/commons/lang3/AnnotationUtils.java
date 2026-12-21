package org.apache.commons.lang3;

import org.apache.commons.lang3.builder.ToStringStyle;

/* JADX INFO: loaded from: classes2.dex */
public class AnnotationUtils {
    private static final ToStringStyle TO_STRING_STYLE;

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
            org.apache.commons.lang3.AnnotationUtils$1 r0 = new org.apache.commons.lang3.AnnotationUtils$1
            r0.<init>()
            org.apache.commons.lang3.AnnotationUtils.TO_STRING_STYLE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AnnotationUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean equals(java.lang.annotation.Annotation r8, java.lang.annotation.Annotation r9) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            if (r8 != r9) goto L9
            return r0
        L9:
            r1 = 0
            if (r8 == 0) goto L64
            if (r9 != 0) goto Lf
            goto L64
        Lf:
            java.lang.Class r2 = r8.annotationType()
            java.lang.Class r3 = r9.annotationType()
            java.lang.Object[] r4 = new java.lang.Object[]{r8}
            java.lang.String r5 = "Annotation %s with null annotationType()"
            org.apache.commons.lang3.Validate.notNull(r2, r5, r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r9}
            org.apache.commons.lang3.Validate.notNull(r3, r5, r4)
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L2e
            return r1
        L2e:
            java.lang.reflect.Method[] r2 = r2.getDeclaredMethods()     // Catch: java.lang.Throwable -> L64
            int r3 = r2.length     // Catch: java.lang.Throwable -> L64
            r4 = r1
        L34:
            if (r4 >= r3) goto L63
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L64
            java.lang.Class[] r6 = r5.getParameterTypes()     // Catch: java.lang.Throwable -> L64
            int r6 = r6.length     // Catch: java.lang.Throwable -> L64
            if (r6 != 0) goto L60
            java.lang.Class r6 = r5.getReturnType()     // Catch: java.lang.Throwable -> L64
            boolean r6 = isValidAnnotationMemberType(r6)     // Catch: java.lang.Throwable -> L64
            if (r6 == 0) goto L60
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L64
            java.lang.Object r6 = r5.invoke(r8, r6)     // Catch: java.lang.Throwable -> L64
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L64
            java.lang.Object r7 = r5.invoke(r9, r7)     // Catch: java.lang.Throwable -> L64
            java.lang.Class r5 = r5.getReturnType()     // Catch: java.lang.Throwable -> L64
            boolean r5 = memberEquals(r5, r6, r7)     // Catch: java.lang.Throwable -> L64
            if (r5 != 0) goto L60
            return r1
        L60:
            int r4 = r4 + 1
            goto L34
        L63:
            return r0
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.equals(java.lang.annotation.Annotation, java.lang.annotation.Annotation):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int hashCode(java.lang.annotation.Annotation r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r7.annotationType()
            java.lang.reflect.Method[] r0 = r0.getDeclaredMethods()
            int r1 = r0.length
            r2 = 0
            r3 = r2
            r4 = r3
        L11:
            if (r3 >= r1) goto L42
            r5 = r0[r3]
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L39 java.lang.RuntimeException -> L40
            java.lang.Object r6 = r5.invoke(r7, r6)     // Catch: java.lang.Exception -> L39 java.lang.RuntimeException -> L40
            if (r6 == 0) goto L29
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Exception -> L39 java.lang.RuntimeException -> L40
            int r5 = hashMember(r5, r6)     // Catch: java.lang.Exception -> L39 java.lang.RuntimeException -> L40
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L11
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L39 java.lang.RuntimeException -> L40
            java.lang.String r0 = "Annotation method %s returned null"
            java.lang.Object[] r1 = new java.lang.Object[]{r5}     // Catch: java.lang.Exception -> L39 java.lang.RuntimeException -> L40
            java.lang.String r0 = java.lang.String.format(r0, r1)     // Catch: java.lang.Exception -> L39 java.lang.RuntimeException -> L40
            r7.<init>(r0)     // Catch: java.lang.Exception -> L39 java.lang.RuntimeException -> L40
            throw r7     // Catch: java.lang.Exception -> L39 java.lang.RuntimeException -> L40
        L39:
            r7 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r7)
            throw r0
        L40:
            r7 = move-exception
            throw r7
        L42:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.hashCode(java.lang.annotation.Annotation):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static java.lang.String toString(java.lang.annotation.Annotation r8) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.apache.commons.lang3.builder.ToStringBuilder r0 = new org.apache.commons.lang3.builder.ToStringBuilder
            org.apache.commons.lang3.builder.ToStringStyle r1 = org.apache.commons.lang3.AnnotationUtils.TO_STRING_STYLE
            r0.<init>(r8, r1)
            java.lang.Class r1 = r8.annotationType()
            java.lang.reflect.Method[] r1 = r1.getDeclaredMethods()
            int r2 = r1.length
            r3 = 0
            r4 = r3
        L17:
            if (r4 >= r2) goto L3c
            r5 = r1[r4]
            java.lang.Class[] r6 = r5.getParameterTypes()
            int r6 = r6.length
            if (r6 <= 0) goto L23
            goto L30
        L23:
            java.lang.String r6 = r5.getName()     // Catch: java.lang.Exception -> L33 java.lang.RuntimeException -> L3a
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L33 java.lang.RuntimeException -> L3a
            java.lang.Object r5 = r5.invoke(r8, r7)     // Catch: java.lang.Exception -> L33 java.lang.RuntimeException -> L3a
            r0.append(r6, r5)     // Catch: java.lang.Exception -> L33 java.lang.RuntimeException -> L3a
        L30:
            int r4 = r4 + 1
            goto L17
        L33:
            r8 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r8)
            throw r0
        L3a:
            r8 = move-exception
            throw r8
        L3c:
            java.lang.String r8 = r0.build2()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.toString(java.lang.annotation.Annotation):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isValidAnnotationMemberType(java.lang.Class<?> r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r2 != 0) goto L9
            return r0
        L9:
            boolean r1 = r2.isArray()
            if (r1 == 0) goto L13
            java.lang.Class r2 = r2.getComponentType()
        L13:
            boolean r1 = r2.isPrimitive()
            if (r1 != 0) goto L35
            boolean r1 = r2.isEnum()
            if (r1 != 0) goto L35
            boolean r1 = r2.isAnnotation()
            if (r1 != 0) goto L35
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L35
            java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L36
        L35:
            r0 = 1
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.isValidAnnotationMemberType(java.lang.Class):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int hashMember(java.lang.String r1, java.lang.Object r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.hashCode()
            int r1 = r1 * 127
            java.lang.Class r0 = r2.getClass()
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L23
            java.lang.Class r0 = r2.getClass()
            java.lang.Class r0 = r0.getComponentType()
            int r2 = arrayMemberHash(r0, r2)
        L21:
            r1 = r1 ^ r2
            return r1
        L23:
            boolean r0 = r2 instanceof java.lang.annotation.Annotation
            if (r0 == 0) goto L2e
            java.lang.annotation.Annotation r2 = (java.lang.annotation.Annotation) r2
            int r2 = hashCode(r2)
            goto L21
        L2e:
            int r2 = r2.hashCode()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.hashMember(java.lang.String, java.lang.Object):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean memberEquals(java.lang.Class<?> r1, java.lang.Object r2, java.lang.Object r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != r3) goto L9
            r1 = 1
            return r1
        L9:
            if (r2 == 0) goto L31
            if (r3 != 0) goto Le
            goto L31
        Le:
            boolean r0 = r1.isArray()
            if (r0 == 0) goto L1d
            java.lang.Class r1 = r1.getComponentType()
            boolean r1 = arrayMemberEquals(r1, r2, r3)
            return r1
        L1d:
            boolean r1 = r1.isAnnotation()
            if (r1 == 0) goto L2c
            java.lang.annotation.Annotation r2 = (java.lang.annotation.Annotation) r2
            java.lang.annotation.Annotation r3 = (java.lang.annotation.Annotation) r3
            boolean r1 = equals(r2, r3)
            return r1
        L2c:
            boolean r1 = r2.equals(r3)
            return r1
        L31:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.memberEquals(java.lang.Class, java.lang.Object, java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean arrayMemberEquals(java.lang.Class<?> r1, java.lang.Object r2, java.lang.Object r3) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.arrayMemberEquals(java.lang.Class, java.lang.Object, java.lang.Object):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean annotationArrayMemberEquals(java.lang.annotation.Annotation[] r4, java.lang.annotation.Annotation[] r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r4.length
            int r1 = r5.length
            r2 = 0
            if (r0 == r1) goto Lb
            return r2
        Lb:
            r0 = r2
        Lc:
            int r1 = r4.length
            if (r0 >= r1) goto L1d
            r1 = r4[r0]
            r3 = r5[r0]
            boolean r1 = equals(r1, r3)
            if (r1 != 0) goto L1a
            return r2
        L1a:
            int r0 = r0 + 1
            goto Lc
        L1d:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.annotationArrayMemberEquals(java.lang.annotation.Annotation[], java.lang.annotation.Annotation[]):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static int arrayMemberHash(java.lang.Class<?> r1, java.lang.Object r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = java.lang.Byte.TYPE
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            byte[] r2 = (byte[]) r2
            byte[] r2 = (byte[]) r2
            int r1 = java.util.Arrays.hashCode(r2)
            return r1
        L16:
            java.lang.Class r0 = java.lang.Short.TYPE
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L27
            short[] r2 = (short[]) r2
            short[] r2 = (short[]) r2
            int r1 = java.util.Arrays.hashCode(r2)
            return r1
        L27:
            java.lang.Class r0 = java.lang.Integer.TYPE
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L38
            int[] r2 = (int[]) r2
            int[] r2 = (int[]) r2
            int r1 = java.util.Arrays.hashCode(r2)
            return r1
        L38:
            java.lang.Class r0 = java.lang.Character.TYPE
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L49
            char[] r2 = (char[]) r2
            char[] r2 = (char[]) r2
            int r1 = java.util.Arrays.hashCode(r2)
            return r1
        L49:
            java.lang.Class r0 = java.lang.Long.TYPE
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5a
            long[] r2 = (long[]) r2
            long[] r2 = (long[]) r2
            int r1 = java.util.Arrays.hashCode(r2)
            return r1
        L5a:
            java.lang.Class r0 = java.lang.Float.TYPE
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L6b
            float[] r2 = (float[]) r2
            float[] r2 = (float[]) r2
            int r1 = java.util.Arrays.hashCode(r2)
            return r1
        L6b:
            java.lang.Class r0 = java.lang.Double.TYPE
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7c
            double[] r2 = (double[]) r2
            double[] r2 = (double[]) r2
            int r1 = java.util.Arrays.hashCode(r2)
            return r1
        L7c:
            java.lang.Class r0 = java.lang.Boolean.TYPE
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L8d
            boolean[] r2 = (boolean[]) r2
            boolean[] r2 = (boolean[]) r2
            int r1 = java.util.Arrays.hashCode(r2)
            return r1
        L8d:
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r1 = java.util.Arrays.hashCode(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.AnnotationUtils.arrayMemberHash(java.lang.Class, java.lang.Object):int");
    }
}
