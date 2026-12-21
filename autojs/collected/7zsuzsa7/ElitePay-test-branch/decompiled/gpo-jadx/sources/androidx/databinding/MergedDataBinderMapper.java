package androidx.databinding;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends DataBinderMapper {
    private static final String TAG = "MergedDataBinderMapper";
    private Set<Class<? extends DataBinderMapper>> mExistingMappers;
    private List<String> mFeatureBindingMappers;
    private List<DataBinderMapper> mMappers;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MergedDataBinderMapper() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.mExistingMappers = r0
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.mMappers = r0
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.mFeatureBindingMappers = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.MergedDataBinderMapper.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addMapper(androidx.databinding.DataBinderMapper r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r3.getClass()
            java.util.Set<java.lang.Class<? extends androidx.databinding.DataBinderMapper>> r1 = r2.mExistingMappers
            boolean r0 = r1.add(r0)
            if (r0 == 0) goto L2e
            java.util.List<androidx.databinding.DataBinderMapper> r0 = r2.mMappers
            r0.add(r3)
            java.util.List r3 = r3.collectDependencies()
            java.util.Iterator r3 = r3.iterator()
        L1e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r3.next()
            androidx.databinding.DataBinderMapper r0 = (androidx.databinding.DataBinderMapper) r0
            r2.addMapper(r0)
            goto L1e
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.MergedDataBinderMapper.addMapper(androidx.databinding.DataBinderMapper):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void addMapper(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r2.mFeatureBindingMappers
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = ".DataBinderMapperImpl"
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.add(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.MergedDataBinderMapper.addMapper(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.databinding.DataBinderMapper
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r3, android.view.View r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.databinding.DataBinderMapper> r0 = r2.mMappers
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()
            androidx.databinding.DataBinderMapper r1 = (androidx.databinding.DataBinderMapper) r1
            androidx.databinding.ViewDataBinding r1 = r1.getDataBinder(r3, r4, r5)
            if (r1 == 0) goto Lb
            return r1
        L1e:
            boolean r0 = r2.loadFeatures()
            if (r0 == 0) goto L29
            androidx.databinding.ViewDataBinding r3 = r2.getDataBinder(r3, r4, r5)
            return r3
        L29:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.MergedDataBinderMapper.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.databinding.DataBinderMapper
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r3, android.view.View[] r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.databinding.DataBinderMapper> r0 = r2.mMappers
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()
            androidx.databinding.DataBinderMapper r1 = (androidx.databinding.DataBinderMapper) r1
            androidx.databinding.ViewDataBinding r1 = r1.getDataBinder(r3, r4, r5)
            if (r1 == 0) goto Lb
            return r1
        L1e:
            boolean r0 = r2.loadFeatures()
            if (r0 == 0) goto L29
            androidx.databinding.ViewDataBinding r3 = r2.getDataBinder(r3, r4, r5)
            return r3
        L29:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.MergedDataBinderMapper.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(java.lang.String r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.databinding.DataBinderMapper> r0 = r2.mMappers
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()
            androidx.databinding.DataBinderMapper r1 = (androidx.databinding.DataBinderMapper) r1
            int r1 = r1.getLayoutId(r3)
            if (r1 == 0) goto Lb
            return r1
        L1e:
            boolean r0 = r2.loadFeatures()
            if (r0 == 0) goto L29
            int r3 = r2.getLayoutId(r3)
            return r3
        L29:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.MergedDataBinderMapper.getLayoutId(java.lang.String):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.databinding.DataBinderMapper
    public java.lang.String convertBrIdToString(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<androidx.databinding.DataBinderMapper> r0 = r2.mMappers
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()
            androidx.databinding.DataBinderMapper r1 = (androidx.databinding.DataBinderMapper) r1
            java.lang.String r1 = r1.convertBrIdToString(r3)
            if (r1 == 0) goto Lb
            return r1
        L1e:
            boolean r0 = r2.loadFeatures()
            if (r0 == 0) goto L29
            java.lang.String r3 = r2.convertBrIdToString(r3)
            return r3
        L29:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.MergedDataBinderMapper.convertBrIdToString(int):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean loadFeatures() {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "unable to add feature mapper for "
            java.lang.String r1 = "MergedDataBinderMapper"
            java.util.List<java.lang.String> r2 = r7.mFeatureBindingMappers
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
        L10:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L5c
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Class r5 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r4)     // Catch: java.lang.ClassNotFoundException -> L10 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L4a
            java.lang.Class<androidx.databinding.DataBinderMapper> r6 = androidx.databinding.DataBinderMapper.class
            boolean r6 = r6.isAssignableFrom(r5)     // Catch: java.lang.ClassNotFoundException -> L10 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L4a
            if (r6 == 0) goto L10
            java.lang.Object r5 = r5.newInstance()     // Catch: java.lang.ClassNotFoundException -> L10 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L4a
            androidx.databinding.DataBinderMapper r5 = (androidx.databinding.DataBinderMapper) r5     // Catch: java.lang.ClassNotFoundException -> L10 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L4a
            r7.addMapper(r5)     // Catch: java.lang.ClassNotFoundException -> L10 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L4a
            java.util.List<java.lang.String> r5 = r7.mFeatureBindingMappers     // Catch: java.lang.ClassNotFoundException -> L10 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L4a
            r5.remove(r4)     // Catch: java.lang.ClassNotFoundException -> L10 java.lang.InstantiationException -> L38 java.lang.IllegalAccessException -> L4a
            r3 = 1
            goto L10
        L38:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            java.lang.StringBuilder r4 = r6.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r1, r4, r5)
            goto L10
        L4a:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            java.lang.StringBuilder r4 = r6.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r1, r4, r5)
            goto L10
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.MergedDataBinderMapper.loadFeatures():boolean");
    }
}
