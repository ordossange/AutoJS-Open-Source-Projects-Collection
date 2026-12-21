package vUK9P3.vj.teUXU7.ui.xL32i4;

import android.view.MotionEvent;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import br.vUK9P3.s9buC4.jHA4n6.yWbTE0;
import java.util.List;
import ucu082.bbvhp7.ptVfJ6.yUUEw2;
import ucu082.yVE3a9.jcUT21;
import vUK9P3.vj.teUXU7.nrbxh9.gDUuo8;
import vUK9P3.vj.teUXU7.nrbxh9.hDrdT4;
import vUK9P3.vj.teUXU7.nrbxh9.hkRa65;
import vUK9P3.vj.teUXU7.nrbxh9.mV3ps0;
import vUK9P3.vj.teUXU7.nrbxh9.nv77n7;
import vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.dpqnk1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.kp7jl6;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.olw9v5;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63;
import vUK9P3.vj.teUXU7.uGmoy8.lIQEp4;
import vUK9P3.vj.teUXU7.uGmoy8.pRtOv7;
import vUK9P3.vj.teUXU7.uGmoy8.sVxhl6;
import vUK9P3.vj.teUXU7.uGmoy8.tTpX63;
import vUK9P3.vj.teUXU7.uGmoy8.tvonv8;
import vUK9P3.vj.teUXU7.uGmoy8.vAbSt0;
import vUK9P3.vj.teUXU7.uGmoy8.vimbV9;
import vUK9P3.vj.teUXU7.uGmoy8.woPZQ0;
import vUK9P3.vj.teUXU7.uGmoy8.xL0qw7;

/* JADX INFO: loaded from: classes2.dex */
public class d9YIR0 extends zoLK42 implements kp7jl6.oTxbX2, olw9v5.z1cji3, zmeJ63.oZE0o0, gUFLu9.qYuXQ6, bQ9gf1.jOKmj8, lQhwE1.xoWr83, dpqnk1.gT5SL2 {
    private lQhwE1 barangayZipcodeModel;
    CheckBox cbSamePermanentAddress;
    private bQ9gf1 cityMunicipalityModel;
    private vimbV9 cmMobilesBean;
    yWbTE0 etBirthdate;
    EditText etBirthplace;
    yWbTE0 etExpiry;
    EditText etFirstName;
    EditText etIdNumber;
    EditText etLastName;
    EditText etMiddleName;
    EditText etMobileNumber;
    EditText etNationality;
    EditText etOccupation;
    EditText etPeHouseNumber;
    EditText etPeStreet;
    EditText etPrHouseNumber;
    EditText etPrStreet;
    mV3ps0 idTypeAdapter;
    List<tTpX63> idTypeList;
    private kp7jl6 idTypeModel;
    LinearLayout layoutPresentAddress;
    xFUQZ7 peBarangayAdapter;
    List<pRtOv7> peBarangayZipcodeList;
    nv77n7 peCityAdapter;
    List<woPZQ0> peCityList;
    hkRa65 peProvinceAdapter;
    List<tvonv8> peProvinceList;
    hDrdT4 peRegionAdapter;
    List<lIQEp4> peRegionList;
    xFUQZ7 prBarangayAdapter;
    List<pRtOv7> prBarangayZipcodeList;
    nv77n7 prCityAdapter;
    List<woPZQ0> prCityList;
    hkRa65 prProvinceAdapter;
    List<tvonv8> prProvinceList;
    hDrdT4 prRegionAdapter;
    List<lIQEp4> prRegionList;
    private xL0qw7 product;
    private gUFLu9 provinceModel;
    private zmeJ63 regionModel;
    private vAbSt0 senderDetails;
    private dpqnk1 smartPadalaSenderDetailsModel;
    gDUuo8 sourceOfIncomeAdapter;
    List<sVxhl6> sourceOfIncomeList;
    private olw9v5 sourceOfIncomeModel;
    Spinner spnrIdType;
    Spinner spnrPEProvince;
    Spinner spnrPERegion;
    Spinner spnrPRProvince;
    Spinner spnrPRRegion;
    Spinner spnrPeBarangay;
    Spinner spnrPeCity;
    Spinner spnrPrBarangay;
    Spinner spnrPrCity;
    Spinner spnrSourceOfIncome;

