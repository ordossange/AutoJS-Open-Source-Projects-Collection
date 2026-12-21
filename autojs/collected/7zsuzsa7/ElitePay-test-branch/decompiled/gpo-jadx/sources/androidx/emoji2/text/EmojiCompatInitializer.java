package androidx.emoji2.text;

import android.content.Context;
import androidx.emoji2.text.EmojiCompat;
import androidx.startup.Initializer;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements Initializer<Boolean> {
    private static final long STARTUP_THREAD_CREATION_DELAY_MS = 500;
    private static final String S_INITIALIZER_THREAD_NAME = "EmojiCompatInitializer";

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EmojiCompatInitializer() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.startup.Initializer
    public /* bridge */ /* synthetic */ java.lang.Boolean create(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Boolean r2 = r1.create(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.create(android.content.Context):java.lang.Object");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.startup.Initializer
    public java.lang.Boolean create(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultConfig r0 = new androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultConfig
            r0.<init>(r2)
            androidx.emoji2.text.EmojiCompat.init(r0)
            r1.delayUntilFirstResume(r2)
            r2 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.create(android.content.Context):java.lang.Boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void delayUntilFirstResume(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.startup.AppInitializer r2 = androidx.startup.AppInitializer.getInstance(r2)
            java.lang.Class<androidx.lifecycle.ProcessLifecycleInitializer> r0 = android.view.ProcessLifecycleInitializer.class
            java.lang.Object r2 = r2.initializeComponent(r0)
            androidx.lifecycle.LifecycleOwner r2 = (android.view.LifecycleOwner) r2
            androidx.lifecycle.Lifecycle r2 = r2.getLifecycle()
            androidx.emoji2.text.EmojiCompatInitializer$1 r0 = new androidx.emoji2.text.EmojiCompatInitializer$1
            r0.<init>(r1, r2)
            r2.addObserver(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.delayUntilFirstResume(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void loadEmojiCompatAfterDelay() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Handler r0 = androidx.emoji2.text.ConcurrencyHelpers.mainHandlerAsync()
            androidx.emoji2.text.EmojiCompatInitializer$LoadEmojiCompatRunnable r1 = new androidx.emoji2.text.EmojiCompatInitializer$LoadEmojiCompatRunnable
            r1.<init>()
            r2 = 500(0x1f4, double:2.47E-321)
            r0.postDelayed(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.loadEmojiCompatAfterDelay():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.startup.Initializer
    public java.util.List<java.lang.Class<? extends androidx.startup.Initializer<?>>> dependencies() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<androidx.lifecycle.ProcessLifecycleInitializer> r0 = android.view.ProcessLifecycleInitializer.class
            java.util.List r0 = java.util.Collections.singletonList(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.dependencies():java.util.List");
    }

    static class LoadEmojiCompatRunnable implements Runnable {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LoadEmojiCompatRunnable() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.LoadEmojiCompatRunnable.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.Runnable
        public void run() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "EmojiCompat.EmojiCompatInitializer.run"
                androidx.core.os.TraceCompat.beginSection(r0)     // Catch: java.lang.Throwable -> L1b
                boolean r0 = androidx.emoji2.text.EmojiCompat.isConfigured()     // Catch: java.lang.Throwable -> L1b
                if (r0 == 0) goto L17
                androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.get()     // Catch: java.lang.Throwable -> L1b
                r0.load()     // Catch: java.lang.Throwable -> L1b
            L17:
                androidx.core.os.TraceCompat.endSection()
                return
            L1b:
                r0 = move-exception
                androidx.core.os.TraceCompat.endSection()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.LoadEmojiCompatRunnable.run():void");
        }
    }

    static class BackgroundDefaultConfig extends EmojiCompat.Config {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected BackgroundDefaultConfig(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader r0 = new androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader
                r0.<init>(r2)
                r1.<init>(r0)
                r2 = 1
                r1.setMetadataLoadStrategy(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.BackgroundDefaultConfig.<init>(android.content.Context):void");
        }
    }

    static class BackgroundDefaultLoader implements EmojiCompat.MetadataRepoLoader {
        private final Context mContext;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        BackgroundDefaultLoader(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                android.content.Context r2 = r2.getApplicationContext()
                r1.mContext = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.BackgroundDefaultLoader.<init>(android.content.Context):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        public void load(androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "EmojiCompatInitializer"
                java.util.concurrent.ThreadPoolExecutor r0 = androidx.emoji2.text.ConcurrencyHelpers.createBackgroundPriorityExecutor(r0)
                androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0 r1 = new androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0
                r1.<init>(r2, r3, r0)
                r0.execute(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.BackgroundDefaultLoader.load(androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: lambda$load$0$androidx-emoji2-text-EmojiCompatInitializer$BackgroundDefaultLoader, reason: not valid java name */
        /* synthetic */ void m46x5cc8028a(androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback r2, java.util.concurrent.ThreadPoolExecutor r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.doLoad(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.BackgroundDefaultLoader.m46x5cc8028a(androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback, java.util.concurrent.ThreadPoolExecutor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void doLoad(androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback r3, java.util.concurrent.ThreadPoolExecutor r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.content.Context r0 = r2.mContext     // Catch: java.lang.Throwable -> L25
                androidx.emoji2.text.FontRequestEmojiCompatConfig r0 = androidx.emoji2.text.DefaultEmojiCompatConfig.create(r0)     // Catch: java.lang.Throwable -> L25
                if (r0 == 0) goto L1d
                r0.setLoadingExecutor(r4)     // Catch: java.lang.Throwable -> L25
                androidx.emoji2.text.EmojiCompat$MetadataRepoLoader r0 = r0.getMetadataRepoLoader()     // Catch: java.lang.Throwable -> L25
                androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1 r1 = new androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1     // Catch: java.lang.Throwable -> L25
                r1.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L25
                r0.load(r1)     // Catch: java.lang.Throwable -> L25
                goto L2c
            L1d:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L25
                java.lang.String r1 = "EmojiCompat font provider not available on this device."
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L25
                throw r0     // Catch: java.lang.Throwable -> L25
            L25:
                r0 = move-exception
                r3.onFailed(r0)
                r4.shutdown()
            L2c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompatInitializer.BackgroundDefaultLoader.doLoad(androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback, java.util.concurrent.ThreadPoolExecutor):void");
        }
    }
}
