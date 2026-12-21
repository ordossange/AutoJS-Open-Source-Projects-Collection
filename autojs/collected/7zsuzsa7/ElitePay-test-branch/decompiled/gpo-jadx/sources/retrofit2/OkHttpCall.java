package retrofit2;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes2.dex */
final class OkHttpCall<T> implements Call<T> {
    private final Object[] args;
    private volatile boolean canceled;
    private Throwable creationFailure;
    private boolean executed;
    private okhttp3.Call rawCall;
    private final ServiceMethod<T, ?> serviceMethod;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.OkHttpCall r0 = r1.mo1700clone()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.clone():java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Call
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ retrofit2.Call mo1700clone() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.OkHttpCall r0 = r1.mo1700clone()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.mo1700clone():retrofit2.Call");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    OkHttpCall(retrofit2.ServiceMethod<T, ?> r2, java.lang.Object[] r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.serviceMethod = r2
            r1.args = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.<init>(retrofit2.ServiceMethod, java.lang.Object[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Call
    /* JADX INFO: renamed from: clone */
    public retrofit2.OkHttpCall<T> mo1700clone() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.OkHttpCall r0 = new retrofit2.OkHttpCall
            retrofit2.ServiceMethod<T, ?> r1 = r3.serviceMethod
            java.lang.Object[] r2 = r3.args
            r0.<init>(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.mo1700clone():retrofit2.OkHttpCall");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Call
    public synchronized okhttp3.Request request() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r3)
            okhttp3.Call r0 = r3.rawCall     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L10
            okhttp3.Request r0 = r0.request()     // Catch: java.lang.Throwable -> L40
            monitor-exit(r3)
            return r0
        L10:
            java.lang.Throwable r0 = r3.creationFailure     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L25
            boolean r1 = r0 instanceof java.io.IOException     // Catch: java.lang.Throwable -> L40
            if (r1 == 0) goto L22
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = "Unable to create request."
            java.lang.Throwable r2 = r3.creationFailure     // Catch: java.lang.Throwable -> L40
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L40
            throw r0     // Catch: java.lang.Throwable -> L40
        L22:
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0     // Catch: java.lang.Throwable -> L40
            throw r0     // Catch: java.lang.Throwable -> L40
        L25:
            okhttp3.Call r0 = r3.createRawCall()     // Catch: java.io.IOException -> L31 java.lang.RuntimeException -> L3c java.lang.Throwable -> L40
            r3.rawCall = r0     // Catch: java.io.IOException -> L31 java.lang.RuntimeException -> L3c java.lang.Throwable -> L40
            okhttp3.Request r0 = r0.request()     // Catch: java.io.IOException -> L31 java.lang.RuntimeException -> L3c java.lang.Throwable -> L40
            monitor-exit(r3)
            return r0
        L31:
            r0 = move-exception
            r3.creationFailure = r0     // Catch: java.lang.Throwable -> L40
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = "Unable to create request."
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L40
            throw r1     // Catch: java.lang.Throwable -> L40
        L3c:
            r0 = move-exception
            r3.creationFailure = r0     // Catch: java.lang.Throwable -> L40
            throw r0     // Catch: java.lang.Throwable -> L40
        L40:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.request():okhttp3.Request");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Call
    public void enqueue(retrofit2.Callback<T> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L44
            monitor-enter(r3)
            boolean r0 = r3.executed     // Catch: java.lang.Throwable -> L41
            if (r0 != 0) goto L39
            r0 = 1
            r3.executed = r0     // Catch: java.lang.Throwable -> L41
            okhttp3.Call r0 = r3.rawCall     // Catch: java.lang.Throwable -> L41
            java.lang.Throwable r1 = r3.creationFailure     // Catch: java.lang.Throwable -> L41
            if (r0 != 0) goto L22
            if (r1 != 0) goto L22
            okhttp3.Call r2 = r3.createRawCall()     // Catch: java.lang.Throwable -> L1f
            r3.rawCall = r2     // Catch: java.lang.Throwable -> L1f
            r0 = r2
            goto L22
        L1f:
            r1 = move-exception
            r3.creationFailure = r1     // Catch: java.lang.Throwable -> L41
        L22:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L29
            r4.onFailure(r3, r1)
            return
        L29:
            boolean r1 = r3.canceled
            if (r1 == 0) goto L30
            r0.cancel()
        L30:
            retrofit2.OkHttpCall$1 r1 = new retrofit2.OkHttpCall$1
            r1.<init>(r3, r4)
            r0.enqueue(r1)
            return
        L39:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = "Already executed."
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L41
            throw r4     // Catch: java.lang.Throwable -> L41
        L41:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L41
            throw r4
        L44:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "callback == null"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.enqueue(retrofit2.Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Call
    public synchronized boolean isExecuted() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r1)
            boolean r0 = r1.executed     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return r0
        La:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.isExecuted():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Call
    public retrofit2.Response<T> execute() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            monitor-enter(r2)
            boolean r0 = r2.executed     // Catch: java.lang.Throwable -> L45
            if (r0 != 0) goto L3d
            r0 = 1
            r2.executed = r0     // Catch: java.lang.Throwable -> L45
            java.lang.Throwable r0 = r2.creationFailure     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L1b
            boolean r1 = r0 instanceof java.io.IOException     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L18
            java.io.IOException r0 = (java.io.IOException) r0     // Catch: java.lang.Throwable -> L45
            throw r0     // Catch: java.lang.Throwable -> L45
        L18:
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0     // Catch: java.lang.Throwable -> L45
            throw r0     // Catch: java.lang.Throwable -> L45
        L1b:
            okhttp3.Call r0 = r2.rawCall     // Catch: java.lang.Throwable -> L45
            if (r0 != 0) goto L2c
            okhttp3.Call r0 = r2.createRawCall()     // Catch: java.lang.RuntimeException -> L26 java.io.IOException -> L28 java.lang.Throwable -> L45
            r2.rawCall = r0     // Catch: java.lang.RuntimeException -> L26 java.io.IOException -> L28 java.lang.Throwable -> L45
            goto L2c
        L26:
            r0 = move-exception
            goto L29
        L28:
            r0 = move-exception
        L29:
            r2.creationFailure = r0     // Catch: java.lang.Throwable -> L45
            throw r0     // Catch: java.lang.Throwable -> L45
        L2c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            boolean r1 = r2.canceled
            if (r1 == 0) goto L34
            r0.cancel()
        L34:
            okhttp3.Response r0 = r0.execute()
            retrofit2.Response r0 = r2.parseResponse(r0)
            return r0
        L3d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L45
            java.lang.String r1 = "Already executed."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L45
            throw r0     // Catch: java.lang.Throwable -> L45
        L45:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.execute():retrofit2.Response");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private okhttp3.Call createRawCall() throws java.io.IOException {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.ServiceMethod<T, ?> r0 = r2.serviceMethod
            java.lang.Object[] r1 = r2.args
            okhttp3.Request r0 = r0.toRequest(r1)
            retrofit2.ServiceMethod<T, ?> r1 = r2.serviceMethod
            okhttp3.Call$Factory r1 = r1.callFactory
            okhttp3.Call r0 = r1.newCall(r0)
            if (r0 == 0) goto L18
            return r0
        L18:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Call.Factory returned null."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.createRawCall():okhttp3.Call");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    retrofit2.Response<T> parseResponse(okhttp3.Response r6) throws java.io.IOException {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            okhttp3.ResponseBody r0 = r6.body()
            okhttp3.Response$Builder r6 = r6.newBuilder()
            retrofit2.OkHttpCall$NoContentResponseBody r1 = new retrofit2.OkHttpCall$NoContentResponseBody
            okhttp3.MediaType r2 = r0.contentType()
            long r3 = r0.contentLength()
            r1.<init>(r2, r3)
            okhttp3.Response$Builder r6 = r6.body(r1)
            okhttp3.Response r6 = r6.build()
            int r1 = r6.code()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 < r2) goto L56
            r2 = 300(0x12c, float:4.2E-43)
            if (r1 < r2) goto L2f
            goto L56
        L2f:
            r2 = 204(0xcc, float:2.86E-43)
            if (r1 == r2) goto L4d
            r2 = 205(0xcd, float:2.87E-43)
            if (r1 != r2) goto L38
            goto L4d
        L38:
            retrofit2.OkHttpCall$ExceptionCatchingRequestBody r1 = new retrofit2.OkHttpCall$ExceptionCatchingRequestBody
            r1.<init>(r0)
            retrofit2.ServiceMethod<T, ?> r0 = r5.serviceMethod     // Catch: java.lang.RuntimeException -> L48
            java.lang.Object r0 = r0.toResponse(r1)     // Catch: java.lang.RuntimeException -> L48
            retrofit2.Response r6 = retrofit2.Response.success(r0, r6)     // Catch: java.lang.RuntimeException -> L48
            return r6
        L48:
            r6 = move-exception
            r1.throwIfCaught()
            throw r6
        L4d:
            r0.close()
            r0 = 0
            retrofit2.Response r6 = retrofit2.Response.success(r0, r6)
            return r6
        L56:
            okhttp3.ResponseBody r1 = retrofit2.Utils.buffer(r0)     // Catch: java.lang.Throwable -> L62
            retrofit2.Response r6 = retrofit2.Response.error(r1, r6)     // Catch: java.lang.Throwable -> L62
            r0.close()
            return r6
        L62:
            r6 = move-exception
            r0.close()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.parseResponse(okhttp3.Response):retrofit2.Response");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Call
    public void cancel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r1.canceled = r0
            monitor-enter(r1)
            okhttp3.Call r0 = r1.rawCall     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L11
            r0.cancel()
        L11:
            return
        L12:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.cancel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // retrofit2.Call
    public boolean isCanceled() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.canceled
            r1 = 1
            if (r0 == 0) goto Lb
            return r1
        Lb:
            monitor-enter(r2)
            okhttp3.Call r0 = r2.rawCall     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L17
            boolean r0 = r0.isCanceled()     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L17
            goto L18
        L17:
            r1 = 0
        L18:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            return r1
        L1a:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.isCanceled():boolean");
    }

    static final class NoContentResponseBody extends ResponseBody {
        private final long contentLength;
        private final MediaType contentType;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        NoContentResponseBody(okhttp3.MediaType r2, long r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.contentType = r2
                r1.contentLength = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.NoContentResponseBody.<init>(okhttp3.MediaType, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.ResponseBody
        public okhttp3.MediaType contentType() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.MediaType r0 = r1.contentType
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.NoContentResponseBody.contentType():okhttp3.MediaType");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.ResponseBody
        public long contentLength() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r2.contentLength
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.NoContentResponseBody.contentLength():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.ResponseBody
        public okio.BufferedSource source() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Cannot read raw response body of a converted body."
                r0.<init>(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.NoContentResponseBody.source():okio.BufferedSource");
        }
    }

    static final class ExceptionCatchingRequestBody extends ResponseBody {
        private final ResponseBody delegate;
        IOException thrownException;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ExceptionCatchingRequestBody(okhttp3.ResponseBody r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.delegate = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.ExceptionCatchingRequestBody.<init>(okhttp3.ResponseBody):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.ResponseBody
        public okhttp3.MediaType contentType() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.ResponseBody r0 = r1.delegate
                okhttp3.MediaType r0 = r0.contentType()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.ExceptionCatchingRequestBody.contentType():okhttp3.MediaType");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.ResponseBody
        public long contentLength() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.ResponseBody r0 = r2.delegate
                long r0 = r0.contentLength()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.ExceptionCatchingRequestBody.contentLength():long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.ResponseBody
        public okio.BufferedSource source() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                retrofit2.OkHttpCall$ExceptionCatchingRequestBody$1 r0 = new retrofit2.OkHttpCall$ExceptionCatchingRequestBody$1
                okhttp3.ResponseBody r1 = r2.delegate
                okio.BufferedSource r1 = r1.source()
                r0.<init>(r2, r1)
                okio.BufferedSource r0 = okio.Okio.buffer(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.ExceptionCatchingRequestBody.source():okio.BufferedSource");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.ResponseBody r0 = r1.delegate
                r0.close()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.ExceptionCatchingRequestBody.close():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void throwIfCaught() throws java.io.IOException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.io.IOException r0 = r1.thrownException
                if (r0 != 0) goto La
                return
            La:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.OkHttpCall.ExceptionCatchingRequestBody.throwIfCaught():void");
        }
    }
}