    /* JADX INFO: renamed from: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$7, reason: invalid class name */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaSenderDetailsActivity$Field;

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
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.AnonymousClass7.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaSenderDetailsActivity$Field = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PeProvince     // Catch: java.lang.NoSuchFieldError -> L17
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17
            L17:
                int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.AnonymousClass7.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaSenderDetailsActivity$Field     // Catch: java.lang.NoSuchFieldError -> L22
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PeCityMunicipality     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.AnonymousClass7.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaSenderDetailsActivity$Field     // Catch: java.lang.NoSuchFieldError -> L2d
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PeBarangayZipcode     // Catch: java.lang.NoSuchFieldError -> L2d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d
            L2d:
                int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.AnonymousClass7.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaSenderDetailsActivity$Field     // Catch: java.lang.NoSuchFieldError -> L38
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrRegion     // Catch: java.lang.NoSuchFieldError -> L38
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L38
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L38
            L38:
                int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.AnonymousClass7.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaSenderDetailsActivity$Field     // Catch: java.lang.NoSuchFieldError -> L43
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrProvince     // Catch: java.lang.NoSuchFieldError -> L43
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.AnonymousClass7.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaSenderDetailsActivity$Field     // Catch: java.lang.NoSuchFieldError -> L4e
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PRCityMunicipality     // Catch: java.lang.NoSuchFieldError -> L4e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.AnonymousClass7.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaSenderDetailsActivity$Field     // Catch: java.lang.NoSuchFieldError -> L59
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrBarangayZipcode     // Catch: java.lang.NoSuchFieldError -> L59
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.AnonymousClass7.<clinit>():void");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class qCNPp4 {
        private static final /* synthetic */ qCNPp4[] $VALUES;
        public static final qCNPp4 PRCityMunicipality;
        public static final qCNPp4 PeBarangayZipcode;
        public static final qCNPp4 PeCityMunicipality;
        public static final qCNPp4 PeProvince;
        public static final qCNPp4 PrBarangayZipcode;
        public static final qCNPp4 PrProvince;
        public static final qCNPp4 PrRegion;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static /* synthetic */ vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4[] $values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PeProvince
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r1 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PeCityMunicipality
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r2 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PeBarangayZipcode
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r3 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrRegion
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r4 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrProvince
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r5 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PRCityMunicipality
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r6 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrBarangayZipcode
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4[] r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4[]{r0, r1, r2, r3, r4, r5, r6}
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.$values():vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4[]");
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
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4
                java.lang.String r1 = "DDeZa"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 0
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PeProvince = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4
                java.lang.String r1 = "DDeZS"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 1
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PeCityMunicipality = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4
                java.lang.String r1 = "DDeZu"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 2
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PeBarangayZipcode = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4
                java.lang.String r1 = "DDeZc"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 3
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrRegion = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4
                java.lang.String r1 = "DDeZO"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 4
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrProvince = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4
                java.lang.String r1 = "DDeZo"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 5
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PRCityMunicipality = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r0 = new vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4
                java.lang.String r1 = "DDeZi"
                java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
                r2 = 6
                r0.<init>(r1, r2)
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrBarangayZipcode = r0
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4[] r0 = $values()
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.$VALUES = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.<clinit>():void");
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.<init>(java.lang.String, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4 valueOf(java.lang.String r1) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r1 = (vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.valueOf(java.lang.String):vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4[] values() {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.$VALUES
                java.lang.Object r0 = r0.clone()
                vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4[] r0 = (vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4[]) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.values():vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4[]");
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
    public d9YIR0() {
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
            r1.idTypeList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.sourceOfIncomeList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.peRegionList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.prRegionList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.peProvinceList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.prProvinceList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.prCityList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.peCityList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.peBarangayZipcodeList = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.prBarangayZipcodeList = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$000(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0 r1, vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4 r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.access$000(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0, vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9 access$100(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.access$100(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.gUFLu9");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1 access$200(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.access$200(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.bQ9gf1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1 access$300(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0 r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.access$300(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.lQhwE1");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bP4r67() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r2.prRegionList
            r0.clear()
            vUK9P3.vj.teUXU7.nrbxh9.hDrdT4 r0 = r2.prRegionAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r1 = r2.prRegionList
            r0.setData(r1)
            android.widget.Spinner r0 = r2.spnrPRRegion
            vUK9P3.vj.teUXU7.nrbxh9.hDrdT4 r1 = r2.prRegionAdapter
            r0.setAdapter(r1)
            android.widget.Spinner r0 = r2.spnrPRRegion
            r0.animate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.bP4r67():void");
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
            Method dump skipped, instruction units count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.blYAh5():boolean");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.c0h5b6():void");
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
            Method dump skipped, instruction units count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.ficio4():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void hTP4d0() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r2.prProvinceList
            r0.clear()
            vUK9P3.vj.teUXU7.nrbxh9.hkRa65 r0 = r2.prProvinceAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r1 = r2.prProvinceList
            r0.setData(r1)
            android.widget.Spinner r0 = r2.spnrPRProvince
            vUK9P3.vj.teUXU7.nrbxh9.hkRa65 r1 = r2.prProvinceAdapter
            r0.setAdapter(r1)
            android.widget.Spinner r0 = r2.spnrPRProvince
            r0.animate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.hTP4d0():void");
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
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.initIntent():void");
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
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.kp7jl6 r0 = r2.idTypeModel
            r0.getIdType()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.olw9v5 r0 = r2.sourceOfIncomeModel
            r0.getSourceOfIncome()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63 r0 = r2.regionModel
            r1 = 1
            r0.getRegion(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63 r0 = r2.regionModel
            r1 = 0
            r0.getRegion(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.loadData():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void niiCK1(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int[] r0 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.AnonymousClass7.$SwitchMap$com$vj$gcashperaoutlet$ui$activity$SmartPadalaSenderDetailsActivity$Field
            int r2 = r2.ordinal()
            r2 = r0[r2]
            switch(r2) {
                case 1: goto L5a;
                case 2: goto L53;
                case 3: goto L4f;
                case 4: goto L26;
                case 5: goto L1c;
                case 6: goto L15;
                case 7: goto L11;
                default: goto L10;
            }
        L10:
            goto L63
        L11:
            r1.oBmSv5()
            goto L63
        L15:
            r1.tLd117()
            r1.oBmSv5()
            goto L63
        L1c:
            r1.hTP4d0()
            r1.tLd117()
            r1.oBmSv5()
            goto L63
        L26:
            android.widget.EditText r2 = r1.etPrHouseNumber
            java.lang.String r0 = "DDer8"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.setText(r0)
            android.widget.EditText r2 = r1.etPrStreet
            r2.setText(r0)
            r1.bP4r67()
            r1.hTP4d0()
            r1.tLd117()
            r1.oBmSv5()
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r2 = r1.senderDetails
            r0 = 0
            r2.setSenderPresentRegion(r0)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zmeJ63 r2 = r1.regionModel
            r0 = 1
            r2.getRegion(r0)
            goto L63
        L4f:
            r1.y17d13()
            goto L63
        L53:
            r1.vZVSQ5()
            r1.y17d13()
            goto L63
        L5a:
            r1.c0h5b6()
            r1.vZVSQ5()
            r1.y17d13()
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.niiCK1(vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void oBmSv5() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r2.prBarangayZipcodeList
            r0.clear()
            vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7 r0 = r2.prBarangayAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r1 = r2.prBarangayZipcodeList
            r0.setData(r1)
            android.widget.Spinner r0 = r2.spnrPrBarangay
            vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7 r1 = r2.prBarangayAdapter
            r0.setAdapter(r1)
            android.widget.Spinner r0 = r2.spnrPrBarangay
            r0.animate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.oBmSv5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void tLd117() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r2.prCityList
            r0.clear()
            vUK9P3.vj.teUXU7.nrbxh9.nv77n7 r0 = r2.prCityAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r1 = r2.prCityList
            r0.setData(r1)
            android.widget.Spinner r0 = r2.spnrPrCity
            vUK9P3.vj.teUXU7.nrbxh9.nv77n7 r1 = r2.prCityAdapter
            r0.setAdapter(r1)
            android.widget.Spinner r0 = r2.spnrPrCity
            r0.animate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.tLd117():void");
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
            Method dump skipped, instruction units count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.vU1t54():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.vZVSQ5():void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.y17d13():void");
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
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.z9VFi4():void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.btnBottomOnclick()
            boolean r0 = r2.blYAh5()
            if (r0 == 0) goto L18
            r2.ficio4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.dpqnk1 r0 = r2.smartPadalaSenderDetailsModel
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r1 = r2.senderDetails
            r0.insertUpdateSenderDetails(r1)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.btnBottomOnclick():void");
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
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.kp7jl6.oTxbX2
    public void fetchIdType(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tTpX63> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tTpX63> r0 = r5.idTypeList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.tTpX63 r0 = new vUK9P3.vj.teUXU7.uGmoy8.tTpX63
            r0.<init>()
            r1 = 0
            r0.setID(r1)
            java.lang.String r1 = "DDerZ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setIDTypeName(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tTpX63> r1 = r5.idTypeList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tTpX63> r0 = r5.idTypeList
            r0.addAll(r6)
            vUK9P3.vj.teUXU7.nrbxh9.mV3ps0 r6 = r5.idTypeAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tTpX63> r0 = r5.idTypeList
            r6.setData(r0)
            android.widget.Spinner r6 = r5.spnrIdType
            vUK9P3.vj.teUXU7.nrbxh9.mV3ps0 r0 = r5.idTypeAdapter
            r6.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            if (r6 == 0) goto L77
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tTpX63> r0 = r5.idTypeList
            if (r0 == 0) goto L77
            java.lang.String r6 = r6.getIDType()
            if (r6 == 0) goto L77
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            java.lang.String r6 = r6.getIDType()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.tTpX63> r0 = vUK9P3.vj.teUXU7.uGmoy8.tTpX63.class
            java.lang.Object r6 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r6, r0)
            vUK9P3.vj.teUXU7.uGmoy8.tTpX63 r6 = (vUK9P3.vj.teUXU7.uGmoy8.tTpX63) r6
            r0 = 0
        L52:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tTpX63> r1 = r5.idTypeList
            int r1 = r1.size()
            if (r1 < 0) goto L77
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tTpX63> r1 = r5.idTypeList
            java.lang.Object r1 = r1.get(r0)
            vUK9P3.vj.teUXU7.uGmoy8.tTpX63 r1 = (vUK9P3.vj.teUXU7.uGmoy8.tTpX63) r1
            long r1 = r1.getID()
            long r3 = r6.getID()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L74
            android.widget.Spinner r6 = r5.spnrIdType
            r6.setSelection(r0)
            goto L77
        L74:
            int r0 = r0 + 1
            goto L52
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchIdType(java.util.List):void");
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
            java.lang.String r1 = "DDerz"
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
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            if (r6 == 0) goto L78
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r5.peBarangayZipcodeList
            if (r0 == 0) goto L78
            java.lang.String r6 = r6.getSenderPermanentBarangayZipcode()
            if (r6 == 0) goto L78
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            java.lang.String r6 = r6.getSenderPermanentBarangayZipcode()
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
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            r0 = 0
            r6.setSenderPermanentBarangayZipcode(r0)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchPermanentBarangayZipcode(java.util.List):void");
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
            java.lang.String r1 = "DDerh"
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
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            if (r4 == 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r3.peCityList
            if (r0 == 0) goto L7a
            java.lang.String r4 = r4.getSenderPermanentCityMunicipality()
            if (r4 == 0) goto L7a
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            java.lang.String r4 = r4.getSenderPermanentCityMunicipality()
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
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            r0 = 0
            r4.setSenderPermanentCityMunicipality(r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchPermanentCityMunicipality(java.util.List):void");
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
            java.lang.String r1 = "DDerp"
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
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            if (r4 == 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r3.peProvinceList
            if (r0 == 0) goto L7a
            java.lang.String r4 = r4.getSenderPermanentProvince()
            if (r4 == 0) goto L7a
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            java.lang.String r4 = r4.getSenderPermanentProvince()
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
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            r0 = 0
            r4.setSenderPermanentProvince(r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchPermanentProvince(java.util.List):void");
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
            java.lang.String r1 = "DDery"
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
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            if (r4 == 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r3.peRegionList
            if (r0 == 0) goto L7a
            java.lang.String r4 = r4.getSenderPermanentRegion()
            if (r4 == 0) goto L7a
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            java.lang.String r4 = r4.getSenderPermanentRegion()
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
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            r0 = 0
            r4.setSenderPermanentRegion(r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchPermanentRegion(java.util.List):void");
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
    public void fetchPresentBarangayZipcode(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r5.prBarangayZipcodeList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.pRtOv7 r0 = new vUK9P3.vj.teUXU7.uGmoy8.pRtOv7
            r0.<init>()
            java.lang.String r1 = "DDerl"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setBarangay(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r1 = r5.prBarangayZipcodeList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r5.prBarangayZipcodeList
            r0.addAll(r6)
            vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7 r6 = r5.prBarangayAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r5.prBarangayZipcodeList
            r6.setData(r0)
            android.widget.Spinner r6 = r5.spnrPrBarangay
            vUK9P3.vj.teUXU7.nrbxh9.xFUQZ7 r0 = r5.prBarangayAdapter
            r6.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            if (r6 == 0) goto L78
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = r5.prBarangayZipcodeList
            if (r0 == 0) goto L78
            java.lang.String r6 = r6.getSenderPresentBarangayZipcode()
            if (r6 == 0) goto L78
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            java.lang.String r6 = r6.getSenderPresentBarangayZipcode()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r0 = vUK9P3.vj.teUXU7.uGmoy8.pRtOv7.class
            java.lang.Object r6 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r6, r0)
            vUK9P3.vj.teUXU7.uGmoy8.pRtOv7 r6 = (vUK9P3.vj.teUXU7.uGmoy8.pRtOv7) r6
            r0 = 0
        L4d:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r1 = r5.prBarangayZipcodeList     // Catch: java.lang.Exception -> L72
            int r1 = r1.size()     // Catch: java.lang.Exception -> L72
            if (r1 < 0) goto L78
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pRtOv7> r1 = r5.prBarangayZipcodeList     // Catch: java.lang.Exception -> L72
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L72
            vUK9P3.vj.teUXU7.uGmoy8.pRtOv7 r1 = (vUK9P3.vj.teUXU7.uGmoy8.pRtOv7) r1     // Catch: java.lang.Exception -> L72
            long r1 = r1.getID()     // Catch: java.lang.Exception -> L72
            long r3 = r6.getID()     // Catch: java.lang.Exception -> L72
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L6f
            android.widget.Spinner r6 = r5.spnrPrBarangay     // Catch: java.lang.Exception -> L72
            r6.setSelection(r0)     // Catch: java.lang.Exception -> L72
            goto L78
        L6f:
            int r0 = r0 + 1
            goto L4d
        L72:
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            r0 = 0
            r6.setSenderPresentBarangayZipcode(r0)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchPresentBarangayZipcode(java.util.List):void");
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
    public void fetchPresentCityMunicipality(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r3.prCityList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.woPZQ0 r0 = new vUK9P3.vj.teUXU7.uGmoy8.woPZQ0
            r0.<init>()
            java.lang.String r1 = "DDerq"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setCityMunicipality(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r1 = r3.prCityList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r3.prCityList
            r0.addAll(r4)
            vUK9P3.vj.teUXU7.nrbxh9.nv77n7 r4 = r3.prCityAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r3.prCityList
            r4.setData(r0)
            android.widget.Spinner r4 = r3.spnrPrCity
            vUK9P3.vj.teUXU7.nrbxh9.nv77n7 r0 = r3.prCityAdapter
            r4.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            if (r4 == 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = r3.prCityList
            if (r0 == 0) goto L7a
            java.lang.String r4 = r4.getSenderPresentCityMunicipality()
            if (r4 == 0) goto L7a
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            java.lang.String r4 = r4.getSenderPresentCityMunicipality()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r0 = vUK9P3.vj.teUXU7.uGmoy8.woPZQ0.class
            java.lang.Object r4 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r4, r0)
            vUK9P3.vj.teUXU7.uGmoy8.woPZQ0 r4 = (vUK9P3.vj.teUXU7.uGmoy8.woPZQ0) r4
            r0 = 0
        L4d:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r1 = r3.prCityList     // Catch: java.lang.Exception -> L74
            int r1 = r1.size()     // Catch: java.lang.Exception -> L74
            if (r1 < 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.woPZQ0> r1 = r3.prCityList     // Catch: java.lang.Exception -> L74
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L74
            vUK9P3.vj.teUXU7.uGmoy8.woPZQ0 r1 = (vUK9P3.vj.teUXU7.uGmoy8.woPZQ0) r1     // Catch: java.lang.Exception -> L74
            java.lang.String r1 = r1.getCityMunicipality()     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r4.getCityMunicipality()     // Catch: java.lang.Exception -> L74
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L71
            android.widget.Spinner r4 = r3.spnrPrCity     // Catch: java.lang.Exception -> L74
            r4.setSelection(r0)     // Catch: java.lang.Exception -> L74
            goto L7a
        L71:
            int r0 = r0 + 1
            goto L4d
        L74:
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            r0 = 0
            r4.setSenderPresentCityMunicipality(r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchPresentCityMunicipality(java.util.List):void");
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
    public void fetchPresentProvince(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r3.prProvinceList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.tvonv8 r0 = new vUK9P3.vj.teUXU7.uGmoy8.tvonv8
            r0.<init>()
            java.lang.String r1 = "DDerV"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setProvince(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r1 = r3.prProvinceList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r3.prProvinceList
            r0.addAll(r4)
            vUK9P3.vj.teUXU7.nrbxh9.hkRa65 r4 = r3.prProvinceAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r3.prProvinceList
            r4.setData(r0)
            android.widget.Spinner r4 = r3.spnrPRProvince
            vUK9P3.vj.teUXU7.nrbxh9.hkRa65 r0 = r3.prProvinceAdapter
            r4.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            if (r4 == 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = r3.prProvinceList
            if (r0 == 0) goto L7a
            java.lang.String r4 = r4.getSenderPresentProvince()
            if (r4 == 0) goto L7a
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            java.lang.String r4 = r4.getSenderPresentProvince()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r0 = vUK9P3.vj.teUXU7.uGmoy8.tvonv8.class
            java.lang.Object r4 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r4, r0)
            vUK9P3.vj.teUXU7.uGmoy8.tvonv8 r4 = (vUK9P3.vj.teUXU7.uGmoy8.tvonv8) r4
            r0 = 0
        L4d:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r1 = r3.prProvinceList     // Catch: java.lang.Exception -> L74
            int r1 = r1.size()     // Catch: java.lang.Exception -> L74
            if (r1 < 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.tvonv8> r1 = r3.prProvinceList     // Catch: java.lang.Exception -> L74
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L74
            vUK9P3.vj.teUXU7.uGmoy8.tvonv8 r1 = (vUK9P3.vj.teUXU7.uGmoy8.tvonv8) r1     // Catch: java.lang.Exception -> L74
            java.lang.String r1 = r1.getProvince()     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r4.getProvince()     // Catch: java.lang.Exception -> L74
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L71
            android.widget.Spinner r4 = r3.spnrPRProvince     // Catch: java.lang.Exception -> L74
            r4.setSelection(r0)     // Catch: java.lang.Exception -> L74
            goto L7a
        L71:
            int r0 = r0 + 1
            goto L4d
        L74:
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            r0 = 0
            r4.setSenderPresentProvince(r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchPresentProvince(java.util.List):void");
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
    public void fetchPresentRegion(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r3.prRegionList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.lIQEp4 r0 = new vUK9P3.vj.teUXU7.uGmoy8.lIQEp4
            r0.<init>()
            java.lang.String r1 = "DDerv"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setRegion(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r1 = r3.prRegionList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r3.prRegionList
            r0.addAll(r4)
            vUK9P3.vj.teUXU7.nrbxh9.hDrdT4 r4 = r3.prRegionAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r3.prRegionList
            r4.setData(r0)
            android.widget.Spinner r4 = r3.spnrPRRegion
            vUK9P3.vj.teUXU7.nrbxh9.hDrdT4 r0 = r3.prRegionAdapter
            r4.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            if (r4 == 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = r3.prRegionList
            if (r0 == 0) goto L7a
            java.lang.String r4 = r4.getSenderPresentRegion()
            if (r4 == 0) goto L7a
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            java.lang.String r4 = r4.getSenderPresentRegion()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r0 = vUK9P3.vj.teUXU7.uGmoy8.lIQEp4.class
            java.lang.Object r4 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r4, r0)
            vUK9P3.vj.teUXU7.uGmoy8.lIQEp4 r4 = (vUK9P3.vj.teUXU7.uGmoy8.lIQEp4) r4
            r0 = 0
        L4d:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r1 = r3.prRegionList     // Catch: java.lang.Exception -> L74
            int r1 = r1.size()     // Catch: java.lang.Exception -> L74
            if (r1 < 0) goto L7a
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.lIQEp4> r1 = r3.prRegionList     // Catch: java.lang.Exception -> L74
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L74
            vUK9P3.vj.teUXU7.uGmoy8.lIQEp4 r1 = (vUK9P3.vj.teUXU7.uGmoy8.lIQEp4) r1     // Catch: java.lang.Exception -> L74
            java.lang.String r1 = r1.getRegion()     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r4.getRegion()     // Catch: java.lang.Exception -> L74
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L71
            android.widget.Spinner r4 = r3.spnrPRRegion     // Catch: java.lang.Exception -> L74
            r4.setSelection(r0)     // Catch: java.lang.Exception -> L74
            goto L7a
        L71:
            int r0 = r0 + 1
            goto L4d
        L74:
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r4 = r3.senderDetails
            r0 = 0
            r4.setSenderPresentRegion(r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchPresentRegion(java.util.List):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchResubmitRegion(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.olw9v5.z1cji3
    public void fetchSourceOfIncome(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sVxhl6> r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sVxhl6> r0 = r5.sourceOfIncomeList
            r0.clear()
            vUK9P3.vj.teUXU7.uGmoy8.sVxhl6 r0 = new vUK9P3.vj.teUXU7.uGmoy8.sVxhl6
            r0.<init>()
            r1 = 0
            r0.setID(r1)
            java.lang.String r1 = "DDerM"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setSourceOfIncome(r1)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sVxhl6> r1 = r5.sourceOfIncomeList
            r1.add(r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sVxhl6> r0 = r5.sourceOfIncomeList
            r0.addAll(r6)
            vUK9P3.vj.teUXU7.nrbxh9.gDUuo8 r6 = r5.sourceOfIncomeAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sVxhl6> r0 = r5.sourceOfIncomeList
            r6.setData(r0)
            android.widget.Spinner r6 = r5.spnrSourceOfIncome
            vUK9P3.vj.teUXU7.nrbxh9.gDUuo8 r0 = r5.sourceOfIncomeAdapter
            r6.setAdapter(r0)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            if (r6 == 0) goto L77
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sVxhl6> r0 = r5.sourceOfIncomeList
            if (r0 == 0) goto L77
            java.lang.String r6 = r6.getSourceOfIncome()
            if (r6 == 0) goto L77
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r6 = r5.senderDetails
            java.lang.String r6 = r6.getSourceOfIncome()
            java.lang.Class<vUK9P3.vj.teUXU7.uGmoy8.sVxhl6> r0 = vUK9P3.vj.teUXU7.uGmoy8.sVxhl6.class
            java.lang.Object r6 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.zv0fd4(r6, r0)
            vUK9P3.vj.teUXU7.uGmoy8.sVxhl6 r6 = (vUK9P3.vj.teUXU7.uGmoy8.sVxhl6) r6
            r0 = 0
        L52:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sVxhl6> r1 = r5.sourceOfIncomeList
            int r1 = r1.size()
            if (r1 < 0) goto L77
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.sVxhl6> r1 = r5.sourceOfIncomeList
            java.lang.Object r1 = r1.get(r0)
            vUK9P3.vj.teUXU7.uGmoy8.sVxhl6 r1 = (vUK9P3.vj.teUXU7.uGmoy8.sVxhl6) r1
            long r1 = r1.getID()
            long r3 = r6.getID()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L74
            android.widget.Spinner r6 = r5.spnrSourceOfIncome
            r6.setSelection(r0)
            goto L77
        L74:
            int r0 = r0 + 1
            goto L52
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.fetchSourceOfIncome(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.dpqnk1.gT5SL2
    public void insertUpdateSenderDetailsResponse(vUK9P3.vj.teUXU7.uGmoy8.mBpRa4 r3) {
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
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r0 = r2.senderDetails
            java.lang.String r3 = r3.getMessage()
            r0.setID(r3)
            r2.ficio4()
            android.content.Intent r3 = new android.content.Intent
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.ckoad9.class
            r3.<init>(r2, r0)
            java.lang.String r0 = "DDerk"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.vj.teUXU7.uGmoy8.xL0qw7 r1 = r2.product
            r3.putExtra(r0, r1)
            java.lang.String r0 = "DDerg"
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.insertUpdateSenderDetailsResponse(vUK9P3.vj.teUXU7.uGmoy8.mBpRa4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$refreshUI$0$com-vj-gcashperaoutlet-ui-activity-SmartPadalaSenderDetailsActivity, reason: not valid java name */
    /* synthetic */ void m1763xe953535e(android.widget.CompoundButton r2, boolean r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r3 == 0) goto Lf
            android.widget.LinearLayout r2 = r1.layoutPresentAddress
            r3 = 8
            r2.setVisibility(r3)
            goto L2f
        Lf:
            android.widget.LinearLayout r2 = r1.layoutPresentAddress
            r3 = 0
            r2.setVisibility(r3)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r2 = r1.senderDetails
            r2.setSameAsPermanent(r3)
            vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0$qCNPp4 r2 = vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.qCNPp4.PrRegion
            r1.niiCK1(r2)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r2 = r1.senderDetails
            r3 = 0
            r2.setSenderPresentProvince(r3)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r2 = r1.senderDetails
            r2.setSenderPresentCityMunicipality(r3)
            vUK9P3.vj.teUXU7.uGmoy8.vAbSt0 r2 = r1.senderDetails
            r2.setSenderPresentBarangayZipcode(r3)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.m1763xe953535e(android.widget.CompoundButton, boolean):void");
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.onCreate(android.os.Bundle):void");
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
            r0 = 2131493032(0x7f0c00a8, float:1.8609533E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xL32i4.d9YIR0.setContentId():int");
    }
}
