package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.vj.teUXU7.nrbxh9.sxAlu0;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ahm6Y5;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.kC93u6;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tvpaX8;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yshdV1;
import vUK9P3.vj.teUXU7.uGmoy8.oQpz66;
import vUK9P3.vj.teUXU7.uGmoy8.rxYUl7;

/* JADX INFO: loaded from: classes2.dex */
public class bEosS9 extends zoLK42 implements zvvOD1.h6Xwi8, tvpaX8.dAfHg0, yshdV1.uUrqe9, kC93u6.hOnJT9, vusEs8.vU33J5, ahm6Y5.oSFDh4 {
    private TextView all_suki;
    private String alternateMobile;
    private vusEs8 checkCustomStatusModel;
    private EditText etPhone;
    private EditText et_account_number;
    private EditText et_alternate_mobile;
    private EditText et_email_address;
    private EditText et_load_service;
    private tvpaX8 getCustomerByMobileModel;
    private kC93u6 getCustomerMobileListModel;
    private ahm6Y5 getOtherServiceListModel;
    private ImageView iv_clean_address;
    private ImageView iv_clean_mobile;
    private ImageView iv_more_type;
    private List<oQpz66> list;
    private LinearLayout ll_tap;
    private sxAlu0 mAdapter;
    private String mEmailAdress;
    private String mPhome;
    private List<rxYUl7> otherServiceNameList;
    private yshdV1 recentCustomModel;
    private RecyclerView recyclerViewSuki;
    private boolean tap;
    private TextView tv_tap;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public bEosS9() {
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
            r0 = 0
            r1.tap = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean dR1io1() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.rxYUl7> r0 = r3.otherServiceNameList
            if (r0 == 0) goto L2f
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            vUK9P3.vj.teUXU7.uGmoy8.rxYUl7 r1 = (vUK9P3.vj.teUXU7.uGmoy8.rxYUl7) r1
            java.lang.String r1 = r1.getOtherServiceName()
            android.widget.EditText r2 = r3.et_load_service
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            boolean r1 = r1.equalsIgnoreCase(r2)
            if (r1 == 0) goto Ld
            r0 = 1
            return r0
        L2f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.dR1io1():boolean");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131296563(0x7f090133, float:1.8211046E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.et_account_number = r0
            r0 = 2131297861(0x7f090645, float:1.8213679E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r2.tv_tap = r0
            r0 = 2131297023(0x7f0902ff, float:1.821198E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r2.ll_tap = r0
            r0 = 2131296565(0x7f090135, float:1.821105E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.et_alternate_mobile = r0
            r0 = 2131296806(0x7f090226, float:1.821154E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r2.iv_more_type = r0
            r0 = 2131296583(0x7f090147, float:1.8211087E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.et_load_service = r0
            r0 = 2131297288(0x7f090408, float:1.8212517E38)
            android.view.View r0 = r2.findViewById(r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r2.recyclerViewSuki = r0
            r0 = 2131296593(0x7f090151, float:1.8211107E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.etPhone = r0
            r0 = 2131296575(0x7f09013f, float:1.821107E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.et_email_address = r0
            r0 = 2131296362(0x7f09006a, float:1.8210639E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r2.all_suki = r0
            r0 = 2131296747(0x7f0901eb, float:1.821142E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r2.iv_clean_mobile = r0
            r0 = 2131296746(0x7f0901ea, float:1.8211417E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r2.iv_clean_address = r0
            java.lang.String r0 = r2.mPhome
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L98
            android.widget.EditText r0 = r2.etPhone
            java.lang.String r1 = r2.mPhome
            r0.setText(r1)
        L98:
            java.lang.String r0 = r2.mEmailAdress
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La7
            android.widget.EditText r0 = r2.et_email_address
            java.lang.String r1 = r2.mEmailAdress
            r0.setText(r1)
        La7:
            java.lang.String r0 = "DDefQ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.keyFrom
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lbb
            android.widget.TextView r0 = r2.tv_tap
            r1 = 0
            r0.setVisibility(r1)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.dzBDh8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void gNxTp9(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = new vUK9P3.vj.teUXU7.uGmoy8.vimbV9
            r0.<init>()
            r0.setMobile(r4)
            java.lang.String r4 = "DDefu"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r1 = r3.keyFrom
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L21
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.ujtsv0> r4 = vUK9P3.vj.teUXU7.ui.xL32i4.ujtsv0.class
            r3.wlknY8(r4, r0)
            return
        L21:
            java.lang.String r4 = "DDefc"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r1 = r3.keyFrom
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L35
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2> r4 = vUK9P3.vj.teUXU7.ui.xL32i4.efnfY2.class
            r3.wlknY8(r4, r0)
            return
        L35:
            java.lang.String r4 = "DDefO"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r1 = r3.keyFrom
            boolean r4 = r4.equals(r1)
            java.lang.String r1 = "DDefo"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            if (r4 == 0) goto L64
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.sqEVP6> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.sqEVP6.class
            r4.<init>(r3, r2)
            boolean r2 = r3.dR1io1()
            if (r2 == 0) goto L5d
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.gudJi0> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.gudJi0.class
            r4.<init>(r3, r2)
        L5d:
            r4.putExtra(r1, r0)
            r3.startActivity(r4)
            return
        L64:
            java.lang.String r4 = "DDefi"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r2 = r3.keyFrom
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L7f
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.pidTD4> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.pidTD4.class
            r4.<init>(r3, r2)
            r4.putExtra(r1, r0)
            r3.startActivity(r4)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.gNxTp9(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void gotoNext(java.lang.Class r3, vUK9P3.vj.teUXU7.uGmoy8.vVAZC0 r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r2.mContext
            r0.<init>(r1, r3)
            android.widget.EditText r3 = r2.et_alternate_mobile
            android.text.Editable r3 = r3.getText()
            java.lang.String r3 = r3.toString()
            java.lang.String r1 = "DDefd"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r3)
            java.lang.String r3 = "DDefa"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r4 = r4.getRecentCustomers()
            r0.putExtra(r3, r4)
            java.lang.String r3 = "DDefS"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            boolean r4 = r2.dR1io1()
            r0.putExtra(r3, r4)
            r2.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.gotoNext(java.lang.Class, vUK9P3.vj.teUXU7.uGmoy8.vVAZC0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void hideView(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.mContext
            r1 = 2130771999(0x7f01001f, float:1.7147104E38)
            android.view.animation.Animation r0 = android.view.animation.AnimationUtils.loadAnimation(r0, r1)
            android.view.animation.AnimationSet r0 = (android.view.animation.AnimationSet) r0
            r3.startAnimation(r0)
            r0 = 8
            r3.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.hideView(android.view.View):void");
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
            java.lang.String r1 = "DDefC"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.mPhome = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDef3"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            r2.mEmailAdress = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.initIntent():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8
            r0.<init>(r1)
            r1.checkCustomStatusModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yshdV1 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yshdV1
            r0.<init>(r1)
            r1.recentCustomModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tvpaX8 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tvpaX8
            r0.<init>(r1)
            r1.getCustomerByMobileModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.kC93u6 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.kC93u6
            r0.<init>(r1)
            r1.getCustomerMobileListModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ahm6Y5 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ahm6Y5
            r0.<init>(r1)
            r1.getOtherServiceListModel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.initModel():void");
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
            vUK9P3.vj.teUXU7.nrbxh9.sxAlu0 r0 = r1.mAdapter
            r0.setOnItemClickListener(r1)
            android.widget.TextView r0 = r1.tv_tap
            r0.setOnClickListener(r1)
            android.widget.TextView r0 = r1.all_suki
            r0.setOnClickListener(r1)
            android.widget.ImageView r0 = r1.iv_clean_mobile
            r0.setOnClickListener(r1)
            android.widget.ImageView r0 = r1.iv_clean_address
            r0.setOnClickListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tvpaX8 r0 = r1.getCustomerByMobileModel
            r0.setGetCustomerByMobileListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yshdV1 r0 = r1.recentCustomModel
            r0.setRecentCustomListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.kC93u6 r0 = r1.getCustomerMobileListModel
            r0.setGetCustomerMobileListListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8 r0 = r1.checkCustomStatusModel
            r0.setCustomStatusListener(r1)
            android.widget.ImageView r0 = r1.iv_more_type
            r0.setOnClickListener(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ahm6Y5 r0 = r1.getOtherServiceListModel
            r0.setEcLoadOtherServicesListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void mczhq4(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3 r0 = new vUK9P3.vj.teUXU7.ui.xMHqp8.ek7Yb3
            r0.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "DDefF"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.io.Serializable r4 = (java.io.Serializable) r4
            r1.putSerializable(r2, r4)
            r0.setArguments(r1)
            android.app.FragmentManager r4 = r3.getFragmentManager()
            java.lang.String r1 = "DDefP"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.show(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.mczhq4(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void o7bao4() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yshdV1 r0 = r4.recentCustomModel
            r0.recentCustom()
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.<init>(r4)
            r1 = 0
            r0.setOrientation(r1)
            vUK9P3.vj.teUXU7.nrbxh9.sxAlu0 r1 = new vUK9P3.vj.teUXU7.nrbxh9.sxAlu0
            r2 = 2131493159(0x7f0c0127, float:1.860979E38)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.oQpz66> r3 = r4.list
            r1.<init>(r2, r3)
            r4.mAdapter = r1
            androidx.recyclerview.widget.RecyclerView r1 = r4.recyclerViewSuki
            r1.setLayoutManager(r0)
            vUK9P3.vj.teUXU7.nrbxh9.sxAlu0 r0 = r4.mAdapter
            androidx.recyclerview.widget.RecyclerView r1 = r4.recyclerViewSuki
            r0.bindToRecyclerView(r1)
            androidx.recyclerview.widget.RecyclerView r0 = r4.recyclerViewSuki
            vUK9P3.vj.teUXU7.nrbxh9.sxAlu0 r1 = r4.mAdapter
            r0.setAdapter(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.o7bao4():void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r3.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.iCq9l2.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDefv"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "DDefM"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDefk"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.qixov3():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void showView(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r2.mContext
            r1 = 2130772011(0x7f01002b, float:1.7147128E38)
            android.view.animation.Animation r0 = android.view.animation.AnimationUtils.loadAnimation(r0, r1)
            android.view.animation.AnimationSet r0 = (android.view.animation.AnimationSet) r0
            r3.startAnimation(r0)
            r0 = 0
            r3.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.showView(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void wlknY8(java.lang.Class r2, vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r1, r2)
            java.lang.String r2 = "DDefg"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r2, r3)
            r1.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.wlknY8(java.lang.Class, vUK9P3.vj.teUXU7.uGmoy8.vimbV9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.ui.xL32i4.zoLK42
    public void btnBottomOnclick() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.btnBottomOnclick()
            android.widget.EditText r0 = r4.etPhone
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.trim()
            r4.mPhome = r0
            android.widget.EditText r0 = r4.et_load_service
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            android.widget.EditText r1 = r4.et_account_number
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = r4.mPhome
            int r2 = r2.length()
            r3 = 11
            if (r2 >= r3) goto L40
            java.lang.String r0 = "DDefB"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r4.sF5qg6(r0)
            return
        L40:
            java.lang.String r2 = r4.mPhome
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L52
            java.lang.String r0 = "DDefj"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r4.sF5qg6(r0)
            return
        L52:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L68
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L68
            java.lang.String r0 = "DDefb"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r4.sF5qg6(r0)
            return
        L68:
            android.widget.EditText r0 = r4.et_alternate_mobile
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8 r1 = r4.checkCustomStatusModel
            java.lang.String r2 = r4.mPhome
            r1.checkCustomStatus(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.btnBottomOnclick():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vusEs8.vU33J5
    public void checkCustomStatusSuccessful(vUK9P3.vj.teUXU7.uGmoy8.vVAZC0 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDefN"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.keyFrom
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L19
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.ujtsv0> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.ujtsv0.class
            r3.gotoNext(r0, r4)
            return
        L19:
            java.lang.String r0 = "DDeGs"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.keyFrom
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L87
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.sqEVP6> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.sqEVP6.class
            r0.<init>(r3, r1)
            boolean r1 = r3.dR1io1()
            if (r1 == 0) goto L3d
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r3.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.gudJi0> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.gudJi0.class
            r0.<init>(r1, r2)
        L3d:
            android.widget.EditText r1 = r3.et_load_service
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "DDeGn"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r2, r1)
            android.widget.EditText r1 = r3.et_account_number
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "DDeGD"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r2, r1)
            java.lang.String r1 = "DDeG7"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r4 = r4.getRecentCustomers()
            r0.putExtra(r1, r4)
            android.widget.EditText r4 = r3.et_alternate_mobile
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            java.lang.String r1 = "DDeG8"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r4)
            r3.startActivity(r0)
            return
        L87:
            java.lang.String r0 = "DDeGe"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.keyFrom
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L9b
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.rnKif2> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.rnKif2.class
            r3.gotoNext(r0, r4)
            return
        L9b:
            java.lang.String r0 = "DDeGm"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r3.keyFrom
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lae
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.p9rRo7> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.p9rRo7.class
            r3.gotoNext(r0, r4)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.checkCustomStatusSuccessful(vUK9P3.vj.teUXU7.uGmoy8.vVAZC0):void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.tvpaX8.dAfHg0
    public void getCustomerBuMobileSuccessful(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r2.size()
            if (r0 != 0) goto L11
            java.lang.String r2 = r1.mPhome
            r1.gNxTp9(r2)
            goto L14
        L11:
            r1.mczhq4(r2)
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.getCustomerBuMobileSuccessful(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.kC93u6.hOnJT9
    public void getCustomerMobileListSuccessful(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.vimbV9> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mczhq4(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.getCustomerMobileListSuccessful(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ahm6Y5.oSFDh4
    public void getEcLoadOtherServicesSuccessful(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.rxYUl7> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.otherServiceNameList = r4
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r4.iterator()
        L15:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L29
            java.lang.Object r2 = r4.next()
            vUK9P3.vj.teUXU7.uGmoy8.rxYUl7 r2 = (vUK9P3.vj.teUXU7.uGmoy8.rxYUl7) r2
            java.lang.String r2 = r2.getOtherServiceName()
            r1.add(r2)
            goto L15
        L29:
            java.lang.String r4 = "DDeGI"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r0.putSerializable(r4, r1)
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r4 = new vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8
            r4.<init>()
            r4.setArguments(r0)
            android.app.FragmentManager r0 = r3.getFragmentManager()
            java.lang.String r1 = "DDeG0"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r4.show(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.getEcLoadOtherServicesSuccessful(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.ui.xL32i4.zoLK42, android.view.View.OnClickListener
    public void onClick(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onClick(r3)
            int r3 = r3.getId()
            java.lang.String r0 = "DDeGL"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            switch(r3) {
                case 2131296362: goto L65;
                case 2131296746: goto L5f;
                case 2131296747: goto L59;
                case 2131296806: goto L53;
                case 2131297861: goto L16;
                default: goto L15;
            }
        L15:
            goto L71
        L16:
            boolean r3 = r2.tap
            if (r3 != 0) goto L34
            android.widget.TextView r3 = r2.tv_tap
            r0 = 2131821069(0x7f11020d, float:1.927487E38)
            java.lang.String r0 = r2.getString(r0)
            r3.setText(r0)
            r3 = 1
            r2.tap = r3
            android.widget.LinearLayout r3 = r2.ll_tap
            r2.showView(r3)
            android.widget.EditText r3 = r2.et_account_number
            r3.requestFocus()
            goto L71
        L34:
            android.widget.TextView r3 = r2.tv_tap
            r1 = 2131820812(0x7f11010c, float:1.927435E38)
            java.lang.String r1 = r2.getString(r1)
            r3.setText(r1)
            r3 = 0
            r2.tap = r3
            android.widget.LinearLayout r3 = r2.ll_tap
            r2.hideView(r3)
            android.widget.EditText r3 = r2.et_load_service
            r3.setText(r0)
            android.widget.EditText r3 = r2.et_account_number
            r3.setText(r0)
            goto L71
        L53:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.ahm6Y5 r3 = r2.getOtherServiceListModel
            r3.getEcLoadOtherServices()
            goto L71
        L59:
            android.widget.EditText r3 = r2.etPhone
            r3.setText(r0)
            goto L71
        L5f:
            android.widget.EditText r3 = r2.et_email_address
            r3.setText(r0)
            goto L71
        L65:
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r0 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3> r1 = vUK9P3.vj.teUXU7.ui.xL32i4.q73Ag3.class
            r3.<init>(r0, r1)
            r2.startActivity(r3)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.ui.xL32i4.zoLK42, vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1, vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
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
            r1.dzBDh8()
            r1.initModel()
            r1.o7bao4()
            r1.lNRRb5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.onCreate(android.os.Bundle):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.onDestroy():void");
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
            r1 = 10033(0x2731, float:1.4059E-41)
            if (r0 != r1) goto L8a
            vUK9P3.vj.teUXU7.jb6uj2.lH4VU1 r3 = (vUK9P3.vj.teUXU7.jb6uj2.lH4VU1) r3
            int r0 = r3.getLocation()
            r1 = 4
            if (r0 != r1) goto L9d
            java.lang.String r3 = r3.getType()
            android.widget.EditText r0 = r2.et_load_service
            r0.setText(r3)
            r3.hashCode()
            int r0 = r3.hashCode()
            r1 = -1
            switch(r0) {
                case 2458508: goto L49;
                case 1671458449: goto L3a;
                case 1987762360: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L57
        L2b:
            java.lang.String r0 = "DDeGt"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L38
            goto L57
        L38:
            r1 = 2
            goto L57
        L3a:
            java.lang.String r0 = "DDeGx"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L47
            goto L57
        L47:
            r1 = 1
            goto L57
        L49:
            java.lang.String r0 = "DDeG2"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L56
            goto L57
        L56:
            r1 = 0
        L57:
            switch(r1) {
                case 0: goto L7e;
                case 1: goto L72;
                case 2: goto L66;
                default: goto L5a;
            }
        L5a:
            android.widget.EditText r3 = r2.et_account_number
            java.lang.String r0 = "DDeGT"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.setHint(r0)
            goto L9d
        L66:
            android.widget.EditText r3 = r2.et_account_number
            java.lang.String r0 = "DDeGY"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.setHint(r0)
            goto L9d
        L72:
            android.widget.EditText r3 = r2.et_account_number
            java.lang.String r0 = "DDeGE"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.setHint(r0)
            goto L9d
        L7e:
            android.widget.EditText r3 = r2.et_account_number
            java.lang.String r0 = "DDeGA"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.setHint(r0)
            goto L9d
        L8a:
            int r0 = r3.getEventType()
            r1 = 10013(0x271d, float:1.4031E-41)
            if (r0 != r1) goto L9d
            android.widget.EditText r0 = r2.etPhone
            vUK9P3.vj.teUXU7.jb6uj2.rLuYO9 r3 = (vUK9P3.vj.teUXU7.jb6uj2.rLuYO9) r3
            java.lang.String r3 = r3.getPhone()
            r0.setText(r3)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1.h6Xwi8
    public void onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1 r2, android.view.View r3, int r4) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.nrbxh9.sxAlu0 r2 = r1.mAdapter
            r2.setCLickPos(r4)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.kC93u6 r2 = r1.getCustomerMobileListModel
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.oQpz66> r0 = r1.list
            java.lang.Object r4 = r0.get(r4)
            vUK9P3.vj.teUXU7.uGmoy8.oQpz66 r4 = (vUK9P3.vj.teUXU7.uGmoy8.oQpz66) r4
            int r4 = r4.getCustomerId()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = "DDeG6"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.getCustomerMobileList(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.onStart():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yshdV1.uUrqe9
    public void recentCustomFail() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.recentCustomFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.yshdV1.uUrqe9
    public void recentCustomSuccrss(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.oQpz66> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.list = r2
            vUK9P3.vj.teUXU7.nrbxh9.sxAlu0 r0 = r1.mAdapter
            r0.setNewData(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.recentCustomSuccrss(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.ui.xL32i4.zoLK42
    protected int setContentId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131492938(0x7f0c004a, float:1.8609342E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.bEosS9.setContentId():int");
    }
}
