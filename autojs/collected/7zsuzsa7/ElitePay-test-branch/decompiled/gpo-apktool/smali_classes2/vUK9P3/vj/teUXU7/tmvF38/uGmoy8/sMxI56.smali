.class public LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/tmvF38/tyHnB7;


# static fields
.field private static cryptoObject:Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

.field private static fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

.field private static fingerprintDialog2:LvUK9P3/vj/teUXU7/tmvF38/c2d377;


# instance fields
.field private final TAG:Ljava/lang/String;

.field private authenticationCallback:Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;

.field private cancellationSignal:Landroid/os/CancellationSignal;

.field private context:Landroid/app/Activity;

.field private countFail:I

.field private dialogActionListener:LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;

.field private fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

.field private fingerprintManagerCompat:Landroid/hardware/fingerprint/FingerprintManager;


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

    const-class v0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->TAG:Ljava/lang/String;

    new-instance v0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$1;-><init>(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->dialogActionListener:LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;

    new-instance v0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$2;-><init>(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->authenticationCallback:Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->countFail:I

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)LvUK9P3/vj/teUXU7/tmvF38/zspRb4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;)Landroid/os/CancellationSignal;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->cancellationSignal:Landroid/os/CancellationSignal;

    return-object p0
.end method

.method static synthetic access$200()LvUK9P3/vj/teUXU7/tmvF38/c2d377;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintDialog2:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    return-object v0
.end method

.method static synthetic iSjlZ1$ppOpe6$0()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintDialog2:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->dismiss()V

    return-void
.end method

.method public static newInstance()LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    if-nez v0, :cond_2

    const-class v0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    monitor-enter v0

    :try_start_0
    sget-object v1, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    if-nez v1, :cond_1

    new-instance v1, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;-><init>()V

    sput-object v1, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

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
    new-instance v0, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    new-instance v1, LvUK9P3/vj/teUXU7/zQOAa7/hMwqh6;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/zQOAa7/hMwqh6;-><init>()V

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/zQOAa7/hMwqh6;->urcHV5()Ljavax/crypto/Cipher;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;-><init>(Ljavax/crypto/Cipher;)V

    sput-object v0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->cryptoObject:Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :goto_2
    sget-object v0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintAndrM:LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;

    return-object v0
.end method


# virtual methods
.method public authenticate(Landroid/app/Activity;LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/j9S9h9;LvUK9P3/vj/teUXU7/tmvF38/zspRb4;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->context:Landroid/app/Activity;

    iput-object p3, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    const-class p2, Landroid/hardware/fingerprint/FingerprintManager;

    invoke-virtual {p1, p2}, Landroid/app/Activity;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/hardware/fingerprint/FingerprintManager;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintManagerCompat:Landroid/hardware/fingerprint/FingerprintManager;

    new-instance p2, Landroid/os/CancellationSignal;

    invoke-direct {p2}, Landroid/os/CancellationSignal;-><init>()V

    iput-object p2, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->cancellationSignal:Landroid/os/CancellationSignal;

    new-instance p3, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$$w5EQ72;

    invoke-direct {p3}, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56$$w5EQ72;-><init>()V

    invoke-virtual {p2, p3}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintManagerCompat:Landroid/hardware/fingerprint/FingerprintManager;

    sget-object v1, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->cryptoObject:Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->cancellationSignal:Landroid/os/CancellationSignal;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->authenticationCallback:Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;

    const/4 v5, 0x0

    const/4 v3, 0x0

    invoke-virtual/range {v0 .. v5}, Landroid/hardware/fingerprint/FingerprintManager;->authenticate(Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;Landroid/os/CancellationSignal;ILandroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;Landroid/os/Handler;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->newInstance()LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->dialogActionListener:LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;

    invoke-virtual {p2, p3}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->setActionListener(LvUK9P3/vj/teUXU7/tmvF38/c2d377$efn1a6;)LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    move-result-object p2

    sput-object p2, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->fingerprintDialog2:LvUK9P3/vj/teUXU7/tmvF38/c2d377;

    invoke-virtual {p1}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object p1

    iget-object p3, p0, LvUK9P3/vj/teUXU7/tmvF38/uGmoy8/sMxI56;->TAG:Ljava/lang/String;

    invoke-virtual {p2, p1, p3}, LvUK9P3/vj/teUXU7/tmvF38/c2d377;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    return-void
.end method

.method public canAuthenticate(Landroid/content/Context;LvUK9P3/vj/teUXU7/tmvF38/zspRb4;)Z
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

    invoke-interface {p2}, LvUK9P3/vj/teUXU7/tmvF38/zspRb4;->onHwUnavailable()V

    return v1

    :cond_1
    invoke-static {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->from(Landroid/content/Context;)Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->hasEnrolledFingerprints()Z

    move-result p1

    if-nez p1, :cond_2

    invoke-interface {p2}, LvUK9P3/vj/teUXU7/tmvF38/zspRb4;->onNoneEnrolled()V

    return v1

    :cond_2
    const/4 p1, 0x1

    return p1
.end method
