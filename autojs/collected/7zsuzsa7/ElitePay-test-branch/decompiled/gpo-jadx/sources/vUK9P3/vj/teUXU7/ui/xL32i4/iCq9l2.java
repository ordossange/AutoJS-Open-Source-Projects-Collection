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
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bF5o73;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0;
import vUK9P3.vj.teUXU7.uGmoy8.vg1fX7;
import vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4;

/* JADX INFO: loaded from: classes2.dex */
public class iCq9l2 extends sz3kN1<fQ5of4> implements View.OnClickListener, lHA1d0.ayLYy4, bF5o73.k8t1T9 {
    private String ADDSUKI;
    private String EDITSUKI;
    private String SAVE;
    private bF5o73 addASukiModel;
    private rAJGH7 addphoneAdapter;
    private String email;
    private String from;
    private String imgUrl;
    private boolean isSaveProfile;
    private String key;
    private List<String> list;
    private RelativeLayout ll_add_phone;
    private LinearLayout ll_delete_photo;
    private LinearLayout ll_replace_photo;
    private String name;
    private String phoneKey;
    private RecyclerView phoneList;
    private String phoneNum;
    private String phoneStr;
    private List<String> phones;
    private lHA1d0 picturerUpLoadModel;
    private int pos;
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
    public iCq9l2() {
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
            r1.pos = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.list = r0
            java.lang.String r0 = "DDefJ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.imgUrl = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.phones = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2 r1, java.util.List r2, int r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2, java.util.List, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$100(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.util.List access$102(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2 r1, java.util.List r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.access$102(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2, java.util.List):java.util.List");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ androidx.recyclerview.widget.RecyclerView access$200(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.access$200(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2):androidx.recyclerview.widget.RecyclerView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.nrbxh9.rAJGH7 access$300(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.access$300(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2):vUK9P3.vj.teUXU7.nrbxh9.rAJGH7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ java.lang.String access$402(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2 r1, java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.phoneKey = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.access$402(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2, java.lang.String):java.lang.String");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.widget.ImageView access$500(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.access$500(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2):android.widget.ImageView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 access$600(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.access$600(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 access$700(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.access$700(vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2):vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1");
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
            java.lang.String r0 = "DDef4"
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
            java.lang.String r1 = "DDefw"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.add(r1)
            vUK9P3.vj.teUXU7.nrbxh9.rAJGH7 r0 = r3.addphoneAdapter
            java.util.List<java.lang.String> r1 = r3.list
            int r1 = r1.size()
            r0.notifyItemInserted(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.bhUeZ1():void");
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
            java.util.List<java.lang.String> r0 = r4.list
            java.lang.String r1 = r4.phoneNum
            r0.add(r1)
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
            vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2$1 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2$1
            r1.<init>(r4)
            r0.setRemovePhoneListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.dycRq3():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.dzBDh8():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.f6i562():void");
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
            vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2$3 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2$3
            r1.<init>(r4)
            r2 = 7
            java.lang.String r3 = "DDefV"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.<init>(r4, r2, r3, r1)
            r4.mDialog = r0
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = r4.mDialog
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.hIR1H9():void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "DDefG"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r3.key = r0
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "DDefZ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r2 = 0
            boolean r0 = r0.getBooleanExtra(r1, r2)
            r3.isSaveProfile = r0
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "DDefz"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r0 = (vUK9P3.vj.teUXU7.uGmoy8.vg1fX7) r0
            r3.sukiDetail = r0
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "DDefh"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r3.phoneNum = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.initIntent():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bF5o73 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bF5o73
            r0.<init>(r1)
            r1.addASukiModel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.initModel():void");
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
            vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4) r0
            android.widget.TextView r0 = r0.btnNext
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r1.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4) r0
            android.widget.ImageView r0 = r0.back
            r0.setOnClickListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0 r0 = r1.picturerUpLoadModel
            r0.setPicturerUpLoadListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bF5o73 r0 = r1.addASukiModel
            r0.setAddSukiListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void qixov3() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.EditText r0 = r8.suki_name
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            r8.name = r0
            T extends androidx.databinding.ViewDataBinding r0 = r8.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4) r0
            android.widget.EditText r0 = r0.sukiEmail
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            r8.email = r0
            java.util.List<java.lang.String> r0 = r8.list
            java.lang.String r1 = "DDef1"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = org.apache.commons.lang3.StringUtils.join(r0, r1)
            r8.phoneStr = r0
            java.lang.String r0 = r8.name
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L41
            java.lang.String r0 = "DDefR"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r8.sF5qg6(r0)
            return
        L41:
            java.lang.String r0 = r8.phoneStr
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L53
            java.lang.String r0 = "DDefW"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r8.sF5qg6(r0)
            return
        L53:
            r0 = 0
        L54:
            java.util.List<java.lang.String> r1 = r8.list
            int r1 = r1.size()
            if (r0 >= r1) goto L79
            java.util.List<java.lang.String> r1 = r8.list
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.length()
            r2 = 11
            if (r1 == r2) goto L76
            java.lang.String r0 = "DDefU"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r8.sF5qg6(r0)
            return
        L76:
            int r0 = r0 + 1
            goto L54
        L79:
            java.lang.String r0 = r8.SAVE
            T extends androidx.databinding.ViewDataBinding r1 = r8.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4) r1
            android.widget.TextView r1 = r1.btnNext
            java.lang.CharSequence r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La4
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bF5o73 r1 = r8.addASukiModel
            java.lang.String r3 = r8.name
            java.lang.String r4 = r8.phoneStr
            java.lang.String r5 = r8.email
            java.lang.String r6 = r8.phoneKey
            boolean r7 = r8.isSaveProfile
            java.lang.String r2 = "DDeff"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.qixov3(r2, r3, r4, r5, r6, r7)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.qixov3():void");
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
            vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2$2 r4 = new vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2$2
            r4.<init>(r2)
            r0 = 800(0x320, double:3.953E-321)
            r3.postDelayed(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.rafaE0(java.util.List, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void u8ZlV7() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDefp"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.EDITSUKI = r0
            r0 = 2131821153(0x7f110261, float:1.9275041E38)
            java.lang.String r0 = r2.getString(r0)
            r2.SAVE = r0
            java.lang.String r0 = "DDefy"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.ADDSUKI = r0
            java.lang.String r0 = "DDefl"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.key
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L52
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4) r0
            android.widget.TextView r0 = r0.title
            java.lang.String r1 = r2.EDITSUKI
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4) r0
            android.widget.TextView r0 = r0.btnNext
            java.lang.String r1 = r2.SAVE
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4) r0
            android.widget.EditText r0 = r0.sukiName
            vUK9P3.vj.teUXU7.uGmoy8.vg1fX7 r1 = r2.sukiDetail
            java.lang.String r1 = r1.getName()
            r0.setText(r1)
            goto L76
        L52:
            java.lang.String r0 = "DDefq"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.key
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L76
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4) r0
            android.widget.TextView r0 = r0.title
            java.lang.String r1 = r2.ADDSUKI
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fQ5of4) r0
            android.widget.TextView r0 = r0.btnNext
            java.lang.String r1 = r2.SAVE
            r0.setText(r1)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.u8ZlV7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bF5o73.k8t1T9
    public void addSukiSuccessful() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.jb6uj2.he3W08 r0 = new vUK9P3.vj.teUXU7.jb6uj2.he3W08
            r0.<init>()
            android.widget.EditText r1 = r2.suki_name
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            r0.setName(r1)
            org.greenrobot.eventbus.EventBus r1 = org.greenrobot.eventbus.EventBus.getDefault()
            r1.post(r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.dcAR62> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.dcAR62.class
            r0.<init>(r2, r1)
            r2.startActivity(r0)
            r2.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.addSukiSuccessful():void");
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
            r0 = 2131492898(0x7f0c0022, float:1.860926E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.getLayoutId():int");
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
    public void onClick(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getId()
            switch(r2) {
                case 2131296382: goto L42;
                case 2131296413: goto L38;
                case 2131296952: goto L34;
                case 2131296975: goto L11;
                case 2131297009: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L45
        Ld:
            r1.f6i562()
            goto L45
        L11:
            android.content.res.Resources r2 = r1.getResources()
            r0 = 2131165702(0x7f070206, float:1.7945629E38)
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r0)
            android.graphics.drawable.Drawable$ConstantState r2 = r2.getConstantState()
            android.widget.ImageView r0 = r1.suki_photo
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            android.graphics.drawable.Drawable$ConstantState r0 = r0.getConstantState()
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L45
            r1.hIR1H9()
            goto L45
        L34:
            r1.bhUeZ1()
            goto L45
        L38:
            boolean r2 = vUK9P3.cpB543.pWL1t3.zQOAa7.pGLpo5.h4JBJ1()
            if (r2 != 0) goto L45
            r1.qixov3()
            goto L45
        L42:
            r1.finish()
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.onClick(android.view.View):void");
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
            r1.u8ZlV7()
            r1.dzBDh8()
            r1.initModel()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.onCreate(android.os.Bundle):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.onDestroy():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.onEasyPermissionDenied(int, java.lang.String[]):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.onEasyPermissionGranted(int, java.lang.String[]):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.onStart():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.picturerUpLoadFail():void");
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
            java.lang.String r0 = r3.getKey()
            r2.phoneKey = r0
            java.lang.String r3 = r3.getImg()
            r2.imgUrl = r3
            android.widget.ImageView r0 = r2.suki_photo
            r1 = 2131165702(0x7f070206, float:1.7945629E38)
            vUK9P3.vj.teUXU7.zQOAa7.u90216.rh9UI1(r2, r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.picturerUpLoadSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nXZrN1):void");
    }
}
