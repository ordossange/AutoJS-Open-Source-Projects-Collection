package androidx.core.os;

/* JADX INFO: loaded from: classes.dex */
public final class HandlerCompat {
    private static final String TAG = "HandlerCompat";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.os.Handler createAsync(android.os.Looper r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L10
            android.os.Handler r5 = androidx.core.os.HandlerCompat.Api28Impl.createAsync(r5)
            return r5
        L10:
            java.lang.Class<android.os.Handler> r0 = android.os.Handler.class
            r1 = 3
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            java.lang.Class<android.os.Looper> r2 = android.os.Looper.class
            r3 = 0
            r1[r3] = r2     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            java.lang.Class<android.os.Handler$Callback> r2 = android.os.Handler.Callback.class
            r3 = 1
            r1[r3] = r2     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            java.lang.Class r2 = java.lang.Boolean.TYPE     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            r4 = 2
            r1[r4] = r2     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            r2 = 0
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r2, r1}     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            android.os.Handler r0 = (android.os.Handler) r0     // Catch: java.lang.reflect.InvocationTargetException -> L38 java.lang.NoSuchMethodException -> L51 java.lang.InstantiationException -> L53 java.lang.IllegalAccessException -> L55
            return r0
        L38:
            r5 = move-exception
            java.lang.Throwable r5 = r5.getCause()
            boolean r0 = r5 instanceof java.lang.RuntimeException
            if (r0 != 0) goto L4e
            boolean r0 = r5 instanceof java.lang.Error
            if (r0 == 0) goto L48
            java.lang.Error r5 = (java.lang.Error) r5
            throw r5
        L48:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r5)
            throw r0
        L4e:
            java.lang.RuntimeException r5 = (java.lang.RuntimeException) r5
            throw r5
        L51:
            r0 = move-exception
            goto L56
        L53:
            r0 = move-exception
            goto L56
        L55:
            r0 = move-exception
        L56:
            java.lang.String r1 = "HandlerCompat"
            java.lang.String r2 = "Unable to invoke Handler(Looper, Callback, boolean) constructor"
            android.util.Log.w(r1, r2, r0)
            android.os.Handler r0 = new android.os.Handler
            r0.<init>(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.createAsync(android.os.Looper):android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static android.os.Handler createAsync(android.os.Looper r5, android.os.Handler.Callback r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L10
            android.os.Handler r5 = androidx.core.os.HandlerCompat.Api28Impl.createAsync(r5, r6)
            return r5
        L10:
            java.lang.Class<android.os.Handler> r0 = android.os.Handler.class
            r1 = 3
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            java.lang.Class<android.os.Looper> r2 = android.os.Looper.class
            r3 = 0
            r1[r3] = r2     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            java.lang.Class<android.os.Handler$Callback> r2 = android.os.Handler.Callback.class
            r3 = 1
            r1[r3] = r2     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            java.lang.Class r2 = java.lang.Boolean.TYPE     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            r4 = 2
            r1[r4] = r2     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r6, r1}     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            android.os.Handler r0 = (android.os.Handler) r0     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L50 java.lang.InstantiationException -> L52 java.lang.IllegalAccessException -> L54
            return r0
        L37:
            r5 = move-exception
            java.lang.Throwable r5 = r5.getCause()
            boolean r6 = r5 instanceof java.lang.RuntimeException
            if (r6 != 0) goto L4d
            boolean r6 = r5 instanceof java.lang.Error
            if (r6 == 0) goto L47
            java.lang.Error r5 = (java.lang.Error) r5
            throw r5
        L47:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            r6.<init>(r5)
            throw r6
        L4d:
            java.lang.RuntimeException r5 = (java.lang.RuntimeException) r5
            throw r5
        L50:
            r0 = move-exception
            goto L55
        L52:
            r0 = move-exception
            goto L55
        L54:
            r0 = move-exception
        L55:
            java.lang.String r1 = "HandlerCompat"
            java.lang.String r2 = "Unable to invoke Handler(Looper, Callback, boolean) constructor"
            android.util.Log.w(r1, r2, r0)
            android.os.Handler r0 = new android.os.Handler
            r0.<init>(r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.createAsync(android.os.Looper, android.os.Handler$Callback):android.os.Handler");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean postDelayed(android.os.Handler r2, java.lang.Runnable r3, java.lang.Object r4, long r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L10
            boolean r2 = androidx.core.os.HandlerCompat.Api28Impl.postDelayed(r2, r3, r4, r5)
            return r2
        L10:
            android.os.Message r3 = android.os.Message.obtain(r2, r3)
            r3.obj = r4
            boolean r2 = r2.sendMessageDelayed(r3, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.postDelayed(android.os.Handler, java.lang.Runnable, java.lang.Object, long):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean hasCallbacks(android.os.Handler r5, java.lang.Runnable r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L10
            boolean r5 = androidx.core.os.HandlerCompat.Api29Impl.hasCallbacks(r5, r6)
            return r5
        L10:
            java.lang.Class<android.os.Handler> r0 = android.os.Handler.class
            java.lang.String r1 = "hasCallbacks"
            r2 = 1
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.NullPointerException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.IllegalAccessException -> L33 java.lang.reflect.InvocationTargetException -> L3c
            java.lang.Class<java.lang.Runnable> r3 = java.lang.Runnable.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.NullPointerException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.IllegalAccessException -> L33 java.lang.reflect.InvocationTargetException -> L3c
            java.lang.reflect.Method r0 = ucu082.y1W6L6.hAAsG3.getMethod(r0, r1, r2)     // Catch: java.lang.NullPointerException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.IllegalAccessException -> L33 java.lang.reflect.InvocationTargetException -> L3c
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.NullPointerException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.IllegalAccessException -> L33 java.lang.reflect.InvocationTargetException -> L3c
            java.lang.Object r5 = r0.invoke(r5, r6)     // Catch: java.lang.NullPointerException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.IllegalAccessException -> L33 java.lang.reflect.InvocationTargetException -> L3c
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.NullPointerException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.IllegalAccessException -> L33 java.lang.reflect.InvocationTargetException -> L3c
            boolean r5 = r5.booleanValue()     // Catch: java.lang.NullPointerException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.IllegalAccessException -> L33 java.lang.reflect.InvocationTargetException -> L3c
            return r5
        L2f:
            r5 = move-exception
            goto L34
        L31:
            r5 = move-exception
            goto L34
        L33:
            r5 = move-exception
        L34:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Failed to call Handler.hasCallbacks(), but there is no safe failure mode for this method. Raising exception."
            r6.<init>(r0, r5)
            throw r6
        L3c:
            r5 = move-exception
            java.lang.Throwable r5 = r5.getCause()
            boolean r6 = r5 instanceof java.lang.RuntimeException
            if (r6 != 0) goto L52
            boolean r6 = r5 instanceof java.lang.Error
            if (r6 == 0) goto L4c
            java.lang.Error r5 = (java.lang.Error) r5
            throw r5
        L4c:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            r6.<init>(r5)
            throw r6
        L52:
            java.lang.RuntimeException r5 = (java.lang.RuntimeException) r5
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.hasCallbacks(android.os.Handler, java.lang.Runnable):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private HandlerCompat() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.<init>():void");
    }

    private static class Api29Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api29Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.Api29Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static boolean hasCallbacks(android.os.Handler r1, java.lang.Runnable r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.hasCallbacks(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.Api29Impl.hasCallbacks(android.os.Handler, java.lang.Runnable):boolean");
        }
    }

    private static class Api28Impl {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private Api28Impl() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.Api28Impl.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static android.os.Handler createAsync(android.os.Looper r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.os.Handler r1 = android.os.Handler.createAsync(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.Api28Impl.createAsync(android.os.Looper):android.os.Handler");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static android.os.Handler createAsync(android.os.Looper r1, android.os.Handler.Callback r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.os.Handler r1 = android.os.Handler.createAsync(r1, r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.Api28Impl.createAsync(android.os.Looper, android.os.Handler$Callback):android.os.Handler");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static boolean postDelayed(android.os.Handler r1, java.lang.Runnable r2, java.lang.Object r3, long r4) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r1 = r1.postDelayed(r2, r3, r4)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.HandlerCompat.Api28Impl.postDelayed(android.os.Handler, java.lang.Runnable, java.lang.Object, long):boolean");
        }
    }
}
