package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugMetadata.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/jvm/internal/ModuleNameRetriever;", "", "<init>", "()V", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "continuation", "Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "buildCache", "(Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;)Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "", "getModuleName", "(Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;)Ljava/lang/String;", "cache", "Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "notOnJava9", "Cache", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ModuleNameRetriever {
    public static final ModuleNameRetriever INSTANCE;
    private static Cache cache;
    private static final Cache notOnJava9;

    /* JADX INFO: compiled from: DebugMetadata.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "", "Ljava/lang/reflect/Method;", "getModuleMethod", "getDescriptorMethod", "nameMethod", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "Ljava/lang/reflect/Method;", "kotlin-stdlib"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class Cache {
        public final Method getDescriptorMethod;
        public final Method getModuleMethod;
        public final Method nameMethod;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Cache(java.lang.reflect.Method r2, java.lang.reflect.Method r3, java.lang.reflect.Method r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.getModuleMethod = r2
                r1.getDescriptorMethod = r3
                r1.nameMethod = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.coroutines.jvm.internal.ModuleNameRetriever.Cache.<init>(java.lang.reflect.Method, java.lang.reflect.Method, java.lang.reflect.Method):void");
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
    private ModuleNameRetriever() {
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.coroutines.jvm.internal.ModuleNameRetriever.<init>():void");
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
            kotlin.coroutines.jvm.internal.ModuleNameRetriever r0 = new kotlin.coroutines.jvm.internal.ModuleNameRetriever
            r0.<init>()
            kotlin.coroutines.jvm.internal.ModuleNameRetriever.INSTANCE = r0
            kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache r0 = new kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache
            r1 = 0
            r0.<init>(r1, r1, r1)
            kotlin.coroutines.jvm.internal.ModuleNameRetriever.notOnJava9 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.coroutines.jvm.internal.ModuleNameRetriever.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.String getModuleName(kotlin.coroutines.jvm.internal.BaseContinuationImpl r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "continuation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache r0 = kotlin.coroutines.jvm.internal.ModuleNameRetriever.cache
            if (r0 != 0) goto L12
            kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache r0 = r5.buildCache(r6)
        L12:
            kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache r1 = kotlin.coroutines.jvm.internal.ModuleNameRetriever.notOnJava9
            r2 = 0
            if (r0 != r1) goto L18
            return r2
        L18:
            java.lang.reflect.Method r1 = r0.getModuleMethod
            r3 = 0
            if (r1 == 0) goto L28
            java.lang.Class r6 = r6.getClass()
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.Object r6 = r1.invoke(r6, r4)
            goto L29
        L28:
            r6 = r2
        L29:
            if (r6 != 0) goto L2c
            return r2
        L2c:
            java.lang.reflect.Method r1 = r0.getDescriptorMethod
            if (r1 == 0) goto L37
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.Object r6 = r1.invoke(r6, r4)
            goto L38
        L37:
            r6 = r2
        L38:
            if (r6 != 0) goto L3b
            return r2
        L3b:
            java.lang.reflect.Method r0 = r0.nameMethod
            if (r0 == 0) goto L46
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.Object r6 = r0.invoke(r6, r1)
            goto L47
        L46:
            r6 = r2
        L47:
            boolean r0 = r6 instanceof java.lang.String
            if (r0 == 0) goto L4e
            r2 = r6
            java.lang.String r2 = (java.lang.String) r2
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.coroutines.jvm.internal.ModuleNameRetriever.getModuleName(kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private final kotlin.coroutines.jvm.internal.ModuleNameRetriever.Cache buildCache(kotlin.coroutines.jvm.internal.BaseContinuationImpl r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            java.lang.String r1 = "getModule"
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L44
            java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.f6ISi2(r0, r1, r3)     // Catch: java.lang.Exception -> L44
            java.lang.Class r1 = r6.getClass()     // Catch: java.lang.Exception -> L44
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Exception -> L44
            java.lang.String r3 = "java.lang.Module"
            java.lang.Class r1 = ucu082.hLCCf3.fsTFw1.loadClass(r1, r3)     // Catch: java.lang.Exception -> L44
            java.lang.String r3 = "getDescriptor"
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L44
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.f6ISi2(r1, r3, r4)     // Catch: java.lang.Exception -> L44
            java.lang.Class r6 = r6.getClass()     // Catch: java.lang.Exception -> L44
            java.lang.ClassLoader r6 = r6.getClassLoader()     // Catch: java.lang.Exception -> L44
            java.lang.String r3 = "java.lang.module.ModuleDescriptor"
            java.lang.Class r6 = ucu082.hLCCf3.fsTFw1.loadClass(r6, r3)     // Catch: java.lang.Exception -> L44
            java.lang.String r3 = "name"
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L44
            java.lang.reflect.Method r6 = ucu082.y1W6L6.hAAsG3.f6ISi2(r6, r3, r2)     // Catch: java.lang.Exception -> L44
            kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache r2 = new kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache     // Catch: java.lang.Exception -> L44
            r2.<init>(r0, r1, r6)     // Catch: java.lang.Exception -> L44
            kotlin.coroutines.jvm.internal.ModuleNameRetriever.cache = r2     // Catch: java.lang.Exception -> L44
            return r2
        L44:
            kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache r6 = kotlin.coroutines.jvm.internal.ModuleNameRetriever.notOnJava9
            kotlin.coroutines.jvm.internal.ModuleNameRetriever.cache = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.coroutines.jvm.internal.ModuleNameRetriever.buildCache(kotlin.coroutines.jvm.internal.BaseContinuationImpl):kotlin.coroutines.jvm.internal.ModuleNameRetriever$Cache");
    }
}
