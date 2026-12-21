.class public LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;
    }
.end annotation


# static fields
.field public static final SETTINGS_REQ_CODE:I = 0x3ebd


# instance fields
.field private mNegativeButtonText:I

.field private mPermissions:[Ljava/lang/String;

.field private mPositiveButtonText:I

.field private mRationale:Ljava/lang/String;

.field private mRequestCode:I

.field private object:Ljava/lang/Object;


# direct methods
.method private constructor <init>(Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x104000a

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mPositiveButtonText:I

    const/high16 v0, 0x1040000

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mNegativeButtonText:I

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->object:Ljava/lang/Object;

    return-void
.end method

.method private static fjNXp5(Ljava/lang/Object;[Ljava/lang/String;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->jsMMo4(Ljava/lang/Object;)V

    instance-of v0, p0, Landroid/app/Activity;

    if-eqz v0, :cond_1

    check-cast p0, Landroid/app/Activity;

    invoke-static {p0, p1, p2}, Landroidx/core/app/ActivityCompat;->requestPermissions(Landroid/app/Activity;[Ljava/lang/String;I)V

    goto :goto_1

    :cond_1
    instance-of v0, p0, Landroidx/fragment/app/Fragment;

    if-eqz v0, :cond_2

    check-cast p0, Landroidx/fragment/app/Fragment;

    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/Fragment;->requestPermissions([Ljava/lang/String;I)V

    goto :goto_1

    :cond_2
    instance-of v0, p0, Landroid/app/Fragment;

    if-eqz v0, :cond_3

    check-cast p0, Landroid/app/Fragment;

    invoke-virtual {p0, p1, p2}, Landroid/app/Fragment;->requestPermissions([Ljava/lang/String;I)V

    :cond_3
    :goto_1
    return-void
.end method

.method public static varargs gBtci2(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/String;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p2

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    if-ge v2, v0, :cond_3

    aget-object v3, p2, v2

    invoke-static {p0, v3}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->shouldShowRequestPermissionRationale(Ljava/lang/Object;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_2

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->getActivity(Ljava/lang/Object;)Landroid/app/Activity;

    move-result-object p0

    const/4 p2, 0x1

    if-nez p0, :cond_1

    return p2

    :cond_1
    new-instance v0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;

    invoke-direct {v0, p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->setSettingContent(Ljava/lang/String;)V

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->show()V

    return p2

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    return v1
.end method

.method private static jsMMo4(Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p0, Landroidx/fragment/app/Fragment;

    if-nez v0, :cond_2

    instance-of v0, p0, Landroid/app/Activity;

    if-nez v0, :cond_2

    instance-of v0, p0, Landroid/app/Fragment;

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "nhn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    :goto_1
    instance-of p0, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;

    if-eqz p0, :cond_3

    return-void

    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "nhD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static varargs mLDGr0(Landroid/content/Context;[Ljava/lang/String;)Z
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->drcAt4()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_1

    return v1

    :cond_1
    if-eqz p1, :cond_4

    array-length v0, p1

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    array-length v0, p1

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    if-ge v3, v0, :cond_4

    aget-object v4, p1, v3

    invoke-static {p0, v4}, Landroidx/core/content/ContextCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v4

    if-nez v4, :cond_3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    return v2

    :cond_4
    :goto_2
    return v1
.end method

.method public static varargs nflYK2(Landroid/content/Context;[Ljava/lang/String;)Z
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->drcAt4()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_1

    return v1

    :cond_1
    if-eqz p1, :cond_6

    array-length v0, p1

    if-nez v0, :cond_2

    goto :goto_3

    :cond_2
    array-length v0, p1

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    if-ge v3, v0, :cond_6

    aget-object v4, p1, v3

    invoke-static {p0, v4}, Landroidx/core/content/ContextCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v5

    const/4 v6, -0x1

    if-ne v5, v6, :cond_3

    return v2

    :cond_3
    invoke-static {v4}, Landroidx/core/app/AppOpsManagerCompat;->permissionToOp(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-static {p0, v4, v5}, Landroidx/core/app/AppOpsManagerCompat;->noteProxyOp(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v4

    if-eqz v4, :cond_5

    return v2

    :cond_5
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_6
    :goto_3
    return v1
.end method

.method private static nhC099(Ljava/lang/Object;Landroid/content/Intent;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p0, Landroid/app/Activity;

    const/16 v1, 0x3ebd

    if-eqz v0, :cond_1

    check-cast p0, Landroid/app/Activity;

    invoke-virtual {p0, p1, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    goto :goto_1

    :cond_1
    instance-of v0, p0, Landroidx/fragment/app/Fragment;

    if-eqz v0, :cond_2

    check-cast p0, Landroidx/fragment/app/Fragment;

    invoke-virtual {p0, p1, v1}, Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V

    goto :goto_1

    :cond_2
    instance-of v0, p0, Landroid/app/Fragment;

    if-eqz v0, :cond_3

    check-cast p0, Landroid/app/Fragment;

    invoke-virtual {p0, p1, v1}, Landroid/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V

    :cond_3
    :goto_1
    return-void
.end method

.method public static onRequestPermissionsResult(Ljava/lang/Object;I[Ljava/lang/String;[I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->jsMMo4(Ljava/lang/Object;)V

    check-cast p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    :goto_1
    array-length v2, p3

    if-ge v1, v2, :cond_2

    aget v2, p3, v1

    if-eqz v2, :cond_1

    aget-object v2, p2, v1

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->isEmpty(Ljava/util/List;)Z

    move-result p3

    if-eqz p3, :cond_3

    invoke-interface {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;->onEasyPermissionGranted(I[Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p2

    new-array p2, p2, [Ljava/lang/String;

    invoke-interface {v0, p2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    invoke-interface {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;->onEasyPermissionDenied(I[Ljava/lang/String;)V

    :goto_2
    return-void
.end method

.method public static varargs requestPermissions(Ljava/lang/Object;Ljava/lang/String;III[Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->jsMMo4(Ljava/lang/Object;)V

    move-object p1, p0

    check-cast p1, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;

    invoke-static {}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->drcAt4()Z

    move-result p2

    if-nez p2, :cond_1

    invoke-interface {p1, p4, p5}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;->onEasyPermissionGranted(I[Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->getActivity(Ljava/lang/Object;)Landroid/app/Activity;

    move-result-object p2

    invoke-static {p2, p5}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->jDRK50(Landroid/app/Activity;[Ljava/lang/String;)Ljava/util/List;

    move-result-object p2

    if-nez p2, :cond_2

    return-void

    :cond_2
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    const/4 v0, 0x0

    :cond_3
    move v1, v0

    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v1, :cond_4

    invoke-static {p0, v2}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->shouldShowRequestPermissionRationale(Ljava/lang/Object;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    :cond_4
    const/4 v1, 0x1

    goto :goto_1

    :cond_5
    invoke-static {p2}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->isEmpty(Ljava/util/List;)Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-interface {p1, p4, p5}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;->onEasyPermissionGranted(I[Ljava/lang/String;)V

    goto :goto_2

    :cond_6
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    new-array p1, p1, [Ljava/lang/String;

    invoke-interface {p2, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    if-eqz v1, :cond_8

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/hdXYX5;->getActivity(Ljava/lang/Object;)Landroid/app/Activity;

    move-result-object p2

    if-nez p2, :cond_7

    return-void

    :cond_7
    invoke-static {p0, p1, p4}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->fjNXp5(Ljava/lang/Object;[Ljava/lang/String;I)V

    goto :goto_2

    :cond_8
    invoke-static {p0, p1, p4}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->fjNXp5(Ljava/lang/Object;[Ljava/lang/String;I)V

    :goto_2
    return-void
.end method

.method public static varargs requestPermissions(Ljava/lang/Object;Ljava/lang/String;I[Ljava/lang/String;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v2, 0x104000a

    const/high16 v3, 0x1040000

    move-object v0, p0

    move-object v1, p1

    move v4, p2

    move-object v5, p3

    invoke-static/range {v0 .. v5}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->requestPermissions(Ljava/lang/Object;Ljava/lang/String;III[Ljava/lang/String;)V

    return-void
.end method

.method public static with(Landroid/app/Activity;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    invoke-direct {v0, p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static with(Landroidx/fragment/app/Fragment;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    invoke-direct {v0, p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method


# virtual methods
.method public addRequestCode(I)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mRequestCode:I

    return-object p0
.end method

.method public nagativeButtonText(I)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mNegativeButtonText:I

    return-object p0
.end method

.method public varargs permissions([Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mPermissions:[Ljava/lang/String;

    return-object p0
.end method

.method public positveButtonText(I)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mPositiveButtonText:I

    return-object p0
.end method

.method public rationale(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mRationale:Ljava/lang/String;

    return-object p0
.end method

.method public request()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->object:Ljava/lang/Object;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mRationale:Ljava/lang/String;

    iget v2, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mPositiveButtonText:I

    iget v3, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mNegativeButtonText:I

    iget v4, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mRequestCode:I

    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mPermissions:[Ljava/lang/String;

    invoke-static/range {v0 .. v5}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->requestPermissions(Ljava/lang/Object;Ljava/lang/String;III[Ljava/lang/String;)V

    return-void
.end method
