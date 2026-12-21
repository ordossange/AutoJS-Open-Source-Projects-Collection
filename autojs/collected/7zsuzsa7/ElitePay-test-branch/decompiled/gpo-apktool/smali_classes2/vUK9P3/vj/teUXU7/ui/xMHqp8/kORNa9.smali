.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;
.super Landroid/app/DialogFragment;


# instance fields
.field private thanks:Landroid/widget/TextView;

.field private title:Landroid/widget/TextView;

.field private type:I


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

.method private dzBDh8(Landroid/app/Dialog;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f090523

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->thanks:Landroid/widget/TextView;

    const v0, 0x7f09052f

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->title:Landroid/widget/TextView;

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->type:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_4

    const/4 v1, 0x2

    if-eq v0, v1, :cond_3

    const/4 v1, 0x3

    if-eq v0, v1, :cond_2

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const v0, 0x7f1101e1

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    const v0, 0x7f1101df

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_3
    const v0, 0x7f1101de

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_4
    const v0, 0x7f1101e0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->thanks:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9$$w5EQ72;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private lV1wY7(Landroid/app/Dialog;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    const v1, 0x7f0c00e5

    invoke-virtual {p1, v1}, Landroid/app/Dialog;->setContentView(I)V

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v0, 0x7f120003

    invoke-virtual {p1, v0}, Landroid/view/Window;->setWindowAnimations(I)V

    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {p1, v0}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    const/16 v1, 0x11

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-virtual {p1, v0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method


# virtual methods
.method synthetic lambda$initView$0$com-vj-gcashperaoutlet-ui-fragment-SkipDialog(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->dismiss()V

    return-void
.end method

.method public onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/app/Dialog;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->getActivity()Landroid/app/Activity;

    move-result-object v0

    const v1, 0x7f120113

    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    const-string v1, "DDmnz"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->type:I

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDmnh"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->type:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDmnp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->lV1wY7(Landroid/app/Dialog;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/kORNa9;->dzBDh8(Landroid/app/Dialog;)V

    return-object p1
.end method
