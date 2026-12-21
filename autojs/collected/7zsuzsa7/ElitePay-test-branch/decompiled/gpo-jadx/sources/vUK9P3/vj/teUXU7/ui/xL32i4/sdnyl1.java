package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import java.util.Calendar;
import java.util.Map;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iFLvu5;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0;
import vUK9P3.vj.teUXU7.uGmoy8.fyCpk9;
import vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4;

/* JADX INFO: loaded from: classes2.dex */
public class sdnyl1 extends sz3kN1<ntyaP4> implements iFLvu5.cZPjc4, lHA1d0.ayLYy4 {
    private boolean barangayFlag;
    private boolean birFlag;
    private boolean businessFlag;
    private int canlendar;
    private Map<String, Object> changInfoMapAll;
    private Calendar endDate;
    private iFLvu5 getTaxModel;
    private String id;
    private String imgUrl1;
    private String imgUrl2;
    private String imgUrl3;
    private Map<String, String> map;
    private Map<String, Object> mapAll;
    private String phoneKey1;
    private String phoneKey2;
    private String phoneKey3;
    private lHA1d0 picturerUpLoadModel;
    private wJfbB2 pvTime;
    private int selectPhotoFlag;
    private Calendar selectedDate;
    private Calendar startDate;
    private fyCpk9 updateKycRetailer;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public sdnyl1() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void aZxk90() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r5.imgUrl1
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 2131165703(0x7f070207, float:1.794563E38)
            r2 = 0
            r3 = 8
            if (r0 != 0) goto L30
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llAddBarangayPic
            r0.setVisibility(r3)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.RelativeLayout r0 = r0.rlReuploadBarangayPic
            r0.setVisibility(r2)
            java.lang.String r0 = r5.imgUrl1
            T extends androidx.databinding.ViewDataBinding r4 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r4
            android.widget.ImageView r4 = r4.ivBaranggayPic
            vUK9P3.vj.teUXU7.zQOAa7.u90216.load(r5, r0, r4, r1)
        L30:
            java.lang.String r0 = r5.imgUrl2
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L55
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llAddBusinessPic
            r0.setVisibility(r3)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.RelativeLayout r0 = r0.rlReuploadBusinessPic
            r0.setVisibility(r2)
            java.lang.String r0 = r5.imgUrl2
            T extends androidx.databinding.ViewDataBinding r4 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r4
            android.widget.ImageView r4 = r4.ivBusinessPic
            vUK9P3.vj.teUXU7.zQOAa7.u90216.load(r5, r0, r4, r1)
        L55:
            java.lang.String r0 = r5.imgUrl3
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L7a
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llAddDtiPic
            r0.setVisibility(r3)
            T extends androidx.databinding.ViewDataBinding r0 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.RelativeLayout r0 = r0.rlReuploadDtiPic
            r0.setVisibility(r2)
            java.lang.String r0 = r5.imgUrl3
            T extends androidx.databinding.ViewDataBinding r2 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r2 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r2
            android.widget.ImageView r2 = r2.ivDtiPic
            vUK9P3.vj.teUXU7.zQOAa7.u90216.load(r5, r0, r2, r1)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.aZxk90():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1 r1, java.util.Date r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.setDate(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1, java.util.Date):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bjtds4() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r9.selectedDate = r0
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r9.startDate = r0
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r9.endDate = r0
            java.util.Calendar r0 = r9.startDate
            java.util.Calendar r1 = r9.selectedDate
            r2 = 1
            int r1 = r1.get(r2)
            r3 = 0
            r0.set(r1, r3, r2)
            java.util.Calendar r0 = r9.endDate
            java.util.Calendar r1 = r9.selectedDate
            int r1 = r1.get(r2)
            int r1 = r1 + 10
            r2 = 11
            r3 = 31
            r0.set(r1, r2, r3)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = new vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62
            vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1$1 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1$1
            r1.<init>(r9)
            r0.<init>(r9, r1)
            java.lang.String r1 = "DDeev"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r0.setCancelText(r1)
            java.lang.String r1 = "DDeeM"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r2 = r0.setSubmitText(r1)
            java.lang.String r7 = "DDeek"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            java.lang.String r8 = "DDeeg"
            java.lang.String r8 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r8)
            java.lang.String r3 = "DDeed"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.String r4 = "DDeea"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            java.lang.String r5 = "DDeeS"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            java.lang.String r6 = "DDeeu"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r2.setLabel(r3, r4, r5, r6, r7, r8)
            java.util.Calendar r1 = r9.selectedDate
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r0.setDate(r1)
            java.util.Calendar r1 = r9.startDate
            java.util.Calendar r2 = r9.endDate
            vUK9P3.v6Lhm3.qp12q6.qkC052.x8dK62 r0 = r0.y49f28(r1, r2)
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2 r0 = r0.build()
            r9.pvTime = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.bjtds4():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dQTWn4() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.businessFlag
            if (r0 == 0) goto L2d
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBusinessPermit
            r1 = 2131165691(0x7f0701fb, float:1.7945606E38)
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit2
            int r0 = r0.getVisibility()
            r1 = 8
            if (r0 != r1) goto L42
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit2
            r2.showView(r0)
            goto L42
        L2d:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBusinessPermit
            r1 = 2131165522(0x7f070152, float:1.7945263E38)
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit2
            r2.hideView(r0)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.dQTWn4():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void eRRij8() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.birFlag
            r0 = r0 ^ 1
            r1.birFlag = r0
            r1.oymXc7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.eRRij8():void");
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
            goto L21
        Lf:
            vUK9P3.vj.teUXU7.ui.xMHqp8.uk7b37 r0 = new vUK9P3.vj.teUXU7.ui.xMHqp8.uk7b37
            r0.<init>()
            androidx.fragment.app.FragmentManager r1 = r3.getSupportFragmentManager()
            java.lang.String r2 = "DDemz"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.show(r1, r2)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.f6i562():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void getState() {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.getState():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.hideView(android.view.View):void");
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
            android.content.Intent r1 = r3.getIntent()
            java.lang.String r2 = "DDeec"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.String r1 = r1.getStringExtra(r2)
            r3.id = r1
            android.content.Intent r1 = r3.getIntent()
            java.lang.String r2 = "DDeeO"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.io.Serializable r1 = r1.getSerializableExtra(r2)
            java.util.Map r1 = (java.util.Map) r1
            r3.mapAll = r1
            java.lang.String r1 = "DDeeo"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r1 = r0.getSerializableExtra(r1)
            java.util.Map r1 = (java.util.Map) r1
            r3.map = r1
            java.lang.String r1 = "DDeei"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r1 = r0.getSerializableExtra(r1)
            java.util.Map r1 = (java.util.Map) r1
            r3.changInfoMapAll = r1
            java.lang.String r1 = "DDeeC"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.fyCpk9 r0 = (vUK9P3.vj.teUXU7.uGmoy8.fyCpk9) r0
            r3.updateKycRetailer = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.initIntent():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iFLvu5 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iFLvu5
            r0.<init>(r1)
            r1.getTaxModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0
            r0.<init>(r1)
            r1.picturerUpLoadModel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.initModel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void initProgress() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            vUK9P3.vj.teUXU7.daLbx7.yk0mN1 r0 = r0.progressView
            java.lang.String r1 = "DDee3"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setProgressText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            vUK9P3.vj.teUXU7.daLbx7.yk0mN1 r0 = r0.progressView
            r1 = 60
            r0.setProgress(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.initProgress():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void lzSa13() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.barangayFlag
            if (r0 == 0) goto L2d
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBaranggayPermit
            r1 = 2131165691(0x7f0701fb, float:1.7945606E38)
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit1
            int r0 = r0.getVisibility()
            r1 = 8
            if (r0 != r1) goto L42
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit1
            r2.showView(r0)
            goto L42
        L2d:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBaranggayPermit
            r1 = 2131165522(0x7f070152, float:1.7945263E38)
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit1
            r2.hideView(r0)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.lzSa13():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void mIx765() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.businessFlag
            r0 = r0 ^ 1
            r1.businessFlag = r0
            r1.dQTWn4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.mIx765():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void next() {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.next():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void oymXc7() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.birFlag
            if (r0 == 0) goto L4e
            r0 = 1
            r3.businessFlag = r0
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBusinessPermit
            r1 = 2131165691(0x7f0701fb, float:1.7945606E38)
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit2
            int r0 = r0.getVisibility()
            r2 = 8
            if (r0 != r2) goto L2f
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit2
            r3.showView(r0)
        L2f:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBir
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llInputBir
            int r0 = r0.getVisibility()
            if (r0 != r2) goto L90
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llInputBir
            r3.showView(r0)
            goto L90
        L4e:
            r0 = 0
            r3.businessFlag = r0
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBusinessPermit
            r1 = 2131165522(0x7f070152, float:1.7945263E38)
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit2
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L72
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llPermit2
            r3.hideView(r0)
        L72:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBir
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llInputBir
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L90
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llInputBir
            r3.hideView(r0)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.oymXc7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void qKuwx7() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.barangayFlag
            r0 = r0 ^ 1
            r1.barangayFlag = r0
            r1.lzSa13()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.qKuwx7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ruSdj1() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.birFlag
            if (r0 == 0) goto L2d
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBir
            r1 = 2131165691(0x7f0701fb, float:1.7945606E38)
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llInputBir
            int r0 = r0.getVisibility()
            r1 = 8
            if (r0 != r1) goto L4e
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llInputBir
            r2.showView(r0)
            goto L4e
        L2d:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.ImageView r0 = r0.ivBir
            r1 = 2131165522(0x7f070152, float:1.7945263E38)
            r0.setImageResource(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llInputBir
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L4e
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.LinearLayout r0 = r0.llInputBir
            r2.hideView(r0)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.ruSdj1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void saveState() {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.saveState():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setDate(java.util.Date r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.canlendar
            r1 = 1
            java.lang.String r2 = "DDemZ"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            if (r0 != r1) goto L1e
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.EditText r0 = r0.tvCalendar1
            java.lang.String r4 = vUK9P3.vj.teUXU7.zQOAa7.futxF6.getTime(r4, r2)
            r0.setText(r4)
            goto L2e
        L1e:
            r1 = 2
            if (r0 != r1) goto L2e
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.EditText r0 = r0.tvCalendar2
            java.lang.String r4 = vUK9P3.vj.teUXU7.zQOAa7.futxF6.getTime(r4, r2)
            r0.setText(r4)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.setDate(java.util.Date):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.showView(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void uPpBQ1() {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.uPpBQ1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void v8GIl3() {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.v8GIl3():void");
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
            r0 = 2131492920(0x7f0c0038, float:1.8609306E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iFLvu5.cZPjc4
    public void getTaxSuccrss(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.hc9BZ1> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r4 = r4.iterator()
        L13:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L27
            java.lang.Object r2 = r4.next()
            vUK9P3.vj.teUXU7.uGmoy8.hc9BZ1 r2 = (vUK9P3.vj.teUXU7.uGmoy8.hc9BZ1) r2
            java.lang.String r2 = r2.getType()
            r1.add(r2)
            goto L13
        L27:
            java.lang.String r4 = "DDemh"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r0.putSerializable(r4, r1)
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r4 = new vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8
            r4.<init>()
            r4.setArguments(r0)
            android.app.FragmentManager r0 = r3.getFragmentManager()
            java.lang.String r1 = "DDemp"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r4.show(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.getTaxSuccrss(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$0$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1867x5031d8b0(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.next()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1867x5031d8b0(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$1$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1868xec9fd50f(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.qKuwx7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1868xec9fd50f(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$10$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1869x88c9d23b(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 2
            r1.selectPhotoFlag = r2
            r1.f6i562()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1869x88c9d23b(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$11$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1870x2537ce9a(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 2
            r1.selectPhotoFlag = r2
            r1.f6i562()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1870x2537ce9a(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$12$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1871xc1a5caf9(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 1
            r1.selectPhotoFlag = r2
            r1.f6i562()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1871xc1a5caf9(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$13$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1872x5e13c758(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 1
            r1.selectPhotoFlag = r2
            r1.f6i562()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1872x5e13c758(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$2$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1873x890dd16e(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIx765()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1873x890dd16e(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$3$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1874x257bcdcd(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.eRRij8()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1874x257bcdcd(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$4$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1875xc1e9ca2c(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1875xc1e9ca2c(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$5$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1876x5e57c68b(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.iFLvu5 r2 = r1.getTaxModel
            r2.getTax()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1876x5e57c68b(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$6$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1877xfac5c2ea(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 2
            r1.canlendar = r2
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2 r2 = r1.pvTime
            r2.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1877xfac5c2ea(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$7$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1878x9733bf49(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 1
            r1.canlendar = r2
            vUK9P3.v6Lhm3.qp12q6.mUdVZ1.wJfbB2 r2 = r1.pvTime
            r2.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1878x9733bf49(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$8$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1879x33a1bba8(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 3
            r1.selectPhotoFlag = r2
            r1.f6i562()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1879x33a1bba8(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initlistener$9$com-vj-gcashperaoutlet-ui-activity-DspApplicationBussinessActivity, reason: not valid java name */
    /* synthetic */ void m1880xd00fb807(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2 = 3
            r1.selectPhotoFlag = r2
            r1.f6i562()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.m1880xd00fb807(android.view.View):void");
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
            r1.initProgress()
            r1.v8GIl3()
            r1.initModel()
            r1.bjtds4()
            r1.uPpBQ1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.onCreate(android.os.Bundle):void");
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
            r1.saveState()
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r0.isRegistered(r1)
            if (r0 == 0) goto L1f
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            r0.unregister(r1)
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.onDestroy():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.onEasyPermissionDenied(int, java.lang.String[]):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.onEasyPermissionGranted(int, java.lang.String[]):void");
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
            if (r0 == r1) goto L22
            r1 = 10033(0x2731, float:1.4059E-41)
            if (r0 == r1) goto L12
            goto L63
        L12:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r0
            android.widget.EditText r0 = r0.etTax
            vUK9P3.vj.teUXU7.jb6uj2.lH4VU1 r3 = (vUK9P3.vj.teUXU7.jb6uj2.lH4VU1) r3
            java.lang.String r3 = r3.getType()
            r0.setText(r3)
            goto L63
        L22:
            vUK9P3.vj.teUXU7.jb6uj2.uCllI3 r3 = (vUK9P3.vj.teUXU7.jb6uj2.uCllI3) r3
            java.lang.String r0 = r3.getTag()
            java.lang.String r1 = "DDemy"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L63
            java.lang.String r3 = r3.getImg()
            boolean r0 = vUK9P3.vj.teUXU7.zQOAa7.hTSOg1.d4tev0(r3)
            if (r0 == 0) goto L59
            boolean r0 = vUK9P3.vj.teUXU7.zQOAa7.hTSOg1.hRZk81(r3)
            if (r0 == 0) goto L4e
            java.lang.String r3 = vUK9P3.vj.teUXU7.zQOAa7.u90216.ndIJB2(r3)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0 r0 = r2.picturerUpLoadModel
            r0.picturerUpLoad(r3)
            return
        L4e:
            r3 = 2131821277(0x7f1102dd, float:1.9275293E38)
            java.lang.String r3 = r2.getString(r3)
            r2.sF5qg6(r3)
            goto L63
        L59:
            r3 = 2131821276(0x7f1102dc, float:1.927529E38)
            java.lang.String r3 = r2.getString(r3)
            r2.sF5qg6(r3)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.onStart():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.picturerUpLoadFail():void");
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
    public void picturerUpLoadSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nXZrN1 r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r5.selectPhotoFlag
            r1 = 3
            r2 = 2131165703(0x7f070207, float:1.794563E38)
            r3 = 0
            r4 = 8
            if (r0 != r1) goto L3c
            java.lang.String r0 = r6.getImg()
            r5.imgUrl3 = r0
            java.lang.String r6 = r6.getKey()
            r5.phoneKey3 = r6
            T extends androidx.databinding.ViewDataBinding r6 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r6 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r6
            android.widget.LinearLayout r6 = r6.llAddDtiPic
            r6.setVisibility(r4)
            T extends androidx.databinding.ViewDataBinding r6 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r6 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r6
            android.widget.RelativeLayout r6 = r6.rlReuploadDtiPic
            r6.setVisibility(r3)
            android.content.Context r6 = r5.mContext
            java.lang.String r0 = r5.imgUrl3
            T extends androidx.databinding.ViewDataBinding r1 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r1
            android.widget.ImageView r1 = r1.ivDtiPic
            vUK9P3.vj.teUXU7.zQOAa7.u90216.load(r6, r0, r1, r2)
            goto L99
        L3c:
            r1 = 2
            if (r0 != r1) goto L6b
            java.lang.String r0 = r6.getImg()
            r5.imgUrl2 = r0
            java.lang.String r6 = r6.getKey()
            r5.phoneKey2 = r6
            T extends androidx.databinding.ViewDataBinding r6 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r6 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r6
            android.widget.LinearLayout r6 = r6.llAddBusinessPic
            r6.setVisibility(r4)
            T extends androidx.databinding.ViewDataBinding r6 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r6 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r6
            android.widget.RelativeLayout r6 = r6.rlReuploadBusinessPic
            r6.setVisibility(r3)
            android.content.Context r6 = r5.mContext
            java.lang.String r0 = r5.imgUrl2
            T extends androidx.databinding.ViewDataBinding r1 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r1
            android.widget.ImageView r1 = r1.ivBusinessPic
            vUK9P3.vj.teUXU7.zQOAa7.u90216.load(r6, r0, r1, r2)
            goto L99
        L6b:
            r1 = 1
            if (r0 != r1) goto L99
            java.lang.String r0 = r6.getImg()
            r5.imgUrl1 = r0
            java.lang.String r6 = r6.getKey()
            r5.phoneKey1 = r6
            T extends androidx.databinding.ViewDataBinding r6 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r6 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r6
            android.widget.LinearLayout r6 = r6.llAddBarangayPic
            r6.setVisibility(r4)
            T extends androidx.databinding.ViewDataBinding r6 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r6 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r6
            android.widget.RelativeLayout r6 = r6.rlReuploadBarangayPic
            r6.setVisibility(r3)
            android.content.Context r6 = r5.mContext
            java.lang.String r0 = r5.imgUrl1
            T extends androidx.databinding.ViewDataBinding r1 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4 r1 = (vUK9P3.vj.teUXU7.yU6WQ2.ntyaP4) r1
            android.widget.ImageView r1 = r1.ivBaranggayPic
            vUK9P3.vj.teUXU7.zQOAa7.u90216.load(r6, r0, r1, r2)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.sdnyl1.picturerUpLoadSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nXZrN1):void");
    }
}
