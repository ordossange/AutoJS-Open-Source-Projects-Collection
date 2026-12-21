package com.google.firebase.components;

import android.app.Service;
import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ComponentDiscovery<T> {
    private static final String COMPONENT_KEY_PREFIX = "com.google.firebase.components:";
    private static final String COMPONENT_SENTINEL_VALUE = "com.google.firebase.components.ComponentRegistrar";
    static final String TAG = "ComponentDiscovery";
    private final T context;
    private final RegistrarNameRetriever<T> retriever;

    interface RegistrarNameRetriever<T> {
        List<String> retrieve(T t);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static com.google.firebase.components.ComponentDiscovery<android.content.Context> forContext(android.content.Context r3, java.lang.Class<? extends android.app.Service> r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.components.ComponentDiscovery r0 = new com.google.firebase.components.ComponentDiscovery
            com.google.firebase.components.ComponentDiscovery$MetadataRegistrarNameRetriever r1 = new com.google.firebase.components.ComponentDiscovery$MetadataRegistrarNameRetriever
            r2 = 0
            r1.<init>(r4, r2)
            r0.<init>(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.forContext(android.content.Context, java.lang.Class):com.google.firebase.components.ComponentDiscovery");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ComponentDiscovery(T r2, com.google.firebase.components.ComponentDiscovery.RegistrarNameRetriever<T> r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.context = r2
            r1.retriever = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.<init>(java.lang.Object, com.google.firebase.components.ComponentDiscovery$RegistrarNameRetriever):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @java.lang.Deprecated
    public java.util.List<com.google.firebase.components.ComponentRegistrar> discover() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.firebase.components.ComponentDiscovery$RegistrarNameRetriever<T> r1 = r5.retriever
            T r2 = r5.context
            java.util.List r1 = r1.retrieve(r2)
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            com.google.firebase.components.ComponentRegistrar r2 = instantiate(r2)     // Catch: com.google.firebase.components.InvalidRegistrarException -> L2c
            if (r2 == 0) goto L16
            r0.add(r2)     // Catch: com.google.firebase.components.InvalidRegistrarException -> L2c
            goto L16
        L2c:
            r2 = move-exception
            java.lang.String r3 = "ComponentDiscovery"
            java.lang.String r4 = "Invalid component registrar."
            android.util.Log.w(r3, r4, r2)
            goto L16
        L35:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.discover():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.util.List<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> discoverLazy() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.firebase.components.ComponentDiscovery$RegistrarNameRetriever<T> r1 = r4.retriever
            T r2 = r4.context
            java.util.List r1 = r1.retrieve(r2)
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            com.google.firebase.components.ComponentDiscovery$$ExternalSyntheticLambda0 r3 = new com.google.firebase.components.ComponentDiscovery$$ExternalSyntheticLambda0
            r3.<init>(r2)
            r0.add(r3)
            goto L16
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.discoverLazy():java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ com.google.firebase.components.ComponentRegistrar lambda$discoverLazy$0(java.lang.String r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.components.ComponentRegistrar r1 = instantiate(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.lambda$discoverLazy$0(java.lang.String):com.google.firebase.components.ComponentRegistrar");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static com.google.firebase.components.ComponentRegistrar instantiate(java.lang.String r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "Could not instantiate %s"
            java.lang.String r1 = "Could not instantiate %s."
            java.lang.Class r2 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r5)     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            java.lang.Class<com.google.firebase.components.ComponentRegistrar> r3 = com.google.firebase.components.ComponentRegistrar.class
            boolean r3 = r3.isAssignableFrom(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            if (r3 == 0) goto L25
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            java.lang.reflect.Constructor r2 = r2.getDeclaredConstructor(r4)     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            com.google.firebase.components.ComponentRegistrar r2 = (com.google.firebase.components.ComponentRegistrar) r2     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            return r2
        L25:
            com.google.firebase.components.InvalidRegistrarException r2 = new com.google.firebase.components.InvalidRegistrarException     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            java.lang.String r3 = "Class %s is not an instance of %s"
            java.lang.String r4 = "com.google.firebase.components.ComponentRegistrar"
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            java.lang.String r3 = java.lang.String.format(r3, r4)     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            r2.<init>(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
            throw r2     // Catch: java.lang.reflect.InvocationTargetException -> L37 java.lang.NoSuchMethodException -> L46 java.lang.InstantiationException -> L55 java.lang.IllegalAccessException -> L64 java.lang.ClassNotFoundException -> L73
        L37:
            r1 = move-exception
            com.google.firebase.components.InvalidRegistrarException r2 = new com.google.firebase.components.InvalidRegistrarException
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = java.lang.String.format(r0, r5)
            r2.<init>(r5, r1)
            throw r2
        L46:
            r1 = move-exception
            com.google.firebase.components.InvalidRegistrarException r2 = new com.google.firebase.components.InvalidRegistrarException
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = java.lang.String.format(r0, r5)
            r2.<init>(r5, r1)
            throw r2
        L55:
            r0 = move-exception
            com.google.firebase.components.InvalidRegistrarException r2 = new com.google.firebase.components.InvalidRegistrarException
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = java.lang.String.format(r1, r5)
            r2.<init>(r5, r0)
            throw r2
        L64:
            r0 = move-exception
            com.google.firebase.components.InvalidRegistrarException r2 = new com.google.firebase.components.InvalidRegistrarException
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = java.lang.String.format(r1, r5)
            r2.<init>(r5, r0)
            throw r2
        L73:
            java.lang.String r0 = "Class %s is not an found."
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = java.lang.String.format(r0, r5)
            java.lang.String r0 = "ComponentDiscovery"
            android.util.Log.w(r0, r5)
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.instantiate(java.lang.String):com.google.firebase.components.ComponentRegistrar");
    }

    private static class MetadataRegistrarNameRetriever implements RegistrarNameRetriever<Context> {
        private final Class<? extends Service> discoveryService;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* synthetic */ MetadataRegistrarNameRetriever(java.lang.Class r2, com.google.firebase.components.ComponentDiscovery.AnonymousClass1 r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.MetadataRegistrarNameRetriever.<init>(java.lang.Class, com.google.firebase.components.ComponentDiscovery$1):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // com.google.firebase.components.ComponentDiscovery.RegistrarNameRetriever
        public /* bridge */ /* synthetic */ java.util.List retrieve(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.content.Context r2 = (android.content.Context) r2
                java.util.List r2 = r1.retrieve2(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.MetadataRegistrarNameRetriever.retrieve(java.lang.Object):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private MetadataRegistrarNameRetriever(java.lang.Class<? extends android.app.Service> r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.discoveryService = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.MetadataRegistrarNameRetriever.<init>(java.lang.Class):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: retrieve, reason: avoid collision after fix types in other method */
        public java.util.List<java.lang.String> retrieve2(android.content.Context r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.os.Bundle r6 = r5.getMetadata(r6)
                if (r6 != 0) goto L17
                java.lang.String r6 = "ComponentDiscovery"
                java.lang.String r0 = "Could not retrieve metadata, returning empty list of registrars."
                android.util.Log.w(r6, r0)
                java.util.List r6 = java.util.Collections.emptyList()
                return r6
            L17:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Set r1 = r6.keySet()
                java.util.Iterator r1 = r1.iterator()
            L24:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L50
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object r3 = r6.get(r2)
                java.lang.String r4 = "com.google.firebase.components.ComponentRegistrar"
                boolean r3 = r4.equals(r3)
                if (r3 == 0) goto L24
                java.lang.String r3 = "com.google.firebase.components:"
                boolean r4 = r2.startsWith(r3)
                if (r4 == 0) goto L24
                int r3 = r3.length()
                java.lang.String r2 = r2.substring(r3)
                r0.add(r2)
                goto L24
            L50:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.MetadataRegistrarNameRetriever.retrieve2(android.content.Context):java.util.List");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private android.os.Bundle getMetadata(android.content.Context r6) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "ComponentDiscovery"
                r1 = 0
                android.content.pm.PackageManager r2 = r6.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                if (r2 != 0) goto L14
                java.lang.String r6 = "Context has no PackageManager."
                android.util.Log.w(r0, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                return r1
            L14:
                android.content.ComponentName r3 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                java.lang.Class<? extends android.app.Service> r4 = r5.discoveryService     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                r3.<init>(r6, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                r6 = 128(0x80, float:1.8E-43)
                android.content.pm.ServiceInfo r6 = r2.getServiceInfo(r3, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                if (r6 != 0) goto L3c
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                r6.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                java.lang.Class<? extends android.app.Service> r2 = r5.discoveryService     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                java.lang.StringBuilder r6 = r6.append(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                java.lang.String r2 = " has no service info."
                java.lang.StringBuilder r6 = r6.append(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                java.lang.String r6 = r6.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                android.util.Log.w(r0, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                return r1
            L3c:
                android.os.Bundle r6 = r6.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3f
                return r6
            L3f:
                java.lang.String r6 = "Application info not found."
                android.util.Log.w(r0, r6)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.components.ComponentDiscovery.MetadataRegistrarNameRetriever.getMetadata(android.content.Context):android.os.Bundle");
        }
    }
}
