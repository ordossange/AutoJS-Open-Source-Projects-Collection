package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.nrbxh9.rAJGH7;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tWIlG9;
import vUK9P3.vj.teUXU7.uGmoy8.vg1fX7;
import vUK9P3.vj.teUXU7.yU6WQ2.vpUL75;

/* JADX INFO: loaded from: classes2.dex */
public class yVuNn6 extends sz3kN1<vpUL75> implements View.OnClickListener, lHA1d0.ayLYy4, tWIlG9.j8sYH3 {
    private rAJGH7 addphoneAdapter;
    private tWIlG9 editSukiModel;
    private String email;
    private String imgUrl;
    private List<String> list;
    private RelativeLayout ll_add_phone;
    private LinearLayout ll_delete_photo;
    private LinearLayout ll_replace_photo;
    private String name;
    private int phoneCount;
    private RecyclerView phoneList;
    private String phoneStr;
    private List<String> phones;
    private String photoKey;
    private lHA1d0 picturerUpLoadModel;
    private vg1fX7 sukiDetail;
    private EditText suki_name;
    private ImageView suki_photo;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public yVuNn6() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.list = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.phones = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void acR1z2() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r0 = r3.sukiDetail
            java.lang.String r0 = r0.getName()
            r3.name = r0
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r0 = r3.sukiDetail
            java.lang.String r0 = r0.getEmail()
            r3.email = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r1 = r3.sukiDetail
            java.lang.String r1 = r1.getPhoto()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "DDevX"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.imgUrl = r0
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r0 = r3.sukiDetail
            java.lang.String r0 = r0.getPhotoFormat()
            r3.photoKey = r0
            java.lang.String r0 = r3.name
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4f
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.vpUL75 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.vpUL75) r0
            android.widget.EditText r0 = r0.sukiName
            java.lang.String r1 = r3.name
            r0.setText(r1)
        L4f:
            java.lang.String r0 = r3.email
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L62
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.vpUL75 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.vpUL75) r0
            android.widget.EditText r0 = r0.sukiEmail
            java.lang.String r1 = r3.email
            r0.setText(r1)
        L62:
            java.lang.String r0 = r3.imgUrl
            T extends androidx.databinding.ViewDataBinding r1 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.vpUL75 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.vpUL75) r1
            android.widget.ImageView r1 = r1.sukiPhoto
            r2 = 2131165702(0x7f070206, float:1.7945629E38)
            vUK9P3.vj.teUXU7.zQOAa7.u90216.rh9UI1(r3, r0, r1, r2)
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r0 = r3.sukiDetail
            java.util.List r0 = r0.getCmMobileVo()
            int r0 = r0.size()
            r3.phoneCount = r0
            r0 = 0
        L7d:
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r1 = r3.sukiDetail
            java.util.List r1 = r1.getCmMobileVo()
            int r1 = r1.size()
            if (r0 >= r1) goto La1
            java.util.List<java.lang.String> r1 = r3.list
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r2 = r3.sukiDetail
            java.util.List r2 = r2.getCmMobileVo()
            java.lang.Object r2 = r2.get(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7$iu4Wz2 r2 = (vUK9P3.vj.teUXU7.uGmoy8.vg1fX7.iu4Wz2) r2
            java.lang.String r2 = r2.getMobile()
            r1.add(r2)
            int r0 = r0 + 1
            goto L7d
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.acR1z2():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6 r1, java.util.List r2, int r3) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.rafaE0(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6, java.util.List, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$100(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r1 = r1.list
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$102(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6 r1, java.util.List r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.list = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.access$102(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6, java.util.List):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ androidx.recyclerview.widget.RecyclerView access$200(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r1 = r1.phoneList
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.access$200(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6):androidx.recyclerview.widget.RecyclerView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.nrbxh9.rAJGH7 access$300(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.nrbxh9.rAJGH7 r1 = r1.addphoneAdapter
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.access$300(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6):vUK9P3.vj.teUXU7.nrbxh9.rAJGH7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$402(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6 r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.photoKey = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.access$402(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.widget.ImageView access$500(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ImageView r1 = r1.suki_photo
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.access$500(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6):android.widget.ImageView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 access$600(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r1 = r1.mDialog
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.access$600(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 access$700(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r1 = r1.mDialog
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.access$700(vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bhUeZ1() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<java.lang.String> r0 = r3.list
            int r0 = r0.size()
            r1 = 4
            if (r0 <= r1) goto L18
            java.lang.String r0 = "DDev9"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.sF5qg6(r0)
            return
        L18:
            androidx.recyclerview.widget.RecyclerView r0 = r3.phoneList
            jp.wasabeef.recyclerview.animators.FadeInDownAnimator r1 = new jp.wasabeef.recyclerview.animators.FadeInDownAnimator
            r1.<init>()
            r0.setItemAnimator(r1)
            androidx.recyclerview.widget.RecyclerView r0 = r3.phoneList
            androidx.recyclerview.widget.RecyclerView$ItemAnimator r0 = r0.getItemAnimator()
            r1 = 600(0x258, double:2.964E-321)
            r0.setAddDuration(r1)
            java.util.List<java.lang.String> r0 = r3.list
            java.lang.String r1 = "DDevr"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.add(r1)
            vUK9P3.vj.teUXU7.nrbxh9.rAJGH7 r0 = r3.addphoneAdapter
            java.util.List<java.lang.String> r1 = r3.list
            int r1 = r1.size()
            r0.notifyItemInserted(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.bhUeZ1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dycRq3() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.recyclerview.widget.RecyclerView r0 = r4.phoneList
            vUK9P3.vj.teUXU7.daLbx7.k8ByR1 r1 = new vUK9P3.vj.teUXU7.daLbx7.k8ByR1
            r2 = 1
            r3 = 0
            r1.<init>(r4, r2, r3)
            r0.setLayoutManager(r1)
            androidx.recyclerview.widget.RecyclerView r0 = r4.phoneList
            r0.setNestedScrollingEnabled(r3)
            vUK9P3.vj.teUXU7.nrbxh9.rAJGH7 r0 = new vUK9P3.vj.teUXU7.nrbxh9.rAJGH7
            java.util.List<java.lang.String> r1 = r4.list
            r0.<init>(r4, r1)
            r4.addphoneAdapter = r0
            androidx.recyclerview.widget.RecyclerView r1 = r4.phoneList
            r1.setAdapter(r0)
            vUK9P3.vj.teUXU7.nrbxh9.rAJGH7 r0 = r4.addphoneAdapter
            vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6$1 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6$1
            r1.<init>(r4)
            r0.setRemovePhoneListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.dycRq3():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131297009(0x7f0902f1, float:1.821195E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r1.ll_replace_photo = r0
            r0 = 2131296975(0x7f0902cf, float:1.8211882E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r1.ll_delete_photo = r0
            r0 = 2131296952(0x7f0902b8, float:1.8211835E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            r1.ll_add_phone = r0
            r0 = 2131297520(0x7f0904f0, float:1.8212987E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1.suki_photo = r0
            r0 = 2131297216(0x7f0903c0, float:1.821237E38)
            android.view.View r0 = r1.findViewById(r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r1.phoneList = r0
            r0 = 2131297519(0x7f0904ef, float:1.8212985E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r1.suki_name = r0
            r1.dycRq3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.dzBDh8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void f6i562() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = vUK9P3.vj.teUXU7.zQOAa7.hdXYX5.hGZ0k1(r3)
            if (r0 != 0) goto Lf
            vUK9P3.vj.teUXU7.zQOAa7.hdXYX5.nhFsY4(r3, r3, r3)
            goto L1d
        Lf:
            vUK9P3.vj.teUXU7.ui.xMHqp8.uk7b37 r0 = new vUK9P3.vj.teUXU7.ui.xMHqp8.uk7b37
            r0.<init>()
            androidx.fragment.app.FragmentManager r1 = r3.getSupportFragmentManager()
            java.lang.String r2 = r3.TAG
            r0.show(r1, r2)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.f6i562():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void hIR1H9() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6$3 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6$3
            r1.<init>(r4)
            r2 = 7
            java.lang.String r3 = "DDevK"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.<init>(r4, r2, r3, r1)
            r4.mDialog = r0
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = r4.mDialog
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.hIR1H9():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initIntent() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDevH"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r0 = (vUK9P3.vj.teUXU7.uGmoy8.vg1fX7) r0
            r2.sukiDetail = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.initIntent():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initModel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0
            r0.<init>(r1)
            r1.picturerUpLoadModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tWIlG9 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tWIlG9
            r0.<init>(r1)
            r1.editSukiModel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.initModel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void lNRRb5() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r1.ll_replace_photo
            r0.setOnClickListener(r1)
            android.widget.LinearLayout r0 = r1.ll_delete_photo
            r0.setOnClickListener(r1)
            android.widget.RelativeLayout r0 = r1.ll_add_phone
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.vpUL75 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.vpUL75) r0
            android.widget.TextView r0 = r0.btnNext
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.vpUL75 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.vpUL75) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0 r0 = r1.picturerUpLoadModel
            r0.setPicturerUpLoadListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tWIlG9 r0 = r1.editSukiModel
            r0.setEditSukiListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void rafaE0(java.util.List<java.lang.String> r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.list = r3
            androidx.recyclerview.widget.RecyclerView r3 = r2.phoneList
            jp.wasabeef.recyclerview.animators.FadeInAnimator r0 = new jp.wasabeef.recyclerview.animators.FadeInAnimator
            r0.<init>()
            r3.setItemAnimator(r0)
            androidx.recyclerview.widget.RecyclerView r3 = r2.phoneList
            androidx.recyclerview.widget.RecyclerView$ItemAnimator r3 = r3.getItemAnimator()
            r0 = 500(0x1f4, double:2.47E-321)
            r3.setRemoveDuration(r0)
            vUK9P3.vj.teUXU7.nrbxh9.rAJGH7 r3 = r2.addphoneAdapter
            r3.notifyItemRemoved(r4)
            android.os.Handler r3 = new android.os.Handler
            r3.<init>()
            vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6$2 r4 = new vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6$2
            r4.<init>(r2)
            r0 = 800(0x320, double:3.953E-321)
            r3.postDelayed(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.rafaE0(java.util.List, int):void");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zWJ8xt1 = jcUT21.wJ8xt1(motionEvent);
        return !zWJ8xt1 ? super.dispatchTouchEvent(motionEvent) : zWJ8xt1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tWIlG9.j8sYH3
    public void editSukiSuccessful() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.nfbXs8 r1 = new vUK9P3.vj.teUXU7.jb6uj2.nfbXs8
            r1.<init>()
            r0.post(r1)
            r2.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.editSukiSuccessful():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1
    protected int getLayoutId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131492967(0x7f0c0067, float:1.86094E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnClickListener
    public void onClick(android.view.View r5) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle r2) {
        /*
            r1 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.opRe27(r1, r2)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            r1.initIntent()
            super.onCreate(r2)
            r2 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(r2, r1)
            r1.acR1z2()
            r1.dzBDh8()
            r1.initModel()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.onCreate(android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        /*
            r1 = this;
            ucu082.bbvhp7.ptVfJ6.yUUEw2.bOR6l3(r1)
            goto L8
        L4:
            r0 = 1
            if (r0 == 0) goto L4
            goto L8
        L8:
            super.onDestroy()
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r0.isRegistered(r1)
            if (r0 == 0) goto L1c
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            r0.unregister(r1)
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.onDestroy():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9
    public void onEasyPermissionDenied(int r2, java.lang.String... r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 2131820938(0x7f11018a, float:1.9274605E38)
            java.lang.String r2 = r1.getString(r2)
            r3 = 1
            r1.sF5qg6(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.onEasyPermissionDenied(int, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, vUK9P3.cpB543.pWL1t3.latz87.h5N1O4.cwnSl9
    public void onEasyPermissionGranted(int r2, java.lang.String... r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.f6i562()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.onEasyPermissionGranted(int, java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @org.greenrobot.eventbus.Subscribe
    public void onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getEventType()
            r1 = 10007(0x2717, float:1.4023E-41)
            if (r0 == r1) goto Le
            goto L3f
        Le:
            vUK9P3.vj.teUXU7.jb6uj2.uCllI3 r3 = (vUK9P3.vj.teUXU7.jb6uj2.uCllI3) r3
            java.lang.String r3 = r3.getImg()
            boolean r0 = vUK9P3.vj.teUXU7.zQOAa7.hTSOg1.d4tev0(r3)
            if (r0 == 0) goto L35
            boolean r0 = vUK9P3.vj.teUXU7.zQOAa7.hTSOg1.hRZk81(r3)
            if (r0 == 0) goto L2a
            java.lang.String r3 = vUK9P3.vj.teUXU7.zQOAa7.u90216.ndIJB2(r3)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0 r0 = r2.picturerUpLoadModel
            r0.picturerUpLoad(r3)
            return
        L2a:
            r3 = 2131821277(0x7f1102dd, float:1.9275293E38)
            java.lang.String r3 = r2.getString(r3)
            r2.sF5qg6(r3)
            goto L3f
        L35:
            r3 = 2131821276(0x7f1102dc, float:1.927529E38)
            java.lang.String r3 = r2.getString(r3)
            r2.sF5qg6(r3)
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        yUUEw2.sOWpc8(this);
        super.onPause();
    }

    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        yUUEw2.cCriL3(this);
        super.onResume();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onStart()
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r0.isRegistered(r1)
            if (r0 != 0) goto L19
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            r0.register(r1)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.onStart():void");
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zDBRgU4 = jcUT21.dBRgU4(motionEvent);
        return !zDBRgU4 ? super.onTouchEvent(motionEvent) : zDBRgU4;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0.ayLYy4
    public void picturerUpLoadFail() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131821317(0x7f110305, float:1.9275374E38)
            java.lang.String r0 = r1.getString(r0)
            r1.sF5qg6(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.picturerUpLoadFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0.ayLYy4
    public void picturerUpLoadSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nXZrN1 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.getImg()
            r2.imgUrl = r0
            java.lang.String r3 = r3.getKey()
            r2.photoKey = r3
            java.lang.String r3 = r2.imgUrl
            android.widget.ImageView r0 = r2.suki_photo
            r1 = 2131165702(0x7f070206, float:1.7945629E38)
            vUK9P3.vj.teUXU7.zQOAa7.u90216.rh9UI1(r2, r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.yVuNn6.picturerUpLoadSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nXZrN1):void");
    }
}
