package com.google.android.gms.signin;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.signin.internal.SignInClientImpl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zad {
    public static final Api.ClientKey<SignInClientImpl> zaa;
    public static final Api.ClientKey<SignInClientImpl> zab;
    public static final Api.AbstractClientBuilder<SignInClientImpl, SignInOptions> zac;
    static final Api.AbstractClientBuilder<SignInClientImpl, zac> zad;
    public static final Scope zae;
    public static final Scope zaf;
    public static final Api<SignInOptions> zag;
    public static final Api<zac> zah;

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
            com.google.android.gms.common.api.Api$ClientKey r0 = new com.google.android.gms.common.api.Api$ClientKey
            r0.<init>()
            com.google.android.gms.signin.zad.zaa = r0
            com.google.android.gms.common.api.Api$ClientKey r1 = new com.google.android.gms.common.api.Api$ClientKey
            r1.<init>()
            com.google.android.gms.signin.zad.zab = r1
            com.google.android.gms.signin.zaa r2 = new com.google.android.gms.signin.zaa
            r2.<init>()
            com.google.android.gms.signin.zad.zac = r2
            com.google.android.gms.signin.zab r3 = new com.google.android.gms.signin.zab
            r3.<init>()
            com.google.android.gms.signin.zad.zad = r3
            com.google.android.gms.common.api.Scope r4 = new com.google.android.gms.common.api.Scope
            java.lang.String r5 = "profile"
            r4.<init>(r5)
            com.google.android.gms.signin.zad.zae = r4
            com.google.android.gms.common.api.Scope r4 = new com.google.android.gms.common.api.Scope
            java.lang.String r5 = "email"
            r4.<init>(r5)
            com.google.android.gms.signin.zad.zaf = r4
            com.google.android.gms.common.api.Api r4 = new com.google.android.gms.common.api.Api
            java.lang.String r5 = "SignIn.API"
            r4.<init>(r5, r2, r0)
            com.google.android.gms.signin.zad.zag = r4
            com.google.android.gms.common.api.Api r0 = new com.google.android.gms.common.api.Api
            java.lang.String r2 = "SignIn.INTERNAL_API"
            r0.<init>(r2, r3, r1)
            com.google.android.gms.signin.zad.zah = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.signin.zad.<clinit>():void");
    }
}
