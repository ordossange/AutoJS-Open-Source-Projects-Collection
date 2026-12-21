package vUK9P3.jdgkU8.nBQvf8;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import android.widget.ListView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
class xseR50 extends ListView {
    final q0f2m1 _adapter;
    final int _childSize;
    HashMap<String, Integer> _colors;
    private Context _context;
    h1tAl3 _onYearSelectedListener;
    final int _viewSize;

    public interface h1tAl3 {
        void onYearChanged(xseR50 xser50, int i);
    }

    private class q0f2m1 extends BaseAdapter {
        private final int ITEM_LAYOUT;
        private int __activatedYear;
        private int __count;
        private final LayoutInflater __inflater;
        private int __maxYear;
        private int __minYear;
        final /* synthetic */ xseR50 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public q0f2m1(vUK9P3.jdgkU8.nBQvf8.xseR50 r2, android.content.Context r3) {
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
                int r2 = vUK9P3.cpB543.d5rQB1.cKKzh4.R.layout.year_label_text_view
                r1.ITEM_LAYOUT = r2
                android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r3)
                r1.__inflater = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.<init>(vUK9P3.jdgkU8.nBQvf8.xseR50, android.content.Context):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.areAllItemsEnabled():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.Adapter
        public int getCount() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.__count
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.getCount():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.Adapter
        public java.lang.Integer getItem(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r2 = r1.getYearForPosition(r2)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.getItem(int):java.lang.Integer");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.Adapter
        public /* bridge */ /* synthetic */ java.lang.Object getItem(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Integer r2 = r1.getItem(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.getItem(int):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r3 = r2.getYearForPosition(r3)
                long r0 = (long) r3
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.getItemId(int):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.getItemViewType(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getPositionForYear(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.__minYear
                int r2 = r2 - r0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.getPositionForYear(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.Adapter
        public android.view.View getView(int r5, android.view.View r6, android.view.ViewGroup r7) {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                r1 = 0
                if (r6 != 0) goto Lb
                r2 = r0
                goto Lc
            Lb:
                r2 = r1
            Lc:
                if (r2 == 0) goto L19
                android.view.LayoutInflater r6 = r4.__inflater
                int r3 = r4.ITEM_LAYOUT
                android.view.View r6 = r6.inflate(r3, r7, r1)
                android.widget.TextView r6 = (android.widget.TextView) r6
                goto L1b
            L19:
                android.widget.TextView r6 = (android.widget.TextView) r6
            L1b:
                int r5 = r4.getYearForPosition(r5)
                int r7 = r4.__activatedYear
                if (r7 != r5) goto L24
                goto L25
            L24:
                r0 = r1
            L25:
                if (r2 != 0) goto L3b
                java.lang.Object r7 = r6.getTag()
                if (r7 != 0) goto L3b
                java.lang.Object r7 = r6.getTag()
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                boolean r7 = r7.equals(r1)
                if (r7 == 0) goto L91
            L3b:
                if (r0 == 0) goto L64
                vUK9P3.jdgkU8.nBQvf8.xseR50 r7 = r4.this$0
                java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r7._colors
                java.lang.String r1 = "DDtn"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                boolean r7 = r7.containsKey(r1)
                if (r7 == 0) goto L5e
                vUK9P3.jdgkU8.nBQvf8.xseR50 r7 = r4.this$0
                java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r7._colors
                java.lang.Object r7 = r7.get(r1)
                java.lang.Integer r7 = (java.lang.Integer) r7
                int r7 = r7.intValue()
                r6.setTextColor(r7)
            L5e:
                r7 = 1103626240(0x41c80000, float:25.0)
                r6.setTextSize(r7)
                goto L8a
            L64:
                vUK9P3.jdgkU8.nBQvf8.xseR50 r7 = r4.this$0
                java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r7._colors
                java.lang.String r1 = "DDtD"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                boolean r7 = r7.containsKey(r1)
                if (r7 == 0) goto L85
                vUK9P3.jdgkU8.nBQvf8.xseR50 r7 = r4.this$0
                java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r7._colors
                java.lang.Object r7 = r7.get(r1)
                java.lang.Integer r7 = (java.lang.Integer) r7
                int r7 = r7.intValue()
                r6.setTextColor(r7)
            L85:
                r7 = 1101004800(0x41a00000, float:20.0)
                r6.setTextSize(r7)
            L8a:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
                r6.setTag(r7)
            L91:
                java.lang.String r5 = java.lang.Integer.toString(r5)
                r6.setText(r5)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.getViewTypeCount():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getYearForPosition(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.__minYear
                int r0 = r0 + r2
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.getYearForPosition(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.hasStableIds():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean isEmpty() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.isEmpty():boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2 = 1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.isEnabled(int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected void lF8wH2(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.__maxYear = r2
                int r0 = r1.__minYear
                int r2 = r2 - r0
                int r2 = r2 + 1
                r1.__count = r2
                r1.notifyDataSetInvalidated()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.lF8wH2(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setRange(int r3, int r4) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r4 - r3
                int r0 = r0 + 1
                int r1 = r2.__minYear
                if (r1 != r3) goto L15
                int r1 = r2.__maxYear
                if (r1 != r4) goto L15
                int r1 = r2.__count
                if (r1 == r0) goto L1e
            L15:
                r2.__minYear = r3
                r2.__maxYear = r4
                r2.__count = r0
                r2.notifyDataSetInvalidated()
            L1e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.setRange(int, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean setSelection(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.__activatedYear
                if (r0 == r2) goto L10
                r1.__activatedYear = r2
                r1.notifyDataSetChanged()
                r2 = 1
                return r2
            L10:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.setSelection(int):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected void wtgUY3(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.__minYear = r2
                int r0 = r1.__maxYear
                int r0 = r0 - r2
                int r0 = r0 + 1
                r1.__count = r0
                r1.notifyDataSetInvalidated()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.wtgUY3(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        protected void z9HJt0(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.__minYear
                if (r2 < r0) goto L15
                int r0 = r1.__maxYear
                if (r2 > r0) goto L15
                r1.__activatedYear = r2
                vUK9P3.jdgkU8.nBQvf8.xseR50 r0 = r1.this$0
                r0.setYear(r2)
                return
            L15:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "DDt7"
                java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.q0f2m1.z9HJt0(int):void");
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
    public xseR50(android.content.Context r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1.<init>(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public xseR50(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = vUK9P3.cpB543.d5rQB1.cKKzh4.R.style.AppTheme
            r1.<init>(r2, r3, r0)
            r2 = 17170445(0x106000d, float:2.461195E-38)
            super.setSelector(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public xseR50(android.content.Context r2, android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>(r2, r3, r4)
            r1._context = r2
            android.widget.AbsListView$LayoutParams r3 = new android.widget.AbsListView$LayoutParams
            r4 = -1
            r0 = -2
            r3.<init>(r4, r0)
            r1.setLayoutParams(r3)
            android.content.res.Resources r2 = r2.getResources()
            int r3 = vUK9P3.cpB543.d5rQB1.cKKzh4.R.dimen.datepicker_view_animator_height
            int r3 = r2.getDimensionPixelOffset(r3)
            r1._viewSize = r3
            int r3 = vUK9P3.cpB543.d5rQB1.cKKzh4.R.dimen.datepicker_year_label_height
            int r2 = r2.getDimensionPixelOffset(r3)
            r1._childSize = r2
            vUK9P3.jdgkU8.nBQvf8.xseR50$1 r2 = new vUK9P3.jdgkU8.nBQvf8.xseR50$1
            r2.<init>(r1)
            r1.setOnItemClickListener(r2)
            vUK9P3.jdgkU8.nBQvf8.xseR50$q0f2m1 r2 = new vUK9P3.jdgkU8.nBQvf8.xseR50$q0f2m1
            android.content.Context r3 = r1.getContext()
            r2.<init>(r1, r3)
            r1._adapter = r2
            r1.setAdapter(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getFirstPositionOffset() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            android.view.View r1 = r2.getChildAt(r0)
            if (r1 != 0) goto Ld
            return r0
        Ld:
            int r0 = r1.getTop()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.getFirstPositionOffset():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void lF8wH2(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.jdgkU8.nBQvf8.xseR50$q0f2m1 r0 = r1._adapter
            r0.lF8wH2(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.lF8wH2(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setColors(java.util.HashMap<java.lang.String, java.lang.Integer> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1._colors = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.setColors(java.util.HashMap):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnYearSelectedListener(vUK9P3.jdgkU8.nBQvf8.xseR50.h1tAl3 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1._onYearSelectedListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.setOnYearSelectedListener(vUK9P3.jdgkU8.nBQvf8.xseR50$h1tAl3):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setRange(int r2, int r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.jdgkU8.nBQvf8.xseR50$q0f2m1 r0 = r1._adapter
            r0.setRange(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.setRange(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setSelectionCentered(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2._viewSize
            int r0 = r0 / 2
            int r1 = r2._childSize
            int r1 = r1 / 2
            int r0 = r0 - r1
            r2.setSelectionFromTop(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.setSelectionCentered(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setYear(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.jdgkU8.nBQvf8.xseR50$q0f2m1 r0 = r1._adapter
            r0.setSelection(r2)
            vUK9P3.jdgkU8.nBQvf8.xseR50$2 r0 = new vUK9P3.jdgkU8.nBQvf8.xseR50$2
            r0.<init>(r1, r2)
            r1.post(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.setYear(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void wtgUY3(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.jdgkU8.nBQvf8.xseR50$q0f2m1 r0 = r1._adapter
            r0.wtgUY3(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.wtgUY3(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected void z9HJt0(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.jdgkU8.nBQvf8.xseR50$q0f2m1 r0 = r1._adapter
            r0.z9HJt0(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.jdgkU8.nBQvf8.xseR50.z9HJt0(int):void");
    }
}
