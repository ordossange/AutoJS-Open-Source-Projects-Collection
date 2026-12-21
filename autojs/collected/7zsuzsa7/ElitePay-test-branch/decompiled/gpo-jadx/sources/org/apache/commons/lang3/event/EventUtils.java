package org.apache.commons.lang3.event;

import java.lang.reflect.InvocationHandler;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class EventUtils {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public EventUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.event.EventUtils.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <L> void addEventListener(java.lang.Object r5, java.lang.Class<L> r6, L r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "."
            java.lang.String r1 = " method which takes a parameter of type "
            java.lang.String r2 = "Class "
            java.lang.String r3 = "add"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.IllegalAccessException -> L33 java.lang.NoSuchMethodException -> L6c
            r4.<init>(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.IllegalAccessException -> L33 java.lang.NoSuchMethodException -> L6c
            java.lang.String r3 = r6.getSimpleName()     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.IllegalAccessException -> L33 java.lang.NoSuchMethodException -> L6c
            java.lang.StringBuilder r3 = r4.append(r3)     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.IllegalAccessException -> L33 java.lang.NoSuchMethodException -> L6c
            java.lang.String r3 = r3.toString()     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.IllegalAccessException -> L33 java.lang.NoSuchMethodException -> L6c
            java.lang.Object[] r7 = new java.lang.Object[]{r7}     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.IllegalAccessException -> L33 java.lang.NoSuchMethodException -> L6c
            org.apache.commons.lang3.reflect.MethodUtils.invokeMethod(r5, r3, r7)     // Catch: java.lang.reflect.InvocationTargetException -> L26 java.lang.IllegalAccessException -> L33 java.lang.NoSuchMethodException -> L6c
            return
        L26:
            r5 = move-exception
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = "Unable to add listener."
            java.lang.Throwable r5 = r5.getCause()
            r6.<init>(r7, r5)
            throw r6
        L33:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r5 = r3.append(r5)
            java.lang.String r2 = " does not have an accessible add"
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r2 = r6.getSimpleName()
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r6 = r6.getName()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r7.<init>(r5)
            throw r7
        L6c:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r5 = r3.append(r5)
            java.lang.String r2 = " does not have a public add"
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r2 = r6.getSimpleName()
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r6 = r6.getName()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r7.<init>(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.event.EventUtils.addEventListener(java.lang.Object, java.lang.Class, java.lang.Object):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static <L> void bindEventsToMethod(java.lang.Object r3, java.lang.String r4, java.lang.Object r5, java.lang.Class<L> r6, java.lang.String... r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = r3.getClass()
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r1 = 1
            java.lang.Class[] r1 = new java.lang.Class[r1]
            r2 = 0
            r1[r2] = r6
            org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler r2 = new org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler
            r2.<init>(r3, r4, r7)
            java.lang.Object r3 = java.lang.reflect.Proxy.newProxyInstance(r0, r1, r2)
            java.lang.Object r3 = r6.cast(r3)
            addEventListener(r5, r6, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.event.EventUtils.bindEventsToMethod(java.lang.Object, java.lang.String, java.lang.Object, java.lang.Class, java.lang.String[]):void");
    }

    private static class EventBindingInvocationHandler implements InvocationHandler {
        private final Set<String> eventTypes;
        private final String methodName;
        private final Object target;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        EventBindingInvocationHandler(java.lang.Object r2, java.lang.String r3, java.lang.String[] r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.target = r2
                r1.methodName = r3
                java.util.HashSet r2 = new java.util.HashSet
                java.util.List r3 = java.util.Arrays.asList(r4)
                r2.<init>(r3)
                r1.eventTypes = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.event.EventUtils.EventBindingInvocationHandler.<init>(java.lang.Object, java.lang.String, java.lang.String[]):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object r2, java.lang.reflect.Method r3, java.lang.Object[] r4) throws java.lang.Throwable {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.Set<java.lang.String> r2 = r1.eventTypes
                boolean r2 = r2.isEmpty()
                if (r2 != 0) goto L1c
                java.util.Set<java.lang.String> r2 = r1.eventTypes
                java.lang.String r0 = r3.getName()
                boolean r2 = r2.contains(r0)
                if (r2 == 0) goto L1a
                goto L1c
            L1a:
                r2 = 0
                return r2
            L1c:
                boolean r2 = r1.hasMatchingParametersMethod(r3)
                if (r2 == 0) goto L2b
                java.lang.Object r2 = r1.target
                java.lang.String r3 = r1.methodName
                java.lang.Object r2 = org.apache.commons.lang3.reflect.MethodUtils.invokeMethod(r2, r3, r4)
                return r2
            L2b:
                java.lang.Object r2 = r1.target
                java.lang.String r3 = r1.methodName
                java.lang.Object r2 = org.apache.commons.lang3.reflect.MethodUtils.invokeMethod(r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.event.EventUtils.EventBindingInvocationHandler.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private boolean hasMatchingParametersMethod(java.lang.reflect.Method r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r0 = r2.target
                java.lang.Class r0 = r0.getClass()
                java.lang.String r1 = r2.methodName
                java.lang.Class[] r3 = r3.getParameterTypes()
                java.lang.reflect.Method r3 = org.apache.commons.lang3.reflect.MethodUtils.getAccessibleMethod(r0, r1, r3)
                if (r3 == 0) goto L19
                r3 = 1
                goto L1a
            L19:
                r3 = 0
            L1a:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.event.EventUtils.EventBindingInvocationHandler.hasMatchingParametersMethod(java.lang.reflect.Method):boolean");
        }
    }
}
