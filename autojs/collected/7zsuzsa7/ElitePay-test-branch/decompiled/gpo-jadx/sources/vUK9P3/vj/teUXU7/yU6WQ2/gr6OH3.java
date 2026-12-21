package vUK9P3.vj.teUXU7.yU6WQ2;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gr6OH3 extends ViewDataBinding {
    public final TextView accountNumber;
    public final TextView amount;
    public final TextView biller;
    public final TextView close;
    public final TextView convenienceFee;
    public final TextView customDetail;
    public final TextView date;
    public final ImageView ivHeader;
    public final ImageView ivPaindWithGcash;
    public final ImageView ivPaindWithGlobe;
    public final ImageView ivStatus;
    public final LinearLayout llAccountNumber;
    public final LinearLayout llConvenienceFee;
    public final LinearLayout llRoot;
    public final LinearLayout llTransactionAmount;
    public final LinearLayout llVariant;
    public final LinearLayout paindWithGlobe;
    public final TextView payorType;
    public final TextView print;
    public final TextView prn;
    public final RelativeLayout rlRoot;
    public final TextView save;
    public final TextView sss;
    public final TextView status;
    public final TextView time;
    public final TextView transactionAmount;
    public final TextView transactionTye;
    public final TextView tvAccountNumber;
    public final TextView tvAmount;
    public final TextView tvBiller;
    public final TextView tvConvenienceFee;
    public final TextView tvDate;
    public final TextView tvName;
    public final TextView tvPayorType;
    public final TextView tvPhone;
    public final TextView tvPrn;
    public final TextView tvSaveProfile;
    public final TextView tvSssNum;
    public final TextView tvTime;
    public final TextView tvTransactionAmount;
    public final TextView tvTransactionNum;
    public final TextView tvTransactionSpiel;
    public final TextView tvTransactionType;
    public final TextView tvVariant;
    public final TextView variant;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected gr6OH3(java.lang.Object r3, android.view.View r4, int r5, android.widget.TextView r6, android.widget.TextView r7, android.widget.TextView r8, android.widget.TextView r9, android.widget.TextView r10, android.widget.TextView r11, android.widget.TextView r12, android.widget.ImageView r13, android.widget.ImageView r14, android.widget.ImageView r15, android.widget.ImageView r16, android.widget.LinearLayout r17, android.widget.LinearLayout r18, android.widget.LinearLayout r19, android.widget.LinearLayout r20, android.widget.LinearLayout r21, android.widget.LinearLayout r22, android.widget.TextView r23, android.widget.TextView r24, android.widget.TextView r25, android.widget.RelativeLayout r26, android.widget.TextView r27, android.widget.TextView r28, android.widget.TextView r29, android.widget.TextView r30, android.widget.TextView r31, android.widget.TextView r32, android.widget.TextView r33, android.widget.TextView r34, android.widget.TextView r35, android.widget.TextView r36, android.widget.TextView r37, android.widget.TextView r38, android.widget.TextView r39, android.widget.TextView r40, android.widget.TextView r41, android.widget.TextView r42, android.widget.TextView r43, android.widget.TextView r44, android.widget.TextView r45, android.widget.TextView r46, android.widget.TextView r47, android.widget.TextView r48, android.widget.TextView r49, android.widget.TextView r50) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = r2
            r2.<init>(r3, r4, r5)
            r1 = r6
            r0.accountNumber = r1
            r1 = r7
            r0.amount = r1
            r1 = r8
            r0.biller = r1
            r1 = r9
            r0.close = r1
            r1 = r10
            r0.convenienceFee = r1
            r1 = r11
            r0.customDetail = r1
            r1 = r12
            r0.date = r1
            r1 = r13
            r0.ivHeader = r1
            r1 = r14
            r0.ivPaindWithGcash = r1
            r1 = r15
            r0.ivPaindWithGlobe = r1
            r1 = r16
            r0.ivStatus = r1
            r1 = r17
            r0.llAccountNumber = r1
            r1 = r18
            r0.llConvenienceFee = r1
            r1 = r19
            r0.llRoot = r1
            r1 = r20
            r0.llTransactionAmount = r1
            r1 = r21
            r0.llVariant = r1
            r1 = r22
            r0.paindWithGlobe = r1
            r1 = r23
            r0.payorType = r1
            r1 = r24
            r0.print = r1
            r1 = r25
            r0.prn = r1
            r1 = r26
            r0.rlRoot = r1
            r1 = r27
            r0.save = r1
            r1 = r28
            r0.sss = r1
            r1 = r29
            r0.status = r1
            r1 = r30
            r0.time = r1
            r1 = r31
            r0.transactionAmount = r1
            r1 = r32
            r0.transactionTye = r1
            r1 = r33
            r0.tvAccountNumber = r1
            r1 = r34
            r0.tvAmount = r1
            r1 = r35
            r0.tvBiller = r1
            r1 = r36
            r0.tvConvenienceFee = r1
            r1 = r37
            r0.tvDate = r1
            r1 = r38
            r0.tvName = r1
            r1 = r39
            r0.tvPayorType = r1
            r1 = r40
            r0.tvPhone = r1
            r1 = r41
            r0.tvPrn = r1
            r1 = r42
            r0.tvSaveProfile = r1
            r1 = r43
            r0.tvSssNum = r1
            r1 = r44
            r0.tvTime = r1
            r1 = r45
            r0.tvTransactionAmount = r1
            r1 = r46
            r0.tvTransactionNum = r1
            r1 = r47
            r0.tvTransactionSpiel = r1
            r1 = r48
            r0.tvTransactionType = r1
            r1 = r49
            r0.tvVariant = r1
            r1 = r50
            r0.variant = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3.<init>(java.lang.Object, android.view.View, int, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.RelativeLayout, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 bind(android.view.View r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.databinding.DataBindingComponent r0 = androidx.databinding.DataBindingUtil.getDefaultComponent()
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r1 = bind(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3.bind(android.view.View):vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3");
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
    public static vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 bind(android.view.View r1, java.lang.Object r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131493041(0x7f0c00b1, float:1.860955E38)
            androidx.databinding.ViewDataBinding r1 = bind(r2, r1, r0)
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3.bind(android.view.View, java.lang.Object):vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 inflate(android.view.LayoutInflater r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.databinding.DataBindingComponent r0 = androidx.databinding.DataBindingUtil.getDefaultComponent()
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r1 = inflate(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3.inflate(android.view.LayoutInflater):vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 inflate(android.view.LayoutInflater r1, android.view.ViewGroup r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.databinding.DataBindingComponent r0 = androidx.databinding.DataBindingUtil.getDefaultComponent()
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r1 = inflate(r1, r2, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3.inflate(android.view.LayoutInflater, android.view.ViewGroup, boolean):vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3");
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
    public static vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 inflate(android.view.LayoutInflater r1, android.view.ViewGroup r2, boolean r3, java.lang.Object r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131493041(0x7f0c00b1, float:1.860955E38)
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.ViewDataBinding.inflateInternal(r1, r0, r2, r3, r4)
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3.inflate(android.view.LayoutInflater, android.view.ViewGroup, boolean, java.lang.Object):vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3");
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
    public static vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 inflate(android.view.LayoutInflater r3, java.lang.Object r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 0
            r2 = 2131493041(0x7f0c00b1, float:1.860955E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.ViewDataBinding.inflateInternal(r3, r2, r0, r1, r4)
            vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3.inflate(android.view.LayoutInflater, java.lang.Object):vUK9P3.vj.teUXU7.yU6WQ2.gr6OH3");
    }
}
