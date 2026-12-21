package vUK9P3.vj.teUXU7.yU6WQ2;

import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import vUK9P3.vj.teUXU7.daLbx7.yk0mN1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gmllv5 extends ViewDataBinding {
    public final ImageView back;
    public final EditText etEmailAddress;
    public final EditText etGcashPhoneNum;
    public final EditText etLandlineNum;
    public final EditText etLastName;
    public final EditText etMiddleName;
    public final EditText idNum;
    public final EditText idType;
    public final EditText inputFirstName;
    public final ImageView ivAdd;
    public final ImageView ivAdd2;
    public final ImageView ivAdd3;
    public final ImageView ivBackPic;
    public final ImageView ivFrontPic;
    public final ImageView ivIdType;
    public final ImageView ivMandatory;
    public final ImageView ivMandatory1;
    public final ImageView ivMandatory2;
    public final ImageView ivMandatory3;
    public final ImageView ivMandatory4;
    public final ImageView ivMandatory5;
    public final ImageView ivMandatory8;
    public final ImageView ivMandatory9;
    public final ImageView ivOwnerPic;
    public final LinearLayout llAddIdBackPic;
    public final LinearLayout llAddIdFrontPic;
    public final LinearLayout llAddOwnerPic;
    public final LinearLayout llReuploadBackPic;
    public final LinearLayout llReuploadFrontPic;
    public final LinearLayout llReuploadOwnerPic;
    public final LinearLayout llTitleBar;
    public final TextView next;
    public final yk0mN1 progressView;
    public final EditText retailerPhoneNum;
    public final RelativeLayout rlAddIdFrontPic;
    public final RelativeLayout rlReuploadBackPic;
    public final RelativeLayout rlReuploadFrontPic;
    public final RelativeLayout rlReuploadOwnerPic;
    public final TextView title;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected gmllv5(java.lang.Object r3, android.view.View r4, int r5, android.widget.ImageView r6, android.widget.EditText r7, android.widget.EditText r8, android.widget.EditText r9, android.widget.EditText r10, android.widget.EditText r11, android.widget.EditText r12, android.widget.EditText r13, android.widget.EditText r14, android.widget.ImageView r15, android.widget.ImageView r16, android.widget.ImageView r17, android.widget.ImageView r18, android.widget.ImageView r19, android.widget.ImageView r20, android.widget.ImageView r21, android.widget.ImageView r22, android.widget.ImageView r23, android.widget.ImageView r24, android.widget.ImageView r25, android.widget.ImageView r26, android.widget.ImageView r27, android.widget.ImageView r28, android.widget.ImageView r29, android.widget.LinearLayout r30, android.widget.LinearLayout r31, android.widget.LinearLayout r32, android.widget.LinearLayout r33, android.widget.LinearLayout r34, android.widget.LinearLayout r35, android.widget.LinearLayout r36, android.widget.TextView r37, vUK9P3.vj.teUXU7.daLbx7.yk0mN1 r38, android.widget.EditText r39, android.widget.RelativeLayout r40, android.widget.RelativeLayout r41, android.widget.RelativeLayout r42, android.widget.RelativeLayout r43, android.widget.TextView r44) {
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
            r0.back = r1
            r1 = r7
            r0.etEmailAddress = r1
            r1 = r8
            r0.etGcashPhoneNum = r1
            r1 = r9
            r0.etLandlineNum = r1
            r1 = r10
            r0.etLastName = r1
            r1 = r11
            r0.etMiddleName = r1
            r1 = r12
            r0.idNum = r1
            r1 = r13
            r0.idType = r1
            r1 = r14
            r0.inputFirstName = r1
            r1 = r15
            r0.ivAdd = r1
            r1 = r16
            r0.ivAdd2 = r1
            r1 = r17
            r0.ivAdd3 = r1
            r1 = r18
            r0.ivBackPic = r1
            r1 = r19
            r0.ivFrontPic = r1
            r1 = r20
            r0.ivIdType = r1
            r1 = r21
            r0.ivMandatory = r1
            r1 = r22
            r0.ivMandatory1 = r1
            r1 = r23
            r0.ivMandatory2 = r1
            r1 = r24
            r0.ivMandatory3 = r1
            r1 = r25
            r0.ivMandatory4 = r1
            r1 = r26
            r0.ivMandatory5 = r1
            r1 = r27
            r0.ivMandatory8 = r1
            r1 = r28
            r0.ivMandatory9 = r1
            r1 = r29
            r0.ivOwnerPic = r1
            r1 = r30
            r0.llAddIdBackPic = r1
            r1 = r31
            r0.llAddIdFrontPic = r1
            r1 = r32
            r0.llAddOwnerPic = r1
            r1 = r33
            r0.llReuploadBackPic = r1
            r1 = r34
            r0.llReuploadFrontPic = r1
            r1 = r35
            r0.llReuploadOwnerPic = r1
            r1 = r36
            r0.llTitleBar = r1
            r1 = r37
            r0.next = r1
            r1 = r38
            r0.progressView = r1
            r1 = r39
            r0.retailerPhoneNum = r1
            r1 = r40
            r0.rlAddIdFrontPic = r1
            r1 = r41
            r0.rlReuploadBackPic = r1
            r1 = r42
            r0.rlReuploadFrontPic = r1
            r1 = r43
            r0.rlReuploadOwnerPic = r1
            r1 = r44
            r0.title = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gmllv5.<init>(java.lang.Object, android.view.View, int, android.widget.ImageView, android.widget.EditText, android.widget.EditText, android.widget.EditText, android.widget.EditText, android.widget.EditText, android.widget.EditText, android.widget.EditText, android.widget.EditText, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.LinearLayout, android.widget.TextView, vUK9P3.vj.teUXU7.daLbx7.yk0mN1, android.widget.EditText, android.widget.RelativeLayout, android.widget.RelativeLayout, android.widget.RelativeLayout, android.widget.RelativeLayout, android.widget.TextView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 bind(android.view.View r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.databinding.DataBindingComponent r0 = androidx.databinding.DataBindingUtil.getDefaultComponent()
            vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 r1 = bind(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gmllv5.bind(android.view.View):vUK9P3.vj.teUXU7.yU6WQ2.gmllv5");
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
    public static vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 bind(android.view.View r1, java.lang.Object r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131492923(0x7f0c003b, float:1.8609312E38)
            androidx.databinding.ViewDataBinding r1 = bind(r2, r1, r0)
            vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.gmllv5) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gmllv5.bind(android.view.View, java.lang.Object):vUK9P3.vj.teUXU7.yU6WQ2.gmllv5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 inflate(android.view.LayoutInflater r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.databinding.DataBindingComponent r0 = androidx.databinding.DataBindingUtil.getDefaultComponent()
            vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 r1 = inflate(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gmllv5.inflate(android.view.LayoutInflater):vUK9P3.vj.teUXU7.yU6WQ2.gmllv5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 inflate(android.view.LayoutInflater r1, android.view.ViewGroup r2, boolean r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.databinding.DataBindingComponent r0 = androidx.databinding.DataBindingUtil.getDefaultComponent()
            vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 r1 = inflate(r1, r2, r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gmllv5.inflate(android.view.LayoutInflater, android.view.ViewGroup, boolean):vUK9P3.vj.teUXU7.yU6WQ2.gmllv5");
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
    public static vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 inflate(android.view.LayoutInflater r1, android.view.ViewGroup r2, boolean r3, java.lang.Object r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131492923(0x7f0c003b, float:1.8609312E38)
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.ViewDataBinding.inflateInternal(r1, r0, r2, r3, r4)
            vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.gmllv5) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gmllv5.inflate(android.view.LayoutInflater, android.view.ViewGroup, boolean, java.lang.Object):vUK9P3.vj.teUXU7.yU6WQ2.gmllv5");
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
    public static vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 inflate(android.view.LayoutInflater r3, java.lang.Object r4) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 0
            r2 = 2131492923(0x7f0c003b, float:1.8609312E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.ViewDataBinding.inflateInternal(r3, r2, r0, r1, r4)
            vUK9P3.vj.teUXU7.yU6WQ2.gmllv5 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.gmllv5) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.yU6WQ2.gmllv5.inflate(android.view.LayoutInflater, java.lang.Object):vUK9P3.vj.teUXU7.yU6WQ2.gmllv5");
    }
}
