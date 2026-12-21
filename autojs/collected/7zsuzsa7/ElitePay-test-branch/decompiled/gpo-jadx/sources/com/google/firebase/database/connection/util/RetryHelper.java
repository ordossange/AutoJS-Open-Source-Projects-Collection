package com.google.firebase.database.connection.util;

import com.google.firebase.database.logging.LogWrapper;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public class RetryHelper {
    private long currentRetryDelay;
    private final ScheduledExecutorService executorService;
    private final double jitterFactor;
    private boolean lastWasSuccess;
    private final LogWrapper logger;
    private final long maxRetryDelay;
    private final long minRetryDelayAfterFailure;
    private final Random random;
    private final double retryExponent;
    private ScheduledFuture<?> scheduledRetry;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* synthetic */ RetryHelper(java.util.concurrent.ScheduledExecutorService r2, com.google.firebase.database.logging.LogWrapper r3, long r4, long r6, double r8, double r10, com.google.firebase.database.connection.util.RetryHelper.AnonymousClass1 r12) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4, r6, r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.<init>(java.util.concurrent.ScheduledExecutorService, com.google.firebase.database.logging.LogWrapper, long, long, double, double, com.google.firebase.database.connection.util.RetryHelper$1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.concurrent.ScheduledFuture access$002(com.google.firebase.database.connection.util.RetryHelper r1, java.util.concurrent.ScheduledFuture r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.scheduledRetry = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.access$002(com.google.firebase.database.connection.util.RetryHelper, java.util.concurrent.ScheduledFuture):java.util.concurrent.ScheduledFuture");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private RetryHelper(java.util.concurrent.ScheduledExecutorService r2, com.google.firebase.database.logging.LogWrapper r3, long r4, long r6, double r8, double r10) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            r1.random = r0
            r0 = 1
            r1.lastWasSuccess = r0
            r1.executorService = r2
            r1.logger = r3
            r1.minRetryDelayAfterFailure = r4
            r1.maxRetryDelay = r6
            r1.retryExponent = r8
            r1.jitterFactor = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.<init>(java.util.concurrent.ScheduledExecutorService, com.google.firebase.database.logging.LogWrapper, long, long, double, double):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void retry(java.lang.Runnable r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            com.google.firebase.database.connection.util.RetryHelper$1 r0 = new com.google.firebase.database.connection.util.RetryHelper$1
            r0.<init>(r10, r11)
            java.util.concurrent.ScheduledFuture<?> r11 = r10.scheduledRetry
            r1 = 0
            if (r11 == 0) goto L20
            com.google.firebase.database.logging.LogWrapper r11 = r10.logger
            java.lang.String r2 = "Cancelling previous scheduled retry"
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r11.debug(r2, r3)
            java.util.concurrent.ScheduledFuture<?> r11 = r10.scheduledRetry
            r11.cancel(r1)
            r11 = 0
            r10.scheduledRetry = r11
        L20:
            boolean r11 = r10.lastWasSuccess
            r2 = 0
            if (r11 == 0) goto L27
            goto L53
        L27:
            long r4 = r10.currentRetryDelay
            int r11 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r11 != 0) goto L32
            long r2 = r10.minRetryDelayAfterFailure
            r10.currentRetryDelay = r2
            goto L3f
        L32:
            double r2 = (double) r4
            double r4 = r10.retryExponent
            double r2 = r2 * r4
            long r2 = (long) r2
            long r4 = r10.maxRetryDelay
            long r2 = java.lang.Math.min(r2, r4)
            r10.currentRetryDelay = r2
        L3f:
            double r2 = r10.jitterFactor
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r2
            long r6 = r10.currentRetryDelay
            double r8 = (double) r6
            double r4 = r4 * r8
            double r6 = (double) r6
            double r2 = r2 * r6
            java.util.Random r11 = r10.random
            double r6 = r11.nextDouble()
            double r2 = r2 * r6
            double r4 = r4 + r2
            long r2 = (long) r4
        L53:
            r10.lastWasSuccess = r1
            com.google.firebase.database.logging.LogWrapper r11 = r10.logger
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r4 = "Scheduling retry in %dms"
            r11.debug(r4, r1)
            java.util.concurrent.ScheduledExecutorService r11 = r10.executorService
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.ScheduledFuture r11 = r11.schedule(r0, r2, r1)
            r10.scheduledRetry = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.retry(java.lang.Runnable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void signalSuccess() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r2.lastWasSuccess = r0
            r0 = 0
            r2.currentRetryDelay = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.signalSuccess():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMaxDelay() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.maxRetryDelay
            r2.currentRetryDelay = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.setMaxDelay():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void cancel() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.concurrent.ScheduledFuture<?> r0 = r4.scheduledRetry
            r1 = 0
            if (r0 == 0) goto L1c
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            java.lang.String r2 = "Cancelling existing retry attempt"
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.debug(r2, r3)
            java.util.concurrent.ScheduledFuture<?> r0 = r4.scheduledRetry
            r0.cancel(r1)
            r0 = 0
            r4.scheduledRetry = r0
            goto L25
        L1c:
            com.google.firebase.database.logging.LogWrapper r0 = r4.logger
            java.lang.String r2 = "No existing retry attempt to cancel"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.debug(r2, r1)
        L25:
            r0 = 0
            r4.currentRetryDelay = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.cancel():void");
    }

    public static class Builder {
        private double jitterFactor;
        private final LogWrapper logger;
        private long minRetryDelayAfterFailure;
        private double retryExponent;
        private long retryMaxDelay;
        private final ScheduledExecutorService service;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Builder(java.util.concurrent.ScheduledExecutorService r3, com.google.firebase.database.logging.Logger r4, java.lang.String r5) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.<init>()
                r0 = 1000(0x3e8, double:4.94E-321)
                r2.minRetryDelayAfterFailure = r0
                r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                r2.jitterFactor = r0
                r0 = 30000(0x7530, double:1.4822E-319)
                r2.retryMaxDelay = r0
                r0 = 4608533498688228557(0x3ff4cccccccccccd, double:1.3)
                r2.retryExponent = r0
                r2.service = r3
                com.google.firebase.database.logging.LogWrapper r3 = new com.google.firebase.database.logging.LogWrapper
                r3.<init>(r4, r5)
                r2.logger = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.Builder.<init>(java.util.concurrent.ScheduledExecutorService, com.google.firebase.database.logging.Logger, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.connection.util.RetryHelper.Builder withMinDelayAfterFailure(long r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.minRetryDelayAfterFailure = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.Builder.withMinDelayAfterFailure(long):com.google.firebase.database.connection.util.RetryHelper$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.connection.util.RetryHelper.Builder withMaxDelay(long r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.retryMaxDelay = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.Builder.withMaxDelay(long):com.google.firebase.database.connection.util.RetryHelper$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.connection.util.RetryHelper.Builder withRetryExponent(double r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.retryExponent = r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.Builder.withRetryExponent(double):com.google.firebase.database.connection.util.RetryHelper$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.connection.util.RetryHelper.Builder withJitterFactor(double r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 < 0) goto L14
                r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 > 0) goto L14
                r3.jitterFactor = r4
                return r3
            L14:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Argument out of range: "
                r1.<init>(r2)
                java.lang.StringBuilder r4 = r1.append(r4)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.Builder.withJitterFactor(double):com.google.firebase.database.connection.util.RetryHelper$Builder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public com.google.firebase.database.connection.util.RetryHelper build() {
            /*
                r13 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                com.google.firebase.database.connection.util.RetryHelper r12 = new com.google.firebase.database.connection.util.RetryHelper
                java.util.concurrent.ScheduledExecutorService r1 = r13.service
                com.google.firebase.database.logging.LogWrapper r2 = r13.logger
                long r3 = r13.minRetryDelayAfterFailure
                long r5 = r13.retryMaxDelay
                double r7 = r13.retryExponent
                double r9 = r13.jitterFactor
                r11 = 0
                r0 = r12
                r0.<init>(r1, r2, r3, r5, r7, r9, r11)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.database.connection.util.RetryHelper.Builder.build():com.google.firebase.database.connection.util.RetryHelper");
        }
    }
}
