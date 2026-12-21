package vUK9P3.vj.teUXU7.tmvF38;

import android.app.Activity;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import androidx.core.os.CancellationSignal;
import vUK9P3.vj.teUXU7.tmvF38.pkufE9;

/* JADX INFO: loaded from: classes2.dex */
public class z3O4M7 implements lSZNu3 {
    private static FingerprintManagerCompat.CryptoObject cryptoObject;
    private static z3O4M7 fingerprintAndrM;
    private static pkufE9 fingerprintDialog;
    private static c2d377 fingerprintDialog2;
    private final String TAG;
    private FingerprintManagerCompat.AuthenticationCallback authenticationCallback;
    private CancellationSignal cancellationSignal;
    private Activity context;
    private int countFail;
    private pkufE9.efn1a6 dialogActionListener;
    private bLbqs5 fingerprintCallback;
    private FingerprintManagerCompat fingerprintManagerCompat;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public z3O4M7() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.Class<vUK9P3.vj.teUXU7.tmvF38.z3O4M7> r0 = vUK9P3.vj.teUXU7.tmvF38.z3O4M7.class
            java.lang.String r0 = r0.getName()
            r1.TAG = r0
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7$1 r0 = new vUK9P3.vj.teUXU7.tmvF38.z3O4M7$1
            r0.<init>(r1)
            r1.dialogActionListener = r0
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7$2 r0 = new vUK9P3.vj.teUXU7.tmvF38.z3O4M7$2
            r0.<init>(r1)
            r1.authenticationCallback = r0
            r0 = 1
            r1.countFail = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.z3O4M7.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.tmvF38.bLbqs5 access$000(vUK9P3.vj.teUXU7.tmvF38.z3O4M7 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.tmvF38.bLbqs5 r1 = r1.fingerprintCallback
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.z3O4M7.access$000(vUK9P3.vj.teUXU7.tmvF38.z3O4M7):vUK9P3.vj.teUXU7.tmvF38.bLbqs5");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ androidx.core.os.CancellationSignal access$100(vUK9P3.vj.teUXU7.tmvF38.z3O4M7 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.os.CancellationSignal r1 = r1.cancellationSignal
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.z3O4M7.access$100(vUK9P3.vj.teUXU7.tmvF38.z3O4M7):androidx.core.os.CancellationSignal");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.tmvF38.pkufE9 access$200() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.tmvF38.pkufE9 r0 = vUK9P3.vj.teUXU7.tmvF38.z3O4M7.fingerprintDialog
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.z3O4M7.access$200():vUK9P3.vj.teUXU7.tmvF38.pkufE9");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.app.Activity access$300(vUK9P3.vj.teUXU7.tmvF38.z3O4M7 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.app.Activity r1 = r1.context
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.z3O4M7.access$300(vUK9P3.vj.teUXU7.tmvF38.z3O4M7):android.app.Activity");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ void iSjlZ1$ppOpe6$0() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.tmvF38.pkufE9 r0 = vUK9P3.vj.teUXU7.tmvF38.z3O4M7.fingerprintDialog
            r0.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.z3O4M7.iSjlZ1$ppOpe6$0():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.vj.teUXU7.tmvF38.z3O4M7 newInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7 r0 = vUK9P3.vj.teUXU7.tmvF38.z3O4M7.fingerprintAndrM
            if (r0 != 0) goto L1c
            java.lang.Class<vUK9P3.vj.teUXU7.tmvF38.z3O4M7> r0 = vUK9P3.vj.teUXU7.tmvF38.z3O4M7.class
            monitor-enter(r0)
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7 r1 = vUK9P3.vj.teUXU7.tmvF38.z3O4M7.fingerprintAndrM     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L17
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7 r1 = new vUK9P3.vj.teUXU7.tmvF38.z3O4M7     // Catch: java.lang.Throwable -> L19
            r1.<init>()     // Catch: java.lang.Throwable -> L19
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7.fingerprintAndrM = r1     // Catch: java.lang.Throwable -> L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            goto L1c
        L19:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r1
        L1c:
            androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject r0 = new androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject     // Catch: java.lang.Exception -> L2d
            vUK9P3.vj.teUXU7.zQOAa7.hMwqh6 r1 = new vUK9P3.vj.teUXU7.zQOAa7.hMwqh6     // Catch: java.lang.Exception -> L2d
            r1.<init>()     // Catch: java.lang.Exception -> L2d
            javax.crypto.Cipher r1 = r1.urcHV5()     // Catch: java.lang.Exception -> L2d
            r0.<init>(r1)     // Catch: java.lang.Exception -> L2d
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7.cryptoObject = r0     // Catch: java.lang.Exception -> L2d
            goto L31
        L2d:
            r0 = move-exception
            r0.printStackTrace()
        L31:
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7 r0 = vUK9P3.vj.teUXU7.tmvF38.z3O4M7.fingerprintAndrM
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.z3O4M7.newInstance():vUK9P3.vj.teUXU7.tmvF38.z3O4M7");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.tmvF38.lSZNu3
    public void authenticate(android.app.Activity r8, vUK9P3.vj.teUXU7.tmvF38.uGmoy8.j9S9h9 r9, vUK9P3.vj.teUXU7.tmvF38.bLbqs5 r10) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r7.context = r8
            r7.fingerprintCallback = r10
            androidx.core.hardware.fingerprint.FingerprintManagerCompat r10 = androidx.core.hardware.fingerprint.FingerprintManagerCompat.from(r8)
            r7.fingerprintManagerCompat = r10
            androidx.core.os.CancellationSignal r10 = new androidx.core.os.CancellationSignal
            r10.<init>()
            r7.cancellationSignal = r10
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7$$w5EQ72 r0 = new vUK9P3.vj.teUXU7.tmvF38.z3O4M7$$w5EQ72
            r0.<init>()
            r10.setOnCancelListener(r0)
            androidx.core.hardware.fingerprint.FingerprintManagerCompat r1 = r7.fingerprintManagerCompat
            androidx.core.hardware.fingerprint.FingerprintManagerCompat$CryptoObject r2 = vUK9P3.vj.teUXU7.tmvF38.z3O4M7.cryptoObject
            androidx.core.os.CancellationSignal r4 = r7.cancellationSignal
            androidx.core.hardware.fingerprint.FingerprintManagerCompat$AuthenticationCallback r5 = r7.authenticationCallback
            r6 = 0
            r3 = 0
            r1.authenticate(r2, r3, r4, r5, r6)
            vUK9P3.vj.teUXU7.tmvF38.pkufE9 r10 = vUK9P3.vj.teUXU7.tmvF38.pkufE9.newInstance()
            vUK9P3.vj.teUXU7.tmvF38.pkufE9$efn1a6 r0 = r7.dialogActionListener
            vUK9P3.vj.teUXU7.tmvF38.pkufE9 r10 = r10.setActionListener(r0)
            vUK9P3.vj.teUXU7.tmvF38.pkufE9 r9 = r10.setDialogStyle(r9)
            vUK9P3.vj.teUXU7.tmvF38.z3O4M7.fingerprintDialog = r9
            android.app.FragmentManager r8 = r8.getFragmentManager()
            java.lang.String r10 = r7.TAG
            r9.show(r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.z3O4M7.authenticate(android.app.Activity, vUK9P3.vj.teUXU7.tmvF38.uGmoy8.j9S9h9, vUK9P3.vj.teUXU7.tmvF38.bLbqs5):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.tmvF38.lSZNu3
    public boolean canAuthenticate(android.content.Context r3, vUK9P3.vj.teUXU7.tmvF38.bLbqs5 r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.core.hardware.fingerprint.FingerprintManagerCompat r0 = androidx.core.hardware.fingerprint.FingerprintManagerCompat.from(r3)
            boolean r0 = r0.isHardwareDetected()
            r1 = 0
            if (r0 != 0) goto L14
            r4.onHwUnavailable()
            return r1
        L14:
            androidx.core.hardware.fingerprint.FingerprintManagerCompat r3 = androidx.core.hardware.fingerprint.FingerprintManagerCompat.from(r3)
            boolean r3 = r3.hasEnrolledFingerprints()
            if (r3 != 0) goto L22
            r4.onNoneEnrolled()
            return r1
        L22:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.z3O4M7.canAuthenticate(android.content.Context, vUK9P3.vj.teUXU7.tmvF38.bLbqs5):boolean");
    }
}
