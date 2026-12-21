package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.Spinner;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.vj.teUXU7.nrbxh9.hDrdT4;
import vUK9P3.vj.teUXU7.nrbxh9.hkRa65;
import vUK9P3.vj.teUXU7.nrbxh9.nv77n7;
import vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mHN4j0;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63;
import vUK9P3.vj.teUXU7.uGmoy8.lIQEp4;
import vUK9P3.vj.teUXU7.uGmoy8.pRtOv7;
import vUK9P3.vj.teUXU7.uGmoy8.q1t8V5;
import vUK9P3.vj.teUXU7.uGmoy8.tvonv8;
import vUK9P3.vj.teUXU7.uGmoy8.vAbSt0;
import vUK9P3.vj.teUXU7.uGmoy8.vimbV9;
import vUK9P3.vj.teUXU7.uGmoy8.woPZQ0;
import vUK9P3.vj.teUXU7.uGmoy8.xL0qw7;

/* JADX INFO: loaded from: classes2.dex */
public class ckoad9 extends zoLK42 implements zmeJ63.oZE0o0, gUFLu9.qYuXQ6, bQ9gf1.jOKmj8, lQhwE1.xoWr83, mHN4j0.joacf0 {
    private lQhwE1 barangayZipcodeModel;
    private q1t8V5 beneficiaryDetails;
    private mHN4j0 beneficiaryDetailsModel;
    private bQ9gf1 cityMunicipalityModel;
    private vimbV9 cmMobilesBean;
    EditText etFirstName;
    EditText etLastName;
    EditText etMiddleName;
    EditText etMobileNumber;
    EditText etPeHouseNumber;
    EditText etPeStreet;
    xFUQZ7 peBarangayAdapter;
    List<pRtOv7> peBarangayZipcodeList;
    nv77n7 peCityAdapter;
    List<woPZQ0> peCityList;
    hkRa65 peProvinceAdapter;
    List<tvonv8> peProvinceList;
    hDrdT4 peRegionAdapter;
    List<lIQEp4> peRegionList;
    private xL0qw7 product;
    private gUFLu9 provinceModel;
    private zmeJ63 regionModel;
    private vAbSt0 senderDetails;
    Spinner spnrPEProvince;
    Spinner spnrPERegion;
    Spinner spnrPeBarangay;
    Spinner spnrPeCity;

