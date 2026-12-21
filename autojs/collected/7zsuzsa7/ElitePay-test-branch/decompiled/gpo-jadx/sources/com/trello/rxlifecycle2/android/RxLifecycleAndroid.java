package com.trello.rxlifecycle2.android;

import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes2.dex */
public class RxLifecycleAndroid {
    private static final Function<ActivityEvent, ActivityEvent> ACTIVITY_LIFECYCLE;
    private static final Function<FragmentEvent, FragmentEvent> FRAGMENT_LIFECYCLE;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private RxLifecycleAndroid() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.String r1 = "No instances"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.RxLifecycleAndroid.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> com.trello.rxlifecycle2.LifecycleTransformer<T> bindActivity(io.reactivex.Observable<com.trello.rxlifecycle2.android.ActivityEvent> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.functions.Function<com.trello.rxlifecycle2.android.ActivityEvent, com.trello.rxlifecycle2.android.ActivityEvent> r0 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.ACTIVITY_LIFECYCLE
            com.trello.rxlifecycle2.LifecycleTransformer r1 = com.trello.rxlifecycle2.RxLifecycle.bind(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.RxLifecycleAndroid.bindActivity(io.reactivex.Observable):com.trello.rxlifecycle2.LifecycleTransformer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> com.trello.rxlifecycle2.LifecycleTransformer<T> bindFragment(io.reactivex.Observable<com.trello.rxlifecycle2.android.FragmentEvent> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            io.reactivex.functions.Function<com.trello.rxlifecycle2.android.FragmentEvent, com.trello.rxlifecycle2.android.FragmentEvent> r0 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.FRAGMENT_LIFECYCLE
            com.trello.rxlifecycle2.LifecycleTransformer r1 = com.trello.rxlifecycle2.RxLifecycle.bind(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.RxLifecycleAndroid.bindFragment(io.reactivex.Observable):com.trello.rxlifecycle2.LifecycleTransformer");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <T> com.trello.rxlifecycle2.LifecycleTransformer<T> bindView(android.view.View r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "view == null"
            com.trello.rxlifecycle2.internal.Preconditions.checkNotNull(r1, r0)
            com.trello.rxlifecycle2.android.ViewDetachesOnSubscribe r0 = new com.trello.rxlifecycle2.android.ViewDetachesOnSubscribe
            r0.<init>(r1)
            io.reactivex.Observable r1 = io.reactivex.Observable.create(r0)
            com.trello.rxlifecycle2.LifecycleTransformer r1 = com.trello.rxlifecycle2.RxLifecycle.bind(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.RxLifecycleAndroid.bindView(android.view.View):com.trello.rxlifecycle2.LifecycleTransformer");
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
            com.trello.rxlifecycle2.android.RxLifecycleAndroid$1 r0 = new com.trello.rxlifecycle2.android.RxLifecycleAndroid$1
            r0.<init>()
            com.trello.rxlifecycle2.android.RxLifecycleAndroid.ACTIVITY_LIFECYCLE = r0
            com.trello.rxlifecycle2.android.RxLifecycleAndroid$2 r0 = new com.trello.rxlifecycle2.android.RxLifecycleAndroid$2
            r0.<init>()
            com.trello.rxlifecycle2.android.RxLifecycleAndroid.FRAGMENT_LIFECYCLE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.RxLifecycleAndroid.<clinit>():void");
    }

    /* JADX INFO: renamed from: com.trello.rxlifecycle2.android.RxLifecycleAndroid$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$trello$rxlifecycle2$android$ActivityEvent;
        static final /* synthetic */ int[] $SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent;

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
                com.trello.rxlifecycle2.android.FragmentEvent[] r0 = com.trello.rxlifecycle2.android.FragmentEvent.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent = r0
                r1 = 1
                com.trello.rxlifecycle2.android.FragmentEvent r2 = com.trello.rxlifecycle2.android.FragmentEvent.ATTACH     // Catch: java.lang.NoSuchFieldError -> L17
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                r0 = 2
                int[] r2 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent     // Catch: java.lang.NoSuchFieldError -> L22
                com.trello.rxlifecycle2.android.FragmentEvent r3 = com.trello.rxlifecycle2.android.FragmentEvent.CREATE     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r2 = 3
                int[] r3 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent     // Catch: java.lang.NoSuchFieldError -> L2d
                com.trello.rxlifecycle2.android.FragmentEvent r4 = com.trello.rxlifecycle2.android.FragmentEvent.CREATE_VIEW     // Catch: java.lang.NoSuchFieldError -> L2d
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                r3 = 4
                int[] r4 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent     // Catch: java.lang.NoSuchFieldError -> L38
                com.trello.rxlifecycle2.android.FragmentEvent r5 = com.trello.rxlifecycle2.android.FragmentEvent.START     // Catch: java.lang.NoSuchFieldError -> L38
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r4[r5] = r3     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                r4 = 5
                int[] r5 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent     // Catch: java.lang.NoSuchFieldError -> L43
                com.trello.rxlifecycle2.android.FragmentEvent r6 = com.trello.rxlifecycle2.android.FragmentEvent.RESUME     // Catch: java.lang.NoSuchFieldError -> L43
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r5[r6] = r4     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                r5 = 6
                int[] r6 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent     // Catch: java.lang.NoSuchFieldError -> L4e
                com.trello.rxlifecycle2.android.FragmentEvent r7 = com.trello.rxlifecycle2.android.FragmentEvent.PAUSE     // Catch: java.lang.NoSuchFieldError -> L4e
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r6[r7] = r5     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r6 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent     // Catch: java.lang.NoSuchFieldError -> L59
                com.trello.rxlifecycle2.android.FragmentEvent r7 = com.trello.rxlifecycle2.android.FragmentEvent.STOP     // Catch: java.lang.NoSuchFieldError -> L59
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r8 = 7
                r6[r7] = r8     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                int[] r6 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent     // Catch: java.lang.NoSuchFieldError -> L65
                com.trello.rxlifecycle2.android.FragmentEvent r7 = com.trello.rxlifecycle2.android.FragmentEvent.DESTROY_VIEW     // Catch: java.lang.NoSuchFieldError -> L65
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L65
                r8 = 8
                r6[r7] = r8     // Catch: java.lang.NoSuchFieldError -> L65
            L65:
                int[] r6 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent     // Catch: java.lang.NoSuchFieldError -> L71
                com.trello.rxlifecycle2.android.FragmentEvent r7 = com.trello.rxlifecycle2.android.FragmentEvent.DESTROY     // Catch: java.lang.NoSuchFieldError -> L71
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L71
                r8 = 9
                r6[r7] = r8     // Catch: java.lang.NoSuchFieldError -> L71
            L71:
                int[] r6 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$FragmentEvent     // Catch: java.lang.NoSuchFieldError -> L7d
                com.trello.rxlifecycle2.android.FragmentEvent r7 = com.trello.rxlifecycle2.android.FragmentEvent.DETACH     // Catch: java.lang.NoSuchFieldError -> L7d
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7d
                r8 = 10
                r6[r7] = r8     // Catch: java.lang.NoSuchFieldError -> L7d
            L7d:
                com.trello.rxlifecycle2.android.ActivityEvent[] r6 = com.trello.rxlifecycle2.android.ActivityEvent.values()
                int r6 = r6.length
                int[] r6 = new int[r6]
                com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$ActivityEvent = r6
                com.trello.rxlifecycle2.android.ActivityEvent r7 = com.trello.rxlifecycle2.android.ActivityEvent.CREATE     // Catch: java.lang.NoSuchFieldError -> L8e
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8e
                r6[r7] = r1     // Catch: java.lang.NoSuchFieldError -> L8e
            L8e:
                int[] r1 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$ActivityEvent     // Catch: java.lang.NoSuchFieldError -> L98
                com.trello.rxlifecycle2.android.ActivityEvent r6 = com.trello.rxlifecycle2.android.ActivityEvent.START     // Catch: java.lang.NoSuchFieldError -> L98
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L98
                r1[r6] = r0     // Catch: java.lang.NoSuchFieldError -> L98
            L98:
                int[] r0 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$ActivityEvent     // Catch: java.lang.NoSuchFieldError -> La2
                com.trello.rxlifecycle2.android.ActivityEvent r1 = com.trello.rxlifecycle2.android.ActivityEvent.RESUME     // Catch: java.lang.NoSuchFieldError -> La2
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La2
            La2:
                int[] r0 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$ActivityEvent     // Catch: java.lang.NoSuchFieldError -> Lac
                com.trello.rxlifecycle2.android.ActivityEvent r1 = com.trello.rxlifecycle2.android.ActivityEvent.PAUSE     // Catch: java.lang.NoSuchFieldError -> Lac
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lac
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> Lac
            Lac:
                int[] r0 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$ActivityEvent     // Catch: java.lang.NoSuchFieldError -> Lb6
                com.trello.rxlifecycle2.android.ActivityEvent r1 = com.trello.rxlifecycle2.android.ActivityEvent.STOP     // Catch: java.lang.NoSuchFieldError -> Lb6
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb6
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> Lb6
            Lb6:
                int[] r0 = com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.$SwitchMap$com$trello$rxlifecycle2$android$ActivityEvent     // Catch: java.lang.NoSuchFieldError -> Lc0
                com.trello.rxlifecycle2.android.ActivityEvent r1 = com.trello.rxlifecycle2.android.ActivityEvent.DESTROY     // Catch: java.lang.NoSuchFieldError -> Lc0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc0
                r0[r1] = r5     // Catch: java.lang.NoSuchFieldError -> Lc0
            Lc0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.trello.rxlifecycle2.android.RxLifecycleAndroid.AnonymousClass3.<clinit>():void");
        }
    }
}
