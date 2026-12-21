.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;
.super Landroid/app/DialogFragment;


# instance fields
.field private errorMsg:Landroid/widget/TextView;

.field private fingerprintManager:Landroid/hardware/fingerprint/FingerprintManager;

.field private isSelfCancelled:Z

.field private mActivity:Landroid/content/Context;

.field private mCancellationSignal:Landroid/os/CancellationSignal;

.field private mCipher:Ljavax/crypto/Cipher;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroid/app/DialogFragment;-><init>()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->isSelfCancelled:Z

    return p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;)Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->errorMsg:Landroid/widget/TextView;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->mActivity:Landroid/content/Context;

    return-object p0
.end method

.method private startListening(Ljavax/crypto/Cipher;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->isSelfCancelled:Z

    new-instance v0, Landroid/os/CancellationSignal;

    invoke-direct {v0}, Landroid/os/CancellationSignal;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->mCancellationSignal:Landroid/os/CancellationSignal;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->fingerprintManager:Landroid/hardware/fingerprint/FingerprintManager;

    new-instance v2, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    invoke-direct {v2, p1}, Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;-><init>(Ljavax/crypto/Cipher;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->mCancellationSignal:Landroid/os/CancellationSignal;

    new-instance v5, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4$1;

    invoke-direct {v5, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4$1;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;)V

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-virtual/range {v1 .. v6}, Landroid/hardware/fingerprint/FingerprintManager;->authenticate(Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;Landroid/os/CancellationSignal;ILandroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;Landroid/os/Handler;)V

    return-void
.end method

.method private stopListening()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->mCancellationSignal:Landroid/os/CancellationSignal;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/os/CancellationSignal;->cancel()V

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->mCancellationSignal:Landroid/os/CancellationSignal;

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->isSelfCancelled:Z

    :cond_1
    return-void
.end method


# virtual methods
.method public onAttach(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onAttach(Landroid/content/Context;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->mActivity:Landroid/content/Context;

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->getContext()Landroid/content/Context;

    move-result-object p1

    const-class v0, Landroid/hardware/fingerprint/FingerprintManager;

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/hardware/fingerprint/FingerprintManager;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->fingerprintManager:Landroid/hardware/fingerprint/FingerprintManager;

    return-void
.end method

.method public onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/app/Dialog;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->getActivity()Landroid/app/Activity;

    move-result-object v0

    const v1, 0x7f120113

    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    const v1, 0x7f0c00ea

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->setContentView(I)V

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    new-instance v2, Landroid/util/DisplayMetrics;

    invoke-direct {v2}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v3, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v2, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    iput v0, v1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-virtual {v2, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    return-object p1
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const p3, 0x7f0c00ea

    const/4 v0, 0x0

    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/app/DialogFragment;->onDestroy()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->stopListening()V

    return-void
.end method

.method public onPause()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/app/DialogFragment;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/app/DialogFragment;->onResume()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->mCipher:Ljavax/crypto/Cipher;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->startListening(Ljavax/crypto/Cipher;)V

    return-void
.end method

.method public setCipher(Ljavax/crypto/Cipher;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/aiAIC4;->mCipher:Ljavax/crypto/Cipher;

    return-void
.end method
