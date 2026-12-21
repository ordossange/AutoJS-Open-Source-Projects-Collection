package retrofit2;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import retrofit2.CallAdapter;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes2.dex */
public final class Retrofit {
    final List<CallAdapter.Factory> adapterFactories;
    final HttpUrl baseUrl;
    final Call.Factory callFactory;
    final Executor callbackExecutor;
    final List<Converter.Factory> converterFactories;
    private final Map<Method, ServiceMethod<?, ?>> serviceMethodCache;
    final boolean validateEagerly;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    Retrofit(okhttp3.Call.Factory r2, okhttp3.HttpUrl r3, java.util.List<retrofit2.Converter.Factory> r4, java.util.List<retrofit2.CallAdapter.Factory> r5, java.util.concurrent.Executor r6, boolean r7) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.serviceMethodCache = r0
            r1.callFactory = r2
            r1.baseUrl = r3
            java.util.List r2 = java.util.Collections.unmodifiableList(r4)
            r1.converterFactories = r2
            java.util.List r2 = java.util.Collections.unmodifiableList(r5)
            r1.adapterFactories = r2
            r1.callbackExecutor = r6
            r1.validateEagerly = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.<init>(okhttp3.Call$Factory, okhttp3.HttpUrl, java.util.List, java.util.List, java.util.concurrent.Executor, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> T create(java.lang.Class<T> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.Utils.validateServiceInterface(r4)
            boolean r0 = r3.validateEagerly
            if (r0 == 0) goto Lf
            r3.eagerlyValidateMethods(r4)
        Lf:
            java.lang.ClassLoader r0 = r4.getClassLoader()
            r1 = 1
            java.lang.Class[] r1 = new java.lang.Class[r1]
            r2 = 0
            r1[r2] = r4
            retrofit2.Retrofit$1 r2 = new retrofit2.Retrofit$1
            r2.<init>(r3, r4)
            java.lang.Object r4 = java.lang.reflect.Proxy.newProxyInstance(r0, r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.create(java.lang.Class):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void eagerlyValidateMethods(java.lang.Class<?> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.Platform r0 = retrofit2.Platform.get()
            java.lang.reflect.Method[] r6 = r6.getDeclaredMethods()
            int r1 = r6.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L1f
            r3 = r6[r2]
            boolean r4 = r0.isDefaultMethod(r3)
            if (r4 != 0) goto L1c
            r5.loadServiceMethod(r3)
        L1c:
            int r2 = r2 + 1
            goto Lf
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.eagerlyValidateMethods(java.lang.Class):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    retrofit2.ServiceMethod<?, ?> loadServiceMethod(java.lang.reflect.Method r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Map<java.lang.reflect.Method, retrofit2.ServiceMethod<?, ?>> r0 = r3.serviceMethodCache
            java.lang.Object r0 = r0.get(r4)
            retrofit2.ServiceMethod r0 = (retrofit2.ServiceMethod) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            java.util.Map<java.lang.reflect.Method, retrofit2.ServiceMethod<?, ?>> r0 = r3.serviceMethodCache
            monitor-enter(r0)
            java.util.Map<java.lang.reflect.Method, retrofit2.ServiceMethod<?, ?>> r1 = r3.serviceMethodCache     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L2d
            retrofit2.ServiceMethod r1 = (retrofit2.ServiceMethod) r1     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L2b
            retrofit2.ServiceMethod$Builder r1 = new retrofit2.ServiceMethod$Builder     // Catch: java.lang.Throwable -> L2d
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L2d
            retrofit2.ServiceMethod r1 = r1.build()     // Catch: java.lang.Throwable -> L2d
            java.util.Map<java.lang.reflect.Method, retrofit2.ServiceMethod<?, ?>> r2 = r3.serviceMethodCache     // Catch: java.lang.Throwable -> L2d
            r2.put(r4, r1)     // Catch: java.lang.Throwable -> L2d
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            return r1
        L2d:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.loadServiceMethod(java.lang.reflect.Method):retrofit2.ServiceMethod");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.Call.Factory callFactory() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.Call$Factory r0 = r1.callFactory
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.callFactory():okhttp3.Call$Factory");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public okhttp3.HttpUrl baseUrl() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.HttpUrl r0 = r1.baseUrl
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.baseUrl():okhttp3.HttpUrl");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<retrofit2.CallAdapter.Factory> callAdapterFactories() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<retrofit2.CallAdapter$Factory> r0 = r1.adapterFactories
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.callAdapterFactories():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public retrofit2.CallAdapter<?, ?> callAdapter(java.lang.reflect.Type r2, java.lang.annotation.Annotation[] r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            retrofit2.CallAdapter r2 = r1.nextCallAdapter(r0, r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.callAdapter(java.lang.reflect.Type, java.lang.annotation.Annotation[]):retrofit2.CallAdapter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public retrofit2.CallAdapter<?, ?> nextCallAdapter(retrofit2.CallAdapter.Factory r5, java.lang.reflect.Type r6, java.lang.annotation.Annotation[] r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "returnType == null"
            retrofit2.Utils.checkNotNull(r6, r0)
            java.lang.String r0 = "annotations == null"
            retrofit2.Utils.checkNotNull(r7, r0)
            java.util.List<retrofit2.CallAdapter$Factory> r0 = r4.adapterFactories
            int r0 = r0.indexOf(r5)
            int r0 = r0 + 1
            java.util.List<retrofit2.CallAdapter$Factory> r1 = r4.adapterFactories
            int r1 = r1.size()
            r2 = r0
        L1e:
            if (r2 >= r1) goto L32
            java.util.List<retrofit2.CallAdapter$Factory> r3 = r4.adapterFactories
            java.lang.Object r3 = r3.get(r2)
            retrofit2.CallAdapter$Factory r3 = (retrofit2.CallAdapter.Factory) r3
            retrofit2.CallAdapter r3 = r3.get(r6, r7, r4)
            if (r3 == 0) goto L2f
            return r3
        L2f:
            int r2 = r2 + 1
            goto L1e
        L32:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not locate call adapter for "
            r7.<init>(r1)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r7 = ".\n"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = "\n   * "
            if (r5 == 0) goto L6e
            java.lang.String r5 = "  Skipped:"
            r6.append(r5)
            r5 = 0
        L4d:
            if (r5 >= r0) goto L69
            java.lang.StringBuilder r1 = r6.append(r7)
            java.util.List<retrofit2.CallAdapter$Factory> r2 = r4.adapterFactories
            java.lang.Object r2 = r2.get(r5)
            retrofit2.CallAdapter$Factory r2 = (retrofit2.CallAdapter.Factory) r2
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            int r5 = r5 + 1
            goto L4d
        L69:
            r5 = 10
            r6.append(r5)
        L6e:
            java.lang.String r5 = "  Tried:"
            r6.append(r5)
            java.util.List<retrofit2.CallAdapter$Factory> r5 = r4.adapterFactories
            int r5 = r5.size()
        L79:
            if (r0 >= r5) goto L95
            java.lang.StringBuilder r1 = r6.append(r7)
            java.util.List<retrofit2.CallAdapter$Factory> r2 = r4.adapterFactories
            java.lang.Object r2 = r2.get(r0)
            retrofit2.CallAdapter$Factory r2 = (retrofit2.CallAdapter.Factory) r2
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            int r0 = r0 + 1
            goto L79
        L95:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.nextCallAdapter(retrofit2.CallAdapter$Factory, java.lang.reflect.Type, java.lang.annotation.Annotation[]):retrofit2.CallAdapter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<retrofit2.Converter.Factory> converterFactories() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<retrofit2.Converter$Factory> r0 = r1.converterFactories
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.converterFactories():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> retrofit2.Converter<T, okhttp3.RequestBody> requestBodyConverter(java.lang.reflect.Type r2, java.lang.annotation.Annotation[] r3, java.lang.annotation.Annotation[] r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            retrofit2.Converter r2 = r1.nextRequestBodyConverter(r0, r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.requestBodyConverter(java.lang.reflect.Type, java.lang.annotation.Annotation[], java.lang.annotation.Annotation[]):retrofit2.Converter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> retrofit2.Converter<T, okhttp3.RequestBody> nextRequestBodyConverter(retrofit2.Converter.Factory r5, java.lang.reflect.Type r6, java.lang.annotation.Annotation[] r7, java.lang.annotation.Annotation[] r8) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "type == null"
            retrofit2.Utils.checkNotNull(r6, r0)
            java.lang.String r0 = "parameterAnnotations == null"
            retrofit2.Utils.checkNotNull(r7, r0)
            java.lang.String r0 = "methodAnnotations == null"
            retrofit2.Utils.checkNotNull(r8, r0)
            java.util.List<retrofit2.Converter$Factory> r0 = r4.converterFactories
            int r0 = r0.indexOf(r5)
            int r0 = r0 + 1
            java.util.List<retrofit2.Converter$Factory> r1 = r4.converterFactories
            int r1 = r1.size()
            r2 = r0
        L23:
            if (r2 >= r1) goto L37
            java.util.List<retrofit2.Converter$Factory> r3 = r4.converterFactories
            java.lang.Object r3 = r3.get(r2)
            retrofit2.Converter$Factory r3 = (retrofit2.Converter.Factory) r3
            retrofit2.Converter r3 = r3.requestBodyConverter(r6, r7, r8, r4)
            if (r3 == 0) goto L34
            return r3
        L34:
            int r2 = r2 + 1
            goto L23
        L37:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Could not locate RequestBody converter for "
            r7.<init>(r8)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r7 = ".\n"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = "\n   * "
            if (r5 == 0) goto L73
            java.lang.String r5 = "  Skipped:"
            r6.append(r5)
            r5 = 0
        L52:
            if (r5 >= r0) goto L6e
            java.lang.StringBuilder r8 = r6.append(r7)
            java.util.List<retrofit2.Converter$Factory> r1 = r4.converterFactories
            java.lang.Object r1 = r1.get(r5)
            retrofit2.Converter$Factory r1 = (retrofit2.Converter.Factory) r1
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r8.append(r1)
            int r5 = r5 + 1
            goto L52
        L6e:
            r5 = 10
            r6.append(r5)
        L73:
            java.lang.String r5 = "  Tried:"
            r6.append(r5)
            java.util.List<retrofit2.Converter$Factory> r5 = r4.converterFactories
            int r5 = r5.size()
        L7e:
            if (r0 >= r5) goto L9a
            java.lang.StringBuilder r8 = r6.append(r7)
            java.util.List<retrofit2.Converter$Factory> r1 = r4.converterFactories
            java.lang.Object r1 = r1.get(r0)
            retrofit2.Converter$Factory r1 = (retrofit2.Converter.Factory) r1
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r8.append(r1)
            int r0 = r0 + 1
            goto L7e
        L9a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.nextRequestBodyConverter(retrofit2.Converter$Factory, java.lang.reflect.Type, java.lang.annotation.Annotation[], java.lang.annotation.Annotation[]):retrofit2.Converter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> retrofit2.Converter<okhttp3.ResponseBody, T> responseBodyConverter(java.lang.reflect.Type r2, java.lang.annotation.Annotation[] r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            retrofit2.Converter r2 = r1.nextResponseBodyConverter(r0, r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.responseBodyConverter(java.lang.reflect.Type, java.lang.annotation.Annotation[]):retrofit2.Converter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> retrofit2.Converter<okhttp3.ResponseBody, T> nextResponseBodyConverter(retrofit2.Converter.Factory r5, java.lang.reflect.Type r6, java.lang.annotation.Annotation[] r7) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "type == null"
            retrofit2.Utils.checkNotNull(r6, r0)
            java.lang.String r0 = "annotations == null"
            retrofit2.Utils.checkNotNull(r7, r0)
            java.util.List<retrofit2.Converter$Factory> r0 = r4.converterFactories
            int r0 = r0.indexOf(r5)
            int r0 = r0 + 1
            java.util.List<retrofit2.Converter$Factory> r1 = r4.converterFactories
            int r1 = r1.size()
            r2 = r0
        L1e:
            if (r2 >= r1) goto L32
            java.util.List<retrofit2.Converter$Factory> r3 = r4.converterFactories
            java.lang.Object r3 = r3.get(r2)
            retrofit2.Converter$Factory r3 = (retrofit2.Converter.Factory) r3
            retrofit2.Converter r3 = r3.responseBodyConverter(r6, r7, r4)
            if (r3 == 0) goto L2f
            return r3
        L2f:
            int r2 = r2 + 1
            goto L1e
        L32:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not locate ResponseBody converter for "
            r7.<init>(r1)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r7 = ".\n"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = "\n   * "
            if (r5 == 0) goto L6e
            java.lang.String r5 = "  Skipped:"
            r6.append(r5)
            r5 = 0
        L4d:
            if (r5 >= r0) goto L69
            java.lang.StringBuilder r1 = r6.append(r7)
            java.util.List<retrofit2.Converter$Factory> r2 = r4.converterFactories
            java.lang.Object r2 = r2.get(r5)
            retrofit2.Converter$Factory r2 = (retrofit2.Converter.Factory) r2
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            int r5 = r5 + 1
            goto L4d
        L69:
            r5 = 10
            r6.append(r5)
        L6e:
            java.lang.String r5 = "  Tried:"
            r6.append(r5)
            java.util.List<retrofit2.Converter$Factory> r5 = r4.converterFactories
            int r5 = r5.size()
        L79:
            if (r0 >= r5) goto L95
            java.lang.StringBuilder r1 = r6.append(r7)
            java.util.List<retrofit2.Converter$Factory> r2 = r4.converterFactories
            java.lang.Object r2 = r2.get(r0)
            retrofit2.Converter$Factory r2 = (retrofit2.Converter.Factory) r2
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r1.append(r2)
            int r0 = r0 + 1
            goto L79
        L95:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.nextResponseBodyConverter(retrofit2.Converter$Factory, java.lang.reflect.Type, java.lang.annotation.Annotation[]):retrofit2.Converter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public <T> retrofit2.Converter<T, java.lang.String> stringConverter(java.lang.reflect.Type r4, java.lang.annotation.Annotation[] r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "type == null"
            retrofit2.Utils.checkNotNull(r4, r0)
            java.lang.String r0 = "annotations == null"
            retrofit2.Utils.checkNotNull(r5, r0)
            java.util.List<retrofit2.Converter$Factory> r0 = r3.converterFactories
            int r0 = r0.size()
            r1 = 0
        L16:
            if (r1 >= r0) goto L2a
            java.util.List<retrofit2.Converter$Factory> r2 = r3.converterFactories
            java.lang.Object r2 = r2.get(r1)
            retrofit2.Converter$Factory r2 = (retrofit2.Converter.Factory) r2
            retrofit2.Converter r2 = r2.stringConverter(r4, r5, r3)
            if (r2 == 0) goto L27
            return r2
        L27:
            int r1 = r1 + 1
            goto L16
        L2a:
            retrofit2.BuiltInConverters$ToStringConverter r4 = retrofit2.BuiltInConverters.ToStringConverter.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.stringConverter(java.lang.reflect.Type, java.lang.annotation.Annotation[]):retrofit2.Converter");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.concurrent.Executor callbackExecutor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.Executor r0 = r1.callbackExecutor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.callbackExecutor():java.util.concurrent.Executor");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public retrofit2.Retrofit.Builder newBuilder() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.Retrofit$Builder r0 = new retrofit2.Retrofit$Builder
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.newBuilder():retrofit2.Retrofit$Builder");
    }

    public static final class Builder {
        private final List<CallAdapter.Factory> adapterFactories;
        private HttpUrl baseUrl;
        private Call.Factory callFactory;
        private Executor callbackExecutor;
        private final List<Converter.Factory> converterFactories;
        private final Platform platform;
        private boolean validateEagerly;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Builder(retrofit2.Platform r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.converterFactories = r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r2.adapterFactories = r1
                r2.platform = r3
                retrofit2.BuiltInConverters r3 = new retrofit2.BuiltInConverters
                r3.<init>()
                r0.add(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.<init>(retrofit2.Platform):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Builder() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                retrofit2.Platform r0 = retrofit2.Platform.get()
                r1.<init>(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Builder(retrofit2.Retrofit r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r3.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.converterFactories = r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r3.adapterFactories = r1
                retrofit2.Platform r2 = retrofit2.Platform.get()
                r3.platform = r2
                okhttp3.Call$Factory r2 = r4.callFactory
                r3.callFactory = r2
                okhttp3.HttpUrl r2 = r4.baseUrl
                r3.baseUrl = r2
                java.util.List<retrofit2.Converter$Factory> r2 = r4.converterFactories
                r0.addAll(r2)
                java.util.List<retrofit2.CallAdapter$Factory> r0 = r4.adapterFactories
                r1.addAll(r0)
                int r0 = r1.size()
                int r0 = r0 + (-1)
                r1.remove(r0)
                java.util.concurrent.Executor r0 = r4.callbackExecutor
                r3.callbackExecutor = r0
                boolean r4 = r4.validateEagerly
                r3.validateEagerly = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.<init>(retrofit2.Retrofit):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.Retrofit.Builder client(okhttp3.OkHttpClient r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "client == null"
                java.lang.Object r2 = retrofit2.Utils.checkNotNull(r2, r0)
                okhttp3.Call$Factory r2 = (okhttp3.Call.Factory) r2
                retrofit2.Retrofit$Builder r2 = r1.callFactory(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.client(okhttp3.OkHttpClient):retrofit2.Retrofit$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.Retrofit.Builder callFactory(okhttp3.Call.Factory r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "factory == null"
                java.lang.Object r2 = retrofit2.Utils.checkNotNull(r2, r0)
                okhttp3.Call$Factory r2 = (okhttp3.Call.Factory) r2
                r1.callFactory = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.callFactory(okhttp3.Call$Factory):retrofit2.Retrofit$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.Retrofit.Builder baseUrl(java.lang.String r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "baseUrl == null"
                retrofit2.Utils.checkNotNull(r4, r0)
                okhttp3.HttpUrl r0 = okhttp3.HttpUrl.parse(r4)
                if (r0 == 0) goto L15
                retrofit2.Retrofit$Builder r4 = r3.baseUrl(r0)
                return r4
            L15:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Illegal URL: "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.baseUrl(java.lang.String):retrofit2.Retrofit$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.Retrofit.Builder baseUrl(okhttp3.HttpUrl r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "baseUrl == null"
                retrofit2.Utils.checkNotNull(r4, r0)
                java.util.List r0 = r4.pathSegments()
                int r1 = r0.size()
                int r1 = r1 + (-1)
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r1 = ""
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L23
                r3.baseUrl = r4
                return r3
            L23:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "baseUrl must end in /: "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.baseUrl(okhttp3.HttpUrl):retrofit2.Retrofit$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.Retrofit.Builder addConverterFactory(retrofit2.Converter.Factory r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<retrofit2.Converter$Factory> r0 = r2.converterFactories
                java.lang.String r1 = "factory == null"
                java.lang.Object r3 = retrofit2.Utils.checkNotNull(r3, r1)
                r0.add(r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.addConverterFactory(retrofit2.Converter$Factory):retrofit2.Retrofit$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.Retrofit.Builder addCallAdapterFactory(retrofit2.CallAdapter.Factory r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.List<retrofit2.CallAdapter$Factory> r0 = r2.adapterFactories
                java.lang.String r1 = "factory == null"
                java.lang.Object r3 = retrofit2.Utils.checkNotNull(r3, r1)
                r0.add(r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.addCallAdapterFactory(retrofit2.CallAdapter$Factory):retrofit2.Retrofit$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.Retrofit.Builder callbackExecutor(java.util.concurrent.Executor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "executor == null"
                java.lang.Object r2 = retrofit2.Utils.checkNotNull(r2, r0)
                java.util.concurrent.Executor r2 = (java.util.concurrent.Executor) r2
                r1.callbackExecutor = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.callbackExecutor(java.util.concurrent.Executor):retrofit2.Retrofit$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.Retrofit.Builder validateEagerly(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.validateEagerly = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.validateEagerly(boolean):retrofit2.Retrofit$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.Retrofit build() {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.HttpUrl r0 = r8.baseUrl
                if (r0 == 0) goto L40
                okhttp3.Call$Factory r0 = r8.callFactory
                if (r0 != 0) goto L12
                okhttp3.OkHttpClient r0 = new okhttp3.OkHttpClient
                r0.<init>()
            L12:
                r2 = r0
                java.util.concurrent.Executor r0 = r8.callbackExecutor
                if (r0 != 0) goto L1d
                retrofit2.Platform r0 = r8.platform
                java.util.concurrent.Executor r0 = r0.defaultCallbackExecutor()
            L1d:
                r6 = r0
                java.util.ArrayList r5 = new java.util.ArrayList
                java.util.List<retrofit2.CallAdapter$Factory> r0 = r8.adapterFactories
                r5.<init>(r0)
                retrofit2.Platform r0 = r8.platform
                retrofit2.CallAdapter$Factory r0 = r0.defaultCallAdapterFactory(r6)
                r5.add(r0)
                java.util.ArrayList r4 = new java.util.ArrayList
                java.util.List<retrofit2.Converter$Factory> r0 = r8.converterFactories
                r4.<init>(r0)
                retrofit2.Retrofit r0 = new retrofit2.Retrofit
                okhttp3.HttpUrl r3 = r8.baseUrl
                boolean r7 = r8.validateEagerly
                r1 = r0
                r1.<init>(r2, r3, r4, r5, r6, r7)
                return r0
            L40:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Base URL required."
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.Retrofit.Builder.build():retrofit2.Retrofit");
        }
    }
}