    /* JADX INFO: renamed from: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field;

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
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.AnonymousClass4.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.PeProvince     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.AnonymousClass4.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field     // Catch: java.lang.NoSuchFieldError -> L22
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.PeCityMunicipality     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.AnonymousClass4.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field     // Catch: java.lang.NoSuchFieldError -> L2d
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.PeBarangayZipcode     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.AnonymousClass4.<clinit>():void");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class qCNPp4 {
        private static final /* synthetic */ qCNPp4[] $VALUES;
        public static final qCNPp4 PeBarangayZipcode;
        public static final qCNPp4 PeCityMunicipality;
        public static final qCNPp4 PeProvince;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static /* synthetic */ vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4[] $values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r0 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.PeProvince
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.PeCityMunicipality
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r2 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.PeBarangayZipcode
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4[] r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4[]{r0, r1, r2}
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.$values():vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4[]");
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
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4
                java.lang.String r1 = "DDeMA"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.PeProvince = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4
                java.lang.String r1 = "DDeM6"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 1
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.PeCityMunicipality = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4
                java.lang.String r1 = "DDeM5"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 2
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.PeBarangayZipcode = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4[] r0 = $values()
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private qCNPp4(java.lang.String r2, int r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4 r1 = (vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.valueOf(java.lang.String):vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4[] r0 = (vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4.values():vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4[]");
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
    public ckoad9() {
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
            r1.peRegionList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.peProvinceList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.peCityList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.peBarangayZipcodeList = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9 r1, vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4 r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.niiCK1(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9, vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9 access$100(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9 r1 = r1.provinceModel
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1 access$200(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1 r1 = r1.cityMunicipalityModel
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.access$200(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1 access$300(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1 r1 = r1.barangayZipcodeModel
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.access$300(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private boolean blYAh5() {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.blYAh5():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void c0h5b6() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r2.peProvinceList
            r0.clear()
            vUK9P3.vj.teUXU7.nrbxh9.hkRa65 r0 = r2.peProvinceAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r1 = r2.peProvinceList
            r0.setData(r1)
            android.widget.Spinner r0 = r2.spnrPEProvince
            vUK9P3.vj.teUXU7.nrbxh9.hkRa65 r1 = r2.peProvinceAdapter
            r0.setAdapter(r1)
            android.widget.Spinner r0 = r2.spnrPEProvince
            r0.animate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.c0h5b6():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ficio4() {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.ficio4():void");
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
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r0 = new vUK9P3.vj.teUXU7.uGmoy8.q1t8V5
            r0.<init>()
            r2.beneficiaryDetails = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeEJ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r0 = (vUK9P3.vj.teUXU7.uGmoy8.vimbV9) r0
            r2.cmMobilesBean = r0
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = "DDeE4"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r0 = (vUK9P3.vj.teUXU7.uGmoy8.xL0qw7) r0
            r2.product = r0
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            r0.init(r2)
            java.lang.String r0 = "DDeEw"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getStringValue(r0)
            if (r0 == 0) goto L4d
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.q1t8V5> r1 = vUK9P3.vj.teUXU7.uGmoy8.q1t8V5.class
            java.lang.Object r0 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r0 = (vUK9P3.vj.teUXU7.uGmoy8.q1t8V5) r0
            r2.beneficiaryDetails = r0
        L4d:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63
            r0.<init>(r2)
            r2.regionModel = r0
            r0.setRegionListener(r2)
            vUK9P3.vj.teUXU7.nrbxh9.hDrdT4 r0 = new vUK9P3.vj.teUXU7.nrbxh9.hDrdT4
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r1 = r2.peRegionList
            r0.<init>(r2, r2, r1)
            r2.peRegionAdapter = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9
            r0.<init>(r2)
            r2.provinceModel = r0
            r0.setProvinceListener(r2)
            vUK9P3.vj.teUXU7.nrbxh9.hkRa65 r0 = new vUK9P3.vj.teUXU7.nrbxh9.hkRa65
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r1 = r2.peProvinceList
            r0.<init>(r2, r2, r1)
            r2.peProvinceAdapter = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1
            r0.<init>(r2)
            r2.cityMunicipalityModel = r0
            r0.setProvinceListener(r2)
            vUK9P3.vj.teUXU7.nrbxh9.nv77n7 r0 = new vUK9P3.vj.teUXU7.nrbxh9.nv77n7
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r1 = r2.peCityList
            r0.<init>(r2, r2, r1)
            r2.peCityAdapter = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1
            r0.<init>(r2)
            r2.barangayZipcodeModel = r0
            r0.setBarangayZipcodeListener(r2)
            vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7 r0 = new vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r1 = r2.peBarangayZipcodeList
            r0.<init>(r2, r2, r1)
            r2.peBarangayAdapter = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mHN4j0 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mHN4j0
            r0.<init>(r2)
            r2.beneficiaryDetailsModel = r0
            r0.setSmartPadalaBeneficiaryDetailsListener(r2)
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            r0.init(r2)
            java.lang.String r0 = "DDeE1"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getStringValue(r0)
            if (r0 == 0) goto Lc0
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.vAbSt0> r1 = vUK9P3.vj.teUXU7.uGmoy8.vAbSt0.class
            java.lang.Object r0 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r0, r1)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r0 = (vUK9P3.vj.teUXU7.uGmoy8.vAbSt0) r0
            r2.senderDetails = r0
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.initIntent():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void loadData() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63 r0 = r2.regionModel
            r1 = 0
            r0.getRegion(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.loadData():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void niiCK1(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.qCNPp4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.AnonymousClass4.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaBenefciaryDetailsActivity$Field
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L22
            r0 = 2
            if (r2 == r0) goto L1b
            r0 = 3
            if (r2 == r0) goto L17
            goto L2b
        L17:
            r1.y17d13()
            goto L2b
        L1b:
            r1.vZVSQ5()
            r1.y17d13()
            goto L2b
        L22:
            r1.c0h5b6()
            r1.vZVSQ5()
            r1.y17d13()
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.niiCK1(vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$qCNPp4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vU1t54() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDeER"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.setTitle(r0)
            java.lang.String r0 = "DDeEW"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.setBtnNextTitle(r0)
            r0 = 2131297486(0x7f0904ce, float:1.8212918E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.Spinner r0 = (android.widget.Spinner) r0
            r2.spnrPERegion = r0
            r0 = 2131297485(0x7f0904cd, float:1.8212916E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.Spinner r0 = (android.widget.Spinner) r0
            r2.spnrPEProvince = r0
            r0 = 2131297484(0x7f0904cc, float:1.8212914E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.Spinner r0 = (android.widget.Spinner) r0
            r2.spnrPeCity = r0
            r0 = 2131297483(0x7f0904cb, float:1.8212912E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.Spinner r0 = (android.widget.Spinner) r0
            r2.spnrPeBarangay = r0
            r0 = 2131296577(0x7f090141, float:1.8211075E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.etFirstName = r0
            r0 = 2131296585(0x7f090149, float:1.821109E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.etMiddleName = r0
            r0 = 2131296582(0x7f090146, float:1.8211085E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.etLastName = r0
            r0 = 2131296586(0x7f09014a, float:1.8211093E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.etMobileNumber = r0
            r0 = 2131296591(0x7f09014f, float:1.8211103E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.etPeHouseNumber = r0
            r0 = 2131296592(0x7f090150, float:1.8211105E38)
            android.view.View r0 = r2.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            r2.etPeStreet = r0
            r2.z9VFi4()
            android.widget.Spinner r0 = r2.spnrPERegion
            vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$1 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$1
            r1.<init>(r2)
            r0.setOnItemSelectedListener(r1)
            android.widget.Spinner r0 = r2.spnrPEProvince
            vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$2 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$2
            r1.<init>(r2)
            r0.setOnItemSelectedListener(r1)
            android.widget.Spinner r0 = r2.spnrPeCity
            vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$3 r1 = new vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9$3
            r1.<init>(r2)
            r0.setOnItemSelectedListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.vU1t54():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vZVSQ5() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r2.peCityList
            r0.clear()
            vUK9P3.vj.teUXU7.nrbxh9.nv77n7 r0 = r2.peCityAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r1 = r2.peCityList
            r0.setData(r1)
            android.widget.Spinner r0 = r2.spnrPeCity
            vUK9P3.vj.teUXU7.nrbxh9.nv77n7 r1 = r2.peCityAdapter
            r0.setAdapter(r1)
            android.widget.Spinner r0 = r2.spnrPeCity
            r0.animate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.vZVSQ5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void y17d13() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r2.peBarangayZipcodeList
            r0.clear()
            vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7 r0 = r2.peBarangayAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r1 = r2.peBarangayZipcodeList
            r0.setData(r1)
            android.widget.Spinner r0 = r2.spnrPeBarangay
            vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7 r1 = r2.peBarangayAdapter
            r0.setAdapter(r1)
            android.widget.Spinner r0 = r2.spnrPeBarangay
            r0.animate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.y17d13():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void z9VFi4() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r0 = r2.beneficiaryDetails
            if (r0 == 0) goto L49
            android.widget.EditText r1 = r2.etFirstName
            java.lang.String r0 = r0.getBeneficiaryFirstName()
            r1.setText(r0)
            android.widget.EditText r0 = r2.etMiddleName
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r1 = r2.beneficiaryDetails
            java.lang.String r1 = r1.getBeneficiaryMiddleName()
            r0.setText(r1)
            android.widget.EditText r0 = r2.etLastName
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r1 = r2.beneficiaryDetails
            java.lang.String r1 = r1.getBeneficiaryLastName()
            r0.setText(r1)
            android.widget.EditText r0 = r2.etMobileNumber
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r1 = r2.beneficiaryDetails
            java.lang.String r1 = r1.getBeneficiaryMobileNumber()
            r0.setText(r1)
            android.widget.EditText r0 = r2.etPeHouseNumber
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r1 = r2.beneficiaryDetails
            java.lang.String r1 = r1.getBeneficiaryPermanentAddress1()
            r0.setText(r1)
            android.widget.EditText r0 = r2.etPeStreet
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r1 = r2.beneficiaryDetails
            java.lang.String r1 = r1.getBeneficiaryPermanentAddress2()
            r0.setText(r1)
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.z9VFi4():void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.btnBottomOnclick()
            boolean r0 = r3.blYAh5()
            if (r0 == 0) goto L26
            r3.ficio4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mHN4j0 r0 = r3.beneficiaryDetailsModel
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r1 = r3.senderDetails
            java.lang.Object r1 = r1.getID()
            java.lang.String r1 = r1.toString()
            int r1 = java.lang.Integer.parseInt(r1)
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r2 = r3.beneficiaryDetails
            r0.insertUpdateBeneficiaryDetails(r1, r2)
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.btnBottomOnclick():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1.xoWr83
    public void fetchPermanentBarangayZipcode(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r5.peBarangayZipcodeList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.pRtOv7 r0 = new vUK9P3.vj.teUXU7.uGmoy8.pRtOv7
            r0.<init>()
            java.lang.String r1 = "DDeEk"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setBarangay(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r1 = r5.peBarangayZipcodeList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r5.peBarangayZipcodeList
            r0.addAll(r6)
            vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7 r6 = r5.peBarangayAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r5.peBarangayZipcodeList
            r6.setData(r0)
            android.widget.Spinner r6 = r5.spnrPeBarangay
            vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7 r0 = r5.peBarangayAdapter
            r6.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r6 = r5.beneficiaryDetails
            if (r6 == 0) goto L78
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r5.peBarangayZipcodeList
            if (r0 == 0) goto L78
            java.lang.String r6 = r6.getBeneficiaryPermanentBarangayZipcode()
            if (r6 == 0) goto L78
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r6 = r5.beneficiaryDetails
            java.lang.String r6 = r6.getBeneficiaryPermanentBarangayZipcode()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = vUK9P3.vj.teUXU7.uGmoy8.pRtOv7.class
            java.lang.Object r6 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r6, r0)
            vUK9P3.vj.teUXU7.uGmoy8.pRtOv7 r6 = (vUK9P3.vj.teUXU7.uGmoy8.pRtOv7) r6
            r0 = 0
        L4d:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r1 = r5.peBarangayZipcodeList     // Catch: java.lang.Exception -> L72
            int r1 = r1.size()     // Catch: java.lang.Exception -> L72
            if (r1 < 0) goto L78
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r1 = r5.peBarangayZipcodeList     // Catch: java.lang.Exception -> L72
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L72
            vUK9P3.vj.teUXU7.uGmoy8.pRtOv7 r1 = (vUK9P3.vj.teUXU7.uGmoy8.pRtOv7) r1     // Catch: java.lang.Exception -> L72
            long r1 = r1.getID()     // Catch: java.lang.Exception -> L72
            long r3 = r6.getID()     // Catch: java.lang.Exception -> L72
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L6f
            android.widget.Spinner r6 = r5.spnrPeBarangay     // Catch: java.lang.Exception -> L72
            r6.setSelection(r0)     // Catch: java.lang.Exception -> L72
            goto L78
        L6f:
            int r0 = r0 + 1
            goto L4d
        L72:
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r6 = r5.beneficiaryDetails
            r0 = 0
            r6.setBeneficiaryPermanentBarangayZipcode(r0)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.fetchPermanentBarangayZipcode(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1.jOKmj8
    public void fetchPermanentCityMunicipality(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r3.peCityList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.woPZQ0 r0 = new vUK9P3.vj.teUXU7.uGmoy8.woPZQ0
            r0.<init>()
            java.lang.String r1 = "DDeEg"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setCityMunicipality(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r1 = r3.peCityList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r3.peCityList
            r0.addAll(r4)
            vUK9P3.vj.teUXU7.nrbxh9.nv77n7 r4 = r3.peCityAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r3.peCityList
            r4.setData(r0)
            android.widget.Spinner r4 = r3.spnrPeCity
            vUK9P3.vj.teUXU7.nrbxh9.nv77n7 r0 = r3.peCityAdapter
            r4.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r4 = r3.beneficiaryDetails
            if (r4 == 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r3.peCityList
            if (r0 == 0) goto L7a
            java.lang.String r4 = r4.getBeneficiaryPermanentCityMunicipality()
            if (r4 == 0) goto L7a
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r4 = r3.beneficiaryDetails
            java.lang.String r4 = r4.getBeneficiaryPermanentCityMunicipality()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = vUK9P3.vj.teUXU7.uGmoy8.woPZQ0.class
            java.lang.Object r4 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r4, r0)
            vUK9P3.vj.teUXU7.uGmoy8.woPZQ0 r4 = (vUK9P3.vj.teUXU7.uGmoy8.woPZQ0) r4
            r0 = 0
        L4d:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r1 = r3.peCityList     // Catch: java.lang.Exception -> L74
            int r1 = r1.size()     // Catch: java.lang.Exception -> L74
            if (r1 < 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r1 = r3.peCityList     // Catch: java.lang.Exception -> L74
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L74
            vUK9P3.vj.teUXU7.uGmoy8.woPZQ0 r1 = (vUK9P3.vj.teUXU7.uGmoy8.woPZQ0) r1     // Catch: java.lang.Exception -> L74
            java.lang.String r1 = r1.getCityMunicipality()     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r4.getCityMunicipality()     // Catch: java.lang.Exception -> L74
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L71
            android.widget.Spinner r4 = r3.spnrPeCity     // Catch: java.lang.Exception -> L74
            r4.setSelection(r0)     // Catch: java.lang.Exception -> L74
            goto L7a
        L71:
            int r0 = r0 + 1
            goto L4d
        L74:
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r4 = r3.beneficiaryDetails
            r0 = 0
            r4.setBeneficiaryPermanentCityMunicipality(r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.fetchPermanentCityMunicipality(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9.qYuXQ6
    public void fetchPermanentProvince(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r3.peProvinceList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.tvonv8 r0 = new vUK9P3.vj.teUXU7.uGmoy8.tvonv8
            r0.<init>()
            java.lang.String r1 = "DDeEd"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setProvince(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r1 = r3.peProvinceList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r3.peProvinceList
            r0.addAll(r4)
            vUK9P3.vj.teUXU7.nrbxh9.hkRa65 r4 = r3.peProvinceAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r3.peProvinceList
            r4.setData(r0)
            android.widget.Spinner r4 = r3.spnrPEProvince
            vUK9P3.vj.teUXU7.nrbxh9.hkRa65 r0 = r3.peProvinceAdapter
            r4.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r4 = r3.beneficiaryDetails
            if (r4 == 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r3.peProvinceList
            if (r0 == 0) goto L7a
            java.lang.String r4 = r4.getBeneficiaryPermanentProvince()
            if (r4 == 0) goto L7a
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r4 = r3.beneficiaryDetails
            java.lang.String r4 = r4.getBeneficiaryPermanentProvince()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = vUK9P3.vj.teUXU7.uGmoy8.tvonv8.class
            java.lang.Object r4 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r4, r0)
            vUK9P3.vj.teUXU7.uGmoy8.tvonv8 r4 = (vUK9P3.vj.teUXU7.uGmoy8.tvonv8) r4
            r0 = 0
        L4d:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r1 = r3.peProvinceList     // Catch: java.lang.Exception -> L74
            int r1 = r1.size()     // Catch: java.lang.Exception -> L74
            if (r1 < 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r1 = r3.peProvinceList     // Catch: java.lang.Exception -> L74
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L74
            vUK9P3.vj.teUXU7.uGmoy8.tvonv8 r1 = (vUK9P3.vj.teUXU7.uGmoy8.tvonv8) r1     // Catch: java.lang.Exception -> L74
            java.lang.String r1 = r1.getProvince()     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r4.getProvince()     // Catch: java.lang.Exception -> L74
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L71
            android.widget.Spinner r4 = r3.spnrPEProvince     // Catch: java.lang.Exception -> L74
            r4.setSelection(r0)     // Catch: java.lang.Exception -> L74
            goto L7a
        L71:
            int r0 = r0 + 1
            goto L4d
        L74:
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r4 = r3.beneficiaryDetails
            r0 = 0
            r4.setBeneficiaryPermanentProvince(r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.fetchPermanentProvince(java.util.List):void");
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
    public void fetchPermanentRegion(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r3.peRegionList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.lIQEp4 r0 = new vUK9P3.vj.teUXU7.uGmoy8.lIQEp4
            r0.<init>()
            java.lang.String r1 = "DDeEa"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setRegion(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r1 = r3.peRegionList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r3.peRegionList
            r0.addAll(r4)
            vUK9P3.vj.teUXU7.nrbxh9.hDrdT4 r4 = r3.peRegionAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r3.peRegionList
            r4.setData(r0)
            android.widget.Spinner r4 = r3.spnrPERegion
            vUK9P3.vj.teUXU7.nrbxh9.hDrdT4 r0 = r3.peRegionAdapter
            r4.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r4 = r3.beneficiaryDetails
            if (r4 == 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r3.peRegionList
            if (r0 == 0) goto L7a
            java.lang.String r4 = r4.getBeneficiaryPermanentRegion()
            if (r4 == 0) goto L7a
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r4 = r3.beneficiaryDetails
            java.lang.String r4 = r4.getBeneficiaryPermanentRegion()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = vUK9P3.vj.teUXU7.uGmoy8.lIQEp4.class
            java.lang.Object r4 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r4, r0)
            vUK9P3.vj.teUXU7.uGmoy8.lIQEp4 r4 = (vUK9P3.vj.teUXU7.uGmoy8.lIQEp4) r4
            r0 = 0
        L4d:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r1 = r3.peRegionList     // Catch: java.lang.Exception -> L74
            int r1 = r1.size()     // Catch: java.lang.Exception -> L74
            if (r1 < 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r1 = r3.peRegionList     // Catch: java.lang.Exception -> L74
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L74
            vUK9P3.vj.teUXU7.uGmoy8.lIQEp4 r1 = (vUK9P3.vj.teUXU7.uGmoy8.lIQEp4) r1     // Catch: java.lang.Exception -> L74
            java.lang.String r1 = r1.getRegion()     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r4.getRegion()     // Catch: java.lang.Exception -> L74
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L71
            android.widget.Spinner r4 = r3.spnrPERegion     // Catch: java.lang.Exception -> L74
            r4.setSelection(r0)     // Catch: java.lang.Exception -> L74
            goto L7a
        L71:
            int r0 = r0 + 1
            goto L4d
        L74:
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r4 = r3.beneficiaryDetails
            r0 = 0
            r4.setBeneficiaryPermanentRegion(r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.fetchPermanentRegion(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1.xoWr83
    public void fetchPresentBarangayZipcode(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.fetchPresentBarangayZipcode(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1.jOKmj8
    public void fetchPresentCityMunicipality(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.fetchPresentCityMunicipality(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9.qYuXQ6
    public void fetchPresentProvince(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.fetchPresentProvince(java.util.List):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.fetchPresentRegion(java.util.List):void");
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.fetchResubmitRegion(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mHN4j0.joacf0
    public void insertUpdateBeneficiaryDetailsResponse(vUK9P3.vj.teUXU7.uGmoy8.mBpRa4 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r3.getStatus()
            if (r0 == 0) goto L38
            vUK9P3.vj.teUXU7.uGmoy8.q1t8V5 r0 = r2.beneficiaryDetails
            java.lang.String r3 = r3.getMessage()
            r0.setId(r3)
            r2.ficio4()
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.yEbiW2.class
            r3.<init>(r2, r0)
            java.lang.String r0 = "DDeES"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r1 = r2.product
            r3.putExtra(r0, r1)
            java.lang.String r0 = "DDeEu"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vimbV9 r1 = r2.cmMobilesBean
            r3.putExtra(r0, r1)
            r2.startActivity(r3)
            goto L3f
        L38:
            java.lang.String r3 = r3.getMessage()
            r2.sF5qg6(r3)
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.insertUpdateBeneficiaryDetailsResponse(vUK9P3.vj.teUXU7.uGmoy8.mBpRa4):void");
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
            r1.vU1t54()
            r1.loadData()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.onCreate(android.os.Bundle):void");
    }

    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        yUUEw2.bOR6l3(this);
        super.onDestroy();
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
            r0 = 2131493030(0x7f0c00a6, float:1.8609529E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.setContentId():int");
    }
}
