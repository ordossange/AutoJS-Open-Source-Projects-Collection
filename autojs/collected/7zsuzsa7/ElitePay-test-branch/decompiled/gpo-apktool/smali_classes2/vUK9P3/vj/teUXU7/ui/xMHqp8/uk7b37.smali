.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;
.super Landroidx/fragment/app/DialogFragment;

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field private cancel:Landroid/widget/TextView;

.field pickMedia:Landroidx/activity/result/ActivityResultLauncher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/ActivityResultLauncher<",
            "Landroidx/activity/result/PickVisualMediaRequest;",
            ">;"
        }
    .end annotation
.end field

.field private select_from_album:Landroid/widget/TextView;

.field private take_pictures:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    new-instance v0, Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia;

    invoke-direct {v0}, Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia;-><init>()V

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;)V

    invoke-virtual {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->pickMedia:Landroidx/activity/result/ActivityResultLauncher;

    return-void
.end method

.method public static dpToPx(ILandroid/content/Context;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    int-to-float p0, p0

    mul-float/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method private dzBDh8(Landroid/app/Dialog;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    const v1, 0x7f0900a9

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->cancel:Landroid/widget/TextView;

    const v1, 0x7f090507

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->take_pictures:Landroid/widget/TextView;

    const v1, 0x7f0904a6

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->select_from_album:Landroid/widget/TextView;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->cancel:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->take_pictures:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->select_from_album:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const-string p1, "DDmn4"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->take_pictures:Landroid/widget/TextView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_1
    return-void
.end method

.method private t0Vf85(Landroid/net/Uri;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f1102dd

    :try_start_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->hRZk81(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-static {v1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->d4tev0(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v2, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->getTag()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v1, v3}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->dismiss()V

    goto :goto_1

    :cond_1
    const p1, 0x7f1102dc

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/ynZIL3;->sF5qg6(Ljava/lang/String;)V

    :goto_1
    return-void
.end method


# virtual methods
.method synthetic lambda$new$0$com-vj-gcashperaoutlet-ui-fragment-PickPhotoFragemnt(Landroid/net/Uri;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->t0Vf85(Landroid/net/Uri;)V

    :cond_1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900a9

    if-eq p1, v0, :cond_3

    const v0, 0x7f0904a6

    if-eq p1, v0, :cond_2

    const v0, 0x7f090507

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/util/DisplayMetrics;

    invoke-direct {p1}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/FragmentActivity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    iget v0, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    iget v1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget v1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    const/16 v1, 0x96

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->dpToPx(ILandroid/content/Context;)I

    move-result v1

    sub-int/2addr v0, v1

    new-instance v1, Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v2

    const-class v3, LvUK9P3/vj/teUXU7/ui/xL32i4/jVLuY2;

    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "DDmnw"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->getTag()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    int-to-float v0, v0

    int-to-float p1, p1

    div-float/2addr v0, p1

    const-string p1, "DDmn1"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;F)Landroid/content/Intent;

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->startActivity(Landroid/content/Intent;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->dismiss()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->pickMedia:Landroidx/activity/result/ActivityResultLauncher;

    new-instance v0, Landroidx/activity/result/PickVisualMediaRequest$Builder;

    invoke-direct {v0}, Landroidx/activity/result/PickVisualMediaRequest$Builder;-><init>()V

    sget-object v1, Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$ImageOnly;->INSTANCE:Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$ImageOnly;

    invoke-virtual {v0, v1}, Landroidx/activity/result/PickVisualMediaRequest$Builder;->setMediaType(Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$VisualMediaType;)Landroidx/activity/result/PickVisualMediaRequest$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/activity/result/PickVisualMediaRequest$Builder;->build()Landroidx/activity/result/PickVisualMediaRequest;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/activity/result/ActivityResultLauncher;->launch(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->dismiss()V

    :goto_1
    return-void
.end method

.method public onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/app/Dialog;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    const v1, 0x7f120113

    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    const v1, 0x7f0c00f9

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->setContentView(I)V

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    const v1, 0x7f120003

    invoke-virtual {v0, v1}, Landroid/view/Window;->setWindowAnimations(I)V

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    const/4 v2, -0x1

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    const/16 v2, 0x50

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->dzBDh8(Landroid/app/Dialog;)V

    return-object p1
.end method
