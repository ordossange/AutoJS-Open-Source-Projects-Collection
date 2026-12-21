.class public LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/tmvF38/lSZNu3;


# static fields
.field private static cryptoObject:Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject;

.field private static fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

.field private static fingerprintDialog:LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

.field private static fingerprintDialog2:LvUK9P3/vj/teUXU7/tmvF38/c2d377;


# instance fields
.field private final TAG:Ljava/lang/String;

.field private authenticationCallback:Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;

.field private cancellationSignal:Landroidx/core/os/CancellationSignal;

.field private context:Landroid/app/Activity;

.field private countFail:I

.field private dialogActionListener:LvUK9P3/vj/teUXU7/tmvF38/pkufE9$efn1a6;

.field private fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;

.field private fingerprintManagerCompat:Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-class v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->TAG:Ljava/lang/String;

    new-instance v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$1;-><init>(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->dialogActionListener:LvUK9P3/vj/teUXU7/tmvF38/pkufE9$efn1a6;

    new-instance v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$2;-><init>(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->authenticationCallback:Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->countFail:I

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)Landroidx/core/os/CancellationSignal;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->cancellationSignal:Landroidx/core/os/CancellationSignal;

    return-object p0
.end method

.method static synthetic access$200()LvUK9P3/vj/teUXU7/tmvF38/pkufE9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintDialog:LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    return-object v0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;)Landroid/app/Activity;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->context:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic iSjlZ1$ppOpe6$0()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintDialog:LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->dismiss()V

    return-void
.end method

.method public static newInstance()LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    if-nez v0, :cond_2

    const-class v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    monitor-enter v0

    :try_start_0
    sget-object v1, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    if-nez v1, :cond_1

    new-instance v1, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;-><init>()V

    sput-object v1, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    :cond_1
    monitor-exit v0

    goto :goto_1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_2
    :goto_1
    :try_start_1
    new-instance v0, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject;

    new-instance v1, LvUK9P3/vj/teUXU7/zQOAa7/hMwqh6;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/zQOAa7/hMwqh6;-><init>()V

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/zQOAa7/hMwqh6;->urcHV5()Ljavax/crypto/Cipher;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject;-><init>(Ljavax/crypto/Cipher;)V

    sput-object v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->cryptoObject:Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :goto_2
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;

    return-object v0
.end method


# virtual methods
.method public authenticate(Landroid/app/Activity;LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->context:Landroid/app/Activity;

    iput-object p3, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;

    invoke-static {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->from(Landroid/content/Context;)Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;

    move-result-object p3

    iput-object p3, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintManagerCompat:Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;

    new-instance p3, Landroidx/core/os/CancellationSignal;

    invoke-direct {p3}, Landroidx/core/os/CancellationSignal;-><init>()V

    iput-object p3, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->cancellationSignal:Landroidx/core/os/CancellationSignal;

    new-instance v0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$$w5EQ72;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7$$w5EQ72;-><init>()V

    invoke-virtual {p3, v0}, Landroidx/core/os/CancellationSignal;->setOnCancelListener(Landroidx/core/os/CancellationSignal$OnCancelListener;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintManagerCompat:Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;

    sget-object v2, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->cryptoObject:Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->cancellationSignal:Landroidx/core/os/CancellationSignal;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->authenticationCallback:Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;

    const/4 v6, 0x0

    const/4 v3, 0x0

    invoke-virtual/range {v1 .. v6}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->authenticate(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$CryptoObject;ILandroidx/core/os/CancellationSignal;Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;Landroid/os/Handler;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->newInstance()LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    move-result-object p3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->dialogActionListener:LvUK9P3/vj/teUXU7/tmvF38/pkufE9$efn1a6;

    invoke-virtual {p3, v0}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->setActionListener(LvUK9P3/vj/teUXU7/tmvF38/pkufE9$efn1a6;)LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    move-result-object p3

    invoke-virtual {p3, p2}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->setDialogStyle(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;)LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    move-result-object p2

    sput-object p2, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->fingerprintDialog:LvUK9P3/vj/teUXU7/tmvF38/pkufE9;

    invoke-virtual {p1}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object p1

    iget-object p3, p0, LvUK9P3/vj/teUXU7/tmvF38/z3O4M7;->TAG:Ljava/lang/String;

    invoke-virtual {p2, p1, p3}, LvUK9P3/vj/teUXU7/tmvF38/pkufE9;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    return-void
.end method

.method public canAuthenticate(Landroid/content/Context;LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->from(Landroid/content/Context;)Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->isHardwareDetected()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    invoke-interface {p2}, LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;->onHwUnavailable()V

    return v1

    :cond_1
    invoke-static {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->from(Landroid/content/Context;)Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->hasEnrolledFingerprints()Z

    move-result p1

    if-nez p1, :cond_2

    invoke-interface {p2}, LvUK9P3/vj/teUXU7/tmvF38/bLbqs5;->onNoneEnrolled()V

    return v1

    :cond_2
    const/4 p1, 0x1

    return p1
.end method
