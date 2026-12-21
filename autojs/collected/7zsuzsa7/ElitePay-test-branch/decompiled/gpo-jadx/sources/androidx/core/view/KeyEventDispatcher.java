package androidx.core.view;

import android.view.KeyEvent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class KeyEventDispatcher {
    private static boolean sActionBarFieldsFetched;
    private static Method sActionBarOnMenuKeyMethod;
    private static boolean sDialogFieldsFetched;
    private static Field sDialogKeyListenerField;

    public interface Component {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.KeyEventDispatcher.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private KeyEventDispatcher() {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.KeyEventDispatcher.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean dispatchBeforeHierarchy(android.view.View r1, android.view.KeyEvent r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeHierarchy(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.KeyEventDispatcher.dispatchBeforeHierarchy(android.view.View, android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static boolean dispatchKeyEvent(androidx.core.view.KeyEventDispatcher.Component r3, android.view.View r4, android.view.Window.Callback r5, android.view.KeyEvent r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r3 != 0) goto L9
            return r0
        L9:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L14
            boolean r3 = r3.superDispatchKeyEvent(r6)
            return r3
        L14:
            boolean r1 = r5 instanceof android.app.Activity
            if (r1 == 0) goto L1f
            android.app.Activity r5 = (android.app.Activity) r5
            boolean r3 = activitySuperDispatchKeyEventPre28(r5, r6)
            return r3
        L1f:
            boolean r1 = r5 instanceof android.app.Dialog
            if (r1 == 0) goto L2a
            android.app.Dialog r5 = (android.app.Dialog) r5
            boolean r3 = dialogSuperDispatchKeyEventPre28(r5, r6)
            return r3
        L2a:
            if (r4 == 0) goto L32
            boolean r4 = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(r4, r6)
            if (r4 != 0) goto L38
        L32:
            boolean r3 = r3.superDispatchKeyEvent(r6)
            if (r3 == 0) goto L39
        L38:
            r0 = 1
        L39:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.KeyEventDispatcher.dispatchKeyEvent(androidx.core.view.KeyEventDispatcher$Component, android.view.View, android.view.Window$Callback, android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean actionBarOnMenuKeyEventPre28(android.app.ActionBar r6, android.view.KeyEvent r7) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.core.view.KeyEventDispatcher.sActionBarFieldsFetched
            r1 = 0
            if (r0 != 0) goto L1f
            r0 = 1
            java.lang.Class r2 = r6.getClass()     // Catch: java.lang.NoSuchMethodException -> L1d
            java.lang.String r3 = "onMenuKeyEvent"
            java.lang.Class[] r4 = new java.lang.Class[r0]     // Catch: java.lang.NoSuchMethodException -> L1d
            java.lang.Class<android.view.KeyEvent> r5 = android.view.KeyEvent.class
            r4[r1] = r5     // Catch: java.lang.NoSuchMethodException -> L1d
            java.lang.reflect.Method r2 = ucu082.y1W6L6.hAAsG3.getMethod(r2, r3, r4)     // Catch: java.lang.NoSuchMethodException -> L1d
            androidx.core.view.KeyEventDispatcher.sActionBarOnMenuKeyMethod = r2     // Catch: java.lang.NoSuchMethodException -> L1d
        L1d:
            androidx.core.view.KeyEventDispatcher.sActionBarFieldsFetched = r0
        L1f:
            java.lang.reflect.Method r0 = androidx.core.view.KeyEventDispatcher.sActionBarOnMenuKeyMethod
            if (r0 == 0) goto L35
            java.lang.Object[] r7 = new java.lang.Object[]{r7}     // Catch: java.lang.Throwable -> L35
            java.lang.Object r6 = r0.invoke(r6, r7)     // Catch: java.lang.Throwable -> L35
            if (r6 != 0) goto L2e
            return r1
        L2e:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L35
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L35
            return r6
        L35:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.KeyEventDispatcher.actionBarOnMenuKeyEventPre28(android.app.ActionBar, android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean activitySuperDispatchKeyEventPre28(android.app.Activity r5, android.view.KeyEvent r6) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r5.onUserInteraction()
            android.view.Window r0 = r5.getWindow()
            r1 = 8
            boolean r1 = r0.hasFeature(r1)
            r2 = 1
            if (r1 == 0) goto L2a
            android.app.ActionBar r1 = r5.getActionBar()
            int r3 = r6.getKeyCode()
            r4 = 82
            if (r3 != r4) goto L2a
            if (r1 == 0) goto L2a
            boolean r1 = actionBarOnMenuKeyEventPre28(r1, r6)
            if (r1 == 0) goto L2a
            return r2
        L2a:
            boolean r1 = r0.superDispatchKeyEvent(r6)
            if (r1 == 0) goto L31
            return r2
        L31:
            android.view.View r0 = r0.getDecorView()
            boolean r1 = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(r0, r6)
            if (r1 == 0) goto L3c
            return r2
        L3c:
            if (r0 == 0) goto L43
            android.view.KeyEvent$DispatcherState r0 = r0.getKeyDispatcherState()
            goto L44
        L43:
            r0 = 0
        L44:
            boolean r5 = r6.dispatch(r5, r0, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.KeyEventDispatcher.activitySuperDispatchKeyEventPre28(android.app.Activity, android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static android.content.DialogInterface.OnKeyListener getDialogKeyListenerPre28(android.app.Dialog r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = androidx.core.view.KeyEventDispatcher.sDialogFieldsFetched
            if (r0 != 0) goto L19
            r0 = 1
            java.lang.Class<android.app.Dialog> r1 = android.app.Dialog.class
            java.lang.String r2 = "mOnKeyListener"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.NoSuchFieldException -> L17
            androidx.core.view.KeyEventDispatcher.sDialogKeyListenerField = r1     // Catch: java.lang.NoSuchFieldException -> L17
            r1.setAccessible(r0)     // Catch: java.lang.NoSuchFieldException -> L17
        L17:
            androidx.core.view.KeyEventDispatcher.sDialogFieldsFetched = r0
        L19:
            java.lang.reflect.Field r0 = androidx.core.view.KeyEventDispatcher.sDialogKeyListenerField
            if (r0 == 0) goto L24
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.IllegalAccessException -> L24
            android.content.DialogInterface$OnKeyListener r3 = (android.content.DialogInterface.OnKeyListener) r3     // Catch: java.lang.IllegalAccessException -> L24
            return r3
        L24:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.KeyEventDispatcher.getDialogKeyListenerPre28(android.app.Dialog):android.content.DialogInterface$OnKeyListener");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private static boolean dialogSuperDispatchKeyEventPre28(android.app.Dialog r3, android.view.KeyEvent r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.DialogInterface$OnKeyListener r0 = getDialogKeyListenerPre28(r3)
            r1 = 1
            if (r0 == 0) goto L17
            int r2 = r4.getKeyCode()
            boolean r0 = r0.onKey(r3, r2, r4)
            if (r0 == 0) goto L17
            return r1
        L17:
            android.view.Window r0 = r3.getWindow()
            boolean r2 = r0.superDispatchKeyEvent(r4)
            if (r2 == 0) goto L22
            return r1
        L22:
            android.view.View r0 = r0.getDecorView()
            boolean r2 = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(r0, r4)
            if (r2 == 0) goto L2d
            return r1
        L2d:
            if (r0 == 0) goto L34
            android.view.KeyEvent$DispatcherState r0 = r0.getKeyDispatcherState()
            goto L35
        L34:
            r0 = 0
        L35:
            boolean r3 = r4.dispatch(r3, r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.KeyEventDispatcher.dialogSuperDispatchKeyEventPre28(android.app.Dialog, android.view.KeyEvent):boolean");
    }
}
