.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;
.super Landroidx/fragment/app/DialogFragment;

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field private llOk:Landroid/widget/LinearLayout;

.field private llOk2:Landroid/widget/LinearLayout;

.field private llOk3:Landroid/widget/LinearLayout;

.field private rlGopayGuide1:Landroid/widget/RelativeLayout;

.field private rlGopayGuide2:Landroid/widget/RelativeLayout;

.field private rlGopayGuide3:Landroid/widget/RelativeLayout;

.field private skip:Landroid/widget/TextView;

.field private skip2:Landroid/widget/TextView;

.field private skip3:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    return-void
.end method

.method private dzBDh8(Landroid/app/Dialog;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f090448

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->rlGopayGuide1:Landroid/widget/RelativeLayout;

    const v0, 0x7f090449

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->rlGopayGuide2:Landroid/widget/RelativeLayout;

    const v0, 0x7f09044a

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->rlGopayGuide3:Landroid/widget/RelativeLayout;

    const v0, 0x7f0902e2

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->llOk:Landroid/widget/LinearLayout;

    const v0, 0x7f0902e3

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->llOk2:Landroid/widget/LinearLayout;

    const v0, 0x7f0902e4

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->llOk3:Landroid/widget/LinearLayout;

    const v0, 0x7f0904b5

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->skip:Landroid/widget/TextView;

    const v0, 0x7f0904b6

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->skip2:Landroid/widget/TextView;

    const v0, 0x7f0904b7

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->skip3:Landroid/widget/TextView;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->llOk:Landroid/widget/LinearLayout;

    invoke-virtual {p1, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->llOk2:Landroid/widget/LinearLayout;

    invoke-virtual {p1, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->llOk3:Landroid/widget/LinearLayout;

    invoke-virtual {p1, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->skip:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->skip2:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->skip3:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const/4 v0, 0x0

    const/16 v1, 0x8

    packed-switch p1, :pswitch_data_0

    packed-switch p1, :pswitch_data_1

    goto :goto_1

    :pswitch_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->dismiss()V

    new-instance p1, Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->getContext()Landroid/content/Context;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->startActivity(Landroid/content/Intent;)V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/yUi0X5;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/jb6uj2/yUi0X5;-><init>(I)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    goto :goto_1

    :pswitch_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->dismiss()V

    new-instance p1, Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->getContext()Landroid/content/Context;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/xODvo6;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDmC"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :pswitch_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->rlGopayGuide2:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->rlGopayGuide3:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    goto :goto_1

    :pswitch_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->rlGopayGuide1:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->rlGopayGuide2:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x7f0902e2
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x7f0904b5
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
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

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    const v1, 0x7f1202c3

    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    const v0, 0x7f0c00f3

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setContentView(I)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    new-instance v0, Landroid/util/DisplayMetrics;

    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f05028d

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    const/4 v2, -0x1

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->dzBDh8(Landroid/app/Dialog;)V

    return-object p1
.end method

.method public onStart()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroidx/fragment/app/DialogFragment;->onStart()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/m4aLn5;->getDialog()Landroid/app/Dialog;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    const/4 v2, 0x0

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method
