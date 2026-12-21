.class public LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/daLbx7/mndcG5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "cEE2p5"
.end annotation


# static fields
.field static guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

.field static instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;


# instance fields
.field mContext:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;-><init>()V

    sput-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->mContext:Landroid/content/Context;

    return-void
.end method

.method public static newInstance(Landroid/content/Context;)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;-><init>(Landroid/content/Context;)V

    sput-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    sget-object p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p0
.end method


# virtual methods
.method public build()LvUK9P3/vj/teUXU7/daLbx7/mndcG5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->access$100(LvUK9P3/vj/teUXU7/daLbx7/mndcG5;)V

    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    return-object v0
.end method

.method public setBgColor(I)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setBgColor(I)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public setCenter(II)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    filled-new-array {p1, p2}, [I

    move-result-object p1

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setCenter([I)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public setCustomGuideView(Landroid/view/View;)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setCustomGuideView(Landroid/view/View;)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public setDirction(LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setDirection(LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public setOffset(II)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setOffsetX(I)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setOffsetY(I)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public setOnclickExit(Z)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setOnClickExit(Z)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public setOnclickListener(LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setOnclickListener(LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public setRadius(I)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setRadius(I)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public setShape(LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setShape(LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public setTargetView(Landroid/view/View;)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setTargetView(Landroid/view/View;)V

    sget-object p1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object p1
.end method

.method public showOnce()LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->guiderView:LvUK9P3/vj/teUXU7/daLbx7/mndcG5;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->showOnce()V

    sget-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;->instance:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;

    return-object v0
.end method
