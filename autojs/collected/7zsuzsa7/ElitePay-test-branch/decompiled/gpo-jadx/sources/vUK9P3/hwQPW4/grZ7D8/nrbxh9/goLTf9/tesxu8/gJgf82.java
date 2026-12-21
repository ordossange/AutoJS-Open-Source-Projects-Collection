package vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8;

import android.view.GestureDetector;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;

/* JADX INFO: loaded from: classes.dex */
public abstract class gJgf82 implements RecyclerView.OnItemTouchListener {
    public static String TAG;
    protected zvvOD1 baseQuickAdapter;
    private GestureDetectorCompat mGestureDetector;
    private boolean mIsPrepressed;
    private boolean mIsShowPress;
    private View mPressedView;
    private RecyclerView recyclerView;

    private class x7H612 implements GestureDetector.OnGestureListener {
        private RecyclerView recyclerView;
        final /* synthetic */ gJgf82 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        x7H612(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r2, androidx.recyclerview.widget.RecyclerView r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.this$0 = r2
                r1.<init>()
                r1.recyclerView = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.x7H612.<init>(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82, androidx.recyclerview.widget.RecyclerView):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void vClWp4(android.view.View r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r4 == 0) goto L11
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82$x7H612$1 r0 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82$x7H612$1
                r0.<init>(r3, r4)
                r1 = 50
                r4.postDelayed(r0, r1)
            L11:
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r4 = r3.this$0
                r0 = 0
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$002(r4, r0)
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r4 = r3.this$0
                r0 = 0
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$102(r4, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.x7H612.vClWp4(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(android.view.MotionEvent r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r0 = r3.this$0
                r1 = 1
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$002(r0, r1)
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r0 = r3.this$0
                androidx.recyclerview.widget.RecyclerView r1 = r3.recyclerView
                float r2 = r4.getX()
                float r4 = r4.getY()
                android.view.View r4 = r1.findChildViewUnder(r2, r4)
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$102(r0, r4)
                r4 = 0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.x7H612.onDown(android.view.MotionEvent):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(android.view.MotionEvent r2, android.view.MotionEvent r3, float r4, float r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.x7H612.onFling(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(android.view.MotionEvent r10) {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.x7H612.onLongPress(android.view.MotionEvent):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(android.view.MotionEvent r2, android.view.MotionEvent r3, float r4, float r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.x7H612.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(android.view.MotionEvent r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r2 = r1.this$0
                boolean r2 = vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$000(r2)
                if (r2 == 0) goto L1b
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r2 = r1.this$0
                android.view.View r2 = vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$100(r2)
                if (r2 == 0) goto L1b
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r2 = r1.this$0
                r0 = 1
                vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$202(r2, r0)
            L1b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.x7H612.onShowPress(android.view.MotionEvent):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(android.view.MotionEvent r11) {
            /*
                Method dump skipped, instruction units count: 301
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.x7H612.onSingleTapUp(android.view.MotionEvent):boolean");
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
            r1 = 0
            java.lang.String r0 = "nKn"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.TAG = r0
            goto Le
        La:
            r0 = 1
            if (r0 == 0) goto La
            goto Le
        Le:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public gJgf82() {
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
            r1.mIsPrepressed = r0
            r1.mIsShowPress = r0
            r0 = 0
            r1.mPressedView = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$000(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.mIsPrepressed
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$000(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$002(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIsPrepressed = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$002(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.view.View access$100(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r1 = r1.mPressedView
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$100(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.view.View access$102(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r1, android.view.View r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mPressedView = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$102(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82, android.view.View):android.view.View");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$202(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIsShowPress = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$202(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ boolean access$300(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r1, int r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r1 = r1.pfm5f9(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$300(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$400(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82 r1, android.view.MotionEvent r2, android.view.View r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.kviwa4(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.access$400(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82, android.view.MotionEvent, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean iuL5H7(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1365(0x555, float:1.913E-42)
            if (r2 == r0) goto L18
            r0 = 273(0x111, float:3.83E-43)
            if (r2 == r0) goto L18
            r0 = 819(0x333, float:1.148E-42)
            if (r2 == r0) goto L18
            r0 = 546(0x222, float:7.65E-43)
            if (r2 != r0) goto L16
            goto L18
        L16:
            r2 = 0
            goto L19
        L18:
            r2 = 1
        L19:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.iuL5H7(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void kviwa4(android.view.MotionEvent r3, android.view.View r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r4 == 0) goto L21
            android.graphics.drawable.Drawable r0 = r4.getBackground()
            if (r0 == 0) goto L21
            android.graphics.drawable.Drawable r0 = r4.getBackground()
            float r1 = r3.getRawX()
            float r3 = r3.getY()
            float r4 = r4.getY()
            float r3 = r3 - r4
            r0.setHotspot(r1, r3)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.kviwa4(android.view.MotionEvent, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean pfm5f9(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r0 = r2.baseQuickAdapter
            r1 = 0
            if (r0 != 0) goto L18
            androidx.recyclerview.widget.RecyclerView r0 = r2.recyclerView
            if (r0 == 0) goto L17
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r0 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1) r0
            r2.baseQuickAdapter = r0
            goto L18
        L17:
            return r1
        L18:
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r0 = r2.baseQuickAdapter
            int r3 = r0.getItemViewType(r3)
            r0 = 1365(0x555, float:1.913E-42)
            if (r3 == r0) goto L2e
            r0 = 273(0x111, float:3.83E-43)
            if (r3 == r0) goto L2e
            r0 = 819(0x333, float:1.148E-42)
            if (r3 == r0) goto L2e
            r0 = 546(0x222, float:7.65E-43)
            if (r3 != r0) goto L2f
        L2e:
            r1 = 1
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.pfm5f9(int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean inRangeOfView(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2
            int[] r0 = new int[r0]
            r1 = 0
            if (r7 == 0) goto L4a
            boolean r2 = r7.isShown()
            if (r2 != 0) goto L12
            goto L4a
        L12:
            r7.getLocationOnScreen(r0)
            r2 = r0[r1]
            r3 = 1
            r0 = r0[r3]
            float r4 = r8.getRawX()
            float r5 = (float) r2
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L4a
            float r4 = r8.getRawX()
            int r5 = r7.getWidth()
            int r2 = r2 + r5
            float r2 = (float) r2
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L4a
            float r2 = r8.getRawY()
            float r4 = (float) r0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L4a
            float r8 = r8.getRawY()
            int r7 = r7.getHeight()
            int r0 = r0 + r7
            float r7 = (float) r0
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 <= 0) goto L49
            goto L4a
        L49:
            return r3
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.inRangeOfView(android.view.View, android.view.MotionEvent):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r3.recyclerView
            if (r0 != 0) goto L28
            r3.recyclerView = r4
            androidx.recyclerview.widget.RecyclerView$Adapter r4 = r4.getAdapter()
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r4 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1) r4
            r3.baseQuickAdapter = r4
            androidx.core.view.GestureDetectorCompat r4 = new androidx.core.view.GestureDetectorCompat
            androidx.recyclerview.widget.RecyclerView r0 = r3.recyclerView
            android.content.Context r0 = r0.getContext()
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82$x7H612 r1 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82$x7H612
            androidx.recyclerview.widget.RecyclerView r2 = r3.recyclerView
            r1.<init>(r3, r2)
            r4.<init>(r0, r1)
            r3.mGestureDetector = r4
            goto L48
        L28:
            if (r0 == r4) goto L48
            r3.recyclerView = r4
            androidx.recyclerview.widget.RecyclerView$Adapter r4 = r4.getAdapter()
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r4 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1) r4
            r3.baseQuickAdapter = r4
            androidx.core.view.GestureDetectorCompat r4 = new androidx.core.view.GestureDetectorCompat
            androidx.recyclerview.widget.RecyclerView r0 = r3.recyclerView
            android.content.Context r0 = r0.getContext()
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82$x7H612 r1 = new vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82$x7H612
            androidx.recyclerview.widget.RecyclerView r2 = r3.recyclerView
            r1.<init>(r3, r2)
            r4.<init>(r0, r1)
            r3.mGestureDetector = r4
        L48:
            androidx.core.view.GestureDetectorCompat r4 = r3.mGestureDetector
            boolean r4 = r4.onTouchEvent(r5)
            r0 = 0
            if (r4 != 0) goto L7d
            int r4 = r5.getActionMasked()
            r5 = 1
            if (r4 != r5) goto L7d
            boolean r4 = r3.mIsShowPress
            if (r4 == 0) goto L7d
            android.view.View r4 = r3.mPressedView
            if (r4 == 0) goto L79
            androidx.recyclerview.widget.RecyclerView r5 = r3.recyclerView
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r5.getChildViewHolder(r4)
            vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88 r4 = (vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.mXlE88) r4
            if (r4 == 0) goto L74
            int r4 = r4.getItemViewType()
            boolean r4 = r3.iuL5H7(r4)
            if (r4 != 0) goto L79
        L74:
            android.view.View r4 = r3.mPressedView
            r4.setPressed(r0)
        L79:
            r3.mIsShowPress = r0
            r3.mIsPrepressed = r0
        L7d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    public abstract void onItemChildClick(zvvOD1 zvvod1, View view, int i);

    public abstract void onItemChildLongClick(zvvOD1 zvvod1, View view, int i);

    public abstract void onItemClick(zvvOD1 zvvod1, View view, int i);

    public abstract void onItemLongClick(zvvOD1 zvvod1, View view, int i);

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.onRequestDisallowInterceptTouchEvent(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(androidx.recyclerview.widget.RecyclerView r2, android.view.MotionEvent r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.view.GestureDetectorCompat r2 = r1.mGestureDetector
            r2.onTouchEvent(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.tesxu8.gJgf82.onTouchEvent(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):void");
    }
}
