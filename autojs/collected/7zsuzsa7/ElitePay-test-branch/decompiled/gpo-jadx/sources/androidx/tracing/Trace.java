package androidx.tracing;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class Trace {
    static final String TAG = "Trace";
    private static Method sAsyncTraceBeginMethod;
    private static Method sAsyncTraceEndMethod;
    private static Method sIsTagEnabledMethod;
    private static Method sTraceCounterMethod;
    private static long sTraceTagApp;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean isEnabled() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r0 = androidx.tracing.Trace.sIsTagEnabledMethod     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto Le
            boolean r0 = android.os.Trace.isEnabled()     // Catch: java.lang.Throwable -> Le
            return r0
        Le:
            boolean r0 = isEnabledFallback()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.isEnabled():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void beginSection(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.tracing.TraceApi18Impl.beginSection(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.beginSection(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void endSection() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.tracing.TraceApi18Impl.endSection()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.endSection():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void beginAsyncSection(java.lang.String r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r0 = androidx.tracing.Trace.sAsyncTraceBeginMethod     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto Ld
            androidx.tracing.TraceApi29Impl.beginAsyncSection(r1, r2)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            beginAsyncSectionFallback(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.beginAsyncSection(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void endAsyncSection(java.lang.String r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r0 = androidx.tracing.Trace.sAsyncTraceEndMethod     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto Ld
            androidx.tracing.TraceApi29Impl.endAsyncSection(r1, r2)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            endAsyncSectionFallback(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.endAsyncSection(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static void setCounter(java.lang.String r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.reflect.Method r0 = androidx.tracing.Trace.sTraceCounterMethod     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto Ld
            androidx.tracing.TraceApi29Impl.setCounter(r1, r2)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            setCounterFallback(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.setCounter(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean isEnabledFallback() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "isTagEnabled"
            r1 = 0
            java.lang.reflect.Method r2 = androidx.tracing.Trace.sIsTagEnabledMethod     // Catch: java.lang.Exception -> L41
            r3 = 0
            if (r2 != 0) goto L2a
            java.lang.Class<android.os.Trace> r2 = android.os.Trace.class
            java.lang.String r4 = "TRACE_TAG_APP"
            java.lang.reflect.Field r2 = r2.getField(r4)     // Catch: java.lang.Exception -> L41
            long r4 = r2.getLong(r3)     // Catch: java.lang.Exception -> L41
            androidx.tracing.Trace.sTraceTagApp = r4     // Catch: java.lang.Exception -> L41
            java.lang.Class<android.os.Trace> r2 = android.os.Trace.class
            r4 = 1
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L41
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch: java.lang.Exception -> L41
            r4[r1] = r5     // Catch: java.lang.Exception -> L41
            java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.getMethod(r2, r0, r4)     // Catch: java.lang.Exception -> L41
            androidx.tracing.Trace.sIsTagEnabledMethod = r2     // Catch: java.lang.Exception -> L41
        L2a:
            java.lang.reflect.Method r2 = androidx.tracing.Trace.sIsTagEnabledMethod     // Catch: java.lang.Exception -> L41
            long r4 = androidx.tracing.Trace.sTraceTagApp     // Catch: java.lang.Exception -> L41
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Exception -> L41
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L41
            java.lang.Object r2 = r2.invoke(r3, r4)     // Catch: java.lang.Exception -> L41
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> L41
            boolean r0 = r2.booleanValue()     // Catch: java.lang.Exception -> L41
            return r0
        L41:
            r2 = move-exception
            handleException(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.isEnabledFallback():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void beginAsyncSectionFallback(java.lang.String r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "asyncTraceBegin"
            java.lang.reflect.Method r1 = androidx.tracing.Trace.sAsyncTraceBeginMethod     // Catch: java.lang.Exception -> L3a
            if (r1 != 0) goto L25
            java.lang.Class<android.os.Trace> r1 = android.os.Trace.class
            r2 = 3
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L3a
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch: java.lang.Exception -> L3a
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Exception -> L3a
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r4 = 1
            r2[r4] = r3     // Catch: java.lang.Exception -> L3a
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L3a
            r4 = 2
            r2[r4] = r3     // Catch: java.lang.Exception -> L3a
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r1, r0, r2)     // Catch: java.lang.Exception -> L3a
            androidx.tracing.Trace.sAsyncTraceBeginMethod = r1     // Catch: java.lang.Exception -> L3a
        L25:
            java.lang.reflect.Method r1 = androidx.tracing.Trace.sAsyncTraceBeginMethod     // Catch: java.lang.Exception -> L3a
            long r2 = androidx.tracing.Trace.sTraceTagApp     // Catch: java.lang.Exception -> L3a
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L3a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> L3a
            java.lang.Object[] r5 = new java.lang.Object[]{r2, r5, r6}     // Catch: java.lang.Exception -> L3a
            r6 = 0
            r1.invoke(r6, r5)     // Catch: java.lang.Exception -> L3a
            goto L3e
        L3a:
            r5 = move-exception
            handleException(r0, r5)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.beginAsyncSectionFallback(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void endAsyncSectionFallback(java.lang.String r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "asyncTraceEnd"
            java.lang.reflect.Method r1 = androidx.tracing.Trace.sAsyncTraceEndMethod     // Catch: java.lang.Exception -> L3a
            if (r1 != 0) goto L25
            java.lang.Class<android.os.Trace> r1 = android.os.Trace.class
            r2 = 3
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L3a
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch: java.lang.Exception -> L3a
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Exception -> L3a
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r4 = 1
            r2[r4] = r3     // Catch: java.lang.Exception -> L3a
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L3a
            r4 = 2
            r2[r4] = r3     // Catch: java.lang.Exception -> L3a
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r1, r0, r2)     // Catch: java.lang.Exception -> L3a
            androidx.tracing.Trace.sAsyncTraceEndMethod = r1     // Catch: java.lang.Exception -> L3a
        L25:
            java.lang.reflect.Method r1 = androidx.tracing.Trace.sAsyncTraceEndMethod     // Catch: java.lang.Exception -> L3a
            long r2 = androidx.tracing.Trace.sTraceTagApp     // Catch: java.lang.Exception -> L3a
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L3a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> L3a
            java.lang.Object[] r5 = new java.lang.Object[]{r2, r5, r6}     // Catch: java.lang.Exception -> L3a
            r6 = 0
            r1.invoke(r6, r5)     // Catch: java.lang.Exception -> L3a
            goto L3e
        L3a:
            r5 = move-exception
            handleException(r0, r5)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.endAsyncSectionFallback(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void setCounterFallback(java.lang.String r5, int r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "traceCounter"
            java.lang.reflect.Method r1 = androidx.tracing.Trace.sTraceCounterMethod     // Catch: java.lang.Exception -> L3a
            if (r1 != 0) goto L25
            java.lang.Class<android.os.Trace> r1 = android.os.Trace.class
            r2 = 3
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L3a
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch: java.lang.Exception -> L3a
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Exception -> L3a
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r4 = 1
            r2[r4] = r3     // Catch: java.lang.Exception -> L3a
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L3a
            r4 = 2
            r2[r4] = r3     // Catch: java.lang.Exception -> L3a
            java.lang.reflect.Method r1 = ucu082.y1W6L6.hAAsG3.getMethod(r1, r0, r2)     // Catch: java.lang.Exception -> L3a
            androidx.tracing.Trace.sTraceCounterMethod = r1     // Catch: java.lang.Exception -> L3a
        L25:
            java.lang.reflect.Method r1 = androidx.tracing.Trace.sTraceCounterMethod     // Catch: java.lang.Exception -> L3a
            long r2 = androidx.tracing.Trace.sTraceTagApp     // Catch: java.lang.Exception -> L3a
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L3a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> L3a
            java.lang.Object[] r5 = new java.lang.Object[]{r2, r5, r6}     // Catch: java.lang.Exception -> L3a
            r6 = 0
            r1.invoke(r6, r5)     // Catch: java.lang.Exception -> L3a
            goto L3e
        L3a:
            r5 = move-exception
            handleException(r0, r5)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.setCounterFallback(java.lang.String, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static void handleException(java.lang.String r2, java.lang.Exception r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3 instanceof java.lang.reflect.InvocationTargetException
            if (r0 == 0) goto L1a
            java.lang.Throwable r2 = r3.getCause()
            boolean r3 = r2 instanceof java.lang.RuntimeException
            if (r3 == 0) goto L14
            java.lang.RuntimeException r2 = (java.lang.RuntimeException) r2
            throw r2
        L14:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            r3.<init>(r2)
            throw r3
        L1a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to call "
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r0 = " via reflection"
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "Trace"
            android.util.Log.v(r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.handleException(java.lang.String, java.lang.Exception):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private Trace() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.tracing.Trace.<init>():void");
    }
}
