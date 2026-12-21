package androidx.core.app;

/* JADX INFO: loaded from: classes.dex */
public class AppComponentFactory extends android.app.AppComponentFactory {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public AppComponentFactory() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.AppComponentFactory
    public final android.app.Activity instantiateActivity(java.lang.ClassLoader r2, java.lang.String r3, android.content.Intent r4) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Activity r2 = r1.instantiateActivityCompat(r2, r3, r4)
            java.lang.Object r2 = androidx.core.app.CoreComponentFactory.checkCompatWrapper(r2)
            android.app.Activity r2 = (android.app.Activity) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateActivity(java.lang.ClassLoader, java.lang.String, android.content.Intent):android.app.Activity");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.AppComponentFactory
    public final android.app.Application instantiateApplication(java.lang.ClassLoader r2, java.lang.String r3) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Application r2 = r1.instantiateApplicationCompat(r2, r3)
            java.lang.Object r2 = androidx.core.app.CoreComponentFactory.checkCompatWrapper(r2)
            android.app.Application r2 = (android.app.Application) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateApplication(java.lang.ClassLoader, java.lang.String):android.app.Application");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.AppComponentFactory
    public final android.content.BroadcastReceiver instantiateReceiver(java.lang.ClassLoader r2, java.lang.String r3, android.content.Intent r4) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.BroadcastReceiver r2 = r1.instantiateReceiverCompat(r2, r3, r4)
            java.lang.Object r2 = androidx.core.app.CoreComponentFactory.checkCompatWrapper(r2)
            android.content.BroadcastReceiver r2 = (android.content.BroadcastReceiver) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateReceiver(java.lang.ClassLoader, java.lang.String, android.content.Intent):android.content.BroadcastReceiver");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.AppComponentFactory
    public final android.content.ContentProvider instantiateProvider(java.lang.ClassLoader r2, java.lang.String r3) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.ContentProvider r2 = r1.instantiateProviderCompat(r2, r3)
            java.lang.Object r2 = androidx.core.app.CoreComponentFactory.checkCompatWrapper(r2)
            android.content.ContentProvider r2 = (android.content.ContentProvider) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateProvider(java.lang.ClassLoader, java.lang.String):android.content.ContentProvider");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.app.AppComponentFactory
    public final android.app.Service instantiateService(java.lang.ClassLoader r2, java.lang.String r3, android.content.Intent r4) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Service r2 = r1.instantiateServiceCompat(r2, r3, r4)
            java.lang.Object r2 = androidx.core.app.CoreComponentFactory.checkCompatWrapper(r2)
            android.app.Service r2 = (android.app.Service) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateService(java.lang.ClassLoader, java.lang.String, android.content.Intent):android.app.Service");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.app.Application instantiateApplicationCompat(java.lang.ClassLoader r2, java.lang.String r3) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r3, r0, r2)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class<android.app.Application> r3 = android.app.Application.class
            java.lang.Class r2 = r2.asSubclass(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class[] r3 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            android.app.Application r2 = (android.app.Application) r2     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            return r2
        L1f:
            r2 = move-exception
            goto L22
        L21:
            r2 = move-exception
        L22:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r0 = "Couldn't call constructor"
            r3.<init>(r0, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateApplicationCompat(java.lang.ClassLoader, java.lang.String):android.app.Application");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.app.Activity instantiateActivityCompat(java.lang.ClassLoader r2, java.lang.String r3, android.content.Intent r4) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 0
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r3, r4, r2)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class<android.app.Activity> r3 = android.app.Activity.class
            java.lang.Class r2 = r2.asSubclass(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            android.app.Activity r2 = (android.app.Activity) r2     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            return r2
        L1f:
            r2 = move-exception
            goto L22
        L21:
            r2 = move-exception
        L22:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "Couldn't call constructor"
            r3.<init>(r4, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateActivityCompat(java.lang.ClassLoader, java.lang.String, android.content.Intent):android.app.Activity");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.content.BroadcastReceiver instantiateReceiverCompat(java.lang.ClassLoader r2, java.lang.String r3, android.content.Intent r4) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 0
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r3, r4, r2)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class<android.content.BroadcastReceiver> r3 = android.content.BroadcastReceiver.class
            java.lang.Class r2 = r2.asSubclass(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            android.content.BroadcastReceiver r2 = (android.content.BroadcastReceiver) r2     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            return r2
        L1f:
            r2 = move-exception
            goto L22
        L21:
            r2 = move-exception
        L22:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "Couldn't call constructor"
            r3.<init>(r4, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateReceiverCompat(java.lang.ClassLoader, java.lang.String, android.content.Intent):android.content.BroadcastReceiver");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.app.Service instantiateServiceCompat(java.lang.ClassLoader r2, java.lang.String r3, android.content.Intent r4) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4 = 0
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r3, r4, r2)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class<android.app.Service> r3 = android.app.Service.class
            java.lang.Class r2 = r2.asSubclass(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            android.app.Service r2 = (android.app.Service) r2     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            return r2
        L1f:
            r2 = move-exception
            goto L22
        L21:
            r2 = move-exception
        L22:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "Couldn't call constructor"
            r3.<init>(r4, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateServiceCompat(java.lang.ClassLoader, java.lang.String, android.content.Intent):android.app.Service");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.content.ContentProvider instantiateProviderCompat(java.lang.ClassLoader r2, java.lang.String r3) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r3, r0, r2)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class<android.content.ContentProvider> r3 = android.content.ContentProvider.class
            java.lang.Class r2 = r2.asSubclass(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Class[] r3 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            android.content.ContentProvider r2 = (android.content.ContentProvider) r2     // Catch: java.lang.NoSuchMethodException -> L1f java.lang.reflect.InvocationTargetException -> L21
            return r2
        L1f:
            r2 = move-exception
            goto L22
        L21:
            r2 = move-exception
        L22:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r0 = "Couldn't call constructor"
            r3.<init>(r0, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.AppComponentFactory.instantiateProviderCompat(java.lang.ClassLoader, java.lang.String):android.content.ContentProvider");
    }
}
