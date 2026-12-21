.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final addSuki:Landroid/widget/TextView;

.field public final back:Landroid/widget/ImageView;

.field public final btnNext:Landroid/widget/TextView;

.field public final llAddPhone:Landroid/widget/RelativeLayout;

.field public final llDeletePhoto:Landroid/widget/LinearLayout;

.field public final llReplacePhoto:Landroid/widget/LinearLayout;

.field public final phoneList:Landroidx/recyclerview/widget/RecyclerView;

.field public final sukiEmail:Landroid/widget/EditText;

.field public final sukiName:Landroid/widget/EditText;

.field public final sukiPhoto:Landroid/widget/ImageView;

.field public final title:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/RelativeLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/ImageView;Landroid/widget/TextView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p4, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->addSuki:Landroid/widget/TextView;

    iput-object p5, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->back:Landroid/widget/ImageView;

    iput-object p6, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->btnNext:Landroid/widget/TextView;

    iput-object p7, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->llAddPhone:Landroid/widget/RelativeLayout;

    iput-object p8, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->llDeletePhoto:Landroid/widget/LinearLayout;

    iput-object p9, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->llReplacePhoto:Landroid/widget/LinearLayout;

    iput-object p10, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->phoneList:Landroidx/recyclerview/widget/RecyclerView;

    iput-object p11, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->sukiEmail:Landroid/widget/EditText;

    iput-object p12, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->sukiName:Landroid/widget/EditText;

    iput-object p13, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->sukiPhoto:Landroid/widget/ImageView;

    iput-object p14, p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->title:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0022

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0022

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x0

    const v2, 0x7f0c0022

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/fQ5of4;

    return-object p0
.end method
