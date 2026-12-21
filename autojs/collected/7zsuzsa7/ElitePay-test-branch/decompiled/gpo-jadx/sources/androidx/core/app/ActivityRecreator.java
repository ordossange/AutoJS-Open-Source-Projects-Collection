package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class ActivityRecreator {
    private static final String LOG_TAG = "ActivityRecreator";
    protected static final Class<?> activityThreadClass;
    private static final Handler mainHandler;
    protected static final Field mainThreadField;
    protected static final Method performStopActivity2ParamsMethod;
    protected static final Method performStopActivity3ParamsMethod;
    protected static final Method requestRelaunchActivityMethod;
    protected static final Field tokenField;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private ActivityRecreator() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.<init>():void");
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
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            androidx.core.app.ActivityRecreator.mainHandler = r0
            java.lang.Class r0 = getActivityThreadClass()
            androidx.core.app.ActivityRecreator.activityThreadClass = r0
            java.lang.reflect.Field r1 = getMainThreadField()
            androidx.core.app.ActivityRecreator.mainThreadField = r1
            java.lang.reflect.Field r1 = getTokenField()
            androidx.core.app.ActivityRecreator.tokenField = r1
            java.lang.reflect.Method r1 = getPerformStopActivity3Params(r0)
            androidx.core.app.ActivityRecreator.performStopActivity3ParamsMethod = r1
            java.lang.reflect.Method r1 = getPerformStopActivity2Params(r0)
            androidx.core.app.ActivityRecreator.performStopActivity2ParamsMethod = r1
            java.lang.reflect.Method r0 = getRequestRelaunchActivityMethod(r0)
            androidx.core.app.ActivityRecreator.requestRelaunchActivityMethod = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static boolean recreate(android.app.Activity r15) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 1
            if (r0 < r1) goto L10
            r15.recreate()
            return r2
        L10:
            boolean r0 = needsRelaunchCall()
            r1 = 0
            if (r0 == 0) goto L1c
            java.lang.reflect.Method r0 = androidx.core.app.ActivityRecreator.requestRelaunchActivityMethod
            if (r0 != 0) goto L1c
            return r1
        L1c:
            java.lang.reflect.Method r0 = androidx.core.app.ActivityRecreator.performStopActivity2ParamsMethod
            if (r0 != 0) goto L25
            java.lang.reflect.Method r0 = androidx.core.app.ActivityRecreator.performStopActivity3ParamsMethod
            if (r0 != 0) goto L25
            return r1
        L25:
            java.lang.reflect.Field r0 = androidx.core.app.ActivityRecreator.tokenField     // Catch: java.lang.Throwable -> L89
            java.lang.Object r3 = r0.get(r15)     // Catch: java.lang.Throwable -> L89
            if (r3 != 0) goto L2e
            return r1
        L2e:
            java.lang.reflect.Field r0 = androidx.core.app.ActivityRecreator.mainThreadField     // Catch: java.lang.Throwable -> L89
            java.lang.Object r0 = r0.get(r15)     // Catch: java.lang.Throwable -> L89
            if (r0 != 0) goto L37
            return r1
        L37:
            android.app.Application r12 = r15.getApplication()     // Catch: java.lang.Throwable -> L89
            androidx.core.app.ActivityRecreator$LifecycleCheckCallbacks r13 = new androidx.core.app.ActivityRecreator$LifecycleCheckCallbacks     // Catch: java.lang.Throwable -> L89
            r13.<init>(r15)     // Catch: java.lang.Throwable -> L89
            r12.registerActivityLifecycleCallbacks(r13)     // Catch: java.lang.Throwable -> L89
            android.os.Handler r14 = androidx.core.app.ActivityRecreator.mainHandler     // Catch: java.lang.Throwable -> L89
            androidx.core.app.ActivityRecreator$1 r4 = new androidx.core.app.ActivityRecreator$1     // Catch: java.lang.Throwable -> L89
            r4.<init>(r13, r3)     // Catch: java.lang.Throwable -> L89
            r14.post(r4)     // Catch: java.lang.Throwable -> L89
            boolean r4 = needsRelaunchCall()     // Catch: java.lang.Throwable -> L7d
            if (r4 == 0) goto L71
            java.lang.reflect.Method r15 = androidx.core.app.ActivityRecreator.requestRelaunchActivityMethod     // Catch: java.lang.Throwable -> L7d
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L7d
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L7d
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L7d
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L7d
            r4 = 0
            r5 = 0
            r8 = 0
            r9 = 0
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5, r6, r7, r8, r9, r10, r11}     // Catch: java.lang.Throwable -> L7d
            r15.invoke(r0, r3)     // Catch: java.lang.Throwable -> L7d
            goto L74
        L71:
            r15.recreate()     // Catch: java.lang.Throwable -> L7d
        L74:
            androidx.core.app.ActivityRecreator$2 r15 = new androidx.core.app.ActivityRecreator$2     // Catch: java.lang.Throwable -> L89
            r15.<init>(r12, r13)     // Catch: java.lang.Throwable -> L89
            r14.post(r15)     // Catch: java.lang.Throwable -> L89
            return r2
        L7d:
            r15 = move-exception
            android.os.Handler r0 = androidx.core.app.ActivityRecreator.mainHandler     // Catch: java.lang.Throwable -> L89
            androidx.core.app.ActivityRecreator$2 r2 = new androidx.core.app.ActivityRecreator$2     // Catch: java.lang.Throwable -> L89
            r2.<init>(r12, r13)     // Catch: java.lang.Throwable -> L89
            r0.post(r2)     // Catch: java.lang.Throwable -> L89
            throw r15     // Catch: java.lang.Throwable -> L89
        L89:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.recreate(android.app.Activity):boolean");
    }

    private static final class LifecycleCheckCallbacks implements Application.ActivityLifecycleCallbacks {
        Object currentlyRecreatingToken;
        private Activity mActivity;
        private boolean mDestroyed;
        private final int mRecreatingHashCode;
        private boolean mStarted;
        private boolean mStopQueued;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(android.app.Activity r2, android.os.Bundle r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.LifecycleCheckCallbacks.onActivityCreated(android.app.Activity, android.os.Bundle):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(android.app.Activity r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.LifecycleCheckCallbacks.onActivityResumed(android.app.Activity):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(android.app.Activity r2, android.os.Bundle r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.LifecycleCheckCallbacks.onActivitySaveInstanceState(android.app.Activity, android.os.Bundle):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(android.app.Activity r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.LifecycleCheckCallbacks.onActivityStopped(android.app.Activity):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        LifecycleCheckCallbacks(android.app.Activity r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r0 = 0
                r1.mStarted = r0
                r1.mDestroyed = r0
                r1.mStopQueued = r0
                r1.mActivity = r2
                int r2 = r2.hashCode()
                r1.mRecreatingHashCode = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.LifecycleCheckCallbacks.<init>(android.app.Activity):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(android.app.Activity r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.app.Activity r0 = r1.mActivity
                if (r0 != r2) goto Lc
                r2 = 1
                r1.mStarted = r2
            Lc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.LifecycleCheckCallbacks.onActivityStarted(android.app.Activity):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(android.app.Activity r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.mDestroyed
                if (r0 == 0) goto L21
                boolean r0 = r2.mStopQueued
                if (r0 != 0) goto L21
                boolean r0 = r2.mStarted
                if (r0 != 0) goto L21
                java.lang.Object r0 = r2.currentlyRecreatingToken
                int r1 = r2.mRecreatingHashCode
                boolean r3 = androidx.core.app.ActivityRecreator.queueOnStopIfNecessary(r0, r1, r3)
                if (r3 == 0) goto L21
                r3 = 1
                r2.mStopQueued = r3
                r3 = 0
                r2.currentlyRecreatingToken = r3
            L21:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.LifecycleCheckCallbacks.onActivityPaused(android.app.Activity):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(android.app.Activity r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.app.Activity r0 = r1.mActivity
                if (r0 != r2) goto Lf
                r2 = 0
                r1.mActivity = r2
                r2 = 1
                r1.mDestroyed = r2
            Lf:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.LifecycleCheckCallbacks.onActivityDestroyed(android.app.Activity):void");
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
    protected static boolean queueOnStopIfNecessary(java.lang.Object r2, int r3, android.app.Activity r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            java.lang.reflect.Field r1 = androidx.core.app.ActivityRecreator.tokenField     // Catch: java.lang.Throwable -> L28
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L28
            if (r1 != r2) goto L27
            int r2 = r4.hashCode()     // Catch: java.lang.Throwable -> L28
            if (r2 == r3) goto L15
            goto L27
        L15:
            java.lang.reflect.Field r2 = androidx.core.app.ActivityRecreator.mainThreadField     // Catch: java.lang.Throwable -> L28
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Throwable -> L28
            android.os.Handler r3 = androidx.core.app.ActivityRecreator.mainHandler     // Catch: java.lang.Throwable -> L28
            androidx.core.app.ActivityRecreator$3 r4 = new androidx.core.app.ActivityRecreator$3     // Catch: java.lang.Throwable -> L28
            r4.<init>(r2, r1)     // Catch: java.lang.Throwable -> L28
            r3.postAtFrontOfQueue(r4)     // Catch: java.lang.Throwable -> L28
            r2 = 1
            return r2
        L27:
            return r0
        L28:
            r2 = move-exception
            java.lang.String r3 = "ActivityRecreator"
            java.lang.String r4 = "Exception while fetching field values"
            android.util.Log.e(r3, r4, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.queueOnStopIfNecessary(java.lang.Object, int, android.app.Activity):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.reflect.Method getPerformStopActivity3Params(java.lang.Class<?> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r6 != 0) goto L9
            return r0
        L9:
            java.lang.String r1 = "performStopActivity"
            r2 = 3
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L25
            java.lang.Class<android.os.IBinder> r3 = android.os.IBinder.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Throwable -> L25
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L25
            r4 = 1
            r2[r4] = r3     // Catch: java.lang.Throwable -> L25
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            r5 = 2
            r2[r5] = r3     // Catch: java.lang.Throwable -> L25
            java.lang.reflect.Method r6 = ucu082.y1W6L6.hAAsG3.f6ISi2(r6, r1, r2)     // Catch: java.lang.Throwable -> L25
            r6.setAccessible(r4)     // Catch: java.lang.Throwable -> L25
            return r6
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getPerformStopActivity3Params(java.lang.Class):java.lang.reflect.Method");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.reflect.Method getPerformStopActivity2Params(java.lang.Class<?> r5) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r5 != 0) goto L9
            return r0
        L9:
            java.lang.String r1 = "performStopActivity"
            r2 = 2
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L20
            java.lang.Class<android.os.IBinder> r3 = android.os.IBinder.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Throwable -> L20
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L20
            r4 = 1
            r2[r4] = r3     // Catch: java.lang.Throwable -> L20
            java.lang.reflect.Method r5 = ucu082.y1W6L6.hAAsG3.f6ISi2(r5, r1, r2)     // Catch: java.lang.Throwable -> L20
            r5.setAccessible(r4)     // Catch: java.lang.Throwable -> L20
            return r5
        L20:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getPerformStopActivity2Params(java.lang.Class):java.lang.reflect.Method");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean needsRelaunchCall() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 == r1) goto L14
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 27
            if (r0 != r1) goto L12
            goto L14
        L12:
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.needsRelaunchCall():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.reflect.Method getRequestRelaunchActivityMethod(java.lang.Class<?> r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = needsRelaunchCall()
            r1 = 0
            if (r0 == 0) goto L4b
            if (r6 != 0) goto Lf
            goto L4b
        Lf:
            java.lang.String r0 = "requestRelaunchActivity"
            r2 = 9
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L4b
            java.lang.Class<android.os.IBinder> r3 = android.os.IBinder.class
            r4 = 0
            r2[r4] = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.Class<java.util.List> r3 = java.util.List.class
            r4 = 1
            r2[r4] = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.Class<java.util.List> r3 = java.util.List.class
            r5 = 2
            r2[r5] = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L4b
            r5 = 3
            r2[r5] = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L4b
            r5 = 4
            r2[r5] = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.Class<android.content.res.Configuration> r3 = android.content.res.Configuration.class
            r5 = 5
            r2[r5] = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.Class<android.content.res.Configuration> r3 = android.content.res.Configuration.class
            r5 = 6
            r2[r5] = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L4b
            r5 = 7
            r2[r5] = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L4b
            r5 = 8
            r2[r5] = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.reflect.Method r6 = ucu082.y1W6L6.hAAsG3.f6ISi2(r6, r0, r2)     // Catch: java.lang.Throwable -> L4b
            r6.setAccessible(r4)     // Catch: java.lang.Throwable -> L4b
            return r6
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getRequestRelaunchActivityMethod(java.lang.Class):java.lang.reflect.Method");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.reflect.Field getMainThreadField() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "mMainThread"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)     // Catch: java.lang.Throwable -> L12
            r1 = 1
            r0.setAccessible(r1)     // Catch: java.lang.Throwable -> L12
            return r0
        L12:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getMainThreadField():java.lang.reflect.Field");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.reflect.Field getTokenField() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "mToken"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)     // Catch: java.lang.Throwable -> L12
            r1 = 1
            r0.setAccessible(r1)     // Catch: java.lang.Throwable -> L12
            return r0
        L12:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getTokenField():java.lang.reflect.Field");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static java.lang.Class<?> getActivityThreadClass() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "android.app.ActivityThread"
            java.lang.Class r0 = ucu082.hLCCf3.fsTFw1.uHXDQ6(r0)     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.ActivityRecreator.getActivityThreadClass():java.lang.Class");
    }
}
