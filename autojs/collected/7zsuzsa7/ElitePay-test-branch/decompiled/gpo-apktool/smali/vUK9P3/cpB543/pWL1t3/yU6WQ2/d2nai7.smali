.class public LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;
.super LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;,
        LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$jKx3Y1;
    }
.end annotation


# static fields
.field private static final sIncludes:Landroidx/databinding/ViewDataBinding$IncludedLayouts;

.field private static final sViewsWithIds:Landroid/util/SparseIntArray;


# instance fields
.field private mDirtyFlags:J

.field private mTitleBarListenerOnBackClickAndroidViewViewOnClickListener:LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$jKx3Y1;

.field private mTitleBarListenerOnRightClickAndroidViewViewOnClickListener:LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    sput-object v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->sViewsWithIds:Landroid/util/SparseIntArray;

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->title_fl_content:I

    const/4 v2, 0x4

    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    sget v1, LvUK9P3/cpB543/pWL1t3/R$id;->view_titlebar:I

    const/4 v2, 0x5

    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    return-void
.end method

.method public constructor <init>(Landroidx/databinding/DataBindingComponent;Landroid/view/View;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->sIncludes:Landroidx/databinding/ViewDataBinding$IncludedLayouts;

    sget-object v1, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->sViewsWithIds:Landroid/util/SparseIntArray;

    const/4 v2, 0x6

    invoke-static {p1, p2, v2, v0, v1}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mapBindings(Landroidx/databinding/DataBindingComponent;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$IncludedLayouts;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;-><init>(Landroidx/databinding/DataBindingComponent;Landroid/view/View;[Ljava/lang/Object;)V

    return-void
.end method

.method private constructor <init>(Landroidx/databinding/DataBindingComponent;Landroid/view/View;[Ljava/lang/Object;)V
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    aget-object v0, p3, v0

    move-object v5, v0

    check-cast v5, Landroid/widget/ImageView;

    const/4 v0, 0x0

    aget-object v0, p3, v0

    move-object v6, v0

    check-cast v6, Landroid/widget/RelativeLayout;

    const/4 v0, 0x4

    aget-object v0, p3, v0

    move-object v7, v0

    check-cast v7, Landroid/widget/FrameLayout;

    const/4 v0, 0x3

    aget-object v0, p3, v0

    move-object v8, v0

    check-cast v8, Landroid/widget/TextView;

    const/4 v0, 0x2

    aget-object v0, p3, v0

    move-object v9, v0

    check-cast v9, Landroid/widget/TextView;

    const/4 v0, 0x5

    aget-object p3, p3, v0

    move-object v10, p3

    check-cast v10, Landroid/view/View;

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v10}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;-><init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;Landroid/widget/FrameLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;)V

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->back:Landroid/widget/ImageView;

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->rlBar:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, p3}, Landroid/widget/RelativeLayout;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->tvRight:Landroid/widget/TextView;

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->tvTitle:Landroid/widget/TextView;

    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setTag(Ljava/lang/Object;)V

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->setRootTag(Landroid/view/View;)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->invalidateAll()V

    return-void
.end method


# virtual methods
.method protected executeBindings()V
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    const-wide/16 v2, 0x0

    iput-wide v2, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v4, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mRight:Ljava/lang/CharSequence;

    iget-object v5, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mTitle:Ljava/lang/CharSequence;

    iget-object v6, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mTitleBarListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;

    const-wide/16 v7, 0x9

    and-long/2addr v7, v0

    cmp-long v7, v7, v2

    const-wide/16 v8, 0xa

    and-long/2addr v8, v0

    cmp-long v8, v8, v2

    const-wide/16 v9, 0xc

    and-long/2addr v0, v9

    cmp-long v0, v0, v2

    if-eqz v0, :cond_3

    if-eqz v6, :cond_3

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mTitleBarListenerOnRightClickAndroidViewViewOnClickListener:LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;

    if-nez v1, :cond_1

    new-instance v1, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;

    invoke-direct {v1}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;-><init>()V

    iput-object v1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mTitleBarListenerOnRightClickAndroidViewViewOnClickListener:LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;

    :cond_1
    invoke-virtual {v1, v6}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;->setValue(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mTitleBarListenerOnBackClickAndroidViewViewOnClickListener:LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$jKx3Y1;

    if-nez v2, :cond_2

    new-instance v2, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$jKx3Y1;

    invoke-direct {v2}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$jKx3Y1;-><init>()V

    iput-object v2, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mTitleBarListenerOnBackClickAndroidViewViewOnClickListener:LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$jKx3Y1;

    :cond_2
    invoke-virtual {v2, v6}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$jKx3Y1;->setValue(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$jKx3Y1;

    move-result-object v2

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    move-object v2, v1

    :goto_1
    if-eqz v0, :cond_4

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->tvRight:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_4
    if-eqz v7, :cond_5

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->tvRight:Landroid/widget/TextView;

    invoke-static {v0, v4}, Landroidx/databinding/adapters/TextViewBindingAdapter;->setText(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    :cond_5
    if-eqz v8, :cond_6

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->tvTitle:Landroid/widget/TextView;

    invoke-static {v0, v5}, Landroidx/databinding/adapters/TextViewBindingAdapter;->setText(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    :cond_6
    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public hasPendingBindings()Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    :try_start_0
    iget-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_1

    monitor-exit p0

    const/4 v0, 0x1

    return v0

    :cond_1
    monitor-exit p0

    const/4 v0, 0x0

    return v0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public invalidateAll()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    const-wide/16 v0, 0x8

    :try_start_0
    iput-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->requestRebind()V

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method protected onFieldChange(ILjava/lang/Object;I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public setRight(Ljava/lang/CharSequence;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mRight:Ljava/lang/CharSequence;

    monitor-enter p0

    :try_start_0
    iget-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    const-wide/16 v2, 0x1

    or-long/2addr v0, v2

    iput-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget p1, LvUK9P3/cpB543/pWL1t3/BR;->right:I

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->notifyPropertyChanged(I)V

    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->requestRebind()V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mTitle:Ljava/lang/CharSequence;

    monitor-enter p0

    :try_start_0
    iget-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    const-wide/16 v2, 0x2

    or-long/2addr v0, v2

    iput-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget p1, LvUK9P3/cpB543/pWL1t3/BR;->title:I

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->notifyPropertyChanged(I)V

    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->requestRebind()V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public setTitleBarListener(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mTitleBarListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;

    monitor-enter p0

    :try_start_0
    iget-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    const-wide/16 v2, 0x4

    or-long/2addr v0, v2

    iput-wide v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->mDirtyFlags:J

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget p1, LvUK9P3/cpB543/pWL1t3/BR;->titleBarListener:I

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->notifyPropertyChanged(I)V

    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->requestRebind()V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public setVariable(ILjava/lang/Object;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/cpB543/pWL1t3/BR;->right:I

    if-ne v0, p1, :cond_1

    check-cast p2, Ljava/lang/CharSequence;

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->setRight(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    sget v0, LvUK9P3/cpB543/pWL1t3/BR;->title:I

    if-ne v0, p1, :cond_2

    check-cast p2, Ljava/lang/CharSequence;

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->setTitle(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    sget v0, LvUK9P3/cpB543/pWL1t3/BR;->titleBarListener:I

    if-ne v0, p1, :cond_3

    check-cast p2, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;->setTitleBarListener(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;)V

    :goto_1
    const/4 p1, 0x1

    goto :goto_2

    :cond_3
    const/4 p1, 0x0

    :goto_2
    return p1
.end method
