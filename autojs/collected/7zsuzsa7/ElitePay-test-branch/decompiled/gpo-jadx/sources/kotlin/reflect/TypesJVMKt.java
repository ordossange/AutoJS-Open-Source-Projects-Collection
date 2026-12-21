package kotlin.reflect;

import kotlin.Metadata;

/* JADX INFO: compiled from: TypesJVM.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a)\u0010\u0006\u001a\u00020\u00052\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\u00020\u0005*\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0015\u001a\u00020\u0005*\u00020\f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u0015\u001a\u00020\u0005*\u00020\u00038BX\u0083\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0018"}, d2 = {"Ljava/lang/Class;", "jClass", "", "Lkotlin/reflect/KTypeProjection;", "arguments", "Ljava/lang/reflect/Type;", "createPossiblyInnerType", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type;", "type", "", "typeToString", "(Ljava/lang/reflect/Type;)Ljava/lang/String;", "Lkotlin/reflect/KType;", "", "forceWrapper", "computeJavaType", "(Lkotlin/reflect/KType;Z)Ljava/lang/reflect/Type;", "getJavaType", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "getJavaType$annotations", "(Lkotlin/reflect/KType;)V", "javaType", "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/reflect/Type;", "(Lkotlin/reflect/KTypeProjection;)V", "kotlin-stdlib"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TypesJVMKt {

    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
                kotlin.reflect.KVariance[] r0 = kotlin.reflect.KVariance.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.KVariance r1 = kotlin.reflect.KVariance.IN     // Catch: java.lang.NoSuchFieldError -> L15
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15
            L15:
                kotlin.reflect.KVariance r1 = kotlin.reflect.KVariance.INVARIANT     // Catch: java.lang.NoSuchFieldError -> L1e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1e
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1e
            L1e:
                kotlin.reflect.KVariance r1 = kotlin.reflect.KVariance.OUT     // Catch: java.lang.NoSuchFieldError -> L27
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L27
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L27
            L27:
                kotlin.reflect.TypesJVMKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.WhenMappings.<clinit>():void");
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
    public static final /* synthetic */ java.lang.reflect.Type access$computeJavaType(kotlin.reflect.KType r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Type r1 = computeJavaType(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.access$computeJavaType(kotlin.reflect.KType, boolean):java.lang.reflect.Type");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final /* synthetic */ java.lang.String access$typeToString(java.lang.reflect.Type r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r1 = typeToString(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.access$typeToString(java.lang.reflect.Type):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static /* synthetic */ void getJavaType$annotations(kotlin.reflect.KType r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.getJavaType$annotations(kotlin.reflect.KType):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static /* synthetic */ void getJavaType$annotations(kotlin.reflect.KTypeProjection r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.getJavaType$annotations(kotlin.reflect.KTypeProjection):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final java.lang.reflect.Type getJavaType(kotlin.reflect.KType r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r3 instanceof kotlin.jvm.internal.KTypeBase
            if (r0 == 0) goto L18
            r0 = r3
            kotlin.jvm.internal.KTypeBase r0 = (kotlin.jvm.internal.KTypeBase) r0
            java.lang.reflect.Type r0 = r0.getJavaType()
            if (r0 == 0) goto L18
            return r0
        L18:
            r0 = 1
            r1 = 0
            r2 = 0
            java.lang.reflect.Type r3 = computeJavaType$default(r3, r2, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.getJavaType(kotlin.reflect.KType):java.lang.reflect.Type");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.reflect.Type computeJavaType$default(kotlin.reflect.KType r1, boolean r2, int r3, java.lang.Object r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3 = r3 & 1
            if (r3 == 0) goto La
            r2 = 0
        La:
            java.lang.reflect.Type r1 = computeJavaType(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.computeJavaType$default(kotlin.reflect.KType, boolean, int, java.lang.Object):java.lang.reflect.Type");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.lang.reflect.Type computeJavaType(kotlin.reflect.KType r3, boolean r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.reflect.KClassifier r0 = r3.getClassifier()
            boolean r1 = r0 instanceof kotlin.reflect.KTypeParameter
            if (r1 == 0) goto L17
            kotlin.reflect.TypeVariableImpl r3 = new kotlin.reflect.TypeVariableImpl
            kotlin.reflect.KTypeParameter r0 = (kotlin.reflect.KTypeParameter) r0
            r3.<init>(r0)
            java.lang.reflect.Type r3 = (java.lang.reflect.Type) r3
            return r3
        L17:
            boolean r1 = r0 instanceof kotlin.reflect.KClass
            if (r1 == 0) goto Laa
            kotlin.reflect.KClass r0 = (kotlin.reflect.KClass) r0
            if (r4 == 0) goto L24
            java.lang.Class r4 = kotlin.jvm.JvmClassMappingKt.getJavaObjectType(r0)
            goto L28
        L24:
            java.lang.Class r4 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r0)
        L28:
            java.util.List r0 = r3.getArguments()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L35
            java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
            return r4
        L35:
            boolean r1 = r4.isArray()
            if (r1 == 0) goto La5
            java.lang.Class r1 = r4.getComponentType()
            boolean r1 = r1.isPrimitive()
            if (r1 == 0) goto L48
            java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
            return r4
        L48:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.singleOrNull(r0)
            kotlin.reflect.KTypeProjection r0 = (kotlin.reflect.KTypeProjection) r0
            if (r0 == 0) goto L90
            kotlin.reflect.KVariance r3 = r0.component1()
            kotlin.reflect.KType r0 = r0.component2()
            r1 = -1
            if (r3 != 0) goto L5d
            r3 = r1
            goto L65
        L5d:
            int[] r2 = kotlin.reflect.TypesJVMKt.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r2[r3]
        L65:
            if (r3 == r1) goto L8d
            r1 = 1
            if (r3 == r1) goto L8d
            r2 = 2
            if (r3 == r2) goto L77
            r2 = 3
            if (r3 != r2) goto L71
            goto L77
        L71:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L77:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r3 = 0
            r2 = 0
            java.lang.reflect.Type r3 = computeJavaType$default(r0, r3, r1, r2)
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto L85
            goto L8a
        L85:
            kotlin.reflect.GenericArrayTypeImpl r4 = new kotlin.reflect.GenericArrayTypeImpl
            r4.<init>(r3)
        L8a:
            java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
            goto L8f
        L8d:
            java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
        L8f:
            return r4
        L90:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "kotlin.Array must have exactly one type argument: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        La5:
            java.lang.reflect.Type r3 = createPossiblyInnerType(r4, r0)
            return r3
        Laa:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported type classifier: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.computeJavaType(kotlin.reflect.KType, boolean):java.lang.reflect.Type");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.lang.reflect.Type createPossiblyInnerType(java.lang.Class<?> r4, java.util.List<kotlin.reflect.KTypeProjection> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r4.getDeclaringClass()
            r1 = 10
            if (r0 != 0) goto L3d
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r1)
            r0.<init>(r1)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r5 = r5.iterator()
        L1e:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r5.next()
            kotlin.reflect.KTypeProjection r1 = (kotlin.reflect.KTypeProjection) r1
            java.lang.reflect.Type r1 = getJavaType(r1)
            r0.add(r1)
            goto L1e
        L32:
            java.util.List r0 = (java.util.List) r0
            kotlin.reflect.ParameterizedTypeImpl r5 = new kotlin.reflect.ParameterizedTypeImpl
            r1 = 0
            r5.<init>(r4, r1, r0)
            java.lang.reflect.Type r5 = (java.lang.reflect.Type) r5
            return r5
        L3d:
            int r2 = r4.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            if (r2 == 0) goto L78
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r2 = new java.util.ArrayList
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r1)
            r2.<init>(r1)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r5 = r5.iterator()
        L5a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L6e
            java.lang.Object r1 = r5.next()
            kotlin.reflect.KTypeProjection r1 = (kotlin.reflect.KTypeProjection) r1
            java.lang.reflect.Type r1 = getJavaType(r1)
            r2.add(r1)
            goto L5a
        L6e:
            java.util.List r2 = (java.util.List) r2
            kotlin.reflect.ParameterizedTypeImpl r5 = new kotlin.reflect.ParameterizedTypeImpl
            r5.<init>(r4, r0, r2)
            java.lang.reflect.Type r5 = (java.lang.reflect.Type) r5
            return r5
        L78:
            java.lang.reflect.TypeVariable[] r2 = r4.getTypeParameters()
            int r2 = r2.length
            int r3 = r5.size()
            java.util.List r3 = r5.subList(r2, r3)
            java.lang.reflect.Type r0 = createPossiblyInnerType(r0, r3)
            r3 = 0
            java.util.List r5 = r5.subList(r3, r2)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r2 = new java.util.ArrayList
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r1)
            r2.<init>(r1)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r5 = r5.iterator()
        L9f:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lb3
            java.lang.Object r1 = r5.next()
            kotlin.reflect.KTypeProjection r1 = (kotlin.reflect.KTypeProjection) r1
            java.lang.reflect.Type r1 = getJavaType(r1)
            r2.add(r1)
            goto L9f
        Lb3:
            java.util.List r2 = (java.util.List) r2
            kotlin.reflect.ParameterizedTypeImpl r5 = new kotlin.reflect.ParameterizedTypeImpl
            r5.<init>(r4, r0, r2)
            java.lang.reflect.Type r5 = (java.lang.reflect.Type) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.createPossiblyInnerType(java.lang.Class, java.util.List):java.lang.reflect.Type");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.lang.reflect.Type getJavaType(kotlin.reflect.KTypeProjection r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            kotlin.reflect.KVariance r0 = r4.getVariance()
            if (r0 != 0) goto L14
            kotlin.reflect.WildcardTypeImpl$Companion r4 = kotlin.reflect.WildcardTypeImpl.Companion
            kotlin.reflect.WildcardTypeImpl r4 = r4.getSTAR()
            java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
            return r4
        L14:
            kotlin.reflect.KType r4 = r4.getType()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int[] r1 = kotlin.reflect.TypesJVMKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L44
            r3 = 2
            if (r0 == r3) goto L3f
            r3 = 3
            if (r0 != r3) goto L39
            kotlin.reflect.WildcardTypeImpl r0 = new kotlin.reflect.WildcardTypeImpl
            java.lang.reflect.Type r4 = computeJavaType(r4, r2)
            r0.<init>(r4, r1)
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
            goto L4f
        L39:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L3f:
            java.lang.reflect.Type r0 = computeJavaType(r4, r2)
            goto L4f
        L44:
            kotlin.reflect.WildcardTypeImpl r0 = new kotlin.reflect.WildcardTypeImpl
            java.lang.reflect.Type r4 = computeJavaType(r4, r2)
            r0.<init>(r1, r4)
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
        L4f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.getJavaType(kotlin.reflect.KTypeProjection):java.lang.reflect.Type");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static final java.lang.String typeToString(java.lang.reflect.Type r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2 instanceof java.lang.Class
            if (r0 == 0) goto L4c
            r0 = r2
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r1 = r0.isArray()
            if (r1 == 0) goto L42
            kotlin.reflect.TypesJVMKt$typeToString$unwrap$1 r0 = kotlin.reflect.TypesJVMKt$typeToString$unwrap$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            kotlin.sequences.Sequence r2 = kotlin.sequences.SequencesKt.generateSequence(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = kotlin.sequences.SequencesKt.last(r2)
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.String r1 = r1.getName()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "[]"
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r2 = kotlin.sequences.SequencesKt.count(r2)
            java.lang.String r2 = kotlin.text.StringsKt.repeat(r1, r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            goto L46
        L42:
            java.lang.String r2 = r0.getName()
        L46:
            java.lang.String r0 = "{\n        if (type.isArr…   } else type.name\n    }"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            goto L50
        L4c:
            java.lang.String r2 = r2.toString()
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.TypesJVMKt.typeToString(java.lang.reflect.Type):java.lang.String");
    }
}
