.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;
.super Landroid/app/DialogFragment;

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field private done:Landroid/widget/TextView;

.field private llguide1:Landroid/widget/LinearLayout;

.field private llguide10:Landroid/widget/RelativeLayout;

.field private llguide2:Landroid/widget/LinearLayout;

.field private llguide3:Landroid/widget/LinearLayout;

.field private llguide4:Landroid/widget/LinearLayout;

.field private llguide5:Landroid/widget/LinearLayout;

.field private llguide6:Landroid/widget/LinearLayout;

.field private llguide7:Landroid/widget/LinearLayout;

.field private llguide8:Landroid/widget/LinearLayout;

.field private llguide9:Landroid/widget/LinearLayout;

.field private next:Landroid/widget/TextView;

.field private next2:Landroid/widget/TextView;

.field private next3:Landroid/widget/TextView;

.field private next4:Landroid/widget/TextView;

.field private next5:Landroid/widget/TextView;

.field private next6:Landroid/widget/TextView;

.field private next7:Landroid/widget/TextView;

.field private next8:Landroid/widget/TextView;

.field private next9:Landroid/widget/TextView;

.field private skip:Landroid/widget/TextView;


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
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f09030e

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide1:Landroid/widget/LinearLayout;

    const v0, 0x7f090310

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide2:Landroid/widget/LinearLayout;

    const v0, 0x7f090311

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide3:Landroid/widget/LinearLayout;

    const v0, 0x7f090312

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide4:Landroid/widget/LinearLayout;

    const v0, 0x7f090313

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide5:Landroid/widget/LinearLayout;

    const v0, 0x7f090314

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide6:Landroid/widget/LinearLayout;

    const v0, 0x7f090315

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide7:Landroid/widget/LinearLayout;

    const v0, 0x7f090316

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide8:Landroid/widget/LinearLayout;

    const v0, 0x7f090317

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide9:Landroid/widget/LinearLayout;

    const v0, 0x7f09030f

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide10:Landroid/widget/RelativeLayout;

    const v0, 0x7f09010c

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->done:Landroid/widget/TextView;

    const v0, 0x7f09037b

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next:Landroid/widget/TextView;

    const v0, 0x7f09037c

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next2:Landroid/widget/TextView;

    const v0, 0x7f09037d

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next3:Landroid/widget/TextView;

    const v0, 0x7f09037e

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next4:Landroid/widget/TextView;

    const v0, 0x7f09037f

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next5:Landroid/widget/TextView;

    const v0, 0x7f090380

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next6:Landroid/widget/TextView;

    const v0, 0x7f090381

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next7:Landroid/widget/TextView;

    const v0, 0x7f090382

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next8:Landroid/widget/TextView;

    const v0, 0x7f090383

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next9:Landroid/widget/TextView;

    const v0, 0x7f0904b5

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->skip:Landroid/widget/TextView;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->done:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next2:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next3:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next4:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next5:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next6:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next7:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next8:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->next9:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->skip:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    if-eqz p1, :cond_1

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    const/4 v0, 0x1

    iput-boolean v0, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    :cond_1
    return-void
.end method

.method private vjpeq4()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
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

    const v0, 0x7f09010c

    const/4 v1, 0x0

    if-eq p1, v0, :cond_1

    const v0, 0x7f0904b5

    if-eq p1, v0, :cond_2

    const/16 v0, 0x8

    packed-switch p1, :pswitch_data_0

    goto/16 :goto_1

    :pswitch_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide10:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide9:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto/16 :goto_1

    :pswitch_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide9:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide8:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto/16 :goto_1

    :pswitch_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide8:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide7:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :pswitch_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide10:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide6:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :pswitch_4
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide6:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide5:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :pswitch_5
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide5:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide4:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :pswitch_6
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide4:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide3:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :pswitch_7
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide3:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide2:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :pswitch_8
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide2:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->llguide1:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :cond_1
    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    if-eqz p1, :cond_2

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iput-boolean v1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    :cond_2
    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    if-eqz p1, :cond_3

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iput-boolean v1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->isMoreItemSelected:Z

    :cond_3
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/jrtIA3;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/jb6uj2/jrtIA3;-><init>(Z)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->dismiss()V

    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x7f09037b
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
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
    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2$1;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->getActivity()Landroid/app/Activity;

    move-result-object v0

    const v1, 0x7f1202c3

    invoke-direct {p1, p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2$1;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;Landroid/content/Context;I)V

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    const v0, 0x7f0c00f2

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setContentView(I)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    new-instance v0, Landroid/util/DisplayMetrics;

    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->getResources()Landroid/content/res/Resources;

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

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/bI0rj2;->dzBDh8(Landroid/app/Dialog;)V

    return-object p1
.end method
