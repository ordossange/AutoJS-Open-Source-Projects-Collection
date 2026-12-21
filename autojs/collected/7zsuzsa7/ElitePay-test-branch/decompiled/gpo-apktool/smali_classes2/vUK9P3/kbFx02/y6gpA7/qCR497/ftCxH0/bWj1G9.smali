.class public LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;
.super LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field private mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

.field private mRequestDrawBackgroundForHeaderMethod:Ljava/lang/reflect/Method;

.field private mRequestNeedTouchEventWhenRefreshingMethod:Ljava/lang/reflect/Method;

.field private mRequestRemeasureHeightForHeaderMethod:Ljava/lang/reflect/Method;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/chPID1;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz v0, :cond_4

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRequestDrawBackgroundForHeaderMethod:Ljava/lang/reflect/Method;

    invoke-virtual {p2, v0}, Ljava/lang/reflect/Method;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    aget-object p3, p3, v1

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-interface {v0, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestDrawBackgroundForFooter(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRequestRemeasureHeightForHeaderMethod:Ljava/lang/reflect/Method;

    invoke-virtual {p2, v0}, Ljava/lang/reflect/Method;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    invoke-interface {p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestRemeasureHeightForFooter()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRequestNeedTouchEventWhenRefreshingMethod:Ljava/lang/reflect/Method;

    invoke-virtual {p2, v0}, Ljava/lang/reflect/Method;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    aget-object p3, p3, v1

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    invoke-interface {v0, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestNeedTouchEventWhenLoading(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    goto :goto_1

    :cond_3
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    invoke-virtual {p2, v0, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    goto :goto_2

    :cond_4
    :goto_1
    const/4 p3, 0x0

    :goto_2
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object v0

    const-class v1, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-nez p3, :cond_7

    const-class p3, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_7

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRequestDrawBackgroundForHeaderMethod:Ljava/lang/reflect/Method;

    if-nez p3, :cond_5

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRequestDrawBackgroundForHeaderMethod:Ljava/lang/reflect/Method;

    goto :goto_3

    :cond_5
    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRequestRemeasureHeightForHeaderMethod:Ljava/lang/reflect/Method;

    if-nez p3, :cond_6

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRequestRemeasureHeightForHeaderMethod:Ljava/lang/reflect/Method;

    goto :goto_3

    :cond_6
    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRequestNeedTouchEventWhenRefreshingMethod:Ljava/lang/reflect/Method;

    if-nez p3, :cond_7

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRequestNeedTouchEventWhenRefreshingMethod:Ljava/lang/reflect/Method;

    :cond_7
    :goto_3
    return-object p1

    :cond_8
    return-object p3
.end method

.method public onInitialized(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;II)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mWrapperView:Landroid/view/View;

    instance-of v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    if-eqz v0, :cond_1

    const-class v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Class;

    const-class v2, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    invoke-static {v0, v1, p0}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    invoke-interface {v0, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestDrawBackgroundForHeader(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    invoke-interface {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestRemeasureHeightForHeader()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    invoke-interface {v0, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestNeedTouchEventWhenRefreshing(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mWrapperView:Landroid/view/View;

    check-cast p1, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;

    invoke-interface {p1, v0, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/ocusI5;->onInitialized(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;II)V

    goto :goto_1

    :cond_1
    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mWrapperView:Landroid/view/View;

    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    instance-of p3, p2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;

    if-eqz p3, :cond_2

    check-cast p2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;

    iget p2, p2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$cQUAx8;->backgroundColor:I

    invoke-interface {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->requestDrawBackgroundForFooter(I)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_2
    :goto_1
    return-void
.end method

.method public setNoMoreData(Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mWrapperView:Landroid/view/View;

    instance-of v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/bWj1G9;->mWrapperView:Landroid/view/View;

    check-cast v0, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;

    invoke-interface {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;->setNoMoreData(Z)Z

    :cond_1
    const/4 p1, 0x0

    return p1
.end method
