package vUK9P3.vj.teUXU7.ui.xMHqp8;

import android.app.Dialog;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.util.List;
import vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4;
import vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1;
import vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1;
import vUK9P3.vj.teUXU7.daLbx7.mNNOw9;
import vUK9P3.vj.teUXU7.jb6uj2.m9oL75;
import vUK9P3.vj.teUXU7.nrbxh9.ilCuX3;
import vUK9P3.vj.teUXU7.nrbxh9.jLxVG1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.daGSV1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jDUrA1;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mooSu4;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qTLwL3;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vEhoI8;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wchcb3;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.xYhHs4;
import vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zT0Bc6;
import vUK9P3.vj.teUXU7.uGmoy8.cwOSf8;
import vUK9P3.vj.teUXU7.uGmoy8.gdhzj0;
import vUK9P3.vj.teUXU7.uGmoy8.kiZGW9;
import vUK9P3.vj.teUXU7.uGmoy8.suLQA6;
import vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2;
import vUK9P3.zOFa35.vx6kA6.qVqlx5;

/* JADX INFO: loaded from: classes2.dex */
public class x9zIi0 extends sPTVn4<fC2rl2> implements View.OnClickListener, zvvOD1.h6Xwi8, sjeWq8.xRT3r2, vEhoI8.wPQwc8, mooSu4.mPArs9, zT0Bc6.nqN848, SwipeRefreshLayout.OnRefreshListener, xYhHs4.mStRQ7, daGSV1.eVoPJ8, jDUrA1.sR7WZ4, wchcb3.nkoWO1, qTLwL3.mH4Fk7, mfzmO0.qMCvS9, nVMTx3.cipjL8 {
    long adPopupstartTime;
    private mfzmO0 adSettingsModel;
    ilCuX3 adapter;
    m9oL75 adsEvent;
    private jLxVG1 allTransactiongsAdapter;
    private String applicationTDStatus;
    private RelativeLayout buyLoad;
    boolean carouselAdClicked;
    int carouselCurrentPosition;
    int carouselPreviousPosition;
    cwOSf8 carouselSetting;
    long carouselStartTime;
    qVqlx5 carouselView;
    private boolean completedRequirements;
    private mNNOw9 credits;
    Dialog dialog;
    private RelativeLayout emptyLayout;
    public String firstDaySmsReminder;
    boolean flagAmlaExamDialog;
    boolean flagStart;
    private zT0Bc6 getOrderListModell;
    bI0rj2 guideDialog;
    private View headerView;
    boolean isCarouselDisplayed;
    private boolean isFirstFlagNokyc;
    private boolean isFirstFlagNokyc14Day;
    private boolean isFirstFlagOneBtn;
    private boolean isFirstFlagOneBtn14Day;
    private boolean isFirstFlagTowBtn;
    private boolean isFirstFlagTowBtn14Day;
    boolean isUpdateDialogDisplayed;
    private ImageView ivProgress;
    private List<kiZGW9.bBf6I4> list;
    private LinearLayout llSetTarget;
    private LinearLayout llSliderAds;
    private LinearLayout llTarget;
    private LinearLayout ll_amla_expiring;
    private LinearLayout ll_amla_retake;
    private LinearLayout ll_application_unfinished;
    private LinearLayout ll_change_kyc;
    private LinearLayout ll_compelete_kyc;
    private LinearLayout ll_declined_trial_day_expired;
    private LinearLayout ll_do_it;
    private LinearLayout ll_expired_permit;
    private LinearLayout ll_expired_permit_not_verified;
    private LinearLayout ll_expiring_permit;
    private LinearLayout ll_pending_expiring_permit;
    private LinearLayout ll_permit_not_verified;
    private LinearLayout ll_renew_expired_permit;
    private LinearLayout ll_renew_permit;
    private LinearLayout ll_review_detail;
    private LinearLayout ll_trial_day_expired;
    private LinearLayout ll_verifie_fail;
    private LinearLayout ll_verifie_success;
    private LinearLayout ll_waiting_for;
    private LinearLayout ll_waiting_for_trial_expired;
    private boolean logoutCarouselLog;
    private nVMTx3 logoutModel;
    private kOZnw1 mDialog;
    private double nowAmount;
    gdhzj0 popUpItem;
    cwOSf8 popUpSetting;
    private ProgressBar profilebar;
    private xYhHs4 queryMessageCountInboxModel;
    RecyclerView rSliderAd;
    private String reason;
    private TextView reloadHistory;
    private wchcb3 requirementsReminderModel;
    private qTLwL3 retailerResubmitRenewalStatusModel;
    private RelativeLayout rlCashIn;
    private RelativeLayout rlDevWebview;
    private RelativeLayout rlGoPay;
    private RelativeLayout rlPartner;
    private RelativeLayout rlPayBill;
    private RelativeLayout rlPuregold;
    private RelativeLayout rlRemit;
    private RelativeLayout rl_header_dialog;
    private sjeWq8 searchCreditsModel;
    private mooSu4 searchTargeValueModel;
    private vEhoI8 searchTargetProgressModel;
    public String secondDaySmsReminder;
    private jDUrA1 serviceTypeListModel;
    private List<suLQA6> serviceTypeResponseList;
    private TextView setTarget;
    private boolean showSuccessTip;
    List<gdhzj0> sliderDataArrayList;
    List<gdhzj0> sliderItems;
    cwOSf8 sliderSetting;
    long sliderStartTime;
    private double targetAmount;
    private TextView target_amount;
    boolean tnapIsVisible;
    private String trialPeriodDays;
    private TextView tvReloadWallet;
    private ImageView tvSettings;
    private TextView tvSliderViewAll;
    private TextView tv_access_level_not_verified;
    private TextView tv_amla_card_description;
    private TextView tv_amla_card_title;
    private TextView tv_dismiss;
    private TextView tv_learn_more;
    private String type;
    gRKF69 updataDialog;
    private String verificationEcpayStatus;
    private daGSV1 versionUpdataModel;
    private TextView viewAllTransactions;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public x9zIi0() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>()
            r0 = 4636737291354636288(0x4059000000000000, double:100.0)
            r2.nowAmount = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.list = r0
            r0 = 1
            r2.isFirstFlagTowBtn = r0
            r2.isFirstFlagTowBtn14Day = r0
            r2.isFirstFlagOneBtn = r0
            r2.isFirstFlagOneBtn14Day = r0
            r2.isFirstFlagNokyc = r0
            r2.isFirstFlagNokyc14Day = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.serviceTypeResponseList = r0
            r0 = 0
            r2.logoutCarouselLog = r0
            r2.isCarouselDisplayed = r0
            r2.flagStart = r0
            r2.flagAmlaExamDialog = r0
            r2.tnapIsVisible = r0
            r2.isUpdateDialogDisplayed = r0
            r2.carouselAdClicked = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0 access$000(vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0 r1 = r1.adSettingsModel
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.access$000(vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0):vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$100(vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.vjpeq4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.access$100(vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void access$200(vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0 r1, boolean r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.jIH6E1(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.access$200(vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0, boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void awlS90() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r3.secondDaySmsReminder
            int r1 = java.lang.Integer.parseInt(r1)
            r2 = 0
            if (r0 > r1) goto L1a
            android.widget.LinearLayout r0 = r3.ll_verifie_fail
            r0.setVisibility(r2)
            goto L27
        L1a:
            android.widget.LinearLayout r0 = r3.ll_declined_trial_day_expired
            r0.setVisibility(r2)
            android.widget.LinearLayout r0 = r3.ll_change_kyc
            r0.setVisibility(r2)
            r3.ldS8a8()
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.awlS90():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bPS8N0(long r10, java.lang.String r12, java.lang.String r13) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r10 = r9.preferencesHelper
            java.lang.String r11 = "DDm8A"
            java.lang.String r11 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r11)
            boolean r10 = r10.getBooleanValue(r11)
            if (r10 != 0) goto L5e
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r10 = r9.preferencesHelper
            java.lang.String r12 = "DDm86"
            java.lang.String r12 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r12)
            boolean r10 = r10.getBooleanValue(r12)
            if (r10 != 0) goto L5e
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r10 = r9.preferencesHelper
            r0 = 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r10.putBooleanValue(r11, r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r10 = r9.preferencesHelper
            r10.putStringValue(r12, r13)
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r10 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r1 = r9.mContext
            r11 = 2131820978(0x7f1101b2, float:1.9274686E38)
            java.lang.String r5 = r9.getString(r11)
            r11 = 2131820797(0x7f1100fd, float:1.927432E38)
            java.lang.String r6 = r9.getString(r11)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$iOUY06 r7 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$iOUY06
            r7.<init>(r9)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$s2qMy0 r8 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$s2qMy0
            r8.<init>(r9, r13)
            r2 = 12
            java.lang.String r3 = "DDm85"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0 = r10
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.mDialog = r10
            r10.show()
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.bPS8N0(long, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bRJ5S3() {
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
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.wzCHO6> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.wzCHO6.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDm8G"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r2 = 1
            r0.putExtra(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.bRJ5S3():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bqUUw6(int r11) {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 10
            if (r11 != r0) goto L16
            boolean r1 = r10.isFirstFlagTowBtn
            if (r1 != 0) goto Le
            return
        Le:
            r1 = 2131820755(0x7f1100d3, float:1.9274234E38)
            java.lang.String r1 = r10.getString(r1)
            goto L38
        L16:
            boolean r1 = r10.isFirstFlagTowBtn14Day
            if (r1 != 0) goto L1b
            return
        L1b:
            r1 = 2131821327(0x7f11030f, float:1.9275394E38)
            java.lang.String r1 = r10.getString(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r2 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r3 = "DDm8J"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            java.lang.String r2 = r2.getString(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r1 = java.lang.String.format(r1, r2)
        L38:
            r5 = r1
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r1 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r3 = r10.mContext
            r2 = 2131820686(0x7f11008e, float:1.9274094E38)
            java.lang.String r6 = r10.getString(r2)
            r2 = 2131820683(0x7f11008b, float:1.9274088E38)
            java.lang.String r7 = r10.getString(r2)
            r2 = 2131820797(0x7f1100fd, float:1.927432E38)
            java.lang.String r8 = r10.getString(r2)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$aYqmP0 r9 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$aYqmP0
            r9.<init>(r10)
            r4 = 11
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10.mDialog = r1
            r1.show()
            r1 = 0
            if (r11 != r0) goto L75
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r11 = r10.preferencesHelper
            java.lang.String r0 = "DDm84"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r11.putBooleanValue(r0, r1)
            goto L84
        L75:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r11 = r10.preferencesHelper
            java.lang.String r0 = "DDm8w"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r11.putBooleanValue(r0, r1)
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.bqUUw6(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cGb5U8() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.completedRequirements
            if (r0 == 0) goto L46
            java.lang.String r0 = "DDm7P"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.verificationEcpayStatus
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1b
            r2.onmgw3()
            goto L49
        L1b:
            java.lang.String r0 = "DDm7B"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.verificationEcpayStatus
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L34
            boolean r0 = r2.showSuccessTip
            if (r0 != 0) goto L49
            android.widget.LinearLayout r0 = r2.ll_verifie_success
            r1 = 0
            r0.setVisibility(r1)
            goto L49
        L34:
            java.lang.String r0 = "DDm7j"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = r2.verificationEcpayStatus
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L49
            r2.awlS90()
            goto L49
        L46:
            r2.jK4Vt1()
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.cGb5U8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void cTsej3() {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.cTsej3():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void d4Ehr3() {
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
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.tHu6n0.class
            r0.<init>(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.d4Ehr3():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dNjdI5(vUK9P3.vj.teUXU7.uGmoy8.vUJqz0 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.getCount()
            if (r0 != 0) goto L17
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r3
            android.widget.TextView r3 = r3.newsCount
            r0 = 8
            r3.setVisibility(r0)
            goto L5d
        L17:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r0
            android.widget.TextView r0 = r0.newsCount
            r1 = 0
            r0.setVisibility(r1)
            int r0 = r3.getCount()
            r1 = 99
            if (r0 <= r1) goto L39
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r3
            android.widget.TextView r3 = r3.newsCount
            java.lang.String r0 = "DDm8D"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r3.setText(r0)
            goto L5d
        L39:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r0
            android.widget.TextView r0 = r0.newsCount
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r3 = r3.getCount()
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = "DDm87"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.setText(r3)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.dNjdI5(vUK9P3.vj.teUXU7.uGmoy8.vUJqz0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dy9Rz4() {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = r12.preferencesHelper
            r1 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "DDm8L"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.putBooleanValue(r3, r2)
            r12.flagAmlaExamDialog = r1
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r5 = r12.mContext
            r1 = 2131821038(0x7f1101ee, float:1.9274808E38)
            java.lang.String r1 = r12.getString(r1)
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r2 = r12.preferencesHelper
            java.lang.String r3 = "DDm8t"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            long r6 = r2.getLongValue(r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r7 = java.lang.String.format(r1, r2)
            r1 = 2131821037(0x7f1101ed, float:1.9274806E38)
            java.lang.String r1 = r12.getString(r1)
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r2 = r12.preferencesHelper
            long r2 = r2.getLongValue(r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r8 = java.lang.String.format(r1, r2)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$tqA3z4 r11 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$tqA3z4
            r11.<init>(r12)
            r6 = 11
            java.lang.String r9 = "DDm8x"
            java.lang.String r9 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r9)
            java.lang.String r10 = "DDm82"
            java.lang.String r10 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r10)
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r12.mDialog = r0
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.dy9Rz4():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void dzBDh8(android.view.View r4) {
        /*
            Method dump skipped, instruction units count: 883
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.dzBDh8(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void goToAmla() {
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
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.b0DWB4.class
            r0.<init>(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.goToAmla():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void gwpHe3() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.showDialog()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.gwpHe3():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void iXz8P1() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r3.secondDaySmsReminder
            int r1 = java.lang.Integer.parseInt(r1)
            r2 = 0
            if (r0 > r1) goto L36
            android.widget.LinearLayout r0 = r3.ll_verifie_fail
            r0.setVisibility(r2)
            android.widget.LinearLayout r0 = r3.ll_review_detail
            r0.setVisibility(r2)
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r3.firstDaySmsReminder
            int r1 = java.lang.Integer.parseInt(r1)
            if (r0 != r1) goto L4c
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            r3.vLPEO2(r0)
            goto L4c
        L36:
            android.widget.LinearLayout r0 = r3.ll_declined_trial_day_expired
            r0.setVisibility(r2)
            android.widget.LinearLayout r0 = r3.ll_change_kyc
            r0.setVisibility(r2)
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            r3.vLPEO2(r0)
            r3.ldS8a8()
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.iXz8P1():void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.daGSV1 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.daGSV1
            androidx.fragment.app.FragmentActivity r1 = r2.getActivity()
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.versionUpdataModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.searchCreditsModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mooSu4 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mooSu4
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.searchTargeValueModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vEhoI8 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vEhoI8
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.searchTargetProgressModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zT0Bc6 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zT0Bc6
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.getOrderListModell = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.xYhHs4 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.xYhHs4
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.queryMessageCountInboxModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jDUrA1 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jDUrA1
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.serviceTypeListModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wchcb3 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wchcb3
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.requirementsReminderModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qTLwL3 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qTLwL3
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.retailerResubmitRenewalStatusModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0
            android.content.Context r1 = r2.mContext
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.adSettingsModel = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3 r0 = new vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3
            androidx.fragment.app.FragmentActivity r1 = r2.getActivity()
            vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0 r1 = (vUK9P3.cpB543.pWL1t3.goLTf9.i0BuE0) r1
            r0.<init>(r1)
            r2.logoutModel = r0
            androidx.fragment.app.FragmentActivity r0 = r2.getActivity()
            android.app.FragmentManager r0 = r0.getFragmentManager()
            java.lang.String r1 = "DDm7Z"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.app.Fragment r0 = r0.findFragmentByTag(r1)
            if (r0 != 0) goto L9b
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0 r0 = r2.adSettingsModel
            r0.getAddSettings()
        L9b:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.sliderItems = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.initModel():void");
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
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = r2.preferencesHelper
            java.lang.String r0 = "DDm7z"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3.getStringValue(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L25
            android.widget.LinearLayout r0 = r2.llSetTarget
            r1 = 0
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.llTarget
            r1 = 8
            r0.setVisibility(r1)
            goto L28
        L25:
            r2.setTarget(r0)
        L28:
            r2.nd5Bw8()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.initProgress():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jIH6E1(boolean r13) {
        /*
            r12 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.gdhzj0> r0 = r12.sliderDataArrayList     // Catch: java.lang.Exception -> L61
            if (r0 != 0) goto Lf
            int r0 = r0.size()     // Catch: java.lang.Exception -> L61
            if (r0 <= 0) goto L82
        Lf:
            int r0 = r12.carouselPreviousPosition     // Catch: java.lang.Exception -> L61
            int r1 = r12.carouselCurrentPosition     // Catch: java.lang.Exception -> L61
            if (r0 != r1) goto L16
            goto L36
        L16:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.gdhzj0> r1 = r12.sliderDataArrayList     // Catch: java.lang.Exception -> L61
            int r1 = r1.size()     // Catch: java.lang.Exception -> L61
            int r1 = r1 + (-1)
            if (r0 != r1) goto L29
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.gdhzj0> r0 = r12.sliderDataArrayList     // Catch: java.lang.Exception -> L61
            int r0 = r0.size()     // Catch: java.lang.Exception -> L61
        L26:
            int r1 = r0 + (-1)
            goto L36
        L29:
            int r0 = r12.carouselCurrentPosition     // Catch: java.lang.Exception -> L61
            int r1 = r12.carouselPreviousPosition     // Catch: java.lang.Exception -> L61
            if (r0 >= r1) goto L32
            int r1 = r0 + 1
            goto L36
        L32:
            if (r0 == 0) goto L35
            goto L26
        L35:
            r1 = 0
        L36:
            if (r13 == 0) goto L3a
            int r1 = r12.carouselCurrentPosition     // Catch: java.lang.Exception -> L61
        L3a:
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L61
            long r4 = r12.carouselStartTime     // Catch: java.lang.Exception -> L61
            long r10 = r2 - r4
            r2 = 0
            int r13 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r13 <= 0) goto L5a
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0 r6 = r12.adSettingsModel     // Catch: java.lang.Exception -> L61
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.gdhzj0> r13 = r12.sliderDataArrayList     // Catch: java.lang.Exception -> L61
            java.lang.Object r13 = r13.get(r1)     // Catch: java.lang.Exception -> L61
            r7 = r13
            vUK9P3.vj.teUXU7.uGmoy8.gdhzj0 r7 = (vUK9P3.vj.teUXU7.uGmoy8.gdhzj0) r7     // Catch: java.lang.Exception -> L61
            java.lang.String r8 = "Carousel Tile"
            java.lang.String r9 = "view_promotion"
            r6.logEvent(r7, r8, r9, r10)     // Catch: java.lang.Exception -> L61
        L5a:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L61
            r12.carouselStartTime = r0     // Catch: java.lang.Exception -> L61
            goto L82
        L61:
            r13 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DDm7b"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            java.lang.String r13 = r13.getMessage()
            java.lang.StringBuilder r13 = r0.append(r13)
            java.lang.String r13 = r13.toString()
            java.lang.String r0 = "DDm7N"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.lGjyC5.e(r0, r13)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.jIH6E1(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void jK4Vt1() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r3.secondDaySmsReminder
            int r1 = java.lang.Integer.parseInt(r1)
            r2 = 0
            if (r0 > r1) goto L1a
            android.widget.LinearLayout r0 = r3.ll_application_unfinished
            r0.setVisibility(r2)
            goto L27
        L1a:
            android.widget.LinearLayout r0 = r3.ll_declined_trial_day_expired
            r0.setVisibility(r2)
            android.widget.LinearLayout r0 = r3.ll_change_kyc
            r0.setVisibility(r2)
            r3.ldS8a8()
        L27:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.jK4Vt1():void");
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
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.lNRRb5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void ldS8a8() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.cTsej3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.ldS8a8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void lodMM5(int r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131821000(0x7f1101c8, float:1.927473E38)
            java.lang.String r5 = r9.getString(r0)
            java.lang.String r0 = r9.secondDaySmsReminder
            int r0 = java.lang.Integer.parseInt(r0)
            if (r10 <= r0) goto L37
            boolean r0 = r9.isFirstFlagOneBtn14Day
            if (r0 != 0) goto L19
            return
        L19:
            r0 = 2131821327(0x7f11030f, float:1.9275394E38)
            java.lang.String r0 = r9.getString(r0)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r2 = "DDm89"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.String r1 = r1.getString(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            goto L5e
        L37:
            boolean r0 = r9.isFirstFlagOneBtn
            if (r0 != 0) goto L3c
            return
        L3c:
            java.lang.String r0 = r9.secondDaySmsReminder
            int r0 = java.lang.Integer.parseInt(r0)
            int r0 = r0 + 1
            java.lang.String r1 = r9.trialPeriodDays
            int r1 = java.lang.Integer.parseInt(r1)
            int r0 = r0 - r1
            r1 = 2131820755(0x7f1100d3, float:1.9274234E38)
            java.lang.String r1 = r9.getString(r1)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = java.lang.String.format(r1, r0)
        L5e:
            r4 = r0
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r2 = r9.mContext
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$w5EQ72 r8 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$w5EQ72
            r8.<init>(r9)
            r3 = 8
            java.lang.String r6 = "DDm8r"
            java.lang.String r6 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r6)
            java.lang.String r7 = "DDm8X"
            java.lang.String r7 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r7)
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.mDialog = r0
            r0.show()
            java.lang.String r0 = r9.secondDaySmsReminder
            int r0 = java.lang.Integer.parseInt(r0)
            r1 = 0
            if (r10 <= r0) goto L9a
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r10 = r9.preferencesHelper
            java.lang.String r0 = "DDm8H"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r10.putBooleanValue(r0, r2)
            r9.isFirstFlagOneBtn14Day = r1
            goto Lab
        L9a:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r10 = r9.preferencesHelper
            java.lang.String r0 = "DDm8K"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r10.putBooleanValue(r0, r2)
            r9.isFirstFlagOneBtn = r1
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.lodMM5(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void nd5Bw8() {
        /*
            r8 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            double r0 = r8.nowAmount
            double r2 = r8.targetAmount
            double r4 = r0 / r2
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r1 = -2
            r2 = 0
            if (r0 > 0) goto L2c
            android.widget.ProgressBar r0 = r8.profilebar
            r3 = 100
            r0.setProgress(r3)
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r0.<init>(r1, r1)
            r1 = 1132920832(0x43870000, float:270.0)
            int r1 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.aOLNT6.z8qBx0(r1)
            r0.setMargins(r1, r2, r2, r2)
            android.widget.ImageView r1 = r8.ivProgress
            r1.setLayoutParams(r0)
            goto L4d
        L2c:
            android.widget.ProgressBar r0 = r8.profilebar
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r6 = r6 * r4
            int r3 = (int) r6
            r0.setProgress(r3)
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r0.<init>(r1, r1)
            r6 = 4643457506423603200(0x4070e00000000000, double:270.0)
            double r4 = r4 * r6
            float r1 = (float) r4
            int r1 = vUK9P3.x7n5I1.bWqvP0.zQOAa7.aOLNT6.z8qBx0(r1)
            r0.setMargins(r1, r2, r2, r2)
            android.widget.ImageView r1 = r8.ivProgress
            r1.setLayoutParams(r0)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.nd5Bw8():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void oROqf3(android.view.View r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.nrbxh9.jLxVG1 r0 = new vUK9P3.vj.teUXU7.nrbxh9.jLxVG1
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4> r1 = r4.list
            android.content.Context r2 = r4.mContext
            r3 = 2131493151(0x7f0c011f, float:1.8609774E38)
            r0.<init>(r3, r1, r2)
            r4.allTransactiongsAdapter = r0
            r0.addHeaderView(r5)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$1 r5 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$1
            android.content.Context r0 = r4.mContext
            r5.<init>(r4, r0)
            T extends androidx.databinding.ViewDataBinding r0 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.recyclerview
            r0.setLayoutManager(r5)
            T extends androidx.databinding.ViewDataBinding r5 = r4.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r5 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r5
            androidx.recyclerview.widget.RecyclerView r5 = r5.recyclerview
            vUK9P3.vj.teUXU7.nrbxh9.jLxVG1 r0 = r4.allTransactiongsAdapter
            r5.setAdapter(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.oROqf3(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void onmgw3() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r3.secondDaySmsReminder
            int r1 = java.lang.Integer.parseInt(r1)
            r2 = 0
            if (r0 > r1) goto L1a
            android.widget.LinearLayout r0 = r3.ll_waiting_for
            r0.setVisibility(r2)
            goto L22
        L1a:
            android.widget.LinearLayout r0 = r3.ll_waiting_for_trial_expired
            r0.setVisibility(r2)
            r3.ldS8a8()
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onmgw3():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void p6i1U8(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.gdhzj0> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.gdhzj0> r0 = r3.sliderItems
            r0.clear()
            r3.sliderItems = r4
            java.util.Collections.shuffle(r4)
            vUK9P3.vj.teUXU7.nrbxh9.ilCuX3 r0 = new vUK9P3.vj.teUXU7.nrbxh9.ilCuX3
            android.content.Context r1 = r3.mContext
            r0.<init>(r4, r1)
            r3.adapter = r0
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r1 = r3.mContext
            r2 = 0
            r0.<init>(r1, r2, r2)
            androidx.recyclerview.widget.RecyclerView r1 = r3.rSliderAd
            r1.setLayoutManager(r0)
            androidx.recyclerview.widget.RecyclerView r1 = r3.rSliderAd
            r1.setScrollBarSize(r2)
            androidx.recyclerview.widget.RecyclerView r1 = r3.rSliderAd
            vUK9P3.vj.teUXU7.nrbxh9.ilCuX3 r2 = r3.adapter
            r1.setAdapter(r2)
            vUK9P3.vj.teUXU7.nrbxh9.ilCuX3 r1 = r3.adapter
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$8 r2 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$8
            r2.<init>(r3, r4)
            r1.setSelectPhoneListener(r2)
            androidx.recyclerview.widget.RecyclerView r1 = r3.rSliderAd
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$9 r2 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$9
            r2.<init>(r3, r4, r0)
            r1.addOnChildAttachStateChangeListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.p6i1U8(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void pDR1S1(vUK9P3.vj.teUXU7.uGmoy8.gdhzj0 r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3.getInstance()
            r1 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "DDm80"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0.putBooleanValue(r3, r2)
            android.app.Dialog r0 = new android.app.Dialog
            android.content.Context r2 = r5.mContext
            r0.<init>(r2)
            r5.dialog = r0
            r2 = 2131493083(0x7f0c00db, float:1.8609636E38)
            r0.setContentView(r2)
            android.app.Dialog r0 = r5.dialog
            r2 = 2131296406(0x7f090096, float:1.8210728E38)
            android.view.View r0 = r0.findViewById(r2)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.app.Dialog r2 = r5.dialog
            r3 = 2131296682(0x7f0901aa, float:1.8211288E38)
            android.view.View r2 = r2.findViewById(r3)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 8
            r0.setVisibility(r3)
            android.content.Context r3 = r5.mContext
            java.lang.String r4 = r6.getDashboardImageFile()
            vUK9P3.vj.teUXU7.zQOAa7.u90216.load(r3, r4, r2)
            android.content.Context r3 = r5.mContext
            com.bumptech.glide.RequestManager r3 = com.bumptech.glide.Glide.with(r3)
            java.lang.String r4 = r6.getDashboardImageFile()
            com.bumptech.glide.RequestBuilder r3 = r3.load(r4)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$3 r4 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$3
            r4.<init>(r5, r0)
            com.bumptech.glide.RequestBuilder r3 = r3.listener(r4)
            r3.into(r2)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$4 r3 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$4
            r3.<init>(r5, r6)
            r2.setOnClickListener(r3)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$5 r2 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$5
            r2.<init>(r5, r6)
            r0.setOnClickListener(r2)
            android.app.Dialog r6 = r5.dialog
            r6.setCancelable(r1)
            android.app.Dialog r6 = r5.dialog
            android.view.Window r6 = r6.getWindow()
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r1)
            r6.setBackgroundDrawable(r0)
            android.app.Dialog r6 = r5.dialog
            r6.show()
            long r0 = java.lang.System.currentTimeMillis()
            r5.adPopupstartTime = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.pDR1S1(vUK9P3.vj.teUXU7.uGmoy8.gdhzj0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void q4Kdl7() {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.q4Kdl7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void rVb8e2() {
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
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.nT3nJ0> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.nT3nJ0.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDm88"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = "DDm8e"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r1, r2)
            java.lang.String r1 = "DDm8m"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r2 = r3.reason
            r0.putExtra(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.rVb8e2():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void rfot80() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vEhoI8 r0 = r1.searchTargetProgressModel
            r0.searchTargetProgressModel()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8 r0 = r1.searchCreditsModel
            r0.iKNuM4()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mooSu4 r0 = r1.searchTargeValueModel
            r0.searchTargetProgressModel()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.xYhHs4 r0 = r1.queryMessageCountInboxModel
            r0.queryMessageInboxCount()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jDUrA1 r0 = r1.serviceTypeListModel
            r0.getServiceTypeList()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.rfot80():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void setTarget(java.lang.String r5) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r4.llSetTarget
            r1 = 8
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r4.llTarget
            r1 = 0
            r0.setVisibility(r1)
            int r5 = java.lang.Integer.parseInt(r5)
            double r0 = (double) r5
            r4.targetAmount = r0
            android.widget.TextView r5 = r4.target_amount
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            double r1 = r4.targetAmount
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "DDm8I"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.setText(r0)
            android.widget.ProgressBar r5 = r4.profilebar
            double r0 = r4.nowAmount
            double r2 = r4.targetAmount
            double r0 = r0 / r2
            r2 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r0 = r0 * r2
            int r0 = (int) r0
            r5.setProgress(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.setTarget(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void showDialog() {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r8 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r1 = r9.mContext
            r0 = 2131820713(0x7f1100a9, float:1.9274149E38)
            java.lang.String r4 = r9.getString(r0)
            r0 = 2131820716(0x7f1100ac, float:1.9274155E38)
            java.lang.String r5 = r9.getString(r0)
            r0 = 2131820715(0x7f1100ab, float:1.9274153E38)
            java.lang.String r6 = r9.getString(r0)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$nYjq09 r7 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$nYjq09
            r7.<init>(r9)
            r2 = 11
            java.lang.String r3 = "DDm8T"
            java.lang.String r3 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r3)
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.mDialog = r8
            r8.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.showDialog():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void tf61h5() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            vUK9P3.vj.teUXU7.jb6uj2.jYMYX0 r1 = new vUK9P3.vj.teUXU7.jb6uj2.jYMYX0
            r1.<init>()
            r0.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.tf61h5():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void uJT3W1() {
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
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.d5qrL1> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.d5qrL1.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "DDm8U"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.putExtra(r1, r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getId()
            java.lang.String r2 = "DDm8f"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r2, r1)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.uJT3W1():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void uReZL4() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r3.ll_verifie_fail
            r1 = 0
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r3.ll_review_detail
            r0.setVisibility(r1)
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r2 = r3.secondDaySmsReminder
            int r2 = java.lang.Integer.parseInt(r2)
            if (r0 <= r2) goto L37
            r3.closeAllCards()
            android.widget.LinearLayout r0 = r3.ll_declined_trial_day_expired
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r3.ll_change_kyc
            r0.setVisibility(r1)
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            r3.vLPEO2(r0)
            r3.ldS8a8()
        L37:
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r3.firstDaySmsReminder
            int r1 = java.lang.Integer.parseInt(r1)
            if (r0 == r1) goto L53
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r3.secondDaySmsReminder
            int r1 = java.lang.Integer.parseInt(r1)
            if (r0 != r1) goto L5c
        L53:
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            r3.vLPEO2(r0)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.uReZL4():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vLPEO2(int r10) {
        /*
            r9 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = r9.secondDaySmsReminder
            int r0 = java.lang.Integer.parseInt(r0)
            if (r10 <= r0) goto L30
            boolean r0 = r9.isFirstFlagNokyc14Day
            if (r0 != 0) goto L12
            return
        L12:
            r0 = 2131821327(0x7f11030f, float:1.9275394E38)
            java.lang.String r0 = r9.getString(r0)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r2 = "DDm81"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            java.lang.String r1 = r1.getString(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            goto L55
        L30:
            boolean r0 = r9.isFirstFlagNokyc
            if (r0 != 0) goto L35
            return
        L35:
            java.lang.String r0 = r9.secondDaySmsReminder
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r9.trialPeriodDays
            int r1 = java.lang.Integer.parseInt(r1)
            int r0 = r0 - r1
            r1 = 2131820755(0x7f1100d3, float:1.9274234E38)
            java.lang.String r1 = r9.getString(r1)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = java.lang.String.format(r1, r0)
        L55:
            r4 = r0
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r0 = new vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1
            android.content.Context r2 = r9.mContext
            r1 = 2131820686(0x7f11008e, float:1.9274094E38)
            java.lang.String r5 = r9.getString(r1)
            r1 = 2131820683(0x7f11008b, float:1.9274088E38)
            java.lang.String r6 = r9.getString(r1)
            r1 = 2131820797(0x7f1100fd, float:1.927432E38)
            java.lang.String r7 = r9.getString(r1)
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$tVOGm2 r8 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$$tVOGm2
            r8.<init>(r9)
            r3 = 11
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.mDialog = r0
            r0.show()
            java.lang.String r0 = r9.secondDaySmsReminder
            int r0 = java.lang.Integer.parseInt(r0)
            r1 = 0
            if (r10 <= r0) goto L9a
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r10 = r9.preferencesHelper
            java.lang.String r0 = "DDm8R"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r10.putBooleanValue(r0, r2)
            r9.isFirstFlagNokyc14Day = r1
            goto Lab
        L9a:
            r9.isFirstFlagNokyc = r1
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r10 = r9.preferencesHelper
            java.lang.String r0 = "DDm8W"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r10.putBooleanValue(r0, r1)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.vLPEO2(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void vjpeq4() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = "DDm8Y"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.Object r0 = r0.getValue(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L47
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.put(r1, r2)
            android.widget.RelativeLayout r0 = r3.rl_header_dialog
            r1 = 8
            r0.setVisibility(r1)
            vUK9P3.vj.teUXU7.ui.xMHqp8.bI0rj2 r0 = new vUK9P3.vj.teUXU7.ui.xMHqp8.bI0rj2
            r0.<init>()
            r3.guideDialog = r0
            androidx.fragment.app.FragmentActivity r1 = r3.getActivity()
            android.app.FragmentManager r1 = r1.getFragmentManager()
            java.lang.String r2 = "DDm8E"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.show(r1, r2)
            goto L4f
        L47:
            r3.rfot80()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.daGSV1 r0 = r3.versionUpdataModel
            r0.versionUpdata()
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.vjpeq4():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void x4wjH2(java.lang.String r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "DDm73"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L15
            r1.zP1k85()
            goto L3b
        L15:
            java.lang.String r0 = "DDm7Q"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L2c
            boolean r2 = r1.showSuccessTip
            if (r2 != 0) goto L3b
            android.widget.LinearLayout r2 = r1.ll_verifie_success
            r0 = 0
            r2.setVisibility(r0)
            goto L3b
        L2c:
            java.lang.String r0 = "DDm7F"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L3b
            r1.uReZL4()
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.x4wjH2(java.lang.String):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void y8C7l1(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.gdhzj0> r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r3.isCarouselDisplayed = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.sliderDataArrayList = r1
            r1.clear()
            r3.sliderDataArrayList = r4
            java.util.Collections.shuffle(r4)
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r1 = r3.carouselView
            r1.clearOnPageChangeListeners()
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r1 = r3.carouselView
            r2 = 0
            r1.setCurrentItem(r2, r0)
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r3.carouselView
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$6 r1 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$6
            r1.<init>(r3, r4)
            r0.setImageListener(r1)
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r3.carouselView
            vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$7 r1 = new vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0$7
            r1.<init>(r3)
            r0.addOnPageChangeListener(r1)
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r3.carouselView
            vUK9P3.vj.teUXU7.uGmoy8.cwOSf8 r1 = r3.carouselSetting
            java.lang.Long r1 = r1.getMaximumInterval()
            int r1 = r1.intValue()
            int r1 = r1 * 1000
            r0.setSlideInterval(r1)
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r3.carouselView
            int r4 = r4.size()
            r0.setPageCount(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.y8C7l1(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void zHaB06() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.x7n5I1.bWqvP0.bZ9BS2 r0 = vUK9P3.vj.teUXU7.goLTf9.ounnG8.getInstance()
            r0.removeAllActivity()
            android.content.Intent r0 = new android.content.Intent
            androidx.fragment.app.FragmentActivity r1 = r3.getActivity()
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity> r2 = vUK9P3.vj.teUXU7.ui.xL32i4.LoginWithPwdOrFinerActivity.class
            r0.<init>(r1, r2)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getMobile()
            java.lang.String r2 = "DDm8s"
            java.lang.String r2 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r2)
            r0.putExtra(r2, r1)
            java.lang.String r1 = "DDm8n"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r2 = 1
            r0.putExtra(r1, r2)
            r3.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.zHaB06():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void zP1k85() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r3.ll_waiting_for
            r1 = 0
            r0.setVisibility(r1)
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r2 = r3.secondDaySmsReminder
            int r2 = java.lang.Integer.parseInt(r2)
            if (r0 <= r2) goto L2d
            r3.closeAllCards()
            android.widget.LinearLayout r0 = r3.ll_waiting_for_trial_expired
            r0.setVisibility(r1)
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            r3.lodMM5(r0)
            r3.ldS8a8()
        L2d:
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r3.firstDaySmsReminder
            int r1 = java.lang.Integer.parseInt(r1)
            if (r0 == r1) goto L49
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.String r1 = r3.secondDaySmsReminder
            int r1 = java.lang.Integer.parseInt(r1)
            if (r0 != r1) goto L52
        L49:
            java.lang.String r0 = r3.trialPeriodDays
            int r0 = java.lang.Integer.parseInt(r0)
            r3.lodMM5(r0)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.zP1k85():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0.qMCvS9
    public void adAnalyticResponse(java.lang.String r3, java.lang.String r4, vUK9P3.vj.teUXU7.uGmoy8.gdhzj0 r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.logoutCarouselLog
            if (r0 == 0) goto L19
            r0 = 0
            r2.logoutCarouselLog = r0
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3 r0 = r2.logoutModel
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getId()
            r0.logout(r1)
        L19:
            java.lang.String r0 = "DDm8V"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r1 = r4.equalsIgnoreCase(r0)
            if (r1 == 0) goto L5a
            java.lang.String r1 = "DDm8v"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r3 = r3.equalsIgnoreCase(r1)
            if (r3 == 0) goto L3c
            boolean r3 = r4.equalsIgnoreCase(r0)
            if (r3 == 0) goto L3c
            android.app.Dialog r3 = r2.dialog
            r3.dismiss()
        L3c:
            android.content.Intent r3 = new android.content.Intent
            android.content.Context r4 = r2.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.gymzE4> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.gymzE4.class
            r3.<init>(r4, r0)
            com.google.gson.Gson r4 = new com.google.gson.Gson
            r4.<init>()
            java.lang.String r4 = r4.toJson(r5)
            java.lang.String r5 = "DDm8M"
            java.lang.String r5 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r5)
            r3.putExtra(r5, r4)
            r2.startActivity(r3)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.adAnalyticResponse(java.lang.String, java.lang.String, vUK9P3.vj.teUXU7.uGmoy8.gdhzj0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4
    protected boolean addStatusBar() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.addStatusBar():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void closeAllCards() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r2.ll_waiting_for
            r1 = 8
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_verifie_fail
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_application_unfinished
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_verifie_success
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_trial_day_expired
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_waiting_for_trial_expired
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_declined_trial_day_expired
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_expiring_permit
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_pending_expiring_permit
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_expired_permit
            r0.setVisibility(r1)
            android.widget.LinearLayout r0 = r2.ll_expired_permit_not_verified
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.closeAllCards():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4
    protected void doSomethingBeforeView() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r0.isRegistered(r1)
            if (r0 != 0) goto L16
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            r0.register(r1)
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.doSomethingBeforeView():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0.qMCvS9
    public void getAdPerTypeResponse(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.pYysf5> r10) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.getAdPerTypeResponse(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0.qMCvS9
    public void getAdSettingsResponse(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.cwOSf8> r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0 r0 = r6.adSettingsModel
            r0.getAdActiveItems()
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Exception -> L63
        Le:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L84
            java.lang.Object r0 = r7.next()     // Catch: java.lang.Exception -> L63
            vUK9P3.vj.teUXU7.uGmoy8.cwOSf8 r0 = (vUK9P3.vj.teUXU7.uGmoy8.cwOSf8) r0     // Catch: java.lang.Exception -> L63
            java.lang.String r1 = r0.getAdsTypeName()     // Catch: java.lang.Exception -> L63
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L63
            r3 = -1765580434(0xffffffff96c3616e, float:-3.1565436E-25)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L48
            r3 = -113794554(0xfffffffff937a206, float:-5.9592284E34)
            if (r2 == r3) goto L3e
            r3 = 1550928525(0x5c714a8d, float:2.7166976E17)
            if (r2 == r3) goto L34
            goto L52
        L34:
            java.lang.String r2 = "Slider Tile"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L63
            if (r1 == 0) goto L52
            r1 = r4
            goto L53
        L3e:
            java.lang.String r2 = "Pop up Window"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L63
            if (r1 == 0) goto L52
            r1 = 0
            goto L53
        L48:
            java.lang.String r2 = "Carousel Tile"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L63
            if (r1 == 0) goto L52
            r1 = r5
            goto L53
        L52:
            r1 = -1
        L53:
            if (r1 == 0) goto L60
            if (r1 == r5) goto L5d
            if (r1 == r4) goto L5a
            goto Le
        L5a:
            r6.sliderSetting = r0     // Catch: java.lang.Exception -> L63
            goto Le
        L5d:
            r6.carouselSetting = r0     // Catch: java.lang.Exception -> L63
            goto Le
        L60:
            r6.popUpSetting = r0     // Catch: java.lang.Exception -> L63
            goto Le
        L63:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DDm8u"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.<init>(r1)
            java.lang.String r7 = r7.getMessage()
            java.lang.StringBuilder r7 = r0.append(r7)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "DDm8c"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            vUK9P3.x7n5I1.bWqvP0.zQOAa7.lGjyC5.e(r0, r7)
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.getAdSettingsResponse(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4
    protected int getLayoutId() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 2131493108(0x7f0c00f4, float:1.8609687E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.getLayoutId():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zT0Bc6.nqN848
    public void getOrderListFail() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.swipeRefreshLayout
            boolean r0 = r0.isRefreshing()
            if (r0 == 0) goto L20
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.swipeRefreshLayout
            r1 = 0
            r0.setRefreshing(r1)
            android.widget.RelativeLayout r0 = r2.emptyLayout
            r0.setVisibility(r1)
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.getOrderListFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.zT0Bc6.nqN848
    public void getOrderListSuccessful(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.swipeRefreshLayout
            boolean r0 = r0.isRefreshing()
            r1 = 0
            if (r0 == 0) goto L1b
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.swipeRefreshLayout
            r0.setRefreshing(r1)
        L1b:
            java.util.List r3 = r3.getOrders()
            r2.list = r3
            int r3 = r3.size()
            if (r3 <= 0) goto L3f
            T extends androidx.databinding.ViewDataBinding r3 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r3 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r3
            androidx.recyclerview.widget.RecyclerView r3 = r3.recyclerview
            r3.setVisibility(r1)
            android.widget.RelativeLayout r3 = r2.emptyLayout
            r0 = 8
            r3.setVisibility(r0)
            vUK9P3.vj.teUXU7.nrbxh9.jLxVG1 r3 = r2.allTransactiongsAdapter
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4> r0 = r2.list
            r3.setNewData(r0)
            goto L44
        L3f:
            android.widget.RelativeLayout r3 = r2.emptyLayout
            r3.setVisibility(r1)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.getOrderListSuccessful(vUK9P3.vj.teUXU7.uGmoy8.kiZGW9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wchcb3.nkoWO1
    public void getRequirementsReminderResponse(vUK9P3.vj.teUXU7.uGmoy8.qVPEU9 r6) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.getRequirementsReminderResponse(vUK9P3.vj.teUXU7.uGmoy8.qVPEU9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qTLwL3.mH4Fk7
    public void getRetailerResubmitRenewalStatusResponse(vUK9P3.vj.teUXU7.uGmoy8.aTvTW1 r11) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.getRetailerResubmitRenewalStatusResponse(vUK9P3.vj.teUXU7.uGmoy8.aTvTW1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.jDUrA1.sR7WZ4
    public void getServiceTypeResponse(java.util.List<vUK9P3.vj.teUXU7.uGmoy8.suLQA6> r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.swipeRefreshLayout
            boolean r0 = r0.isRefreshing()
            if (r0 == 0) goto L1b
            T extends androidx.databinding.ViewDataBinding r0 = r2.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r0 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.swipeRefreshLayout
            r1 = 0
            r0.setRefreshing(r1)
        L1b:
            r2.serviceTypeResponseList = r3
            r2.cTsej3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.getServiceTypeResponse(java.util.List):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$1$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1944x39c0d24c(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.d4Ehr3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1944x39c0d24c(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$10$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1945x15a03860(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.goToAmla()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1945x15a03860(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$2$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1946x394a6c4d(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.rVb8e2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1946x394a6c4d(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$3$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1947x38d4064e(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.d4Ehr3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1947x38d4064e(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$4$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1948x385da04f(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.rVb8e2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1948x385da04f(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$5$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1949x37e73a50(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.tf61h5()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1949x37e73a50(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$6$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1950x3770d451(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.gwpHe3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1950x3770d451(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$7$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1951x36fa6e52(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.bRJ5S3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1951x36fa6e52(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$8$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1952x36840853(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.bRJ5S3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1952x36840853(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$initListener$9$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1953x360da254(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.rVb8e2()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1953x360da254(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$showAmlaDialog$0$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1954xa08c84cd(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getId()
            r0 = 2131296425(0x7f0900a9, float:1.8210766E38)
            if (r2 == r0) goto L1d
            r0 = 2131296461(0x7f0900cd, float:1.821084E38)
            if (r2 == r0) goto L14
            goto L2c
        L14:
            r1.goToAmla()
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2 = r1.mDialog
            r2.dismiss()
            goto L2c
        L1d:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wchcb3 r2 = r1.requirementsReminderModel
            r2.getRequirementsReminder()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qTLwL3 r2 = r1.retailerResubmitRenewalStatusModel
            r2.getRetailerResubmitRenewalStatus()
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2 = r1.mDialog
            r2.dismiss()
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1954xa08c84cd(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$showDialog$11$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1955x16bbccc0(android.view.View r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r3 = r3.getId()
            r0 = 2131296425(0x7f0900a9, float:1.8210766E38)
            if (r3 == r0) goto L31
            r0 = 2131296461(0x7f0900cd, float:1.821084E38)
            if (r3 == r0) goto L14
            goto L36
        L14:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r3 = r2.preferencesHelper
            r0 = 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "DDm8N"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r3.putBooleanValue(r1, r0)
            android.widget.LinearLayout r3 = r2.ll_verifie_success
            r0 = 8
            r3.setVisibility(r0)
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r3 = r2.mDialog
            r3.dismiss()
            goto L36
        L31:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r3 = r2.mDialog
            r3.dismiss()
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1955x16bbccc0(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$showPermitExpireNotif$13$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1956x753fce88(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r2 = r1.preferencesHelper
            java.lang.String r0 = "DDmes"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r2 = r2.getBooleanValue(r0)
            if (r2 == 0) goto L16
            r1.bRJ5S3()
        L16:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r2 = r1.preferencesHelper
            java.lang.String r0 = "DDmen"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r2 = r2.getBooleanValue(r0)
            if (r2 == 0) goto L27
            r1.uJT3W1()
        L27:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2 = r1.mDialog
            r2.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1956x753fce88(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$showPermitExpireNotif$14$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1957x74c96889(java.lang.String r3, android.view.View r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r4 = r2.preferencesHelper
            r0 = 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "DDmeD"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r4.putBooleanValue(r1, r0)
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r4 = r2.preferencesHelper
            java.lang.String r0 = "DDme7"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r4.putStringValue(r0, r3)
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r3 = r2.mDialog
            r3.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1957x74c96889(java.lang.String, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$showTrailDialog$16$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1958x3a145053(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getId()
            r0 = 2131296461(0x7f0900cd, float:1.821084E38)
            if (r2 == r0) goto Lf
            goto L14
        Lf:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2 = r1.mDialog
            r2.dismiss()
        L14:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1958x3a145053(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$showTrialDayHasExpiredDialog$12$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1959x180b61d0(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getId()
            r0 = 2131296425(0x7f0900a9, float:1.8210766E38)
            if (r2 == r0) goto L1d
            r0 = 2131296461(0x7f0900cd, float:1.821084E38)
            if (r2 == r0) goto L14
            goto L22
        L14:
            r1.d4Ehr3()
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2 = r1.mDialog
            r2.dismiss()
            goto L22
        L1d:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2 = r1.mDialog
            r2.dismiss()
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1959x180b61d0(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: lambda$showTrialDayNoKyc$15$com-vj-gcashperaoutlet-ui-fragment-HomeFragment, reason: not valid java name */
    /* synthetic */ void m1960xe4d55c92(android.view.View r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r2.getId()
            r0 = 2131296425(0x7f0900a9, float:1.8210766E38)
            if (r2 == r0) goto L1d
            r0 = 2131296461(0x7f0900cd, float:1.821084E38)
            if (r2 == r0) goto L14
            goto L22
        L14:
            r1.uJT3W1()
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2 = r1.mDialog
            r2.dismiss()
            goto L22
        L1d:
            vUK9P3.cpB543.pWL1t3.ieuHR3.kOZnw1 r2 = r1.mDialog
            r2.dismiss()
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.m1960xe4d55c92(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3.cipjL8
    public void logout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.zHaB06()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.logout():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void logoutLogCarouselTimespent() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.gdhzj0> r0 = r2.sliderDataArrayList
            if (r0 == 0) goto L2b
            r0 = 1
            r2.logoutCarouselLog = r0
            boolean r1 = r2.flagStart
            if (r1 == 0) goto L38
            r1 = 0
            r2.flagStart = r1
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r1 = r2.carouselView     // Catch: java.lang.Exception -> L1c
            r1.pauseCarousel()     // Catch: java.lang.Exception -> L1c
            r2.jIH6E1(r0)     // Catch: java.lang.Exception -> L1c
            goto L38
        L1c:
            r0 = move-exception
            java.lang.String r1 = "DDme8"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getLocalizedMessage()
            android.util.Log.e(r1, r0)
            goto L38
        L2b:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.nVMTx3 r0 = r2.logoutModel
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getId()
            r0.logout(r1)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.logoutLogCarouselTimespent():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(android.app.Activity r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1
            r2.flagStart = r0
            long r0 = java.lang.System.currentTimeMillis()
            r2.carouselStartTime = r0
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r2.carouselView
            if (r0 == 0) goto L1d
            vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05 r0 = vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05.homeActivity
            boolean r0 = r0.isMoreItemSelected
            if (r0 != 0) goto L1d
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r2.carouselView
            r0.playCarousel()
        L1d:
            super.onAttach(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onAttach(android.app.Activity):void");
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
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onClick(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDestroy()
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            boolean r0 = r0.isRegistered(r1)
            if (r0 == 0) goto L19
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            r0.unregister(r1)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onDestroy():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.flagStart
            if (r0 == 0) goto L2a
            r0 = 0
            r2.flagStart = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05 r0 = vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05.homeActivity
            boolean r0 = r0.isMoreItemSelected
            if (r0 != 0) goto L2a
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r2.carouselView     // Catch: java.lang.Exception -> L1c
            r0.pauseCarousel()     // Catch: java.lang.Exception -> L1c
            r0 = 1
            r2.jIH6E1(r0)     // Catch: java.lang.Exception -> L1c
            goto L2a
        L1c:
            r0 = move-exception
            java.lang.String r1 = "DDme5"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getLocalizedMessage()
            android.util.Log.e(r1, r0)
        L2a:
            super.onDestroyView()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onDestroyView():void");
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
    public void onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4 r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r6.getEventType()
            r1 = 10011(0x271b, float:1.4028E-41)
            r2 = 8
            r3 = 0
            if (r0 == r1) goto Lb2
            r1 = 10019(0x2723, float:1.404E-41)
            if (r0 == r1) goto Lac
            r1 = 10021(0x2725, float:1.4042E-41)
            if (r0 == r1) goto L56
            r1 = 10029(0x272d, float:1.4054E-41)
            if (r0 == r1) goto L50
            r1 = 10037(0x2735, float:1.4065E-41)
            if (r0 == r1) goto L22
            goto Lc1
        L22:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = "DDme9"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            r0.put(r1, r4)
            vUK9P3.vj.teUXU7.jb6uj2.jrtIA3 r6 = (vUK9P3.vj.teUXU7.jb6uj2.jrtIA3) r6
            boolean r6 = r6.isFlag()
            if (r6 == 0) goto L4a
            android.widget.RelativeLayout r6 = r5.rl_header_dialog
            r6.setVisibility(r3)
            r5.cGb5U8()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mfzmO0 r6 = r5.adSettingsModel
            r6.getAddSettings()
            goto Lc1
        L4a:
            android.widget.RelativeLayout r6 = r5.rl_header_dialog
            r6.setVisibility(r2)
            goto Lc1
        L50:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8 r6 = r5.searchCreditsModel
            r6.iKNuM4()
            goto Lc1
        L56:
            T extends androidx.databinding.ViewDataBinding r6 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r6 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r6
            android.widget.TextView r6 = r6.name
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r0 = r0.getName()
            r6.setText(r0)
            T extends androidx.databinding.ViewDataBinding r6 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r6 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r6
            android.widget.TextView r6 = r6.retailerId
            android.content.Context r0 = r5.mContext
            r1 = 2131820994(0x7f1101c2, float:1.9274719E38)
            java.lang.String r0 = r0.getString(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getId()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            r6.setText(r0)
            T extends androidx.databinding.ViewDataBinding r6 = r5.mBinding
            vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2 r6 = (vUK9P3.vj.teUXU7.yU6WQ2.fC2rl2) r6
            android.widget.TextView r6 = r6.tnapId
            android.content.Context r0 = r5.mContext
            r1 = 2131821268(0x7f1102d4, float:1.9275274E38)
            java.lang.String r0 = r0.getString(r1)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r1 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = r1.getTnapNumber()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            r6.setText(r0)
            goto Lc1
        Lac:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.xYhHs4 r6 = r5.queryMessageCountInboxModel
            r6.queryMessageInboxCount()
            goto Lc1
        Lb2:
            android.widget.LinearLayout r6 = r5.llSetTarget
            r6.setVisibility(r2)
            android.widget.LinearLayout r6 = r5.llTarget
            r6.setVisibility(r3)
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vEhoI8 r6 = r5.searchTargetProgressModel
            r6.searchTargetProgressModel()
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onEvent(vUK9P3.vj.teUXU7.jb6uj2.qZPyP4):void");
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
            android.content.Intent r2 = new android.content.Intent
            android.content.Context r3 = r1.mContext
            java.lang.Class<vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0> r0 = vUK9P3.vj.teUXU7.ui.xL32i4.iD0Rz0.class
            r2.<init>(r3, r0)
            java.util.List<vUK9P3.vj.teUXU7.uGmoy8.kiZGW9$bBf6I4> r3 = r1.list
            java.lang.Object r3 = r3.get(r4)
            java.io.Serializable r3 = (java.io.Serializable) r3
            java.lang.String r4 = "DDmer"
            java.lang.String r4 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r4)
            r2.putExtra(r4, r3)
            r1.startActivity(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onItemClick(vUK9P3.hwQPW4.grZ7D8.nrbxh9.goLTf9.zvvOD1, android.view.View, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.reInitData()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onRefresh():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onResume()
            boolean r0 = r2.flagStart
            if (r0 == 0) goto L33
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3.getInstance()
            java.lang.String r1 = "DDmeX"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.getBooleanValue(r1)
            if (r0 != 0) goto L1f
            r2.reInitData()
        L1f:
            long r0 = java.lang.System.currentTimeMillis()
            r2.carouselStartTime = r0
            long r0 = java.lang.System.currentTimeMillis()
            r2.sliderStartTime = r0
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r2.carouselView
            r0.playCarousel()
            r0 = 0
            r2.carouselAdClicked = r0
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onResume():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.flagStart
            if (r0 == 0) goto L16
            long r0 = java.lang.System.currentTimeMillis()
            r2.carouselStartTime = r0
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r2.carouselView
            if (r0 == 0) goto L16
            r0.playCarousel()
        L16:
            vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05 r0 = vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05.homeActivity
            com.google.android.material.tabs.TabLayout r0 = r0.tabLayout
            int r0 = r0.getSelectedTabPosition()
            if (r0 != 0) goto L23
            r0 = 1
            r2.flagStart = r0
        L23:
            super.onStart()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onStart():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.flagStart
            if (r0 == 0) goto L2e
            r0 = 0
            r2.flagStart = r0
            vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05 r0 = vUK9P3.vj.teUXU7.ui.xL32i4.cTtd05.homeActivity
            boolean r0 = r0.isMoreItemSelected
            if (r0 != 0) goto L1a
            boolean r0 = r2.carouselAdClicked
            if (r0 != 0) goto L1a
            r0 = 1
            r2.jIH6E1(r0)
        L1a:
            vUK9P3.zOFa35.vx6kA6.qVqlx5 r0 = r2.carouselView     // Catch: java.lang.Exception -> L20
            r0.pauseCarousel()     // Catch: java.lang.Exception -> L20
            goto L2e
        L20:
            r0 = move-exception
            java.lang.String r1 = "DDmeH"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r0.getLocalizedMessage()
            android.util.Log.e(r1, r0)
        L2e:
            super.onStop()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onStop():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.cpB543.pWL1t3.goLTf9.sPTVn4, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View r2, android.os.Bundle r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.q4Kdl7()
            r1.dzBDh8(r2)
            android.view.View r2 = r1.headerView
            r1.oROqf3(r2)
            r1.initModel()
            r1.lNRRb5()
            r1.cTsej3()
            r2 = 1
            r1.flagStart = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.xYhHs4.mStRQ7
    public void queryInboxMessageCountSuccrss(vUK9P3.vj.teUXU7.uGmoy8.vUJqz0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.dNjdI5(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.queryInboxMessageCountSuccrss(vUK9P3.vj.teUXU7.uGmoy8.vUJqz0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void reInitData() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = r3.preferencesHelper
            java.lang.String r1 = "DDmeK"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.getBooleanValue(r1)
            if (r0 == 0) goto L59
            vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3 r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getInstance()
            android.content.Context r1 = r3.mContext
            r0.init(r1)
            java.lang.String r0 = "DDmeJ"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r0 = vUK9P3.vj.teUXU7.qHTYW2.vvj7Y3.getStringValue(r0)
            java.lang.String r1 = "DDme4"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r1.equals(r0)
            android.widget.LinearLayout r1 = r3.ll_amla_expiring
            r2 = 0
            r1.setVisibility(r2)
            if (r0 == 0) goto L49
            android.widget.TextView r0 = r3.tv_amla_card_title
            r1 = 2131820977(0x7f1101b1, float:1.9274684E38)
            r0.setText(r1)
            android.widget.TextView r0 = r3.tv_amla_card_description
            r1 = 2131820976(0x7f1101b0, float:1.9274682E38)
            r0.setText(r1)
            goto L59
        L49:
            android.widget.TextView r0 = r3.tv_amla_card_title
            r1 = 2131820982(0x7f1101b6, float:1.9274694E38)
            r0.setText(r1)
            android.widget.TextView r0 = r3.tv_amla_card_description
            r1 = 2131820981(0x7f1101b5, float:1.9274692E38)
            r0.setText(r1)
        L59:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r0 = r3.preferencesHelper
            java.lang.String r1 = "DDmew"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.getBooleanValue(r1)
            if (r0 == 0) goto L6b
            r3.dy9Rz4()
            goto L75
        L6b:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wchcb3 r0 = r3.requirementsReminderModel
            r0.getRequirementsReminder()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qTLwL3 r0 = r3.retailerResubmitRenewalStatusModel
            r0.getRetailerResubmitRenewalStatus()
        L75:
            r3.rfot80()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.reInitData():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8.xRT3r2
    public void searchCreditSuccessful(vUK9P3.vj.teUXU7.uGmoy8.zH6Il1 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.daLbx7.mNNOw9 r0 = r3.credits
            double r1 = r4.getCreditsBalance()
            float r4 = (float) r1
            vUK9P3.vj.teUXU7.daLbx7.mNNOw9 r4 = r0.withNumber(r4)
            r4.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.searchCreditSuccessful(vUK9P3.vj.teUXU7.uGmoy8.zH6Il1):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sjeWq8.xRT3r2
    public void searchCreditfail() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.daLbx7.mNNOw9 r0 = r2.credits
            java.lang.String r1 = "DDme1"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.searchCreditfail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mooSu4.mPArs9
    public void searchTargeValueFail() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.searchTargeValueFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.mooSu4.mPArs9
    public void searchTargeValueSuccrss(vUK9P3.vj.teUXU7.uGmoy8.mbKyV9 r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r3 = r3.getSalesTarget()
            float r3 = java.lang.Float.parseFloat(r3)
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r0 = 0
            r1 = 8
            if (r3 != 0) goto L20
            android.widget.LinearLayout r3 = r2.llSetTarget
            r3.setVisibility(r0)
            android.widget.LinearLayout r3 = r2.llTarget
            r3.setVisibility(r1)
            goto L2a
        L20:
            android.widget.LinearLayout r3 = r2.llSetTarget
            r3.setVisibility(r1)
            android.widget.LinearLayout r3 = r2.llTarget
            r3.setVisibility(r0)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.searchTargeValueSuccrss(vUK9P3.vj.teUXU7.uGmoy8.mbKyV9):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vEhoI8.wPQwc8
    public void searchTargetProgressFail() {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.searchTargetProgressFail():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.vEhoI8.wPQwc8
    public void searchTargetProgressSuccrss(vUK9P3.vj.teUXU7.uGmoy8.cxlaN4 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r3.target_amount
            java.lang.String r1 = r4.getTotalearnings()
            double r1 = java.lang.Double.parseDouble(r1)
            java.lang.String r1 = vUK9P3.vj.teUXU7.zQOAa7.hmv9t4.bdyqi4(r1)
            r0.setText(r1)
            android.widget.ProgressBar r0 = r3.profilebar
            java.lang.String r4 = r4.getSaleProgress()
            int r4 = java.lang.Integer.parseInt(r4)
            r0.setProgress(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.searchTargetProgressSuccrss(vUK9P3.vj.teUXU7.uGmoy8.cxlaN4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.sglHE9.cNqDx3.daGSV1.eVoPJ8
    public void versionUpdataSuccessful(vUK9P3.vj.teUXU7.uGmoy8.tVNKR2 r4) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3 r0 = vUK9P3.vj.teUXU7.sglHE9.cNqDx3.sMcAc3.vx2Ri5()
            java.lang.String r1 = "DDmeR"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r2 = r4.isUpdate()
            r0.putBoolean(r1, r2)
            boolean r0 = r4.isUpdate()
            if (r0 == 0) goto L55
            vUK9P3.vj.teUXU7.ui.xMHqp8.gRKF69 r0 = new vUK9P3.vj.teUXU7.ui.xMHqp8.gRKF69
            r0.<init>()
            r3.updataDialog = r0
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "DDmeW"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r4 = r4.isForceUpdate()
            r0.putBoolean(r1, r4)
            vUK9P3.vj.teUXU7.ui.xMHqp8.gRKF69 r4 = r3.updataDialog
            r4.setArguments(r0)
            boolean r4 = r3.isUpdateDialogDisplayed
            if (r4 != 0) goto L85
            vUK9P3.vj.teUXU7.ui.xMHqp8.gRKF69 r4 = r3.updataDialog
            androidx.fragment.app.FragmentActivity r0 = r3.getActivity()
            android.app.FragmentManager r0 = r0.getFragmentManager()
            java.lang.String r1 = "DDmeU"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            r4.show(r0, r1)
            r4 = 1
            r3.isUpdateDialogDisplayed = r4
            goto L85
        L55:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r4 = r3.preferencesHelper
            java.lang.String r0 = "DDmef"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r4 = r4.getBooleanValue(r0)
            if (r4 == 0) goto L69
            android.widget.LinearLayout r4 = r3.ll_amla_expiring
            r0 = 0
            r4.setVisibility(r0)
        L69:
            vUK9P3.cpB543.pWL1t3.zQOAa7.vvj7Y3 r4 = r3.preferencesHelper
            java.lang.String r0 = "DDmeG"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            boolean r4 = r4.getBooleanValue(r0)
            if (r4 == 0) goto L7b
            r3.dy9Rz4()
            goto L85
        L7b:
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.wchcb3 r4 = r3.requirementsReminderModel
            r4.getRequirementsReminder()
            vUK9P3.vj.teUXU7.sglHE9.cNqDx3.qTLwL3 r4 = r3.retailerResubmitRenewalStatusModel
            r4.getRetailerResubmitRenewalStatus()
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.ui.xMHqp8.x9zIi0.versionUpdataSuccessful(vUK9P3.vj.teUXU7.uGmoy8.tVNKR2):void");
    }
}
