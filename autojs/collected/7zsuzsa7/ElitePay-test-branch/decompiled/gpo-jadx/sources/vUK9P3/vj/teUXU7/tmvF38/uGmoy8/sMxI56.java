package vUK9P3.vj.teUXU7.tmvF38.uGmoy8;

import android.app.Activity;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import vUK9P3.vj.teUXU7.tmvF38.c2d377;
import vUK9P3.vj.teUXU7.tmvF38.tyHnB7;
import vUK9P3.vj.teUXU7.tmvF38.zspRb4;

/* JADX INFO: loaded from: classes2.dex */
public class sMxI56 implements tyHnB7 {
    private static FingerprintManager.CryptoObject cryptoObject;
    private static sMxI56 fingerprintAndrM;
    private static c2d377 fingerprintDialog2;
    private final String TAG;
    private FingerprintManager.AuthenticationCallback authenticationCallback;
    private CancellationSignal cancellationSignal;
    private Activity context;
    private int countFail;
    private c2d377.efn1a6 dialogActionListener;
    private zspRb4 fingerprintCallback;
    private FingerprintManager fingerprintManagerCompat;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public sMxI56() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            java.lang.Class<vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56> r0 = vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.class
            java.lang.String r0 = r0.getName()
            r1.TAG = r0
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56$1 r0 = new vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56$1
            r0.<init>(r1)
            r1.dialogActionListener = r0
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56$2 r0 = new vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56$2
            r0.<init>(r1)
            r1.authenticationCallback = r0
            r0 = 1
            r1.countFail = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.<init>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.tmvF38.zspRb4 access$000(vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.tmvF38.zspRb4 r1 = r1.fingerprintCallback
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.access$000(vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56):vUK9P3.vj.teUXU7.tmvF38.zspRb4");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ android.os.CancellationSignal access$100(vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.os.CancellationSignal r1 = r1.cancellationSignal
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.access$100(vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56):android.os.CancellationSignal");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.vj.teUXU7.tmvF38.c2d377 access$200() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.tmvF38.c2d377 r0 = vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.fingerprintDialog2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.access$200():vUK9P3.vj.teUXU7.tmvF38.c2d377");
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
            vUK9P3.vj.teUXU7.tmvF38.c2d377 r0 = vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.fingerprintDialog2
            r0.dismiss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.iSjlZ1$ppOpe6$0():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56 newInstance() {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56 r0 = vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.fingerprintAndrM
            if (r0 != 0) goto L1c
            java.lang.Class<vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56> r0 = vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.class
            monitor-enter(r0)
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56 r1 = vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.fingerprintAndrM     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L17
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56 r1 = new vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56     // Catch: java.lang.Throwable -> L19
            r1.<init>()     // Catch: java.lang.Throwable -> L19
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.fingerprintAndrM = r1     // Catch: java.lang.Throwable -> L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            goto L1c
        L19:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r1
        L1c:
            android.hardware.fingerprint.FingerprintManager$CryptoObject r0 = new android.hardware.fingerprint.FingerprintManager$CryptoObject     // Catch: java.lang.Exception -> L2d
            vUK9P3.vj.teUXU7.zQOAa7.hMwqh6 r1 = new vUK9P3.vj.teUXU7.zQOAa7.hMwqh6     // Catch: java.lang.Exception -> L2d
            r1.<init>()     // Catch: java.lang.Exception -> L2d
            javax.crypto.Cipher r1 = r1.urcHV5()     // Catch: java.lang.Exception -> L2d
            r0.<init>(r1)     // Catch: java.lang.Exception -> L2d
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.cryptoObject = r0     // Catch: java.lang.Exception -> L2d
            goto L31
        L2d:
            r0 = move-exception
            r0.printStackTrace()
        L31:
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56 r0 = vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.fingerprintAndrM
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.newInstance():vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.tmvF38.tyHnB7
    public void authenticate(android.app.Activity r7, vUK9P3.vj.teUXU7.tmvF38.uGmoy8.j9S9h9 r8, vUK9P3.vj.teUXU7.tmvF38.zspRb4 r9) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r6.context = r7
            r6.fingerprintCallback = r9
            java.lang.Class<android.hardware.fingerprint.FingerprintManager> r8 = android.hardware.fingerprint.FingerprintManager.class
            java.lang.Object r8 = r7.getSystemService(r8)
            android.hardware.fingerprint.FingerprintManager r8 = (android.hardware.fingerprint.FingerprintManager) r8
            r6.fingerprintManagerCompat = r8
            android.os.CancellationSignal r8 = new android.os.CancellationSignal
            r8.<init>()
            r6.cancellationSignal = r8
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56$$w5EQ72 r9 = new vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56$$w5EQ72
            r9.<init>()
            r8.setOnCancelListener(r9)
            android.hardware.fingerprint.FingerprintManager r0 = r6.fingerprintManagerCompat
            android.hardware.fingerprint.FingerprintManager$CryptoObject r1 = vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.cryptoObject
            android.os.CancellationSignal r2 = r6.cancellationSignal
            android.hardware.fingerprint.FingerprintManager$AuthenticationCallback r4 = r6.authenticationCallback
            r5 = 0
            r3 = 0
            r0.authenticate(r1, r2, r3, r4, r5)
            vUK9P3.vj.teUXU7.tmvF38.c2d377 r8 = vUK9P3.vj.teUXU7.tmvF38.c2d377.newInstance()
            vUK9P3.vj.teUXU7.tmvF38.c2d377$efn1a6 r9 = r6.dialogActionListener
            vUK9P3.vj.teUXU7.tmvF38.c2d377 r8 = r8.setActionListener(r9)
            vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.fingerprintDialog2 = r8
            android.app.FragmentManager r7 = r7.getFragmentManager()
            java.lang.String r9 = r6.TAG
            r8.show(r7, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.authenticate(android.app.Activity, vUK9P3.vj.teUXU7.tmvF38.uGmoy8.j9S9h9, vUK9P3.vj.teUXU7.tmvF38.zspRb4):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // vUK9P3.vj.teUXU7.tmvF38.tyHnB7
    public boolean canAuthenticate(android.content.Context r3, vUK9P3.vj.teUXU7.tmvF38.zspRb4 r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.vj.teUXU7.tmvF38.uGmoy8.sMxI56.canAuthenticate(android.content.Context, vUK9P3.vj.teUXU7.tmvF38.zspRb4):boolean");
    }
}
