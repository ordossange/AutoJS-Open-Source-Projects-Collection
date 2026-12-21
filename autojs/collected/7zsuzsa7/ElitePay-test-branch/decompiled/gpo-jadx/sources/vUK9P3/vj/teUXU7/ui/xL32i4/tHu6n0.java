package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import java.util.List;
import java.util.Map;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.cpB543.pWL1t3.goLTf9.sz3kN1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hhN2T6;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pkRGo2;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pogwg8;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63;
import vUK9P3.vj.teUXU7.uGmoy8.fyCpk9;
import vUK9P3.vj.teUXU7.uGmoy8.hqqyu4;
import vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8;
import vUK9P3.vj.teUXU7.uGmoy8.sE60U7;
import vUK9P3.vj.teUXU7.uGmoy8.was9A4;
import vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8;
import vUK9P3.vj.teUXU7.yU6WQ2.kiQy53;

/* JADX INFO: loaded from: classes2.dex */
public class tHu6n0 extends sz3kN1<kiQy53> implements hhN2T6.iSpEn8, lHA1d0.ayLYy4, pkRGo2.c9ZDX6, pogwg8.n2bee2, zmeJ63.oZE0o0 {
    private int cityCode;
    private int cityCodeTemp;
    private List<sE60U7> cityList;
    private String compressedImg;
    private List<hqqyu4> filteredProvinceList;
    private was9A4 forReviewDetails;
    private pogwg8 getBaranggayListModel;
    private pkRGo2 getCityListModel;
    private hhN2T6 getProvinceModel;
    private String id;
    private String imgUrl;
    private Map<String, Object> mapAll;
    private String photoKey;
    private lHA1d0 picturerUpLoadModel;
    private int proCode;
    private int proCodeTemp;
    private List<hqqyu4> provinceList;
    private int regCode;
    private int regCodeTemp;
    private List<nAGgQ8> regionList;
    private zmeJ63 regionModel;
    private fhFKB8 selectTypeDialogFragemnt;
    private hqqyu4 selectedProvince;
    private nAGgQ8 selectedRegion;
    private String status;
    private fyCpk9 updateKycRetailer;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public tHu6n0() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.String r0 = "DDeIr"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r1.imgUrl = r0
            r0 = -1
            r1.regCodeTemp = r0
            r1.proCodeTemp = r0
            r1.cityCodeTemp = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cJBx22() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Exception -> L44
            r0.<init>()     // Catch: java.lang.Exception -> L44
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L44
            r1.<init>()     // Catch: java.lang.Exception -> L44
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8> r2 = r4.regionList     // Catch: java.lang.Exception -> L44
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L44
        L15:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L44
            if (r3 == 0) goto L29
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L44
            vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8 r3 = (vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8) r3     // Catch: java.lang.Exception -> L44
            java.lang.String r3 = r3.getRegDesc()     // Catch: java.lang.Exception -> L44
            r1.add(r3)     // Catch: java.lang.Exception -> L44
            goto L15
        L29:
            java.lang.String r2 = "type"
            r0.putSerializable(r2, r1)     // Catch: java.lang.Exception -> L44
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r1 = new vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8     // Catch: java.lang.Exception -> L44
            r1.<init>()     // Catch: java.lang.Exception -> L44
            r4.selectTypeDialogFragemnt = r1     // Catch: java.lang.Exception -> L44
            r1.setArguments(r0)     // Catch: java.lang.Exception -> L44
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r0 = r4.selectTypeDialogFragemnt     // Catch: java.lang.Exception -> L44
            android.app.FragmentManager r1 = r4.getFragmentManager()     // Catch: java.lang.Exception -> L44
            java.lang.String r2 = "region"
            r0.show(r1, r2)     // Catch: java.lang.Exception -> L44
            goto L65
        L44:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDe0n"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            java.lang.String r0 = r0.getLocalizedMessage()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DDe0D"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.lGjyC5.e(r1, r0)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.cJBx22():void");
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
            java.lang.String r2 = "DDeIb"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.show(r1, r2)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.f6i562():void");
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
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.getState():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void hA8xJ3() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hhN2T6 r0 = r2.getProvinceModel
            r0.setGetProvinceListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0 r0 = r2.picturerUpLoadModel
            r0.setPicturerUpLoadListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pkRGo2 r0 = r2.getCityListModel
            r0.setGetCityListListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pogwg8 r0 = r2.getBaranggayListModel
            r0.setGetCityListListener(r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63 r0 = r2.regionModel
            r0.setRegionListener(r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.ImageView r0 = r0.back
            vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$w5EQ72 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$w5EQ72
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.ImageView r0 = r0.ivRegion
            vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$iBdHN6 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$iBdHN6
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.ImageView r0 = r0.ivProvince
            vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$nWgOj8 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$nWgOj8
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.ImageView r0 = r0.ivCity
            vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$tYqgC5 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$tYqgC5
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.ImageView r0 = r0.ivBaranggay
            vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$pIt3w2 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$pIt3w2
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.LinearLayout r0 = r0.llAddStoreFrontPic
            vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$ju9SJ6 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$ju9SJ6
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.RelativeLayout r0 = r0.rlReuploadFrontStorePic
            vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$tJrIS4 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$tJrIS4
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.TextView r0 = r0.next
            vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$vuFSu9 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0$$vuFSu9
            r1.<init>(r2)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.hA8xJ3():void");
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
            java.lang.String r1 = "DDeIv"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r2.status = r1
            java.lang.String r1 = "DDeIM"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r1 = r0.getStringExtra(r1)
            r2.id = r1
            java.lang.String r1 = "DDeIk"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r1 = r0.getSerializableExtra(r1)
            java.util.Map r1 = (java.util.Map) r1
            r2.mapAll = r1
            java.lang.String r1 = "DDeIg"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getStringExtra(r1)
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.was9A4> r1 = vUK9P3.vj.teUXU7.uGmoy8.was9A4.class
            java.lang.Object r0 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.was9A4 r0 = (vUK9P3.vj.teUXU7.uGmoy8.was9A4) r0
            r2.forReviewDetails = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.initIntent():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hhN2T6 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hhN2T6
            r0.<init>(r1)
            r1.getProvinceModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lHA1d0
            r0.<init>(r1)
            r1.picturerUpLoadModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pkRGo2 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pkRGo2
            r0.<init>(r1)
            r1.getCityListModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pogwg8 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pogwg8
            r0.<init>(r1)
            r1.getBaranggayListModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63
            r0.<init>(r1)
            r1.regionModel = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.initModel():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void laaZg1(java.lang.String r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.hqqyu4> r0 = r3.provinceList     // Catch: java.lang.Exception -> L59
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L59
        Lb:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> L59
            if (r1 == 0) goto L24
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> L59
            vUK9P3.vj.teUXU7.uGmoy8.hqqyu4 r1 = (vUK9P3.vj.teUXU7.uGmoy8.hqqyu4) r1     // Catch: java.lang.Exception -> L59
            java.lang.String r2 = r1.getProvDesc()     // Catch: java.lang.Exception -> L59
            boolean r2 = r2.equalsIgnoreCase(r4)     // Catch: java.lang.Exception -> L59
            if (r2 == 0) goto Lb
            r3.selectedProvince = r1     // Catch: java.lang.Exception -> L59
            goto Lb
        L24:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8> r4 = r3.regionList     // Catch: java.lang.Exception -> L59
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L59
        L2a:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> L59
            if (r0 == 0) goto L49
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Exception -> L59
            vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8 r0 = (vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8) r0     // Catch: java.lang.Exception -> L59
            java.lang.String r1 = r0.getRegCode()     // Catch: java.lang.Exception -> L59
            vUK9P3.vj.teUXU7.uGmoy8.hqqyu4 r2 = r3.selectedProvince     // Catch: java.lang.Exception -> L59
            java.lang.String r2 = r2.getRegCode()     // Catch: java.lang.Exception -> L59
            boolean r1 = r1.equalsIgnoreCase(r2)     // Catch: java.lang.Exception -> L59
            if (r1 == 0) goto L2a
            r3.selectedRegion = r0     // Catch: java.lang.Exception -> L59
            goto L2a
        L49:
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding     // Catch: java.lang.Exception -> L59
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r4     // Catch: java.lang.Exception -> L59
            android.widget.EditText r4 = r4.etRegion     // Catch: java.lang.Exception -> L59
            vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8 r0 = r3.selectedRegion     // Catch: java.lang.Exception -> L59
            java.lang.String r0 = r0.getRegDesc()     // Catch: java.lang.Exception -> L59
            r4.setText(r0)     // Catch: java.lang.Exception -> L59
            goto L87
        L59:
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r4
            android.widget.EditText r4 = r4.etRegion
            java.lang.String r0 = "DDeIf"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r4.setText(r0)
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r4
            android.widget.EditText r4 = r4.etProvince
            r4.setText(r0)
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r4
            android.widget.EditText r4 = r4.etCity
            r4.setText(r0)
            T extends androidx.databinding.ViewDataBinding r4 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r4 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r4
            android.widget.EditText r4 = r4.etBarangay
            r4.setText(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.hqqyu4> r4 = r3.provinceList
            r3.filteredProvinceList = r4
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.laaZg1(java.lang.String):void");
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
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.next():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void oknpL6() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r3.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.EditText r0 = r0.etCity
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L24
            r0 = 2131821286(0x7f1102e6, float:1.927531E38)
            java.lang.String r0 = r3.getString(r0)
            r3.sF5qg6(r0)
            return
        L24:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sE60U7> r0 = r3.cityList
            if (r0 == 0) goto L39
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pogwg8 r1 = r3.getBaranggayListModel
            int r2 = r3.cityCode
            java.lang.Object r0 = r0.get(r2)
            vUK9P3.vj.teUXU7.uGmoy8.sE60U7 r0 = (vUK9P3.vj.teUXU7.uGmoy8.sE60U7) r0
            java.lang.String r0 = r0.getCitymunCode()
            r1.getbaranggayList(r0)
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.oknpL6():void");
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
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.saveState():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setData(vUK9P3.vj.teUXU7.uGmoy8.was9A4 r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.was9A4$oH02F5 r5 = r5.getData()
            vUK9P3.vj.teUXU7.uGmoy8.was9A4$a2Bhu7 r5 = r5.getStoreDetails()
            vUK9P3.vj.teUXU7.uGmoy8.was9A4$hKzfD8 r5 = r5.getAddress()
            if (r5 == 0) goto L78
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.EditText r0 = r0.inputUnitNo
            java.lang.String r1 = r5.getUnitStreetNumber()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.EditText r0 = r0.etStreet
            java.lang.String r1 = r5.getStreetName()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.EditText r0 = r0.etProvince
            java.lang.String r1 = r5.getState()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.EditText r0 = r0.etCity
            java.lang.String r1 = r5.getTownCity()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.EditText r0 = r0.etBarangay
            java.lang.String r1 = r5.getBarangay()
            r0.setText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.EditText r0 = r0.etZipCode
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            long r2 = r5.getZipCode()
            java.lang.StringBuilder r5 = r1.append(r2)
            java.lang.String r1 = "DDeIB"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            r0.setText(r5)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.setData(vUK9P3.vj.teUXU7.uGmoy8.was9A4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setProgress() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            vUK9P3.cpB543.pWL1t3.zQOAa7.ghTPH4.mBLAL5(r0, r2)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            vUK9P3.vj.teUXU7.daLbx7.yk0mN1 r0 = r0.progressView
            java.lang.String r1 = "DDeIj"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setProgressText(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            vUK9P3.vj.teUXU7.daLbx7.yk0mN1 r0 = r0.progressView
            r1 = 60
            r0.setProgress(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.setProgress():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.util.Map<java.lang.String, java.lang.Object> t2bLQ4() {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.t2bLQ4():java.util.Map");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vNcwV1() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r4.vkPgY0()     // Catch: java.lang.Exception -> L66
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding     // Catch: java.lang.Exception -> L66
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0     // Catch: java.lang.Exception -> L66
            android.widget.EditText r0 = r0.etRegion     // Catch: java.lang.Exception -> L66
            android.text.Editable r0 = r0.getText()     // Catch: java.lang.Exception -> L66
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L66
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L27
            r0 = 2131821296(0x7f1102f0, float:1.9275331E38)
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Exception -> L66
            r4.sF5qg6(r0)     // Catch: java.lang.Exception -> L66
            return
        L27:
            android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Exception -> L66
            r0.<init>()     // Catch: java.lang.Exception -> L66
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L66
            r1.<init>()     // Catch: java.lang.Exception -> L66
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.hqqyu4> r2 = r4.filteredProvinceList     // Catch: java.lang.Exception -> L66
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L66
        L37:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L66
            if (r3 == 0) goto L4b
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L66
            vUK9P3.vj.teUXU7.uGmoy8.hqqyu4 r3 = (vUK9P3.vj.teUXU7.uGmoy8.hqqyu4) r3     // Catch: java.lang.Exception -> L66
            java.lang.String r3 = r3.getProvDesc()     // Catch: java.lang.Exception -> L66
            r1.add(r3)     // Catch: java.lang.Exception -> L66
            goto L37
        L4b:
            java.lang.String r2 = "type"
            r0.putSerializable(r2, r1)     // Catch: java.lang.Exception -> L66
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r1 = new vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8     // Catch: java.lang.Exception -> L66
            r1.<init>()     // Catch: java.lang.Exception -> L66
            r4.selectTypeDialogFragemnt = r1     // Catch: java.lang.Exception -> L66
            r1.setArguments(r0)     // Catch: java.lang.Exception -> L66
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r0 = r4.selectTypeDialogFragemnt     // Catch: java.lang.Exception -> L66
            android.app.FragmentManager r1 = r4.getFragmentManager()     // Catch: java.lang.Exception -> L66
            java.lang.String r2 = "province"
            r0.show(r1, r2)     // Catch: java.lang.Exception -> L66
            goto L87
        L66:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DDeIN"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r1.<init>(r2)
            java.lang.String r0 = r0.getLocalizedMessage()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "DDe0s"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.lGjyC5.e(r1, r0)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.vNcwV1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vkPgY0() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.filteredProvinceList = r0
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.hqqyu4> r0 = r4.provinceList
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r0.next()
            vUK9P3.vj.teUXU7.uGmoy8.hqqyu4 r1 = (vUK9P3.vj.teUXU7.uGmoy8.hqqyu4) r1
            java.lang.String r2 = r1.getRegCode()
            vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8 r3 = r4.selectedRegion
            java.lang.String r3 = r3.getRegCode()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L12
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.hqqyu4> r2 = r4.filteredProvinceList
            r2.add(r1)
            goto L12
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.vkPgY0():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void xvMyi0() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.EditText r0 = r0.etProvince
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L24
            r0 = 2131821295(0x7f1102ef, float:1.927533E38)
            java.lang.String r0 = r2.getString(r0)
            r2.sF5qg6(r0)
            return
        L24:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.hqqyu4> r0 = r2.provinceList
            if (r0 == 0) goto L33
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pkRGo2 r0 = r2.getCityListModel
            vUK9P3.vj.teUXU7.uGmoy8.hqqyu4 r1 = r2.selectedProvince
            java.lang.String r1 = r1.getProvCode()
            r0.xvMyi0(r1)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.xvMyi0():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63.oZE0o0
    public void fetchPermanentRegion(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.fetchPermanentRegion(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63.oZE0o0
    public void fetchPresentRegion(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.fetchPresentRegion(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63.oZE0o0
    public void fetchResubmitRegion(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.nAGgQ8> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.regionList = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.fetchResubmitRegion(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pogwg8.n2bee2
    public void getBaranggayListSuccessful(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tVwsR0> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Exception -> L42
            r0.<init>()     // Catch: java.lang.Exception -> L42
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L42
            r1.<init>()     // Catch: java.lang.Exception -> L42
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L42
        L13:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Exception -> L42
            if (r2 == 0) goto L27
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Exception -> L42
            vUK9P3.vj.teUXU7.uGmoy8.tVwsR0 r2 = (vUK9P3.vj.teUXU7.uGmoy8.tVwsR0) r2     // Catch: java.lang.Exception -> L42
            java.lang.String r2 = r2.getBrgyDesc()     // Catch: java.lang.Exception -> L42
            r1.add(r2)     // Catch: java.lang.Exception -> L42
            goto L13
        L27:
            java.lang.String r4 = "type"
            r0.putSerializable(r4, r1)     // Catch: java.lang.Exception -> L42
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r4 = new vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8     // Catch: java.lang.Exception -> L42
            r4.<init>()     // Catch: java.lang.Exception -> L42
            r3.selectTypeDialogFragemnt = r4     // Catch: java.lang.Exception -> L42
            r4.setArguments(r0)     // Catch: java.lang.Exception -> L42
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r4 = r3.selectTypeDialogFragemnt     // Catch: java.lang.Exception -> L42
            android.app.FragmentManager r0 = r3.getFragmentManager()     // Catch: java.lang.Exception -> L42
            java.lang.String r1 = "baranggay"
            r4.show(r0, r1)     // Catch: java.lang.Exception -> L42
            goto L63
        L42:
            r4 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DDe07"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            java.lang.String r4 = r4.getLocalizedMessage()
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r0 = "DDe08"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.lGjyC5.e(r0, r4)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.getBaranggayListSuccessful(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.pkRGo2.c9ZDX6
    public void getCityListSuccessful(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sE60U7> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r3.cityList = r4     // Catch: java.lang.Exception -> L44
            android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Exception -> L44
            r0.<init>()     // Catch: java.lang.Exception -> L44
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L44
            r1.<init>()     // Catch: java.lang.Exception -> L44
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L44
        L15:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Exception -> L44
            if (r2 == 0) goto L29
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Exception -> L44
            vUK9P3.vj.teUXU7.uGmoy8.sE60U7 r2 = (vUK9P3.vj.teUXU7.uGmoy8.sE60U7) r2     // Catch: java.lang.Exception -> L44
            java.lang.String r2 = r2.getCitymunDesc()     // Catch: java.lang.Exception -> L44
            r1.add(r2)     // Catch: java.lang.Exception -> L44
            goto L15
        L29:
            java.lang.String r4 = "type"
            r0.putSerializable(r4, r1)     // Catch: java.lang.Exception -> L44
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r4 = new vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8     // Catch: java.lang.Exception -> L44
            r4.<init>()     // Catch: java.lang.Exception -> L44
            r3.selectTypeDialogFragemnt = r4     // Catch: java.lang.Exception -> L44
            r4.setArguments(r0)     // Catch: java.lang.Exception -> L44
            vUK9P3.vj.teUXU7.ui.xMHqp8.fhFKB8 r4 = r3.selectTypeDialogFragemnt     // Catch: java.lang.Exception -> L44
            android.app.FragmentManager r0 = r3.getFragmentManager()     // Catch: java.lang.Exception -> L44
            java.lang.String r1 = "city"
            r4.show(r0, r1)     // Catch: java.lang.Exception -> L44
            goto L65
        L44:
            r4 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DDe0e"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            java.lang.String r4 = r4.getLocalizedMessage()
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r0 = "DDe0m"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.lGjyC5.e(r0, r4)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.getCityListSuccessful(java.util.List):void");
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
            r0 = 2131492914(0x7f0c0032, float:1.8609293E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hhN2T6.iSpEn8
    public void getProvinceSuccrss(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.hqqyu4> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.provinceList = r2
            vUK9P3.vj.teUXU7.uGmoy8.was9A4 r2 = r1.forReviewDetails
            vUK9P3.vj.teUXU7.uGmoy8.was9A4$oH02F5 r2 = r2.getData()
            vUK9P3.vj.teUXU7.uGmoy8.was9A4$a2Bhu7 r2 = r2.getStoreDetails()
            vUK9P3.vj.teUXU7.uGmoy8.was9A4$hKzfD8 r2 = r2.getAddress()
            java.lang.String r2 = r2.getState()
            r1.laaZg1(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.getProvinceSuccrss(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$intiListener$0$com-vj-gcashperaoutlet-ui-activity-ApplicationApplyActivity, reason: not valid java name */
    /* synthetic */ void m1882x7dc61114(android.view.View r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.m1882x7dc61114(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$intiListener$1$com-vj-gcashperaoutlet-ui-activity-ApplicationApplyActivity, reason: not valid java name */
    /* synthetic */ void m1883x383bb195(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cJBx22()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.m1883x383bb195(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$intiListener$2$com-vj-gcashperaoutlet-ui-activity-ApplicationApplyActivity, reason: not valid java name */
    /* synthetic */ void m1884xf2b15216(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.vNcwV1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.m1884xf2b15216(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$intiListener$3$com-vj-gcashperaoutlet-ui-activity-ApplicationApplyActivity, reason: not valid java name */
    /* synthetic */ void m1885xad26f297(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.xvMyi0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.m1885xad26f297(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$intiListener$4$com-vj-gcashperaoutlet-ui-activity-ApplicationApplyActivity, reason: not valid java name */
    /* synthetic */ void m1886x679c9318(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.oknpL6()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.m1886x679c9318(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$intiListener$5$com-vj-gcashperaoutlet-ui-activity-ApplicationApplyActivity, reason: not valid java name */
    /* synthetic */ void m1887x22123399(android.view.View r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.m1887x22123399(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$intiListener$6$com-vj-gcashperaoutlet-ui-activity-ApplicationApplyActivity, reason: not valid java name */
    /* synthetic */ void m1888xdc87d41a(android.view.View r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.m1888xdc87d41a(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$intiListener$7$com-vj-gcashperaoutlet-ui-activity-ApplicationApplyActivity, reason: not valid java name */
    /* synthetic */ void m1889x96fd749b(android.view.View r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.m1889x96fd749b(android.view.View):void");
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
            r1.initModel()
            r1.hA8xJ3()
            r1.setProgress()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63 r2 = r1.regionModel
            r2.getResubmitRegion()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.hhN2T6 r2 = r1.getProvinceModel
            r2.getProvince()
            r1.getState()
            vUK9P3.vj.teUXU7.uGmoy8.was9A4 r2 = r1.forReviewDetails
            r1.setData(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.onCreate(android.os.Bundle):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.onDestroy():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.onEasyPermissionDenied(int, java.lang.String[]):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.onEasyPermissionGranted(int, java.lang.String[]):void");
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
    public void onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4 r5) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.onStart():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.picturerUpLoadFail():void");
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
            java.lang.String r0 = r3.getKey()
            r2.photoKey = r0
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.LinearLayout r0 = r0.llAddStoreFrontPic
            r1 = 8
            r0.setVisibility(r1)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.RelativeLayout r0 = r0.rlReuploadFrontStorePic
            r1 = 0
            r0.setVisibility(r1)
            com.bumptech.glide.RequestManager r0 = com.bumptech.glide.Glide.with(r2)
            java.lang.String r3 = r3.getImg()
            com.bumptech.glide.RequestBuilder r3 = r0.load(r3)
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.kiQy53 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.kiQy53) r0
            android.widget.ImageView r0 = r0.ivFrontStorePic
            r3.into(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.picturerUpLoadSuccessful(vUK9P3.vj.teUXU7.uGmoy8.nXZrN1):void");
    }
}
