package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.MenuPresenter;

/* JADX INFO: loaded from: classes.dex */
class MenuDialogHelper implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, MenuPresenter.Callback {
    private AlertDialog mDialog;
    private MenuBuilder mMenu;
    ListMenuPresenter mPresenter;
    private MenuPresenter.Callback mPresenterCallback;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public MenuDialogHelper(androidx.appcompat.view.menu.MenuBuilder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            r1.mMenu = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.MenuDialogHelper.<init>(androidx.appcompat.view.menu.MenuBuilder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void show(android.os.IBinder r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.view.menu.MenuBuilder r0 = r5.mMenu
            androidx.appcompat.app.AlertDialog$Builder r1 = new androidx.appcompat.app.AlertDialog$Builder
            android.content.Context r2 = r0.getContext()
            r1.<init>(r2)
            androidx.appcompat.view.menu.ListMenuPresenter r2 = new androidx.appcompat.view.menu.ListMenuPresenter
            android.content.Context r3 = r1.getContext()
            int r4 = androidx.appcompat.R.layout.abc_list_menu_item_layout
            r2.<init>(r3, r4)
            r5.mPresenter = r2
            r2.setCallback(r5)
            androidx.appcompat.view.menu.MenuBuilder r2 = r5.mMenu
            androidx.appcompat.view.menu.ListMenuPresenter r3 = r5.mPresenter
            r2.addMenuPresenter(r3)
            androidx.appcompat.view.menu.ListMenuPresenter r2 = r5.mPresenter
            android.widget.ListAdapter r2 = r2.getAdapter()
            r1.setAdapter(r2, r5)
            android.view.View r2 = r0.getHeaderView()
            if (r2 == 0) goto L3a
            r1.setCustomTitle(r2)
            goto L49
        L3a:
            android.graphics.drawable.Drawable r2 = r0.getHeaderIcon()
            androidx.appcompat.app.AlertDialog$Builder r2 = r1.setIcon(r2)
            java.lang.CharSequence r0 = r0.getHeaderTitle()
            r2.setTitle(r0)
        L49:
            r1.setOnKeyListener(r5)
            androidx.appcompat.app.AlertDialog r0 = r1.create()
            r5.mDialog = r0
            r0.setOnDismissListener(r5)
            androidx.appcompat.app.AlertDialog r0 = r5.mDialog
            android.view.Window r0 = r0.getWindow()
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            r1 = 1003(0x3eb, float:1.406E-42)
            r0.type = r1
            if (r6 == 0) goto L67
            r0.token = r6
        L67:
            int r6 = r0.flags
            r1 = 131072(0x20000, float:1.83671E-40)
            r6 = r6 | r1
            r0.flags = r6
            androidx.appcompat.app.AlertDialog r6 = r5.mDialog
            r6.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.MenuDialogHelper.show(android.os.IBinder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(android.content.DialogInterface r3, int r4, android.view.KeyEvent r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 82
            if (r4 == r0) goto Lc
            r0 = 4
            if (r4 != r0) goto L60
        Lc:
            int r0 = r5.getAction()
            r1 = 1
            if (r0 != 0) goto L31
            int r0 = r5.getRepeatCount()
            if (r0 != 0) goto L31
            androidx.appcompat.app.AlertDialog r3 = r2.mDialog
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto L60
            android.view.View r3 = r3.getDecorView()
            if (r3 == 0) goto L60
            android.view.KeyEvent$DispatcherState r3 = r3.getKeyDispatcherState()
            if (r3 == 0) goto L60
            r3.startTracking(r5, r2)
            return r1
        L31:
            int r0 = r5.getAction()
            if (r0 != r1) goto L60
            boolean r0 = r5.isCanceled()
            if (r0 != 0) goto L60
            androidx.appcompat.app.AlertDialog r0 = r2.mDialog
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L60
            android.view.View r0 = r0.getDecorView()
            if (r0 == 0) goto L60
            android.view.KeyEvent$DispatcherState r0 = r0.getKeyDispatcherState()
            if (r0 == 0) goto L60
            boolean r0 = r0.isTracking(r5)
            if (r0 == 0) goto L60
            androidx.appcompat.view.menu.MenuBuilder r4 = r2.mMenu
            r4.close(r1)
            r3.dismiss()
            return r1
        L60:
            androidx.appcompat.view.menu.MenuBuilder r3 = r2.mMenu
            r0 = 0
            boolean r3 = r3.performShortcut(r4, r5, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.MenuDialogHelper.onKey(android.content.DialogInterface, int, android.view.KeyEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setPresenterCallback(androidx.appcompat.view.menu.MenuPresenter.Callback r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPresenterCallback = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.MenuDialogHelper.setPresenterCallback(androidx.appcompat.view.menu.MenuPresenter$Callback):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void dismiss() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.app.AlertDialog r0 = r1.mDialog
            if (r0 == 0) goto Lc
            r0.dismiss()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.MenuDialogHelper.dismiss():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(android.content.DialogInterface r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.view.menu.ListMenuPresenter r3 = r2.mPresenter
            androidx.appcompat.view.menu.MenuBuilder r0 = r2.mMenu
            r1 = 1
            r3.onCloseMenu(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.MenuDialogHelper.onDismiss(android.content.DialogInterface):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 != 0) goto Lb
            androidx.appcompat.view.menu.MenuBuilder r0 = r1.mMenu
            if (r2 != r0) goto Le
        Lb:
            r1.dismiss()
        Le:
            androidx.appcompat.view.menu.MenuPresenter$Callback r0 = r1.mPresenterCallback
            if (r0 == 0) goto L15
            r0.onCloseMenu(r2, r3)
        L15:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.MenuDialogHelper.onCloseMenu(androidx.appcompat.view.menu.MenuBuilder, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public boolean onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.view.menu.MenuPresenter$Callback r0 = r1.mPresenterCallback
            if (r0 == 0) goto Le
            boolean r2 = r0.onOpenSubMenu(r2)
            return r2
        Le:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.MenuDialogHelper.onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(android.content.DialogInterface r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.view.menu.MenuBuilder r2 = r1.mMenu
            androidx.appcompat.view.menu.ListMenuPresenter r0 = r1.mPresenter
            android.widget.ListAdapter r0 = r0.getAdapter()
            java.lang.Object r3 = r0.getItem(r3)
            androidx.appcompat.view.menu.MenuItemImpl r3 = (androidx.appcompat.view.menu.MenuItemImpl) r3
            r0 = 0
            r2.performItemAction(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.MenuDialogHelper.onClick(android.content.DialogInterface, int):void");
    }
}
