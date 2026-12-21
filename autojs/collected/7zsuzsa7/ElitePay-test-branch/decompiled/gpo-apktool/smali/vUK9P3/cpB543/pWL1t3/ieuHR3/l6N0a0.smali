.class public LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;
.super Ljava/lang/Object;


# static fields
.field private static instance:LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;


# instance fields
.field private currentDialog:Landroid/app/AlertDialog;

.field private isPermissionDialogShowing:Z

.field private isShowing:Z

.field private permissionDialog:Landroid/app/AlertDialog;


# direct methods
.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->isPermissionDialogShowing:Z

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->isShowing:Z

    return-void
.end method

.method public static declared-synchronized getInstance()LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;

    monitor-enter v0

    :try_start_0
    sget-object v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->instance:LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;

    if-nez v1, :cond_1

    new-instance v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;

    invoke-direct {v1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;-><init>()V

    sput-object v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->instance:LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;

    :cond_1
    sget-object v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->instance:LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method static synthetic iSjlZ1$qn9aS1$0(Landroid/app/Activity;Landroid/content/DialogInterface;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->ityAs7(Landroid/content/Context;)V

    return-void
.end method

.method private static ityAs7(Landroid/content/Context;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "nzn"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const-string v3, "nzD"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v1, v2}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public dismissDialog()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->currentDialog:Landroid/app/AlertDialog;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->currentDialog:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->dismiss()V

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->isShowing:Z

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->currentDialog:Landroid/app/AlertDialog;

    return-void
.end method

.method public jzDrj3(Landroid/app/Activity;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->isShowing:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->currentDialog:Landroid/app/AlertDialog;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->dialog_location:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->dismissDialog()V

    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, p1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$2;

    invoke-direct {v1, p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$2;-><init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;Landroid/app/Activity;)V

    const-string v2, "nz7"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$1;

    invoke-direct {v1, p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$1;-><init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;Landroid/app/Activity;)V

    const-string p1, "nz8"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->currentDialog:Landroid/app/AlertDialog;

    return-void
.end method

.method public showLocationPermissionDialog(Landroid/app/Activity;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->isPermissionDialogShowing:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->permissionDialog:Landroid/app/AlertDialog;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1

    iput-boolean v1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->isPermissionDialogShowing:Z

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->permissionDialog:Landroid/app/AlertDialog;

    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    return-void

    :cond_1
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    sget v2, LvUK9P3/cpB543/pWL1t3/R$layout;->dialog_location_permission:I

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    const/4 v2, 0x1

    iput-boolean v2, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->isPermissionDialogShowing:Z

    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, p1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v2, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$$w5EQ72;

    invoke-direct {v2, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$$w5EQ72;-><init>(Landroid/app/Activity;)V

    const-string v3, "nze"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    new-instance v1, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$3;

    invoke-direct {v1, p0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0$3;-><init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;Landroid/app/Activity;)V

    const-string p1, "nzm"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/l6N0a0;->permissionDialog:Landroid/app/AlertDialog;

    return-void
.end method
