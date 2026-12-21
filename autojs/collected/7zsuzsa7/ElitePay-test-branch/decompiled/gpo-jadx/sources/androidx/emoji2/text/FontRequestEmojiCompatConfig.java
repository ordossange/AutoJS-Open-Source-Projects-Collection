package androidx.emoji2.text;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import androidx.core.provider.FontRequest;
import androidx.emoji2.text.EmojiCompat;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class FontRequestEmojiCompatConfig extends EmojiCompat.Config {
    private static final FontProviderHelper DEFAULT_FONTS_CONTRACT;

    public static abstract class RetryPolicy {
        public abstract long getRetryDelay();

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public RetryPolicy() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.RetryPolicy.<init>():void");
        }
    }

    public static class ExponentialBackoffRetryPolicy extends RetryPolicy {
        private long mRetryOrigin;
        private final long mTotalMs;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public ExponentialBackoffRetryPolicy(long r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.mTotalMs = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.ExponentialBackoffRetryPolicy.<init>(long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.emoji2.text.FontRequestEmojiCompatConfig.RetryPolicy
        public long getRetryDelay() {
            /*
                r6 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = r6.mRetryOrigin
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L14
                long r0 = android.os.SystemClock.uptimeMillis()
                r6.mRetryOrigin = r0
                return r2
            L14:
                long r0 = android.os.SystemClock.uptimeMillis()
                long r2 = r6.mRetryOrigin
                long r0 = r0 - r2
                long r2 = r6.mTotalMs
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 <= 0) goto L24
                r0 = -1
                return r0
            L24:
                r2 = 1000(0x3e8, double:4.94E-321)
                long r2 = java.lang.Math.max(r0, r2)
                long r4 = r6.mTotalMs
                long r4 = r4 - r0
                long r0 = java.lang.Math.min(r2, r4)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.ExponentialBackoffRetryPolicy.getRetryDelay():long");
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
    public FontRequestEmojiCompatConfig(android.content.Context r3, androidx.core.provider.FontRequest r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader r0 = new androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader
            androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper r1 = androidx.emoji2.text.FontRequestEmojiCompatConfig.DEFAULT_FONTS_CONTRACT
            r0.<init>(r3, r4, r1)
            r2.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.<init>(android.content.Context, androidx.core.provider.FontRequest):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public FontRequestEmojiCompatConfig(android.content.Context r2, androidx.core.provider.FontRequest r3, androidx.emoji2.text.FontRequestEmojiCompatConfig.FontProviderHelper r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader r0 = new androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader
            r0.<init>(r2, r3, r4)
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.<init>(android.content.Context, androidx.core.provider.FontRequest, androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.emoji2.text.FontRequestEmojiCompatConfig setLoadingExecutor(java.util.concurrent.Executor r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.EmojiCompat$MetadataRepoLoader r0 = r1.getMetadataRepoLoader()
            androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader r0 = (androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader) r0
            r0.setExecutor(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.setLoadingExecutor(java.util.concurrent.Executor):androidx.emoji2.text.FontRequestEmojiCompatConfig");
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
    public androidx.emoji2.text.FontRequestEmojiCompatConfig setHandler(android.os.Handler r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 != 0) goto L8
            return r1
        L8:
            java.util.concurrent.Executor r2 = androidx.emoji2.text.ConcurrencyHelpers.convertHandlerToExecutor(r2)
            r1.setLoadingExecutor(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.setHandler(android.os.Handler):androidx.emoji2.text.FontRequestEmojiCompatConfig");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.emoji2.text.FontRequestEmojiCompatConfig setRetryPolicy(androidx.emoji2.text.FontRequestEmojiCompatConfig.RetryPolicy r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.EmojiCompat$MetadataRepoLoader r0 = r1.getMetadataRepoLoader()
            androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader r0 = (androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader) r0
            r0.setRetryPolicy(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.setRetryPolicy(androidx.emoji2.text.FontRequestEmojiCompatConfig$RetryPolicy):androidx.emoji2.text.FontRequestEmojiCompatConfig");
    }

    private static class FontRequestMetadataLoader implements EmojiCompat.MetadataRepoLoader {
        private static final String S_TRACE_BUILD_TYPEFACE = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface";
        EmojiCompat.MetadataRepoLoaderCallback mCallback;
        private final Context mContext;
        private Executor mExecutor;
        private final FontProviderHelper mFontProviderHelper;
        private final Object mLock;
        private Handler mMainHandler;
        private Runnable mMainHandlerLoadCallback;
        private ThreadPoolExecutor mMyThreadPoolExecutor;
        private ContentObserver mObserver;
        private final FontRequest mRequest;
        private RetryPolicy mRetryPolicy;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        FontRequestMetadataLoader(android.content.Context r2, androidx.core.provider.FontRequest r3, androidx.emoji2.text.FontRequestEmojiCompatConfig.FontProviderHelper r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r1.mLock = r0
                java.lang.String r0 = "Context cannot be null"
                androidx.core.util.Preconditions.checkNotNull(r2, r0)
                java.lang.String r0 = "FontRequest cannot be null"
                androidx.core.util.Preconditions.checkNotNull(r3, r0)
                android.content.Context r2 = r2.getApplicationContext()
                r1.mContext = r2
                r1.mRequest = r3
                r1.mFontProviderHelper = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.<init>(android.content.Context, androidx.core.provider.FontRequest, androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setExecutor(java.util.concurrent.Executor r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r1.mLock
                monitor-enter(r0)
                r1.mExecutor = r2     // Catch: java.lang.Throwable -> Lc
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
                return
            Lc:
                r2 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.setExecutor(java.util.concurrent.Executor):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setRetryPolicy(androidx.emoji2.text.FontRequestEmojiCompatConfig.RetryPolicy r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r1.mLock
                monitor-enter(r0)
                r1.mRetryPolicy = r2     // Catch: java.lang.Throwable -> Lc
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
                return
            Lc:
                r2 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.setRetryPolicy(androidx.emoji2.text.FontRequestEmojiCompatConfig$RetryPolicy):void");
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
        public void load(androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "LoaderCallback cannot be null"
                androidx.core.util.Preconditions.checkNotNull(r2, r0)
                java.lang.Object r0 = r1.mLock
                monitor-enter(r0)
                r1.mCallback = r2     // Catch: java.lang.Throwable -> L14
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
                r1.loadInternal()
                return
            L14:
                r2 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.load(androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void loadInternal() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r3.mLock
                monitor-enter(r0)
                androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback r1 = r3.mCallback     // Catch: java.lang.Throwable -> L28
                if (r1 != 0) goto Le
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
                return
            Le:
                java.util.concurrent.Executor r1 = r3.mExecutor     // Catch: java.lang.Throwable -> L28
                if (r1 != 0) goto L1c
                java.lang.String r1 = "emojiCompat"
                java.util.concurrent.ThreadPoolExecutor r1 = androidx.emoji2.text.ConcurrencyHelpers.createBackgroundPriorityExecutor(r1)     // Catch: java.lang.Throwable -> L28
                r3.mMyThreadPoolExecutor = r1     // Catch: java.lang.Throwable -> L28
                r3.mExecutor = r1     // Catch: java.lang.Throwable -> L28
            L1c:
                java.util.concurrent.Executor r1 = r3.mExecutor     // Catch: java.lang.Throwable -> L28
                androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda0 r2 = new androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L28
                r2.<init>(r3)     // Catch: java.lang.Throwable -> L28
                r1.execute(r2)     // Catch: java.lang.Throwable -> L28
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
                return
            L28:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.loadInternal():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private androidx.core.provider.FontsContractCompat.FontInfo retrieveFontInfo() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper r0 = r4.mFontProviderHelper     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
                android.content.Context r1 = r4.mContext     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
                androidx.core.provider.FontRequest r2 = r4.mRequest     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
                androidx.core.provider.FontsContractCompat$FontFamilyResult r0 = r0.fetchFonts(r1, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
                int r1 = r0.getStatusCode()
                if (r1 != 0) goto L2a
                androidx.core.provider.FontsContractCompat$FontInfo[] r0 = r0.getFonts()
                if (r0 == 0) goto L22
                int r1 = r0.length
                if (r1 == 0) goto L22
                r1 = 0
                r0 = r0[r1]
                return r0
            L22:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "fetchFonts failed (empty result)"
                r0.<init>(r1)
                throw r0
            L2a:
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "fetchFonts failed ("
                r2.<init>(r3)
                int r0 = r0.getStatusCode()
                java.lang.StringBuilder r0 = r2.append(r0)
                java.lang.String r2 = ")"
                java.lang.StringBuilder r0 = r0.append(r2)
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
            L49:
                r0 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                java.lang.String r2 = "provider not found"
                r1.<init>(r2, r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.retrieveFontInfo():androidx.core.provider.FontsContractCompat$FontInfo");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void scheduleRetry(android.net.Uri r6, long r7) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r5.mLock
                monitor-enter(r0)
                android.os.Handler r1 = r5.mMainHandler     // Catch: java.lang.Throwable -> L36
                if (r1 != 0) goto L12
                android.os.Handler r1 = androidx.emoji2.text.ConcurrencyHelpers.mainHandlerAsync()     // Catch: java.lang.Throwable -> L36
                r5.mMainHandler = r1     // Catch: java.lang.Throwable -> L36
            L12:
                android.database.ContentObserver r2 = r5.mObserver     // Catch: java.lang.Throwable -> L36
                if (r2 != 0) goto L24
                androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1 r2 = new androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1     // Catch: java.lang.Throwable -> L36
                r2.<init>(r5, r1)     // Catch: java.lang.Throwable -> L36
                r5.mObserver = r2     // Catch: java.lang.Throwable -> L36
                androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper r3 = r5.mFontProviderHelper     // Catch: java.lang.Throwable -> L36
                android.content.Context r4 = r5.mContext     // Catch: java.lang.Throwable -> L36
                r3.registerObserver(r4, r6, r2)     // Catch: java.lang.Throwable -> L36
            L24:
                java.lang.Runnable r6 = r5.mMainHandlerLoadCallback     // Catch: java.lang.Throwable -> L36
                if (r6 != 0) goto L2f
                androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1 r6 = new androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1     // Catch: java.lang.Throwable -> L36
                r6.<init>(r5)     // Catch: java.lang.Throwable -> L36
                r5.mMainHandlerLoadCallback = r6     // Catch: java.lang.Throwable -> L36
            L2f:
                java.lang.Runnable r6 = r5.mMainHandlerLoadCallback     // Catch: java.lang.Throwable -> L36
                r1.postDelayed(r6, r7)     // Catch: java.lang.Throwable -> L36
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L36
                return
            L36:
                r6 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L36
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.scheduleRetry(android.net.Uri, long):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void cleanUp() {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r5.mLock
                monitor-enter(r0)
                r1 = 0
                r5.mCallback = r1     // Catch: java.lang.Throwable -> L30
                android.database.ContentObserver r2 = r5.mObserver     // Catch: java.lang.Throwable -> L30
                if (r2 == 0) goto L18
                androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper r3 = r5.mFontProviderHelper     // Catch: java.lang.Throwable -> L30
                android.content.Context r4 = r5.mContext     // Catch: java.lang.Throwable -> L30
                r3.unregisterObserver(r4, r2)     // Catch: java.lang.Throwable -> L30
                r5.mObserver = r1     // Catch: java.lang.Throwable -> L30
            L18:
                android.os.Handler r2 = r5.mMainHandler     // Catch: java.lang.Throwable -> L30
                if (r2 == 0) goto L21
                java.lang.Runnable r3 = r5.mMainHandlerLoadCallback     // Catch: java.lang.Throwable -> L30
                r2.removeCallbacks(r3)     // Catch: java.lang.Throwable -> L30
            L21:
                r5.mMainHandler = r1     // Catch: java.lang.Throwable -> L30
                java.util.concurrent.ThreadPoolExecutor r2 = r5.mMyThreadPoolExecutor     // Catch: java.lang.Throwable -> L30
                if (r2 == 0) goto L2a
                r2.shutdown()     // Catch: java.lang.Throwable -> L30
            L2a:
                r5.mExecutor = r1     // Catch: java.lang.Throwable -> L30
                r5.mMyThreadPoolExecutor = r1     // Catch: java.lang.Throwable -> L30
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                return
            L30:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.cleanUp():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        void createMetadata() {
            /*
                r8 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = "fetchFonts result is not OK. ("
                java.lang.Object r1 = r8.mLock
                monitor-enter(r1)
                androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback r2 = r8.mCallback     // Catch: java.lang.Throwable -> Lab
                if (r2 != 0) goto L10
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lab
                return
            L10:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lab
                androidx.core.provider.FontsContractCompat$FontInfo r1 = r8.retrieveFontInfo()     // Catch: java.lang.Throwable -> L98
                int r2 = r1.getResultCode()     // Catch: java.lang.Throwable -> L98
                r3 = 2
                if (r2 != r3) goto L3b
                java.lang.Object r3 = r8.mLock     // Catch: java.lang.Throwable -> L98
                monitor-enter(r3)     // Catch: java.lang.Throwable -> L98
                androidx.emoji2.text.FontRequestEmojiCompatConfig$RetryPolicy r4 = r8.mRetryPolicy     // Catch: java.lang.Throwable -> L38
                if (r4 == 0) goto L36
                long r4 = r4.getRetryDelay()     // Catch: java.lang.Throwable -> L38
                r6 = 0
                int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r6 < 0) goto L36
                android.net.Uri r0 = r1.getUri()     // Catch: java.lang.Throwable -> L38
                r8.scheduleRetry(r0, r4)     // Catch: java.lang.Throwable -> L38
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
                return
            L36:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
                goto L3b
            L38:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L38
                throw r0     // Catch: java.lang.Throwable -> L98
            L3b:
                if (r2 != 0) goto L7f
                java.lang.String r0 = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"
                androidx.core.os.TraceCompat.beginSection(r0)     // Catch: java.lang.Throwable -> L7a
                androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper r0 = r8.mFontProviderHelper     // Catch: java.lang.Throwable -> L7a
                android.content.Context r2 = r8.mContext     // Catch: java.lang.Throwable -> L7a
                android.graphics.Typeface r0 = r0.buildTypeface(r2, r1)     // Catch: java.lang.Throwable -> L7a
                android.content.Context r2 = r8.mContext     // Catch: java.lang.Throwable -> L7a
                android.net.Uri r1 = r1.getUri()     // Catch: java.lang.Throwable -> L7a
                r3 = 0
                java.nio.ByteBuffer r1 = androidx.core.graphics.TypefaceCompatUtil.mmap(r2, r3, r1)     // Catch: java.lang.Throwable -> L7a
                if (r1 == 0) goto L72
                if (r0 == 0) goto L72
                androidx.emoji2.text.MetadataRepo r0 = androidx.emoji2.text.MetadataRepo.create(r0, r1)     // Catch: java.lang.Throwable -> L7a
                androidx.core.os.TraceCompat.endSection()     // Catch: java.lang.Throwable -> L98
                java.lang.Object r1 = r8.mLock     // Catch: java.lang.Throwable -> L98
                monitor-enter(r1)     // Catch: java.lang.Throwable -> L98
                androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback r2 = r8.mCallback     // Catch: java.lang.Throwable -> L6f
                if (r2 == 0) goto L6a
                r2.onLoaded(r0)     // Catch: java.lang.Throwable -> L6f
            L6a:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L6f
                r8.cleanUp()     // Catch: java.lang.Throwable -> L98
                goto La7
            L6f:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L6f
                throw r0     // Catch: java.lang.Throwable -> L98
            L72:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L7a
                java.lang.String r1 = "Unable to open file."
                r0.<init>(r1)     // Catch: java.lang.Throwable -> L7a
                throw r0     // Catch: java.lang.Throwable -> L7a
            L7a:
                r0 = move-exception
                androidx.core.os.TraceCompat.endSection()     // Catch: java.lang.Throwable -> L98
                throw r0     // Catch: java.lang.Throwable -> L98
            L7f:
                java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L98
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L98
                r3.<init>(r0)     // Catch: java.lang.Throwable -> L98
                java.lang.StringBuilder r0 = r3.append(r2)     // Catch: java.lang.Throwable -> L98
                java.lang.String r2 = ")"
                java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L98
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L98
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L98
                throw r1     // Catch: java.lang.Throwable -> L98
            L98:
                r0 = move-exception
                java.lang.Object r2 = r8.mLock
                monitor-enter(r2)
                androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback r1 = r8.mCallback     // Catch: java.lang.Throwable -> La8
                if (r1 == 0) goto La3
                r1.onFailed(r0)     // Catch: java.lang.Throwable -> La8
            La3:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> La8
                r8.cleanUp()
            La7:
                return
            La8:
                r0 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> La8
                throw r0
            Lab:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lab
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.createMetadata():void");
        }
    }

    public static class FontProviderHelper {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public FontProviderHelper() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontProviderHelper.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.core.provider.FontsContractCompat.FontFamilyResult fetchFonts(android.content.Context r2, androidx.core.provider.FontRequest r3) throws android.content.pm.PackageManager.NameNotFoundException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                androidx.core.provider.FontsContractCompat$FontFamilyResult r2 = androidx.core.provider.FontsContractCompat.fetchFonts(r2, r0, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontProviderHelper.fetchFonts(android.content.Context, androidx.core.provider.FontRequest):androidx.core.provider.FontsContractCompat$FontFamilyResult");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public android.graphics.Typeface buildTypeface(android.content.Context r3, androidx.core.provider.FontsContractCompat.FontInfo r4) throws android.content.pm.PackageManager.NameNotFoundException {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                androidx.core.provider.FontsContractCompat$FontInfo[] r0 = new androidx.core.provider.FontsContractCompat.FontInfo[r0]
                r1 = 0
                r0[r1] = r4
                r4 = 0
                android.graphics.Typeface r3 = androidx.core.provider.FontsContractCompat.buildTypeface(r3, r4, r0)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontProviderHelper.buildTypeface(android.content.Context, androidx.core.provider.FontsContractCompat$FontInfo):android.graphics.Typeface");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void registerObserver(android.content.Context r2, android.net.Uri r3, android.database.ContentObserver r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.content.ContentResolver r2 = r2.getContentResolver()
                r0 = 0
                r2.registerContentObserver(r3, r0, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontProviderHelper.registerObserver(android.content.Context, android.net.Uri, android.database.ContentObserver):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void unregisterObserver(android.content.Context r2, android.database.ContentObserver r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.content.ContentResolver r2 = r2.getContentResolver()
                r2.unregisterContentObserver(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontProviderHelper.unregisterObserver(android.content.Context, android.database.ContentObserver):void");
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
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper r0 = new androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper
            r0.<init>()
            androidx.emoji2.text.FontRequestEmojiCompatConfig.DEFAULT_FONTS_CONTRACT = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.FontRequestEmojiCompatConfig.<clinit>():void");
    }
}
